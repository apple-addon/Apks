.class public final LO7/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzk/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lzk/b<",
        "Lv6/a$a;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Lzk/c;


# direct methods
.method public static a(JLjava/lang/String;)V
    .locals 6

    .line 1
    :try_start_0
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    const-string v1, "^http:"

    .line 4
    .line 5
    const-string v2, "https:"

    .line 6
    .line 7
    invoke-virtual {p2, v1, v2}, Ljava/lang/String;->replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {v0, p2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    sget-object p2, Landroid/util/Patterns;->WEB_URL:Ljava/util/regex/Pattern;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p2, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p2}, Ljava/util/regex/Matcher;->matches()Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_4

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Ljavax/net/ssl/HttpsURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    :try_start_1
    const-string v1, "GET"

    .line 43
    .line 44
    invoke-virtual {p2, v1}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/16 v1, 0x1388

    .line 48
    .line 49
    invoke-virtual {p2, v1}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, v1}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 53
    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-virtual {p2, v1}, Ljava/net/URLConnection;->setUseCaches(Z)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    invoke-virtual {p2}, Ljava/net/URLConnection;->getContentLengthLong()J

    .line 64
    .line 65
    .line 66
    move-result-wide v2

    .line 67
    const-wide/32 v4, 0xa00000

    .line 68
    .line 69
    .line 70
    cmp-long v2, v2, v4

    .line 71
    .line 72
    if-lez v2, :cond_0

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catchall_0
    move-exception p0

    .line 79
    goto :goto_2

    .line 80
    :cond_0
    const/16 v2, 0xc8

    .line 81
    .line 82
    if-ne v1, v2, :cond_2

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 88
    .line 89
    .line 90
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    :try_start_2
    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-static {v0, p0, p1, v1}, Li7/a;->p(Ljava/lang/String;JLjava/io/InputStream;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 96
    .line 97
    .line 98
    if-eqz v1, :cond_3

    .line 99
    .line 100
    :try_start_3
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :catchall_1
    move-exception p0

    .line 105
    if-eqz v1, :cond_1

    .line 106
    .line 107
    :try_start_4
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :catchall_2
    move-exception p1

    .line 112
    :try_start_5
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    :cond_1
    :goto_0
    throw p0

    .line 116
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 117
    .line 118
    .line 119
    :cond_3
    :goto_1
    :try_start_6
    invoke-virtual {p2}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :goto_2
    invoke-virtual {p2}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 124
    .line 125
    .line 126
    throw p0

    .line 127
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 128
    .line 129
    .line 130
    :catch_0
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lv6/a$a;

    .line 4
    .line 5
    iget-wide v1, v0, Lv6/a$a;->d:J

    .line 6
    .line 7
    invoke-static {v1, v2}, Li7/a;->m(J)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, Lv6/a$a;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v1}, Li7/e;->e(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_e

    .line 18
    .line 19
    iget-wide v3, v0, Lv6/a$a;->d:J

    .line 20
    .line 21
    iget-object v1, v0, Lv6/a$a;->b:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto/16 :goto_8

    .line 27
    .line 28
    :cond_0
    invoke-static {v1}, Li7/e;->e(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_1

    .line 33
    .line 34
    invoke-static {v3, v4}, Li7/a;->h(J)Z

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-static {v3, v4}, Li7/a;->i(J)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    :goto_0
    if-eqz v6, :cond_2

    .line 44
    .line 45
    sget-object v5, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 46
    .line 47
    goto/16 :goto_8

    .line 48
    .line 49
    :cond_2
    invoke-static {}, Li7/b;->values()[Li7/b;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    new-instance v7, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-static {v1}, Li7/e;->e(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-nez v8, :cond_4

    .line 63
    .line 64
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    :cond_3
    :goto_1
    move-object v5, v7

    .line 68
    goto/16 :goto_8

    .line 69
    .line 70
    :cond_4
    invoke-static {v1}, Li7/a;->e(Ljava/lang/String;)Li7/i;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    if-nez v8, :cond_5

    .line 75
    .line 76
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    invoke-static {v3, v4}, Li7/a;->i(J)Z

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    const/4 v10, 0x1

    .line 85
    if-eqz v9, :cond_7

    .line 86
    .line 87
    invoke-static {v1}, Li7/e;->e(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v9

    .line 91
    if-eqz v9, :cond_6

    .line 92
    .line 93
    invoke-static {v3, v4}, Li7/a;->h(J)Z

    .line 94
    .line 95
    .line 96
    move-result v9

    .line 97
    goto :goto_2

    .line 98
    :cond_6
    invoke-static {v3, v4}, Li7/a;->i(J)Z

    .line 99
    .line 100
    .line 101
    move-result v9

    .line 102
    :goto_2
    if-nez v9, :cond_7

    .line 103
    .line 104
    move v9, v10

    .line 105
    goto :goto_3

    .line 106
    :cond_7
    move v9, v2

    .line 107
    :goto_3
    if-eqz v9, :cond_8

    .line 108
    .line 109
    invoke-static {v3, v4}, Li7/a;->d(J)Ljava/io/File;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    invoke-virtual {v3}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    :cond_8
    iget v3, v8, Li7/i;->a:I

    .line 118
    .line 119
    if-lez v3, :cond_9

    .line 120
    .line 121
    iget v4, v8, Li7/i;->b:I

    .line 122
    .line 123
    if-lez v4, :cond_9

    .line 124
    .line 125
    int-to-float v4, v4

    .line 126
    int-to-float v3, v3

    .line 127
    div-float/2addr v4, v3

    .line 128
    goto :goto_4

    .line 129
    :cond_9
    const/high16 v4, 0x3f800000    # 1.0f

    .line 130
    .line 131
    :goto_4
    invoke-static {v10, v10, v1}, Li7/a;->n(IILjava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    if-nez v3, :cond_a

    .line 136
    .line 137
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_a
    move v3, v2

    .line 142
    :goto_5
    array-length v10, v6

    .line 143
    if-ge v3, v10, :cond_3

    .line 144
    .line 145
    aget-object v10, v6, v3

    .line 146
    .line 147
    invoke-virtual {v10}, Li7/b;->a()I

    .line 148
    .line 149
    .line 150
    move-result v10

    .line 151
    int-to-float v11, v10

    .line 152
    mul-float/2addr v11, v4

    .line 153
    float-to-int v11, v11

    .line 154
    iget-boolean v12, v8, Li7/i;->c:Z

    .line 155
    .line 156
    invoke-static {v10, v11, v12}, Li7/a;->a(IIZ)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v12

    .line 160
    if-eqz v9, :cond_c

    .line 161
    .line 162
    array-length v13, v5

    .line 163
    move v14, v2

    .line 164
    :goto_6
    if-ge v14, v13, :cond_c

    .line 165
    .line 166
    aget-object v15, v5, v14

    .line 167
    .line 168
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v15

    .line 172
    invoke-virtual {v15, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v15

    .line 176
    if-eqz v15, :cond_b

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_b
    add-int/lit8 v14, v14, 0x1

    .line 180
    .line 181
    goto :goto_6

    .line 182
    :cond_c
    invoke-static {v10, v11, v1}, Li7/a;->n(IILjava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v10

    .line 186
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    :goto_7
    add-int/lit8 v3, v3, 0x1

    .line 190
    .line 191
    goto :goto_5

    .line 192
    :goto_8
    if-eqz v5, :cond_d

    .line 193
    .line 194
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 195
    .line 196
    .line 197
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_d

    .line 209
    .line 210
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    check-cast v2, Ljava/lang/String;

    .line 215
    .line 216
    iget-wide v3, v0, Lv6/a$a;->d:J

    .line 217
    .line 218
    invoke-static {v3, v4, v2}, LO7/e;->a(JLjava/lang/String;)V

    .line 219
    .line 220
    .line 221
    goto :goto_9

    .line 222
    :catch_0
    :cond_d
    :goto_a
    move-object/from16 v1, p0

    .line 223
    .line 224
    goto/16 :goto_11

    .line 225
    .line 226
    :cond_e
    iget-object v1, v0, Lv6/a$a;->b:Ljava/lang/String;

    .line 227
    .line 228
    if-nez v1, :cond_f

    .line 229
    .line 230
    goto :goto_b

    .line 231
    :cond_f
    invoke-static {v1}, Li7/a;->e(Ljava/lang/String;)Li7/i;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    if-eqz v1, :cond_10

    .line 236
    .line 237
    iget v3, v1, Li7/i;->a:I

    .line 238
    .line 239
    if-lez v3, :cond_10

    .line 240
    .line 241
    iget v1, v1, Li7/i;->b:I

    .line 242
    .line 243
    if-lez v1, :cond_10

    .line 244
    .line 245
    iget-wide v1, v0, Lv6/a$a;->d:J

    .line 246
    .line 247
    iget-object v0, v0, Lv6/a$a;->b:Ljava/lang/String;

    .line 248
    .line 249
    invoke-static {v1, v2, v0}, LO7/e;->a(JLjava/lang/String;)V

    .line 250
    .line 251
    .line 252
    goto :goto_a

    .line 253
    :cond_10
    :goto_b
    iget-wide v3, v0, Lv6/a$a;->d:J

    .line 254
    .line 255
    iget-object v0, v0, Lv6/a$a;->b:Ljava/lang/String;

    .line 256
    .line 257
    :try_start_0
    new-instance v1, Ljava/net/URL;

    .line 258
    .line 259
    const-string v5, "^http:"

    .line 260
    .line 261
    const-string v6, "https:"

    .line 262
    .line 263
    invoke-virtual {v0, v5, v6}, Ljava/lang/String;->replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    invoke-direct {v1, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    sget-object v0, Landroid/util/Patterns;->WEB_URL:Ljava/util/regex/Pattern;

    .line 271
    .line 272
    invoke-virtual {v1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v5

    .line 276
    invoke-virtual {v0, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-nez v0, :cond_11

    .line 285
    .line 286
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    goto :goto_a

    .line 290
    :cond_11
    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    move-object v5, v0

    .line 295
    check-cast v5, Ljavax/net/ssl/HttpsURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 296
    .line 297
    :try_start_1
    const-string v0, "GET"

    .line 298
    .line 299
    invoke-virtual {v5, v0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    const/16 v0, 0x1388

    .line 303
    .line 304
    invoke-virtual {v5, v0}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v5, v0}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v5, v2}, Ljava/net/URLConnection;->setUseCaches(Z)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    const/16 v6, 0xc8

    .line 318
    .line 319
    if-eq v0, v6, :cond_12

    .line 320
    .line 321
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 322
    .line 323
    .line 324
    :goto_c
    :try_start_2
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 325
    .line 326
    .line 327
    goto :goto_a

    .line 328
    :catchall_0
    move-exception v0

    .line 329
    goto :goto_10

    .line 330
    :cond_12
    :try_start_3
    invoke-virtual {v5}, Ljava/net/URLConnection;->getContentLengthLong()J

    .line 331
    .line 332
    .line 333
    move-result-wide v0

    .line 334
    const-wide/32 v6, 0xa00000

    .line 335
    .line 336
    .line 337
    cmp-long v0, v0, v6

    .line 338
    .line 339
    if-lez v0, :cond_13

    .line 340
    .line 341
    goto :goto_c

    .line 342
    :cond_13
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 343
    .line 344
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v5}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 348
    .line 349
    .line 350
    move-result-object v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 351
    const/16 v6, 0x2000

    .line 352
    .line 353
    :try_start_4
    new-array v6, v6, [B

    .line 354
    .line 355
    move v7, v2

    .line 356
    :goto_d
    invoke-virtual {v1, v6}, Ljava/io/InputStream;->read([B)I

    .line 357
    .line 358
    .line 359
    move-result v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 360
    if-lez v8, :cond_15

    .line 361
    .line 362
    add-int/2addr v7, v8

    .line 363
    const/high16 v9, 0xa00000

    .line 364
    .line 365
    if-le v7, v9, :cond_14

    .line 366
    .line 367
    :try_start_5
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 368
    .line 369
    .line 370
    goto :goto_c

    .line 371
    :cond_14
    :try_start_6
    invoke-virtual {v0, v6, v2, v8}, Ljava/io/ByteArrayOutputStream;->write([BII)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 372
    .line 373
    .line 374
    goto :goto_d

    .line 375
    :catchall_1
    move-exception v0

    .line 376
    move-object v2, v0

    .line 377
    goto :goto_e

    .line 378
    :cond_15
    :try_start_7
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    array-length v1, v0

    .line 386
    invoke-static {v3, v4, v0}, Li7/a;->o(J[B)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 387
    .line 388
    .line 389
    goto :goto_c

    .line 390
    :goto_e
    if-eqz v1, :cond_16

    .line 391
    .line 392
    :try_start_8
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 393
    .line 394
    .line 395
    goto :goto_f

    .line 396
    :catchall_2
    move-exception v0

    .line 397
    :try_start_9
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 398
    .line 399
    .line 400
    :cond_16
    :goto_f
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 401
    :goto_10
    :try_start_a
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 402
    .line 403
    .line 404
    throw v0
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_0

    .line 405
    :goto_11
    iget-object v0, v1, LO7/e;->a:Lzk/c;

    .line 406
    .line 407
    const-wide/16 v1, 0x1

    .line 408
    .line 409
    invoke-interface {v0, v1, v2}, Lzk/c;->s(J)V

    .line 410
    .line 411
    .line 412
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 2

    .line 1
    iput-object p1, p0, LO7/e;->a:Lzk/c;

    .line 2
    .line 3
    const-wide/16 v0, 0x1

    .line 4
    .line 5
    invoke-interface {p1, v0, v1}, Lzk/c;->s(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method
