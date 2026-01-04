package subway.controller;


import java.util.List;

public class OutputView {
    public static void printDistanceResult(List<String> shortestPath,int distance, int time){
        System.out.println("## 조회 결과");
        System.out.printf("""
                [INFO] ---
                [INFO] 총 거리: %dkm
                [INFO] 총 소요 시간: %d분
                [INFO] ---\n
                """,distance,time);
        for (String name:shortestPath){
            System.out.println("[INFO] "+name);
        }
        System.out.println();
    }
}

