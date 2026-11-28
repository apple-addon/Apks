.class public final Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1;
.super Landroid/webkit/WebViewClient;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->createWebViewClient(Landroid/content/Context;)Landroid/webkit/WebViewClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u000bJ#\u0010\r\u001a\u00020\u000c2\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "com/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1",
        "Landroid/webkit/WebViewClient;",
        "Landroid/webkit/WebView;",
        "view",
        "Landroid/webkit/WebResourceRequest;",
        "request",
        "Landroid/webkit/WebResourceResponse;",
        "shouldInterceptRequest",
        "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;",
        "",
        "url",
        "(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;",
        "",
        "onPageFinished",
        "(Landroid/webkit/WebView;Ljava/lang/String;)V",
        "LC5/b;",
        "assetLoader",
        "LC5/b;",
        "getAssetLoader",
        "()LC5/b;",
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


# instance fields
.field private final assetLoader:LC5/b;

.field final synthetic this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;)V
    .locals 3

    .line 1
    iput-object p2, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p2, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v0, LC5/b$a;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, LD5/c;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, v1, LD5/c;->a:Landroid/content/Context;

    .line 22
    .line 23
    iput-object v1, v0, LC5/b$a;->a:LD5/c;

    .line 24
    .line 25
    new-instance p1, Lw2/b;

    .line 26
    .line 27
    const-string v1, "/"

    .line 28
    .line 29
    invoke-direct {p1, v1, v0}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    new-instance p1, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Lw2/b;

    .line 55
    .line 56
    iget-object v1, v0, Lw2/b;->a:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v1, Ljava/lang/String;

    .line 59
    .line 60
    iget-object v0, v0, Lw2/b;->b:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, LC5/b$b;

    .line 63
    .line 64
    new-instance v2, LC5/b$c;

    .line 65
    .line 66
    invoke-direct {v2, v1, v0}, LC5/b$c;-><init>(Ljava/lang/String;LC5/b$b;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    new-instance p2, LC5/b;

    .line 74
    .line 75
    invoke-direct {p2, p1}, LC5/b;-><init>(Ljava/util/ArrayList;)V

    .line 76
    .line 77
    .line 78
    iput-object p2, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1;->assetLoader:LC5/b;

    .line 79
    .line 80
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1;->onPageFinished$lambda$0(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final onPageFinished$lambda$0(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;->onPageLoadComplete()V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method


# virtual methods
.method public final getAssetLoader()LC5/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1;->assetLoader:LC5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 5
    .line 6
    const/4 p2, 0x1

    .line 7
    invoke-static {p1, p2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$setPageLoaded$p(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Z)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 11
    .line 12
    new-instance p1, Lcom/apple/android/music/player2/A0;

    .line 13
    .line 14
    const/4 p2, 0x3

    .line 15
    invoke-direct {p1, p2}, Lcom/apple/android/music/player2/A0;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$notifyListeners(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Loi/l;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "request"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getTAG$cp()Ljava/lang/String;

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1;->assetLoader:LC5/b;

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p0, p1}, LC5/b;->a(Landroid/net/Uri;)Landroid/webkit/WebResourceResponse;

    move-result-object p0

    return-object p0
.end method

.method public shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "url"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-static {}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 4
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createWebViewClient$1;->assetLoader:LC5/b;

    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p0, p1}, LC5/b;->a(Landroid/net/Uri;)Landroid/webkit/WebResourceResponse;

    move-result-object p0

    return-object p0
.end method
