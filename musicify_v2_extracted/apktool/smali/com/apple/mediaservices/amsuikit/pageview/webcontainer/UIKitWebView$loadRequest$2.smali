.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;->loadRequest(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$loadRequest$2"
    f = "UIKitWebView.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "webView",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $request:Lcom/apple/mediaservices/amskit/network/HTTPRequest;

.field final synthetic $response:Lcom/apple/mediaservices/amskit/network/HTTPResponse;

.field synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
            "Lcom/apple/mediaservices/amskit/network/HTTPRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$response:Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$request:Lcom/apple/mediaservices/amskit/network/HTTPRequest;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$response:Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$request:Lcom/apple/mediaservices/amskit/network/HTTPRequest;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;-><init>(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->invoke(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    move-object v0, p1

    .line 13
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$response:Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$request:Lcom/apple/mediaservices/amskit/network/HTTPRequest;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->getUrl()Ljava/net/URL;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$request:Lcom/apple/mediaservices/amskit/network/HTTPRequest;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->getUrl()Ljava/net/URL;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Ljava/net/URL;->toExternalForm()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v1, "toExternalForm(...)"

    .line 39
    .line 40
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$request:Lcom/apple/mediaservices/amskit/network/HTTPRequest;

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->getHeaders()LFj/i;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string v1, "<this>"

    .line 50
    .line 51
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 55
    .line 56
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-interface {p0}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_0

    .line 68
    .line 69
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Lkotlin/Pair;

    .line 74
    .line 75
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_0
    invoke-static {v1}, Lbi/H;->u(Ljava/util/LinkedHashMap;)Ljava/util/Map;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-interface {v0, p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;->loadUrlWithAMSScripts(Ljava/lang/String;Ljava/util/Map;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_1
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getBody()[B

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {p1}, LGj/w;->w([B)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$request:Lcom/apple/mediaservices/amskit/network/HTTPRequest;

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->getUrl()Ljava/net/URL;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$response:Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 113
    .line 114
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 115
    .line 116
    .line 117
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 118
    .line 119
    .line 120
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$response:Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 121
    .line 122
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/utils/HTTPResourceTypeKt;->extractResourceType(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amsuikit/utils/HTTPResourceType;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/utils/HTTPResourceType;->component1()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/utils/HTTPResourceType;->component2()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$loadRequest$2;->$response:Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 135
    .line 136
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getUrl()Ljava/net/URL;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    const/4 v5, 0x0

    .line 141
    invoke-interface/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;->loadDataWithBaseURLWithAMSScripts(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)V

    .line 142
    .line 143
    .line 144
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    return-object p0

    .line 147
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 148
    .line 149
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 150
    .line 151
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw p0
.end method
