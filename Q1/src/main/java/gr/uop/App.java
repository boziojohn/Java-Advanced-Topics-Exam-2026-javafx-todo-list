package gr.uop;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

// h lista kai h lista pou enhmerwnwi to TableView
private ObservableList<TodoItem> itemList = FXCollections.observableArrayList();
private TableView<TodoItem> tableView = new TableView<>();

// elegxos apothikeumenwn allagwn
private boolean hasUnsavedChanges = false;

// Koumpia drashs(btn)
private Button btnUp = new Button("Up");
private Button btnDown = new Button("Down");
private Button btnEdit = new Button("Edit");
private Button btnDelete = new Button("Delete");
private Button btnNew = new Button("New");

@Override
public void start(Stage stage) {
stage.setTitle("ToDo List");

// Menu
MenuBar menuBar = new MenuBar();
Menu menuFile = new Menu("File");
MenuItem itemSave = new MenuItem("Save");
MenuItem itemExit = new MenuItem("Exit");
menuFile.getItems().addAll(itemSave, new SeparatorMenuItem(), itemExit);

Menu menuHelp = new Menu("Help");
MenuItem itemAbout = new MenuItem("About");
menuHelp.getItems().addAll(itemAbout);
menuBar.getMenus().addAll(menuFile, menuHelp);

// Dhmiourgia TABLEVIEW
TableColumn<TodoItem, String> colTask = new TableColumn<>("Task");
colTask.setCellValueFactory(new PropertyValueFactory<>("description"));

TableColumn<TodoItem, String> colPriority = new TableColumn<>("Priority");
colPriority.setCellValueFactory(new PropertyValueFactory<>("priority"));

tableView.getColumns().addAll(colTask, colPriority);
tableView.setItems(itemList);

// Kenos pinakas
tableView.setPlaceholder(new Label("All done!"));
// dialegw polles grammes
tableView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

// Megethos sta Up/Down/Edit/Delete/New
btnUp.setPrefWidth(90);
btnDown.setPrefWidth(90);
btnEdit.setPrefWidth(90);
btnDelete.setPrefWidth(90);
btnNew.setPrefWidth(90);

// dexi panel gia 4 koumpia
VBox topRightBox = new VBox(5);//keno 5 eikonostoixeiwn metaxi twn koumpiwn
topRightBox.getChildren().addAll(btnUp, btnDown, btnEdit, btnDelete);
topRightBox.setAlignment(Pos.TOP_RIGHT);

// Κάτω Panel gia button New(btnNew)
VBox bottomRightBox = new VBox();
bottomRightBox.getChildren().add(btnNew);
bottomRightBox.setAlignment(Pos.BOTTOM_RIGHT);

// dexia sthlh enwnei ta panw koumpia me to new
BorderPane rightColumnPane = new BorderPane();
rightColumnPane.setTop(topRightBox);
rightColumnPane.setBottom(bottomRightBox);

// perithoria dexias sthlhs(10 pixel)
HBox.setMargin(rightColumnPane, new Insets(0, 0, 0, 10));

// Kentriko periexomeno table view kai dexia sthlh
HBox contentBox = new HBox();
contentBox.getChildren().addAll(tableView, rightColumnPane);
HBox.setHgrow(tableView, Priority.ALWAYS);

// perithorio 10 pixel
VBox mainContainer = new VBox();
mainContainer.getChildren().addAll(menuBar, contentBox);
VBox.setVgrow(contentBox, Priority.ALWAYS);
contentBox.setPadding(new Insets(10));//keno 10 eikonostoixeiwn metaxu menou kai pinaka

// Katastash koumpiwn
// ola kleista sthn arxh mexri epiloghs kapoias grammhs
btnUp.setDisable(true);
btnDown.setDisable(true);
btnEdit.setDisable(true);
btnDelete.setDisable(true);

tableView.getSelectionModel().getSelectedItems().addListener((ListChangeListener<TodoItem>) c -> {
int selectedCount = tableView.getSelectionModel().getSelectedIndices().size();
if (selectedCount == 1) {
btnUp.setDisable(false);
btnDown.setDisable(false);
btnEdit.setDisable(false);
btnDelete.setDisable(false);
} else if (selectedCount > 1) {
btnUp.setDisable(true);
btnDown.setDisable(true);
btnEdit.setDisable(true);
btnDelete.setDisable(false); // delete gia polles grammes
} else {
btnUp.setDisable(true);
btnDown.setDisable(true);
btnEdit.setDisable(true);
btnDelete.setDisable(true);
}
});

// Allages se lista mesw akroath
itemList.addListener((ListChangeListener<TodoItem>) c -> {
hasUnsavedChanges = true;
});

// Leitourgikothta koumpiwn kai menu

// Koumpi new
btnNew.setOnAction(e -> {
ItemDialog dialog = new ItemDialog();
dialog.initOwner(stage); // 3.2: Modal διάλογος
Optional<TodoItem> result = dialog.showAndWait();//an optional einai adeio den tha emfanisei tipota to ifPresent
result.ifPresent(item -> {
itemList.add(item); // eisagwgh sto telos ths listas
});
});

// Koumpi edit
btnEdit.setOnAction(e -> {
int selectedIndex = tableView.getSelectionModel().getSelectedIndex();
if (selectedIndex >= 0) {
TodoItem selectedItem = tableView.getSelectionModel().getSelectedItem();
ItemDialog dialog = new ItemDialog(selectedItem);
dialog.initOwner(stage);
Optional<TodoItem> result = dialog.showAndWait();//an optional einai adeio den tha emfanisei tipota to ifPresent
result.ifPresent(updatedItem -> {
selectedItem.setDescription(updatedItem.getDescription());
selectedItem.setPriority(updatedItem.getPriority());
tableView.refresh();

// Meta thn allagh xanaginetai taxinomhsh toy pinaka
if (tableView.getSortOrder().size() > 0) {
tableView.sort();
}
hasUnsavedChanges = true;
});
}
});

// Koumpi delete
btnDelete.setOnAction(e -> {
var selectedItems = new ArrayList<>(tableView.getSelectionModel().getSelectedItems());
itemList.removeAll(selectedItems);
tableView.getSelectionModel().clearSelection();
});

// Koumpi up
btnUp.setOnAction(e -> {
int index = tableView.getSelectionModel().getSelectedIndex();
if (index > 0) {
// Patame up, ara afairoume thn taxinomhsh
tableView.getSortOrder().clear();

TodoItem item = itemList.remove(index);
itemList.add(index - 1, item);// allazei thesh ston pinaka
tableView.getSelectionModel().select(index - 1);
}
});

// Koumpi down
btnDown.setOnAction(e -> {
int index = tableView.getSelectionModel().getSelectedIndex();
if (index >= 0 && index < itemList.size() - 1) {
// Patame down, ara afairoume thn taxinomhsh opws kai sto up
tableView.getSortOrder().clear();

TodoItem item = itemList.remove(index);
itemList.add(index + 1, item);// allazei thesh ston pinaka
tableView.getSelectionModel().select(index + 1);
}
});

// allazw taxinomhsh sth sthlh Priority
colPriority.setComparator((p1, p2) -> {
int val1 = getPriorityWeight(p1);
int val2 = getPriorityWeight(p2);
return Integer.compare(val1, val2);
});

// otan ginetai klik gia taxinomhsh einai allagh
tableView.sortPolicyProperty().set(tv -> {
Comparator<TodoItem> comparator = tv.getComparator();//sugkrinei ToDoItem kai kathorizei seira proteraiothtas
if (comparator != null) {
FXCollections.sort(tv.getItems(), comparator);
hasUnsavedChanges = true;
}
return true;
});

//Menu Save
itemSave.setOnAction(e -> saveToFile());

// Menu exit kai kleisimo parathirou
itemExit.setOnAction(e -> handleExit(stage));
stage.setOnCloseRequest(e -> {
e.consume(); // Stamataw autmato kleisimo gia na to elegxw egv
handleExit(stage);
});

// Menu About
itemAbout.setOnAction(e -> {
Alert alert = new Alert(Alert.AlertType.INFORMATION);
alert.setTitle("About");
alert.setHeaderText(null);
alert.setContentText("Ονοματεπώνυμο: Ιωάννης Μποζιονέλος\nA.M.: 2022202300157");
alert.showAndWait();
});

// Arxiko kai elaxisto megethos 500x350
Scene scene = new Scene(mainContainer, 500, 350);
stage.setScene(scene);
stage.setMinWidth(500);
stage.setMinHeight(350);

// To koumpi new einai etoimo gia to click otan anoigw to parathiro
Platform.runLater(() -> btnNew.requestFocus());

stage.show();
}

