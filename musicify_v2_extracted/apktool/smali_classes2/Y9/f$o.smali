.class public final LY9/f$o;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY9/f;->skipToQueueItemWithId(J)V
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
    c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$skipToQueueItemWithId$1"
    f = "WranglerPlayerController.kt"
    l = {
        0x235
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/playback/model/PlayerQueueItem;

.field public final synthetic d:LY9/f;

.field public final synthetic e:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerQueueItem;LY9/f;JLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            "LY9/f;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LY9/f$o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LY9/f$o;->c:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 2
    .line 3
    iput-object p2, p0, LY9/f$o;->d:LY9/f;

    .line 4
    .line 5
    iput-wide p3, p0, LY9/f$o;->e:J

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance v0, LY9/f$o;

    .line 2
    .line 3
    iget-object v2, p0, LY9/f$o;->d:LY9/f;

    .line 4
    .line 5
    iget-wide v3, p0, LY9/f$o;->e:J

    .line 6
    .line 7
    iget-object v1, p0, LY9/f$o;->c:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, LY9/f$o;-><init>(Lcom/apple/android/music/playback/model/PlayerQueueItem;LY9/f;JLkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, v0, LY9/f$o;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LY9/f$o;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LY9/f$o;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LY9/f$o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LY9/f$o;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LY9/f$o;->d:LY9/f;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, LY9/f$o;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, LNj/G;

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, LY9/f$o;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, LNj/G;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    iget-object v4, p0, LY9/f$o;->c:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 37
    .line 38
    if-eqz v4, :cond_3

    .line 39
    .line 40
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-eqz v4, :cond_3

    .line 45
    .line 46
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    if-eqz v4, :cond_3

    .line 51
    .line 52
    iget-object v5, v2, LY9/f;->f:Lpa/e;

    .line 53
    .line 54
    if-eqz v5, :cond_3

    .line 55
    .line 56
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 57
    .line 58
    .line 59
    move-result-wide v6

    .line 60
    iget-object v4, v5, Lpa/e;->f:Lpa/d;

    .line 61
    .line 62
    iget-object v5, v4, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 63
    .line 64
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    const/4 v8, 0x0

    .line 69
    :goto_0
    if-ge v8, v5, :cond_3

    .line 70
    .line 71
    iget-object v9, v4, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 72
    .line 73
    invoke-virtual {v9}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v9

    .line 77
    invoke-interface {v9, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    check-cast v9, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 82
    .line 83
    invoke-virtual {v9}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreIdentifier()J

    .line 88
    .line 89
    .line 90
    move-result-wide v10

    .line 91
    cmp-long v10, v10, v6

    .line 92
    .line 93
    if-nez v10, :cond_2

    .line 94
    .line 95
    invoke-virtual {v9}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    goto :goto_1

    .line 100
    :cond_2
    add-int/lit8 v8, v8, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    move-object v4, v1

    .line 104
    :goto_1
    if-eqz v4, :cond_5

    .line 105
    .line 106
    iget-object v2, v2, LY9/f;->f:Lpa/e;

    .line 107
    .line 108
    if-eqz v2, :cond_5

    .line 109
    .line 110
    iput-object p1, p0, LY9/f$o;->b:Ljava/lang/Object;

    .line 111
    .line 112
    iput v3, p0, LY9/f$o;->a:I

    .line 113
    .line 114
    invoke-virtual {v2, v4, p0}, Lpa/e;->s(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    if-ne p0, v0, :cond_4

    .line 119
    .line 120
    return-object v0

    .line 121
    :cond_4
    :goto_2
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0
.end method
