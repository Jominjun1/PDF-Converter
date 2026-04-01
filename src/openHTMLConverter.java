import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class openHTMLConverter {
    public void run(File inputFile , File outputFile, File imageFile, Scanner scanner) throws Exception {

        // 파일 읽기
        byte[] bytes = Files.readAllBytes(inputFile.toPath());
        String content = new String(bytes, StandardCharsets.UTF_8);

        if (content.startsWith("\uFEFF")) {
            content = content.substring(1);
        }

        content = content.trim();
        HtmlConverter converter = new HtmlConverter(content);
        while (true) {
            System.out.println("0. 수행 후 저장");
            System.out.println("1. JSP 문법 제거");
            System.out.println("2. head 페이지 크기 수정");
            System.out.println("3. &nbsp; -> &#160; 변환");
            System.out.println("4. 폰트 변경");
            System.out.println("5. 임시 이미지 추가");
            System.out.println("6. span 테이블  div 변경");
            System.out.println("7. 전부 수행");
            System.out.println("99. exit");
            System.out.print("선택 : ");

            int select = Integer.parseInt(scanner.nextLine());

            if (select == 99) {
                System.out.println("뒤로 이동");
                break;
            }

            System.out.println("변환 시작");
            long startTime = System.nanoTime();
            switch (select) {
                case 1:
                    converter.removeJsp();
                    break;
                case 2:
                    converter.addPageStyle();
                    break;
                case 3:
                    converter.replaceNbsp();
                    break;
                case 4:
                    converter.changeFont();
                    break;
                case 5:
                    converter.replaceImage(imageFile);
                    break;
                case 6:
                    converter.replaceDiv();
                    break;
                case 7:
                    converter
                            .removeJsp()
                            .addPageStyle()
                            .replaceNbsp()
                            .changeFont()
                            .replaceImage(imageFile)
                            .replaceDiv();
                    break;
                case 0:
                    Files.write(
                            outputFile.toPath(),
                            content.getBytes(StandardCharsets.UTF_8),
                            StandardOpenOption.CREATE,
                            StandardOpenOption.TRUNCATE_EXISTING
                    );
                    break;
            }
            content = converter.getResult();
            long endTime = System.nanoTime();
            long duration = endTime - startTime;
            double seconds = duration / 1_000_000_000.0;

            System.out.println("저장 완료 : " + outputFile.getAbsolutePath());
            System.out.println("변환 완료");
            System.out.println("걸린 시간: " + seconds + "초");
        }
    }
}