.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;
.super Landroid/webkit/WebViewClient;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;-><init>(Landroid/content/Context;Landroid/content/Context;Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;LNj/G;Ljava/util/List;Lz0/q0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AMSKit;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001e\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\u000c\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a8\u0006\u0010"
    }
    d2 = {
        "com/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3",
        "Landroid/webkit/WebViewClient;",
        "onPageFinished",
        "",
        "view",
        "Landroid/webkit/WebView;",
        "url",
        "",
        "shouldInterceptRequest",
        "Landroid/webkit/WebResourceResponse;",
        "request",
        "Landroid/webkit/WebResourceRequest;",
        "onScaleChanged",
        "oldScale",
        "",
        "newScale",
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


# instance fields
.field final synthetic $webJSDataProvider:Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;

.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->$webJSDataProvider:Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;->getScope()LNj/G;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 8
    .line 9
    sget-object p2, LUj/q;->a:LOj/e;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3$onPageFinished$1;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->$webJSDataProvider:Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3$onPageFinished$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x2

    .line 20
    invoke-static {p1, p2, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onScaleChanged(Landroid/webkit/WebView;FF)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;->access$get_lastSetTopPaddingValue$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;->setPadding(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;
    .locals 6

    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    :try_start_0
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v0, p1

    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_1
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getMethod()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "GET"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-static {v0, v1, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_2
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v1, "amskit"

    .line 36
    .line 37
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const/16 v0, 0x8

    .line 52
    .line 53
    invoke-static {p1, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const-string v0, "decode(...)"

    .line 58
    .line 59
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-static {p1}, LGj/w;->w([B)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    new-instance v0, Ljava/net/URL;

    .line 67
    .line 68
    invoke-direct {v0, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 72
    .line 73
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;->access$getWebContainerScripts$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;->getBag()Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    const/4 v5, 0x1

    .line 90
    move-object v1, p2

    .line 91
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->access$handleAMSUrlInterception(Ljava/net/URL;Landroid/webkit/WebResourceRequest;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Z)Landroid/webkit/WebResourceResponse;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :cond_3
    move-object v1, p2

    .line 97
    invoke-interface {v1}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    const-string v0, "toString(...)"

    .line 106
    .line 107
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p2}, Landroid/webkit/URLUtil;->isNetworkUrl(Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    if-nez v0, :cond_4

    .line 115
    .line 116
    return-object p1

    .line 117
    :cond_4
    :try_start_1
    new-instance v0, Ljava/net/URL;

    .line 118
    .line 119
    invoke-direct {v0, p2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 120
    .line 121
    .line 122
    :try_start_2
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 123
    .line 124
    sget-object p2, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;->INSTANCE:Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;->getBag()Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p2, v0, p1}, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;->match(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    instance-of p2, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 135
    .line 136
    const/4 v3, 0x0

    .line 137
    if-eqz p2, :cond_6

    .line 138
    .line 139
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 140
    .line 141
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    check-cast p1, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;

    .line 146
    .line 147
    sget-object p2, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;->Web:Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;

    .line 148
    .line 149
    if-ne p1, p2, :cond_5

    .line 150
    .line 151
    invoke-interface {v1}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_5

    .line 156
    .line 157
    move v5, v2

    .line 158
    goto :goto_2

    .line 159
    :cond_5
    :goto_1
    move v5, v3

    .line 160
    goto :goto_2

    .line 161
    :cond_6
    instance-of p2, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 162
    .line 163
    if-eqz p2, :cond_7

    .line 164
    .line 165
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 166
    .line 167
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :goto_2
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 172
    .line 173
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;->access$getWebContainerScripts$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 178
    .line 179
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView$androidWebView$2$3;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 184
    .line 185
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;->getBag()Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->access$handleAMSUrlInterception(Ljava/net/URL;Landroid/webkit/WebResourceRequest;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Z)Landroid/webkit/WebResourceResponse;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    return-object p0

    .line 194
    :cond_7
    new-instance p0, Lai/n;

    .line 195
    .line 196
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 197
    .line 198
    .line 199
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 200
    :catch_0
    return-object p1

    .line 201
    :catchall_0
    move-exception v0

    .line 202
    move-object p0, v0

    .line 203
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->access$errorWebResourceResponse(Ljava/lang/Throwable;)Landroid/webkit/WebResourceResponse;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    return-object p0
.end method
