.class public final Lcom/apple/android/music/library/fragments/Y$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/Y;->loadData()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/c<",
        "Lcom/apple/android/medialibrary/results/l;",
        "Lcom/apple/android/medialibrary/results/l;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/Y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/Y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/Y$a;->a:Lcom/apple/android/music/library/fragments/Y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/medialibrary/results/l;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/Y$a;->a:Lcom/apple/android/music/library/fragments/Y;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/Y;->Q:Z

    .line 9
    .line 10
    filled-new-array {p1, p2}, [Lcom/apple/android/medialibrary/results/l;

    .line 11
    .line 12
    .line 13
    move-result-object v6

    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_6

    .line 19
    .line 20
    new-instance v1, Lcom/apple/android/music/library/fragments/Z;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/Y;->w1()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-direct {v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->Y:Lcom/apple/android/music/library/fragments/Z;

    .line 33
    .line 34
    new-instance v7, Li9/a;

    .line 35
    .line 36
    invoke-direct {v7}, Lcom/apple/android/music/common/x;-><init>()V

    .line 37
    .line 38
    .line 39
    const v1, 0x7f0d03b8

    .line 40
    .line 41
    .line 42
    iput v1, v7, Li9/a;->c:I

    .line 43
    .line 44
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    move-object v8, v1

    .line 51
    check-cast v8, LZ6/d;

    .line 52
    .line 53
    const v9, 0x7f1408ff

    .line 54
    .line 55
    .line 56
    if-nez v8, :cond_5

    .line 57
    .line 58
    new-instance v1, Lf9/c;

    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const/4 v4, 0x0

    .line 65
    const/16 v5, 0x21

    .line 66
    .line 67
    const/4 v3, 0x0

    .line 68
    invoke-direct/range {v1 .. v6}, Lf9/c;-><init>(Landroid/content/Context;ZLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V

    .line 69
    .line 70
    .line 71
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->T:Lf9/c;

    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const/4 v2, 0x0

    .line 78
    if-eqz v1, :cond_2

    .line 79
    .line 80
    new-instance v1, LZ6/d;

    .line 81
    .line 82
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/Y;->T:Lf9/c;

    .line 87
    .line 88
    invoke-direct {v1, v3, v4, v7, v2}, LZ6/d;-><init>(Landroid/content/Context;LZ6/f;Lcom/apple/android/music/common/x;Lcom/apple/android/music/common/views/l0;)V

    .line 89
    .line 90
    .line 91
    move v2, v0

    .line 92
    :goto_0
    const/4 v3, 0x2

    .line 93
    if-ge v2, v3, :cond_0

    .line 94
    .line 95
    aget-object v3, v6, v2

    .line 96
    .line 97
    new-instance v4, Lcom/apple/android/music/medialibrary/a;

    .line 98
    .line 99
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, v4}, Lcom/apple/android/medialibrary/results/l;->addObserver(LZ6/f$a;)V

    .line 103
    .line 104
    .line 105
    add-int/lit8 v2, v2, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_0
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 109
    .line 110
    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 111
    .line 112
    .line 113
    iget v2, p0, Lcom/apple/android/music/library/fragments/Y;->V:I

    .line 114
    .line 115
    if-lez v2, :cond_1

    .line 116
    .line 117
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 118
    .line 119
    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 120
    .line 121
    .line 122
    :cond_1
    move-object v8, v1

    .line 123
    goto :goto_1

    .line 124
    :cond_2
    move-object v8, v2

    .line 125
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->Y:Lcom/apple/android/music/library/fragments/Z;

    .line 126
    .line 127
    new-instance v2, Lcom/apple/android/music/library/fragments/a0;

    .line 128
    .line 129
    invoke-direct {v2, p0}, Lcom/apple/android/music/library/fragments/a0;-><init>(Lcom/apple/android/music/library/fragments/Y;)V

    .line 130
    .line 131
    .line 132
    iput-object v2, v1, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 133
    .line 134
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 135
    .line 136
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/Y;->Y:Lcom/apple/android/music/library/fragments/Z;

    .line 137
    .line 138
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 139
    .line 140
    .line 141
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 142
    .line 143
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getItemDecorationCount()I

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    if-eqz v1, :cond_3

    .line 148
    .line 149
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 150
    .line 151
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->j0()V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 156
    .line 157
    new-instance v2, Lcom/apple/android/music/common/F0;

    .line 158
    .line 159
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    invoke-static {v4}, Lcom/apple/android/music/utils/f1;->e(Landroid/content/Context;)I

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    invoke-direct {v2, v3, v4}, Lcom/apple/android/music/common/F0;-><init>(Landroid/content/Context;I)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0, v9}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    new-instance v2, Lcom/apple/android/music/library/fragments/b0;

    .line 182
    .line 183
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/Y;->T:Lf9/c;

    .line 188
    .line 189
    invoke-direct {v2, p0, v3, v4, v1}, Lcom/apple/android/music/library/fragments/b0;-><init>(Lcom/apple/android/music/library/fragments/Y;Landroid/content/Context;Lf9/b;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    iput-object v2, p0, Lcom/apple/android/music/library/fragments/Y;->U:Lcom/apple/android/music/library/fragments/b0;

    .line 193
    .line 194
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    const-string v2, "intent_key_add_item_to_playlist"

    .line 199
    .line 200
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-eqz v1, :cond_4

    .line 205
    .line 206
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->U:Lcom/apple/android/music/library/fragments/b0;

    .line 207
    .line 208
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    invoke-virtual {v3, v2}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 221
    .line 222
    iput-object v2, v1, Lcom/apple/android/music/common/r;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 223
    .line 224
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->U:Lcom/apple/android/music/library/fragments/b0;

    .line 225
    .line 226
    invoke-virtual {v8, v1}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 227
    .line 228
    .line 229
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 230
    .line 231
    invoke-virtual {v1, v8}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 232
    .line 233
    .line 234
    goto :goto_3

    .line 235
    :cond_5
    new-instance v1, Lf9/c;

    .line 236
    .line 237
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    const/16 v5, 0x21

    .line 242
    .line 243
    const/4 v3, 0x0

    .line 244
    const/4 v4, 0x0

    .line 245
    invoke-direct/range {v1 .. v6}, Lf9/c;-><init>(Landroid/content/Context;ZLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V

    .line 246
    .line 247
    .line 248
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->T:Lf9/c;

    .line 249
    .line 250
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/Y;->U:Lcom/apple/android/music/library/fragments/b0;

    .line 251
    .line 252
    invoke-virtual {v2, v1}, Lh9/c;->A0(Lf9/b;)V

    .line 253
    .line 254
    .line 255
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->T:Lf9/c;

    .line 256
    .line 257
    invoke-virtual {v8, v1}, LZ6/d;->A(LZ6/f;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v8}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 261
    .line 262
    .line 263
    :goto_3
    iget-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 264
    .line 265
    iput-object v1, v8, LZ6/d;->m:LN8/d;

    .line 266
    .line 267
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->U:Lcom/apple/android/music/library/fragments/b0;

    .line 268
    .line 269
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    iput-boolean v2, v1, Lh9/c;->Z:Z

    .line 274
    .line 275
    invoke-virtual {p0, v9}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    new-instance v2, Lcom/apple/android/music/library/fragments/b0;

    .line 280
    .line 281
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/Y;->T:Lf9/c;

    .line 286
    .line 287
    invoke-direct {v2, p0, v3, v4, v1}, Lcom/apple/android/music/library/fragments/b0;-><init>(Lcom/apple/android/music/library/fragments/Y;Landroid/content/Context;Lf9/b;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v8, v2}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 291
    .line 292
    .line 293
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    if-nez v1, :cond_8

    .line 298
    .line 299
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    if-nez v1, :cond_8

    .line 304
    .line 305
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 306
    .line 307
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 311
    .line 312
    .line 313
    move-result v0

    .line 314
    const v1, 0x7f0a0371

    .line 315
    .line 316
    .line 317
    const v2, 0x7f0a0373

    .line 318
    .line 319
    .line 320
    if-eqz v0, :cond_7

    .line 321
    .line 322
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 323
    .line 324
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 329
    .line 330
    const v2, 0x7f140496

    .line 331
    .line 332
    .line 333
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 338
    .line 339
    .line 340
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 341
    .line 342
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 347
    .line 348
    const v1, 0x7f140495

    .line 349
    .line 350
    .line 351
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 356
    .line 357
    .line 358
    goto :goto_4

    .line 359
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 360
    .line 361
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 366
    .line 367
    const v2, 0x7f14049b

    .line 368
    .line 369
    .line 370
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v2

    .line 374
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 375
    .line 376
    .line 377
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 378
    .line 379
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 384
    .line 385
    const v1, 0x7f140499

    .line 386
    .line 387
    .line 388
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 393
    .line 394
    .line 395
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 396
    .line 397
    .line 398
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 399
    .line 400
    .line 401
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->v1()V

    .line 402
    .line 403
    .line 404
    goto :goto_5

    .line 405
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 406
    .line 407
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 408
    .line 409
    .line 410
    move-result p1

    .line 411
    const/16 p2, 0x8

    .line 412
    .line 413
    if-eq p1, p2, :cond_9

    .line 414
    .line 415
    iget-object p1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 416
    .line 417
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 418
    .line 419
    .line 420
    :cond_9
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 421
    .line 422
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 423
    .line 424
    .line 425
    move-result p1

    .line 426
    if-eqz p1, :cond_a

    .line 427
    .line 428
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 429
    .line 430
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 431
    .line 432
    .line 433
    :cond_a
    :goto_5
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 434
    .line 435
    return-object p0
.end method
