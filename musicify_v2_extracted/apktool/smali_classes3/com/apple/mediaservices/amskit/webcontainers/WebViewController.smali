.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B!\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tB]\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00140\u00170\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ*\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001e\u001a\u00020\u001d2\n\u0008\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0087@\u00a2\u0006\u0004\u0008#\u0010$J\r\u0010&\u001a\u00020%\u00a2\u0006\u0004\u0008&\u0010\'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010)R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010*\u001a\u0004\u0008+\u0010,\u00a8\u0006-"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;",
        "",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/bindings/WebViewController;",
        "internal",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebViewController;)V",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "mediaAccount",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "bagService",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "idMSBagService",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;",
        "webHandler",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;",
        "viewFactory",
        "Landroid/content/Context;",
        "androidContext",
        "LQj/j0;",
        "Ljava/lang/ref/WeakReference;",
        "activityContextHint",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;LNj/G;Landroid/content/Context;LQj/j0;)V",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "getContext",
        "()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "Ljava/net/URL;",
        "url",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "pageData",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "loadURL",
        "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "getView",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "LNj/G;",
        "Lcom/apple/mediaservices/amskit/bindings/WebViewController;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/WebViewController;",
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
.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field private final internal:Lcom/apple/mediaservices/amskit/bindings/WebViewController;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebViewController;)V
    .locals 1

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "internal"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->scope:LNj/G;

    .line 4
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/WebViewController;

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;LNj/G;Landroid/content/Context;LQj/j0;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;",
            "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;",
            "LNj/G;",
            "Landroid/content/Context;",
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;)V"
        }
    .end annotation

    move-object/from16 v0, p3

    move-object/from16 v1, p5

    move-object/from16 v2, p6

    move-object/from16 v3, p7

    move-object/from16 v4, p8

    move-object/from16 v5, p9

    const-string v6, "amsKit"

    invoke-static {p1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "mediaAccount"

    invoke-static {p2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "bagService"

    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "idMSBagService"

    move-object/from16 v8, p4

    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "webHandler"

    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "viewFactory"

    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "scope"

    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "androidContext"

    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "activityContextHint"

    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object v7

    .line 6
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    move-result-object v6

    .line 7
    check-cast v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    move-result-object v9

    .line 8
    invoke-virtual {v8}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;

    move-result-object v10

    .line 9
    invoke-static {v1, v3}, Lcom/apple/mediaservices/amskit/webcontainers/IWebHandlerKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/IWebHandler;

    move-result-object v11

    .line 10
    invoke-static {v2, p1, v3}, Lcom/apple/mediaservices/amskit/webcontainers/IViewFactoryKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;

    move-result-object v12

    move-object v8, v6

    .line 11
    invoke-static/range {v7 .. v12}, Lcom/apple/mediaservices/amskit/bindings/WebViewController;->make(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/BagService;Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/IWebHandler;Lcom/apple/mediaservices/amskit/bindings/IViewFactory;)Lcom/apple/mediaservices/amskit/bindings/WebViewController;

    move-result-object v0

    .line 12
    const-string v1, "make(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    invoke-direct {p0, p1, v3, v0}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebViewController;)V

    .line 14
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->getContext()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

    move-result-object p0

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;->getWebJSDataProvider()Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;

    move-result-object p0

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->getActionRegistry()Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;

    move-result-object p0

    .line 15
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion;

    invoke-virtual {v0, v4}, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion;->makeFactory(Landroid/content/Context;)Loi/p;

    move-result-object v0

    .line 16
    const-string v1, "AMSOpenApplicationAction"

    invoke-virtual {p0, v1, v0}, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->registerActionClass(Ljava/lang/String;Loi/p;)V

    .line 17
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;->INSTANCE:Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;

    invoke-virtual {v0, p1, v5}, Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;->makeFactory(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)Loi/p;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    .line 18
    :cond_0
    const-string v0, "AMSBuyAction"

    invoke-virtual {p0, v0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->registerActionClass(Ljava/lang/String;Loi/p;)V

    return-void
.end method

.method public static synthetic loadURL$default(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Ljava/net/URL;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->loadURL(Ljava/net/URL;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final getContext()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->scope:LNj/G;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/WebViewController;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/WebViewController;->getContext()Lcom/apple/mediaservices/amskit/bindings/WebClientContext;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v3, "getContext(...)"

    .line 14
    .line 15
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1, v2, p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebViewController;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/WebViewController;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getView()Lcom/apple/mediaservices/amskit/webcontainers/IView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/WebViewController;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ViewController;->getView()Lcom/apple/mediaservices/amskit/bindings/IView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getView(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IViewKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/IView;)Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final loadURL(Ljava/net/URL;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/WebViewController;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURLKt;->toAMSURL(Ljava/net/URL;)Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p2, 0x0

    .line 15
    :goto_0
    invoke-virtual {v0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/WebViewController;->loadURL(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->internal:Lcom/apple/mediaservices/amskit/bindings/WebViewController;

    .line 20
    .line 21
    invoke-virtual {p1, p0, p3}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
