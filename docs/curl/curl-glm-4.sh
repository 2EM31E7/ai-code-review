curl -X POST \
        -H "Authorization: Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiIsInNpZ25fdHlwZSI6IlNJR04ifQ.eyJhcGlfa2V5IjoiZWRmYmMxZTBiN2EwNGUyNjliZDkyOTNlYTM5MDQyNTEiLCJleHAiOjE3NjA0OTEwNDUwMDAsInRpbWVzdGFtcCI6MTc2MDQ4OTI0NTAwOX0.7mRaxYasquQYb20RAssaRpsLenHGvTjeSzHk8cmh8iU" \
        -H "Content-Type: application/json" \
        -H "User-Agent: Mozilla/4.0 (compatible; MSIE 5.0; Windows NT; DigExt)" \
        -d '{
          "model":"glm-4",
          "stream": "true",
          "messages": [
              {
                  "role": "user",
                  "content": "1+1"
              }
          ]
        }' \
  https://open.bigmodel.cn/api/paas/v4/chat/completions