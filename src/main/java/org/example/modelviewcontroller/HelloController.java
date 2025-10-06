package org.example.modelviewcontroller;

import org.example.modelviewcontroller.model.Author;
import org.example.modelviewcontroller.model.AuthorSearchResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

public class HelloController {

    private static final String API_KEY = "83049e8fc2840f438c743a5d44e3d744a45c2ec73bfd417e2f7371dd056fb1b4";
    private static final String API_BASE_URL = "https://serpapi.com/search.json";

    @FXML
    private TextField searchQueryField;
    @FXML
    private ListView<Author> resultsListView;
    @FXML
    private Button fetchButton;
    @FXML
    private ProgressBar progressBar;

    private final CloseableHttpClient httpClient = HttpClients.createDefault();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @FXML
    public void initialize() {
        // Customize how the Author objects are displayed in the list
        resultsListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Author author, boolean empty) {
                super.updateItem(author, empty);
                if (empty || author == null || author.name() == null) {
                    setText(null);
                } else {
                    setText(String.format("%s (%s)", author.name(), author.affiliations()));
                }
            }
        });

        // Add a listener for double-clicks to open the new window
        resultsListView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Author selectedAuthor = resultsListView.getSelectionModel().getSelectedItem();
                if (selectedAuthor != null) {
                    openArticleWindow(selectedAuthor);
                }
            }
        });
    }

    @FXML
    protected void handleFetchAction() {
        String query = searchQueryField.getText();
        if (query == null || query.trim().isEmpty()) {
            showAlert("Error", "Search query cannot be empty.");
            return;
        }

        fetchButton.setDisable(true);
        searchQueryField.setDisable(true);
        resultsListView.getItems().clear();
        progressBar.setVisible(true);

        Thread backgroundThread = new Thread(() -> {
            try {
                String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);

                // CORRECTED URL: This searches for author profiles, matching your models
                String url = String.format("%s?engine=google_scholar&q=author:%s&api_key=%s",
                        API_BASE_URL, encodedQuery, API_KEY);

                HttpGet request = new HttpGet(url);

                try (CloseableHttpResponse response = httpClient.execute(request)) {
                    String jsonBody = EntityUtils.toString(response.getEntity());
                    AuthorSearchResponse searchResponse = objectMapper.readValue(jsonBody, AuthorSearchResponse.class);
                    List<Author> authors = searchResponse.profiles() != null ? searchResponse.profiles().authors() : Collections.emptyList();

                    Platform.runLater(() -> {
                        resultsListView.setItems(FXCollections.observableArrayList(authors));
                    });
                }
            } catch (Exception e) {
                Platform.runLater(() -> showAlert("Error", "An error occurred: " + e.getMessage()));
            } finally {
                Platform.runLater(() -> {
                    fetchButton.setDisable(false);
                    searchQueryField.setDisable(false);
                    progressBar.setVisible(false);
                });
            }
        });
        backgroundThread.setDaemon(true);
        backgroundThread.start();
    }

    private void openArticleWindow(Author author) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ArticleView.fxml"));
            Scene scene = new Scene(loader.load());

            ArticleController controller = loader.getController();
            controller.loadAuthorData(author.author_id(), author.name());

            Stage articleStage = new Stage();
            articleStage.setTitle("Articles by " + author.name());
            articleStage.setScene(scene);

            articleStage.initModality(Modality.APPLICATION_MODAL);
            articleStage.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to open the articles window.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}