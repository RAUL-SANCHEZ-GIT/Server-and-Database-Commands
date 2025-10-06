package org.example.modelviewcontroller;

import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.text.Text;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.example.modelviewcontroller.model.Article;
import org.example.modelviewcontroller.model.ArticleSearchResponse;
import org.example.modelviewcontroller.model.DatabaseManager;

import java.util.Collections;
import java.util.List;

public class ArticleController {

    private static final String API_KEY = "83049e8fc2840f438c743a5d44e3d744a45c2ec73bfd417e2f7371dd056fb1b4";
    private static final String API_BASE_URL = "https://serpapi.com/search.json";
    @FXML
    private Label authorNameLabel;
    @FXML
    private ListView<Article> articlesListView;
    @FXML
    private ProgressBar progressBar;
    @FXML
    private Button addArticleButton;

    private final CloseableHttpClient httpClient = HttpClients.createDefault();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @FXML
    public void initialize() {
        articlesListView.setCellFactory(param -> new ListCell<>() {
            private final Text text = new Text();

            @Override
            protected void updateItem(Article item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    text.setText(String.format("'%s' (%s)\n%s\n%s",
                            item.title(), item.year(), item.authors(), item.publication()));
                    text.setStyle("-fx-fill: #EAEAEA;");
                    text.wrappingWidthProperty().bind(articlesListView.widthProperty().subtract(35));
                    setGraphic(text);
                }
            }
        });
    }

    @FXML
    protected void handleAddArticleAction() {
        Article selectedArticle = articlesListView.getSelectionModel().getSelectedItem();
        if (selectedArticle != null) {
            DatabaseManager.insertArticle(selectedArticle);
            // This call now matches the updated showAlert method
            showAlert(Alert.AlertType.INFORMATION, "Success", "Article saved to the database.");
        } else {
            // This call also matches
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select an article from the list to add.");
        }
    }

    public void loadAuthorData(String authorId, String authorName) {
        authorNameLabel.setText(authorName);
        progressBar.setVisible(true);

        Thread backgroundThread = new Thread(() -> {
            try {
                String url = String.format("%s?engine=google_scholar_author&author_id=%s&api_key=%s",
                        API_BASE_URL, authorId, API_KEY);
                HttpGet request = new HttpGet(url);

                try (CloseableHttpResponse response = httpClient.execute(request)) {
                    int statusCode = response.getStatusLine().getStatusCode();
                    String jsonBody = EntityUtils.toString(response.getEntity());

                    if (statusCode == 200) {
                        ArticleSearchResponse searchResponse = objectMapper.readValue(jsonBody, ArticleSearchResponse.class);
                        List<Article> articles = searchResponse.articles() != null ? searchResponse.articles() : Collections.emptyList();
                        Platform.runLater(() -> articlesListView.setItems(FXCollections.observableArrayList(articles)));
                    } else {
                        // This call requires the updated method too
                        Platform.runLater(() -> showAlert(Alert.AlertType.ERROR, "API Error", "Failed to fetch articles. Status: " + statusCode));
                    }
                }
            } catch (Exception e) {
                // This call requires the updated method too
                Platform.runLater(() -> showAlert(Alert.AlertType.ERROR, "Error", "An error occurred: " + e.getMessage()));
                e.printStackTrace();
            } finally {
                Platform.runLater(() -> progressBar.setVisible(false));
            }
        });
        backgroundThread.setDaemon(true);
        backgroundThread.start();
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

