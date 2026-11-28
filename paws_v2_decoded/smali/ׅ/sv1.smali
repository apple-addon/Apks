.class public final Lׅ/sv1;
.super Lׅ/v02;
.source "_"


# static fields
.field public static final P:Z

.field public static р:Ljava/lang/reflect/Method;


# instance fields
.field public A:Landroid/content/res/Resources$Theme;

.field public B:J

.field public final H:Ljava/util/ArrayList;

.field public final K:Lׅ/xf0;

.field public X:Ljava/util/Locale;

.field public x:I

.field public y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

.field public А:Landroid/content/res/Resources;

.field public final К:Lcom/maxmpz/audioplayer/Application;

.field public Н:I

.field public final Р:Lׅ/sx1;

.field public final Х:Ljava/util/Locale;

.field public у:Ljava/lang/String;

.field public х:Ljava/util/Locale;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    sput-boolean v0, Lׅ/sv1;->P:Z

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;Lcom/maxmpz/audioplayer/Application;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lׅ/v02;-><init>(Lcom/maxmpz/audioplayer/Application;)V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/sv1;->у:Ljava/lang/String;

    .line 7
    .line 8
    new-instance v0, Lׅ/xf0;

    .line 9
    .line 10
    invoke-direct {v0}, Lׅ/xf0;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/sv1;->K:Lׅ/xf0;

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lׅ/sv1;->H:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 31
    .line 32
    new-instance v0, Lׅ/sx1;

    .line 33
    .line 34
    invoke-direct {v0, p1}, Lׅ/sx1;-><init>(Lcom/maxmpz/audioplayer/Application;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 38
    .line 39
    iget-object v0, p0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 53
    .line 54
    :goto_0
    iput-object v1, p0, Lׅ/sv1;->Х:Ljava/util/Locale;

    .line 55
    .line 56
    iget-object v1, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 57
    .line 58
    iput-object v1, p0, Lׅ/sv1;->X:Ljava/util/Locale;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Lׅ/sv1;->A:Landroid/content/res/Resources$Theme;

    .line 69
    .line 70
    iput-object p2, p0, Lׅ/sv1;->К:Lcom/maxmpz/audioplayer/Application;

    .line 71
    .line 72
    iget p1, v0, Landroid/content/res/Configuration;->uiMode:I

    .line 73
    .line 74
    and-int/lit8 p1, p1, 0x30

    .line 75
    .line 76
    iput p1, p0, Lׅ/sv1;->Н:I

    .line 77
    .line 78
    return-void
.end method

.method public static X(Landroid/content/res/Resources$Theme;ZLjava/util/function/IntUnaryOperator;)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/q20;->с:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x2

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    if-eq v0, v2, :cond_1

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    const v0, 0x7f0104d8

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const v0, 0x7f0105ee

    .line 31
    .line 32
    .line 33
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const v0, 0x7f0104d7

    .line 48
    .line 49
    .line 50
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const v0, 0x7f01079b

    .line 65
    .line 66
    .line 67
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 78
    .line 79
    .line 80
    :cond_3
    :goto_0
    sget-object v0, Lׅ/q20;->M:Lׅ/mt1;

    .line 81
    .line 82
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 83
    .line 84
    const/4 v3, 0x1

    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    const v0, 0x7f010665

    .line 88
    .line 89
    .line 90
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 101
    .line 102
    .line 103
    :cond_4
    sget-object v0, Lׅ/q20;->i0:Lׅ/pt1;

    .line 104
    .line 105
    iget v0, v0, Lׅ/zf0;->А:I

    .line 106
    .line 107
    if-nez v0, :cond_5

    .line 108
    .line 109
    const v0, 0x7f010799

    .line 110
    .line 111
    .line 112
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_5

    .line 121
    .line 122
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 123
    .line 124
    .line 125
    :cond_5
    sget-object v0, Lׅ/q20;->u:Lׅ/pt1;

    .line 126
    .line 127
    iget v0, v0, Lׅ/zf0;->А:I

    .line 128
    .line 129
    if-eq v0, v3, :cond_7

    .line 130
    .line 131
    if-eq v0, v2, :cond_6

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_6
    const v0, 0x7f010698

    .line 135
    .line 136
    .line 137
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_8

    .line 146
    .line 147
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_7
    const v0, 0x7f010666

    .line 152
    .line 153
    .line 154
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_8

    .line 163
    .line 164
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 165
    .line 166
    .line 167
    :cond_8
    :goto_1
    sget-object v0, Lׅ/q20;->L:Lׅ/pt1;

    .line 168
    .line 169
    iget v0, v0, Lׅ/zf0;->А:I

    .line 170
    .line 171
    if-eqz v0, :cond_c

    .line 172
    .line 173
    if-eq v0, v2, :cond_b

    .line 174
    .line 175
    if-eq v0, v1, :cond_a

    .line 176
    .line 177
    const/4 v1, 0x4

    .line 178
    if-eq v0, v1, :cond_9

    .line 179
    .line 180
    const v0, 0x7f010798

    .line 181
    .line 182
    .line 183
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    if-eqz v0, :cond_d

    .line 192
    .line 193
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 194
    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_9
    const v0, 0x7f010693

    .line 198
    .line 199
    .line 200
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_d

    .line 209
    .line 210
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 211
    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_a
    const v0, 0x7f0105bc

    .line 215
    .line 216
    .line 217
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_d

    .line 226
    .line 227
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 228
    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_b
    const v0, 0x7f0105bb

    .line 232
    .line 233
    .line 234
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-eqz v0, :cond_d

    .line 243
    .line 244
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 245
    .line 246
    .line 247
    goto :goto_2

    .line 248
    :cond_c
    const v0, 0x7f0105ba

    .line 249
    .line 250
    .line 251
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_d

    .line 260
    .line 261
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 262
    .line 263
    .line 264
    :cond_d
    :goto_2
    sget-object v0, Lׅ/q20;->Q:Lׅ/mt1;

    .line 265
    .line 266
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 267
    .line 268
    if-eqz v0, :cond_e

    .line 269
    .line 270
    const v0, 0x7f0105bd

    .line 271
    .line 272
    .line 273
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_e

    .line 282
    .line 283
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 284
    .line 285
    .line 286
    :cond_e
    sget-object p1, Lׅ/q20;->e:Lׅ/pt1;

    .line 287
    .line 288
    iget p1, p1, Lׅ/zf0;->А:I

    .line 289
    .line 290
    if-eq p1, v2, :cond_f

    .line 291
    .line 292
    goto :goto_3

    .line 293
    :cond_f
    const p1, 0x7f010746

    .line 294
    .line 295
    .line 296
    invoke-interface {p2, p1}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 297
    .line 298
    .line 299
    move-result p1

    .line 300
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 301
    .line 302
    .line 303
    move-result p1

    .line 304
    if-eqz p1, :cond_10

    .line 305
    .line 306
    invoke-virtual {p0, p1, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 307
    .line 308
    .line 309
    :cond_10
    :goto_3
    sget-object p1, Lׅ/q20;->f0:Lׅ/pt1;

    .line 310
    .line 311
    iget p1, p1, Lׅ/zf0;->А:I

    .line 312
    .line 313
    if-nez p1, :cond_11

    .line 314
    .line 315
    const p1, 0x7f010546

    .line 316
    .line 317
    .line 318
    invoke-interface {p2, p1}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 319
    .line 320
    .line 321
    move-result p1

    .line 322
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 323
    .line 324
    .line 325
    move-result p1

    .line 326
    if-eqz p1, :cond_11

    .line 327
    .line 328
    invoke-virtual {p0, p1, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 329
    .line 330
    .line 331
    :cond_11
    sget-object p1, Lׅ/q20;->g0:Lׅ/mt1;

    .line 332
    .line 333
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 334
    .line 335
    if-eqz p1, :cond_12

    .line 336
    .line 337
    const p1, 0x7f01079a

    .line 338
    .line 339
    .line 340
    invoke-interface {p2, p1}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 341
    .line 342
    .line 343
    move-result p1

    .line 344
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 345
    .line 346
    .line 347
    move-result p1

    .line 348
    if-eqz p1, :cond_12

    .line 349
    .line 350
    invoke-virtual {p0, p1, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 351
    .line 352
    .line 353
    :cond_12
    sget-object p1, Lׅ/q20;->N:Lׅ/mt1;

    .line 354
    .line 355
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 356
    .line 357
    if-eqz p1, :cond_13

    .line 358
    .line 359
    sget-object p1, Lׅ/q20;->Q0:Lׅ/mt1;

    .line 360
    .line 361
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 362
    .line 363
    if-eqz p1, :cond_13

    .line 364
    .line 365
    const p1, 0x7f010c80

    .line 366
    .line 367
    .line 368
    invoke-interface {p2, p1}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 369
    .line 370
    .line 371
    move-result p1

    .line 372
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 373
    .line 374
    .line 375
    move-result p1

    .line 376
    if-eqz p1, :cond_13

    .line 377
    .line 378
    invoke-virtual {p0, p1, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 379
    .line 380
    .line 381
    :cond_13
    return-void
.end method

.method public static Н(ILjava/util/ArrayList;)Lcom/maxmpz/audioplayer/plugin/SkinInfo;
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :cond_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    check-cast v2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 15
    .line 16
    iget v3, v2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 17
    .line 18
    if-ne v3, p0, :cond_0

    .line 19
    .line 20
    return-object v2

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public static Х(Lcom/maxmpz/audioplayer/Application;IIZ)V
    .locals 9

    .line 1
    const-string v0, "alt_layout"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p2, v1}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Х(ILjava/lang/String;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    sget-object v1, Lׅ/zu1;->B:Lׅ/zu1;

    .line 9
    .line 10
    invoke-virtual {v1, p2}, Lׅ/ps;->А(Ljava/lang/String;)Lׅ/c20;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    new-instance v1, Lׅ/d20;

    .line 15
    .line 16
    invoke-direct {v1, p2}, Lׅ/d20;-><init>(Lׅ/l20;)V

    .line 17
    .line 18
    .line 19
    const/16 v2, 0x318

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    const-string v4, "more_buttons"

    .line 23
    .line 24
    if-ge p1, v2, :cond_1

    .line 25
    .line 26
    const/4 v2, -0x1

    .line 27
    if-ne p1, v2, :cond_0

    .line 28
    .line 29
    if-eqz p3, :cond_0

    .line 30
    .line 31
    sget-boolean p3, Lׅ/p31;->H:Z

    .line 32
    .line 33
    if-nez p3, :cond_0

    .line 34
    .line 35
    sget-boolean p3, Lׅ/p31;->o:Z

    .line 36
    .line 37
    if-nez p3, :cond_0

    .line 38
    .line 39
    sget-boolean p3, Lׅ/p31;->C:Z

    .line 40
    .line 41
    if-nez p3, :cond_0

    .line 42
    .line 43
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 44
    .line 45
    .line 46
    move-result-wide v5

    .line 47
    const-wide v7, 0x3fe570a3d70a3d70L    # 0.6699999999999999

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    cmpl-double p3, v5, v7

    .line 53
    .line 54
    if-lez p3, :cond_1

    .line 55
    .line 56
    :cond_0
    invoke-virtual {v1, v4, v3}, Lׅ/d20;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 57
    .line 58
    .line 59
    :cond_1
    const/16 p3, 0x32f

    .line 60
    .line 61
    const-string v2, "seekbar"

    .line 62
    .line 63
    const/4 v5, 0x0

    .line 64
    if-ge p1, p3, :cond_2

    .line 65
    .line 66
    const-string p3, "static_seekbar"

    .line 67
    .line 68
    invoke-virtual {p2, p3, v5}, Lׅ/l20;->getBoolean(Ljava/lang/String;Z)Z

    .line 69
    .line 70
    .line 71
    move-result p3

    .line 72
    if-eqz p3, :cond_2

    .line 73
    .line 74
    sget p3, Lׅ/d91;->ActivityTheme_Whitepro_StaticSeekbar:I

    .line 75
    .line 76
    invoke-virtual {v1, v2, p3}, Lׅ/d20;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 77
    .line 78
    .line 79
    :cond_2
    const/16 p3, 0x330

    .line 80
    .line 81
    if-ge p1, p3, :cond_3

    .line 82
    .line 83
    invoke-virtual {p2, v2, v5}, Lׅ/l20;->getInt(Ljava/lang/String;I)I

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    sget v6, Lׅ/d91;->ActivityTheme_Whitepro_PlainSeekbar:I

    .line 88
    .line 89
    if-ne p3, v6, :cond_3

    .line 90
    .line 91
    const p3, 0x7f010542

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v2, p3}, Lׅ/d20;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 95
    .line 96
    .line 97
    :cond_3
    const/16 p3, 0x34a

    .line 98
    .line 99
    const v2, 0x7f0e05d1

    .line 100
    .line 101
    .line 102
    const/16 v6, 0x1d

    .line 103
    .line 104
    const-string v7, "font_variant"

    .line 105
    .line 106
    if-ge p1, p3, :cond_4

    .line 107
    .line 108
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 109
    .line 110
    if-lt p3, v6, :cond_4

    .line 111
    .line 112
    invoke-virtual {v1, v7, v2}, Lׅ/d20;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 113
    .line 114
    .line 115
    :cond_4
    const-string p3, ""

    .line 116
    .line 117
    const-string v8, "SkinnableThemeManager"

    .line 118
    .line 119
    if-gtz p1, :cond_6

    .line 120
    .line 121
    invoke-virtual {v1, v4, v3}, Lׅ/d20;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v7, v2}, Lׅ/d20;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 125
    .line 126
    .line 127
    sget-boolean v2, Lׅ/p31;->C:Z

    .line 128
    .line 129
    if-eqz v2, :cond_6

    .line 130
    .line 131
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    iget v3, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 140
    .line 141
    int-to-float v3, v3

    .line 142
    iget v2, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 143
    .line 144
    int-to-float v2, v2

    .line 145
    div-float/2addr v3, v2

    .line 146
    const v2, 0x40133333    # 2.3f

    .line 147
    .line 148
    .line 149
    cmpl-float v2, v3, v2

    .line 150
    .line 151
    if-ltz v2, :cond_5

    .line 152
    .line 153
    const v2, 0x7f010a7d

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1, v0, v2}, Lׅ/d20;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 157
    .line 158
    .line 159
    goto :goto_0

    .line 160
    :catchall_0
    move-exception v2

    .line 161
    invoke-static {v8, p3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 162
    .line 163
    .line 164
    :cond_5
    const v2, 0x7f010649

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1, v0, v2}, Lׅ/d20;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 168
    .line 169
    .line 170
    :cond_6
    :goto_0
    const/16 v0, 0x358

    .line 171
    .line 172
    if-ge p1, v0, :cond_8

    .line 173
    .line 174
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 175
    .line 176
    if-lt v0, v6, :cond_8

    .line 177
    .line 178
    if-ge v0, v6, :cond_7

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_7
    const-string v0, "navbar_offset"

    .line 182
    .line 183
    invoke-virtual {v1, v0, v5}, Lׅ/d20;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 184
    .line 185
    .line 186
    :cond_8
    :goto_1
    const/16 v0, 0x3bc

    .line 187
    .line 188
    if-ge p1, v0, :cond_9

    .line 189
    .line 190
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 191
    .line 192
    const/16 v2, 0x1f

    .line 193
    .line 194
    if-lt v0, v2, :cond_9

    .line 195
    .line 196
    sget-boolean v0, Lׅ/p31;->В:Z

    .line 197
    .line 198
    if-eqz v0, :cond_9

    .line 199
    .line 200
    :try_start_1
    const-string v0, "window"

    .line 201
    .line 202
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    check-cast v0, Landroid/view/WindowManager;

    .line 207
    .line 208
    invoke-interface {v0}, Landroid/view/WindowManager;->getMaximumWindowMetrics()Landroid/view/WindowMetrics;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getWindowInsets()Landroid/view/WindowInsets;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-static {}, Landroid/view/WindowInsets$Type;->navigationBars()I

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    invoke-virtual {v0, v2}, Landroid/view/WindowInsets;->getInsets(I)Landroid/graphics/Insets;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    .line 233
    .line 234
    iget v0, v0, Landroid/graphics/Insets;->bottom:I

    .line 235
    .line 236
    int-to-float v0, v0

    .line 237
    div-float/2addr v0, p0

    .line 238
    const/high16 p0, 0x42200000    # 40.0f

    .line 239
    .line 240
    cmpg-float p0, v0, p0

    .line 241
    .line 242
    if-gez p0, :cond_9

    .line 243
    .line 244
    const-string p0, "android_navbar_bg"

    .line 245
    .line 246
    const v0, 0x7f0e0039

    .line 247
    .line 248
    .line 249
    invoke-virtual {v1, p0, v0}, Lׅ/d20;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 250
    .line 251
    .line 252
    goto :goto_2

    .line 253
    :catchall_1
    move-exception p0

    .line 254
    invoke-static {v8, p3, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 255
    .line 256
    .line 257
    :cond_9
    :goto_2
    const/16 p0, 0x3c3

    .line 258
    .line 259
    if-ge p1, p0, :cond_a

    .line 260
    .line 261
    invoke-virtual {p2, v7, v5}, Lׅ/l20;->getInt(Ljava/lang/String;I)I

    .line 262
    .line 263
    .line 264
    move-result p0

    .line 265
    if-nez p0, :cond_a

    .line 266
    .line 267
    const p0, 0x7f0e0042

    .line 268
    .line 269
    .line 270
    invoke-virtual {v1, v7, p0}, Lׅ/d20;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 271
    .line 272
    .line 273
    :cond_a
    invoke-virtual {v1}, Lׅ/d20;->apply()V

    .line 274
    .line 275
    .line 276
    return-void
.end method

.method public static о(Ljava/util/List;Lׅ/d20;)V
    .locals 2

    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_2

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 22
    .line 23
    instance-of v1, v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    check-cast v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 28
    .line 29
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-static {v0, p1}, Lׅ/sv1;->о(Ljava/util/List;Lׅ/d20;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lׅ/d20;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    return-void
.end method

.method public static р(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lׅ/zu1;->B:Lׅ/zu1;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lׅ/zu1;->x(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Lׅ/c20;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p0, Lׅ/c20;->у:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    :try_start_1
    invoke-virtual {p0}, Lׅ/l20;->А()Z

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 14
    .line 15
    iget v1, v1, Lׅ/y10;->B:I

    .line 16
    .line 17
    iput v1, p0, Lׅ/c20;->y:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    .line 19
    :try_start_2
    monitor-exit v0

    .line 20
    sget-object v0, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 21
    .line 22
    new-instance v1, Lׅ/b20;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-direct {v1, p0, v2}, Lׅ/b20;-><init>(Lׅ/c20;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    monitor-exit v0

    .line 34
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 35
    :catchall_1
    move-exception p0

    .line 36
    const-string v0, "SkinnableThemeManager"

    .line 37
    .line 38
    const-string v1, "purgeSkinPrefs"

    .line 39
    .line 40
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 41
    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Throwable;Landroid/app/Activity;)V
    .locals 16

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    sget-object v0, Lׅ/q20;->H:Lׅ/fi0;

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/4 v4, 0x0

    .line 14
    const v5, 0x7f08099f

    .line 15
    .line 16
    .line 17
    const/4 v6, 0x1

    .line 18
    const-string v7, ""

    .line 19
    .line 20
    move-object/from16 v8, p0

    .line 21
    .line 22
    iget-object v9, v8, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 23
    .line 24
    const-string v14, "SkinnableThemeManager"

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    :try_start_0
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 29
    .line 30
    new-array v3, v6, [Ljava/lang/Object;

    .line 31
    .line 32
    aput-object v0, v3, v4

    .line 33
    .line 34
    invoke-virtual {v9, v5, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v14, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 39
    .line 40
    .line 41
    invoke-static {v9, v0, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    sget-object v0, Lׅ/q20;->H:Lׅ/fi0;

    .line 50
    .line 51
    iget-object v3, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v14, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 54
    .line 55
    .line 56
    :try_start_1
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v9, v0, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_1
    nop

    .line 67
    :goto_0
    const-string v0, "handleLayoutFailure=>resetSkinOnFail"

    .line 68
    .line 69
    invoke-static {v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    const v0, 0x7f0d015d

    .line 73
    .line 74
    .line 75
    invoke-static {v9, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const/4 v12, 0x0

    .line 80
    const/4 v13, 0x0

    .line 81
    const v10, 0x7f0d0059

    .line 82
    .line 83
    .line 84
    const/4 v11, 0x0

    .line 85
    move-object v9, v8

    .line 86
    move-object v8, v0

    .line 87
    invoke-interface/range {v8 .. v13}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    sget-object v0, Lׅ/q20;->H:Lׅ/fi0;

    .line 91
    .line 92
    invoke-virtual {v0, v7}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sget v0, Lׅ/d91;->ActivityTheme_Black:I

    .line 96
    .line 97
    sget-object v1, Lׅ/q20;->Р:Lׅ/ci0;

    .line 98
    .line 99
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 100
    .line 101
    .line 102
    sget-object v0, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 103
    .line 104
    invoke-virtual {v0, v4, v4}, Lׅ/m30;->С(ZZ)Z

    .line 105
    .line 106
    .line 107
    sget v10, Lׅ/d91;->ActivityTheme_Black:I

    .line 108
    .line 109
    sget-object v0, Lׅ/q20;->P:Lׅ/st1;

    .line 110
    .line 111
    iget-object v11, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 112
    .line 113
    move-object v1, v14

    .line 114
    const/4 v14, 0x0

    .line 115
    const/4 v15, 0x1

    .line 116
    const/4 v9, 0x0

    .line 117
    const/4 v13, 0x1

    .line 118
    move-object/from16 v8, p0

    .line 119
    .line 120
    move-object v3, v1

    .line 121
    invoke-virtual/range {v8 .. v15}, Lׅ/sv1;->H(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 122
    .line 123
    .line 124
    if-eqz v2, :cond_2

    .line 125
    .line 126
    :try_start_2
    invoke-virtual {v2}, Landroid/app/Activity;->recreate()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 127
    .line 128
    .line 129
    goto :goto_4

    .line 130
    :catchall_2
    move-exception v0

    .line 131
    invoke-static {v3, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 132
    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_0
    move-object v3, v14

    .line 136
    new-instance v0, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    const-string v8, "handleLayoutFailure=>new SkinFailedException act="

    .line 139
    .line 140
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-static {v3, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 151
    .line 152
    .line 153
    if-eqz v2, :cond_2

    .line 154
    .line 155
    :try_start_3
    invoke-virtual {v2}, Landroid/app/Activity;->finish()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :catchall_3
    move-exception v0

    .line 160
    invoke-static {v3, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 161
    .line 162
    .line 163
    :goto_1
    if-eqz v1, :cond_1

    .line 164
    .line 165
    :try_start_4
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    goto :goto_2

    .line 170
    :catchall_4
    move-exception v0

    .line 171
    goto :goto_3

    .line 172
    :cond_1
    const-string v0, "?"

    .line 173
    .line 174
    :goto_2
    new-array v1, v6, [Ljava/lang/Object;

    .line 175
    .line 176
    aput-object v0, v1, v4

    .line 177
    .line 178
    invoke-virtual {v9, v5, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-static {v2, v0, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 187
    .line 188
    .line 189
    goto :goto_4

    .line 190
    :goto_3
    invoke-static {v3, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 191
    .line 192
    .line 193
    :cond_2
    :goto_4
    return-void
.end method

.method public final B(IF)F
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sv1;->K:Lׅ/xf0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    check-cast p1, Ljava/lang/Float;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    return p2
.end method

.method public final C(ILjava/lang/String;)V
    .locals 8

    .line 1
    iget-object v1, p0, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 2
    .line 3
    const v2, 0x7f0d015d

    .line 4
    .line 5
    .line 6
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const v2, 0x7f0d0059

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    move-object v0, v1

    .line 17
    move-object v1, p0

    .line 18
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lׅ/q20;->P:Lׅ/st1;

    .line 22
    .line 23
    iget-object v3, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    const/4 v7, 0x1

    .line 27
    const/4 v4, 0x1

    .line 28
    const/4 v5, 0x0

    .line 29
    move-object v0, p0

    .line 30
    move v2, p1

    .line 31
    move-object v1, p2

    .line 32
    invoke-virtual/range {v0 .. v7}, Lׅ/sv1;->H(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final H(Ljava/lang/String;ILjava/lang/String;ZZZZ)V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move-object/from16 v10, p3

    .line 6
    .line 7
    sget-boolean v2, Lׅ/sv1;->P:Z

    .line 8
    .line 9
    const-string v3, "SkinnableThemeManager"

    .line 10
    .line 11
    const-string v5, "FAIL requestedThemePath="

    .line 12
    .line 13
    const-string v6, "Invalid skin file="

    .line 14
    .line 15
    const-string v7, "initThemeAndLang FAIL no otherSkinInfo style=0x"

    .line 16
    .line 17
    const-string v8, "initThemeAndLang BAD light/darkMode specified for skin="

    .line 18
    .line 19
    const-string v0, "initThemeAndLang unverified grace expired -> deselect pak="

    .line 20
    .line 21
    const-string v9, "initThemeAndLang failed to find skin resId=0x"

    .line 22
    .line 23
    new-instance v11, Lׅ/hv1;

    .line 24
    .line 25
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-object v12, v1, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 29
    .line 30
    invoke-virtual {v12}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v13

    .line 34
    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v13

    .line 38
    invoke-virtual {v13}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 39
    .line 40
    .line 41
    move-result-object v14

    .line 42
    new-instance v15, Lׅ/l42;

    .line 43
    .line 44
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    move/from16 v16, v2

    .line 48
    .line 49
    iget-object v2, v1, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 50
    .line 51
    move-object/from16 v17, v5

    .line 52
    .line 53
    iget-object v5, v2, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v5, Lׅ/l42;

    .line 56
    .line 57
    move-object/from16 v18, v6

    .line 58
    .line 59
    iget v6, v5, Lׅ/l42;->X:I

    .line 60
    .line 61
    if-eqz v6, :cond_0

    .line 62
    .line 63
    iput v6, v15, Lׅ/l42;->X:I

    .line 64
    .line 65
    iget v6, v5, Lׅ/l42;->x:I

    .line 66
    .line 67
    iput v6, v15, Lׅ/l42;->x:I

    .line 68
    .line 69
    iget v6, v5, Lׅ/l42;->y:I

    .line 70
    .line 71
    iput v6, v15, Lׅ/l42;->y:I

    .line 72
    .line 73
    iget v6, v5, Lׅ/l42;->у:I

    .line 74
    .line 75
    iput v6, v15, Lׅ/l42;->у:I

    .line 76
    .line 77
    iget v5, v5, Lׅ/l42;->К:I

    .line 78
    .line 79
    iput v5, v15, Lׅ/l42;->К:I

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_0
    invoke-virtual {v15, v14}, Lׅ/l42;->A(Landroid/content/res/Configuration;)V

    .line 83
    .line 84
    .line 85
    :goto_0
    invoke-virtual {v2, v15}, Lׅ/sx1;->B(Lׅ/l42;)V

    .line 86
    .line 87
    .line 88
    :try_start_0
    invoke-static {v4}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 89
    .line 90
    .line 91
    move-result v19

    .line 92
    new-instance v5, Lׅ/ka1;

    .line 93
    .line 94
    const/4 v14, 0x6

    .line 95
    invoke-direct {v5, v12, v14}, Lׅ/ka1;-><init>(Landroid/content/Context;I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v12}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 99
    .line 100
    .line 101
    move-result-object v14

    .line 102
    new-instance v6, Ljava/util/ArrayList;

    .line 103
    .line 104
    move-object/from16 v27, v13

    .line 105
    .line 106
    const/16 v13, 0xa

    .line 107
    .line 108
    invoke-direct {v6, v13}, Ljava/util/ArrayList;-><init>(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_b
    .catchall {:try_start_0 .. :try_end_0} :catchall_c

    .line 109
    .line 110
    .line 111
    const v24, 0x7f160022

    .line 112
    .line 113
    .line 114
    if-eqz v19, :cond_1

    .line 115
    .line 116
    const/16 v13, 0x80

    .line 117
    .line 118
    :try_start_1
    invoke-virtual {v14, v4, v13}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 119
    .line 120
    .line 121
    move-result-object v13

    .line 122
    move-object/from16 v28, v7

    .line 123
    .line 124
    const/4 v7, 0x4

    .line 125
    invoke-virtual {v5, v14, v13, v6, v7}, Lׅ/ka1;->A(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;I)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 126
    .line 127
    .line 128
    move-object/from16 v20, v5

    .line 129
    .line 130
    move-object v5, v6

    .line 131
    move-object/from16 v21, v14

    .line 132
    .line 133
    :goto_1
    move/from16 v6, p2

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :catchall_0
    move-exception v0

    .line 137
    move/from16 v5, p2

    .line 138
    .line 139
    const/4 v14, 0x0

    .line 140
    :goto_2
    const/16 v26, 0x1

    .line 141
    .line 142
    goto/16 :goto_23

    .line 143
    .line 144
    :catch_0
    move-exception v0

    .line 145
    move/from16 v6, p2

    .line 146
    .line 147
    const/4 v7, 0x0

    .line 148
    :goto_3
    const/16 v26, 0x1

    .line 149
    .line 150
    goto/16 :goto_1e

    .line 151
    .line 152
    :cond_1
    move-object/from16 v28, v7

    .line 153
    .line 154
    :try_start_2
    invoke-virtual {v12}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 155
    .line 156
    .line 157
    move-result-object v22

    .line 158
    const/16 v25, 0x4

    .line 159
    .line 160
    move-object/from16 v20, v5

    .line 161
    .line 162
    move-object/from16 v23, v6

    .line 163
    .line 164
    move-object/from16 v21, v14

    .line 165
    .line 166
    invoke-virtual/range {v20 .. v25}, Lׅ/ka1;->А(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;II)V

    .line 167
    .line 168
    .line 169
    move-object/from16 v5, v23

    .line 170
    .line 171
    move-object/from16 v13, v22

    .line 172
    .line 173
    goto :goto_1

    .line 174
    :goto_4
    invoke-static {v6, v5}, Lׅ/sv1;->Н(ILjava/util/ArrayList;)Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 175
    .line 176
    .line 177
    move-result-object v7
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_b
    .catchall {:try_start_2 .. :try_end_2} :catchall_c

    .line 178
    if-nez v7, :cond_7

    .line 179
    .line 180
    :try_start_3
    new-instance v13, Ljava/lang/StringBuilder;

    .line 181
    .line 182
    invoke-direct {v13, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    const-string v9, " pak="

    .line 193
    .line 194
    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    const-string v9, " in skin xml"

    .line 201
    .line 202
    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v9

    .line 209
    invoke-static {v3, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 210
    .line 211
    .line 212
    if-eqz p6, :cond_3

    .line 213
    .line 214
    :try_start_4
    sget v4, Lׅ/d91;->ActivityTheme_Black:I
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 215
    .line 216
    :try_start_5
    invoke-virtual {v12}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 217
    .line 218
    .line 219
    move-result-object v22

    .line 220
    const/16 v25, 0x4

    .line 221
    .line 222
    move-object/from16 v23, v5

    .line 223
    .line 224
    invoke-virtual/range {v20 .. v25}, Lׅ/ka1;->А(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;II)V

    .line 225
    .line 226
    .line 227
    invoke-static {v4, v5}, Lׅ/sv1;->Н(ILjava/util/ArrayList;)Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    if-eqz v7, :cond_2

    .line 232
    .line 233
    move v6, v4

    .line 234
    move-object/from16 v13, v22

    .line 235
    .line 236
    const/4 v4, 0x0

    .line 237
    goto/16 :goto_c

    .line 238
    .line 239
    :cond_2
    new-instance v0, Lcom/maxmpz/audioplayer/common/SkinnableThemeManager$NoBuiltinSkinFound;

    .line 240
    .line 241
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/common/SkinnableThemeManager$NoBuiltinSkinFound;-><init>()V

    .line 242
    .line 243
    .line 244
    throw v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 245
    :catchall_1
    move-exception v0

    .line 246
    move v5, v4

    .line 247
    :goto_5
    move-object v14, v7

    .line 248
    const/4 v4, 0x0

    .line 249
    goto :goto_2

    .line 250
    :catch_1
    move-exception v0

    .line 251
    move v6, v4

    .line 252
    :goto_6
    const/4 v4, 0x0

    .line 253
    goto :goto_3

    .line 254
    :catchall_2
    move-exception v0

    .line 255
    move v5, v6

    .line 256
    goto :goto_5

    .line 257
    :catch_2
    move-exception v0

    .line 258
    goto :goto_6

    .line 259
    :cond_3
    if-eqz v7, :cond_1d

    .line 260
    .line 261
    if-eqz v16, :cond_4

    .line 262
    .line 263
    invoke-virtual {v15}, Lׅ/l42;->B()Z

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    if-eqz v0, :cond_4

    .line 268
    .line 269
    const/4 v0, 0x1

    .line 270
    goto :goto_7

    .line 271
    :cond_4
    const/4 v0, 0x0

    .line 272
    :goto_7
    invoke-virtual {v2, v15, v0}, Lׅ/sx1;->х(Lׅ/l42;Z)Landroid/content/res/Resources;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {v1, v0}, Lׅ/sv1;->О(Landroid/content/res/Resources;)Z

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    iget-object v3, v11, Lׅ/hv1;->B:Ljava/lang/String;

    .line 281
    .line 282
    move-object v2, v7

    .line 283
    iget-wide v6, v11, Lׅ/hv1;->В:J

    .line 284
    .line 285
    iget-object v5, v11, Lׅ/hv1;->А:Ljava/lang/Object;

    .line 286
    .line 287
    move-object v8, v5

    .line 288
    check-cast v8, Landroid/content/res/Resources;

    .line 289
    .line 290
    if-nez p4, :cond_6

    .line 291
    .line 292
    if-eqz v0, :cond_5

    .line 293
    .line 294
    goto :goto_9

    .line 295
    :cond_5
    const/4 v9, 0x0

    .line 296
    :goto_8
    move/from16 v5, p2

    .line 297
    .line 298
    goto :goto_a

    .line 299
    :cond_6
    :goto_9
    const/4 v9, 0x1

    .line 300
    goto :goto_8

    .line 301
    :goto_a
    invoke-virtual/range {v1 .. v9}, Lׅ/sv1;->y(Lcom/maxmpz/audioplayer/plugin/SkinInfo;Ljava/lang/String;Ljava/lang/String;IJLandroid/content/res/Resources;Z)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v1, v10}, Lׅ/sv1;->o(Ljava/lang/String;)Z

    .line 305
    .line 306
    .line 307
    if-eqz p7, :cond_1d

    .line 308
    .line 309
    invoke-virtual {v1}, Lׅ/sv1;->х()V

    .line 310
    .line 311
    .line 312
    return-void

    .line 313
    :catchall_3
    move-exception v0

    .line 314
    move-object/from16 v4, p1

    .line 315
    .line 316
    move/from16 v5, p2

    .line 317
    .line 318
    :goto_b
    move-object v14, v7

    .line 319
    goto/16 :goto_2

    .line 320
    .line 321
    :catch_3
    move-exception v0

    .line 322
    move-object/from16 v4, p1

    .line 323
    .line 324
    move/from16 v6, p2

    .line 325
    .line 326
    goto/16 :goto_3

    .line 327
    .line 328
    :cond_7
    move-object/from16 v4, p1

    .line 329
    .line 330
    move/from16 v6, p2

    .line 331
    .line 332
    :goto_c
    if-eqz v19, :cond_c

    .line 333
    .line 334
    :try_start_6
    invoke-virtual {v7}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->X()Z

    .line 335
    .line 336
    .line 337
    move-result v9
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_8
    .catchall {:try_start_6 .. :try_end_6} :catchall_8

    .line 338
    if-eqz v9, :cond_c

    .line 339
    .line 340
    :try_start_7
    invoke-virtual {v7}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->X()Z

    .line 341
    .line 342
    .line 343
    move-result v9

    .line 344
    if-eqz v9, :cond_8

    .line 345
    .line 346
    iget-boolean v9, v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->О:Z
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_5
    .catchall {:try_start_7 .. :try_end_7} :catchall_8

    .line 347
    .line 348
    if-nez v9, :cond_8

    .line 349
    .line 350
    :try_start_8
    invoke-static {v7}, Lׅ/sv1;->р(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 351
    .line 352
    .line 353
    goto :goto_d

    .line 354
    :catchall_4
    move-exception v0

    .line 355
    move v5, v6

    .line 356
    goto :goto_b

    .line 357
    :catch_4
    move-exception v0

    .line 358
    goto/16 :goto_3

    .line 359
    .line 360
    :catch_5
    move-exception v0

    .line 361
    move/from16 p1, v6

    .line 362
    .line 363
    goto/16 :goto_12

    .line 364
    .line 365
    :cond_8
    :goto_d
    :try_start_9
    iget-object v9, v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->p:Ljava/lang/String;

    .line 366
    .line 367
    if-eqz v9, :cond_9

    .line 368
    .line 369
    :goto_e
    move-object/from16 v23, v5

    .line 370
    .line 371
    move/from16 p1, v6

    .line 372
    .line 373
    goto :goto_f

    .line 374
    :cond_9
    const-string v9, "unresolved-signer"
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_8
    .catchall {:try_start_9 .. :try_end_9} :catchall_8

    .line 375
    .line 376
    goto :goto_e

    .line 377
    :goto_f
    :try_start_a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 378
    .line 379
    .line 380
    move-result-wide v5

    .line 381
    invoke-static {v5, v6, v4, v9}, Lׅ/g90;->Х(JLjava/lang/String;Ljava/lang/String;)J

    .line 382
    .line 383
    .line 384
    move-result-wide v29

    .line 385
    sub-long v5, v5, v29

    .line 386
    .line 387
    const-wide/32 v29, 0xa4cb800

    .line 388
    .line 389
    .line 390
    cmp-long v9, v5, v29

    .line 391
    .line 392
    if-ltz v9, :cond_b

    .line 393
    .line 394
    new-instance v9, Ljava/lang/StringBuilder;

    .line 395
    .line 396
    invoke-direct {v9, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    const-string v0, " ageHrs="

    .line 403
    .line 404
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    const-wide/32 v13, 0x36ee80

    .line 408
    .line 409
    .line 410
    div-long/2addr v5, v13

    .line 411
    invoke-virtual {v9, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    const-string v0, " signerKey="

    .line 415
    .line 416
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    iget-object v0, v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->p:Ljava/lang/String;

    .line 420
    .line 421
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 422
    .line 423
    .line 424
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_7
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 429
    .line 430
    .line 431
    const v0, 0x7f0809c8

    .line 432
    .line 433
    .line 434
    const/4 v5, 0x1

    .line 435
    :try_start_b
    invoke-static {v12, v0, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 440
    .line 441
    .line 442
    goto :goto_10

    .line 443
    :catchall_5
    move-exception v0

    .line 444
    :try_start_c
    const-string v5, ""

    .line 445
    .line 446
    invoke-static {v3, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_7
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 447
    .line 448
    .line 449
    :goto_10
    :try_start_d
    sget v4, Lׅ/d91;->ActivityTheme_Black:I
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_6
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 450
    .line 451
    :try_start_e
    invoke-virtual/range {v23 .. v23}, Ljava/util/ArrayList;->clear()V

    .line 452
    .line 453
    .line 454
    invoke-virtual {v12}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 455
    .line 456
    .line 457
    move-result-object v22

    .line 458
    const/16 v25, 0x4

    .line 459
    .line 460
    invoke-virtual/range {v20 .. v25}, Lׅ/ka1;->А(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;II)V

    .line 461
    .line 462
    .line 463
    move-object/from16 v5, v23

    .line 464
    .line 465
    invoke-static {v4, v5}, Lׅ/sv1;->Н(ILjava/util/ArrayList;)Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 466
    .line 467
    .line 468
    move-result-object v7

    .line 469
    if-eqz v7, :cond_a

    .line 470
    .line 471
    move v6, v4

    .line 472
    move-object/from16 v13, v22

    .line 473
    .line 474
    const/4 v4, 0x0

    .line 475
    const/16 v19, 0x0

    .line 476
    .line 477
    goto :goto_14

    .line 478
    :cond_a
    new-instance v0, Lcom/maxmpz/audioplayer/common/SkinnableThemeManager$NoBuiltinSkinFound;

    .line 479
    .line 480
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/common/SkinnableThemeManager$NoBuiltinSkinFound;-><init>()V

    .line 481
    .line 482
    .line 483
    throw v0
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_1
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 484
    :catchall_6
    move-exception v0

    .line 485
    move/from16 v5, p1

    .line 486
    .line 487
    goto/16 :goto_5

    .line 488
    .line 489
    :catch_6
    move-exception v0

    .line 490
    move/from16 v6, p1

    .line 491
    .line 492
    goto/16 :goto_6

    .line 493
    .line 494
    :catchall_7
    move-exception v0

    .line 495
    :goto_11
    move/from16 v5, p1

    .line 496
    .line 497
    goto/16 :goto_b

    .line 498
    .line 499
    :catch_7
    move-exception v0

    .line 500
    :goto_12
    move/from16 v6, p1

    .line 501
    .line 502
    goto/16 :goto_3

    .line 503
    .line 504
    :cond_b
    move-object/from16 v5, v23

    .line 505
    .line 506
    goto :goto_13

    .line 507
    :catchall_8
    move-exception v0

    .line 508
    move/from16 p1, v6

    .line 509
    .line 510
    goto :goto_11

    .line 511
    :catch_8
    move-exception v0

    .line 512
    move/from16 p1, v6

    .line 513
    .line 514
    goto/16 :goto_3

    .line 515
    .line 516
    :cond_c
    move/from16 p1, v6

    .line 517
    .line 518
    :goto_13
    move/from16 v6, p1

    .line 519
    .line 520
    :goto_14
    :try_start_f
    iget v0, v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->e:I
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_a
    .catchall {:try_start_f .. :try_end_f} :catchall_b

    .line 521
    .line 522
    if-eqz v0, :cond_e

    .line 523
    .line 524
    :try_start_10
    invoke-static {v0, v5}, Lׅ/sv1;->Н(ILjava/util/ArrayList;)Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 525
    .line 526
    .line 527
    move-result-object v0

    .line 528
    iput-object v0, v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->f:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 529
    .line 530
    if-eqz v0, :cond_d

    .line 531
    .line 532
    iget-boolean v5, v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->g:Z
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_4
    .catchall {:try_start_10 .. :try_end_10} :catchall_a

    .line 533
    .line 534
    const/16 v26, 0x1

    .line 535
    .line 536
    xor-int/lit8 v5, v5, 0x1

    .line 537
    .line 538
    :try_start_11
    iput-boolean v5, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->g:Z

    .line 539
    .line 540
    iput-object v7, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->f:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 541
    .line 542
    iget v5, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->e:I

    .line 543
    .line 544
    iget v9, v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 545
    .line 546
    if-eq v5, v9, :cond_f

    .line 547
    .line 548
    new-instance v5, Ljava/lang/StringBuilder;

    .line 549
    .line 550
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 554
    .line 555
    .line 556
    const-string v0, " not matching skinInfo="

    .line 557
    .line 558
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 559
    .line 560
    .line 561
    iget-object v0, v7, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 562
    .line 563
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 564
    .line 565
    .line 566
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object v0

    .line 570
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 571
    .line 572
    .line 573
    goto :goto_17

    .line 574
    :catchall_9
    move-exception v0

    .line 575
    :goto_15
    move v5, v6

    .line 576
    :goto_16
    move-object v14, v7

    .line 577
    goto/16 :goto_23

    .line 578
    .line 579
    :catch_9
    move-exception v0

    .line 580
    goto/16 :goto_1e

    .line 581
    .line 582
    :catchall_a
    move-exception v0

    .line 583
    const/16 v26, 0x1

    .line 584
    .line 585
    goto :goto_15

    .line 586
    :cond_d
    const/16 v26, 0x1

    .line 587
    .line 588
    new-instance v0, Ljava/lang/StringBuilder;

    .line 589
    .line 590
    move-object/from16 v5, v28

    .line 591
    .line 592
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 593
    .line 594
    .line 595
    iget v5, v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->e:I

    .line 596
    .line 597
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v5

    .line 601
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 602
    .line 603
    .line 604
    const-string v5, " for skinInfo="

    .line 605
    .line 606
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 607
    .line 608
    .line 609
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 610
    .line 611
    .line 612
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 617
    .line 618
    .line 619
    goto :goto_17

    .line 620
    :cond_e
    const/16 v26, 0x1

    .line 621
    .line 622
    :cond_f
    :goto_17
    if-eqz p5, :cond_12

    .line 623
    .line 624
    sget-object v0, Lׅ/q20;->W:Lׅ/mt1;

    .line 625
    .line 626
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 627
    .line 628
    if-eqz v0, :cond_12

    .line 629
    .line 630
    invoke-virtual/range {v27 .. v27}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 631
    .line 632
    .line 633
    move-result-object v0

    .line 634
    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    .line 635
    .line 636
    and-int/lit8 v0, v0, 0x30

    .line 637
    .line 638
    const/16 v5, 0x10

    .line 639
    .line 640
    if-ne v0, v5, :cond_10

    .line 641
    .line 642
    iget-boolean v5, v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->g:Z

    .line 643
    .line 644
    if-eqz v5, :cond_11

    .line 645
    .line 646
    :cond_10
    const/16 v5, 0x20

    .line 647
    .line 648
    if-ne v0, v5, :cond_12

    .line 649
    .line 650
    iget-boolean v0, v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->g:Z

    .line 651
    .line 652
    if-eqz v0, :cond_12

    .line 653
    .line 654
    :cond_11
    iget-object v0, v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->f:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 655
    .line 656
    if-eqz v0, :cond_12

    .line 657
    .line 658
    move-object v7, v0

    .line 659
    :cond_12
    if-eqz v16, :cond_13

    .line 660
    .line 661
    move-object/from16 v5, v27

    .line 662
    .line 663
    invoke-virtual {v1, v5}, Lׅ/sv1;->у(Landroid/content/res/Resources;)V

    .line 664
    .line 665
    .line 666
    goto :goto_18

    .line 667
    :cond_13
    move-object/from16 v5, v27

    .line 668
    .line 669
    :goto_18
    if-eqz v19, :cond_16

    .line 670
    .line 671
    new-instance v0, Ljava/io/File;

    .line 672
    .line 673
    iget-object v8, v13, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    .line 674
    .line 675
    invoke-direct {v0, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 676
    .line 677
    .line 678
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 679
    .line 680
    .line 681
    move-result v8

    .line 682
    if-eqz v8, :cond_15

    .line 683
    .line 684
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 685
    .line 686
    .line 687
    move-result v8

    .line 688
    if-eqz v8, :cond_15

    .line 689
    .line 690
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 691
    .line 692
    .line 693
    move-result v8

    .line 694
    if-eqz v8, :cond_15

    .line 695
    .line 696
    if-eqz v16, :cond_14

    .line 697
    .line 698
    invoke-virtual {v1, v0, v5, v11}, Lׅ/sv1;->P(Ljava/io/File;Landroid/content/res/Resources;Lׅ/hv1;)V

    .line 699
    .line 700
    .line 701
    goto :goto_19

    .line 702
    :cond_14
    invoke-virtual {v1, v0, v5, v15, v11}, Lׅ/sv1;->Р(Ljava/io/File;Landroid/content/res/Resources;Lׅ/l42;Lׅ/hv1;)V

    .line 703
    .line 704
    .line 705
    goto :goto_19

    .line 706
    :cond_15
    new-instance v5, Ljava/lang/StringBuilder;

    .line 707
    .line 708
    move-object/from16 v8, v18

    .line 709
    .line 710
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 711
    .line 712
    .line 713
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 714
    .line 715
    .line 716
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 717
    .line 718
    .line 719
    move-result-object v0

    .line 720
    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_9
    .catchall {:try_start_11 .. :try_end_11} :catchall_9

    .line 721
    .line 722
    .line 723
    :cond_16
    :goto_19
    if-eqz v16, :cond_17

    .line 724
    .line 725
    invoke-virtual {v15}, Lׅ/l42;->B()Z

    .line 726
    .line 727
    .line 728
    move-result v0

    .line 729
    if-eqz v0, :cond_17

    .line 730
    .line 731
    const/4 v5, 0x1

    .line 732
    goto :goto_1a

    .line 733
    :cond_17
    const/4 v5, 0x0

    .line 734
    :goto_1a
    invoke-virtual {v2, v15, v5}, Lׅ/sx1;->х(Lׅ/l42;Z)Landroid/content/res/Resources;

    .line 735
    .line 736
    .line 737
    move-result-object v0

    .line 738
    invoke-virtual {v1, v0}, Lׅ/sv1;->О(Landroid/content/res/Resources;)Z

    .line 739
    .line 740
    .line 741
    move-result v0

    .line 742
    iget-object v3, v11, Lׅ/hv1;->B:Ljava/lang/String;

    .line 743
    .line 744
    move v5, v6

    .line 745
    move-object v2, v7

    .line 746
    iget-wide v6, v11, Lׅ/hv1;->В:J

    .line 747
    .line 748
    iget-object v8, v11, Lׅ/hv1;->А:Ljava/lang/Object;

    .line 749
    .line 750
    check-cast v8, Landroid/content/res/Resources;

    .line 751
    .line 752
    if-nez p4, :cond_19

    .line 753
    .line 754
    if-eqz v0, :cond_18

    .line 755
    .line 756
    goto :goto_1b

    .line 757
    :cond_18
    const/4 v9, 0x0

    .line 758
    goto :goto_1c

    .line 759
    :cond_19
    :goto_1b
    const/4 v9, 0x1

    .line 760
    :goto_1c
    invoke-virtual/range {v1 .. v9}, Lׅ/sv1;->y(Lcom/maxmpz/audioplayer/plugin/SkinInfo;Ljava/lang/String;Ljava/lang/String;IJLandroid/content/res/Resources;Z)V

    .line 761
    .line 762
    .line 763
    invoke-virtual {v1, v10}, Lׅ/sv1;->o(Ljava/lang/String;)Z

    .line 764
    .line 765
    .line 766
    if-eqz p7, :cond_1d

    .line 767
    .line 768
    :goto_1d
    invoke-virtual {v1}, Lׅ/sv1;->х()V

    .line 769
    .line 770
    .line 771
    goto/16 :goto_22

    .line 772
    .line 773
    :catchall_b
    move-exception v0

    .line 774
    move v5, v6

    .line 775
    const/16 v26, 0x1

    .line 776
    .line 777
    goto/16 :goto_16

    .line 778
    .line 779
    :catch_a
    move-exception v0

    .line 780
    move v5, v6

    .line 781
    goto/16 :goto_3

    .line 782
    .line 783
    :catchall_c
    move-exception v0

    .line 784
    const/16 v26, 0x1

    .line 785
    .line 786
    move-object/from16 v4, p1

    .line 787
    .line 788
    move/from16 v5, p2

    .line 789
    .line 790
    const/4 v14, 0x0

    .line 791
    goto/16 :goto_23

    .line 792
    .line 793
    :catch_b
    move-exception v0

    .line 794
    const/16 v26, 0x1

    .line 795
    .line 796
    move-object/from16 v4, p1

    .line 797
    .line 798
    move/from16 v6, p2

    .line 799
    .line 800
    const/4 v7, 0x0

    .line 801
    :goto_1e
    :try_start_12
    new-instance v5, Ljava/lang/StringBuilder;

    .line 802
    .line 803
    move-object/from16 v8, v17

    .line 804
    .line 805
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 806
    .line 807
    .line 808
    iget-object v8, v11, Lׅ/hv1;->B:Ljava/lang/String;

    .line 809
    .line 810
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 811
    .line 812
    .line 813
    const-string v8, " requestedThemePak="

    .line 814
    .line 815
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 816
    .line 817
    .line 818
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 819
    .line 820
    .line 821
    const-string v8, " requestedThemeId=0x"

    .line 822
    .line 823
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 824
    .line 825
    .line 826
    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 827
    .line 828
    .line 829
    move-result-object v8

    .line 830
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 831
    .line 832
    .line 833
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 834
    .line 835
    .line 836
    move-result-object v5

    .line 837
    invoke-static {v3, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 838
    .line 839
    .line 840
    const/4 v3, 0x0

    .line 841
    iput-object v3, v11, Lׅ/hv1;->B:Ljava/lang/String;

    .line 842
    .line 843
    const/4 v4, 0x0

    .line 844
    sget v5, Lׅ/d91;->ActivityTheme_White:I
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_d

    .line 845
    .line 846
    if-eqz v7, :cond_1d

    .line 847
    .line 848
    if-eqz v16, :cond_1a

    .line 849
    .line 850
    invoke-virtual {v15}, Lׅ/l42;->B()Z

    .line 851
    .line 852
    .line 853
    move-result v0

    .line 854
    if-eqz v0, :cond_1a

    .line 855
    .line 856
    const/4 v0, 0x1

    .line 857
    goto :goto_1f

    .line 858
    :cond_1a
    const/4 v0, 0x0

    .line 859
    :goto_1f
    invoke-virtual {v2, v15, v0}, Lׅ/sx1;->х(Lׅ/l42;Z)Landroid/content/res/Resources;

    .line 860
    .line 861
    .line 862
    move-result-object v0

    .line 863
    invoke-virtual {v1, v0}, Lׅ/sv1;->О(Landroid/content/res/Resources;)Z

    .line 864
    .line 865
    .line 866
    move-result v0

    .line 867
    iget-object v3, v11, Lׅ/hv1;->B:Ljava/lang/String;

    .line 868
    .line 869
    move-object v2, v7

    .line 870
    iget-wide v6, v11, Lׅ/hv1;->В:J

    .line 871
    .line 872
    iget-object v8, v11, Lׅ/hv1;->А:Ljava/lang/Object;

    .line 873
    .line 874
    check-cast v8, Landroid/content/res/Resources;

    .line 875
    .line 876
    if-nez p4, :cond_1c

    .line 877
    .line 878
    if-eqz v0, :cond_1b

    .line 879
    .line 880
    goto :goto_20

    .line 881
    :cond_1b
    const/4 v9, 0x0

    .line 882
    goto :goto_21

    .line 883
    :cond_1c
    :goto_20
    const/4 v9, 0x1

    .line 884
    :goto_21
    invoke-virtual/range {v1 .. v9}, Lׅ/sv1;->y(Lcom/maxmpz/audioplayer/plugin/SkinInfo;Ljava/lang/String;Ljava/lang/String;IJLandroid/content/res/Resources;Z)V

    .line 885
    .line 886
    .line 887
    invoke-virtual {v1, v10}, Lׅ/sv1;->o(Ljava/lang/String;)Z

    .line 888
    .line 889
    .line 890
    if-eqz p7, :cond_1d

    .line 891
    .line 892
    goto :goto_1d

    .line 893
    :cond_1d
    :goto_22
    return-void

    .line 894
    :catchall_d
    move-exception v0

    .line 895
    move-object v14, v7

    .line 896
    move v5, v6

    .line 897
    :goto_23
    if-eqz v14, :cond_21

    .line 898
    .line 899
    if-eqz v16, :cond_1e

    .line 900
    .line 901
    invoke-virtual {v15}, Lׅ/l42;->B()Z

    .line 902
    .line 903
    .line 904
    move-result v3

    .line 905
    if-eqz v3, :cond_1e

    .line 906
    .line 907
    const/4 v3, 0x1

    .line 908
    goto :goto_24

    .line 909
    :cond_1e
    const/4 v3, 0x0

    .line 910
    :goto_24
    invoke-virtual {v2, v15, v3}, Lׅ/sx1;->х(Lׅ/l42;Z)Landroid/content/res/Resources;

    .line 911
    .line 912
    .line 913
    move-result-object v2

    .line 914
    invoke-virtual {v1, v2}, Lׅ/sv1;->О(Landroid/content/res/Resources;)Z

    .line 915
    .line 916
    .line 917
    move-result v2

    .line 918
    iget-object v3, v11, Lׅ/hv1;->B:Ljava/lang/String;

    .line 919
    .line 920
    iget-wide v6, v11, Lׅ/hv1;->В:J

    .line 921
    .line 922
    iget-object v8, v11, Lׅ/hv1;->А:Ljava/lang/Object;

    .line 923
    .line 924
    check-cast v8, Landroid/content/res/Resources;

    .line 925
    .line 926
    if-nez p4, :cond_20

    .line 927
    .line 928
    if-eqz v2, :cond_1f

    .line 929
    .line 930
    goto :goto_26

    .line 931
    :cond_1f
    const/4 v9, 0x0

    .line 932
    :goto_25
    move-object v2, v14

    .line 933
    goto :goto_27

    .line 934
    :cond_20
    :goto_26
    const/4 v9, 0x1

    .line 935
    goto :goto_25

    .line 936
    :goto_27
    invoke-virtual/range {v1 .. v9}, Lׅ/sv1;->y(Lcom/maxmpz/audioplayer/plugin/SkinInfo;Ljava/lang/String;Ljava/lang/String;IJLandroid/content/res/Resources;Z)V

    .line 937
    .line 938
    .line 939
    invoke-virtual {v1, v10}, Lׅ/sv1;->o(Ljava/lang/String;)Z

    .line 940
    .line 941
    .line 942
    if-eqz p7, :cond_21

    .line 943
    .line 944
    invoke-virtual {v1}, Lׅ/sv1;->х()V

    .line 945
    .line 946
    .line 947
    :cond_21
    throw v0
.end method

.method public final K(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Z)Landroid/content/res/Resources$Theme;
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    iget p1, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 6
    .line 7
    const/4 v6, 0x1

    .line 8
    invoke-virtual {v2, p1, v6}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lׅ/sv1;->K:Lׅ/xf0;

    .line 12
    .line 13
    invoke-virtual {p1}, Lׅ/xf0;->clear()V

    .line 14
    .line 15
    .line 16
    iget-boolean p1, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->o:Z

    .line 17
    .line 18
    new-instance v0, Lׅ/qv1;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-static {v2, p1, v0}, Lׅ/sv1;->X(Landroid/content/res/Resources$Theme;ZLjava/util/function/IntUnaryOperator;)V

    .line 24
    .line 25
    .line 26
    iget p1, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->h:I

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    if-ne p1, v6, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    const/4 v1, -0x1

    .line 33
    if-ne p1, v1, :cond_2

    .line 34
    .line 35
    sget-object p1, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 36
    .line 37
    const v1, 0x7f01030f

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v1, p1, v0}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    iput v0, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->h:I

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    iput v6, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->h:I

    .line 50
    .line 51
    :cond_2
    :goto_0
    iget p1, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->h:I

    .line 52
    .line 53
    if-nez p1, :cond_3

    .line 54
    .line 55
    const p1, 0x7f0e0004

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, p1, v6}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 59
    .line 60
    .line 61
    :cond_3
    :goto_1
    iget-boolean p1, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->i:Z

    .line 62
    .line 63
    const-string v1, "SkinnableThemeManager"

    .line 64
    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    const-string p1, "applyLegacyStyles applyLegacyMinMax. Please rebuild/adjust skin with new tools to avoid this"

    .line 68
    .line 69
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    const p1, 0x7f0e0003

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2, p1, v6}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 76
    .line 77
    .line 78
    :cond_4
    iget p1, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->P:I

    .line 79
    .line 80
    const/16 v3, 0x3eb

    .line 81
    .line 82
    if-ge p1, v3, :cond_5

    .line 83
    .line 84
    const-string p1, "applyLegacyStyles ActivityTheme_Legacy_subAA. This will apply extra padding to TopSubAAButtons based on  TopVisButtonLayout, TopSleepTimerButtonLayout, TopRepeatButtonLayout, TopShuffleButtonLayout.  Please upgrade skin targetBuild to >= 1003 and adjust skin to avoid this"

    .line 85
    .line 86
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    const p1, 0x7f0e0045

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2, p1, v6}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 93
    .line 94
    .line 95
    :cond_5
    sget-object p1, Lׅ/zu1;->B:Lׅ/zu1;

    .line 96
    .line 97
    invoke-virtual {p1, p2}, Lׅ/zu1;->x(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Lׅ/c20;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    iget-boolean p1, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р:Z

    .line 102
    .line 103
    if-eqz p1, :cond_7

    .line 104
    .line 105
    iget p1, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 106
    .line 107
    sget v1, Lׅ/d91;->ActivityTheme_White:I

    .line 108
    .line 109
    if-eq p1, v1, :cond_6

    .line 110
    .line 111
    sget v1, Lׅ/d91;->ActivityTheme_Black:I

    .line 112
    .line 113
    if-ne p1, v1, :cond_7

    .line 114
    .line 115
    :cond_6
    const/4 v5, 0x1

    .line 116
    :goto_2
    move-object v0, p0

    .line 117
    move-object v1, p2

    .line 118
    move v4, p3

    .line 119
    goto :goto_3

    .line 120
    :cond_7
    const/4 v5, 0x0

    .line 121
    goto :goto_2

    .line 122
    :goto_3
    invoke-virtual/range {v0 .. v5}, Lׅ/sv1;->x(Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Landroid/content/res/Resources$Theme;Lׅ/c20;ZZ)V

    .line 123
    .line 124
    .line 125
    iget-object p1, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->j:Lׅ/tf0;

    .line 126
    .line 127
    if-eqz p1, :cond_8

    .line 128
    .line 129
    new-instance p1, Lׅ/rv1;

    .line 130
    .line 131
    invoke-direct {p1, v1}, Lׅ/rv1;-><init>(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v2, v6, p1}, Lׅ/sv1;->X(Landroid/content/res/Resources$Theme;ZLjava/util/function/IntUnaryOperator;)V

    .line 135
    .line 136
    .line 137
    :cond_8
    return-object v2
.end method

.method public final O()V
    .locals 8

    .line 1
    iget-object v6, p0, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 2
    .line 3
    if-eqz v6, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 6
    .line 7
    const v2, 0x7f0d015d

    .line 8
    .line 9
    .line 10
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const v2, 0x7f0d0059

    .line 17
    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    move-object v0, v1

    .line 21
    move-object v1, p0

    .line 22
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, v6, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 26
    .line 27
    iget v2, v6, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 28
    .line 29
    iget-object v3, p0, Lׅ/sv1;->у:Ljava/lang/String;

    .line 30
    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x1

    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v5, 0x1

    .line 35
    move-object v0, p0

    .line 36
    invoke-virtual/range {v0 .. v7}, Lׅ/sv1;->H(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final P(Ljava/io/File;Landroid/content/res/Resources;Lׅ/hv1;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Loading skin="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "SkinnableThemeManager"

    .line 16
    .line 17
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    const/high16 v0, 0x10000000

    .line 21
    .line 22
    invoke-static {p1, v0}, Landroid/os/ParcelFileDescriptor;->open(Ljava/io/File;I)Landroid/os/ParcelFileDescriptor;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :try_start_0
    invoke-static {v0}, Landroid/content/res/loader/ResourcesProvider;->loadFromApk(Landroid/os/ParcelFileDescriptor;)Landroid/content/res/loader/ResourcesProvider;

    .line 27
    .line 28
    .line 29
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V

    .line 33
    .line 34
    .line 35
    :cond_0
    new-instance v0, Landroid/content/res/loader/ResourcesLoader;

    .line 36
    .line 37
    invoke-direct {v0}, Landroid/content/res/loader/ResourcesLoader;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/content/res/loader/ResourcesLoader;->addProvider(Landroid/content/res/loader/ResourcesProvider;)V

    .line 41
    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    new-array v1, v1, [Landroid/content/res/loader/ResourcesLoader;

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    aput-object v0, v1, v2

    .line 48
    .line 49
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->addLoaders([Landroid/content/res/loader/ResourcesLoader;)V

    .line 50
    .line 51
    .line 52
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 53
    .line 54
    invoke-direct {p2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lׅ/sv1;->H:Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/io/File;->lastModified()J

    .line 63
    .line 64
    .line 65
    move-result-wide v0

    .line 66
    iput-wide v0, p3, Lׅ/hv1;->В:J

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p3, Lׅ/hv1;->B:Ljava/lang/String;

    .line 73
    .line 74
    return-void

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    if-eqz v0, :cond_1

    .line 77
    .line 78
    :try_start_1
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_1
    move-exception p2

    .line 83
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    :cond_1
    :goto_0
    throw p1
.end method

.method public final o(Ljava/lang/String;)Z
    .locals 9

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    move-object p1, v0

    .line 6
    :cond_0
    iget-object v1, p0, Lׅ/sv1;->у:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p1, v1}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-nez v1, :cond_2

    .line 14
    .line 15
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/sv1;->у:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    :cond_1
    const/4 v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 v1, 0x0

    .line 32
    :goto_0
    iput-object p1, p0, Lׅ/sv1;->у:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v3, p0, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 35
    .line 36
    invoke-virtual {v3}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-nez v4, :cond_3

    .line 45
    .line 46
    new-instance p1, Ljava/lang/Exception;

    .line 47
    .line 48
    invoke-direct {p1}, Ljava/lang/Exception;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v0, "SkinnableThemeManager"

    .line 52
    .line 53
    const-string v1, "setLang getBaseResources is null"

    .line 54
    .line 55
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 56
    .line 57
    .line 58
    return v2

    .line 59
    :cond_3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    const/16 v5, 0x21

    .line 64
    .line 65
    if-nez v0, :cond_7

    .line 66
    .line 67
    iget-object v0, p0, Lׅ/sv1;->х:Ljava/util/Locale;

    .line 68
    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_6

    .line 80
    .line 81
    :cond_4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    const/4 v6, 0x3

    .line 86
    if-le v0, v6, :cond_5

    .line 87
    .line 88
    const/4 v0, 0x2

    .line 89
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    const/16 v8, 0x5f

    .line 94
    .line 95
    if-ne v7, v8, :cond_5

    .line 96
    .line 97
    new-instance v7, Ljava/util/Locale;

    .line 98
    .line 99
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p1, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-direct {v7, v0, p1}, Ljava/util/Locale;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iput-object v7, p0, Lׅ/sv1;->х:Ljava/util/Locale;

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    new-instance v0, Ljava/util/Locale;

    .line 114
    .line 115
    invoke-direct {v0, p1}, Ljava/util/Locale;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iput-object v0, p0, Lׅ/sv1;->х:Ljava/util/Locale;

    .line 119
    .line 120
    :cond_6
    :goto_1
    iget-object p1, p0, Lׅ/sv1;->х:Ljava/util/Locale;

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_7
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 124
    .line 125
    const/4 v0, 0x0

    .line 126
    if-ge p1, v5, :cond_8

    .line 127
    .line 128
    iget-object p1, p0, Lׅ/sv1;->X:Ljava/util/Locale;

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_8
    move-object p1, v0

    .line 132
    :goto_2
    iput-object v0, p0, Lׅ/sv1;->х:Ljava/util/Locale;

    .line 133
    .line 134
    :goto_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 135
    .line 136
    if-ge v0, v5, :cond_b

    .line 137
    .line 138
    if-nez p1, :cond_9

    .line 139
    .line 140
    iget-object p1, p0, Lׅ/sv1;->Х:Ljava/util/Locale;

    .line 141
    .line 142
    :cond_9
    invoke-static {p1}, Ljava/util/Locale;->setDefault(Ljava/util/Locale;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    iget-object v2, p0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 150
    .line 151
    invoke-virtual {v0, p1}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    invoke-virtual {v4, v0, v3}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 159
    .line 160
    .line 161
    if-eq v4, v2, :cond_a

    .line 162
    .line 163
    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {v0, p1}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2, v0, v3}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 175
    .line 176
    .line 177
    :cond_a
    iget-object v0, p0, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 178
    .line 179
    iget-object v0, v0, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v0, Landroid/content/res/Resources;

    .line 182
    .line 183
    if-eq v0, v4, :cond_c

    .line 184
    .line 185
    if-eq v0, v2, :cond_c

    .line 186
    .line 187
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-virtual {v2, p1}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    invoke-virtual {v0, v2, p1}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 199
    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_b
    invoke-static {v3, p1}, Lׅ/o1;->х(Lcom/maxmpz/audioplayer/Application;Ljava/util/Locale;)V

    .line 203
    .line 204
    .line 205
    :cond_c
    :goto_4
    invoke-static {}, Lׅ/z70;->В()Ljava/util/Formatter;

    .line 206
    .line 207
    .line 208
    return v1
.end method

.method public final p(ILjava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/q20;->H:Lׅ/fi0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, p2}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lׅ/q20;->Р:Lׅ/ci0;

    .line 12
    .line 13
    iget v0, v0, Lׅ/zf0;->А:I

    .line 14
    .line 15
    if-ne v0, p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2}, Lׅ/sv1;->C(ILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final x(Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Landroid/content/res/Resources$Theme;Lׅ/c20;ZZ)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    iget-object v7, v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-lez v0, :cond_13

    .line 11
    .line 12
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v8

    .line 16
    const/4 v0, 0x0

    .line 17
    move-object v9, v1

    .line 18
    :goto_0
    if-ge v0, v8, :cond_12

    .line 19
    .line 20
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    add-int/lit8 v10, v0, 0x1

    .line 25
    .line 26
    check-cast v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 27
    .line 28
    instance-of v0, v1, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    move-object v2, v1

    .line 33
    check-cast v2, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 34
    .line 35
    move-object/from16 v1, p0

    .line 36
    .line 37
    move-object/from16 v3, p2

    .line 38
    .line 39
    move-object/from16 v4, p3

    .line 40
    .line 41
    move/from16 v5, p4

    .line 42
    .line 43
    move/from16 v6, p5

    .line 44
    .line 45
    invoke-virtual/range {v1 .. v6}, Lׅ/sv1;->x(Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Landroid/content/res/Resources$Theme;Lׅ/c20;ZZ)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    move-object/from16 v3, p2

    .line 50
    .line 51
    move-object/from16 v4, p3

    .line 52
    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    iget-object v2, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v0, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    const/4 v5, 0x1

    .line 64
    if-nez v0, :cond_2

    .line 65
    .line 66
    iget-object v0, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v4, v0, v5}, Lׅ/l20;->getBoolean(Ljava/lang/String;Z)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_2

    .line 73
    .line 74
    :cond_1
    :goto_1
    move-object/from16 v13, p0

    .line 75
    .line 76
    goto/16 :goto_7

    .line 77
    .line 78
    :cond_2
    instance-of v0, v1, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 79
    .line 80
    const-string v6, "SkinnableThemeManager"

    .line 81
    .line 82
    if-eqz v0, :cond_8

    .line 83
    .line 84
    move-object v5, v1

    .line 85
    check-cast v5, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 86
    .line 87
    iget v11, v5, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->K:I

    .line 88
    .line 89
    if-eqz v11, :cond_1

    .line 90
    .line 91
    iget v0, v5, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Н:F

    .line 92
    .line 93
    const/4 v12, 0x0

    .line 94
    move-object/from16 v13, p0

    .line 95
    .line 96
    iget-object v14, v13, Lׅ/sv1;->K:Lׅ/xf0;

    .line 97
    .line 98
    const-string v15, "option="

    .line 99
    .line 100
    cmpl-float v12, v0, v12

    .line 101
    .line 102
    if-eqz v12, :cond_5

    .line 103
    .line 104
    int-to-float v11, v11

    .line 105
    div-float/2addr v11, v0

    .line 106
    const v12, 0x7f7fffff    # Float.MAX_VALUE

    .line 107
    .line 108
    .line 109
    :try_start_0
    invoke-virtual {v4, v2, v12}, Lׅ/l20;->getFloat(Ljava/lang/String;F)F

    .line 110
    .line 111
    .line 112
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 113
    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :catchall_0
    move-exception v0

    .line 118
    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 119
    .line 120
    .line 121
    new-instance v12, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v12, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-static {v6, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 134
    .line 135
    .line 136
    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 137
    .line 138
    .line 139
    :goto_2
    cmpl-float v1, v0, p1

    .line 140
    .line 141
    if-nez v1, :cond_4

    .line 142
    .line 143
    if-nez v9, :cond_3

    .line 144
    .line 145
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    new-instance v9, Lׅ/d20;

    .line 149
    .line 150
    invoke-direct {v9, v4}, Lׅ/d20;-><init>(Lׅ/l20;)V

    .line 151
    .line 152
    .line 153
    :cond_3
    invoke-virtual {v9, v2}, Lׅ/d20;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v9, v2, v11}, Lׅ/d20;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    .line 157
    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_4
    move v11, v0

    .line 161
    :goto_3
    iget v0, v5, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->К:I

    .line 162
    .line 163
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {v14, v0, v1}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    goto/16 :goto_7

    .line 171
    .line 172
    :cond_5
    const v12, 0x7fffffff

    .line 173
    .line 174
    .line 175
    :try_start_1
    invoke-virtual {v4, v2, v12}, Lׅ/l20;->getInt(Ljava/lang/String;I)I

    .line 176
    .line 177
    .line 178
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 179
    :goto_4
    const v1, 0x7fffffff

    .line 180
    .line 181
    .line 182
    goto :goto_5

    .line 183
    :catchall_1
    move-exception v0

    .line 184
    new-instance v12, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    invoke-direct {v12, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-static {v6, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 197
    .line 198
    .line 199
    const v0, 0x7fffffff

    .line 200
    .line 201
    .line 202
    goto :goto_4

    .line 203
    :goto_5
    if-ne v0, v1, :cond_7

    .line 204
    .line 205
    if-nez v9, :cond_6

    .line 206
    .line 207
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    new-instance v9, Lׅ/d20;

    .line 211
    .line 212
    invoke-direct {v9, v4}, Lׅ/d20;-><init>(Lׅ/l20;)V

    .line 213
    .line 214
    .line 215
    :cond_6
    invoke-virtual {v9, v2}, Lׅ/d20;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v9, v2, v11}, Lׅ/d20;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 219
    .line 220
    .line 221
    goto :goto_6

    .line 222
    :cond_7
    move v11, v0

    .line 223
    :goto_6
    iget v0, v5, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->К:I

    .line 224
    .line 225
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-virtual {v14, v0, v1}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    goto :goto_7

    .line 233
    :cond_8
    move-object/from16 v13, p0

    .line 234
    .line 235
    instance-of v0, v1, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 236
    .line 237
    const v11, 0x7f010d1a

    .line 238
    .line 239
    .line 240
    if-eqz v0, :cond_b

    .line 241
    .line 242
    check-cast v1, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 243
    .line 244
    iget v0, v1, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->О:I

    .line 245
    .line 246
    invoke-virtual {v4, v2, v0}, Lׅ/l20;->getInt(Ljava/lang/String;I)I

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    if-eqz p5, :cond_9

    .line 251
    .line 252
    const-string v1, "alt_layout"

    .line 253
    .line 254
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-eqz v1, :cond_9

    .line 259
    .line 260
    if-ne v0, v11, :cond_9

    .line 261
    .line 262
    goto :goto_7

    .line 263
    :cond_9
    if-eqz v0, :cond_e

    .line 264
    .line 265
    invoke-static {v3, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    if-eqz v1, :cond_a

    .line 270
    .line 271
    move v0, v1

    .line 272
    :cond_a
    invoke-virtual {v3, v0, v5}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 273
    .line 274
    .line 275
    goto :goto_7

    .line 276
    :cond_b
    iget-boolean v0, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->X:Z

    .line 277
    .line 278
    invoke-virtual {v4, v2, v0}, Lׅ/l20;->getBoolean(Ljava/lang/String;Z)Z

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    if-eqz v0, :cond_e

    .line 283
    .line 284
    if-eqz p5, :cond_f

    .line 285
    .line 286
    iget v0, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->Х:I

    .line 287
    .line 288
    if-ne v0, v11, :cond_f

    .line 289
    .line 290
    if-eqz p4, :cond_d

    .line 291
    .line 292
    invoke-static {v3, v11}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_c

    .line 297
    .line 298
    invoke-virtual {v3, v0, v5}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 299
    .line 300
    .line 301
    :cond_c
    const v0, 0x7f010d23

    .line 302
    .line 303
    .line 304
    invoke-static {v3, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    if-eqz v0, :cond_e

    .line 309
    .line 310
    invoke-virtual {v3, v0, v5}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 311
    .line 312
    .line 313
    goto :goto_7

    .line 314
    :cond_d
    const v0, 0x7f0e0b5c

    .line 315
    .line 316
    .line 317
    invoke-virtual {v3, v0, v5}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 318
    .line 319
    .line 320
    :cond_e
    :goto_7
    move v0, v10

    .line 321
    goto/16 :goto_0

    .line 322
    .line 323
    :cond_f
    iget v0, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->Х:I

    .line 324
    .line 325
    if-eqz v0, :cond_11

    .line 326
    .line 327
    invoke-static {v3, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    if-eqz v0, :cond_10

    .line 332
    .line 333
    invoke-virtual {v3, v0, v5}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 334
    .line 335
    .line 336
    goto :goto_7

    .line 337
    :cond_10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 338
    .line 339
    const-string v2, "applySkinOptionsImpl bad style for option="

    .line 340
    .line 341
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 352
    .line 353
    .line 354
    goto :goto_7

    .line 355
    :cond_11
    iget v0, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->х:I

    .line 356
    .line 357
    if-eqz v0, :cond_e

    .line 358
    .line 359
    invoke-virtual {v3, v0, v5}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 360
    .line 361
    .line 362
    goto :goto_7

    .line 363
    :cond_12
    move-object v1, v9

    .line 364
    :cond_13
    move-object/from16 v13, p0

    .line 365
    .line 366
    if-eqz v1, :cond_14

    .line 367
    .line 368
    invoke-virtual {v1}, Lׅ/d20;->apply()V

    .line 369
    .line 370
    .line 371
    :cond_14
    return-void
.end method

.method public final y(Lcom/maxmpz/audioplayer/plugin/SkinInfo;Ljava/lang/String;Ljava/lang/String;IJLandroid/content/res/Resources;Z)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    if-nez p3, :cond_2

    .line 4
    .line 5
    :cond_0
    sget p2, Lׅ/d91;->ActivityTheme_White:I

    .line 6
    .line 7
    if-eq p4, p2, :cond_2

    .line 8
    .line 9
    sget p2, Lׅ/d91;->ActivityTheme_Black:I

    .line 10
    .line 11
    if-ne p4, p2, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move p4, p2

    .line 15
    :cond_2
    :goto_0
    iget-object p2, p0, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 16
    .line 17
    if-nez p8, :cond_3

    .line 18
    .line 19
    if-eqz p2, :cond_3

    .line 20
    .line 21
    iget p8, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 22
    .line 23
    if-ne p4, p8, :cond_3

    .line 24
    .line 25
    iget-object p2, p2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {p3, p2}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-nez p2, :cond_5

    .line 32
    .line 33
    :cond_3
    if-nez p7, :cond_4

    .line 34
    .line 35
    :try_start_0
    iget-object p2, p0, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 36
    .line 37
    iget-object p2, p2, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 38
    .line 39
    move-object p7, p2

    .line 40
    check-cast p7, Landroid/content/res/Resources;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_2

    .line 45
    :cond_4
    :goto_1
    invoke-virtual {p0, p7, p1}, Lׅ/sv1;->К(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Landroid/content/res/Resources$Theme;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    iput-object p2, p0, Lׅ/sv1;->A:Landroid/content/res/Resources$Theme;

    .line 50
    .line 51
    iput-wide p5, p0, Lׅ/sv1;->B:J

    .line 52
    .line 53
    iput-object p1, p0, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 54
    .line 55
    iput-object p7, p0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 56
    .line 57
    sget-object p1, Lׅ/q20;->H:Lׅ/fi0;

    .line 58
    .line 59
    invoke-virtual {p1, p3}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget-object p1, Lׅ/q20;->Р:Lׅ/ci0;

    .line 63
    .line 64
    invoke-virtual {p1, p4}, Lׅ/zf0;->у(I)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lׅ/sv1;->К:Lcom/maxmpz/audioplayer/Application;

    .line 68
    .line 69
    if-eqz p1, :cond_5

    .line 70
    .line 71
    invoke-virtual {p1, p0, p3, p4, p2}, Lcom/maxmpz/audioplayer/Application;->a(Lׅ/sv1;Ljava/lang/String;ILandroid/content/res/Resources$Theme;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    .line 73
    .line 74
    :cond_5
    return-void

    .line 75
    :goto_2
    const-string p2, "SkinnableThemeManager"

    .line 76
    .line 77
    const-string p3, ""

    .line 78
    .line 79
    invoke-static {p2, p3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public final К(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Landroid/content/res/Resources$Theme;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, v0, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 6
    .line 7
    iget v0, v0, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 8
    .line 9
    if-le v1, v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    invoke-virtual {p0, p1, p2, v0}, Lׅ/sv1;->K(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Z)Landroid/content/res/Resources$Theme;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final О(Landroid/content/res/Resources;)Z
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    iget-object v0, p0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 6
    .line 7
    if-ne v0, p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 10
    .line 11
    iget-object p1, p1, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Landroid/content/res/Resources;

    .line 14
    .line 15
    iput-object p1, p0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 16
    .line 17
    :cond_1
    const/4 p1, 0x1

    .line 18
    return p1
.end method

.method public final Р(Ljava/io/File;Landroid/content/res/Resources;Lׅ/l42;Lׅ/hv1;)V
    .locals 10

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Loading skin="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "SkinnableThemeManager"

    .line 16
    .line 17
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    const-class v0, Landroid/content/res/AssetManager;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/content/res/AssetManager;

    .line 32
    .line 33
    iget-object v2, p0, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 34
    .line 35
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    sget-object v3, Lׅ/sv1;->р:Ljava/lang/reflect/Method;

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v5, 0x1

    .line 43
    if-nez v3, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    new-array v6, v5, [Ljava/lang/Class;

    .line 50
    .line 51
    const-class v7, Ljava/lang/String;

    .line 52
    .line 53
    aput-object v7, v6, v4

    .line 54
    .line 55
    const-string v7, "addAssetPath"

    .line 56
    .line 57
    invoke-virtual {v3, v7, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    sput-object v3, Lׅ/sv1;->р:Ljava/lang/reflect/Method;

    .line 62
    .line 63
    :cond_0
    iget-object v6, v2, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 64
    .line 65
    new-array v7, v5, [Ljava/lang/Object;

    .line 66
    .line 67
    aput-object v6, v7, v4

    .line 68
    .line 69
    invoke-virtual {v3, v0, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    check-cast v6, Ljava/lang/Integer;

    .line 74
    .line 75
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    if-eqz v6, :cond_4

    .line 80
    .line 81
    iget-object v2, v2, Landroid/content/pm/ApplicationInfo;->splitSourceDirs:[Ljava/lang/String;

    .line 82
    .line 83
    if-eqz v2, :cond_1

    .line 84
    .line 85
    array-length v6, v2

    .line 86
    const/4 v7, 0x0

    .line 87
    :goto_0
    if-ge v7, v6, :cond_1

    .line 88
    .line 89
    aget-object v8, v2, v7

    .line 90
    .line 91
    new-array v9, v5, [Ljava/lang/Object;

    .line 92
    .line 93
    aput-object v8, v9, v4

    .line 94
    .line 95
    invoke-virtual {v3, v0, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    check-cast v8, Ljava/lang/Integer;

    .line 100
    .line 101
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    add-int/lit8 v7, v7, 0x1

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_1
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    new-array v5, v5, [Ljava/lang/Object;

    .line 112
    .line 113
    aput-object v2, v5, v4

    .line 114
    .line 115
    invoke-virtual {v3, v0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    check-cast v2, Ljava/lang/Integer;

    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_3

    .line 126
    .line 127
    new-instance v1, Landroid/content/res/Configuration;

    .line 128
    .line 129
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-direct {v1, v2}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p3}, Lׅ/l42;->B()Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_2

    .line 141
    .line 142
    invoke-virtual {p3, v1}, Lׅ/l42;->В(Landroid/content/res/Configuration;)V

    .line 143
    .line 144
    .line 145
    :cond_2
    new-instance p3, Landroid/util/DisplayMetrics;

    .line 146
    .line 147
    invoke-direct {p3}, Landroid/util/DisplayMetrics;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-virtual {p3, p2}, Landroid/util/DisplayMetrics;->setTo(Landroid/util/DisplayMetrics;)V

    .line 155
    .line 156
    .line 157
    new-instance p2, Landroid/content/res/Resources;

    .line 158
    .line 159
    invoke-direct {p2, v0, p3, v1}, Landroid/content/res/Resources;-><init>(Landroid/content/res/AssetManager;Landroid/util/DisplayMetrics;Landroid/content/res/Configuration;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/io/File;->lastModified()J

    .line 163
    .line 164
    .line 165
    move-result-wide v0

    .line 166
    iput-wide v0, p4, Lׅ/hv1;->В:J

    .line 167
    .line 168
    iput-object p2, p4, Lׅ/hv1;->А:Ljava/lang/Object;

    .line 169
    .line 170
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    iput-object p1, p4, Lׅ/hv1;->B:Ljava/lang/String;

    .line 175
    .line 176
    return-void

    .line 177
    :cond_3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 178
    .line 179
    const-string p3, "failed to load skin "

    .line 180
    .line 181
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :cond_4
    const-string p1, "failed to load built-in theme"

    .line 196
    .line 197
    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 198
    .line 199
    .line 200
    return-void
.end method

.method public final у(Landroid/content/res/Resources;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/sv1;->H:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :cond_0
    :goto_0
    if-ge v3, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 16
    .line 17
    check-cast v4, Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Landroid/content/res/loader/ResourcesLoader;

    .line 24
    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    new-array v5, v5, [Landroid/content/res/loader/ResourcesLoader;

    .line 29
    .line 30
    aput-object v4, v5, v2

    .line 31
    .line 32
    invoke-virtual {p1, v5}, Landroid/content/res/Resources;->removeLoaders([Landroid/content/res/loader/ResourcesLoader;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final х()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/sv1;->x:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lׅ/sv1;->x:I

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 8
    .line 9
    const v1, 0x7f0d015b

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    const v3, 0x7f0d03c5

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v3, v1, v1, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
