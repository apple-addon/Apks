.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u001aY\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000cH\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;",
        "uiKitButton",
        "LO0/i;",
        "modifier",
        "",
        "subline",
        "",
        "enabled",
        "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;",
        "buttonStyle",
        "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;",
        "isLoading",
        "Lkotlin/Function0;",
        "",
        "onClick",
        "UIKitButtonControl",
        "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V",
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
.method public static final UIKitButtonControl(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;",
            "LO0/i;",
            "Ljava/lang/String;",
            "Z",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p4

    .line 4
    .line 5
    move-object/from16 v7, p6

    .line 6
    .line 7
    move/from16 v8, p8

    .line 8
    .line 9
    const-string v2, "uiKitButton"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "onClick"

    .line 15
    .line 16
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const v2, -0x2dcccf44

    .line 20
    .line 21
    .line 22
    move-object/from16 v3, p7

    .line 23
    .line 24
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v9

    .line 28
    and-int/lit8 v2, p9, 0x1

    .line 29
    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    or-int/lit8 v2, v8, 0x6

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 36
    .line 37
    if-nez v2, :cond_2

    .line 38
    .line 39
    invoke-virtual {v9, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 v2, 0x2

    .line 48
    :goto_0
    or-int/2addr v2, v8

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move v2, v8

    .line 51
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 52
    .line 53
    if-eqz v3, :cond_4

    .line 54
    .line 55
    or-int/lit8 v2, v2, 0x30

    .line 56
    .line 57
    :cond_3
    move-object/from16 v4, p1

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_4
    and-int/lit8 v4, v8, 0x30

    .line 61
    .line 62
    if-nez v4, :cond_3

    .line 63
    .line 64
    move-object/from16 v4, p1

    .line 65
    .line 66
    invoke-virtual {v9, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    if-eqz v5, :cond_5

    .line 71
    .line 72
    const/16 v5, 0x20

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_5
    const/16 v5, 0x10

    .line 76
    .line 77
    :goto_2
    or-int/2addr v2, v5

    .line 78
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 79
    .line 80
    if-eqz v5, :cond_7

    .line 81
    .line 82
    or-int/lit16 v2, v2, 0x180

    .line 83
    .line 84
    :cond_6
    move-object/from16 v6, p2

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_7
    and-int/lit16 v6, v8, 0x180

    .line 88
    .line 89
    if-nez v6, :cond_6

    .line 90
    .line 91
    move-object/from16 v6, p2

    .line 92
    .line 93
    invoke-virtual {v9, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v10

    .line 97
    if-eqz v10, :cond_8

    .line 98
    .line 99
    const/16 v10, 0x100

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_8
    const/16 v10, 0x80

    .line 103
    .line 104
    :goto_4
    or-int/2addr v2, v10

    .line 105
    :goto_5
    and-int/lit8 v10, p9, 0x8

    .line 106
    .line 107
    if-eqz v10, :cond_a

    .line 108
    .line 109
    or-int/lit16 v2, v2, 0xc00

    .line 110
    .line 111
    :cond_9
    move/from16 v11, p3

    .line 112
    .line 113
    goto :goto_7

    .line 114
    :cond_a
    and-int/lit16 v11, v8, 0xc00

    .line 115
    .line 116
    if-nez v11, :cond_9

    .line 117
    .line 118
    move/from16 v11, p3

    .line 119
    .line 120
    invoke-virtual {v9, v11}, Lz0/q;->c(Z)Z

    .line 121
    .line 122
    .line 123
    move-result v12

    .line 124
    if-eqz v12, :cond_b

    .line 125
    .line 126
    const/16 v12, 0x800

    .line 127
    .line 128
    goto :goto_6

    .line 129
    :cond_b
    const/16 v12, 0x400

    .line 130
    .line 131
    :goto_6
    or-int/2addr v2, v12

    .line 132
    :goto_7
    and-int/lit8 v12, p9, 0x10

    .line 133
    .line 134
    if-eqz v12, :cond_c

    .line 135
    .line 136
    or-int/lit16 v2, v2, 0x6000

    .line 137
    .line 138
    goto :goto_a

    .line 139
    :cond_c
    and-int/lit16 v13, v8, 0x6000

    .line 140
    .line 141
    if-nez v13, :cond_f

    .line 142
    .line 143
    const v13, 0x8000

    .line 144
    .line 145
    .line 146
    and-int/2addr v13, v8

    .line 147
    if-nez v13, :cond_d

    .line 148
    .line 149
    invoke-virtual {v9, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v13

    .line 153
    goto :goto_8

    .line 154
    :cond_d
    invoke-virtual {v9, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    :goto_8
    if-eqz v13, :cond_e

    .line 159
    .line 160
    const/16 v13, 0x4000

    .line 161
    .line 162
    goto :goto_9

    .line 163
    :cond_e
    const/16 v13, 0x2000

    .line 164
    .line 165
    :goto_9
    or-int/2addr v2, v13

    .line 166
    :cond_f
    :goto_a
    and-int/lit8 v13, p9, 0x20

    .line 167
    .line 168
    const/high16 v14, 0x30000

    .line 169
    .line 170
    if-eqz v13, :cond_10

    .line 171
    .line 172
    :goto_b
    or-int/2addr v2, v14

    .line 173
    goto :goto_d

    .line 174
    :cond_10
    and-int/2addr v14, v8

    .line 175
    if-nez v14, :cond_13

    .line 176
    .line 177
    if-nez p5, :cond_11

    .line 178
    .line 179
    const/4 v14, -0x1

    .line 180
    goto :goto_c

    .line 181
    :cond_11
    invoke-virtual/range {p5 .. p5}, Ljava/lang/Enum;->ordinal()I

    .line 182
    .line 183
    .line 184
    move-result v14

    .line 185
    :goto_c
    invoke-virtual {v9, v14}, Lz0/q;->e(I)Z

    .line 186
    .line 187
    .line 188
    move-result v14

    .line 189
    if-eqz v14, :cond_12

    .line 190
    .line 191
    const/high16 v14, 0x20000

    .line 192
    .line 193
    goto :goto_b

    .line 194
    :cond_12
    const/high16 v14, 0x10000

    .line 195
    .line 196
    goto :goto_b

    .line 197
    :cond_13
    :goto_d
    and-int/lit8 v14, p9, 0x40

    .line 198
    .line 199
    const/high16 v15, 0x180000

    .line 200
    .line 201
    if-eqz v14, :cond_15

    .line 202
    .line 203
    or-int/2addr v2, v15

    .line 204
    :cond_14
    :goto_e
    move v14, v2

    .line 205
    goto :goto_10

    .line 206
    :cond_15
    and-int v14, v8, v15

    .line 207
    .line 208
    if-nez v14, :cond_14

    .line 209
    .line 210
    invoke-virtual {v9, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v14

    .line 214
    if-eqz v14, :cond_16

    .line 215
    .line 216
    const/high16 v14, 0x100000

    .line 217
    .line 218
    goto :goto_f

    .line 219
    :cond_16
    const/high16 v14, 0x80000

    .line 220
    .line 221
    :goto_f
    or-int/2addr v2, v14

    .line 222
    goto :goto_e

    .line 223
    :goto_10
    const v2, 0x92493

    .line 224
    .line 225
    .line 226
    and-int/2addr v2, v14

    .line 227
    const v15, 0x92492

    .line 228
    .line 229
    .line 230
    if-ne v2, v15, :cond_18

    .line 231
    .line 232
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    if-nez v2, :cond_17

    .line 237
    .line 238
    goto :goto_12

    .line 239
    :cond_17
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 240
    .line 241
    .line 242
    move-object v5, v0

    .line 243
    move-object v2, v4

    .line 244
    move-object v3, v6

    .line 245
    move-object v0, v9

    .line 246
    move-object/from16 v6, p5

    .line 247
    .line 248
    :goto_11
    move v4, v11

    .line 249
    goto :goto_17

    .line 250
    :cond_18
    :goto_12
    if-eqz v3, :cond_19

    .line 251
    .line 252
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 253
    .line 254
    goto :goto_13

    .line 255
    :cond_19
    move-object v2, v4

    .line 256
    :goto_13
    if-eqz v5, :cond_1a

    .line 257
    .line 258
    const/4 v3, 0x0

    .line 259
    goto :goto_14

    .line 260
    :cond_1a
    move-object v3, v6

    .line 261
    :goto_14
    const/4 v15, 0x1

    .line 262
    if-eqz v10, :cond_1b

    .line 263
    .line 264
    move v4, v15

    .line 265
    goto :goto_15

    .line 266
    :cond_1b
    move v4, v11

    .line 267
    :goto_15
    if-eqz v12, :cond_1c

    .line 268
    .line 269
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;

    .line 270
    .line 271
    :cond_1c
    move-object v5, v0

    .line 272
    if-eqz v13, :cond_1d

    .line 273
    .line 274
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->NotLoading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 275
    .line 276
    move-object v6, v0

    .line 277
    goto :goto_16

    .line 278
    :cond_1d
    move-object/from16 v6, p5

    .line 279
    .line 280
    :goto_16
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;

    .line 281
    .line 282
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;)V

    .line 283
    .line 284
    .line 285
    move-object v7, v3

    .line 286
    move v11, v4

    .line 287
    move-object v10, v5

    .line 288
    move-object v12, v6

    .line 289
    move-object v6, v2

    .line 290
    const v1, -0x5c0f89d9

    .line 291
    .line 292
    .line 293
    invoke-static {v1, v15, v0, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    shl-int/lit8 v0, v14, 0x6

    .line 298
    .line 299
    and-int/lit16 v0, v0, 0x380

    .line 300
    .line 301
    or-int/lit8 v4, v0, 0x30

    .line 302
    .line 303
    const/4 v5, 0x1

    .line 304
    const/4 v1, 0x0

    .line 305
    move-object/from16 v0, p0

    .line 306
    .line 307
    move-object v3, v9

    .line 308
    invoke-virtual/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderFrame(LO0/i;Loi/p;Lz0/n;II)V

    .line 309
    .line 310
    .line 311
    move-object v0, v3

    .line 312
    move-object v2, v6

    .line 313
    move-object v3, v7

    .line 314
    move-object v5, v10

    .line 315
    move-object v6, v12

    .line 316
    goto :goto_11

    .line 317
    :goto_17
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 318
    .line 319
    .line 320
    move-result-object v10

    .line 321
    if-eqz v10, :cond_1e

    .line 322
    .line 323
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;

    .line 324
    .line 325
    move-object/from16 v1, p0

    .line 326
    .line 327
    move-object/from16 v7, p6

    .line 328
    .line 329
    move/from16 v9, p9

    .line 330
    .line 331
    invoke-direct/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;II)V

    .line 332
    .line 333
    .line 334
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 335
    .line 336
    :cond_1e
    return-void
.end method

.method private static final UIKitButtonControl$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 11

    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 13
    .line 14
    move-object/from16 v7, p6

    .line 15
    .line 16
    move/from16 v10, p8

    .line 17
    .line 18
    move-object/from16 v8, p9

    .line 19
    .line 20
    invoke-static/range {v1 .. v10}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt;->UIKitButtonControl(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p10}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt;->UIKitButtonControl$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
