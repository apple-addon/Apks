.class public final Lcom/auris/widget/player/list/AAImageView;
.super Landroid/view/View;
.source "_"

# interfaces
.implements Lׅ/rn1;
.implements Lׅ/tn1;
.implements Lׅ/ph0;
.implements Lׅ/t;
.implements Lׅ/by1;


# static fields
.field public static final I:I

.field public static final J:Lׅ/у;


# instance fields
.field public A:Lׅ/bh;

.field public B:Landroid/graphics/Bitmap;

.field public C:I

.field public D:Ljava/lang/String;

.field public E:I

.field public F:Z

.field public final G:Lׅ/К;

.field public H:I

.field public K:I

.field public O:I

.field public P:I

.field public a:Landroid/graphics/Matrix;

.field public b:Lׅ/K;

.field public final c:Landroid/graphics/Paint;

.field public d:I

.field public e:I

.field public final f:Landroid/graphics/RectF;

.field public final g:Landroid/graphics/RectF;

.field public final h:Landroid/graphics/Paint;

.field public i:Lׅ/j;

.field public j:I

.field public k:J

.field public l:I

.field public m:Z

.field public n:I

.field public o:I

.field public final p:Landroid/graphics/RectF;

.field public q:Z

.field public r:I

.field public final s:Lׅ/wv1;

