.class final Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->loadAllSearchInPlaylistCatalogue(LNj/G;)V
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
    c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1"
    f = "MediaApiPlaylistSearchSessionImpl.kt"
    l = {
        0xb7
    }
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
.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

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
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->L$0:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->label:I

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
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->L$0:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, LNj/G;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 34
    .line 35
    invoke-static {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->getMediaApiResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    new-instance v4, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1;

    .line 45
    .line 46
    iget-object v5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 47
    .line 48
    const/4 v6, 0x0

    .line 49
    invoke-direct {v4, v5, v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->L$0:Ljava/lang/Object;

    .line 53
    .line 54
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;->label:I

    .line 55
    .line 56
    invoke-virtual {v3, p1, v4, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->loadAll(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-ne p1, v0, :cond_2

    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_2
    move-object p0, v1

    .line 64
    :goto_0
    check-cast p1, LNj/r0;

    .line 65
    .line 66
    invoke-static {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$setLoadAllPaginationJob$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;LNj/r0;)V

    .line 67
    .line 68
    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0
.end method
