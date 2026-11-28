.class public Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final BASE_URI:Ljava/lang/String;

.field private static final ClientInfoDAC:Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;

.field private static final DEFAULT_BUFFER_SIZE:I = 0x1000

.field private static final DOWNLOAD_IMAGE_URL:Ljava/lang/String;

.field private static final EOF:I = -0x1

.field public static final ERR_BAD_TOKEN:I = -0x5

.field public static final ERR_IIEGAL_REQUEST:I = -0x8

.field public static final ERR_INVALID_PARAM:I = -0x1

.field public static final ERR_PWD_INCORRECT:I = -0x2

.field public static final ERR_SERVER_ERROR:I = -0x9

.field public static final ERR_SUCCESS:I = 0x0

.field public static final ERR_USER_ALREADY_ACTIVATE:I = -0x7

.field public static final ERR_USER_ALREADY_EXIST:I = -0xa

.field public static final ERR_USER_NOT_ACTIVATE:I = -0x4

.field public static final ERR_USER_NOT_EXIST:I = -0x3

.field public static final ERR_VALIDATE_CODE_NOT_CORRECT:I = -0x6

.field private static final FORGET_PWD_URL:Ljava/lang/String;

.field private static final GET_BASEINFO_URI:Ljava/lang/String;

.field private static final ISACTIVATE_URL:Ljava/lang/String;

.field private static final LOGIN2_URI:Ljava/lang/String;

.field private static final LOGIN_URI:Ljava/lang/String;

.field private static final LOGOUT_URL:Ljava/lang/String;

.field private static final QUERY_USER_URI:Ljava/lang/String;

.field private static final REGISTER2_URI:Ljava/lang/String;

.field private static final REGISTER3_URI:Ljava/lang/String;

.field public static final REQUEST_DATA_TYPE_ALL:I = 0x1

.field public static final REQUEST_DATA_TYPE_BASE_INFO:I = 0x2

.field public static final REQUEST_DATA_TYPE_STATISTICAL:I = 0x3

.field private static final SENDMAIL_AGAIN:Ljava/lang/String;

.field public static final TAG:Ljava/lang/String; = "TestHibyServerApi"

.field private static final THIRDPARTY_LOGIN_URI:Ljava/lang/String;

.field private static final UPDATE_P_URI:Ljava/lang/String;

.field private static final UPLOAD_URL:Ljava/lang/String;

