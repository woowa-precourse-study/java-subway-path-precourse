package subway.controller;

import camp.nextstep.edu.missionutils.Console;
import subway.exception.Validator;

import java.util.List;
import java.util.NoSuchElementException;
//import java.util.Scanner;

public class InputView {
//    private final static Scanner scanner = new Scanner(System.in);

    public String readMessage() {
        System.out.println("""
                ## 메인 화면
                1. 경로 조회
                Q. 종료
                
                ## 원하는 기능을 선택하세요.
                """);
        String input = readInput(List.of(
                Validator::validateNotBlank,
                Validator::validateFunction
        ));
        return input;
    }

    public String readChoice() {
        System.out.println("""
                ## 경로 기준
                1. 최단 거리
                2. 최소 시간
                B. 돌아가기
                
                ## 원하는 기능을 선택하세요.
                """);
        String input = readInput(List.of(
                Validator::validateNotBlank,
                Validator::validateChoice
        ));
        return input;
    }

    public String readStartStation() {
        System.out.println("## 출발역을 입력하세요.");
        String input = readInput(List.of(
                Validator::validateNotBlank
        ));
        return input;
    }

    public String readEndStation() {
        System.out.println("## 도착역을 입력하세요.");
        String input = readInput(List.of(
                Validator::validateNotBlank
        ));
        return input;
    }


    private String readInput(List<Validator> validators) {
        try{
            String input = Console.readLine().trim();
//            String input = scanner.next().trim();
            for (Validator v : validators) {
                v.validate(input);
            }
            return input;
        } catch(NoSuchElementException e){
            throw new IllegalArgumentException("입력이 비어있습니다.");
        }

    }
}
