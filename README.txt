설계패턴 2026 텀 프로젝트 - Holub Life Game 기능 확장 및 설계 개선
Term Project 14팀 20204000 정영묵 
GitHub  : https://github.com/GreenBlue7/dp-term-project-life


1. 제출물 목록
--------------
README.txt                      제출물 및 산출물 목록, 요약, github 주소
14_정영묵_프로젝트문서.pdf           프로젝트 문서 (요약, 유스케이스, 설계 개선과 기능 확장의 대안 비교,
                                UML, 테스트 수행 내역, GitHub 활용 요약)
14_정영묵_발표자료.pdf              최종 발표 자료
14_정영묵_영상.mp4                 설계, 구현, 테스트 설명과 기존/신규 기능 시연 영상
src/                            전체 소스 코드 (원본 Holub Life v1.02 + 변경분)
test/                           JUnit 테스트 코드 (9개 클래스, 35개 테스트)
bin/classes/                    실행 파일 (컴파일된 class 파일)
bin/test-classes/               컴파일된 테스트 class 파일
data/                           시연용 패턴 파일 (.life): Glider, The Glider Gun, Pulsar, R-Pentomino
docs/                           테스트 결과 스크린샷 (결함 수정 전 실패 화면 등)
pom.xml                         Maven 빌드 설정 (Java 21, JUnit 6.1.3)
ORIG_README.TXT                 원본 v1.02의 README (버전 이력)

2. 실행과 테스트 (JDK 21 이상)
------------------------------
실행  : java -cp bin/classes com.holub.life.Life
테스트: mvn test
IntelliJ/Eclipse에서는 pom.xml을 Maven 프로젝트로 열고 com.holub.life.Life를 실행한다.

