# Лабораторная работа №10 — Графические приложения на JavaFX

**ФИО:** Найденов Иван Максимович
**Группа:** КБ-251

## Описание
- Задание 1 (Калькулятор): FXML + контроллер, вещественные +/- числа, 4 операции последовательно, ввод с кнопок и клавиатуры, защита от некорректного ввода, деление на 0 -> сообщение, приложение продолжает работать.
- Задание 2 (Фигуры): пакет geometry2d, кнопки рисуют фигуры со случайным положением/размером/цветом, ЛКМ перетаскивает (захват -> toFront, z-order остальных сохраняется), ПКМ меняет цвет.

## Требования
JDK 25, JavaFX 25 (через Maven-зависимости).

## Сборка
IDEA: Build -> Rebuild Project (Ctrl+F9). Либо mvn clean compile.

## Запуск (без терминала)
JavaFX 25 не стартует из main() внутри Application-класса (ошибка "runtime components missing"). Поэтому main() вынесен в классы-запускатели CalculatorLauncher / ShapesLauncher.

В IDEA:
- Калькулятор: открыть CalculatorLauncher.java -> ПКМ -> Run 'CalculatorLauncher.main()'
- Фигуры: открыть ShapesLauncher.java -> ПКМ -> Run 'ShapesLauncher.main()'

IDEA сама подтыкает JavaFX-модули из Maven-библиотек в classpath.

Либо из терминала (если java в PATH):
java -cp "target/classes;<все javafx jar из .m2>" app.CalculatorLauncher

Тяжело...