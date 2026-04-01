import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class itextConverter {
    public void run(File inputFile , File outputFile, File imageFile, Scanner scanner) throws Exception {

        // 파일 읽기
        byte[] bytes = Files.readAllBytes(inputFile.toPath());
        String content = new String(bytes, StandardCharsets.UTF_8);

        if (content.startsWith("\uFEFF")) {
            content = content.substring(1);
        }

        content = content.trim();

        while (true) {
            System.out.println("1. JSP 문법 제거");
            System.out.println("2. 폰트 변경");
            System.out.println("3. 임시 이미지 추가");
            System.out.println("4. 전부 수행");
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
                    content = new HtmlConverter(content).removeJsp().getResult();
                    break;
                case 2:
                    content = new HtmlConverter(content).changeFont().getResult();
                    break;
                case 3:
                    content = new HtmlConverter(content).replaceImage(imageFile).getResult();
                    break;
                case 4:
                    content = new HtmlConverter(content)
                            .removeJsp()
                            .changeFont()
                            .replaceImage(imageFile)
                            .getResult();
                    break;
                default:
                    System.out.println("잘못된 선택");
            }
            long endTime = System.nanoTime();
            long duration = endTime - startTime;
            double seconds = duration / 1_000_000_000.0;

            Files.write(
                outputFile.toPath(),
                content.getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
            );

            System.out.println("저장 완료 : " + outputFile.getAbsolutePath());

            System.out.println("변환 완료");
            System.out.println("걸린 시간: " + seconds + "초");
        }
    }
}
