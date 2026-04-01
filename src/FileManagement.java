import java.awt.*;
import java.io.File;

public class FileManagement {

    public File selectHtmlFile() {
        FileDialog fd = new FileDialog((Frame) null, "HTML 파일 선택", FileDialog.LOAD);
        fd.setFile("*.html");
        fd.setVisible(true);

        String dir = fd.getDirectory();
        String file = fd.getFile();

        if (file == null) {
            System.out.println("파일 선택 취소");
            return null;
        }
        return new File(dir, file);
    }
    public File selectSaveFile(){
        FileDialog saveDialog = new FileDialog((Frame) null, "저장 위치 선택", FileDialog.SAVE);
        saveDialog.setFile("result.html");
        saveDialog.setVisible(true);

        String saveDir = saveDialog.getDirectory();
        String saveFile = saveDialog.getFile();

        if (saveDir == null || saveFile == null) {
            System.out.println("저장 위치 선택 취소");
            return null;
        }
        return new File(saveDir, saveFile);
    }
    public File selectImageFile(){
        FileDialog imgDialog = new FileDialog((Frame) null, "임시 이미지 선택", FileDialog.LOAD);
        imgDialog.setFile("*.png;*.jpg");
        imgDialog.setVisible(true);

        if (imgDialog.getFile() == null) {
            return null;
        }
        return new File(imgDialog.getDirectory(), imgDialog.getFile());
    }
    public File selectTxtFile(){
        FileDialog fd = new FileDialog((Frame) null, "TXT 파일 선택", FileDialog.LOAD);
        fd.setFile("*.txt");
        fd.setVisible(true);

        if (fd.getFile() == null) {
            return null;
        }

        return new File(fd.getDirectory(), fd.getFile());
    }
}
