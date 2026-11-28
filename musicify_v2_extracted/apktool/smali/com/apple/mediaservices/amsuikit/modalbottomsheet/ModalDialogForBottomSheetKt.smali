.class public final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\u001a+\u0010\u0006\u001a\u00020\u00042\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001aC\u0010\u000b\u001a\u00020\u00042\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\t*\u00020\tH\u0003\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0012H\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u000f\u0010\u0016\u001a\u00020\u0015H\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\"\u001a\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001d\u00b2\u0006\u000c\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "LI/b0;",
        "",
        "sheetState",
        "Lkotlin/Function0;",
        "",
        "contents",
        "ModalDialogForBottomSheet",
        "(LI/b0;Loi/p;Lz0/n;I)V",
        "onBackPressed",
        "LO0/i;",
        "modifier",
        "BottomSheet",
        "(LI/b0;Loi/a;LO0/i;Loi/p;Lz0/n;II)V",
        "Landroid/view/Window;",
        "getDialogWindow",
        "(Lz0/n;I)Landroid/view/Window;",
        "amsModalBottomSheetModifier",
        "(LO0/i;Lz0/n;I)LO0/i;",
        "LO1/f;",
        "sheetVerticalPadding",
        "(Lz0/n;I)F",
        "LS/t1;",
        "sheetImeOverlapInsets",
        "(Lz0/n;I)LS/t1;",
        "Lz0/O0;",
        "LocalHasScrim",
        "Lz0/O0;",
        "",
        "animatedAlpha",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final LocalHasScrim:Lz0/O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/O0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/c;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/T;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->LocalHasScrim:Lz0/O0;

    .line 13
    .line 14
    return-void
.end method

