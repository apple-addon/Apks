.class public final Lcom/auris/audioplayer/widgetpackcommon/Widget4x4Provider;
.super Lcom/auris/audioplayer/widgetpackcommon/В;
.source "_"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "RtlHardcoded"
    }
.end annotation


# static fields
.field public static final c:Lׅ/py;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/py;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-direct {v0, v2, v1}, Lׅ/py;-><init>(IZ)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/auris/audioplayer/widgetpackcommon/Widget4x4Provider;->c:Lׅ/py;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/widgetpackcommon/В;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x19

    .line 5
    .line 6
    iput v0, p0, Lcom/auris/audioplayer/widgetpackcommon/В;->y:I

    .line 7
    .line 8
    return-void
.end method

.method public static k(ZLׅ/da2;Landroid/widget/RemoteViews;)V
    .locals 3

    .line 1
    const-string v0, "setBackgroundResource"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const v2, 0x7f0d0338

    .line 5
    .line 6
    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    sget-boolean p0, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p2, v2, v1}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 14
    .line 15
    .line 16
    const p0, 0x7f0205d2

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, v2, v0, p0}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    iget p0, p1, Lׅ/da2;->o:I

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    invoke-static {p0, p1}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    int-to-float p0, p0

    .line 30
    invoke-virtual {p2, v2, p0, p1}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    invoke-virtual {p2, v2, v0, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    iget p0, p1, Lׅ/da2;->o:I

    .line 38
    .line 39
    invoke-static {p0}, Lcom/auris/audioplayer/widgetpackcommon/В;->H(I)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    invoke-virtual {p2, v2, p0}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    const p0, 0x7f0205eb

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, v2, p0}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, v2, v0, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public final A(Lׅ/da2;)Z
    .locals 2

    .line 1
    iget p1, p1, Lׅ/da2;->X:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq p1, v1, :cond_1

    .line 14
    .line 15
    sget-boolean v1, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x5

    .line 20
    if-eq p1, v1, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x6

    .line 23
    if-ne p1, v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return p1

    .line 28
    :cond_1
    :goto_0
    return v0
.end method

.method public final C(Lׅ/da2;)I
    .locals 0

    .line 1
    const p1, 0x7f040236

    .line 2
    .line 3
    .line 4
    return p1
.end method

.method public final K(Lׅ/ga2;Lׅ/da2;)I
    .locals 2

    .line 1
    iget v0, p2, Lׅ/da2;->A:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x1000

    .line 4
    .line 5
    if-eqz v0, :cond_0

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
    invoke-static {p1, p2}, Lcom/auris/audioplayer/widgetpackcommon/В;->h(Lׅ/ga2;Lׅ/da2;)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const p2, 0x7f04023a

    .line 19
    .line 20
    .line 21
    const v0, 0x7f04023c

    .line 22
    .line 23
    .line 24
    const v1, 0x7f04023b

    .line 25
    .line 26
    .line 27
    invoke-static {p1, v1, p2, v0}, Lcom/auris/audioplayer/widgetpackcommon/В;->b(Lׅ/ga2;III)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1

    .line 32
    :cond_1
    const p1, 0x7f04023d

    .line 33
    .line 34
    .line 35
    return p1

    .line 36
    :cond_2
    if-eqz v0, :cond_3

    .line 37
    .line 38
    const p1, 0x7f040238

    .line 39
    .line 40
    .line 41
    return p1

    .line 42
    :cond_3
    const p1, 0x7f040237

    .line 43
    .line 44
    .line 45
    return p1
.end method

