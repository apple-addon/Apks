.class public final Lcom/apple/android/music/player/fragment/G0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/G0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 2

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/G0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    const-string p3, "songViewBinding"

    .line 10
    .line 11
    if-eqz p1, :cond_e

    .line 12
    .line 13
    iget-object p1, p1, Lq8/la;->d0:Lq8/Aa;

    .line 14
    .line 15
    iget-object p1, p1, Lq8/Aa;->Y:Landroid/widget/FrameLayout;

    .line 16
    .line 17
    const-string p4, "editReactionView"

    .line 18
    .line 19
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 23
    .line 24
    .line 25
    move-result p4

    .line 26
    if-eqz p4, :cond_d

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/View;->isLayoutRequested()Z

    .line 29
    .line 30
    .line 31
    move-result p4

    .line 32
    if-nez p4, :cond_d

    .line 33
    .line 34
    iget-object p4, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 35
    .line 36
    if-eqz p4, :cond_c

    .line 37
    .line 38
    iget-object p4, p4, Lq8/la;->c0:Lq8/R0;

    .line 39
    .line 40
    iget-object p4, p4, Lq8/R0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 41
    .line 42
    const-string p5, "bubbleTipCard"

    .line 43
    .line 44
    invoke-static {p4, p5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p4}, Lcom/google/android/material/card/MaterialCardView;->getShapeAppearanceModel()LBf/j;

    .line 48
    .line 49
    .line 50
    move-result-object p5

    .line 51
    iget-object p5, p5, LBf/j;->k:LBf/f;

    .line 52
    .line 53
    const-string p6, "getBottomEdge(...)"

    .line 54
    .line 55
    invoke-static {p5, p6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    instance-of p6, p5, LV7/a;

    .line 59
    .line 60
    const/4 p7, 0x0

    .line 61
    if-eqz p6, :cond_0

    .line 62
    .line 63
    move-object p8, p5

    .line 64
    check-cast p8, LV7/a;

    .line 65
    .line 66
    iget p8, p8, LV7/a;->b:F

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    instance-of p8, p5, Lcom/apple/android/music/profiles/b;

    .line 70
    .line 71
    if-eqz p8, :cond_1

    .line 72
    .line 73
    move-object p8, p5

    .line 74
    check-cast p8, Lcom/apple/android/music/profiles/b;

    .line 75
    .line 76
    iget p8, p8, Lcom/apple/android/music/profiles/b;->a:F

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    move p8, p7

    .line 80
    :goto_0
    cmpg-float p7, p8, p7

    .line 81
    .line 82
    if-gez p7, :cond_b

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object p7

    .line 88
    const p8, 0x7f050016

    .line 89
    .line 90
    .line 91
    invoke-virtual {p7, p8}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 92
    .line 93
    .line 94
    move-result p7

    .line 95
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 96
    .line 97
    .line 98
    move-result p8

    .line 99
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 100
    .line 101
    .line 102
    move-result p9

    .line 103
    sub-int/2addr p8, p9

    .line 104
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 105
    .line 106
    .line 107
    move-result p9

    .line 108
    sub-int/2addr p8, p9

    .line 109
    int-to-float p8, p8

    .line 110
    const/high16 p9, 0x40000000    # 2.0f

    .line 111
    .line 112
    div-float/2addr p8, p9

    .line 113
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    int-to-float v0, v0

    .line 118
    add-float/2addr p8, v0

    .line 119
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    instance-of v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 124
    .line 125
    if-eqz v1, :cond_2

    .line 126
    .line 127
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 128
    .line 129
    invoke-virtual {v0}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    goto :goto_1

    .line 134
    :cond_2
    const/4 v0, 0x0

    .line 135
    :goto_1
    int-to-float v0, v0

    .line 136
    add-float/2addr p8, v0

    .line 137
    if-nez p7, :cond_4

    .line 138
    .line 139
    iget-object p7, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 140
    .line 141
    if-eqz p7, :cond_3

    .line 142
    .line 143
    iget-object p7, p7, Lq8/la;->k0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 144
    .line 145
    invoke-virtual {p7}, Landroid/view/View;->getWidth()I

    .line 146
    .line 147
    .line 148
    move-result p7

    .line 149
    int-to-float p7, p7

    .line 150
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    int-to-float p1, p1

    .line 159
    add-float/2addr v0, p1

    .line 160
    sub-float/2addr p7, v0

    .line 161
    add-float/2addr p7, p8

    .line 162
    goto :goto_3

    .line 163
    :cond_3
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw p2

    .line 167
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 168
    .line 169
    .line 170
    move-result p7

    .line 171
    add-float/2addr p7, p8

    .line 172
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    instance-of p8, p1, Landroid/view/View;

    .line 177
    .line 178
    if-eqz p8, :cond_5

    .line 179
    .line 180
    check-cast p1, Landroid/view/View;

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_5
    move-object p1, p2

    .line 184
    :goto_2
    if-eqz p1, :cond_6

    .line 185
    .line 186
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 187
    .line 188
    .line 189
    move-result p8

    .line 190
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    sub-int/2addr p8, v0

    .line 195
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    sub-int/2addr p8, p1

    .line 200
    int-to-float p1, p8

    .line 201
    sub-float p7, p1, p7

    .line 202
    .line 203
    :cond_6
    :goto_3
    invoke-virtual {p4}, Lcom/google/android/material/card/MaterialCardView;->getShapeAppearanceModel()LBf/j;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    iget-object p1, p1, LBf/j;->g:LBf/c;

    .line 208
    .line 209
    new-instance p8, Landroid/graphics/RectF;

    .line 210
    .line 211
    invoke-direct {p8}, Landroid/graphics/RectF;-><init>()V

    .line 212
    .line 213
    .line 214
    invoke-interface {p1, p8}, LBf/c;->a(Landroid/graphics/RectF;)F

    .line 215
    .line 216
    .line 217
    move-result p1

    .line 218
    iget-object p8, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 219
    .line 220
    if-eqz p8, :cond_a

    .line 221
    .line 222
    iget-object p8, p8, Lq8/la;->c0:Lq8/R0;

    .line 223
    .line 224
    iget-object p8, p8, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 225
    .line 226
    invoke-virtual {p8}, Landroid/view/View;->getWidth()I

    .line 227
    .line 228
    .line 229
    move-result p8

    .line 230
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 231
    .line 232
    if-eqz p0, :cond_9

    .line 233
    .line 234
    iget-object p0, p0, Lq8/la;->c0:Lq8/R0;

    .line 235
    .line 236
    iget-object p0, p0, Lq8/R0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 237
    .line 238
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 239
    .line 240
    .line 241
    move-result p0

    .line 242
    sub-int/2addr p8, p0

    .line 243
    int-to-float p0, p8

    .line 244
    div-float/2addr p0, p9

    .line 245
    sub-float/2addr p7, p1

    .line 246
    sub-float/2addr p7, p0

    .line 247
    if-eqz p6, :cond_7

    .line 248
    .line 249
    check-cast p5, LV7/a;

    .line 250
    .line 251
    iput p7, p5, LV7/a;->b:F

    .line 252
    .line 253
    goto :goto_4

    .line 254
    :cond_7
    instance-of p0, p5, Lcom/apple/android/music/profiles/b;

    .line 255
    .line 256
    if-eqz p0, :cond_8

    .line 257
    .line 258
    check-cast p5, Lcom/apple/android/music/profiles/b;

    .line 259
    .line 260
    iput p7, p5, Lcom/apple/android/music/profiles/b;->a:F

    .line 261
    .line 262
    :cond_8
    :goto_4
    invoke-virtual {p4}, Lcom/google/android/material/card/MaterialCardView;->getShapeAppearanceModel()LBf/j;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    invoke-virtual {p4, p0}, Lcom/google/android/material/card/MaterialCardView;->setShapeAppearanceModel(LBf/j;)V

    .line 267
    .line 268
    .line 269
    return-void

    .line 270
    :cond_9
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    throw p2

    .line 274
    :cond_a
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    throw p2

    .line 278
    :cond_b
    return-void

    .line 279
    :cond_c
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    throw p2

    .line 283
    :cond_d
    new-instance p2, Lcom/apple/android/music/player/fragment/H0;

    .line 284
    .line 285
    invoke-direct {p2, p0}, Lcom/apple/android/music/player/fragment/H0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p1, p2}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 289
    .line 290
    .line 291
    return-void

    .line 292
    :cond_e
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    throw p2
.end method
