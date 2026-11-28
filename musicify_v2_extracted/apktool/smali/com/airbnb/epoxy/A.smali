.class public Lcom/airbnb/epoxy/A;
.super Lcom/airbnb/epoxy/D;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/A$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/D<",
        "Lcom/airbnb/epoxy/Y;",
        ">;"
    }
.end annotation


# instance fields
.field public final k:Ljava/util/ArrayList;

.field public final l:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 15
    invoke-direct {p0}, Lcom/airbnb/epoxy/D;-><init>()V

    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/airbnb/epoxy/A;->l:Z

    .line 17
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lcom/airbnb/epoxy/A;->k:Ljava/util/ArrayList;

    .line 18
    iput-boolean v0, p0, Lcom/airbnb/epoxy/A;->l:Z

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 2
    invoke-direct {p0}, Lcom/airbnb/epoxy/D;-><init>()V

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lcom/airbnb/epoxy/A;->l:Z

    .line 4
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    .line 5
    iput-object v0, p0, Lcom/airbnb/epoxy/A;->k:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    const v1, 0x7f0d03e9

    .line 7
    iput v1, p0, Lcom/airbnb/epoxy/w;->b:I

    .line 8
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/airbnb/epoxy/w;

    .line 9
    iget-wide v1, v1, Lcom/airbnb/epoxy/w;->a:J

    .line 10
    invoke-virtual {p0, v1, v2}, Lcom/airbnb/epoxy/w;->o(J)Lcom/airbnb/epoxy/w;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/airbnb/epoxy/w;

    .line 12
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->y()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p1, 0x1

    .line 13
    :cond_1
    iput-boolean p1, p0, Lcom/airbnb/epoxy/A;->l:Z

    return-void

    .line 14
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Models cannot be empty"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static J(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static M(Lcom/airbnb/epoxy/Y;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/Y;->f:Lcom/airbnb/epoxy/A;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/airbnb/epoxy/Y;->b:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    add-int/lit8 v3, v3, -0x1

    .line 19
    .line 20
    invoke-virtual {p0, v3}, Lcom/airbnb/epoxy/Y;->c(I)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, Lcom/airbnb/epoxy/Y;->f:Lcom/airbnb/epoxy/A;

    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string v0, "Group is not bound"

    .line 33
    .line 34
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0
.end method


