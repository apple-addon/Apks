.class final Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->notifyQueueItemsInserted()V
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
    c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyQueueItemsInserted$1"
    f = "CastRemoteQueueLoader.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $insertedItems:[Lcom/apple/android/music/model/CollectionItemView;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;[Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;",
            "[",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;->$insertedItems:[Lcom/apple/android/music/model/CollectionItemView;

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
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;->$insertedItems:[Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;[Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$notifyQueueItemsInserted$1;->$insertedItems:[Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    monitor-enter p1

    .line 15
    :try_start_0
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->access$getListeners$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Collection;

    .line 22
    .line 23
    invoke-direct {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;

    .line 41
    .line 42
    invoke-interface {v1, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;->onRemoteQueueItemsInserted([Lcom/apple/android/music/model/CollectionItemView;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p0

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    monitor-exit p1

    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0

    .line 52
    :goto_1
    monitor-exit p1

    .line 53
    throw p0

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0
.end method
