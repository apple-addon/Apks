.class public final Lׅ/К;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final synthetic P:I

.field public р:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/К;->P:I

    iput-object p2, p0, Lׅ/К;->р:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/animation/TimeInterpolator;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Lׅ/К;->P:I

    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/widget/player/list/AAItemView;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/К;->P:I

    .line 3
    iput-object p1, p0, Lׅ/К;->р:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 5
    new-instance p1, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {p1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 6
    iput-object p1, p0, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    return-void
.end method


# virtual methods
.method public B()Lׅ/e5;
    .locals 3

    .line 1
    iget v0, p0, Lׅ/К;->P:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/e5;->B()Lׅ/e5;

    .line 7
    .line 8
    .line 9
    return-object p0

    .line 10
    :pswitch_0
    invoke-super {p0}, Lׅ/e5;->B()Lׅ/e5;

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lׅ/rm1;

    .line 16
    .line 17
    iget-object v1, v0, Lׅ/rm1;->H:Lׅ/X;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    iput-object v2, v0, Lׅ/rm1;->H:Lׅ/X;

    .line 23
    .line 24
    iget-object v0, v1, Lׅ/X;->A:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lׅ/mm1;

    .line 27
    .line 28
    sget v1, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->w:I

    .line 29
    .line 30
    const v1, 0x3ee66666    # 0.45f

    .line 31
    .line 32
    .line 33
    check-cast v0, Lׅ/rm1;

    .line 34
    .line 35
    invoke-virtual {v0, v2, v1, v2}, Lׅ/rm1;->y([IFLׅ/X;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-object p0

    .line 39
    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_0
    .end packed-switch
.end method

.method public final P(D)V
    .locals 9

    .line 1
    iget v0, p0, Lׅ/К;->P:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    double-to-float p1, p1

    .line 7
    iget-object p2, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p2, Lׅ/b92;

    .line 10
    .line 11
    iget v0, p2, Lׅ/b92;->c:F

    .line 12
    .line 13
    iget v1, p2, Lׅ/b92;->b:F

    .line 14
    .line 15
    invoke-static {v0, v1, p1, v1}, Lׅ/hw1;->X(FFFF)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iget v0, p2, Lׅ/b92;->O:I

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    if-ne v0, v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p2, p1}, Lׅ/b92;->С(F)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p2, p1}, Lׅ/b92;->b(F)Z

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    return-void

    .line 34
    :pswitch_0
    iget-object v0, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Lׅ/rm1;

    .line 37
    .line 38
    double-to-float p1, p1

    .line 39
    iget-boolean p2, v0, Lׅ/rm1;->b:Z

    .line 40
    .line 41
    if-nez p2, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    iget-object p2, v0, Lׅ/rm1;->С:Lׅ/bx;

    .line 45
    .line 46
    if-nez p2, :cond_3

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    iget v1, p2, Lׅ/bx;->A:I

    .line 50
    .line 51
    iget-object p2, p2, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p2, [Lׅ/xw1;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    :goto_1
    if-ge v2, v1, :cond_5

    .line 57
    .line 58
    aget-object v3, p2, v2

    .line 59
    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    invoke-virtual {v0, p1, v3}, Lׅ/rm1;->q(FLׅ/xw1;)V

    .line 63
    .line 64
    .line 65
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_5
    :goto_2
    return-void

    .line 69
    :pswitch_1
    iget-object v0, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v0, Lcom/maxmpz/widget/player/LinearKnob;

    .line 72
    .line 73
    double-to-float p1, p1

    .line 74
    const/4 p2, 0x0

    .line 75
    invoke-virtual {v0, p1, p2, p2}, Lcom/maxmpz/widget/player/LinearKnob;->t(FZZ)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :pswitch_2
    iget-object v0, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;

    .line 82
    .line 83
    iget-boolean v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->z:Z

    .line 84
    .line 85
    if-nez v1, :cond_6

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_6
    iget-object v1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->O:Landroid/graphics/Rect;

    .line 89
    .line 90
    iget v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->о:I

    .line 91
    .line 92
    int-to-double v5, v2

    .line 93
    iget v2, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->C:I

    .line 94
    .line 95
    int-to-double v7, v2

    .line 96
    move-wide v3, p1

    .line 97
    invoke-static/range {v3 .. v8}, Lcom/maxmpz/utils/Utils;->P(DDD)D

    .line 98
    .line 99
    .line 100
    move-result-wide p1

    .line 101
    move-wide v2, v3

    .line 102
    double-to-int p1, p1

    .line 103
    iput p1, v1, Landroid/graphics/Rect;->left:I

    .line 104
    .line 105
    iget p1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->o:I

    .line 106
    .line 107
    int-to-double v4, p1

    .line 108
    iget p1, v0, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->С:I

    .line 109
    .line 110
    int-to-double v6, p1

    .line 111
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/utils/Utils;->P(DDD)D

    .line 112
    .line 113
    .line 114
    move-result-wide p1

    .line 115
    double-to-int p1, p1

    .line 116
    iput p1, v1, Landroid/graphics/Rect;->right:I

    .line 117
    .line 118
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->с()V

    .line 119
    .line 120
    .line 121
    :goto_3
    return-void

    .line 122
    :pswitch_3
    move-wide v2, p1

    .line 123
    iget-object p1, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast p1, Lׅ/vz;

    .line 126
    .line 127
    iget-object p2, p1, Lׅ/vz;->Н:[F

    .line 128
    .line 129
    iget-object v0, p1, Lׅ/vz;->H:[F

    .line 130
    .line 131
    double-to-float v1, v2

    .line 132
    sget-object v2, Lׅ/vz;->Р:[F

    .line 133
    .line 134
    const/4 v3, 0x0

    .line 135
    aget v4, p2, v3

    .line 136
    .line 137
    aget v5, v0, v3

    .line 138
    .line 139
    invoke-static {v1, v4, v5}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    aput v4, v2, v3

    .line 144
    .line 145
    const/4 v3, 0x1

    .line 146
    aget v4, p2, v3

    .line 147
    .line 148
    aget v5, v0, v3

    .line 149
    .line 150
    invoke-static {v1, v4, v5}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    aput v4, v2, v3

    .line 155
    .line 156
    const/4 v3, 0x2

    .line 157
    aget v4, p2, v3

    .line 158
    .line 159
    aget v5, v0, v3

    .line 160
    .line 161
    invoke-static {v1, v4, v5}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    aput v4, v2, v3

    .line 166
    .line 167
    const/4 v3, 0x3

    .line 168
    aget p2, p2, v3

    .line 169
    .line 170
    aget v0, v0, v3

    .line 171
    .line 172
    invoke-static {v1, p2, v0}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 173
    .line 174
    .line 175
    move-result p2

    .line 176
    aput p2, v2, v3

    .line 177
    .line 178
    invoke-static {v2}, Lcom/maxmpz/utils/AUtils;->m([F)I

    .line 179
    .line 180
    .line 181
    move-result p2

    .line 182
    iget-object v0, p1, Lׅ/vz;->В:Landroid/graphics/Paint;

    .line 183
    .line 184
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-eq p2, v0, :cond_7

    .line 189
    .line 190
    iget-object v0, p1, Lׅ/vz;->В:Landroid/graphics/Paint;

    .line 191
    .line 192
    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 196
    .line 197
    .line 198
    :cond_7
    return-void

    .line 199
    :pswitch_4
    move-wide v2, p1

    .line 200
    iget-object p1, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast p1, Landroid/view/View;

    .line 203
    .line 204
    if-eqz p1, :cond_8

    .line 205
    .line 206
    double-to-float p2, v2

    .line 207
    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 208
    .line 209
    .line 210
    :cond_8
    return-void

    .line 211
    :pswitch_5
    move-wide v2, p1

    .line 212
    iget-object p1, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast p1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 215
    .line 216
    iget-object p2, p1, Lcom/maxmpz/widget/player/list/AAItemView;->Q:Lׅ/H;

    .line 217
    .line 218
    if-eqz p2, :cond_9

    .line 219
    .line 220
    iget-object p2, p2, Lׅ/H;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 221
    .line 222
    double-to-float v0, v2

    .line 223
    invoke-virtual {p2, v0}, Lcom/maxmpz/widget/base/FastTextView;->setAlpha(F)V

    .line 224
    .line 225
    .line 226
    iget-object p2, p1, Lcom/maxmpz/widget/player/list/AAItemView;->Q:Lׅ/H;

    .line 227
    .line 228
    iget v1, p2, Lׅ/H;->А:F

    .line 229
    .line 230
    iget p2, p2, Lׅ/H;->A:F

    .line 231
    .line 232
    invoke-static {v0, v1, p2}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 233
    .line 234
    .line 235
    move-result p2

    .line 236
    iget-object v0, p1, Lcom/maxmpz/widget/player/list/AAItemView;->Q:Lׅ/H;

    .line 237
    .line 238
    iget-object v0, v0, Lׅ/H;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 239
    .line 240
    invoke-virtual {v0, p2}, Landroid/view/View;->setScaleX(F)V

    .line 241
    .line 242
    .line 243
    iget-object p1, p1, Lcom/maxmpz/widget/player/list/AAItemView;->Q:Lׅ/H;

    .line 244
    .line 245
    iget-object p1, p1, Lׅ/H;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 246
    .line 247
    invoke-virtual {p1, p2}, Landroid/view/View;->setScaleY(F)V

    .line 248
    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_9
    invoke-virtual {p0}, Lׅ/e5;->B()Lׅ/e5;

    .line 252
    .line 253
    .line 254
    :goto_4
    return-void

    .line 255
    :pswitch_6
    move-wide v2, p1

    .line 256
    const-wide p1, 0x406fe00000000000L    # 255.0

    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    mul-double p1, p1, v2

    .line 262
    .line 263
    double-to-int p1, p1

    .line 264
    iget-object p2, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast p2, Lcom/maxmpz/widget/player/list/AAImageView;

    .line 267
    .line 268
    iget-object v0, p2, Lcom/maxmpz/widget/player/list/AAImageView;->E:Landroid/graphics/Paint;

    .line 269
    .line 270
    iget-object v1, p2, Lcom/maxmpz/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 271
    .line 272
    iget v4, p2, Lcom/maxmpz/widget/player/list/AAImageView;->M:I

    .line 273
    .line 274
    const/4 v5, 0x3

    .line 275
    if-ne v4, v5, :cond_a

    .line 276
    .line 277
    double-to-float p1, v2

    .line 278
    invoke-virtual {p2, p1}, Landroid/view/View;->setAlpha(F)V

    .line 279
    .line 280
    .line 281
    goto :goto_6

    .line 282
    :cond_a
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v1}, Landroid/graphics/Paint;->getAlpha()I

    .line 286
    .line 287
    .line 288
    move-result v1

    .line 289
    sub-int/2addr p1, v1

    .line 290
    iget-object v1, p2, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 291
    .line 292
    if-eqz v1, :cond_c

    .line 293
    .line 294
    iget v1, p2, Lcom/maxmpz/widget/player/list/AAImageView;->M:I

    .line 295
    .line 296
    const/4 v2, 0x1

    .line 297
    if-ne v1, v2, :cond_c

    .line 298
    .line 299
    invoke-virtual {v0}, Landroid/graphics/Paint;->getAlpha()I

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    sub-int/2addr v1, p1

    .line 304
    if-gtz v1, :cond_b

    .line 305
    .line 306
    const/4 p1, 0x0

    .line 307
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/player/list/AAImageView;->K(Z)V

    .line 308
    .line 309
    .line 310
    goto :goto_5

    .line 311
    :cond_b
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 312
    .line 313
    .line 314
    :cond_c
    :goto_5
    invoke-virtual {p2}, Landroid/view/View;->invalidate()V

    .line 315
    .line 316
    .line 317
    :goto_6
    return-void

    .line 318
    nop

    .line 319
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public А(Z)V
    .locals 2

    .line 1
    iget p1, p0, Lׅ/К;->P:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    return-void

    .line 7
    :pswitch_1
    iget-object p1, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Lׅ/b92;

    .line 10
    .line 11
    iget v0, p1, Lׅ/b92;->O:I

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lׅ/b92;->o()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget v0, p1, Lׅ/b92;->с:F

    .line 23
    .line 24
    iget v1, p1, Lׅ/b92;->v:F

    .line 25
    .line 26
    mul-float v0, v0, v1

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lׅ/b92;->b(F)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p1, Lׅ/b92;->С:Z

    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_2
    iget-object p1, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, Lׅ/rm1;

    .line 38
    .line 39
    invoke-virtual {p1}, Lׅ/rm1;->a()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_3
    iget-object p1, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Lcom/maxmpz/widget/player/LinearKnob;

    .line 46
    .line 47
    iget-wide v0, p0, Lׅ/e5;->X:D

    .line 48
    .line 49
    double-to-float v0, v0

    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-virtual {p1, v0, v1, v1}, Lcom/maxmpz/widget/player/LinearKnob;->t(FZZ)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_4
    iget-object p1, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p1, Lׅ/vz;

    .line 58
    .line 59
    iget-object v0, p1, Lׅ/vz;->H:[F

    .line 60
    .line 61
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->m([F)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iget-object v1, p1, Lׅ/vz;->В:Landroid/graphics/Paint;

    .line 66
    .line 67
    invoke-virtual {v1}, Landroid/graphics/Paint;->getColor()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eq v0, v1, :cond_2

    .line 72
    .line 73
    iget-object v1, p1, Lׅ/vz;->В:Landroid/graphics/Paint;

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 79
    .line 80
    .line 81
    :cond_2
    return-void

    .line 82
    :pswitch_5
    iget-object p1, p0, Lׅ/К;->р:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p1, Lcom/maxmpz/widget/player/list/AAImageView;

    .line 85
    .line 86
    iget-object v0, p1, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 87
    .line 88
    const/4 v1, 0x0

    .line 89
    if-eqz v0, :cond_3

    .line 90
    .line 91
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/player/list/AAImageView;->K(Z)V

    .line 92
    .line 93
    .line 94
    :cond_3
    iput v1, p1, Lcom/maxmpz/widget/player/list/AAImageView;->M:I

    .line 95
    .line 96
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_0
        :pswitch_0
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
