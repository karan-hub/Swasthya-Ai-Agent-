package com.Sai.starting.Response;

import java.util.List;

public record RemedyResponse(
        String greeting,
        String remedyTitle,
        List<DetailedRemedyCard> tips,
        String healthNote
) {}