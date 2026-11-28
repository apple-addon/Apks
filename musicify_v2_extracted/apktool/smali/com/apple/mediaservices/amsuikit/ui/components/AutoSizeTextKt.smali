.class public final Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u001aO\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000cH\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u000eH\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "",
        "text",
        "Lz1/X;",
        "baseStyle",
        "",
        "fontScale",
        "",
        "linesBeforeScaling",
        "LO0/i;",
        "modifier",
        "LK1/h;",
        "textAlign",
        "LV0/y;",
        "color",
        "",
        "AutoSizeText-Xh_q3k0",
        "(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JLz0/n;II)V",
        "AutoSizeText",
        "AutoSizeTextPreview",
        "(Lz0/n;I)V",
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


# direct methods
.method public static final AutoSizeText-Xh_q3k0(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JLz0/n;II)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v9, p9

    .line 6
    .line 7
    const-string v0, "text"

    .line 8
    .line 9
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "baseStyle"

    .line 13
    .line 14
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, -0x66f0d042

    .line 18
    .line 19
    .line 20
    move-object/from16 v3, p8

    .line 21
    .line 22
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v10

    .line 26
    and-int/lit8 v0, p10, 0x1

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    or-int/lit8 v0, v9, 0x6

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    and-int/lit8 v0, v9, 0x6

    .line 34
    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    const/4 v0, 0x4

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v0, 0x2

    .line 46
    :goto_0
    or-int/2addr v0, v9

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move v0, v9

    .line 49
    :goto_1
    and-int/lit8 v3, p10, 0x2

    .line 50
    .line 51
    if-eqz v3, :cond_3

    .line 52
    .line 53
    or-int/lit8 v0, v0, 0x30

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_3
    and-int/lit8 v3, v9, 0x30

    .line 57
    .line 58
    if-nez v3, :cond_5

    .line 59
    .line 60
    invoke-virtual {v10, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_4

    .line 65
    .line 66
    const/16 v3, 0x20

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_4
    const/16 v3, 0x10

    .line 70
    .line 71
    :goto_2
    or-int/2addr v0, v3

    .line 72
    :cond_5
    :goto_3
    and-int/lit8 v3, p10, 0x4

    .line 73
    .line 74
    if-eqz v3, :cond_7

    .line 75
    .line 76
    or-int/lit16 v0, v0, 0x180

    .line 77
    .line 78
    :cond_6
    move/from16 v3, p2

    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_7
    and-int/lit16 v3, v9, 0x180

    .line 82
    .line 83
    if-nez v3, :cond_6

    .line 84
    .line 85
    move/from16 v3, p2

    .line 86
    .line 87
    invoke-virtual {v10, v3}, Lz0/q;->d(F)Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-eqz v4, :cond_8

    .line 92
    .line 93
    const/16 v4, 0x100

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_8
    const/16 v4, 0x80

    .line 97
    .line 98
    :goto_4
    or-int/2addr v0, v4

    .line 99
    :goto_5
    and-int/lit8 v4, p10, 0x8

    .line 100
    .line 101
    if-eqz v4, :cond_a

    .line 102
    .line 103
    or-int/lit16 v0, v0, 0xc00

    .line 104
    .line 105
    :cond_9
    move/from16 v4, p3

    .line 106
    .line 107
    goto :goto_7

    .line 108
    :cond_a
    and-int/lit16 v4, v9, 0xc00

    .line 109
    .line 110
    if-nez v4, :cond_9

    .line 111
    .line 112
    move/from16 v4, p3

    .line 113
    .line 114
    invoke-virtual {v10, v4}, Lz0/q;->e(I)Z

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-eqz v5, :cond_b

    .line 119
    .line 120
    const/16 v5, 0x800

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_b
    const/16 v5, 0x400

    .line 124
    .line 125
    :goto_6
    or-int/2addr v0, v5

    .line 126
    :goto_7
    and-int/lit8 v5, p10, 0x10

    .line 127
    .line 128
    if-eqz v5, :cond_d

    .line 129
    .line 130
    or-int/lit16 v0, v0, 0x6000

    .line 131
    .line 132
    :cond_c
    move-object/from16 v6, p4

    .line 133
    .line 134
    goto :goto_9

    .line 135
    :cond_d
    and-int/lit16 v6, v9, 0x6000

    .line 136
    .line 137
    if-nez v6, :cond_c

    .line 138
    .line 139
    move-object/from16 v6, p4

    .line 140
    .line 141
    invoke-virtual {v10, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    if-eqz v7, :cond_e

    .line 146
    .line 147
    const/16 v7, 0x4000

    .line 148
    .line 149
    goto :goto_8

    .line 150
    :cond_e
    const/16 v7, 0x2000

    .line 151
    .line 152
    :goto_8
    or-int/2addr v0, v7

    .line 153
    :goto_9
    and-int/lit8 v7, p10, 0x20

    .line 154
    .line 155
    const/high16 v8, 0x30000

    .line 156
    .line 157
    if-eqz v7, :cond_10

    .line 158
    .line 159
    or-int/2addr v0, v8

    .line 160
    :cond_f
    move-object/from16 v8, p5

    .line 161
    .line 162
    goto :goto_b

    .line 163
    :cond_10
    and-int/2addr v8, v9

    .line 164
    if-nez v8, :cond_f

    .line 165
    .line 166
    move-object/from16 v8, p5

    .line 167
    .line 168
    invoke-virtual {v10, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v11

    .line 172
    if-eqz v11, :cond_11

    .line 173
    .line 174
    const/high16 v11, 0x20000

    .line 175
    .line 176
    goto :goto_a

    .line 177
    :cond_11
    const/high16 v11, 0x10000

    .line 178
    .line 179
    :goto_a
    or-int/2addr v0, v11

    .line 180
    :goto_b
    and-int/lit8 v11, p10, 0x40

    .line 181
    .line 182
    const/high16 v12, 0x180000

    .line 183
    .line 184
    if-eqz v11, :cond_13

    .line 185
    .line 186
    or-int/2addr v0, v12

    .line 187
    :cond_12
    move-wide/from16 v12, p6

    .line 188
    .line 189
    :goto_c
    move v14, v0

    .line 190
    goto :goto_e

    .line 191
    :cond_13
    and-int/2addr v12, v9

    .line 192
    if-nez v12, :cond_12

    .line 193
    .line 194
    move-wide/from16 v12, p6

    .line 195
    .line 196
    invoke-virtual {v10, v12, v13}, Lz0/q;->f(J)Z

    .line 197
    .line 198
    .line 199
    move-result v14

    .line 200
    if-eqz v14, :cond_14

    .line 201
    .line 202
    const/high16 v14, 0x100000

    .line 203
    .line 204
    goto :goto_d

    .line 205
    :cond_14
    const/high16 v14, 0x80000

    .line 206
    .line 207
    :goto_d
    or-int/2addr v0, v14

    .line 208
    goto :goto_c

    .line 209
    :goto_e
    const v0, 0x92493

    .line 210
    .line 211
    .line 212
    and-int/2addr v0, v14

    .line 213
    const v15, 0x92492

    .line 214
    .line 215
    .line 216
    if-ne v0, v15, :cond_16

    .line 217
    .line 218
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-nez v0, :cond_15

    .line 223
    .line 224
    goto :goto_10

    .line 225
    :cond_15
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 226
    .line 227
    .line 228
    move-object v5, v6

    .line 229
    move-object v4, v10

    .line 230
    :goto_f
    move-object v6, v8

    .line 231
    move-wide v7, v12

    .line 232
    goto :goto_13

    .line 233
    :cond_16
    :goto_10
    if-eqz v5, :cond_17

    .line 234
    .line 235
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 236
    .line 237
    move-object v5, v0

    .line 238
    goto :goto_11

    .line 239
    :cond_17
    move-object v5, v6

    .line 240
    :goto_11
    if-eqz v7, :cond_18

    .line 241
    .line 242
    const/4 v0, 0x0

    .line 243
    move-object v8, v0

    .line 244
    :cond_18
    if-eqz v11, :cond_19

    .line 245
    .line 246
    sget-wide v6, LV0/y;->i:J

    .line 247
    .line 248
    goto :goto_12

    .line 249
    :cond_19
    move-wide v6, v12

    .line 250
    :goto_12
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;

    .line 251
    .line 252
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;-><init>(Ljava/lang/String;Lz1/X;FILO0/i;JLK1/h;)V

    .line 253
    .line 254
    .line 255
    move-wide v12, v6

    .line 256
    const v1, 0x7eeb8514

    .line 257
    .line 258
    .line 259
    const/4 v2, 0x1

    .line 260
    invoke-static {v1, v2, v0, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    shr-int/lit8 v0, v14, 0xc

    .line 265
    .line 266
    and-int/lit8 v0, v0, 0xe

    .line 267
    .line 268
    or-int/lit16 v0, v0, 0xc00

    .line 269
    .line 270
    const/4 v6, 0x6

    .line 271
    const/4 v2, 0x0

    .line 272
    move-object v1, v5

    .line 273
    move-object v4, v10

    .line 274
    move v5, v0

    .line 275
    invoke-static/range {v1 .. v6}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 276
    .line 277
    .line 278
    move-object v5, v1

    .line 279
    goto :goto_f

    .line 280
    :goto_13
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 281
    .line 282
    .line 283
    move-result-object v11

    .line 284
    if-eqz v11, :cond_1a

    .line 285
    .line 286
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/o;

    .line 287
    .line 288
    move-object/from16 v1, p0

    .line 289
    .line 290
    move-object/from16 v2, p1

    .line 291
    .line 292
    move/from16 v3, p2

    .line 293
    .line 294
    move/from16 v4, p3

    .line 295
    .line 296
    move/from16 v10, p10

    .line 297
    .line 298
    invoke-direct/range {v0 .. v10}, Lcom/apple/mediaservices/amsuikit/ui/components/o;-><init>(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JII)V

    .line 299
    .line 300
    .line 301
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 302
    .line 303
    :cond_1a
    return-void
.end method

.method private static final AutoSizeTextPreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x7013cb80

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt;->getLambda$-983237316$AMSUIKit_release()Loi/p;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/high16 v10, 0xc00000

    .line 35
    .line 36
    const/16 v11, 0x7f

    .line 37
    .line 38
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/p;

    .line 48
    .line 49
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/p;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method private static final AutoSizeTextPreview$lambda$1(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt;->AutoSizeTextPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final AutoSizeText_Xh_q3k0$lambda$0(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JIILz0/n;I)Lkotlin/Unit;
    .locals 12

    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 12
    .line 13
    move-object/from16 v6, p5

    .line 14
    .line 15
    move-wide/from16 v7, p6

    .line 16
    .line 17
    move/from16 v11, p9

    .line 18
    .line 19
    move-object/from16 v9, p10

    .line 20
    .line 21
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt;->AutoSizeText-Xh_q3k0(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JLz0/n;II)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method

.method public static synthetic a(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt;->AutoSizeTextPreview$lambda$1(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JIILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p11}, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt;->AutoSizeText_Xh_q3k0$lambda$0(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JIILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
