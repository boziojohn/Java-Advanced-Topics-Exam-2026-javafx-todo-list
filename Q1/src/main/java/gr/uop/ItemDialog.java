package gr.uop;

import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class ItemDialog extends Dialog<TodoItem> {
private TextField description = new TextField();
private ComboBox<String> priority = new ComboBox<>();

// Constructor gia New
public ItemDialog() {
setupUI();
// To pedio keimenou einai keno otan epilegw thn prwth timh
description.setText("");// keno
priority.getSelectionModel().selectFirst();
}

// Constructor gia Edit
public ItemDialog(TodoItem item) {
setupUI();
description.setText(item.getDescription());
priority.getSelectionModel().select(item.getPriority());
}

private void setupUI() {
setTitle("Options");

// Times Proteraiothtas
priority.getItems().addAll("Urgent", "Important", "Normal", "Later");

GridPane mainPane = new GridPane();
mainPane.setHgap(5);
mainPane.setVgap(5);
mainPane.add(new Label("Description"), 0, 0);
mainPane.add(new Label("Priority"), 0, 1);
mainPane.add(description, 1, 0);
mainPane.add(priority, 1, 1);

DialogPane dialogPane = getDialogPane();
dialogPane.setContent(mainPane);

// Koumpia Ok kai cancel
dialogPane.getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

// kleinw to ok an einai kenh h perigrafh
Button okButton = (Button) dialogPane.lookupButton(ButtonType.OK);

// Elegxos arxh
okButton.setDisable(description.getText().trim().isEmpty());

description.textProperty().addListener((observable, oldValue, newValue) -> {
okButton.setDisable(newValue.trim().isEmpty());
});

// otan o dialogos kleinei
setResultConverter(dialogButton -> {//kathorizv ti apotelesma tha epistrepsei o dilogos otan pathsw ena koumpi
if (dialogButton == ButtonType.OK) {
return new TodoItem(description.getText(), priority.getValue());
}
return null; // an pathsw cancel
});
}
}
