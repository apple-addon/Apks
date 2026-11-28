.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u001a?\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a/\u0010\u001a\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0016\u0008\u0002\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\u000c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\"\u0014\u0010!\u001a\u00020 8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"\"\u0014\u0010#\u001a\u00020\u00178\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008#\u0010$\"\u0014\u0010%\u001a\u00020\u00178\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008%\u0010$\"\u0014\u0010&\u001a\u00020 8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008&\u0010\"\u00a8\u0006\'"
    }
    d2 = {
        "Ljava/net/URL;",
        "url",
        "Landroid/webkit/WebResourceRequest;",
        "request",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;",
        "webContainerScripts",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bag",
        "",
        "injectScripts",
        "Landroid/webkit/WebResourceResponse;",
        "handleAMSUrlInterception",
        "(Ljava/net/URL;Landroid/webkit/WebResourceRequest;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Z)Landroid/webkit/WebResourceResponse;",
        "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
        "response",
        "",
        "applySetCookieHeaders",
        "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V",
        "toWebResourceResponseInjectScripts",
        "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;)Landroid/webkit/WebResourceResponse;",
        "Lkotlin/Function1;",
        "",
        "Ljava/io/InputStream;",
        "getBody",
        "toWebResourceResponse",
        "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/l;)Landroid/webkit/WebResourceResponse;",
        "",
        "error",
        "errorWebResourceResponse",
        "(Ljava/lang/Throwable;)Landroid/webkit/WebResourceResponse;",
        "",
        "MAX_PROGRESS",
        "I",
        "AMSKIT_URL_SCHEME",
        "Ljava/lang/String;",
        "TAG",
        "AMS_NETWORK_ERROR_STATUS_CODE",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final AMSKIT_URL_SCHEME:Ljava/lang/String; = "amskit"

.field private static final AMS_NETWORK_ERROR_STATUS_CODE:I = 0x1f6

.field private static final MAX_PROGRESS:I = 0x64

.field private static final TAG:Ljava/lang/String; = "UIKitAndroidWebView"


# direct methods
.method public static synthetic a(Lkotlin/Pair;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->toWebResourceResponse$lambda$2(Lkotlin/Pair;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$errorWebResourceResponse(Ljava/lang/Throwable;)Landroid/webkit/WebResourceResponse;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->errorWebResourceResponse(Ljava/lang/Throwable;)Landroid/webkit/WebResourceResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$handleAMSUrlInterception(Ljava/net/URL;Landroid/webkit/WebResourceRequest;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Z)Landroid/webkit/WebResourceResponse;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->handleAMSUrlInterception(Ljava/net/URL;Landroid/webkit/WebResourceRequest;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Z)Landroid/webkit/WebResourceResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$toWebResourceResponseInjectScripts(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;)Landroid/webkit/WebResourceResponse;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->toWebResourceResponseInjectScripts(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;)Landroid/webkit/WebResourceResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final applySetCookieHeaders(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V
    .locals 3

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getUrl()Ljava/net/URL;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "toString(...)"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {v0, v2}, Landroid/webkit/CookieManager;->setAcceptCookie(Z)V

    .line 25
    .line 26
    .line 27
    const-string v2, "Set-Cookie"

    .line 28
    .line 29
    invoke-virtual {p0, v2}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getHeader(Ljava/lang/String;)LFj/i;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p0}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v0, v1, v2}, Landroid/webkit/CookieManager;->setCookie(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    return-void
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Ljava/lang/String;)Ljava/io/InputStream;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->toWebResourceResponseInjectScripts$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Ljava/lang/String;)Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Ljava/lang/String;)Ljava/io/ByteArrayInputStream;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->toWebResourceResponse$lambda$1(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Ljava/lang/String;)Ljava/io/ByteArrayInputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final errorWebResourceResponse(Ljava/lang/Throwable;)Landroid/webkit/WebResourceResponse;
    .locals 7

    .line 1
    new-instance v0, Landroid/webkit/WebResourceResponse;

    .line 2
    .line 3
    sget-object v5, Lbi/y;->a:Lbi/y;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "AMS networking error: "

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 17
    .line 18
    invoke-virtual {v2, p0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0}, Lvi/d;->i()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    sget-object v1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 34
    .line 35
    new-instance v6, Ljava/io/ByteArrayInputStream;

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const-string v1, "getBytes(...)"

    .line 42
    .line 43
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {v6, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 47
    .line 48
    .line 49
    const/16 v3, 0x1f6

    .line 50
    .line 51
    const-string v4, "AMS Networking Error"

    .line 52
    .line 53
    const-string v1, "text/plain"

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-direct/range {v0 .. v6}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/io/InputStream;)V

    .line 57
    .line 58
    .line 59
    return-object v0
.end method

