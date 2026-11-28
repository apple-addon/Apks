.class public final LB4/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw4/n;


# static fields
.field public static final d:Ljava/util/regex/Pattern;

.field public static final e:Ljava/util/regex/Pattern;


# instance fields
.field public final a:Ljava/lang/StringBuilder;

.field public final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LC3/K;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LB4/a;->d:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    const-string v0, "\\{\\\\.*?\\}"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, LB4/a;->e:Ljava/util/regex/Pattern;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LB4/a;->a:Ljava/lang/StringBuilder;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LB4/a;->b:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v0, LC3/K;

    .line 19
    .line 20
    invoke-direct {v0}, LC3/K;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LB4/a;->c:LC3/K;

    .line 24
    .line 25
    return-void
.end method

.method public static c(Landroid/text/Spanned;Ljava/lang/String;)LB3/a;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    new-instance v1, LB3/a$a;

    .line 4
    .line 5
    invoke-direct {v1}, LB3/a$a;-><init>()V

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p0

    .line 9
    .line 10
    iput-object v2, v1, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    iput-object v2, v1, LB3/a$a;->b:Landroid/graphics/Bitmap;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, LB3/a$a;->a()LB3/a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x2

    .line 27
    const/4 v4, 0x1

    .line 28
    const-string v5, "{\\an1}"

    .line 29
    .line 30
    const-string v7, "{\\an2}"

    .line 31
    .line 32
    const-string v8, "{\\an3}"

    .line 33
    .line 34
    const-string v9, "{\\an4}"

    .line 35
    .line 36
    const-string v11, "{\\an5}"

    .line 37
    .line 38
    const-string v12, "{\\an6}"

    .line 39
    .line 40
    const-string v13, "{\\an7}"

    .line 41
    .line 42
    const-string v15, "{\\an8}"

    .line 43
    .line 44
    const-string v6, "{\\an9}"

    .line 45
    .line 46
    const/16 v16, -0x1

    .line 47
    .line 48
    const/4 v10, 0x3

    .line 49
    const/4 v14, 0x0

    .line 50
    sparse-switch v2, :sswitch_data_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :sswitch_0
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_1

    .line 59
    .line 60
    const/4 v2, 0x5

    .line 61
    goto :goto_1

    .line 62
    :sswitch_1
    invoke-virtual {v0, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_1

    .line 67
    .line 68
    const/16 v2, 0x8

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :sswitch_2
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_1

    .line 76
    .line 77
    move v2, v3

    .line 78
    goto :goto_1

    .line 79
    :sswitch_3
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_1

    .line 84
    .line 85
    const/4 v2, 0x4

    .line 86
    goto :goto_1

    .line 87
    :sswitch_4
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_1

    .line 92
    .line 93
    const/4 v2, 0x7

    .line 94
    goto :goto_1

    .line 95
    :sswitch_5
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_1

    .line 100
    .line 101
    move v2, v4

    .line 102
    goto :goto_1

    .line 103
    :sswitch_6
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-eqz v2, :cond_1

    .line 108
    .line 109
    move v2, v10

    .line 110
    goto :goto_1

    .line 111
    :sswitch_7
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-eqz v2, :cond_1

    .line 116
    .line 117
    const/4 v2, 0x6

    .line 118
    goto :goto_1

    .line 119
    :sswitch_8
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    if-eqz v2, :cond_1

    .line 124
    .line 125
    move v2, v14

    .line 126
    goto :goto_1

    .line 127
    :cond_1
    :goto_0
    move/from16 v2, v16

    .line 128
    .line 129
    :goto_1
    if-eqz v2, :cond_3

    .line 130
    .line 131
    if-eq v2, v4, :cond_3

    .line 132
    .line 133
    if-eq v2, v3, :cond_3

    .line 134
    .line 135
    if-eq v2, v10, :cond_2

    .line 136
    .line 137
    const/4 v10, 0x4

    .line 138
    if-eq v2, v10, :cond_2

    .line 139
    .line 140
    const/4 v10, 0x5

    .line 141
    if-eq v2, v10, :cond_2

    .line 142
    .line 143
    iput v4, v1, LB3/a$a;->i:I

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_2
    iput v3, v1, LB3/a$a;->i:I

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_3
    iput v14, v1, LB3/a$a;->i:I

    .line 150
    .line 151
    :goto_2
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    sparse-switch v2, :sswitch_data_1

    .line 156
    .line 157
    .line 158
    goto :goto_3

    .line 159
    :sswitch_9
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_4

    .line 164
    .line 165
    const/4 v6, 0x5

    .line 166
    goto :goto_4

    .line 167
    :sswitch_a
    invoke-virtual {v0, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_4

    .line 172
    .line 173
    const/4 v6, 0x4

    .line 174
    goto :goto_4

    .line 175
    :sswitch_b
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_4

    .line 180
    .line 181
    const/4 v6, 0x3

    .line 182
    goto :goto_4

    .line 183
    :sswitch_c
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_4

    .line 188
    .line 189
    const/16 v6, 0x8

    .line 190
    .line 191
    goto :goto_4

    .line 192
    :sswitch_d
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_4

    .line 197
    .line 198
    const/4 v6, 0x7

    .line 199
    goto :goto_4

    .line 200
    :sswitch_e
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    if-eqz v0, :cond_4

    .line 205
    .line 206
    const/4 v6, 0x6

    .line 207
    goto :goto_4

    .line 208
    :sswitch_f
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-eqz v0, :cond_4

    .line 213
    .line 214
    move v6, v3

    .line 215
    goto :goto_4

    .line 216
    :sswitch_10
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_4

    .line 221
    .line 222
    move v6, v4

    .line 223
    goto :goto_4

    .line 224
    :sswitch_11
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-eqz v0, :cond_4

    .line 229
    .line 230
    move v6, v14

    .line 231
    goto :goto_4

    .line 232
    :cond_4
    :goto_3
    move/from16 v6, v16

    .line 233
    .line 234
    :goto_4
    if-eqz v6, :cond_6

    .line 235
    .line 236
    if-eq v6, v4, :cond_6

    .line 237
    .line 238
    if-eq v6, v3, :cond_6

    .line 239
    .line 240
    const/4 v0, 0x3

    .line 241
    if-eq v6, v0, :cond_5

    .line 242
    .line 243
    const/4 v10, 0x4

    .line 244
    if-eq v6, v10, :cond_5

    .line 245
    .line 246
    const/4 v10, 0x5

    .line 247
    if-eq v6, v10, :cond_5

    .line 248
    .line 249
    iput v4, v1, LB3/a$a;->g:I

    .line 250
    .line 251
    goto :goto_5

    .line 252
    :cond_5
    iput v14, v1, LB3/a$a;->g:I

    .line 253
    .line 254
    goto :goto_5

    .line 255
    :cond_6
    iput v3, v1, LB3/a$a;->g:I

    .line 256
    .line 257
    :goto_5
    iget v0, v1, LB3/a$a;->i:I

    .line 258
    .line 259
    const v2, 0x3da3d70a    # 0.08f

    .line 260
    .line 261
    .line 262
    const/high16 v5, 0x3f000000    # 0.5f

    .line 263
    .line 264
    const v6, 0x3f6b851f    # 0.92f

    .line 265
    .line 266
    .line 267
    if-eqz v0, :cond_9

    .line 268
    .line 269
    if-eq v0, v4, :cond_8

    .line 270
    .line 271
    if-ne v0, v3, :cond_7

    .line 272
    .line 273
    move v0, v6

    .line 274
    goto :goto_6

    .line 275
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 276
    .line 277
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 278
    .line 279
    .line 280
    throw v0

    .line 281
    :cond_8
    move v0, v5

    .line 282
    goto :goto_6

    .line 283
    :cond_9
    move v0, v2

    .line 284
    :goto_6
    iput v0, v1, LB3/a$a;->h:F

    .line 285
    .line 286
    iget v0, v1, LB3/a$a;->g:I

    .line 287
    .line 288
    if-eqz v0, :cond_c

    .line 289
    .line 290
    if-eq v0, v4, :cond_b

    .line 291
    .line 292
    if-ne v0, v3, :cond_a

    .line 293
    .line 294
    move v2, v6

    .line 295
    goto :goto_7

    .line 296
    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 297
    .line 298
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 299
    .line 300
    .line 301
    throw v0

    .line 302
    :cond_b
    move v2, v5

    .line 303
    :cond_c
    :goto_7
    iput v2, v1, LB3/a$a;->e:F

    .line 304
    .line 305
    iput v14, v1, LB3/a$a;->f:I

    .line 306
    .line 307
    invoke-virtual {v1}, LB3/a$a;->a()LB3/a;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    return-object v0

    .line 312
    nop

    .line 313
    :sswitch_data_0
    .sparse-switch
        -0x28ddbde6 -> :sswitch_8
        -0x28ddbdc7 -> :sswitch_7
        -0x28ddbda8 -> :sswitch_6
        -0x28ddbd89 -> :sswitch_5
        -0x28ddbd6a -> :sswitch_4
        -0x28ddbd4b -> :sswitch_3
        -0x28ddbd2c -> :sswitch_2
        -0x28ddbd0d -> :sswitch_1
        -0x28ddbcee -> :sswitch_0
    .end sparse-switch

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
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    :sswitch_data_1
    .sparse-switch
        -0x28ddbde6 -> :sswitch_11
        -0x28ddbdc7 -> :sswitch_10
        -0x28ddbda8 -> :sswitch_f
        -0x28ddbd89 -> :sswitch_e
        -0x28ddbd6a -> :sswitch_d
        -0x28ddbd4b -> :sswitch_c
        -0x28ddbd2c -> :sswitch_b
        -0x28ddbd0d -> :sswitch_a
        -0x28ddbcee -> :sswitch_9
    .end sparse-switch
.end method

.method public static d(Ljava/util/regex/Matcher;I)J
    .locals 6

    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    const-wide/32 v2, 0x36ee80

    .line 14
    .line 15
    .line 16
    mul-long/2addr v0, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    :goto_0
    add-int/lit8 v2, p1, 0x2

    .line 21
    .line 22
    invoke-virtual {p0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    const-wide/32 v4, 0xea60

    .line 34
    .line 35
    .line 36
    mul-long/2addr v2, v4

    .line 37
    add-long/2addr v2, v0

    .line 38
    add-int/lit8 v0, p1, 0x3

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    const-wide/16 v4, 0x3e8

    .line 52
    .line 53
    mul-long/2addr v0, v4

    .line 54
    add-long/2addr v0, v2

    .line 55
    add-int/lit8 p1, p1, 0x4

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_1

    .line 62
    .line 63
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 64
    .line 65
    .line 66
    move-result-wide p0

    .line 67
    add-long/2addr v0, p0

    .line 68
    :cond_1
    mul-long/2addr v0, v4

    .line 69
    return-wide v0
.end method


# virtual methods
.method public final b([BIILw4/n$b;LC3/o;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lw4/n$b;",
            "LC3/o<",
            "Lw4/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    add-int v4, v1, p3

    .line 10
    .line 11
    iget-object v5, v0, LB4/a;->c:LC3/K;

    .line 12
    .line 13
    move-object/from16 v6, p1

    .line 14
    .line 15
    invoke-virtual {v5, v6, v4}, LC3/K;->L([BI)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v5, v1}, LC3/K;->N(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v5}, LC3/K;->J()Ljava/nio/charset/Charset;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 29
    .line 30
    :goto_0
    iget-wide v6, v2, Lw4/n$b;->a:J

    .line 31
    .line 32
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    cmp-long v4, v6, v8

    .line 38
    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    iget-boolean v2, v2, Lw4/n$b;->b:Z

    .line 42
    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    new-instance v2, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const/4 v2, 0x0

    .line 52
    :goto_1
    invoke-virtual {v5, v1}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    if-eqz v4, :cond_d

    .line 57
    .line 58
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v11

    .line 62
    if-eqz v11, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    :try_start_0
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, v1}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    if-nez v4, :cond_3

    .line 73
    .line 74
    const-string v0, "Unexpected end"

    .line 75
    .line 76
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_9

    .line 80
    .line 81
    :cond_3
    sget-object v11, LB4/a;->d:Ljava/util/regex/Pattern;

    .line 82
    .line 83
    invoke-virtual {v11, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 84
    .line 85
    .line 86
    move-result-object v11

    .line 87
    invoke-virtual {v11}, Ljava/util/regex/Matcher;->matches()Z

    .line 88
    .line 89
    .line 90
    move-result v12

    .line 91
    if-eqz v12, :cond_c

    .line 92
    .line 93
    const/4 v4, 0x1

    .line 94
    invoke-static {v11, v4}, LB4/a;->d(Ljava/util/regex/Matcher;I)J

    .line 95
    .line 96
    .line 97
    move-result-wide v14

    .line 98
    const/4 v4, 0x6

    .line 99
    invoke-static {v11, v4}, LB4/a;->d(Ljava/util/regex/Matcher;I)J

    .line 100
    .line 101
    .line 102
    move-result-wide v11

    .line 103
    iget-object v4, v0, LB4/a;->a:Ljava/lang/StringBuilder;

    .line 104
    .line 105
    const/4 v13, 0x0

    .line 106
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 107
    .line 108
    .line 109
    move-wide/from16 p1, v8

    .line 110
    .line 111
    iget-object v8, v0, LB4/a;->b:Ljava/util/ArrayList;

    .line 112
    .line 113
    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v5, v1}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    :goto_2
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result v16

    .line 124
    if-nez v16, :cond_6

    .line 125
    .line 126
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 127
    .line 128
    .line 129
    move-result v16

    .line 130
    if-lez v16, :cond_4

    .line 131
    .line 132
    const-string v10, "<br>"

    .line 133
    .line 134
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    :cond_4
    invoke-virtual {v9}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    new-instance v10, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {v10, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    sget-object v13, LB4/a;->e:Ljava/util/regex/Pattern;

    .line 147
    .line 148
    invoke-virtual {v13, v9}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    const/4 v13, 0x0

    .line 153
    :goto_3
    invoke-virtual {v9}, Ljava/util/regex/Matcher;->find()Z

    .line 154
    .line 155
    .line 156
    move-result v16

    .line 157
    if-eqz v16, :cond_5

    .line 158
    .line 159
    invoke-virtual {v9}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    invoke-virtual {v9}, Ljava/util/regex/Matcher;->start()I

    .line 167
    .line 168
    .line 169
    move-result v16

    .line 170
    move-object/from16 v17, v0

    .line 171
    .line 172
    sub-int v0, v16, v13

    .line 173
    .line 174
    invoke-virtual/range {v17 .. v17}, Ljava/lang/String;->length()I

    .line 175
    .line 176
    .line 177
    move-result v16

    .line 178
    move-wide/from16 v18, v6

    .line 179
    .line 180
    add-int v6, v0, v16

    .line 181
    .line 182
    const-string v7, ""

    .line 183
    .line 184
    invoke-virtual {v10, v0, v6, v7}, Ljava/lang/StringBuilder;->replace(IILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    add-int v13, v13, v16

    .line 188
    .line 189
    move-object/from16 v0, p0

    .line 190
    .line 191
    move-wide/from16 v6, v18

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_5
    move-wide/from16 v18, v6

    .line 195
    .line 196
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v5, v1}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    move-object/from16 v0, p0

    .line 208
    .line 209
    move-wide/from16 v6, v18

    .line 210
    .line 211
    const/4 v13, 0x0

    .line 212
    goto :goto_2

    .line 213
    :cond_6
    move-wide/from16 v18, v6

    .line 214
    .line 215
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-static {v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    const/4 v13, 0x0

    .line 224
    :goto_4
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    if-ge v13, v4, :cond_8

    .line 229
    .line 230
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    check-cast v4, Ljava/lang/String;

    .line 235
    .line 236
    const-string v6, "\\{\\\\an[1-9]\\}"

    .line 237
    .line 238
    invoke-virtual {v4, v6}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 239
    .line 240
    .line 241
    move-result v6

    .line 242
    if-eqz v6, :cond_7

    .line 243
    .line 244
    goto :goto_5

    .line 245
    :cond_7
    add-int/lit8 v13, v13, 0x1

    .line 246
    .line 247
    goto :goto_4

    .line 248
    :cond_8
    const/4 v4, 0x0

    .line 249
    :goto_5
    cmp-long v6, v18, p1

    .line 250
    .line 251
    if-eqz v6, :cond_9

    .line 252
    .line 253
    cmp-long v6, v11, v18

    .line 254
    .line 255
    if-ltz v6, :cond_a

    .line 256
    .line 257
    :cond_9
    move-wide v6, v11

    .line 258
    goto :goto_6

    .line 259
    :cond_a
    if-eqz v2, :cond_b

    .line 260
    .line 261
    move-wide v6, v11

    .line 262
    new-instance v12, Lw4/c;

    .line 263
    .line 264
    invoke-static {v0, v4}, LB4/a;->c(Landroid/text/Spanned;Ljava/lang/String;)LB3/a;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    invoke-static {v0}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 269
    .line 270
    .line 271
    move-result-object v13

    .line 272
    sub-long v16, v6, v14

    .line 273
    .line 274
    invoke-direct/range {v12 .. v17}, Lw4/c;-><init>(Ljava/util/List;JJ)V

    .line 275
    .line 276
    .line 277
    invoke-interface {v2, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    goto :goto_7

    .line 281
    :goto_6
    new-instance v12, Lw4/c;

    .line 282
    .line 283
    invoke-static {v0, v4}, LB4/a;->c(Landroid/text/Spanned;Ljava/lang/String;)LB3/a;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-static {v0}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 288
    .line 289
    .line 290
    move-result-object v13

    .line 291
    sub-long v16, v6, v14

    .line 292
    .line 293
    invoke-direct/range {v12 .. v17}, Lw4/c;-><init>(Ljava/util/List;JJ)V

    .line 294
    .line 295
    .line 296
    invoke-interface {v3, v12}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    :cond_b
    :goto_7
    move-object/from16 v0, p0

    .line 300
    .line 301
    move-wide/from16 v8, p1

    .line 302
    .line 303
    move-wide/from16 v6, v18

    .line 304
    .line 305
    goto/16 :goto_1

    .line 306
    .line 307
    :cond_c
    move-wide/from16 v18, v6

    .line 308
    .line 309
    move-wide/from16 p1, v8

    .line 310
    .line 311
    const-string v0, "Skipping invalid timing: "

    .line 312
    .line 313
    invoke-virtual {v0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    :goto_8
    move-object/from16 v0, p0

    .line 321
    .line 322
    goto/16 :goto_1

    .line 323
    .line 324
    :catch_0
    move-wide/from16 v18, v6

    .line 325
    .line 326
    move-wide/from16 p1, v8

    .line 327
    .line 328
    const-string v0, "Skipping invalid index: "

    .line 329
    .line 330
    invoke-virtual {v0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    goto :goto_8

    .line 338
    :cond_d
    :goto_9
    if-eqz v2, :cond_e

    .line 339
    .line 340
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-eqz v1, :cond_e

    .line 349
    .line 350
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    check-cast v1, Lw4/c;

    .line 355
    .line 356
    invoke-interface {v3, v1}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    goto :goto_a

    .line 360
    :cond_e
    return-void
.end method
