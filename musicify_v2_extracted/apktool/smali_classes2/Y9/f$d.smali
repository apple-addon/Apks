.class public final LY9/f$d;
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
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$connectionDidClosed$3"
    f = "WranglerPlayerController.kt"
    l = {
        0x462
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LY9/f;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(LY9/f;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY9/f;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LY9/f$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LY9/f$d;->c:LY9/f;

    .line 2
    .line 3
    iput-object p2, p0, LY9/f$d;->d:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance v0, LY9/f$d;

    .line 2
    .line 3
    iget-object v1, p0, LY9/f$d;->c:LY9/f;

    .line 4
    .line 5
    iget-object p0, p0, LY9/f$d;->d:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, LY9/f$d;-><init>(LY9/f;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LY9/f$d;->b:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LY9/f$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LY9/f$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LY9/f$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LY9/f$d;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LY9/f$d;->d:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, LY9/f$d;->c:LY9/f;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, LY9/f$d;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, LNj/G;

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, LY9/f$d;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, LNj/G;

    .line 36
    .line 37
    iget-object v1, v3, LY9/f;->a:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object p1, p0, LY9/f$d;->b:Ljava/lang/Object;

    .line 44
    .line 45
    iput v4, p0, LY9/f$d;->a:I

    .line 46
    .line 47
    sget-object p1, Lbi/y;->a:Lbi/y;

    .line 48
    .line 49
    const-string v5, "stations"

    .line 50
    .line 51
    check-cast v1, Lw9/Q;

    .line 52
    .line 53
    invoke-virtual {v1, p0, v5, v2, p1}, Lw9/Q;->b0(Lgi/c;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-ne p1, v0, :cond_2

    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 61
    .line 62
    const/4 p0, 0x0

    .line 63
    if-eqz p1, :cond_3

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_3

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    aget-object p1, p1, v0

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    move-object p1, p0

    .line 76
    :goto_1
    if-eqz p1, :cond_4

    .line 77
    .line 78
    invoke-static {p1, p0, v4, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    :cond_4
    if-eqz p0, :cond_7

    .line 83
    .line 84
    iget-object p1, v3, LY9/f;->a:Ljava/lang/String;

    .line 85
    .line 86
    new-instance p1, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 87
    .line 88
    invoke-direct {p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    new-instance v0, LY9/j;

    .line 104
    .line 105
    invoke-direct {v0, v3, p0}, LY9/j;-><init>(LY9/f;Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    iget-object p0, p1, Lcom/apple/android/music/player/X;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 115
    .line 116
    instance-of v1, p0, LY9/f;

    .line 117
    .line 118
    if-nez v1, :cond_6

    .line 119
    .line 120
    instance-of v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 121
    .line 122
    if-eqz v1, :cond_5

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_5
    invoke-virtual {v0, v0, p0}, LY9/j;->a(Lcom/apple/android/music/player/X$a;Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 126
    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_6
    :goto_2
    iget-object p0, p1, Lcom/apple/android/music/player/X;->a:Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_7
    iget-object p0, v3, LY9/f;->a:Ljava/lang/String;

    .line 138
    .line 139
    const-string p1, "Failed to resolve "

    .line 140
    .line 141
    invoke-virtual {p1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-static {p0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    new-instance p1, Ljava/lang/Integer;

    .line 150
    .line 151
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 152
    .line 153
    .line 154
    return-object p1
.end method
