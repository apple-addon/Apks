.class public final Lcom/apple/android/music/player/fragment/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/X;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/X;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 4
    .line 5
    iget-object p1, p1, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 v0, 0x2

    .line 15
    if-ne p1, v0, :cond_9

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 18
    .line 19
    iget-object p0, p0, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 20
    .line 21
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iget-boolean p2, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->l:Z

    .line 26
    .line 27
    if-eqz p2, :cond_9

    .line 28
    .line 29
    iget-boolean p2, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->x:Z

    .line 30
    .line 31
    if-eqz p2, :cond_9

    .line 32
    .line 33
    new-instance p2, LBa/c0;

    .line 34
    .line 35
    const/4 v0, 0x7

    .line 36
    invoke-direct {p2, p0, v0}, LBa/c0;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    int-to-float v0, v0

    .line 44
    sub-float/2addr p1, v0

    .line 45
    sget v0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->f0:F

    .line 46
    .line 47
    cmpl-float v1, p1, v0

    .line 48
    .line 49
    sget v2, Lcom/apple/android/music/common/views/VocalAttenuationControl;->h0:F

    .line 50
    .line 51
    const-string v3, "]"

    .line 52
    .line 53
    const-string v4, "number: "

    .line 54
    .line 55
    const/4 v5, 0x0

    .line 56
    if-lez v1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    int-to-float v1, v1

    .line 63
    add-float/2addr v1, v5

    .line 64
    invoke-virtual {p0, v1}, Landroid/view/View;->setPivotY(F)V

    .line 65
    .line 66
    .line 67
    add-float/2addr v2, v0

    .line 68
    cmpl-float p0, p1, v2

    .line 69
    .line 70
    if-lez p0, :cond_0

    .line 71
    .line 72
    move p1, v2

    .line 73
    :cond_0
    cmpg-float p0, v0, p1

    .line 74
    .line 75
    if-gtz p0, :cond_1

    .line 76
    .line 77
    cmpg-float p0, p1, v2

    .line 78
    .line 79
    if-gtz p0, :cond_1

    .line 80
    .line 81
    sub-float/2addr p1, v0

    .line 82
    sub-float/2addr v2, v0

    .line 83
    div-float/2addr p1, v2

    .line 84
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-virtual {p2, p0}, LBa/c0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    goto/16 :goto_3

    .line 92
    .line 93
    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {p0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string p1, " is not within range ["

    .line 102
    .line 103
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string p1, ", "

    .line 110
    .line 111
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 125
    .line 126
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p1

    .line 134
    :cond_2
    cmpg-float v1, p1, v5

    .line 135
    .line 136
    if-gez v1, :cond_5

    .line 137
    .line 138
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    int-to-float v1, v1

    .line 143
    add-float/2addr v0, v1

    .line 144
    invoke-virtual {p0, v0}, Landroid/view/View;->setPivotY(F)V

    .line 145
    .line 146
    .line 147
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 148
    .line 149
    .line 150
    move-result p0

    .line 151
    cmpl-float p1, p0, v2

    .line 152
    .line 153
    if-lez p1, :cond_3

    .line 154
    .line 155
    move p0, v2

    .line 156
    :cond_3
    cmpg-float p1, v5, p0

    .line 157
    .line 158
    if-gtz p1, :cond_4

    .line 159
    .line 160
    cmpg-float p1, p0, v2

    .line 161
    .line 162
    if-gtz p1, :cond_4

    .line 163
    .line 164
    sub-float/2addr p0, v5

    .line 165
    sub-float/2addr v2, v5

    .line 166
    div-float/2addr p0, v2

    .line 167
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-virtual {p2, p0}, LBa/c0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    invoke-direct {p1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string p0, " is not within range [0.0, "

    .line 184
    .line 185
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 199
    .line 200
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw p1

    .line 208
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 209
    .line 210
    iget-object p2, p1, Lq8/eg;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 211
    .line 212
    invoke-virtual {p2}, Lcom/google/android/material/card/MaterialCardView;->getRadius()F

    .line 213
    .line 214
    .line 215
    move-result p2

    .line 216
    sget v0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->c0:F

    .line 217
    .line 218
    cmpg-float p2, p2, v0

    .line 219
    .line 220
    if-nez p2, :cond_6

    .line 221
    .line 222
    goto :goto_0

    .line 223
    :cond_6
    iget-object p1, p1, Lq8/eg;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 224
    .line 225
    invoke-virtual {p1, v0}, Lcom/google/android/material/card/MaterialCardView;->setRadius(F)V

    .line 226
    .line 227
    .line 228
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getScaleX()F

    .line 229
    .line 230
    .line 231
    move-result p1

    .line 232
    const/high16 p2, 0x3f800000    # 1.0f

    .line 233
    .line 234
    cmpg-float p1, p1, p2

    .line 235
    .line 236
    if-nez p1, :cond_7

    .line 237
    .line 238
    goto :goto_1

    .line 239
    :cond_7
    invoke-virtual {p0, p2}, Landroid/view/View;->setScaleX(F)V

    .line 240
    .line 241
    .line 242
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getScaleY()F

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    cmpg-float p1, p1, p2

    .line 247
    .line 248
    if-nez p1, :cond_8

    .line 249
    .line 250
    goto :goto_2

    .line 251
    :cond_8
    invoke-virtual {p0, p2}, Landroid/view/View;->setScaleY(F)V

    .line 252
    .line 253
    .line 254
    :goto_2
    invoke-virtual {p0}, Landroid/view/View;->resetPivot()V

    .line 255
    .line 256
    .line 257
    :cond_9
    :goto_3
    const/4 p0, 0x1

    .line 258
    return p0
.end method
