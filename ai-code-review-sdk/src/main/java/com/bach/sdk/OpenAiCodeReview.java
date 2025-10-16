package com.bach.sdk;

import com.alibaba.fastjson2.JSON;
import com.bach.sdk.domain.model.ChatCompletionRequest;
import com.bach.sdk.domain.model.ChatCompletionSyncResponse;
import com.bach.sdk.domain.model.Message;
import com.bach.sdk.domain.model.Model;
import com.bach.sdk.domain.service.impl.OpenAiCodeReviewService;
import com.bach.sdk.infrastructure.ai.IAI;
import com.bach.sdk.infrastructure.ai.impl.ChatGLM;
import com.bach.sdk.infrastructure.git.GitCommand;
import com.bach.sdk.infrastructure.wechat.WeChat;
import com.bach.sdk.types.utils.BearerTokenUtils;
import com.bach.sdk.types.utils.WXAccessTokenUtils;
import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.transport.UsernamePasswordCredentialsProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Random;
import java.util.Scanner;
import java.util.logging.SimpleFormatter;

/**
 * @Author: Bach912
 * @Descriptio.n: TODO
 * @DateTime: 2025/10/14 11:01
 **/
public class OpenAiCodeReview {

    private static final Logger logger = LoggerFactory.getLogger(OpenAiCodeReview.class);

    // 配置配置
    private String weixin_appid = "wx57fbe7c4420024fd";
    private String weixin_secret = "3a4ebdd5ce9f593a40e7621e3b8ff436";
    private String weixin_touser = "ojr3r1-JwSvXpQqh7ZdLkKDg5fko";
    private String weixin_template_id = "4Eyo41GKr_rZd9SH7hUeQdKEN5W43Bq9nzrgW5NyuW4";

    // ChatGLM 配置
    private String chatglm_apiHost = "https://open.bigmodel.cn/api/paas/v4/chat/completions";
    private String chatglm_apiKeySecret = "";

    // Github 配置
    private String github_review_log_uri;
    private String github_token;

    // 工程配置 - 自动获取
    private String github_project;
    private String github_branch;
    private String github_author;

    public static void main(String[] args) throws Exception {
        GitCommand gitCommand = new GitCommand(
                getEnv("GITHUB_REVIEW_LOG_URI"),
                getEnv("GITHUB_TOKEN"),
                getEnv("COMMIT_PROJECT"),
                getEnv("COMMIT_BRANCH"),
                getEnv("COMMIT_AUTHOR"),
                getEnv("COMMIT_MESSAGE")
        );

        /**
         * 项目：{{repo_name.DATA}} 分支：{{branch_name.DATA}} 作者：{{commit_author.DATA}} 说明：{{commit_message.DATA}}
         */
        WeChat weiXin = new WeChat(
                getEnv("WEIXIN_APPID"),
                getEnv("WEIXIN_SECRET"),
                getEnv("WEIXIN_TOUSER"),
                getEnv("WEIXIN_TEMPLATE_ID")
        );



        IAI openAI = new ChatGLM(getEnv("CHATGLM_APIHOST"), getEnv("CHATGLM_APIKEYSECRET"));

        OpenAiCodeReviewService openAiCodeReviewService = new OpenAiCodeReviewService(gitCommand, openAI, weiXin);
        openAiCodeReviewService.exec();

        logger.info("openai-code-review done!");
    }

    private static String getEnv(String key) {
        String value = System.getenv(key);
        if (null == value || value.isEmpty()) {
            throw new RuntimeException("value is null");
        }
        return value;
    }
}
