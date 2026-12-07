package com.route.assistant.dto;

public sealed interface AssistRequest
        permits LessonQuestionRequest, FeedbackDraftRequest {
}