.method public static final BottomSheet(LI/b0;Loi/a;LO0/i;Loi/p;Lz0/n;II)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move-object/from16 v9, p3

    .line 6
    .line 7
    move/from16 v10, p5

    .line 8
    .line 9
    const-string v1, "sheetState"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "onBackPressed"

    .line 15
    .line 16
    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "contents"

    .line 20
    .line 21
    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const v1, -0x25a77d1b

    .line 25
    .line 26
    .line 27
    move-object/from16 v2, p4

    .line 28
    .line 29
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    and-int/lit8 v1, p6, 0x1

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    or-int/lit8 v1, v10, 0x6

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_0
    and-int/lit8 v1, v10, 0x6

    .line 41
    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    and-int/lit8 v1, v10, 0x8

    .line 45
    .line 46
    if-nez v1, :cond_1

    .line 47
    .line 48
    invoke-virtual {v6, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v6, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    :goto_0
    if-eqz v1, :cond_2

    .line 58
    .line 59
    const/4 v1, 0x4

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    const/4 v1, 0x2

    .line 62
    :goto_1
    or-int/2addr v1, v10

    .line 63
    goto :goto_2

    .line 64
    :cond_3
    move v1, v10

    .line 65
    :goto_2
    and-int/lit8 v2, p6, 0x2

    .line 66
    .line 67
    if-eqz v2, :cond_4

    .line 68
    .line 69
    or-int/lit8 v1, v1, 0x30

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_4
    and-int/lit8 v2, v10, 0x30

    .line 73
    .line 74
    if-nez v2, :cond_6

    .line 75
    .line 76
    invoke-virtual {v6, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_5

    .line 81
    .line 82
    const/16 v2, 0x20

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    const/16 v2, 0x10

    .line 86
    .line 87
    :goto_3
    or-int/2addr v1, v2

    .line 88
    :cond_6
    :goto_4
    and-int/lit8 v2, p6, 0x4

    .line 89
    .line 90
    if-eqz v2, :cond_8

    .line 91
    .line 92
    or-int/lit16 v1, v1, 0x180

    .line 93
    .line 94
    :cond_7
    move-object/from16 v3, p2

    .line 95
    .line 96
    goto :goto_6

    .line 97
    :cond_8
    and-int/lit16 v3, v10, 0x180

    .line 98
    .line 99
    if-nez v3, :cond_7

    .line 100
    .line 101
    move-object/from16 v3, p2

    .line 102
    .line 103
    invoke-virtual {v6, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_9

    .line 108
    .line 109
    const/16 v4, 0x100

    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_9
    const/16 v4, 0x80

    .line 113
    .line 114
    :goto_5
    or-int/2addr v1, v4

    .line 115
    :goto_6
    and-int/lit8 v4, p6, 0x8

    .line 116
    .line 117
    if-eqz v4, :cond_a

    .line 118
    .line 119
    or-int/lit16 v1, v1, 0xc00

    .line 120
    .line 121
    goto :goto_8

    .line 122
    :cond_a
    and-int/lit16 v4, v10, 0xc00

    .line 123
    .line 124
    if-nez v4, :cond_c

    .line 125
    .line 126
    invoke-virtual {v6, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-eqz v4, :cond_b

    .line 131
    .line 132
    const/16 v4, 0x800

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_b
    const/16 v4, 0x400

    .line 136
    .line 137
    :goto_7
    or-int/2addr v1, v4

    .line 138
    :cond_c
    :goto_8
    and-int/lit16 v4, v1, 0x493

    .line 139
    .line 140
    const/16 v5, 0x492

    .line 141
    .line 142
    if-ne v4, v5, :cond_e

    .line 143
    .line 144
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    if-nez v4, :cond_d

    .line 149
    .line 150
    goto :goto_9

    .line 151
    :cond_d
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 152
    .line 153
    .line 154
    goto/16 :goto_d

    .line 155
    .line 156
    :cond_e
    :goto_9
    if-eqz v2, :cond_f

    .line 157
    .line 158
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 159
    .line 160
    move-object v11, v2

    .line 161
    goto :goto_a

    .line 162
    :cond_f
    move-object v11, v3

    .line 163
    :goto_a
    sget-object v2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 164
    .line 165
    const/4 v3, 0x6

    .line 166
    invoke-virtual {v2, v6, v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getModalBottomSheetTheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    const/4 v3, 0x0

    .line 171
    invoke-virtual {v2, v6, v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;->isTablet(Lz0/n;I)Z

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    const v4, -0x59bc7677

    .line 176
    .line 177
    .line 178
    invoke-virtual {v6, v4}, Lz0/q;->P(I)V

    .line 179
    .line 180
    .line 181
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 182
    .line 183
    const/4 v5, 0x1

    .line 184
    const v7, 0x6e3c21fe

    .line 185
    .line 186
    .line 187
    const/4 v12, 0x3

    .line 188
    const/4 v13, 0x0

    .line 189
    if-ne v2, v5, :cond_10

    .line 190
    .line 191
    invoke-static {v13, v12}, LH/p0;->e(LI/E;I)LH/N0;

    .line 192
    .line 193
    .line 194
    move-result-object v14

    .line 195
    goto :goto_b

    .line 196
    :cond_10
    if-nez v2, :cond_16

    .line 197
    .line 198
    invoke-virtual {v6, v7}, Lz0/q;->P(I)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v14

    .line 205
    if-ne v14, v4, :cond_11

    .line 206
    .line 207
    new-instance v14, LI/e1;

    .line 208
    .line 209
    const/4 v15, 0x5

    .line 210
    invoke-direct {v14, v15}, LI/e1;-><init>(I)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v6, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    :cond_11
    check-cast v14, Loi/l;

    .line 217
    .line 218
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 219
    .line 220
    .line 221
    invoke-static {v14, v5}, LH/p0;->k(Loi/l;I)LH/N0;

    .line 222
    .line 223
    .line 224
    move-result-object v14

    .line 225
    :goto_b
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 226
    .line 227
    .line 228
    const v15, -0x59bc625e

    .line 229
    .line 230
    .line 231
    invoke-virtual {v6, v15}, Lz0/q;->P(I)V

    .line 232
    .line 233
    .line 234
    if-ne v2, v5, :cond_12

    .line 235
    .line 236
    invoke-static {v13, v12}, LH/p0;->f(LI/E;I)LH/P0;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    goto :goto_c

    .line 241
    :cond_12
    if-nez v2, :cond_15

    .line 242
    .line 243
    const/4 v2, 0x7

    .line 244
    invoke-static {v3, v3, v13, v2}, LI/m;->f(IILI/B;I)LI/R0;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    invoke-virtual {v6, v7}, Lz0/q;->P(I)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    if-ne v7, v4, :cond_13

    .line 256
    .line 257
    new-instance v7, LI/f1;

    .line 258
    .line 259
    const/4 v4, 0x4

    .line 260
    invoke-direct {v7, v4}, LI/f1;-><init>(I)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v6, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    :cond_13
    check-cast v7, Loi/l;

    .line 267
    .line 268
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 269
    .line 270
    .line 271
    new-instance v4, LH/K0;

    .line 272
    .line 273
    invoke-direct {v4, v7}, LH/K0;-><init>(Loi/l;)V

    .line 274
    .line 275
    .line 276
    new-instance v7, LH/P0;

    .line 277
    .line 278
    new-instance v15, LH/f1;

    .line 279
    .line 280
    new-instance v12, LH/c1;

    .line 281
    .line 282
    invoke-direct {v12, v4, v2}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 283
    .line 284
    .line 285
    const/16 v19, 0x0

    .line 286
    .line 287
    const/16 v20, 0x0

    .line 288
    .line 289
    const/16 v16, 0x0

    .line 290
    .line 291
    const/16 v18, 0x0

    .line 292
    .line 293
    const/16 v21, 0x7d

    .line 294
    .line 295
    move-object/from16 v17, v12

    .line 296
    .line 297
    invoke-direct/range {v15 .. v21}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 298
    .line 299
    .line 300
    invoke-direct {v7, v15}, LH/P0;-><init>(LH/f1;)V

    .line 301
    .line 302
    .line 303
    move-object v2, v7

    .line 304
    :goto_c
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 305
    .line 306
    .line 307
    new-instance v3, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;

    .line 308
    .line 309
    invoke-direct {v3, v8, v11, v9}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;-><init>(Loi/a;LO0/i;Loi/p;)V

    .line 310
    .line 311
    .line 312
    const v4, -0x8a74ef3

    .line 313
    .line 314
    .line 315
    invoke-static {v4, v5, v3, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 316
    .line 317
    .line 318
    move-result-object v5

    .line 319
    and-int/lit8 v1, v1, 0xe

    .line 320
    .line 321
    const/high16 v3, 0x30000

    .line 322
    .line 323
    or-int v7, v3, v1

    .line 324
    .line 325
    const/4 v1, 0x0

    .line 326
    const/4 v4, 0x0

    .line 327
    move-object v3, v2

    .line 328
    move-object v2, v14

    .line 329
    invoke-static/range {v0 .. v7}, LH/S;->b(LI/b0;LO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;I)V

    .line 330
    .line 331
    .line 332
    move-object v3, v11

    .line 333
    :goto_d
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 334
    .line 335
    .line 336
    move-result-object v7

    .line 337
    if-eqz v7, :cond_14

    .line 338
    .line 339
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/e;

    .line 340
    .line 341
    move-object/from16 v1, p0

    .line 342
    .line 343
    move/from16 v6, p6

    .line 344
    .line 345
    move-object v2, v8

    .line 346
    move-object v4, v9

    .line 347
    move v5, v10

    .line 348
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/e;-><init>(LI/b0;Loi/a;LO0/i;Loi/p;II)V

    .line 349
    .line 350
    .line 351
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 352
    .line 353
    :cond_14
    return-void

    .line 354
    :cond_15
    new-instance v0, Lai/n;

    .line 355
    .line 356
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 357
    .line 358
    .line 359
    throw v0

    .line 360
    :cond_16
    new-instance v0, Lai/n;

    .line 361
    .line 362
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 363
    .line 364
    .line 365
    throw v0
.end method

.method private static final BottomSheet$lambda$5$lambda$4(I)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final BottomSheet$lambda$7$lambda$6(I)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final BottomSheet$lambda$8(LI/b0;Loi/a;LO0/i;Loi/p;IILz0/n;I)Lkotlin/Unit;
    .locals 7

    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    invoke-static {p4}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->BottomSheet(LI/b0;Loi/a;LO0/i;Loi/p;Lz0/n;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method private static final LocalHasScrim$lambda$0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public static final ModalDialogForBottomSheet(LI/b0;Loi/p;Lz0/n;I)V
    .locals 9
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceType"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "sheetState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "contents"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, -0x71f657a8

    .line 12
    .line 13
    .line 14
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    and-int/lit8 v0, p3, 0x6

    .line 19
    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    and-int/lit8 v0, p3, 0x8

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p2, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    :goto_0
    if-eqz v0, :cond_1

    .line 36
    .line 37
    const/4 v0, 0x4

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 v0, 0x2

    .line 40
    :goto_1
    or-int/2addr v0, p3

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    move v0, p3

    .line 43
    :goto_2
    and-int/lit8 v1, p3, 0x30

    .line 44
    .line 45
    if-nez v1, :cond_4

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    const/16 v1, 0x20

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_3
    const/16 v1, 0x10

    .line 57
    .line 58
    :goto_3
    or-int/2addr v0, v1

    .line 59
    :cond_4
    and-int/lit8 v0, v0, 0x13

    .line 60
    .line 61
    const/16 v1, 0x12

    .line 62
    .line 63
    if-ne v0, v1, :cond_6

    .line 64
    .line 65
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_5

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_5
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 73
    .line 74
    .line 75
    goto :goto_5

    .line 76
    :cond_6
    :goto_4
    const v0, 0x6e3c21fe

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, v0}, Lz0/q;->P(I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 87
    .line 88
    if-ne v0, v1, :cond_7

    .line 89
    .line 90
    new-instance v0, LSa/i;

    .line 91
    .line 92
    const/4 v1, 0x4

    .line 93
    invoke-direct {v0, v1}, LSa/i;-><init>(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_7
    check-cast v0, Loi/a;

    .line 100
    .line 101
    const/4 v1, 0x0

    .line 102
    invoke-virtual {p2, v1}, Lz0/q;->Y(Z)V

    .line 103
    .line 104
    .line 105
    new-instance v2, LS1/H;

    .line 106
    .line 107
    const/4 v6, 0x0

    .line 108
    const/4 v7, 0x0

    .line 109
    const/4 v3, 0x0

    .line 110
    const/4 v4, 0x0

    .line 111
    const/4 v5, 0x0

    .line 112
    const/16 v8, 0x24

    .line 113
    .line 114
    invoke-direct/range {v2 .. v8}, LS1/H;-><init>(ZZLS1/U;ZZI)V

    .line 115
    .line 116
    .line 117
    new-instance v1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2;

    .line 118
    .line 119
    invoke-direct {v1, p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2;-><init>(LI/b0;Loi/p;)V

    .line 120
    .line 121
    .line 122
    const v3, -0x43d76411

    .line 123
    .line 124
    .line 125
    const/4 v4, 0x1

    .line 126
    invoke-static {v3, v4, v1, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    const/16 v3, 0x1b6

    .line 131
    .line 132
    invoke-static {v0, v2, v1, p2, v3}, LS1/j;->a(Loi/a;LS1/H;LH0/h;Lz0/n;I)V

    .line 133
    .line 134
    .line 135
    :goto_5
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    if-eqz p2, :cond_8

    .line 140
    .line 141
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;

    .line 142
    .line 143
    const/4 v1, 0x0

    .line 144
    invoke-direct {v0, p0, p1, p3, v1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;-><init>(Ljava/lang/Object;Loi/p;II)V

    .line 145
    .line 146
    .line 147
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 148
    .line 149
    :cond_8
    return-void
.end method

.method private static final ModalDialogForBottomSheet$lambda$2$lambda$1()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final ModalDialogForBottomSheet$lambda$3(LI/b0;Loi/p;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p3, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->ModalDialogForBottomSheet(LI/b0;Loi/p;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->LocalHasScrim$lambda$0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static final synthetic access$amsModalBottomSheetModifier(LO0/i;Lz0/n;I)LO0/i;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->amsModalBottomSheetModifier(LO0/i;Lz0/n;I)LO0/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getDialogWindow(Lz0/n;I)Landroid/view/Window;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->getDialogWindow(Lz0/n;I)Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getLocalHasScrim$p()Lz0/O0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->LocalHasScrim:Lz0/O0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final amsModalBottomSheetModifier(LO0/i;Lz0/n;I)LO0/i;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ConfigurationScreenWidthHeight"
        }
    .end annotation

    .line 1
    const p2, 0x7141ba2a

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object p2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 8
    .line 9
    const/4 v0, 0x6

    .line 10
    invoke-virtual {p2, p1, v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getModalBottomSheetTheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;->getTabletMode()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$NotTablet;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$NotTablet;

    .line 19
    .line 20
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/high16 p2, 0x3f800000    # 1.0f

    .line 27
    .line 28
    invoke-static {p0, p2}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p1}, Lz0/n;->J()V

    .line 33
    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_0
    instance-of v0, p2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-static {p1, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->sheetVerticalPadding(Lz0/n;I)F

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    const/4 v1, 0x0

    .line 46
    const/4 v2, 0x1

    .line 47
    invoke-static {p0, v1, v0, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;

    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;->getDialogSize()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;->getMaxHeight-D9Ej5fM()F

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;->getDialogSize()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;->getMinHeight-D9Ej5fM()F

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;->getDialogSize()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;->getMaxWidth-D9Ej5fM()F

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;->getDialogSize()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;->getMinWidth-D9Ej5fM()F

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    invoke-static {p0, p2, v1, v2, v0}, LS/f1;->q(LO0/i;FFFF)LO0/i;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-interface {p1}, Lz0/n;->J()V

    .line 90
    .line 91
    .line 92
    return-object p0

    .line 93
    :cond_1
    new-instance p0, Lai/n;

    .line 94
    .line 95
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 96
    .line 97
    .line 98
    throw p0
.end method

.method public static synthetic b()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->ModalDialogForBottomSheet$lambda$2$lambda$1()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic c(LI/b0;Loi/a;LO0/i;Loi/p;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->BottomSheet$lambda$8(LI/b0;Loi/a;LO0/i;Loi/p;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(I)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->BottomSheet$lambda$7$lambda$6(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic e(I)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->BottomSheet$lambda$5$lambda$4(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic f(LI/b0;Loi/p;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->ModalDialogForBottomSheet$lambda$3(LI/b0;Loi/p;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getDialogWindow(Lz0/n;I)Landroid/view/Window;
    .locals 1

    .line 1
    sget-object p1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    instance-of p1, p0, LS1/I;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    check-cast p0, LS1/I;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p0, v0

    .line 22
    :goto_0
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-interface {p0}, LS1/I;->getWindow()Landroid/view/Window;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    return-object v0
.end method

.method public static final sheetImeOverlapInsets(Lz0/n;I)LS/t1;
    .locals 3

    .line 1
    const p1, -0xfb5cb56

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, p1}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object p1, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 8
    .line 9
    invoke-static {p0}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->sheetVerticalPadding(Lz0/n;I)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x7

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {v2, v0, v1}, LS/x1;->a(FFI)LS/K;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, LS/H;

    .line 25
    .line 26
    iget-object p1, p1, LS/w1;->c:LS/b;

    .line 27
    .line 28
    invoke-direct {v1, p1, v0}, LS/H;-><init>(LS/t1;LS/t1;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p0}, Lz0/n;->J()V

    .line 32
    .line 33
    .line 34
    return-object v1
.end method

.method private static final sheetVerticalPadding(Lz0/n;I)F
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ConfigurationScreenWidthHeight"
        }
    .end annotation

    .line 1
    const p1, 0x1de3ce8d    # 6.029997E-21f

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, p1}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object p1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 8
    .line 9
    const/4 v0, 0x6

    .line 10
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getModalBottomSheetTheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;->getTabletMode()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$NotTablet;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$NotTablet;

    .line 19
    .line 20
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    int-to-float p1, p1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    instance-of v0, p1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 34
    .line 35
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroid/content/res/Configuration;

    .line 40
    .line 41
    iget v0, v0, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 42
    .line 43
    int-to-float v0, v0

    .line 44
    check-cast p1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;->getDialogSize()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;->getMaxHeight-D9Ej5fM()F

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    sub-float/2addr v0, v1

    .line 55
    const/4 v1, 0x2

    .line 56
    int-to-float v1, v1

    .line 57
    div-float/2addr v0, v1

    .line 58
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;->getDialogSize()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;->getMinVerticalPadding-D9Ej5fM()F

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    :goto_0
    invoke-interface {p0}, Lz0/n;->J()V

    .line 71
    .line 72
    .line 73
    return p1

    .line 74
    :cond_1
    new-instance p0, Lai/n;

    .line 75
    .line 76
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 77
    .line 78
    .line 79
    throw p0
.end method
