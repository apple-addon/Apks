.class public final LLb/L;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lorg/slf4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/L;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/L;->a:Lorg/slf4j/Logger;

    .line 8
    .line 9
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

.method public static a(LLb/P;LLb/P;[[BILLb/v0;LLb/m0;LLb/m0;)V
    .locals 27
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p1 .. p1}, LLb/P;->X1()Ldb/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/G;->k()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-le v0, v2, :cond_3

    .line 15
    .line 16
    :try_start_0
    invoke-virtual/range {p1 .. p1}, LLb/P;->u1()V
    :try_end_0
    .catch LLb/q0; {:try_start_0 .. :try_end_0} :catch_3
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_2

    .line 17
    .line 18
    .line 19
    const/16 v0, 0x10

    .line 20
    .line 21
    move-object/from16 v9, p6

    .line 22
    .line 23
    :try_start_1
    invoke-virtual {v9, v0}, LLb/m0;->r(I)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual/range {p0 .. p0}, LLb/P;->getAttributes()I

    .line 30
    .line 31
    .line 32
    move-result v11

    .line 33
    invoke-virtual/range {p0 .. p0}, LLb/P;->d()J

    .line 34
    .line 35
    .line 36
    move-result-wide v12

    .line 37
    invoke-virtual/range {p0 .. p0}, LLb/P;->l()J

    .line 38
    .line 39
    .line 40
    move-result-wide v14

    .line 41
    invoke-virtual/range {p0 .. p0}, LLb/P;->w()J

    .line 42
    .line 43
    .line 44
    move-result-wide v16

    .line 45
    move-object/from16 v10, p1

    .line 46
    .line 47
    invoke-virtual/range {v10 .. v17}, LLb/P;->H2(IJJJ)V

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :catch_0
    move-exception v0

    .line 52
    goto :goto_0

    .line 53
    :catch_1
    move-exception v0

    .line 54
    goto :goto_1

    .line 55
    :cond_0
    invoke-virtual/range {p0 .. p0}, LLb/P;->getAttributes()I

    .line 56
    .line 57
    .line 58
    move-result v19

    .line 59
    invoke-virtual/range {p0 .. p0}, LLb/P;->l()J

    .line 60
    .line 61
    .line 62
    move-result-wide v22

    .line 63
    const-wide/16 v24, 0x0

    .line 64
    .line 65
    const-wide/16 v20, 0x0

    .line 66
    .line 67
    move-object/from16 v18, p1

    .line 68
    .line 69
    invoke-virtual/range {v18 .. v25}, LLb/P;->H2(IJJJ)V
    :try_end_1
    .catch LLb/q0; {:try_start_1 .. :try_end_1} :catch_1
    .catch LLb/O; {:try_start_1 .. :try_end_1} :catch_0

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :catch_2
    move-exception v0

    .line 74
    move-object/from16 v9, p6

    .line 75
    .line 76
    :goto_0
    sget-object v1, LLb/L;->a:Lorg/slf4j/Logger;

    .line 77
    .line 78
    const-string v2, "copyTo0"

    .line 79
    .line 80
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, LLb/O;->c()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    const v2, -0x3fffffde    # -2.000008f

    .line 88
    .line 89
    .line 90
    if-eq v1, v2, :cond_4

    .line 91
    .line 92
    invoke-virtual {v0}, LLb/O;->c()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    const v2, -0x3fffffcb    # -2.0000126f

    .line 97
    .line 98
    .line 99
    if-ne v1, v2, :cond_1

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_1
    throw v0

    .line 103
    :catch_3
    move-exception v0

    .line 104
    move-object/from16 v9, p6

    .line 105
    .line 106
    :goto_1
    invoke-virtual/range {p0 .. p0}, LLb/P;->getContext()Ldb/d;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-interface {v2}, Ldb/i;->R()Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-eqz v2, :cond_2

    .line 119
    .line 120
    sget-object v2, LLb/L;->a:Lorg/slf4j/Logger;

    .line 121
    .line 122
    new-instance v3, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 125
    .line 126
    .line 127
    const-string v4, "Failed to set file attributes on "

    .line 128
    .line 129
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-interface {v2, v1, v0}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_2
    throw v0

    .line 144
    :cond_3
    move-object/from16 v9, p6

    .line 145
    .line 146
    :cond_4
    :goto_2
    :try_start_2
    const-string v0, "*"
    :try_end_2
    .catch Ljava/net/MalformedURLException; {:try_start_2 .. :try_end_2} :catch_5

    .line 147
    .line 148
    const/16 v1, 0x16

    .line 149
    .line 150
    const/4 v2, 0x0

    .line 151
    move-object/from16 v10, p0

    .line 152
    .line 153
    :try_start_3
    invoke-static {v10, v0, v1, v2, v2}, LLb/N;->b(LLb/P;Ljava/lang/String;ILdb/w;Ldb/v;)Ldb/g;

    .line 154
    .line 155
    .line 156
    move-result-object v1
    :try_end_3
    .catch Ljava/net/MalformedURLException; {:try_start_3 .. :try_end_3} :catch_4

    .line 157
    :goto_3
    :try_start_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-eqz v0, :cond_7

    .line 162
    .line 163
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    move-object v11, v0

    .line 168
    check-cast v11, Ldb/F;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 169
    .line 170
    :try_start_5
    new-instance v26, LLb/P;

    .line 171
    .line 172
    invoke-interface {v11}, Ldb/F;->X1()Ldb/G;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-interface {v0}, Ldb/G;->getName()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v14

    .line 180
    invoke-interface {v11}, Ldb/F;->X1()Ldb/G;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-interface {v0}, Ldb/G;->getType()I

    .line 185
    .line 186
    .line 187
    move-result v16

    .line 188
    invoke-interface {v11}, Ldb/F;->getAttributes()I

    .line 189
    .line 190
    .line 191
    move-result v17

    .line 192
    invoke-interface {v11}, Ldb/F;->d()J

    .line 193
    .line 194
    .line 195
    move-result-wide v18

    .line 196
    invoke-interface {v11}, Ldb/F;->l()J

    .line 197
    .line 198
    .line 199
    move-result-wide v20

    .line 200
    invoke-interface {v11}, Ldb/F;->w()J

    .line 201
    .line 202
    .line 203
    move-result-wide v22

    .line 204
    invoke-interface {v11}, Ldb/F;->length()J

    .line 205
    .line 206
    .line 207
    move-result-wide v24

    .line 208
    const/4 v15, 0x1

    .line 209
    move-object/from16 v12, v26

    .line 210
    .line 211
    move-object/from16 v13, p1

    .line 212
    .line 213
    invoke-direct/range {v12 .. v25}, LLb/P;-><init>(Ldb/F;Ljava/lang/String;ZIIJJJJ)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 214
    .line 215
    .line 216
    :try_start_6
    instance-of v0, v11, LLb/P;

    .line 217
    .line 218
    if-eqz v0, :cond_5

    .line 219
    .line 220
    move-object v2, v11

    .line 221
    check-cast v2, LLb/P;

    .line 222
    .line 223
    move-object/from16 v3, v26

    .line 224
    .line 225
    move-object/from16 v4, p2

    .line 226
    .line 227
    move/from16 v5, p3

    .line 228
    .line 229
    move-object/from16 v6, p4

    .line 230
    .line 231
    move-object/from16 v7, p5

    .line 232
    .line 233
    move-object/from16 v8, p6

    .line 234
    .line 235
    invoke-virtual/range {v2 .. v8}, LLb/P;->f(LLb/P;[[BILLb/v0;LLb/m0;LLb/m0;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 236
    .line 237
    .line 238
    goto :goto_4

    .line 239
    :catchall_0
    move-exception v0

    .line 240
    move-object v2, v0

    .line 241
    goto :goto_5

    .line 242
    :cond_5
    :goto_4
    :try_start_7
    invoke-virtual/range {v26 .. v26}, LLb/P;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 243
    .line 244
    .line 245
    :try_start_8
    invoke-interface {v11}, Ldb/F;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 246
    .line 247
    .line 248
    goto :goto_3

    .line 249
    :catchall_1
    move-exception v0

    .line 250
    move-object v2, v0

    .line 251
    goto :goto_9

    .line 252
    :catchall_2
    move-exception v0

    .line 253
    move-object v2, v0

    .line 254
    goto :goto_7

    .line 255
    :goto_5
    :try_start_9
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 256
    :catchall_3
    move-exception v0

    .line 257
    move-object v3, v0

    .line 258
    :try_start_a
    invoke-virtual/range {v26 .. v26}, LLb/P;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 259
    .line 260
    .line 261
    goto :goto_6

    .line 262
    :catchall_4
    move-exception v0

    .line 263
    move-object v4, v0

    .line 264
    :try_start_b
    invoke-virtual {v2, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 265
    .line 266
    .line 267
    :goto_6
    throw v3
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 268
    :goto_7
    :try_start_c
    throw v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 269
    :catchall_5
    move-exception v0

    .line 270
    move-object v3, v0

    .line 271
    if-eqz v11, :cond_6

    .line 272
    .line 273
    :try_start_d
    invoke-interface {v11}, Ldb/F;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 274
    .line 275
    .line 276
    goto :goto_8

    .line 277
    :catchall_6
    move-exception v0

    .line 278
    move-object v4, v0

    .line 279
    :try_start_e
    invoke-virtual {v2, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 280
    .line 281
    .line 282
    :cond_6
    :goto_8
    throw v3
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 283
    :cond_7
    :try_start_f
    invoke-interface {v1}, Ldb/g;->close()V
    :try_end_f
    .catch Ljava/net/MalformedURLException; {:try_start_f .. :try_end_f} :catch_4

    .line 284
    .line 285
    .line 286
    return-void

    .line 287
    :catch_4
    move-exception v0

    .line 288
    goto :goto_b

    .line 289
    :goto_9
    :try_start_10
    throw v2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 290
    :catchall_7
    move-exception v0

    .line 291
    move-object v3, v0

    .line 292
    if-eqz v1, :cond_8

    .line 293
    .line 294
    :try_start_11
    invoke-interface {v1}, Ldb/g;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 295
    .line 296
    .line 297
    goto :goto_a

    .line 298
    :catchall_8
    move-exception v0

    .line 299
    move-object v1, v0

    .line 300
    :try_start_12
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 301
    .line 302
    .line 303
    :cond_8
    :goto_a
    throw v3
    :try_end_12
    .catch Ljava/net/MalformedURLException; {:try_start_12 .. :try_end_12} :catch_4

    .line 304
    :catch_5
    move-exception v0

    .line 305
    move-object/from16 v10, p0

    .line 306
    .line 307
    :goto_b
    new-instance v1, LLb/O;

    .line 308
    .line 309
    invoke-virtual/range {p0 .. p0}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    invoke-virtual {v2}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    invoke-direct {v1, v2, v0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 318
    .line 319
    .line 320
    throw v1
.end method

.method public static b(LLb/P;LLb/P;[[BILLb/v0;LLb/m0;LLb/m0;)V
    .locals 26
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    move-object/from16 v14, p4

    .line 6
    .line 7
    move-object/from16 v8, p5

    .line 8
    .line 9
    move-object/from16 v13, p6

    .line 10
    .line 11
    invoke-virtual/range {p5 .. p5}, LLb/m0;->o()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v12, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual/range {p6 .. p6}, LLb/m0;->o()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual/range {p5 .. p6}, LLb/m0;->a2(Ldb/L;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    :try_start_0
    invoke-static {v7, v15, v8, v13, v12}, LLb/L;->d(LLb/P;LLb/P;LLb/m0;LLb/m0;Z)V
    :try_end_0
    .catch LLb/q0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    move-exception v0

    .line 35
    move-object v1, v0

    .line 36
    sget-object v0, LLb/L;->a:Lorg/slf4j/Logger;

    .line 37
    .line 38
    const-string v2, "Server side copy failed"

    .line 39
    .line 40
    invoke-interface {v0, v2, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v1}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    throw v0

    .line 48
    :catch_1
    move-exception v0

    .line 49
    move-object v1, v0

    .line 50
    sget-object v0, LLb/L;->a:Lorg/slf4j/Logger;

    .line 51
    .line 52
    const-string v2, "Server side copy not supported, falling back to normal copying"

    .line 53
    .line 54
    invoke-interface {v0, v2, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    const/16 v5, 0x80

    .line 58
    .line 59
    const/4 v6, 0x0

    .line 60
    const/4 v2, 0x0

    .line 61
    const/4 v3, 0x1

    .line 62
    const/4 v4, 0x1

    .line 63
    move-object/from16 v1, p0

    .line 64
    .line 65
    :try_start_1
    invoke-virtual/range {v1 .. v6}, LLb/P;->j2(IIIII)LLb/S;

    .line 66
    .line 67
    .line 68
    move-result-object v1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_3

    .line 69
    :try_start_2
    new-instance v2, LLb/T;

    .line 70
    .line 71
    invoke-direct {v2, v7, v8, v1}, LLb/T;-><init>(LLb/P;LLb/m0;LLb/S;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 72
    .line 73
    .line 74
    :try_start_3
    invoke-virtual/range {p0 .. p0}, LLb/P;->getAttributes()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    invoke-static {v15, v0, v12}, LLb/L;->c(LLb/P;IZ)LLb/S;

    .line 79
    .line 80
    .line 81
    move-result-object v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 82
    :try_start_4
    new-instance v4, LLb/U;

    .line 83
    .line 84
    const/16 v5, 0x102

    .line 85
    .line 86
    const/4 v6, 0x0

    .line 87
    const/16 v16, 0x52

    .line 88
    .line 89
    move-object v8, v4

    .line 90
    move-object/from16 v9, p1

    .line 91
    .line 92
    move-object/from16 v10, p6

    .line 93
    .line 94
    move-object v11, v3

    .line 95
    move/from16 v12, v16

    .line 96
    .line 97
    move v13, v5

    .line 98
    move-object v5, v14

    .line 99
    move v14, v6

    .line 100
    invoke-direct/range {v8 .. v14}, LLb/U;-><init>(LLb/P;LLb/m0;LLb/S;III)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 101
    .line 102
    .line 103
    :try_start_5
    invoke-virtual/range {p0 .. p0}, LLb/P;->l()J

    .line 104
    .line 105
    .line 106
    move-result-wide v8

    .line 107
    invoke-virtual/range {p0 .. p0}, LLb/P;->d()J

    .line 108
    .line 109
    .line 110
    move-result-wide v20

    .line 111
    invoke-virtual/range {p0 .. p0}, LLb/P;->w()J

    .line 112
    .line 113
    .line 114
    move-result-wide v24

    .line 115
    const-wide/16 v10, 0x0

    .line 116
    .line 117
    const/4 v12, 0x0

    .line 118
    :goto_0
    aget-object v6, p2, v12

    .line 119
    .line 120
    invoke-virtual {v2, v6}, LLb/T;->read([B)I

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    monitor-enter p4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 125
    :try_start_6
    invoke-virtual/range {p4 .. p4}, LLb/v0;->a()V

    .line 126
    .line 127
    .line 128
    :goto_1
    invoke-virtual/range {p4 .. p4}, LLb/v0;->b()Z

    .line 129
    .line 130
    .line 131
    move-result v13
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 132
    if-nez v13, :cond_1

    .line 133
    .line 134
    :try_start_7
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Object;->wait()V
    :try_end_7
    .catch Ljava/lang/InterruptedException; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :catchall_0
    move-exception v0

    .line 139
    goto/16 :goto_6

    .line 140
    .line 141
    :catch_2
    move-exception v0

    .line 142
    move-object v6, v0

    .line 143
    :try_start_8
    new-instance v0, LLb/O;

    .line 144
    .line 145
    invoke-virtual/range {p1 .. p1}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    invoke-virtual {v8}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    invoke-direct {v0, v8, v6}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    throw v0

    .line 157
    :cond_1
    invoke-virtual/range {p4 .. p4}, LLb/v0;->a()V

    .line 158
    .line 159
    .line 160
    const/4 v13, 0x1

    .line 161
    if-gtz v6, :cond_6

    .line 162
    .line 163
    monitor-exit p4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 164
    :try_start_9
    sget-object v5, LLb/L;->a:Lorg/slf4j/Logger;

    .line 165
    .line 166
    invoke-interface {v5}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    if-eqz v6, :cond_2

    .line 171
    .line 172
    const-string v6, "Copied a total of %d bytes"

    .line 173
    .line 174
    new-array v12, v13, [Ljava/lang/Object;

    .line 175
    .line 176
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 177
    .line 178
    .line 179
    move-result-object v10

    .line 180
    const/4 v14, 0x0

    .line 181
    aput-object v10, v12, v14

    .line 182
    .line 183
    invoke-static {v6, v12}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    invoke-interface {v5, v6}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    goto :goto_2

    .line 191
    :catchall_1
    move-exception v0

    .line 192
    move-object v5, v0

    .line 193
    goto/16 :goto_7

    .line 194
    .line 195
    :cond_2
    const/4 v14, 0x0

    .line 196
    :goto_2
    invoke-virtual/range {p6 .. p6}, LLb/m0;->o()Z

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    if-eqz v5, :cond_3

    .line 201
    .line 202
    new-instance v5, Lxb/e;

    .line 203
    .line 204
    invoke-virtual/range {p6 .. p6}, LLb/m0;->b()Ldb/i;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    invoke-virtual {v3}, LLb/S;->g()[B

    .line 209
    .line 210
    .line 211
    move-result-object v10

    .line 212
    invoke-direct {v5, v6, v10}, Lxb/e;-><init>(Ldb/i;[B)V

    .line 213
    .line 214
    .line 215
    new-instance v6, Lob/b;

    .line 216
    .line 217
    const-wide/16 v10, 0x0

    .line 218
    .line 219
    move-object/from16 v16, v6

    .line 220
    .line 221
    move-wide/from16 v17, v20

    .line 222
    .line 223
    move-wide/from16 v19, v24

    .line 224
    .line 225
    move-wide/from16 v21, v8

    .line 226
    .line 227
    move-wide/from16 v23, v10

    .line 228
    .line 229
    move/from16 v25, v0

    .line 230
    .line 231
    invoke-direct/range {v16 .. v25}, Lob/b;-><init>(JJJJI)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v5, v6}, Lxb/e;->h1(Lob/g;)V

    .line 235
    .line 236
    .line 237
    new-array v0, v14, [LLb/B;

    .line 238
    .line 239
    move-object/from16 v6, p6

    .line 240
    .line 241
    invoke-virtual {v6, v5, v0}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 242
    .line 243
    .line 244
    goto :goto_3

    .line 245
    :cond_3
    move-object/from16 v6, p6

    .line 246
    .line 247
    const/16 v5, 0x10

    .line 248
    .line 249
    invoke-virtual {v6, v5}, LLb/m0;->r(I)Z

    .line 250
    .line 251
    .line 252
    move-result v5

    .line 253
    if-eqz v5, :cond_4

    .line 254
    .line 255
    new-instance v5, Lub/j;

    .line 256
    .line 257
    invoke-virtual/range {p6 .. p6}, LLb/m0;->b()Ldb/i;

    .line 258
    .line 259
    .line 260
    move-result-object v17

    .line 261
    invoke-virtual {v3}, LLb/S;->f()I

    .line 262
    .line 263
    .line 264
    move-result v18

    .line 265
    move-object/from16 v16, v5

    .line 266
    .line 267
    move/from16 v19, v0

    .line 268
    .line 269
    move-wide/from16 v22, v8

    .line 270
    .line 271
    invoke-direct/range {v16 .. v25}, Lub/j;-><init>(Ldb/i;IIJJJ)V

    .line 272
    .line 273
    .line 274
    new-instance v0, Lub/k;

    .line 275
    .line 276
    invoke-virtual/range {p6 .. p6}, LLb/m0;->b()Ldb/i;

    .line 277
    .line 278
    .line 279
    move-result-object v8

    .line 280
    invoke-direct {v0, v8}, Lub/k;-><init>(Ldb/i;)V

    .line 281
    .line 282
    .line 283
    new-array v8, v14, [LLb/B;

    .line 284
    .line 285
    invoke-virtual {v6, v5, v0, v8}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 286
    .line 287
    .line 288
    goto :goto_3

    .line 289
    :cond_4
    new-instance v5, Lqb/z;

    .line 290
    .line 291
    invoke-virtual/range {p6 .. p6}, LLb/m0;->b()Ldb/i;

    .line 292
    .line 293
    .line 294
    move-result-object v17

    .line 295
    invoke-virtual/range {p1 .. p1}, LLb/P;->N0()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v18

    .line 299
    move-object/from16 v16, v5

    .line 300
    .line 301
    move/from16 v19, v0

    .line 302
    .line 303
    move-wide/from16 v20, v8

    .line 304
    .line 305
    invoke-direct/range {v16 .. v21}, Lqb/z;-><init>(Ldb/i;Ljava/lang/String;IJ)V

    .line 306
    .line 307
    .line 308
    new-instance v0, Lqb/A;

    .line 309
    .line 310
    invoke-virtual/range {p6 .. p6}, LLb/m0;->b()Ldb/i;

    .line 311
    .line 312
    .line 313
    move-result-object v8

    .line 314
    invoke-direct {v0, v8}, Lqb/A;-><init>(Ldb/i;)V

    .line 315
    .line 316
    .line 317
    new-array v8, v14, [LLb/B;

    .line 318
    .line 319
    invoke-virtual {v6, v5, v0, v8}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 320
    .line 321
    .line 322
    :goto_3
    :try_start_a
    invoke-virtual {v4}, LLb/U;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 323
    .line 324
    .line 325
    if-eqz v3, :cond_5

    .line 326
    .line 327
    :try_start_b
    invoke-virtual {v3}, LLb/S;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 328
    .line 329
    .line 330
    goto :goto_4

    .line 331
    :catchall_2
    move-exception v0

    .line 332
    move-object v3, v0

    .line 333
    goto :goto_b

    .line 334
    :cond_5
    :goto_4
    :try_start_c
    invoke-virtual {v2}, LLb/T;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 335
    .line 336
    .line 337
    if-eqz v1, :cond_a

    .line 338
    .line 339
    :try_start_d
    invoke-virtual {v1}, LLb/S;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_3

    .line 340
    .line 341
    .line 342
    goto/16 :goto_10

    .line 343
    .line 344
    :catch_3
    move-exception v0

    .line 345
    goto :goto_f

    .line 346
    :catchall_3
    move-exception v0

    .line 347
    move-object v2, v0

    .line 348
    goto :goto_d

    .line 349
    :catchall_4
    move-exception v0

    .line 350
    move-object v4, v0

    .line 351
    goto :goto_9

    .line 352
    :cond_6
    :try_start_e
    aget-object v14, p2, v12

    .line 353
    .line 354
    invoke-virtual {v5, v14, v6, v4}, LLb/v0;->c([BILLb/U;)V

    .line 355
    .line 356
    .line 357
    monitor-exit p4

    .line 358
    if-ne v12, v13, :cond_7

    .line 359
    .line 360
    const/4 v12, 0x0

    .line 361
    goto :goto_5

    .line 362
    :cond_7
    const/4 v12, 0x1

    .line 363
    :goto_5
    int-to-long v13, v6

    .line 364
    add-long/2addr v10, v13

    .line 365
    goto/16 :goto_0

    .line 366
    .line 367
    :goto_6
    monitor-exit p4
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 368
    :try_start_f
    throw v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 369
    :goto_7
    :try_start_10
    throw v5
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_5

    .line 370
    :catchall_5
    move-exception v0

    .line 371
    move-object v6, v0

    .line 372
    :try_start_11
    invoke-virtual {v4}, LLb/U;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    .line 373
    .line 374
    .line 375
    goto :goto_8

    .line 376
    :catchall_6
    move-exception v0

    .line 377
    move-object v4, v0

    .line 378
    :try_start_12
    invoke-virtual {v5, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 379
    .line 380
    .line 381
    :goto_8
    throw v6
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_4

    .line 382
    :goto_9
    :try_start_13
    throw v4
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_7

    .line 383
    :catchall_7
    move-exception v0

    .line 384
    move-object v5, v0

    .line 385
    if-eqz v3, :cond_8

    .line 386
    .line 387
    :try_start_14
    invoke-virtual {v3}, LLb/S;->close()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_8

    .line 388
    .line 389
    .line 390
    goto :goto_a

    .line 391
    :catchall_8
    move-exception v0

    .line 392
    move-object v3, v0

    .line 393
    :try_start_15
    invoke-virtual {v4, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 394
    .line 395
    .line 396
    :cond_8
    :goto_a
    throw v5
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_2

    .line 397
    :goto_b
    :try_start_16
    throw v3
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_9

    .line 398
    :catchall_9
    move-exception v0

    .line 399
    move-object v4, v0

    .line 400
    :try_start_17
    invoke-virtual {v2}, LLb/T;->close()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_a

    .line 401
    .line 402
    .line 403
    goto :goto_c

    .line 404
    :catchall_a
    move-exception v0

    .line 405
    move-object v2, v0

    .line 406
    :try_start_18
    invoke-virtual {v3, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 407
    .line 408
    .line 409
    :goto_c
    throw v4
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_3

    .line 410
    :goto_d
    :try_start_19
    throw v2
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_b

    .line 411
    :catchall_b
    move-exception v0

    .line 412
    move-object v3, v0

    .line 413
    if-eqz v1, :cond_9

    .line 414
    .line 415
    :try_start_1a
    invoke-virtual {v1}, LLb/S;->close()V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_c

    .line 416
    .line 417
    .line 418
    goto :goto_e

    .line 419
    :catchall_c
    move-exception v0

    .line 420
    move-object v1, v0

    .line 421
    :try_start_1b
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 422
    .line 423
    .line 424
    :cond_9
    :goto_e
    throw v3
    :try_end_1b
    .catch Ljava/io/IOException; {:try_start_1b .. :try_end_1b} :catch_3

    .line 425
    :goto_f
    invoke-virtual/range {p0 .. p0}, LLb/P;->getContext()Ldb/d;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-interface {v1}, Ldb/i;->R()Z

    .line 434
    .line 435
    .line 436
    move-result v1

    .line 437
    if-eqz v1, :cond_b

    .line 438
    .line 439
    sget-object v1, LLb/L;->a:Lorg/slf4j/Logger;

    .line 440
    .line 441
    const-string v2, "Copy failed"

    .line 442
    .line 443
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 444
    .line 445
    .line 446
    :cond_a
    :goto_10
    return-void

    .line 447
    :cond_b
    new-instance v1, LLb/O;

    .line 448
    .line 449
    new-instance v2, Ljava/lang/StringBuilder;

    .line 450
    .line 451
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 452
    .line 453
    .line 454
    const-string v3, "Failed to copy file from ["

    .line 455
    .line 456
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    invoke-virtual/range {p0 .. p0}, LLb/P;->toString()Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v3

    .line 463
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 464
    .line 465
    .line 466
    const-string v3, "] to ["

    .line 467
    .line 468
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 469
    .line 470
    .line 471
    invoke-virtual/range {p1 .. p1}, LLb/P;->toString()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v3

    .line 475
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    .line 478
    const-string v3, "]"

    .line 479
    .line 480
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 481
    .line 482
    .line 483
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    invoke-direct {v1, v2, v0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 488
    .line 489
    .line 490
    throw v1
.end method

.method public static c(LLb/P;IZ)LLb/S;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    move/from16 v1, p2

    .line 2
    .line 3
    const/16 v2, 0x102

    .line 4
    .line 5
    or-int v5, v2, v1

    .line 6
    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v8, 0x0

    .line 9
    const/16 v4, 0x52

    .line 10
    .line 11
    move-object/from16 v3, p0

    .line 12
    .line 13
    move/from16 v7, p1

    .line 14
    .line 15
    :try_start_0
    invoke-virtual/range {v3 .. v8}, LLb/P;->j2(IIIII)LLb/S;

    .line 16
    .line 17
    .line 18
    move-result-object v0
    :try_end_0
    .catch LLb/K; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    return-object v0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    move-object v3, v0

    .line 22
    sget-object v0, LLb/L;->a:Lorg/slf4j/Logger;

    .line 23
    .line 24
    const-string v4, "copyTo0"

    .line 25
    .line 26
    invoke-interface {v0, v4, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual/range {p0 .. p0}, LLb/P;->getAttributes()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    and-int/lit8 v4, v0, 0x1

    .line 34
    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    and-int/lit8 v6, v0, -0x2

    .line 38
    .line 39
    const-wide/16 v9, 0x0

    .line 40
    .line 41
    const-wide/16 v11, 0x0

    .line 42
    .line 43
    const-wide/16 v7, 0x0

    .line 44
    .line 45
    move-object/from16 v5, p0

    .line 46
    .line 47
    invoke-virtual/range {v5 .. v12}, LLb/P;->H2(IJJJ)V

    .line 48
    .line 49
    .line 50
    or-int/lit16 v15, v1, 0x102

    .line 51
    .line 52
    const/16 v16, 0x0

    .line 53
    .line 54
    const/16 v18, 0x0

    .line 55
    .line 56
    const/16 v14, 0x52

    .line 57
    .line 58
    move-object/from16 v13, p0

    .line 59
    .line 60
    move/from16 v17, p1

    .line 61
    .line 62
    invoke-virtual/range {v13 .. v18}, LLb/P;->j2(IIIII)LLb/S;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    return-object v0

    .line 67
    :cond_0
    throw v3
.end method

.method public static d(LLb/P;LLb/P;LLb/m0;LLb/m0;Z)V
    .locals 30
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const-class v2, Lzb/c;

    .line 4
    .line 5
    sget-object v0, LLb/L;->a:Lorg/slf4j/Logger;

    .line 6
    .line 7
    const-string v3, "Trying server side copy"

    .line 8
    .line 9
    invoke-interface {v0, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/16 v8, 0x80

    .line 13
    .line 14
    const/4 v9, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x1

    .line 18
    const/4 v7, 0x1

    .line 19
    move-object/from16 v4, p0

    .line 20
    .line 21
    :try_start_0
    invoke-virtual/range {v4 .. v9}, LLb/P;->j2(IIIII)LLb/S;

    .line 22
    .line 23
    .line 24
    move-result-object v4
    :try_end_0
    .catch LLb/q0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 25
    :try_start_1
    invoke-virtual {v4}, LLb/S;->q0()J

    .line 26
    .line 27
    .line 28
    move-result-wide v5

    .line 29
    const-wide/16 v7, 0x0

    .line 30
    .line 31
    const/4 v9, 0x0

    .line 32
    const/4 v10, 0x1

    .line 33
    cmp-long v0, v5, v7

    .line 34
    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    invoke-virtual/range {p0 .. p0}, LLb/P;->getAttributes()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    xor-int/lit8 v2, p4, 0x1

    .line 42
    .line 43
    invoke-static {v1, v0, v2}, LLb/L;->c(LLb/P;IZ)LLb/S;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_0

    .line 48
    .line 49
    invoke-virtual {v0}, LLb/S;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    move-object v1, v0

    .line 55
    goto/16 :goto_a

    .line 56
    .line 57
    :cond_0
    :goto_0
    :try_start_2
    invoke-virtual {v4}, LLb/S;->close()V
    :try_end_2
    .catch LLb/q0; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :catchall_1
    move-exception v0

    .line 62
    goto/16 :goto_e

    .line 63
    .line 64
    :catch_0
    move-exception v0

    .line 65
    goto/16 :goto_c

    .line 66
    .line 67
    :catch_1
    move-exception v0

    .line 68
    goto/16 :goto_d

    .line 69
    .line 70
    :cond_1
    :try_start_3
    new-instance v0, Lzb/a;

    .line 71
    .line 72
    invoke-virtual/range {p2 .. p2}, LLb/m0;->b()Ldb/i;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-virtual {v4}, LLb/S;->g()[B

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    const v11, 0x140078

    .line 81
    .line 82
    .line 83
    invoke-direct {v0, v5, v11, v6}, Lzb/a;-><init>(Ldb/i;I[B)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v10}, Lzb/a;->f1(I)V

    .line 87
    .line 88
    .line 89
    new-array v5, v9, [LLb/B;

    .line 90
    .line 91
    move-object/from16 v6, p2

    .line 92
    .line 93
    invoke-virtual {v6, v0, v5}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Lzb/b;

    .line 98
    .line 99
    const-class v5, Lzb/g;

    .line 100
    .line 101
    invoke-virtual {v0, v5}, Lzb/b;->i1(Ljava/lang/Class;)Ldb/k;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Lzb/g;

    .line 106
    .line 107
    invoke-virtual {v4}, LLb/S;->q0()J

    .line 108
    .line 109
    .line 110
    move-result-wide v11

    .line 111
    invoke-virtual {v0}, Lzb/g;->d()[B

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    const/16 v0, 0x100

    .line 116
    .line 117
    const/high16 v13, 0x100000

    .line 118
    .line 119
    const/high16 v14, 0x1000000

    .line 120
    .line 121
    move-wide v15, v7

    .line 122
    const/16 v17, 0x0

    .line 123
    .line 124
    :goto_1
    cmp-long v18, v15, v11

    .line 125
    .line 126
    if-gez v18, :cond_c

    .line 127
    .line 128
    sub-long v18, v11, v15

    .line 129
    .line 130
    int-to-long v7, v14

    .line 131
    cmp-long v20, v18, v7

    .line 132
    .line 133
    if-lez v20, :cond_2

    .line 134
    .line 135
    move-wide/from16 v18, v7

    .line 136
    .line 137
    :cond_2
    int-to-long v7, v13

    .line 138
    div-long v9, v18, v7

    .line 139
    .line 140
    long-to-int v10, v9

    .line 141
    add-int/lit8 v9, v10, 0x1

    .line 142
    .line 143
    if-le v9, v0, :cond_3

    .line 144
    .line 145
    move v10, v0

    .line 146
    move/from16 v18, v10

    .line 147
    .line 148
    move v9, v13

    .line 149
    goto :goto_2

    .line 150
    :cond_3
    move/from16 v23, v9

    .line 151
    .line 152
    move/from16 v22, v10

    .line 153
    .line 154
    rem-long v9, v18, v7

    .line 155
    .line 156
    long-to-int v10, v9

    .line 157
    if-eqz v10, :cond_4

    .line 158
    .line 159
    move/from16 v18, v0

    .line 160
    .line 161
    move v9, v10

    .line 162
    move/from16 v10, v23

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_4
    move/from16 v18, v0

    .line 166
    .line 167
    move v9, v13

    .line 168
    move/from16 v10, v22

    .line 169
    .line 170
    :goto_2
    new-array v0, v10, [Lzb/d;

    .line 171
    .line 172
    const/4 v6, 0x0

    .line 173
    const-wide/16 v22, 0x0

    .line 174
    .line 175
    :goto_3
    if-ge v6, v10, :cond_6

    .line 176
    .line 177
    add-long v27, v15, v22

    .line 178
    .line 179
    move/from16 v19, v9

    .line 180
    .line 181
    add-int/lit8 v9, v10, -0x1

    .line 182
    .line 183
    if-ne v6, v9, :cond_5

    .line 184
    .line 185
    move/from16 v29, v19

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_5
    move/from16 v29, v13

    .line 189
    .line 190
    :goto_4
    new-instance v9, Lzb/d;

    .line 191
    .line 192
    move-object/from16 v24, v9

    .line 193
    .line 194
    move-wide/from16 v25, v27

    .line 195
    .line 196
    invoke-direct/range {v24 .. v29}, Lzb/d;-><init>(JJI)V

    .line 197
    .line 198
    .line 199
    aput-object v9, v0, v6

    .line 200
    .line 201
    add-long v22, v22, v7

    .line 202
    .line 203
    add-int/lit8 v6, v6, 0x1

    .line 204
    .line 205
    move/from16 v9, v19

    .line 206
    .line 207
    goto :goto_3

    .line 208
    :cond_6
    if-eqz v3, :cond_7

    .line 209
    .line 210
    invoke-virtual {v3}, LLb/S;->m1()Z

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    if-nez v6, :cond_8

    .line 215
    .line 216
    :cond_7
    invoke-virtual/range {p0 .. p0}, LLb/P;->getAttributes()I

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    const/4 v7, 0x1

    .line 221
    xor-int/lit8 v8, p4, 0x1

    .line 222
    .line 223
    invoke-static {v1, v6, v8}, LLb/L;->c(LLb/P;IZ)LLb/S;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    :cond_8
    new-instance v6, Lzb/a;

    .line 228
    .line 229
    invoke-virtual/range {p2 .. p2}, LLb/m0;->b()Ldb/i;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    if-eqz p4, :cond_9

    .line 234
    .line 235
    const v8, 0x1480f2

    .line 236
    .line 237
    .line 238
    goto :goto_5

    .line 239
    :cond_9
    const v8, 0x1440f2    # 1.860008E-39f

    .line 240
    .line 241
    .line 242
    :goto_5
    invoke-virtual {v3}, LLb/S;->g()[B

    .line 243
    .line 244
    .line 245
    move-result-object v9

    .line 246
    invoke-direct {v6, v7, v8, v9}, Lzb/a;-><init>(Ldb/i;I[B)V

    .line 247
    .line 248
    .line 249
    const/4 v7, 0x1

    .line 250
    invoke-virtual {v6, v7}, Lzb/a;->f1(I)V

    .line 251
    .line 252
    .line 253
    new-instance v8, Lzb/e;

    .line 254
    .line 255
    invoke-direct {v8, v5, v0}, Lzb/e;-><init>([B[Lzb/d;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v6, v8}, Lzb/a;->g1(Ldb/p;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 259
    .line 260
    .line 261
    :try_start_4
    new-array v0, v7, [LLb/B;

    .line 262
    .line 263
    sget-object v7, LLb/B;->c:LLb/B;

    .line 264
    .line 265
    const/4 v8, 0x0

    .line 266
    aput-object v7, v0, v8
    :try_end_4
    .catch LLb/O; {:try_start_4 .. :try_end_4} :catch_5
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 267
    .line 268
    move-object/from16 v7, p3

    .line 269
    .line 270
    :try_start_5
    invoke-virtual {v7, v6, v0}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    check-cast v0, Lzb/b;

    .line 275
    .line 276
    invoke-virtual {v0, v2}, Lzb/b;->i1(Ljava/lang/Class;)Ldb/k;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    check-cast v0, Lzb/c;

    .line 281
    .line 282
    sget-object v8, LLb/L;->a:Lorg/slf4j/Logger;

    .line 283
    .line 284
    invoke-interface {v8}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 285
    .line 286
    .line 287
    move-result v9

    .line 288
    if-eqz v9, :cond_a

    .line 289
    .line 290
    const-string v9, "Wrote %d bytes (%d chunks, last partial write %d)"

    .line 291
    .line 292
    const/4 v10, 0x3

    .line 293
    new-array v10, v10, [Ljava/lang/Object;

    .line 294
    .line 295
    invoke-virtual {v0}, Lzb/c;->h()I

    .line 296
    .line 297
    .line 298
    move-result v19

    .line 299
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 300
    .line 301
    .line 302
    move-result-object v19
    :try_end_5
    .catch LLb/O; {:try_start_5 .. :try_end_5} :catch_4
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 303
    const/16 v20, 0x0

    .line 304
    .line 305
    :try_start_6
    aput-object v19, v10, v20

    .line 306
    .line 307
    invoke-virtual {v0}, Lzb/c;->f()I

    .line 308
    .line 309
    .line 310
    move-result v19

    .line 311
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 312
    .line 313
    .line 314
    move-result-object v19
    :try_end_6
    .catch LLb/O; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 315
    const/16 v21, 0x1

    .line 316
    .line 317
    :try_start_7
    aput-object v19, v10, v21

    .line 318
    .line 319
    invoke-virtual {v0}, Lzb/c;->d()I

    .line 320
    .line 321
    .line 322
    move-result v19

    .line 323
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 324
    .line 325
    .line 326
    move-result-object v19

    .line 327
    const/16 v22, 0x2

    .line 328
    .line 329
    aput-object v19, v10, v22

    .line 330
    .line 331
    invoke-static {v9, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v9

    .line 335
    invoke-interface {v8, v9}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    goto :goto_8

    .line 339
    :catch_2
    move-exception v0

    .line 340
    goto :goto_9

    .line 341
    :catch_3
    move-exception v0

    .line 342
    :goto_6
    const/16 v21, 0x1

    .line 343
    .line 344
    goto :goto_9

    .line 345
    :catch_4
    move-exception v0

    .line 346
    :goto_7
    const/16 v20, 0x0

    .line 347
    .line 348
    goto :goto_6

    .line 349
    :cond_a
    const/16 v20, 0x0

    .line 350
    .line 351
    const/16 v21, 0x1

    .line 352
    .line 353
    :goto_8
    invoke-virtual {v0}, Lzb/c;->h()I

    .line 354
    .line 355
    .line 356
    move-result v0
    :try_end_7
    .catch LLb/O; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 357
    int-to-long v8, v0

    .line 358
    add-long/2addr v15, v8

    .line 359
    move-object/from16 v6, p2

    .line 360
    .line 361
    move/from16 v0, v18

    .line 362
    .line 363
    const-wide/16 v7, 0x0

    .line 364
    .line 365
    const/4 v9, 0x0

    .line 366
    const/4 v10, 0x1

    .line 367
    goto/16 :goto_1

    .line 368
    .line 369
    :catch_5
    move-exception v0

    .line 370
    move-object/from16 v7, p3

    .line 371
    .line 372
    goto :goto_7

    .line 373
    :goto_9
    :try_start_8
    invoke-virtual {v6}, Lvb/c;->E0()Lvb/d;

    .line 374
    .line 375
    .line 376
    move-result-object v6

    .line 377
    check-cast v6, Lzb/b;

    .line 378
    .line 379
    if-nez v17, :cond_b

    .line 380
    .line 381
    invoke-virtual {v6}, Lvb/d;->n0()Z

    .line 382
    .line 383
    .line 384
    move-result v8

    .line 385
    if-eqz v8, :cond_b

    .line 386
    .line 387
    invoke-virtual {v6}, Lvb/d;->D()Z

    .line 388
    .line 389
    .line 390
    move-result v8

    .line 391
    if-nez v8, :cond_b

    .line 392
    .line 393
    invoke-virtual {v6}, Lvb/b;->G0()I

    .line 394
    .line 395
    .line 396
    move-result v8

    .line 397
    const v9, -0x3ffffff3    # -2.000003f

    .line 398
    .line 399
    .line 400
    if-ne v8, v9, :cond_b

    .line 401
    .line 402
    invoke-virtual {v6, v2}, Lzb/b;->i1(Ljava/lang/Class;)Ldb/k;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    check-cast v0, Lzb/c;

    .line 407
    .line 408
    invoke-virtual {v0}, Lzb/c;->f()I

    .line 409
    .line 410
    .line 411
    move-result v6

    .line 412
    invoke-virtual {v0}, Lzb/c;->d()I

    .line 413
    .line 414
    .line 415
    move-result v13

    .line 416
    invoke-virtual {v0}, Lzb/c;->h()I

    .line 417
    .line 418
    .line 419
    move-result v14

    .line 420
    move v0, v6

    .line 421
    const-wide/16 v7, 0x0

    .line 422
    .line 423
    const/4 v9, 0x0

    .line 424
    const/4 v10, 0x1

    .line 425
    const/16 v17, 0x1

    .line 426
    .line 427
    move-object/from16 v6, p2

    .line 428
    .line 429
    goto/16 :goto_1

    .line 430
    .line 431
    :cond_b
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 432
    :cond_c
    :try_start_9
    invoke-virtual {v4}, LLb/S;->close()V
    :try_end_9
    .catch LLb/q0; {:try_start_9 .. :try_end_9} :catch_1
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 433
    .line 434
    .line 435
    if-eqz v3, :cond_d

    .line 436
    .line 437
    invoke-virtual {v3}, LLb/S;->close()V

    .line 438
    .line 439
    .line 440
    :cond_d
    return-void

    .line 441
    :goto_a
    :try_start_a
    throw v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 442
    :catchall_2
    move-exception v0

    .line 443
    move-object v2, v0

    .line 444
    if-eqz v4, :cond_e

    .line 445
    .line 446
    :try_start_b
    invoke-virtual {v4}, LLb/S;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 447
    .line 448
    .line 449
    goto :goto_b

    .line 450
    :catchall_3
    move-exception v0

    .line 451
    move-object v4, v0

    .line 452
    :try_start_c
    invoke-virtual {v1, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 453
    .line 454
    .line 455
    :cond_e
    :goto_b
    throw v2
    :try_end_c
    .catch LLb/q0; {:try_start_c .. :try_end_c} :catch_1
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 456
    :goto_c
    :try_start_d
    new-instance v1, Ldb/e;

    .line 457
    .line 458
    const-string v2, "Server side copy failed"

    .line 459
    .line 460
    invoke-direct {v1, v2, v0}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 461
    .line 462
    .line 463
    throw v1

    .line 464
    :goto_d
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    .line 465
    :goto_e
    if-eqz v3, :cond_f

    .line 466
    .line 467
    invoke-virtual {v3}, LLb/S;->close()V

    .line 468
    .line 469
    .line 470
    :cond_f
    throw v0
.end method
