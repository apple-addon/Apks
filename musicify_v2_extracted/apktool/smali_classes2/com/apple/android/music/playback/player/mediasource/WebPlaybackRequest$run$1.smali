.class final Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->run()I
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
        "Ljava/lang/Integer;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1"
    f = "WebPlaybackRequest.kt"
    l = {
        0x32
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)I"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->this$0:Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->this$0:Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;-><init>(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->label:I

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
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, LJ3/y;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/F;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->this$0:Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;

    .line 31
    .line 32
    invoke-static {v1}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->access$getId$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    new-instance v3, Lkotlin/Pair;

    .line 37
    .line 38
    const-string v4, "id"

    .line 39
    .line 40
    invoke-direct {v3, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    new-instance v1, Lkotlin/Pair;

    .line 44
    .line 45
    const-string v4, "kind"

    .line 46
    .line 47
    const-string v5, "song"

    .line 48
    .line 49
    invoke-direct {v1, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    new-instance v4, Lkotlin/Pair;

    .line 53
    .line 54
    const-string v5, "hlsEncryption"

    .line 55
    .line 56
    const-string v6, "CBC"

    .line 57
    .line 58
    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance v5, Lkotlin/Pair;

    .line 62
    .line 63
    const-string v6, "hlsProfile"

    .line 64
    .line 65
    const-string v7, "enhancedHls"

    .line 66
    .line 67
    invoke-direct {v5, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    filled-new-array {v3, v1, v4, v5}, [Lkotlin/Pair;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {v1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    iput-object v1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 79
    .line 80
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->this$0:Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;

    .line 81
    .line 82
    invoke-static {v1}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->access$getAdditionalParameters$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;)Ljava/util/Map;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    if-eqz v1, :cond_2

    .line 87
    .line 88
    iget-object v3, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v3, Ljava/util/Map;

    .line 91
    .line 92
    invoke-static {v1, v3}, Lbi/H;->v(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iput-object v1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 97
    .line 98
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->this$0:Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;

    .line 99
    .line 100
    invoke-static {v1}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->access$getMMediaApi$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;)Lw9/a;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast p1, Ljava/util/Map;

    .line 107
    .line 108
    iput-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->L$0:Ljava/lang/Object;

    .line 109
    .line 110
    iput v2, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->label:I

    .line 111
    .line 112
    invoke-interface {v3, p1, p0}, Lw9/a;->m0(Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    if-ne p1, v0, :cond_3

    .line 117
    .line 118
    return-object v0

    .line 119
    :cond_3
    move-object v0, v1

    .line 120
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;

    .line 121
    .line 122
    invoke-static {v0, p1}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->access$setMediaApiPlayAssetResponse$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;)V

    .line 123
    .line 124
    .line 125
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->this$0:Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;

    .line 126
    .line 127
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->access$getTAG$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    sget-object v0, Lx9/d1$a;->a:Lgk/r;

    .line 132
    .line 133
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest$run$1;->this$0:Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;

    .line 134
    .line 135
    invoke-static {p0}, Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;->access$getMediaApiPlayAssetResponse$p(Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;)Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    iget-object v1, v0, Lgk/c;->b:Lik/c;

    .line 140
    .line 141
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 142
    .line 143
    const-class v3, Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;

    .line 144
    .line 145
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-static {v1, v2}, LEg/b;->d(Lik/c;Lvi/d;)Lbk/c;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v0, v1, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    const-string v0, "run() fetched play assets response is "

    .line 162
    .line 163
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-static {p1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    new-instance p1, Ljava/lang/Integer;

    .line 172
    .line 173
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 174
    .line 175
    .line 176
    return-object p1
.end method
