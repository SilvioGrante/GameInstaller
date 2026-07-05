import java.io.*;

public class Main {

    public static void main(String[] args) {


        String path = "C:/Games";

        StringBuilder log = new StringBuilder();


        File src = new File(path + "/src");
        if (src.mkdir()) {
            log.append("Каталог src создан\n");
        } else {
            log.append("Не удалось создать каталог src\n");
        }

        File res = new File(path + "/res");
        if (res.mkdir()) {
            log.append("Каталог res создан\n");
        } else {
            log.append("Не удалось создать каталог res\n");
        }

        File savegames = new File(path + "/savegames");
        if (savegames.mkdir()) {
            log.append("Каталог savegames создан\n");
        } else {
            log.append("Не удалось создать каталог savegames\n");
        }

        File temp = new File(path + "/temp");
        if (temp.mkdir()) {
            log.append("Каталог temp создан\n");
        } else {
            log.append("Не удалось создать каталог temp\n");
        }

        File main = new File(path + "/src/main");
        if (main.mkdir()) {
            log.append("Каталог main создан\n");
        } else {
            log.append("Не удалось создать каталог main\n");
        }

        File test = new File(path + "/src/test");
        if (test.mkdir()) {
            log.append("Каталог test создан\n");
        } else {
            log.append("Не удалось создать каталог test\n");
        }

        File drawables = new File(path + "/res/drawables");
        if (drawables.mkdir()) {
            log.append("Каталог drawables создан\n");
        } else {
            log.append("Не удалось создать каталог drawables\n");
        }

        File vectors = new File(path + "/res/vectors");
        if (vectors.mkdir()) {
            log.append("Каталог vectors создан\n");
        } else {
            log.append("Не удалось создать каталог vectors\n");
        }

        File icons = new File(path + "/res/icons");
        if (icons.mkdir()) {
            log.append("Каталог icons создан\n");
        } else {
            log.append("Не удалось создать каталог icons\n");
        }


        File mainJava = new File(path + "/src/main/Main.java");

        try {
            if (mainJava.createNewFile()) {
                log.append("Файл Main.java создан\n");
            } else {
                log.append("Файл Main.java уже существует\n");
            }
        } catch (IOException e) {
            log.append("Ошибка при создании Main.java\n");
        }

        File utilsJava = new File(path + "/src/main/Utils.java");

        try {
            if (utilsJava.createNewFile()) {
                log.append("Файл Utils.java создан\n");
            } else {
                log.append("Файл Utils.java уже существует\n");
            }
        } catch (IOException e) {
            log.append("Ошибка при создании Utils.java\n");
        }

        File tempTxt = new File(path + "/temp/temp.txt");

        try {
            if (tempTxt.createNewFile()) {
                log.append("Файл temp.txt создан\n");
            } else {
                log.append("Файл temp.txt уже существует\n");
            }
        } catch (IOException e) {
            log.append("Ошибка при создании temp.txt\n");
        }


        try (FileWriter writer = new FileWriter(tempTxt)) {
            writer.write(log.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Установка завершена.");

        GameProgress save1 = new GameProgress(100, 3, 1, 50.5);
        GameProgress save2 = new GameProgress(80, 5, 2, 150.8);
        GameProgress save3 = new GameProgress(60, 7, 5, 350.2);

        saveGame(path + "/savegames/save1.dat", save1);
        saveGame(path + "/savegames/save2.dat", save2);
        saveGame(path + "/savegames/save3.dat", save3);
    }

    public static void saveGame(String path, GameProgress progress) {

        try (FileOutputStream fos = new FileOutputStream(path);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(progress);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
