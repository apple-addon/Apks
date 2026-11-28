.class public final synthetic Lcom/apple/android/music/radio2/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/radio2/v;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/radio2/v;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/radio2/v;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/radio2/v;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->p0:I

    .line 11
    .line 12
    const-string p0, "viewModelResult"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 18
    .line 19
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 20
    .line 21
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 25
    .line 26
    iget-object v1, v0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 37
    .line 38
    if-nez p0, :cond_1

    .line 39
    .line 40
    const/4 p0, -0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    sget-object v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$b;->a:[I

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    aget p0, v1, p0

    .line 49
    .line 50
    :goto_0
    const/4 v1, 0x1

    .line 51
    if-eq p0, v1, :cond_2b

    .line 52
    .line 53
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 54
    .line 55
    const/4 v2, 0x2

    .line 56
    const/4 v3, 0x0

    .line 57
    if-eq p0, v2, :cond_26

    .line 58
    .line 59
    const/4 v2, 0x3

    .line 60
    if-eq p0, v2, :cond_3

    .line 61
    .line 62
    const/4 p1, 0x4

    .line 63
    if-eq p0, p1, :cond_2

    .line 64
    .line 65
    goto/16 :goto_d

    .line 66
    .line 67
    :cond_2
    invoke-virtual {v0}, LDa/a;->C1()V

    .line 68
    .line 69
    .line 70
    goto/16 :goto_d

    .line 71
    .line 72
    :cond_3
    invoke-virtual {v0}, LDa/a;->C1()V

    .line 73
    .line 74
    .line 75
    check-cast p1, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;

    .line 76
    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    iget-object p0, p1, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;->a:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;

    .line 80
    .line 81
    if-eqz p0, :cond_4

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSearchResultsResponse()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    goto :goto_1

    .line 88
    :cond_4
    move-object p0, v3

    .line 89
    :goto_1
    invoke-virtual {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->J1(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    const/4 v2, 0x0

    .line 94
    if-nez p0, :cond_1b

    .line 95
    .line 96
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 97
    .line 98
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 102
    .line 103
    sget-object v4, Lz9/f;->PLAYLISTS:Lz9/f;

    .line 104
    .line 105
    if-ne p0, v4, :cond_f

    .line 106
    .line 107
    if-eqz p1, :cond_5

    .line 108
    .line 109
    iget-object p0, p1, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;->a:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;

    .line 110
    .line 111
    if-eqz p0, :cond_5

    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSharedPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-eqz p0, :cond_5

    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    goto :goto_2

    .line 124
    :cond_5
    move-object p0, v3

    .line 125
    :goto_2
    check-cast p0, Ljava/util/Collection;

    .line 126
    .line 127
    if-eqz p0, :cond_e

    .line 128
    .line 129
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    if-eqz p0, :cond_6

    .line 134
    .line 135
    goto :goto_5

    .line 136
    :cond_6
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 137
    .line 138
    if-eqz p0, :cond_7

    .line 139
    .line 140
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->hasResults()Z

    .line 141
    .line 142
    .line 143
    move-result p0

    .line 144
    if-ne p0, v1, :cond_7

    .line 145
    .line 146
    goto/16 :goto_d

    .line 147
    .line 148
    :cond_7
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 149
    .line 150
    if-eqz p0, :cond_8

    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isSocialItemsAdded()Z

    .line 153
    .line 154
    .line 155
    move-result p0

    .line 156
    if-ne p0, v1, :cond_8

    .line 157
    .line 158
    goto/16 :goto_d

    .line 159
    .line 160
    :cond_8
    sget-object p0, LDa/a$a;->STORE:LDa/a$a;

    .line 161
    .line 162
    invoke-virtual {v0, p0}, LDa/a;->E1(LDa/a$a;)V

    .line 163
    .line 164
    .line 165
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 166
    .line 167
    if-eqz p0, :cond_9

    .line 168
    .line 169
    invoke-virtual {p0, v2}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->setFirstLoad(Z)V

    .line 170
    .line 171
    .line 172
    :cond_9
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    if-eqz p0, :cond_a

    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSearchResultsPageLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    if-eqz p0, :cond_a

    .line 183
    .line 184
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 189
    .line 190
    goto :goto_3

    .line 191
    :cond_a
    move-object p0, v3

    .line 192
    :goto_3
    if-eqz p0, :cond_b

    .line 193
    .line 194
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;

    .line 197
    .line 198
    if-eqz p0, :cond_b

    .line 199
    .line 200
    iget-object p0, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;->a:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;

    .line 201
    .line 202
    goto :goto_4

    .line 203
    :cond_b
    move-object p0, v3

    .line 204
    :goto_4
    if-eqz p0, :cond_c

    .line 205
    .line 206
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSharedPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    :cond_c
    if-eqz v3, :cond_d

    .line 211
    .line 212
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    if-eqz p0, :cond_d

    .line 217
    .line 218
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 219
    .line 220
    .line 221
    :cond_d
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 225
    .line 226
    if-eqz p0, :cond_2c

    .line 227
    .line 228
    invoke-virtual {p0, v3}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->addSocialItems(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 229
    .line 230
    .line 231
    goto/16 :goto_d

    .line 232
    .line 233
    :cond_e
    :goto_5
    sget-object p0, LDa/a$a;->STORE:LDa/a$a;

    .line 234
    .line 235
    invoke-virtual {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->F1(LDa/a$a;)V

    .line 236
    .line 237
    .line 238
    goto/16 :goto_d

    .line 239
    .line 240
    :cond_f
    sget-object v4, Lz9/f;->TOP_RESULTS:Lz9/f;

    .line 241
    .line 242
    if-ne p0, v4, :cond_1a

    .line 243
    .line 244
    if-eqz p1, :cond_10

    .line 245
    .line 246
    iget-object p0, p1, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;->a:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;

    .line 247
    .line 248
    if-eqz p0, :cond_10

    .line 249
    .line 250
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSharedTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    if-eqz p0, :cond_10

    .line 255
    .line 256
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    goto :goto_6

    .line 261
    :cond_10
    move-object p0, v3

    .line 262
    :goto_6
    check-cast p0, Ljava/util/Collection;

    .line 263
    .line 264
    if-eqz p0, :cond_19

    .line 265
    .line 266
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 267
    .line 268
    .line 269
    move-result p0

    .line 270
    if-eqz p0, :cond_11

    .line 271
    .line 272
    goto :goto_9

    .line 273
    :cond_11
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 274
    .line 275
    if-eqz p0, :cond_12

    .line 276
    .line 277
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->hasResults()Z

    .line 278
    .line 279
    .line 280
    move-result p0

    .line 281
    if-ne p0, v1, :cond_12

    .line 282
    .line 283
    goto/16 :goto_d

    .line 284
    .line 285
    :cond_12
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 286
    .line 287
    if-eqz p0, :cond_13

    .line 288
    .line 289
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isSocialItemsAdded()Z

    .line 290
    .line 291
    .line 292
    move-result p0

    .line 293
    if-ne p0, v1, :cond_13

    .line 294
    .line 295
    goto/16 :goto_d

    .line 296
    .line 297
    :cond_13
    sget-object p0, LDa/a$a;->STORE:LDa/a$a;

    .line 298
    .line 299
    invoke-virtual {v0, p0}, LDa/a;->E1(LDa/a$a;)V

    .line 300
    .line 301
    .line 302
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 303
    .line 304
    if-eqz p0, :cond_14

    .line 305
    .line 306
    invoke-virtual {p0, v2}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->setFirstLoad(Z)V

    .line 307
    .line 308
    .line 309
    :cond_14
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    if-eqz p0, :cond_15

    .line 314
    .line 315
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSearchResultsPageLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 316
    .line 317
    .line 318
    move-result-object p0

    .line 319
    if-eqz p0, :cond_15

    .line 320
    .line 321
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 326
    .line 327
    goto :goto_7

    .line 328
    :cond_15
    move-object p0, v3

    .line 329
    :goto_7
    if-eqz p0, :cond_16

    .line 330
    .line 331
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 332
    .line 333
    check-cast p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;

    .line 334
    .line 335
    if-eqz p0, :cond_16

    .line 336
    .line 337
    iget-object p0, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;->a:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;

    .line 338
    .line 339
    goto :goto_8

    .line 340
    :cond_16
    move-object p0, v3

    .line 341
    :goto_8
    if-eqz p0, :cond_17

    .line 342
    .line 343
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSharedTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    :cond_17
    if-eqz v3, :cond_18

    .line 348
    .line 349
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 350
    .line 351
    .line 352
    move-result-object p0

    .line 353
    if-eqz p0, :cond_18

    .line 354
    .line 355
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 356
    .line 357
    .line 358
    :cond_18
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 362
    .line 363
    if-eqz p0, :cond_2c

    .line 364
    .line 365
    invoke-virtual {p0, v3}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->addSocialItems(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 366
    .line 367
    .line 368
    goto/16 :goto_d

    .line 369
    .line 370
    :cond_19
    :goto_9
    sget-object p0, LDa/a$a;->STORE:LDa/a$a;

    .line 371
    .line 372
    invoke-virtual {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->F1(LDa/a$a;)V

    .line 373
    .line 374
    .line 375
    goto/16 :goto_d

    .line 376
    .line 377
    :cond_1a
    sget-object p0, LDa/a$a;->STORE:LDa/a$a;

    .line 378
    .line 379
    invoke-virtual {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->F1(LDa/a$a;)V

    .line 380
    .line 381
    .line 382
    goto/16 :goto_d

    .line 383
    .line 384
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    check-cast p1, Ljava/util/Collection;

    .line 389
    .line 390
    if-eqz p1, :cond_25

    .line 391
    .line 392
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 393
    .line 394
    .line 395
    move-result p1

    .line 396
    if-eqz p1, :cond_1c

    .line 397
    .line 398
    goto/16 :goto_b

    .line 399
    .line 400
    :cond_1c
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 401
    .line 402
    .line 403
    move-result-object p1

    .line 404
    if-eqz p1, :cond_1d

    .line 405
    .line 406
    invoke-virtual {p1}, Lcom/apple/android/music/search/Search2ViewModel;->getLastHintSearchTerm()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    :cond_1d
    iput-object v3, v0, LDa/a;->V:Ljava/lang/String;

    .line 411
    .line 412
    iget-object p1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 413
    .line 414
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v3

    .line 418
    if-eqz v3, :cond_1e

    .line 419
    .line 420
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 421
    .line 422
    .line 423
    :cond_1e
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    sget-object p1, LDa/a$a;->STORE:LDa/a$a;

    .line 427
    .line 428
    invoke-virtual {v0, p1}, LDa/a;->E1(LDa/a$a;)V

    .line 429
    .line 430
    .line 431
    iget-object p1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 432
    .line 433
    if-eqz p1, :cond_1f

    .line 434
    .line 435
    invoke-virtual {p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isFirstLoad()Z

    .line 436
    .line 437
    .line 438
    :cond_1f
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 439
    .line 440
    .line 441
    move-result-object p1

    .line 442
    if-eqz p1, :cond_20

    .line 443
    .line 444
    iget-object v3, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 445
    .line 446
    invoke-virtual {p1, v3}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->isSearchSectionFetched(Lz9/f;)Z

    .line 447
    .line 448
    .line 449
    move-result p1

    .line 450
    if-ne p1, v1, :cond_20

    .line 451
    .line 452
    goto :goto_a

    .line 453
    :cond_20
    iget-boolean p1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->j0:Z

    .line 454
    .line 455
    if-eqz p1, :cond_24

    .line 456
    .line 457
    :goto_a
    iget-object p1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 458
    .line 459
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    iget-object p1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 463
    .line 464
    if-eqz p1, :cond_21

    .line 465
    .line 466
    iget-object v1, v0, LDa/a;->V:Ljava/lang/String;

    .line 467
    .line 468
    invoke-virtual {p1, v1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->setCurrentSearchingTerm(Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    :cond_21
    iget-object p1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 472
    .line 473
    if-eqz p1, :cond_22

    .line 474
    .line 475
    new-instance v1, Lcom/apple/android/music/search/fragments/viewpager/f;

    .line 476
    .line 477
    invoke-direct {v1, v0}, Lcom/apple/android/music/search/fragments/viewpager/f;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {p1, v1}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 481
    .line 482
    .line 483
    :cond_22
    iget-object p1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 484
    .line 485
    if-eqz p1, :cond_23

    .line 486
    .line 487
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 488
    .line 489
    invoke-virtual {p1, p0, v1}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 490
    .line 491
    .line 492
    :cond_23
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 493
    .line 494
    if-eqz p0, :cond_2c

    .line 495
    .line 496
    invoke-virtual {p0, v2}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->setFirstLoad(Z)V

    .line 497
    .line 498
    .line 499
    goto :goto_d

    .line 500
    :cond_24
    iget-object p1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 501
    .line 502
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 506
    .line 507
    .line 508
    move-result-object p1

    .line 509
    if-eqz p1, :cond_2c

    .line 510
    .line 511
    iget-object v0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 512
    .line 513
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->fetchEntities(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lz9/f;)V

    .line 514
    .line 515
    .line 516
    goto :goto_d

    .line 517
    :cond_25
    :goto_b
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 518
    .line 519
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    sget-object p0, LDa/a$a;->STORE:LDa/a$a;

    .line 523
    .line 524
    invoke-virtual {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->F1(LDa/a$a;)V

    .line 525
    .line 526
    .line 527
    goto :goto_d

    .line 528
    :cond_26
    check-cast p1, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;

    .line 529
    .line 530
    if-eqz p1, :cond_27

    .line 531
    .line 532
    iget-object p0, p1, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;->a:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;

    .line 533
    .line 534
    if-eqz p0, :cond_27

    .line 535
    .line 536
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSearchResultsResponse()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 537
    .line 538
    .line 539
    move-result-object v3

    .line 540
    :cond_27
    invoke-virtual {v0, v3}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->J1(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 541
    .line 542
    .line 543
    move-result-object p0

    .line 544
    if-nez p0, :cond_28

    .line 545
    .line 546
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 547
    .line 548
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    goto :goto_d

    .line 552
    :cond_28
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 553
    .line 554
    .line 555
    move-result-object p1

    .line 556
    check-cast p1, Ljava/util/Collection;

    .line 557
    .line 558
    if-eqz p1, :cond_2a

    .line 559
    .line 560
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 561
    .line 562
    .line 563
    move-result p1

    .line 564
    if-eqz p1, :cond_29

    .line 565
    .line 566
    goto :goto_c

    .line 567
    :cond_29
    iget-object p1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 568
    .line 569
    if-eqz p1, :cond_2c

    .line 570
    .line 571
    sget-object v0, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    .line 572
    .line 573
    invoke-virtual {p1, p0, v0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 574
    .line 575
    .line 576
    goto :goto_d

    .line 577
    :cond_2a
    :goto_c
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 578
    .line 579
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    goto :goto_d

    .line 583
    :cond_2b
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 584
    .line 585
    if-eqz p0, :cond_2c

    .line 586
    .line 587
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->isFirstLoad()Z

    .line 588
    .line 589
    .line 590
    move-result p0

    .line 591
    if-ne p0, v1, :cond_2c

    .line 592
    .line 593
    sget-object p0, LDa/a$a;->STORE:LDa/a$a;

    .line 594
    .line 595
    invoke-virtual {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->H1(LDa/a$a;)V

    .line 596
    .line 597
    .line 598
    :cond_2c
    :goto_d
    return-void

    .line 599
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/radio2/w;

    .line 600
    .line 601
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 602
    .line 603
    invoke-static {v0, p1}, Lcom/apple/android/music/radio2/w;->w1(Lcom/apple/android/music/radio2/w;Lcom/apple/android/music/common/T0;)V

    .line 604
    .line 605
    .line 606
    return-void

    .line 607
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
