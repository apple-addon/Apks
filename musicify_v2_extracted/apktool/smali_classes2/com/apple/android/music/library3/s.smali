.class public final Lcom/apple/android/music/library3/s;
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
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic d:I

.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLcom/apple/android/music/library3/LibraryComposeContentFragment;ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Z",
            "Lcom/apple/android/music/library3/LibraryComposeContentFragment;",
            "I",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/s;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/library3/s;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/s;->c:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/library3/s;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library3/s;->e:Ljava/util/List;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    .line 1
    sget v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library3/s;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-boolean v1, p0, Lcom/apple/android/music/library3/s;->b:Z

    .line 24
    .line 25
    if-nez v1, :cond_16

    .line 26
    .line 27
    sget v1, Lcom/apple/android/music/library3/librarypin/l;->a:F

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/library3/s;->c:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 30
    .line 31
    const-string v2, "library / pins"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    sget-object v4, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_PINS:Lcom/apple/android/music/library/model/LibraryState;

    .line 41
    .line 42
    if-ne v3, v4, :cond_1

    .line 43
    .line 44
    goto/16 :goto_8

    .line 45
    .line 46
    :cond_1
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    const-string v3, "requireContext(...)"

    .line 51
    .line 52
    invoke-static {v5, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const/4 v3, 0x1

    .line 56
    invoke-virtual {v1, v3}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->z1(Z)Lcom/apple/android/music/common/t0;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    iget-object v7, p0, Lcom/apple/android/music/library3/s;->e:Ljava/util/List;

    .line 65
    .line 66
    const/4 v8, 0x0

    .line 67
    const/4 v9, 0x0

    .line 68
    iget p0, p0, Lcom/apple/android/music/library3/s;->d:I

    .line 69
    .line 70
    const/4 v10, 0x3

    .line 71
    if-eq v6, v3, :cond_2

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    const/16 v11, 0x24

    .line 78
    .line 79
    if-eq v6, v11, :cond_2

    .line 80
    .line 81
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    const/4 v11, 0x2

    .line 86
    if-ne v6, v11, :cond_3

    .line 87
    .line 88
    :cond_2
    move-object v12, v7

    .line 89
    goto/16 :goto_5

    .line 90
    .line 91
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    if-eqz v4, :cond_4

    .line 96
    .line 97
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    goto :goto_0

    .line 106
    :cond_4
    move-object v4, v9

    .line 107
    :goto_0
    if-nez v4, :cond_6

    .line 108
    .line 109
    :cond_5
    move-object v12, v7

    .line 110
    goto :goto_2

    .line 111
    :cond_6
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    if-ne v6, v3, :cond_5

    .line 116
    .line 117
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-nez v4, :cond_7

    .line 122
    .line 123
    invoke-virtual {v1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->D1()V

    .line 124
    .line 125
    .line 126
    goto/16 :goto_8

    .line 127
    .line 128
    :cond_7
    invoke-virtual {v0, v9, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 129
    .line 130
    .line 131
    move-result-object v4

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
    instance-of v6, v4, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 141
    .line 142
    if-eqz v6, :cond_8

    .line 143
    .line 144
    invoke-static {v4, v8, v5, v1}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->h(Lcom/apple/android/music/model/CollectionItemView;ZLandroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_8
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->c(Lcom/apple/android/music/library/model/LibraryState;)LF9/a;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-static {v4, v1, v5, v3, v2}, Lcom/apple/android/music/player/L0;->N(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V

    .line 153
    .line 154
    .line 155
    :goto_1
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->pin:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 156
    .line 157
    move-object v12, v7

    .line 158
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 159
    .line 160
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v8

    .line 164
    invoke-static {v0, p0, v12}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/List;)Ljava/util/ArrayList;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 173
    .line 174
    .line 175
    move-result-object v11

    .line 176
    const-string v13, "contextualAction"

    .line 177
    .line 178
    const/4 v9, 0x0

    .line 179
    const/4 v12, 0x0

    .line 180
    invoke-static/range {v5 .. v13}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    goto/16 :goto_8

    .line 184
    .line 185
    :goto_2
    if-nez v4, :cond_9

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_9
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    if-ne v6, v11, :cond_c

    .line 193
    .line 194
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    if-nez v4, :cond_a

    .line 199
    .line 200
    invoke-virtual {v1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->D1()V

    .line 201
    .line 202
    .line 203
    goto/16 :goto_8

    .line 204
    .line 205
    :cond_a
    invoke-virtual {v0, v9, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    instance-of v6, v4, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 218
    .line 219
    if-eqz v6, :cond_b

    .line 220
    .line 221
    invoke-static {v4, v3, v5, v1}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->h(Lcom/apple/android/music/model/CollectionItemView;ZLandroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 222
    .line 223
    .line 224
    goto :goto_3

    .line 225
    :cond_b
    invoke-virtual {v0, v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->c(Lcom/apple/android/music/library/model/LibraryState;)LF9/a;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-static {v4, v1, v5, v3, v2}, Lcom/apple/android/music/player/L0;->K(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V

    .line 234
    .line 235
    .line 236
    :goto_3
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->pin:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 237
    .line 238
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 239
    .line 240
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v8

    .line 244
    invoke-static {v0, p0, v12}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/List;)Ljava/util/ArrayList;

    .line 245
    .line 246
    .line 247
    move-result-object v10

    .line 248
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 249
    .line 250
    .line 251
    move-result p0

    .line 252
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 253
    .line 254
    .line 255
    move-result-object v11

    .line 256
    const-string v13, "contextualAction"

    .line 257
    .line 258
    const/4 v9, 0x0

    .line 259
    const/4 v12, 0x0

    .line 260
    invoke-static/range {v5 .. v13}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    goto/16 :goto_8

    .line 264
    .line 265
    :cond_c
    :goto_4
    if-nez v4, :cond_d

    .line 266
    .line 267
    goto/16 :goto_8

    .line 268
    .line 269
    :cond_d
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    if-ne v2, v10, :cond_16

    .line 274
    .line 275
    iget-object v2, v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->T:Lh9/a;

    .line 276
    .line 277
    if-eqz v2, :cond_e

    .line 278
    .line 279
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 280
    .line 281
    .line 282
    move-result v4

    .line 283
    iput-boolean v4, v2, Lh9/c;->W:Z

    .line 284
    .line 285
    :cond_e
    iget-object v2, v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->T:Lh9/a;

    .line 286
    .line 287
    if-eqz v2, :cond_f

    .line 288
    .line 289
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    iput-boolean v4, v2, Lh9/c;->Z:Z

    .line 294
    .line 295
    :cond_f
    iget-object v2, v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->T:Lh9/a;

    .line 296
    .line 297
    if-eqz v2, :cond_10

    .line 298
    .line 299
    sget-object v4, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 300
    .line 301
    iput-object v4, v2, Lh9/c;->b0:Lcom/apple/android/music/library/model/LibrarySections;

    .line 302
    .line 303
    :cond_10
    if-eqz v2, :cond_11

    .line 304
    .line 305
    invoke-static {v0, v9, v3, v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireView()Landroid/view/View;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-virtual {v2, v3, v1, v8, v9}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 314
    .line 315
    .line 316
    :cond_11
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->pin:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 317
    .line 318
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 319
    .line 320
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v8

    .line 324
    invoke-static {v0, p0, v12}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/List;)Ljava/util/ArrayList;

    .line 325
    .line 326
    .line 327
    move-result-object v10

    .line 328
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 329
    .line 330
    .line 331
    move-result p0

    .line 332
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 333
    .line 334
    .line 335
    move-result-object v11

    .line 336
    const-string v13, "contextualAction"

    .line 337
    .line 338
    const/4 v9, 0x0

    .line 339
    const/4 v12, 0x0

    .line 340
    invoke-static/range {v5 .. v13}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    goto :goto_8

    .line 344
    :goto_5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    if-eqz v2, :cond_12

    .line 349
    .line 350
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 351
    .line 352
    .line 353
    move-result v2

    .line 354
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    goto :goto_6

    .line 359
    :cond_12
    move-object v2, v9

    .line 360
    :goto_6
    if-nez v2, :cond_13

    .line 361
    .line 362
    goto :goto_7

    .line 363
    :cond_13
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 364
    .line 365
    .line 366
    move-result v6

    .line 367
    if-ne v6, v3, :cond_14

    .line 368
    .line 369
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireView()Landroid/view/View;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    const-string v2, "requireView(...)"

    .line 374
    .line 375
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    check-cast v4, Lcom/apple/android/music/library2/m;

    .line 379
    .line 380
    invoke-virtual {v4, v0, v1, v8, v9}, Lcom/apple/android/music/library2/m;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 381
    .line 382
    .line 383
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->pin:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 384
    .line 385
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 386
    .line 387
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v8

    .line 391
    invoke-static {v0, p0, v12}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/List;)Ljava/util/ArrayList;

    .line 392
    .line 393
    .line 394
    move-result-object v10

    .line 395
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 396
    .line 397
    .line 398
    move-result p0

    .line 399
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 400
    .line 401
    .line 402
    move-result-object v11

    .line 403
    const-string v13, "contextualAction"

    .line 404
    .line 405
    const/4 v9, 0x0

    .line 406
    const/4 v12, 0x0

    .line 407
    invoke-static/range {v5 .. v13}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    goto :goto_8

    .line 411
    :cond_14
    :goto_7
    if-nez v2, :cond_15

    .line 412
    .line 413
    goto :goto_8

    .line 414
    :cond_15
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 415
    .line 416
    .line 417
    move-result v1

    .line 418
    if-ne v1, v10, :cond_16

    .line 419
    .line 420
    invoke-static {v0, v4, v5, p0, v12}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;Landroid/content/Context;ILjava/util/List;)V

    .line 421
    .line 422
    .line 423
    :cond_16
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 424
    .line 425
    return-object p0
.end method
