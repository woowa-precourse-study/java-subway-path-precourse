package subway.controller;


import java.util.List;

public class OutputView {
    public static void printDistanceResult(List<String> shortestPath){

        System.out.println("## 조회 결과");
        for (String name:shortestPath){
            System.out.println("[INFO] "+name);
        }

    }
}

