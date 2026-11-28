.class final Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->initPlaylistInCatalogueSearch()V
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
    c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1"
    f = "MediaApiPlaylistSearchSessionImpl.kt"
    l = {
        0xae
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
            "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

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
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->L$0:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->label:I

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
    goto :goto_2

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
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->L$0:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LNj/G;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->getMediaApiResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMediaApiResponseEventLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_4

    .line 40
    .line 41
    invoke-static {v1}, Landroidx/lifecycle/n;->a(Landroidx/lifecycle/H;)LQj/g;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;

    .line 48
    .line 49
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 50
    .line 51
    const/4 v5, 0x0

    .line 52
    invoke-direct {v3, v4, p1, v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;LNj/G;Lkotlin/coroutines/Continuation;)V

    .line 53
    .line 54
    .line 55
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->label:I

    .line 56
    .line 57
    sget-object p1, LRj/t;->a:LRj/t;

    .line 58
    .line 59
    new-instance v2, LQj/b0$a;

    .line 60
    .line 61
    invoke-direct {v2, p1, v3}, LQj/b0$a;-><init>(LQj/h;Loi/p;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v1, v2, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 69
    .line 70
    if-ne p0, p1, :cond_2

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    :goto_0
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 76
    .line 77
    if-ne p0, p1, :cond_3

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    :goto_1
    if-ne p0, v0, :cond_4

    .line 83
    .line 84
    return-object v0

    .line 85
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
