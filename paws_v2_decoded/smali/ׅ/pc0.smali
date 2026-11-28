.class public final Lׅ/pc0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Ljava/lang/String;

.field public final В:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/pc0;->В:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, Lׅ/pc0;->B:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public static В(Ljava/net/HttpURLConnection;)V
    .locals 2

    .line 1
    const/16 v0, 0x17

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0}, Ljava/net/URLConnection;->connect()V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception p0

    .line 8
    throw p0

    .line 9
    :catch_0
    move-exception p0

    .line 10
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    if-gt v1, v0, :cond_0

    .line 13
    .line 14
    const-string v0, "ssl_session == null"

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    new-instance v0, Ljava/io/IOException;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    throw v0

    .line 32
    :cond_0
    throw p0

    .line 33
    :catch_1
    move-exception p0

    .line 34
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 35
    .line 36
    if-gt v1, v0, :cond_1

    .line 37
    .line 38
    const-string v0, "timeout < 0"

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    new-instance v0, Ljava/io/IOException;

    .line 51
    .line 52
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :cond_1
    throw p0

    .line 57
    :catch_2
    move-exception p0

    .line 58
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const-string v1, "libcore.io.GaiException"

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_2

    .line 79
    .line 80
    const-string v1, "android.system.GaiException"

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-nez v0, :cond_2

    .line 87
    .line 88
    throw p0

    .line 89
    :cond_2
    new-instance p0, Ljava/net/UnknownHostException;

    .line 90
    .line 91
    invoke-direct {p0}, Ljava/net/UnknownHostException;-><init>()V

    .line 92
    .line 93
    .line 94
    throw p0

    .line 95
    :cond_3
    throw p0
.end method


