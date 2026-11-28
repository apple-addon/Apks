.class public final Lׅ/cb1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/util/List;

.field public B:Ljava/util/ArrayList;

.field public X:Lׅ/y3;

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
    iput-object p1, p0, Lׅ/cb1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/cb1;->В:Ljava/util/ArrayList;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lׅ/cb1;->B:Ljava/util/ArrayList;

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lׅ/cb1;->А:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-static {p1}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lׅ/cb1;->A:Ljava/util/List;

    .line 28
    .line 29
    const/4 p1, 0x2

    .line 30
    iput p1, p0, Lׅ/cb1;->х:I

    .line 31
    .line 32
    iput p1, p0, Lׅ/cb1;->Х:I

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/cb1;->А:Ljava/util/ArrayList;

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
    invoke-virtual {p0, v1}, Lׅ/cb1;->х(I)V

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
    sget-boolean v0, Landroidx/recyclerview/widget/RecyclerView;->q0:Z

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lׅ/cb1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 25
    .line 26
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->S:Lׅ/a80;

    .line 27
    .line 28
    iget-object v1, v0, Lׅ/a80;->А:[I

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
    iput v1, v0, Lׅ/a80;->A:I

    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public final B(I)I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/cb1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-ltz p1, :cond_1

    .line 4
    .line 5
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/eb1;

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/eb1;->B()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ge p1, v1, :cond_1

    .line 12
    .line 13
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/eb1;

    .line 14
    .line 15
    iget-boolean v1, v1, Lׅ/eb1;->X:Z

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    return p1

    .line 20
    :cond_0
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/b3;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, p1, v1}, Lׅ/b3;->X(II)I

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
    invoke-static {p1, v2, v3}, Lׅ/hw1;->C(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/eb1;

    .line 39
    .line 40
    invoke-virtual {v2}, Lׅ/eb1;->B()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->о()Ljava/lang/String;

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

.method public final X(Lׅ/gb1;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/cb1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->S:Lׅ/a80;

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/gb1;->X()Z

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
    iget-object v2, p1, Lׅ/gb1;->itemView:Landroid/view/View;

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
    invoke-virtual {p1}, Lׅ/gb1;->x()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_e

    .line 28
    .line 29
    invoke-virtual {p1}, Lׅ/gb1;->K()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_d

    .line 34
    .line 35
    iget v2, p1, Lׅ/gb1;->x:I

    .line 36
    .line 37
    and-int/lit8 v2, v2, 0x10

    .line 38
    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    iget-object v2, p1, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 42
    .line 43
    sget-object v5, Lׅ/j72;->В:Ljava/lang/reflect/Method;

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
    invoke-virtual {p1}, Lׅ/gb1;->isRecyclable()Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_b

    .line 59
    .line 60
    iget v5, p0, Lׅ/cb1;->Х:I

    .line 61
    .line 62
    if-lez v5, :cond_9

    .line 63
    .line 64
    iget v5, p1, Lׅ/gb1;->x:I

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
    iget-object v5, p0, Lׅ/cb1;->А:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    iget v7, p0, Lׅ/cb1;->Х:I

    .line 78
    .line 79
    if-lt v6, v7, :cond_3

    .line 80
    .line 81
    if-lez v6, :cond_3

    .line 82
    .line 83
    invoke-virtual {p0, v3}, Lׅ/cb1;->х(I)V

    .line 84
    .line 85
    .line 86
    add-int/lit8 v6, v6, -0x1

    .line 87
    .line 88
    :cond_3
    sget-boolean v7, Landroidx/recyclerview/widget/RecyclerView;->q0:Z

    .line 89
    .line 90
    if-eqz v7, :cond_8

    .line 91
    .line 92
    if-lez v6, :cond_8

    .line 93
    .line 94
    iget v7, p1, Lׅ/gb1;->B:I

    .line 95
    .line 96
    iget-object v8, v1, Lׅ/a80;->А:[I

    .line 97
    .line 98
    if-eqz v8, :cond_5

    .line 99
    .line 100
    iget v8, v1, Lׅ/a80;->A:I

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
    iget-object v10, v1, Lׅ/a80;->А:[I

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
    check-cast v7, Lׅ/gb1;

    .line 126
    .line 127
    iget v7, v7, Lׅ/gb1;->B:I

    .line 128
    .line 129
    iget-object v8, v1, Lׅ/a80;->А:[I

    .line 130
    .line 131
    if-eqz v8, :cond_7

    .line 132
    .line 133
    iget v8, v1, Lׅ/a80;->A:I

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
    iget-object v10, v1, Lׅ/a80;->А:[I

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
    invoke-virtual {p0, p1, v4}, Lׅ/cb1;->В(Lׅ/gb1;Z)V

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
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->H:Lׅ/ka1;

    .line 169
    .line 170
    invoke-virtual {v0, p1}, Lׅ/ka1;->р(Lׅ/gb1;)V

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
    iput-object v0, p1, Lׅ/gb1;->р:Lׅ/ta1;

    .line 181
    .line 182
    iput-object v0, p1, Lׅ/gb1;->P:Landroidx/recyclerview/widget/RecyclerView;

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
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->о()Ljava/lang/String;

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
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->о()Ljava/lang/String;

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
    invoke-virtual {p1}, Lׅ/gb1;->X()Z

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
    iget-object p1, p1, Lׅ/gb1;->itemView:Landroid/view/View;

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
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->о()Ljava/lang/String;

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
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget v0, p1, Lׅ/gb1;->x:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0xc

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/cb1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p1}, Lׅ/gb1;->y()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    iget-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->t:Lׅ/zr;

    .line 21
    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    invoke-virtual {p1}, Lׅ/gb1;->B()Ljava/util/List;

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
    iget-boolean v0, v0, Lׅ/zr;->X:Z

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {p1}, Lׅ/gb1;->х()Z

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
    iget-object v0, p0, Lׅ/cb1;->B:Ljava/util/ArrayList;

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
    iput-object v0, p0, Lׅ/cb1;->B:Ljava/util/ArrayList;

    .line 55
    .line 56
    :cond_2
    iput-object p0, p1, Lׅ/gb1;->K:Lׅ/cb1;

    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    iput-boolean v0, p1, Lׅ/gb1;->Н:Z

    .line 60
    .line 61
    iget-object v0, p0, Lׅ/cb1;->B:Ljava/util/ArrayList;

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
    invoke-virtual {p1}, Lׅ/gb1;->х()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_5

    .line 72
    .line 73
    invoke-virtual {p1}, Lׅ/gb1;->Х()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_5

    .line 78
    .line 79
    iget-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 80
    .line 81
    iget-boolean v0, v0, Lׅ/ta1;->B:Z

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
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->о()Ljava/lang/String;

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
    iput-object p0, p1, Lׅ/gb1;->K:Lׅ/cb1;

    .line 111
    .line 112
    const/4 v0, 0x0

    .line 113
    iput-boolean v0, p1, Lׅ/gb1;->Н:Z

    .line 114
    .line 115
    iget-object v0, p0, Lׅ/cb1;->В:Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public final y(IJ)Lׅ/gb1;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/cb1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iget-object v3, v2, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/eb1;

    .line 8
    .line 9
    if-ltz v1, :cond_44

    .line 10
    .line 11
    invoke-virtual {v3}, Lׅ/eb1;->B()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    if-ge v1, v4, :cond_44

    .line 16
    .line 17
    iget-boolean v4, v3, Lׅ/eb1;->X:Z

    .line 18
    .line 19
    const/16 v5, 0x20

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v8, 0x0

    .line 23
    if-eqz v4, :cond_6

    .line 24
    .line 25
    iget-object v4, v0, Lׅ/cb1;->B:Ljava/util/ArrayList;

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
    iget-object v10, v0, Lׅ/cb1;->B:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v10

    .line 45
    check-cast v10, Lׅ/gb1;

    .line 46
    .line 47
    invoke-virtual {v10}, Lׅ/gb1;->Н()Z

    .line 48
    .line 49
    .line 50
    move-result v11

    .line 51
    if-nez v11, :cond_1

    .line 52
    .line 53
    invoke-virtual {v10}, Lׅ/gb1;->getLayoutPosition()I

    .line 54
    .line 55
    .line 56
    move-result v11

    .line 57
    if-ne v11, v1, :cond_1

    .line 58
    .line 59
    invoke-virtual {v10, v5}, Lׅ/gb1;->В(I)V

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
    iget-object v9, v2, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 67
    .line 68
    iget-boolean v9, v9, Lׅ/ta1;->B:Z

    .line 69
    .line 70
    if-eqz v9, :cond_4

    .line 71
    .line 72
    iget-object v9, v2, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/b3;

    .line 73
    .line 74
    invoke-virtual {v9, v1, v8}, Lׅ/b3;->X(II)I

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    if-lez v9, :cond_4

    .line 79
    .line 80
    iget-object v10, v2, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 81
    .line 82
    invoke-virtual {v10}, Lׅ/ta1;->getItemCount()I

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    if-ge v9, v10, :cond_4

    .line 87
    .line 88
    iget-object v9, v2, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 89
    .line 90
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    const/4 v9, 0x0

    .line 94
    :goto_1
    if-ge v9, v4, :cond_4

    .line 95
    .line 96
    iget-object v10, v0, Lׅ/cb1;->B:Ljava/util/ArrayList;

    .line 97
    .line 98
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v10

    .line 102
    check-cast v10, Lׅ/gb1;

    .line 103
    .line 104
    invoke-virtual {v10}, Lׅ/gb1;->Н()Z

    .line 105
    .line 106
    .line 107
    move-result v11

    .line 108
    if-nez v11, :cond_3

    .line 109
    .line 110
    invoke-virtual {v10, v5}, Lׅ/gb1;->В(I)V

    .line 111
    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_3
    add-int/lit8 v9, v9, 0x1

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_4
    :goto_2
    move-object v10, v6

    .line 118
    :goto_3
    if-eqz v10, :cond_5

    .line 119
    .line 120
    const/4 v4, 0x1

    .line 121
    goto :goto_5

    .line 122
    :cond_5
    :goto_4
    const/4 v4, 0x0

    .line 123
    goto :goto_5

    .line 124
    :cond_6
    move-object v10, v6

    .line 125
    goto :goto_4

    .line 126
    :goto_5
    iget-object v9, v0, Lׅ/cb1;->В:Ljava/util/ArrayList;

    .line 127
    .line 128
    iget-object v11, v0, Lׅ/cb1;->А:Ljava/util/ArrayList;

    .line 129
    .line 130
    if-nez v10, :cond_1a

    .line 131
    .line 132
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 133
    .line 134
    .line 135
    move-result v10

    .line 136
    const/4 v12, 0x0

    .line 137
    :goto_6
    if-ge v12, v10, :cond_9

    .line 138
    .line 139
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v13

    .line 143
    check-cast v13, Lׅ/gb1;

    .line 144
    .line 145
    invoke-virtual {v13}, Lׅ/gb1;->Н()Z

    .line 146
    .line 147
    .line 148
    move-result v14

    .line 149
    if-nez v14, :cond_8

    .line 150
    .line 151
    invoke-virtual {v13}, Lׅ/gb1;->getLayoutPosition()I

    .line 152
    .line 153
    .line 154
    move-result v14

    .line 155
    if-ne v14, v1, :cond_8

    .line 156
    .line 157
    invoke-virtual {v13}, Lׅ/gb1;->х()Z

    .line 158
    .line 159
    .line 160
    move-result v14

    .line 161
    if-nez v14, :cond_8

    .line 162
    .line 163
    iget-boolean v14, v3, Lׅ/eb1;->X:Z

    .line 164
    .line 165
    if-nez v14, :cond_7

    .line 166
    .line 167
    invoke-virtual {v13}, Lׅ/gb1;->Х()Z

    .line 168
    .line 169
    .line 170
    move-result v14

    .line 171
    if-nez v14, :cond_8

    .line 172
    .line 173
    :cond_7
    invoke-virtual {v13, v5}, Lׅ/gb1;->В(I)V

    .line 174
    .line 175
    .line 176
    move-object v10, v13

    .line 177
    const/16 v16, 0x1

    .line 178
    .line 179
    goto/16 :goto_c

    .line 180
    .line 181
    :cond_8
    add-int/lit8 v12, v12, 0x1

    .line 182
    .line 183
    goto :goto_6

    .line 184
    :cond_9
    iget-object v10, v2, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 185
    .line 186
    iget-object v10, v10, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast v10, Ljava/util/ArrayList;

    .line 189
    .line 190
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 191
    .line 192
    .line 193
    move-result v12

    .line 194
    const/4 v13, 0x0

    .line 195
    :goto_7
    if-ge v13, v12, :cond_b

    .line 196
    .line 197
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v14

    .line 201
    check-cast v14, Landroid/view/View;

    .line 202
    .line 203
    invoke-static {v14}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 204
    .line 205
    .line 206
    move-result-object v15

    .line 207
    const/16 v16, 0x1

    .line 208
    .line 209
    invoke-virtual {v15}, Lׅ/gb1;->getLayoutPosition()I

    .line 210
    .line 211
    .line 212
    move-result v7

    .line 213
    if-ne v7, v1, :cond_a

    .line 214
    .line 215
    invoke-virtual {v15}, Lׅ/gb1;->х()Z

    .line 216
    .line 217
    .line 218
    move-result v7

    .line 219
    if-nez v7, :cond_a

    .line 220
    .line 221
    invoke-virtual {v15}, Lׅ/gb1;->Х()Z

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    if-nez v7, :cond_a

    .line 226
    .line 227
    goto :goto_8

    .line 228
    :cond_a
    add-int/lit8 v13, v13, 0x1

    .line 229
    .line 230
    goto :goto_7

    .line 231
    :cond_b
    const/16 v16, 0x1

    .line 232
    .line 233
    move-object v14, v6

    .line 234
    :goto_8
    if-eqz v14, :cond_11

    .line 235
    .line 236
    invoke-static {v14}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    iget-object v10, v2, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 241
    .line 242
    iget-object v12, v10, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast v12, Lׅ/j41;

    .line 245
    .line 246
    iget-object v13, v10, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast v13, Lׅ/ra1;

    .line 249
    .line 250
    iget-object v13, v13, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 251
    .line 252
    invoke-virtual {v13, v14}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 253
    .line 254
    .line 255
    move-result v13

    .line 256
    if-ltz v13, :cond_10

    .line 257
    .line 258
    invoke-virtual {v12, v13}, Lׅ/j41;->Х(I)Z

    .line 259
    .line 260
    .line 261
    move-result v15

    .line 262
    if-eqz v15, :cond_f

    .line 263
    .line 264
    invoke-virtual {v12, v13}, Lׅ/j41;->B(I)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v10, v14}, Lׅ/ls0;->Y(Landroid/view/View;)V

    .line 268
    .line 269
    .line 270
    iget-object v10, v2, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 271
    .line 272
    iget-object v12, v10, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v12, Lׅ/j41;

    .line 275
    .line 276
    iget-object v10, v10, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast v10, Lׅ/ra1;

    .line 279
    .line 280
    iget-object v10, v10, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 281
    .line 282
    invoke-virtual {v10, v14}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 283
    .line 284
    .line 285
    move-result v10

    .line 286
    const/4 v13, -0x1

    .line 287
    if-ne v10, v13, :cond_c

    .line 288
    .line 289
    :goto_9
    const/4 v10, -0x1

    .line 290
    goto :goto_a

    .line 291
    :cond_c
    invoke-virtual {v12, v10}, Lׅ/j41;->Х(I)Z

    .line 292
    .line 293
    .line 294
    move-result v15

    .line 295
    if-eqz v15, :cond_d

    .line 296
    .line 297
    goto :goto_9

    .line 298
    :cond_d
    invoke-virtual {v12, v10}, Lׅ/j41;->А(I)I

    .line 299
    .line 300
    .line 301
    move-result v12

    .line 302
    sub-int/2addr v10, v12

    .line 303
    :goto_a
    if-eq v10, v13, :cond_e

    .line 304
    .line 305
    iget-object v12, v2, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 306
    .line 307
    invoke-virtual {v12, v10}, Lׅ/ls0;->b(I)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v0, v14}, Lׅ/cb1;->x(Landroid/view/View;)V

    .line 311
    .line 312
    .line 313
    const/16 v10, 0x2020

    .line 314
    .line 315
    invoke-virtual {v7, v10}, Lׅ/gb1;->В(I)V

    .line 316
    .line 317
    .line 318
    move-object v10, v7

    .line 319
    goto :goto_c

    .line 320
    :cond_e
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 321
    .line 322
    new-instance v3, Ljava/lang/StringBuilder;

    .line 323
    .line 324
    const-string v4, "layout index should not be -1 after unhiding a view:"

    .line 325
    .line 326
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->о()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    throw v1

    .line 347
    :cond_f
    new-instance v1, Ljava/lang/RuntimeException;

    .line 348
    .line 349
    new-instance v2, Ljava/lang/StringBuilder;

    .line 350
    .line 351
    const-string v3, "trying to unhide a view that was not hidden"

    .line 352
    .line 353
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v2

    .line 363
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    throw v1

    .line 367
    :cond_10
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 368
    .line 369
    new-instance v2, Ljava/lang/StringBuilder;

    .line 370
    .line 371
    const-string v3, "view is not a child, cannot hide "

    .line 372
    .line 373
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 377
    .line 378
    .line 379
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    throw v1

    .line 387
    :cond_11
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 388
    .line 389
    .line 390
    move-result v7

    .line 391
    const/4 v10, 0x0

    .line 392
    :goto_b
    if-ge v10, v7, :cond_13

    .line 393
    .line 394
    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v12

    .line 398
    check-cast v12, Lׅ/gb1;

    .line 399
    .line 400
    invoke-virtual {v12}, Lׅ/gb1;->х()Z

    .line 401
    .line 402
    .line 403
    move-result v13

    .line 404
    if-nez v13, :cond_12

    .line 405
    .line 406
    invoke-virtual {v12}, Lׅ/gb1;->getLayoutPosition()I

    .line 407
    .line 408
    .line 409
    move-result v13

    .line 410
    if-ne v13, v1, :cond_12

    .line 411
    .line 412
    invoke-virtual {v12}, Lׅ/gb1;->А()Z

    .line 413
    .line 414
    .line 415
    move-result v13

    .line 416
    if-nez v13, :cond_12

    .line 417
    .line 418
    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-object v10, v12

    .line 422
    goto :goto_c

    .line 423
    :cond_12
    add-int/lit8 v10, v10, 0x1

    .line 424
    .line 425
    goto :goto_b

    .line 426
    :cond_13
    move-object v10, v6

    .line 427
    :goto_c
    if-eqz v10, :cond_1b

    .line 428
    .line 429
    invoke-virtual {v10}, Lׅ/gb1;->Х()Z

    .line 430
    .line 431
    .line 432
    move-result v7

    .line 433
    if-eqz v7, :cond_14

    .line 434
    .line 435
    iget-boolean v7, v3, Lׅ/eb1;->X:Z

    .line 436
    .line 437
    goto :goto_d

    .line 438
    :cond_14
    iget v7, v10, Lׅ/gb1;->B:I

    .line 439
    .line 440
    if-ltz v7, :cond_19

    .line 441
    .line 442
    iget-object v12, v2, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 443
    .line 444
    invoke-virtual {v12}, Lׅ/ta1;->getItemCount()I

    .line 445
    .line 446
    .line 447
    move-result v12

    .line 448
    if-ge v7, v12, :cond_19

    .line 449
    .line 450
    iget-boolean v7, v3, Lׅ/eb1;->X:Z

    .line 451
    .line 452
    if-nez v7, :cond_15

    .line 453
    .line 454
    iget-object v7, v2, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 455
    .line 456
    iget v12, v10, Lׅ/gb1;->B:I

    .line 457
    .line 458
    invoke-virtual {v7, v12}, Lׅ/ta1;->getItemViewType(I)I

    .line 459
    .line 460
    .line 461
    move-result v7

    .line 462
    iget v12, v10, Lׅ/gb1;->A:I

    .line 463
    .line 464
    if-eq v7, v12, :cond_15

    .line 465
    .line 466
    const/4 v7, 0x0

    .line 467
    goto :goto_d

    .line 468
    :cond_15
    iget-object v7, v2, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 469
    .line 470
    iget-boolean v7, v7, Lׅ/ta1;->B:Z

    .line 471
    .line 472
    const/4 v7, 0x1

    .line 473
    :goto_d
    if-nez v7, :cond_18

    .line 474
    .line 475
    const/4 v7, 0x4

    .line 476
    invoke-virtual {v10, v7}, Lׅ/gb1;->В(I)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v10}, Lׅ/gb1;->X()Z

    .line 480
    .line 481
    .line 482
    move-result v7

    .line 483
    if-eqz v7, :cond_16

    .line 484
    .line 485
    iget-object v7, v10, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 486
    .line 487
    invoke-virtual {v2, v7, v8}, Landroidx/recyclerview/widget/RecyclerView;->removeDetachedView(Landroid/view/View;Z)V

    .line 488
    .line 489
    .line 490
    iget-object v7, v10, Lׅ/gb1;->K:Lׅ/cb1;

    .line 491
    .line 492
    invoke-virtual {v7, v10}, Lׅ/cb1;->у(Lׅ/gb1;)V

    .line 493
    .line 494
    .line 495
    goto :goto_e

    .line 496
    :cond_16
    invoke-virtual {v10}, Lׅ/gb1;->Н()Z

    .line 497
    .line 498
    .line 499
    move-result v7

    .line 500
    if-eqz v7, :cond_17

    .line 501
    .line 502
    iget v7, v10, Lׅ/gb1;->x:I

    .line 503
    .line 504
    and-int/lit8 v7, v7, -0x21

    .line 505
    .line 506
    iput v7, v10, Lׅ/gb1;->x:I

    .line 507
    .line 508
    :cond_17
    :goto_e
    invoke-virtual {v0, v10}, Lׅ/cb1;->X(Lׅ/gb1;)V

    .line 509
    .line 510
    .line 511
    move-object v10, v6

    .line 512
    goto :goto_f

    .line 513
    :cond_18
    const/4 v4, 0x1

    .line 514
    goto :goto_f

    .line 515
    :cond_19
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    .line 516
    .line 517
    new-instance v3, Ljava/lang/StringBuilder;

    .line 518
    .line 519
    const-string v4, "Inconsistency detected. Invalid view holder adapter position"

    .line 520
    .line 521
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 525
    .line 526
    .line 527
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->о()Ljava/lang/String;

    .line 528
    .line 529
    .line 530
    move-result-object v2

    .line 531
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v2

    .line 538
    invoke-direct {v1, v2}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    throw v1

    .line 542
    :cond_1a
    const/16 v16, 0x1

    .line 543
    .line 544
    :cond_1b
    :goto_f
    const/4 v7, 0x2

    .line 545
    const-wide/16 v17, 0x0

    .line 546
    .line 547
    const-wide v19, 0x7fffffffffffffffL

    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    const-wide/16 v21, 0x3

    .line 553
    .line 554
    if-nez v10, :cond_2e

    .line 555
    .line 556
    iget-object v12, v2, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/b3;

    .line 557
    .line 558
    invoke-virtual {v12, v1, v8}, Lׅ/b3;->X(II)I

    .line 559
    .line 560
    .line 561
    move-result v12

    .line 562
    if-ltz v12, :cond_2d

    .line 563
    .line 564
    iget-object v13, v2, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 565
    .line 566
    invoke-virtual {v13}, Lׅ/ta1;->getItemCount()I

    .line 567
    .line 568
    .line 569
    move-result v13

    .line 570
    if-ge v12, v13, :cond_2d

    .line 571
    .line 572
    iget-object v13, v2, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 573
    .line 574
    invoke-virtual {v13, v12}, Lׅ/ta1;->getItemViewType(I)I

    .line 575
    .line 576
    .line 577
    move-result v13

    .line 578
    const-wide/16 v23, 0x4

    .line 579
    .line 580
    iget-object v14, v2, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 581
    .line 582
    iget-boolean v14, v14, Lׅ/ta1;->B:Z

    .line 583
    .line 584
    if-eqz v14, :cond_23

    .line 585
    .line 586
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 587
    .line 588
    .line 589
    move-result v10

    .line 590
    add-int/lit8 v10, v10, -0x1

    .line 591
    .line 592
    :goto_10
    if-ltz v10, :cond_1f

    .line 593
    .line 594
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    move-result-object v14

    .line 598
    check-cast v14, Lׅ/gb1;

    .line 599
    .line 600
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 601
    .line 602
    .line 603
    invoke-virtual {v14}, Lׅ/gb1;->Н()Z

    .line 604
    .line 605
    .line 606
    move-result v15

    .line 607
    if-nez v15, :cond_1e

    .line 608
    .line 609
    iget v15, v14, Lׅ/gb1;->A:I

    .line 610
    .line 611
    if-ne v13, v15, :cond_1d

    .line 612
    .line 613
    invoke-virtual {v14, v5}, Lׅ/gb1;->В(I)V

    .line 614
    .line 615
    .line 616
    invoke-virtual {v14}, Lׅ/gb1;->Х()Z

    .line 617
    .line 618
    .line 619
    move-result v5

    .line 620
    if-eqz v5, :cond_1c

    .line 621
    .line 622
    iget-boolean v5, v3, Lׅ/eb1;->X:Z

    .line 623
    .line 624
    if-nez v5, :cond_1c

    .line 625
    .line 626
    iget v5, v14, Lׅ/gb1;->x:I

    .line 627
    .line 628
    and-int/lit8 v5, v5, -0xf

    .line 629
    .line 630
    or-int/2addr v5, v7

    .line 631
    iput v5, v14, Lׅ/gb1;->x:I

    .line 632
    .line 633
    :cond_1c
    move-object v10, v14

    .line 634
    goto :goto_12

    .line 635
    :cond_1d
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    iget-object v15, v14, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 639
    .line 640
    invoke-virtual {v2, v15, v8}, Landroidx/recyclerview/widget/RecyclerView;->removeDetachedView(Landroid/view/View;Z)V

    .line 641
    .line 642
    .line 643
    iget-object v14, v14, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 644
    .line 645
    invoke-static {v14}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 646
    .line 647
    .line 648
    move-result-object v14

    .line 649
    iput-object v6, v14, Lׅ/gb1;->K:Lׅ/cb1;

    .line 650
    .line 651
    iput-boolean v8, v14, Lׅ/gb1;->Н:Z

    .line 652
    .line 653
    iget v15, v14, Lׅ/gb1;->x:I

    .line 654
    .line 655
    and-int/lit8 v15, v15, -0x21

    .line 656
    .line 657
    iput v15, v14, Lׅ/gb1;->x:I

    .line 658
    .line 659
    invoke-virtual {v0, v14}, Lׅ/cb1;->X(Lׅ/gb1;)V

    .line 660
    .line 661
    .line 662
    :cond_1e
    add-int/lit8 v10, v10, -0x1

    .line 663
    .line 664
    goto :goto_10

    .line 665
    :cond_1f
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 666
    .line 667
    .line 668
    move-result v5

    .line 669
    add-int/lit8 v5, v5, -0x1

    .line 670
    .line 671
    :goto_11
    if-ltz v5, :cond_21

    .line 672
    .line 673
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v9

    .line 677
    check-cast v9, Lׅ/gb1;

    .line 678
    .line 679
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 680
    .line 681
    .line 682
    invoke-virtual {v9}, Lׅ/gb1;->А()Z

    .line 683
    .line 684
    .line 685
    move-result v10

    .line 686
    if-nez v10, :cond_22

    .line 687
    .line 688
    iget v10, v9, Lׅ/gb1;->A:I

    .line 689
    .line 690
    if-ne v13, v10, :cond_20

    .line 691
    .line 692
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 693
    .line 694
    .line 695
    move-object v10, v9

    .line 696
    goto :goto_12

    .line 697
    :cond_20
    invoke-virtual {v0, v5}, Lׅ/cb1;->х(I)V

    .line 698
    .line 699
    .line 700
    :cond_21
    move-object v10, v6

    .line 701
    goto :goto_12

    .line 702
    :cond_22
    add-int/lit8 v5, v5, -0x1

    .line 703
    .line 704
    goto :goto_11

    .line 705
    :goto_12
    if-eqz v10, :cond_23

    .line 706
    .line 707
    iput v12, v10, Lׅ/gb1;->B:I

    .line 708
    .line 709
    const/4 v4, 0x1

    .line 710
    :cond_23
    if-nez v10, :cond_27

    .line 711
    .line 712
    invoke-virtual {v0}, Lׅ/cb1;->А()Lׅ/y3;

    .line 713
    .line 714
    .line 715
    move-result-object v5

    .line 716
    iget-object v5, v5, Lׅ/y3;->X:Ljava/lang/Object;

    .line 717
    .line 718
    check-cast v5, Landroid/util/SparseArray;

    .line 719
    .line 720
    invoke-virtual {v5, v13}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    move-result-object v5

    .line 724
    check-cast v5, Lׅ/bb1;

    .line 725
    .line 726
    if-eqz v5, :cond_25

    .line 727
    .line 728
    iget-object v5, v5, Lׅ/bb1;->В:Ljava/util/ArrayList;

    .line 729
    .line 730
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 731
    .line 732
    .line 733
    move-result v9

    .line 734
    if-nez v9, :cond_25

    .line 735
    .line 736
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 737
    .line 738
    .line 739
    move-result v9

    .line 740
    add-int/lit8 v9, v9, -0x1

    .line 741
    .line 742
    :goto_13
    if-ltz v9, :cond_25

    .line 743
    .line 744
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object v10

    .line 748
    check-cast v10, Lׅ/gb1;

    .line 749
    .line 750
    invoke-virtual {v10}, Lׅ/gb1;->А()Z

    .line 751
    .line 752
    .line 753
    move-result v10

    .line 754
    if-nez v10, :cond_24

    .line 755
    .line 756
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 757
    .line 758
    .line 759
    move-result-object v5

    .line 760
    check-cast v5, Lׅ/gb1;

    .line 761
    .line 762
    goto :goto_14

    .line 763
    :cond_24
    add-int/lit8 v9, v9, -0x1

    .line 764
    .line 765
    goto :goto_13

    .line 766
    :cond_25
    move-object v5, v6

    .line 767
    :goto_14
    if-eqz v5, :cond_26

    .line 768
    .line 769
    invoke-virtual {v5}, Lׅ/gb1;->К()V

    .line 770
    .line 771
    .line 772
    sget-object v9, Landroidx/recyclerview/widget/RecyclerView;->n0:[I

    .line 773
    .line 774
    :cond_26
    move-object v10, v5

    .line 775
    :cond_27
    if-nez v10, :cond_2f

    .line 776
    .line 777
    invoke-static {}, Landroidx/recyclerview/widget/RecyclerView;->h()J

    .line 778
    .line 779
    .line 780
    move-result-wide v9

    .line 781
    cmp-long v5, p2, v19

    .line 782
    .line 783
    if-eqz v5, :cond_2a

    .line 784
    .line 785
    iget-object v5, v0, Lׅ/cb1;->X:Lׅ/y3;

    .line 786
    .line 787
    invoke-virtual {v5, v13}, Lׅ/y3;->х(I)Lׅ/bb1;

    .line 788
    .line 789
    .line 790
    move-result-object v5

    .line 791
    iget-wide v11, v5, Lׅ/bb1;->А:J

    .line 792
    .line 793
    cmp-long v5, v11, v17

    .line 794
    .line 795
    if-eqz v5, :cond_29

    .line 796
    .line 797
    add-long/2addr v11, v9

    .line 798
    cmp-long v5, v11, p2

    .line 799
    .line 800
    if-gez v5, :cond_28

    .line 801
    .line 802
    goto :goto_15

    .line 803
    :cond_28
    const/4 v5, 0x0

    .line 804
    goto :goto_16

    .line 805
    :cond_29
    :goto_15
    const/4 v5, 0x1

    .line 806
    :goto_16
    if-nez v5, :cond_2a

    .line 807
    .line 808
    return-object v6

    .line 809
    :cond_2a
    iget-object v5, v2, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 810
    .line 811
    invoke-virtual {v5, v2, v13}, Lׅ/ta1;->createViewHolder(Landroid/view/ViewGroup;I)Lׅ/gb1;

    .line 812
    .line 813
    .line 814
    move-result-object v5

    .line 815
    sget-boolean v11, Landroidx/recyclerview/widget/RecyclerView;->q0:Z

    .line 816
    .line 817
    if-eqz v11, :cond_2b

    .line 818
    .line 819
    iget-object v11, v5, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 820
    .line 821
    invoke-static {v11}, Landroidx/recyclerview/widget/RecyclerView;->с(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;

    .line 822
    .line 823
    .line 824
    move-result-object v11

    .line 825
    if-eqz v11, :cond_2b

    .line 826
    .line 827
    new-instance v12, Ljava/lang/ref/WeakReference;

    .line 828
    .line 829
    invoke-direct {v12, v11}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 830
    .line 831
    .line 832
    iput-object v12, v5, Lׅ/gb1;->В:Ljava/lang/ref/WeakReference;

    .line 833
    .line 834
    :cond_2b
    invoke-static {}, Landroidx/recyclerview/widget/RecyclerView;->h()J

    .line 835
    .line 836
    .line 837
    move-result-wide v11

    .line 838
    iget-object v14, v0, Lׅ/cb1;->X:Lׅ/y3;

    .line 839
    .line 840
    sub-long/2addr v11, v9

    .line 841
    invoke-virtual {v14, v13}, Lׅ/y3;->х(I)Lׅ/bb1;

    .line 842
    .line 843
    .line 844
    move-result-object v9

    .line 845
    iget-wide v13, v9, Lׅ/bb1;->А:J

    .line 846
    .line 847
    cmp-long v10, v13, v17

    .line 848
    .line 849
    if-nez v10, :cond_2c

    .line 850
    .line 851
    goto :goto_17

    .line 852
    :cond_2c
    div-long v13, v13, v23

    .line 853
    .line 854
    mul-long v13, v13, v21

    .line 855
    .line 856
    div-long v11, v11, v23

    .line 857
    .line 858
    add-long/2addr v11, v13

    .line 859
    :goto_17
    iput-wide v11, v9, Lׅ/bb1;->А:J

    .line 860
    .line 861
    move-object v10, v5

    .line 862
    goto :goto_18

    .line 863
    :cond_2d
    new-instance v4, Ljava/lang/IndexOutOfBoundsException;

    .line 864
    .line 865
    const-string v5, "(offset:"

    .line 866
    .line 867
    const-string v6, ").state:"

    .line 868
    .line 869
    const-string v7, "Inconsistency detected. Invalid item position "

    .line 870
    .line 871
    invoke-static {v1, v12, v7, v5, v6}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 872
    .line 873
    .line 874
    move-result-object v1

    .line 875
    invoke-virtual {v3}, Lׅ/eb1;->B()I

    .line 876
    .line 877
    .line 878
    move-result v3

    .line 879
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 880
    .line 881
    .line 882
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->о()Ljava/lang/String;

    .line 883
    .line 884
    .line 885
    move-result-object v2

    .line 886
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 887
    .line 888
    .line 889
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 890
    .line 891
    .line 892
    move-result-object v1

    .line 893
    invoke-direct {v4, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 894
    .line 895
    .line 896
    throw v4

    .line 897
    :cond_2e
    const-wide/16 v23, 0x4

    .line 898
    .line 899
    :cond_2f
    :goto_18
    if-eqz v4, :cond_31

    .line 900
    .line 901
    iget-boolean v5, v3, Lׅ/eb1;->X:Z

    .line 902
    .line 903
    if-nez v5, :cond_31

    .line 904
    .line 905
    iget v5, v10, Lׅ/gb1;->x:I

    .line 906
    .line 907
    and-int/lit16 v9, v5, 0x2000

    .line 908
    .line 909
    if-eqz v9, :cond_30

    .line 910
    .line 911
    const/4 v9, 0x1

    .line 912
    goto :goto_19

    .line 913
    :cond_30
    const/4 v9, 0x0

    .line 914
    :goto_19
    if-eqz v9, :cond_31

    .line 915
    .line 916
    and-int/lit16 v5, v5, -0x2001

    .line 917
    .line 918
    iput v5, v10, Lׅ/gb1;->x:I

    .line 919
    .line 920
    iget-boolean v5, v3, Lׅ/eb1;->у:Z

    .line 921
    .line 922
    if-eqz v5, :cond_31

    .line 923
    .line 924
    invoke-static {v10}, Lׅ/zr;->А(Lׅ/gb1;)V

    .line 925
    .line 926
    .line 927
    iget-object v5, v2, Landroidx/recyclerview/widget/RecyclerView;->t:Lׅ/zr;

    .line 928
    .line 929
    invoke-virtual {v10}, Lׅ/gb1;->B()Ljava/util/List;

    .line 930
    .line 931
    .line 932
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 933
    .line 934
    .line 935
    new-instance v5, Lׅ/sf0;

    .line 936
    .line 937
    invoke-direct {v5, v7}, Lׅ/sf0;-><init>(I)V

    .line 938
    .line 939
    .line 940
    invoke-virtual {v5, v10}, Lׅ/sf0;->В(Lׅ/gb1;)V

    .line 941
    .line 942
    .line 943
    invoke-virtual {v2, v10, v5}, Landroidx/recyclerview/widget/RecyclerView;->w(Lׅ/gb1;Lׅ/sf0;)V

    .line 944
    .line 945
    .line 946
    :cond_31
    iget-boolean v5, v3, Lׅ/eb1;->X:Z

    .line 947
    .line 948
    if-eqz v5, :cond_32

    .line 949
    .line 950
    invoke-virtual {v10}, Lׅ/gb1;->A()Z

    .line 951
    .line 952
    .line 953
    move-result v5

    .line 954
    if-eqz v5, :cond_32

    .line 955
    .line 956
    iput v1, v10, Lׅ/gb1;->х:I

    .line 957
    .line 958
    goto :goto_1b

    .line 959
    :cond_32
    invoke-virtual {v10}, Lׅ/gb1;->A()Z

    .line 960
    .line 961
    .line 962
    move-result v5

    .line 963
    if-eqz v5, :cond_35

    .line 964
    .line 965
    iget v5, v10, Lׅ/gb1;->x:I

    .line 966
    .line 967
    and-int/2addr v5, v7

    .line 968
    if-eqz v5, :cond_33

    .line 969
    .line 970
    const/4 v5, 0x1

    .line 971
    goto :goto_1a

    .line 972
    :cond_33
    const/4 v5, 0x0

    .line 973
    :goto_1a
    if-nez v5, :cond_35

    .line 974
    .line 975
    invoke-virtual {v10}, Lׅ/gb1;->х()Z

    .line 976
    .line 977
    .line 978
    move-result v5

    .line 979
    if-eqz v5, :cond_34

    .line 980
    .line 981
    goto :goto_1c

    .line 982
    :cond_34
    :goto_1b
    const/4 v1, 0x0

    .line 983
    const/4 v7, 0x1

    .line 984
    goto/16 :goto_23

    .line 985
    .line 986
    :cond_35
    :goto_1c
    iget-object v5, v2, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/b3;

    .line 987
    .line 988
    invoke-virtual {v5, v1, v8}, Lׅ/b3;->X(II)I

    .line 989
    .line 990
    .line 991
    move-result v5

    .line 992
    iput-object v6, v10, Lׅ/gb1;->р:Lׅ/ta1;

    .line 993
    .line 994
    iput-object v2, v10, Lׅ/gb1;->P:Landroidx/recyclerview/widget/RecyclerView;

    .line 995
    .line 996
    iget v7, v10, Lׅ/gb1;->A:I

    .line 997
    .line 998
    invoke-static {}, Landroidx/recyclerview/widget/RecyclerView;->h()J

    .line 999
    .line 1000
    .line 1001
    move-result-wide v11

    .line 1002
    cmp-long v9, p2, v19

    .line 1003
    .line 1004
    if-eqz v9, :cond_36

    .line 1005
    .line 1006
    iget-object v9, v0, Lׅ/cb1;->X:Lׅ/y3;

    .line 1007
    .line 1008
    invoke-virtual {v9, v7}, Lׅ/y3;->х(I)Lׅ/bb1;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v7

    .line 1012
    iget-wide v13, v7, Lׅ/bb1;->A:J

    .line 1013
    .line 1014
    cmp-long v7, v13, v17

    .line 1015
    .line 1016
    if-eqz v7, :cond_36

    .line 1017
    .line 1018
    add-long/2addr v13, v11

    .line 1019
    cmp-long v7, v13, p2

    .line 1020
    .line 1021
    if-gez v7, :cond_34

    .line 1022
    .line 1023
    :cond_36
    iget-object v7, v2, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 1024
    .line 1025
    invoke-virtual {v7, v10, v5}, Lׅ/ta1;->bindViewHolder(Lׅ/gb1;I)V

    .line 1026
    .line 1027
    .line 1028
    invoke-static {}, Landroidx/recyclerview/widget/RecyclerView;->h()J

    .line 1029
    .line 1030
    .line 1031
    move-result-wide v13

    .line 1032
    iget-object v5, v0, Lׅ/cb1;->X:Lׅ/y3;

    .line 1033
    .line 1034
    iget v7, v10, Lׅ/gb1;->A:I

    .line 1035
    .line 1036
    sub-long/2addr v13, v11

    .line 1037
    invoke-virtual {v5, v7}, Lׅ/y3;->х(I)Lׅ/bb1;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v5

    .line 1041
    iget-wide v11, v5, Lׅ/bb1;->A:J

    .line 1042
    .line 1043
    cmp-long v7, v11, v17

    .line 1044
    .line 1045
    if-nez v7, :cond_37

    .line 1046
    .line 1047
    goto :goto_1d

    .line 1048
    :cond_37
    div-long v11, v11, v23

    .line 1049
    .line 1050
    mul-long v11, v11, v21

    .line 1051
    .line 1052
    div-long v13, v13, v23

    .line 1053
    .line 1054
    add-long/2addr v13, v11

    .line 1055
    :goto_1d
    iput-wide v13, v5, Lׅ/bb1;->A:J

    .line 1056
    .line 1057
    iget-object v5, v2, Landroidx/recyclerview/widget/RecyclerView;->h:Landroid/view/accessibility/AccessibilityManager;

    .line 1058
    .line 1059
    if-eqz v5, :cond_38

    .line 1060
    .line 1061
    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 1062
    .line 1063
    .line 1064
    move-result v5

    .line 1065
    if-eqz v5, :cond_38

    .line 1066
    .line 1067
    const/4 v5, 0x1

    .line 1068
    goto :goto_1e

    .line 1069
    :cond_38
    const/4 v5, 0x0

    .line 1070
    :goto_1e
    if-eqz v5, :cond_3f

    .line 1071
    .line 1072
    iget-object v5, v10, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 1073
    .line 1074
    sget-object v7, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 1075
    .line 1076
    invoke-virtual {v5}, Landroid/view/View;->getImportantForAccessibility()I

    .line 1077
    .line 1078
    .line 1079
    move-result v7

    .line 1080
    if-nez v7, :cond_39

    .line 1081
    .line 1082
    const/4 v7, 0x1

    .line 1083
    invoke-virtual {v5, v7}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 1084
    .line 1085
    .line 1086
    goto :goto_1f

    .line 1087
    :cond_39
    const/4 v7, 0x1

    .line 1088
    :goto_1f
    iget-object v9, v2, Landroidx/recyclerview/widget/RecyclerView;->b0:Lׅ/hb1;

    .line 1089
    .line 1090
    if-nez v9, :cond_3a

    .line 1091
    .line 1092
    goto :goto_22

    .line 1093
    :cond_3a
    iget-object v9, v9, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 1094
    .line 1095
    check-cast v9, Lׅ/hb1;

    .line 1096
    .line 1097
    if-eqz v9, :cond_3b

    .line 1098
    .line 1099
    const/4 v11, 0x1

    .line 1100
    goto :goto_20

    .line 1101
    :cond_3b
    const/4 v11, 0x0

    .line 1102
    :goto_20
    if-eqz v11, :cond_3e

    .line 1103
    .line 1104
    invoke-static {v5}, Lׅ/j72;->X(Landroid/view/View;)Landroid/view/View$AccessibilityDelegate;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v11

    .line 1108
    if-nez v11, :cond_3c

    .line 1109
    .line 1110
    goto :goto_21

    .line 1111
    :cond_3c
    instance-of v6, v11, Lׅ/l1;

    .line 1112
    .line 1113
    if-eqz v6, :cond_3d

    .line 1114
    .line 1115
    check-cast v11, Lׅ/l1;

    .line 1116
    .line 1117
    iget-object v6, v11, Lׅ/l1;->В:Lׅ/m1;

    .line 1118
    .line 1119
    goto :goto_21

    .line 1120
    :cond_3d
    new-instance v6, Lׅ/m1;

    .line 1121
    .line 1122
    invoke-direct {v6, v11}, Lׅ/m1;-><init>(Landroid/view/View$AccessibilityDelegate;)V

    .line 1123
    .line 1124
    .line 1125
    :goto_21
    if-eqz v6, :cond_3e

    .line 1126
    .line 1127
    if-eq v6, v9, :cond_3e

    .line 1128
    .line 1129
    iget-object v11, v9, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 1130
    .line 1131
    check-cast v11, Ljava/util/WeakHashMap;

    .line 1132
    .line 1133
    invoke-virtual {v11, v5, v6}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    :cond_3e
    invoke-static {v5, v9}, Lׅ/j72;->О(Landroid/view/View;Lׅ/m1;)V

    .line 1137
    .line 1138
    .line 1139
    goto :goto_22

    .line 1140
    :cond_3f
    const/4 v7, 0x1

    .line 1141
    :goto_22
    iget-boolean v3, v3, Lׅ/eb1;->X:Z

    .line 1142
    .line 1143
    if-eqz v3, :cond_40

    .line 1144
    .line 1145
    iput v1, v10, Lׅ/gb1;->х:I

    .line 1146
    .line 1147
    :cond_40
    const/4 v1, 0x1

    .line 1148
    :goto_23
    iget-object v3, v10, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 1149
    .line 1150
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1151
    .line 1152
    .line 1153
    move-result-object v3

    .line 1154
    if-nez v3, :cond_41

    .line 1155
    .line 1156
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v2

    .line 1160
    check-cast v2, Lׅ/ab1;

    .line 1161
    .line 1162
    iget-object v3, v10, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 1163
    .line 1164
    invoke-virtual {v3, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1165
    .line 1166
    .line 1167
    goto :goto_24

    .line 1168
    :cond_41
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z

    .line 1169
    .line 1170
    .line 1171
    move-result v5

    .line 1172
    if-nez v5, :cond_42

    .line 1173
    .line 1174
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v2

    .line 1178
    check-cast v2, Lׅ/ab1;

    .line 1179
    .line 1180
    iget-object v3, v10, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 1181
    .line 1182
    invoke-virtual {v3, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1183
    .line 1184
    .line 1185
    goto :goto_24

    .line 1186
    :cond_42
    move-object v2, v3

    .line 1187
    check-cast v2, Lׅ/ab1;

    .line 1188
    .line 1189
    :goto_24
    iput-object v10, v2, Lׅ/ab1;->В:Lׅ/gb1;

    .line 1190
    .line 1191
    if-eqz v4, :cond_43

    .line 1192
    .line 1193
    if-eqz v1, :cond_43

    .line 1194
    .line 1195
    goto :goto_25

    .line 1196
    :cond_43
    const/4 v7, 0x0

    .line 1197
    :goto_25
    iput-boolean v7, v2, Lׅ/ab1;->A:Z

    .line 1198
    .line 1199
    return-object v10

    .line 1200
    :cond_44
    new-instance v4, Ljava/lang/IndexOutOfBoundsException;

    .line 1201
    .line 1202
    const-string v5, "("

    .line 1203
    .line 1204
    const-string v6, "). Item count:"

    .line 1205
    .line 1206
    const-string v7, "Invalid item position "

    .line 1207
    .line 1208
    invoke-static {v1, v1, v7, v5, v6}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v1

    .line 1212
    invoke-virtual {v3}, Lׅ/eb1;->B()I

    .line 1213
    .line 1214
    .line 1215
    move-result v3

    .line 1216
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1217
    .line 1218
    .line 1219
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->о()Ljava/lang/String;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v2

    .line 1223
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1224
    .line 1225
    .line 1226
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v1

    .line 1230
    invoke-direct {v4, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 1231
    .line 1232
    .line 1233
    throw v4
.end method

.method public final А()Lׅ/y3;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/cb1;->X:Lׅ/y3;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/y3;

    .line 6
    .line 7
    const/4 v1, 0x7

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, v2, v1}, Lׅ/y3;-><init>(BI)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Landroid/util/SparseArray;

    .line 13
    .line 14
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, v0, Lׅ/y3;->X:Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    iput v1, v0, Lׅ/y3;->A:I

    .line 21
    .line 22
    iput-object v0, p0, Lׅ/cb1;->X:Lׅ/y3;

    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lׅ/cb1;->X:Lׅ/y3;

    .line 25
    .line 26
    return-object v0
.end method

.method public final В(Lׅ/gb1;Z)V
    .locals 4

    .line 1
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->x(Lׅ/gb1;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/cb1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView;->b0:Lׅ/hb1;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    iget-object v2, v2, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Lׅ/hb1;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    iget-object v2, v2, Lׅ/hb1;->Х:Ljava/lang/Object;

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
    check-cast v2, Lׅ/m1;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object v2, v3

    .line 31
    :goto_0
    invoke-static {v0, v2}, Lׅ/j72;->О(Landroid/view/View;Lׅ/m1;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    if-eqz p2, :cond_3

    .line 35
    .line 36
    iget-object p2, v1, Landroidx/recyclerview/widget/RecyclerView;->о:Ljava/util/ArrayList;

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
    iget-object p2, v1, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/eb1;

    .line 45
    .line 46
    if-eqz p2, :cond_3

    .line 47
    .line 48
    iget-object p2, v1, Landroidx/recyclerview/widget/RecyclerView;->H:Lׅ/ka1;

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Lׅ/ka1;->р(Lׅ/gb1;)V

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
    iput-object v3, p1, Lׅ/gb1;->р:Lׅ/ta1;

    .line 69
    .line 70
    iput-object v3, p1, Lׅ/gb1;->P:Landroidx/recyclerview/widget/RecyclerView;

    .line 71
    .line 72
    invoke-virtual {p0}, Lׅ/cb1;->А()Lׅ/y3;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    iget v0, p1, Lׅ/gb1;->A:I

    .line 80
    .line 81
    invoke-virtual {p2, v0}, Lׅ/y3;->х(I)Lׅ/bb1;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    iget-object v1, v1, Lׅ/bb1;->В:Ljava/util/ArrayList;

    .line 86
    .line 87
    iget-object p2, p2, Lׅ/y3;->X:Ljava/lang/Object;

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
    check-cast p2, Lׅ/bb1;

    .line 96
    .line 97
    iget p2, p2, Lׅ/bb1;->B:I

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
    invoke-virtual {p1}, Lׅ/gb1;->К()V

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
    iget-object v0, p0, Lׅ/cb1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, v0, Lׅ/za1;->у:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget v1, p0, Lׅ/cb1;->х:I

    .line 12
    .line 13
    add-int/2addr v1, v0

    .line 14
    iput v1, p0, Lׅ/cb1;->Х:I

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/cb1;->А:Ljava/util/ArrayList;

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
    iget v3, p0, Lׅ/cb1;->Х:I

    .line 31
    .line 32
    if-le v2, v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lׅ/cb1;->х(I)V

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
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lׅ/gb1;->x()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lׅ/cb1;->x:Landroidx/recyclerview/widget/RecyclerView;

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
    invoke-virtual {v0}, Lׅ/gb1;->X()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget-object p1, v0, Lׅ/gb1;->K:Lׅ/cb1;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lׅ/cb1;->у(Lׅ/gb1;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v0}, Lׅ/gb1;->Н()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    iget p1, v0, Lׅ/gb1;->x:I

    .line 36
    .line 37
    and-int/lit8 p1, p1, -0x21

    .line 38
    .line 39
    iput p1, v0, Lׅ/gb1;->x:I

    .line 40
    .line 41
    :cond_2
    :goto_0
    invoke-virtual {p0, v0}, Lׅ/cb1;->X(Lׅ/gb1;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, v2, Landroidx/recyclerview/widget/RecyclerView;->t:Lׅ/zr;

    .line 45
    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    invoke-virtual {v0}, Lׅ/gb1;->isRecyclable()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_3

    .line 53
    .line 54
    iget-object p1, v2, Landroidx/recyclerview/widget/RecyclerView;->t:Lׅ/zr;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Lׅ/zr;->X(Lׅ/gb1;)V

    .line 57
    .line 58
    .line 59
    :cond_3
    return-void
.end method

.method public final у(Lׅ/gb1;)V
    .locals 1

    .line 1
    iget-boolean v0, p1, Lׅ/gb1;->Н:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/cb1;->B:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/cb1;->В:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :goto_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p1, Lׅ/gb1;->K:Lׅ/cb1;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p1, Lׅ/gb1;->Н:Z

    .line 21
    .line 22
    iget v0, p1, Lׅ/gb1;->x:I

    .line 23
    .line 24
    and-int/lit8 v0, v0, -0x21

    .line 25
    .line 26
    iput v0, p1, Lׅ/gb1;->x:I

    .line 27
    .line 28
    return-void
.end method

.method public final х(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/cb1;->А:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lׅ/gb1;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {p0, v1, v2}, Lׅ/cb1;->В(Lׅ/gb1;Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method
