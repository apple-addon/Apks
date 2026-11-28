.class public final Lׅ/kh;
.super Lׅ/sz1;
.source "_"


# instance fields
.field public final synthetic X:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lׅ/sz1;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lׅ/kh;->X:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final B(Landroid/view/View;I)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final H(I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lׅ/kh;->X:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 5
    .line 6
    iget-boolean v1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->g:Z

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->d(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final K()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/kh;->X:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->e:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->q:I

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    iget v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:I

    .line 11
    .line 12
    return v0
.end method

.method public final P(Landroid/view/View;FF)V
    .locals 5

    .line 1
    const/4 v0, 0x6

    .line 2
    const/4 v1, 0x3

    .line 3
    iget-object v2, p0, Lׅ/kh;->X:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    cmpg-float v4, p3, v3

    .line 7
    .line 8
    if-gez v4, :cond_2

    .line 9
    .line 10
    iget-boolean p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->B:Z

    .line 11
    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c:I

    .line 15
    .line 16
    :goto_0
    const/4 v0, 0x3

    .line 17
    goto/16 :goto_3

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->с:I

    .line 27
    .line 28
    if-le p2, p3, :cond_1

    .line 29
    .line 30
    move p2, p3

    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_1
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c()I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    iget-boolean v4, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->e:Z

    .line 39
    .line 40
    if-eqz v4, :cond_8

    .line 41
    .line 42
    invoke-virtual {v2, p1, p3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->f(Landroid/view/View;F)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_8

    .line 47
    .line 48
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    cmpg-float p2, p2, v3

    .line 57
    .line 58
    if-gez p2, :cond_3

    .line 59
    .line 60
    const/high16 p2, 0x43fa0000    # 500.0f

    .line 61
    .line 62
    cmpl-float p2, p3, p2

    .line 63
    .line 64
    if-gtz p2, :cond_4

    .line 65
    .line 66
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->q:I

    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    add-int/2addr v3, p3

    .line 77
    div-int/lit8 v3, v3, 0x2

    .line 78
    .line 79
    if-le p2, v3, :cond_5

    .line 80
    .line 81
    :cond_4
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->q:I

    .line 82
    .line 83
    const/4 v0, 0x5

    .line 84
    goto/16 :goto_3

    .line 85
    .line 86
    :cond_5
    iget-boolean p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->B:Z

    .line 87
    .line 88
    if-eqz p2, :cond_6

    .line 89
    .line 90
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c:I

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_6
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c()I

    .line 98
    .line 99
    .line 100
    move-result p3

    .line 101
    sub-int/2addr p2, p3

    .line 102
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 107
    .line 108
    .line 109
    move-result p3

    .line 110
    iget v3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->с:I

    .line 111
    .line 112
    sub-int/2addr p3, v3

    .line 113
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 114
    .line 115
    .line 116
    move-result p3

    .line 117
    if-ge p2, p3, :cond_7

    .line 118
    .line 119
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c()I

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    goto :goto_0

    .line 124
    :cond_7
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->с:I

    .line 125
    .line 126
    goto/16 :goto_3

    .line 127
    .line 128
    :cond_8
    const/4 v4, 0x4

    .line 129
    cmpl-float v3, p3, v3

    .line 130
    .line 131
    if-eqz v3, :cond_c

    .line 132
    .line 133
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 138
    .line 139
    .line 140
    move-result p3

    .line 141
    cmpl-float p2, p2, p3

    .line 142
    .line 143
    if-lez p2, :cond_9

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_9
    iget-boolean p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->B:Z

    .line 147
    .line 148
    if-eqz p2, :cond_a

    .line 149
    .line 150
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:I

    .line 151
    .line 152
    :goto_1
    const/4 v0, 0x4

    .line 153
    goto/16 :goto_3

    .line 154
    .line 155
    :cond_a
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 156
    .line 157
    .line 158
    move-result p2

    .line 159
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->с:I

    .line 160
    .line 161
    sub-int p3, p2, p3

    .line 162
    .line 163
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 164
    .line 165
    .line 166
    move-result p3

    .line 167
    iget v1, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:I

    .line 168
    .line 169
    sub-int/2addr p2, v1

    .line 170
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 171
    .line 172
    .line 173
    move-result p2

    .line 174
    if-ge p3, p2, :cond_b

    .line 175
    .line 176
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->с:I

    .line 180
    .line 181
    goto :goto_3

    .line 182
    :cond_b
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:I

    .line 183
    .line 184
    goto :goto_1

    .line 185
    :cond_c
    :goto_2
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 186
    .line 187
    .line 188
    move-result p2

    .line 189
    iget-boolean p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->B:Z

    .line 190
    .line 191
    if-eqz p3, :cond_e

    .line 192
    .line 193
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c:I

    .line 194
    .line 195
    sub-int p3, p2, p3

    .line 196
    .line 197
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 198
    .line 199
    .line 200
    move-result p3

    .line 201
    iget v0, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:I

    .line 202
    .line 203
    sub-int/2addr p2, v0

    .line 204
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 205
    .line 206
    .line 207
    move-result p2

    .line 208
    if-ge p3, p2, :cond_d

    .line 209
    .line 210
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c:I

    .line 211
    .line 212
    goto/16 :goto_0

    .line 213
    .line 214
    :cond_d
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:I

    .line 215
    .line 216
    goto :goto_1

    .line 217
    :cond_e
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->с:I

    .line 218
    .line 219
    if-ge p2, p3, :cond_10

    .line 220
    .line 221
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:I

    .line 222
    .line 223
    sub-int p3, p2, p3

    .line 224
    .line 225
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 226
    .line 227
    .line 228
    move-result p3

    .line 229
    if-ge p2, p3, :cond_f

    .line 230
    .line 231
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c()I

    .line 232
    .line 233
    .line 234
    move-result p2

    .line 235
    goto/16 :goto_0

    .line 236
    .line 237
    :cond_f
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 238
    .line 239
    .line 240
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->с:I

    .line 241
    .line 242
    goto :goto_3

    .line 243
    :cond_10
    sub-int p3, p2, p3

    .line 244
    .line 245
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 246
    .line 247
    .line 248
    move-result p3

    .line 249
    iget v1, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:I

    .line 250
    .line 251
    sub-int/2addr p2, v1

    .line 252
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 253
    .line 254
    .line 255
    move-result p2

    .line 256
    if-ge p3, p2, :cond_11

    .line 257
    .line 258
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 259
    .line 260
    .line 261
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->с:I

    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_11
    iget p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:I

    .line 265
    .line 266
    goto :goto_1

    .line 267
    :goto_3
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 268
    .line 269
    .line 270
    const/4 p3, 0x1

    .line 271
    invoke-virtual {v2, v0, p2, p1, p3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->g(IILandroid/view/View;Z)V

    .line 272
    .line 273
    .line 274
    return-void
.end method

.method public final p(Landroid/view/View;I)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/kh;->X:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    .line 3
    iget v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->h:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget-boolean v3, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->z:Z

    .line 10
    .line 11
    if-eqz v3, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    const/4 v3, 0x3

    .line 15
    if-ne v1, v3, :cond_3

    .line 16
    .line 17
    iget v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->v:I

    .line 18
    .line 19
    if-ne v1, p2, :cond_3

    .line 20
    .line 21
    iget-object p2, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->s:Ljava/lang/ref/WeakReference;

    .line 22
    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Landroid/view/View;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    const/4 p2, 0x0

    .line 33
    :goto_0
    if-eqz p2, :cond_3

    .line 34
    .line 35
    const/4 v1, -0x1

    .line 36
    invoke-virtual {p2, v1}, Landroid/view/View;->canScrollVertically(I)Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-eqz p2, :cond_3

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_3
    iget-object p2, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->r:Ljava/lang/ref/WeakReference;

    .line 44
    .line 45
    if-eqz p2, :cond_4

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    if-ne p2, p1, :cond_4

    .line 52
    .line 53
    return v2

    .line 54
    :cond_4
    :goto_1
    const/4 p1, 0x0

    .line 55
    return p1
.end method

.method public final А(Landroid/view/View;I)I
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/kh;->X:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-boolean v1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->e:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->q:I

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:I

    .line 15
    .line 16
    :goto_0
    if-ge p2, v0, :cond_1

    .line 17
    .line 18
    return v0

    .line 19
    :cond_1
    if-le p2, p1, :cond_2

    .line 20
    .line 21
    return p1

    .line 22
    :cond_2
    return p2
.end method

.method public final Р(Landroid/view/View;II)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/kh;->X:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    .line 3
    invoke-virtual {p1, p3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->о(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
