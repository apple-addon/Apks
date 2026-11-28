.class public final Lׅ/xp;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public B:Lׅ/bq;

.field public final А:Lׅ/s52;

.field public В:Lׅ/rp;

.field public х:Ljava/nio/charset/Charset;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/s52;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, v0, Lׅ/s52;->B:Ljava/lang/Object;

    .line 15
    .line 16
    const/16 v1, 0x400

    .line 17
    .line 18
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, v0, Lׅ/s52;->А:Ljava/lang/Object;

    .line 31
    .line 32
    iput-object v0, p0, Lׅ/xp;->А:Lׅ/s52;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final B(Lׅ/vp;)Lׅ/aq;
    .locals 12

    .line 1
    const-string v0, "CueParser"

    .line 2
    .line 3
    new-instance v1, Lׅ/aq;

    .line 4
    .line 5
    const-string v2, ""

    .line 6
    .line 7
    invoke-direct {v1}, Lׅ/aq;-><init>()V

    .line 8
    .line 9
    .line 10
    move-object v3, v1

    .line 11
    :cond_0
    const/4 v4, 0x0

    .line 12
    :try_start_0
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    const/4 v6, -0x1

    .line 17
    if-eq v5, v6, :cond_6

    .line 18
    .line 19
    const/16 v7, 0x9

    .line 20
    .line 21
    packed-switch v5, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    goto/16 :goto_0

    .line 25
    .line 26
    :pswitch_0
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-ne v5, v7, :cond_5

    .line 31
    .line 32
    iget v5, p1, Lׅ/vp;->K:I

    .line 33
    .line 34
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    if-ne v8, v7, :cond_5

    .line 39
    .line 40
    iget v8, p1, Lׅ/vp;->K:I

    .line 41
    .line 42
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 46
    .line 47
    .line 48
    move-result v9

    .line 49
    if-ne v9, v7, :cond_5

    .line 50
    .line 51
    iget v9, p1, Lׅ/vp;->K:I

    .line 52
    .line 53
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    if-ne v10, v7, :cond_5

    .line 61
    .line 62
    iget v7, p1, Lׅ/vp;->K:I

    .line 63
    .line 64
    if-nez v5, :cond_1

    .line 65
    .line 66
    goto/16 :goto_0

    .line 67
    .line 68
    :cond_1
    iget-object v10, p0, Lׅ/xp;->B:Lׅ/bq;

    .line 69
    .line 70
    if-eqz v10, :cond_5

    .line 71
    .line 72
    new-instance v11, Lׅ/up;

    .line 73
    .line 74
    invoke-direct {v11, v5, v8, v9, v7}, Lׅ/up;-><init>(IIII)V

    .line 75
    .line 76
    .line 77
    iget-object v5, v10, Lׅ/bq;->x:Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    goto/16 :goto_0

    .line 83
    .line 84
    :catchall_0
    move-exception p1

    .line 85
    goto/16 :goto_4

    .line 86
    .line 87
    :catch_0
    move-exception p1

    .line 88
    goto/16 :goto_2

    .line 89
    .line 90
    :catch_1
    move-exception p1

    .line 91
    goto/16 :goto_3

    .line 92
    .line 93
    :pswitch_1
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-ne v5, v7, :cond_3

    .line 98
    .line 99
    iget v5, p1, Lׅ/vp;->K:I

    .line 100
    .line 101
    iget-object v7, p0, Lׅ/xp;->В:Lׅ/rp;

    .line 102
    .line 103
    if-eqz v7, :cond_2

    .line 104
    .line 105
    new-instance v3, Lׅ/bq;

    .line 106
    .line 107
    invoke-direct {v3, v5}, Lׅ/bq;-><init>(I)V

    .line 108
    .line 109
    .line 110
    iput-object v3, p0, Lׅ/xp;->B:Lׅ/bq;

    .line 111
    .line 112
    iget-object v5, p0, Lׅ/xp;->В:Lׅ/rp;

    .line 113
    .line 114
    iget-object v5, v5, Lׅ/rp;->B:Ljava/util/ArrayList;

    .line 115
    .line 116
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    goto/16 :goto_0

    .line 120
    .line 121
    :cond_2
    const-string v5, "No valid file for track"

    .line 122
    .line 123
    invoke-static {v0, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    goto/16 :goto_0

    .line 127
    .line 128
    :cond_3
    new-instance v7, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string v8, "Unexpected token="

    .line 134
    .line 135
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    invoke-static {v0, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    goto/16 :goto_0

    .line 149
    .line 150
    :pswitch_2
    invoke-virtual {p0, p1}, Lׅ/xp;->В(Lׅ/vp;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    if-eqz v5, :cond_4

    .line 155
    .line 156
    new-instance v7, Lׅ/rp;

    .line 157
    .line 158
    invoke-direct {v7, v5}, Lׅ/rp;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    iput-object v7, p0, Lׅ/xp;->В:Lׅ/rp;

    .line 162
    .line 163
    iget-object v5, v1, Lׅ/aq;->X:Ljava/util/ArrayList;

    .line 164
    .line 165
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    iput-object v4, p0, Lׅ/xp;->B:Lׅ/bq;

    .line 169
    .line 170
    goto/16 :goto_0

    .line 171
    .line 172
    :cond_4
    const-string v5, "Invalid FILE"

    .line 173
    .line 174
    invoke-static {v0, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 175
    .line 176
    .line 177
    goto/16 :goto_0

    .line 178
    .line 179
    :pswitch_3
    invoke-virtual {p0, p1}, Lׅ/xp;->В(Lׅ/vp;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    iput-object v5, v3, Lׅ/r6;->A:Ljava/lang/Object;

    .line 184
    .line 185
    goto :goto_0

    .line 186
    :pswitch_4
    invoke-virtual {p0, p1}, Lׅ/xp;->В(Lׅ/vp;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    iput-object v5, v3, Lׅ/r6;->B:Ljava/lang/Object;

    .line 191
    .line 192
    goto :goto_0

    .line 193
    :pswitch_5
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    const/4 v8, 0x1

    .line 198
    const/16 v9, 0x12

    .line 199
    .line 200
    packed-switch v5, :pswitch_data_1

    .line 201
    .line 202
    .line 203
    goto :goto_0

    .line 204
    :pswitch_6
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    if-ne v5, v9, :cond_5

    .line 209
    .line 210
    iget-object v5, p0, Lׅ/xp;->B:Lׅ/bq;

    .line 211
    .line 212
    if-eqz v5, :cond_5

    .line 213
    .line 214
    iget v7, p1, Lׅ/vp;->Н:F

    .line 215
    .line 216
    iput v7, v5, Lׅ/bq;->H:F

    .line 217
    .line 218
    iput-boolean v8, v5, Lׅ/bq;->y:Z

    .line 219
    .line 220
    goto :goto_0

    .line 221
    :pswitch_7
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 222
    .line 223
    .line 224
    move-result v5

    .line 225
    if-ne v5, v9, :cond_5

    .line 226
    .line 227
    iget-object v5, p0, Lׅ/xp;->B:Lׅ/bq;

    .line 228
    .line 229
    if-eqz v5, :cond_5

    .line 230
    .line 231
    iget v7, p1, Lׅ/vp;->Н:F

    .line 232
    .line 233
    iput v7, v5, Lׅ/bq;->K:F

    .line 234
    .line 235
    iput-boolean v8, v5, Lׅ/bq;->y:Z

    .line 236
    .line 237
    goto :goto_0

    .line 238
    :pswitch_8
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    if-ne v5, v9, :cond_5

    .line 243
    .line 244
    iget v5, p1, Lׅ/vp;->Н:F

    .line 245
    .line 246
    iput v5, v1, Lׅ/aq;->Р:F

    .line 247
    .line 248
    iput-boolean v8, v1, Lׅ/aq;->K:Z

    .line 249
    .line 250
    goto :goto_0

    .line 251
    :pswitch_9
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    if-ne v5, v9, :cond_5

    .line 256
    .line 257
    iget v5, p1, Lׅ/vp;->Н:F

    .line 258
    .line 259
    iput v5, v1, Lׅ/aq;->H:F

    .line 260
    .line 261
    iput-boolean v8, v1, Lׅ/aq;->K:Z

    .line 262
    .line 263
    goto :goto_0

    .line 264
    :pswitch_a
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    if-ne v5, v7, :cond_5

    .line 269
    .line 270
    iget v5, p1, Lׅ/vp;->K:I

    .line 271
    .line 272
    iput v5, v1, Lׅ/aq;->x:I

    .line 273
    .line 274
    goto :goto_0

    .line 275
    :pswitch_b
    invoke-virtual {p0, p1}, Lׅ/xp;->В(Lׅ/vp;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v5

    .line 279
    iput-object v5, v1, Lׅ/aq;->y:Ljava/lang/String;

    .line 280
    .line 281
    :cond_5
    :goto_0
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 282
    .line 283
    .line 284
    move-result v5
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 285
    if-eq v5, v6, :cond_0

    .line 286
    .line 287
    const/16 v7, 0xb

    .line 288
    .line 289
    if-eq v5, v7, :cond_0

    .line 290
    .line 291
    goto :goto_0

    .line 292
    :cond_6
    :goto_1
    iput-object v4, p0, Lׅ/xp;->В:Lׅ/rp;

    .line 293
    .line 294
    iput-object v4, p0, Lׅ/xp;->B:Lׅ/bq;

    .line 295
    .line 296
    return-object v1

    .line 297
    :goto_2
    :try_start_1
    invoke-static {v0, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 298
    .line 299
    .line 300
    goto :goto_1

    .line 301
    :goto_3
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 302
    :goto_4
    iput-object v4, p0, Lׅ/xp;->В:Lׅ/rp;

    .line 303
    .line 304
    iput-object v4, p0, Lׅ/xp;->B:Lׅ/bq;

    .line 305
    .line 306
    throw p1

    .line 307
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    :pswitch_data_1
    .packed-switch 0xc
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch
.end method

.method public final А(Lׅ/sd0;Ljava/nio/charset/Charset;)Lׅ/aq;
    .locals 4

    .line 1
    new-instance v0, Lׅ/o42;

    .line 2
    .line 3
    sget-object v1, Ljava/nio/charset/StandardCharsets;->ISO_8859_1:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lׅ/o42;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lׅ/xp;->А:Lׅ/s52;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput-boolean v2, p1, Lׅ/s52;->В:Z

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Lׅ/xp;->х:Ljava/nio/charset/Charset;

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    iput-boolean v2, p0, Lׅ/xp;->A:Z

    .line 18
    .line 19
    iput-object p1, p0, Lׅ/xp;->В:Lׅ/rp;

    .line 20
    .line 21
    iput-object p1, p0, Lׅ/xp;->B:Lׅ/bq;

    .line 22
    .line 23
    iget-object v2, v0, Lׅ/o42;->B:Ljava/io/InputStreamReader;

    .line 24
    .line 25
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/io/InputStreamReader;->getEncoding()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const-string v3, "UTF"

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    iput-boolean v2, p0, Lׅ/xp;->A:Z

    .line 39
    .line 40
    if-ne p2, v1, :cond_0

    .line 41
    .line 42
    move-object p2, p1

    .line 43
    :cond_0
    iput-object p2, p0, Lׅ/xp;->х:Ljava/nio/charset/Charset;

    .line 44
    .line 45
    :try_start_0
    new-instance p2, Lׅ/vp;

    .line 46
    .line 47
    invoke-direct {p2, v0}, Lׅ/vp;-><init>(Ljava/io/Reader;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p2}, Lׅ/xp;->B(Lׅ/vp;)Lׅ/aq;

    .line 51
    .line 52
    .line 53
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 55
    .line 56
    .line 57
    return-object p1

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    goto :goto_2

    .line 60
    :catch_0
    move-exception p2

    .line 61
    goto :goto_0

    .line 62
    :catch_1
    move-exception p1

    .line 63
    goto :goto_1

    .line 64
    :goto_0
    :try_start_1
    const-string v1, "CueParser"

    .line 65
    .line 66
    const-string v2, ""

    .line 67
    .line 68
    invoke-static {v1, v2, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    .line 70
    .line 71
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 72
    .line 73
    .line 74
    return-object p1

    .line 75
    :goto_1
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 76
    :goto_2
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 77
    .line 78
    .line 79
    throw p1
.end method

.method public final В(Lׅ/vp;)Ljava/lang/String;
    .locals 14

    .line 1
    invoke-virtual {p1}, Lׅ/vp;->В()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    if-ne v0, v1, :cond_9

    .line 8
    .line 9
    iget-object p1, p1, Lׅ/vp;->К:Ljava/lang/StringBuilder;

    .line 10
    .line 11
    iget-boolean v0, p0, Lׅ/xp;->A:Z

    .line 12
    .line 13
    if-nez v0, :cond_8

    .line 14
    .line 15
    iget-object v0, p0, Lׅ/xp;->х:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/xp;->А:Lׅ/s52;

    .line 18
    .line 19
    iget-object v2, v1, Lׅ/s52;->B:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 25
    .line 26
    .line 27
    iget-object v4, v1, Lׅ/s52;->А:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v4, Ljava/nio/ByteBuffer;

    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 32
    .line 33
    .line 34
    iget-boolean v5, v1, Lׅ/s52;->В:Z

    .line 35
    .line 36
    const/16 v6, 0xff

    .line 37
    .line 38
    const/4 v7, 0x1

    .line 39
    if-nez v5, :cond_5

    .line 40
    .line 41
    new-array v5, v7, [I

    .line 42
    .line 43
    const/4 v8, 0x0

    .line 44
    const/4 v9, 0x0

    .line 45
    :goto_0
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    .line 46
    .line 47
    .line 48
    move-result v10

    .line 49
    if-ge v8, v10, :cond_3

    .line 50
    .line 51
    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v10

    .line 55
    if-gt v10, v6, :cond_8

    .line 56
    .line 57
    int-to-byte v11, v10

    .line 58
    invoke-virtual {v4, v11}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 59
    .line 60
    .line 61
    sget-object v11, Lׅ/s52;->A:[B

    .line 62
    .line 63
    aget-byte v12, v11, v10

    .line 64
    .line 65
    if-eqz v9, :cond_0

    .line 66
    .line 67
    and-int/lit8 v10, v10, 0x3f

    .line 68
    .line 69
    aget v13, v5, v3

    .line 70
    .line 71
    shl-int/lit8 v13, v13, 0x6

    .line 72
    .line 73
    or-int/2addr v10, v13

    .line 74
    goto :goto_1

    .line 75
    :cond_0
    shr-int v13, v6, v12

    .line 76
    .line 77
    and-int/2addr v10, v13

    .line 78
    :goto_1
    aput v10, v5, v3

    .line 79
    .line 80
    add-int/lit16 v9, v9, 0x100

    .line 81
    .line 82
    add-int/2addr v9, v12

    .line 83
    aget-byte v9, v11, v9

    .line 84
    .line 85
    const/16 v11, 0xc

    .line 86
    .line 87
    if-ne v9, v11, :cond_1

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_1
    if-nez v9, :cond_2

    .line 91
    .line 92
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->appendCodePoint(I)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    :cond_2
    add-int/lit8 v8, v8, 0x1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_3
    :goto_2
    if-nez v9, :cond_4

    .line 99
    .line 100
    move-object p1, v2

    .line 101
    goto :goto_5

    .line 102
    :cond_4
    iput-boolean v7, v1, Lׅ/s52;->В:Z

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_5
    const/4 v8, -0x1

    .line 106
    :goto_3
    if-eqz v0, :cond_8

    .line 107
    .line 108
    add-int/2addr v8, v7

    .line 109
    :goto_4
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-ge v8, v1, :cond_6

    .line 114
    .line 115
    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->charAt(I)C

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-gt v1, v6, :cond_8

    .line 120
    .line 121
    int-to-byte v1, v1

    .line 122
    invoke-virtual {v4, v1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 123
    .line 124
    .line 125
    add-int/lit8 v8, v8, 0x1

    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_6
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v4}, Ljava/nio/charset/Charset;->decode(Ljava/nio/ByteBuffer;)Ljava/nio/CharBuffer;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    if-eqz p1, :cond_7

    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_7
    const-string p1, ""

    .line 139
    .line 140
    :cond_8
    :goto_5
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    return-object p1

    .line 145
    :cond_9
    const/16 v1, 0xb

    .line 146
    .line 147
    if-eq v0, v1, :cond_a

    .line 148
    .line 149
    invoke-virtual {p1}, Lׅ/vp;->B()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    return-object p1

    .line 154
    :cond_a
    const/4 p1, 0x0

    .line 155
    return-object p1
.end method
