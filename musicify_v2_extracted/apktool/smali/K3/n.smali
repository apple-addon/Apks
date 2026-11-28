.class public final synthetic LK3/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LK3/n;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK3/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LK3/n;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LK3/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LK3/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LK3/n;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/library/fragments/G;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroidx/fragment/app/o;->isAdded()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    goto/16 :goto_2

    .line 19
    .line 20
    :cond_0
    check-cast v0, Landroid/util/Pair;

    .line 21
    .line 22
    iget-object p0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Ljava/util/List;

    .line 25
    .line 26
    iput-object p0, v1, Lcom/apple/android/music/library/fragments/G;->a:Ljava/util/List;

    .line 27
    .line 28
    new-instance p0, Ljava/util/ArrayList;

    .line 29
    .line 30
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v2, Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-direct {p0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Landroid/util/Pair;

    .line 60
    .line 61
    iget-object v3, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 62
    .line 63
    if-eqz v3, :cond_1

    .line 64
    .line 65
    iget-object v4, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v4, Lcom/apple/android/music/library/model/LibrarySections;

    .line 68
    .line 69
    check-cast v3, Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    invoke-virtual {v4, v3}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 76
    .line 77
    .line 78
    :cond_1
    iget-object v2, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v2, Lcom/apple/android/music/library/model/LibrarySections;

    .line 81
    .line 82
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 93
    .line 94
    .line 95
    iput-object v0, v1, Lcom/apple/android/music/library/fragments/G;->c:Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_3

    .line 106
    .line 107
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Lcom/apple/android/music/library/model/LibrarySections;

    .line 112
    .line 113
    iget-object v2, v1, Lcom/apple/android/music/library/fragments/G;->c:Ljava/util/ArrayList;

    .line 114
    .line 115
    new-instance v3, Lcom/apple/android/music/library/fragments/F;

    .line 116
    .line 117
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    invoke-virtual {v1, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibrarySections;->getIconResource()I

    .line 130
    .line 131
    .line 132
    move-result v6

    .line 133
    invoke-virtual {v5, v6}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    invoke-direct {v3, v4, v5, v0}, Lcom/apple/android/music/library/fragments/F;-><init>(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_3
    iget-object p0, v1, Lcom/apple/android/music/library/fragments/G;->c:Ljava/util/ArrayList;

    .line 145
    .line 146
    iput-object p0, v1, Lcom/apple/android/music/library/fragments/G;->c:Ljava/util/ArrayList;

    .line 147
    .line 148
    new-instance v0, Lf9/a;

    .line 149
    .line 150
    invoke-direct {v0, p0}, Lf9/a;-><init>(Ljava/util/List;)V

    .line 151
    .line 152
    .line 153
    iput-object v0, v1, Lcom/apple/android/music/library/fragments/G;->d:Lf9/a;

    .line 154
    .line 155
    new-instance p0, Lcom/apple/android/music/common/g;

    .line 156
    .line 157
    invoke-direct {p0}, Lcom/apple/android/music/common/g;-><init>()V

    .line 158
    .line 159
    .line 160
    iput-object p0, v1, Lcom/apple/android/music/library/fragments/G;->j:Lcom/apple/android/music/common/g;

    .line 161
    .line 162
    new-instance v0, Ljava/util/ArrayList;

    .line 163
    .line 164
    iget-object v2, v1, Lcom/apple/android/music/library/fragments/G;->d:Lf9/a;

    .line 165
    .line 166
    filled-new-array {v2}, [Lf9/a;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 175
    .line 176
    .line 177
    iput-object v0, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 178
    .line 179
    new-instance p0, Li9/c;

    .line 180
    .line 181
    invoke-direct {p0}, Li9/c;-><init>()V

    .line 182
    .line 183
    .line 184
    iget-object v0, v1, Lcom/apple/android/music/library/fragments/G;->j:Lcom/apple/android/music/common/g;

    .line 185
    .line 186
    iput-object v0, p0, Lcom/apple/android/music/common/x;->b:Lcom/apple/android/music/L1;

    .line 187
    .line 188
    new-instance v0, Ld9/d;

    .line 189
    .line 190
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    iget-object v3, v1, Lcom/apple/android/music/library/fragments/G;->j:Lcom/apple/android/music/common/g;

    .line 195
    .line 196
    invoke-direct {v0, v2, v3, p0}, Ld9/d;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/g;Lcom/apple/android/music/common/x;)V

    .line 197
    .line 198
    .line 199
    const/4 p0, 0x1

    .line 200
    invoke-virtual {v0, p0}, Ld9/d;->B(Z)V

    .line 201
    .line 202
    .line 203
    new-instance v2, Lq8/W2;

    .line 204
    .line 205
    invoke-direct {v2}, Lq8/W2;-><init>()V

    .line 206
    .line 207
    .line 208
    iput-object v2, v0, LZ6/d;->l:Lq8/w0;

    .line 209
    .line 210
    new-instance v2, Lh9/d;

    .line 211
    .line 212
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    iget-object v4, v1, Lcom/apple/android/music/library/fragments/G;->j:Lcom/apple/android/music/common/g;

    .line 217
    .line 218
    sget-object v5, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 219
    .line 220
    const/4 v6, 0x0

    .line 221
    invoke-direct {v2, v3, v4, v5, v6}, Lh9/d;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/g;Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0, v2}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 225
    .line 226
    .line 227
    iput-object v1, v0, Ld9/d;->t:Ld9/h;

    .line 228
    .line 229
    new-instance v2, Ld9/e;

    .line 230
    .line 231
    invoke-direct {v2, v0}, Ld9/e;-><init>(Ld9/g;)V

    .line 232
    .line 233
    .line 234
    new-instance v3, Landroidx/recyclerview/widget/p;

    .line 235
    .line 236
    invoke-direct {v3, v2}, Landroidx/recyclerview/widget/p;-><init>(Landroidx/recyclerview/widget/p$d;)V

    .line 237
    .line 238
    .line 239
    iput-object v3, v1, Lcom/apple/android/music/library/fragments/G;->h:Landroidx/recyclerview/widget/p;

    .line 240
    .line 241
    iget-object v2, v1, Lcom/apple/android/music/library/fragments/G;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 242
    .line 243
    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/p;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 244
    .line 245
    .line 246
    iget-object v2, v1, Lcom/apple/android/music/library/fragments/G;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 247
    .line 248
    new-instance v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 249
    .line 250
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 251
    .line 252
    .line 253
    invoke-direct {v3, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 257
    .line 258
    .line 259
    iget-object p0, v1, Lcom/apple/android/music/library/fragments/G;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 260
    .line 261
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 262
    .line 263
    .line 264
    :goto_2
    return-void

    .line 265
    :pswitch_0
    check-cast v0, Ljava/util/UUID;

    .line 266
    .line 267
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object p0

    .line 271
    const-string v0, "toString(...)"

    .line 272
    .line 273
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    check-cast v1, LN5/Z;

    .line 277
    .line 278
    invoke-static {v1, p0}, Landroidx/work/impl/utils/c;->a(LN5/Z;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    return-void

    .line 282
    :pswitch_1
    check-cast v1, LK3/q;

    .line 283
    .line 284
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 285
    .line 286
    .line 287
    sget p0, LC3/d0;->a:I

    .line 288
    .line 289
    iget-object p0, v1, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 290
    .line 291
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 292
    .line 293
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 294
    .line 295
    .line 296
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 297
    .line 298
    check-cast v0, LI3/e;

    .line 299
    .line 300
    invoke-interface {p0, v0}, LJ3/a;->g(LI3/e;)V

    .line 301
    .line 302
    .line 303
    return-void

    .line 304
    nop

    .line 305
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
