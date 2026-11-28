.class public final LY9/f$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY9/f;->e(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V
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
    c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$playbackQueueDidInvalidate$1"
    f = "WranglerPlayerController.kt"
    l = {
        0x3d8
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
            "LY9/f$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LY9/f$h;->b:LY9/f;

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
    new-instance p1, LY9/f$h;

    .line 2
    .line 3
    iget-object p0, p0, LY9/f$h;->b:LY9/f;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LY9/f$h;-><init>(LY9/f;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LY9/f$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LY9/f$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LY9/f$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LY9/f$h;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, LY9/f$h;->b:LY9/f;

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
    goto :goto_1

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
    iget-object p1, v3, LY9/f;->f:Lpa/e;

    .line 28
    .line 29
    if-eqz p1, :cond_3

    .line 30
    .line 31
    iget-object p1, p1, Lpa/e;->e:Lsa/f;

    .line 32
    .line 33
    iget-object p1, p1, Lsa/f;->d:Lsa/f$a;

    .line 34
    .line 35
    sget-object v1, Lsa/f$a;->Connected:Lsa/f$a;

    .line 36
    .line 37
    if-ne p1, v1, :cond_2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_3
    :goto_0
    iput v2, p0, LY9/f$h;->a:I

    .line 44
    .line 45
    const/16 p1, 0x64

    .line 46
    .line 47
    invoke-virtual {v3, p1, p0}, LY9/f;->d(ILgi/c;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-ne p1, v0, :cond_4

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_4
    :goto_1
    check-cast p1, LY9/f$a;

    .line 55
    .line 56
    iget-boolean p0, p1, LY9/f$a;->e:Z

    .line 57
    .line 58
    iput-boolean p0, v3, LY9/f;->l:Z

    .line 59
    .line 60
    iget-object p0, p1, LY9/f$a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 63
    .line 64
    .line 65
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    const-string v0, "getContentItemList(...)"

    .line 73
    .line 74
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 82
    .line 83
    const/4 v0, 0x0

    .line 84
    if-eqz p0, :cond_5

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-eqz p0, :cond_5

    .line 91
    .line 92
    invoke-static {p0}, Lba/a;->a(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    invoke-static {p0}, Lba/a;->c(I)I

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    goto :goto_2

    .line 101
    :cond_5
    move p0, v0

    .line 102
    :goto_2
    new-instance v1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 103
    .line 104
    invoke-direct {v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 105
    .line 106
    .line 107
    new-instance v2, LY9/a;

    .line 108
    .line 109
    invoke-direct {v2, p1}, LY9/a;-><init>(LY9/f$a;)V

    .line 110
    .line 111
    .line 112
    const/4 p1, 0x0

    .line 113
    invoke-virtual {v1, v2, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->dataSource(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setContainerType(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    const p1, 0x7ffffffe

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setStaticId(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    iget-object p1, v3, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 137
    .line 138
    const/4 v0, 0x5

    .line 139
    invoke-interface {p1, p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->addItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 140
    .line 141
    .line 142
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 143
    .line 144
    return-object p0
.end method
