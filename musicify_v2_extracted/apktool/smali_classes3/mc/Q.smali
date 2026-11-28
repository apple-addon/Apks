.class public final Lmc/Q;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.widget.WidgetHelper$playItem$1"
    f = "WidgetHelper.kt"
    l = {
        0x362
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Z

.field public final synthetic d:Landroid/content/Context;

.field public final synthetic e:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLandroid/content/Context;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Z",
            "Landroid/content/Context;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lmc/Q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lmc/Q;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    iput-boolean p2, p0, Lmc/Q;->c:Z

    .line 4
    .line 5
    iput-object p3, p0, Lmc/Q;->d:Landroid/content/Context;

    .line 6
    .line 7
    iput p4, p0, Lmc/Q;->e:I

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lmc/Q;

    .line 2
    .line 3
    iget-object v3, p0, Lmc/Q;->d:Landroid/content/Context;

    .line 4
    .line 5
    iget v4, p0, Lmc/Q;->e:I

    .line 6
    .line 7
    iget-object v1, p0, Lmc/Q;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget-boolean v2, p0, Lmc/Q;->c:Z

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lmc/Q;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLandroid/content/Context;ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lmc/Q;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lmc/Q;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lmc/Q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lmc/Q;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    sget-object p1, Lmc/O;->a:Lmc/O;

    .line 26
    .line 27
    sget-object p1, Lrc/k;->c:Lrc/k;

    .line 28
    .line 29
    iget-object v1, p0, Lmc/Q;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCloudId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-nez v1, :cond_2

    .line 36
    .line 37
    const-string v1, ""

    .line 38
    .line 39
    :cond_2
    iput v2, p0, Lmc/Q;->a:I

    .line 40
    .line 41
    invoke-virtual {p1, v1, p0}, Lrc/k;->i(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-ne p1, v0, :cond_3

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    const/4 v1, 0x0

    .line 52
    if-nez p1, :cond_4

    .line 53
    .line 54
    iget-object p1, p0, Lmc/Q;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 55
    .line 56
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    :cond_4
    move-object v5, p1

    .line 61
    sget-object p1, Lmc/O;->a:Lmc/O;

    .line 62
    .line 63
    if-eqz v5, :cond_5

    .line 64
    .line 65
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    :cond_5
    iget-object p1, p0, Lmc/Q;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCloudId()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    if-nez v5, :cond_6

    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_6
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-nez p1, :cond_7

    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_7
    iget-object p1, p0, Lmc/Q;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    const/4 v13, 0x3

    .line 94
    const/4 v3, 0x6

    .line 95
    if-ne p1, v3, :cond_8

    .line 96
    .line 97
    new-instance p1, LF9/a$b;

    .line 98
    .line 99
    invoke-direct {p1}, LF9/a$b;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-boolean v2, p1, LF9/a$b;->e:Z

    .line 103
    .line 104
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 105
    .line 106
    .line 107
    move-result-wide v4

    .line 108
    iput v3, p1, LF9/a$b;->b:I

    .line 109
    .line 110
    iput-wide v4, p1, LF9/a$b;->d:J

    .line 111
    .line 112
    iput-boolean v1, p1, LF9/a$b;->a:Z

    .line 113
    .line 114
    iput-boolean v1, p1, LF9/a$b;->g:Z

    .line 115
    .line 116
    iput v1, p1, LF9/a$b;->c:I

    .line 117
    .line 118
    new-instance v1, LF9/a;

    .line 119
    .line 120
    invoke-direct {v1, p1}, LF9/a;-><init>(LF9/a$b;)V

    .line 121
    .line 122
    .line 123
    sget-object p1, Lmc/O;->t:LUj/d;

    .line 124
    .line 125
    new-instance v2, Lmc/Q$a;

    .line 126
    .line 127
    iget-boolean v3, p0, Lmc/Q;->c:Z

    .line 128
    .line 129
    iget-object p0, p0, Lmc/Q;->d:Landroid/content/Context;

    .line 130
    .line 131
    invoke-direct {v2, v3, v1, p0, v0}, Lmc/Q$a;-><init>(ZLF9/a;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 132
    .line 133
    .line 134
    invoke-static {p1, v0, v0, v2, v13}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 135
    .line 136
    .line 137
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0

    .line 140
    :cond_8
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    const/16 v3, 0x9

    .line 145
    .line 146
    if-ne p1, v3, :cond_a

    .line 147
    .line 148
    sget-object p0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 149
    .line 150
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    if-eqz p0, :cond_9

    .line 158
    .line 159
    new-instance p0, LN8/f$a;

    .line 160
    .line 161
    invoke-direct {p0}, LN8/f$a;-><init>()V

    .line 162
    .line 163
    .line 164
    iput-boolean v1, p0, LN8/f$a;->a:Z

    .line 165
    .line 166
    iput-boolean v2, p0, LN8/f$a;->b:Z

    .line 167
    .line 168
    invoke-virtual {p0}, LN8/f$a;->a()LN8/f;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    iget-object p0, p0, LN8/f;->c:Ljava/lang/String;

    .line 173
    .line 174
    invoke-interface {v5, p0}, Lcom/apple/android/music/model/CollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    new-instance p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 178
    .line 179
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0, v5}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    const-string p1, "widget"

    .line 187
    .line 188
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    const-string p1, "build(...)"

    .line 205
    .line 206
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_9
    move-object p0, v0

    .line 211
    goto :goto_1

    .line 212
    :cond_a
    iget-boolean p1, p0, Lmc/Q;->c:Z

    .line 213
    .line 214
    if-eqz p1, :cond_b

    .line 215
    .line 216
    sget-object v3, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 217
    .line 218
    iget-object v4, p0, Lmc/Q;->d:Landroid/content/Context;

    .line 219
    .line 220
    const/4 v10, 0x0

    .line 221
    const/4 v11, 0x0

    .line 222
    const/4 v7, -0x1

    .line 223
    const/4 v8, 0x1

    .line 224
    const/4 v9, 0x0

    .line 225
    const/16 v12, 0x1c0

    .line 226
    .line 227
    move-object v6, v5

    .line 228
    invoke-static/range {v3 .. v12}, Lcom/apple/android/music/player/L0;->m(Lcom/apple/android/music/player/L0;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZZLF9/a;Ljava/lang/String;I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    goto :goto_1

    .line 233
    :cond_b
    sget-object v3, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 234
    .line 235
    iget-object v4, p0, Lmc/Q;->d:Landroid/content/Context;

    .line 236
    .line 237
    iget v7, p0, Lmc/Q;->e:I

    .line 238
    .line 239
    const/4 v10, 0x0

    .line 240
    const/4 v11, 0x0

    .line 241
    const/4 v8, 0x0

    .line 242
    const/4 v9, 0x1

    .line 243
    const/16 v12, 0x1c0

    .line 244
    .line 245
    move-object v6, v5

    .line 246
    invoke-static/range {v3 .. v12}, Lcom/apple/android/music/player/L0;->m(Lcom/apple/android/music/player/L0;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZZLF9/a;Ljava/lang/String;I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    :goto_1
    sget-object p1, Lia/a;->a:Lia/a;

    .line 251
    .line 252
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    sget-object p1, Lia/a;->f:LJ4/x;

    .line 256
    .line 257
    if-eqz p1, :cond_c

    .line 258
    .line 259
    sget-object v1, Lmc/O;->t:LUj/d;

    .line 260
    .line 261
    new-instance v2, Lmc/Q$b;

    .line 262
    .line 263
    invoke-direct {v2, p1, p0, v0}, Lmc/Q$b;-><init>(LJ4/x;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Lkotlin/coroutines/Continuation;)V

    .line 264
    .line 265
    .line 266
    invoke-static {v1, v0, v0, v2, v13}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 267
    .line 268
    .line 269
    goto :goto_2

    .line 270
    :cond_c
    new-instance p1, Lmc/Q$c;

    .line 271
    .line 272
    invoke-direct {p1, p0}, Lmc/Q$c;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 273
    .line 274
    .line 275
    invoke-static {p1}, Lia/a;->c(Lia/a$a;)V

    .line 276
    .line 277
    .line 278
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 279
    .line 280
    return-object p0
.end method
