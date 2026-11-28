.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;
.super Lb9/b;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;",
        "Lb9/b;",
        "<init>",
        "()V",
        "",
        "chosenDateMillis",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic e:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final s1(Lz0/n;I)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    const v3, -0x31c9287c

    .line 8
    .line 9
    .line 10
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 11
    .line 12
    .line 13
    new-array v3, v1, [Ljava/lang/Object;

    .line 14
    .line 15
    const v4, 0x1d0fdf28

    .line 16
    .line 17
    .line 18
    invoke-interface {v9, v4}, Lz0/n;->P(I)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 26
    .line 27
    if-ne v4, v5, :cond_0

    .line 28
    .line 29
    new-instance v4, Lb9/g;

    .line 30
    .line 31
    invoke-direct {v4, v1}, Lb9/g;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v9, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    check-cast v4, Loi/a;

    .line 38
    .line 39
    invoke-interface {v9}, Lz0/n;->J()V

    .line 40
    .line 41
    .line 42
    const/16 v6, 0x30

    .line 43
    .line 44
    invoke-static {v3, v4, v9, v6}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Lz0/t0;

    .line 49
    .line 50
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Ljava/lang/Long;

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    if-eqz v4, :cond_1

    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 60
    .line 61
    .line 62
    move-result-wide v7

    .line 63
    new-instance v4, Ljava/util/Date;

    .line 64
    .line 65
    invoke-direct {v4, v7, v8}, Ljava/util/Date;-><init>(J)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    move-object v4, v6

    .line 70
    :goto_0
    const v7, 0x7f140166

    .line 71
    .line 72
    .line 73
    invoke-static {v9, v7}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v11

    .line 77
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    check-cast v7, Ljava/lang/Long;

    .line 82
    .line 83
    const v8, 0x1d10084a

    .line 84
    .line 85
    .line 86
    invoke-interface {v9, v8}, Lz0/n;->P(I)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v9, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    invoke-interface {v9, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v8

    .line 97
    or-int/2addr v7, v8

    .line 98
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    if-nez v7, :cond_2

    .line 103
    .line 104
    if-ne v8, v5, :cond_7

    .line 105
    .line 106
    :cond_2
    new-instance v5, Lb0/D1;

    .line 107
    .line 108
    invoke-direct {v5, v3, v2}, Lb0/D1;-><init>(Lz0/t0;I)V

    .line 109
    .line 110
    .line 111
    if-eqz v4, :cond_6

    .line 112
    .line 113
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 114
    .line 115
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-virtual {v3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    const-string v8, "date_format"

    .line 124
    .line 125
    invoke-static {v7, v8}, Landroid/provider/Settings$System;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    if-eqz v7, :cond_4

    .line 130
    .line 131
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-nez v8, :cond_3

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_3
    new-instance v3, Ljava/text/SimpleDateFormat;

    .line 139
    .line 140
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    invoke-direct {v3, v7, v8}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_4
    :goto_1
    invoke-static {v3}, Landroid/text/format/DateFormat;->getDateFormat(Landroid/content/Context;)Ljava/text/DateFormat;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    if-nez v3, :cond_5

    .line 153
    .line 154
    new-instance v3, Ljava/text/SimpleDateFormat;

    .line 155
    .line 156
    const-string v7, "MM/dd/yyyy"

    .line 157
    .line 158
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    invoke-direct {v3, v7, v8}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 163
    .line 164
    .line 165
    :cond_5
    :goto_2
    invoke-virtual {v3, v4}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    const-string v7, "format(...)"

    .line 170
    .line 171
    invoke-static {v3, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    move-object v14, v3

    .line 175
    goto :goto_3

    .line 176
    :cond_6
    move-object v14, v6

    .line 177
    :goto_3
    new-instance v3, LX/f;

    .line 178
    .line 179
    invoke-direct {v3, v0, v4, v5, v2}, LX/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 180
    .line 181
    .line 182
    new-instance v10, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 183
    .line 184
    const/4 v13, 0x0

    .line 185
    const/4 v15, 0x0

    .line 186
    const/4 v12, 0x0

    .line 187
    const/16 v17, 0x1ee

    .line 188
    .line 189
    move-object/from16 v16, v3

    .line 190
    .line 191
    invoke-direct/range {v10 .. v17}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 192
    .line 193
    .line 194
    invoke-static {v10}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    new-instance v5, Lcom/apple/android/music/settings2/model/b$a;

    .line 199
    .line 200
    const/16 v7, 0x3b

    .line 201
    .line 202
    invoke-direct {v5, v6, v3, v6, v7}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 203
    .line 204
    .line 205
    invoke-static {v5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    invoke-interface {v9, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    :cond_7
    check-cast v8, Ljava/util/List;

    .line 213
    .line 214
    invoke-interface {v9}, Lz0/n;->J()V

    .line 215
    .line 216
    .line 217
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 218
    .line 219
    const/high16 v5, 0x3f800000    # 1.0f

    .line 220
    .line 221
    invoke-static {v3, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 226
    .line 227
    invoke-static {v5, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-interface {v9}, Lz0/n;->m()J

    .line 232
    .line 233
    .line 234
    move-result-wide v10

    .line 235
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 236
    .line 237
    .line 238
    move-result v5

    .line 239
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 240
    .line 241
    .line 242
    move-result-object v7

    .line 243
    invoke-static {v3, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 248
    .line 249
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 250
    .line 251
    .line 252
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 253
    .line 254
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 255
    .line 256
    .line 257
    move-result-object v11

    .line 258
    if-eqz v11, :cond_9

    .line 259
    .line 260
    invoke-interface {v9}, Lz0/n;->G()V

    .line 261
    .line 262
    .line 263
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 264
    .line 265
    .line 266
    move-result v6

    .line 267
    if-eqz v6, :cond_8

    .line 268
    .line 269
    invoke-interface {v9, v10}, Lz0/n;->H(Loi/a;)V

    .line 270
    .line 271
    .line 272
    goto :goto_4

    .line 273
    :cond_8
    invoke-interface {v9}, Lz0/n;->r()V

    .line 274
    .line 275
    .line 276
    :goto_4
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 277
    .line 278
    invoke-static {v1, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 279
    .line 280
    .line 281
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 282
    .line 283
    invoke-static {v7, v1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 284
    .line 285
    .line 286
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 291
    .line 292
    invoke-static {v9, v1, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 293
    .line 294
    .line 295
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 296
    .line 297
    invoke-static {v9, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 298
    .line 299
    .line 300
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 301
    .line 302
    invoke-static {v3, v1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 303
    .line 304
    .line 305
    iget-object v1, v0, Lb9/Z;->b:Lai/t;

    .line 306
    .line 307
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    check-cast v1, Lja/E0;

    .line 312
    .line 313
    const v3, 0x7f140168

    .line 314
    .line 315
    .line 316
    invoke-static {v9, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    sget-object v7, Lb9/B;->a:LH0/h;

    .line 321
    .line 322
    new-instance v5, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment$a;

    .line 323
    .line 324
    invoke-direct {v5, v4, v0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment$a;-><init>(Ljava/util/Date;Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;)V

    .line 325
    .line 326
    .line 327
    const v0, -0x1ffd8b7e

    .line 328
    .line 329
    .line 330
    invoke-static {v0, v2, v5, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    const/4 v5, 0x0

    .line 335
    const/4 v6, 0x0

    .line 336
    const/4 v2, 0x0

    .line 337
    move-object v4, v3

    .line 338
    const/4 v3, 0x0

    .line 339
    const/high16 v10, 0x6c00000

    .line 340
    .line 341
    const/16 v11, 0x6c

    .line 342
    .line 343
    move-object/from16 v18, v8

    .line 344
    .line 345
    move-object v8, v0

    .line 346
    move-object/from16 v0, v18

    .line 347
    .line 348
    invoke-static/range {v0 .. v11}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 349
    .line 350
    .line 351
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    .line 352
    .line 353
    .line 354
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 355
    .line 356
    .line 357
    return-void

    .line 358
    :cond_9
    invoke-static {}, LNj/K;->g()V

    .line 359
    .line 360
    .line 361
    throw v6
.end method
