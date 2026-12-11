# Feature Flags 및 점진적 배포 실습

## 1. 프로젝트 소개
Spring Boot를 이용하여 Feature Flag, A/B 테스트를 구현한 프로젝트입니다.

## 2. 개발 환경
- Java
- Spring Boot
- Spring Web
- Gradle
- STS
- GitHub

## 3. Feature Flag 구현
다음 3개의 기능을 환경 변수로 제어합니다.

| Feature Flag | 설명 |
|---|---|
| NEW_COUPON | 신규 쿠폰 기능 |
| DARK_MODE | 다크 모드 |
| NEW_PAYMENT | 신규 결제 기능 |

또한 허용된 사용자 ID를 기준으로 쿠폰 기능을 제한합니다.

## 4. A/B 테스트
- Variant A: 기존 버튼 디자인
- Variant B: 신규 버튼 디자인
- 사용자 ID 기반 해시 방식으로 Variant 할당
- 동일 사용자에게 동일 Variant 제공
- exposure 및 click 이벤트 기록
- CSV 파일을 통한 실험 로그 저장

## 5. 실행 및 테스트
- GET /flags
- GET /flags/coupon/{userId}
- GET /experiment/{userId}
- POST /experiment/{userId}/click
- POST /canary/rollout/{percentage}
- POST /canary/health/{errorRate}

## 6. 실험 결과
실제 실행을 통해 생성된 experiment.csv 파일에서 사용자별 Variant 할당 및 이벤트 기록 결과를 확인할 수 있습니다.

## 7. 결론
Feature Flag를 활용한 기능 제어와 A/B 테스트를 구현하였습니다.