.method public final c()Lׅ/da2;
    .locals 1

    .line 1
    new-instance v0, Lׅ/ba2;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/da2;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final d(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;)V
    .locals 0

    .line 1
    iget p1, p3, Lׅ/da2;->A:I

    .line 2
    .line 3
    and-int/lit8 p1, p1, 0x10

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 p1, 0x8

    .line 10
    .line 11
    :goto_0
    const p2, 0x7f0d04f0

    .line 12
    .line 13
    .line 14
    invoke-virtual {p4, p2, p1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 15
    .line 16
    .line 17
    iget p1, p3, Lׅ/da2;->A:I

    .line 18
    .line 19
    and-int/lit16 p1, p1, 0x200

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const p1, 0x7f020602

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const p1, 0x7f020677

    .line 28
    .line 29
    .line 30
    :goto_1
    const-string p3, "setBackgroundResource"

    .line 31
    .line 32
    invoke-virtual {p4, p2, p3, p1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final f(Lׅ/da2;Landroid/widget/RemoteViews;)V
    .locals 2

    .line 1
    iget p1, p1, Lׅ/da2;->a:I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x2

    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    const/4 p1, 0x3

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 p1, 0x5

    .line 16
    goto :goto_0

    .line 17
    :cond_2
    const/16 p1, 0x11

    .line 18
    .line 19
    :goto_0
    or-int/lit8 p1, p1, 0x10

    .line 20
    .line 21
    const v0, 0x7f0d033b

    .line 22
    .line 23
    .line 24
    const-string v1, "setGravity"

    .line 25
    .line 26
    invoke-virtual {p2, v0, v1, p1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    const v0, 0x7f0d0348

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v0, v1, p1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final g(Landroid/content/Context;Lׅ/da2;Landroid/widget/RemoteViews;)I
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v8

    .line 11
    invoke-virtual {v8}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 12
    .line 13
    .line 14
    move-result-object v9

    .line 15
    move-object v10, v1

    .line 16
    check-cast v10, Lׅ/ba2;

    .line 17
    .line 18
    iget v3, v1, Lׅ/da2;->x:I

    .line 19
    .line 20
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-lez v3, :cond_0

    .line 25
    .line 26
    const/high16 v3, 0x40800000    # 4.0f

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v3, 0x0

    .line 30
    :goto_0
    iget v4, v10, Lׅ/da2;->c:F

    .line 31
    .line 32
    invoke-virtual {v8}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    iget v5, v5, Landroid/util/DisplayMetrics;->density:F

    .line 37
    .line 38
    mul-float v4, v4, v5

    .line 39
    .line 40
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    sget-boolean v15, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 45
    .line 46
    if-nez v15, :cond_1

    .line 47
    .line 48
    iget v5, v1, Lׅ/da2;->р:I

    .line 49
    .line 50
    if-lez v5, :cond_1

    .line 51
    .line 52
    iget v5, v1, Lׅ/da2;->X:I

    .line 53
    .line 54
    if-eqz v5, :cond_1

    .line 55
    .line 56
    const/4 v5, 0x1

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 v5, 0x0

    .line 59
    :goto_1
    xor-int/lit8 v6, v5, 0x1

    .line 60
    .line 61
    const/16 v7, 0x8

    .line 62
    .line 63
    const/high16 p1, 0x40800000    # 4.0f

    .line 64
    .line 65
    const v11, 0x7f0d034e

    .line 66
    .line 67
    .line 68
    const v12, 0x7f0d034d

    .line 69
    .line 70
    .line 71
    const v13, 0x7f0d034c

    .line 72
    .line 73
    .line 74
    const v14, 0x7f0d033a

    .line 75
    .line 76
    .line 77
    if-nez v5, :cond_2

    .line 78
    .line 79
    invoke-virtual {v2, v14, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, v13, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v12, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v11, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 89
    .line 90
    .line 91
    :cond_2
    iget v7, v1, Lׅ/da2;->X:I

    .line 92
    .line 93
    const/4 v11, 0x3

    .line 94
    const/high16 v20, 0x41000000    # 8.0f

    .line 95
    .line 96
    const/4 v13, 0x2

    .line 97
    const-string v14, "setBackgroundResource"

    .line 98
    .line 99
    const v23, 0x7f0d0349

    .line 100
    .line 101
    .line 102
    const v24, 0x7f0d0336

    .line 103
    .line 104
    .line 105
    if-eqz v7, :cond_15

    .line 106
    .line 107
    const-string v12, "setAlpha"

    .line 108
    .line 109
    if-eq v7, v13, :cond_12

    .line 110
    .line 111
    if-eq v7, v11, :cond_f

    .line 112
    .line 113
    const/4 v11, 0x4

    .line 114
    if-eq v7, v11, :cond_b

    .line 115
    .line 116
    const/4 v13, 0x5

    .line 117
    if-eq v7, v13, :cond_8

    .line 118
    .line 119
    const/4 v13, 0x6

    .line 120
    if-eq v7, v13, :cond_5

    .line 121
    .line 122
    invoke-static {v6, v1, v2}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x4Provider;->k(ZLׅ/da2;Landroid/widget/RemoteViews;)V

    .line 123
    .line 124
    .line 125
    if-nez v5, :cond_3

    .line 126
    .line 127
    add-float v3, v3, v20

    .line 128
    .line 129
    move v6, v15

    .line 130
    goto :goto_2

    .line 131
    :cond_3
    const/4 v6, 0x0

    .line 132
    :goto_2
    if-eqz v5, :cond_4

    .line 133
    .line 134
    const v5, 0x7f0d034d

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2, v5, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 138
    .line 139
    .line 140
    const v5, 0x7f0d033a

    .line 141
    .line 142
    .line 143
    const/4 v7, 0x0

    .line 144
    invoke-virtual {v2, v5, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 145
    .line 146
    .line 147
    const v11, 0x7f0d034c

    .line 148
    .line 149
    .line 150
    invoke-virtual {v2, v11, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 151
    .line 152
    .line 153
    iget v7, v1, Lׅ/da2;->р:I

    .line 154
    .line 155
    invoke-virtual {v2, v5, v12, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 156
    .line 157
    .line 158
    iget v5, v1, Lׅ/da2;->р:I

    .line 159
    .line 160
    invoke-virtual {v2, v11, v12, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 161
    .line 162
    .line 163
    :cond_4
    move v11, v3

    .line 164
    const v3, 0x7f0d0349

    .line 165
    .line 166
    .line 167
    const/4 v5, 0x1

    .line 168
    const/4 v7, 0x0

    .line 169
    :goto_3
    const/4 v12, 0x0

    .line 170
    const/4 v13, 0x0

    .line 171
    const/16 v19, 0x1

    .line 172
    .line 173
    const/16 v21, 0x1

    .line 174
    .line 175
    :goto_4
    const v23, 0x7f0d0336

    .line 176
    .line 177
    .line 178
    goto/16 :goto_c

    .line 179
    .line 180
    :cond_5
    const v6, 0x7f0205f5

    .line 181
    .line 182
    .line 183
    if-eqz v15, :cond_6

    .line 184
    .line 185
    iget v7, v1, Lׅ/da2;->o:I

    .line 186
    .line 187
    const/4 v11, 0x1

    .line 188
    invoke-static {v7, v11}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 189
    .line 190
    .line 191
    move-result v7

    .line 192
    int-to-float v7, v7

    .line 193
    const v13, 0x7f0d0338

    .line 194
    .line 195
    .line 196
    invoke-virtual {v2, v13, v7, v11}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v2, v13, v14, v6}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 200
    .line 201
    .line 202
    const/4 v7, 0x0

    .line 203
    invoke-virtual {v2, v13, v7}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 204
    .line 205
    .line 206
    const/4 v6, 0x1

    .line 207
    const/4 v11, 0x1

    .line 208
    goto :goto_5

    .line 209
    :cond_6
    const/4 v7, 0x0

    .line 210
    const v13, 0x7f0d0338

    .line 211
    .line 212
    .line 213
    invoke-virtual {v2, v13, v6}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v2, v13, v14, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 217
    .line 218
    .line 219
    const/4 v6, 0x0

    .line 220
    const/4 v11, 0x0

    .line 221
    :goto_5
    if-eqz v5, :cond_7

    .line 222
    .line 223
    const v5, 0x7f0d033a

    .line 224
    .line 225
    .line 226
    const/4 v13, 0x4

    .line 227
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 228
    .line 229
    .line 230
    const v5, 0x7f0d034d

    .line 231
    .line 232
    .line 233
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 234
    .line 235
    .line 236
    const v5, 0x7f0d034e

    .line 237
    .line 238
    .line 239
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 240
    .line 241
    .line 242
    const v5, 0x7f0d034c

    .line 243
    .line 244
    .line 245
    invoke-virtual {v2, v5, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 246
    .line 247
    .line 248
    iget v7, v1, Lׅ/da2;->р:I

    .line 249
    .line 250
    invoke-virtual {v2, v5, v12, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 251
    .line 252
    .line 253
    :cond_7
    move/from16 v21, v11

    .line 254
    .line 255
    const/4 v5, 0x1

    .line 256
    const/4 v7, 0x0

    .line 257
    const/4 v12, 0x0

    .line 258
    const/4 v13, 0x0

    .line 259
    const/16 v19, 0x1

    .line 260
    .line 261
    const v23, 0x7f0d0336

    .line 262
    .line 263
    .line 264
    move v11, v3

    .line 265
    const v3, 0x7f0d0349

    .line 266
    .line 267
    .line 268
    goto/16 :goto_c

    .line 269
    .line 270
    :cond_8
    const v6, 0x7f0205ec

    .line 271
    .line 272
    .line 273
    if-eqz v15, :cond_9

    .line 274
    .line 275
    iget v7, v1, Lׅ/da2;->o:I

    .line 276
    .line 277
    const/4 v11, 0x1

    .line 278
    invoke-static {v7, v11}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 279
    .line 280
    .line 281
    move-result v7

    .line 282
    int-to-float v7, v7

    .line 283
    const v13, 0x7f0d0338

    .line 284
    .line 285
    .line 286
    invoke-virtual {v2, v13, v7, v11}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v2, v13, v14, v6}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 290
    .line 291
    .line 292
    const/4 v7, 0x0

    .line 293
    invoke-virtual {v2, v13, v7}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 294
    .line 295
    .line 296
    const/4 v6, 0x1

    .line 297
    const/4 v11, 0x1

    .line 298
    goto :goto_6

    .line 299
    :cond_9
    const/4 v7, 0x0

    .line 300
    const v13, 0x7f0d0338

    .line 301
    .line 302
    .line 303
    invoke-virtual {v2, v13, v14, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v2, v13, v6}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 307
    .line 308
    .line 309
    const/4 v6, 0x0

    .line 310
    const/4 v11, 0x0

    .line 311
    :goto_6
    if-eqz v5, :cond_a

    .line 312
    .line 313
    const v5, 0x7f0d034c

    .line 314
    .line 315
    .line 316
    const/4 v13, 0x4

    .line 317
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 318
    .line 319
    .line 320
    const v5, 0x7f0d034d

    .line 321
    .line 322
    .line 323
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 324
    .line 325
    .line 326
    const v5, 0x7f0d034e

    .line 327
    .line 328
    .line 329
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 330
    .line 331
    .line 332
    const v5, 0x7f0d033a

    .line 333
    .line 334
    .line 335
    invoke-virtual {v2, v5, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 336
    .line 337
    .line 338
    iget v7, v1, Lׅ/da2;->р:I

    .line 339
    .line 340
    invoke-virtual {v2, v5, v12, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 341
    .line 342
    .line 343
    :cond_a
    move v12, v4

    .line 344
    move v13, v12

    .line 345
    move/from16 v21, v11

    .line 346
    .line 347
    const/4 v4, 0x0

    .line 348
    const/4 v5, 0x1

    .line 349
    const/4 v7, 0x1

    .line 350
    const/16 v19, 0x1

    .line 351
    .line 352
    move v11, v3

    .line 353
    const v3, 0x7f0d0336

    .line 354
    .line 355
    .line 356
    goto/16 :goto_c

    .line 357
    .line 358
    :cond_b
    invoke-static {v6, v1, v2}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x4Provider;->k(ZLׅ/da2;Landroid/widget/RemoteViews;)V

    .line 359
    .line 360
    .line 361
    if-nez v5, :cond_c

    .line 362
    .line 363
    move v6, v15

    .line 364
    goto :goto_7

    .line 365
    :cond_c
    const/4 v6, 0x0

    .line 366
    :goto_7
    if-eqz v5, :cond_e

    .line 367
    .line 368
    const v5, 0x7f0d034c

    .line 369
    .line 370
    .line 371
    const/4 v13, 0x4

    .line 372
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 373
    .line 374
    .line 375
    const v5, 0x7f0d034d

    .line 376
    .line 377
    .line 378
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 379
    .line 380
    .line 381
    const v5, 0x7f0d034e

    .line 382
    .line 383
    .line 384
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 385
    .line 386
    .line 387
    const/4 v5, 0x0

    .line 388
    const v7, 0x7f0d033a

    .line 389
    .line 390
    .line 391
    invoke-virtual {v2, v7, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 392
    .line 393
    .line 394
    iget v5, v1, Lׅ/da2;->р:I

    .line 395
    .line 396
    invoke-virtual {v2, v7, v12, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 397
    .line 398
    .line 399
    const/4 v5, 0x1

    .line 400
    :cond_d
    const/4 v7, 0x1

    .line 401
    goto :goto_8

    .line 402
    :cond_e
    const/4 v5, 0x0

    .line 403
    if-eqz v15, :cond_d

    .line 404
    .line 405
    const/4 v7, 0x0

    .line 406
    :goto_8
    move v11, v7

    .line 407
    move v7, v5

    .line 408
    move v5, v11

    .line 409
    move v11, v3

    .line 410
    move v12, v4

    .line 411
    move v13, v12

    .line 412
    const v3, 0x7f0d0336

    .line 413
    .line 414
    .line 415
    const/4 v4, 0x0

    .line 416
    const/16 v19, 0x1

    .line 417
    .line 418
    const/16 v21, 0x1

    .line 419
    .line 420
    goto/16 :goto_c

    .line 421
    .line 422
    :cond_f
    const v7, 0x7f0d033a

    .line 423
    .line 424
    .line 425
    invoke-static {v6, v1, v2}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x4Provider;->k(ZLׅ/da2;Landroid/widget/RemoteViews;)V

    .line 426
    .line 427
    .line 428
    if-nez v5, :cond_10

    .line 429
    .line 430
    move v6, v15

    .line 431
    goto :goto_9

    .line 432
    :cond_10
    const/4 v6, 0x0

    .line 433
    :goto_9
    if-eqz v5, :cond_11

    .line 434
    .line 435
    const/4 v13, 0x4

    .line 436
    invoke-virtual {v2, v7, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 437
    .line 438
    .line 439
    const v5, 0x7f0d034c

    .line 440
    .line 441
    .line 442
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 443
    .line 444
    .line 445
    const v5, 0x7f0d034d

    .line 446
    .line 447
    .line 448
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 449
    .line 450
    .line 451
    const v5, 0x7f0d034e

    .line 452
    .line 453
    .line 454
    const/4 v7, 0x0

    .line 455
    invoke-virtual {v2, v5, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 456
    .line 457
    .line 458
    iget v7, v1, Lׅ/da2;->р:I

    .line 459
    .line 460
    invoke-virtual {v2, v5, v12, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 461
    .line 462
    .line 463
    :cond_11
    move v11, v3

    .line 464
    const v3, 0x7f0d0349

    .line 465
    .line 466
    .line 467
    const/4 v5, 0x1

    .line 468
    const/4 v7, 0x1

    .line 469
    goto/16 :goto_3

    .line 470
    .line 471
    :cond_12
    invoke-static {v6, v1, v2}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x4Provider;->k(ZLׅ/da2;Landroid/widget/RemoteViews;)V

    .line 472
    .line 473
    .line 474
    if-nez v5, :cond_13

    .line 475
    .line 476
    move v6, v15

    .line 477
    goto :goto_a

    .line 478
    :cond_13
    const/4 v6, 0x0

    .line 479
    :goto_a
    if-eqz v5, :cond_14

    .line 480
    .line 481
    const v5, 0x7f0d034c

    .line 482
    .line 483
    .line 484
    const/4 v13, 0x4

    .line 485
    invoke-virtual {v2, v5, v13}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 486
    .line 487
    .line 488
    const v5, 0x7f0d033a

    .line 489
    .line 490
    .line 491
    const/4 v7, 0x0

    .line 492
    invoke-virtual {v2, v5, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 493
    .line 494
    .line 495
    const v11, 0x7f0d034d

    .line 496
    .line 497
    .line 498
    invoke-virtual {v2, v11, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 499
    .line 500
    .line 501
    iget v13, v1, Lׅ/da2;->р:I

    .line 502
    .line 503
    invoke-virtual {v2, v5, v12, v13}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 504
    .line 505
    .line 506
    iget v5, v1, Lׅ/da2;->р:I

    .line 507
    .line 508
    invoke-virtual {v2, v11, v12, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 509
    .line 510
    .line 511
    goto :goto_b

    .line 512
    :cond_14
    const/4 v7, 0x0

    .line 513
    :goto_b
    move v11, v3

    .line 514
    const v3, 0x7f0d0349

    .line 515
    .line 516
    .line 517
    const/4 v5, 0x1

    .line 518
    goto/16 :goto_3

    .line 519
    .line 520
    :cond_15
    const/4 v7, 0x0

    .line 521
    const v3, 0x7f020677

    .line 522
    .line 523
    .line 524
    const v13, 0x7f0d0338

    .line 525
    .line 526
    .line 527
    invoke-virtual {v2, v13, v3}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v2, v13, v14, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 531
    .line 532
    .line 533
    const v3, 0x7f0d0349

    .line 534
    .line 535
    .line 536
    const/4 v5, 0x1

    .line 537
    const/4 v6, 0x0

    .line 538
    const/4 v7, 0x0

    .line 539
    const/4 v11, 0x0

    .line 540
    const/4 v12, 0x0

    .line 541
    const/4 v13, 0x0

    .line 542
    const/16 v19, 0x0

    .line 543
    .line 544
    const/16 v21, 0x0

    .line 545
    .line 546
    goto/16 :goto_4

    .line 547
    .line 548
    :goto_c
    invoke-virtual {v2, v3}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 549
    .line 550
    .line 551
    move/from16 v22, v4

    .line 552
    .line 553
    const/16 v4, 0x8

    .line 554
    .line 555
    invoke-virtual {v2, v3, v4}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 556
    .line 557
    .line 558
    const/16 v3, 0x2000

    .line 559
    .line 560
    invoke-virtual {v10, v3}, Lׅ/da2;->х(I)Z

    .line 561
    .line 562
    .line 563
    move-result v3

    .line 564
    if-eqz v3, :cond_16

    .line 565
    .line 566
    const v3, 0x7f0b045c

    .line 567
    .line 568
    .line 569
    invoke-virtual {v8, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 570
    .line 571
    .line 572
    move-result v3

    .line 573
    goto :goto_d

    .line 574
    :cond_16
    const/4 v3, 0x0

    .line 575
    :goto_d
    const v18, 0x3f4ccccd    # 0.8f

    .line 576
    .line 577
    .line 578
    const v4, 0x7f0b045d

    .line 579
    .line 580
    .line 581
    if-eqz v15, :cond_18

    .line 582
    .line 583
    const v24, 0x7f0b045d

    .line 584
    .line 585
    .line 586
    invoke-static {v3}, Lcom/auris/audioplayer/widgetpackcommon/В;->р(I)I

    .line 587
    .line 588
    .line 589
    move-result v4

    .line 590
    int-to-float v5, v3

    .line 591
    mul-float v5, v5, v18

    .line 592
    .line 593
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 594
    .line 595
    .line 596
    move-result v5

    .line 597
    invoke-static {v3}, Lcom/auris/audioplayer/widgetpackcommon/В;->P(I)I

    .line 598
    .line 599
    .line 600
    move-result v3

    .line 601
    add-int v7, v3, v22

    .line 602
    .line 603
    move v3, v6

    .line 604
    move v6, v4

    .line 605
    move/from16 v25, v11

    .line 606
    .line 607
    move v11, v3

    .line 608
    move/from16 v3, v23

    .line 609
    .line 610
    move/from16 v23, v12

    .line 611
    .line 612
    const v12, 0x7f0b045d

    .line 613
    .line 614
    .line 615
    invoke-virtual/range {v2 .. v7}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 616
    .line 617
    .line 618
    move/from16 v24, v3

    .line 619
    .line 620
    iget v2, v10, Lׅ/da2;->р:I

    .line 621
    .line 622
    if-lez v2, :cond_17

    .line 623
    .line 624
    invoke-virtual {v8, v12}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 625
    .line 626
    .line 627
    move-result v7

    .line 628
    goto :goto_e

    .line 629
    :cond_17
    const/4 v7, 0x0

    .line 630
    :goto_e
    invoke-static {v7}, Lcom/auris/audioplayer/widgetpackcommon/В;->р(I)I

    .line 631
    .line 632
    .line 633
    move-result v4

    .line 634
    int-to-float v2, v7

    .line 635
    mul-float v2, v2, v18

    .line 636
    .line 637
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 638
    .line 639
    .line 640
    move-result v5

    .line 641
    invoke-static {v7}, Lcom/auris/audioplayer/widgetpackcommon/В;->P(I)I

    .line 642
    .line 643
    .line 644
    move-result v7

    .line 645
    const v3, 0x7f0d0338

    .line 646
    .line 647
    .line 648
    move v6, v4

    .line 649
    move-object/from16 v2, p3

    .line 650
    .line 651
    invoke-virtual/range {v2 .. v7}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 652
    .line 653
    .line 654
    :goto_f
    const v3, 0x7f0d0338

    .line 655
    .line 656
    .line 657
    goto :goto_12

    .line 658
    :cond_18
    move/from16 v25, v11

    .line 659
    .line 660
    move/from16 v24, v23

    .line 661
    .line 662
    move v11, v6

    .line 663
    move/from16 v23, v12

    .line 664
    .line 665
    const v12, 0x7f0b045d

    .line 666
    .line 667
    .line 668
    if-eqz v21, :cond_1a

    .line 669
    .line 670
    iget v2, v10, Lׅ/da2;->р:I

    .line 671
    .line 672
    if-lez v2, :cond_1a

    .line 673
    .line 674
    const v2, 0x7f0b044b

    .line 675
    .line 676
    .line 677
    invoke-virtual {v8, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 678
    .line 679
    .line 680
    move-result v2

    .line 681
    if-nez v7, :cond_19

    .line 682
    .line 683
    move/from16 v21, v2

    .line 684
    .line 685
    const/4 v7, 0x0

    .line 686
    goto :goto_10

    .line 687
    :cond_19
    move v7, v2

    .line 688
    move/from16 v21, v7

    .line 689
    .line 690
    goto :goto_10

    .line 691
    :cond_1a
    const/4 v7, 0x0

    .line 692
    const/16 v21, 0x0

    .line 693
    .line 694
    :goto_10
    if-nez v5, :cond_1b

    .line 695
    .line 696
    const/4 v2, 0x0

    .line 697
    goto :goto_11

    .line 698
    :cond_1b
    move/from16 v2, v21

    .line 699
    .line 700
    :goto_11
    add-int v4, v22, v7

    .line 701
    .line 702
    invoke-static {v3}, Lcom/auris/audioplayer/widgetpackcommon/В;->р(I)I

    .line 703
    .line 704
    .line 705
    move-result v5

    .line 706
    add-int/2addr v5, v2

    .line 707
    int-to-float v6, v3

    .line 708
    mul-float v6, v6, v18

    .line 709
    .line 710
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 711
    .line 712
    .line 713
    move-result v6

    .line 714
    add-int/2addr v6, v2

    .line 715
    invoke-static {v3}, Lcom/auris/audioplayer/widgetpackcommon/В;->P(I)I

    .line 716
    .line 717
    .line 718
    move-result v2

    .line 719
    add-int v7, v2, v4

    .line 720
    .line 721
    move v4, v5

    .line 722
    move v5, v6

    .line 723
    move v6, v4

    .line 724
    move-object/from16 v2, p3

    .line 725
    .line 726
    move/from16 v3, v24

    .line 727
    .line 728
    invoke-virtual/range {v2 .. v7}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 729
    .line 730
    .line 731
    const v3, 0x7f0d0338

    .line 732
    .line 733
    .line 734
    const/4 v5, 0x0

    .line 735
    move/from16 v6, v21

    .line 736
    .line 737
    move/from16 v7, v21

    .line 738
    .line 739
    move/from16 v4, v21

    .line 740
    .line 741
    invoke-virtual/range {v2 .. v7}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 742
    .line 743
    .line 744
    goto :goto_f

    .line 745
    :goto_12
    invoke-static {v3, v1, v2, v11}, Lcom/auris/audioplayer/widgetpackcommon/В;->e(ILׅ/da2;Landroid/widget/RemoteViews;Z)V

    .line 746
    .line 747
    .line 748
    const-string v7, "setElevation"

    .line 749
    .line 750
    if-eqz v15, :cond_1e

    .line 751
    .line 752
    if-eqz v19, :cond_1d

    .line 753
    .line 754
    if-eqz v15, :cond_1c

    .line 755
    .line 756
    iget v1, v10, Lׅ/da2;->р:I

    .line 757
    .line 758
    if-lez v1, :cond_1c

    .line 759
    .line 760
    invoke-virtual {v0, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x4Provider;->A(Lׅ/da2;)Z

    .line 761
    .line 762
    .line 763
    move-result v1

    .line 764
    if-eqz v1, :cond_1c

    .line 765
    .line 766
    invoke-virtual {v8, v12}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 767
    .line 768
    .line 769
    move-result v1

    .line 770
    goto :goto_13

    .line 771
    :cond_1c
    const/4 v1, 0x0

    .line 772
    :goto_13
    int-to-float v3, v1

    .line 773
    const v4, 0x7f0d0338

    .line 774
    .line 775
    .line 776
    invoke-virtual {v2, v4, v7, v3}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 777
    .line 778
    .line 779
    const/4 v11, 0x0

    .line 780
    goto :goto_15

    .line 781
    :cond_1d
    const v4, 0x7f0d0338

    .line 782
    .line 783
    .line 784
    const/4 v11, 0x0

    .line 785
    invoke-virtual {v2, v4, v7, v11}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 786
    .line 787
    .line 788
    goto :goto_14

    .line 789
    :cond_1e
    const/4 v11, 0x0

    .line 790
    :goto_14
    const/4 v1, 0x0

    .line 791
    :goto_15
    iget v3, v9, Landroid/util/DisplayMetrics;->density:F

    .line 792
    .line 793
    iget v4, v10, Lׅ/da2;->С:F

    .line 794
    .line 795
    mul-float v3, v3, v4

    .line 796
    .line 797
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 798
    .line 799
    .line 800
    move-result v3

    .line 801
    invoke-static {v1}, Lcom/auris/audioplayer/widgetpackcommon/В;->р(I)I

    .line 802
    .line 803
    .line 804
    move-result v4

    .line 805
    add-int/2addr v3, v4

    .line 806
    invoke-static {v1}, Lcom/auris/audioplayer/widgetpackcommon/В;->P(I)I

    .line 807
    .line 808
    .line 809
    move-result v1

    .line 810
    add-int v6, v1, v23

    .line 811
    .line 812
    const v2, 0x7f0d0554

    .line 813
    .line 814
    .line 815
    const/4 v4, 0x0

    .line 816
    move v5, v3

    .line 817
    move-object/from16 v1, p3

    .line 818
    .line 819
    invoke-virtual/range {v1 .. v6}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 820
    .line 821
    .line 822
    iget v1, v10, Lׅ/da2;->Р:I

    .line 823
    .line 824
    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    .line 825
    .line 826
    .line 827
    move-result v1

    .line 828
    if-nez v1, :cond_1f

    .line 829
    .line 830
    const/high16 v1, 0x40c00000    # 6.0f

    .line 831
    .line 832
    goto :goto_16

    .line 833
    :cond_1f
    add-float v1, v25, p1

    .line 834
    .line 835
    :goto_16
    iget v2, v10, Lׅ/da2;->b:I

    .line 836
    .line 837
    const v3, 0x7f02061a

    .line 838
    .line 839
    .line 840
    const/4 v4, 0x1

    .line 841
    if-eq v2, v4, :cond_23

    .line 842
    .line 843
    const v5, 0x7f0205ff

    .line 844
    .line 845
    .line 846
    const/4 v6, 0x2

    .line 847
    if-eq v2, v6, :cond_22

    .line 848
    .line 849
    const/4 v6, 0x3

    .line 850
    if-eq v2, v6, :cond_21

    .line 851
    .line 852
    const/4 v6, 0x4

    .line 853
    if-eq v2, v6, :cond_20

    .line 854
    .line 855
    const/4 v1, 0x0

    .line 856
    const/4 v2, 0x0

    .line 857
    const v3, 0x7f0205ff

    .line 858
    .line 859
    .line 860
    const/4 v4, 0x0

    .line 861
    const v11, 0x7f0205ff

    .line 862
    .line 863
    .line 864
    const/16 v16, 0x0

    .line 865
    .line 866
    goto :goto_1a

    .line 867
    :cond_20
    const v2, 0x7f0b046b

    .line 868
    .line 869
    .line 870
    invoke-virtual {v8, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 871
    .line 872
    .line 873
    move-result v2

    .line 874
    goto :goto_17

    .line 875
    :cond_21
    const/4 v2, 0x0

    .line 876
    :goto_17
    const v3, 0x7f0205ff

    .line 877
    .line 878
    .line 879
    const/high16 v4, 0x41000000    # 8.0f

    .line 880
    .line 881
    const v5, 0x7f02061a

    .line 882
    .line 883
    .line 884
    :goto_18
    const v11, 0x7f0205ff

    .line 885
    .line 886
    .line 887
    :goto_19
    const/16 v16, 0x1

    .line 888
    .line 889
    goto :goto_1a

    .line 890
    :cond_22
    const v3, 0x7f0205e3

    .line 891
    .line 892
    .line 893
    const/4 v2, 0x0

    .line 894
    const v3, 0x7f0205ff

    .line 895
    .line 896
    .line 897
    const/high16 v4, 0x41000000    # 8.0f

    .line 898
    .line 899
    const v5, 0x7f0205e3

    .line 900
    .line 901
    .line 902
    goto :goto_18

    .line 903
    :cond_23
    const/4 v2, 0x0

    .line 904
    const/high16 v4, 0x41000000    # 8.0f

    .line 905
    .line 906
    const v5, 0x7f02061a

    .line 907
    .line 908
    .line 909
    const v11, 0x7f02061a

    .line 910
    .line 911
    .line 912
    goto :goto_19

    .line 913
    :goto_1a
    iget v6, v9, Landroid/util/DisplayMetrics;->density:F

    .line 914
    .line 915
    mul-float v1, v1, v6

    .line 916
    .line 917
    const/high16 v17, 0x3f000000    # 0.5f

    .line 918
    .line 919
    add-float v1, v1, v17

    .line 920
    .line 921
    float-to-int v1, v1

    .line 922
    mul-float v4, v4, v6

    .line 923
    .line 924
    add-float v4, v4, v17

    .line 925
    .line 926
    float-to-int v6, v4

    .line 927
    move v4, v2

    .line 928
    const v2, 0x7f0d0342

    .line 929
    .line 930
    .line 931
    move/from16 v17, v3

    .line 932
    .line 933
    const/4 v3, 0x0

    .line 934
    move/from16 v18, v5

    .line 935
    .line 936
    const/4 v5, 0x0

    .line 937
    move/from16 p1, v13

    .line 938
    .line 939
    move/from16 v12, v17

    .line 940
    .line 941
    move/from16 v13, v18

    .line 942
    .line 943
    move/from16 v17, v15

    .line 944
    .line 945
    move v15, v4

    .line 946
    move v4, v1

    .line 947
    move-object/from16 v1, p3

    .line 948
    .line 949
    invoke-virtual/range {v1 .. v6}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 950
    .line 951
    .line 952
    move-object v2, v1

    .line 953
    const v1, 0x7f0d0343

    .line 954
    .line 955
    .line 956
    invoke-virtual {v2, v1, v14, v11}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 957
    .line 958
    .line 959
    const v3, 0x7f0d0344

    .line 960
    .line 961
    .line 962
    invoke-virtual {v2, v3, v14, v12}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 963
    .line 964
    .line 965
    const v4, 0x7f0d02cb

    .line 966
    .line 967
    .line 968
    invoke-virtual {v2, v4, v14, v13}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 969
    .line 970
    .line 971
    const v5, 0x7f0d0345

    .line 972
    .line 973
    .line 974
    invoke-virtual {v2, v5, v14, v12}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 975
    .line 976
    .line 977
    const v6, 0x7f0d0346

    .line 978
    .line 979
    .line 980
    invoke-virtual {v2, v6, v14, v11}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 981
    .line 982
    .line 983
    if-eqz v17, :cond_25

    .line 984
    .line 985
    if-eqz v16, :cond_25

    .line 986
    .line 987
    iget v11, v10, Lׅ/da2;->e:I

    .line 988
    .line 989
    const-string v12, "setBackgroundTintList"

    .line 990
    .line 991
    if-eqz v11, :cond_24

    .line 992
    .line 993
    invoke-virtual {v2, v1, v12, v11}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 994
    .line 995
    .line 996
    iget v1, v10, Lׅ/da2;->e:I

    .line 997
    .line 998
    invoke-virtual {v2, v3, v12, v1}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 999
    .line 1000
    .line 1001
    iget v1, v10, Lׅ/da2;->e:I

    .line 1002
    .line 1003
    invoke-virtual {v2, v4, v12, v1}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 1004
    .line 1005
    .line 1006
    iget v1, v10, Lׅ/da2;->e:I

    .line 1007
    .line 1008
    invoke-virtual {v2, v5, v12, v1}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 1009
    .line 1010
    .line 1011
    iget v1, v10, Lׅ/da2;->e:I

    .line 1012
    .line 1013
    invoke-virtual {v2, v6, v12, v1}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 1014
    .line 1015
    .line 1016
    goto :goto_1b

    .line 1017
    :cond_24
    iget v11, v10, Lׅ/da2;->d:I

    .line 1018
    .line 1019
    invoke-static {v11}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v11

    .line 1023
    invoke-virtual {v2, v1, v12, v11}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 1024
    .line 1025
    .line 1026
    invoke-virtual {v2, v3, v12, v11}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 1027
    .line 1028
    .line 1029
    invoke-virtual {v2, v4, v12, v11}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 1030
    .line 1031
    .line 1032
    invoke-virtual {v2, v5, v12, v11}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 1033
    .line 1034
    .line 1035
    invoke-virtual {v2, v6, v12, v11}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 1036
    .line 1037
    .line 1038
    :cond_25
    :goto_1b
    if-eqz v17, :cond_26

    .line 1039
    .line 1040
    int-to-float v1, v15

    .line 1041
    invoke-virtual {v2, v4, v7, v1}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 1042
    .line 1043
    .line 1044
    :cond_26
    invoke-virtual {v0, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x4Provider;->A(Lׅ/da2;)Z

    .line 1045
    .line 1046
    .line 1047
    move-result v1

    .line 1048
    iget v3, v10, Lׅ/da2;->С:F

    .line 1049
    .line 1050
    add-float v3, v3, v20

    .line 1051
    .line 1052
    if-eqz v1, :cond_27

    .line 1053
    .line 1054
    iget v1, v10, Lׅ/da2;->o:I

    .line 1055
    .line 1056
    const/4 v13, 0x4

    .line 1057
    if-le v1, v13, :cond_27

    .line 1058
    .line 1059
    const/4 v7, 0x0

    .line 1060
    invoke-static {v1, v7}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 1061
    .line 1062
    .line 1063
    move-result v1

    .line 1064
    const/16 v26, 0x2

    .line 1065
    .line 1066
    div-int/lit8 v1, v1, 0x2

    .line 1067
    .line 1068
    goto :goto_1c

    .line 1069
    :cond_27
    const/4 v7, 0x0

    .line 1070
    const/4 v1, 0x0

    .line 1071
    :goto_1c
    if-eqz v17, :cond_28

    .line 1072
    .line 1073
    iget v4, v10, Lׅ/da2;->р:I

    .line 1074
    .line 1075
    if-lez v4, :cond_28

    .line 1076
    .line 1077
    invoke-virtual {v0, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x4Provider;->A(Lׅ/da2;)Z

    .line 1078
    .line 1079
    .line 1080
    move-result v4

    .line 1081
    if-eqz v4, :cond_28

    .line 1082
    .line 1083
    const v12, 0x7f0b045d

    .line 1084
    .line 1085
    .line 1086
    invoke-virtual {v8, v12}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 1087
    .line 1088
    .line 1089
    move-result v14

    .line 1090
    goto :goto_1d

    .line 1091
    :cond_28
    const/4 v14, 0x0

    .line 1092
    :goto_1d
    int-to-float v1, v1

    .line 1093
    add-float/2addr v3, v1

    .line 1094
    iget v1, v9, Landroid/util/DisplayMetrics;->density:F

    .line 1095
    .line 1096
    mul-float v3, v3, v1

    .line 1097
    .line 1098
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 1099
    .line 1100
    .line 1101
    move-result v1

    .line 1102
    invoke-static {v14}, Lcom/auris/audioplayer/widgetpackcommon/В;->р(I)I

    .line 1103
    .line 1104
    .line 1105
    move-result v3

    .line 1106
    add-int/2addr v3, v1

    .line 1107
    invoke-static {v14}, Lcom/auris/audioplayer/widgetpackcommon/В;->P(I)I

    .line 1108
    .line 1109
    .line 1110
    move-result v1

    .line 1111
    add-int v6, v1, p1

    .line 1112
    .line 1113
    const v2, 0x7f0d0335

    .line 1114
    .line 1115
    .line 1116
    const/4 v4, 0x0

    .line 1117
    move v5, v3

    .line 1118
    move-object/from16 v1, p3

    .line 1119
    .line 1120
    invoke-virtual/range {v1 .. v6}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 1121
    .line 1122
    .line 1123
    return v24
.end method

.method public final i(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;ILׅ/bg;II)Landroid/widget/RemoteViews;
    .locals 9

    .line 1
    const v8, 0x7f0d0334

    .line 2
    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move v5, p5

    .line 10
    move-object v6, p6

    .line 11
    move/from16 v7, p7

    .line 12
    .line 13
    invoke-super/range {v0 .. v8}, Lcom/auris/audioplayer/widgetpackcommon/В;->i(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;ILׅ/bg;II)Landroid/widget/RemoteViews;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget p2, p3, Lׅ/da2;->X:I

    .line 18
    .line 19
    const/4 p5, 0x7

    .line 20
    const p6, 0x7f0d02fd

    .line 21
    .line 22
    .line 23
    if-ge p2, p5, :cond_4

    .line 24
    .line 25
    const/4 p2, 0x0

    .line 26
    invoke-virtual {p4, p6, p2}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 27
    .line 28
    .line 29
    sget-boolean p5, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 30
    .line 31
    const p6, 0x7f0d01de

    .line 32
    .line 33
    .line 34
    if-eqz p5, :cond_0

    .line 35
    .line 36
    sget p5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 37
    .line 38
    const/16 v0, 0x1f

    .line 39
    .line 40
    if-lt p5, v0, :cond_0

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    iget p2, p3, Lׅ/da2;->C:I

    .line 45
    .line 46
    const/4 p3, 0x1

    .line 47
    invoke-static {p2, p3}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    int-to-float p2, p2

    .line 52
    invoke-virtual {p1, p6, p2, p3}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 53
    .line 54
    .line 55
    return-object p1

    .line 56
    :cond_0
    const/16 p5, 0x2000

    .line 57
    .line 58
    invoke-virtual {p3, p5}, Lׅ/da2;->х(I)Z

    .line 59
    .line 60
    .line 61
    move-result p5

    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    const-string v0, "setBackgroundColor"

    .line 65
    .line 66
    if-eqz p5, :cond_1

    .line 67
    .line 68
    const/4 p5, -0x1

    .line 69
    invoke-virtual {p4, p6, v0, p5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 70
    .line 71
    .line 72
    :cond_1
    iget p5, p3, Lׅ/da2;->р:I

    .line 73
    .line 74
    if-eqz p5, :cond_2

    .line 75
    .line 76
    iget p5, p3, Lׅ/da2;->X:I

    .line 77
    .line 78
    const/4 v1, 0x3

    .line 79
    if-eq p5, v1, :cond_2

    .line 80
    .line 81
    iget p2, p3, Lׅ/da2;->x:I

    .line 82
    .line 83
    invoke-virtual {p4, p6, v0, p2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 84
    .line 85
    .line 86
    return-object p1

    .line 87
    :cond_2
    invoke-virtual {p4, p6, v0, p2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    :cond_3
    return-object p1

    .line 91
    :cond_4
    const/16 p2, 0x8

    .line 92
    .line 93
    invoke-virtual {p4, p6, p2}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 94
    .line 95
    .line 96
    return-object p1
.end method

.method public final p(ILandroid/content/res/Resources;)I
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const p1, 0x7f0b043d

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :pswitch_1
    const p1, 0x7f0b043a

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :pswitch_2
    const p1, 0x7f0b0439

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :pswitch_3
    const p1, 0x7f0b0442

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :pswitch_4
    const p1, 0x7f0b0441

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    return p1

    .line 44
    :pswitch_5
    const p1, 0x7f0b0440

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    return p1

    .line 52
    :pswitch_6
    const p1, 0x7f0b043f

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    :pswitch_7
    const p1, 0x7f0b043e

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    return p1

    .line 68
    :pswitch_8
    const p1, 0x7f0b043c

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    return p1

    .line 76
    :pswitch_9
    const p1, 0x7f0b043b

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    return p1

    .line 84
    :pswitch_a
    const p1, 0x7f0b0438

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    return p1

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final y(Lׅ/da2;Landroid/widget/RemoteViews;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final Н()Ljava/lang/Class;
    .locals 1

    .line 1
    const-class v0, Lcom/auris/audioplayer/widgetpackcommon/Widget4x4Configure;

    .line 2
    .line 3
    return-object v0
.end method

.method public final О()Lׅ/py;
    .locals 1

    .line 1
    sget-object v0, Lcom/auris/audioplayer/widgetpackcommon/Widget4x4Provider;->c:Lׅ/py;

    .line 2
    .line 3
    return-object v0
.end method

.method public final с(Landroid/content/SharedPreferences$Editor;I)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auris/audioplayer/widgetpackcommon/В;->с(Landroid/content/SharedPreferences$Editor;I)V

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
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    const-string p2, "theme"

    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-interface {p1, p2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 22
    .line 23
    .line 24
    return-void
.end method
