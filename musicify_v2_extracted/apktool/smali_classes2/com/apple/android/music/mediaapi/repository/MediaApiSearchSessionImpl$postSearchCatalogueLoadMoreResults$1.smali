.class final Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postSearchCatalogueLoadMoreResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V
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
    c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1"
    f = "MediaApiSearchSessionImpl.kt"
    l = {
        0x141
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
.field final synthetic $response:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;->$response:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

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
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;->$response:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;->label:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getSearchResultsLoadMoreEvents$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)LQj/i0;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;->$response:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 35
    .line 36
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;->label:I

    .line 37
    .line 38
    invoke-interface {p1, v1, p0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-ne p0, v0, :cond_2

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
