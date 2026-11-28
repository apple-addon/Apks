.class public final LY9/f$b$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY9/f$b;->onPlaybackQueueChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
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
    c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$LocalQueueListener$onPlaybackQueueChanged$2"
    f = "WranglerPlayerController.kt"
    l = {
        0xda
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

.field public final synthetic c:LY9/f;

.field public final synthetic d:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;LY9/f;Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY9/f$b$b;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    iput-object p2, p0, LY9/f$b$b;->c:LY9/f;

    .line 4
    .line 5
    iput-object p3, p0, LY9/f$b$b;->d:Ljava/util/ArrayList;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance p1, LY9/f$b$b;

    .line 2
    .line 3
    iget-object v0, p0, LY9/f$b$b;->d:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, LY9/f$b$b;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 6
    .line 7
    iget-object p0, p0, LY9/f$b$b;->c:LY9/f;

    .line 8
    .line 9
    invoke-direct {p1, v1, p0, v0, p2}, LY9/f$b$b;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;LY9/f;Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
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
    invoke-virtual {p0, p1, p2}, LY9/f$b$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LY9/f$b$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LY9/f$b$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LY9/f$b$b;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, LY9/f$b$b;->c:LY9/f;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto/16 :goto_2

    .line 16
    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LY9/f$b$b;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 29
    .line 30
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-interface {p1, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerStoreIdAtIndex(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-interface {p1, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerTypeAtIndex(I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    packed-switch v1, :pswitch_data_0

    .line 47
    .line 48
    .line 49
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 50
    .line 51
    :goto_0
    move-object v6, v1

    .line 52
    goto :goto_1

    .line 53
    :pswitch_0
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :pswitch_1
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->SEASON:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :pswitch_2
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->ARTIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :pswitch_3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->RADIO_STATION:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :pswitch_4
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->PLAYLIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :pswitch_5
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->ALBUM:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :pswitch_6
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :goto_1
    iget-object v1, v3, LY9/f;->a:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v7, p0, LY9/f$b$b;->d:Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 79
    .line 80
    .line 81
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_2

    .line 89
    .line 90
    if-nez v5, :cond_2

    .line 91
    .line 92
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    const-string p1, "build(...)"

    .line 101
    .line 102
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3, p0}, LY9/f;->e(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 106
    .line 107
    .line 108
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0

    .line 111
    :cond_2
    iget-object v4, v3, LY9/f;->f:Lpa/e;

    .line 112
    .line 113
    if-eqz v4, :cond_4

    .line 114
    .line 115
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    invoke-interface {p1, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getFeatureNameAtIndex(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-nez p1, :cond_3

    .line 124
    .line 125
    const-string p1, ""

    .line 126
    .line 127
    :cond_3
    move-object v8, p1

    .line 128
    iput v2, p0, LY9/f$b$b;->a:I

    .line 129
    .line 130
    move-object v9, p0

    .line 131
    invoke-virtual/range {v4 .. v9}, Lpa/e;->p(Ljava/lang/String;Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;Ljava/util/ArrayList;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    if-ne p0, v0, :cond_4

    .line 136
    .line 137
    return-object v0

    .line 138
    :cond_4
    :goto_2
    iput-boolean v2, v3, LY9/f;->y:Z

    .line 139
    .line 140
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
