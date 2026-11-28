.class public final Lcom/apple/android/music/player/fragment/H0;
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
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/H0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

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
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/H0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 5
    .line 6
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 7
    .line 8
    const-string p3, "songViewBinding"

    .line 9
    .line 10
    const/4 p4, 0x0

    .line 11
    if-eqz p2, :cond_c

    .line 12
    .line 13
    iget-object p2, p2, Lq8/la;->c0:Lq8/R0;

    .line 14
    .line 15
    iget-object p2, p2, Lq8/R0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 16
    .line 17
    const-string p5, "bubbleTipCard"

    .line 18
    .line 19
    invoke-static {p2, p5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/google/android/material/card/MaterialCardView;->getShapeAppearanceModel()LBf/j;

    .line 23
    .line 24
    .line 25
    move-result-object p5

    .line 26
    iget-object p5, p5, LBf/j;->k:LBf/f;

    .line 27
    .line 28
    const-string p6, "getBottomEdge(...)"

    .line 29
    .line 30
    invoke-static {p5, p6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    instance-of p6, p5, LV7/a;

    .line 34
    .line 35
    const/4 p7, 0x0

    .line 36
    if-eqz p6, :cond_0

    .line 37
    .line 38
    move-object p8, p5

    .line 39
    check-cast p8, LV7/a;

    .line 40
    .line 41
    iget p8, p8, LV7/a;->b:F

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    instance-of p8, p5, Lcom/apple/android/music/profiles/b;

    .line 45
    .line 46
    if-eqz p8, :cond_1

    .line 47
    .line 48
    move-object p8, p5

    .line 49
    check-cast p8, Lcom/apple/android/music/profiles/b;

    .line 50
    .line 51
    iget p8, p8, Lcom/apple/android/music/profiles/b;->a:F

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    move p8, p7

    .line 55
    :goto_0
    sget-object p9, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 56
    .line 57
    cmpg-float p7, p8, p7

    .line 58
    .line 59
    if-gez p7, :cond_b

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object p7

    .line 65
    const p8, 0x7f050016

    .line 66
    .line 67
    .line 68
    invoke-virtual {p7, p8}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 69
    .line 70
    .line 71
    move-result p7

    .line 72
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 73
    .line 74
    .line 75
    move-result p8

    .line 76
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 77
    .line 78
    .line 79
    move-result p9

    .line 80
    sub-int/2addr p8, p9

    .line 81
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 82
    .line 83
    .line 84
    move-result p9

    .line 85
    sub-int/2addr p8, p9

    .line 86
    int-to-float p8, p8

    .line 87
    const/high16 p9, 0x40000000    # 2.0f

    .line 88
    .line 89
    div-float/2addr p8, p9

    .line 90
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    int-to-float v0, v0

    .line 95
    add-float/2addr p8, v0

    .line 96
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    instance-of v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 101
    .line 102
    if-eqz v1, :cond_2

    .line 103
    .line 104
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    goto :goto_1

    .line 111
    :cond_2
    const/4 v0, 0x0

    .line 112
    :goto_1
    int-to-float v0, v0

    .line 113
    add-float/2addr p8, v0

    .line 114
    if-nez p7, :cond_4

    .line 115
    .line 116
    iget-object p7, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 117
    .line 118
    if-eqz p7, :cond_3

    .line 119
    .line 120
    iget-object p7, p7, Lq8/la;->k0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 121
    .line 122
    invoke-virtual {p7}, Landroid/view/View;->getWidth()I

    .line 123
    .line 124
    .line 125
    move-result p7

    .line 126
    int-to-float p7, p7

    .line 127
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    int-to-float p1, p1

    .line 136
    add-float/2addr v0, p1

    .line 137
    sub-float/2addr p7, v0

    .line 138
    add-float/2addr p7, p8

    .line 139
    goto :goto_3

    .line 140
    :cond_3
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p4

    .line 144
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 145
    .line 146
    .line 147
    move-result p7

    .line 148
    add-float/2addr p7, p8

    .line 149
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    instance-of p8, p1, Landroid/view/View;

    .line 154
    .line 155
    if-eqz p8, :cond_5

    .line 156
    .line 157
    check-cast p1, Landroid/view/View;

    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_5
    move-object p1, p4

    .line 161
    :goto_2
    if-eqz p1, :cond_6

    .line 162
    .line 163
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 164
    .line 165
    .line 166
    move-result p8

    .line 167
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    sub-int/2addr p8, v0

    .line 172
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    sub-int/2addr p8, p1

    .line 177
    int-to-float p1, p8

    .line 178
    sub-float p7, p1, p7

    .line 179
    .line 180
    :cond_6
    :goto_3
    invoke-virtual {p2}, Lcom/google/android/material/card/MaterialCardView;->getShapeAppearanceModel()LBf/j;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    iget-object p1, p1, LBf/j;->g:LBf/c;

    .line 185
    .line 186
    new-instance p8, Landroid/graphics/RectF;

    .line 187
    .line 188
    invoke-direct {p8}, Landroid/graphics/RectF;-><init>()V

    .line 189
    .line 190
    .line 191
    invoke-interface {p1, p8}, LBf/c;->a(Landroid/graphics/RectF;)F

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    iget-object p8, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 196
    .line 197
    if-eqz p8, :cond_a

    .line 198
    .line 199
    iget-object p8, p8, Lq8/la;->c0:Lq8/R0;

    .line 200
    .line 201
    iget-object p8, p8, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 202
    .line 203
    invoke-virtual {p8}, Landroid/view/View;->getWidth()I

    .line 204
    .line 205
    .line 206
    move-result p8

    .line 207
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 208
    .line 209
    if-eqz p0, :cond_9

    .line 210
    .line 211
    iget-object p0, p0, Lq8/la;->c0:Lq8/R0;

    .line 212
    .line 213
    iget-object p0, p0, Lq8/R0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 214
    .line 215
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 216
    .line 217
    .line 218
    move-result p0

    .line 219
    sub-int/2addr p8, p0

    .line 220
    int-to-float p0, p8

    .line 221
    div-float/2addr p0, p9

    .line 222
    sub-float/2addr p7, p1

    .line 223
    sub-float/2addr p7, p0

    .line 224
    if-eqz p6, :cond_7

    .line 225
    .line 226
    check-cast p5, LV7/a;

    .line 227
    .line 228
    iput p7, p5, LV7/a;->b:F

    .line 229
    .line 230
    goto :goto_4

    .line 231
    :cond_7
    instance-of p0, p5, Lcom/apple/android/music/profiles/b;

    .line 232
    .line 233
    if-eqz p0, :cond_8

    .line 234
    .line 235
    check-cast p5, Lcom/apple/android/music/profiles/b;

    .line 236
    .line 237
    iput p7, p5, Lcom/apple/android/music/profiles/b;->a:F

    .line 238
    .line 239
    :cond_8
    :goto_4
    invoke-virtual {p2}, Lcom/google/android/material/card/MaterialCardView;->getShapeAppearanceModel()LBf/j;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    invoke-virtual {p2, p0}, Lcom/google/android/material/card/MaterialCardView;->setShapeAppearanceModel(LBf/j;)V

    .line 244
    .line 245
    .line 246
    return-void

    .line 247
    :cond_9
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    throw p4

    .line 251
    :cond_a
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    throw p4

    .line 255
    :cond_b
    return-void

    .line 256
    :cond_c
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    throw p4
.end method