# virtual methods
.method public final bridge synthetic A(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/airbnb/epoxy/A;->M(Lcom/airbnb/epoxy/Y;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final C(Lcom/airbnb/epoxy/u;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    new-instance v0, Lcom/airbnb/epoxy/x;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/A;->K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final D(Landroid/view/ViewGroup;)Lcom/airbnb/epoxy/u;
    .locals 0

    .line 1
    new-instance p0, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/airbnb/epoxy/Y;-><init>(Landroid/view/ViewGroup;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final bridge synthetic E(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/A;->L(Lcom/airbnb/epoxy/Y;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F(Lcom/airbnb/epoxy/u;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    new-instance v0, Lcom/airbnb/epoxy/B;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/A;->K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final bridge synthetic I(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/airbnb/epoxy/A;->M(Lcom/airbnb/epoxy/Y;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v2, v1, Lcom/airbnb/epoxy/Y;->f:Lcom/airbnb/epoxy/A;

    .line 9
    .line 10
    iget-object v3, v0, Lcom/airbnb/epoxy/A;->k:Ljava/util/ArrayList;

    .line 11
    .line 12
    iget-object v4, v1, Lcom/airbnb/epoxy/Y;->b:Ljava/util/ArrayList;

    .line 13
    .line 14
    if-ne v2, v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_7

    .line 17
    .line 18
    :cond_0
    if-eqz v2, :cond_1

    .line 19
    .line 20
    iget-object v6, v2, Lcom/airbnb/epoxy/A;->k:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 23
    .line 24
    .line 25
    move-result v7

    .line 26
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result v8

    .line 30
    if-le v7, v8, :cond_1

    .line 31
    .line 32
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    add-int/lit8 v6, v6, -0x1

    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-gt v7, v6, :cond_1

    .line 43
    .line 44
    :goto_0
    invoke-virtual {v1, v6}, Lcom/airbnb/epoxy/Y;->c(I)V

    .line 45
    .line 46
    .line 47
    if-eq v6, v7, :cond_1

    .line 48
    .line 49
    add-int/lit8 v6, v6, -0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iput-object v0, v1, Lcom/airbnb/epoxy/Y;->f:Lcom/airbnb/epoxy/A;

    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iget-object v6, v1, Lcom/airbnb/epoxy/Y;->e:Ljava/lang/Object;

    .line 59
    .line 60
    const-string v7, "stubs"

    .line 61
    .line 62
    const/4 v8, 0x0

    .line 63
    if-eqz v6, :cond_12

    .line 64
    .line 65
    check-cast v6, Ljava/util/Collection;

    .line 66
    .line 67
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-nez v6, :cond_4

    .line 72
    .line 73
    iget-object v6, v1, Lcom/airbnb/epoxy/Y;->e:Ljava/lang/Object;

    .line 74
    .line 75
    if-eqz v6, :cond_3

    .line 76
    .line 77
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-ge v6, v0, :cond_4

    .line 82
    .line 83
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 84
    .line 85
    const-string v3, "Insufficient view stubs for EpoxyModelGroup. "

    .line 86
    .line 87
    const-string v4, " models were provided but only "

    .line 88
    .line 89
    invoke-static {v0, v3, v4}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v1, v1, Lcom/airbnb/epoxy/Y;->e:Ljava/lang/Object;

    .line 94
    .line 95
    if-nez v1, :cond_2

    .line 96
    .line 97
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw v8

    .line 101
    :cond_2
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v1, " view stubs exist."

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw v2

    .line 121
    :cond_3
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw v8

    .line 125
    :cond_4
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->ensureCapacity(I)V

    .line 126
    .line 127
    .line 128
    const/4 v6, 0x0

    .line 129
    :goto_1
    if-ge v6, v0, :cond_10

    .line 130
    .line 131
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    check-cast v9, Lcom/airbnb/epoxy/w;

    .line 136
    .line 137
    if-eqz v2, :cond_5

    .line 138
    .line 139
    iget-object v10, v2, Lcom/airbnb/epoxy/A;->k:Ljava/util/ArrayList;

    .line 140
    .line 141
    if-eqz v10, :cond_5

    .line 142
    .line 143
    invoke-static {v6, v10}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    check-cast v10, Lcom/airbnb/epoxy/w;

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_5
    move-object v10, v8

    .line 151
    :goto_2
    iget-object v11, v1, Lcom/airbnb/epoxy/Y;->e:Ljava/lang/Object;

    .line 152
    .line 153
    if-eqz v11, :cond_f

    .line 154
    .line 155
    invoke-static {v6, v11}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v11

    .line 159
    check-cast v11, Lcom/airbnb/epoxy/n0;

    .line 160
    .line 161
    const-string v12, "childContainer"

    .line 162
    .line 163
    if-eqz v11, :cond_6

    .line 164
    .line 165
    iget-object v13, v11, Lcom/airbnb/epoxy/n0;->a:Landroid/view/ViewGroup;

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_6
    iget-object v13, v1, Lcom/airbnb/epoxy/Y;->d:Landroid/view/ViewGroup;

    .line 169
    .line 170
    if-eqz v13, :cond_e

    .line 171
    .line 172
    :goto_3
    if-eqz v10, :cond_8

    .line 173
    .line 174
    invoke-static {v10}, Lcom/airbnb/epoxy/o0;->a(Lcom/airbnb/epoxy/w;)I

    .line 175
    .line 176
    .line 177
    move-result v10

    .line 178
    invoke-static {v9}, Lcom/airbnb/epoxy/o0;->a(Lcom/airbnb/epoxy/w;)I

    .line 179
    .line 180
    .line 181
    move-result v14

    .line 182
    if-ne v10, v14, :cond_7

    .line 183
    .line 184
    goto :goto_6

    .line 185
    :cond_7
    invoke-virtual {v1, v6}, Lcom/airbnb/epoxy/Y;->c(I)V

    .line 186
    .line 187
    .line 188
    :cond_8
    const-string v10, "model"

    .line 189
    .line 190
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-static {v9}, Lcom/airbnb/epoxy/o0;->a(Lcom/airbnb/epoxy/w;)I

    .line 194
    .line 195
    .line 196
    move-result v10

    .line 197
    iget-object v14, v1, Lcom/airbnb/epoxy/Y;->c:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 198
    .line 199
    invoke-virtual {v14, v10}, Landroidx/recyclerview/widget/RecyclerView$t;->b(I)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 200
    .line 201
    .line 202
    move-result-object v14

    .line 203
    instance-of v15, v14, Lcom/airbnb/epoxy/J;

    .line 204
    .line 205
    if-eqz v15, :cond_9

    .line 206
    .line 207
    check-cast v14, Lcom/airbnb/epoxy/J;

    .line 208
    .line 209
    goto :goto_4

    .line 210
    :cond_9
    move-object v14, v8

    .line 211
    :goto_4
    if-nez v14, :cond_a

    .line 212
    .line 213
    sget-object v14, Lcom/airbnb/epoxy/Y;->g:Lcom/airbnb/epoxy/P;

    .line 214
    .line 215
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    iget-object v15, v1, Lcom/airbnb/epoxy/Y;->a:Landroid/view/ViewGroup;

    .line 219
    .line 220
    const-string v5, "modelGroupParent"

    .line 221
    .line 222
    invoke-static {v15, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    iput-object v9, v14, Lcom/airbnb/epoxy/P;->d:Lcom/airbnb/epoxy/w;

    .line 226
    .line 227
    iput-object v15, v14, Lcom/airbnb/epoxy/P;->e:Landroid/view/ViewGroup;

    .line 228
    .line 229
    invoke-virtual {v14, v13, v10}, Landroidx/recyclerview/widget/RecyclerView$f;->c(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    check-cast v5, Lcom/airbnb/epoxy/J;

    .line 234
    .line 235
    iput-object v8, v14, Lcom/airbnb/epoxy/P;->d:Lcom/airbnb/epoxy/w;

    .line 236
    .line 237
    iput-object v8, v14, Lcom/airbnb/epoxy/P;->e:Landroid/view/ViewGroup;

    .line 238
    .line 239
    move-object v14, v5

    .line 240
    :cond_a
    iget-object v5, v14, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 241
    .line 242
    if-nez v11, :cond_c

    .line 243
    .line 244
    iget-object v9, v1, Lcom/airbnb/epoxy/Y;->d:Landroid/view/ViewGroup;

    .line 245
    .line 246
    if-eqz v9, :cond_b

    .line 247
    .line 248
    invoke-virtual {v9, v5, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 249
    .line 250
    .line 251
    goto :goto_5

    .line 252
    :cond_b
    invoke-static {v12}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw v8

    .line 256
    :cond_c
    const-string v9, "holder.itemView"

    .line 257
    .line 258
    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v11}, Lcom/airbnb/epoxy/n0;->a()V

    .line 262
    .line 263
    .line 264
    iget-object v9, v11, Lcom/airbnb/epoxy/n0;->b:Landroid/view/ViewStub;

    .line 265
    .line 266
    invoke-virtual {v9}, Landroid/view/ViewStub;->getInflatedId()I

    .line 267
    .line 268
    .line 269
    move-result v10

    .line 270
    const/4 v12, -0x1

    .line 271
    if-eq v10, v12, :cond_d

    .line 272
    .line 273
    invoke-virtual {v5, v10}, Landroid/view/View;->setId(I)V

    .line 274
    .line 275
    .line 276
    :cond_d
    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 277
    .line 278
    .line 279
    move-result-object v9

    .line 280
    iget-object v10, v11, Lcom/airbnb/epoxy/n0;->a:Landroid/view/ViewGroup;

    .line 281
    .line 282
    iget v11, v11, Lcom/airbnb/epoxy/n0;->c:I

    .line 283
    .line 284
    invoke-virtual {v10, v5, v11, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 285
    .line 286
    .line 287
    :goto_5
    invoke-virtual {v4, v6, v14}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    :goto_6
    add-int/lit8 v6, v6, 0x1

    .line 291
    .line 292
    goto/16 :goto_1

    .line 293
    .line 294
    :cond_e
    invoke-static {v12}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw v8

    .line 298
    :cond_f
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    throw v8

    .line 302
    :cond_10
    :goto_7
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    const/4 v5, 0x0

    .line 307
    :goto_8
    if-ge v5, v0, :cond_11

    .line 308
    .line 309
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    check-cast v1, Lcom/airbnb/epoxy/w;

    .line 314
    .line 315
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    check-cast v2, Lcom/airbnb/epoxy/J;

    .line 320
    .line 321
    move-object/from16 v6, p2

    .line 322
    .line 323
    invoke-interface {v6, v1, v2, v5}, Lcom/airbnb/epoxy/A$b;->a(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/J;I)V

    .line 324
    .line 325
    .line 326
    add-int/lit8 v5, v5, 0x1

    .line 327
    .line 328
    goto :goto_8

    .line 329
    :cond_11
    return-void

    .line 330
    :cond_12
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    throw v8
.end method

.method public final L(Lcom/airbnb/epoxy/Y;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/airbnb/epoxy/A$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/A;->K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/airbnb/epoxy/A;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/w;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    :goto_0
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_2
    check-cast p1, Lcom/airbnb/epoxy/A;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/airbnb/epoxy/A;->k:Ljava/util/ArrayList;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/airbnb/epoxy/A;->k:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public final f(Lcom/airbnb/epoxy/u;Lcom/airbnb/epoxy/w;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    instance-of v0, p2, Lcom/airbnb/epoxy/A;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance p2, Lcom/airbnb/epoxy/x;

    .line 8
    .line 9
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/A;->K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    check-cast p2, Lcom/airbnb/epoxy/A;

    .line 17
    .line 18
    new-instance v0, Lcom/airbnb/epoxy/z;

    .line 19
    .line 20
    invoke-direct {v0, p2}, Lcom/airbnb/epoxy/z;-><init>(Lcom/airbnb/epoxy/A;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/A;->K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final g(Lcom/airbnb/epoxy/u;Ljava/util/List;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    new-instance p2, Lcom/airbnb/epoxy/y;

    .line 4
    .line 5
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/A;->K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final h(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    instance-of v0, p1, Lcom/airbnb/epoxy/A;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance p1, Lcom/airbnb/epoxy/x;

    .line 8
    .line 9
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p2, p1}, Lcom/airbnb/epoxy/A;->K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    check-cast p1, Lcom/airbnb/epoxy/A;

    .line 17
    .line 18
    new-instance v0, Lcom/airbnb/epoxy/z;

    .line 19
    .line 20
    invoke-direct {v0, p1}, Lcom/airbnb/epoxy/z;-><init>(Lcom/airbnb/epoxy/A;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p2, v0}, Lcom/airbnb/epoxy/A;->K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 6
    .line 7
    iget-object p0, p0, Lcom/airbnb/epoxy/A;->k:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/util/ArrayList;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    add-int/2addr p0, v0

    .line 14
    return p0
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    new-instance v0, Lcom/airbnb/epoxy/x;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/A;->K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final j(Ljava/util/List;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    new-instance p1, Lcom/airbnb/epoxy/y;

    .line 4
    .line 5
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p2, p1}, Lcom/airbnb/epoxy/A;->K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final l()I
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "You should set a layout with layout(...) instead of using this."

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public m(III)I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/A;->k:Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Lcom/airbnb/epoxy/w;

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2, p3}, Lcom/airbnb/epoxy/w;->z(III)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public final bridge synthetic u(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/A;->L(Lcom/airbnb/epoxy/Y;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final v(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/Y;

    .line 2
    .line 3
    new-instance v0, Lcom/airbnb/epoxy/B;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/A;->K(Lcom/airbnb/epoxy/Y;Lcom/airbnb/epoxy/A$b;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final y()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/airbnb/epoxy/A;->l:Z

    .line 2
    .line 3
    return p0
.end method
