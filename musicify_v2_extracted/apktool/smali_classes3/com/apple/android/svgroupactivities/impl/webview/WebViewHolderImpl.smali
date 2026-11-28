.class public final Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010#\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 /2\u00020\u0001:\u0001/B\u0019\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ#\u0010\u000e\u001a\u00020\u00082\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00080\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u0011J\u0017\u0010\u001e\u001a\u00020\u00082\u0006\u0010\u001d\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ+\u0010\u001e\u001a\u00020\u00082\u0006\u0010\u001d\u001a\u00020\u00042\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u000bH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010!J\u000f\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u001c\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\u000c0(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010.\u00a8\u00060"
    }
    d2 = {
        "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;",
        "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;",
        "Landroid/content/Context;",
        "context",
        "",
        "clientName",
        "<init>",
        "(Landroid/content/Context;Ljava/lang/String;)V",
        "",
        "createAndInitWebView",
        "(Landroid/content/Context;)V",
        "Lkotlin/Function1;",
        "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;",
        "notify",
        "notifyListeners",
        "(Loi/l;)V",
        "clearListeners",
        "()V",
        "Landroid/webkit/WebView;",
        "createWebView",
        "(Landroid/content/Context;)Landroid/webkit/WebView;",
        "Landroid/webkit/WebViewClient;",
        "createWebViewClient",
        "(Landroid/content/Context;)Landroid/webkit/WebViewClient;",
        "listener",
        "addListener",
        "(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)V",
        "removeListener",
        "release",
        "call",
        "evaluateJavaScript",
        "(Ljava/lang/String;)V",
        "callback",
        "(Ljava/lang/String;Loi/l;)V",
        "",
        "isPageLoaded",
        "()Z",
        "Ljava/lang/String;",
        "webView",
        "Landroid/webkit/WebView;",
        "",
        "listeners",
        "Ljava/util/Set;",
        "LNj/G;",
        "mainScope",
        "LNj/G;",
        "Z",
        "Companion",
        "SV_GroupActivities_release"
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
.field public static final Companion:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion;

.field private static final DOMAIN:Ljava/lang/String; = "groupactivities.apple.com"

.field private static final TAG:Ljava/lang/String;

.field private static final URL:Ljava/lang/String; = "https://groupactivities.apple.com/index.html"


# instance fields
.field private final clientName:Ljava/lang/String;

.field private isPageLoaded:Z

.field private listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private final mainScope:LNj/G;

.field private webView:Landroid/webkit/WebView;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->Companion:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion;

    .line 8
    .line 9
    const-class v0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->TAG:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->clientName:Ljava/lang/String;

    .line 4
    new-instance p2, Ljava/util/LinkedHashSet;

    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p2, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->listeners:Ljava/util/Set;

    .line 5
    invoke-static {}, LNj/H;->b()LUj/d;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->mainScope:LNj/G;

    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->createAndInitWebView(Landroid/content/Context;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic a(Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->evaluateJavaScript$lambda$2(Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getWebView$p(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;)Landroid/webkit/WebView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->webView:Landroid/webkit/WebView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$notifyListeners(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->notifyListeners(Loi/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setPageLoaded$p(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->isPageLoaded:Z

    .line 2
    .line 3
    return-void
.end method

.method private final clearListeners()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->listeners:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Set;->clear()V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    monitor-exit v0

    .line 15
    throw p0
.end method

.method private final createAndInitWebView(Landroid/content/Context;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Landroid/webkit/WebView;->setWebContentsDebuggingEnabled(Z)V

    .line 3
    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->createWebView(Landroid/content/Context;)Landroid/webkit/WebView;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "https://groupactivities.apple.com/index.html"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;-><init>(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->clientName:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, v0, v1}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->webView:Landroid/webkit/WebView;

    .line 25
    .line 26
    return-void
.end method

.method private final createWebView(Landroid/content/Context;)Landroid/webkit/WebView;
    .locals 3

    .line 1
    new-instance v0, Landroid/webkit/WebView;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {v1, v2}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v1, v2}, Landroid/webkit/WebSettings;->setAllowFileAccessFromFileURLs(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1, v2}, Landroid/webkit/WebSettings;->setAllowUniversalAccessFromFileURLs(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1, v2}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1, v2}, Landroid/webkit/WebSettings;->setAllowContentAccess(Z)V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->createWebViewClient(Landroid/content/Context;)Landroid/webkit/WebViewClient;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {v0, p0}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method

.method private final createWebViewClient(Landroid/content/Context;)Landroid/webkit/WebViewClient;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1;-><init>(Landroid/content/Context;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final evaluateJavaScript$lambda$2(Ljava/lang/String;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private final notifyListeners(Loi/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->listeners:Ljava/util/Set;

    .line 5
    .line 6
    check-cast p0, Ljava/lang/Iterable;

    .line 7
    .line 8
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;

    .line 23
    .line 24
    invoke-interface {p1, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    monitor-exit v0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit v0

    .line 35
    throw p0
.end method


# virtual methods
.method public addListener(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->listeners:Ljava/util/Set;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    monitor-exit v0

    .line 18
    throw p0
.end method

.method public evaluateJavaScript(Ljava/lang/String;)V
    .locals 2

    const-string v0, "call"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, LC9/d;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LC9/d;-><init>(I)V

    invoke-virtual {p0, p1, v0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->evaluateJavaScript(Ljava/lang/String;Loi/l;)V

    return-void
.end method

.method public evaluateJavaScript(Ljava/lang/String;Loi/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "call"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->mainScope:LNj/G;

    new-instance v1, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;-><init>(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)V

    const/4 p0, 0x3

    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    return-void
.end method

.method public isPageLoaded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->isPageLoaded:Z

    .line 2
    .line 3
    return p0
.end method

.method public release()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->clearListeners()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->webView:Landroid/webkit/WebView;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->clientName:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->removeJavascriptInterface(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->webView:Landroid/webkit/WebView;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->isPageLoaded:Z

    .line 18
    .line 19
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->mainScope:LNj/G;

    .line 20
    .line 21
    invoke-static {p0, v0}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catch_0
    move-exception p0

    .line 26
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public removeListener(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->listeners:Ljava/util/Set;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    monitor-exit v0

    .line 18
    throw p0
.end method
