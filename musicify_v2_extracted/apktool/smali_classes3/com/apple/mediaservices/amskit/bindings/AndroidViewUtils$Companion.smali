.class public final Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0006H\u0083 J\u0013\u0010\u0004\u001a\u00020\u00012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0007H\u0083 J\u0013\u0010\u0004\u001a\u00020\u00012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0008H\u0083 J\u0013\u0010\u0004\u001a\u00020\u00012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\tH\u0083 J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000cJ\u000e\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fJ\u000e\u0010\n\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0011J\u000e\u0010\n\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0008J\u000e\u0010\n\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0016J\u000e\u0010\n\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;",
        "",
        "<init>",
        "()V",
        "getView",
        "view",
        "Lcom/apple/mediaservices/amskit/bindings/IView;",
        "Lcom/apple/mediaservices/amskit/bindings/IViewColor;",
        "Lcom/apple/mediaservices/amskit/bindings/IWindow;",
        "Lcom/apple/mediaservices/amskit/bindings/IWindowScene;",
        "getInternalView",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;",
        "Lcom/apple/mediaservices/amskit/bindings/INavigationBar;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
        "Lcom/apple/mediaservices/amskit/bindings/IWebView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;",
        "Lcom/apple/mediaservices/amskit/bindings/INavigationView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
        "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;",
        "Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;-><init>()V

    return-void
.end method

.method private final getView(Lcom/apple/mediaservices/amskit/bindings/IView;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;->access$getView(Lcom/apple/mediaservices/amskit/bindings/IView;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final getView(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IViewColor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation

    .line 2
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;->access$getView(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final getView(Lcom/apple/mediaservices/amskit/bindings/IWindow;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IWindow;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation

    .line 3
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;->access$getView(Lcom/apple/mediaservices/amskit/bindings/IWindow;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final getView(Lcom/apple/mediaservices/amskit/bindings/IWindowScene;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IWindowScene;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation

    .line 4
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;->access$getView(Lcom/apple/mediaservices/amskit/bindings/IWindowScene;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final getInternalView(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;)Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;
    .locals 9

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getView(Lcom/apple/mediaservices/amskit/bindings/IView;)Ljava/lang/Object;

    move-result-object p0

    .line 51
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;

    if-eqz p1, :cond_0

    .line 52
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;

    return-object p0

    .line 53
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 54
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 55
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    const/16 v7, 0x38

    const/4 v8, 0x0

    .line 56
    const-string v3, "view is not instance of IView"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    throw v0
.end method

.method public final getInternalView(Lcom/apple/mediaservices/amskit/bindings/INavigationBar;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;
    .locals 9

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getView(Lcom/apple/mediaservices/amskit/bindings/IView;)Ljava/lang/Object;

    move-result-object p0

    .line 2
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    if-eqz p1, :cond_0

    .line 3
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    return-object p0

    .line 4
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 5
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 6
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    const/16 v7, 0x38

    const/4 v8, 0x0

    .line 7
    const-string v3, "view is not instance of IView"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    throw v0
.end method

.method public final getInternalView(Lcom/apple/mediaservices/amskit/bindings/INavigationView;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;
    .locals 9

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getView(Lcom/apple/mediaservices/amskit/bindings/IView;)Ljava/lang/Object;

    move-result-object p0

    .line 23
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    if-eqz p1, :cond_0

    .line 24
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    return-object p0

    .line 25
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 26
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 27
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    const/16 v7, 0x38

    const/4 v8, 0x0

    .line 28
    const-string v3, "view is not instance of IView"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    throw v0
.end method

.method public final getInternalView(Lcom/apple/mediaservices/amskit/bindings/IView;)Lcom/apple/mediaservices/amskit/webcontainers/IView;
    .locals 9

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getView(Lcom/apple/mediaservices/amskit/bindings/IView;)Ljava/lang/Object;

    move-result-object p0

    .line 9
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/IView;

    if-eqz p1, :cond_0

    .line 10
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/IView;

    return-object p0

    .line 11
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 12
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 13
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    const/16 v7, 0x38

    const/4 v8, 0x0

    .line 14
    const-string v3, "view is not instance of IView"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    throw v0
.end method

.method public final getInternalView(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;
    .locals 9

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getView(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)Ljava/lang/Object;

    move-result-object p0

    .line 30
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;

    if-eqz p1, :cond_0

    .line 31
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;

    return-object p0

    .line 32
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 33
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 34
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    const/16 v7, 0x38

    const/4 v8, 0x0

    .line 35
    const-string v3, "view is not instance of IView"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    throw v0
.end method

.method public final getInternalView(Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;)Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;
    .locals 9

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getView(Lcom/apple/mediaservices/amskit/bindings/IView;)Ljava/lang/Object;

    move-result-object p0

    .line 58
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;

    if-eqz p1, :cond_0

    .line 59
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;

    return-object p0

    .line 60
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 61
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 62
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    const/16 v7, 0x38

    const/4 v8, 0x0

    .line 63
    const-string v3, "view is not instance of IView"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    throw v0
.end method

.method public final getInternalView(Lcom/apple/mediaservices/amskit/bindings/IWebView;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;
    .locals 9

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getView(Lcom/apple/mediaservices/amskit/bindings/IView;)Ljava/lang/Object;

    move-result-object p0

    .line 16
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    if-eqz p1, :cond_0

    .line 17
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    return-object p0

    .line 18
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 19
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 20
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    const/16 v7, 0x38

    const/4 v8, 0x0

    .line 21
    const-string v3, "view is not instance of IView"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    throw v0
.end method

.method public final getInternalView(Lcom/apple/mediaservices/amskit/bindings/IWindow;)Lcom/apple/mediaservices/amskit/webcontainers/IWindow;
    .locals 9

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getView(Lcom/apple/mediaservices/amskit/bindings/IWindow;)Ljava/lang/Object;

    move-result-object p0

    .line 37
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/IWindow;

    if-eqz p1, :cond_0

    .line 38
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/IWindow;

    return-object p0

    .line 39
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 40
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 41
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    const/16 v7, 0x38

    const/4 v8, 0x0

    .line 42
    const-string v3, "view is not instance of IView"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    throw v0
.end method

.method public final getInternalView(Lcom/apple/mediaservices/amskit/bindings/IWindowScene;)Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;
    .locals 9

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getView(Lcom/apple/mediaservices/amskit/bindings/IWindowScene;)Ljava/lang/Object;

    move-result-object p0

    .line 44
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;

    if-eqz p1, :cond_0

    .line 45
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;

    return-object p0

    .line 46
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 47
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 48
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    const/16 v7, 0x38

    const/4 v8, 0x0

    .line 49
    const-string v3, "view is not instance of IView"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    throw v0
.end method
