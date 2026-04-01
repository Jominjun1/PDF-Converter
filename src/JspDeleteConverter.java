import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class JspDeleteConverter {
    static File imageFile = null;

    public static void main(String[] args) throws Exception {
        FileManagement fileManager = new FileManagement();
        openHTMLConverter openConverter = new openHTMLConverter();
        itextConverter itextConverter = new itextConverter();

        File inputFile = null;
        File outputFile = null;
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== 현재 설정 =====");
            System.out.println("HTML 파일 : " + (inputFile == null ? "선택 안됨" : inputFile.getName()));
            System.out.println("저장 위치 : " + (outputFile == null ? "선택 안됨" : outputFile.getAbsolutePath()));
            System.out.println("이미지 : " + (imageFile == null ? "없음" : imageFile.getName()));
            System.out.println("=====================");

            // ===== 메뉴 선택 =====
            System.out.println("0. txt파일 ->html 복사");
            System.out.println("1. openHTML용 변환");
            System.out.println("2. ITEXT용 변환");

            System.out.println("11. 임시 이미지 변경");
            System.out.println("22. 파일 다시 선택");
            System.out.println("33. 저장 경로 변경");
            System.out.println("99. exit");
            System.out.print("선택 : ");

            int select = Integer.parseInt(scanner.nextLine());

            if (select == 99) {
                System.out.println("프로그램 종료");
                System.exit(0);
            }
            switch (select) {
                case 0:
                    File txtFile = fileManager.selectTxtFile();
                    if(txtFile == null){
                        System.out.println("txt 파일 선택 취소");
                        break;
                    }
                    if(outputFile == null){
                        System.out.println("(우선순위) 저장 위치 선택하세요 (33번)");
                        break;
                    }
                    byte[] bytes = Files.readAllBytes(txtFile.toPath());
                    String content = new String(bytes, StandardCharsets.UTF_8);

                    Files.write(
                            outputFile.toPath(),
                            content.getBytes(StandardCharsets.UTF_8),
                            StandardOpenOption.CREATE,
                            StandardOpenOption.TRUNCATE_EXISTING
                    );
                    System.out.println("txt → html 복사 완료 : " + outputFile.getAbsolutePath());
                    break;
                case 1:
                    if (inputFile == null) {
                        System.out.println("(우선순위)HTML 파일을 선택하세요. (22번)");
                        break;
                    }
                    if (outputFile == null) {
                        System.out.println("(우선순위) 저장 위치를 선택하세요. (33번)");
                        break;
                    }
                    openConverter.run(inputFile, outputFile, imageFile, scanner);
                    break;
                case 2:
                    if (inputFile == null) {
                        System.out.println("(우선순위) HTML 파일을 선택하세요. (22번)");
                        break;
                    }
                    if (outputFile == null) {
                        System.out.println("(우선순위) 저장 위치를 선택하세요. (33번)");
                        break;
                    }
                    itextConverter.run(inputFile, outputFile, imageFile, scanner);
                    break;
                case 11:
                    imageFile = fileManager.selectImageFile();
                    if (imageFile != null) {
                        System.out.println("이미지 변경됨 : " + imageFile.getAbsolutePath());
                    }
                    break;
                case 22:
                    inputFile = fileManager.selectHtmlFile();
                    if (inputFile != null) {
                        System.out.println("선택된 파일 : " + inputFile.getAbsolutePath());
                    }
                    break;
                case 33:
                    outputFile = fileManager.selectSaveFile();
                    if (outputFile != null) {
                        System.out.println("저장 위치 : " + outputFile.getAbsolutePath());
                    }
                    break;
                default:
                    System.out.println("잘못된 선택");
            }
        }
    }
}