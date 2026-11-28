package task4;


public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor("hello, world");

        Command copy = new CopyCommand(editor);
        Command paste = new PasteCommand(editor);
        Command cut = new CutCommand(editor);

        Handler keyboard = new Handler();

        System.out.println("text: " + editor.getText());

        keyboard.setCommand(copy);
        keyboard.pressHandler();

        keyboard.setCommand(paste);
        keyboard.pressHandler();
        System.out.println("text after paste: " + editor.getText());

        keyboard.setCommand(cut);
        keyboard.pressHandler();
        System.out.println("text after cut: " + editor.getText());

        keyboard.setCommand(paste);
        keyboard.pressHandler();
        System.out.println("finally text: " + editor.getText());
    }

}

interface Command {
    void execute();
}

class TextEditor {
    private String text;
    private String clipboard = "";

    public TextEditor(String initialText) {
        this.text = initialText;
    }

    public void copy() {
        clipboard = text;
        System.out.println("ctrl + c: " + clipboard);
    }

    public void paste() {
        text += " " + clipboard;
        System.out.println("ctrl + v: " + clipboard);
    }

    public void cut() {
        clipboard = text;
        text = "";
        System.out.println("ctrl + x: " + clipboard);
    }

    public String getText() {
        return text;
    }
}

class CopyCommand implements Command {
    private TextEditor editor;

    public CopyCommand(TextEditor editor) {
        this.editor = editor;
    }

    @Override 
    public void execute() {
        editor.copy();
    }
}

class PasteCommand implements Command {
    private TextEditor editor;

    public PasteCommand(TextEditor editor) {
        this.editor = editor;
    }

    @Override 
    public void execute() {
        editor.paste();
    }
}

class CutCommand implements Command {
    private TextEditor editor;

    public CutCommand(TextEditor editor) {
        this.editor = editor;
    }

    @Override 
    public void execute() {
        editor.cut();
    }
}

class Handler {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressHandler() {
        if (command != null) {
            command.execute();
        }
    }
}