.field public t:[F

.field public u:[F

.field public final v:Landroid/graphics/PorterDuff$Mode;

.field public w:I

.field public x:Lׅ/bh;

.field public y:I

.field public z:Z

.field public final О:Landroid/graphics/RectF;

.field public Р:[I

.field public С:Landroid/graphics/BitmapShader;

.field public о:I

.field public р:Z

.field public final с:Landroid/graphics/Matrix;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x3

    .line 10
    :goto_0
    sput v0, Lcom/auris/widget/player/list/AAImageView;->I:I

    .line 11
    .line 12
    new-instance v0, Lׅ/у;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, v1}, Lׅ/у;-><init>(I)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/auris/widget/player/list/AAImageView;->J:Lׅ/у;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    new-array v2, v1, [I

    .line 7
    .line 8
    iput-object v2, p0, Lcom/auris/widget/player/list/AAImageView;->Р:[I

    .line 9
    .line 10
    new-instance v2, Landroid/graphics/RectF;

    .line 11
    .line 12
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v2, p0, Lcom/auris/widget/player/list/AAImageView;->p:Landroid/graphics/RectF;

    .line 16
    .line 17
    new-instance v2, Landroid/graphics/RectF;

    .line 18
    .line 19
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v2, Landroid/graphics/RectF;

    .line 23
    .line 24
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v2, p0, Lcom/auris/widget/player/list/AAImageView;->О:Landroid/graphics/RectF;

    .line 28
    .line 29
    new-instance v2, Landroid/graphics/Matrix;

    .line 30
    .line 31
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v2, p0, Lcom/auris/widget/player/list/AAImageView;->с:Landroid/graphics/Matrix;

    .line 35
    .line 36
    new-instance v2, Landroid/graphics/RectF;

    .line 37
    .line 38
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v2, p0, Lcom/auris/widget/player/list/AAImageView;->f:Landroid/graphics/RectF;

    .line 42
    .line 43
    new-instance v2, Landroid/graphics/RectF;

    .line 44
    .line 45
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v2, p0, Lcom/auris/widget/player/list/AAImageView;->g:Landroid/graphics/RectF;

    .line 49
    .line 50
    new-instance v2, Lׅ/К;

    .line 51
    .line 52
    invoke-direct {v2, v0, p0}, Lׅ/К;-><init>(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object v2, p0, Lcom/auris/widget/player/list/AAImageView;->G:Lׅ/К;

    .line 56
    .line 57
    sget-object v2, Lׅ/wa1;->B:[I

    .line 58
    .line 59
    invoke-virtual {p1, p2, v2, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    sget v3, Lcom/auris/widget/app/BasePowerWidgetApplication;->P:I

    .line 72
    .line 73
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    instance-of v4, v3, Lcom/auris/widget/app/BasePowerWidgetApplication;

    .line 78
    .line 79
    if-nez v4, :cond_0

    .line 80
    .line 81
    const-class v3, Lcom/auris/widget/app/BasePowerWidgetApplication;

    .line 82
    .line 83
    invoke-static {p1, v3}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Lcom/auris/widget/app/BasePowerWidgetApplication;

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    move-object p1, v3

    .line 91
    check-cast p1, Lcom/auris/widget/app/BasePowerWidgetApplication;

    .line 92
    .line 93
    :goto_0
    check-cast p1, Lcom/auris/app/base/BaseApplication;

    .line 94
    .line 95
    iget-object p1, p1, Lcom/auris/app/base/BaseApplication;->d:Lׅ/wv1;

    .line 96
    .line 97
    iput-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->s:Lׅ/wv1;

    .line 98
    .line 99
    iget-object v3, p0, Lcom/auris/widget/player/list/AAImageView;->Р:[I

    .line 100
    .line 101
    const/4 v4, 0x4

    .line 102
    invoke-static {p2, v4, p1, v2, v0}, Lcom/auris/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/wv1;Landroid/util/DisplayMetrics;I)I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    aput v4, v3, v0

    .line 107
    .line 108
    iput v4, p0, Lcom/auris/widget/player/list/AAImageView;->y:I

    .line 109
    .line 110
    iget-object v3, p0, Lcom/auris/widget/player/list/AAImageView;->Р:[I

    .line 111
    .line 112
    const/4 v4, 0x5

    .line 113
    invoke-static {p2, v4, p1, v2, v0}, Lcom/auris/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/wv1;Landroid/util/DisplayMetrics;I)I

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    const/4 v5, 0x1

    .line 118
    aput v4, v3, v5

    .line 119
    .line 120
    iget-object v3, p0, Lcom/auris/widget/player/list/AAImageView;->Р:[I

    .line 121
    .line 122
    const/4 v4, 0x6

    .line 123
    invoke-static {p2, v4, p1, v2, v0}, Lcom/auris/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/wv1;Landroid/util/DisplayMetrics;I)I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    const/4 v2, 0x2

    .line 128
    aput p1, v3, v2

    .line 129
    .line 130
    const/4 p1, 0x7

    .line 131
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    iput-boolean p1, p0, Lcom/auris/widget/player/list/AAImageView;->m:Z

    .line 136
    .line 137
    new-instance p1, Landroid/graphics/Paint;

    .line 138
    .line 139
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 140
    .line 141
    .line 142
    iput-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 143
    .line 144
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 145
    .line 146
    invoke-virtual {p1, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, v5}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1, v5}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 153
    .line 154
    .line 155
    const v3, 0x7fffffff

    .line 156
    .line 157
    .line 158
    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 159
    .line 160
    .line 161
    invoke-virtual {p2, v1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 162
    .line 163
    .line 164
    const/4 v1, -0x1

    .line 165
    invoke-virtual {p2, v5, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    const/16 v2, 0x8

    .line 170
    .line 171
    packed-switch v1, :pswitch_data_0

    .line 172
    .line 173
    .line 174
    :pswitch_0
    sget-object v1, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    .line 175
    .line 176
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/list/AAImageView;->X(I)V

    .line 181
    .line 182
    .line 183
    goto :goto_1

    .line 184
    :pswitch_1
    invoke-virtual {p0, v2}, Lcom/auris/widget/player/list/AAImageView;->X(I)V

    .line 185
    .line 186
    .line 187
    goto :goto_1

    .line 188
    :pswitch_2
    sget-object v1, Landroid/widget/ImageView$ScaleType;->CENTER_INSIDE:Landroid/widget/ImageView$ScaleType;

    .line 189
    .line 190
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/list/AAImageView;->X(I)V

    .line 195
    .line 196
    .line 197
    goto :goto_1

    .line 198
    :pswitch_3
    sget-object v1, Landroid/widget/ImageView$ScaleType;->CENTER:Landroid/widget/ImageView$ScaleType;

    .line 199
    .line 200
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/list/AAImageView;->X(I)V

    .line 205
    .line 206
    .line 207
    goto :goto_1

    .line 208
    :pswitch_4
    sget-object v1, Landroid/widget/ImageView$ScaleType;->FIT_END:Landroid/widget/ImageView$ScaleType;

    .line 209
    .line 210
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/list/AAImageView;->X(I)V

    .line 215
    .line 216
    .line 217
    goto :goto_1

    .line 218
    :pswitch_5
    sget-object v1, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    .line 219
    .line 220
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/list/AAImageView;->X(I)V

    .line 225
    .line 226
    .line 227
    goto :goto_1

    .line 228
    :pswitch_6
    sget-object v1, Landroid/widget/ImageView$ScaleType;->FIT_START:Landroid/widget/ImageView$ScaleType;

    .line 229
    .line 230
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/list/AAImageView;->X(I)V

    .line 235
    .line 236
    .line 237
    goto :goto_1

    .line 238
    :pswitch_7
    sget-object v1, Landroid/widget/ImageView$ScaleType;->FIT_XY:Landroid/widget/ImageView$ScaleType;

    .line 239
    .line 240
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 241
    .line 242
    .line 243
    move-result v1

    .line 244
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/list/AAImageView;->X(I)V

    .line 245
    .line 246
    .line 247
    goto :goto_1

    .line 248
    :pswitch_8
    sget-object v1, Landroid/widget/ImageView$ScaleType;->MATRIX:Landroid/widget/ImageView$ScaleType;

    .line 249
    .line 250
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/list/AAImageView;->X(I)V

    .line 255
    .line 256
    .line 257
    :goto_1
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    if-eqz v1, :cond_2

    .line 262
    .line 263
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    instance-of v3, v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 268
    .line 269
    if-eqz v3, :cond_2

    .line 270
    .line 271
    check-cast v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 272
    .line 273
    invoke-virtual {v1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    if-eqz v1, :cond_2

    .line 278
    .line 279
    new-instance v3, Lׅ/ah;

    .line 280
    .line 281
    const-string v4, ""

    .line 282
    .line 283
    const/4 v6, 0x0

    .line 284
    invoke-direct {v3, v6, v5, v4}, Lׅ/bh;-><init>(Lׅ/i;ZLjava/lang/String;)V

    .line 285
    .line 286
    .line 287
    iput-object v1, v3, Lׅ/bh;->В:Landroid/graphics/Bitmap;

    .line 288
    .line 289
    iget-object v4, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 290
    .line 291
    if-ne v4, v3, :cond_1

    .line 292
    .line 293
    goto :goto_2

    .line 294
    :cond_1
    invoke-virtual {p0, v1, v3, v0}, Lcom/auris/widget/player/list/AAImageView;->Х(Landroid/graphics/Bitmap;Lׅ/bh;I)Z

    .line 295
    .line 296
    .line 297
    :cond_2
    :goto_2
    const/16 v1, 0x9

    .line 298
    .line 299
    invoke-virtual {p2, v1, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    iput v1, p0, Lcom/auris/widget/player/list/AAImageView;->w:I

    .line 304
    .line 305
    invoke-virtual {p2, v2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 310
    .line 311
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->r(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    iput-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->v:Landroid/graphics/PorterDuff$Mode;

    .line 316
    .line 317
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 318
    .line 319
    .line 320
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->w:I

    .line 321
    .line 322
    if-eqz p2, :cond_3

    .line 323
    .line 324
    new-instance p2, Landroid/graphics/PorterDuffColorFilter;

    .line 325
    .line 326
    iget v1, p0, Lcom/auris/widget/player/list/AAImageView;->w:I

    .line 327
    .line 328
    invoke-direct {p2, v1, v0}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 332
    .line 333
    .line 334
    :cond_3
    new-instance p2, Landroid/graphics/Paint;

    .line 335
    .line 336
    invoke-direct {p2, p1}, Landroid/graphics/Paint;-><init>(Landroid/graphics/Paint;)V

    .line 337
    .line 338
    .line 339
    iput-object p2, p0, Lcom/auris/widget/player/list/AAImageView;->h:Landroid/graphics/Paint;

    .line 340
    .line 341
    invoke-virtual {p0, v5}, Landroid/view/View;->setWillNotCacheDrawing(Z)V

    .line 342
    .line 343
    .line 344
    sget-object p1, Lcom/auris/widget/player/list/AAImageView;->J:Lׅ/у;

    .line 345
    .line 346
    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 347
    .line 348
    .line 349
    return-void

    .line 350
    nop

    .line 351
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static К(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix;FFIZ)V
    .locals 4

    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    packed-switch p5, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    :pswitch_0
    iget p5, p1, Landroid/graphics/RectF;->right:F

    .line 8
    .line 9
    const/high16 p6, 0x41800000    # 16.0f

    .line 10
    .line 11
    add-float/2addr p5, p6

    .line 12
    iget p6, p1, Landroid/graphics/RectF;->bottom:F

    .line 13
    .line 14
    cmpl-float p5, p5, p6

    .line 15
    .line 16
    if-ltz p5, :cond_1

    .line 17
    .line 18
    invoke-virtual {p2}, Landroid/graphics/Matrix;->reset()V

    .line 19
    .line 20
    .line 21
    iget p5, p1, Landroid/graphics/RectF;->right:F

    .line 22
    .line 23
    div-float/2addr p3, p5

    .line 24
    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    .line 25
    .line 26
    mul-float p1, p1, p3

    .line 27
    .line 28
    cmpl-float p6, p1, p4

    .line 29
    .line 30
    if-lez p6, :cond_0

    .line 31
    .line 32
    move p6, p4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move p6, p1

    .line 35
    :goto_0
    mul-float p5, p5, p3

    .line 36
    .line 37
    sub-float v2, p4, p6

    .line 38
    .line 39
    mul-float v2, v2, v0

    .line 40
    .line 41
    add-float/2addr p5, v1

    .line 42
    add-float/2addr p6, v2

    .line 43
    invoke-virtual {p0, v1, v2, p5, p6}, Landroid/graphics/RectF;->set(FFFF)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, p3, p3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 47
    .line 48
    .line 49
    sub-float/2addr p4, p1

    .line 50
    mul-float p4, p4, v0

    .line 51
    .line 52
    invoke-virtual {p2, v1, p4}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    invoke-virtual {p0, v1, v1, p3, p4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 57
    .line 58
    .line 59
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->CENTER:Landroid/graphics/Matrix$ScaleToFit;

    .line 60
    .line 61
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, p0}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 68
    .line 69
    .line 70
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 71
    .line 72
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :pswitch_1
    const/4 p6, 0x0

    .line 77
    goto :goto_2

    .line 78
    :pswitch_2
    invoke-virtual {p2}, Landroid/graphics/Matrix;->reset()V

    .line 79
    .line 80
    .line 81
    iget p5, p1, Landroid/graphics/RectF;->right:F

    .line 82
    .line 83
    cmpg-float p6, p5, p3

    .line 84
    .line 85
    if-gtz p6, :cond_2

    .line 86
    .line 87
    iget p6, p1, Landroid/graphics/RectF;->bottom:F

    .line 88
    .line 89
    cmpg-float p6, p6, p4

    .line 90
    .line 91
    if-gtz p6, :cond_2

    .line 92
    .line 93
    const/high16 p5, 0x3f800000    # 1.0f

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    div-float p5, p3, p5

    .line 97
    .line 98
    iget p6, p1, Landroid/graphics/RectF;->bottom:F

    .line 99
    .line 100
    div-float p6, p4, p6

    .line 101
    .line 102
    invoke-static {p5, p6}, Ljava/lang/Math;->min(FF)F

    .line 103
    .line 104
    .line 105
    move-result p5

    .line 106
    :goto_1
    iget p6, p1, Landroid/graphics/RectF;->right:F

    .line 107
    .line 108
    mul-float p6, p6, p5

    .line 109
    .line 110
    sub-float/2addr p3, p6

    .line 111
    mul-float p3, p3, v0

    .line 112
    .line 113
    add-float/2addr p3, v0

    .line 114
    float-to-int p3, p3

    .line 115
    int-to-float p3, p3

    .line 116
    iget p6, p1, Landroid/graphics/RectF;->bottom:F

    .line 117
    .line 118
    mul-float p6, p6, p5

    .line 119
    .line 120
    sub-float/2addr p4, p6

    .line 121
    mul-float p4, p4, v0

    .line 122
    .line 123
    add-float/2addr p4, v0

    .line 124
    float-to-int p4, p4

    .line 125
    int-to-float p4, p4

    .line 126
    invoke-virtual {p2, p5, p5}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2, p3, p4}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p2, p0}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 136
    .line 137
    .line 138
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 139
    .line 140
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :goto_2
    :pswitch_3
    invoke-virtual {p2}, Landroid/graphics/Matrix;->reset()V

    .line 145
    .line 146
    .line 147
    if-eqz p6, :cond_4

    .line 148
    .line 149
    iget p5, p1, Landroid/graphics/RectF;->right:F

    .line 150
    .line 151
    div-float/2addr p3, p5

    .line 152
    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    .line 153
    .line 154
    mul-float p1, p1, p3

    .line 155
    .line 156
    cmpl-float p6, p1, p4

    .line 157
    .line 158
    if-lez p6, :cond_3

    .line 159
    .line 160
    move p6, p4

    .line 161
    goto :goto_3

    .line 162
    :cond_3
    move p6, p1

    .line 163
    :goto_3
    mul-float p5, p5, p3

    .line 164
    .line 165
    const/4 v2, 0x0

    .line 166
    goto :goto_6

    .line 167
    :cond_4
    iget p5, p1, Landroid/graphics/RectF;->bottom:F

    .line 168
    .line 169
    iget p1, p1, Landroid/graphics/RectF;->right:F

    .line 170
    .line 171
    cmpl-float p6, p5, p1

    .line 172
    .line 173
    if-ltz p6, :cond_6

    .line 174
    .line 175
    div-float p6, p3, p1

    .line 176
    .line 177
    mul-float p5, p5, p6

    .line 178
    .line 179
    mul-float p1, p1, p6

    .line 180
    .line 181
    cmpl-float v1, p5, p4

    .line 182
    .line 183
    if-lez v1, :cond_5

    .line 184
    .line 185
    move v1, p1

    .line 186
    move v2, p4

    .line 187
    goto :goto_5

    .line 188
    :cond_5
    move v1, p1

    .line 189
    :goto_4
    move v2, p5

    .line 190
    goto :goto_5

    .line 191
    :cond_6
    div-float p6, p4, p5

    .line 192
    .line 193
    mul-float p5, p5, p6

    .line 194
    .line 195
    mul-float p1, p1, p6

    .line 196
    .line 197
    cmpl-float v1, p1, p3

    .line 198
    .line 199
    if-lez v1, :cond_5

    .line 200
    .line 201
    move v1, p3

    .line 202
    goto :goto_4

    .line 203
    :goto_5
    sub-float v3, p3, v1

    .line 204
    .line 205
    mul-float v3, v3, v0

    .line 206
    .line 207
    sub-float/2addr p3, p1

    .line 208
    mul-float p1, p3, v0

    .line 209
    .line 210
    move p3, p6

    .line 211
    move p6, v2

    .line 212
    move v2, p1

    .line 213
    move p1, p5

    .line 214
    move p5, v1

    .line 215
    move v1, v3

    .line 216
    :goto_6
    sub-float v3, p4, p6

    .line 217
    .line 218
    mul-float v3, v3, v0

    .line 219
    .line 220
    add-float/2addr p5, v1

    .line 221
    add-float/2addr p6, v3

    .line 222
    invoke-virtual {p0, v1, v3, p5, p6}, Landroid/graphics/RectF;->set(FFFF)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p2, p3, p3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 226
    .line 227
    .line 228
    sub-float/2addr p4, p1

    .line 229
    mul-float p4, p4, v0

    .line 230
    .line 231
    invoke-virtual {p2, v2, p4}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :pswitch_4
    invoke-virtual {p0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 236
    .line 237
    .line 238
    iget p5, p1, Landroid/graphics/RectF;->right:F

    .line 239
    .line 240
    sub-float/2addr p3, p5

    .line 241
    mul-float p3, p3, v0

    .line 242
    .line 243
    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    .line 244
    .line 245
    sub-float/2addr p4, p1

    .line 246
    mul-float p4, p4, v0

    .line 247
    .line 248
    invoke-virtual {p0, p3, p4}, Landroid/graphics/RectF;->offsetTo(FF)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p2}, Landroid/graphics/Matrix;->reset()V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p2, p3, p4}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 255
    .line 256
    .line 257
    return-void

    .line 258
    :pswitch_5
    invoke-virtual {p0, v1, v1, p3, p4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 259
    .line 260
    .line 261
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->END:Landroid/graphics/Matrix$ScaleToFit;

    .line 262
    .line 263
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 264
    .line 265
    .line 266
    invoke-virtual {p0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {p2, p0}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 270
    .line 271
    .line 272
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 273
    .line 274
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 275
    .line 276
    .line 277
    return-void

    .line 278
    :pswitch_6
    invoke-virtual {p0, v1, v1, p3, p4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 279
    .line 280
    .line 281
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->START:Landroid/graphics/Matrix$ScaleToFit;

    .line 282
    .line 283
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 284
    .line 285
    .line 286
    invoke-virtual {p0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p2, p0}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 290
    .line 291
    .line 292
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 293
    .line 294
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 295
    .line 296
    .line 297
    return-void

    .line 298
    :pswitch_7
    invoke-virtual {p0, v1, v1, p3, p4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p2}, Landroid/graphics/Matrix;->reset()V

    .line 302
    .line 303
    .line 304
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 305
    .line 306
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 307
    .line 308
    .line 309
    return-void

    .line 310
    nop

    .line 311
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static х(Landroid/content/res/TypedArray;ILׅ/wv1;Landroid/util/DisplayMetrics;I)I
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->getType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, -0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    sget-object v0, Lׅ/rx1;->А:Landroid/util/TypedValue;

    .line 12
    .line 13
    iget-object v1, p2, Lׅ/wv1;->A:Landroid/content/res/Resources$Theme;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget p0, p0, Landroid/util/TypedValue;->data:I

    .line 20
    .line 21
    invoke-virtual {v1, p0, v0, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_5

    .line 26
    .line 27
    iget p0, v0, Landroid/util/TypedValue;->data:I

    .line 28
    .line 29
    if-eqz p0, :cond_5

    .line 30
    .line 31
    int-to-float p1, p4

    .line 32
    invoke-virtual {p2, p0, p1}, Lׅ/wv1;->B(IF)F

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    cmpg-float p1, p0, v3

    .line 37
    .line 38
    if-gez p1, :cond_0

    .line 39
    .line 40
    return v2

    .line 41
    :cond_0
    iget p1, p3, Landroid/util/DisplayMetrics;->density:F

    .line 42
    .line 43
    mul-float p0, p0, p1

    .line 44
    .line 45
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :cond_1
    const/4 v1, 0x1

    .line 51
    if-eq v0, v1, :cond_3

    .line 52
    .line 53
    const/16 v1, 0x12

    .line 54
    .line 55
    if-ne v0, v1, :cond_2

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    if-eqz v0, :cond_5

    .line 59
    .line 60
    invoke-virtual {p0, p1, p4}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    return p0

    .line 65
    :cond_3
    :goto_0
    invoke-virtual {p0, p1, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_5

    .line 70
    .line 71
    int-to-float p1, p4

    .line 72
    invoke-virtual {p2, p0, p1}, Lׅ/wv1;->B(IF)F

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    cmpg-float p1, p0, v3

    .line 77
    .line 78
    if-gez p1, :cond_4

    .line 79
    .line 80
    return v2

    .line 81
    :cond_4
    iget p1, p3, Landroid/util/DisplayMetrics;->density:F

    .line 82
    .line 83
    mul-float p0, p0, p1

    .line 84
    .line 85
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    return p0

    .line 90
    :cond_5
    return p4
.end method


# virtual methods
.method public final A(Z)V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/auris/widget/player/list/AAImageView;->р:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget v1, p0, Lcom/auris/widget/player/list/AAImageView;->O:I

    .line 16
    .line 17
    int-to-float v5, v1

    .line 18
    iget v1, p0, Lcom/auris/widget/player/list/AAImageView;->о:I

    .line 19
    .line 20
    int-to-float v6, v1

    .line 21
    iget v7, p0, Lcom/auris/widget/player/list/AAImageView;->P:I

    .line 22
    .line 23
    const/4 v8, 0x1

    .line 24
    iget-object v2, p0, Lcom/auris/widget/player/list/AAImageView;->p:Landroid/graphics/RectF;

    .line 25
    .line 26
    iget-object v3, p0, Lcom/auris/widget/player/list/AAImageView;->О:Landroid/graphics/RectF;

    .line 27
    .line 28
    iget-object v4, p0, Lcom/auris/widget/player/list/AAImageView;->с:Landroid/graphics/Matrix;

    .line 29
    .line 30
    invoke-static/range {v2 .. v8}, Lcom/auris/widget/player/list/AAImageView;->К(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix;FFIZ)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v4}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 34
    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->x:Lׅ/bh;

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    iget p1, p0, Lcom/auris/widget/player/list/AAImageView;->O:I

    .line 43
    .line 44
    int-to-float v8, p1

    .line 45
    iget p1, p0, Lcom/auris/widget/player/list/AAImageView;->о:I

    .line 46
    .line 47
    int-to-float v9, p1

    .line 48
    iget v10, p0, Lcom/auris/widget/player/list/AAImageView;->P:I

    .line 49
    .line 50
    const/4 v11, 0x1

    .line 51
    iget-object v5, p0, Lcom/auris/widget/player/list/AAImageView;->f:Landroid/graphics/RectF;

    .line 52
    .line 53
    iget-object v6, p0, Lcom/auris/widget/player/list/AAImageView;->g:Landroid/graphics/RectF;

    .line 54
    .line 55
    iget-object v7, p0, Lcom/auris/widget/player/list/AAImageView;->с:Landroid/graphics/Matrix;

    .line 56
    .line 57
    invoke-static/range {v5 .. v11}, Lcom/auris/widget/player/list/AAImageView;->К(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix;FFIZ)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->h:Landroid/graphics/Paint;

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/graphics/Paint;->getShader()Landroid/graphics/Shader;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    invoke-virtual {p1, v4}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    invoke-virtual {p0}, Lcom/auris/widget/player/list/AAImageView;->invalidateOutline()V

    .line 72
    .line 73
    .line 74
    :cond_3
    :goto_0
    return-void
.end method

.method public final B()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auris/widget/player/list/AAImageView;->k:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final C()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/auris/widget/player/list/AAImageView;->l:I

    .line 3
    .line 4
    return-void
.end method

.method public final E0(Landroid/graphics/Bitmap;IZ)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auris/widget/player/list/AAImageView;->l:I

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    if-eqz p2, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    instance-of p2, p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 19
    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-object p1, v1

    .line 30
    :goto_0
    iput v0, p0, Lcom/auris/widget/player/list/AAImageView;->H:I

    .line 31
    .line 32
    iget-object p2, p0, Lcom/auris/widget/player/list/AAImageView;->Р:[I

    .line 33
    .line 34
    aget p2, p2, v0

    .line 35
    .line 36
    iput p2, p0, Lcom/auris/widget/player/list/AAImageView;->y:I

    .line 37
    .line 38
    const/4 v0, -0x1

    .line 39
    if-ne p2, v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    div-int/lit8 p2, p2, 0x2

    .line 46
    .line 47
    :cond_2
    iput p2, p0, Lcom/auris/widget/player/list/AAImageView;->K:I

    .line 48
    .line 49
    invoke-virtual {p0, p1, v1, p3}, Lcom/auris/widget/player/list/AAImageView;->Х(Landroid/graphics/Bitmap;Lׅ/bh;I)Z

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final H0(Lׅ/zn1;IZ)V
    .locals 7

    .line 1
    iget-object p1, p1, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/K;

    .line 4
    .line 5
    if-eqz p1, :cond_4

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->b:Lׅ/K;

    .line 8
    .line 9
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->y:I

    .line 10
    .line 11
    iput p2, p0, Lcom/auris/widget/player/list/AAImageView;->e:I

    .line 12
    .line 13
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->K:I

    .line 14
    .line 15
    iput p2, p0, Lcom/auris/widget/player/list/AAImageView;->d:I

    .line 16
    .line 17
    iget-object p2, p1, Lׅ/K;->В:[I

    .line 18
    .line 19
    iput-object p2, p0, Lcom/auris/widget/player/list/AAImageView;->Р:[I

    .line 20
    .line 21
    iget-boolean p2, p1, Lׅ/K;->B:Z

    .line 22
    .line 23
    if-nez p2, :cond_1

    .line 24
    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v6, p0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    iput-boolean p2, p0, Lcom/auris/widget/player/list/AAImageView;->m:Z

    .line 31
    .line 32
    if-eqz p2, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->i:Lׅ/j;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    iget-object p2, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 39
    .line 40
    if-eqz p2, :cond_0

    .line 41
    .line 42
    invoke-virtual {p2}, Lׅ/bh;->B()Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-eqz p2, :cond_0

    .line 47
    .line 48
    iget v4, p0, Lcom/auris/widget/player/list/AAImageView;->j:I

    .line 49
    .line 50
    iget-wide v2, p0, Lcom/auris/widget/player/list/AAImageView;->k:J

    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    const/16 v1, 0x63

    .line 54
    .line 55
    move-object v6, p0

    .line 56
    invoke-virtual/range {v0 .. v6}, Lׅ/j;->B(IJIILׅ/t;)V

    .line 57
    .line 58
    .line 59
    :goto_1
    if-nez p3, :cond_5

    .line 60
    .line 61
    iget p2, p1, Lׅ/K;->A:I

    .line 62
    .line 63
    iget p3, v6, Lcom/auris/widget/player/list/AAImageView;->w:I

    .line 64
    .line 65
    if-eq p2, p3, :cond_5

    .line 66
    .line 67
    iget-object p2, v6, Lcom/auris/widget/player/list/AAImageView;->t:[F

    .line 68
    .line 69
    if-eqz p2, :cond_2

    .line 70
    .line 71
    iget-object p2, v6, Lcom/auris/widget/player/list/AAImageView;->u:[F

    .line 72
    .line 73
    if-nez p2, :cond_3

    .line 74
    .line 75
    :cond_2
    const/4 p2, 0x4

    .line 76
    new-array v0, p2, [F

    .line 77
    .line 78
    iput-object v0, v6, Lcom/auris/widget/player/list/AAImageView;->t:[F

    .line 79
    .line 80
    new-array p2, p2, [F

    .line 81
    .line 82
    iput-object p2, v6, Lcom/auris/widget/player/list/AAImageView;->u:[F

    .line 83
    .line 84
    :cond_3
    iget-object p2, v6, Lcom/auris/widget/player/list/AAImageView;->t:[F

    .line 85
    .line 86
    invoke-static {p3, p2}, Lcom/auris/utils/AUtils;->Х(I[F)V

    .line 87
    .line 88
    .line 89
    iget p1, p1, Lׅ/K;->A:I

    .line 90
    .line 91
    iget-object p2, v6, Lcom/auris/widget/player/list/AAImageView;->u:[F

    .line 92
    .line 93
    invoke-static {p1, p2}, Lcom/auris/utils/AUtils;->Х(I[F)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_4
    move-object v6, p0

    .line 98
    :cond_5
    return-void
.end method

.method public final L()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auris/widget/player/list/AAImageView;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public final M()V
    .locals 9

    .line 1
    iget v0, p0, Lcom/auris/widget/player/list/AAImageView;->l:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_3

    .line 5
    .line 6
    iget v6, p0, Lcom/auris/widget/player/list/AAImageView;->j:I

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auris/widget/player/list/AAImageView;->i:Lׅ/j;

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    iget-boolean v3, p0, Lcom/auris/widget/player/list/AAImageView;->m:Z

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x2

    .line 19
    :goto_0
    iget-object v3, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    or-int/lit8 v1, v1, 0x20

    .line 24
    .line 25
    :cond_1
    move v3, v1

    .line 26
    iget-wide v4, p0, Lcom/auris/widget/player/list/AAImageView;->k:J

    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    move-object v8, p0

    .line 30
    invoke-virtual/range {v2 .. v8}, Lׅ/j;->B(IJIILׅ/t;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    move-object v8, p0

    .line 35
    :goto_1
    iput v0, v8, Lcom/auris/widget/player/list/AAImageView;->l:I

    .line 36
    .line 37
    return-void

    .line 38
    :cond_3
    move-object v8, p0

    .line 39
    return-void
.end method

.method public final N(Lׅ/zn1;ZII)V
    .locals 3

    .line 1
    const/4 p1, 0x0

    .line 2
    iput p1, p0, Lcom/auris/widget/player/list/AAImageView;->E:I

    .line 3
    .line 4
    iget-object p3, p0, Lcom/auris/widget/player/list/AAImageView;->b:Lׅ/K;

    .line 5
    .line 6
    if-nez p3, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object p4, p0, Lcom/auris/widget/player/list/AAImageView;->v:Landroid/graphics/PorterDuff$Mode;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object v1, p0, Lcom/auris/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 13
    .line 14
    if-eqz p2, :cond_3

    .line 15
    .line 16
    iget-object p2, p3, Lׅ/K;->В:[I

    .line 17
    .line 18
    iget v2, p0, Lcom/auris/widget/player/list/AAImageView;->H:I

    .line 19
    .line 20
    aget v2, p2, v2

    .line 21
    .line 22
    iput v2, p0, Lcom/auris/widget/player/list/AAImageView;->y:I

    .line 23
    .line 24
    iput-object p2, p0, Lcom/auris/widget/player/list/AAImageView;->Р:[I

    .line 25
    .line 26
    iget-boolean p2, p3, Lׅ/K;->B:Z

    .line 27
    .line 28
    if-nez p2, :cond_1

    .line 29
    .line 30
    iput-boolean p1, p0, Lcom/auris/widget/player/list/AAImageView;->m:Z

    .line 31
    .line 32
    :cond_1
    iget-boolean p1, p3, Lׅ/K;->А:Z

    .line 33
    .line 34
    iput-boolean p1, p0, Lcom/auris/widget/player/list/AAImageView;->z:Z

    .line 35
    .line 36
    iget p1, p3, Lׅ/K;->A:I

    .line 37
    .line 38
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->w:I

    .line 39
    .line 40
    if-eq p1, p2, :cond_5

    .line 41
    .line 42
    iput p1, p0, Lcom/auris/widget/player/list/AAImageView;->w:I

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    new-instance p1, Landroid/graphics/PorterDuffColorFilter;

    .line 47
    .line 48
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->w:I

    .line 49
    .line 50
    invoke-direct {p1, p2, p4}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    iget p1, p0, Lcom/auris/widget/player/list/AAImageView;->e:I

    .line 62
    .line 63
    iput p1, p0, Lcom/auris/widget/player/list/AAImageView;->y:I

    .line 64
    .line 65
    iget p1, p3, Lׅ/K;->A:I

    .line 66
    .line 67
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->w:I

    .line 68
    .line 69
    if-eq p1, p2, :cond_5

    .line 70
    .line 71
    if-eqz p2, :cond_4

    .line 72
    .line 73
    new-instance p1, Landroid/graphics/PorterDuffColorFilter;

    .line 74
    .line 75
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->w:I

    .line 76
    .line 77
    invoke-direct {p1, p2, p4}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 85
    .line 86
    .line 87
    :cond_5
    :goto_0
    iget-boolean p1, p0, Lcom/auris/widget/player/list/AAImageView;->р:Z

    .line 88
    .line 89
    if-eqz p1, :cond_7

    .line 90
    .line 91
    iget p1, p0, Lcom/auris/widget/player/list/AAImageView;->y:I

    .line 92
    .line 93
    const/4 p2, -0x1

    .line 94
    if-ne p1, p2, :cond_6

    .line 95
    .line 96
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    div-int/lit8 p1, p1, 0x2

    .line 101
    .line 102
    :cond_6
    iput p1, p0, Lcom/auris/widget/player/list/AAImageView;->K:I

    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/auris/widget/player/list/AAImageView;->invalidateOutline()V

    .line 105
    .line 106
    .line 107
    :cond_7
    iput-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->b:Lׅ/K;

    .line 108
    .line 109
    return-void
.end method

.method public final O0(Lׅ/j;IJII)V
    .locals 3

    .line 1
    iput p5, p0, Lcom/auris/widget/player/list/AAImageView;->r:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->i:Lׅ/j;

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/bh;->B:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->D:Ljava/lang/String;

    .line 13
    .line 14
    iget p1, p0, Lcom/auris/widget/player/list/AAImageView;->j:I

    .line 15
    .line 16
    if-ne p1, p2, :cond_0

    .line 17
    .line 18
    iget-wide v1, p0, Lcom/auris/widget/player/list/AAImageView;->k:J

    .line 19
    .line 20
    cmp-long p1, v1, p3

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->G:Lׅ/К;

    .line 25
    .line 26
    invoke-virtual {p1, v0, v0}, Lׅ/h5;->Н(ZZ)Lׅ/h5;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/auris/widget/player/list/AAImageView;->y()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/auris/widget/player/list/AAImageView;->А()V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->x:Lׅ/bh;

    .line 42
    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/list/AAImageView;->у(Z)V

    .line 46
    .line 47
    .line 48
    :cond_3
    iput p2, p0, Lcom/auris/widget/player/list/AAImageView;->j:I

    .line 49
    .line 50
    iput-wide p3, p0, Lcom/auris/widget/player/list/AAImageView;->k:J

    .line 51
    .line 52
    iput v0, p0, Lcom/auris/widget/player/list/AAImageView;->l:I

    .line 53
    .line 54
    iput p6, p0, Lcom/auris/widget/player/list/AAImageView;->H:I

    .line 55
    .line 56
    iput p5, p0, Lcom/auris/widget/player/list/AAImageView;->r:I

    .line 57
    .line 58
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->Р:[I

    .line 59
    .line 60
    aget p1, p1, p6

    .line 61
    .line 62
    iput p1, p0, Lcom/auris/widget/player/list/AAImageView;->y:I

    .line 63
    .line 64
    const/4 p2, -0x1

    .line 65
    if-ne p1, p2, :cond_4

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    div-int/lit8 p1, p1, 0x2

    .line 72
    .line 73
    :cond_4
    iput p1, p0, Lcom/auris/widget/player/list/AAImageView;->K:I

    .line 74
    .line 75
    return-void
.end method

.method public final V0(Lׅ/zn1;F)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->b:Lׅ/K;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    iget-object v0, p1, Lׅ/K;->В:[I

    .line 7
    .line 8
    iget v1, p0, Lcom/auris/widget/player/list/AAImageView;->H:I

    .line 9
    .line 10
    aget v0, v0, v1

    .line 11
    .line 12
    const/4 v1, -0x1

    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    div-int/lit8 v0, v0, 0x2

    .line 20
    .line 21
    :cond_1
    iget v1, p0, Lcom/auris/widget/player/list/AAImageView;->d:I

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    if-eq v0, v1, :cond_2

    .line 25
    .line 26
    invoke-static {v1, v0, p2}, Lcom/auris/utils/Utils;->X(IIF)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput v0, p0, Lcom/auris/widget/player/list/AAImageView;->K:I

    .line 31
    .line 32
    iput v0, p0, Lcom/auris/widget/player/list/AAImageView;->y:I

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 v0, 0x0

    .line 37
    :goto_0
    iget v1, p0, Lcom/auris/widget/player/list/AAImageView;->w:I

    .line 38
    .line 39
    iget p1, p1, Lׅ/K;->A:I

    .line 40
    .line 41
    if-eq v1, p1, :cond_3

    .line 42
    .line 43
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->t:[F

    .line 44
    .line 45
    iget-object v1, p0, Lcom/auris/widget/player/list/AAImageView;->u:[F

    .line 46
    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    sget-object v0, Lׅ/rx1;->К:[F

    .line 52
    .line 53
    invoke-static {p1, v1, p2, v0}, Lcom/auris/utils/AUtils;->l([F[FF[F)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    new-instance p2, Landroid/graphics/PorterDuffColorFilter;

    .line 58
    .line 59
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->v:Landroid/graphics/PorterDuff$Mode;

    .line 60
    .line 61
    invoke-direct {p2, p1, v0}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    move v2, v0

    .line 71
    :goto_1
    if-eqz v2, :cond_4

    .line 72
    .line 73
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 74
    .line 75
    .line 76
    :cond_4
    :goto_2
    return-void
.end method

.method public final X(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auris/widget/player/list/AAImageView;->P:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/auris/widget/player/list/AAImageView;->P:I

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/list/AAImageView;->A(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final c0(Lׅ/uu0;Lׅ/f71;)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auris/widget/player/list/AAImageView;->k:J

    .line 2
    .line 3
    iput-wide v0, p1, Lׅ/uu0;->В:J

    .line 4
    .line 5
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->j:I

    .line 6
    .line 7
    iput p2, p1, Lׅ/uu0;->B:I

    .line 8
    .line 9
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->r:I

    .line 10
    .line 11
    iput p2, p1, Lׅ/uu0;->А:I

    .line 12
    .line 13
    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final invalidateOutline()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/auris/widget/player/list/AAImageView;->р:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0}, Landroid/view/View;->invalidateOutline()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final k0(Lׅ/zn1;ILandroid/util/AttributeSet;IIILׅ/zn1;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p6

    .line 5
    iget-object v0, p1, Lׅ/zn1;->С:Lׅ/zn1;

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lׅ/K;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Lׅ/K;

    .line 14
    .line 15
    invoke-direct {v1}, Lׅ/K;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->Р:[I

    .line 21
    .line 22
    iput-object v0, v1, Lׅ/K;->В:[I

    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/auris/widget/player/list/AAImageView;->m:Z

    .line 25
    .line 26
    iput-boolean v0, v1, Lׅ/K;->B:Z

    .line 27
    .line 28
    iget v0, p0, Lcom/auris/widget/player/list/AAImageView;->w:I

    .line 29
    .line 30
    iput v0, v1, Lׅ/K;->A:I

    .line 31
    .line 32
    iget-boolean v0, p0, Lcom/auris/widget/player/list/AAImageView;->z:Z

    .line 33
    .line 34
    iput-boolean v0, v1, Lׅ/K;->А:Z

    .line 35
    .line 36
    :cond_0
    const v0, 0x7f0d0133

    .line 37
    .line 38
    .line 39
    const/4 v2, 0x3

    .line 40
    if-ne p2, v0, :cond_1

    .line 41
    .line 42
    iget p2, p1, Lׅ/zn1;->о:I

    .line 43
    .line 44
    if-nez p2, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    if-eqz p7, :cond_2

    .line 48
    .line 49
    iget-object p2, p7, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p2, Lׅ/K;

    .line 52
    .line 53
    if-eqz p2, :cond_2

    .line 54
    .line 55
    new-instance p7, Lׅ/K;

    .line 56
    .line 57
    invoke-direct {p7}, Lׅ/K;-><init>()V

    .line 58
    .line 59
    .line 60
    iget-object v0, p2, Lׅ/K;->В:[I

    .line 61
    .line 62
    invoke-virtual {v0}, [I->clone()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, [I

    .line 67
    .line 68
    iput-object v0, p7, Lׅ/K;->В:[I

    .line 69
    .line 70
    iget-boolean v0, p2, Lׅ/K;->B:Z

    .line 71
    .line 72
    iput-boolean v0, p7, Lׅ/K;->B:Z

    .line 73
    .line 74
    iget v0, p2, Lׅ/K;->A:I

    .line 75
    .line 76
    iput v0, p7, Lׅ/K;->A:I

    .line 77
    .line 78
    iget-boolean p2, p2, Lׅ/K;->А:Z

    .line 79
    .line 80
    iput-boolean p2, p7, Lׅ/K;->А:Z

    .line 81
    .line 82
    move-object v1, p7

    .line 83
    goto :goto_0

    .line 84
    :cond_2
    const/4 p2, 0x0

    .line 85
    move-object v1, p2

    .line 86
    :goto_0
    if-nez v1, :cond_3

    .line 87
    .line 88
    new-instance v1, Lׅ/K;

    .line 89
    .line 90
    invoke-direct {v1}, Lׅ/K;-><init>()V

    .line 91
    .line 92
    .line 93
    new-array p2, v2, [I

    .line 94
    .line 95
    iput-object p2, v1, Lׅ/K;->В:[I

    .line 96
    .line 97
    :cond_3
    :goto_1
    iput-object v1, p1, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 98
    .line 99
    sget-object p1, Lׅ/wa1;->А:[I

    .line 100
    .line 101
    invoke-virtual {p6, p3, p1, p4, p5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    iget-object p3, v1, Lׅ/K;->В:[I

    .line 114
    .line 115
    const/4 p4, 0x0

    .line 116
    aget p5, p3, p4

    .line 117
    .line 118
    const/4 p6, 0x1

    .line 119
    iget-object p7, p0, Lcom/auris/widget/player/list/AAImageView;->s:Lׅ/wv1;

    .line 120
    .line 121
    invoke-static {p1, p6, p7, p2, p5}, Lcom/auris/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/wv1;Landroid/util/DisplayMetrics;I)I

    .line 122
    .line 123
    .line 124
    move-result p5

    .line 125
    aput p5, p3, p4

    .line 126
    .line 127
    iget-object p3, v1, Lׅ/K;->В:[I

    .line 128
    .line 129
    aget p5, p3, p6

    .line 130
    .line 131
    const/4 v0, 0x2

    .line 132
    invoke-static {p1, v0, p7, p2, p5}, Lcom/auris/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/wv1;Landroid/util/DisplayMetrics;I)I

    .line 133
    .line 134
    .line 135
    move-result p5

    .line 136
    aput p5, p3, p6

    .line 137
    .line 138
    iget-object p3, v1, Lׅ/K;->В:[I

    .line 139
    .line 140
    aget p5, p3, v0

    .line 141
    .line 142
    invoke-static {p1, v2, p7, p2, p5}, Lcom/auris/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/wv1;Landroid/util/DisplayMetrics;I)I

    .line 143
    .line 144
    .line 145
    move-result p2

    .line 146
    aput p2, p3, v0

    .line 147
    .line 148
    const/4 p2, 0x4

    .line 149
    iget-boolean p3, v1, Lׅ/K;->B:Z

    .line 150
    .line 151
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 152
    .line 153
    .line 154
    move-result p2

    .line 155
    iput-boolean p2, v1, Lׅ/K;->B:Z

    .line 156
    .line 157
    const/4 p2, 0x6

    .line 158
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 159
    .line 160
    .line 161
    move-result p2

    .line 162
    iput-boolean p2, v1, Lׅ/K;->А:Z

    .line 163
    .line 164
    const/4 p2, 0x7

    .line 165
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 166
    .line 167
    .line 168
    move-result p3

    .line 169
    if-eqz p3, :cond_4

    .line 170
    .line 171
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 172
    .line 173
    .line 174
    move-result p2

    .line 175
    iput p2, v1, Lׅ/K;->A:I

    .line 176
    .line 177
    :cond_4
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 178
    .line 179
    .line 180
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/list/AAImageView;->q:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->G:Lׅ/К;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/h5;->A()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/h5;->B()Lׅ/h5;

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->x:Lׅ/bh;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/list/AAImageView;->у(Z)V

    .line 22
    .line 23
    .line 24
    :cond_1
    invoke-virtual {p0}, Lcom/auris/widget/player/list/AAImageView;->y()V

    .line 25
    .line 26
    .line 27
    iget v0, p0, Lcom/auris/widget/player/list/AAImageView;->l:I

    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    if-ne v0, v2, :cond_2

    .line 31
    .line 32
    iput v1, p0, Lcom/auris/widget/player/list/AAImageView;->l:I

    .line 33
    .line 34
    :cond_2
    iget v0, p0, Lcom/auris/widget/player/list/AAImageView;->n:I

    .line 35
    .line 36
    const/4 v1, 0x3

    .line 37
    if-ne v0, v1, :cond_3

    .line 38
    .line 39
    const/high16 v0, 0x3f800000    # 1.0f

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroid/view/View;->setAlpha(F)V

    .line 42
    .line 43
    .line 44
    :cond_3
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 11

    .line 1
    iget v0, p0, Lcom/auris/widget/player/list/AAImageView;->E:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, Lcom/auris/widget/player/list/AAImageView;->y:I

    .line 5
    .line 6
    iget-object v2, p0, Lcom/auris/widget/player/list/AAImageView;->p:Landroid/graphics/RectF;

    .line 7
    .line 8
    iget v4, v2, Landroid/graphics/RectF;->left:F

    .line 9
    .line 10
    iget v3, v2, Landroid/graphics/RectF;->top:F

    .line 11
    .line 12
    iget v6, v2, Landroid/graphics/RectF;->right:F

    .line 13
    .line 14
    iget v7, v2, Landroid/graphics/RectF;->bottom:F

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    cmpl-float v5, v0, v2

    .line 18
    .line 19
    if-eqz v5, :cond_1

    .line 20
    .line 21
    sub-float/2addr v3, v0

    .line 22
    iget-object v5, p0, Lcom/auris/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 23
    .line 24
    iget-object v8, p0, Lcom/auris/widget/player/list/AAImageView;->с:Landroid/graphics/Matrix;

    .line 25
    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    new-instance v5, Landroid/graphics/Matrix;

    .line 29
    .line 30
    invoke-direct {v5, v8}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 31
    .line 32
    .line 33
    iput-object v5, p0, Lcom/auris/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v5, v8}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    neg-float v0, v0

    .line 40
    const/high16 v8, 0x40000000    # 2.0f

    .line 41
    .line 42
    div-float/2addr v0, v8

    .line 43
    invoke-virtual {v5, v2, v0}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-virtual {v0, v5}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    move v5, v3

    .line 54
    iget-object v8, p0, Lcom/auris/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->h:Landroid/graphics/Paint;

    .line 57
    .line 58
    iget-object v2, p0, Lcom/auris/widget/player/list/AAImageView;->f:Landroid/graphics/RectF;

    .line 59
    .line 60
    if-eqz v1, :cond_5

    .line 61
    .line 62
    const/4 v3, -0x1

    .line 63
    if-ne v1, v3, :cond_2

    .line 64
    .line 65
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    div-int/lit8 v1, v1, 0x2

    .line 70
    .line 71
    :cond_2
    move-object v10, v8

    .line 72
    int-to-float v8, v1

    .line 73
    iget-object v3, p0, Lcom/auris/widget/player/list/AAImageView;->x:Lׅ/bh;

    .line 74
    .line 75
    if-eqz v3, :cond_3

    .line 76
    .line 77
    invoke-virtual {p1, v2, v8, v8, v0}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 78
    .line 79
    .line 80
    :cond_3
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 81
    .line 82
    if-eqz v0, :cond_4

    .line 83
    .line 84
    move v9, v8

    .line 85
    move-object v3, p1

    .line 86
    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    iget p1, p0, Lcom/auris/widget/player/list/AAImageView;->K:I

    .line 90
    .line 91
    if-eq v1, p1, :cond_7

    .line 92
    .line 93
    iput v1, p0, Lcom/auris/widget/player/list/AAImageView;->K:I

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/auris/widget/player/list/AAImageView;->invalidateOutline()V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_5
    move-object v3, p1

    .line 100
    move-object v10, v8

    .line 101
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->x:Lׅ/bh;

    .line 102
    .line 103
    if-eqz p1, :cond_6

    .line 104
    .line 105
    invoke-virtual {v3, v2, v0}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 106
    .line 107
    .line 108
    :cond_6
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 109
    .line 110
    if-eqz p1, :cond_7

    .line 111
    .line 112
    move-object v8, v10

    .line 113
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 114
    .line 115
    .line 116
    :catch_0
    :cond_7
    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onFinishTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auris/widget/player/list/AAImageView;->q:Z

    .line 6
    .line 7
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    iget-boolean p1, p0, Lcom/auris/widget/player/list/AAImageView;->р:Z

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    return-void

    .line 9
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lcom/auris/widget/player/list/AAImageView;->р:Z

    .line 11
    .line 12
    sub-int/2addr p4, p2

    .line 13
    iput p4, p0, Lcom/auris/widget/player/list/AAImageView;->O:I

    .line 14
    .line 15
    sub-int/2addr p5, p3

    .line 16
    iput p5, p0, Lcom/auris/widget/player/list/AAImageView;->о:I

    .line 17
    .line 18
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->y:I

    .line 19
    .line 20
    const/4 p3, -0x1

    .line 21
    if-ne p2, p3, :cond_2

    .line 22
    .line 23
    div-int/lit8 p5, p5, 0x2

    .line 24
    .line 25
    iput p5, p0, Lcom/auris/widget/player/list/AAImageView;->K:I

    .line 26
    .line 27
    :cond_2
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/list/AAImageView;->A(Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onMeasure(II)V
    .locals 7

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    iput v0, p0, Lcom/auris/widget/player/list/AAImageView;->o:I

    .line 14
    .line 15
    iput v0, p0, Lcom/auris/widget/player/list/AAImageView;->C:I

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget v0, p0, Lcom/auris/widget/player/list/AAImageView;->o:I

    .line 21
    .line 22
    iget v2, p0, Lcom/auris/widget/player/list/AAImageView;->C:I

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    if-gtz v0, :cond_1

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    :cond_1
    if-gtz v2, :cond_2

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    add-int/2addr v3, v4

    .line 48
    add-int/2addr v3, v0

    .line 49
    add-int/2addr v5, v6

    .line 50
    add-int/2addr v5, v2

    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-static {v0, p1, v1}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    invoke-static {v2, p2, v1}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onStartTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auris/widget/player/list/AAImageView;->q:Z

    .line 6
    .line 7
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/view/View;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " mBoundPos="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v1, p0, Lcom/auris/widget/player/list/AAImageView;->r:I

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, " mBoundId="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-wide v1, p0, Lcom/auris/widget/player/list/AAImageView;->k:J

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, " mBoundType="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lcom/auris/widget/player/list/AAImageView;->j:I

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, " mCornerRadius="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget v1, p0, Lcom/auris/widget/player/list/AAImageView;->y:I

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, " mRadiusType="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget v1, p0, Lcom/auris/widget/player/list/AAImageView;->H:I

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, " mBitmapWrapper="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public final u0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->G:Lׅ/К;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/h5;->A()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1, v1}, Lׅ/h5;->Н(ZZ)Lׅ/h5;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final x(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->с:Landroid/graphics/Matrix;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auris/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 6
    .line 7
    if-nez v1, :cond_2

    .line 8
    .line 9
    new-instance v1, Landroid/graphics/Matrix;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/auris/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auris/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-boolean v0, p0, Lcom/auris/widget/player/list/AAImageView;->F:Z

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget v0, p0, Lcom/auris/widget/player/list/AAImageView;->E:I

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput v0, p0, Lcom/auris/widget/player/list/AAImageView;->E:I

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_0
    iput-boolean p1, p0, Lcom/auris/widget/player/list/AAImageView;->F:Z

    .line 39
    .line 40
    return-void
.end method

.method public final y()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auris/widget/player/list/AAImageView;->А()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auris/widget/player/list/AAImageView;->i:Lׅ/j;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object v1, v1, Lׅ/j;->B:Lׅ/i;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Lׅ/i;->р(Lׅ/bh;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 23
    .line 24
    :cond_2
    return-void
.end method

.method public final А()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auris/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auris/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 11
    .line 12
    .line 13
    const/16 v2, 0xff

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 19
    .line 20
    :cond_0
    iget v0, p0, Lcom/auris/widget/player/list/AAImageView;->n:I

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->G:Lׅ/К;

    .line 25
    .line 26
    invoke-virtual {v0}, Lׅ/h5;->B()Lׅ/h5;

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public final В(ZJIILׅ/bh;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-boolean p5, p0, Lcom/auris/widget/player/list/AAImageView;->q:Z

    .line 2
    .line 3
    const/4 p7, 0x0

    .line 4
    if-nez p5, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 7
    .line 8
    .line 9
    move-result p5

    .line 10
    if-nez p5, :cond_0

    .line 11
    .line 12
    goto :goto_2

    .line 13
    :cond_0
    iget-wide v0, p0, Lcom/auris/widget/player/list/AAImageView;->k:J

    .line 14
    .line 15
    cmp-long p5, v0, p2

    .line 16
    .line 17
    if-nez p5, :cond_9

    .line 18
    .line 19
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->j:I

    .line 20
    .line 21
    if-eq p2, p4, :cond_1

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_1
    iget-object p2, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 25
    .line 26
    const/4 p3, 0x1

    .line 27
    if-eqz p2, :cond_2

    .line 28
    .line 29
    instance-of p2, p2, Lׅ/ah;

    .line 30
    .line 31
    if-nez p2, :cond_2

    .line 32
    .line 33
    const/4 p2, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p2, 0x0

    .line 36
    :goto_0
    if-eqz p1, :cond_3

    .line 37
    .line 38
    iget-boolean p1, p0, Lcom/auris/widget/player/list/AAImageView;->z:Z

    .line 39
    .line 40
    if-eqz p1, :cond_6

    .line 41
    .line 42
    :cond_3
    if-eqz p2, :cond_4

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_4
    iget-boolean p1, p0, Lcom/auris/widget/player/list/AAImageView;->z:Z

    .line 46
    .line 47
    if-eqz p1, :cond_5

    .line 48
    .line 49
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->D:Ljava/lang/String;

    .line 50
    .line 51
    if-eqz p1, :cond_6

    .line 52
    .line 53
    :cond_5
    iget-object p1, p6, Lׅ/bh;->B:Ljava/lang/String;

    .line 54
    .line 55
    iget-object p2, p0, Lcom/auris/widget/player/list/AAImageView;->D:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_7

    .line 62
    .line 63
    :cond_6
    :goto_1
    const/4 p3, 0x0

    .line 64
    :cond_7
    const/4 p1, 0x0

    .line 65
    iput-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->D:Ljava/lang/String;

    .line 66
    .line 67
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 68
    .line 69
    if-ne p1, p6, :cond_8

    .line 70
    .line 71
    return p7

    .line 72
    :cond_8
    iget-object p1, p6, Lׅ/bh;->В:Landroid/graphics/Bitmap;

    .line 73
    .line 74
    invoke-virtual {p0, p1, p6, p3}, Lcom/auris/widget/player/list/AAImageView;->Х(Landroid/graphics/Bitmap;Lׅ/bh;I)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    return p1

    .line 79
    :cond_9
    :goto_2
    return p7
.end method

.method public final Х(Landroid/graphics/Bitmap;Lׅ/bh;I)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    sget v0, Lcom/auris/widget/player/list/AAImageView;->I:I

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-eqz p3, :cond_1

    .line 12
    .line 13
    move p3, v0

    .line 14
    :cond_1
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->x:Lׅ/bh;

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0, v2}, Lcom/auris/widget/player/list/AAImageView;->у(Z)V

    .line 20
    .line 21
    .line 22
    :cond_2
    const/16 v0, 0xff

    .line 23
    .line 24
    iget-object v3, p0, Lcom/auris/widget/player/list/AAImageView;->О:Landroid/graphics/RectF;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    iget-object v6, p0, Lcom/auris/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 29
    .line 30
    if-eqz p3, :cond_6

    .line 31
    .line 32
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 33
    .line 34
    .line 35
    const/4 v7, 0x3

    .line 36
    if-ne p3, v7, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/auris/widget/player/list/AAImageView;->y()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    invoke-virtual {v6}, Landroid/graphics/Paint;->getAlpha()I

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    iget-object v9, p0, Lcom/auris/widget/player/list/AAImageView;->h:Landroid/graphics/Paint;

    .line 47
    .line 48
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 49
    .line 50
    .line 51
    iget-object v8, p0, Lcom/auris/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 52
    .line 53
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6}, Landroid/graphics/Paint;->getColorFilter()Landroid/graphics/ColorFilter;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 61
    .line 62
    .line 63
    iget-object v8, p0, Lcom/auris/widget/player/list/AAImageView;->f:Landroid/graphics/RectF;

    .line 64
    .line 65
    iget-object v9, p0, Lcom/auris/widget/player/list/AAImageView;->p:Landroid/graphics/RectF;

    .line 66
    .line 67
    invoke-virtual {v8, v9}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 68
    .line 69
    .line 70
    iget-object v8, p0, Lcom/auris/widget/player/list/AAImageView;->g:Landroid/graphics/RectF;

    .line 71
    .line 72
    invoke-virtual {v8, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    iput-object v5, p0, Lcom/auris/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 76
    .line 77
    iget-object v8, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 78
    .line 79
    iput-object v8, p0, Lcom/auris/widget/player/list/AAImageView;->x:Lׅ/bh;

    .line 80
    .line 81
    if-ne p3, v7, :cond_4

    .line 82
    .line 83
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v4}, Landroid/view/View;->setAlpha(F)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 91
    .line 92
    .line 93
    :goto_1
    iput p3, p0, Lcom/auris/widget/player/list/AAImageView;->n:I

    .line 94
    .line 95
    iget-boolean p3, p0, Lcom/auris/widget/player/list/AAImageView;->z:Z

    .line 96
    .line 97
    if-eqz p3, :cond_5

    .line 98
    .line 99
    const-wide/16 v7, 0x12c

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_5
    const-wide/16 v7, 0xc8

    .line 103
    .line 104
    :goto_2
    iget-object p3, p0, Lcom/auris/widget/player/list/AAImageView;->G:Lׅ/К;

    .line 105
    .line 106
    invoke-virtual {p3, v7, v8}, Lׅ/h5;->X(J)V

    .line 107
    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_6
    iget-object p3, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 111
    .line 112
    if-eqz p3, :cond_7

    .line 113
    .line 114
    invoke-virtual {p0}, Lcom/auris/widget/player/list/AAImageView;->y()V

    .line 115
    .line 116
    .line 117
    :cond_7
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 118
    .line 119
    .line 120
    const/high16 p3, 0x3f800000    # 1.0f

    .line 121
    .line 122
    invoke-virtual {p0, p3}, Landroid/view/View;->setAlpha(F)V

    .line 123
    .line 124
    .line 125
    :goto_3
    iput-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 126
    .line 127
    iput-object p2, p0, Lcom/auris/widget/player/list/AAImageView;->A:Lׅ/bh;

    .line 128
    .line 129
    if-eqz p1, :cond_8

    .line 130
    .line 131
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    iput p2, p0, Lcom/auris/widget/player/list/AAImageView;->o:I

    .line 136
    .line 137
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    iput p1, p0, Lcom/auris/widget/player/list/AAImageView;->C:I

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_8
    iput v1, p0, Lcom/auris/widget/player/list/AAImageView;->o:I

    .line 145
    .line 146
    iput v1, p0, Lcom/auris/widget/player/list/AAImageView;->C:I

    .line 147
    .line 148
    :goto_4
    iget p1, p0, Lcom/auris/widget/player/list/AAImageView;->o:I

    .line 149
    .line 150
    int-to-float p1, p1

    .line 151
    iget p2, p0, Lcom/auris/widget/player/list/AAImageView;->C:I

    .line 152
    .line 153
    int-to-float p2, p2

    .line 154
    invoke-virtual {v3, v4, v4, p1, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 155
    .line 156
    .line 157
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 158
    .line 159
    if-eqz p1, :cond_a

    .line 160
    .line 161
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    if-eqz p1, :cond_9

    .line 166
    .line 167
    goto :goto_5

    .line 168
    :cond_9
    new-instance p1, Landroid/graphics/BitmapShader;

    .line 169
    .line 170
    iget-object p2, p0, Lcom/auris/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 171
    .line 172
    sget-object p3, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 173
    .line 174
    invoke-direct {p1, p2, p3, p3}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v6, p1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 178
    .line 179
    .line 180
    iput-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 181
    .line 182
    goto :goto_6

    .line 183
    :cond_a
    :goto_5
    iput-object v5, p0, Lcom/auris/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 184
    .line 185
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 186
    .line 187
    .line 188
    :goto_6
    invoke-virtual {p0, v1}, Lcom/auris/widget/player/list/AAImageView;->A(Z)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 192
    .line 193
    .line 194
    return v2
.end method

.method public final у(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/list/AAImageView;->x:Lׅ/bh;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget p1, p0, Lcom/auris/widget/player/list/AAImageView;->n:I

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->G:Lׅ/К;

    .line 12
    .line 13
    invoke-virtual {p1}, Lׅ/h5;->B()Lׅ/h5;

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->h:Landroid/graphics/Paint;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auris/widget/player/list/AAImageView;->i:Lׅ/j;

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p1, Lׅ/j;->B:Lׅ/i;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lׅ/i;->р(Lׅ/bh;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iput-object v1, p0, Lcom/auris/widget/player/list/AAImageView;->x:Lׅ/bh;

    .line 32
    .line 33
    :cond_2
    return-void
.end method
