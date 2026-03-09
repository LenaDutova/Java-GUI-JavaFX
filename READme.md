# Graphical User Interface (GUI)
## Разработка графического интерфейса пользователя в Java c технологией JavaFX

Появилась с jdk 11 как платформа для создания насыщенного интернет-приложения, с возможностью создания инсталляторов для различных операционных систем. Особенность этого фреймворка заключается в том, что можно описывать GUI не только в синтаксисе Java, но и использовать декларативную разметку XML для разделения визуальных объектов и откликов на взаимодействие с ними. Формат XML, специфичный для JavaFX, называется FXML. Внешний вид компонентов
настраивается при помощи CSS-стилей (CSS2 с префиксами -fx)

При создании проекта понадобится сборщик проектов (maven/gradle). 

В стартовом методе необходимо прописать загрузку главного окна (интерфейса приложения), которое наследуется от класса ```javafx.application.Application``` и реализует метод ```start(Stage stage)```. Объекта Stage представляет пользовательский интерфейс, содержащий сцену (Scene), внутри которой и располагаются пользовательские компоненты (элементы или контейнеры). Метод ```show()``` отображает описанный интерфейс. 

### JavaFX от кода:

Относительно кода компоненты JavaFX схожи с компонентами Swing (Label, а не JLabel и пр.), хотя имеется широкий набор дополнительных компонентов, анимаций и взаимодействий с ними: 
```
public class Main extends Application {
    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("JavaFX GUI");
        primaryStage.setWidth(300);
        primaryStage.setHeight(200);
        
        Button button = new Button();
        btn.setText("Click!");
        btn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                btn.setText("You've clicked!");
            }
        });

        Scene primaryScene = new Scene(button);
        primaryStage.setScene(primaryScene);
        primaryStage.show();    // показать
    }
}
```

### JavaFX от FXML:
Такой формат помогает веб-разработчикам интегрироваться в среду java-кода, т.к. позволяет верстать интерфейсы, схожие с HTML/XML. В данном случае верстка окон описывается в файлах с расширением .fxml, в которых может быть подключена каскадная таблица стилей (определение селекторов схоже с CSS). 

Для загрузки верстки главного окна используется метод ```load()``` класса ```FXMLLoader```:
```
FXMLLoader fxmlLoader = new FXMLLoader(getClass.getResource("view.fxml"));
Scene scene = new Scene(fxmlLoader.load(), 300, 200);
```

## Для ознакомления:
* [docs.oracle.com](https://docs.oracle.com/javase/8/javase-clienttechnologies.htm)
* [metanit.com/javafx](https://metanit.com/java/javafx/)
* [habr.com/Учебник по JavaFX](https://habr.com/ru/articles/474292/)

Плагин для IntelliJ IDEA:
* https://www.jetbrains.com/help/idea/javafx.html#create-project