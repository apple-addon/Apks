.class public final synthetic Lׅ/k4;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/k4;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/k4;->A:Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    iget v0, p0, Lׅ/k4;->B:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x2

    .line 7
    iget-object v5, p0, Lׅ/k4;->A:Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->L:Lׅ/у;

    .line 13
    .line 14
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1, v3}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 38
    .line 39
    .line 40
    :goto_0
    if-eqz v0, :cond_2

    .line 41
    .line 42
    if-eq v0, v2, :cond_2

    .line 43
    .line 44
    if-eq v0, v4, :cond_2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-static {v0, v3, v1}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    invoke-static {p2}, Lkotlin/math/MathKt;->А(F)I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-static {p2, v3, v1}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    int-to-float v1, v1

    .line 84
    const/high16 v6, 0x3f800000    # 1.0f

    .line 85
    .line 86
    div-float v1, v6, v1

    .line 87
    .line 88
    int-to-float v0, v0

    .line 89
    mul-float v1, v1, v0

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    int-to-float p1, p1

    .line 96
    div-float p1, v6, p1

    .line 97
    .line 98
    int-to-float p2, p2

    .line 99
    mul-float p1, p1, p2

    .line 100
    .line 101
    sub-float/2addr v6, p1

    .line 102
    iget-object p1, v5, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->F:[F

    .line 103
    .line 104
    aget p2, p1, v2

    .line 105
    .line 106
    cmpg-float p2, v1, p2

    .line 107
    .line 108
    if-nez p2, :cond_3

    .line 109
    .line 110
    aget p2, p1, v4

    .line 111
    .line 112
    cmpg-float p2, v6, p2

    .line 113
    .line 114
    if-nez p2, :cond_3

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_3
    aput v1, p1, v2

    .line 118
    .line 119
    aput v6, p1, v4

    .line 120
    .line 121
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->v1()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v5, v2}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->y1(Z)V

    .line 125
    .line 126
    .line 127
    iput v3, v5, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->J:I

    .line 128
    .line 129
    iget-object p1, v5, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->I:Lcom/maxmpz/widget/player/ColorCircleSelector;

    .line 130
    .line 131
    if-nez p1, :cond_4

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_4
    iget p2, p1, Lcom/maxmpz/widget/player/ColorCircleSelector;->о:I

    .line 135
    .line 136
    if-eq p2, v2, :cond_5

    .line 137
    .line 138
    iput v2, p1, Lcom/maxmpz/widget/player/ColorCircleSelector;->о:I

    .line 139
    .line 140
    const/4 p2, 0x1

    .line 141
    goto :goto_1

    .line 142
    :cond_5
    const/4 p2, 0x0

    .line 143
    :goto_1
    iget v0, p1, Lcom/maxmpz/widget/player/ColorCircleSelector;->o:I

    .line 144
    .line 145
    if-eqz v0, :cond_6

    .line 146
    .line 147
    iput v3, p1, Lcom/maxmpz/widget/player/ColorCircleSelector;->o:I

    .line 148
    .line 149
    const/4 v3, 0x1

    .line 150
    :cond_6
    or-int/2addr p2, v3

    .line 151
    if-eqz p2, :cond_7

    .line 152
    .line 153
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 154
    .line 155
    .line 156
    :cond_7
    :goto_2
    return v2

    .line 157
    :pswitch_0
    sget-object v0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->L:Lׅ/у;

    .line 158
    .line 159
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_9

    .line 164
    .line 165
    if-eq v0, v2, :cond_8

    .line 166
    .line 167
    if-eq v0, v1, :cond_8

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_8
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-interface {v1, v3}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 175
    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_9
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-interface {v1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 183
    .line 184
    .line 185
    :goto_3
    if-eqz v0, :cond_a

    .line 186
    .line 187
    if-eq v0, v2, :cond_a

    .line 188
    .line 189
    if-eq v0, v4, :cond_a

    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_a
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 193
    .line 194
    .line 195
    move-result p2

    .line 196
    invoke-static {p2}, Lkotlin/math/MathKt;->А(F)I

    .line 197
    .line 198
    .line 199
    move-result p2

    .line 200
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    sub-int/2addr v0, v2

    .line 205
    invoke-static {p2, v3, v0}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 206
    .line 207
    .line 208
    move-result p2

    .line 209
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    int-to-float p1, p1

    .line 214
    const/high16 v0, 0x43b40000    # 360.0f

    .line 215
    .line 216
    div-float p1, v0, p1

    .line 217
    .line 218
    int-to-float p2, p2

    .line 219
    mul-float p1, p1, p2

    .line 220
    .line 221
    sub-float p1, v0, p1

    .line 222
    .line 223
    cmpg-float p2, p1, v0

    .line 224
    .line 225
    if-nez p2, :cond_b

    .line 226
    .line 227
    const/4 p1, 0x0

    .line 228
    :cond_b
    iget-object p2, v5, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->F:[F

    .line 229
    .line 230
    aget v0, p2, v3

    .line 231
    .line 232
    cmpg-float v0, p1, v0

    .line 233
    .line 234
    if-nez v0, :cond_c

    .line 235
    .line 236
    goto :goto_5

    .line 237
    :cond_c
    aput p1, p2, v3

    .line 238
    .line 239
    iget-object p2, v5, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->u:Lyuku/ambilwarna/AmbilWarnaKotak;

    .line 240
    .line 241
    if-eqz p2, :cond_d

    .line 242
    .line 243
    iget-object v0, p2, Lyuku/ambilwarna/AmbilWarnaKotak;->x:[F

    .line 244
    .line 245
    aput p1, v0, v3

    .line 246
    .line 247
    invoke-virtual {p2}, Landroid/view/View;->invalidate()V

    .line 248
    .line 249
    .line 250
    :cond_d
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->u1()V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v5, v2}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->y1(Z)V

    .line 254
    .line 255
    .line 256
    iput v3, v5, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->J:I

    .line 257
    .line 258
    iget-object p1, v5, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->I:Lcom/maxmpz/widget/player/ColorCircleSelector;

    .line 259
    .line 260
    if-nez p1, :cond_e

    .line 261
    .line 262
    goto :goto_5

    .line 263
    :cond_e
    iget p2, p1, Lcom/maxmpz/widget/player/ColorCircleSelector;->о:I

    .line 264
    .line 265
    if-eq p2, v2, :cond_f

    .line 266
    .line 267
    iput v2, p1, Lcom/maxmpz/widget/player/ColorCircleSelector;->о:I

    .line 268
    .line 269
    const/4 p2, 0x1

    .line 270
    goto :goto_4

    .line 271
    :cond_f
    const/4 p2, 0x0

    .line 272
    :goto_4
    iget v0, p1, Lcom/maxmpz/widget/player/ColorCircleSelector;->o:I

    .line 273
    .line 274
    if-eqz v0, :cond_10

    .line 275
    .line 276
    iput v3, p1, Lcom/maxmpz/widget/player/ColorCircleSelector;->o:I

    .line 277
    .line 278
    const/4 v3, 0x1

    .line 279
    :cond_10
    or-int/2addr p2, v3

    .line 280
    if-eqz p2, :cond_11

    .line 281
    .line 282
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 283
    .line 284
    .line 285
    :cond_11
    :goto_5
    return v2

    .line 286
    nop

    .line 287
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
