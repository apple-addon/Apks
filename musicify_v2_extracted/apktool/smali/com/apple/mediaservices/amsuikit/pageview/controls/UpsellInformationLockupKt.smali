.class public final Lcom/apple/mediaservices/amsuikit/pageview/controls/UpsellInformationLockupKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0007\n\u0002\u0008\u0003\u001a%\u0010\u0008\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003H\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u000f\u0010\t\u001a\u00020\u0005H\u0003\u00a2\u0006\u0004\u0008\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0005H\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\n\"\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "LS/A;",
        "",
        "text",
        "LK1/h;",
        "textAlign",
        "",
        "UpsellInformationLockupTitle-8iNrtrE",
        "(LS/A;Ljava/lang/String;ILz0/n;II)V",
        "UpsellInformationLockupTitle",
        "UpsellInformationLockupTitlePreview",
        "(Lz0/n;I)V",
        "UpsellInformationLockupLongTitlePreview",
        "",
        "LONG_TITLE_FONT_SCALE",
        "F",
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
.field private static final LONG_TITLE_FONT_SCALE:F = 0.77f


# direct methods
.method private static final UpsellInformationLockupLongTitlePreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x3b4c5c9a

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
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$UpsellInformationLockupKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$UpsellInformationLockupKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$UpsellInformationLockupKt;->getLambda$-1644546006$AMSUIKit_release()Loi/p;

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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/controls/j;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-direct {v0, p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/controls/j;-><init>(II)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method private static final UpsellInformationLockupLongTitlePreview$lambda$2(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/UpsellInformationLockupKt;->UpsellInformationLockupLongTitlePreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final UpsellInformationLockupTitle-8iNrtrE(LS/A;Ljava/lang/String;ILz0/n;II)V
    .locals 32

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v11, p4

    .line 4
    .line 5
    const-string v1, "$this$UpsellInformationLockupTitle"

    .line 6
    .line 7
    move-object/from16 v12, p0

    .line 8
    .line 9
    invoke-static {v12, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "text"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v1, -0x67a3a16b

    .line 18
    .line 19
    .line 20
    move-object/from16 v2, p3

    .line 21
    .line 22
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    and-int/lit8 v1, p5, 0x1

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    or-int/lit8 v1, v11, 0x30

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    and-int/lit8 v1, v11, 0x30

    .line 34
    .line 35
    if-nez v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {v8, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    const/16 v1, 0x20

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/16 v1, 0x10

    .line 47
    .line 48
    :goto_0
    or-int/2addr v1, v11

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move v1, v11

    .line 51
    :goto_1
    and-int/lit16 v2, v11, 0x180

    .line 52
    .line 53
    if-nez v2, :cond_5

    .line 54
    .line 55
    and-int/lit8 v2, p5, 0x2

    .line 56
    .line 57
    if-nez v2, :cond_3

    .line 58
    .line 59
    move/from16 v2, p2

    .line 60
    .line 61
    invoke-virtual {v8, v2}, Lz0/q;->e(I)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_4

    .line 66
    .line 67
    const/16 v3, 0x100

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    move/from16 v2, p2

    .line 71
    .line 72
    :cond_4
    const/16 v3, 0x80

    .line 73
    .line 74
    :goto_2
    or-int/2addr v1, v3

    .line 75
    goto :goto_3

    .line 76
    :cond_5
    move/from16 v2, p2

    .line 77
    .line 78
    :goto_3
    and-int/lit16 v3, v1, 0x91

    .line 79
    .line 80
    const/16 v4, 0x90

    .line 81
    .line 82
    if-ne v3, v4, :cond_7

    .line 83
    .line 84
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-nez v3, :cond_6

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_6
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 92
    .line 93
    .line 94
    move v3, v2

    .line 95
    goto/16 :goto_7

    .line 96
    .line 97
    :cond_7
    :goto_4
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 98
    .line 99
    .line 100
    and-int/lit8 v3, v11, 0x1

    .line 101
    .line 102
    const/4 v4, 0x3

    .line 103
    if-eqz v3, :cond_a

    .line 104
    .line 105
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-eqz v3, :cond_8

    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_8
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 113
    .line 114
    .line 115
    and-int/lit8 v3, p5, 0x2

    .line 116
    .line 117
    if-eqz v3, :cond_9

    .line 118
    .line 119
    and-int/lit16 v1, v1, -0x381

    .line 120
    .line 121
    :cond_9
    move/from16 v23, v2

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_a
    :goto_5
    and-int/lit8 v3, p5, 0x2

    .line 125
    .line 126
    if-eqz v3, :cond_9

    .line 127
    .line 128
    and-int/lit16 v1, v1, -0x381

    .line 129
    .line 130
    move/from16 v23, v4

    .line 131
    .line 132
    :goto_6
    invoke-virtual {v8}, Lz0/q;->Z()V

    .line 133
    .line 134
    .line 135
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 136
    .line 137
    const/16 v3, 0x1d

    .line 138
    .line 139
    int-to-float v3, v3

    .line 140
    invoke-static {v2, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-static {v3, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 145
    .line 146
    .line 147
    sget-object v3, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 148
    .line 149
    const/4 v5, 0x6

    .line 150
    invoke-virtual {v3, v8, v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getTitle1Emph()Lz1/X;

    .line 155
    .line 156
    .line 157
    move-result-object v13

    .line 158
    const/16 v27, 0x0

    .line 159
    .line 160
    const/16 v28, 0x0

    .line 161
    .line 162
    const-wide/16 v14, 0x0

    .line 163
    .line 164
    const-wide/16 v16, 0x0

    .line 165
    .line 166
    const/16 v18, 0x0

    .line 167
    .line 168
    const/16 v19, 0x0

    .line 169
    .line 170
    const-wide/16 v20, 0x0

    .line 171
    .line 172
    const/16 v22, 0x0

    .line 173
    .line 174
    const-wide/16 v24, 0x0

    .line 175
    .line 176
    const/16 v26, 0x0

    .line 177
    .line 178
    const v29, 0xff7fff

    .line 179
    .line 180
    .line 181
    invoke-static/range {v13 .. v29}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    const/high16 v7, 0x3f800000    # 1.0f

    .line 186
    .line 187
    invoke-static {v2, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 188
    .line 189
    .line 190
    move-result-object v7

    .line 191
    invoke-virtual {v3, v8, v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelPrimary-0d7_KjU()J

    .line 200
    .line 201
    .line 202
    move-result-wide v9

    .line 203
    shr-int/2addr v1, v4

    .line 204
    and-int/lit8 v1, v1, 0xe

    .line 205
    .line 206
    or-int/lit16 v1, v1, 0x6d80

    .line 207
    .line 208
    const/4 v3, 0x2

    .line 209
    const/4 v5, 0x0

    .line 210
    move-object v4, v2

    .line 211
    const v2, 0x3f451eb8    # 0.77f

    .line 212
    .line 213
    .line 214
    move v13, v1

    .line 215
    move-object v1, v6

    .line 216
    move-wide/from16 v30, v9

    .line 217
    .line 218
    move-object v9, v4

    .line 219
    move-object v4, v7

    .line 220
    move-wide/from16 v6, v30

    .line 221
    .line 222
    const/16 v10, 0x20

    .line 223
    .line 224
    move/from16 v30, v13

    .line 225
    .line 226
    move-object v13, v9

    .line 227
    move/from16 v9, v30

    .line 228
    .line 229
    invoke-static/range {v0 .. v10}, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt;->AutoSizeText-Xh_q3k0(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JLz0/n;II)V

    .line 230
    .line 231
    .line 232
    const/16 v0, 0xf

    .line 233
    .line 234
    int-to-float v0, v0

    .line 235
    invoke-static {v13, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    invoke-static {v0, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 240
    .line 241
    .line 242
    move/from16 v3, v23

    .line 243
    .line 244
    :goto_7
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    if-eqz v6, :cond_b

    .line 249
    .line 250
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/controls/i;

    .line 251
    .line 252
    move-object/from16 v2, p1

    .line 253
    .line 254
    move/from16 v5, p5

    .line 255
    .line 256
    move v4, v11

    .line 257
    move-object v1, v12

    .line 258
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/controls/i;-><init>(LS/A;Ljava/lang/String;III)V

    .line 259
    .line 260
    .line 261
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 262
    .line 263
    :cond_b
    return-void
.end method

.method private static final UpsellInformationLockupTitlePreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x67b77b02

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
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$UpsellInformationLockupKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$UpsellInformationLockupKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$UpsellInformationLockupKt;->getLambda$-403762746$AMSUIKit_release()Loi/p;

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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/controls/k;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-direct {v0, p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/controls/k;-><init>(II)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method private static final UpsellInformationLockupTitlePreview$lambda$1(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/UpsellInformationLockupKt;->UpsellInformationLockupTitlePreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final UpsellInformationLockupTitle_8iNrtrE$lambda$0(LS/A;Ljava/lang/String;IIILz0/n;I)Lkotlin/Unit;
    .locals 6

    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    invoke-static {p3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/controls/UpsellInformationLockupKt;->UpsellInformationLockupTitle-8iNrtrE(LS/A;Ljava/lang/String;ILz0/n;II)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method public static synthetic a(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/controls/UpsellInformationLockupKt;->UpsellInformationLockupTitlePreview$lambda$1(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/controls/UpsellInformationLockupKt;->UpsellInformationLockupLongTitlePreview$lambda$2(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(LS/A;Ljava/lang/String;IIILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/controls/UpsellInformationLockupKt;->UpsellInformationLockupTitle_8iNrtrE$lambda$0(LS/A;Ljava/lang/String;IIILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
