.class public final synthetic LGj/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LGj/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LGj/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LGj/l;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LGj/l;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    sget p0, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 12
    .line 13
    const-string p0, "it"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v1, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getDefaultPlayableContentFlow()LQj/x0;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    if-nez p0, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    sget-object p1, LQb/a;->a:LQb/a;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-static {}, LQb/a;->h()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_3

    .line 61
    .line 62
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->showContextualUpsell(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    invoke-virtual {v1}, Lcom/apple/android/music/profiles2/ArtistFragment;->getMetricPageId()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    sget-object p1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 71
    .line 72
    new-instance v8, Ljava/util/HashMap;

    .line 73
    .line 74
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    sget-object v3, LN8/c;->Companion:LN8/c$c;

    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    invoke-static {p1}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const-string v3, "kind"

    .line 91
    .line 92
    invoke-virtual {v8, v3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 96
    .line 97
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 98
    .line 99
    const/4 v6, 0x0

    .line 100
    const/4 v7, 0x0

    .line 101
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 102
    .line 103
    .line 104
    new-instance p1, LN8/f$a;

    .line 105
    .line 106
    invoke-direct {p1}, LN8/f$a;-><init>()V

    .line 107
    .line 108
    .line 109
    iput-boolean v0, p1, LN8/f$a;->a:Z

    .line 110
    .line 111
    iput-boolean v0, p1, LN8/f$a;->b:Z

    .line 112
    .line 113
    invoke-virtual {v1}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getRecommendationId()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    iput-object v0, p1, LN8/f$a;->c:Ljava/lang/String;

    .line 122
    .line 123
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 124
    .line 125
    invoke-virtual {p1}, LN8/f$a;->a()LN8/f;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    invoke-static {p0, v2, p1}, Lcom/apple/android/music/player/L0;->B(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/content/Context;LN8/f;)V

    .line 133
    .line 134
    .line 135
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0

    .line 138
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 139
    .line 140
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 141
    .line 142
    .line 143
    move-result p0

    .line 144
    check-cast v1, Ljava/util/ArrayList;

    .line 145
    .line 146
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0

    .line 151
    :pswitch_1
    check-cast v1, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 152
    .line 153
    check-cast p1, Ljava/lang/Boolean;

    .line 154
    .line 155
    invoke-static {v1, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->a(Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    return-object p0

    .line 160
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    check-cast v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 167
    .line 168
    invoke-virtual {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->z1(I)V

    .line 169
    .line 170
    .line 171
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 172
    .line 173
    return-object p0

    .line 174
    :pswitch_3
    check-cast v1, Ljava/lang/String;

    .line 175
    .line 176
    check-cast p1, Lo5/a;

    .line 177
    .line 178
    invoke-static {v1, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->d(Ljava/lang/String;Lo5/a;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    return-object p0

    .line 183
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 184
    .line 185
    check-cast v1, Lcom/apple/android/music/common/ReactionsFragment;

    .line 186
    .line 187
    iget-object p0, v1, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 188
    .line 189
    const/4 v0, 0x0

    .line 190
    if-eqz p0, :cond_5

    .line 191
    .line 192
    if-eqz p1, :cond_4

    .line 193
    .line 194
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    if-eqz p1, :cond_4

    .line 199
    .line 200
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    :cond_4
    iget-object p0, p0, Lq8/i5;->X:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 205
    .line 206
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/viewmodel/EmojiBar;->setSelectedEmoji(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 210
    .line 211
    return-object p0

    .line 212
    :cond_5
    const-string p0, "binding"

    .line 213
    .line 214
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    throw v0

    .line 218
    :pswitch_5
    check-cast p1, Ly7/H;

    .line 219
    .line 220
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 221
    .line 222
    const-string p0, "event"

    .line 223
    .line 224
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    check-cast v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 228
    .line 229
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 242
    .line 243
    invoke-virtual {v1, p1, p0, v0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->A1(Ly7/H;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 244
    .line 245
    .line 246
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 247
    .line 248
    return-object p0

    .line 249
    :pswitch_6
    check-cast p1, Ljava/lang/Boolean;

    .line 250
    .line 251
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 252
    .line 253
    .line 254
    move-result p0

    .line 255
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 256
    .line 257
    move-object v2, v1

    .line 258
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 259
    .line 260
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->onEditTextFocusChanged(Z)V

    .line 265
    .line 266
    .line 267
    if-eqz p0, :cond_6

    .line 268
    .line 269
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 270
    .line 271
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->textBox:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 272
    .line 273
    const/4 v7, 0x0

    .line 274
    const/4 v8, 0x0

    .line 275
    const-string v5, "searchSheet"

    .line 276
    .line 277
    const-string v6, "textEntry"

    .line 278
    .line 279
    const/16 v9, 0x1e8

    .line 280
    .line 281
    invoke-static/range {v2 .. v9}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 282
    .line 283
    .line 284
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 285
    .line 286
    return-object p0

    .line 287
    :pswitch_7
    check-cast p1, Li1/x;

    .line 288
    .line 289
    invoke-static {p1, v0}, LOc/c;->m(Li1/x;Z)J

    .line 290
    .line 291
    .line 292
    move-result-wide v2

    .line 293
    const/16 p0, 0x20

    .line 294
    .line 295
    shr-long/2addr v2, p0

    .line 296
    long-to-int p0, v2

    .line 297
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 298
    .line 299
    .line 300
    move-result p0

    .line 301
    check-cast v1, LO/p;

    .line 302
    .line 303
    invoke-virtual {v1, p0}, LO/p;->b(F)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p1}, Li1/x;->a()V

    .line 307
    .line 308
    .line 309
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 310
    .line 311
    return-object p0

    .line 312
    :pswitch_8
    check-cast p1, Ljava/lang/Integer;

    .line 313
    .line 314
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 315
    .line 316
    .line 317
    move-result p0

    .line 318
    check-cast v1, LGj/k$b;

    .line 319
    .line 320
    invoke-virtual {v1, p0}, LGj/k$b;->e(I)LGj/h;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    return-object p0

    .line 325
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
