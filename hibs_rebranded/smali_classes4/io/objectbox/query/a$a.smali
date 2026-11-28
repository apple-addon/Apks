.class public synthetic Lio/objectbox/query/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/query/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1009
    name = null
.end annotation


# static fields
.field public static final synthetic a:[I

.field public static final synthetic b:[I

.field public static final synthetic c:[I

.field public static final synthetic d:[I

.field public static final synthetic e:[I

.field public static final synthetic f:[I

.field public static final synthetic g:[I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    invoke-static {}, Lio/objectbox/query/a$b$a;->values()[Lio/objectbox/query/a$b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    new-array v0, v0, [I

    .line 7
    .line 8
    sput-object v0, Lio/objectbox/query/a$a;->g:[I

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    :try_start_0
    sget-object v2, Lio/objectbox/query/a$b$a;->a:Lio/objectbox/query/a$b$a;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    aput v1, v0, v2
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    :catch_0
    const/4 v0, 0x2

    .line 20
    :try_start_1
    sget-object v2, Lio/objectbox/query/a$a;->g:[I

    .line 21
    .line 22
    sget-object v3, Lio/objectbox/query/a$b$a;->b:Lio/objectbox/query/a$b$a;

    .line 23
    .line 24
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    aput v0, v2, v3
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 29
    .line 30
    :catch_1
    const/4 v2, 0x3

    .line 31
    :try_start_2
    sget-object v3, Lio/objectbox/query/a$a;->g:[I

    .line 32
    .line 33
    sget-object v4, Lio/objectbox/query/a$b$a;->c:Lio/objectbox/query/a$b$a;

    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    aput v2, v3, v4
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 40
    .line 41
    :catch_2
    const/4 v3, 0x4

    .line 42
    :try_start_3
    sget-object v4, Lio/objectbox/query/a$a;->g:[I

    .line 43
    .line 44
    sget-object v5, Lio/objectbox/query/a$b$a;->d:Lio/objectbox/query/a$b$a;

    .line 45
    .line 46
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    aput v3, v4, v5
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    .line 51
    .line 52
    :catch_3
    const/4 v4, 0x5

    .line 53
    :try_start_4
    sget-object v5, Lio/objectbox/query/a$a;->g:[I

    .line 54
    .line 55
    sget-object v6, Lio/objectbox/query/a$b$a;->e:Lio/objectbox/query/a$b$a;

    .line 56
    .line 57
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    aput v4, v5, v6
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    .line 62
    .line 63
    :catch_4
    invoke-static {}, Lio/objectbox/query/a$l$a;->values()[Lio/objectbox/query/a$l$a;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    array-length v5, v5

    .line 68
    new-array v5, v5, [I

    .line 69
    .line 70
    sput-object v5, Lio/objectbox/query/a$a;->f:[I

    .line 71
    .line 72
    :try_start_5
    sget-object v6, Lio/objectbox/query/a$l$a;->a:Lio/objectbox/query/a$l$a;

    .line 73
    .line 74
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    aput v1, v5, v6
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    .line 79
    .line 80
    :catch_5
    :try_start_6
    sget-object v5, Lio/objectbox/query/a$a;->f:[I

    .line 81
    .line 82
    sget-object v6, Lio/objectbox/query/a$l$a;->b:Lio/objectbox/query/a$l$a;

    .line 83
    .line 84
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    aput v0, v5, v6
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    .line 89
    .line 90
    :catch_6
    :try_start_7
    sget-object v5, Lio/objectbox/query/a$a;->f:[I

    .line 91
    .line 92
    sget-object v6, Lio/objectbox/query/a$l$a;->c:Lio/objectbox/query/a$l$a;

    .line 93
    .line 94
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    aput v2, v5, v6
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    .line 99
    .line 100
    :catch_7
    :try_start_8
    sget-object v5, Lio/objectbox/query/a$a;->f:[I

    .line 101
    .line 102
    sget-object v6, Lio/objectbox/query/a$l$a;->d:Lio/objectbox/query/a$l$a;

    .line 103
    .line 104
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    aput v3, v5, v6
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    .line 109
    .line 110
    :catch_8
    :try_start_9
    sget-object v5, Lio/objectbox/query/a$a;->f:[I

    .line 111
    .line 112
    sget-object v6, Lio/objectbox/query/a$l$a;->e:Lio/objectbox/query/a$l$a;

    .line 113
    .line 114
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    aput v4, v5, v6
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    .line 119
    .line 120
    :catch_9
    const/4 v5, 0x6

    .line 121
    :try_start_a
    sget-object v6, Lio/objectbox/query/a$a;->f:[I

    .line 122
    .line 123
    sget-object v7, Lio/objectbox/query/a$l$a;->f:Lio/objectbox/query/a$l$a;

    .line 124
    .line 125
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    aput v5, v6, v7
    :try_end_a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_a .. :try_end_a} :catch_a

    .line 130
    .line 131
    :catch_a
    :try_start_b
    sget-object v6, Lio/objectbox/query/a$a;->f:[I

    .line 132
    .line 133
    sget-object v7, Lio/objectbox/query/a$l$a;->g:Lio/objectbox/query/a$l$a;

    .line 134
    .line 135
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 136
    .line 137
    .line 138
    move-result v7

    .line 139
    const/4 v8, 0x7

    .line 140
    aput v8, v6, v7
    :try_end_b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_b .. :try_end_b} :catch_b

    .line 141
    .line 142
    :catch_b
    :try_start_c
    sget-object v6, Lio/objectbox/query/a$a;->f:[I

    .line 143
    .line 144
    sget-object v7, Lio/objectbox/query/a$l$a;->h:Lio/objectbox/query/a$l$a;

    .line 145
    .line 146
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    const/16 v8, 0x8

    .line 151
    .line 152
    aput v8, v6, v7
    :try_end_c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_c .. :try_end_c} :catch_c

    .line 153
    .line 154
    :catch_c
    :try_start_d
    sget-object v6, Lio/objectbox/query/a$a;->f:[I

    .line 155
    .line 156
    sget-object v7, Lio/objectbox/query/a$l$a;->i:Lio/objectbox/query/a$l$a;

    .line 157
    .line 158
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    const/16 v8, 0x9

    .line 163
    .line 164
    aput v8, v6, v7
    :try_end_d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_d .. :try_end_d} :catch_d

    .line 165
    .line 166
    :catch_d
    :try_start_e
    sget-object v6, Lio/objectbox/query/a$a;->f:[I

    .line 167
    .line 168
    sget-object v7, Lio/objectbox/query/a$l$a;->j:Lio/objectbox/query/a$l$a;

    .line 169
    .line 170
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 171
    .line 172
    .line 173
    move-result v7

    .line 174
    const/16 v8, 0xa

    .line 175
    .line 176
    aput v8, v6, v7
    :try_end_e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_e .. :try_end_e} :catch_e

    .line 177
    .line 178
    :catch_e
    invoke-static {}, Lio/objectbox/query/a$c$a;->values()[Lio/objectbox/query/a$c$a;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    array-length v6, v6

    .line 183
    new-array v6, v6, [I

    .line 184
    .line 185
    sput-object v6, Lio/objectbox/query/a$a;->e:[I

    .line 186
    .line 187
    :try_start_f
    sget-object v7, Lio/objectbox/query/a$c$a;->a:Lio/objectbox/query/a$c$a;

    .line 188
    .line 189
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    aput v1, v6, v7
    :try_end_f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_f .. :try_end_f} :catch_f

    .line 194
    .line 195
    :catch_f
    :try_start_10
    sget-object v6, Lio/objectbox/query/a$a;->e:[I

    .line 196
    .line 197
    sget-object v7, Lio/objectbox/query/a$c$a;->b:Lio/objectbox/query/a$c$a;

    .line 198
    .line 199
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    aput v0, v6, v7
    :try_end_10
    .catch Ljava/lang/NoSuchFieldError; {:try_start_10 .. :try_end_10} :catch_10

    .line 204
    .line 205
    :catch_10
    :try_start_11
    sget-object v6, Lio/objectbox/query/a$a;->e:[I

    .line 206
    .line 207
    sget-object v7, Lio/objectbox/query/a$c$a;->c:Lio/objectbox/query/a$c$a;

    .line 208
    .line 209
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 210
    .line 211
    .line 212
    move-result v7

    .line 213
    aput v2, v6, v7
    :try_end_11
    .catch Ljava/lang/NoSuchFieldError; {:try_start_11 .. :try_end_11} :catch_11

    .line 214
    .line 215
    :catch_11
    :try_start_12
    sget-object v6, Lio/objectbox/query/a$a;->e:[I

    .line 216
    .line 217
    sget-object v7, Lio/objectbox/query/a$c$a;->d:Lio/objectbox/query/a$c$a;

    .line 218
    .line 219
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 220
    .line 221
    .line 222
    move-result v7

    .line 223
    aput v3, v6, v7
    :try_end_12
    .catch Ljava/lang/NoSuchFieldError; {:try_start_12 .. :try_end_12} :catch_12

    .line 224
    .line 225
    :catch_12
    invoke-static {}, Lio/objectbox/query/a$f$a;->values()[Lio/objectbox/query/a$f$a;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    array-length v6, v6

    .line 230
    new-array v6, v6, [I

    .line 231
    .line 232
    sput-object v6, Lio/objectbox/query/a$a;->d:[I

    .line 233
    .line 234
    :try_start_13
    sget-object v7, Lio/objectbox/query/a$f$a;->a:Lio/objectbox/query/a$f$a;

    .line 235
    .line 236
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    aput v1, v6, v7
    :try_end_13
    .catch Ljava/lang/NoSuchFieldError; {:try_start_13 .. :try_end_13} :catch_13

    .line 241
    .line 242
    :catch_13
    :try_start_14
    sget-object v6, Lio/objectbox/query/a$a;->d:[I

    .line 243
    .line 244
    sget-object v7, Lio/objectbox/query/a$f$a;->b:Lio/objectbox/query/a$f$a;

    .line 245
    .line 246
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 247
    .line 248
    .line 249
    move-result v7

    .line 250
    aput v0, v6, v7
    :try_end_14
    .catch Ljava/lang/NoSuchFieldError; {:try_start_14 .. :try_end_14} :catch_14

    .line 251
    .line 252
    :catch_14
    invoke-static {}, Lio/objectbox/query/a$g$a;->values()[Lio/objectbox/query/a$g$a;

    .line 253
    .line 254
    .line 255
    move-result-object v6

    .line 256
    array-length v6, v6

    .line 257
    new-array v6, v6, [I

    .line 258
    .line 259
    sput-object v6, Lio/objectbox/query/a$a;->c:[I

    .line 260
    .line 261
    :try_start_15
    sget-object v7, Lio/objectbox/query/a$g$a;->a:Lio/objectbox/query/a$g$a;

    .line 262
    .line 263
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 264
    .line 265
    .line 266
    move-result v7

    .line 267
    aput v1, v6, v7
    :try_end_15
    .catch Ljava/lang/NoSuchFieldError; {:try_start_15 .. :try_end_15} :catch_15

    .line 268
    .line 269
    :catch_15
    :try_start_16
    sget-object v6, Lio/objectbox/query/a$a;->c:[I

    .line 270
    .line 271
    sget-object v7, Lio/objectbox/query/a$g$a;->b:Lio/objectbox/query/a$g$a;

    .line 272
    .line 273
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 274
    .line 275
    .line 276
    move-result v7

    .line 277
    aput v0, v6, v7
    :try_end_16
    .catch Ljava/lang/NoSuchFieldError; {:try_start_16 .. :try_end_16} :catch_16

    .line 278
    .line 279
    :catch_16
    :try_start_17
    sget-object v6, Lio/objectbox/query/a$a;->c:[I

    .line 280
    .line 281
    sget-object v7, Lio/objectbox/query/a$g$a;->c:Lio/objectbox/query/a$g$a;

    .line 282
    .line 283
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 284
    .line 285
    .line 286
    move-result v7

    .line 287
    aput v2, v6, v7
    :try_end_17
    .catch Ljava/lang/NoSuchFieldError; {:try_start_17 .. :try_end_17} :catch_17

    .line 288
    .line 289
    :catch_17
    :try_start_18
    sget-object v2, Lio/objectbox/query/a$a;->c:[I

    .line 290
    .line 291
    sget-object v6, Lio/objectbox/query/a$g$a;->d:Lio/objectbox/query/a$g$a;

    .line 292
    .line 293
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 294
    .line 295
    .line 296
    move-result v6

    .line 297
    aput v3, v2, v6
    :try_end_18
    .catch Ljava/lang/NoSuchFieldError; {:try_start_18 .. :try_end_18} :catch_18

    .line 298
    .line 299
    :catch_18
    :try_start_19
    sget-object v2, Lio/objectbox/query/a$a;->c:[I

    .line 300
    .line 301
    sget-object v3, Lio/objectbox/query/a$g$a;->e:Lio/objectbox/query/a$g$a;

    .line 302
    .line 303
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 304
    .line 305
    .line 306
    move-result v3

    .line 307
    aput v4, v2, v3
    :try_end_19
    .catch Ljava/lang/NoSuchFieldError; {:try_start_19 .. :try_end_19} :catch_19

    .line 308
    .line 309
    :catch_19
    :try_start_1a
    sget-object v2, Lio/objectbox/query/a$a;->c:[I

    .line 310
    .line 311
    sget-object v3, Lio/objectbox/query/a$g$a;->f:Lio/objectbox/query/a$g$a;

    .line 312
    .line 313
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 314
    .line 315
    .line 316
    move-result v3

    .line 317
    aput v5, v2, v3
    :try_end_1a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1a .. :try_end_1a} :catch_1a

    .line 318
    .line 319
    :catch_1a
    invoke-static {}, Lio/objectbox/query/a$e$a;->values()[Lio/objectbox/query/a$e$a;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    array-length v2, v2

    .line 324
    new-array v2, v2, [I

    .line 325
    .line 326
    sput-object v2, Lio/objectbox/query/a$a;->b:[I

    .line 327
    .line 328
    :try_start_1b
    sget-object v3, Lio/objectbox/query/a$e$a;->a:Lio/objectbox/query/a$e$a;

    .line 329
    .line 330
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 331
    .line 332
    .line 333
    move-result v3

    .line 334
    aput v1, v2, v3
    :try_end_1b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1b .. :try_end_1b} :catch_1b

    .line 335
    .line 336
    :catch_1b
    :try_start_1c
    sget-object v2, Lio/objectbox/query/a$a;->b:[I

    .line 337
    .line 338
    sget-object v3, Lio/objectbox/query/a$e$a;->b:Lio/objectbox/query/a$e$a;

    .line 339
    .line 340
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 341
    .line 342
    .line 343
    move-result v3

    .line 344
    aput v0, v2, v3
    :try_end_1c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1c .. :try_end_1c} :catch_1c

    .line 345
    .line 346
    :catch_1c
    invoke-static {}, Lio/objectbox/query/a$j$a;->values()[Lio/objectbox/query/a$j$a;

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    array-length v2, v2

    .line 351
    new-array v2, v2, [I

    .line 352
    .line 353
    sput-object v2, Lio/objectbox/query/a$a;->a:[I

    .line 354
    .line 355
    :try_start_1d
    sget-object v3, Lio/objectbox/query/a$j$a;->a:Lio/objectbox/query/a$j$a;

    .line 356
    .line 357
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 358
    .line 359
    .line 360
    move-result v3

    .line 361
    aput v1, v2, v3
    :try_end_1d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1d .. :try_end_1d} :catch_1d

    .line 362
    .line 363
    :catch_1d
    :try_start_1e
    sget-object v1, Lio/objectbox/query/a$a;->a:[I

    .line 364
    .line 365
    sget-object v2, Lio/objectbox/query/a$j$a;->b:Lio/objectbox/query/a$j$a;

    .line 366
    .line 367
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    aput v0, v1, v2
    :try_end_1e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1e .. :try_end_1e} :catch_1e

    .line 372
    .line 373
    :catch_1e
    return-void
.end method
