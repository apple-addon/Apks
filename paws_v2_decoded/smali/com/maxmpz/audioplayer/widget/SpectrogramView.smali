.class public final Lcom/maxmpz/audioplayer/widget/SpectrogramView;
.super Landroid/view/View;
.source "_"


# static fields
.field public static final l:[I

.field public static final m:[I

.field public static final n:[I

.field public static final q:[I

.field public static final r:[Ljava/lang/String;


# instance fields
.field public final A:Landroid/graphics/Bitmap;

.field public final B:[I

.field public C:D

.field public H:D

.field public K:D

.field public final O:Landroid/graphics/RectF;

.field public final P:Landroid/graphics/Paint;

.field public a:I

.field public final b:[Ljava/lang/String;

.field public final c:[Ljava/lang/String;

.field public final d:[F

.field public e:I

.field public final f:F

.field public final g:F

.field public final h:F

.field public final i:F

.field public final j:F

.field public final k:F

.field public o:D

.field public final p:Landroid/graphics/Path;

.field public x:Landroid/graphics/Bitmap;

.field public y:[I

.field public final О:Landroid/graphics/RectF;

.field public final Р:Landroid/graphics/Paint;

.field public С:D

.field public о:D

.field public final р:Landroid/graphics/Paint;

.field public final с:[F


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->l:[I

    .line 9
    .line 10
    const/16 v0, 0xd

    .line 11
    .line 12
    new-array v0, v0, [I

    .line 13
    .line 14
    fill-array-data v0, :array_1

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->m:[I

    .line 18
    .line 19
    const/16 v0, 0xe

    .line 20
    .line 21
    new-array v0, v0, [I

    .line 22
    .line 23
    fill-array-data v0, :array_2

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->n:[I

    .line 27
    .line 28
    const/16 v0, -0x3c

    .line 29
    .line 30
    const/16 v1, -0x78

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    filled-new-array {v2, v0, v1}, [I

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sput-object v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->q:[I

    .line 38
    .line 39
    const-string v0, "-60"

    .line 40
    .line 41
    const-string v1, "-120"

    .line 42
    .line 43
    const-string v2, "0"

    .line 44
    .line 45
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->r:[Ljava/lang/String;

    .line 50
    .line 51
    return-void

    .line 52
    nop

    .line 53
    :array_0
    .array-data 4
        0x4
        0x160b39
        0x420a68
        0x6a176e
        0x932667
        0xbc3754
        0xdd513a
        0xf37819
        0xfca50a
        0xf6d746
        0xfcffa4
    .end array-data

    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    :array_1
    .array-data 4
        0x32
        0x64
        0xc8
        0x1f4
        0x3e8
        0x7d0
        0x1388
        0x2710
        0x4e20
        0xc350
        0x186a0
        0x30d40
        0x7a120
    .end array-data

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    :array_2
    .array-data 4
        0x1
        0x2
        0x5
        0xa
        0xf
        0x1e
        0x3c
        0x78
        0x12c
        0x258
        0x384
        0x708
        0xe10
        0x1c20
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 12

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x100

    .line 5
    .line 6
    new-array v0, p2, [I

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    const/4 v3, 0x1

    .line 11
    const/16 v4, 0x8

    .line 12
    .line 13
    if-ge v2, p2, :cond_1

    .line 14
    .line 15
    mul-int/lit8 v5, v2, 0xa

    .line 16
    .line 17
    int-to-float v5, v5

    .line 18
    const/high16 v6, 0x437f0000    # 255.0f

    .line 19
    .line 20
    div-float/2addr v5, v6

    .line 21
    float-to-int v6, v5

    .line 22
    const/16 v7, 0x9

    .line 23
    .line 24
    if-le v6, v7, :cond_0

    .line 25
    .line 26
    const/16 v6, 0x9

    .line 27
    .line 28
    :cond_0
    int-to-float v7, v6

    .line 29
    sub-float/2addr v5, v7

    .line 30
    sget-object v7, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->l:[I

    .line 31
    .line 32
    aget v8, v7, v6

    .line 33
    .line 34
    add-int/2addr v6, v3

    .line 35
    aget v3, v7, v6

    .line 36
    .line 37
    shr-int/lit8 v6, v8, 0x10

    .line 38
    .line 39
    and-int/lit16 v6, v6, 0xff

    .line 40
    .line 41
    shr-int/lit8 v7, v3, 0x10

    .line 42
    .line 43
    and-int/lit16 v7, v7, 0xff

    .line 44
    .line 45
    int-to-float v9, v6

    .line 46
    sub-int/2addr v7, v6

    .line 47
    int-to-float v6, v7

    .line 48
    mul-float v6, v6, v5

    .line 49
    .line 50
    add-float/2addr v6, v9

    .line 51
    const/high16 v7, 0x3f000000    # 0.5f

    .line 52
    .line 53
    add-float/2addr v6, v7

    .line 54
    float-to-int v6, v6

    .line 55
    shr-int/lit8 v9, v8, 0x8

    .line 56
    .line 57
    and-int/lit16 v9, v9, 0xff

    .line 58
    .line 59
    shr-int/lit8 v10, v3, 0x8

    .line 60
    .line 61
    and-int/lit16 v10, v10, 0xff

    .line 62
    .line 63
    int-to-float v11, v9

    .line 64
    sub-int/2addr v10, v9

    .line 65
    int-to-float v9, v10

    .line 66
    mul-float v9, v9, v5

    .line 67
    .line 68
    add-float/2addr v9, v11

    .line 69
    add-float/2addr v9, v7

    .line 70
    float-to-int v9, v9

    .line 71
    and-int/lit16 v8, v8, 0xff

    .line 72
    .line 73
    and-int/lit16 v3, v3, 0xff

    .line 74
    .line 75
    int-to-float v10, v8

    .line 76
    sub-int/2addr v3, v8

    .line 77
    int-to-float v3, v3

    .line 78
    mul-float v3, v3, v5

    .line 79
    .line 80
    add-float/2addr v3, v10

    .line 81
    add-float/2addr v3, v7

    .line 82
    float-to-int v3, v3

    .line 83
    const/high16 v5, -0x1000000

    .line 84
    .line 85
    shl-int/lit8 v6, v6, 0x10

    .line 86
    .line 87
    or-int/2addr v5, v6

    .line 88
    shl-int/lit8 v4, v9, 0x8

    .line 89
    .line 90
    or-int/2addr v4, v5

    .line 91
    or-int/2addr v3, v4

    .line 92
    aput v3, v0, v2

    .line 93
    .line 94
    add-int/lit8 v2, v2, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->B:[I

    .line 98
    .line 99
    new-array v0, p2, [I

    .line 100
    .line 101
    :goto_1
    if-ge v1, p2, :cond_2

    .line 102
    .line 103
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->B:[I

    .line 104
    .line 105
    rsub-int v5, v1, 0xff

    .line 106
    .line 107
    aget v2, v2, v5

    .line 108
    .line 109
    aput v2, v0, v1

    .line 110
    .line 111
    add-int/lit8 v1, v1, 0x1

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 115
    .line 116
    invoke-static {v0, v3, p2, v1}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->A:Landroid/graphics/Bitmap;

    .line 121
    .line 122
    new-instance p2, Landroid/graphics/Paint;

    .line 123
    .line 124
    const/4 v0, 0x2

    .line 125
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 126
    .line 127
    .line 128
    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->Р:Landroid/graphics/Paint;

    .line 129
    .line 130
    new-instance p2, Landroid/graphics/Paint;

    .line 131
    .line 132
    invoke-direct {p2, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 133
    .line 134
    .line 135
    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->P:Landroid/graphics/Paint;

    .line 136
    .line 137
    new-instance v1, Landroid/graphics/Paint;

    .line 138
    .line 139
    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    .line 140
    .line 141
    .line 142
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->р:Landroid/graphics/Paint;

    .line 143
    .line 144
    new-instance v2, Landroid/graphics/Path;

    .line 145
    .line 146
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 147
    .line 148
    .line 149
    iput-object v2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->p:Landroid/graphics/Path;

    .line 150
    .line 151
    new-instance v2, Landroid/graphics/RectF;

    .line 152
    .line 153
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 154
    .line 155
    .line 156
    iput-object v2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->О:Landroid/graphics/RectF;

    .line 157
    .line 158
    new-instance v2, Landroid/graphics/RectF;

    .line 159
    .line 160
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 161
    .line 162
    .line 163
    iput-object v2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->O:Landroid/graphics/RectF;

    .line 164
    .line 165
    const-wide/high16 v2, 0x7ff8000000000000L    # Double.NaN

    .line 166
    .line 167
    iput-wide v2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->о:D

    .line 168
    .line 169
    iput-wide v2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->o:D

    .line 170
    .line 171
    iput-wide v2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->C:D

    .line 172
    .line 173
    iput-wide v2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->С:D

    .line 174
    .line 175
    const/16 v2, 0xd

    .line 176
    .line 177
    new-array v3, v2, [Ljava/lang/String;

    .line 178
    .line 179
    iput-object v3, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->c:[Ljava/lang/String;

    .line 180
    .line 181
    new-array v2, v2, [F

    .line 182
    .line 183
    iput-object v2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->с:[F

    .line 184
    .line 185
    const/4 v2, 0x6

    .line 186
    new-array v3, v2, [Ljava/lang/String;

    .line 187
    .line 188
    iput-object v3, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->b:[Ljava/lang/String;

    .line 189
    .line 190
    new-array v2, v2, [F

    .line 191
    .line 192
    iput-object v2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->d:[F

    .line 193
    .line 194
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    const/high16 v3, 0x41200000    # 10.0f

    .line 203
    .line 204
    invoke-static {v0, v3, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 209
    .line 210
    .line 211
    const v3, 0x1010038

    .line 212
    .line 213
    .line 214
    invoke-static {p1, v3}, Lcom/maxmpz/utils/AUtils;->u(Landroid/content/Context;I)I

    .line 215
    .line 216
    .line 217
    move-result p1

    .line 218
    if-nez p1, :cond_3

    .line 219
    .line 220
    const p1, -0x66000001

    .line 221
    .line 222
    .line 223
    :cond_3
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 227
    .line 228
    .line 229
    iget p1, v2, Landroid/util/DisplayMetrics;->density:F

    .line 230
    .line 231
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 232
    .line 233
    .line 234
    const/4 p2, 0x3

    .line 235
    int-to-float p2, p2

    .line 236
    mul-float p2, p2, p1

    .line 237
    .line 238
    iput p2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->f:F

    .line 239
    .line 240
    const/4 p2, 0x4

    .line 241
    int-to-float p2, p2

    .line 242
    mul-float p2, p2, p1

    .line 243
    .line 244
    iput p2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->g:F

    .line 245
    .line 246
    int-to-float p2, v4

    .line 247
    mul-float p2, p2, p1

    .line 248
    .line 249
    iput p2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->h:F

    .line 250
    .line 251
    const/4 p2, 0x5

    .line 252
    int-to-float p2, p2

    .line 253
    mul-float p2, p2, p1

    .line 254
    .line 255
    iput p2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->j:F

    .line 256
    .line 257
    add-float/2addr p2, p1

    .line 258
    iput p2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->i:F

    .line 259
    .line 260
    int-to-float p2, v0

    .line 261
    mul-float p2, p2, p1

    .line 262
    .line 263
    iput p2, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->k:F

    .line 264
    .line 265
    return-void
.end method


# virtual methods
.method public final B(Landroid/graphics/RectF;DF)F
    .locals 3

    .line 1
    iget v0, p1, Landroid/graphics/RectF;->left:F

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->H:D

    .line 4
    .line 5
    div-double/2addr p2, v1

    .line 6
    double-to-float p2, p2

    .line 7
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    mul-float p3, p3, p2

    .line 12
    .line 13
    add-float/2addr p3, v0

    .line 14
    iget p2, p1, Landroid/graphics/RectF;->left:F

    .line 15
    .line 16
    add-float/2addr p2, p4

    .line 17
    iget p1, p1, Landroid/graphics/RectF;->right:F

    .line 18
    .line 19
    sub-float/2addr p1, p4

    .line 20
    invoke-static {p3, p2, p1}, Lkotlin/text/CharsKt;->B(FFF)F

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->x:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->x:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->y:[I

    .line 15
    .line 16
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->x:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_7

    .line 10
    .line 11
    :cond_0
    iget-object v7, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->О:Landroid/graphics/RectF;

    .line 12
    .line 13
    invoke-virtual {v7}, Landroid/graphics/RectF;->width()F

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/4 v8, 0x0

    .line 18
    cmpg-float v3, v3, v8

    .line 19
    .line 20
    if-lez v3, :cond_a

    .line 21
    .line 22
    invoke-virtual {v7}, Landroid/graphics/RectF;->height()F

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    cmpg-float v3, v3, v8

    .line 27
    .line 28
    if-gtz v3, :cond_1

    .line 29
    .line 30
    goto/16 :goto_7

    .line 31
    .line 32
    :cond_1
    const/4 v3, 0x0

    .line 33
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->Р:Landroid/graphics/Paint;

    .line 34
    .line 35
    invoke-virtual {v1, v2, v3, v7, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 36
    .line 37
    .line 38
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->A:Landroid/graphics/Bitmap;

    .line 39
    .line 40
    iget-object v9, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->O:Landroid/graphics/RectF;

    .line 41
    .line 42
    invoke-virtual {v1, v2, v3, v9, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 43
    .line 44
    .line 45
    iget-object v10, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->P:Landroid/graphics/Paint;

    .line 46
    .line 47
    invoke-virtual {v10}, Landroid/graphics/Paint;->ascent()F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {v10}, Landroid/graphics/Paint;->descent()F

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    add-float/2addr v3, v2

    .line 56
    const/4 v2, 0x2

    .line 57
    int-to-float v11, v2

    .line 58
    div-float v12, v3, v11

    .line 59
    .line 60
    sget-object v2, Landroid/graphics/Paint$Align;->RIGHT:Landroid/graphics/Paint$Align;

    .line 61
    .line 62
    invoke-virtual {v10, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 63
    .line 64
    .line 65
    iget v13, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->a:I

    .line 66
    .line 67
    const/4 v15, 0x0

    .line 68
    :goto_0
    iget-object v6, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->р:Landroid/graphics/Paint;

    .line 69
    .line 70
    iget v2, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->g:F

    .line 71
    .line 72
    iget v3, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->f:F

    .line 73
    .line 74
    if-ge v15, v13, :cond_2

    .line 75
    .line 76
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->с:[F

    .line 77
    .line 78
    aget v4, v4, v15

    .line 79
    .line 80
    move v5, v3

    .line 81
    move v3, v4

    .line 82
    iget v4, v7, Landroid/graphics/RectF;->left:F

    .line 83
    .line 84
    move/from16 v16, v2

    .line 85
    .line 86
    sub-float v2, v4, v5

    .line 87
    .line 88
    move/from16 v17, v5

    .line 89
    .line 90
    move v5, v3

    .line 91
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 92
    .line 93
    .line 94
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->c:[Ljava/lang/String;

    .line 95
    .line 96
    aget-object v2, v2, v15

    .line 97
    .line 98
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget v4, v7, Landroid/graphics/RectF;->left:F

    .line 102
    .line 103
    sub-float v4, v4, v17

    .line 104
    .line 105
    sub-float v4, v4, v16

    .line 106
    .line 107
    sub-float/2addr v3, v12

    .line 108
    invoke-virtual {v1, v2, v4, v3, v10}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 109
    .line 110
    .line 111
    add-int/lit8 v15, v15, 0x1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    move/from16 v16, v2

    .line 115
    .line 116
    move/from16 v17, v3

    .line 117
    .line 118
    iget v2, v7, Landroid/graphics/RectF;->bottom:F

    .line 119
    .line 120
    iget v13, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->i:F

    .line 121
    .line 122
    add-float/2addr v2, v13

    .line 123
    add-float v2, v2, v16

    .line 124
    .line 125
    invoke-virtual {v10}, Landroid/graphics/Paint;->ascent()F

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    sub-float v15, v2, v3

    .line 130
    .line 131
    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 132
    .line 133
    invoke-virtual {v10, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 134
    .line 135
    .line 136
    iget v2, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->e:I

    .line 137
    .line 138
    const/4 v3, 0x0

    .line 139
    :goto_1
    if-ge v3, v2, :cond_4

    .line 140
    .line 141
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->b:[Ljava/lang/String;

    .line 142
    .line 143
    aget-object v4, v4, v3

    .line 144
    .line 145
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-object v5, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->d:[F

    .line 149
    .line 150
    aget v5, v5, v3

    .line 151
    .line 152
    move/from16 v18, v3

    .line 153
    .line 154
    iget v3, v7, Landroid/graphics/RectF;->bottom:F

    .line 155
    .line 156
    move/from16 v19, v2

    .line 157
    .line 158
    move v2, v5

    .line 159
    add-float v5, v3, v17

    .line 160
    .line 161
    move-object/from16 v20, v4

    .line 162
    .line 163
    move v4, v2

    .line 164
    move-object/from16 v14, v20

    .line 165
    .line 166
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v10, v14}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    div-float/2addr v3, v11

    .line 174
    add-float v5, v2, v3

    .line 175
    .line 176
    iget v4, v7, Landroid/graphics/RectF;->right:F

    .line 177
    .line 178
    cmpl-float v5, v5, v4

    .line 179
    .line 180
    if-lez v5, :cond_3

    .line 181
    .line 182
    sub-float v5, v4, v3

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_3
    move v5, v2

    .line 186
    :goto_2
    invoke-virtual {v1, v14, v5, v15, v10}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 187
    .line 188
    .line 189
    add-int/lit8 v3, v18, 0x1

    .line 190
    .line 191
    move/from16 v2, v19

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_4
    iget-wide v2, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->H:D

    .line 195
    .line 196
    const-wide/16 v4, 0x0

    .line 197
    .line 198
    cmpg-double v6, v2, v4

    .line 199
    .line 200
    if-gtz v6, :cond_5

    .line 201
    .line 202
    move-object v6, v10

    .line 203
    goto/16 :goto_5

    .line 204
    .line 205
    :cond_5
    iget v2, v7, Landroid/graphics/RectF;->bottom:F

    .line 206
    .line 207
    add-float/2addr v2, v13

    .line 208
    iget v13, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->j:F

    .line 209
    .line 210
    sub-float v14, v2, v13

    .line 211
    .line 212
    div-float v15, v13, v11

    .line 213
    .line 214
    add-float v2, v15, v14

    .line 215
    .line 216
    iget-wide v3, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->C:D

    .line 217
    .line 218
    invoke-static {v3, v4}, Ljava/lang/Double;->isNaN(D)Z

    .line 219
    .line 220
    .line 221
    move-result v3

    .line 222
    if-nez v3, :cond_7

    .line 223
    .line 224
    iget-wide v3, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->C:D

    .line 225
    .line 226
    invoke-virtual {v0, v7, v3, v4, v8}, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->B(Landroid/graphics/RectF;DF)F

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    iget-wide v4, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->C:D

    .line 231
    .line 232
    move v6, v2

    .line 233
    iget-wide v1, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->С:D

    .line 234
    .line 235
    add-double/2addr v4, v1

    .line 236
    invoke-virtual {v0, v7, v4, v5, v8}, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->B(Landroid/graphics/RectF;DF)F

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    iget v2, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->k:F

    .line 241
    .line 242
    add-float v4, v3, v2

    .line 243
    .line 244
    cmpg-float v5, v1, v4

    .line 245
    .line 246
    if-gez v5, :cond_6

    .line 247
    .line 248
    goto :goto_3

    .line 249
    :cond_6
    move v4, v1

    .line 250
    :goto_3
    div-float/2addr v2, v11

    .line 251
    move v1, v2

    .line 252
    move v2, v3

    .line 253
    sub-float v3, v6, v1

    .line 254
    .line 255
    add-float v5, v1, v6

    .line 256
    .line 257
    move-object/from16 v1, p1

    .line 258
    .line 259
    move v8, v6

    .line 260
    move-object v6, v10

    .line 261
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 262
    .line 263
    .line 264
    goto :goto_4

    .line 265
    :cond_7
    move v8, v2

    .line 266
    move-object v6, v10

    .line 267
    :goto_4
    iget-wide v2, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->о:D

    .line 268
    .line 269
    invoke-static {v2, v3}, Ljava/lang/Double;->isNaN(D)Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    iget-object v3, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->p:Landroid/graphics/Path;

    .line 274
    .line 275
    if-nez v2, :cond_8

    .line 276
    .line 277
    iget-wide v4, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->о:D

    .line 278
    .line 279
    invoke-virtual {v0, v7, v4, v5, v15}, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->B(Landroid/graphics/RectF;DF)F

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v3, v2, v14}, Landroid/graphics/Path;->moveTo(FF)V

    .line 287
    .line 288
    .line 289
    add-float v4, v2, v15

    .line 290
    .line 291
    add-float v5, v14, v13

    .line 292
    .line 293
    invoke-virtual {v3, v4, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 294
    .line 295
    .line 296
    sub-float/2addr v2, v15

    .line 297
    invoke-virtual {v3, v2, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v3}, Landroid/graphics/Path;->close()V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v1, v3, v6}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 304
    .line 305
    .line 306
    :cond_8
    iget-wide v4, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->o:D

    .line 307
    .line 308
    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    if-nez v2, :cond_9

    .line 313
    .line 314
    iget-wide v4, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->o:D

    .line 315
    .line 316
    invoke-virtual {v0, v7, v4, v5, v15}, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->B(Landroid/graphics/RectF;DF)F

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v3, v2, v14}, Landroid/graphics/Path;->moveTo(FF)V

    .line 324
    .line 325
    .line 326
    add-float v4, v2, v15

    .line 327
    .line 328
    invoke-virtual {v3, v4, v8}, Landroid/graphics/Path;->lineTo(FF)V

    .line 329
    .line 330
    .line 331
    add-float/2addr v14, v13

    .line 332
    invoke-virtual {v3, v2, v14}, Landroid/graphics/Path;->lineTo(FF)V

    .line 333
    .line 334
    .line 335
    sub-float/2addr v2, v15

    .line 336
    invoke-virtual {v3, v2, v8}, Landroid/graphics/Path;->lineTo(FF)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v3}, Landroid/graphics/Path;->close()V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v1, v3, v6}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 343
    .line 344
    .line 345
    :cond_9
    :goto_5
    sget-object v2, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 346
    .line 347
    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 348
    .line 349
    .line 350
    iget v2, v9, Landroid/graphics/RectF;->right:F

    .line 351
    .line 352
    add-float v2, v2, v16

    .line 353
    .line 354
    const/4 v14, 0x0

    .line 355
    :goto_6
    const/4 v3, 0x3

    .line 356
    if-ge v14, v3, :cond_a

    .line 357
    .line 358
    iget v3, v9, Landroid/graphics/RectF;->top:F

    .line 359
    .line 360
    sget-object v4, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->q:[I

    .line 361
    .line 362
    aget v4, v4, v14

    .line 363
    .line 364
    int-to-double v4, v4

    .line 365
    const-wide/high16 v7, -0x3fa2000000000000L    # -120.0

    .line 366
    .line 367
    div-double/2addr v4, v7

    .line 368
    double-to-float v4, v4

    .line 369
    invoke-virtual {v9}, Landroid/graphics/RectF;->height()F

    .line 370
    .line 371
    .line 372
    move-result v5

    .line 373
    mul-float v5, v5, v4

    .line 374
    .line 375
    add-float/2addr v5, v3

    .line 376
    sget-object v3, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->r:[Ljava/lang/String;

    .line 377
    .line 378
    aget-object v3, v3, v14

    .line 379
    .line 380
    sub-float/2addr v5, v12

    .line 381
    invoke-virtual {v1, v3, v2, v5, v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 382
    .line 383
    .line 384
    add-int/lit8 v14, v14, 0x1

    .line 385
    .line 386
    goto :goto_6

    .line 387
    :cond_a
    :goto_7
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->В()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final В()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-lez v1, :cond_6

    .line 12
    .line 13
    if-gtz v2, :cond_0

    .line 14
    .line 15
    goto/16 :goto_5

    .line 16
    .line 17
    :cond_0
    iget-object v3, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->P:Landroid/graphics/Paint;

    .line 18
    .line 19
    invoke-virtual {v3}, Landroid/graphics/Paint;->ascent()F

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    neg-float v4, v4

    .line 24
    invoke-virtual {v3}, Landroid/graphics/Paint;->descent()F

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    add-float/2addr v5, v4

    .line 29
    const-string v4, "200k"

    .line 30
    .line 31
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const-string v6, "-120"

    .line 36
    .line 37
    invoke-virtual {v3, v6}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/4 v6, 0x2

    .line 42
    int-to-float v6, v6

    .line 43
    div-float v7, v5, v6

    .line 44
    .line 45
    int-to-float v2, v2

    .line 46
    sub-float/2addr v2, v5

    .line 47
    iget v8, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->g:F

    .line 48
    .line 49
    sub-float/2addr v2, v8

    .line 50
    iget v9, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->i:F

    .line 51
    .line 52
    sub-float/2addr v2, v9

    .line 53
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    int-to-float v9, v9

    .line 58
    add-float/2addr v9, v4

    .line 59
    add-float/2addr v9, v8

    .line 60
    iget v4, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->f:F

    .line 61
    .line 62
    add-float/2addr v9, v4

    .line 63
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    int-to-float v4, v4

    .line 68
    add-float/2addr v4, v7

    .line 69
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    sub-int/2addr v1, v7

    .line 74
    int-to-float v1, v1

    .line 75
    sub-float/2addr v1, v3

    .line 76
    const/4 v3, 0x3

    .line 77
    int-to-float v3, v3

    .line 78
    mul-float v3, v3, v8

    .line 79
    .line 80
    sub-float/2addr v1, v3

    .line 81
    iget v3, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->h:F

    .line 82
    .line 83
    sub-float/2addr v1, v3

    .line 84
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    int-to-float v7, v7

    .line 89
    sub-float/2addr v2, v7

    .line 90
    iget-object v7, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->О:Landroid/graphics/RectF;

    .line 91
    .line 92
    invoke-virtual {v7, v9, v4, v1, v2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 93
    .line 94
    .line 95
    iget v1, v7, Landroid/graphics/RectF;->right:F

    .line 96
    .line 97
    mul-float v2, v8, v6

    .line 98
    .line 99
    add-float/2addr v2, v1

    .line 100
    iget v4, v7, Landroid/graphics/RectF;->top:F

    .line 101
    .line 102
    mul-float v8, v8, v6

    .line 103
    .line 104
    add-float/2addr v8, v1

    .line 105
    add-float/2addr v8, v3

    .line 106
    iget v1, v7, Landroid/graphics/RectF;->bottom:F

    .line 107
    .line 108
    iget-object v3, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->O:Landroid/graphics/RectF;

    .line 109
    .line 110
    invoke-virtual {v3, v2, v4, v8, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 111
    .line 112
    .line 113
    const/4 v1, 0x0

    .line 114
    iput v1, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->a:I

    .line 115
    .line 116
    iget-wide v2, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->K:D

    .line 117
    .line 118
    const/16 v4, 0xd

    .line 119
    .line 120
    const-wide/high16 v8, 0x4034000000000000L    # 20.0

    .line 121
    .line 122
    cmpl-double v6, v2, v8

    .line 123
    .line 124
    if-lez v6, :cond_3

    .line 125
    .line 126
    div-double v10, v2, v8

    .line 127
    .line 128
    invoke-static {v10, v11}, Ljava/lang/Math;->log(D)D

    .line 129
    .line 130
    .line 131
    move-result-wide v10

    .line 132
    const v6, 0x7f7fffff    # Float.MAX_VALUE

    .line 133
    .line 134
    .line 135
    const/4 v12, 0x0

    .line 136
    :goto_0
    if-ge v12, v4, :cond_3

    .line 137
    .line 138
    sget-object v13, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->m:[I

    .line 139
    .line 140
    aget v13, v13, v12

    .line 141
    .line 142
    int-to-double v14, v13

    .line 143
    cmpl-double v16, v14, v2

    .line 144
    .line 145
    if-gez v16, :cond_3

    .line 146
    .line 147
    const/16 v16, 0xd

    .line 148
    .line 149
    iget v4, v7, Landroid/graphics/RectF;->bottom:F

    .line 150
    .line 151
    div-double/2addr v14, v8

    .line 152
    invoke-static {v14, v15}, Ljava/lang/Math;->log(D)D

    .line 153
    .line 154
    .line 155
    move-result-wide v14

    .line 156
    div-double/2addr v14, v10

    .line 157
    double-to-float v14, v14

    .line 158
    invoke-virtual {v7}, Landroid/graphics/RectF;->height()F

    .line 159
    .line 160
    .line 161
    move-result v15

    .line 162
    mul-float v15, v15, v14

    .line 163
    .line 164
    sub-float/2addr v4, v15

    .line 165
    sub-float v14, v6, v4

    .line 166
    .line 167
    cmpg-float v14, v14, v5

    .line 168
    .line 169
    if-ltz v14, :cond_2

    .line 170
    .line 171
    iget v6, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->a:I

    .line 172
    .line 173
    const/16 v14, 0x3e8

    .line 174
    .line 175
    if-lt v13, v14, :cond_1

    .line 176
    .line 177
    div-int/lit16 v13, v13, 0x3e8

    .line 178
    .line 179
    new-instance v14, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    const-string v13, "k"

    .line 188
    .line 189
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v13

    .line 196
    goto :goto_1

    .line 197
    :cond_1
    invoke-static {v13}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v13

    .line 201
    :goto_1
    iget-object v14, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->c:[Ljava/lang/String;

    .line 202
    .line 203
    aput-object v13, v14, v6

    .line 204
    .line 205
    iget v6, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->a:I

    .line 206
    .line 207
    iget-object v13, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->с:[F

    .line 208
    .line 209
    aput v4, v13, v6

    .line 210
    .line 211
    add-int/lit8 v6, v6, 0x1

    .line 212
    .line 213
    iput v6, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->a:I

    .line 214
    .line 215
    move v6, v4

    .line 216
    :cond_2
    add-int/lit8 v12, v12, 0x1

    .line 217
    .line 218
    const/16 v4, 0xd

    .line 219
    .line 220
    goto :goto_0

    .line 221
    :cond_3
    const/16 v16, 0xd

    .line 222
    .line 223
    iput v1, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->e:I

    .line 224
    .line 225
    iget-wide v2, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->H:D

    .line 226
    .line 227
    const-wide/16 v4, 0x0

    .line 228
    .line 229
    cmpl-double v6, v2, v4

    .line 230
    .line 231
    if-lez v6, :cond_6

    .line 232
    .line 233
    sget-object v4, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->n:[I

    .line 234
    .line 235
    aget v5, v4, v16

    .line 236
    .line 237
    const/4 v6, 0x0

    .line 238
    :goto_2
    const/16 v8, 0xe

    .line 239
    .line 240
    if-ge v6, v8, :cond_5

    .line 241
    .line 242
    aget v8, v4, v6

    .line 243
    .line 244
    int-to-double v9, v8

    .line 245
    div-double v9, v2, v9

    .line 246
    .line 247
    const-wide/high16 v11, 0x4014000000000000L    # 5.0

    .line 248
    .line 249
    cmpg-double v13, v9, v11

    .line 250
    .line 251
    if-gtz v13, :cond_4

    .line 252
    .line 253
    move v5, v8

    .line 254
    goto :goto_3

    .line 255
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 256
    .line 257
    goto :goto_2

    .line 258
    :cond_5
    :goto_3
    new-instance v4, Ljava/lang/StringBuilder;

    .line 259
    .line 260
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 261
    .line 262
    .line 263
    const/4 v6, 0x0

    .line 264
    :goto_4
    int-to-double v8, v6

    .line 265
    cmpg-double v10, v8, v2

    .line 266
    .line 267
    if-gtz v10, :cond_6

    .line 268
    .line 269
    iget v10, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->e:I

    .line 270
    .line 271
    iget-object v11, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->b:[Ljava/lang/String;

    .line 272
    .line 273
    array-length v12, v11

    .line 274
    if-ge v10, v12, :cond_6

    .line 275
    .line 276
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 277
    .line 278
    .line 279
    invoke-static {v4, v6, v1}, Lcom/maxmpz/utils/Utils;->х(Ljava/lang/StringBuilder;IZ)V

    .line 280
    .line 281
    .line 282
    iget v10, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->e:I

    .line 283
    .line 284
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v12

    .line 288
    aput-object v12, v11, v10

    .line 289
    .line 290
    iget v10, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->e:I

    .line 291
    .line 292
    iget v11, v7, Landroid/graphics/RectF;->left:F

    .line 293
    .line 294
    div-double/2addr v8, v2

    .line 295
    double-to-float v8, v8

    .line 296
    invoke-virtual {v7}, Landroid/graphics/RectF;->width()F

    .line 297
    .line 298
    .line 299
    move-result v9

    .line 300
    mul-float v9, v9, v8

    .line 301
    .line 302
    add-float/2addr v9, v11

    .line 303
    iget-object v8, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->d:[F

    .line 304
    .line 305
    aput v9, v8, v10

    .line 306
    .line 307
    iget v8, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->e:I

    .line 308
    .line 309
    add-int/lit8 v8, v8, 0x1

    .line 310
    .line 311
    iput v8, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->e:I

    .line 312
    .line 313
    add-int/2addr v6, v5

    .line 314
    goto :goto_4

    .line 315
    :cond_6
    :goto_5
    return-void
.end method
