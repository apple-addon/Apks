.class public final Lcom/apple/android/music/player/L0$g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/L0$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lw2/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:LF9/a;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Z

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(ILF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;ZZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/player/L0$g$a;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p4, p0, Lcom/apple/android/music/player/L0$g$a;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput-object p5, p0, Lcom/apple/android/music/player/L0$g$a;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/player/L0$g$a;->d:I

    .line 11
    .line 12
    iput-boolean p7, p0, Lcom/apple/android/music/player/L0$g$a;->e:Z

    .line 13
    .line 14
    iput-boolean p8, p0, Lcom/apple/android/music/player/L0$g$a;->f:Z

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/player/L0$g$a;->g:LF9/a;

    .line 17
    .line 18
    iput-object p6, p0, Lcom/apple/android/music/player/L0$g$a;->h:Ljava/lang/String;

    .line 19
    .line 20
    iput-boolean p9, p0, Lcom/apple/android/music/player/L0$g$a;->i:Z

    .line 21
    .line 22
    iput-boolean p10, p0, Lcom/apple/android/music/player/L0$g$a;->j:Z

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    check-cast p1, Ljava/lang/Boolean;

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    sget-object v1, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 9
    .line 10
    iget-boolean v7, p0, Lcom/apple/android/music/player/L0$g$a;->f:Z

    .line 11
    .line 12
    const/16 v10, 0x40

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/player/L0$g$a;->a:Landroid/content/Context;

    .line 15
    .line 16
    iget-object v3, p0, Lcom/apple/android/music/player/L0$g$a;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    iget-object v4, p0, Lcom/apple/android/music/player/L0$g$a;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 19
    .line 20
    iget v5, p0, Lcom/apple/android/music/player/L0$g$a;->d:I

    .line 21
    .line 22
    iget-boolean v6, p0, Lcom/apple/android/music/player/L0$g$a;->e:Z

    .line 23
    .line 24
    iget-object v8, p0, Lcom/apple/android/music/player/L0$g$a;->g:LF9/a;

    .line 25
    .line 26
    iget-object v9, p0, Lcom/apple/android/music/player/L0$g$a;->h:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static/range {v1 .. v10}, Lcom/apple/android/music/player/L0;->m(Lcom/apple/android/music/player/L0;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZZLF9/a;Ljava/lang/String;I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_10

    .line 33
    .line 34
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 35
    .line 36
    .line 37
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getStartItemIndex()I

    .line 38
    .line 39
    .line 40
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 41
    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    iget-object v3, p0, Lcom/apple/android/music/player/L0$g$a;->a:Landroid/content/Context;

    .line 45
    .line 46
    iget-boolean v4, p0, Lcom/apple/android/music/player/L0$g$a;->i:Z

    .line 47
    .line 48
    iget-object v5, p0, Lcom/apple/android/music/player/L0$g$a;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 49
    .line 50
    if-nez v4, :cond_1

    .line 51
    .line 52
    iget-boolean v4, p0, Lcom/apple/android/music/player/L0$g$a;->j:Z

    .line 53
    .line 54
    if-eqz v4, :cond_0

    .line 55
    .line 56
    iget-object v4, p0, Lcom/apple/android/music/player/L0$g$a;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 57
    .line 58
    if-eqz v4, :cond_0

    .line 59
    .line 60
    invoke-static {v3, v4, v5}, Lcom/apple/android/music/metrics/b;->F(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    sget-object v4, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 65
    .line 66
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 67
    .line 68
    new-array v6, v0, [Landroid/util/Pair;

    .line 69
    .line 70
    invoke-static {v3, v5, v4, v2, v6}, Lcom/apple/android/music/metrics/b;->E(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/List;[Landroid/util/Pair;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    :goto_0
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemCount()I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    const/4 v6, 0x4

    .line 78
    const/4 v7, 0x3

    .line 79
    const/4 v8, 0x5

    .line 80
    const/4 v9, 0x1

    .line 81
    if-lez v4, :cond_9

    .line 82
    .line 83
    invoke-interface {v1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    new-instance v2, Lcom/apple/android/music/player/N0;

    .line 88
    .line 89
    invoke-direct {v2, p0, v1, v3, p1}, Lcom/apple/android/music/player/N0;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Landroid/content/Context;Z)V

    .line 90
    .line 91
    .line 92
    if-eqz p0, :cond_8

    .line 93
    .line 94
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    const/4 v1, 0x2

    .line 99
    if-ne p1, v1, :cond_2

    .line 100
    .line 101
    move v1, v9

    .line 102
    goto :goto_1

    .line 103
    :cond_2
    move v1, v0

    .line 104
    :goto_1
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    instance-of v5, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 109
    .line 110
    if-eqz v5, :cond_3

    .line 111
    .line 112
    move-object v5, p0

    .line 113
    check-cast v5, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 114
    .line 115
    invoke-virtual {v5}, Lcom/apple/android/music/playback/model/RadioMediaItem;->isWidevineEncrypted()Z

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    goto :goto_2

    .line 120
    :cond_3
    move v5, v0

    .line 121
    :goto_2
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;->isAppleMusicLiveRadio(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    if-nez p0, :cond_7

    .line 130
    .line 131
    if-eqz v5, :cond_4

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_4
    if-eq p1, v8, :cond_5

    .line 135
    .line 136
    if-eq p1, v7, :cond_5

    .line 137
    .line 138
    const/4 p0, 0x7

    .line 139
    if-eq p1, p0, :cond_5

    .line 140
    .line 141
    if-eq p1, v6, :cond_5

    .line 142
    .line 143
    const/4 p0, 0x6

    .line 144
    if-ne p1, p0, :cond_6

    .line 145
    .line 146
    :cond_5
    move v0, v9

    .line 147
    :cond_6
    invoke-static {v3, v1, v4, v0, v2}, Lcom/apple/android/music/player/L0;->c(Landroid/content/Context;ZZZLw2/a;)Z

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_7
    :goto_3
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 152
    .line 153
    invoke-virtual {v2, p0}, Lcom/apple/android/music/player/N0;->accept(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :cond_8
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 158
    .line 159
    invoke-virtual {v2, p0}, Lcom/apple/android/music/player/N0;->accept(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_9
    sget-object v4, Lcom/apple/android/music/player/L0;->b:LAh/a;

    .line 164
    .line 165
    invoke-virtual {v4}, LAh/a;->d()V

    .line 166
    .line 167
    .line 168
    iget-object p0, p0, Lcom/apple/android/music/player/L0$g$a;->g:LF9/a;

    .line 169
    .line 170
    if-eqz p0, :cond_a

    .line 171
    .line 172
    iget-boolean p0, p0, LF9/a;->a:Z

    .line 173
    .line 174
    if-ne p0, v9, :cond_a

    .line 175
    .line 176
    goto :goto_4

    .line 177
    :cond_a
    move v9, v0

    .line 178
    :goto_4
    new-instance p0, LN6/f$a;

    .line 179
    .line 180
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 181
    .line 182
    .line 183
    if-eqz v9, :cond_b

    .line 184
    .line 185
    sget-object v9, LN6/g$a;->Downloaded:LN6/g$a;

    .line 186
    .line 187
    goto :goto_5

    .line 188
    :cond_b
    sget-object v9, LN6/g$a;->None:LN6/g$a;

    .line 189
    .line 190
    :goto_5
    iput-object v9, p0, LN6/h$a;->c:LN6/g$a;

    .line 191
    .line 192
    iput-boolean v0, p0, LN6/h$a;->f:Z

    .line 193
    .line 194
    new-instance v9, LN6/f;

    .line 195
    .line 196
    invoke-direct {v9, p0}, LN6/f;-><init>(LN6/f$a;)V

    .line 197
    .line 198
    .line 199
    invoke-static {}, LF9/o;->t()Z

    .line 200
    .line 201
    .line 202
    move-result p0

    .line 203
    if-nez p0, :cond_c

    .line 204
    .line 205
    new-instance p0, Lcom/apple/android/mediaservices/utils/b;

    .line 206
    .line 207
    invoke-direct {p0, v2}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    goto :goto_7

    .line 215
    :cond_c
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 216
    .line 217
    .line 218
    move-result p0

    .line 219
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 220
    .line 221
    .line 222
    move-result-wide v10

    .line 223
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 224
    .line 225
    .line 226
    move-result v5

    .line 227
    invoke-static {v5, v10, v11}, LF9/o;->h(IJ)LM6/d;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    if-eq p0, v7, :cond_f

    .line 232
    .line 233
    if-ne p0, v8, :cond_d

    .line 234
    .line 235
    goto :goto_6

    .line 236
    :cond_d
    if-ne p0, v6, :cond_e

    .line 237
    .line 238
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 243
    .line 244
    invoke-virtual {p0, v5, v9}, Lcom/apple/android/medialibrary/library/a;->e(LM6/d;LN6/g;)Lzh/m;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    new-instance v2, LF9/k;

    .line 249
    .line 250
    invoke-direct {v2, v0}, LF9/k;-><init>(I)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0, v2}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    goto :goto_7

    .line 258
    :cond_e
    new-instance p0, Lcom/apple/android/mediaservices/utils/b;

    .line 259
    .line 260
    invoke-direct {p0, v2}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    goto :goto_7

    .line 268
    :cond_f
    :goto_6
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 273
    .line 274
    invoke-virtual {p0, v5, v9}, Lcom/apple/android/medialibrary/library/a;->d(LM6/d;LN6/g;)Lzh/m;

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    new-instance v2, LF9/j;

    .line 279
    .line 280
    invoke-direct {v2, v0}, LF9/j;-><init>(I)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p0, v2}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 284
    .line 285
    .line 286
    move-result-object p0

    .line 287
    :goto_7
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    invoke-virtual {p0, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    sget-object v2, Lcom/apple/android/music/player/O0;->a:Lcom/apple/android/music/player/O0;

    .line 296
    .line 297
    sget-object v5, Lcom/apple/android/music/player/P0;->a:Lcom/apple/android/music/player/P0;

    .line 298
    .line 299
    invoke-virtual {p0, v2, v5}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 300
    .line 301
    .line 302
    move-result-object p0

    .line 303
    invoke-virtual {v4, p0}, LAh/a;->c(LAh/b;)Z

    .line 304
    .line 305
    .line 306
    const/16 p0, 0x18

    .line 307
    .line 308
    invoke-static {v0, p0, v3, v1, p1}, Lcom/apple/android/music/player/L0;->E(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 309
    .line 310
    .line 311
    :cond_10
    return-void
.end method
