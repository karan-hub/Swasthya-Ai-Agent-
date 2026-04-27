package com.Sai.starting.Response;

import java.util.List;

public record DetailedRemedyCard(
        String emoji,
        String title,
        String briefAdvice,
        String detailedDescription
) {}