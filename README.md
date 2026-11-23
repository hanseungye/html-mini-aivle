# 도서관리 시스템 (Frontend)

AI 표지 생성을 지원하는 도서관리 시스템 — React 19 · Vite · json-server · OpenAI GPT Image

## 시작하기

```bash
git clone <저장소 주소>
cd book-management-frontend
npm install
cp .env.example .env        # Windows: copy .env.example .env
```

터미널 2개가 필요합니다.

```bash
npm run server   # 터미널 1 — json-server  → http://localhost:3000/books
npm run dev      # 터미널 2 — React        → http://localhost:5173
```

## 작업 규칙
- 작업 전 `git pull origin main` → `git checkout -b feat/<담당>`
- 서버 통신은 `src/services/`에서만 (페이지에서 `fetch` 직접 호출 금지)
- 남의 파일은 수정하지 않고 담당자에게 요청
- 문서: `docs/` (기능명세 · 시나리오 · API · 개발 가이드)

## HTML + CSS 전환
- `@mui/material`, `@emotion/react`, `@emotion/styled` 의존성 제거
- 화면: 시맨틱 HTML 요소(`section`, `article`, `form`, `input`, `textarea`, `button`) 및 일반 CSS
- 서비스(`src/services/`)와 라우팅은 기존 방식을 유지합니다.
- 목록 카드 삭제 버튼은 원본에서 핸들러가 연결되지 않아, 기존 `deleteBook()` API로 연결했습니다.
- AI 표지 기능은 별도의 OpenAI 서버 실행과 API 키 설정이 필요합니다. `server/ai-server.mjs`를 확인하세요.

## 실행 환경 참고
- 첨부된 원본 프로젝트의 `react-router@8.5.2`는 Node.js 22.22.0 이상을 요구합니다.
- 이 변환 작업에서는 의존성 잠금 파일을 갱신했지만, 작업 환경의 패키지 설치가 완료되지 않아 `npm run build`와 `npm run lint` 실행 검증은 완료하지 못했습니다.
