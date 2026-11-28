.class public final Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->loadLyrics(Lcom/apple/android/music/model/PlaybackItem;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$loadLyrics$1"
    f = "PlayerLyricsViewModel.kt"
    l = {
        0xc3
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

.field public final synthetic c:J

.field public final synthetic d:[Ljava/lang/String;

.field public final synthetic e:J

.field public final synthetic f:[Ljava/lang/String;

.field public final synthetic g:Lcom/apple/android/music/model/PlaybackItem;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;J[Ljava/lang/String;J[Ljava/lang/String;Lcom/apple/android/music/model/PlaybackItem;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;",
            "J[",
            "Ljava/lang/String;",
            "J[",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/PlaybackItem;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->b:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->c:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->d:[Ljava/lang/String;

    .line 6
    .line 7
    iput-wide p5, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->e:J

    .line 8
    .line 9
    iput-object p7, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->f:[Ljava/lang/String;

    .line 10
    .line 11
    iput-object p8, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->g:Lcom/apple/android/music/model/PlaybackItem;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p9}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 10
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
    new-instance v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;

    .line 2
    .line 3
    iget-object v7, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->f:[Ljava/lang/String;

    .line 4
    .line 5
    iget-object v8, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->g:Lcom/apple/android/music/model/PlaybackItem;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->b:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 8
    .line 9
    iget-wide v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->c:J

    .line 10
    .line 11
    iget-object v4, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->d:[Ljava/lang/String;

    .line 12
    .line 13
    iget-wide v5, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->e:J

    .line 14
    .line 15
    move-object v9, p2

    .line 16
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;-><init>(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;J[Ljava/lang/String;J[Ljava/lang/String;Lcom/apple/android/music/model/PlaybackItem;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 15

    .line 1
    const-string v0, "loadLyrics(): Cannot cache lyrics: currentPlaybackItem ("

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->a:I

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->b:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->g:Lcom/apple/android/music/model/PlaybackItem;

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    const/4 v6, 0x0

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    if-ne v2, v5, :cond_0

    .line 16
    .line 17
    :try_start_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    move-object/from16 p0, p1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    move-object p0, v0

    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :try_start_1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v3}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-static {v7}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_4

    .line 58
    .line 59
    new-instance v7, Lcom/apple/android/music/ttml/f;

    .line 60
    .line 61
    invoke-direct {v7}, Lcom/apple/android/music/ttml/f;-><init>()V

    .line 62
    .line 63
    .line 64
    iget-wide v8, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->c:J

    .line 65
    .line 66
    iget-object v10, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->d:[Ljava/lang/String;

    .line 67
    .line 68
    iget-wide v11, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->e:J

    .line 69
    .line 70
    iget-object v13, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->f:[Ljava/lang/String;

    .line 71
    .line 72
    iput v5, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->a:I

    .line 73
    .line 74
    move-object v14, p0

    .line 75
    invoke-virtual/range {v7 .. v14}, Lcom/apple/android/music/ttml/f;->e(J[Ljava/lang/String;J[Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-ne p0, v1, :cond_2

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_2
    :goto_0
    check-cast p0, Lkotlin/Pair;

    .line 83
    .line 84
    invoke-virtual {p0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 89
    .line 90
    invoke-virtual {p0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 95
    .line 96
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_5

    .line 101
    .line 102
    invoke-interface {v4}, Lcom/apple/android/music/model/PlaybackItem;->hasLyrics()Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_5

    .line 107
    .line 108
    if-eqz p0, :cond_5

    .line 109
    .line 110
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    instance-of v5, v4, Lcom/apple/android/music/model/BaseContentItem;

    .line 115
    .line 116
    if-eqz v5, :cond_3

    .line 117
    .line 118
    invoke-static {}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    sget-object v0, LD8/f;->a:LD8/f;

    .line 122
    .line 123
    new-instance v2, LD8/b;

    .line 124
    .line 125
    check-cast v4, Lcom/apple/android/music/model/BaseContentItem;

    .line 126
    .line 127
    invoke-static {p0}, Lx9/a2;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-direct {v2, v4, p0}, LD8/b;-><init>(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    invoke-static {v2}, LD8/f;->b(LD8/b;)V

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_3
    invoke-static {}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    new-instance v4, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v0, ") is not a BaseContentItem"

    .line 154
    .line 155
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-static {p0, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    invoke-static {p0}, LNj/K;->c(I)V

    .line 167
    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_4
    new-instance v0, Lcom/apple/android/music/ttml/f;

    .line 171
    .line 172
    invoke-direct {v0}, Lcom/apple/android/music/ttml/f;-><init>()V

    .line 173
    .line 174
    .line 175
    invoke-interface {v4}, Lcom/apple/android/music/model/PlaybackItem;->offlineLyricsFilePath()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    iget-wide v8, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->c:J

    .line 180
    .line 181
    iget-wide v10, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;->e:J

    .line 182
    .line 183
    new-instance v12, LS/M0;

    .line 184
    .line 185
    const/16 p0, 0xc

    .line 186
    .line 187
    invoke-direct {v12, v4, p0}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 188
    .line 189
    .line 190
    invoke-static/range {v7 .. v12}, Lcom/apple/android/music/ttml/f;->f(Ljava/lang/String;JJLS/M0;)Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    :cond_5
    :goto_1
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    invoke-virtual {v3}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentSystemLyricsLanguage()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {p0, v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setScript(Ljava/lang/String;)Z

    .line 203
    .line 204
    .line 205
    invoke-static {v3}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->access$getMLyricsResult$p(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    new-instance v0, Lkotlin/Pair;

    .line 210
    .line 211
    invoke-direct {v0, v1, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    invoke-static {v3, v1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->access$buildTimeRangeToLyricsMap(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 218
    .line 219
    .line 220
    goto :goto_3

    .line 221
    :goto_2
    invoke-static {}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    invoke-static {v3}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->access$getMLyricsResult$p(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    new-instance v1, Lkotlin/Pair;

    .line 232
    .line 233
    invoke-direct {v1, v6, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    invoke-static {v0, v1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    invoke-static {v3, v6}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->access$buildTimeRangeToLyricsMap(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    .line 240
    .line 241
    .line 242
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 243
    .line 244
    return-object p0
.end method