# virtual methods
.method public final B(Lׅ/ls0;)Lׅ/oc0;
    .locals 11

    .line 1
    const-string v0, "Content-Type"

    .line 2
    .line 3
    iget-object v1, p1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p1, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Ljava/lang/String;

    .line 10
    .line 11
    iget-object p1, p1, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lׅ/lc0;

    .line 14
    .line 15
    new-instance v3, Ljava/net/URL;

    .line 16
    .line 17
    invoke-direct {v3, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v3, "null cannot be cast to non-null type java.net.HttpURLConnection"

    .line 25
    .line 26
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    check-cast v2, Ljava/net/HttpURLConnection;

    .line 30
    .line 31
    instance-of v3, v2, Ljavax/net/ssl/HttpsURLConnection;

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    move-object v3, v2

    .line 37
    check-cast v3, Ljavax/net/ssl/HttpsURLConnection;

    .line 38
    .line 39
    const-string v5, "context"

    .line 40
    .line 41
    iget-object v6, p0, Lׅ/pc0;->В:Landroid/content/Context;

    .line 42
    .line 43
    invoke-static {v6, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    invoke-static {v5}, Lׅ/iz1;->B(Ljava/security/KeyStore;)Ljavax/net/ssl/X509TrustManager;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    invoke-virtual {v6}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    const v8, 0x7f140008

    .line 60
    .line 61
    .line 62
    invoke-virtual {v6, v8}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 63
    .line 64
    .line 65
    move-result-object v9

    .line 66
    :try_start_0
    const-string v10, "X509"

    .line 67
    .line 68
    invoke-static {v10}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    .line 69
    .line 70
    .line 71
    move-result-object v10

    .line 72
    invoke-virtual {v10, v9}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    .line 73
    .line 74
    .line 75
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    invoke-static {v9, v5}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    const-string v9, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    .line 80
    .line 81
    invoke-static {v10, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    check-cast v10, Ljava/security/cert/X509Certificate;

    .line 85
    .line 86
    invoke-virtual {v6, v8}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-static {}, Ljava/security/KeyStore;->getDefaultType()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    invoke-static {v8}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    invoke-virtual {v8, v5, v5}, Ljava/security/KeyStore;->load(Ljava/io/InputStream;[C)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v8, v6, v10}, Ljava/security/KeyStore;->setCertificateEntry(Ljava/lang/String;Ljava/security/cert/Certificate;)V

    .line 102
    .line 103
    .line 104
    invoke-static {v8}, Lׅ/iz1;->B(Ljava/security/KeyStore;)Ljavax/net/ssl/X509TrustManager;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    const/4 v8, 0x2

    .line 109
    new-array v8, v8, [Ljavax/net/ssl/X509TrustManager;

    .line 110
    .line 111
    const/4 v9, 0x0

    .line 112
    aput-object v7, v8, v9

    .line 113
    .line 114
    aput-object v6, v8, v4

    .line 115
    .line 116
    new-instance v6, Lׅ/ln;

    .line 117
    .line 118
    invoke-direct {v6, v8}, Lׅ/ln;-><init>([Ljavax/net/ssl/X509TrustManager;)V

    .line 119
    .line 120
    .line 121
    const-string v7, "SSL"

    .line 122
    .line 123
    invoke-static {v7}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    new-array v8, v4, [Ljavax/net/ssl/TrustManager;

    .line 128
    .line 129
    aput-object v6, v8, v9

    .line 130
    .line 131
    invoke-virtual {v7, v5, v8, v5}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v7}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    invoke-virtual {v3, v5}, Ljavax/net/ssl/HttpsURLConnection;->setSSLSocketFactory(Ljavax/net/ssl/SSLSocketFactory;)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :catchall_0
    move-exception p1

    .line 143
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 144
    :catchall_1
    move-exception v0

    .line 145
    invoke-static {v9, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    throw v0

    .line 149
    :cond_0
    :goto_0
    :try_start_2
    invoke-virtual {v2, v1}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    iget-object v1, p0, Lׅ/pc0;->B:Ljava/lang/String;

    .line 153
    .line 154
    if-eqz v1, :cond_1

    .line 155
    .line 156
    const-string v3, "User-Agent"

    .line 157
    .line 158
    invoke-virtual {v2, v3, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :catch_0
    move-exception p1

    .line 163
    goto/16 :goto_6

    .line 164
    .line 165
    :cond_1
    :goto_1
    iget-object v1, p1, Lׅ/lc0;->B:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v1, Ljava/lang/String;

    .line 168
    .line 169
    invoke-virtual {v2, v0, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v2, v4}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 173
    .line 174
    .line 175
    iget-wide v3, p1, Lׅ/lc0;->А:J

    .line 176
    .line 177
    const-wide/16 v5, 0x0

    .line 178
    .line 179
    cmp-long v1, v3, v5

    .line 180
    .line 181
    if-ltz v1, :cond_2

    .line 182
    .line 183
    invoke-virtual {v2, v3, v4}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(J)V

    .line 184
    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_2
    const/16 v1, 0x1000

    .line 188
    .line 189
    invoke-virtual {v2, v1}, Ljava/net/HttpURLConnection;->setChunkedStreamingMode(I)V

    .line 190
    .line 191
    .line 192
    :goto_2
    invoke-static {v2}, Lׅ/pc0;->В(Ljava/net/HttpURLConnection;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 196
    .line 197
    .line 198
    move-result-object v1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 199
    :try_start_3
    invoke-virtual {p1, v1}, Lׅ/lc0;->В(Ljava/io/OutputStream;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    .line 200
    .line 201
    .line 202
    :try_start_4
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 203
    .line 204
    .line 205
    :try_start_5
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 206
    .line 207
    .line 208
    move-result p1
    :try_end_5
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/NullPointerException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0

    .line 209
    :try_start_6
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->getResponseMessage()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {v2}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    check-cast v0, Ljava/util/List;

    .line 222
    .line 223
    if-eqz v0, :cond_3

    .line 224
    .line 225
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    check-cast v0, Ljava/lang/String;

    .line 230
    .line 231
    if-nez v0, :cond_4

    .line 232
    .line 233
    :cond_3
    const-string v0, "application/octet-stream"

    .line 234
    .line 235
    :cond_4
    const/16 v3, 0x190

    .line 236
    .line 237
    const/16 v4, 0x2000

    .line 238
    .line 239
    if-ge p1, v3, :cond_6

    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    instance-of v5, v3, Ljava/io/BufferedInputStream;

    .line 246
    .line 247
    if-eqz v5, :cond_5

    .line 248
    .line 249
    check-cast v3, Ljava/io/BufferedInputStream;

    .line 250
    .line 251
    goto :goto_3

    .line 252
    :cond_5
    new-instance v5, Ljava/io/BufferedInputStream;

    .line 253
    .line 254
    invoke-direct {v5, v3, v4}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0

    .line 255
    .line 256
    .line 257
    move-object v3, v5

    .line 258
    :goto_3
    :try_start_7
    invoke-static {v3}, Lkotlin/io/CloseableKt;->readBytes(Ljava/io/InputStream;)[B

    .line 259
    .line 260
    .line 261
    move-result-object v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 262
    :try_start_8
    invoke-interface {v3}, Ljava/io/Closeable;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0

    .line 263
    .line 264
    .line 265
    goto :goto_5

    .line 266
    :catchall_2
    move-exception p1

    .line 267
    :try_start_9
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 268
    :catchall_3
    move-exception v0

    .line 269
    :try_start_a
    invoke-static {v3, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 270
    .line 271
    .line 272
    throw v0

    .line 273
    :cond_6
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    instance-of v5, v3, Ljava/io/BufferedInputStream;

    .line 278
    .line 279
    if-eqz v5, :cond_7

    .line 280
    .line 281
    check-cast v3, Ljava/io/BufferedInputStream;

    .line 282
    .line 283
    goto :goto_4

    .line 284
    :cond_7
    new-instance v5, Ljava/io/BufferedInputStream;

    .line 285
    .line 286
    invoke-direct {v5, v3, v4}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_0

    .line 287
    .line 288
    .line 289
    move-object v3, v5

    .line 290
    :goto_4
    :try_start_b
    invoke-static {v3}, Lkotlin/io/CloseableKt;->readBytes(Ljava/io/InputStream;)[B

    .line 291
    .line 292
    .line 293
    move-result-object v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 294
    :try_start_c
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 295
    .line 296
    .line 297
    :goto_5
    new-instance v3, Lׅ/oc0;

    .line 298
    .line 299
    new-instance v5, Lׅ/jc0;

    .line 300
    .line 301
    invoke-direct {v5, v0, v4}, Lׅ/jc0;-><init>(Ljava/lang/String;[B)V

    .line 302
    .line 303
    .line 304
    invoke-direct {v3, p1, v1, v5}, Lׅ/oc0;-><init>(ILjava/lang/String;Lׅ/jc0;)V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_0

    .line 305
    .line 306
    .line 307
    return-object v3

    .line 308
    :catchall_4
    move-exception p1

    .line 309
    :try_start_d
    throw p1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 310
    :catchall_5
    move-exception v0

    .line 311
    :try_start_e
    invoke-static {v3, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 312
    .line 313
    .line 314
    throw v0

    .line 315
    :catch_1
    move-exception p1

    .line 316
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    if-eqz v0, :cond_8

    .line 321
    .line 322
    const-string v1, "Attempt to read from field \'int com.android.okhttp.okio.Segment.limit\'"

    .line 323
    .line 324
    invoke-static {v0, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    if-eqz v0, :cond_8

    .line 329
    .line 330
    new-instance v0, Ljava/io/IOException;

    .line 331
    .line 332
    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 333
    .line 334
    .line 335
    throw v0

    .line 336
    :cond_8
    throw p1

    .line 337
    :catch_2
    move-exception p1

    .line 338
    new-instance v0, Ljava/io/IOException;

    .line 339
    .line 340
    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 341
    .line 342
    .line 343
    throw v0
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_0

    .line 344
    :catchall_6
    move-exception p1

    .line 345
    :try_start_f
    throw p1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 346
    :catchall_7
    move-exception v0

    .line 347
    :try_start_10
    invoke-static {v1, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 348
    .line 349
    .line 350
    throw v0
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_0

    .line 351
    :goto_6
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 352
    .line 353
    .line 354
    throw p1
.end method
