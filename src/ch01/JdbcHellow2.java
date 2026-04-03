package ch01;

import java.sql.Connection;
import java.sql.DriverManager;

public class JdbcHellow2 {




    public static void main(String[] args) {
        // 연결정보
        String url = "jdbc:mysql://localhost:3306/shop?serverTimezone=Asia/Seoul";
        String user = System.getenv("DB_USER"); // 시스템 환경 변수에 유저이름을 넣어서 사용함
        String password = System.getenv("DB_PASSWORD");// 시스템 환경 변수에 비밀번호를 넣어서 사용함
        // 실무에서는 비밀번호나 코드를 직접 작성 쓰지 않는다.
        // 환경변수나 설정파일 사용할수 있음 (.env , application.properties, application.ymal)

        System.out.println("로컬 컴퓨터에 저장한 환경변수 이름으로 값을 확인해 보자");
        System.out.println("user: " + user);
        System.out.println("password: " + password);


        // 기본적으로 소켓통신이 있고 Http통신 데이터 베이스 통신이있다

        // 데이터 베이스용 연결
        try (Connection connection = DriverManager.getConnection(url, user, password)) {

            System.out.println("연결 성공됨");
            System.out.println("DB 제품명 : " + connection.getMetaData().getDatabaseProductName()); // 해당 데이터 베이스 이름
            System.out.println("DB 버전 : " + connection.getMetaData().getDatabaseProductVersion()); // 해당 데이터베이스 버전


        }catch (Exception e){
            System.out.println("DB랑 연결 오류 발생함");
            e.printStackTrace();
        }




    }// end of main


}
