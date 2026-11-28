.class public final Lׅ/wi1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lokhttp3/Interceptor;


# instance fields
.field public final В:Lokhttp3/OkHttpClient;


# direct methods
.method public constructor <init>(Lokhttp3/OkHttpClient;)V
    .locals 1

    .line 1
    const-string v0, "client"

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
    iput-object p1, p0, Lׅ/wi1;->В:Lokhttp3/OkHttpClient;

    .line 10
    .line 11
    return-void
.end method

.method public static А(Lokhttp3/Response;I)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    const-string v2, "Retry-After"

    .line 4
    .line 5
    invoke-static {p0, v2, v0, v1, v0}, Lokhttp3/Response;->header$default(Lokhttp3/Response;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    return p1

    .line 12
    :cond_0
    new-instance p1, Lkotlin/text/Regex;

    .line 13
    .line 14
    const-string v0, "\\d+"

    .line 15
    .line 16
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p1, v0}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p0}, Lkotlin/text/Regex;->matches(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_1
    const p0, 0x7fffffff

    .line 39
    .line 40
    .line 41
    return p0
.end method


# virtual methods
.method public final B(Ljava/io/IOException;Lׅ/ca1;Lokhttp3/Request;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lׅ/wn;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/wi1;->В:Lokhttp3/OkHttpClient;

    .line 4
    .line 5
    invoke-virtual {v1}, Lokhttp3/OkHttpClient;->retryOnConnectionFailure()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    if-nez v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {p3}, Lokhttp3/Request;->body()Lokhttp3/RequestBody;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    if-eqz p3, :cond_1

    .line 19
    .line 20
    invoke-virtual {p3}, Lokhttp3/RequestBody;->isOneShot()Z

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    if-nez p3, :cond_8

    .line 25
    .line 26
    :cond_1
    instance-of p3, p1, Ljava/io/FileNotFoundException;

    .line 27
    .line 28
    if-eqz p3, :cond_2

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_2
    instance-of p3, p1, Ljava/net/ProtocolException;

    .line 32
    .line 33
    if-eqz p3, :cond_3

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_3
    instance-of p3, p1, Ljava/io/InterruptedIOException;

    .line 37
    .line 38
    if-eqz p3, :cond_4

    .line 39
    .line 40
    instance-of p1, p1, Ljava/net/SocketTimeoutException;

    .line 41
    .line 42
    if-eqz p1, :cond_8

    .line 43
    .line 44
    if-eqz v0, :cond_8

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_4
    instance-of p3, p1, Ljavax/net/ssl/SSLHandshakeException;

    .line 48
    .line 49
    if-eqz p3, :cond_5

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    instance-of p3, p3, Ljava/security/cert/CertificateException;

    .line 56
    .line 57
    if-eqz p3, :cond_5

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_5
    instance-of p1, p1, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 61
    .line 62
    if-eqz p1, :cond_6

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_6
    :goto_0
    iget-object p1, p2, Lׅ/ca1;->с:Lׅ/v00;

    .line 66
    .line 67
    if-eqz p1, :cond_8

    .line 68
    .line 69
    iget-boolean p1, p1, Lׅ/v00;->Х:Z

    .line 70
    .line 71
    const/4 p3, 0x1

    .line 72
    if-ne p1, p3, :cond_8

    .line 73
    .line 74
    iget-object p1, p2, Lׅ/ca1;->P:Lׅ/y00;

    .line 75
    .line 76
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p1}, Lׅ/y00;->A()Lׅ/vj1;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iget-object p2, p2, Lׅ/ca1;->с:Lׅ/v00;

    .line 84
    .line 85
    if-eqz p2, :cond_7

    .line 86
    .line 87
    invoke-virtual {p2}, Lׅ/v00;->А()Lׅ/da1;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    goto :goto_1

    .line 92
    :cond_7
    const/4 p2, 0x0

    .line 93
    :goto_1
    check-cast p1, Lׅ/ha1;

    .line 94
    .line 95
    invoke-virtual {p1, p2}, Lׅ/ha1;->В(Lׅ/da1;)Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-eqz p1, :cond_8

    .line 100
    .line 101
    return p3

    .line 102
    :cond_8
    :goto_2
    const/4 p1, 0x0

    .line 103
    return p1
.end method

.method public final intercept(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "chain"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object v2, v0

    .line 11
    check-cast v2, Lׅ/fa1;

    .line 12
    .line 13
    iget-object v0, v2, Lׅ/fa1;->х:Lokhttp3/Request;

    .line 14
    .line 15
    iget-object v15, v2, Lׅ/fa1;->В:Lׅ/ca1;

    .line 16
    .line 17
    sget-object v3, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x1

    .line 21
    move-object v7, v3

    .line 22
    move-object/from16 v17, v5

    .line 23
    .line 24
    const/16 v18, 0x0

    .line 25
    .line 26
    move-object v3, v0

    .line 27
    const/4 v0, 0x1

    .line 28
    :goto_0
    const-string v8, "request"

    .line 29
    .line 30
    invoke-static {v3, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v8, v15, Lׅ/ca1;->О:Lׅ/v00;

    .line 34
    .line 35
    if-nez v8, :cond_d

    .line 36
    .line 37
    monitor-enter v15

    .line 38
    :try_start_0
    iget-boolean v8, v15, Lׅ/ca1;->о:Z

    .line 39
    .line 40
    if-nez v8, :cond_c

    .line 41
    .line 42
    iget-boolean v8, v15, Lׅ/ca1;->O:Z

    .line 43
    .line 44
    if-nez v8, :cond_b

    .line 45
    .line 46
    iget-boolean v8, v15, Lׅ/ca1;->C:Z

    .line 47
    .line 48
    if-nez v8, :cond_b

    .line 49
    .line 50
    iget-boolean v8, v15, Lׅ/ca1;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 51
    .line 52
    if-nez v8, :cond_b

    .line 53
    .line 54
    monitor-exit v15

    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    move-object/from16 v16, v3

    .line 58
    .line 59
    new-instance v3, Lׅ/ha1;

    .line 60
    .line 61
    iget-object v0, v15, Lׅ/ca1;->B:Lokhttp3/OkHttpClient;

    .line 62
    .line 63
    invoke-virtual {v0}, Lokhttp3/OkHttpClient;->getTaskRunner$okhttp()Lׅ/g02;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    move-object v8, v5

    .line 68
    iget-object v5, v15, Lׅ/ca1;->x:Lׅ/ea1;

    .line 69
    .line 70
    iget-object v9, v15, Lׅ/ca1;->B:Lokhttp3/OkHttpClient;

    .line 71
    .line 72
    invoke-virtual {v9}, Lokhttp3/OkHttpClient;->readTimeoutMillis()I

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    iget-object v10, v15, Lׅ/ca1;->B:Lokhttp3/OkHttpClient;

    .line 77
    .line 78
    invoke-virtual {v10}, Lokhttp3/OkHttpClient;->writeTimeoutMillis()I

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    move-object v11, v8

    .line 83
    iget v8, v2, Lׅ/fa1;->Х:I

    .line 84
    .line 85
    move v6, v9

    .line 86
    const/4 v12, 0x1

    .line 87
    iget v9, v2, Lׅ/fa1;->X:I

    .line 88
    .line 89
    iget-object v13, v15, Lׅ/ca1;->B:Lokhttp3/OkHttpClient;

    .line 90
    .line 91
    invoke-virtual {v13}, Lokhttp3/OkHttpClient;->pingIntervalMillis()I

    .line 92
    .line 93
    .line 94
    move-result v13

    .line 95
    iget-object v14, v15, Lׅ/ca1;->B:Lokhttp3/OkHttpClient;

    .line 96
    .line 97
    invoke-virtual {v14}, Lokhttp3/OkHttpClient;->retryOnConnectionFailure()Z

    .line 98
    .line 99
    .line 100
    move-result v14

    .line 101
    iget-object v4, v15, Lׅ/ca1;->B:Lokhttp3/OkHttpClient;

    .line 102
    .line 103
    invoke-virtual {v4}, Lokhttp3/OkHttpClient;->fastFallback()Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    iget-object v11, v15, Lׅ/ca1;->B:Lokhttp3/OkHttpClient;

    .line 108
    .line 109
    invoke-virtual/range {v16 .. v16}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 110
    .line 111
    .line 112
    move-result-object v12

    .line 113
    invoke-virtual {v11, v12}, Lokhttp3/OkHttpClient;->address(Lokhttp3/HttpUrl;)Lokhttp3/Address;

    .line 114
    .line 115
    .line 116
    move-result-object v11

    .line 117
    iget-object v12, v15, Lׅ/ca1;->B:Lokhttp3/OkHttpClient;

    .line 118
    .line 119
    invoke-virtual {v12}, Lokhttp3/OkHttpClient;->getRouteDatabase$okhttp()Lׅ/qj1;

    .line 120
    .line 121
    .line 122
    move-result-object v12

    .line 123
    move-object/from16 v19, v7

    .line 124
    .line 125
    move v7, v10

    .line 126
    move v10, v13

    .line 127
    move-object v13, v11

    .line 128
    move v11, v14

    .line 129
    move-object v14, v12

    .line 130
    move v12, v4

    .line 131
    move-object v4, v0

    .line 132
    invoke-direct/range {v3 .. v16}, Lׅ/ha1;-><init>(Lׅ/g02;Lׅ/ea1;IIIIIZZLokhttp3/Address;Lׅ/qj1;Lׅ/ca1;Lokhttp3/Request;)V

    .line 133
    .line 134
    .line 135
    move-object v0, v3

    .line 136
    move-object/from16 v3, v16

    .line 137
    .line 138
    iget-object v4, v15, Lׅ/ca1;->B:Lokhttp3/OkHttpClient;

    .line 139
    .line 140
    invoke-virtual {v4}, Lokhttp3/OkHttpClient;->fastFallback()Z

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    if-eqz v4, :cond_0

    .line 145
    .line 146
    new-instance v4, Lׅ/b30;

    .line 147
    .line 148
    iget-object v5, v15, Lׅ/ca1;->B:Lokhttp3/OkHttpClient;

    .line 149
    .line 150
    invoke-virtual {v5}, Lokhttp3/OkHttpClient;->getTaskRunner$okhttp()Lׅ/g02;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-direct {v4, v0, v5}, Lׅ/b30;-><init>(Lׅ/ha1;Lׅ/g02;)V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_0
    new-instance v4, Lׅ/ul0;

    .line 159
    .line 160
    const/16 v5, 0x1a

    .line 161
    .line 162
    invoke-direct {v4, v5, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :goto_1
    iput-object v4, v15, Lׅ/ca1;->P:Lׅ/y00;

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_1
    move-object/from16 v19, v7

    .line 169
    .line 170
    :goto_2
    :try_start_1
    iget-boolean v0, v15, Lׅ/ca1;->c:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 171
    .line 172
    if-nez v0, :cond_a

    .line 173
    .line 174
    :try_start_2
    invoke-virtual {v2, v3}, Lׅ/fa1;->proceed(Lokhttp3/Request;)Lokhttp3/Response;

    .line 175
    .line 176
    .line 177
    move-result-object v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 178
    :try_start_3
    invoke-virtual {v0}, Lokhttp3/Response;->newBuilder()Lokhttp3/Response$Builder;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {v0, v3}, Lokhttp3/Response$Builder;->request(Lokhttp3/Request;)Lokhttp3/Response$Builder;

    .line 183
    .line 184
    .line 185
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 186
    if-eqz v17, :cond_2

    .line 187
    .line 188
    :try_start_4
    invoke-static/range {v17 .. v17}, Lׅ/t42;->В(Lokhttp3/Response;)Lokhttp3/Response;

    .line 189
    .line 190
    .line 191
    move-result-object v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 192
    goto :goto_4

    .line 193
    :catchall_0
    move-exception v0

    .line 194
    :goto_3
    const/4 v4, 0x1

    .line 195
    goto/16 :goto_9

    .line 196
    .line 197
    :cond_2
    const/4 v5, 0x0

    .line 198
    :goto_4
    :try_start_5
    invoke-virtual {v0, v5}, Lokhttp3/Response$Builder;->priorResponse(Lokhttp3/Response;)Lokhttp3/Response$Builder;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v0}, Lokhttp3/Response$Builder;->build()Lokhttp3/Response;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    iget-object v3, v15, Lׅ/ca1;->О:Lׅ/v00;

    .line 207
    .line 208
    invoke-virtual {v1, v0, v3}, Lׅ/wi1;->В(Lokhttp3/Response;Lׅ/v00;)Lokhttp3/Request;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    if-nez v4, :cond_5

    .line 213
    .line 214
    if-eqz v3, :cond_4

    .line 215
    .line 216
    iget-boolean v2, v3, Lׅ/v00;->х:Z

    .line 217
    .line 218
    if-eqz v2, :cond_4

    .line 219
    .line 220
    iget-boolean v2, v15, Lׅ/ca1;->p:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 221
    .line 222
    const/4 v12, 0x1

    .line 223
    if-nez v2, :cond_3

    .line 224
    .line 225
    :try_start_6
    iput-boolean v12, v15, Lׅ/ca1;->p:Z

    .line 226
    .line 227
    iget-object v2, v15, Lׅ/ca1;->K:Lׅ/ba1;

    .line 228
    .line 229
    invoke-virtual {v2}, Lokio/AsyncTimeout;->exit()Z

    .line 230
    .line 231
    .line 232
    goto :goto_5

    .line 233
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 234
    .line 235
    const-string v2, "Check failed."

    .line 236
    .line 237
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 241
    :catchall_1
    move-exception v0

    .line 242
    const/4 v12, 0x1

    .line 243
    goto :goto_3

    .line 244
    :cond_4
    :goto_5
    :try_start_7
    iget-object v2, v15, Lׅ/ca1;->y:Lokhttp3/EventListener;

    .line 245
    .line 246
    const/4 v8, 0x0

    .line 247
    invoke-virtual {v2, v15, v0, v8}, Lokhttp3/EventListener;->followUpDecision(Lokhttp3/Call;Lokhttp3/Response;Lokhttp3/Request;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 248
    .line 249
    .line 250
    const/4 v5, 0x0

    .line 251
    invoke-virtual {v15, v5}, Lׅ/ca1;->A(Z)V

    .line 252
    .line 253
    .line 254
    return-object v0

    .line 255
    :catchall_2
    move-exception v0

    .line 256
    const/4 v5, 0x0

    .line 257
    :goto_6
    const/4 v4, 0x0

    .line 258
    goto/16 :goto_9

    .line 259
    .line 260
    :cond_5
    const/4 v5, 0x0

    .line 261
    const/4 v8, 0x0

    .line 262
    const/4 v12, 0x1

    .line 263
    :try_start_8
    invoke-virtual {v4}, Lokhttp3/Request;->body()Lokhttp3/RequestBody;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    if-eqz v3, :cond_6

    .line 268
    .line 269
    invoke-virtual {v3}, Lokhttp3/RequestBody;->isOneShot()Z

    .line 270
    .line 271
    .line 272
    move-result v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 273
    if-eqz v3, :cond_6

    .line 274
    .line 275
    :try_start_9
    iget-object v2, v15, Lׅ/ca1;->y:Lokhttp3/EventListener;

    .line 276
    .line 277
    invoke-virtual {v2, v15, v0, v8}, Lokhttp3/EventListener;->followUpDecision(Lokhttp3/Call;Lokhttp3/Response;Lokhttp3/Request;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 278
    .line 279
    .line 280
    invoke-virtual {v15, v5}, Lׅ/ca1;->A(Z)V

    .line 281
    .line 282
    .line 283
    return-object v0

    .line 284
    :catchall_3
    move-exception v0

    .line 285
    goto :goto_6

    .line 286
    :cond_6
    :try_start_a
    invoke-virtual {v0}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-static {v3}, Lׅ/tb2;->B(Ljava/io/Closeable;)V

    .line 291
    .line 292
    .line 293
    add-int/lit8 v3, v18, 0x1

    .line 294
    .line 295
    const/16 v6, 0x14

    .line 296
    .line 297
    if-gt v3, v6, :cond_7

    .line 298
    .line 299
    iget-object v6, v15, Lׅ/ca1;->y:Lokhttp3/EventListener;

    .line 300
    .line 301
    invoke-virtual {v6, v15, v0, v4}, Lokhttp3/EventListener;->followUpDecision(Lokhttp3/Call;Lokhttp3/Response;Lokhttp3/Request;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 302
    .line 303
    .line 304
    invoke-virtual {v15, v12}, Lׅ/ca1;->A(Z)V

    .line 305
    .line 306
    .line 307
    move-object/from16 v17, v0

    .line 308
    .line 309
    move/from16 v18, v3

    .line 310
    .line 311
    move-object v3, v4

    .line 312
    move-object v5, v8

    .line 313
    move-object/from16 v7, v19

    .line 314
    .line 315
    const/4 v0, 0x1

    .line 316
    :goto_7
    const/4 v6, 0x1

    .line 317
    goto/16 :goto_0

    .line 318
    .line 319
    :cond_7
    :try_start_b
    iget-object v2, v15, Lׅ/ca1;->y:Lokhttp3/EventListener;

    .line 320
    .line 321
    invoke-virtual {v2, v15, v0, v8}, Lokhttp3/EventListener;->followUpDecision(Lokhttp3/Call;Lokhttp3/Response;Lokhttp3/Request;)V

    .line 322
    .line 323
    .line 324
    new-instance v0, Ljava/net/ProtocolException;

    .line 325
    .line 326
    new-instance v2, Ljava/lang/StringBuilder;

    .line 327
    .line 328
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 329
    .line 330
    .line 331
    const-string v4, "Too many follow-up requests: "

    .line 332
    .line 333
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    throw v0

    .line 347
    :catch_0
    move-exception v0

    .line 348
    const/4 v5, 0x0

    .line 349
    const/4 v8, 0x0

    .line 350
    const/4 v12, 0x1

    .line 351
    invoke-virtual {v1, v0, v15, v3}, Lׅ/wi1;->B(Ljava/io/IOException;Lׅ/ca1;Lokhttp3/Request;)Z

    .line 352
    .line 353
    .line 354
    move-result v4

    .line 355
    iget-object v6, v15, Lׅ/ca1;->y:Lokhttp3/EventListener;

    .line 356
    .line 357
    invoke-virtual {v6, v15, v0, v4}, Lokhttp3/EventListener;->retryDecision(Lokhttp3/Call;Ljava/io/IOException;Z)V

    .line 358
    .line 359
    .line 360
    if-nez v4, :cond_9

    .line 361
    .line 362
    sget-object v2, Lׅ/tb2;->В:[B

    .line 363
    .line 364
    const-string v2, "suppressed"

    .line 365
    .line 366
    move-object/from16 v4, v19

    .line 367
    .line 368
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 376
    .line 377
    .line 378
    move-result v3

    .line 379
    if-eqz v3, :cond_8

    .line 380
    .line 381
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v3

    .line 385
    check-cast v3, Ljava/lang/Exception;

    .line 386
    .line 387
    invoke-static {v0, v3}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 388
    .line 389
    .line 390
    goto :goto_8

    .line 391
    :cond_8
    throw v0

    .line 392
    :cond_9
    move-object/from16 v4, v19

    .line 393
    .line 394
    const-string v6, "<this>"

    .line 395
    .line 396
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    new-instance v7, Ljava/util/ArrayList;

    .line 400
    .line 401
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 402
    .line 403
    .line 404
    move-result v6

    .line 405
    add-int/2addr v6, v12

    .line 406
    invoke-direct {v7, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 410
    .line 411
    .line 412
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 413
    .line 414
    .line 415
    invoke-virtual {v15, v12}, Lׅ/ca1;->A(Z)V

    .line 416
    .line 417
    .line 418
    move-object v5, v8

    .line 419
    const/4 v0, 0x0

    .line 420
    goto :goto_7

    .line 421
    :cond_a
    const/4 v12, 0x1

    .line 422
    :try_start_c
    new-instance v0, Ljava/io/IOException;

    .line 423
    .line 424
    const-string v2, "Canceled"

    .line 425
    .line 426
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 430
    :goto_9
    invoke-virtual {v15, v4}, Lׅ/ca1;->A(Z)V

    .line 431
    .line 432
    .line 433
    throw v0

    .line 434
    :catchall_4
    move-exception v0

    .line 435
    goto :goto_a

    .line 436
    :cond_b
    :try_start_d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 437
    .line 438
    const-string v2, "Check failed."

    .line 439
    .line 440
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    throw v0

    .line 444
    :cond_c
    const-string v0, "cannot make a new request because the previous response is still open: please call response.close()"

    .line 445
    .line 446
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 447
    .line 448
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    throw v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 452
    :goto_a
    monitor-exit v15

    .line 453
    throw v0

    .line 454
    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 455
    .line 456
    const-string v2, "Check failed."

    .line 457
    .line 458
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    throw v0
.end method

.method public final В(Lokhttp3/Response;Lׅ/v00;)Lokhttp3/Request;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p2}, Lׅ/v00;->А()Lׅ/da1;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    iget-object v1, v1, Lׅ/da1;->А:Lokhttp3/Route;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v1, v0

    .line 12
    :goto_0
    invoke-virtual {p1}, Lokhttp3/Response;->code()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Lokhttp3/Request;->method()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x1

    .line 26
    const/16 v6, 0x134

    .line 27
    .line 28
    const/16 v7, 0x133

    .line 29
    .line 30
    if-eq v2, v7, :cond_e

    .line 31
    .line 32
    if-eq v2, v6, :cond_e

    .line 33
    .line 34
    const/16 v8, 0x191

    .line 35
    .line 36
    if-eq v2, v8, :cond_d

    .line 37
    .line 38
    const/16 v8, 0x1a5

    .line 39
    .line 40
    if-eq v2, v8, :cond_a

    .line 41
    .line 42
    const/16 p2, 0x1f7

    .line 43
    .line 44
    if-eq v2, p2, :cond_8

    .line 45
    .line 46
    const/16 p2, 0x197

    .line 47
    .line 48
    if-eq v2, p2, :cond_6

    .line 49
    .line 50
    const/16 p2, 0x198

    .line 51
    .line 52
    if-eq v2, p2, :cond_1

    .line 53
    .line 54
    packed-switch v2, :pswitch_data_0

    .line 55
    .line 56
    .line 57
    goto/16 :goto_1

    .line 58
    .line 59
    :cond_1
    iget-object v1, p0, Lׅ/wi1;->В:Lokhttp3/OkHttpClient;

    .line 60
    .line 61
    invoke-virtual {v1}, Lokhttp3/OkHttpClient;->retryOnConnectionFailure()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_2

    .line 66
    .line 67
    goto/16 :goto_1

    .line 68
    .line 69
    :cond_2
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, Lokhttp3/Request;->body()Lokhttp3/RequestBody;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    invoke-virtual {v1}, Lokhttp3/RequestBody;->isOneShot()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_3

    .line 84
    .line 85
    goto/16 :goto_1

    .line 86
    .line 87
    :cond_3
    invoke-virtual {p1}, Lokhttp3/Response;->priorResponse()Lokhttp3/Response;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eqz v1, :cond_4

    .line 92
    .line 93
    invoke-virtual {v1}, Lokhttp3/Response;->code()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-ne v1, p2, :cond_4

    .line 98
    .line 99
    goto/16 :goto_1

    .line 100
    .line 101
    :cond_4
    invoke-static {p1, v4}, Lׅ/wi1;->А(Lokhttp3/Response;I)I

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    if-lez p2, :cond_5

    .line 106
    .line 107
    goto/16 :goto_1

    .line 108
    .line 109
    :cond_5
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    return-object p1

    .line 114
    :cond_6
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1}, Lokhttp3/Route;->proxy()Ljava/net/Proxy;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {p2}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    sget-object v0, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    .line 126
    .line 127
    if-ne p2, v0, :cond_7

    .line 128
    .line 129
    iget-object p2, p0, Lׅ/wi1;->В:Lokhttp3/OkHttpClient;

    .line 130
    .line 131
    invoke-virtual {p2}, Lokhttp3/OkHttpClient;->proxyAuthenticator()Lokhttp3/Authenticator;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-interface {p2, v1, p1}, Lokhttp3/Authenticator;->authenticate(Lokhttp3/Route;Lokhttp3/Response;)Lokhttp3/Request;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    return-object p1

    .line 140
    :cond_7
    new-instance p1, Ljava/net/ProtocolException;

    .line 141
    .line 142
    const-string p2, "Received HTTP_PROXY_AUTH (407) code while not using proxy"

    .line 143
    .line 144
    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw p1

    .line 148
    :cond_8
    invoke-virtual {p1}, Lokhttp3/Response;->priorResponse()Lokhttp3/Response;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    if-eqz v1, :cond_9

    .line 153
    .line 154
    invoke-virtual {v1}, Lokhttp3/Response;->code()I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-ne v1, p2, :cond_9

    .line 159
    .line 160
    goto/16 :goto_1

    .line 161
    .line 162
    :cond_9
    const p2, 0x7fffffff

    .line 163
    .line 164
    .line 165
    invoke-static {p1, p2}, Lׅ/wi1;->А(Lokhttp3/Response;I)I

    .line 166
    .line 167
    .line 168
    move-result p2

    .line 169
    if-nez p2, :cond_12

    .line 170
    .line 171
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    return-object p1

    .line 176
    :cond_a
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v1}, Lokhttp3/Request;->body()Lokhttp3/RequestBody;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    if-eqz v1, :cond_b

    .line 185
    .line 186
    invoke-virtual {v1}, Lokhttp3/RequestBody;->isOneShot()Z

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    if-eqz v1, :cond_b

    .line 191
    .line 192
    goto/16 :goto_1

    .line 193
    .line 194
    :cond_b
    if-eqz p2, :cond_12

    .line 195
    .line 196
    iget-object v1, p2, Lׅ/v00;->А:Lׅ/y00;

    .line 197
    .line 198
    invoke-interface {v1}, Lׅ/y00;->A()Lׅ/vj1;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    check-cast v1, Lׅ/ha1;

    .line 203
    .line 204
    iget-object v1, v1, Lׅ/ha1;->у:Lokhttp3/Address;

    .line 205
    .line 206
    invoke-virtual {v1}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-virtual {v1}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    iget-object v2, p2, Lׅ/v00;->A:Lׅ/x00;

    .line 215
    .line 216
    invoke-interface {v2}, Lׅ/x00;->y()Lׅ/w00;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-interface {v2}, Lׅ/w00;->х()Lokhttp3/Route;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    invoke-virtual {v2}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-virtual {v2}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    if-eqz v1, :cond_c

    .line 241
    .line 242
    goto :goto_1

    .line 243
    :cond_c
    invoke-virtual {p2}, Lׅ/v00;->А()Lׅ/da1;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    monitor-enter p2

    .line 248
    :try_start_0
    iput-boolean v5, p2, Lׅ/da1;->Н:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 249
    .line 250
    monitor-exit p2

    .line 251
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    return-object p1

    .line 256
    :catchall_0
    move-exception p1

    .line 257
    monitor-exit p2

    .line 258
    throw p1

    .line 259
    :cond_d
    iget-object p2, p0, Lׅ/wi1;->В:Lokhttp3/OkHttpClient;

    .line 260
    .line 261
    invoke-virtual {p2}, Lokhttp3/OkHttpClient;->authenticator()Lokhttp3/Authenticator;

    .line 262
    .line 263
    .line 264
    move-result-object p2

    .line 265
    invoke-interface {p2, v1, p1}, Lokhttp3/Authenticator;->authenticate(Lokhttp3/Route;Lokhttp3/Response;)Lokhttp3/Request;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    return-object p1

    .line 270
    :cond_e
    :pswitch_0
    const-string p2, "PROPFIND"

    .line 271
    .line 272
    iget-object v1, p0, Lׅ/wi1;->В:Lokhttp3/OkHttpClient;

    .line 273
    .line 274
    invoke-virtual {v1}, Lokhttp3/OkHttpClient;->followRedirects()Z

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    if-nez v2, :cond_f

    .line 279
    .line 280
    goto :goto_1

    .line 281
    :cond_f
    const-string v2, "Location"

    .line 282
    .line 283
    const/4 v8, 0x2

    .line 284
    invoke-static {p1, v2, v0, v8, v0}, Lokhttp3/Response;->header$default(Lokhttp3/Response;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    if-nez v2, :cond_10

    .line 289
    .line 290
    goto :goto_1

    .line 291
    :cond_10
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    invoke-virtual {v8}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 296
    .line 297
    .line 298
    move-result-object v8

    .line 299
    invoke-virtual {v8, v2}, Lokhttp3/HttpUrl;->resolve(Ljava/lang/String;)Lokhttp3/HttpUrl;

    .line 300
    .line 301
    .line 302
    move-result-object v2

    .line 303
    if-nez v2, :cond_11

    .line 304
    .line 305
    goto :goto_1

    .line 306
    :cond_11
    invoke-virtual {v2}, Lokhttp3/HttpUrl;->scheme()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v8

    .line 310
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 311
    .line 312
    .line 313
    move-result-object v9

    .line 314
    invoke-virtual {v9}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 315
    .line 316
    .line 317
    move-result-object v9

    .line 318
    invoke-virtual {v9}, Lokhttp3/HttpUrl;->scheme()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v9

    .line 322
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v8

    .line 326
    if-nez v8, :cond_13

    .line 327
    .line 328
    invoke-virtual {v1}, Lokhttp3/OkHttpClient;->followSslRedirects()Z

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    if-nez v1, :cond_13

    .line 333
    .line 334
    :cond_12
    :goto_1
    return-object v0

    .line 335
    :cond_13
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    invoke-virtual {v1}, Lokhttp3/Request;->newBuilder()Lokhttp3/Request$Builder;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-static {v3}, Lׅ/pl2;->q(Ljava/lang/String;)Z

    .line 344
    .line 345
    .line 346
    move-result v8

    .line 347
    if-eqz v8, :cond_18

    .line 348
    .line 349
    invoke-virtual {p1}, Lokhttp3/Response;->code()I

    .line 350
    .line 351
    .line 352
    move-result v8

    .line 353
    invoke-virtual {v3, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v9

    .line 357
    if-nez v9, :cond_14

    .line 358
    .line 359
    if-eq v8, v6, :cond_14

    .line 360
    .line 361
    if-ne v8, v7, :cond_15

    .line 362
    .line 363
    :cond_14
    const/4 v4, 0x1

    .line 364
    :cond_15
    invoke-virtual {v3, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result p2

    .line 368
    if-nez p2, :cond_16

    .line 369
    .line 370
    if-eq v8, v6, :cond_16

    .line 371
    .line 372
    if-eq v8, v7, :cond_16

    .line 373
    .line 374
    const-string p2, "GET"

    .line 375
    .line 376
    invoke-virtual {v1, p2, v0}, Lokhttp3/Request$Builder;->method(Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    .line 377
    .line 378
    .line 379
    goto :goto_2

    .line 380
    :cond_16
    if-eqz v4, :cond_17

    .line 381
    .line 382
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 383
    .line 384
    .line 385
    move-result-object p2

    .line 386
    invoke-virtual {p2}, Lokhttp3/Request;->body()Lokhttp3/RequestBody;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    :cond_17
    invoke-virtual {v1, v3, v0}, Lokhttp3/Request$Builder;->method(Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    .line 391
    .line 392
    .line 393
    :goto_2
    if-nez v4, :cond_18

    .line 394
    .line 395
    const-string p2, "Transfer-Encoding"

    .line 396
    .line 397
    invoke-virtual {v1, p2}, Lokhttp3/Request$Builder;->removeHeader(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 398
    .line 399
    .line 400
    const-string p2, "Content-Length"

    .line 401
    .line 402
    invoke-virtual {v1, p2}, Lokhttp3/Request$Builder;->removeHeader(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 403
    .line 404
    .line 405
    const-string p2, "Content-Type"

    .line 406
    .line 407
    invoke-virtual {v1, p2}, Lokhttp3/Request$Builder;->removeHeader(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 408
    .line 409
    .line 410
    :cond_18
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 411
    .line 412
    .line 413
    move-result-object p1

    .line 414
    invoke-virtual {p1}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 415
    .line 416
    .line 417
    move-result-object p1

    .line 418
    invoke-static {p1, v2}, Lׅ/vb2;->В(Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)Z

    .line 419
    .line 420
    .line 421
    move-result p1

    .line 422
    if-nez p1, :cond_19

    .line 423
    .line 424
    const-string p1, "Authorization"

    .line 425
    .line 426
    invoke-virtual {v1, p1}, Lokhttp3/Request$Builder;->removeHeader(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 427
    .line 428
    .line 429
    :cond_19
    invoke-virtual {v1, v2}, Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;

    .line 430
    .line 431
    .line 432
    move-result-object p1

    .line 433
    invoke-virtual {p1}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 434
    .line 435
    .line 436
    move-result-object p1

    .line 437
    return-object p1

    .line 438
    nop

    .line 439
    :pswitch_data_0
    .packed-switch 0x12c
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
