package com.claims.agent.service;
import com.claims.agent.model.ExtractedFields;
import com.claims.agent.util.RegexUtil;
import org.springframework.stereotype.Service;

@Service
public class ExtractionService {
    public ExtractedFields extract(String text) {
        ExtractedFields f = new ExtractedFields();
        f.setPolicyNumber(RegexUtil.find(text, "POLICY NUMBER"));
        f.setPolicyHolderName(RegexUtil.find(text, "NAME OF INSURED"));
        f.setClaimType(RegexUtil.find(text, "LINE OF BUSINESS"));
        f.setDescription(RegexUtil.find(text, "DESCRIPTION OF ACCIDENT"));
        f.setLocation(RegexUtil.find(text, "LOCATION OF LOSS"));
        f.setIncidentDate(RegexUtil.find(text, "DATE OF LOSS"));
        f.setEstimatedDamage(RegexUtil.findAmount(text));
        f.setAttachments(text.contains("ACORD"));
        return f;
    }
}
