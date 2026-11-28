.class public Lcom/hiby/music/sdk/net/http/HttpUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;,
        Lcom/hiby/music/sdk/net/http/HttpUtils$DropBoxHttpHead;
    }
.end annotation


# static fields
.field static H:I = 0x1

.field public static final TAG:Ljava/lang/String; = "HttpUtils"

.field public static dbhead:Lcom/hiby/music/sdk/net/http/HttpUtils$DropBoxHttpHead;

.field static instanList:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/hiby/music/sdk/net/http/HttpUtils;->instanList:Landroid/util/SparseArray;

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

.method public static synthetic access$000(Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/sdk/net/http/HttpUtils;->getContentLength(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static close(I)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "enter close : "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "HttpUtils"

    .line 19
    .line 20
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v0, Lcom/hiby/music/sdk/net/http/HttpUtils;->instanList:Landroid/util/SparseArray;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "close : No such intance : "

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {v1, p0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    :try_start_0
    iget-object v1, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stream:Ljava/io/InputStream;

    .line 55
    .line 56
    if-nez v1, :cond_1

    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 60
    .line 61
    .line 62
    iget-object v1, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->uri:Ljava/lang/String;

    .line 63
    .line 64
    const-string v2, "https"

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    iget-object v0, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn:Ljavax/net/ssl/HttpsURLConnection;

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catch_0
    move-exception v0

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    iget-object v0, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn2:Ljava/net/HttpURLConnection;

    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    sget-object v0, Lcom/hiby/music/sdk/net/http/HttpUtils;->instanList:Landroid/util/SparseArray;

    .line 90
    .line 91
    invoke-virtual {v0, p0}, Landroid/util/SparseArray;->remove(I)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public static eof(I)I
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/net/http/HttpUtils;->instanList:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->ended:Z

    .line 10
    .line 11
    return p0
.end method

.method private static getContentLength(Ljava/lang/String;)I
    .locals 10

    .line 1
    const-string v0, "https"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "getContentLength err."

    .line 8
    .line 9
    const-string v2, "HttpUtils"

    .line 10
    .line 11
    const/16 v3, 0xc8

    .line 12
    .line 13
    const-string v4, "utf-8"

    .line 14
    .line 15
    const-string v5, "Charset"

    .line 16
    .line 17
    const-string v6, "HEAD"

    .line 18
    .line 19
    const/16 v7, 0x1388

    .line 20
    .line 21
    const/4 v8, 0x0

    .line 22
    const/4 v9, -0x1

    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    :try_start_0
    new-instance v0, Ljava/net/URL;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljavax/net/ssl/HttpsURLConnection;
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/net/ProtocolException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 35
    .line 36
    :try_start_1
    invoke-virtual {p0, v7}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v6}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v5, v4}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sget-object v4, Lcom/hiby/music/sdk/net/http/HttpUtils;->dbhead:Lcom/hiby/music/sdk/net/http/HttpUtils$DropBoxHttpHead;

    .line 46
    .line 47
    if-eqz v4, :cond_0

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v4, "https://api-content.dropbox.com"

    .line 54
    .line 55
    invoke-virtual {v0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 60
    .line 61
    sget-object v0, Lcom/hiby/music/sdk/net/http/HttpUtils;->dbhead:Lcom/hiby/music/sdk/net/http/HttpUtils$DropBoxHttpHead;

    .line 62
    .line 63
    invoke-interface {v0, p0}, Lcom/hiby/music/sdk/net/http/HttpUtils$DropBoxHttpHead;->setHead(Ljavax/net/ssl/HttpsURLConnection;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catchall_0
    move-exception v0

    .line 68
    move-object v8, p0

    .line 69
    goto :goto_6

    .line 70
    :catch_0
    move-exception v0

    .line 71
    move-object v8, p0

    .line 72
    goto :goto_2

    .line 73
    :catch_1
    move-exception v0

    .line 74
    move-object v8, p0

    .line 75
    goto :goto_4

    .line 76
    :catch_2
    move-exception v0

    .line 77
    move-object v8, p0

    .line 78
    goto :goto_5

    .line 79
    :cond_0
    :goto_0
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eq v0, v3, :cond_1

    .line 84
    .line 85
    invoke-static {v2, v1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    invoke-virtual {p0}, Ljava/net/URLConnection;->getContentLength()I

    .line 90
    .line 91
    .line 92
    move-result v9
    :try_end_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/net/ProtocolException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    :goto_1
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_c

    .line 97
    .line 98
    :catchall_1
    move-exception v0

    .line 99
    goto :goto_6

    .line 100
    :catch_3
    move-exception v0

    .line 101
    goto :goto_2

    .line 102
    :catch_4
    move-exception v0

    .line 103
    goto :goto_4

    .line 104
    :catch_5
    move-exception v0

    .line 105
    goto :goto_5

    .line 106
    :goto_2
    :try_start_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 107
    .line 108
    .line 109
    if-eqz v8, :cond_5

    .line 110
    .line 111
    :goto_3
    invoke-virtual {v8}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 112
    .line 113
    .line 114
    goto/16 :goto_c

    .line 115
    .line 116
    :goto_4
    :try_start_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 117
    .line 118
    .line 119
    if-eqz v8, :cond_5

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :goto_5
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 123
    .line 124
    .line 125
    if-eqz v8, :cond_5

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :goto_6
    if-eqz v8, :cond_2

    .line 129
    .line 130
    invoke-virtual {v8}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 131
    .line 132
    .line 133
    :cond_2
    throw v0

    .line 134
    :cond_3
    :try_start_4
    new-instance v0, Ljava/net/URL;

    .line 135
    .line 136
    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    check-cast p0, Ljava/net/HttpURLConnection;
    :try_end_4
    .catch Ljava/net/MalformedURLException; {:try_start_4 .. :try_end_4} :catch_b
    .catch Ljava/net/ProtocolException; {:try_start_4 .. :try_end_4} :catch_a
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_9
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 144
    .line 145
    :try_start_5
    invoke-virtual {p0, v7}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, v6}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v5, v4}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eq v0, v3, :cond_4

    .line 159
    .line 160
    invoke-static {v2, v1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    goto :goto_7

    .line 164
    :catchall_2
    move-exception v0

    .line 165
    move-object v8, p0

    .line 166
    goto :goto_d

    .line 167
    :catch_6
    move-exception v0

    .line 168
    move-object v8, p0

    .line 169
    goto :goto_8

    .line 170
    :catch_7
    move-exception v0

    .line 171
    move-object v8, p0

    .line 172
    goto :goto_a

    .line 173
    :catch_8
    move-exception v0

    .line 174
    move-object v8, p0

    .line 175
    goto :goto_b

    .line 176
    :cond_4
    invoke-virtual {p0}, Ljava/net/URLConnection;->getContentLength()I

    .line 177
    .line 178
    .line 179
    move-result v9
    :try_end_5
    .catch Ljava/net/MalformedURLException; {:try_start_5 .. :try_end_5} :catch_8
    .catch Ljava/net/ProtocolException; {:try_start_5 .. :try_end_5} :catch_7
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_6
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 180
    :goto_7
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 181
    .line 182
    .line 183
    goto :goto_c

    .line 184
    :catchall_3
    move-exception v0

    .line 185
    goto :goto_d

    .line 186
    :catch_9
    move-exception v0

    .line 187
    goto :goto_8

    .line 188
    :catch_a
    move-exception v0

    .line 189
    goto :goto_a

    .line 190
    :catch_b
    move-exception v0

    .line 191
    goto :goto_b

    .line 192
    :goto_8
    :try_start_6
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 193
    .line 194
    .line 195
    if-eqz v8, :cond_5

    .line 196
    .line 197
    :goto_9
    invoke-virtual {v8}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 198
    .line 199
    .line 200
    goto :goto_c

    .line 201
    :goto_a
    :try_start_7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 202
    .line 203
    .line 204
    if-eqz v8, :cond_5

    .line 205
    .line 206
    goto :goto_9

    .line 207
    :goto_b
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 208
    .line 209
    .line 210
    if-eqz v8, :cond_5

    .line 211
    .line 212
    goto :goto_9

    .line 213
    :cond_5
    :goto_c
    return v9

    .line 214
    :goto_d
    if-eqz v8, :cond_6

    .line 215
    .line 216
    invoke-virtual {v8}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 217
    .line 218
    .line 219
    :cond_6
    throw v0
.end method

.method private static httpreopen(Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;)I
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "https://api-content.dropbox.com"

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v3, "###http open -> "

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-static {v2}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :try_start_0
    iget-object v3, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->uri:Ljava/lang/String;

    .line 26
    .line 27
    const-string v4, "https"

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    const-string v4, "not 206:"

    .line 34
    .line 35
    const-string v5, "HttpUtils"

    .line 36
    .line 37
    const-string v7, "utf-8"

    .line 38
    .line 39
    const-string v8, "Charset"

    .line 40
    .line 41
    const-string v9, "zh-CN"

    .line 42
    .line 43
    const-string v10, "Accept-Encoding"

    .line 44
    .line 45
    const-string v11, "-"

    .line 46
    .line 47
    const-string v12, "bytes="

    .line 48
    .line 49
    const-string v13, "Range"

    .line 50
    .line 51
    const-string v14, "GET"

    .line 52
    .line 53
    const/16 v15, 0x1388

    .line 54
    .line 55
    const/16 v16, 0x0

    .line 56
    .line 57
    if-eqz v3, :cond_3

    .line 58
    .line 59
    :try_start_1
    iget-object v3, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->uri:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_0

    .line 66
    .line 67
    new-instance v3, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    iget-object v2, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->uri:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v2, "?locale=en"

    .line 78
    .line 79
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    iput-object v2, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->uri:Ljava/lang/String;

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catch_0
    move-exception v0

    .line 90
    goto/16 :goto_2

    .line 91
    .line 92
    :cond_0
    :goto_0
    new-instance v2, Ljava/net/URL;

    .line 93
    .line 94
    iget-object v3, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->uri:Ljava/lang/String;

    .line 95
    .line 96
    invoke-direct {v2, v3}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    check-cast v3, Ljavax/net/ssl/HttpsURLConnection;

    .line 104
    .line 105
    iput-object v3, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn:Ljavax/net/ssl/HttpsURLConnection;

    .line 106
    .line 107
    invoke-virtual {v3, v15}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 108
    .line 109
    .line 110
    iget-object v3, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn:Ljavax/net/ssl/HttpsURLConnection;

    .line 111
    .line 112
    invoke-virtual {v3, v14}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object v3, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn:Ljavax/net/ssl/HttpsURLConnection;

    .line 116
    .line 117
    new-instance v14, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    move-object/from16 v17, v7

    .line 126
    .line 127
    iget-wide v6, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->start_pos:J

    .line 128
    .line 129
    invoke-virtual {v14, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget-wide v6, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->end_pos:J

    .line 136
    .line 137
    invoke-virtual {v14, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    invoke-virtual {v3, v13, v6}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    sget-object v3, Lcom/hiby/music/sdk/net/http/HttpUtils;->dbhead:Lcom/hiby/music/sdk/net/http/HttpUtils$DropBoxHttpHead;

    .line 148
    .line 149
    if-eqz v3, :cond_1

    .line 150
    .line 151
    invoke-virtual {v2}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_1

    .line 160
    .line 161
    sget-object v0, Lcom/hiby/music/sdk/net/http/HttpUtils;->dbhead:Lcom/hiby/music/sdk/net/http/HttpUtils$DropBoxHttpHead;

    .line 162
    .line 163
    iget-object v2, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn:Ljavax/net/ssl/HttpsURLConnection;

    .line 164
    .line 165
    invoke-interface {v0, v2}, Lcom/hiby/music/sdk/net/http/HttpUtils$DropBoxHttpHead;->setHead(Ljavax/net/ssl/HttpsURLConnection;)V

    .line 166
    .line 167
    .line 168
    :cond_1
    iget-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn:Ljavax/net/ssl/HttpsURLConnection;

    .line 169
    .line 170
    invoke-virtual {v0, v10, v9}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    iget-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn:Ljavax/net/ssl/HttpsURLConnection;

    .line 174
    .line 175
    move-object/from16 v2, v17

    .line 176
    .line 177
    invoke-virtual {v0, v8, v2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 181
    .line 182
    .line 183
    iget-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn:Ljavax/net/ssl/HttpsURLConnection;

    .line 184
    .line 185
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    const/16 v2, 0xce

    .line 190
    .line 191
    if-eq v0, v2, :cond_2

    .line 192
    .line 193
    new-instance v2, Ljava/lang/StringBuilder;

    .line 194
    .line 195
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-static {v5, v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    goto/16 :goto_3

    .line 212
    .line 213
    :cond_2
    iget-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn:Ljavax/net/ssl/HttpsURLConnection;

    .line 214
    .line 215
    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    iput-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stream:Ljava/io/InputStream;

    .line 220
    .line 221
    :goto_1
    const/4 v2, 0x0

    .line 222
    goto :goto_4

    .line 223
    :cond_3
    move-object v2, v7

    .line 224
    new-instance v0, Ljava/net/URL;

    .line 225
    .line 226
    iget-object v3, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->uri:Ljava/lang/String;

    .line 227
    .line 228
    invoke-direct {v0, v3}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    check-cast v0, Ljava/net/HttpURLConnection;

    .line 236
    .line 237
    iput-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn2:Ljava/net/HttpURLConnection;

    .line 238
    .line 239
    invoke-virtual {v0, v15}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 240
    .line 241
    .line 242
    iget-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn2:Ljava/net/HttpURLConnection;

    .line 243
    .line 244
    invoke-virtual {v0, v14}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    iget-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn2:Ljava/net/HttpURLConnection;

    .line 248
    .line 249
    new-instance v3, Ljava/lang/StringBuilder;

    .line 250
    .line 251
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    iget-wide v6, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->start_pos:J

    .line 258
    .line 259
    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    iget-wide v6, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->end_pos:J

    .line 266
    .line 267
    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    invoke-virtual {v0, v13, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    iget-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn2:Ljava/net/HttpURLConnection;

    .line 278
    .line 279
    invoke-virtual {v0, v10, v9}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    iget-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn2:Ljava/net/HttpURLConnection;

    .line 283
    .line 284
    invoke-virtual {v0, v8, v2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 288
    .line 289
    .line 290
    iget-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn2:Ljava/net/HttpURLConnection;

    .line 291
    .line 292
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    const/16 v2, 0xce

    .line 297
    .line 298
    if-eq v0, v2, :cond_4

    .line 299
    .line 300
    new-instance v2, Ljava/lang/StringBuilder;

    .line 301
    .line 302
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    invoke-static {v5, v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    goto :goto_3

    .line 319
    :cond_4
    iget-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stremConn2:Ljava/net/HttpURLConnection;

    .line 320
    .line 321
    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    iput-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stream:Ljava/io/InputStream;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 326
    .line 327
    goto :goto_1

    .line 328
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 329
    .line 330
    .line 331
    const/4 v0, 0x0

    .line 332
    iput-object v0, v1, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stream:Ljava/io/InputStream;

    .line 333
    .line 334
    :goto_3
    const/4 v2, -0x1

    .line 335
    :goto_4
    return v2
.end method

.method public static length(I)J
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/net/http/HttpUtils;->instanList:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "length : No such intance : "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string v0, "HttpUtils"

    .line 29
    .line 30
    invoke-static {v0, p0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-wide/16 v0, -0x1

    .line 34
    .line 35
    return-wide v0

    .line 36
    :cond_0
    iget-wide v0, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->size:J

    .line 37
    .line 38
    return-wide v0
.end method

.method public static open(Ljava/lang/String;)I
    .locals 3

    .line 1
    new-instance v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->prepare()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/HttpUtils;->httpreopen(Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    sget-object p0, Lcom/hiby/music/sdk/net/http/HttpUtils;->instanList:Landroid/util/SparseArray;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->getHandle()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {p0, v1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    const-wide/16 v1, 0x0

    .line 28
    .line 29
    iput-wide v1, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->start_pos:J

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->getHandle()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v1, "HTTP file opened err : "

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    const-string v0, "HttpUtils"

    .line 54
    .line 55
    invoke-static {v0, p0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const/4 p0, -0x1

    .line 59
    :goto_0
    return p0
.end method

.method public static position(I)J
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/net/http/HttpUtils;->instanList:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "position : No such intance : "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string v0, "HttpUtils"

    .line 29
    .line 30
    invoke-static {v0, p0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-wide/16 v0, -0x1

    .line 34
    .line 35
    return-wide v0

    .line 36
    :cond_0
    iget-wide v0, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->current_pos:J

    .line 37
    .line 38
    return-wide v0
.end method

.method public static read(I[BI)I
    .locals 9

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/net/http/HttpUtils;->instanList:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;

    .line 8
    .line 9
    const-string v1, "HttpUtils"

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance p1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string p2, "read : No such intance : "

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {v1, p0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, -0x2

    .line 34
    return p0

    .line 35
    :cond_0
    :goto_0
    const/4 v2, 0x1

    .line 36
    :try_start_0
    iget-object v3, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stream:Ljava/io/InputStream;

    .line 37
    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    new-instance v3, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v4, "Stream Not Open for handle "

    .line 46
    .line 47
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-static {v1, v3}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const/4 p0, -0x3

    .line 61
    return p0

    .line 62
    :catch_0
    nop

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const/4 v4, 0x0

    .line 65
    invoke-virtual {v3, p1, v4, p2}, Ljava/io/InputStream;->read([BII)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    const/4 v5, -0x1

    .line 70
    if-ne v3, v5, :cond_2

    .line 71
    .line 72
    iput-boolean v2, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->ended:Z

    .line 73
    .line 74
    :cond_2
    iget-wide v5, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->current_pos:J

    .line 75
    .line 76
    int-to-long v7, p2

    .line 77
    add-long/2addr v5, v7

    .line 78
    iput-wide v5, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->current_pos:J

    .line 79
    .line 80
    iput v4, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->reconnect_count:I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    return v3

    .line 83
    :cond_3
    :goto_1
    iget v3, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->reconnect_count:I

    .line 84
    .line 85
    const/4 v4, 0x3

    .line 86
    if-ge v3, v4, :cond_0

    .line 87
    .line 88
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/HttpUtils;->httpreopen(Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;)I

    .line 89
    .line 90
    .line 91
    iget v3, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->reconnect_count:I

    .line 92
    .line 93
    add-int/2addr v3, v2

    .line 94
    iput v3, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->reconnect_count:I

    .line 95
    .line 96
    iget-object v3, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stream:Ljava/io/InputStream;

    .line 97
    .line 98
    if-eqz v3, :cond_3

    .line 99
    .line 100
    goto :goto_0
.end method

.method public static seek(IJ)I
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/net/http/HttpUtils;->instanList:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance p1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string p2, "seek : No such intance : "

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "HttpUtils"

    .line 29
    .line 30
    invoke-static {p1, p0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, -0x1

    .line 34
    return p0

    .line 35
    :cond_0
    iput-wide p1, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->start_pos:J

    .line 36
    .line 37
    iput-wide p1, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->current_pos:J

    .line 38
    .line 39
    iget p0, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->seek_count:I

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    add-int/2addr p0, p1

    .line 43
    iput p0, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->seek_count:I

    .line 44
    .line 45
    :try_start_0
    iget-object p0, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stream:Ljava/io/InputStream;

    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catch_0
    move-exception p0

    .line 52
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/HttpUtils;->httpreopen(Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;)I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_1

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->getHandle()I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    invoke-static {p0}, Lcom/hiby/music/sdk/net/http/HttpUtils;->close(I)V

    .line 66
    .line 67
    .line 68
    :cond_1
    iget-object p0, v0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->stream:Ljava/io/InputStream;

    .line 69
    .line 70
    if-nez p0, :cond_2

    .line 71
    .line 72
    const/4 p1, 0x0

    .line 73
    :cond_2
    return p1
.end method

.method public static setDropBoxHttpHead(Lcom/hiby/music/sdk/net/http/HttpUtils$DropBoxHttpHead;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/music/sdk/net/http/HttpUtils;->dbhead:Lcom/hiby/music/sdk/net/http/HttpUtils$DropBoxHttpHead;

    .line 2
    .line 3
    return-void
.end method
