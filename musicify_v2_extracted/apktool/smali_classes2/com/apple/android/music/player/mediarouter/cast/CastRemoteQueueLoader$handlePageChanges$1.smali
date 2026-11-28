.class final Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->handlePageChanges()LNj/r0;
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
    c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1"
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
.field label:I

.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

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
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;Lkotlin/coroutines/Continuation;)V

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
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->access$getTAG$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->access$getCurrentPage$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->isPageComplete()Z

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->access$getCurrentPage$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->isPageComplete()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    const/4 v0, 0x1

    .line 39
    if-ne p1, v0, :cond_1

    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->access$appendPageToItems(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->access$getScope$p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)LNj/G;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 53
    .line 54
    sget-object v0, LUj/q;->a:LOj/e;

    .line 55
    .line 56
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1$1;

    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$handlePageChanges$1$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;Lkotlin/coroutines/Continuation;)V

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x2

    .line 65
    invoke-static {p1, v0, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 66
    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 74
    .line 75
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p0
.end method
