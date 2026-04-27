package com.Sai.starting.Constants;

public class Utils {
    public static String promptTemplate = """
    Context Information:
    {context}
    
    Question:
    {question}
    
    Based on the context above, provide a helpful Ayurvedic remedy. 
    If the context contains Hindi or Marathi terms, please include them correctly.
    """;
}
