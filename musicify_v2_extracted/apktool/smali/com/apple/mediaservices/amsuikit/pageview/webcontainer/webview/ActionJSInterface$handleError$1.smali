.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->handleError(ILcom/apple/mediaservices/amskit/AMSException;)LNj/r0;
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
    c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1"
    f = "ActionJSInterface.kt"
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
.field final synthetic $error:Lcom/apple/mediaservices/amskit/AMSException;

.field final synthetic $eventId:I

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSException;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSException;",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->$error:Lcom/apple/mediaservices/amskit/AMSException;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->$eventId:I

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
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->$error:Lcom/apple/mediaservices/amskit/AMSException;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->$eventId:I

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;-><init>(Lcom/apple/mediaservices/amskit/AMSException;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;ILkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->$error:Lcom/apple/mediaservices/amskit/AMSException;

    .line 11
    .line 12
    iget-wide v0, p1, Lcom/apple/mediaservices/amskit/AMSException;->errorCode:J

    .line 13
    .line 14
    long-to-int v4, v0

    .line 15
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSException;->getCategory()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->$error:Lcom/apple/mediaservices/amskit/AMSException;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    const-string p1, ""

    .line 28
    .line 29
    :cond_0
    move-object v7, p1

    .line 30
    new-instance p1, Lgk/z;

    .line 31
    .line 32
    invoke-direct {p1}, Lgk/z;-><init>()V

    .line 33
    .line 34
    .line 35
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    invoke-virtual {p1}, Lgk/z;->a()Lgk/y;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;

    .line 42
    .line 43
    const/4 v9, 0x1

    .line 44
    const/4 v10, 0x0

    .line 45
    const/4 v3, 0x0

    .line 46
    const-string v6, ""

    .line 47
    .line 48
    invoke-direct/range {v2 .. v10}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/y;ILkotlin/jvm/internal/g;)V

    .line 49
    .line 50
    .line 51
    sget-object p1, Lgk/c;->d:Lgk/c$a;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError$Companion;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError$Companion;->serializer()Lbk/c;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p1, v0, v2}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->getWebView()Landroid/webkit/WebView;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    new-instance v1, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    const-string v2, "window.webkit.messageHandlers.callback._handleError("

    .line 75
    .line 76
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;->$eventId:I

    .line 80
    .line 81
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string p0, ", "

    .line 85
    .line 86
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const/16 p0, 0x29

    .line 93
    .line 94
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    const/4 p1, 0x0

    .line 102
    invoke-virtual {v0, p0, p1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 103
    .line 104
    .line 105
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0

    .line 108
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 109
    .line 110
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 111
    .line 112
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p0
.end method
