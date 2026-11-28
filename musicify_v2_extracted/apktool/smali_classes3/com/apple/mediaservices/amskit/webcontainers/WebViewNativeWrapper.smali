.class final Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;
.super Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bindings/IViewBase;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0005\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008)\u0010\'J\u000f\u0010*\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008*\u0010$J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008/\u00100J\u0017\u00101\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0016\u00a2\u0006\u0004\u00081\u0010.J\u000f\u00103\u001a\u000202H\u0016\u00a2\u0006\u0004\u00083\u00104J\u000f\u00106\u001a\u000205H\u0016\u00a2\u0006\u0004\u00086\u00107J\u001f\u0010<\u001a\u00020;2\u0006\u00108\u001a\u00020+2\u0006\u0010:\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008<\u0010=J\u0017\u0010>\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u000f\u0010@\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008@\u0010\u000bJ\u0017\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008B\u0010CJ\u0017\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020DH\u0016\u00a2\u0006\u0004\u0008G\u0010HJ\u000f\u0010I\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008I\u00100J\u000f\u0010J\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008J\u00100J\u000f\u0010K\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008K\u00100J\u000f\u0010L\u001a\u00020FH\u0016\u00a2\u0006\u0004\u0008L\u0010MJ\u000f\u0010O\u001a\u00020NH\u0016\u00a2\u0006\u0004\u0008O\u0010PJ\u0017\u0010T\u001a\u00020S2\u0006\u0010R\u001a\u00020QH\u0016\u00a2\u0006\u0004\u0008T\u0010UJ!\u0010Z\u001a\u00020F2\u0006\u0010W\u001a\u00020V2\u0008\u0010Y\u001a\u0004\u0018\u00010XH\u0016\u00a2\u0006\u0004\u0008Z\u0010[J\u000f\u0010\\\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008\\\u0010]J\u001f\u0010a\u001a\u00020F2\u0006\u0010^\u001a\u00020\t2\u0006\u0010`\u001a\u00020_H\u0016\u00a2\u0006\u0004\u0008a\u0010bJ\u0017\u0010e\u001a\u00020d2\u0006\u0010c\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008e\u0010fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010g\u001a\u0004\u0008h\u0010iR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010j\u001a\u0004\u0008k\u0010l\u00a8\u0006m"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;",
        "Lcom/apple/mediaservices/amskit/bindings/IViewBase;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
        "view",
        "LNj/G;",
        "scope",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;LNj/G;)V",
        "",
        "getAccessibilityIdentifier",
        "()Ljava/lang/String;",
        "identifier",
        "",
        "setAccessibilityIdentifier",
        "(Ljava/lang/String;)V",
        "",
        "alpha",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;",
        "animationDuration",
        "setAlpha",
        "(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V",
        "Lcom/apple/mediaservices/amskit/bindings/IViewColor;",
        "getBackgroundColor",
        "()Lcom/apple/mediaservices/amskit/bindings/IViewColor;",
        "color",
        "setBackgroundColor",
        "(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V",
        "Lcom/apple/mediaservices/amskit/bindings/StringTask;",
        "getTintColor",
        "()Lcom/apple/mediaservices/amskit/bindings/StringTask;",
        "Lcom/apple/mediaservices/amskit/bindings/ViewRect;",
        "getFrame",
        "()Lcom/apple/mediaservices/amskit/bindings/ViewRect;",
        "",
        "getEdgesPropagatingSafeAreaInsetsToSubviews",
        "()B",
        "edges",
        "setEdgesPropagatingSafeAreaInsetsToSubviews",
        "(B)V",
        "style",
        "setUserInterfaceStyle",
        "getUserInterfaceStyle",
        "Lcom/apple/mediaservices/amskit/bindings/IView;",
        "subview",
        "addSubview",
        "(Lcom/apple/mediaservices/amskit/bindings/IView;)V",
        "removeFromSuperview",
        "()V",
        "bringSubviewToFront",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;",
        "getJVMView",
        "()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;",
        "Lcom/apple/mediaservices/amskit/bindings/IWindow;",
        "getWindow",
        "()Lcom/apple/mediaservices/amskit/bindings/IWindow;",
        "v",
        "",
        "animated",
        "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;",
        "present",
        "(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;",
        "dismiss",
        "(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;",
        "debugDescription",
        "fromRoot",
        "getViewHierarchyString",
        "(Z)Ljava/lang/String;",
        "Lcom/apple/mediaservices/amskit/bindings/StringVector;",
        "additionalScripts",
        "Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "updateUserScripts",
        "(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "tearDownRefreshControl",
        "setUpRefreshControl",
        "setIsContentLoaded",
        "awaitNextStablePresentationUpdate",
        "()Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "Lcom/apple/mediaservices/amskit/bindings/IViewTask;",
        "takeSnapshot",
        "()Lcom/apple/mediaservices/amskit/bindings/IViewTask;",
        "Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;",
        "jsRequest",
        "Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask;",
        "sendJSRequest",
        "(Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;)Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask;",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;",
        "request",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;",
        "response",
        "loadRequest",
        "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "getIsContentLoaded",
        "()Z",
        "function",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "arguments",
        "callAsyncJavaScript",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "script",
        "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;",
        "evaluateJavaScript",
        "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
        "getView",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final scope:LNj/G;

