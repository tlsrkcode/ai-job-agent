package com.tlsrkworks.jobagent.service.ai;

import com.tlsrkworks.jobagent.model.UserProfile;

public interface AIService {

    String generateSearchQuery(UserProfile profile);

}