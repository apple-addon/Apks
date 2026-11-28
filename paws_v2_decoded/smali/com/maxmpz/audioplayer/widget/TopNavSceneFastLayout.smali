.class public final Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;
.super Lׅ/x12;
.source "_"

# interfaces
.implements Lׅ/fp0;


# static fields
.field public static final synthetic R:I


# instance fields
.field public D:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

.field public E:Landroid/view/View;

.field public F:Lcom/maxmpz/audioplayer/MainActivity;

.field public G:I

.field public I:I

.field public J:I

.field public L:Lׅ/jz0;

.field public final M:Z

.field public N:Z

.field public final Q:Lׅ/X;

.field public w:Lׅ/ep0;

.field public z:Lׅ/vl0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/x12;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    new-instance p2, Lׅ/X;

    const/16 p3, 0xf

    invoke-direct {p2, p3, p0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->Q:Lׅ/X;

    const p2, 0x7f010d1e

    .line 4
    invoke-static {p1, p2}, Lcom/maxmpz/utils/AUtils;->t(Landroid/content/Context;I)Z

    move-result p1

    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->M:Z

    return-void
.end method


# virtual methods
.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->w:Lׅ/ep0;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 6
    .line 7
    iget v0, v0, Lׅ/rm1;->X:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-static {v0}, Lׅ/lz1;->X(I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 23
    :goto_1
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->F:Lcom/maxmpz/audioplayer/MainActivity;

    .line 24
    .line 25
    if-nez v3, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-static {v3}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Lcom/maxmpz/audioplayer/MainActivity;

    .line 36
    .line 37
    iput-object v3, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->F:Lcom/maxmpz/audioplayer/MainActivity;

    .line 38
    .line 39
    :cond_2
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->F:Lcom/maxmpz/audioplayer/MainActivity;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->w:Lׅ/ep0;

    .line 44
    .line 45
    iget-boolean v0, v0, Lׅ/ep0;->В:Z

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    const/4 v1, 0x0

    .line 51
    :goto_2
    invoke-virtual {v3, v1}, Lcom/maxmpz/audioplayer/MainActivity;->setDarkMainArtworkBars(Z)V

    .line 52
    .line 53
    .line 54
    :cond_4
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lׅ/x12;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->M:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v1, 0x1c

    .line 13
    .line 14
    if-lt v0, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getDisplayCutout()Landroid/view/DisplayCutout;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v1, 0x0

    .line 22
    :goto_0
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/view/DisplayCutout;->getSafeInsetTop()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    goto :goto_1

    .line 29
    :cond_2
    const/4 v1, 0x0

    .line 30
    :goto_1
    iput v1, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->J:I

    .line 31
    .line 32
    const/16 v1, 0x1e

    .line 33
    .line 34
    if-lt v0, v1, :cond_3

    .line 35
    .line 36
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    or-int/2addr v0, v1

    .line 45
    invoke-virtual {p1, v0}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Lׅ/jc;->у(Landroid/graphics/Insets;)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iput v1, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->G:I

    .line 54
    .line 55
    invoke-static {v0}, Lׅ/jc;->Н(Landroid/graphics/Insets;)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->I:I

    .line 60
    .line 61
    return-object p1

    .line 62
    :cond_3
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->G:I

    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->I:I

    .line 73
    .line 74
    return-object p1
.end method

.method public final onMeasure(II)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->M:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-super/range {p0 .. p2}, Lcom/maxmpz/widget/base/FastLayout;->onMeasure(II)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->w:Lׅ/ep0;

    .line 12
    .line 13
    if-nez v1, :cond_2

    .line 14
    .line 15
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->z:Lׅ/vl0;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    const v1, 0x7f0d0208

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lׅ/vl0;

    .line 27
    .line 28
    iput-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->z:Lׅ/vl0;

    .line 29
    .line 30
    :cond_1
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->z:Lׅ/vl0;

    .line 31
    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    iget-object v1, v1, Lׅ/vl0;->T:Lׅ/nk0;

    .line 35
    .line 36
    iget-boolean v2, v1, Lׅ/nk0;->p:Z

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    new-instance v2, Lׅ/ep0;

    .line 41
    .line 42
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v2, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->w:Lׅ/ep0;

    .line 46
    .line 47
    iput-object v2, v1, Lׅ/nk0;->С:Lׅ/ep0;

    .line 48
    .line 49
    :cond_2
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->w:Lׅ/ep0;

    .line 50
    .line 51
    if-eqz v1, :cond_a

    .line 52
    .line 53
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    sget-object v3, Lׅ/q20;->p:Lׅ/mt1;

    .line 62
    .line 63
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 64
    .line 65
    if-eqz v3, :cond_3

    .line 66
    .line 67
    iget v3, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->J:I

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    iget v3, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->G:I

    .line 71
    .line 72
    :goto_0
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->z:Lׅ/vl0;

    .line 73
    .line 74
    iget-object v4, v4, Lׅ/vl0;->T:Lׅ/nk0;

    .line 75
    .line 76
    iget v5, v4, Lׅ/nk0;->H:I

    .line 77
    .line 78
    iget v6, v4, Lׅ/nk0;->Н:I

    .line 79
    .line 80
    iget-object v7, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->Q:Lׅ/X;

    .line 81
    .line 82
    if-nez v5, :cond_4

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    invoke-virtual {v7, v5}, Lׅ/X;->А(I)I

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    :goto_1
    iget v5, v4, Lׅ/nk0;->с:I

    .line 90
    .line 91
    iget v8, v4, Lׅ/nk0;->c:I

    .line 92
    .line 93
    if-nez v5, :cond_5

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_5
    invoke-virtual {v7, v5}, Lׅ/X;->А(I)I

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    :goto_2
    iget v5, v4, Lׅ/nk0;->о:I

    .line 101
    .line 102
    iget v9, v4, Lׅ/nk0;->O:I

    .line 103
    .line 104
    if-nez v5, :cond_6

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_6
    invoke-virtual {v7, v5}, Lׅ/X;->А(I)I

    .line 108
    .line 109
    .line 110
    move-result v9

    .line 111
    :goto_3
    iget-object v5, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->w:Lׅ/ep0;

    .line 112
    .line 113
    iget v7, v5, Lׅ/ep0;->Х:I

    .line 114
    .line 115
    iget v10, v5, Lׅ/ep0;->B:I

    .line 116
    .line 117
    iget v11, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->I:I

    .line 118
    .line 119
    iget v12, v4, Lׅ/nk0;->О:F

    .line 120
    .line 121
    iget v13, v4, Lׅ/nk0;->o:F

    .line 122
    .line 123
    iget v4, v4, Lׅ/nk0;->C:I

    .line 124
    .line 125
    const/4 v14, 0x0

    .line 126
    invoke-static {v14, v1}, Ljava/lang/Math;->max(II)I

    .line 127
    .line 128
    .line 129
    move-result v15

    .line 130
    iput v15, v5, Lׅ/ep0;->B:I

    .line 131
    .line 132
    invoke-static {v14, v2}, Ljava/lang/Math;->max(II)I

    .line 133
    .line 134
    .line 135
    move-result v15

    .line 136
    iput v15, v5, Lׅ/ep0;->А:I

    .line 137
    .line 138
    if-lez v1, :cond_7

    .line 139
    .line 140
    if-lez v2, :cond_7

    .line 141
    .line 142
    const/4 v1, 0x1

    .line 143
    goto :goto_4

    .line 144
    :cond_7
    const/4 v1, 0x0

    .line 145
    :goto_4
    iput-boolean v1, v5, Lׅ/ep0;->В:Z

    .line 146
    .line 147
    invoke-static {v14, v3}, Ljava/lang/Math;->max(II)I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    invoke-static {v14, v8}, Ljava/lang/Math;->max(II)I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    invoke-static {v14, v9}, Ljava/lang/Math;->max(II)I

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    iget v8, v5, Lׅ/ep0;->А:I

    .line 160
    .line 161
    invoke-static {v14, v11}, Ljava/lang/Math;->max(II)I

    .line 162
    .line 163
    .line 164
    move-result v9

    .line 165
    sub-int/2addr v8, v9

    .line 166
    invoke-static {v14, v6}, Ljava/lang/Math;->max(II)I

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    sub-int/2addr v8, v6

    .line 171
    invoke-static {v14, v8}, Ljava/lang/Math;->max(II)I

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    iget v8, v5, Lׅ/ep0;->А:I

    .line 176
    .line 177
    int-to-float v8, v8

    .line 178
    mul-float v12, v12, v8

    .line 179
    .line 180
    invoke-static {v12}, Lkotlin/math/MathKt;->А(F)I

    .line 181
    .line 182
    .line 183
    move-result v8

    .line 184
    sub-int v9, v6, v2

    .line 185
    .line 186
    invoke-static {v14, v9}, Ljava/lang/Math;->max(II)I

    .line 187
    .line 188
    .line 189
    move-result v9

    .line 190
    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    .line 191
    .line 192
    .line 193
    move-result v8

    .line 194
    iput v8, v5, Lׅ/ep0;->A:I

    .line 195
    .line 196
    add-int/2addr v8, v2

    .line 197
    add-int v9, v1, v3

    .line 198
    .line 199
    add-int/2addr v9, v2

    .line 200
    invoke-static {v8, v9}, Ljava/lang/Math;->max(II)I

    .line 201
    .line 202
    .line 203
    move-result v8

    .line 204
    invoke-static {v6, v8}, Ljava/lang/Math;->min(II)I

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    iput v6, v5, Lׅ/ep0;->Х:I

    .line 209
    .line 210
    iget v8, v5, Lׅ/ep0;->A:I

    .line 211
    .line 212
    sub-int/2addr v6, v2

    .line 213
    invoke-static {v8, v6}, Ljava/lang/Math;->max(II)I

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    iput v2, v5, Lׅ/ep0;->х:I

    .line 218
    .line 219
    sub-int v3, v2, v3

    .line 220
    .line 221
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    iget v2, v5, Lׅ/ep0;->A:I

    .line 230
    .line 231
    int-to-float v2, v2

    .line 232
    mul-float v13, v13, v2

    .line 233
    .line 234
    invoke-static {v14, v4}, Ljava/lang/Math;->max(II)I

    .line 235
    .line 236
    .line 237
    move-result v2

    .line 238
    sub-int/2addr v1, v2

    .line 239
    invoke-static {v14, v1}, Ljava/lang/Math;->max(II)I

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    int-to-float v1, v1

    .line 244
    invoke-static {v13, v1}, Ljava/lang/Math;->min(FF)F

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    iput v1, v5, Lׅ/ep0;->X:F

    .line 249
    .line 250
    iget v1, v5, Lׅ/ep0;->B:I

    .line 251
    .line 252
    int-to-float v2, v1

    .line 253
    iput v2, v5, Lׅ/ep0;->x:F

    .line 254
    .line 255
    iget v2, v5, Lׅ/ep0;->Х:I

    .line 256
    .line 257
    if-ne v2, v7, :cond_8

    .line 258
    .line 259
    if-eq v1, v10, :cond_a

    .line 260
    .line 261
    :cond_8
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->E:Landroid/view/View;

    .line 262
    .line 263
    if-nez v1, :cond_9

    .line 264
    .line 265
    const v1, 0x7f0d0209

    .line 266
    .line 267
    .line 268
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    iput-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->E:Landroid/view/View;

    .line 273
    .line 274
    :cond_9
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->E:Landroid/view/View;

    .line 275
    .line 276
    if-eqz v1, :cond_a

    .line 277
    .line 278
    invoke-virtual {v1}, Landroid/view/View;->forceLayout()V

    .line 279
    .line 280
    .line 281
    :cond_a
    invoke-super/range {p0 .. p2}, Lcom/maxmpz/widget/base/FastLayout;->onMeasure(II)V

    .line 282
    .line 283
    .line 284
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-boolean p3, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->M:Z

    .line 5
    .line 6
    if-eqz p3, :cond_2

    .line 7
    .line 8
    if-lez p1, :cond_2

    .line 9
    .line 10
    if-lez p2, :cond_2

    .line 11
    .line 12
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->N:Z

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->F:Lcom/maxmpz/audioplayer/MainActivity;

    .line 18
    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/maxmpz/audioplayer/MainActivity;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->F:Lcom/maxmpz/audioplayer/MainActivity;

    .line 32
    .line 33
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->F:Lcom/maxmpz/audioplayer/MainActivity;

    .line 34
    .line 35
    const/4 p2, 0x1

    .line 36
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->N:Z

    .line 37
    .line 38
    new-instance p2, Lׅ/tq1;

    .line 39
    .line 40
    const/16 p3, 0x12

    .line 41
    .line 42
    invoke-direct {p2, p0, p3, p1}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 46
    .line 47
    .line 48
    :cond_2
    :goto_0
    return-void
.end method

.method public final u1()Lׅ/jz0;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->L:Lׅ/jz0;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const v1, 0x7f0d001f

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 15
    .line 16
    iput-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->D:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 17
    .line 18
    new-instance v1, Lׅ/jz0;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sget-object v3, Lׅ/m91;->у:[I

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x4

    .line 35
    invoke-virtual {v3, v5, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    const/4 v6, 0x5

    .line 40
    const/4 v7, 0x0

    .line 41
    invoke-virtual {v3, v6, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    const/4 v8, 0x6

    .line 46
    invoke-virtual {v3, v8, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    iput v9, v1, Lׅ/jz0;->B:I

    .line 51
    .line 52
    invoke-virtual {v3, v7, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 53
    .line 54
    .line 55
    move-result v10

    .line 56
    const/4 v11, 0x1

    .line 57
    invoke-virtual {v3, v11, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 58
    .line 59
    .line 60
    move-result v11

    .line 61
    const/4 v12, 0x2

    .line 62
    invoke-virtual {v3, v12, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 63
    .line 64
    .line 65
    move-result v13

    .line 66
    const/4 v14, 0x3

    .line 67
    invoke-virtual {v3, v14, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 68
    .line 69
    .line 70
    move-result v15

    .line 71
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    .line 72
    .line 73
    .line 74
    const v3, 0x7f01030f

    .line 75
    .line 76
    .line 77
    const v14, 0x7f010319

    .line 78
    .line 79
    .line 80
    invoke-static {v2, v3, v14, v4, v6}, Lׅ/jz0;->А(Landroid/content/Context;IIFI)I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    const v14, 0x7f010320

    .line 85
    .line 86
    .line 87
    const/16 v16, 0x2

    .line 88
    .line 89
    const v12, 0x7f010329

    .line 90
    .line 91
    .line 92
    invoke-static {v2, v14, v12, v4, v6}, Lׅ/jz0;->А(Landroid/content/Context;IIFI)I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    add-int v6, v3, v4

    .line 97
    .line 98
    add-int/2addr v10, v6

    .line 99
    iput v10, v1, Lׅ/jz0;->А:I

    .line 100
    .line 101
    add-int/2addr v6, v11

    .line 102
    iput v6, v1, Lׅ/jz0;->A:I

    .line 103
    .line 104
    invoke-static {v3, v9}, Ljava/lang/Math;->max(II)I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    mul-int/lit8 v3, v3, 0x2

    .line 109
    .line 110
    add-int/2addr v3, v4

    .line 111
    add-int/2addr v3, v13

    .line 112
    iput v3, v1, Lׅ/jz0;->х:I

    .line 113
    .line 114
    const v3, 0x7f0103f4

    .line 115
    .line 116
    .line 117
    const/4 v4, 0x0

    .line 118
    sget-object v6, Lׅ/m91;->y:[I

    .line 119
    .line 120
    invoke-virtual {v2, v4, v6, v3, v7}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-virtual {v3, v8, v7}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    invoke-virtual {v3, v5, v7}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 129
    .line 130
    .line 131
    move-result v9

    .line 132
    add-int/2addr v9, v8

    .line 133
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    .line 134
    .line 135
    .line 136
    const v3, 0x7f0103e3

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2, v4, v6, v3, v7}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    const/4 v3, 0x2

    .line 144
    invoke-virtual {v2, v3, v7}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    const/4 v4, 0x3

    .line 149
    invoke-virtual {v2, v4, v7}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    add-int/2addr v4, v3

    .line 154
    invoke-virtual {v2, v5, v7}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    add-int/2addr v3, v4

    .line 159
    add-int/2addr v3, v9

    .line 160
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 161
    .line 162
    .line 163
    sget-object v2, Lׅ/ra0;->B:Lׅ/ra0;

    .line 164
    .line 165
    const v4, 0x7f0d04d0

    .line 166
    .line 167
    .line 168
    invoke-virtual {v2, v4}, Lׅ/ra0;->А(I)I

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    add-int/2addr v2, v15

    .line 173
    add-int/2addr v2, v3

    .line 174
    iput v2, v1, Lׅ/jz0;->В:I

    .line 175
    .line 176
    iput-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->L:Lׅ/jz0;

    .line 177
    .line 178
    :cond_0
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->L:Lׅ/jz0;

    .line 179
    .line 180
    return-object v1
.end method
