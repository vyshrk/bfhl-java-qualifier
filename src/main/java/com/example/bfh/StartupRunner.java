package com.example.bfh;

import com.example.bfh.dto.GenerateWebhookRequest;
import com.example.bfh.dto.GenerateWebhookResponse;
import com.example.bfh.service.BfhClient;
import com.example.bfh.service.SqlSolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements ApplicationRunner {
    private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);

    private final AppProperties props;
    private final BfhClient client;
    private final SqlSolver solver;

    public StartupRunner(AppProperties props, BfhClient client, SqlSolver solver) {
        this.props = props;
        this.client = client;
        this.solver = solver;
    }

    @Override
    public void run(ApplicationArguments args) {
        log.info("Starting BFH Qualifier automation...");

        // 1) Generate webhook + token
        GenerateWebhookRequest req = new GenerateWebhookRequest(props.getName(), props.getRegNo(), props.getEmail());
        GenerateWebhookResponse resp = client.generateWebhook(req);
        if (resp == null) {
            log.error("Failed to generate webhook; exiting.");
            return;
        }

        // 2) Decide which question URL applies and produce SQL
        String questionUrl = solver.chooseQuestionUrl(props.getRegNo());
        String finalSql = solver.solveSql(questionUrl);

        // 3) Submit final query with JWT
        String submissionResult = client.submitFinalQuery(resp.getWebhook(), resp.getAccessToken(), finalSql);
        log.info("Submission response: {}", submissionResult);
        log.info("Done.");
    }
}
