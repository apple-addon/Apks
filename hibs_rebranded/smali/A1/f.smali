.class public final LA1/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOKHttpHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OKHttpHelper.kt\ncom/alicloud/databox/opensdk/http/OKHttpHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AliyunpanException.kt\ncom/alicloud/databox/opensdk/AliyunpanException$Companion\n*L\n1#1,133:1\n1#2:134\n19#3:135\n19#3:136\n19#3:137\n*S KotlinDebug\n*F\n+ 1 OKHttpHelper.kt\ncom/alicloud/databox/opensdk/http/OKHttpHelper\n*L\n104#1:135\n109#1:136\n126#1:137\n*E\n"
.end annotation


# static fields
.field public static final a:LA1/f;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final b:J = 0x200L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LA1/f;

    .line 2
    .line 3
    invoke-direct {v0}, LA1/f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LA1/f;->a:LA1/f;

    .line 7
    .line 8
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


# virtual methods
.method public final a(Lokhttp3/Response;)LA1/a;
    .locals 4
    .param p1    # Lokhttp3/Response;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v0, v1

    .line 19
    :goto_0
    if-eqz v0, :cond_1

    .line 20
    .line 21
    new-instance v2, Lorg/json/JSONObject;

    .line 22
    .line 23
    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move-object v2, v1

    .line 28
    :goto_1
    new-instance v0, LA1/a;

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    const-string v3, "code"

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move-object v3, v1

    .line 40
    :goto_2
    if-nez v3, :cond_3

    .line 41
    .line 42
    invoke-virtual {p1}, Lokhttp3/Response;->code()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    :cond_3
    if-eqz v2, :cond_4

    .line 51
    .line 52
    const-string p1, "message"

    .line 53
    .line 54
    invoke-virtual {v2, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    :cond_4
    if-nez v1, :cond_5

    .line 59
    .line 60
    const-string v1, ""

    .line 61
    .line 62
    :cond_5
    invoke-direct {v0, v3, v1}, LA1/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-object v0
.end method

.method public final b(LA1/g$a;LA1/b$b;)Lokhttp3/OkHttpClient;
    .locals 2
    .param p1    # LA1/g$a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # LA1/b$b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "authenticatorConfig"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "httpHeaderConfig"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lokhttp3/OkHttpClient$Builder;

    .line 12
    .line 13
    invoke-direct {v0}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, LA1/g;

    .line 17
    .line 18
    invoke-direct {v1, p1}, LA1/g;-><init>(LA1/g$a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->authenticator(Lokhttp3/Authenticator;)Lokhttp3/OkHttpClient$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v0, LA1/b;

    .line 26
    .line 27
    invoke-direct {v0, p2}, LA1/b;-><init>(LA1/b$b;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public final c(Lokhttp3/Response;)Ly1/z;
    .locals 3
    .param p1    # Lokhttp3/Response;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lokhttp3/Response;->isSuccessful()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {p1}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->bytes()[B

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    new-instance v1, Ly1/z;

    .line 25
    .line 26
    invoke-virtual {p1}, Lokhttp3/Response;->code()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    new-instance v2, Ly1/z$a;

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    new-array v0, v0, [B

    .line 36
    .line 37
    :cond_1
    invoke-direct {v2, v0}, Ly1/z$a;-><init>([B)V

    .line 38
    .line 39
    .line 40
    invoke-direct {v1, p1, v2}, Ly1/z;-><init>(ILy1/z$a;)V

    .line 41
    .line 42
    .line 43
    return-object v1

    .line 44
    :cond_2
    invoke-virtual {p0, p1}, LA1/f;->a(Lokhttp3/Response;)LA1/a;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    throw p1
.end method

.method public final d(Lokhttp3/OkHttpClient;Ljava/lang/String;JJLjava/io/File;)V
    .locals 3
    .param p1    # Lokhttp3/OkHttpClient;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p7    # Ljava/io/File;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ly1/r;
        }
    .end annotation

    .annotation build Lf/n0;
    .end annotation

    .line 1
    const-string v0, "DownloadError"

    .line 2
    .line 3
    const-string v1, "<this>"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "url"

    .line 9
    .line 10
    invoke-static {p2, v1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "downloadTempFile"

    .line 14
    .line 15
    invoke-static {p7, v1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-wide/16 v1, 0x1

    .line 19
    .line 20
    sub-long/2addr p5, v1

    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v2, "bytes="

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const/16 v2, 0x2d

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p5, p6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p5

    .line 46
    new-instance p6, Lokhttp3/Request$Builder;

    .line 47
    .line 48
    invoke-direct {p6}, Lokhttp3/Request$Builder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v1, "Range"

    .line 52
    .line 53
    invoke-virtual {p6, v1, p5}, Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object p5

    .line 57
    invoke-virtual {p5, p2}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p2}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    const/4 p5, 0x0

    .line 66
    :try_start_0
    invoke-virtual {p1, p2}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-interface {p1}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    .line 71
    .line 72
    .line 73
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 74
    :try_start_1
    invoke-virtual {p1}, Lokhttp3/Response;->isSuccessful()Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    if-eqz p2, :cond_2

    .line 79
    .line 80
    invoke-virtual {p1}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    if-eqz p2, :cond_1

    .line 85
    .line 86
    invoke-virtual {p2}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    .line 87
    .line 88
    .line 89
    move-result-object p2
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 90
    :try_start_2
    new-instance p6, LB1/k;

    .line 91
    .line 92
    invoke-direct {p6, p7}, LB1/k;-><init>(Ljava/io/File;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 93
    .line 94
    .line 95
    const/16 p5, 0x400

    .line 96
    .line 97
    :try_start_3
    new-array p5, p5, [B

    .line 98
    .line 99
    invoke-virtual {p6, p3, p4}, LB1/k;->c(J)V

    .line 100
    .line 101
    .line 102
    :goto_0
    invoke-virtual {p2, p5}, Ljava/io/InputStream;->read([B)I

    .line 103
    .line 104
    .line 105
    move-result p3

    .line 106
    const/4 p4, -0x1

    .line 107
    if-eq p3, p4, :cond_0

    .line 108
    .line 109
    const/4 p4, 0x0

    .line 110
    invoke-virtual {p6, p5, p4, p3}, LB1/k;->d([BII)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :catchall_0
    move-exception p3

    .line 115
    :goto_1
    move-object p5, p6

    .line 116
    goto :goto_5

    .line 117
    :catch_0
    move-exception p3

    .line 118
    :goto_2
    move-object p5, p1

    .line 119
    goto :goto_3

    .line 120
    :cond_0
    invoke-virtual {p6}, LB1/k;->b()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 121
    .line 122
    .line 123
    invoke-virtual {p6}, LB1/k;->a()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, Lokhttp3/Response;->close()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2}, Ljava/io/InputStream;->close()V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :catchall_1
    move-exception p3

    .line 134
    goto :goto_5

    .line 135
    :catch_1
    move-exception p3

    .line 136
    move-object p6, p5

    .line 137
    goto :goto_2

    .line 138
    :catchall_2
    move-exception p3

    .line 139
    move-object p2, p5

    .line 140
    goto :goto_5

    .line 141
    :catch_2
    move-exception p3

    .line 142
    move-object p2, p5

    .line 143
    move-object p6, p2

    .line 144
    goto :goto_2

    .line 145
    :cond_1
    :try_start_4
    sget-object p2, Ly1/r;->c:Ly1/r$a;

    .line 146
    .line 147
    const-string p2, "download body is null"

    .line 148
    .line 149
    new-instance p3, Ly1/r;

    .line 150
    .line 151
    invoke-direct {p3, v0, p2}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw p3

    .line 155
    :cond_2
    sget-object p2, Ly1/r;->c:Ly1/r$a;

    .line 156
    .line 157
    const-string p2, "download not success"

    .line 158
    .line 159
    new-instance p3, Ly1/r;

    .line 160
    .line 161
    invoke-direct {p3, v0, p2}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw p3
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 165
    :catchall_3
    move-exception p3

    .line 166
    move-object p1, p5

    .line 167
    move-object p2, p1

    .line 168
    goto :goto_5

    .line 169
    :catch_3
    move-exception p3

    .line 170
    move-object p2, p5

    .line 171
    move-object p6, p2

    .line 172
    :goto_3
    :try_start_5
    sget-object p1, Ly1/r;->c:Ly1/r$a;

    .line 173
    .line 174
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    if-nez p1, :cond_3

    .line 179
    .line 180
    const-string p1, "download error"

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :catchall_4
    move-exception p3

    .line 184
    move-object p1, p5

    .line 185
    goto :goto_1

    .line 186
    :cond_3
    :goto_4
    new-instance p3, Ly1/r;

    .line 187
    .line 188
    invoke-direct {p3, v0, p1}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw p3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 192
    :goto_5
    if-eqz p5, :cond_4

    .line 193
    .line 194
    invoke-virtual {p5}, LB1/k;->a()V

    .line 195
    .line 196
    .line 197
    :cond_4
    if-eqz p1, :cond_5

    .line 198
    .line 199
    invoke-virtual {p1}, Lokhttp3/Response;->close()V

    .line 200
    .line 201
    .line 202
    :cond_5
    if-eqz p2, :cond_6

    .line 203
    .line 204
    invoke-virtual {p2}, Ljava/io/InputStream;->close()V

    .line 205
    .line 206
    .line 207
    :cond_6
    throw p3
.end method

.method public final e(Lokhttp3/OkHttpClient;Lokhttp3/Request;Landroid/os/Handler;Ly1/w;Ly1/w;)V
    .locals 1
    .param p1    # Lokhttp3/OkHttpClient;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lokhttp3/Request;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Landroid/os/Handler;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/OkHttpClient;",
            "Lokhttp3/Request;",
            "Landroid/os/Handler;",
            "Ly1/w<",
            "Ly1/z;",
            ">;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "request"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "handler"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "onSuccess"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "onFailure"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance p2, LA1/f$a;

    .line 31
    .line 32
    invoke-direct {p2, p3, p5, p4}, LA1/f$a;-><init>(Landroid/os/Handler;Ly1/w;Ly1/w;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, p2}, Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final f(Lokhttp3/OkHttpClient;Lokhttp3/Request;)Ly1/z;
    .locals 1
    .param p1    # Lokhttp3/OkHttpClient;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lokhttp3/Request;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "request"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p2}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, LA1/f;->c(Lokhttp3/Response;)Ly1/z;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