.field private static final USB_URI:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->auraudioServerUrlV3()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->BASE_URI:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, "/register2"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->REGISTER2_URI:Ljava/lang/String;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, "/register3"

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->REGISTER3_URI:Ljava/lang/String;

    .line 44
    .line 45
    new-instance v1, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v2, "/login/%s/%s"

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->LOGIN_URI:Ljava/lang/String;

    .line 63
    .line 64
    new-instance v1, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v2, "/login2"

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->LOGIN2_URI:Ljava/lang/String;

    .line 82
    .line 83
    new-instance v1, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v2, "/getinfo/%s/%s/%s"

    .line 92
    .line 93
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->GET_BASEINFO_URI:Ljava/lang/String;

    .line 101
    .line 102
    new-instance v1, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v2, "/updatebaseinfo/p/%s/%s"

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->UPDATE_P_URI:Ljava/lang/String;

    .line 120
    .line 121
    new-instance v1, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v2, "/query?email=%s"

    .line 130
    .line 131
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->QUERY_USER_URI:Ljava/lang/String;

    .line 139
    .line 140
    new-instance v1, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string v2, "/resendemail/validate?email=%s"

    .line 149
    .line 150
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->SENDMAIL_AGAIN:Ljava/lang/String;

    .line 158
    .line 159
    new-instance v1, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    const-string v2, "/logout/%s/%s"

    .line 168
    .line 169
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->LOGOUT_URL:Ljava/lang/String;

    .line 177
    .line 178
    new-instance v1, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string v2, "/upload/usercover"

    .line 187
    .line 188
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->UPLOAD_URL:Ljava/lang/String;

    .line 196
    .line 197
    new-instance v1, Ljava/lang/StringBuilder;

    .line 198
    .line 199
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    const-string v2, "/query?usercover=%s&token=%s"

    .line 206
    .line 207
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->DOWNLOAD_IMAGE_URL:Ljava/lang/String;

    .line 215
    .line 216
    new-instance v1, Ljava/lang/StringBuilder;

    .line 217
    .line 218
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string v2, "/forgot_pwd?email=%s"

    .line 225
    .line 226
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->FORGET_PWD_URL:Ljava/lang/String;

    .line 234
    .line 235
    new-instance v1, Ljava/lang/StringBuilder;

    .line 236
    .line 237
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    const-string v2, "/query?isactivate=%s"

    .line 244
    .line 245
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->ISACTIVATE_URL:Ljava/lang/String;

    .line 253
    .line 254
    new-instance v1, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    const-string v2, "/updatebaseinfo/p/"

    .line 263
    .line 264
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    sput-object v1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->USB_URI:Ljava/lang/String;

    .line 272
    .line 273
    new-instance v1, Ljava/lang/StringBuilder;

    .line 274
    .line 275
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    const-string v0, "/thirdparty/login"

    .line 282
    .line 283
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    sput-object v0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->THIRDPARTY_LOGIN_URI:Ljava/lang/String;

    .line 291
    .line 292
    const/4 v0, 0x0

    .line 293
    sput-object v0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->ClientInfoDAC:Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;

    .line 294
    .line 295
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static Logout(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;LG2/o$b;LG2/o$a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->LOGOUT_URL:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aput-object p1, v0, v1

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    aput-object p2, v0, p1

    .line 11
    .line 12
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getRequestQueue()LG2/n;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    new-instance p1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$7;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    move-object v1, p1

    .line 25
    move-object v5, p3

    .line 26
    move-object v6, p4

    .line 27
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$7;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, LG2/n;->a(LG2/m;)LG2/m;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public static UploadImage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 10

    .line 1
    const-string v0, "TestHibyServerApi"

    .line 2
    .line 3
    const-string v1, "usercover"

    .line 4
    .line 5
    new-instance v2, Lcom/auraudio/music/smartplayer/utils/MyHttpClient;

    .line 6
    .line 7
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/utils/MyHttpClient;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v3, Lorg/apache/http/protocol/BasicHttpContext;

    .line 11
    .line 12
    invoke-direct {v3}, Lorg/apache/http/protocol/BasicHttpContext;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v4, Lorg/apache/http/client/methods/HttpPost;

    .line 16
    .line 17
    sget-object v5, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->UPLOAD_URL:Ljava/lang/String;

    .line 18
    .line 19
    invoke-direct {v4, v5}, Lorg/apache/http/client/methods/HttpPost;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    :try_start_0
    new-instance v6, Lorg/apache/http/entity/mime/MultipartEntity;

    .line 24
    .line 25
    sget-object v7, Lorg/apache/http/entity/mime/HttpMultipartMode;->BROWSER_COMPATIBLE:Lorg/apache/http/entity/mime/HttpMultipartMode;

    .line 26
    .line 27
    invoke-direct {v6, v7}, Lorg/apache/http/entity/mime/MultipartEntity;-><init>(Lorg/apache/http/entity/mime/HttpMultipartMode;)V

    .line 28
    .line 29
    .line 30
    new-instance v7, Ljava/util/ArrayList;

    .line 31
    .line 32
    const/4 v8, 0x2

    .line 33
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 34
    .line 35
    .line 36
    new-instance v8, Lorg/apache/http/message/BasicNameValuePair;

    .line 37
    .line 38
    invoke-direct {v8, v1, p0}, Lorg/apache/http/message/BasicNameValuePair;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    new-instance p0, Lorg/apache/http/message/BasicNameValuePair;

    .line 45
    .line 46
    const-string v8, "email"

    .line 47
    .line 48
    invoke-direct {p0, v8, p1}, Lorg/apache/http/message/BasicNameValuePair;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v7, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    new-instance p0, Lorg/apache/http/message/BasicNameValuePair;

    .line 55
    .line 56
    const-string p1, "token"

    .line 57
    .line 58
    invoke-direct {p0, p1, p2}, Lorg/apache/http/message/BasicNameValuePair;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v7, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x0

    .line 65
    :goto_0
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-ge p0, p1, :cond_1

    .line 70
    .line 71
    invoke-interface {v7, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Lorg/apache/http/NameValuePair;

    .line 76
    .line 77
    invoke-interface {p1}, Lorg/apache/http/NameValuePair;->getName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_0

    .line 86
    .line 87
    invoke-interface {v7, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Lorg/apache/http/NameValuePair;

    .line 92
    .line 93
    invoke-interface {p1}, Lorg/apache/http/NameValuePair;->getName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    new-instance p2, Lorg/apache/http/entity/mime/content/FileBody;

    .line 98
    .line 99
    new-instance v8, Ljava/io/File;

    .line 100
    .line 101
    invoke-interface {v7, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    check-cast v9, Lorg/apache/http/NameValuePair;

    .line 106
    .line 107
    invoke-interface {v9}, Lorg/apache/http/NameValuePair;->getValue()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    invoke-direct {v8, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-direct {p2, v8}, Lorg/apache/http/entity/mime/content/FileBody;-><init>(Ljava/io/File;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v6, p1, p2}, Lorg/apache/http/entity/mime/MultipartEntity;->addPart(Ljava/lang/String;Lorg/apache/http/entity/mime/content/ContentBody;)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :catch_0
    move-exception p0

    .line 122
    goto/16 :goto_3

    .line 123
    .line 124
    :catch_1
    move-exception p0

    .line 125
    goto/16 :goto_4

    .line 126
    .line 127
    :catch_2
    move-exception p0

    .line 128
    goto/16 :goto_5

    .line 129
    .line 130
    :cond_0
    invoke-interface {v7, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    check-cast p1, Lorg/apache/http/NameValuePair;

    .line 135
    .line 136
    invoke-interface {p1}, Lorg/apache/http/NameValuePair;->getName()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    new-instance p2, Lorg/apache/http/entity/mime/content/StringBody;

    .line 141
    .line 142
    invoke-interface {v7, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    check-cast v8, Lorg/apache/http/NameValuePair;

    .line 147
    .line 148
    invoke-interface {v8}, Lorg/apache/http/NameValuePair;->getValue()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    invoke-direct {p2, v8}, Lorg/apache/http/entity/mime/content/StringBody;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v6, p1, p2}, Lorg/apache/http/entity/mime/MultipartEntity;->addPart(Ljava/lang/String;Lorg/apache/http/entity/mime/content/ContentBody;)V

    .line 156
    .line 157
    .line 158
    :goto_1
    add-int/lit8 p0, p0, 0x1

    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_1
    invoke-virtual {v4, v6}, Lorg/apache/http/client/methods/HttpPost;->setEntity(Lorg/apache/http/HttpEntity;)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v2, v4, v3}, Lorg/apache/http/client/HttpClient;->execute(Lorg/apache/http/client/methods/HttpUriRequest;Lorg/apache/http/protocol/HttpContext;)Lorg/apache/http/HttpResponse;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    new-instance p1, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    const-string p2, "StatusCode="

    .line 174
    .line 175
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-interface {p0}, Lorg/apache/http/HttpResponse;->getStatusLine()Lorg/apache/http/StatusLine;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    invoke-interface {p2}, Lorg/apache/http/StatusLine;->getStatusCode()I

    .line 183
    .line 184
    .line 185
    move-result p2

    .line 186
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 194
    .line 195
    .line 196
    invoke-interface {p0}, Lorg/apache/http/HttpResponse;->getEntity()Lorg/apache/http/HttpEntity;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    if-eqz p0, :cond_2

    .line 201
    .line 202
    invoke-interface {p0}, Lorg/apache/http/HttpEntity;->getContent()Ljava/io/InputStream;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-static {p0, v5}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->convertStreamToString(Ljava/io/InputStream;Ljava/lang/String;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    new-instance p2, Ljava/lang/StringBuilder;

    .line 211
    .line 212
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 213
    .line 214
    .line 215
    const-string v1, " ---resultString="

    .line 216
    .line 217
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    invoke-static {v0, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 228
    .line 229
    .line 230
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lorg/apache/http/client/ClientProtocolException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 231
    .line 232
    .line 233
    :try_start_1
    new-instance p0, Lorg/json/JSONObject;

    .line 234
    .line 235
    invoke-direct {p0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lorg/apache/http/client/ClientProtocolException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 236
    .line 237
    .line 238
    move-object v5, p0

    .line 239
    goto :goto_2

    .line 240
    :catch_3
    move-exception p0

    .line 241
    :try_start_2
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lorg/apache/http/client/ClientProtocolException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 242
    .line 243
    .line 244
    :goto_2
    return-object v5

    .line 245
    :goto_3
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 246
    .line 247
    .line 248
    goto :goto_6

    .line 249
    :goto_4
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 250
    .line 251
    .line 252
    goto :goto_6

    .line 253
    :goto_5
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 254
    .line 255
    .line 256
    :cond_2
    :goto_6
    return-object v5
.end method

.method public static checkActivate(Landroid/content/Context;Ljava/lang/String;LG2/o$b;LG2/o$a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->ISACTIVATE_URL:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aput-object p1, v0, v1

    .line 8
    .line 9
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getRequestQueue()LG2/n;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance p1, LH2/m;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    move-object v2, p1

    .line 22
    move-object v6, p2

    .line 23
    move-object v7, p3

    .line 24
    invoke-direct/range {v2 .. v7}, LH2/m;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, LG2/n;->a(LG2/m;)LG2/m;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static checkEmail(Landroid/content/Context;Ljava/lang/String;LG2/o$b;LG2/o$a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->QUERY_USER_URI:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aput-object p1, v0, v1

    .line 8
    .line 9
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getRequestQueue()LG2/n;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance p1, LH2/m;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    move-object v2, p1

    .line 22
    move-object v6, p2

    .line 23
    move-object v7, p3

    .line 24
    invoke-direct/range {v2 .. v7}, LH2/m;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, LG2/n;->a(LG2/m;)LG2/m;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static convertStreamToString(Ljava/io/InputStream;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/StringWriter;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0, p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->copy(Ljava/io/InputStream;Ljava/io/Writer;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static copy(Ljava/io/Reader;Ljava/io/Writer;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->copyLarge(Ljava/io/Reader;Ljava/io/Writer;)J

    move-result-wide p0

    const-wide/32 v0, 0x7fffffff

    cmp-long v2, p0, v0

    if-lez v2, :cond_0

    const/4 p0, -0x1

    return p0

    :cond_0
    long-to-int p1, p0

    return p1
.end method

.method public static copy(Ljava/io/InputStream;Ljava/io/Writer;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-nez p2, :cond_0

    .line 1
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    move-result-object p2

    goto :goto_0

    :cond_0
    invoke-static {p2}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object p2

    :goto_0
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->copy(Ljava/io/InputStream;Ljava/io/Writer;Ljava/nio/charset/Charset;)V

    return-void
.end method

.method public static copy(Ljava/io/InputStream;Ljava/io/Writer;Ljava/nio/charset/Charset;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/io/InputStreamReader;

    if-nez p2, :cond_0

    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    move-result-object p2

    :cond_0
    invoke-direct {v0, p0, p2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->copy(Ljava/io/Reader;Ljava/io/Writer;)I

    return-void
.end method

.method public static copyLarge(Ljava/io/Reader;Ljava/io/Writer;)J
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/16 v0, 0x1000

    .line 1
    new-array v0, v0, [C

    invoke-static {p0, p1, v0}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->copyLarge(Ljava/io/Reader;Ljava/io/Writer;[C)J

    move-result-wide p0

    return-wide p0
.end method

.method public static copyLarge(Ljava/io/Reader;Ljava/io/Writer;[C)J
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-wide/16 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0, p2}, Ljava/io/Reader;->read([C)I

    move-result v2

    const/4 v3, -0x1

    if-eq v3, v2, :cond_0

    const/4 v3, 0x0

    .line 3
    invoke-virtual {p1, p2, v3, v2}, Ljava/io/Writer;->write([CII)V

    int-to-long v2, v2

    add-long/2addr v0, v2

    goto :goto_0

    :cond_0
    return-wide v0
.end method

.method public static downLoadImage(Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->DOWNLOAD_IMAGE_URL:Ljava/lang/String;

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    .line 2
    invoke-static {}, LS7/e;->y()LS7/e;

    move-result-object p1

    invoke-virtual {p1, p0}, LS7/e;->K(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method public static downLoadImage(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Ljava/io/File;)V
    .locals 3

    .line 3
    sget-object v0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->DOWNLOAD_IMAGE_URL:Ljava/lang/String;

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    const/4 p1, 0x1

    aput-object p2, v1, p1

    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    .line 4
    new-instance v0, LS7/c$b;

    invoke-direct {v0}, LS7/c$b;-><init>()V

    sget v1, Lcom/auraudio/music/smartplayer/R$drawable;->bg_head:I

    .line 5
    invoke-virtual {v0, v1}, LS7/c$b;->U(I)LS7/c$b;

    move-result-object v0

    .line 6
    invoke-virtual {v0, v1}, LS7/c$b;->S(I)LS7/c$b;

    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, LS7/c$b;->y(Z)LS7/c$b;

    move-result-object p1

    sget-object v0, LT7/d;->e:LT7/d;

    .line 8
    invoke-virtual {p1, v0}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    move-result-object p1

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 9
    invoke-virtual {p1, v0}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$6;

    invoke-direct {v0, p3, p0, p4}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$6;-><init>(Landroid/widget/ImageView;Landroid/content/Context;Ljava/io/File;)V

    .line 10
    invoke-virtual {p1, v0}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    move-result-object p0

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 11
    invoke-virtual {p0, p1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    move-result-object p0

    invoke-virtual {p0}, LS7/c$b;->w()LS7/c;

    move-result-object p0

    .line 12
    invoke-static {}, LS7/e;->y()LS7/e;

    move-result-object p1

    invoke-virtual {p1, p2, p3, p0}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    return-void
.end method

.method public static forgetPWD(Landroid/content/Context;Ljava/lang/String;LG2/o$b;LG2/o$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->FORGET_PWD_URL:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aput-object p1, v0, v1

    .line 8
    .line 9
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance p1, Ljava/lang/Thread;

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$3;

    .line 16
    .line 17
    invoke-direct {v0, p0, p2, p3}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$3;-><init>(Ljava/lang/String;LG2/o$b;LG2/o$a;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static getRequestQueue()LG2/n;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static getUserInfo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILG2/o$b;LG2/o$a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->GET_BASEINFO_URI:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    const/4 v0, 0x3

    .line 8
    new-array v0, v0, [Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    aput-object p3, v0, v1

    .line 12
    .line 13
    const/4 p3, 0x1

    .line 14
    aput-object p1, v0, p3

    .line 15
    .line 16
    const/4 p1, 0x2

    .line 17
    aput-object p2, v0, p1

    .line 18
    .line 19
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getRequestQueue()LG2/n;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance p1, LH2/m;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    move-object v1, p1

    .line 32
    move-object v5, p4

    .line 33
    move-object v6, p5

    .line 34
    invoke-direct/range {v1 .. v6}, LH2/m;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, LG2/n;->a(LG2/m;)LG2/m;

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public static getemailname(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    const-string v0, "@"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 v0, 0x0

    .line 16
    aget-object p0, p0, v0

    .line 17
    .line 18
    return-object p0
.end method

.method public static login(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;LG2/o$b;LG2/o$a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->LOGIN2_URI:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getRequestQueue()LG2/n;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    new-instance v6, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v0, "email"

    .line 20
    .line 21
    invoke-interface {v6, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    const-string p1, "pwd"

    .line 25
    .line 26
    invoke-interface {v6, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    new-instance p1, Lcom/hiby/music/sdk/util/MultipartEntityRequest;

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    move-object v1, p1

    .line 33
    move-object v4, p3

    .line 34
    move-object v5, p4

    .line 35
    invoke-direct/range {v1 .. v6}, Lcom/hiby/music/sdk/util/MultipartEntityRequest;-><init>(ILjava/lang/String;LG2/o$b;LG2/o$a;Ljava/util/Map;)V

    .line 36
    .line 37
    .line 38
    const-string p2, "Logining"

    .line 39
    .line 40
    invoke-virtual {p1, p2}, LG2/m;->setTag(Ljava/lang/Object;)LG2/m;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p1}, LG2/n;->a(LG2/m;)LG2/m;

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public static reSendEmail(Landroid/content/Context;Ljava/lang/String;LG2/o$b;LG2/o$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->SENDMAIL_AGAIN:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aput-object p1, v0, v1

    .line 8
    .line 9
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance p1, Ljava/lang/Thread;

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$4;

    .line 16
    .line 17
    invoke-direct {v0, p0, p2, p3}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$4;-><init>(Ljava/lang/String;LG2/o$b;LG2/o$a;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static register2(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;LG2/o$b;LG2/o$a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getObjectMapper()Lcom/google/gson/Gson;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception p0

    .line 15
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getRequestQueue()LG2/n;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance v0, Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "UserBaseInfo"

    .line 29
    .line 30
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    new-instance v5, Lorg/json/JSONObject;

    .line 34
    .line 35
    invoke-direct {v5, v0}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 36
    .line 37
    .line 38
    new-instance p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$1;

    .line 39
    .line 40
    const/4 v3, 0x1

    .line 41
    sget-object v4, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->REGISTER3_URI:Ljava/lang/String;

    .line 42
    .line 43
    move-object v2, p0

    .line 44
    move-object v6, p2

    .line 45
    move-object v7, p3

    .line 46
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$1;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, p0}, LG2/n;->a(LG2/m;)LG2/m;

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public static register3(Landroid/content/Context;Ljava/util/Map;LG2/o$b;LG2/o$a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getRequestQueue()LG2/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v3, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-direct {v3, p1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$2;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    sget-object v2, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->REGISTER3_URI:Ljava/lang/String;

    .line 14
    .line 15
    move-object v0, p1

    .line 16
    move-object v4, p2

    .line 17
    move-object v5, p3

    .line 18
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$2;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, LG2/n;->a(LG2/m;)LG2/m;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static sendUsbInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;ZLG2/o$b;LG2/o$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            "Z",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getmHibyUserBaseInfo()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getAudioDeviceList()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    if-eqz p2, :cond_3

    .line 22
    .line 23
    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-nez p2, :cond_2

    .line 28
    .line 29
    invoke-interface {v1, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget p2, Lcom/auraudio/music/smartplayer/R$string;->device_exit:I

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 p2, 0x0

    .line 44
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    invoke-interface {v1, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    :goto_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    sget-object p1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->USB_URI:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getEmail()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string p1, "/"

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getToken()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    new-instance p1, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string p2, "sendUsbInfo uriBuilder="

    .line 90
    .line 91
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    const-string p2, "TestHibyServerApi"

    .line 106
    .line 107
    invoke-static {p2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 108
    .line 109
    .line 110
    new-instance p1, Lcom/auraudio/music/smartplayer/utils/UpdateUserBaseInfoRequest;

    .line 111
    .line 112
    const/4 p2, 0x1

    .line 113
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-direct {p1, p2, p0, p3, p4}, Lcom/auraudio/music/smartplayer/utils/UpdateUserBaseInfoRequest;-><init>(ILjava/lang/String;LG2/o$b;LG2/o$a;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/utils/UpdateUserBaseInfoRequest;->updateAudioDeviceList(Ljava/util/Set;)V

    .line 121
    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-virtual {p0, p1}, LG2/n;->a(LG2/m;)LG2/m;

    .line 132
    .line 133
    .line 134
    :cond_4
    return-void
.end method

.method public static thirdPartyLogin(Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyUserExtra;LG2/o$b;LG2/o$a;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;",
            "Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyUserExtra;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getObjectMapper()Lcom/google/gson/Gson;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :try_start_0
    invoke-virtual {v0, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    :try_start_1
    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 20
    goto :goto_1

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto :goto_0

    .line 23
    :catch_1
    move-exception p1

    .line 24
    move-object p0, v1

    .line 25
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    :goto_1
    if-nez p0, :cond_1

    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    return p0

    .line 32
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getRequestQueue()LG2/n;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance v7, Ljava/util/HashMap;

    .line 37
    .line 38
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v0, "thirdPartyInfo"

    .line 42
    .line 43
    invoke-interface {v7, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    const-string p0, "extra_login_info"

    .line 49
    .line 50
    invoke-interface {v7, p0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    :cond_2
    new-instance p0, Lcom/hiby/music/sdk/util/MultipartEntityRequest;

    .line 54
    .line 55
    const/4 v3, 0x1

    .line 56
    sget-object v4, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->THIRDPARTY_LOGIN_URI:Ljava/lang/String;

    .line 57
    .line 58
    move-object v2, p0

    .line 59
    move-object v5, p2

    .line 60
    move-object v6, p3

    .line 61
    invoke-direct/range {v2 .. v7}, Lcom/hiby/music/sdk/util/MultipartEntityRequest;-><init>(ILjava/lang/String;LG2/o$b;LG2/o$a;Ljava/util/Map;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, p0}, LG2/n;->a(LG2/m;)LG2/m;

    .line 65
    .line 66
    .line 67
    const/4 p0, 0x1

    .line 68
    return p0
.end method

.method public static updateUserBaseInfo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;LG2/o$b;LG2/o$a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->UPDATE_P_URI:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aput-object p1, v0, v1

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    aput-object p2, v0, p1

    .line 11
    .line 12
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getRequestQueue()LG2/n;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    new-instance v4, Lorg/json/JSONObject;

    .line 21
    .line 22
    invoke-direct {v4, p3}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$5;

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    move-object v1, p1

    .line 29
    move-object v5, p4

    .line 30
    move-object v6, p5

    .line 31
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$5;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, LG2/n;->a(LG2/m;)LG2/m;

    .line 35
    .line 36
    .line 37
    return-void
.end method