.field private final view:Lcom/apple/mediaservices/amskit/webcontainers/IWebView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;LNj/G;)V
    .locals 1

    .line 1
    const-string v0, "view"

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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->view:Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->scope:LNj/G;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public addSubview(Lcom/apple/mediaservices/amskit/bindings/IView;)V
    .locals 1

    .line 1
    const-string v0, "subview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->addSubviewImpl(Lcom/apple/mediaservices/amskit/bindings/IView;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public awaitNextStablePresentationUpdate()Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->scope:LNj/G;

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$awaitNextStablePresentationUpdate$1;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v2, v0, p0, v3}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$awaitNextStablePresentationUpdate$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v0, "takeTask(...)"

    .line 24
    .line 25
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public bringSubviewToFront(Lcom/apple/mediaservices/amskit/bindings/IView;)V
    .locals 1

    .line 1
    const-string v0, "subview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->bringSubviewToFrontImpl(Lcom/apple/mediaservices/amskit/bindings/IView;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public callAsyncJavaScript(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .locals 7

    .line 1
    const-string v0, "function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "arguments"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->scope:LNj/G;

    .line 16
    .line 17
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$callAsyncJavaScript$1;

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    move-object v3, p0

    .line 24
    move-object v4, p1

    .line 25
    move-object v5, p2

    .line 26
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$callAsyncJavaScript$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v2, v1}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    const-string p1, "takeTask(...)"

    .line 37
    .line 38
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-object p0
.end method

.method public debugDescription()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->debugDescriptionImpl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public dismiss(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->dismissImpl(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public evaluateJavaScript(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;
    .locals 4

    .line 1
    const-string v0, "script"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$evaluateJavaScript$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, v0, p0, p1, v3}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$evaluateJavaScript$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "takeTask(...)"

    .line 29
    .line 30
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public getAccessibilityIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getAccessibilityIdentifierImpl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getBackgroundColor()Lcom/apple/mediaservices/amskit/bindings/IViewColor;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getBackgroundColorImpl()Lcom/apple/mediaservices/amskit/bindings/IViewColor;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getEdgesPropagatingSafeAreaInsetsToSubviews()B
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getEdgesPropagatingSafeAreaInsetsToSubviewsImpl()B

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public getFrame()Lcom/apple/mediaservices/amskit/bindings/ViewRect;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getFrameImpl()Lcom/apple/mediaservices/amskit/bindings/ViewRect;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getIsContentLoaded()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWebView;->isContentLoaded()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public getJVMView()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getJVMViewImpl()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTintColor()Lcom/apple/mediaservices/amskit/bindings/StringTask;
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->scope:LNj/G;

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v2, v0, p0, v3}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$getTintColor$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/StringTask;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v0, "takeTask(...)"

    .line 24
    .line 25
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public getUserInterfaceStyle()B
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getUserInterfaceStyleImpl()B

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public bridge synthetic getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    move-result-object p0

    return-object p0
.end method

.method public getView()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->view:Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    return-object p0
.end method

.method public getViewHierarchyString(Z)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getViewHierarchyStringImpl(Z)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getWindow()Lcom/apple/mediaservices/amskit/bindings/IWindow;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->getWindowImpl()Lcom/apple/mediaservices/amskit/bindings/IWindow;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public loadRequest(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .locals 7

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 7
    .line 8
    .line 9
    move-result-object v4

    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    move-object v5, p0

    .line 19
    move-object v2, p1

    .line 20
    move-object v3, p2

    .line 21
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v4, v1}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string p1, "takeTask(...)"

    .line 32
    .line 33
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object p0
.end method

.method public present(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
    .locals 1

    .line 1
    const-string v0, "v"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->presentImpl(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public removeFromSuperview()V
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->removeFromSuperviewImpl()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public sendJSRequest(Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;)Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask;
    .locals 4

    .line 1
    const-string v0, "jsRequest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask$Completable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$sendJSRequest$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, v0, p0, p1, v3}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$sendJSRequest$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "takeTask(...)"

    .line 29
    .line 30
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public setAccessibilityIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "identifier"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->setAccessibilityIdentifierImpl(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setAlpha(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V
    .locals 1

    .line 1
    const-string v0, "animationDuration"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->setAlphaImpl(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setBackgroundColor(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V
    .locals 1

    .line 1
    const-string v0, "color"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->setBackgroundColorImpl(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setEdgesPropagatingSafeAreaInsetsToSubviews(B)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setIsContentLoaded()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWebView;->setIsContentLoaded()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setUpRefreshControl()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWebView;->setUpRefreshControl()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setUserInterfaceStyle(B)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewBase;->setUserInterfaceStyleImpl(B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public takeSnapshot()Lcom/apple/mediaservices/amskit/bindings/IViewTask;
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->scope:LNj/G;

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v2, v0, p0, v3}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/IViewTask;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v0, "takeTask(...)"

    .line 24
    .line 25
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public tearDownRefreshControl()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWebView;->tearDownRefreshControl()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateUserScripts(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .locals 4

    .line 1
    const-string v0, "additionalScripts"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$updateUserScripts$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, v0, p0, p1, v3}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$updateUserScripts$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lcom/apple/mediaservices/amskit/bindings/StringVector;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "takeTask(...)"

    .line 29
    .line 30
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method
