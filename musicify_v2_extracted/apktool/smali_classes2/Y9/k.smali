.class public final LY9/k;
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
    c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$didJoinSession$1"
    f = "WranglerPlayerController.kt"
    l = {
        0x17b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LY9/f;


# direct methods
.method public constructor <init>(LY9/f;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY9/f;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LY9/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LY9/k;->b:LY9/f;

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
    new-instance p1, LY9/k;

    .line 2
    .line 3
    iget-object p0, p0, LY9/k;->b:LY9/f;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LY9/k;-><init>(LY9/f;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, LY9/k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LY9/k;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LY9/k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LY9/k;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, LY9/k;->b:LY9/f;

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
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iput v2, p0, LY9/k;->a:I

    .line 28
    .line 29
    const/16 p1, 0x64

    .line 30
    .line 31
    invoke-virtual {v3, p1, p0}, LY9/f;->d(ILgi/c;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-ne p1, v0, :cond_2

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_2
    :goto_0
    check-cast p1, LY9/f$a;

    .line 39
    .line 40
    iget-boolean p0, p1, LY9/f$a;->e:Z

    .line 41
    .line 42
    iput-boolean p0, v3, LY9/f;->l:Z

    .line 43
    .line 44
    iget-object p0, p1, LY9/f$a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const-string v0, "getContentItemList(...)"

    .line 51
    .line 52
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    if-eqz p0, :cond_3

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    if-eqz p0, :cond_3

    .line 69
    .line 70
    invoke-static {p0}, Lba/a;->a(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    invoke-static {p0}, Lba/a;->c(I)I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    move p0, v0

    .line 80
    :goto_1
    new-instance v1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 81
    .line 82
    invoke-direct {v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 83
    .line 84
    .line 85
    new-instance v2, LY9/a;

    .line 86
    .line 87
    invoke-direct {v2, p1}, LY9/a;-><init>(LY9/f$a;)V

    .line 88
    .line 89
    .line 90
    const/4 p1, 0x0

    .line 91
    invoke-virtual {v1, v2, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->dataSource(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setContainerType(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    const p1, 0x7ffffffe

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setStaticId(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v3, p0}, LY9/f;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 118
    .line 119
    .line 120
    iget-object p0, v3, LY9/f;->c:Ljava/util/AbstractSet;

    .line 121
    .line 122
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_4

    .line 131
    .line 132
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 137
    .line 138
    invoke-interface {p1, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onRemoteSessionFullyLoaded(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 143
    .line 144
    return-object p0
.end method
