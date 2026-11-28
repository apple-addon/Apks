.class public final Lׅ/oc1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/util/List;

.field public B:Ljava/util/ArrayList;

.field public X:Lׅ/a4;

.field public final synthetic x:Landroidx/recyclerview/widget/RecyclerView;

.field public final А:Ljava/util/ArrayList;

.field public final В:Ljava/util/ArrayList;

.field public Х:I

.field public final х:I


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/oc1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/oc1;->В:Ljava/util/ArrayList;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lׅ/oc1;->B:Ljava/util/ArrayList;

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lׅ/oc1;->А:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-static {p1}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lׅ/oc1;->A:Ljava/util/List;

    .line 28
    .line 29
    const/4 p1, 0x2

    .line 30
    iput p1, p0, Lׅ/oc1;->х:I

    .line 31
    .line 32
    iput p1, p0, Lׅ/oc1;->Х:I

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oc1;->А:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    :goto_0
    if-ltz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lׅ/oc1;->х(I)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v1, v1, -0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 18
    .line 19
    .line 20
    sget-boolean v0, Landroidx/recyclerview/widget/RecyclerView;->t0:Z

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lׅ/oc1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 25
    .line 26
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->V:Lׅ/k90;

    .line 27
    .line 28
    iget-object v1, v0, Lׅ/k90;->А:[I

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    const/4 v2, -0x1

    .line 33
    invoke-static {v1, v2}, Ljava/util/Arrays;->fill([II)V

    .line 34
    .line 35
    .line 36
    :cond_1
    const/4 v1, 0x0

    .line 37
    iput v1, v0, Lׅ/k90;->A:I

    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public final B(I)I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/oc1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-ltz p1, :cond_1

    .line 4
    .line 5
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/qc1;->B()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ge p1, v1, :cond_1

    .line 12
    .line 13
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 14
    .line 15
    iget-boolean v1, v1, Lׅ/qc1;->X:Z

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    return p1

    .line 20
    :cond_0
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, p1, v1}, Lׅ/e3;->x(II)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_1
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    .line 29
    .line 30
    const-string v2, "invalid position "

    .line 31
    .line 32
    const-string v3, ". State item count is "

    .line 33
    .line 34
    invoke-static {p1, v2, v3}, Lׅ/fw1;->p(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 39
    .line 40
    invoke-virtual {v2}, Lׅ/qc1;->B()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-direct {v1, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v1
.end method

.method public final X(Lׅ/sc1;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/oc1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->V:Lׅ/k90;

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/sc1;->X()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    if-nez v2, :cond_f

    .line 12
    .line 13
    iget-object v2, p1, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    goto/16 :goto_8

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p1}, Lׅ/sc1;->x()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_e

    .line 28
    .line 29
    invoke-virtual {p1}, Lׅ/sc1;->K()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_d

    .line 34
    .line 35
    iget v2, p1, Lׅ/sc1;->y:I

    .line 36
    .line 37
    and-int/lit8 v2, v2, 0x10

    .line 38
    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    iget-object v2, p1, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 42
    .line 43
    sget-object v5, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 44
    .line 45
    invoke-virtual {v2}, Landroid/view/View;->hasTransientState()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    const/4 v2, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v2, 0x0

    .line 54
    :goto_0
    invoke-virtual {p1}, Lׅ/sc1;->isRecyclable()Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_b

    .line 59
    .line 60
    iget v5, p0, Lׅ/oc1;->Х:I

    .line 61
    .line 62
    if-lez v5, :cond_9

    .line 63
    .line 64
    iget v5, p1, Lׅ/sc1;->y:I

    .line 65
    .line 66
    and-int/lit16 v5, v5, 0x20e

    .line 67
    .line 68
    if-eqz v5, :cond_2

    .line 69
    .line 70
    goto :goto_5

    .line 71
    :cond_2
    iget-object v5, p0, Lׅ/oc1;->А:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    iget v7, p0, Lׅ/oc1;->Х:I

    .line 78
    .line 79
    if-lt v6, v7, :cond_3

    .line 80
    .line 81
    if-lez v6, :cond_3

    .line 82
    .line 83
    invoke-virtual {p0, v3}, Lׅ/oc1;->х(I)V

    .line 84
    .line 85
    .line 86
    add-int/lit8 v6, v6, -0x1

    .line 87
    .line 88
    :cond_3
    sget-boolean v7, Landroidx/recyclerview/widget/RecyclerView;->t0:Z

    .line 89
    .line 90
    if-eqz v7, :cond_8

    .line 91
    .line 92
    if-lez v6, :cond_8

    .line 93
    .line 94
    iget v7, p1, Lׅ/sc1;->B:I

    .line 95
    .line 96
    iget-object v8, v1, Lׅ/k90;->А:[I

    .line 97
    .line 98
    if-eqz v8, :cond_5

    .line 99
    .line 100
    iget v8, v1, Lׅ/k90;->A:I

    .line 101
    .line 102
    mul-int/lit8 v8, v8, 0x2

    .line 103
    .line 104
    const/4 v9, 0x0

    .line 105
    :goto_1
    if-ge v9, v8, :cond_5

    .line 106
    .line 107
    iget-object v10, v1, Lׅ/k90;->А:[I

    .line 108
    .line 109
    aget v10, v10, v9

    .line 110
    .line 111
    if-ne v10, v7, :cond_4

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_4
    add-int/lit8 v9, v9, 0x2

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    add-int/lit8 v6, v6, -0x1

    .line 118
    .line 119
    :goto_2
    if-ltz v6, :cond_7

    .line 120
    .line 121
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    check-cast v7, Lׅ/sc1;

    .line 126
    .line 127
    iget v7, v7, Lׅ/sc1;->B:I

    .line 128
    .line 129
    iget-object v8, v1, Lׅ/k90;->А:[I

    .line 130
    .line 131
    if-eqz v8, :cond_7

    .line 132
    .line 133
    iget v8, v1, Lׅ/k90;->A:I

    .line 134
    .line 135
    mul-int/lit8 v8, v8, 0x2

    .line 136
    .line 137
    const/4 v9, 0x0

    .line 138
    :goto_3
    if-ge v9, v8, :cond_7

    .line 139
    .line 140
    iget-object v10, v1, Lׅ/k90;->А:[I

    .line 141
    .line 142
    aget v10, v10, v9

    .line 143
    .line 144
    if-ne v10, v7, :cond_6

    .line 145
    .line 146
    add-int/lit8 v6, v6, -0x1

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_6
    add-int/lit8 v9, v9, 0x2

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_7
    add-int/2addr v6, v4

    .line 153
    :cond_8
    :goto_4
    invoke-virtual {v5, v6, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    const/4 v1, 0x1

    .line 157
    goto :goto_6

    .line 158
    :cond_9
    :goto_5
    const/4 v1, 0x0

    .line 159
    :goto_6
    if-nez v1, :cond_a

    .line 160
    .line 161
    invoke-virtual {p0, p1, v4}, Lׅ/oc1;->В(Lׅ/sc1;Z)V

    .line 162
    .line 163
    .line 164
    move v3, v1

    .line 165
    goto :goto_7

    .line 166
    :cond_a
    move v3, v1

    .line 167
    :cond_b
    const/4 v4, 0x0

    .line 168
    :goto_7
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->H:Lׅ/vb1;

    .line 169
    .line 170
    invoke-virtual {v0, p1}, Lׅ/vb1;->р(Lׅ/sc1;)V

    .line 171
    .line 172
    .line 173
    if-nez v3, :cond_c

    .line 174
    .line 175
    if-nez v4, :cond_c

    .line 176
    .line 177
    if-eqz v2, :cond_c

    .line 178
    .line 179
    const/4 v0, 0x0

    .line 180
    iput-object v0, p1, Lׅ/sc1;->p:Lׅ/ec1;

    .line 181
    .line 182
    iput-object v0, p1, Lׅ/sc1;->р:Landroidx/recyclerview/widget/RecyclerView;

    .line 183
    .line 184
    :cond_c
    return-void

    .line 185
    :cond_d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 186
    .line 187
    new-instance v1, Ljava/lang/StringBuilder;

    .line 188
    .line 189
    const-string v2, "Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle."

    .line 190
    .line 191
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    throw p1

    .line 209
    :cond_e
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 210
    .line 211
    new-instance v2, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    const-string v3, "Tmp detached view should be removed from RecyclerView before it can be recycled: "

    .line 214
    .line 215
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    invoke-direct {v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw v1

    .line 236
    :cond_f
    :goto_8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 237
    .line 238
    new-instance v2, Ljava/lang/StringBuilder;

    .line 239
    .line 240
    const-string v5, "Scrapped or attached views may not be recycled. isScrap:"

    .line 241
    .line 242
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p1}, Lׅ/sc1;->X()Z

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    const-string v5, " isAttached:"

    .line 253
    .line 254
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    iget-object p1, p1, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 258
    .line 259
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    if-eqz p1, :cond_10

    .line 264
    .line 265
    const/4 v3, 0x1

    .line 266
    :cond_10
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    invoke-direct {v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    throw v1
.end method

.method public final x(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget v0, p1, Lׅ/sc1;->y:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0xc

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/oc1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p1}, Lׅ/sc1;->y()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    iget-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 21
    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    invoke-virtual {p1}, Lׅ/sc1;->B()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    iget-boolean v0, v0, Lׅ/jt;->X:Z

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {p1}, Lׅ/sc1;->х()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v0, p0, Lׅ/oc1;->B:Ljava/util/ArrayList;

    .line 46
    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    new-instance v0, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lׅ/oc1;->B:Ljava/util/ArrayList;

    .line 55
    .line 56
    :cond_2
    iput-object p0, p1, Lׅ/sc1;->Н:Lׅ/oc1;

    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    iput-boolean v0, p1, Lׅ/sc1;->H:Z

    .line 60
    .line 61
    iget-object v0, p0, Lׅ/oc1;->B:Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    :goto_0
    invoke-virtual {p1}, Lׅ/sc1;->х()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_5

    .line 72
    .line 73
    invoke-virtual {p1}, Lׅ/sc1;->Х()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_5

    .line 78
    .line 79
    iget-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 80
    .line 81
    iget-boolean v0, v0, Lׅ/ec1;->B:Z

    .line 82
    .line 83
    if-eqz v0, :cond_4

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 87
    .line 88
    new-instance v0, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    const-string v2, "Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool."

    .line 91
    .line 92
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p1

    .line 110
    :cond_5
    :goto_1
    iput-object p0, p1, Lׅ/sc1;->Н:Lׅ/oc1;

    .line 111
    .line 112
    const/4 v0, 0x0

    .line 113
    iput-boolean v0, p1, Lׅ/sc1;->H:Z

    .line 114
    .line 115
    iget-object v0, p0, Lׅ/oc1;->В:Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public final y(IJ)Lׅ/sc1;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/oc1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iget-object v3, v2, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 8
    .line 9
    if-ltz v1, :cond_48

    .line 10
    .line 11
    invoke-virtual {v3}, Lׅ/qc1;->B()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    if-ge v1, v4, :cond_48

    .line 16
    .line 17
    iget-boolean v4, v3, Lׅ/qc1;->X:Z

    .line 18
    .line 19
    const/16 v5, 0x20

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v8, 0x0

    .line 23
    if-eqz v4, :cond_5

    .line 24
    .line 25
    iget-object v4, v0, Lׅ/oc1;->B:Ljava/util/ArrayList;

    .line 26
    .line 27
    if-eqz v4, :cond_4

    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_0

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_0
    const/4 v9, 0x0

    .line 37
    :goto_0
    if-ge v9, v4, :cond_2

    .line 38
    .line 39
    iget-object v10, v0, Lׅ/oc1;->B:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v10

    .line 45
    check-cast v10, Lׅ/sc1;

    .line 46
    .line 47
    invoke-virtual {v10}, Lׅ/sc1;->Н()Z

    .line 48
    .line 49
    .line 50
    move-result v11

    .line 51
    if-nez v11, :cond_1

    .line 52
    .line 53
    invoke-virtual {v10}, Lׅ/sc1;->getLayoutPosition()I

    .line 54
    .line 55
    .line 56
    move-result v11

    .line 57
    if-ne v11, v1, :cond_1

    .line 58
    .line 59
    invoke-virtual {v10, v5}, Lׅ/sc1;->В(I)V

    .line 60
    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_1
    add-int/lit8 v9, v9, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iget-object v9, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 67
    .line 68
    iget-boolean v9, v9, Lׅ/ec1;->B:Z

    .line 69
    .line 70
    if-eqz v9, :cond_4

    .line 71
    .line 72
    iget-object v9, v2, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 73
    .line 74
    invoke-virtual {v9, v1, v8}, Lׅ/e3;->x(II)I

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    if-lez v9, :cond_4

    .line 79
    .line 80
    iget-object v10, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 81
    .line 82
    invoke-virtual {v10}, Lׅ/ec1;->getItemCount()I

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    if-ge v9, v10, :cond_4

    .line 87
    .line 88
    iget-object v10, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 89
    .line 90
    invoke-virtual {v10, v9}, Lׅ/ec1;->getItemId(I)J

    .line 91
    .line 92
    .line 93
    move-result-wide v9

    .line 94
    const/4 v11, 0x0

    .line 95
    :goto_1
    if-ge v11, v4, :cond_4

    .line 96
    .line 97
    iget-object v12, v0, Lׅ/oc1;->B:Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v12

    .line 103
    check-cast v12, Lׅ/sc1;

    .line 104
    .line 105
    invoke-virtual {v12}, Lׅ/sc1;->Н()Z

    .line 106
    .line 107
    .line 108
    move-result v13

    .line 109
    if-nez v13, :cond_3

    .line 110
    .line 111
    iget-wide v13, v12, Lׅ/sc1;->A:J

    .line 112
    .line 113
    cmp-long v15, v13, v9

    .line 114
    .line 115
    if-nez v15, :cond_3

    .line 116
    .line 117
    invoke-virtual {v12, v5}, Lׅ/sc1;->В(I)V

    .line 118
    .line 119
    .line 120
    move-object v10, v12

    .line 121
    goto :goto_3

    .line 122
    :cond_3
    add-int/lit8 v11, v11, 0x1

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_4
    :goto_2
    move-object v10, v6

    .line 126
    :goto_3
    if-eqz v10, :cond_6

    .line 127
    .line 128
    const/4 v4, 0x1

    .line 129
    goto :goto_4

    .line 130
    :cond_5
    move-object v10, v6

    .line 131
    :cond_6
    const/4 v4, 0x0

    .line 132
    :goto_4
    iget-object v9, v0, Lׅ/oc1;->В:Ljava/util/ArrayList;

    .line 133
    .line 134
    iget-object v11, v0, Lׅ/oc1;->А:Ljava/util/ArrayList;

    .line 135
    .line 136
    if-nez v10, :cond_1c

    .line 137
    .line 138
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 139
    .line 140
    .line 141
    move-result v10

    .line 142
    const/4 v12, 0x0

    .line 143
    :goto_5
    if-ge v12, v10, :cond_9

    .line 144
    .line 145
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v13

    .line 149
    check-cast v13, Lׅ/sc1;

    .line 150
    .line 151
    invoke-virtual {v13}, Lׅ/sc1;->Н()Z

    .line 152
    .line 153
    .line 154
    move-result v14

    .line 155
    if-nez v14, :cond_8

    .line 156
    .line 157
    invoke-virtual {v13}, Lׅ/sc1;->getLayoutPosition()I

    .line 158
    .line 159
    .line 160
    move-result v14

    .line 161
    if-ne v14, v1, :cond_8

    .line 162
    .line 163
    invoke-virtual {v13}, Lׅ/sc1;->х()Z

    .line 164
    .line 165
    .line 166
    move-result v14

    .line 167
    if-nez v14, :cond_8

    .line 168
    .line 169
    iget-boolean v14, v3, Lׅ/qc1;->X:Z

    .line 170
    .line 171
    if-nez v14, :cond_7

    .line 172
    .line 173
    invoke-virtual {v13}, Lׅ/sc1;->Х()Z

    .line 174
    .line 175
    .line 176
    move-result v14

    .line 177
    if-nez v14, :cond_8

    .line 178
    .line 179
    :cond_7
    invoke-virtual {v13, v5}, Lׅ/sc1;->В(I)V

    .line 180
    .line 181
    .line 182
    move-object v10, v13

    .line 183
    const/16 v16, 0x1

    .line 184
    .line 185
    goto/16 :goto_b

    .line 186
    .line 187
    :cond_8
    add-int/lit8 v12, v12, 0x1

    .line 188
    .line 189
    goto :goto_5

    .line 190
    :cond_9
    iget-object v10, v2, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 191
    .line 192
    iget-object v10, v10, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v10, Ljava/util/ArrayList;

    .line 195
    .line 196
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 197
    .line 198
    .line 199
    move-result v12

    .line 200
    const/4 v13, 0x0

    .line 201
    :goto_6
    if-ge v13, v12, :cond_b

    .line 202
    .line 203
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v14

    .line 207
    check-cast v14, Landroid/view/View;

    .line 208
    .line 209
    invoke-static {v14}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 210
    .line 211
    .line 212
    move-result-object v15

    .line 213
    const/16 v16, 0x1

    .line 214
    .line 215
    invoke-virtual {v15}, Lׅ/sc1;->getLayoutPosition()I

    .line 216
    .line 217
    .line 218
    move-result v7

    .line 219
    if-ne v7, v1, :cond_a

    .line 220
    .line 221
    invoke-virtual {v15}, Lׅ/sc1;->х()Z

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    if-nez v7, :cond_a

    .line 226
    .line 227
    invoke-virtual {v15}, Lׅ/sc1;->Х()Z

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    if-nez v7, :cond_a

    .line 232
    .line 233
    goto :goto_7

    .line 234
    :cond_a
    add-int/lit8 v13, v13, 0x1

    .line 235
    .line 236
    goto :goto_6

    .line 237
    :cond_b
    const/16 v16, 0x1

    .line 238
    .line 239
    move-object v14, v6

    .line 240
    :goto_7
    if-eqz v14, :cond_11

    .line 241
    .line 242
    invoke-static {v14}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    iget-object v10, v2, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 247
    .line 248
    iget-object v12, v10, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast v12, Lׅ/m51;

    .line 251
    .line 252
    iget-object v13, v10, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast v13, Lׅ/cc1;

    .line 255
    .line 256
    iget-object v13, v13, Lׅ/cc1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 257
    .line 258
    invoke-virtual {v13, v14}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 259
    .line 260
    .line 261
    move-result v13

    .line 262
    if-ltz v13, :cond_10

    .line 263
    .line 264
    invoke-virtual {v12, v13}, Lׅ/m51;->Х(I)Z

    .line 265
    .line 266
    .line 267
    move-result v15

    .line 268
    if-eqz v15, :cond_f

    .line 269
    .line 270
    invoke-virtual {v12, v13}, Lׅ/m51;->B(I)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v10, v14}, Lׅ/ft0;->N(Landroid/view/View;)V

    .line 274
    .line 275
    .line 276
    iget-object v10, v2, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 277
    .line 278
    iget-object v12, v10, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 279
    .line 280
    check-cast v12, Lׅ/m51;

    .line 281
    .line 282
    iget-object v10, v10, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 283
    .line 284
    check-cast v10, Lׅ/cc1;

    .line 285
    .line 286
    iget-object v10, v10, Lׅ/cc1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 287
    .line 288
    invoke-virtual {v10, v14}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 289
    .line 290
    .line 291
    move-result v10

    .line 292
    const/4 v13, -0x1

    .line 293
    if-ne v10, v13, :cond_c

    .line 294
    .line 295
    :goto_8
    const/4 v10, -0x1

    .line 296
    goto :goto_9

    .line 297
    :cond_c
    invoke-virtual {v12, v10}, Lׅ/m51;->Х(I)Z

    .line 298
    .line 299
    .line 300
    move-result v15

    .line 301
    if-eqz v15, :cond_d

    .line 302
    .line 303
    goto :goto_8

    .line 304
    :cond_d
    invoke-virtual {v12, v10}, Lׅ/m51;->А(I)I

    .line 305
    .line 306
    .line 307
    move-result v12

    .line 308
    sub-int/2addr v10, v12

    .line 309
    :goto_9
    if-eq v10, v13, :cond_e

    .line 310
    .line 311
    iget-object v12, v2, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 312
    .line 313
    invoke-virtual {v12, v10}, Lׅ/ft0;->р(I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0, v14}, Lׅ/oc1;->x(Landroid/view/View;)V

    .line 317
    .line 318
    .line 319
    const/16 v10, 0x2020

    .line 320
    .line 321
    invoke-virtual {v7, v10}, Lׅ/sc1;->В(I)V

    .line 322
    .line 323
    .line 324
    move-object v10, v7

    .line 325
    goto :goto_b

    .line 326
    :cond_e
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 327
    .line 328
    new-instance v3, Ljava/lang/StringBuilder;

    .line 329
    .line 330
    const-string v4, "layout index should not be -1 after unhiding a view:"

    .line 331
    .line 332
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    throw v1

    .line 353
    :cond_f
    new-instance v1, Ljava/lang/RuntimeException;

    .line 354
    .line 355
    new-instance v2, Ljava/lang/StringBuilder;

    .line 356
    .line 357
    const-string v3, "trying to unhide a view that was not hidden"

    .line 358
    .line 359
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    throw v1

    .line 373
    :cond_10
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 374
    .line 375
    new-instance v2, Ljava/lang/StringBuilder;

    .line 376
    .line 377
    const-string v3, "view is not a child, cannot hide "

    .line 378
    .line 379
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    throw v1

    .line 393
    :cond_11
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 394
    .line 395
    .line 396
    move-result v7

    .line 397
    const/4 v10, 0x0

    .line 398
    :goto_a
    if-ge v10, v7, :cond_13

    .line 399
    .line 400
    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v12

    .line 404
    check-cast v12, Lׅ/sc1;

    .line 405
    .line 406
    invoke-virtual {v12}, Lׅ/sc1;->х()Z

    .line 407
    .line 408
    .line 409
    move-result v13

    .line 410
    if-nez v13, :cond_12

    .line 411
    .line 412
    invoke-virtual {v12}, Lׅ/sc1;->getLayoutPosition()I

    .line 413
    .line 414
    .line 415
    move-result v13

    .line 416
    if-ne v13, v1, :cond_12

    .line 417
    .line 418
    invoke-virtual {v12}, Lׅ/sc1;->А()Z

    .line 419
    .line 420
    .line 421
    move-result v13

    .line 422
    if-nez v13, :cond_12

    .line 423
    .line 424
    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-object v10, v12

    .line 428
    goto :goto_b

    .line 429
    :cond_12
    add-int/lit8 v10, v10, 0x1

    .line 430
    .line 431
    goto :goto_a

    .line 432
    :cond_13
    move-object v10, v6

    .line 433
    :goto_b
    if-eqz v10, :cond_1d

    .line 434
    .line 435
    invoke-virtual {v10}, Lׅ/sc1;->Х()Z

    .line 436
    .line 437
    .line 438
    move-result v7

    .line 439
    if-eqz v7, :cond_14

    .line 440
    .line 441
    iget-boolean v7, v3, Lׅ/qc1;->X:Z

    .line 442
    .line 443
    goto :goto_c

    .line 444
    :cond_14
    iget v7, v10, Lׅ/sc1;->B:I

    .line 445
    .line 446
    if-ltz v7, :cond_1b

    .line 447
    .line 448
    iget-object v12, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 449
    .line 450
    invoke-virtual {v12}, Lׅ/ec1;->getItemCount()I

    .line 451
    .line 452
    .line 453
    move-result v12

    .line 454
    if-ge v7, v12, :cond_1b

    .line 455
    .line 456
    iget-boolean v7, v3, Lׅ/qc1;->X:Z

    .line 457
    .line 458
    if-nez v7, :cond_16

    .line 459
    .line 460
    iget-object v7, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 461
    .line 462
    iget v12, v10, Lׅ/sc1;->B:I

    .line 463
    .line 464
    invoke-virtual {v7, v12}, Lׅ/ec1;->getItemViewType(I)I

    .line 465
    .line 466
    .line 467
    move-result v7

    .line 468
    iget v12, v10, Lׅ/sc1;->х:I

    .line 469
    .line 470
    if-eq v7, v12, :cond_16

    .line 471
    .line 472
    :cond_15
    const/4 v7, 0x0

    .line 473
    goto :goto_c

    .line 474
    :cond_16
    iget-object v7, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 475
    .line 476
    iget-boolean v12, v7, Lׅ/ec1;->B:Z

    .line 477
    .line 478
    if-eqz v12, :cond_17

    .line 479
    .line 480
    iget-wide v12, v10, Lׅ/sc1;->A:J

    .line 481
    .line 482
    iget v14, v10, Lׅ/sc1;->B:I

    .line 483
    .line 484
    invoke-virtual {v7, v14}, Lׅ/ec1;->getItemId(I)J

    .line 485
    .line 486
    .line 487
    move-result-wide v14

    .line 488
    cmp-long v7, v12, v14

    .line 489
    .line 490
    if-nez v7, :cond_15

    .line 491
    .line 492
    :cond_17
    const/4 v7, 0x1

    .line 493
    :goto_c
    if-nez v7, :cond_1a

    .line 494
    .line 495
    const/4 v7, 0x4

    .line 496
    invoke-virtual {v10, v7}, Lׅ/sc1;->В(I)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {v10}, Lׅ/sc1;->X()Z

    .line 500
    .line 501
    .line 502
    move-result v7

    .line 503
    if-eqz v7, :cond_18

    .line 504
    .line 505
    iget-object v7, v10, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 506
    .line 507
    invoke-virtual {v2, v7, v8}, Landroidx/recyclerview/widget/RecyclerView;->removeDetachedView(Landroid/view/View;Z)V

    .line 508
    .line 509
    .line 510
    iget-object v7, v10, Lׅ/sc1;->Н:Lׅ/oc1;

    .line 511
    .line 512
    invoke-virtual {v7, v10}, Lׅ/oc1;->у(Lׅ/sc1;)V

    .line 513
    .line 514
    .line 515
    goto :goto_d

    .line 516
    :cond_18
    invoke-virtual {v10}, Lׅ/sc1;->Н()Z

    .line 517
    .line 518
    .line 519
    move-result v7

    .line 520
    if-eqz v7, :cond_19

    .line 521
    .line 522
    iget v7, v10, Lׅ/sc1;->y:I

    .line 523
    .line 524
    and-int/lit8 v7, v7, -0x21

    .line 525
    .line 526
    iput v7, v10, Lׅ/sc1;->y:I

    .line 527
    .line 528
    :cond_19
    :goto_d
    invoke-virtual {v0, v10}, Lׅ/oc1;->X(Lׅ/sc1;)V

    .line 529
    .line 530
    .line 531
    move-object v10, v6

    .line 532
    goto :goto_e

    .line 533
    :cond_1a
    const/4 v4, 0x1

    .line 534
    goto :goto_e

    .line 535
    :cond_1b
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    .line 536
    .line 537
    new-instance v3, Ljava/lang/StringBuilder;

    .line 538
    .line 539
    const-string v4, "Inconsistency detected. Invalid view holder adapter position"

    .line 540
    .line 541
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 552
    .line 553
    .line 554
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v2

    .line 558
    invoke-direct {v1, v2}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    throw v1

    .line 562
    :cond_1c
    const/16 v16, 0x1

    .line 563
    .line 564
    :cond_1d
    :goto_e
    const-wide/16 v17, 0x0

    .line 565
    .line 566
    const-wide v19, 0x7fffffffffffffffL

    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    const-wide/16 v21, 0x3

    .line 572
    .line 573
    if-nez v10, :cond_31

    .line 574
    .line 575
    iget-object v12, v2, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 576
    .line 577
    invoke-virtual {v12, v1, v8}, Lׅ/e3;->x(II)I

    .line 578
    .line 579
    .line 580
    move-result v12

    .line 581
    if-ltz v12, :cond_30

    .line 582
    .line 583
    iget-object v13, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 584
    .line 585
    invoke-virtual {v13}, Lׅ/ec1;->getItemCount()I

    .line 586
    .line 587
    .line 588
    move-result v13

    .line 589
    if-ge v12, v13, :cond_30

    .line 590
    .line 591
    iget-object v13, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 592
    .line 593
    invoke-virtual {v13, v12}, Lׅ/ec1;->getItemViewType(I)I

    .line 594
    .line 595
    .line 596
    move-result v13

    .line 597
    const-wide/16 v23, 0x4

    .line 598
    .line 599
    iget-object v14, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 600
    .line 601
    iget-boolean v15, v14, Lׅ/ec1;->B:Z

    .line 602
    .line 603
    if-eqz v15, :cond_25

    .line 604
    .line 605
    invoke-virtual {v14, v12}, Lׅ/ec1;->getItemId(I)J

    .line 606
    .line 607
    .line 608
    move-result-wide v14

    .line 609
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 610
    .line 611
    .line 612
    move-result v10

    .line 613
    add-int/lit8 v10, v10, -0x1

    .line 614
    .line 615
    :goto_f
    if-ltz v10, :cond_21

    .line 616
    .line 617
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v25

    .line 621
    const/16 v26, 0x2

    .line 622
    .line 623
    move-object/from16 v7, v25

    .line 624
    .line 625
    check-cast v7, Lׅ/sc1;

    .line 626
    .line 627
    move-object/from16 v27, v9

    .line 628
    .line 629
    iget-wide v8, v7, Lׅ/sc1;->A:J

    .line 630
    .line 631
    cmp-long v28, v8, v14

    .line 632
    .line 633
    if-nez v28, :cond_20

    .line 634
    .line 635
    invoke-virtual {v7}, Lׅ/sc1;->Н()Z

    .line 636
    .line 637
    .line 638
    move-result v8

    .line 639
    if-nez v8, :cond_20

    .line 640
    .line 641
    iget v8, v7, Lׅ/sc1;->х:I

    .line 642
    .line 643
    if-ne v13, v8, :cond_1f

    .line 644
    .line 645
    invoke-virtual {v7, v5}, Lׅ/sc1;->В(I)V

    .line 646
    .line 647
    .line 648
    invoke-virtual {v7}, Lׅ/sc1;->Х()Z

    .line 649
    .line 650
    .line 651
    move-result v5

    .line 652
    if-eqz v5, :cond_1e

    .line 653
    .line 654
    iget-boolean v5, v3, Lׅ/qc1;->X:Z

    .line 655
    .line 656
    if-nez v5, :cond_1e

    .line 657
    .line 658
    iget v5, v7, Lׅ/sc1;->y:I

    .line 659
    .line 660
    and-int/lit8 v5, v5, -0xf

    .line 661
    .line 662
    or-int/lit8 v5, v5, 0x2

    .line 663
    .line 664
    iput v5, v7, Lׅ/sc1;->y:I

    .line 665
    .line 666
    :cond_1e
    :goto_10
    move-object v10, v7

    .line 667
    goto :goto_13

    .line 668
    :cond_1f
    move-object/from16 v8, v27

    .line 669
    .line 670
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    iget-object v9, v7, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 674
    .line 675
    const/4 v5, 0x0

    .line 676
    invoke-virtual {v2, v9, v5}, Landroidx/recyclerview/widget/RecyclerView;->removeDetachedView(Landroid/view/View;Z)V

    .line 677
    .line 678
    .line 679
    iget-object v7, v7, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 680
    .line 681
    invoke-static {v7}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 682
    .line 683
    .line 684
    move-result-object v7

    .line 685
    iput-object v6, v7, Lׅ/sc1;->Н:Lׅ/oc1;

    .line 686
    .line 687
    iput-boolean v5, v7, Lׅ/sc1;->H:Z

    .line 688
    .line 689
    iget v5, v7, Lׅ/sc1;->y:I

    .line 690
    .line 691
    and-int/lit8 v5, v5, -0x21

    .line 692
    .line 693
    iput v5, v7, Lׅ/sc1;->y:I

    .line 694
    .line 695
    invoke-virtual {v0, v7}, Lׅ/oc1;->X(Lׅ/sc1;)V

    .line 696
    .line 697
    .line 698
    goto :goto_11

    .line 699
    :cond_20
    move-object/from16 v8, v27

    .line 700
    .line 701
    :goto_11
    add-int/lit8 v10, v10, -0x1

    .line 702
    .line 703
    move-object v9, v8

    .line 704
    const/16 v5, 0x20

    .line 705
    .line 706
    const/4 v8, 0x0

    .line 707
    goto :goto_f

    .line 708
    :cond_21
    const/16 v26, 0x2

    .line 709
    .line 710
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 711
    .line 712
    .line 713
    move-result v5

    .line 714
    add-int/lit8 v5, v5, -0x1

    .line 715
    .line 716
    :goto_12
    if-ltz v5, :cond_23

    .line 717
    .line 718
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 719
    .line 720
    .line 721
    move-result-object v7

    .line 722
    check-cast v7, Lׅ/sc1;

    .line 723
    .line 724
    iget-wide v8, v7, Lׅ/sc1;->A:J

    .line 725
    .line 726
    cmp-long v10, v8, v14

    .line 727
    .line 728
    if-nez v10, :cond_24

    .line 729
    .line 730
    invoke-virtual {v7}, Lׅ/sc1;->А()Z

    .line 731
    .line 732
    .line 733
    move-result v8

    .line 734
    if-nez v8, :cond_24

    .line 735
    .line 736
    iget v8, v7, Lׅ/sc1;->х:I

    .line 737
    .line 738
    if-ne v13, v8, :cond_22

    .line 739
    .line 740
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 741
    .line 742
    .line 743
    goto :goto_10

    .line 744
    :cond_22
    invoke-virtual {v0, v5}, Lׅ/oc1;->х(I)V

    .line 745
    .line 746
    .line 747
    :cond_23
    move-object v10, v6

    .line 748
    goto :goto_13

    .line 749
    :cond_24
    add-int/lit8 v5, v5, -0x1

    .line 750
    .line 751
    goto :goto_12

    .line 752
    :goto_13
    if-eqz v10, :cond_26

    .line 753
    .line 754
    iput v12, v10, Lׅ/sc1;->B:I

    .line 755
    .line 756
    const/4 v4, 0x1

    .line 757
    goto :goto_14

    .line 758
    :cond_25
    const/16 v26, 0x2

    .line 759
    .line 760
    :cond_26
    :goto_14
    if-nez v10, :cond_2a

    .line 761
    .line 762
    invoke-virtual {v0}, Lׅ/oc1;->А()Lׅ/a4;

    .line 763
    .line 764
    .line 765
    move-result-object v5

    .line 766
    iget-object v5, v5, Lׅ/a4;->X:Ljava/lang/Object;

    .line 767
    .line 768
    check-cast v5, Landroid/util/SparseArray;

    .line 769
    .line 770
    invoke-virtual {v5, v13}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 771
    .line 772
    .line 773
    move-result-object v5

    .line 774
    check-cast v5, Lׅ/nc1;

    .line 775
    .line 776
    if-eqz v5, :cond_28

    .line 777
    .line 778
    iget-object v5, v5, Lׅ/nc1;->В:Ljava/util/ArrayList;

    .line 779
    .line 780
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 781
    .line 782
    .line 783
    move-result v7

    .line 784
    if-nez v7, :cond_28

    .line 785
    .line 786
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 787
    .line 788
    .line 789
    move-result v7

    .line 790
    add-int/lit8 v7, v7, -0x1

    .line 791
    .line 792
    :goto_15
    if-ltz v7, :cond_28

    .line 793
    .line 794
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 795
    .line 796
    .line 797
    move-result-object v8

    .line 798
    check-cast v8, Lׅ/sc1;

    .line 799
    .line 800
    invoke-virtual {v8}, Lׅ/sc1;->А()Z

    .line 801
    .line 802
    .line 803
    move-result v8

    .line 804
    if-nez v8, :cond_27

    .line 805
    .line 806
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 807
    .line 808
    .line 809
    move-result-object v5

    .line 810
    check-cast v5, Lׅ/sc1;

    .line 811
    .line 812
    goto :goto_16

    .line 813
    :cond_27
    add-int/lit8 v7, v7, -0x1

    .line 814
    .line 815
    goto :goto_15

    .line 816
    :cond_28
    move-object v5, v6

    .line 817
    :goto_16
    if-eqz v5, :cond_29

    .line 818
    .line 819
    invoke-virtual {v5}, Lׅ/sc1;->К()V

    .line 820
    .line 821
    .line 822
    sget-object v7, Landroidx/recyclerview/widget/RecyclerView;->q0:[I

    .line 823
    .line 824
    :cond_29
    move-object v10, v5

    .line 825
    :cond_2a
    if-nez v10, :cond_32

    .line 826
    .line 827
    invoke-static {}, Landroidx/recyclerview/widget/RecyclerView;->j()J

    .line 828
    .line 829
    .line 830
    move-result-wide v7

    .line 831
    cmp-long v5, p2, v19

    .line 832
    .line 833
    if-eqz v5, :cond_2d

    .line 834
    .line 835
    iget-object v5, v0, Lׅ/oc1;->X:Lׅ/a4;

    .line 836
    .line 837
    invoke-virtual {v5, v13}, Lׅ/a4;->B(I)Lׅ/nc1;

    .line 838
    .line 839
    .line 840
    move-result-object v5

    .line 841
    iget-wide v9, v5, Lׅ/nc1;->А:J

    .line 842
    .line 843
    cmp-long v5, v9, v17

    .line 844
    .line 845
    if-eqz v5, :cond_2c

    .line 846
    .line 847
    add-long/2addr v9, v7

    .line 848
    cmp-long v5, v9, p2

    .line 849
    .line 850
    if-gez v5, :cond_2b

    .line 851
    .line 852
    goto :goto_17

    .line 853
    :cond_2b
    const/4 v5, 0x0

    .line 854
    goto :goto_18

    .line 855
    :cond_2c
    :goto_17
    const/4 v5, 0x1

    .line 856
    :goto_18
    if-nez v5, :cond_2d

    .line 857
    .line 858
    return-object v6

    .line 859
    :cond_2d
    iget-object v5, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 860
    .line 861
    invoke-virtual {v5, v2, v13}, Lׅ/ec1;->createViewHolder(Landroid/view/ViewGroup;I)Lׅ/sc1;

    .line 862
    .line 863
    .line 864
    move-result-object v10

    .line 865
    sget-boolean v5, Landroidx/recyclerview/widget/RecyclerView;->t0:Z

    .line 866
    .line 867
    if-eqz v5, :cond_2e

    .line 868
    .line 869
    iget-object v5, v10, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 870
    .line 871
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView;->b(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;

    .line 872
    .line 873
    .line 874
    move-result-object v5

    .line 875
    if-eqz v5, :cond_2e

    .line 876
    .line 877
    new-instance v9, Ljava/lang/ref/WeakReference;

    .line 878
    .line 879
    invoke-direct {v9, v5}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 880
    .line 881
    .line 882
    iput-object v9, v10, Lׅ/sc1;->В:Ljava/lang/ref/WeakReference;

    .line 883
    .line 884
    :cond_2e
    invoke-static {}, Landroidx/recyclerview/widget/RecyclerView;->j()J

    .line 885
    .line 886
    .line 887
    move-result-wide v11

    .line 888
    iget-object v5, v0, Lׅ/oc1;->X:Lׅ/a4;

    .line 889
    .line 890
    sub-long/2addr v11, v7

    .line 891
    invoke-virtual {v5, v13}, Lׅ/a4;->B(I)Lׅ/nc1;

    .line 892
    .line 893
    .line 894
    move-result-object v5

    .line 895
    iget-wide v7, v5, Lׅ/nc1;->А:J

    .line 896
    .line 897
    cmp-long v9, v7, v17

    .line 898
    .line 899
    if-nez v9, :cond_2f

    .line 900
    .line 901
    goto :goto_19

    .line 902
    :cond_2f
    div-long v7, v7, v23

    .line 903
    .line 904
    mul-long v7, v7, v21

    .line 905
    .line 906
    div-long v11, v11, v23

    .line 907
    .line 908
    add-long/2addr v11, v7

    .line 909
    :goto_19
    iput-wide v11, v5, Lׅ/nc1;->А:J

    .line 910
    .line 911
    goto :goto_1a

    .line 912
    :cond_30
    new-instance v4, Ljava/lang/IndexOutOfBoundsException;

    .line 913
    .line 914
    const-string v5, "(offset:"

    .line 915
    .line 916
    const-string v6, ").state:"

    .line 917
    .line 918
    const-string v7, "Inconsistency detected. Invalid item position "

    .line 919
    .line 920
    invoke-static {v7, v1, v5, v12, v6}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 921
    .line 922
    .line 923
    move-result-object v1

    .line 924
    invoke-virtual {v3}, Lׅ/qc1;->B()I

    .line 925
    .line 926
    .line 927
    move-result v3

    .line 928
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 929
    .line 930
    .line 931
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 932
    .line 933
    .line 934
    move-result-object v2

    .line 935
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 936
    .line 937
    .line 938
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 939
    .line 940
    .line 941
    move-result-object v1

    .line 942
    invoke-direct {v4, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 943
    .line 944
    .line 945
    throw v4

    .line 946
    :cond_31
    const-wide/16 v23, 0x4

    .line 947
    .line 948
    const/16 v26, 0x2

    .line 949
    .line 950
    :cond_32
    :goto_1a
    if-eqz v4, :cond_34

    .line 951
    .line 952
    iget-boolean v5, v3, Lׅ/qc1;->X:Z

    .line 953
    .line 954
    if-nez v5, :cond_34

    .line 955
    .line 956
    iget v5, v10, Lׅ/sc1;->y:I

    .line 957
    .line 958
    and-int/lit16 v7, v5, 0x2000

    .line 959
    .line 960
    if-eqz v7, :cond_33

    .line 961
    .line 962
    const/4 v7, 0x1

    .line 963
    goto :goto_1b

    .line 964
    :cond_33
    const/4 v7, 0x0

    .line 965
    :goto_1b
    if-eqz v7, :cond_34

    .line 966
    .line 967
    and-int/lit16 v5, v5, -0x2001

    .line 968
    .line 969
    iput v5, v10, Lׅ/sc1;->y:I

    .line 970
    .line 971
    iget-boolean v5, v3, Lׅ/qc1;->у:Z

    .line 972
    .line 973
    if-eqz v5, :cond_34

    .line 974
    .line 975
    invoke-static {v10}, Lׅ/jt;->А(Lׅ/sc1;)V

    .line 976
    .line 977
    .line 978
    iget-object v5, v2, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 979
    .line 980
    invoke-virtual {v10}, Lׅ/sc1;->B()Ljava/util/List;

    .line 981
    .line 982
    .line 983
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 984
    .line 985
    .line 986
    new-instance v5, Lׅ/jg0;

    .line 987
    .line 988
    const/4 v7, 0x2

    .line 989
    invoke-direct {v5, v7}, Lׅ/jg0;-><init>(I)V

    .line 990
    .line 991
    .line 992
    invoke-virtual {v5, v10}, Lׅ/jg0;->В(Lׅ/sc1;)V

    .line 993
    .line 994
    .line 995
    invoke-virtual {v2, v10, v5}, Landroidx/recyclerview/widget/RecyclerView;->D(Lׅ/sc1;Lׅ/jg0;)V

    .line 996
    .line 997
    .line 998
    :cond_34
    iget-boolean v5, v3, Lׅ/qc1;->X:Z

    .line 999
    .line 1000
    if-eqz v5, :cond_35

    .line 1001
    .line 1002
    invoke-virtual {v10}, Lׅ/sc1;->A()Z

    .line 1003
    .line 1004
    .line 1005
    move-result v5

    .line 1006
    if-eqz v5, :cond_35

    .line 1007
    .line 1008
    iput v1, v10, Lׅ/sc1;->Х:I

    .line 1009
    .line 1010
    goto :goto_1d

    .line 1011
    :cond_35
    invoke-virtual {v10}, Lׅ/sc1;->A()Z

    .line 1012
    .line 1013
    .line 1014
    move-result v5

    .line 1015
    if-eqz v5, :cond_38

    .line 1016
    .line 1017
    iget v5, v10, Lׅ/sc1;->y:I

    .line 1018
    .line 1019
    const/16 v26, 0x2

    .line 1020
    .line 1021
    and-int/lit8 v5, v5, 0x2

    .line 1022
    .line 1023
    if-eqz v5, :cond_36

    .line 1024
    .line 1025
    const/4 v5, 0x1

    .line 1026
    goto :goto_1c

    .line 1027
    :cond_36
    const/4 v5, 0x0

    .line 1028
    :goto_1c
    if-nez v5, :cond_38

    .line 1029
    .line 1030
    invoke-virtual {v10}, Lׅ/sc1;->х()Z

    .line 1031
    .line 1032
    .line 1033
    move-result v5

    .line 1034
    if-eqz v5, :cond_37

    .line 1035
    .line 1036
    goto :goto_1f

    .line 1037
    :cond_37
    :goto_1d
    const/4 v5, 0x0

    .line 1038
    const/4 v7, 0x0

    .line 1039
    :goto_1e
    const/4 v8, 0x1

    .line 1040
    goto/16 :goto_27

    .line 1041
    .line 1042
    :cond_38
    :goto_1f
    iget-object v5, v2, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 1043
    .line 1044
    const/4 v7, 0x0

    .line 1045
    invoke-virtual {v5, v1, v7}, Lׅ/e3;->x(II)I

    .line 1046
    .line 1047
    .line 1048
    move-result v5

    .line 1049
    iput-object v6, v10, Lׅ/sc1;->p:Lׅ/ec1;

    .line 1050
    .line 1051
    iput-object v2, v10, Lׅ/sc1;->р:Landroidx/recyclerview/widget/RecyclerView;

    .line 1052
    .line 1053
    iget v8, v10, Lׅ/sc1;->х:I

    .line 1054
    .line 1055
    invoke-static {}, Landroidx/recyclerview/widget/RecyclerView;->j()J

    .line 1056
    .line 1057
    .line 1058
    move-result-wide v11

    .line 1059
    cmp-long v9, p2, v19

    .line 1060
    .line 1061
    if-eqz v9, :cond_3a

    .line 1062
    .line 1063
    iget-object v9, v0, Lׅ/oc1;->X:Lׅ/a4;

    .line 1064
    .line 1065
    invoke-virtual {v9, v8}, Lׅ/a4;->B(I)Lׅ/nc1;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v8

    .line 1069
    iget-wide v8, v8, Lׅ/nc1;->A:J

    .line 1070
    .line 1071
    cmp-long v13, v8, v17

    .line 1072
    .line 1073
    if-eqz v13, :cond_3a

    .line 1074
    .line 1075
    add-long/2addr v8, v11

    .line 1076
    cmp-long v13, v8, p2

    .line 1077
    .line 1078
    if-gez v13, :cond_39

    .line 1079
    .line 1080
    goto :goto_20

    .line 1081
    :cond_39
    const/4 v5, 0x0

    .line 1082
    goto :goto_1e

    .line 1083
    :cond_3a
    :goto_20
    iget-object v8, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 1084
    .line 1085
    invoke-virtual {v8, v10, v5}, Lׅ/ec1;->bindViewHolder(Lׅ/sc1;I)V

    .line 1086
    .line 1087
    .line 1088
    invoke-static {}, Landroidx/recyclerview/widget/RecyclerView;->j()J

    .line 1089
    .line 1090
    .line 1091
    move-result-wide v8

    .line 1092
    iget-object v5, v0, Lׅ/oc1;->X:Lׅ/a4;

    .line 1093
    .line 1094
    iget v13, v10, Lׅ/sc1;->х:I

    .line 1095
    .line 1096
    sub-long/2addr v8, v11

    .line 1097
    invoke-virtual {v5, v13}, Lׅ/a4;->B(I)Lׅ/nc1;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v5

    .line 1101
    iget-wide v11, v5, Lׅ/nc1;->A:J

    .line 1102
    .line 1103
    cmp-long v13, v11, v17

    .line 1104
    .line 1105
    if-nez v13, :cond_3b

    .line 1106
    .line 1107
    goto :goto_21

    .line 1108
    :cond_3b
    div-long v11, v11, v23

    .line 1109
    .line 1110
    mul-long v11, v11, v21

    .line 1111
    .line 1112
    div-long v8, v8, v23

    .line 1113
    .line 1114
    add-long/2addr v8, v11

    .line 1115
    :goto_21
    iput-wide v8, v5, Lׅ/nc1;->A:J

    .line 1116
    .line 1117
    iget-object v5, v2, Landroidx/recyclerview/widget/RecyclerView;->j:Landroid/view/accessibility/AccessibilityManager;

    .line 1118
    .line 1119
    if-eqz v5, :cond_3c

    .line 1120
    .line 1121
    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 1122
    .line 1123
    .line 1124
    move-result v5

    .line 1125
    if-eqz v5, :cond_3c

    .line 1126
    .line 1127
    const/4 v5, 0x1

    .line 1128
    goto :goto_22

    .line 1129
    :cond_3c
    const/4 v5, 0x0

    .line 1130
    :goto_22
    if-eqz v5, :cond_43

    .line 1131
    .line 1132
    iget-object v5, v10, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 1133
    .line 1134
    sget-object v8, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 1135
    .line 1136
    invoke-virtual {v5}, Landroid/view/View;->getImportantForAccessibility()I

    .line 1137
    .line 1138
    .line 1139
    move-result v8

    .line 1140
    if-nez v8, :cond_3d

    .line 1141
    .line 1142
    const/4 v8, 0x1

    .line 1143
    invoke-virtual {v5, v8}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 1144
    .line 1145
    .line 1146
    goto :goto_23

    .line 1147
    :cond_3d
    const/4 v8, 0x1

    .line 1148
    :goto_23
    iget-object v9, v2, Landroidx/recyclerview/widget/RecyclerView;->e0:Lׅ/tc1;

    .line 1149
    .line 1150
    if-nez v9, :cond_3e

    .line 1151
    .line 1152
    goto :goto_26

    .line 1153
    :cond_3e
    iget-object v9, v9, Lׅ/tc1;->Х:Ljava/lang/Object;

    .line 1154
    .line 1155
    check-cast v9, Lׅ/tc1;

    .line 1156
    .line 1157
    if-eqz v9, :cond_3f

    .line 1158
    .line 1159
    const/4 v11, 0x1

    .line 1160
    goto :goto_24

    .line 1161
    :cond_3f
    const/4 v11, 0x0

    .line 1162
    :goto_24
    if-eqz v11, :cond_42

    .line 1163
    .line 1164
    invoke-static {v5}, Lׅ/t72;->X(Landroid/view/View;)Landroid/view/View$AccessibilityDelegate;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v11

    .line 1168
    if-nez v11, :cond_40

    .line 1169
    .line 1170
    goto :goto_25

    .line 1171
    :cond_40
    instance-of v6, v11, Lׅ/h1;

    .line 1172
    .line 1173
    if-eqz v6, :cond_41

    .line 1174
    .line 1175
    check-cast v11, Lׅ/h1;

    .line 1176
    .line 1177
    iget-object v6, v11, Lׅ/h1;->В:Lׅ/i1;

    .line 1178
    .line 1179
    goto :goto_25

    .line 1180
    :cond_41
    new-instance v6, Lׅ/i1;

    .line 1181
    .line 1182
    invoke-direct {v6, v11}, Lׅ/i1;-><init>(Landroid/view/View$AccessibilityDelegate;)V

    .line 1183
    .line 1184
    .line 1185
    :goto_25
    if-eqz v6, :cond_42

    .line 1186
    .line 1187
    if-eq v6, v9, :cond_42

    .line 1188
    .line 1189
    iget-object v11, v9, Lׅ/tc1;->Х:Ljava/lang/Object;

    .line 1190
    .line 1191
    check-cast v11, Ljava/util/WeakHashMap;

    .line 1192
    .line 1193
    invoke-virtual {v11, v5, v6}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1194
    .line 1195
    .line 1196
    :cond_42
    invoke-static {v5, v9}, Lׅ/t72;->О(Landroid/view/View;Lׅ/i1;)V

    .line 1197
    .line 1198
    .line 1199
    goto :goto_26

    .line 1200
    :cond_43
    const/4 v8, 0x1

    .line 1201
    :goto_26
    iget-boolean v3, v3, Lׅ/qc1;->X:Z

    .line 1202
    .line 1203
    if-eqz v3, :cond_44

    .line 1204
    .line 1205
    iput v1, v10, Lׅ/sc1;->Х:I

    .line 1206
    .line 1207
    :cond_44
    const/4 v5, 0x1

    .line 1208
    :goto_27
    iget-object v1, v10, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 1209
    .line 1210
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v1

    .line 1214
    if-nez v1, :cond_45

    .line 1215
    .line 1216
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v1

    .line 1220
    check-cast v1, Lׅ/lc1;

    .line 1221
    .line 1222
    iget-object v2, v10, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 1223
    .line 1224
    invoke-virtual {v2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1225
    .line 1226
    .line 1227
    goto :goto_28

    .line 1228
    :cond_45
    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z

    .line 1229
    .line 1230
    .line 1231
    move-result v3

    .line 1232
    if-nez v3, :cond_46

    .line 1233
    .line 1234
    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v1

    .line 1238
    check-cast v1, Lׅ/lc1;

    .line 1239
    .line 1240
    iget-object v2, v10, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 1241
    .line 1242
    invoke-virtual {v2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1243
    .line 1244
    .line 1245
    goto :goto_28

    .line 1246
    :cond_46
    check-cast v1, Lׅ/lc1;

    .line 1247
    .line 1248
    :goto_28
    iput-object v10, v1, Lׅ/lc1;->В:Lׅ/sc1;

    .line 1249
    .line 1250
    if-eqz v4, :cond_47

    .line 1251
    .line 1252
    if-eqz v5, :cond_47

    .line 1253
    .line 1254
    const/4 v7, 0x1

    .line 1255
    :cond_47
    iput-boolean v7, v1, Lׅ/lc1;->A:Z

    .line 1256
    .line 1257
    return-object v10

    .line 1258
    :cond_48
    new-instance v4, Ljava/lang/IndexOutOfBoundsException;

    .line 1259
    .line 1260
    const-string v5, "("

    .line 1261
    .line 1262
    const-string v6, "). Item count:"

    .line 1263
    .line 1264
    const-string v7, "Invalid item position "

    .line 1265
    .line 1266
    invoke-static {v7, v1, v5, v1, v6}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v1

    .line 1270
    invoke-virtual {v3}, Lׅ/qc1;->B()I

    .line 1271
    .line 1272
    .line 1273
    move-result v3

    .line 1274
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1275
    .line 1276
    .line 1277
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v2

    .line 1281
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1282
    .line 1283
    .line 1284
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v1

    .line 1288
    invoke-direct {v4, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 1289
    .line 1290
    .line 1291
    throw v4
.end method

.method public final А()Lׅ/a4;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/oc1;->X:Lׅ/a4;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/a4;

    .line 6
    .line 7
    const/4 v1, 0x6

    .line 8
    invoke-direct {v0, v1}, Lׅ/a4;-><init>(I)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Landroid/util/SparseArray;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, v0, Lׅ/a4;->X:Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput v1, v0, Lׅ/a4;->A:I

    .line 20
    .line 21
    iput-object v0, p0, Lׅ/oc1;->X:Lׅ/a4;

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lׅ/oc1;->X:Lׅ/a4;

    .line 24
    .line 25
    return-object v0
.end method

.method public final В(Lׅ/sc1;Z)V
    .locals 4

    .line 1
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->у(Lׅ/sc1;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/oc1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView;->e0:Lׅ/tc1;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    iget-object v2, v2, Lׅ/tc1;->Х:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Lׅ/tc1;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    iget-object v2, v2, Lׅ/tc1;->Х:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Ljava/util/WeakHashMap;

    .line 22
    .line 23
    invoke-virtual {v2, v0}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lׅ/i1;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object v2, v3

    .line 31
    :goto_0
    invoke-static {v0, v2}, Lׅ/t72;->О(Landroid/view/View;Lׅ/i1;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    if-eqz p2, :cond_3

    .line 35
    .line 36
    iget-object p2, v1, Landroidx/recyclerview/widget/RecyclerView;->o:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-gtz v0, :cond_2

    .line 43
    .line 44
    iget-object p2, v1, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 45
    .line 46
    if-eqz p2, :cond_3

    .line 47
    .line 48
    iget-object p2, v1, Landroidx/recyclerview/widget/RecyclerView;->H:Lׅ/vb1;

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Lׅ/vb1;->р(Lׅ/sc1;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const/4 p1, 0x0

    .line 55
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    new-instance p1, Ljava/lang/ClassCastException;

    .line 63
    .line 64
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 65
    .line 66
    .line 67
    throw p1

    .line 68
    :cond_3
    :goto_1
    iput-object v3, p1, Lׅ/sc1;->p:Lׅ/ec1;

    .line 69
    .line 70
    iput-object v3, p1, Lׅ/sc1;->р:Landroidx/recyclerview/widget/RecyclerView;

    .line 71
    .line 72
    invoke-virtual {p0}, Lׅ/oc1;->А()Lׅ/a4;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    iget v0, p1, Lׅ/sc1;->х:I

    .line 80
    .line 81
    invoke-virtual {p2, v0}, Lׅ/a4;->B(I)Lׅ/nc1;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    iget-object v1, v1, Lׅ/nc1;->В:Ljava/util/ArrayList;

    .line 86
    .line 87
    iget-object p2, p2, Lׅ/a4;->X:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast p2, Landroid/util/SparseArray;

    .line 90
    .line 91
    invoke-virtual {p2, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    check-cast p2, Lׅ/nc1;

    .line 96
    .line 97
    iget p2, p2, Lׅ/nc1;->B:I

    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-gt p2, v0, :cond_4

    .line 104
    .line 105
    return-void

    .line 106
    :cond_4
    invoke-virtual {p1}, Lׅ/sc1;->К()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public final К()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/oc1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, v0, Lׅ/kc1;->у:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget v1, p0, Lׅ/oc1;->х:I

    .line 12
    .line 13
    add-int/2addr v1, v0

    .line 14
    iput v1, p0, Lׅ/oc1;->Х:I

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/oc1;->А:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-int/lit8 v1, v1, -0x1

    .line 23
    .line 24
    :goto_1
    if-ltz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    iget v3, p0, Lׅ/oc1;->Х:I

    .line 31
    .line 32
    if-le v2, v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lׅ/oc1;->х(I)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v1, v1, -0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    return-void
.end method

.method public final Х(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lׅ/sc1;->x()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lׅ/oc1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v2, p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->removeDetachedView(Landroid/view/View;Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0}, Lׅ/sc1;->X()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget-object p1, v0, Lׅ/sc1;->Н:Lׅ/oc1;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lׅ/oc1;->у(Lׅ/sc1;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v0}, Lׅ/sc1;->Н()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    iget p1, v0, Lׅ/sc1;->y:I

    .line 36
    .line 37
    and-int/lit8 p1, p1, -0x21

    .line 38
    .line 39
    iput p1, v0, Lׅ/sc1;->y:I

    .line 40
    .line 41
    :cond_2
    :goto_0
    invoke-virtual {p0, v0}, Lׅ/oc1;->X(Lׅ/sc1;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, v2, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 45
    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    invoke-virtual {v0}, Lׅ/sc1;->isRecyclable()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_3

    .line 53
    .line 54
    iget-object p1, v2, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Lׅ/jt;->X(Lׅ/sc1;)V

    .line 57
    .line 58
    .line 59
    :cond_3
    return-void
.end method

.method public final у(Lׅ/sc1;)V
    .locals 1

    .line 1
    iget-boolean v0, p1, Lׅ/sc1;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/oc1;->B:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/oc1;->В:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :goto_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p1, Lׅ/sc1;->Н:Lׅ/oc1;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p1, Lׅ/sc1;->H:Z

    .line 21
    .line 22
    iget v0, p1, Lׅ/sc1;->y:I

    .line 23
    .line 24
    and-int/lit8 v0, v0, -0x21

    .line 25
    .line 26
    iput v0, p1, Lׅ/sc1;->y:I

    .line 27
    .line 28
    return-void
.end method

.method public final х(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oc1;->А:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lׅ/sc1;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {p0, v1, v2}, Lׅ/oc1;->В(Lׅ/sc1;Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method
