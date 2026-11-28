.class public Lf8/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lf8/g;
.implements Ld5/b;
.implements Lcom/apple/android/music/common/R0$a;


# instance fields
.field public a:Landroidx/recyclerview/widget/RecyclerView$n;

.field public b:LZ6/f;

.field public c:LZ6/d;

.field public final d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lf8/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LZ6/d;Landroidx/recyclerview/widget/RecyclerView$n;Lcom/apple/android/music/common/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf8/a;->c:LZ6/d;

    .line 5
    .line 6
    iput-object p2, p0, Lf8/a;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    iput-object p2, p0, Lf8/a;->b:LZ6/f;

    .line 10
    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    invoke-interface {p3, p0}, Lcom/apple/android/music/common/R0;->l(Lcom/apple/android/music/common/R0$a;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    new-instance p2, Ljava/util/ArrayList;

    .line 17
    .line 18
    const/4 p3, 0x0

    .line 19
    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object p2, p0, Lf8/a;->d:Ljava/util/ArrayList;

    .line 23
    .line 24
    iput-object p0, p1, LZ6/d;->f:Lf8/g;

    .line 25
    .line 26
    :goto_0
    if-gez p3, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, Lf8/a;->d:Ljava/util/ArrayList;

    .line 29
    .line 30
    sget-object p2, Lf8/f;->DUMMY:Lf8/f;

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    add-int/lit8 p3, p3, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-void
.end method


# virtual methods
.method public a(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public b(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c()Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final d(IILjava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final f(Lf8/a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public g(LZ6/f;Z)V
    .locals 9

    .line 1
    iget-object v0, p0, Lf8/a;->b:LZ6/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    move v3, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v3, v1

    .line 10
    :goto_0
    new-instance v4, Lf8/b;

    .line 11
    .line 12
    invoke-direct {v4, v0, p1}, Lf8/b;-><init>(LZ6/f;LZ6/f;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lf8/a;->b:LZ6/f;

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    move v0, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-interface {v0}, LZ6/f;->getItemCount()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    :goto_1
    iget-object v5, p0, Lf8/a;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 26
    .line 27
    instance-of v6, v5, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 28
    .line 29
    if-eqz v6, :cond_2

    .line 30
    .line 31
    check-cast v5, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 32
    .line 33
    invoke-virtual {v5}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    add-int/lit8 v5, v5, -0x2

    .line 38
    .line 39
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    iget-object v6, p0, Lf8/a;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 44
    .line 45
    check-cast v6, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 46
    .line 47
    invoke-virtual {v6}, Landroidx/recyclerview/widget/LinearLayoutManager;->f1()I

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    add-int/lit8 v6, v6, 0x2

    .line 52
    .line 53
    invoke-static {v0, v6}, Ljava/lang/Math;->min(II)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    goto :goto_3

    .line 58
    :cond_2
    instance-of v6, v5, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 59
    .line 60
    if-eqz v6, :cond_3

    .line 61
    .line 62
    check-cast v5, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 63
    .line 64
    invoke-virtual {v5}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    add-int/lit8 v5, v5, -0x2

    .line 69
    .line 70
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    iget-object v6, p0, Lf8/a;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 75
    .line 76
    check-cast v6, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 77
    .line 78
    invoke-virtual {v6}, Landroidx/recyclerview/widget/LinearLayoutManager;->f1()I

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    add-int/lit8 v6, v6, 0x2

    .line 83
    .line 84
    invoke-static {v0, v6}, Ljava/lang/Math;->min(II)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    goto :goto_3

    .line 89
    :cond_3
    instance-of v6, v5, Lcom/apple/android/music/common/SnappyGridLayoutManager;

    .line 90
    .line 91
    if-eqz v6, :cond_5

    .line 92
    .line 93
    check-cast v5, Lcom/apple/android/music/common/SnappyGridLayoutManager;

    .line 94
    .line 95
    iget v5, v5, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 96
    .line 97
    add-int/lit8 v5, v5, -0x2

    .line 98
    .line 99
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    iget-object v6, p0, Lf8/a;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 104
    .line 105
    check-cast v6, Lcom/apple/android/music/common/SnappyGridLayoutManager;

    .line 106
    .line 107
    iget v7, v6, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 108
    .line 109
    if-nez v7, :cond_4

    .line 110
    .line 111
    move v6, v1

    .line 112
    goto :goto_2

    .line 113
    :cond_4
    add-int/2addr v7, v2

    .line 114
    invoke-virtual {v6}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    sub-int/2addr v6, v2

    .line 119
    invoke-static {v7, v6}, Ljava/lang/Math;->min(II)I

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    :goto_2
    add-int/lit8 v6, v6, 0x2

    .line 124
    .line 125
    invoke-static {v0, v6}, Ljava/lang/Math;->min(II)I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    goto :goto_3

    .line 130
    :cond_5
    move v5, v1

    .line 131
    :goto_3
    const/4 v6, 0x0

    .line 132
    if-eqz p2, :cond_6

    .line 133
    .line 134
    iput v5, v4, Lf8/b;->c:I

    .line 135
    .line 136
    iput v0, v4, Lf8/b;->d:I

    .line 137
    .line 138
    invoke-static {v4}, Landroidx/recyclerview/widget/m;->a(Landroidx/recyclerview/widget/m$b;)Landroidx/recyclerview/widget/m$d;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    goto :goto_4

    .line 143
    :cond_6
    move-object v0, v6

    .line 144
    :goto_4
    iget-object v5, p0, Lf8/a;->d:Ljava/util/ArrayList;

    .line 145
    .line 146
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    if-ge v1, v7, :cond_9

    .line 151
    .line 152
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    check-cast v5, Lf8/g;

    .line 157
    .line 158
    sget-object v7, Lf8/f;->DUMMY:Lf8/f;

    .line 159
    .line 160
    if-eq v5, v7, :cond_8

    .line 161
    .line 162
    if-nez p1, :cond_7

    .line 163
    .line 164
    move-object v7, v6

    .line 165
    goto :goto_5

    .line 166
    :cond_7
    invoke-interface {p1, v1}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    :goto_5
    instance-of v8, v7, LZ6/f;

    .line 171
    .line 172
    if-eqz v8, :cond_8

    .line 173
    .line 174
    check-cast v7, LZ6/f;

    .line 175
    .line 176
    invoke-interface {v5, v7, p2}, Lf8/g;->g(LZ6/f;Z)V

    .line 177
    .line 178
    .line 179
    :cond_8
    add-int/lit8 v1, v1, 0x1

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_9
    instance-of v1, p1, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 183
    .line 184
    if-eqz v1, :cond_a

    .line 185
    .line 186
    invoke-interface {p1}, LZ6/f;->clone()Lcom/apple/android/music/model/CollectionItemView;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    check-cast v1, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 191
    .line 192
    instance-of v5, v1, LZ6/f;

    .line 193
    .line 194
    if-eqz v5, :cond_a

    .line 195
    .line 196
    check-cast v1, LZ6/f;

    .line 197
    .line 198
    iput-object v1, p0, Lf8/a;->b:LZ6/f;

    .line 199
    .line 200
    :cond_a
    iget-object v1, p0, Lf8/a;->b:LZ6/f;

    .line 201
    .line 202
    if-nez v1, :cond_b

    .line 203
    .line 204
    iput-object p1, p0, Lf8/a;->b:LZ6/f;

    .line 205
    .line 206
    :cond_b
    iget-object v1, p0, Lf8/a;->c:LZ6/d;

    .line 207
    .line 208
    invoke-virtual {v1, p1}, LZ6/d;->A(LZ6/f;)V

    .line 209
    .line 210
    .line 211
    const-string p1, "UpdateData"

    .line 212
    .line 213
    if-eqz p2, :cond_f

    .line 214
    .line 215
    if-eqz v3, :cond_c

    .line 216
    .line 217
    const-string p2, "notifyDatasetChanged PriorDSNull Animated"

    .line 218
    .line 219
    invoke-static {p1, p2, v2}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 220
    .line 221
    .line 222
    iget-object p0, p0, Lf8/a;->c:LZ6/d;

    .line 223
    .line 224
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 225
    .line 226
    .line 227
    return-void

    .line 228
    :cond_c
    iget-boolean p2, v4, Lf8/b;->e:Z

    .line 229
    .line 230
    if-eqz p2, :cond_e

    .line 231
    .line 232
    iget-object p2, p0, Lf8/a;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 233
    .line 234
    instance-of v1, p2, Lcom/apple/android/music/common/SnappyGridLayoutManager;

    .line 235
    .line 236
    if-eqz v1, :cond_d

    .line 237
    .line 238
    check-cast p2, Lcom/apple/android/music/common/SnappyGridLayoutManager;

    .line 239
    .line 240
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 241
    .line 242
    .line 243
    const-string p2, "hasDiff, dispatchUpdates for Snappy"

    .line 244
    .line 245
    invoke-static {p1, p2, v2}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 246
    .line 247
    .line 248
    iget-object p0, p0, Lf8/a;->c:LZ6/d;

    .line 249
    .line 250
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    new-instance p1, Landroidx/recyclerview/widget/b;

    .line 254
    .line 255
    invoke-direct {p1, p0}, Landroidx/recyclerview/widget/b;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/m$d;->b(Ld5/b;)V

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    :cond_d
    const-string p2, "hasDiff, dispatchUpdates"

    .line 263
    .line 264
    invoke-static {p1, p2, v2}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 265
    .line 266
    .line 267
    iget-object p0, p0, Lf8/a;->c:LZ6/d;

    .line 268
    .line 269
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    new-instance p1, Landroidx/recyclerview/widget/b;

    .line 273
    .line 274
    invoke-direct {p1, p0}, Landroidx/recyclerview/widget/b;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/m$d;->b(Ld5/b;)V

    .line 278
    .line 279
    .line 280
    :cond_e
    return-void

    .line 281
    :cond_f
    const-string p2, "notifyDatasetChanged, Not Animated"

    .line 282
    .line 283
    invoke-static {p1, p2, v2}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 284
    .line 285
    .line 286
    iget-object p0, p0, Lf8/a;->c:LZ6/d;

    .line 287
    .line 288
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 289
    .line 290
    .line 291
    return-void
.end method

.method public k(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lf8/a;->b:LZ6/f;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-interface {p1, p2}, LZ6/f;->getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    new-instance p2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v0, "removeItemAt : "

    .line 13
    .line 14
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const/4 v0, 0x1

    .line 25
    const-string v1, "BaseSC"

    .line 26
    .line 27
    invoke-static {v1, p2, v0}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 28
    .line 29
    .line 30
    const/4 p2, -0x1

    .line 31
    if-eq p1, p2, :cond_1

    .line 32
    .line 33
    iget-object p2, p0, Lf8/a;->b:LZ6/f;

    .line 34
    .line 35
    invoke-interface {p2, p1}, LZ6/f;->removeItemAt(I)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lf8/a;->c:LZ6/d;

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->j(I)V

    .line 41
    .line 42
    .line 43
    :cond_1
    :goto_0
    return-void
.end method

.method public o(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final r()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final v()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
