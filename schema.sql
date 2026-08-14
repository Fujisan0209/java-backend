-- 学習記録データベース

CREATE DATABASE study_log;

\c study_log

CREATE TABLE records (
    id SERIAL PRIMARY KEY,
    subject VARCHAR(50),
    hours DOUBLE PRECISION,
    study_date DATE,
    memo VARCHAR(200)
);

INSERT INTO records (subject, hours, study_date, memo) VALUES
('Java', 2.5, '2026-08-01', 'Stream API復習'),
('SQL', 1.5, '2026-08-02', 'JOIN練習'),
('Java', 3.0, '2026-08-03', 'JDBC接続'),
('数学', 1.0, '2026-08-03', '線形代数'),
('SQL', 2.0, '2026-08-05', 'テーブル設計');
