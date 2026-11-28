.class public final Lcom/apple/android/music/library/fragments/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/fragments/LibraryPinsFragment;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "I",
            "Lz0/t0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/O;->a:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/O;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/library/fragments/O;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library/fragments/O;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    sget v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/O;->d:Lz0/t0;

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/List;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/O;->a:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->isEditMode()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    goto/16 :goto_8

    .line 24
    .line 25
    :cond_0
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    goto/16 :goto_8

    .line 32
    .line 33
    :cond_1
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v2}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v2}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    sget-object v4, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 46
    .line 47
    invoke-virtual {v2, v4}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_2

    .line 52
    .line 53
    goto/16 :goto_8

    .line 54
    .line 55
    :cond_2
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/O;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    iget p0, p0, Lcom/apple/android/music/library/fragments/O;->c:I

    .line 62
    .line 63
    const/4 v5, 0x3

    .line 64
    const/4 v6, 0x0

    .line 65
    const/4 v7, 0x1

    .line 66
    const/4 v8, 0x0

    .line 67
    if-eq v4, v7, :cond_12

    .line 68
    .line 69
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    const/16 v9, 0x24

    .line 74
    .line 75
    if-eq v4, v9, :cond_12

    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    const/4 v9, 0x2

    .line 82
    if-ne v4, v9, :cond_3

    .line 83
    .line 84
    goto/16 :goto_5

    .line 85
    .line 86
    :cond_3
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    if-eqz v4, :cond_4

    .line 91
    .line 92
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    goto :goto_0

    .line 101
    :cond_4
    move-object v4, v8

    .line 102
    :goto_0
    const-string v10, "library / pins"

    .line 103
    .line 104
    if-nez v4, :cond_5

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_5
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 108
    .line 109
    .line 110
    move-result v11

    .line 111
    if-ne v11, v7, :cond_8

    .line 112
    .line 113
    invoke-virtual {v2, v8, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    if-nez v5, :cond_6

    .line 122
    .line 123
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->B1()V

    .line 124
    .line 125
    .line 126
    goto/16 :goto_8

    .line 127
    .line 128
    :cond_6
    instance-of v5, v4, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 129
    .line 130
    if-eqz v5, :cond_7

    .line 131
    .line 132
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-static {v4, v6, v3, v1}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->h(Lcom/apple/android/music/model/CollectionItemView;ZLandroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_7
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->c(Lcom/apple/android/music/library/model/LibraryState;)LF9/a;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    sget v5, Lcom/apple/android/music/library3/librarypin/l;->a:F

    .line 157
    .line 158
    invoke-static {v4, v1, v3, v7, v10}, Lcom/apple/android/music/player/L0;->N(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V

    .line 159
    .line 160
    .line 161
    :goto_1
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->pin:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 162
    .line 163
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 164
    .line 165
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    invoke-static {v2, p0, v0}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/List;)Ljava/util/ArrayList;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 174
    .line 175
    .line 176
    move-result p0

    .line 177
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 178
    .line 179
    .line 180
    move-result-object v9

    .line 181
    const-string v11, "contextualAction"

    .line 182
    .line 183
    const/4 v7, 0x0

    .line 184
    const/4 v10, 0x0

    .line 185
    invoke-static/range {v3 .. v11}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    goto/16 :goto_8

    .line 189
    .line 190
    :cond_8
    :goto_2
    if-nez v4, :cond_9

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_9
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 194
    .line 195
    .line 196
    move-result v11

    .line 197
    if-ne v11, v9, :cond_c

    .line 198
    .line 199
    invoke-virtual {v2, v8, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    if-nez v5, :cond_a

    .line 208
    .line 209
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->B1()V

    .line 210
    .line 211
    .line 212
    goto/16 :goto_8

    .line 213
    .line 214
    :cond_a
    instance-of v5, v4, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 215
    .line 216
    if-eqz v5, :cond_b

    .line 217
    .line 218
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-static {v4, v7, v3, v1}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->h(Lcom/apple/android/music/model/CollectionItemView;ZLandroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 227
    .line 228
    .line 229
    goto :goto_3

    .line 230
    :cond_b
    invoke-virtual {v2, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->c(Lcom/apple/android/music/library/model/LibraryState;)LF9/a;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    sget v5, Lcom/apple/android/music/library3/librarypin/l;->a:F

    .line 247
    .line 248
    invoke-static {v4, v1, v3, v7, v10}, Lcom/apple/android/music/player/L0;->K(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V

    .line 249
    .line 250
    .line 251
    :goto_3
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->pin:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 252
    .line 253
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 254
    .line 255
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v6

    .line 259
    invoke-static {v2, p0, v0}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/List;)Ljava/util/ArrayList;

    .line 260
    .line 261
    .line 262
    move-result-object v8

    .line 263
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 264
    .line 265
    .line 266
    move-result p0

    .line 267
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 268
    .line 269
    .line 270
    move-result-object v9

    .line 271
    const-string v11, "contextualAction"

    .line 272
    .line 273
    const/4 v7, 0x0

    .line 274
    const/4 v10, 0x0

    .line 275
    invoke-static/range {v3 .. v11}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    goto/16 :goto_8

    .line 279
    .line 280
    :cond_c
    :goto_4
    if-nez v4, :cond_d

    .line 281
    .line 282
    goto/16 :goto_8

    .line 283
    .line 284
    :cond_d
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 285
    .line 286
    .line 287
    move-result v4

    .line 288
    if-ne v4, v5, :cond_18

    .line 289
    .line 290
    iget-object v4, v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->y:Lh9/a;

    .line 291
    .line 292
    if-eqz v4, :cond_e

    .line 293
    .line 294
    invoke-virtual {v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 295
    .line 296
    .line 297
    move-result v5

    .line 298
    iput-boolean v5, v4, Lh9/c;->W:Z

    .line 299
    .line 300
    :cond_e
    iget-object v4, v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->y:Lh9/a;

    .line 301
    .line 302
    if-eqz v4, :cond_f

    .line 303
    .line 304
    invoke-virtual {v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 305
    .line 306
    .line 307
    move-result v5

    .line 308
    iput-boolean v5, v4, Lh9/c;->Z:Z

    .line 309
    .line 310
    :cond_f
    iget-object v4, v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->y:Lh9/a;

    .line 311
    .line 312
    if-eqz v4, :cond_10

    .line 313
    .line 314
    sget-object v5, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 315
    .line 316
    iput-object v5, v4, Lh9/c;->b0:Lcom/apple/android/music/library/model/LibrarySections;

    .line 317
    .line 318
    :cond_10
    if-eqz v4, :cond_11

    .line 319
    .line 320
    invoke-static {v2, v8, v7, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 321
    .line 322
    .line 323
    move-result-object v5

    .line 324
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireView()Landroid/view/View;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-virtual {v4, v5, v1, v6, v8}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 329
    .line 330
    .line 331
    :cond_11
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->pin:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 332
    .line 333
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 334
    .line 335
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v6

    .line 339
    invoke-static {v2, p0, v0}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/List;)Ljava/util/ArrayList;

    .line 340
    .line 341
    .line 342
    move-result-object v8

    .line 343
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 344
    .line 345
    .line 346
    move-result p0

    .line 347
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 348
    .line 349
    .line 350
    move-result-object v9

    .line 351
    const-string v11, "contextualAction"

    .line 352
    .line 353
    const/4 v7, 0x0

    .line 354
    const/4 v10, 0x0

    .line 355
    invoke-static/range {v3 .. v11}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    goto :goto_8

    .line 359
    :cond_12
    :goto_5
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 360
    .line 361
    .line 362
    move-result-object v4

    .line 363
    if-eqz v4, :cond_13

    .line 364
    .line 365
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 366
    .line 367
    .line 368
    move-result v4

    .line 369
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 370
    .line 371
    .line 372
    move-result-object v4

    .line 373
    goto :goto_6

    .line 374
    :cond_13
    move-object v4, v8

    .line 375
    :goto_6
    if-nez v4, :cond_14

    .line 376
    .line 377
    goto :goto_7

    .line 378
    :cond_14
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 379
    .line 380
    .line 381
    move-result v9

    .line 382
    if-ne v9, v7, :cond_16

    .line 383
    .line 384
    iget-object v4, v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->x:Lcom/apple/android/music/library/fragments/U;

    .line 385
    .line 386
    if-eqz v4, :cond_15

    .line 387
    .line 388
    invoke-static {v2, v8, v7, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 389
    .line 390
    .line 391
    move-result-object v5

    .line 392
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireView()Landroid/view/View;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    invoke-virtual {v4, v5, v1, v6, v8}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 397
    .line 398
    .line 399
    :cond_15
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->pin:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 400
    .line 401
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 402
    .line 403
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v6

    .line 407
    invoke-static {v2, p0, v0}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/List;)Ljava/util/ArrayList;

    .line 408
    .line 409
    .line 410
    move-result-object v8

    .line 411
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 412
    .line 413
    .line 414
    move-result p0

    .line 415
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 416
    .line 417
    .line 418
    move-result-object v9

    .line 419
    const-string v11, "contextualAction"

    .line 420
    .line 421
    const/4 v7, 0x0

    .line 422
    const/4 v10, 0x0

    .line 423
    invoke-static/range {v3 .. v11}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    goto :goto_8

    .line 427
    :cond_16
    :goto_7
    if-nez v4, :cond_17

    .line 428
    .line 429
    goto :goto_8

    .line 430
    :cond_17
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 431
    .line 432
    .line 433
    move-result v4

    .line 434
    if-ne v4, v5, :cond_18

    .line 435
    .line 436
    iget-object v1, v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->x:Lcom/apple/android/music/library/fragments/U;

    .line 437
    .line 438
    invoke-static {v2, v1, v3, p0, v0}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;Landroid/content/Context;ILjava/util/List;)V

    .line 439
    .line 440
    .line 441
    :cond_18
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 442
    .line 443
    return-object p0
.end method
