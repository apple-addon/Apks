.class final Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->getTintColor()Lcom/apple/mediaservices/amskit/bindings/StringTask;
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
    c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$getTintColor$1"
    f = "IWebView.kt"
    l = {
        0x69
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
.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->$task:Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;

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
    new-instance p1, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->$task:Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lkotlin/coroutines/Continuation;)V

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

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->label:I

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
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->$task:Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->L$0:Ljava/lang/Object;

    .line 38
    .line 39
    iput v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;->label:I

    .line 40
    .line 41
    invoke-interface {v1, p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWebView;->getTint(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-ne p0, v0, :cond_2

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_2
    move-object v3, p1

    .line 49
    move-object p1, p0

    .line 50
    move-object p0, v3

    .line 51
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 52
    .line 53
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedString;

    .line 54
    .line 55
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedString;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedString;)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
