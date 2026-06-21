package com.scamalert;

public class ScamDetector {

	public static int calculateRiskScore(String text){

	    text = text.toLowerCase();

	    int score = 0;

	    if(text.contains("winner")) score += 20;
	    if(text.contains("lottery")) score += 20;
	    if(text.contains("otp")) score += 25;
	    if(text.contains("bank")) score += 20;
	    if(text.contains("click")) score += 15;
	    if(text.contains("urgent")) score += 20;
	    if(text.contains("verify")) score += 15;
	    if(text.contains("http://") || text.contains("https://"))
	        score += 20;

	    return score;
	}
	public static String detectScam(String text){

	    int score = calculateRiskScore(text);

	    if(score >= 50)
	        return "🚨 HIGH RISK SCAM";

	    else if(score >= 20)
	        return "⚠ SUSPICIOUS MESSAGE";

	    else
	        return "✅ SAFE MESSAGE";
	}
	}