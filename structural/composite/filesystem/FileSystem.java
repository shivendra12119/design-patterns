package structural.composite.filesystem;

import java.util.LinkedList;
import java.util.List;

interface FileComponent {
    void display();
}

class File implements FileComponent {
    String name;

    public File(String name) {
        this.name = name;
    }

    @Override
    public void display() {
        System.out.println("File :" + name);
    }
}

class Folder implements FileComponent {
    String name;
    List<FileComponent> contents;


    public Folder(String name){
        this.name = name;
        contents = new LinkedList<>();
    }

    public void add(FileComponent fileComponent) {
        contents.add(fileComponent);
    }

    @Override
    public void display() {
        System.out.println("Folder :" + name);
        for(FileComponent fileComponent : contents){
            fileComponent.display();
        }
    }
}



public class FileSystem {


    public static void main(String[] args) {
        Folder root = new Folder("root");

        // Create the 'documents' Folder and add files to it
        Folder documents = new Folder("documents");
        documents.add(new File("resume.pdf"));
        documents.add(new File("notes.txt"));
        documents.add(new File("report.docx"));
        root.add(documents);

        // Create the 'images' Folder and add files to it
        Folder images = new Folder("images");
        images.add(new File("image1.jpg"));
        images.add(new File("image2.png"));
        root.add(images);

        // Create the 'code' Folder, and a nested 'java' Folder
        Folder code = new Folder("code");
        Folder java = new Folder("java");
        java.add(new File("Main.java"));
        java.add(new File("Test.java"));
        code.add(java);
        code.add(new File("script.py"));
        root.add(code);

        // Add a few more files directly to the root
        root.add(new File("README.md"));
        root.add(new File("settings.conf"));

        // Display the entire file system structure
        root.display();
    }
}
