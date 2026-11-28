.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u000cH\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010!\u001a\u0004\u0008\"\u0010#\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;",
        "",
        "Landroid/webkit/WebView;",
        "webView",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;",
        "webJSDataProvider",
        "<init>",
        "(Landroid/webkit/WebView;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;)V",
        "",
        "eventId",
        "",
        "resultJsonString",
        "LNj/r0;",
        "handleResponse",
        "(ILjava/lang/String;)LNj/r0;",
        "",
        "error",
        "",
        "handleError",
        "(ILjava/lang/Throwable;)V",
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "(ILcom/apple/mediaservices/amskit/AMSException;)LNj/r0;",
        "args",
        "postMessage",
        "(ILjava/lang/String;)V",
        "Landroid/webkit/WebView;",
        "getWebView",
        "()Landroid/webkit/WebView;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;",
        "getWebJSDataProvider",
        "()Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final scope:LNj/G;

.field private final webJSDataProvider:Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;

.field private final webView:Landroid/webkit/WebView;


# direct methods
.method public constructor <init>(Landroid/webkit/WebView;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;)V
    .locals 1

    .line 1
    const-string v0, "webView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "webJSDataProvider"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->webView:Landroid/webkit/WebView;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->scope:LNj/G;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->webJSDataProvider:Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic access$handleError(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;ILcom/apple/mediaservices/amskit/AMSException;)LNj/r0;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->handleError(ILcom/apple/mediaservices/amskit/AMSException;)LNj/r0;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$handleError(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;ILjava/lang/Throwable;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->handleError(ILjava/lang/Throwable;)V

    return-void
.end method

.method public static final synthetic access$handleResponse(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;ILjava/lang/String;)LNj/r0;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->handleResponse(ILjava/lang/String;)LNj/r0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final handleError(ILcom/apple/mediaservices/amskit/AMSException;)LNj/r0;
    .locals 4

    .line 7
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->scope:LNj/G;

    sget-object v1, LNj/Y;->a:LXj/c;

    .line 8
    sget-object v1, LUj/q;->a:LOj/e;

    .line 9
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;

    const/4 v3, 0x0

    invoke-direct {v2, p2, p0, p1, v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleError$1;-><init>(Lcom/apple/mediaservices/amskit/AMSException;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;ILkotlin/coroutines/Continuation;)V

    const/4 p0, 0x2

    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    move-result-object p0

    return-object p0
.end method

.method private final handleError(ILjava/lang/Throwable;)V
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 2
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->unknown:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 3
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_0

    const-string p2, ""

    :cond_0
    move-object v3, p2

    const/16 v7, 0x38

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    .line 5
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 6
    invoke-direct {p0, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->handleError(ILcom/apple/mediaservices/amskit/AMSException;)LNj/r0;

    return-void
.end method

.method private final handleResponse(ILjava/lang/String;)LNj/r0;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->scope:LNj/G;

    .line 2
    .line 3
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 4
    .line 5
    sget-object v1, LUj/q;->a:LOj/e;

    .line 6
    .line 7
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleResponse$1;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v2, p0, p1, p2, v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$handleResponse$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;ILjava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x2

    .line 14
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method


# virtual methods
.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getWebJSDataProvider()Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->webJSDataProvider:Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getWebView()Landroid/webkit/WebView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->webView:Landroid/webkit/WebView;

    .line 2
    .line 3
    return-object p0
.end method

.method public final postMessage(ILjava/lang/String;)V
    .locals 4
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "args"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->scope:LNj/G;

    .line 7
    .line 8
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 9
    .line 10
    sget-object v1, LXj/b;->b:LXj/b;

    .line 11
    .line 12
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v2, p0, p2, p1, v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;Ljava/lang/String;ILkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x2

    .line 19
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method
