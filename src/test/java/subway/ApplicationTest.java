package subway;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final String LINE_SEPARATOR = System.lineSeparator();

    @Test
    void 최단거리_기능_정상_테스트() {
        assertSimpleTest(() -> {
            run("1","1","교대역","양재역","Q");
            assertThat(output()).contains("[INFO] 총 거리: 4km","[INFO] 총 소요 시간: 11분",
                    "[INFO] 교대역"+ LINE_SEPARATOR + "[INFO] 강남역","[INFO] 양재역");
        });
    }

    @Test
    void 최단시간_기능_정상_테스트() {
        assertSimpleTest(() -> {
            run("1","2","교대역","양재역","Q");
            assertThat(output()).contains("## 조회 결과");
        });
    }

    @Test
    void 기능입력_예외_테스트() {
        assertSimpleTest(() -> {
            runException("a");
            assertThat(output()).contains("[ERROR] 올바르지 않은 입력입니다.");
        });
    }

    @Test
    void 두번째_기능입력_예외_테스트() {
        assertSimpleTest(() -> {
            runException("1","a");
            assertThat(output()).contains("[ERROR] 올바르지 않은 입력입니다.");
        });
    }

    @Test
    void 출발역과_도착역_동일_예외_테스트() {
        assertSimpleTest(() -> {
            runException("1","1","양재역","양재역","B","Q");
            assertThat(output()).contains("[ERROR] 출발역과 도착역이 동일합니다.");
        });
    }

    @Test
    void 존재하지않은_역_예외_테스트() {
        assertSimpleTest(() -> {
            runException("1","1","짱수역","B","Q");
            assertThat(output()).contains("[ERROR] 등록되지 않은 역입니다.");
        });
    }

//    @Test
//    void 연결되지않은_역_예외_테스트() {
//        // 초기 설정 필요
////        stationGroup.addStation(new Station("짱구역"));
////        lineGroup.addLine(new Line("짱구선"));
//        assertSimpleTest(() -> {
//            runException("1","1","강남역","짱구역","Q");
//            assertThat(output()).contains("[ERROR] 출발역과 도착역이 연결되어 있지 않습니다.");
//        });
//    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

}