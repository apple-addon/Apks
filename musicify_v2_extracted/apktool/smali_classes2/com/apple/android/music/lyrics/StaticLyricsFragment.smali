.class public Lcom/apple/android/music/lyrics/StaticLyricsFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# static fields
.field public static final H:Ljava/lang/String;

.field public static final L:Ljava/lang/String;

.field public static final M:Ljava/lang/String;


# instance fields
.field public a:Lcom/apple/android/music/model/PlaybackItem;

.field public b:Ljava/lang/String;

.field public c:LN8/q;

.field public d:Lq8/B5;

.field public e:Lcom/apple/android/music/lyrics/a;

.field public f:J

.field public g:Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

.field public h:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

.field public j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

.field public k:Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;

.field public l:Ljava/lang/Boolean;

.field public x:Ljava/lang/String;

.field public final y:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, ".BUNDLE_KEY_LYRICS_METRIC_PAGE_ID"

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sput-object v1, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->H:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, ".BUNDLE_KEY_SERIALIZABLE_METRICS_PROVIDER"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sput-object v1, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->L:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, ".BUNDLE_KEY_LAUNCH_FROM_CREDITS"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sput-object v0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->M:Ljava/lang/String;

    .line 38
    .line 39
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->l:Ljava/lang/Boolean;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->y:Ljava/util/ArrayList;

    .line 14
    .line 15
    return-void
.end method

