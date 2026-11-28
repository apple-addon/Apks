.class public Lcom/maxmpz/widget/player/Waveseek;
.super Lׅ/b92;
.source "_"

# interfaces
.implements Lׅ/e41;


# instance fields
.field public final W:Lׅ/f41;

.field public a0:Z

.field public b0:Z

.field public c0:Z

.field public d0:[F

.field public e0:Z

.field public f0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/player/Waveseek;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/b92;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p2, 0x1

    .line 3
    iput-boolean p2, p0, Lcom/maxmpz/widget/player/Waveseek;->a0:Z

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    move-result p2

    if-eqz p2, :cond_0

    .line 5
    new-instance p2, Lׅ/f41;

    invoke-direct {p2, p1, p0}, Lׅ/f41;-><init>(Landroid/content/Context;Lׅ/e41;)V

    iput-object p2, p0, Lcom/maxmpz/widget/player/Waveseek;->W:Lׅ/f41;

    return-void

    :cond_0
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/maxmpz/widget/player/Waveseek;->W:Lׅ/f41;

    return-void
.end method


# virtual methods
.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/b92;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/Waveseek;->W:Lׅ/f41;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lׅ/f41;->A(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/Waveseek;->W:Lׅ/f41;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/f41;->х()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lׅ/b92;->onDetachedFromWindow()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/Waveseek;->W:Lׅ/f41;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lׅ/f41;->А(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/Waveseek;->W:Lׅ/f41;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lׅ/f41;->y(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/b92;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/maxmpz/widget/player/Waveseek;->W:Lׅ/f41;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lׅ/f41;->x(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onWindowVisibilityChanged(I)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/Waveseek;->W:Lׅ/f41;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x4

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lׅ/f41;->y(I)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {v0, v1}, Lׅ/f41;->А(I)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final x(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/Waveseek;->W:Lׅ/f41;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/Waveseek;->a0:Z

    .line 10
    .line 11
    xor-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-virtual {p0, v1, p1}, Lׅ/b92;->c([FZ)V

    .line 14
    .line 15
    .line 16
    iput-boolean v2, p0, Lcom/maxmpz/widget/player/Waveseek;->f0:Z

    .line 17
    .line 18
    iput-boolean v2, p0, Lcom/maxmpz/widget/player/Waveseek;->a0:Z

    .line 19
    .line 20
    invoke-virtual {p0, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/Waveseek;->b0:Z

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 27
    .line 28
    .line 29
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/Waveseek;->c0:Z

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    iget p1, p0, Lׅ/b92;->O:I

    .line 34
    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    const/high16 p1, 0x3f000000    # 0.5f

    .line 38
    .line 39
    invoke-virtual {p0, p1, v2, v2}, Lׅ/b92;->с(FZZ)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-boolean p1, p0, Lׅ/b92;->n:Z

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget-object v1, p0, Lׅ/b92;->j:[F

    .line 48
    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    iget-object v1, p0, Lׅ/b92;->i:[F

    .line 53
    .line 54
    :goto_0
    if-nez v1, :cond_4

    .line 55
    .line 56
    iget-object p1, v0, Lׅ/f41;->o:Lcom/maxmpz/widget/StateBus;

    .line 57
    .line 58
    const v0, 0x7f0d00a2

    .line 59
    .line 60
    .line 61
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Lׅ/m22;

    .line 66
    .line 67
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/Waveseek;->y(Lׅ/m22;)V

    .line 68
    .line 69
    .line 70
    :cond_4
    return-void
.end method

.method public final y(Lׅ/m22;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/high16 v2, 0x3f000000    # 0.5f

    .line 6
    .line 7
    iget v3, v0, Lׅ/b92;->O:I

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    const/4 v6, 0x0

    .line 12
    if-eqz v1, :cond_13

    .line 13
    .line 14
    iget v7, v1, Lׅ/m22;->e:I

    .line 15
    .line 16
    iget-object v8, v1, Lׅ/m22;->s:[F

    .line 17
    .line 18
    invoke-static {v7}, Lׅ/ww0;->k(I)Z

    .line 19
    .line 20
    .line 21
    move-result v9

    .line 22
    if-nez v9, :cond_2

    .line 23
    .line 24
    if-eqz v8, :cond_0

    .line 25
    .line 26
    array-length v9, v8

    .line 27
    if-eqz v9, :cond_2

    .line 28
    .line 29
    :cond_0
    if-nez v8, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1}, Lׅ/m22;->Р()Z

    .line 32
    .line 33
    .line 34
    move-result v9

    .line 35
    if-nez v9, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iput-boolean v6, v0, Lcom/maxmpz/widget/player/Waveseek;->f0:Z

    .line 39
    .line 40
    move-object v4, v8

    .line 41
    goto/16 :goto_7

    .line 42
    .line 43
    :cond_2
    :goto_0
    iget v8, v1, Lׅ/m22;->t:I

    .line 44
    .line 45
    if-lez v8, :cond_f

    .line 46
    .line 47
    iget-boolean v8, v0, Lcom/maxmpz/widget/player/Waveseek;->f0:Z

    .line 48
    .line 49
    if-nez v8, :cond_c

    .line 50
    .line 51
    if-ne v3, v5, :cond_3

    .line 52
    .line 53
    const/4 v8, 0x1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/4 v8, 0x0

    .line 56
    :goto_1
    iget-boolean v9, v0, Lcom/maxmpz/widget/player/Waveseek;->e0:Z

    .line 57
    .line 58
    if-ne v8, v9, :cond_4

    .line 59
    .line 60
    iget-object v4, v0, Lcom/maxmpz/widget/player/Waveseek;->d0:[F

    .line 61
    .line 62
    :cond_4
    if-nez v4, :cond_b

    .line 63
    .line 64
    iget v4, v0, Lׅ/b92;->K:I

    .line 65
    .line 66
    new-array v9, v4, [F

    .line 67
    .line 68
    iput-boolean v8, v0, Lcom/maxmpz/widget/player/Waveseek;->e0:Z

    .line 69
    .line 70
    iput-object v9, v0, Lcom/maxmpz/widget/player/Waveseek;->d0:[F

    .line 71
    .line 72
    if-eqz v8, :cond_5

    .line 73
    .line 74
    const/high16 v10, 0x3fc00000    # 1.5f

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_5
    const/high16 v10, 0x40400000    # 3.0f

    .line 78
    .line 79
    :goto_2
    const/high16 v11, 0x3e800000    # 0.25f

    .line 80
    .line 81
    if-eqz v8, :cond_6

    .line 82
    .line 83
    const/high16 v12, 0x3e800000    # 0.25f

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_6
    const v12, 0x3ea8f5c3    # 0.33f

    .line 87
    .line 88
    .line 89
    :goto_3
    if-eqz v8, :cond_7

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_7
    const/4 v11, 0x0

    .line 93
    :goto_4
    const/4 v8, 0x0

    .line 94
    :goto_5
    if-ge v8, v4, :cond_a

    .line 95
    .line 96
    int-to-float v13, v8

    .line 97
    add-float/2addr v13, v2

    .line 98
    mul-float v13, v13, v10

    .line 99
    .line 100
    int-to-float v14, v4

    .line 101
    div-float/2addr v13, v14

    .line 102
    add-float/2addr v13, v11

    .line 103
    float-to-double v13, v13

    .line 104
    const-wide v15, 0x400921fb54442d18L    # Math.PI

    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    mul-double v13, v13, v15

    .line 110
    .line 111
    const-wide/high16 v15, 0x4000000000000000L    # 2.0

    .line 112
    .line 113
    mul-double v13, v13, v15

    .line 114
    .line 115
    invoke-static {v13, v14}, Ljava/lang/Math;->sin(D)D

    .line 116
    .line 117
    .line 118
    move-result-wide v13

    .line 119
    double-to-float v13, v13

    .line 120
    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    .line 121
    .line 122
    .line 123
    move-result v13

    .line 124
    mul-float v13, v13, v12

    .line 125
    .line 126
    const v14, 0x3c23d70a    # 0.01f

    .line 127
    .line 128
    .line 129
    cmpg-float v15, v13, v14

    .line 130
    .line 131
    if-gtz v15, :cond_8

    .line 132
    .line 133
    const v13, 0x3c23d70a    # 0.01f

    .line 134
    .line 135
    .line 136
    goto :goto_6

    .line 137
    :cond_8
    const/high16 v14, 0x3f800000    # 1.0f

    .line 138
    .line 139
    cmpl-float v15, v13, v14

    .line 140
    .line 141
    if-lez v15, :cond_9

    .line 142
    .line 143
    const/high16 v13, 0x3f800000    # 1.0f

    .line 144
    .line 145
    :cond_9
    :goto_6
    aput v13, v9, v8

    .line 146
    .line 147
    add-int/lit8 v8, v8, 0x1

    .line 148
    .line 149
    goto :goto_5

    .line 150
    :cond_a
    move-object v4, v9

    .line 151
    :cond_b
    invoke-virtual {v4}, [F->clone()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    check-cast v4, [F

    .line 156
    .line 157
    iput-boolean v5, v0, Lcom/maxmpz/widget/player/Waveseek;->f0:Z

    .line 158
    .line 159
    goto :goto_7

    .line 160
    :cond_c
    iget-boolean v8, v0, Lׅ/b92;->n:Z

    .line 161
    .line 162
    if-eqz v8, :cond_d

    .line 163
    .line 164
    goto :goto_7

    .line 165
    :cond_d
    iget-object v4, v0, Lׅ/b92;->j:[F

    .line 166
    .line 167
    if-eqz v4, :cond_e

    .line 168
    .line 169
    goto :goto_7

    .line 170
    :cond_e
    iget-object v4, v0, Lׅ/b92;->i:[F

    .line 171
    .line 172
    goto :goto_7

    .line 173
    :cond_f
    iput-boolean v6, v0, Lcom/maxmpz/widget/player/Waveseek;->f0:Z

    .line 174
    .line 175
    :goto_7
    iget-boolean v8, v0, Lcom/maxmpz/widget/player/Waveseek;->a0:Z

    .line 176
    .line 177
    xor-int/2addr v8, v5

    .line 178
    invoke-virtual {v0, v4, v8}, Lׅ/b92;->c([FZ)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v1}, Lׅ/m22;->O()Z

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    if-eqz v4, :cond_10

    .line 186
    .line 187
    iget v4, v1, Lׅ/m22;->t:I

    .line 188
    .line 189
    if-eqz v4, :cond_10

    .line 190
    .line 191
    const/4 v4, 0x1

    .line 192
    goto :goto_8

    .line 193
    :cond_10
    const/4 v4, 0x0

    .line 194
    :goto_8
    iput-boolean v4, v0, Lcom/maxmpz/widget/player/Waveseek;->b0:Z

    .line 195
    .line 196
    invoke-static {v7}, Lׅ/ww0;->k(I)Z

    .line 197
    .line 198
    .line 199
    move-result v4

    .line 200
    if-nez v4, :cond_12

    .line 201
    .line 202
    invoke-virtual {v1}, Lׅ/m22;->Н()I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-gtz v1, :cond_11

    .line 207
    .line 208
    goto :goto_9

    .line 209
    :cond_11
    const/4 v5, 0x0

    .line 210
    :cond_12
    :goto_9
    iput-boolean v5, v0, Lcom/maxmpz/widget/player/Waveseek;->c0:Z

    .line 211
    .line 212
    iget-boolean v1, v0, Lcom/maxmpz/widget/player/Waveseek;->b0:Z

    .line 213
    .line 214
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 215
    .line 216
    .line 217
    goto :goto_a

    .line 218
    :cond_13
    iget-boolean v1, v0, Lcom/maxmpz/widget/player/Waveseek;->a0:Z

    .line 219
    .line 220
    xor-int/2addr v1, v5

    .line 221
    invoke-virtual {v0, v4, v1}, Lׅ/b92;->c([FZ)V

    .line 222
    .line 223
    .line 224
    iput-boolean v6, v0, Lcom/maxmpz/widget/player/Waveseek;->b0:Z

    .line 225
    .line 226
    iput-boolean v6, v0, Lcom/maxmpz/widget/player/Waveseek;->c0:Z

    .line 227
    .line 228
    iput-boolean v6, v0, Lcom/maxmpz/widget/player/Waveseek;->f0:Z

    .line 229
    .line 230
    invoke-virtual {v0, v6}, Landroid/view/View;->setEnabled(Z)V

    .line 231
    .line 232
    .line 233
    :goto_a
    iget-boolean v1, v0, Lcom/maxmpz/widget/player/Waveseek;->c0:Z

    .line 234
    .line 235
    if-eqz v1, :cond_14

    .line 236
    .line 237
    if-nez v3, :cond_14

    .line 238
    .line 239
    invoke-virtual {v0, v2, v6, v6}, Lׅ/b92;->с(FZZ)V

    .line 240
    .line 241
    .line 242
    :cond_14
    iput-boolean v6, v0, Lcom/maxmpz/widget/player/Waveseek;->a0:Z

    .line 243
    .line 244
    return-void
.end method

.method public final А(Lׅ/m22;)V
    .locals 1

    .line 1
    iget-object p1, p1, Lׅ/m22;->s:[F

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/Waveseek;->a0:Z

    .line 4
    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Lׅ/b92;->c([FZ)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/Waveseek;->f0:Z

    .line 12
    .line 13
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/Waveseek;->a0:Z

    .line 14
    .line 15
    return-void
.end method

.method public final К(FZ)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lׅ/b92;->с(FZZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