.method private static final handleAMSUrlInterception(Ljava/net/URL;Landroid/webkit/WebResourceRequest;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Z)Landroid/webkit/WebResourceResponse;
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;

    .line 2
    .line 3
    const/4 v7, 0x0

    .line 4
    move-object v2, p0

    .line 5
    move-object v4, p1

    .line 6
    move-object v6, p2

    .line 7
    move-object v1, p3

    .line 8
    move-object v3, p4

    .line 9
    move v5, p5

    .line 10
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Landroid/webkit/WebResourceRequest;ZLcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lei/f;->a:Lei/f;

    .line 14
    .line 15
    invoke-static {p0, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Landroid/webkit/WebResourceResponse;

    .line 20
    .line 21
    return-object p0
.end method

.method public static final toWebResourceResponse(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/l;)Landroid/webkit/WebResourceResponse;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "+",
            "Ljava/io/InputStream;",
            ">;)",
            "Landroid/webkit/WebResourceResponse;"
        }
    .end annotation

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "getBody"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "Content-Type"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getHeader(Ljava/lang/String;)LFj/i;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, LFj/t;->E(LFj/i;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/16 v1, 0x3b

    .line 26
    .line 27
    invoke-static {v0, v1}, LGj/A;->h0(Ljava/lang/String;C)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :goto_0
    move-object v2, v0

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    const/4 v0, 0x0

    .line 42
    goto :goto_0

    .line 43
    :goto_1
    const-string v0, "Content-Encoding"

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getHeader(Ljava/lang/String;)LFj/i;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, LFj/t;->E(LFj/i;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    move-object v3, v0

    .line 54
    check-cast v3, Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeSuccessful()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    const-string v0, "OK"

    .line 63
    .line 64
    :goto_2
    move-object v5, v0

    .line 65
    goto :goto_3

    .line 66
    :cond_1
    const-string v0, "Error"

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :goto_3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getAllHeaders()LFj/i;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    new-instance v1, LO/u;

    .line 74
    .line 75
    const/4 v4, 0x4

    .line 76
    invoke-direct {v1, v4}, LO/u;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-static {v0, v1}, LFj/t;->C(LFj/i;Loi/l;)LFj/e;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 84
    .line 85
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 86
    .line 87
    .line 88
    new-instance v4, LFj/e$a;

    .line 89
    .line 90
    invoke-direct {v4, v0}, LFj/e$a;-><init>(LFj/e;)V

    .line 91
    .line 92
    .line 93
    :goto_4
    invoke-virtual {v4}, LFj/e$a;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_3

    .line 98
    .line 99
    invoke-virtual {v4}, LFj/e$a;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Lkotlin/Pair;

    .line 104
    .line 105
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    check-cast v6, Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v1, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    if-nez v7, :cond_2

    .line 116
    .line 117
    new-instance v7, Ljava/util/ArrayList;

    .line 118
    .line 119
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-interface {v1, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    :cond_2
    check-cast v7, Ljava/util/List;

    .line 126
    .line 127
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Ljava/lang/String;

    .line 132
    .line 133
    invoke-interface {v7, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_3
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 138
    .line 139
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    invoke-static {v0}, Lbi/G;->n(I)I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    invoke-direct {v6, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Ljava/lang/Iterable;

    .line 155
    .line 156
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-eqz v1, :cond_4

    .line 165
    .line 166
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    check-cast v1, Ljava/util/Map$Entry;

    .line 171
    .line 172
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    check-cast v1, Ljava/util/List;

    .line 181
    .line 182
    move-object v7, v1

    .line 183
    check-cast v7, Ljava/lang/Iterable;

    .line 184
    .line 185
    const/4 v10, 0x0

    .line 186
    const/4 v11, 0x0

    .line 187
    const-string v8, ", "

    .line 188
    .line 189
    const/4 v9, 0x0

    .line 190
    const/16 v12, 0x3e

    .line 191
    .line 192
    invoke-static/range {v7 .. v12}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-interface {v6, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    goto :goto_5

    .line 200
    :cond_4
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->applySetCookieHeaders(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V

    .line 201
    .line 202
    .line 203
    invoke-interface {p1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    move-object v7, p1

    .line 208
    check-cast v7, Ljava/io/InputStream;

    .line 209
    .line 210
    new-instance v1, Landroid/webkit/WebResourceResponse;

    .line 211
    .line 212
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    invoke-direct/range {v1 .. v7}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/io/InputStream;)V

    .line 217
    .line 218
    .line 219
    return-object v1
.end method

.method public static synthetic toWebResourceResponse$default(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/l;ILjava/lang/Object;)Landroid/webkit/WebResourceResponse;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    new-instance p1, LCk/j0;

    .line 6
    .line 7
    const/4 p2, 0x2

    .line 8
    invoke-direct {p1, p0, p2}, LCk/j0;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->toWebResourceResponse(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/l;)Landroid/webkit/WebResourceResponse;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final toWebResourceResponse$lambda$1(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Ljava/lang/String;)Ljava/io/ByteArrayInputStream;
    .locals 0

    .line 1
    new-instance p1, Ljava/io/ByteArrayInputStream;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getBody()[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {p1, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method private static final toWebResourceResponse$lambda$2(Lkotlin/Pair;)Z
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "Set-Cookie"

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {p0, v0, v1}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method private static final toWebResourceResponseInjectScripts(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;)Landroid/webkit/WebResourceResponse;
    .locals 2

    .line 1
    new-instance v0, LW/t;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p1, v1, p0}, LW/t;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->toWebResourceResponse(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/l;)Landroid/webkit/WebResourceResponse;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final toWebResourceResponseInjectScripts$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Ljava/lang/String;)Ljava/io/InputStream;
    .locals 2

    .line 1
    const-string v0, "text/html"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {p2, v0, v1}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->getScriptsAsHTMLTags()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    sget-object p2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 15
    .line 16
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string p2, "getBytes(...)"

    .line 23
    .line 24
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v0, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 28
    .line 29
    .line 30
    new-instance p0, Ljava/io/SequenceInputStream;

    .line 31
    .line 32
    new-instance p2, Ljava/io/ByteArrayInputStream;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getBody()[B

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-direct {p2, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p0, v0, p2}, Ljava/io/SequenceInputStream;-><init>(Ljava/io/InputStream;Ljava/io/InputStream;)V

    .line 42
    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_0
    new-instance p0, Ljava/io/ByteArrayInputStream;

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getBody()[B

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {p0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 52
    .line 53
    .line 54
    return-object p0
.end method
