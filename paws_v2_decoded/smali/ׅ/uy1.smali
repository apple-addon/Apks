.class public abstract Lׅ/uy1;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static A(Lׅ/je1;)[Ljava/lang/String;
    .locals 8

    .line 1
    sget-object v0, Lׅ/t22;->m:[Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0}, Lׅ/je1;->U()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    aput-object v2, v0, v1

    .line 15
    .line 16
    invoke-virtual {p0}, Lׅ/je1;->e()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x1

    .line 21
    aput-object v1, v0, v2

    .line 22
    .line 23
    invoke-virtual {p0}, Lׅ/je1;->B0()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v3, 0x2

    .line 28
    aput-object v1, v0, v3

    .line 29
    .line 30
    invoke-virtual {p0}, Lׅ/je1;->l0()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v4, 0x3

    .line 35
    aput-object v1, v0, v4

    .line 36
    .line 37
    const/4 v1, 0x4

    .line 38
    invoke-virtual {p0}, Lׅ/je1;->h1()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    aput-object v5, v0, v1

    .line 43
    .line 44
    sget-object v1, Lׅ/q20;->U:Lׅ/pt1;

    .line 45
    .line 46
    iget v5, v1, Lׅ/zf0;->А:I

    .line 47
    .line 48
    const-string v6, "0"

    .line 49
    .line 50
    if-eqz v5, :cond_0

    .line 51
    .line 52
    if-eq v5, v2, :cond_2

    .line 53
    .line 54
    if-eq v5, v3, :cond_2

    .line 55
    .line 56
    if-eq v5, v4, :cond_1

    .line 57
    .line 58
    :cond_0
    move-object v5, v6

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-virtual {p0}, Lׅ/je1;->l1()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-virtual {p0}, Lׅ/je1;->m1()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_0

    .line 70
    .line 71
    invoke-virtual {p0}, Lׅ/je1;->l1()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    :goto_0
    const/4 v7, 0x7

    .line 76
    aput-object v5, v0, v7

    .line 77
    .line 78
    sget-object v5, Lׅ/q20;->V:Lׅ/mt1;

    .line 79
    .line 80
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 81
    .line 82
    if-eqz v5, :cond_5

    .line 83
    .line 84
    iget v1, v1, Lׅ/zf0;->А:I

    .line 85
    .line 86
    if-eqz v1, :cond_5

    .line 87
    .line 88
    if-eq v1, v2, :cond_4

    .line 89
    .line 90
    if-eq v1, v3, :cond_4

    .line 91
    .line 92
    if-eq v1, v4, :cond_3

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    invoke-virtual {p0}, Lׅ/je1;->k1()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    goto :goto_1

    .line 100
    :cond_4
    invoke-virtual {p0}, Lׅ/je1;->m1()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_5

    .line 105
    .line 106
    invoke-virtual {p0}, Lׅ/je1;->k1()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    :cond_5
    :goto_1
    const/16 p0, 0x8

    .line 111
    .line 112
    aput-object v6, v0, p0

    .line 113
    .line 114
    const/16 p0, 0x9

    .line 115
    .line 116
    const-string v1, "(has_lyrics_tag OR lrc_files_id IS NOT NULL OR cached_lyrics_id IS NOT NULL AND cached_lyrics_loading_started_at IS NULL AND file_type!=23) AS _has_lyrics"

    .line 117
    .line 118
    aput-object v1, v0, p0

    .line 119
    .line 120
    return-object v0
.end method

.method public static final B(Ljava/lang/Throwable;Ljava/lang/StringBuilder;ILjava/lang/String;[Ljava/lang/StackTraceElement;ILjava/util/IdentityHashMap;)V
    .locals 12

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    move-object/from16 v9, p6

    .line 4
    .line 5
    invoke-virtual {v9, p0}, Ljava/util/IdentityHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/16 v3, 0xa

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-static {v4, p1}, Lׅ/uy1;->В(ILjava/lang/StringBuilder;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "[CIRCULAR REFERENCE: "

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p1, p0}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string p1, "]"

    .line 32
    .line 33
    invoke-interface {p0, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p0, v3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    invoke-virtual {v9}, Ljava/util/IdentityHashMap;->size()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    const/16 v5, 0x32

    .line 46
    .line 47
    if-lt v1, v5, :cond_1

    .line 48
    .line 49
    invoke-static {p2, p1}, Lׅ/uy1;->В(ILjava/lang/StringBuilder;)V

    .line 50
    .line 51
    .line 52
    const-string p0, "[EXCEPTION CHAIN TOO LONG]"

    .line 53
    .line 54
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-interface {p0, v3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_1
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 63
    .line 64
    invoke-virtual {v9, p0, v1}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    invoke-static {p2, p1}, Lׅ/uy1;->В(ILjava/lang/StringBuilder;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-interface {v1, v5}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-interface {v1, v3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 83
    .line 84
    .line 85
    instance-of v1, p0, Ljava/lang/StackOverflowError;

    .line 86
    .line 87
    const/4 v5, 0x0

    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    aget-object v1, v0, v5

    .line 91
    .line 92
    array-length v6, v0

    .line 93
    :goto_0
    if-ge v4, v6, :cond_3

    .line 94
    .line 95
    aget-object v7, v0, v4

    .line 96
    .line 97
    invoke-static {v1, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    if-eqz v7, :cond_2

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_3
    const/4 v4, 0x0

    .line 108
    :goto_1
    if-lez v4, :cond_4

    .line 109
    .line 110
    move v1, v4

    .line 111
    goto :goto_2

    .line 112
    :cond_4
    array-length v1, v0

    .line 113
    sub-int v1, v1, p5

    .line 114
    .line 115
    :goto_2
    const/4 v6, 0x0

    .line 116
    :goto_3
    if-ge v6, v1, :cond_8

    .line 117
    .line 118
    aget-object v7, v0, v6

    .line 119
    .line 120
    add-int/lit8 v8, p2, 0x1

    .line 121
    .line 122
    const-string v10, "<this>"

    .line 123
    .line 124
    invoke-static {v7, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-static {v8, p1}, Lׅ/uy1;->В(ILjava/lang/StringBuilder;)V

    .line 128
    .line 129
    .line 130
    const-string v8, "at "

    .line 131
    .line 132
    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v7}, Ljava/lang/StackTraceElement;->isNativeMethod()Z

    .line 136
    .line 137
    .line 138
    move-result v8

    .line 139
    if-eqz v8, :cond_5

    .line 140
    .line 141
    const-string v8, "Native Method"

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_5
    invoke-virtual {v7}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    if-nez v8, :cond_6

    .line 149
    .line 150
    const-string v8, "Unknown Source"

    .line 151
    .line 152
    :cond_6
    :goto_4
    invoke-virtual {v7}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v10

    .line 156
    invoke-virtual {p1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    const-string v11, "."

    .line 161
    .line 162
    invoke-interface {v10, v11}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 163
    .line 164
    .line 165
    move-result-object v10

    .line 166
    invoke-virtual {v7}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v11

    .line 170
    invoke-interface {v10, v11}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    const-string v11, "("

    .line 175
    .line 176
    invoke-interface {v10, v11}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 177
    .line 178
    .line 179
    move-result-object v10

    .line 180
    invoke-interface {v10, v8}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v7}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 184
    .line 185
    .line 186
    move-result v8

    .line 187
    if-ltz v8, :cond_7

    .line 188
    .line 189
    const-string v8, ":"

    .line 190
    .line 191
    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    invoke-virtual {v7}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 196
    .line 197
    .line 198
    move-result v7

    .line 199
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    invoke-interface {v8, v7}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 204
    .line 205
    .line 206
    :cond_7
    const-string v7, ")"

    .line 207
    .line 208
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 209
    .line 210
    .line 211
    move-result-object v7

    .line 212
    invoke-interface {v7, v3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 213
    .line 214
    .line 215
    add-int/lit8 v6, v6, 0x1

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_8
    const-string v1, "... "

    .line 219
    .line 220
    if-lez v4, :cond_9

    .line 221
    .line 222
    add-int/lit8 v6, p2, 0x1

    .line 223
    .line 224
    invoke-static {v6, p1}, Lׅ/uy1;->В(ILjava/lang/StringBuilder;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    invoke-interface {v1, v4}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    const-string v4, " calls repeat"

    .line 240
    .line 241
    invoke-interface {v1, v4}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    invoke-interface {v1, v3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 246
    .line 247
    .line 248
    goto :goto_5

    .line 249
    :cond_9
    if-eqz p5, :cond_a

    .line 250
    .line 251
    add-int/lit8 v4, p2, 0x1

    .line 252
    .line 253
    invoke-static {v4, p1}, Lׅ/uy1;->В(ILjava/lang/StringBuilder;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-static/range {p5 .. p5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    invoke-interface {v1, v4}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    const-string v4, " more"

    .line 269
    .line 270
    invoke-interface {v1, v4}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-interface {v1, v3}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 275
    .line 276
    .line 277
    :cond_a
    :goto_5
    invoke-virtual {p0}, Ljava/lang/Throwable;->getSuppressed()[Ljava/lang/Throwable;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    array-length v10, v1

    .line 282
    const/4 v11, 0x0

    .line 283
    :goto_6
    if-ge v11, v10, :cond_b

    .line 284
    .line 285
    aget-object v3, v1, v11

    .line 286
    .line 287
    invoke-virtual {v3}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 288
    .line 289
    .line 290
    move-result-object v7

    .line 291
    add-int/lit8 v5, p2, 0x1

    .line 292
    .line 293
    const-string v6, "Suppressed: "

    .line 294
    .line 295
    invoke-static {v0, v7}, Lׅ/uy1;->А([Ljava/lang/StackTraceElement;[Ljava/lang/StackTraceElement;)I

    .line 296
    .line 297
    .line 298
    move-result v8

    .line 299
    move-object v4, p1

    .line 300
    invoke-static/range {v3 .. v9}, Lׅ/uy1;->B(Ljava/lang/Throwable;Ljava/lang/StringBuilder;ILjava/lang/String;[Ljava/lang/StackTraceElement;ILjava/util/IdentityHashMap;)V

    .line 301
    .line 302
    .line 303
    add-int/lit8 v11, v11, 0x1

    .line 304
    .line 305
    move-object/from16 v9, p6

    .line 306
    .line 307
    goto :goto_6

    .line 308
    :cond_b
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 309
    .line 310
    .line 311
    move-result-object p0

    .line 312
    if-eqz p0, :cond_c

    .line 313
    .line 314
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    const-string v3, "Caused by: "

    .line 319
    .line 320
    invoke-static {v0, v4}, Lׅ/uy1;->А([Ljava/lang/StackTraceElement;[Ljava/lang/StackTraceElement;)I

    .line 321
    .line 322
    .line 323
    move-result v5

    .line 324
    move-object v0, p0

    .line 325
    move-object v1, p1

    .line 326
    move v2, p2

    .line 327
    move-object/from16 v6, p6

    .line 328
    .line 329
    invoke-static/range {v0 .. v6}, Lׅ/uy1;->B(Ljava/lang/Throwable;Ljava/lang/StringBuilder;ILjava/lang/String;[Ljava/lang/StackTraceElement;ILjava/util/IdentityHashMap;)V

    .line 330
    .line 331
    .line 332
    :cond_c
    return-void
.end method

.method public static varargs K(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    .locals 10

    .line 1
    const/4 v1, 0x0

    .line 2
    const/4 v2, 0x0

    .line 3
    :goto_0
    array-length v0, p1

    .line 4
    if-ge v2, v0, :cond_2

    .line 5
    .line 6
    aget-object v3, p1, v2

    .line 7
    .line 8
    if-nez v3, :cond_0

    .line 9
    .line 10
    const-string v0, "null"

    .line 11
    .line 12
    goto/16 :goto_3

    .line 13
    .line 14
    :cond_0
    :try_start_0
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    goto/16 :goto_3

    .line 19
    .line 20
    :catch_0
    move-exception v0

    .line 21
    move-object v8, v0

    .line 22
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v3}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    new-instance v6, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    add-int/lit8 v4, v4, 0x1

    .line 53
    .line 54
    add-int/2addr v4, v5

    .line 55
    invoke-direct {v6, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const/16 v0, 0x40

    .line 62
    .line 63
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-string v3, "com.google.common.base.Strings"

    .line 74
    .line 75
    invoke-static {v3}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    sget-object v4, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 80
    .line 81
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    const-string v7, "Exception during lenientFormat for "

    .line 90
    .line 91
    if-eqz v6, :cond_1

    .line 92
    .line 93
    invoke-virtual {v7, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    :goto_1
    move-object v7, v5

    .line 98
    goto :goto_2

    .line 99
    :cond_1
    new-instance v5, Ljava/lang/String;

    .line 100
    .line 101
    invoke-direct {v5, v7}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :goto_2
    const-string v5, "com.google.common.base.Strings"

    .line 106
    .line 107
    const-string v6, "lenientToString"

    .line 108
    .line 109
    invoke-virtual/range {v3 .. v8}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    new-instance v6, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    add-int/lit8 v4, v4, 0x9

    .line 135
    .line 136
    add-int/2addr v4, v5

    .line 137
    invoke-direct {v6, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 138
    .line 139
    .line 140
    const-string v4, "<"

    .line 141
    .line 142
    const-string v5, " threw "

    .line 143
    .line 144
    invoke-static {v6, v4, v0, v5, v3}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string v0, ">"

    .line 148
    .line 149
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    :goto_3
    aput-object v0, p1, v2

    .line 157
    .line 158
    add-int/lit8 v2, v2, 0x1

    .line 159
    .line 160
    goto/16 :goto_0

    .line 161
    .line 162
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    mul-int/lit8 v0, v0, 0x10

    .line 169
    .line 170
    add-int/2addr v0, v3

    .line 171
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 172
    .line 173
    .line 174
    const/4 v0, 0x0

    .line 175
    :goto_4
    array-length v3, p1

    .line 176
    if-ge v1, v3, :cond_4

    .line 177
    .line 178
    const-string v4, "%s"

    .line 179
    .line 180
    invoke-virtual {p0, v4, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    const/4 v5, -0x1

    .line 185
    if-ne v4, v5, :cond_3

    .line 186
    .line 187
    goto :goto_5

    .line 188
    :cond_3
    invoke-virtual {v2, p0, v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    add-int/lit8 v0, v1, 0x1

    .line 192
    .line 193
    aget-object v1, p1, v1

    .line 194
    .line 195
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    add-int/lit8 v1, v4, 0x2

    .line 199
    .line 200
    move v9, v1

    .line 201
    move v1, v0

    .line 202
    move v0, v9

    .line 203
    goto :goto_4

    .line 204
    :cond_4
    :goto_5
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    invoke-virtual {v2, p0, v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    if-ge v1, v3, :cond_6

    .line 212
    .line 213
    const-string p0, " ["

    .line 214
    .line 215
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    add-int/lit8 p0, v1, 0x1

    .line 219
    .line 220
    aget-object v0, p1, v1

    .line 221
    .line 222
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    :goto_6
    array-length v0, p1

    .line 226
    if-ge p0, v0, :cond_5

    .line 227
    .line 228
    const-string v0, ", "

    .line 229
    .line 230
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    add-int/lit8 v0, p0, 0x1

    .line 234
    .line 235
    aget-object p0, p1, p0

    .line 236
    .line 237
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    move p0, v0

    .line 241
    goto :goto_6

    .line 242
    :cond_5
    const/16 p0, 0x5d

    .line 243
    .line 244
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    :cond_6
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    return-object p0
.end method

.method public static y()Ljava/lang/String;
    .locals 5

    .line 1
    const/4 v0, 0x6

    .line 2
    new-array v1, v0, [C

    .line 3
    .line 4
    const/16 v2, 0x59b

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aput-char v2, v1, v3

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    const/16 v4, 0x70

    .line 11
    .line 12
    aput-char v4, v1, v2

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    const/16 v4, 0x38

    .line 16
    .line 17
    aput-char v4, v1, v2

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    const/16 v4, 0x26

    .line 21
    .line 22
    aput-char v4, v1, v2

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    const/16 v4, 0x1d

    .line 26
    .line 27
    aput-char v4, v1, v2

    .line 28
    .line 29
    const/4 v2, 0x5

    .line 30
    const/16 v4, 0x68

    .line 31
    .line 32
    aput-char v4, v1, v2

    .line 33
    .line 34
    :goto_0
    if-ge v3, v0, :cond_0

    .line 35
    .line 36
    aget-char v2, v1, v3

    .line 37
    .line 38
    xor-int/lit8 v2, v2, 0x5e

    .line 39
    .line 40
    int-to-char v2, v2

    .line 41
    aput-char v2, v1, v3

    .line 42
    .line 43
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v0, Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    .line 49
    .line 50
    .line 51
    return-object v0
.end method

.method public static final А([Ljava/lang/StackTraceElement;[Ljava/lang/StackTraceElement;)I
    .locals 4

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    array-length v1, p1

    .line 10
    add-int/lit8 v1, v1, -0x1

    .line 11
    .line 12
    :goto_0
    if-ltz v0, :cond_0

    .line 13
    .line 14
    if-ltz v1, :cond_0

    .line 15
    .line 16
    aget-object v2, p0, v0

    .line 17
    .line 18
    aget-object v3, p1, v1

    .line 19
    .line 20
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    add-int/lit8 v0, v0, -0x1

    .line 27
    .line 28
    add-int/lit8 v1, v1, -0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    array-length p0, p0

    .line 32
    add-int/lit8 p0, p0, -0x1

    .line 33
    .line 34
    sub-int/2addr p0, v0

    .line 35
    return p0
.end method

.method public static final В(ILjava/lang/StringBuilder;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p0, :cond_0

    .line 3
    .line 4
    const-string v1, "\t"

    .line 5
    .line 6
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 7
    .line 8
    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void
.end method

.method public static К(Landroid/content/Context;Lׅ/pd;Lׅ/rg1;Landroid/net/Uri;JI)Landroid/net/Uri;
    .locals 13

    .line 1
    move/from16 v4, p6

    .line 2
    .line 3
    const v0, 0x7f0d0034

    .line 4
    .line 5
    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v4, v1, :cond_2

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-eq v4, v2, :cond_1

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-eq v4, v2, :cond_0

    .line 15
    .line 16
    invoke-static {p0, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const v2, 0x7f0d00ca

    .line 21
    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    move-object v1, p1

    .line 25
    move-object/from16 v5, p3

    .line 26
    .line 27
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-object v6

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    move-object/from16 v5, p3

    .line 33
    .line 34
    invoke-interface {p2, v0, v5}, Lׅ/rg1;->k0(ZLandroid/net/Uri;)Landroid/net/Uri;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    new-instance v12, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 39
    .line 40
    new-array v4, v1, [J

    .line 41
    .line 42
    aput-wide p4, v4, v0

    .line 43
    .line 44
    const/4 v6, 0x0

    .line 45
    const/16 v7, 0x1c

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    move-object v2, v12

    .line 49
    invoke-direct/range {v2 .. v7}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 50
    .line 51
    .line 52
    const p2, 0x7f0d0037

    .line 53
    .line 54
    .line 55
    invoke-static {p0, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    const/4 v10, 0x0

    .line 60
    const/4 v11, 0x0

    .line 61
    const v9, 0x7f0d007e

    .line 62
    .line 63
    .line 64
    move-object v8, p1

    .line 65
    invoke-interface/range {v7 .. v12}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    sget-object p0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_1
    move-object/from16 v5, p3

    .line 72
    .line 73
    sget-object p2, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 74
    .line 75
    invoke-static {p0, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const v2, 0x7f0d00ca

    .line 80
    .line 81
    .line 82
    const/4 v3, 0x0

    .line 83
    move-object v1, p1

    .line 84
    move/from16 v4, p6

    .line 85
    .line 86
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-object p2

    .line 90
    :cond_2
    invoke-static {p0, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const v2, 0x7f0d00ca

    .line 95
    .line 96
    .line 97
    const/4 v3, 0x0

    .line 98
    move-object v1, p1

    .line 99
    move-object/from16 v5, p3

    .line 100
    .line 101
    move/from16 v4, p6

    .line 102
    .line 103
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    return-object v6
.end method

.method public static Н(Lׅ/el2;)Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/el2;->A()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0}, Lׅ/el2;->A()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_4

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lׅ/el2;->B(I)B

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/16 v3, 0x22

    .line 22
    .line 23
    if-eq v2, v3, :cond_3

    .line 24
    .line 25
    const/16 v3, 0x27

    .line 26
    .line 27
    if-eq v2, v3, :cond_2

    .line 28
    .line 29
    const/16 v3, 0x5c

    .line 30
    .line 31
    if-eq v2, v3, :cond_1

    .line 32
    .line 33
    packed-switch v2, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    const/16 v4, 0x20

    .line 37
    .line 38
    if-lt v2, v4, :cond_0

    .line 39
    .line 40
    const/16 v4, 0x7e

    .line 41
    .line 42
    if-gt v2, v4, :cond_0

    .line 43
    .line 44
    int-to-char v2, v2

    .line 45
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    ushr-int/lit8 v3, v2, 0x6

    .line 53
    .line 54
    and-int/lit8 v3, v3, 0x3

    .line 55
    .line 56
    add-int/lit8 v3, v3, 0x30

    .line 57
    .line 58
    int-to-char v3, v3

    .line 59
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    ushr-int/lit8 v3, v2, 0x3

    .line 63
    .line 64
    and-int/lit8 v3, v3, 0x7

    .line 65
    .line 66
    add-int/lit8 v3, v3, 0x30

    .line 67
    .line 68
    int-to-char v3, v3

    .line 69
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    and-int/lit8 v2, v2, 0x7

    .line 73
    .line 74
    add-int/lit8 v2, v2, 0x30

    .line 75
    .line 76
    int-to-char v2, v2

    .line 77
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :pswitch_0
    const-string v2, "\\r"

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :pswitch_1
    const-string v2, "\\f"

    .line 88
    .line 89
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :pswitch_2
    const-string v2, "\\v"

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :pswitch_3
    const-string v2, "\\n"

    .line 100
    .line 101
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :pswitch_4
    const-string v2, "\\t"

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :pswitch_5
    const-string v2, "\\b"

    .line 112
    .line 113
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :pswitch_6
    const-string v2, "\\a"

    .line 118
    .line 119
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_1
    const-string v2, "\\\\"

    .line 124
    .line 125
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_2
    const-string v2, "\\\'"

    .line 130
    .line 131
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_3
    const-string v2, "\\\""

    .line 136
    .line 137
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 141
    .line 142
    goto/16 :goto_0

    .line 143
    .line 144
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static у(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p0, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    .line 7
    const/16 v0, 0x9

    .line 8
    .line 9
    if-eq p0, v0, :cond_0

    .line 10
    .line 11
    packed-switch p0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_0
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_1
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SCREEN:Landroid/graphics/PorterDuff$Mode;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_2
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->MULTIPLY:Landroid/graphics/PorterDuff$Mode;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_OVER:Landroid/graphics/PorterDuff$Mode;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static х(IIZ)I
    .locals 3

    .line 1
    const/16 v0, 0x60

    .line 2
    .line 3
    const/16 v1, 0x40

    .line 4
    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    if-eq p1, v2, :cond_5

    .line 11
    .line 12
    if-eq p1, v1, :cond_3

    .line 13
    .line 14
    if-eq p1, v0, :cond_1

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    const p0, 0x7f0401c7

    .line 19
    .line 20
    .line 21
    return p0

    .line 22
    :cond_0
    const p0, 0x7f0401c8

    .line 23
    .line 24
    .line 25
    return p0

    .line 26
    :cond_1
    if-eqz p2, :cond_2

    .line 27
    .line 28
    const p0, 0x7f0401c3

    .line 29
    .line 30
    .line 31
    return p0

    .line 32
    :cond_2
    const p0, 0x7f0401c4

    .line 33
    .line 34
    .line 35
    return p0

    .line 36
    :cond_3
    if-eqz p2, :cond_4

    .line 37
    .line 38
    const p0, 0x7f0401c5

    .line 39
    .line 40
    .line 41
    return p0

    .line 42
    :cond_4
    const p0, 0x7f0401c6

    .line 43
    .line 44
    .line 45
    return p0

    .line 46
    :cond_5
    if-eqz p2, :cond_6

    .line 47
    .line 48
    const p0, 0x7f0401c1

    .line 49
    .line 50
    .line 51
    return p0

    .line 52
    :cond_6
    const p0, 0x7f0401c2

    .line 53
    .line 54
    .line 55
    return p0

    .line 56
    :pswitch_0
    if-eq p1, v2, :cond_c

    .line 57
    .line 58
    if-eq p1, v1, :cond_a

    .line 59
    .line 60
    if-eq p1, v0, :cond_8

    .line 61
    .line 62
    if-eqz p2, :cond_7

    .line 63
    .line 64
    const p0, 0x7f04019f

    .line 65
    .line 66
    .line 67
    return p0

    .line 68
    :cond_7
    const p0, 0x7f0401a0

    .line 69
    .line 70
    .line 71
    return p0

    .line 72
    :cond_8
    if-eqz p2, :cond_9

    .line 73
    .line 74
    const p0, 0x7f04019b

    .line 75
    .line 76
    .line 77
    return p0

    .line 78
    :cond_9
    const p0, 0x7f04019c

    .line 79
    .line 80
    .line 81
    return p0

    .line 82
    :cond_a
    if-eqz p2, :cond_b

    .line 83
    .line 84
    const p0, 0x7f04019d

    .line 85
    .line 86
    .line 87
    return p0

    .line 88
    :cond_b
    const p0, 0x7f04019e

    .line 89
    .line 90
    .line 91
    return p0

    .line 92
    :cond_c
    if-eqz p2, :cond_d

    .line 93
    .line 94
    const p0, 0x7f040199

    .line 95
    .line 96
    .line 97
    return p0

    .line 98
    :cond_d
    const p0, 0x7f04019a

    .line 99
    .line 100
    .line 101
    return p0

    .line 102
    :pswitch_1
    if-eq p1, v2, :cond_13

    .line 103
    .line 104
    if-eq p1, v1, :cond_11

    .line 105
    .line 106
    if-eq p1, v0, :cond_f

    .line 107
    .line 108
    if-eqz p2, :cond_e

    .line 109
    .line 110
    const p0, 0x7f0401af

    .line 111
    .line 112
    .line 113
    return p0

    .line 114
    :cond_e
    const p0, 0x7f0401b0

    .line 115
    .line 116
    .line 117
    return p0

    .line 118
    :cond_f
    if-eqz p2, :cond_10

    .line 119
    .line 120
    const p0, 0x7f0401ab

    .line 121
    .line 122
    .line 123
    return p0

    .line 124
    :cond_10
    const p0, 0x7f0401ac

    .line 125
    .line 126
    .line 127
    return p0

    .line 128
    :cond_11
    if-eqz p2, :cond_12

    .line 129
    .line 130
    const p0, 0x7f0401ad

    .line 131
    .line 132
    .line 133
    return p0

    .line 134
    :cond_12
    const p0, 0x7f0401ae

    .line 135
    .line 136
    .line 137
    return p0

    .line 138
    :cond_13
    if-eqz p2, :cond_14

    .line 139
    .line 140
    const p0, 0x7f0401a9

    .line 141
    .line 142
    .line 143
    return p0

    .line 144
    :cond_14
    const p0, 0x7f0401aa

    .line 145
    .line 146
    .line 147
    return p0

    .line 148
    :pswitch_2
    if-eq p1, v2, :cond_1a

    .line 149
    .line 150
    if-eq p1, v1, :cond_18

    .line 151
    .line 152
    if-eq p1, v0, :cond_16

    .line 153
    .line 154
    if-eqz p2, :cond_15

    .line 155
    .line 156
    const p0, 0x7f0401a7

    .line 157
    .line 158
    .line 159
    return p0

    .line 160
    :cond_15
    const p0, 0x7f0401a8

    .line 161
    .line 162
    .line 163
    return p0

    .line 164
    :cond_16
    if-eqz p2, :cond_17

    .line 165
    .line 166
    const p0, 0x7f0401a3

    .line 167
    .line 168
    .line 169
    return p0

    .line 170
    :cond_17
    const p0, 0x7f0401a4

    .line 171
    .line 172
    .line 173
    return p0

    .line 174
    :cond_18
    if-eqz p2, :cond_19

    .line 175
    .line 176
    const p0, 0x7f0401a5

    .line 177
    .line 178
    .line 179
    return p0

    .line 180
    :cond_19
    const p0, 0x7f0401a6

    .line 181
    .line 182
    .line 183
    return p0

    .line 184
    :cond_1a
    if-eqz p2, :cond_1b

    .line 185
    .line 186
    const p0, 0x7f0401a1

    .line 187
    .line 188
    .line 189
    return p0

    .line 190
    :cond_1b
    const p0, 0x7f0401a2

    .line 191
    .line 192
    .line 193
    return p0

    .line 194
    :pswitch_3
    if-eq p1, v2, :cond_21

    .line 195
    .line 196
    if-eq p1, v1, :cond_1f

    .line 197
    .line 198
    if-eq p1, v0, :cond_1d

    .line 199
    .line 200
    if-eqz p2, :cond_1c

    .line 201
    .line 202
    const p0, 0x7f040197

    .line 203
    .line 204
    .line 205
    return p0

    .line 206
    :cond_1c
    const p0, 0x7f040198

    .line 207
    .line 208
    .line 209
    return p0

    .line 210
    :cond_1d
    if-eqz p2, :cond_1e

    .line 211
    .line 212
    const p0, 0x7f040193

    .line 213
    .line 214
    .line 215
    return p0

    .line 216
    :cond_1e
    const p0, 0x7f040194

    .line 217
    .line 218
    .line 219
    return p0

    .line 220
    :cond_1f
    if-eqz p2, :cond_20

    .line 221
    .line 222
    const p0, 0x7f040195

    .line 223
    .line 224
    .line 225
    return p0

    .line 226
    :cond_20
    const p0, 0x7f040196

    .line 227
    .line 228
    .line 229
    return p0

    .line 230
    :cond_21
    if-eqz p2, :cond_22

    .line 231
    .line 232
    const p0, 0x7f040191

    .line 233
    .line 234
    .line 235
    return p0

    .line 236
    :cond_22
    const p0, 0x7f040192

    .line 237
    .line 238
    .line 239
    return p0

    .line 240
    :pswitch_4
    if-eq p1, v2, :cond_28

    .line 241
    .line 242
    if-eq p1, v1, :cond_26

    .line 243
    .line 244
    if-eq p1, v0, :cond_24

    .line 245
    .line 246
    if-eqz p2, :cond_23

    .line 247
    .line 248
    const p0, 0x7f04021f

    .line 249
    .line 250
    .line 251
    return p0

    .line 252
    :cond_23
    const p0, 0x7f040220

    .line 253
    .line 254
    .line 255
    return p0

    .line 256
    :cond_24
    if-eqz p2, :cond_25

    .line 257
    .line 258
    const p0, 0x7f04021b

    .line 259
    .line 260
    .line 261
    return p0

    .line 262
    :cond_25
    const p0, 0x7f04021c

    .line 263
    .line 264
    .line 265
    return p0

    .line 266
    :cond_26
    if-eqz p2, :cond_27

    .line 267
    .line 268
    const p0, 0x7f04021d

    .line 269
    .line 270
    .line 271
    return p0

    .line 272
    :cond_27
    const p0, 0x7f04021e

    .line 273
    .line 274
    .line 275
    return p0

    .line 276
    :cond_28
    if-eqz p2, :cond_29

    .line 277
    .line 278
    const p0, 0x7f040219

    .line 279
    .line 280
    .line 281
    return p0

    .line 282
    :cond_29
    const p0, 0x7f04021a

    .line 283
    .line 284
    .line 285
    return p0

    .line 286
    :pswitch_5
    if-eq p1, v2, :cond_2f

    .line 287
    .line 288
    if-eq p1, v1, :cond_2d

    .line 289
    .line 290
    if-eq p1, v0, :cond_2b

    .line 291
    .line 292
    if-eqz p2, :cond_2a

    .line 293
    .line 294
    const p0, 0x7f0401b7

    .line 295
    .line 296
    .line 297
    return p0

    .line 298
    :cond_2a
    const p0, 0x7f0401b8

    .line 299
    .line 300
    .line 301
    return p0

    .line 302
    :cond_2b
    if-eqz p2, :cond_2c

    .line 303
    .line 304
    const p0, 0x7f0401b3

    .line 305
    .line 306
    .line 307
    return p0

    .line 308
    :cond_2c
    const p0, 0x7f0401b4

    .line 309
    .line 310
    .line 311
    return p0

    .line 312
    :cond_2d
    if-eqz p2, :cond_2e

    .line 313
    .line 314
    const p0, 0x7f0401b5

    .line 315
    .line 316
    .line 317
    return p0

    .line 318
    :cond_2e
    const p0, 0x7f0401b6

    .line 319
    .line 320
    .line 321
    return p0

    .line 322
    :cond_2f
    if-eqz p2, :cond_30

    .line 323
    .line 324
    const p0, 0x7f0401b1

    .line 325
    .line 326
    .line 327
    return p0

    .line 328
    :cond_30
    const p0, 0x7f0401b2

    .line 329
    .line 330
    .line 331
    return p0

    .line 332
    :pswitch_6
    if-eq p1, v2, :cond_36

    .line 333
    .line 334
    if-eq p1, v1, :cond_34

    .line 335
    .line 336
    if-eq p1, v0, :cond_32

    .line 337
    .line 338
    if-eqz p2, :cond_31

    .line 339
    .line 340
    const p0, 0x7f04018f

    .line 341
    .line 342
    .line 343
    return p0

    .line 344
    :cond_31
    const p0, 0x7f040190

    .line 345
    .line 346
    .line 347
    return p0

    .line 348
    :cond_32
    if-eqz p2, :cond_33

    .line 349
    .line 350
    const p0, 0x7f04018b

    .line 351
    .line 352
    .line 353
    return p0

    .line 354
    :cond_33
    const p0, 0x7f04018c

    .line 355
    .line 356
    .line 357
    return p0

    .line 358
    :cond_34
    if-eqz p2, :cond_35

    .line 359
    .line 360
    const p0, 0x7f04018d

    .line 361
    .line 362
    .line 363
    return p0

    .line 364
    :cond_35
    const p0, 0x7f04018e

    .line 365
    .line 366
    .line 367
    return p0

    .line 368
    :cond_36
    if-eqz p2, :cond_37

    .line 369
    .line 370
    const p0, 0x7f040189

    .line 371
    .line 372
    .line 373
    return p0

    .line 374
    :cond_37
    const p0, 0x7f04018a

    .line 375
    .line 376
    .line 377
    return p0

    .line 378
    :pswitch_7
    if-eq p1, v2, :cond_3d

    .line 379
    .line 380
    if-eq p1, v1, :cond_3b

    .line 381
    .line 382
    if-eq p1, v0, :cond_39

    .line 383
    .line 384
    if-eqz p2, :cond_38

    .line 385
    .line 386
    const p0, 0x7f040187

    .line 387
    .line 388
    .line 389
    return p0

    .line 390
    :cond_38
    const p0, 0x7f040188

    .line 391
    .line 392
    .line 393
    return p0

    .line 394
    :cond_39
    if-eqz p2, :cond_3a

    .line 395
    .line 396
    const p0, 0x7f040183

    .line 397
    .line 398
    .line 399
    return p0

    .line 400
    :cond_3a
    const p0, 0x7f040184

    .line 401
    .line 402
    .line 403
    return p0

    .line 404
    :cond_3b
    if-eqz p2, :cond_3c

    .line 405
    .line 406
    const p0, 0x7f040185

    .line 407
    .line 408
    .line 409
    return p0

    .line 410
    :cond_3c
    const p0, 0x7f040186

    .line 411
    .line 412
    .line 413
    return p0

    .line 414
    :cond_3d
    if-eqz p2, :cond_3e

    .line 415
    .line 416
    const p0, 0x7f040181

    .line 417
    .line 418
    .line 419
    return p0

    .line 420
    :cond_3e
    const p0, 0x7f040182

    .line 421
    .line 422
    .line 423
    return p0

    .line 424
    :pswitch_8
    if-eq p1, v2, :cond_44

    .line 425
    .line 426
    if-eq p1, v1, :cond_42

    .line 427
    .line 428
    if-eq p1, v0, :cond_40

    .line 429
    .line 430
    if-eqz p2, :cond_3f

    .line 431
    .line 432
    const p0, 0x7f04020f

    .line 433
    .line 434
    .line 435
    return p0

    .line 436
    :cond_3f
    const p0, 0x7f040210

    .line 437
    .line 438
    .line 439
    return p0

    .line 440
    :cond_40
    if-eqz p2, :cond_41

    .line 441
    .line 442
    const p0, 0x7f04020b

    .line 443
    .line 444
    .line 445
    return p0

    .line 446
    :cond_41
    const p0, 0x7f04020c

    .line 447
    .line 448
    .line 449
    return p0

    .line 450
    :cond_42
    if-eqz p2, :cond_43

    .line 451
    .line 452
    const p0, 0x7f04020d

    .line 453
    .line 454
    .line 455
    return p0

    .line 456
    :cond_43
    const p0, 0x7f04020e

    .line 457
    .line 458
    .line 459
    return p0

    .line 460
    :cond_44
    if-eqz p2, :cond_45

    .line 461
    .line 462
    const p0, 0x7f040209

    .line 463
    .line 464
    .line 465
    return p0

    .line 466
    :cond_45
    const p0, 0x7f04020a

    .line 467
    .line 468
    .line 469
    return p0

    .line 470
    :pswitch_9
    if-eq p1, v2, :cond_4b

    .line 471
    .line 472
    if-eq p1, v1, :cond_49

    .line 473
    .line 474
    if-eq p1, v0, :cond_47

    .line 475
    .line 476
    if-eqz p2, :cond_46

    .line 477
    .line 478
    const p0, 0x7f0401f7

    .line 479
    .line 480
    .line 481
    return p0

    .line 482
    :cond_46
    const p0, 0x7f0401f8

    .line 483
    .line 484
    .line 485
    return p0

    .line 486
    :cond_47
    if-eqz p2, :cond_48

    .line 487
    .line 488
    const p0, 0x7f0401f3

    .line 489
    .line 490
    .line 491
    return p0

    .line 492
    :cond_48
    const p0, 0x7f0401f4

    .line 493
    .line 494
    .line 495
    return p0

    .line 496
    :cond_49
    if-eqz p2, :cond_4a

    .line 497
    .line 498
    const p0, 0x7f0401f5

    .line 499
    .line 500
    .line 501
    return p0

    .line 502
    :cond_4a
    const p0, 0x7f0401f6

    .line 503
    .line 504
    .line 505
    return p0

    .line 506
    :cond_4b
    if-eqz p2, :cond_4c

    .line 507
    .line 508
    const p0, 0x7f0401f1

    .line 509
    .line 510
    .line 511
    return p0

    .line 512
    :cond_4c
    const p0, 0x7f0401f2

    .line 513
    .line 514
    .line 515
    return p0

    .line 516
    :pswitch_a
    if-eq p1, v2, :cond_52

    .line 517
    .line 518
    if-eq p1, v1, :cond_50

    .line 519
    .line 520
    if-eq p1, v0, :cond_4e

    .line 521
    .line 522
    if-eqz p2, :cond_4d

    .line 523
    .line 524
    const p0, 0x7f0401cf

    .line 525
    .line 526
    .line 527
    return p0

    .line 528
    :cond_4d
    const p0, 0x7f0401d0

    .line 529
    .line 530
    .line 531
    return p0

    .line 532
    :cond_4e
    if-eqz p2, :cond_4f

    .line 533
    .line 534
    const p0, 0x7f0401cb

    .line 535
    .line 536
    .line 537
    return p0

    .line 538
    :cond_4f
    const p0, 0x7f0401cc

    .line 539
    .line 540
    .line 541
    return p0

    .line 542
    :cond_50
    if-eqz p2, :cond_51

    .line 543
    .line 544
    const p0, 0x7f0401cd

    .line 545
    .line 546
    .line 547
    return p0

    .line 548
    :cond_51
    const p0, 0x7f0401ce

    .line 549
    .line 550
    .line 551
    return p0

    .line 552
    :cond_52
    if-eqz p2, :cond_53

    .line 553
    .line 554
    const p0, 0x7f0401c9

    .line 555
    .line 556
    .line 557
    return p0

    .line 558
    :cond_53
    const p0, 0x7f0401ca

    .line 559
    .line 560
    .line 561
    return p0

    .line 562
    :pswitch_b
    if-eq p1, v2, :cond_59

    .line 563
    .line 564
    if-eq p1, v1, :cond_57

    .line 565
    .line 566
    if-eq p1, v0, :cond_55

    .line 567
    .line 568
    if-eqz p2, :cond_54

    .line 569
    .line 570
    const p0, 0x7f0401ef

    .line 571
    .line 572
    .line 573
    return p0

    .line 574
    :cond_54
    const p0, 0x7f0401f0

    .line 575
    .line 576
    .line 577
    return p0

    .line 578
    :cond_55
    if-eqz p2, :cond_56

    .line 579
    .line 580
    const p0, 0x7f0401eb

    .line 581
    .line 582
    .line 583
    return p0

    .line 584
    :cond_56
    const p0, 0x7f0401ec

    .line 585
    .line 586
    .line 587
    return p0

    .line 588
    :cond_57
    if-eqz p2, :cond_58

    .line 589
    .line 590
    const p0, 0x7f0401ed

    .line 591
    .line 592
    .line 593
    return p0

    .line 594
    :cond_58
    const p0, 0x7f0401ee

    .line 595
    .line 596
    .line 597
    return p0

    .line 598
    :cond_59
    if-eqz p2, :cond_5a

    .line 599
    .line 600
    const p0, 0x7f0401e9

    .line 601
    .line 602
    .line 603
    return p0

    .line 604
    :cond_5a
    const p0, 0x7f0401ea

    .line 605
    .line 606
    .line 607
    return p0

    .line 608
    :pswitch_c
    if-eq p1, v2, :cond_60

    .line 609
    .line 610
    if-eq p1, v1, :cond_5e

    .line 611
    .line 612
    if-eq p1, v0, :cond_5c

    .line 613
    .line 614
    if-eqz p2, :cond_5b

    .line 615
    .line 616
    const p0, 0x7f0401df

    .line 617
    .line 618
    .line 619
    return p0

    .line 620
    :cond_5b
    const p0, 0x7f0401e0

    .line 621
    .line 622
    .line 623
    return p0

    .line 624
    :cond_5c
    if-eqz p2, :cond_5d

    .line 625
    .line 626
    const p0, 0x7f0401db

    .line 627
    .line 628
    .line 629
    return p0

    .line 630
    :cond_5d
    const p0, 0x7f0401dc

    .line 631
    .line 632
    .line 633
    return p0

    .line 634
    :cond_5e
    if-eqz p2, :cond_5f

    .line 635
    .line 636
    const p0, 0x7f0401dd

    .line 637
    .line 638
    .line 639
    return p0

    .line 640
    :cond_5f
    const p0, 0x7f0401de

    .line 641
    .line 642
    .line 643
    return p0

    .line 644
    :cond_60
    if-eqz p2, :cond_61

    .line 645
    .line 646
    const p0, 0x7f0401d9

    .line 647
    .line 648
    .line 649
    return p0

    .line 650
    :cond_61
    const p0, 0x7f0401da

    .line 651
    .line 652
    .line 653
    return p0

    .line 654
    :pswitch_d
    if-eq p1, v2, :cond_67

    .line 655
    .line 656
    if-eq p1, v1, :cond_65

    .line 657
    .line 658
    if-eq p1, v0, :cond_63

    .line 659
    .line 660
    if-eqz p2, :cond_62

    .line 661
    .line 662
    const p0, 0x7f0401d7

    .line 663
    .line 664
    .line 665
    return p0

    .line 666
    :cond_62
    const p0, 0x7f0401d8

    .line 667
    .line 668
    .line 669
    return p0

    .line 670
    :cond_63
    if-eqz p2, :cond_64

    .line 671
    .line 672
    const p0, 0x7f0401d3

    .line 673
    .line 674
    .line 675
    return p0

    .line 676
    :cond_64
    const p0, 0x7f0401d4

    .line 677
    .line 678
    .line 679
    return p0

    .line 680
    :cond_65
    if-eqz p2, :cond_66

    .line 681
    .line 682
    const p0, 0x7f0401d5

    .line 683
    .line 684
    .line 685
    return p0

    .line 686
    :cond_66
    const p0, 0x7f0401d6

    .line 687
    .line 688
    .line 689
    return p0

    .line 690
    :cond_67
    if-eqz p2, :cond_68

    .line 691
    .line 692
    const p0, 0x7f0401d1

    .line 693
    .line 694
    .line 695
    return p0

    .line 696
    :cond_68
    const p0, 0x7f0401d2

    .line 697
    .line 698
    .line 699
    return p0

    .line 700
    :pswitch_e
    if-eq p1, v2, :cond_6e

    .line 701
    .line 702
    if-eq p1, v1, :cond_6c

    .line 703
    .line 704
    if-eq p1, v0, :cond_6a

    .line 705
    .line 706
    if-eqz p2, :cond_69

    .line 707
    .line 708
    const p0, 0x7f0401ff

    .line 709
    .line 710
    .line 711
    return p0

    .line 712
    :cond_69
    const p0, 0x7f040200

    .line 713
    .line 714
    .line 715
    return p0

    .line 716
    :cond_6a
    if-eqz p2, :cond_6b

    .line 717
    .line 718
    const p0, 0x7f0401fb

    .line 719
    .line 720
    .line 721
    return p0

    .line 722
    :cond_6b
    const p0, 0x7f0401fc

    .line 723
    .line 724
    .line 725
    return p0

    .line 726
    :cond_6c
    if-eqz p2, :cond_6d

    .line 727
    .line 728
    const p0, 0x7f0401fd

    .line 729
    .line 730
    .line 731
    return p0

    .line 732
    :cond_6d
    const p0, 0x7f0401fe

    .line 733
    .line 734
    .line 735
    return p0

    .line 736
    :cond_6e
    if-eqz p2, :cond_6f

    .line 737
    .line 738
    const p0, 0x7f0401f9

    .line 739
    .line 740
    .line 741
    return p0

    .line 742
    :cond_6f
    const p0, 0x7f0401fa

    .line 743
    .line 744
    .line 745
    return p0

    .line 746
    :pswitch_f
    if-eq p1, v2, :cond_75

    .line 747
    .line 748
    if-eq p1, v1, :cond_73

    .line 749
    .line 750
    if-eq p1, v0, :cond_71

    .line 751
    .line 752
    if-eqz p2, :cond_70

    .line 753
    .line 754
    const p0, 0x7f0401e7

    .line 755
    .line 756
    .line 757
    return p0

    .line 758
    :cond_70
    const p0, 0x7f0401e8

    .line 759
    .line 760
    .line 761
    return p0

    .line 762
    :cond_71
    if-eqz p2, :cond_72

    .line 763
    .line 764
    const p0, 0x7f0401e3

    .line 765
    .line 766
    .line 767
    return p0

    .line 768
    :cond_72
    const p0, 0x7f0401e4

    .line 769
    .line 770
    .line 771
    return p0

    .line 772
    :cond_73
    if-eqz p2, :cond_74

    .line 773
    .line 774
    const p0, 0x7f0401e5

    .line 775
    .line 776
    .line 777
    return p0

    .line 778
    :cond_74
    const p0, 0x7f0401e6

    .line 779
    .line 780
    .line 781
    return p0

    .line 782
    :cond_75
    if-eqz p2, :cond_76

    .line 783
    .line 784
    const p0, 0x7f0401e1

    .line 785
    .line 786
    .line 787
    return p0

    .line 788
    :cond_76
    const p0, 0x7f0401e2

    .line 789
    .line 790
    .line 791
    return p0

    .line 792
    :pswitch_10
    if-eq p1, v2, :cond_7c

    .line 793
    .line 794
    if-eq p1, v1, :cond_7a

    .line 795
    .line 796
    if-eq p1, v0, :cond_78

    .line 797
    .line 798
    if-eqz p2, :cond_77

    .line 799
    .line 800
    const p0, 0x7f0401bf

    .line 801
    .line 802
    .line 803
    return p0

    .line 804
    :cond_77
    const p0, 0x7f0401c0

    .line 805
    .line 806
    .line 807
    return p0

    .line 808
    :cond_78
    if-eqz p2, :cond_79

    .line 809
    .line 810
    const p0, 0x7f0401bb

    .line 811
    .line 812
    .line 813
    return p0

    .line 814
    :cond_79
    const p0, 0x7f0401bc

    .line 815
    .line 816
    .line 817
    return p0

    .line 818
    :cond_7a
    if-eqz p2, :cond_7b

    .line 819
    .line 820
    const p0, 0x7f0401bd

    .line 821
    .line 822
    .line 823
    return p0

    .line 824
    :cond_7b
    const p0, 0x7f0401be

    .line 825
    .line 826
    .line 827
    return p0

    .line 828
    :cond_7c
    if-eqz p2, :cond_7d

    .line 829
    .line 830
    const p0, 0x7f0401b9

    .line 831
    .line 832
    .line 833
    return p0

    .line 834
    :cond_7d
    const p0, 0x7f0401ba

    .line 835
    .line 836
    .line 837
    return p0

    .line 838
    :pswitch_11
    if-eq p1, v2, :cond_83

    .line 839
    .line 840
    if-eq p1, v1, :cond_81

    .line 841
    .line 842
    if-eq p1, v0, :cond_7f

    .line 843
    .line 844
    if-eqz p2, :cond_7e

    .line 845
    .line 846
    const p0, 0x7f040207

    .line 847
    .line 848
    .line 849
    return p0

    .line 850
    :cond_7e
    const p0, 0x7f040208

    .line 851
    .line 852
    .line 853
    return p0

    .line 854
    :cond_7f
    if-eqz p2, :cond_80

    .line 855
    .line 856
    const p0, 0x7f040203

    .line 857
    .line 858
    .line 859
    return p0

    .line 860
    :cond_80
    const p0, 0x7f040204

    .line 861
    .line 862
    .line 863
    return p0

    .line 864
    :cond_81
    if-eqz p2, :cond_82

    .line 865
    .line 866
    const p0, 0x7f040205

    .line 867
    .line 868
    .line 869
    return p0

    .line 870
    :cond_82
    const p0, 0x7f040206

    .line 871
    .line 872
    .line 873
    return p0

    .line 874
    :cond_83
    if-eqz p2, :cond_84

    .line 875
    .line 876
    const p0, 0x7f040201

    .line 877
    .line 878
    .line 879
    return p0

    .line 880
    :cond_84
    const p0, 0x7f040202

    .line 881
    .line 882
    .line 883
    return p0

    .line 884
    nop

    .line 885
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public X(Landroid/content/Context;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract x(Landroid/content/Context;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;I)V
.end method

.method public abstract Х(Landroid/content/Context;Lׅ/ae1;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;Landroid/net/Uri;)V
.end method
