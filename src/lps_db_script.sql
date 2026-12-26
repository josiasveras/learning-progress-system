CREATE DATABASE lps_db;
USE lps_db;

-- 0. Create the “hello_world” test table
CREATE TABLE hello_world (
	id BIGINT AUTO_INCREMENT PRIMARY KEY,
    content varchar(255) NOT NULL
);

-- 1. Create the “goals” table (with ‘start_task_id’ and “target_task_id” set to null initially)
CREATE TABLE goals (
	goal_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    goal_name VARCHAR(255) NOT NULL,
    goal_description TEXT NULL,
    goal_start_date DATE NULL,
    goal_target_date DATE NULL,
    start_task_id BIGINT NULL,  -- Optional during creation to prevent logical deadlocks
    target_task_id BIGINT NULL, -- Optional during creation to prevent logical deadlocks
    goal_status ENUM('PLANNED','IN_PROGRESS','PAUSED','COMPLETED','CANCELLED') NOT NULL DEFAULT 'PLANNED',
    goal_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 2. Create the “tasks” table (which must be linked to a goal)
CREATE TABLE tasks (
	task_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    goal_id BIGINT NOT NULL,
    task_number INT NOT NULL,
    task_title TEXT NOT NULL,
    task_description TEXT NULL,
    task_status ENUM('PLANNED','IN_PROGRESS','PAUSED','COMPLETED','CANCELLED') NOT NULL DEFAULT 'PLANNED',
    task_start_date DATETIME NULL,
    task_due_date DATETIME NULL,
    task_completed_date DATETIME NULL,
    task_difficulty ENUM('VERY_EASY','EASY','MODERATE','DIFFICULT','VERY_DIFFICULT') NOT NULL DEFAULT 'MODERATE',
    task_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    task_content_link VARCHAR(2048) NULL,
	task_note TEXT NULL,
    task_category VARCHAR(255) NULL,
    task_module INT NULL,
    task_module_content_link VARCHAR(2048) NULL,
    task_priority ENUM('HIGH', 'MEDIUM', 'LOW') NOT NULL DEFAULT 'MEDIUM',
    task_planned_pomodoros INT UNSIGNED NOT NULL DEFAULT 2,
    
    CONSTRAINT fk_tasks_goal_id  
        FOREIGN KEY (goal_id) 
        REFERENCES goals(goal_id) 
        ON DELETE CASCADE -- If a goal is deleted, its tasks are also deleted (optional)
);

-- 3. Adding the foreign keys from goals to tasks (using ALTER TABLE to avoid ordering conflicts)
ALTER TABLE goals
    ADD CONSTRAINT fk_goals_start_task_id
    FOREIGN KEY (start_task_id) 
    REFERENCES tasks(task_id) 
    ON DELETE SET NULL;

ALTER TABLE goals
    ADD CONSTRAINT fk_goals_target_task_id
    FOREIGN KEY (target_task_id) 
    REFERENCES tasks(task_id) 
    ON DELETE SET NULL;
    
-- 4. Create the “study_sessions” table
CREATE TABLE study_sessions (
	study_session_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    task_id BIGINT NOT NULL,
    study_session_date DATE NULL,
    study_session_duration_minutes INT NOT NULL,
    study_session_comprehension ENUM('VERY_LOW','LOW','AVERAGE','GOOD','VERY_GOOD') NOT NULL DEFAULT 'AVERAGE',
    study_session_difficulty ENUM('VERY_EASY','EASY','MODERATE','DIFFICULT','VERY_DIFFICULT') NOT NULL DEFAULT 'MODERATE',
    study_session_note TEXT NULL,
    study_session_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_study_sessions_task_id
        FOREIGN KEY (task_id) 
        REFERENCES tasks(task_id) 
        ON DELETE CASCADE -- If a task is deleted, its study sessions are also deleted (optional)
);

-- 5. Create the "questions", "question_options" and "answers" tables
CREATE TABLE questions (
question_id BIGINT AUTO_INCREMENT PRIMARY KEY,
question_text TEXT NOT NULL,
question_correct_answer VARCHAR(255) NOT NULL,
question_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE question_options (
question_option_id BIGINT AUTO_INCREMENT PRIMARY KEY,
question_id BIGINT NOT NULL,
question_option_value VARCHAR(255) NOT NULL,
question_option_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

CONSTRAINT fk_question_options_question_id
        FOREIGN KEY (question_id) 
        REFERENCES questions(question_id) 
		ON DELETE CASCADE -- If a question is deleted, its options are also deleted (optional)
);

CREATE TABLE answers (
answer_id  BIGINT AUTO_INCREMENT PRIMARY KEY,
question_id BIGINT NOT NULL,
answer_correct BIT NOT NULL,
answer_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 6. Create the "ire_analysis" table
CREATE TABLE ire_analysis (
ire_analysis_id BIGINT AUTO_INCREMENT PRIMARY KEY,
question_id BIGINT NOT NULL,
identify TEXT NOT NULL,
relate TEXT NOT NULL,
eliminate TEXT NOT NULL,
errorType TEXT NOT NULL,
notes TEXT NOT NULL,

CONSTRAINT fk_ire_analysis_question_id
        FOREIGN KEY (question_id) 
        REFERENCES questions(question_id) 
		ON DELETE CASCADE -- If a question is deleted, its ire analysis are also deleted (optional)
);

-- 7. Create the "users" table
CREATE TABLE users (
user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
goal_id BIGINT NOT NULL,
question_id BIGINT NOT NULL,
user_name VARCHAR(255) NOT NULL,
user_email VARCHAR(255) NOT NULL,
user_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

CONSTRAINT fk_users_goal_id  
        FOREIGN KEY (goal_id) 
        REFERENCES goals(goal_id) 
		ON DELETE CASCADE, -- If a goal is deleted, its users are also deleted (optional)
        
CONSTRAINT fk_users_question_id
        FOREIGN KEY (question_id) 
        REFERENCES questions(question_id) 
		ON DELETE CASCADE -- If a question is deleted, its users are also deleted (optional)
);

CREATE TABLE goal_weekly_targets (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    goal_id         BIGINT      NOT NULL,
    week_start_date DATE        NOT NULL,
    target_tasks    INT         NOT NULL,
    created_at      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_goal_weekly_targets_goal
        FOREIGN KEY (goal_id) REFERENCES goals (goal_id),
    CONSTRAINT uq_goal_week
        UNIQUE (goal_id, week_start_date),
    CONSTRAINT chk_goal_weekly_targets_target_tasks
        CHECK (target_tasks > 0)
);
