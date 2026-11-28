.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->handleAMSUrlInterception(Ljava/net/URL;Landroid/webkit/WebResourceRequest;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Z)Landroid/webkit/WebResourceResponse;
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
        "Landroid/webkit/WebResourceResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1"
    f = "UIKitAndroidWebView.kt"
    l = {
        0x17c,
        0x183
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "Landroid/webkit/WebResourceResponse;",
        "<anonymous>",
        "(LNj/G;)Landroid/webkit/WebResourceResponse;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field final synthetic $bag:Lcom/apple/mediaservices/amskit/bag/Bag;

.field final synthetic $injectScripts:Z

.field final synthetic $request:Landroid/webkit/WebResourceRequest;

.field final synthetic $url:Ljava/net/URL;

.field final synthetic $webContainerScripts:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;

.field L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Landroid/webkit/WebResourceRequest;ZLcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Ljava/net/URL;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Landroid/webkit/WebResourceRequest;",
            "Z",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$url:Ljava/net/URL;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$request:Landroid/webkit/WebResourceRequest;

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$injectScripts:Z

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$webContainerScripts:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$url:Ljava/net/URL;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$request:Landroid/webkit/WebResourceRequest;

    .line 10
    .line 11
    iget-boolean v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$injectScripts:Z

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$webContainerScripts:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Landroid/webkit/WebResourceRequest;ZLcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroid/webkit/WebResourceResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v2, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto/16 :goto_3

    .line 18
    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto/16 :goto_6

    .line 21
    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->L$0:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 33
    .line 34
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :try_start_2
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    sget-object p1, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;->Companion:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;

    .line 48
    .line 49
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$url:Ljava/net/URL;

    .line 50
    .line 51
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 52
    .line 53
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$request:Landroid/webkit/WebResourceRequest;

    .line 54
    .line 55
    new-instance v7, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    .line 56
    .line 57
    invoke-direct {v7, p1, v5, v1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;-><init>(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 58
    .line 59
    .line 60
    sget-object v5, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Get:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 61
    .line 62
    invoke-virtual {v7, v5}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->setMethod(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v6}, Landroid/webkit/WebResourceRequest;->getRequestHeaders()Ljava/util/Map;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    const-string v6, "getRequestHeaders(...)"

    .line 70
    .line 71
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_3

    .line 87
    .line 88
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    check-cast v6, Ljava/util/Map$Entry;

    .line 93
    .line 94
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    check-cast v8, Ljava/lang/String;

    .line 99
    .line 100
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    check-cast v6, Ljava/lang/String;

    .line 105
    .line 106
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v7, v8, v6}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->withHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    invoke-virtual {p1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {v5, p1}, Landroid/webkit/CookieManager;->getCookie(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    if-eqz p1, :cond_4

    .line 126
    .line 127
    const-string v5, "Cookie"

    .line 128
    .line 129
    invoke-virtual {v7, v5, p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->withHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    :cond_4
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    sget-object v5, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;

    .line 137
    .line 138
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 139
    .line 140
    iput-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->L$0:Ljava/lang/Object;

    .line 141
    .line 142
    iput v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->label:I

    .line 143
    .line 144
    invoke-virtual {v5, v6, p1, p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    if-ne p1, v0, :cond_5

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_5
    :goto_1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 152
    .line 153
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$url:Ljava/net/URL;

    .line 154
    .line 155
    instance-of v5, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 156
    .line 157
    if-eqz v5, :cond_a

    .line 158
    .line 159
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 160
    .line 161
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    check-cast p1, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

    .line 166
    .line 167
    sget-object v2, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->Companion:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;

    .line 168
    .line 169
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 170
    .line 171
    new-instance v5, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;

    .line 172
    .line 173
    invoke-direct {v5, v2, v1}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    sget-object v2, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;

    .line 181
    .line 182
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 183
    .line 184
    iput-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->L$0:Ljava/lang/Object;

    .line 185
    .line 186
    iput v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->label:I

    .line 187
    .line 188
    invoke-virtual {v2, v5, p1, v1, p0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    if-ne p1, v0, :cond_6

    .line 193
    .line 194
    :goto_2
    return-object v0

    .line 195
    :cond_6
    :goto_3
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 196
    .line 197
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$url:Ljava/net/URL;

    .line 198
    .line 199
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 200
    .line 201
    if-eqz v1, :cond_8

    .line 202
    .line 203
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 204
    .line 205
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    check-cast p1, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 210
    .line 211
    iget-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$injectScripts:Z

    .line 212
    .line 213
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$webContainerScripts:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 214
    .line 215
    if-eqz v0, :cond_7

    .line 216
    .line 217
    :try_start_3
    invoke-static {p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->access$toWebResourceResponseInjectScripts(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;)Landroid/webkit/WebResourceResponse;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    goto :goto_4

    .line 222
    :catchall_1
    move-exception v0

    .line 223
    goto :goto_5

    .line 224
    :cond_7
    invoke-static {p1, v4, v3, v4}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->toWebResourceResponse$default(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/l;ILjava/lang/Object;)Landroid/webkit/WebResourceResponse;

    .line 225
    .line 226
    .line 227
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 228
    :goto_4
    :try_start_4
    invoke-static {p1, v4}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 229
    .line 230
    .line 231
    return-object v0

    .line 232
    :goto_5
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 233
    :catchall_2
    move-exception v1

    .line 234
    :try_start_6
    invoke-static {p1, v0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 235
    .line 236
    .line 237
    throw v1

    .line 238
    :cond_8
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 239
    .line 240
    if-eqz v1, :cond_9

    .line 241
    .line 242
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 243
    .line 244
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->access$errorWebResourceResponse(Ljava/lang/Throwable;)Landroid/webkit/WebResourceResponse;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    return-object p0

    .line 259
    :cond_9
    new-instance p1, Lai/n;

    .line 260
    .line 261
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 262
    .line 263
    .line 264
    throw p1

    .line 265
    :cond_a
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 266
    .line 267
    if-eqz v0, :cond_b

    .line 268
    .line 269
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 270
    .line 271
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->access$errorWebResourceResponse(Ljava/lang/Throwable;)Landroid/webkit/WebResourceResponse;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    return-object p0

    .line 286
    :cond_b
    new-instance p1, Lai/n;

    .line 287
    .line 288
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 289
    .line 290
    .line 291
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 292
    :goto_6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt$handleAMSUrlInterception$1;->$url:Ljava/net/URL;

    .line 293
    .line 294
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->access$errorWebResourceResponse(Ljava/lang/Throwable;)Landroid/webkit/WebResourceResponse;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    return-object p0
.end method
