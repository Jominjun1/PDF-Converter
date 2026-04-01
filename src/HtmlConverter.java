import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HtmlConverter {

    private String content;
    static Pattern JSP_PATTERN = Pattern.compile("<%[\\s\\S]*?%>");

    public HtmlConverter(String content){
        this.content=content;
    }
    public String getResult() {
        return content;
    }
    // JSP 지우기 메소드
    public HtmlConverter removeJsp(){
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM-dd"));
        Matcher matcher = JSP_PATTERN.matcher(content);
        StringBuffer sb = new StringBuffer();
        while(matcher.find()){
            String jsp = matcher.group();
            if(jsp.contains("imgPath")){
                matcher.appendReplacement(sb,"");
            }else{
                matcher.appendReplacement(sb, "test " + now);
            }
        }
        matcher.appendTail(sb);
        content =sb.toString();
        int idx = content.toLowerCase().indexOf("<!doctype");
        if(idx == -1) idx=content.toLowerCase().indexOf("<html");
        if(idx >0) content = content.substring(idx);

        return this;
    }
    // 폰트 교체 메소드
    public HtmlConverter changeFont(){
        String fonts = "font-family: '맑은 고딕','굴림',gulim,sans-serif;";
        content = content.replaceFirst("(?i)<body[^>]*>" , "<body style=\"" + fonts + "\">");
        return this;
    }
    // 띠어쓰기 교체 메소드
    public HtmlConverter replaceNbsp( ){
        content = content.replace("&nbsp;" , "&#160;").replace("&lt;" , "&#60;").replace("&gt;","&#62;");
        return this;
    }
    // 페이지 설정 (A4 , margin:32px)
    public HtmlConverter addPageStyle(){
        String styleTag = "<style>\n" + "@page{ size:A4; margin:32px;}\n" + "table{ -fs-table-paginate: paginate; }\n" + "</style>\n";
        content = content.replaceFirst("</head>" , styleTag + "</head>");
        return this;
    }
    // 이미지 경로 변경
    public HtmlConverter replaceImage(File imageFile){
        if(imageFile == null) return this;
        String path = imageFile.getAbsolutePath().replace("\\" , "/");
        content = content.replaceAll("(?i)(<img[^>]*src\\s*=\\s*\")[^\"]*(\")", "$1" + path + "$2");
        return this;
    }
    // span 태그 div로 변환
    public HtmlConverter replaceDiv() {
        content = content.replaceAll("<span\\s+style=\"page-break-before:always;\"\\s*/?>",
                "<div style=\"page-break-before:always;\"></div>"
        );
        return this;
    }
}