.method public static r1(Lcom/apple/android/music/lyrics/StaticLyricsFragment;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_5

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_5

    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAvailableTiming()LDk/a;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v3, LDk/a;->None:LDk/a;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    if-ne v2, v3, :cond_0

    .line 28
    .line 29
    move v2, v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v2, v4

    .line 32
    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    const-string v5, ""

    .line 41
    .line 42
    invoke-virtual {v3, v5}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->generateLegacyLyricsLines(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->size()J

    .line 47
    .line 48
    .line 49
    move-result-wide v6

    .line 50
    long-to-int v6, v6

    .line 51
    new-array v7, v6, [Ljava/lang/String;

    .line 52
    .line 53
    move v8, v4

    .line 54
    :goto_1
    if-ge v8, v6, :cond_1

    .line 55
    .line 56
    int-to-long v9, v8

    .line 57
    invoke-virtual {v3, v9, v10}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->get(J)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    aput-object v9, v7, v8

    .line 62
    .line 63
    add-int/2addr v8, v0

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iget-object v6, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->h:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 70
    .line 71
    invoke-virtual {v6}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentSystemLyricsLanguage()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    invoke-virtual {v3, v6}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setTranslation(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    const-wide/16 v8, 0x0

    .line 80
    .line 81
    if-eqz v3, :cond_3

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    iget-object v6, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->h:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 88
    .line 89
    invoke-virtual {v6}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentSystemLyricsLanguage()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    invoke-virtual {v3, v6, v5}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->generateLegacyLyricsLinesTranslations(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    if-eqz v3, :cond_3

    .line 98
    .line 99
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->size()J

    .line 100
    .line 101
    .line 102
    move-result-wide v5

    .line 103
    cmp-long v5, v5, v8

    .line 104
    .line 105
    if-nez v5, :cond_2

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_2
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->size()J

    .line 109
    .line 110
    .line 111
    move-result-wide v5

    .line 112
    long-to-int v5, v5

    .line 113
    new-array v6, v5, [Ljava/lang/String;

    .line 114
    .line 115
    :goto_2
    if-ge v4, v5, :cond_4

    .line 116
    .line 117
    int-to-long v10, v4

    .line 118
    invoke-virtual {v3, v10, v11}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->get(J)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v10

    .line 122
    aput-object v10, v6, v4

    .line 123
    .line 124
    add-int/2addr v4, v0

    .line 125
    goto :goto_2

    .line 126
    :cond_3
    :goto_3
    move-object v6, v1

    .line 127
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->g:Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

    .line 128
    .line 129
    invoke-virtual {v0, v7, v6}, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->setLyrics([Ljava/lang/String;[Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->g:Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

    .line 133
    .line 134
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLyricsId()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {v0, p1}, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->setLyricsId(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->e:Lcom/apple/android/music/lyrics/a;

    .line 146
    .line 147
    sget-object v0, Lcom/apple/android/music/lyrics/b;->SUCCESS:Lcom/apple/android/music/lyrics/b;

    .line 148
    .line 149
    iput-object v0, p1, Lcom/apple/android/music/lyrics/a;->f:Lcom/apple/android/music/lyrics/b;

    .line 150
    .line 151
    iput-object v7, p1, Lcom/apple/android/music/lyrics/a;->g:[Ljava/lang/String;

    .line 152
    .line 153
    iput-object v6, p1, Lcom/apple/android/music/lyrics/a;->h:[Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 156
    .line 157
    .line 158
    new-instance p1, Ljava/util/Date;

    .line 159
    .line 160
    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 164
    .line 165
    .line 166
    move-result-wide v3

    .line 167
    iput-wide v3, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->f:J

    .line 168
    .line 169
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->k:Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;

    .line 170
    .line 171
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;->get()Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;->getVisualState()Lcom/apple/android/music/ttml/g;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 180
    .line 181
    invoke-virtual {p1, v0, v8, v9}, Lcom/apple/android/music/ttml/g;->b(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;J)V

    .line 182
    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->a:Lcom/apple/android/music/model/PlaybackItem;

    .line 186
    .line 187
    if-eqz p1, :cond_6

    .line 188
    .line 189
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->hasCustomLyrics()Z

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    if-eqz p1, :cond_6

    .line 194
    .line 195
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 196
    .line 197
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->a:Lcom/apple/android/music/model/PlaybackItem;

    .line 198
    .line 199
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->customLyrics()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    const-string v0, "\\R"

    .line 204
    .line 205
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->g:Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

    .line 210
    .line 211
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->setLyrics([Ljava/lang/String;[Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->e:Lcom/apple/android/music/lyrics/a;

    .line 215
    .line 216
    sget-object v3, Lcom/apple/android/music/lyrics/b;->SUCCESS:Lcom/apple/android/music/lyrics/b;

    .line 217
    .line 218
    iput-object v3, v0, Lcom/apple/android/music/lyrics/a;->f:Lcom/apple/android/music/lyrics/b;

    .line 219
    .line 220
    iput-object p1, v0, Lcom/apple/android/music/lyrics/a;->g:[Ljava/lang/String;

    .line 221
    .line 222
    iput-object v1, v0, Lcom/apple/android/music/lyrics/a;->h:[Ljava/lang/String;

    .line 223
    .line 224
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 225
    .line 226
    .line 227
    goto :goto_4

    .line 228
    :cond_6
    iput-object v1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 229
    .line 230
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 231
    .line 232
    .line 233
    move-result p1

    .line 234
    if-nez p1, :cond_7

    .line 235
    .line 236
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 237
    .line 238
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 239
    .line 240
    .line 241
    const v0, 0x7f140381

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 249
    .line 250
    const v0, 0x7f140380

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 258
    .line 259
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 260
    .line 261
    .line 262
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->e:Lcom/apple/android/music/lyrics/a;

    .line 263
    .line 264
    sget-object v0, Lcom/apple/android/music/lyrics/b;->ERROR:Lcom/apple/android/music/lyrics/b;

    .line 265
    .line 266
    iput-object v0, p1, Lcom/apple/android/music/lyrics/a;->f:Lcom/apple/android/music/lyrics/b;

    .line 267
    .line 268
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 269
    .line 270
    .line 271
    move-object v2, v1

    .line 272
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 273
    .line 274
    .line 275
    const-string p1, "LyricsStatic"

    .line 276
    .line 277
    if-nez v2, :cond_8

    .line 278
    .line 279
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->b:Ljava/lang/String;

    .line 280
    .line 281
    goto :goto_5

    .line 282
    :cond_8
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-eqz v0, :cond_9

    .line 287
    .line 288
    move-object v0, p1

    .line 289
    goto :goto_5

    .line 290
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->b:Ljava/lang/String;

    .line 291
    .line 292
    :goto_5
    new-instance v3, LN8/e;

    .line 293
    .line 294
    iget-object v4, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 295
    .line 296
    if-eqz v4, :cond_a

    .line 297
    .line 298
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLanguage()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v4

    .line 306
    goto :goto_6

    .line 307
    :cond_a
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsLanguage()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    :goto_6
    iget-object v5, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->c:LN8/q;

    .line 312
    .line 313
    if-eqz v5, :cond_b

    .line 314
    .line 315
    goto :goto_7

    .line 316
    :cond_b
    move-object v5, p0

    .line 317
    :goto_7
    invoke-direct {v3, v0, v4, v2, v5}, LN8/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LN8/q;)V

    .line 318
    .line 319
    .line 320
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 321
    .line 322
    const-string v0, "lyricsType"

    .line 323
    .line 324
    const-string v2, "static"

    .line 325
    .line 326
    invoke-static {v0, v2}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 327
    .line 328
    .line 329
    move-result-object v9

    .line 330
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 331
    .line 332
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 333
    .line 334
    const/4 v7, 0x0

    .line 335
    const/4 v8, 0x0

    .line 336
    const-string v6, "showLyrics"

    .line 337
    .line 338
    const/4 v10, 0x0

    .line 339
    const/4 v11, 0x0

    .line 340
    invoke-static/range {v3 .. v11}, Lcom/apple/android/music/metrics/c;->f(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->l:Ljava/lang/Boolean;

    .line 344
    .line 345
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    if-eqz v0, :cond_c

    .line 350
    .line 351
    new-instance p1, Lcom/apple/android/music/metrics/a;

    .line 352
    .line 353
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->b:Ljava/lang/String;

    .line 354
    .line 355
    const-string v1, "Lyrics"

    .line 356
    .line 357
    invoke-direct {p1, v1, v0, p0}, Lcom/apple/android/music/metrics/a;-><init>(Ljava/lang/String;Ljava/lang/String;LN8/q;)V

    .line 358
    .line 359
    .line 360
    invoke-static {v1, v0}, LN8/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 361
    .line 362
    .line 363
    move-result-object p0

    .line 364
    const-string v0, "pageDisplayType"

    .line 365
    .line 366
    const-string v1, "cardView"

    .line 367
    .line 368
    invoke-virtual {p0, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    invoke-static {p1, p0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 372
    .line 373
    .line 374
    return-void

    .line 375
    :cond_c
    new-instance v0, Lcom/apple/android/music/metrics/a;

    .line 376
    .line 377
    iget-object v2, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->c:LN8/q;

    .line 378
    .line 379
    if-eqz v2, :cond_d

    .line 380
    .line 381
    move-object p0, v2

    .line 382
    :cond_d
    invoke-direct {v0, p1, p1, p0}, Lcom/apple/android/music/metrics/a;-><init>(Ljava/lang/String;Ljava/lang/String;LN8/q;)V

    .line 383
    .line 384
    .line 385
    invoke-static {v0, v1}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 386
    .line 387
    .line 388
    return-void
.end method


# virtual methods
.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->x:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->a:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->hasTimeSyncedLyrics()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const p0, 0x7f0f0003

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->d:Lq8/B5;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/B5;->X:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getTitleScrollListenerViewBundles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh8/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->y:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->y:Ljava/util/ArrayList;

    .line 5
    .line 6
    new-instance v0, Lh8/a;

    .line 7
    .line 8
    const v1, 0x7f0a0622

    .line 9
    .line 10
    .line 11
    const v2, 0x7f0a00d2

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1, v1, v2}, Lh8/a;-><init>(III)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;->instance()Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->k:Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;

    .line 25
    .line 26
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "store"

    .line 39
    .line 40
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v3, "factory"

    .line 44
    .line 45
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v4, "defaultCreationExtras"

    .line 49
    .line 50
    invoke-static {v1, v4, p1, v0, v1}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-class v0, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

    .line 55
    .line 56
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const-string v5, "Local and anonymous classes can not be ViewModels"

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    const-string v6, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 69
    .line 70
    invoke-virtual {v6, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

    .line 79
    .line 80
    iput-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->g:Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

    .line 81
    .line 82
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v1, v4, p1, v0, v1}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const-class v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 105
    .line 106
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    if-eqz v1, :cond_2

    .line 115
    .line 116
    invoke-virtual {v6, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 125
    .line 126
    iput-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->h:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 127
    .line 128
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    if-eqz p1, :cond_1

    .line 133
    .line 134
    const-string v0, "lyrics_contentitem"

    .line 135
    .line 136
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Lcom/apple/android/music/model/PlaybackItem;

    .line 141
    .line 142
    iput-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->a:Lcom/apple/android/music/model/PlaybackItem;

    .line 143
    .line 144
    sget-object v0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->H:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    iput-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->b:Ljava/lang/String;

    .line 151
    .line 152
    sget-object v0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->L:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    instance-of v1, v0, LN8/q;

    .line 159
    .line 160
    if-eqz v1, :cond_0

    .line 161
    .line 162
    check-cast v0, LN8/q;

    .line 163
    .line 164
    iput-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->c:LN8/q;

    .line 165
    .line 166
    :cond_0
    sget-object v0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->M:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    iput-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->l:Ljava/lang/Boolean;

    .line 177
    .line 178
    const-string v0, "pageContext"

    .line 179
    .line 180
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    iput-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->x:Ljava/lang/String;

    .line 185
    .line 186
    :cond_1
    return-void

    .line 187
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 188
    .line 189
    invoke-direct {p0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    throw p0

    .line 193
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 194
    .line 195
    invoke-direct {p0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 5
    .line 6
    const v0, 0x7f0d0263

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lq8/B5;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->d:Lq8/B5;

    .line 17
    .line 18
    new-instance p1, Lcom/apple/android/music/lyrics/a;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iget-object p3, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->a:Lcom/apple/android/music/model/PlaybackItem;

    .line 25
    .line 26
    invoke-direct {p1}, Landroidx/recyclerview/widget/RecyclerView$f;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iput-object p2, p1, Lcom/apple/android/music/lyrics/a;->d:Landroid/view/LayoutInflater;

    .line 34
    .line 35
    iput-object p3, p1, Lcom/apple/android/music/lyrics/a;->e:Lcom/apple/android/music/model/PlaybackItem;

    .line 36
    .line 37
    new-array p2, v1, [Ljava/lang/String;

    .line 38
    .line 39
    iput-object p2, p1, Lcom/apple/android/music/lyrics/a;->g:[Ljava/lang/String;

    .line 40
    .line 41
    sget-object p2, Lcom/apple/android/music/lyrics/b;->LOADING:Lcom/apple/android/music/lyrics/b;

    .line 42
    .line 43
    iput-object p2, p1, Lcom/apple/android/music/lyrics/a;->f:Lcom/apple/android/music/lyrics/b;

    .line 44
    .line 45
    iput-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->e:Lcom/apple/android/music/lyrics/a;

    .line 46
    .line 47
    iget-object p2, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->d:Lq8/B5;

    .line 48
    .line 49
    iget-object p2, p2, Lq8/B5;->X:Landroidx/recyclerview/widget/RecyclerView;

    .line 50
    .line 51
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->d:Lq8/B5;

    .line 55
    .line 56
    iget-object p1, p1, Lq8/B5;->X:Landroidx/recyclerview/widget/RecyclerView;

    .line 57
    .line 58
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    const/4 p3, 0x1

    .line 64
    invoke-direct {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 68
    .line 69
    .line 70
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->d:Lq8/B5;

    .line 71
    .line 72
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 73
    .line 74
    return-object p0
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->y:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->k:Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->k:Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 3

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a09ca

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v0, v1, :cond_3

    .line 10
    .line 11
    const v1, 0x7f0a0b23

    .line 12
    .line 13
    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :cond_0
    invoke-static {}, Lja/i0;->g()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    xor-int/lit8 v1, v0, 0x1

    .line 26
    .line 27
    invoke-static {v1}, Lja/i0;->n(Z)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lja/i0;->f()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    invoke-static {}, Lja/i0;->l()V

    .line 37
    .line 38
    .line 39
    :cond_1
    if-nez v0, :cond_2

    .line 40
    .line 41
    const v0, 0x7f0805ef

    .line 42
    .line 43
    .line 44
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setIcon(I)Landroid/view/MenuItem;

    .line 45
    .line 46
    .line 47
    const v0, 0x7f140650

    .line 48
    .line 49
    .line 50
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setTitle(I)Landroid/view/MenuItem;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    const v0, 0x7f0805ee

    .line 55
    .line 56
    .line 57
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setIcon(I)Landroid/view/MenuItem;

    .line 58
    .line 59
    .line 60
    const v0, 0x7f140656

    .line 61
    .line 62
    .line 63
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setTitle(I)Landroid/view/MenuItem;

    .line 64
    .line 65
    .line 66
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->e:Lcom/apple/android/music/lyrics/a;

    .line 67
    .line 68
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 69
    .line 70
    .line 71
    return v2

    .line 72
    :cond_3
    new-instance p1, Lcom/apple/android/music/common/actionsheet/e;

    .line 73
    .line 74
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->a:Lcom/apple/android/music/model/PlaybackItem;

    .line 79
    .line 80
    invoke-direct {p1, v0, p0}, Lcom/apple/android/music/common/actionsheet/e;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 81
    .line 82
    .line 83
    new-instance p0, Landroid/os/Bundle;

    .line 84
    .line 85
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v0, "BUNDLE_LYRICS_LOAD_REQUESTED"

    .line 89
    .line 90
    invoke-virtual {p0, v0, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/actionsheet/e;->B0(Landroid/os/Bundle;)V

    .line 94
    .line 95
    .line 96
    return v2
.end method

.method public final onPause()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/Date;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iget-wide v2, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->f:J

    .line 18
    .line 19
    sub-long/2addr v0, v2

    .line 20
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->k:Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;->get()Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;->getVisualState()Lcom/apple/android/music/ttml/g;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const/4 v2, 0x1

    .line 31
    invoke-virtual {p0, v0, v1, v2}, Lcom/apple/android/music/ttml/g;->a(JZ)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 2

    .line 1
    const v0, 0x7f0a0b23

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_3

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->h:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentSystemLyricsLanguage()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {v0, p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setTranslation(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    invoke-static {}, Lja/i0;->g()Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_0

    .line 44
    .line 45
    const p0, 0x7f0805ef

    .line 46
    .line 47
    .line 48
    invoke-interface {p1, p0}, Landroid/view/MenuItem;->setIcon(I)Landroid/view/MenuItem;

    .line 49
    .line 50
    .line 51
    const p0, 0x7f140650

    .line 52
    .line 53
    .line 54
    invoke-interface {p1, p0}, Landroid/view/MenuItem;->setTitle(I)Landroid/view/MenuItem;

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    const p0, 0x7f0805ee

    .line 59
    .line 60
    .line 61
    invoke-interface {p1, p0}, Landroid/view/MenuItem;->setIcon(I)Landroid/view/MenuItem;

    .line 62
    .line 63
    .line 64
    const p0, 0x7f140656

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, p0}, Landroid/view/MenuItem;->setTitle(I)Landroid/view/MenuItem;

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_2
    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 76
    .line 77
    .line 78
    :cond_3
    return-void
.end method

.method public final onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/Date;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->f:J

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->k:Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;->get()Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;->getVisualState()Lcom/apple/android/music/ttml/g;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 30
    .line 31
    const-wide/16 v1, 0x0

    .line 32
    .line 33
    invoke-virtual {v0, p0, v1, v2}, Lcom/apple/android/music/ttml/g;->b(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;J)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final onTitleViewScrolled(IF)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->titleScrollCallback:Lcom/apple/android/music/common/I0$b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/common/I0$b;->onTitleViewScrolled(IF)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lja/L0;->d()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->a:Lcom/apple/android/music/model/PlaybackItem;

    .line 11
    .line 12
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 19
    .line 20
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 21
    .line 22
    .line 23
    const p2, 0x7f140529

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    iput-object p2, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 31
    .line 32
    const p2, 0x7f140528

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    iput-object p2, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->e:Lcom/apple/android/music/lyrics/a;

    .line 45
    .line 46
    sget-object p1, Lcom/apple/android/music/lyrics/b;->ERROR:Lcom/apple/android/music/lyrics/b;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/apple/android/music/lyrics/a;->f:Lcom/apple/android/music/lyrics/b;

    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->h:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLyricsResult()Landroidx/lifecycle/H;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    new-instance v0, Lcom/apple/android/music/lyrics/StaticLyricsFragment$1;

    .line 65
    .line 66
    invoke-direct {v0, p0}, Lcom/apple/android/music/lyrics/StaticLyricsFragment$1;-><init>(Lcom/apple/android/music/lyrics/StaticLyricsFragment;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->g:Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->getLyrics()[Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p1, :cond_1

    .line 79
    .line 80
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->g:Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->getLyrics()[Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iget-object p2, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->g:Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

    .line 87
    .line 88
    invoke-virtual {p2}, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->getTranslations()[Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    iget-object v0, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->e:Lcom/apple/android/music/lyrics/a;

    .line 93
    .line 94
    sget-object v1, Lcom/apple/android/music/lyrics/b;->SUCCESS:Lcom/apple/android/music/lyrics/b;

    .line 95
    .line 96
    iput-object v1, v0, Lcom/apple/android/music/lyrics/a;->f:Lcom/apple/android/music/lyrics/b;

    .line 97
    .line 98
    iput-object p1, v0, Lcom/apple/android/music/lyrics/a;->g:[Ljava/lang/String;

    .line 99
    .line 100
    iput-object p2, v0, Lcom/apple/android/music/lyrics/a;->h:[Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->e:Lcom/apple/android/music/lyrics/a;

    .line 107
    .line 108
    sget-object p2, Lcom/apple/android/music/lyrics/b;->LOADING:Lcom/apple/android/music/lyrics/b;

    .line 109
    .line 110
    iput-object p2, p1, Lcom/apple/android/music/lyrics/a;->f:Lcom/apple/android/music/lyrics/b;

    .line 111
    .line 112
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->h:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 116
    .line 117
    iget-object p2, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->a:Lcom/apple/android/music/model/PlaybackItem;

    .line 118
    .line 119
    invoke-virtual {p1, p2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->loadLyrics(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 120
    .line 121
    .line 122
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->h:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLyricsResult()Landroidx/lifecycle/H;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    iget-object p2, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->h:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 129
    .line 130
    invoke-virtual {p2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentSystemLyricsLanguage()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    const-string v0, "liveLyricsResult"

    .line 135
    .line 136
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    const-string v0, "currentSystemLyricsLanguage"

    .line 140
    .line 141
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    if-eqz v0, :cond_2

    .line 149
    .line 150
    const v1, 0x7f0a0156

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    check-cast v0, Leightbitlab/com/blurview/BlurTarget;

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_2
    const/4 v0, 0x0

    .line 161
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    const/4 v2, 0x1

    .line 166
    if-eqz v1, :cond_3

    .line 167
    .line 168
    const v3, 0x7f0a03f4

    .line 169
    .line 170
    .line 171
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    check-cast v1, Landroidx/compose/ui/platform/ComposeView;

    .line 176
    .line 177
    if-eqz v1, :cond_3

    .line 178
    .line 179
    sget-object v3, Lp1/i1$c;->a:Lp1/i1$c;

    .line 180
    .line 181
    invoke-virtual {v1, v3}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 182
    .line 183
    .line 184
    new-instance v3, Lcom/apple/android/music/lyrics/e;

    .line 185
    .line 186
    invoke-direct {v3, p1, v0, p0, p2}, Lcom/apple/android/music/lyrics/e;-><init>(Landroidx/lifecycle/H;Leightbitlab/com/blurview/BlurTarget;Lcom/apple/android/music/lyrics/StaticLyricsFragment;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    new-instance p1, LH0/h;

    .line 190
    .line 191
    const p2, 0x6acb46fd

    .line 192
    .line 193
    .line 194
    invoke-direct {p1, p2, v3, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, p1}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 198
    .line 199
    .line 200
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->d:Lq8/B5;

    .line 201
    .line 202
    iget-object p1, p1, Lq8/B5;->X:Landroidx/recyclerview/widget/RecyclerView;

    .line 203
    .line 204
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    invoke-static {p1, p2, p0, v2}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->d(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;Z)V

    .line 217
    .line 218
    .line 219
    return-void
.end method
