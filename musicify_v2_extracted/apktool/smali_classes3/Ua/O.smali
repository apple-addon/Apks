.class public final synthetic LUa/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Loi/a;

.field public final synthetic f:F

.field public final synthetic g:Loi/a;

.field public final synthetic h:I

.field public final synthetic j:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;FLoi/a;ILz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUa/O;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, LUa/O;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, LUa/O;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, LUa/O;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, LUa/O;->e:Loi/a;

    .line 13
    .line 14
    iput p6, p0, LUa/O;->f:F

    .line 15
    .line 16
    iput-object p7, p0, LUa/O;->g:Loi/a;

    .line 17
    .line 18
    iput p8, p0, LUa/O;->h:I

    .line 19
    .line 20
    iput-object p9, p0, LUa/O;->j:Lz0/t0;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x2

    .line 2
    check-cast p1, LUa/L;

    .line 3
    .line 4
    const-string v1, "view"

    .line 5
    .line 6
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LUa/O;->a:Loi/a;

    .line 10
    .line 11
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, LV0/y;

    .line 16
    .line 17
    iget-wide v1, v1, LV0/y;->a:J

    .line 18
    .line 19
    invoke-static {v1, v2}, LF3/m;->L(J)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget v2, p1, LUa/L;->H:I

    .line 24
    .line 25
    const-wide/16 v3, 0xfa

    .line 26
    .line 27
    const/high16 v5, 0x3f800000    # 1.0f

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    if-eq v2, v1, :cond_1

    .line 31
    .line 32
    iput v2, p1, LUa/L;->L:I

    .line 33
    .line 34
    iput v1, p1, LUa/L;->H:I

    .line 35
    .line 36
    iget-object v1, p1, LUa/L;->Q:Landroid/animation/ValueAnimator;

    .line 37
    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 41
    .line 42
    .line 43
    :cond_0
    iput v6, p1, LUa/L;->M:F

    .line 44
    .line 45
    new-array v1, v0, [F

    .line 46
    .line 47
    fill-array-data v1, :array_0

    .line 48
    .line 49
    .line 50
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 55
    .line 56
    .line 57
    new-instance v2, Landroid/view/animation/LinearInterpolator;

    .line 58
    .line 59
    invoke-direct {v2}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 63
    .line 64
    .line 65
    new-instance v2, LUa/J;

    .line 66
    .line 67
    invoke-direct {v2, p1}, LUa/J;-><init>(LUa/L;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 74
    .line 75
    .line 76
    iput-object v1, p1, LUa/L;->Q:Landroid/animation/ValueAnimator;

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 79
    .line 80
    .line 81
    :cond_1
    iget-object v1, p0, LUa/O;->b:Loi/a;

    .line 82
    .line 83
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Landroid/graphics/Bitmap;

    .line 88
    .line 89
    iget-object v2, p1, LUa/L;->a:Landroid/graphics/Bitmap;

    .line 90
    .line 91
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-nez v2, :cond_4

    .line 96
    .line 97
    iget-object v2, p1, LUa/L;->j:Landroid/graphics/Bitmap;

    .line 98
    .line 99
    iput-object v2, p1, LUa/L;->l:Landroid/graphics/Bitmap;

    .line 100
    .line 101
    const/4 v2, 0x0

    .line 102
    iput-object v2, p1, LUa/L;->j:Landroid/graphics/Bitmap;

    .line 103
    .line 104
    iget-object v7, p1, LUa/L;->h:Landroid/graphics/BitmapShader;

    .line 105
    .line 106
    iput-object v7, p1, LUa/L;->k:Landroid/graphics/BitmapShader;

    .line 107
    .line 108
    iput-object v1, p1, LUa/L;->a:Landroid/graphics/Bitmap;

    .line 109
    .line 110
    iput-object v2, p1, LUa/L;->h:Landroid/graphics/BitmapShader;

    .line 111
    .line 112
    const/4 v2, 0x0

    .line 113
    iput v2, p1, LUa/L;->U:I

    .line 114
    .line 115
    sget-object v2, LUa/e;->FULL:LUa/e;

    .line 116
    .line 117
    iput-object v2, p1, LUa/L;->T:LUa/e;

    .line 118
    .line 119
    invoke-static {}, Lcom/apple/android/music/player/v0;->a()[F

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    iput-object v2, p1, LUa/L;->V:[F

    .line 124
    .line 125
    iget-object v2, p1, LUa/L;->y:Landroid/animation/ValueAnimator;

    .line 126
    .line 127
    if-eqz v2, :cond_2

    .line 128
    .line 129
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 130
    .line 131
    .line 132
    :cond_2
    iget-object v2, p1, LUa/L;->k:Landroid/graphics/BitmapShader;

    .line 133
    .line 134
    if-eqz v2, :cond_3

    .line 135
    .line 136
    if-eqz v1, :cond_3

    .line 137
    .line 138
    iput v6, p1, LUa/L;->x:F

    .line 139
    .line 140
    new-array v0, v0, [F

    .line 141
    .line 142
    fill-array-data v0, :array_1

    .line 143
    .line 144
    .line 145
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 150
    .line 151
    .line 152
    new-instance v1, Landroid/view/animation/LinearInterpolator;

    .line 153
    .line 154
    invoke-direct {v1}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 158
    .line 159
    .line 160
    new-instance v1, LUa/K;

    .line 161
    .line 162
    invoke-direct {v1, p1}, LUa/K;-><init>(LUa/L;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 166
    .line 167
    .line 168
    new-instance v1, LUa/M;

    .line 169
    .line 170
    invoke-direct {v1, p1}, LUa/M;-><init>(LUa/L;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 177
    .line 178
    .line 179
    iput-object v0, p1, LUa/L;->y:Landroid/animation/ValueAnimator;

    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_3
    iput v5, p1, LUa/L;->x:F

    .line 183
    .line 184
    :cond_4
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 185
    .line 186
    .line 187
    iget-object v0, p0, LUa/O;->c:Loi/a;

    .line 188
    .line 189
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    check-cast v0, Ljava/lang/Number;

    .line 194
    .line 195
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    iget v1, p1, LUa/L;->c:F

    .line 200
    .line 201
    cmpg-float v1, v1, v0

    .line 202
    .line 203
    if-nez v1, :cond_5

    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_5
    iput v0, p1, LUa/L;->c:F

    .line 207
    .line 208
    :goto_1
    iget-object v0, p0, LUa/O;->d:Loi/a;

    .line 209
    .line 210
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    check-cast v0, Ljava/lang/Number;

    .line 215
    .line 216
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    invoke-virtual {p1, v0}, LUa/L;->setRotation(F)V

    .line 221
    .line 222
    .line 223
    iget-object v0, p0, LUa/O;->e:Loi/a;

    .line 224
    .line 225
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    check-cast v0, Ljava/lang/Number;

    .line 230
    .line 231
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    invoke-virtual {p1, v0}, LUa/L;->setTranslationY(F)V

    .line 236
    .line 237
    .line 238
    iget v0, p0, LUa/O;->f:F

    .line 239
    .line 240
    invoke-virtual {p1, v0}, LUa/L;->a(F)V

    .line 241
    .line 242
    .line 243
    iget-object v0, p0, LUa/O;->j:Lz0/t0;

    .line 244
    .line 245
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    check-cast v0, LUa/e;

    .line 250
    .line 251
    const-string v1, "<set-?>"

    .line 252
    .line 253
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    iput-object v0, p1, LUa/L;->T:LUa/e;

    .line 257
    .line 258
    iget-object v0, p0, LUa/O;->g:Loi/a;

    .line 259
    .line 260
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    check-cast v0, Ljava/lang/Number;

    .line 265
    .line 266
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    iget v1, p1, LUa/L;->W:F

    .line 271
    .line 272
    cmpg-float v1, v1, v0

    .line 273
    .line 274
    if-nez v1, :cond_6

    .line 275
    .line 276
    goto :goto_2

    .line 277
    :cond_6
    iput v0, p1, LUa/L;->W:F

    .line 278
    .line 279
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 280
    .line 281
    .line 282
    :goto_2
    iget v0, p1, LUa/L;->a0:I

    .line 283
    .line 284
    iget p0, p0, LUa/O;->h:I

    .line 285
    .line 286
    if-eq v0, p0, :cond_7

    .line 287
    .line 288
    iput p0, p1, LUa/L;->a0:I

    .line 289
    .line 290
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 291
    .line 292
    .line 293
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 294
    .line 295
    return-object p0

    .line 296
    nop

    .line 297
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method