// Methodos gia to varos proteraiothtas me switch
private int getPriorityWeight(String priority) {
switch (priority) {
case "Urgent": return 1;
case "Important": return 2;
case "Normal": return 3;
case "Later": return 4;
default: return 5;
}
}

// Apithikeush listas se arxeio txt "todo.txt"
private void saveToFile() {
try (PrintWriter writer = new PrintWriter(new FileWriter("todo.txt"))) {
for (TodoItem item : itemList) {
writer.println(item.getDescription() + ";" + item.getPriority());
}
hasUnsavedChanges = false;
} catch (IOException ex) {
System.out.println("Σφάλμα κατά την αποθήκευση: " + ex.getMessage());
}
}

// diaxeirhsh mh apothikeumenwn allagwn
private void handleExit(Stage stage) {
if (hasUnsavedChanges) {
Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
alert.setTitle("Unsaved Changes");
alert.setHeaderText(null);
alert.setContentText("There are unsaved changes. Do you want to save the ToDo list?");

ButtonType btnTypeYes = new ButtonType("Yes");
ButtonType btnTypeNo = new ButtonType("No");
ButtonType btnTypeCancel = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);

alert.getButtonTypes().setAll(btnTypeYes, btnTypeNo, btnTypeCancel);

Optional<ButtonType> result = alert.showAndWait();
if (result.isPresent()) {
if (result.get() == btnTypeYes) {
saveToFile();
stage.close();
} else if (result.get() == btnTypeNo) {
stage.close();
}
// An pathsw cancel den kleinei to parathiro
}
} else {
stage.close();
}
}

public static void main(String[] args) {
launch();
}
}