.class public Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/cloudpan189/action/IAppLogin;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;,
        Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;,
        Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppSessionResp;,
        Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AccessTokenResp;
    }
.end annotation


# instance fields
.field private final gson:Lcom/google/gson/Gson;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/gson/Gson;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl;->gson:Lcom/google/gson/Gson;

    .line 10
    .line 11
    return-void
.end method

.method private static getAppLoginParams()Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;
    .locals 6

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Content-Type"

    .line 7
    .line 8
    const-string v2, "application/x-www-form-urlencoded"

    .line 9
    .line 10
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/4 v2, 0x5

    .line 22
    new-array v2, v2, [Ljava/lang/Object;

    .line 23
    .line 24
    const-string v3, "https://cloud.189.cn"

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    aput-object v3, v2, v4

    .line 28
    .line 29
    const-string v3, "8025431004"

    .line 30
    .line 31
    const/4 v4, 0x1

    .line 32
    aput-object v3, v2, v4

    .line 33
    .line 34
    const-string v3, "10020"

    .line 35
    .line 36
    const/4 v5, 0x2

    .line 37
    aput-object v3, v2, v5

    .line 38
    .line 39
    const-string v3, "https://m.cloud.189.cn/zhuanti/2020/loginErrorPc/index.html"

    .line 40
    .line 41
    const/4 v5, 0x3

    .line 42
    aput-object v3, v2, v5

    .line 43
    .line 44
    const/4 v3, 0x4

    .line 45
    aput-object v1, v2, v3

    .line 46
    .line 47
    const-string v1, "%s/unifyLoginForPC.action?appId=%s&clientType=%s&returnURL=%s&timeStamp=%d"

    .line 48
    .line 49
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {}, Lcom/auraudio/cloudpan189/util/Api;->getInstance()Lcom/auraudio/cloudpan189/util/Api;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const-string v3, ""

    .line 58
    .line 59
    invoke-virtual {v2, v1, v0, v3}, Lcom/auraudio/cloudpan189/util/Api;->sendHttpGet(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    new-instance v1, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v2, "unifyLoginForPC content:"

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const-string v2, "###"

    .line 81
    .line 82
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_0

    .line 90
    .line 91
    const/4 v0, 0x0

    .line 92
    return-object v0

    .line 93
    :cond_0
    new-instance v1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;

    .line 94
    .line 95
    invoke-direct {v1}, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;-><init>()V

    .line 96
    .line 97
    .line 98
    const-string v2, "captchaToken\' value=\'(.+?)\'"

    .line 99
    .line 100
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_1

    .line 113
    .line 114
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    iput-object v2, v1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->captchaToken:Ljava/lang/String;

    .line 119
    .line 120
    :cond_1
    const-string v2, "lt = \"(.+?)\""

    .line 121
    .line 122
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_2

    .line 135
    .line 136
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    iput-object v2, v1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->lt:Ljava/lang/String;

    .line 141
    .line 142
    :cond_2
    const-string v2, "returnUrl = \'(.+?)\'"

    .line 143
    .line 144
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    if-eqz v3, :cond_3

    .line 157
    .line 158
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    iput-object v2, v1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->returnUrl:Ljava/lang/String;

    .line 163
    .line 164
    :cond_3
    const-string v2, "paramId = \"(.+?)\""

    .line 165
    .line 166
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    if-eqz v3, :cond_4

    .line 179
    .line 180
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    iput-object v2, v1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->paramId:Ljava/lang/String;

    .line 185
    .line 186
    :cond_4
    const-string v2, "reqId = \"(.+?)\""

    .line 187
    .line 188
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    if-eqz v3, :cond_5

    .line 201
    .line 202
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    iput-object v2, v1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->reqId:Ljava/lang/String;

    .line 207
    .line 208
    :cond_5
    const-string v2, "j_rsaKey\" value=\"(.+?)\""

    .line 209
    .line 210
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    if-eqz v2, :cond_6

    .line 223
    .line 224
    invoke-virtual {v0, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    iput-object v0, v1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->jRsaKey:Ljava/lang/String;

    .line 229
    .line 230
    :cond_6
    return-object v1
.end method


# virtual methods
.method public login(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;
    .locals 8

    .line 4
    const-string v0, "{RSA}"

    const-string v1, ""

    instance-of v2, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;

    if-eqz v2, :cond_6

    .line 5
    new-instance v2, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;

    invoke-direct {v2}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;-><init>()V

    .line 6
    check-cast p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;

    .line 7
    iget-object v3, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->jRsaKey:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setRsaPublicKey(Ljava/lang/String;)V

    .line 8
    :try_start_0
    iget-object v3, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->jRsaKey:Ljava/lang/String;

    invoke-static {v3, p2}, Lcom/auraudio/cloudpan189/util/RSAUtil;->encrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 9
    iget-object v3, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->jRsaKey:Ljava/lang/String;

    invoke-static {v3, p3}, Lcom/auraudio/cloudpan189/util/RSAUtil;->encrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    .line 10
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, Lcom/auraudio/cloudpan189/util/ByteUtil;->b64toHex(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 11
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p3}, Lcom/auraudio/cloudpan189/util/ByteUtil;->b64toHex(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "userName:"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ",len:"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v4

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "###"

    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "pwd:"

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 15
    const-string v3, "Content-Type"

    const-string v5, "application/x-www-form-urlencoded"

    invoke-interface {v0, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    const-string v3, "Referer"

    const-string v5, "https://open.e.189.cn/api/logbox/oauth2/unifyAccountLogin.do"

    invoke-interface {v0, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "LT="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->lt:Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v5, "Cookie"

    invoke-interface {v0, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    const-string v3, "X-Requested-With"

    const-string v5, "XMLHttpRequest"

    invoke-interface {v0, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    const-string v3, "REQID"

    iget-object v5, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->reqId:Ljava/lang/String;

    invoke-interface {v0, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    const-string v3, "lt"

    iget-object v5, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->lt:Ljava/lang/String;

    invoke-interface {v0, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 22
    const-string v5, "appKey"

    const-string v6, "8025431004"

    invoke-interface {v3, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    const-string v5, "accountType"

    const-string v6, "02"

    invoke-interface {v3, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    const-string v5, "userName"

    invoke-interface {v3, v5, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    const-string p2, "password"

    invoke-interface {v3, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    const-string p2, "validateCode"

    invoke-interface {v3, p2, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    const-string p2, "captchaToken"

    iget-object p3, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->captchaToken:Ljava/lang/String;

    invoke-interface {v3, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    const-string p2, "returnUrl"

    iget-object p3, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->returnUrl:Ljava/lang/String;

    invoke-interface {v3, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    const-string p2, "mailSuffix"

    const-string p3, "@189.cn"

    invoke-interface {v3, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    const-string p2, "dynamicCheck"

    const-string p3, "FALSE"

    invoke-interface {v3, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    const-string p2, "clientType"

    const-string p3, "10020"

    invoke-interface {v3, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    const-string p2, "cb_SaveName"

    const-string p3, "1"

    invoke-interface {v3, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    const-string p2, "isOauth2"

    const-string p4, "false"

    invoke-interface {v3, p2, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    const-string p2, "state"

    invoke-interface {v3, p2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    const-string p2, "paramId"

    iget-object p4, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->paramId:Ljava/lang/String;

    invoke-interface {v3, p2, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    iget-object p2, p0, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl;->gson:Lcom/google/gson/Gson;

    invoke-virtual {p2, v3}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const-string p4, "formData"

    invoke-static {p4, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    invoke-static {}, Lcom/auraudio/cloudpan189/util/Api;->getInstance()Lcom/auraudio/cloudpan189/util/Api;

    move-result-object p2

    const-string p4, "https://open.e.189.cn/api/logbox/oauth2/loginSubmit.do"

    invoke-virtual {p2, p4, v0, v3}, Lcom/auraudio/cloudpan189/util/Api;->sendHttpPost(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p2

    .line 38
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "loginSubmit resp:"

    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {v4, p4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    iget-object p4, p0, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl;->gson:Lcom/google/gson/Gson;

    const-class v0, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;

    invoke-virtual {p4, p2, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;

    if-nez p2, :cond_0

    .line 40
    const-string p1, "failed"

    invoke-virtual {v2, p1}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setMsg(Ljava/lang/String;)V

    return-object v2

    .line 41
    :cond_0
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "loginResult:"

    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {v4, p4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 42
    invoke-static {p2}, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;->access$000(Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;)I

    move-result p4

    if-nez p4, :cond_4

    invoke-static {p2}, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;->access$100(Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;)Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p4

    if-eqz p4, :cond_1

    goto/16 :goto_0

    .line 43
    :cond_1
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 44
    const-string p4, "application/json;charset=UTF-8"

    const-string v0, "Accept"

    invoke-interface {p1, v0, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    invoke-static {p2}, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;->access$100(Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 p4, 0x4

    new-array p4, p4, [Ljava/lang/Object;

    const-string v3, "TELEMAC"

    const/4 v5, 0x0

    aput-object v3, p4, v5

    const-string v3, "1.0.0"

    const/4 v5, 0x1

    aput-object v3, p4, v5

    const-string v3, "web_cloud.189.cn"

    const/4 v5, 0x2

    aput-object v3, p4, v5

    const/4 v3, 0x3

    aput-object p2, p4, v3

    const-string p2, "clientType=%s&version=%s&channelId=%s&redirectURL=%s"

    invoke-static {p2, p4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    .line 46
    invoke-static {}, Lcom/auraudio/cloudpan189/util/Api;->getInstance()Lcom/auraudio/cloudpan189/util/Api;

    move-result-object p4

    const-string v3, "https://api.cloud.189.cn/getSessionForPC.action"

    invoke-virtual {p4, v3, p1, p2}, Lcom/auraudio/cloudpan189/util/Api;->sendHttpGet(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 47
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "resp:"

    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {v1, p4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 48
    iget-object p4, p0, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl;->gson:Lcom/google/gson/Gson;

    const-class v5, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppSessionResp;

    invoke-virtual {p4, p2, v5}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppSessionResp;

    if-nez p2, :cond_2

    .line 49
    const-string p1, "session is null"

    invoke-virtual {v2, p1}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setMsg(Ljava/lang/String;)V

    return-object v2

    .line 50
    :cond_2
    iget-object p4, p2, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppSessionResp;->sessionKey:Ljava/lang/String;

    invoke-virtual {v2, p4}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setSessionKey(Ljava/lang/String;)V

    .line 51
    iget-object p4, p2, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppSessionResp;->sessionSecret:Ljava/lang/String;

    invoke-virtual {v2, p4}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setSessionSecret(Ljava/lang/String;)V

    .line 52
    iget-object p4, p2, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppSessionResp;->familySessionKey:Ljava/lang/String;

    invoke-virtual {v2, p4}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setFamilySessionKey(Ljava/lang/String;)V

    .line 53
    iget-object p4, p2, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppSessionResp;->familySessionSecret:Ljava/lang/String;

    invoke-virtual {v2, p4}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setFamilySessionSecret(Ljava/lang/String;)V

    .line 54
    iget-object p4, p2, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppSessionResp;->accessToken:Ljava/lang/String;

    invoke-virtual {v2, p4}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setAccessToken(Ljava/lang/String;)V

    .line 55
    iget-object p4, p2, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppSessionResp;->refreshToken:Ljava/lang/String;

    invoke-virtual {v2, p4}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setRefreshToken(Ljava/lang/String;)V

    .line 56
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-virtual {p4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    .line 57
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "sessionKey="

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p2, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppSessionResp;->sessionKey:Ljava/lang/String;

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 58
    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 59
    const-string v6, "Timestamp"

    invoke-interface {v5, v6, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    const-string v7, "sessionKey"

    iget-object p2, p2, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppSessionResp;->sessionKey:Ljava/lang/String;

    invoke-interface {v5, v7, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    const-string p2, "AppKey"

    const-string v7, "601102120"

    invoke-interface {v5, p2, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    invoke-static {v5}, Lcom/auraudio/cloudpan189/util/SignUtil;->md5sign(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v5

    .line 63
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 64
    invoke-interface {p1, p2, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    const-string p2, "Signature"

    invoke-interface {p1, p2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    const-string p2, "Sign-Type"

    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    const-string p2, "application/json"

    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    invoke-interface {p1, v6, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    invoke-static {}, Lcom/auraudio/cloudpan189/util/Api;->getInstance()Lcom/auraudio/cloudpan189/util/Api;

    move-result-object p2

    const-string p3, "https://api.cloud.189.cn/open/oauth2/getAccessTokenBySsKey.action"

    invoke-virtual {p2, p3, p1, v1}, Lcom/auraudio/cloudpan189/util/Api;->sendHttpGet(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 70
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v4, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 71
    iget-object p2, p0, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl;->gson:Lcom/google/gson/Gson;

    const-class p3, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AccessTokenResp;

    invoke-virtual {p2, p1, p3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AccessTokenResp;

    if-nez p1, :cond_3

    .line 72
    const-string p1, "accessToken is null"

    invoke-virtual {v2, p1}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setMsg(Ljava/lang/String;)V

    return-object v2

    .line 73
    :cond_3
    iget-wide p2, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AccessTokenResp;->expiresIn:J

    invoke-virtual {v2, p2, p3}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setSskAccessTokenExpiresIn(J)V

    .line 74
    iget-object p1, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AccessTokenResp;->accessToken:Ljava/lang/String;

    invoke-virtual {v2, p1}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setSskAccessToken(Ljava/lang/String;)V

    return-object v2

    .line 75
    :cond_4
    :goto_0
    invoke-static {p2}, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;->access$200(Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {v2, p3}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setMsg(Ljava/lang/String;)V

    .line 76
    invoke-static {p2}, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;->access$000(Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$LoginResult;)I

    move-result p2

    const/4 p3, -0x2

    if-ne p2, p3, :cond_5

    .line 77
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "https://open.e.189.cn/api/logbox/oauth2/picCaptcha.do?token="

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p3, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->captchaToken:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "&REQID="

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p3, p1, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;->reqId:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "&rnd="

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2, p2}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setValidateCodeImgUrl(Ljava/lang/String;)V

    .line 78
    invoke-virtual {v2, p1}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setLoginParams(Ljava/lang/Object;)V

    :cond_5
    return-object v2

    :catch_0
    move-exception p1

    .line 79
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 80
    invoke-virtual {v2, v1}, Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;->setMsg(Ljava/lang/String;)V

    return-object v2

    :cond_6
    const/4 p1, 0x0

    return-object p1
.end method

.method public login(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl;->getAppLoginParams()Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl$AppLoginParams;

    move-result-object v0

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "loginParams:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "###"

    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    const-string v1, ""

    invoke-virtual {p0, v0, p1, p2, v1}, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl;->login(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;

    move-result-object p1

    return-object p1
.end method
