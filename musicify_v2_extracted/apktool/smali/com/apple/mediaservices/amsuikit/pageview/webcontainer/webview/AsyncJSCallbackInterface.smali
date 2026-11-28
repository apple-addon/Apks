.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00082\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0087@\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00082\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u0017\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR,\u0010\"\u001a\u001a\u0012\u0004\u0012\u00020\u0008\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\n0!0 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;",
        "",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;",
        "webView",
        "LNj/G;",
        "scope",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;LNj/G;)V",
        "",
        "id",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "result",
        "",
        "handleCallServiceResponse",
        "(ILcom/apple/mediaservices/amskit/bindings/Expected;)V",
        "",
        "js",
        "callAsyncJavaScriptRaw",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "json",
        "callServiceResponse",
        "(ILjava/lang/String;)V",
        "errorMessage",
        "callServiceError",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;",
        "LNj/G;",
        "LZj/a;",
        "mutex",
        "LZj/a;",
        "idCounter",
        "I",
        "",
        "LNj/r;",
        "callServiceResultMap",
        "Ljava/util/Map;",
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
.field private final callServiceResultMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LNj/r<",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private idCounter:I

.field private final mutex:LZj/a;

.field private final scope:LNj/G;

.field private final webView:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;LNj/G;)V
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->webView:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->scope:LNj/G;

    .line 17
    .line 18
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->mutex:LZj/a;

    .line 23
    .line 24
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->callServiceResultMap:Ljava/util/Map;

    .line 30
    .line 31
    return-void
.end method

.method public static final synthetic access$getCallServiceResultMap$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->callServiceResultMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMutex$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;)LZj/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->mutex:LZj/a;

    .line 2
    .line 3
    return-object p0
.end method

.method private final handleCallServiceResponse(ILcom/apple/mediaservices/amskit/bindings/Expected;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->scope:LNj/G;

    .line 2
    .line 3
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 4
    .line 5
    sget-object v1, LXj/b;->b:LXj/b;

    .line 6
    .line 7
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$handleCallServiceResponse$1;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v2, p0, p1, p2, v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$handleCallServiceResponse$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;ILcom/apple/mediaservices/amskit/bindings/Expected;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x2

    .line 14
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final callAsyncJavaScriptRaw(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x3

    .line 33
    const/4 v5, 0x2

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v3, :cond_3

    .line 38
    .line 39
    if-eq v2, v5, :cond_2

    .line 40
    .line 41
    if-ne v2, v4, :cond_1

    .line 42
    .line 43
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-object p2

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget p1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->I$0:I

    .line 56
    .line 57
    iget-object v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->L$0:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v2, LNj/r;

    .line 60
    .line 61
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_2

    .line 65
    .line 66
    :cond_3
    iget-object p1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->L$2:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p1, LZj/a;

    .line 69
    .line 70
    iget-object v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->L$1:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v2, LNj/r;

    .line 73
    .line 74
    iget-object v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->L$0:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v3, Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    new-instance p2, LNj/s;

    .line 86
    .line 87
    invoke-direct {p2}, LNj/s;-><init>()V

    .line 88
    .line 89
    .line 90
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->mutex:LZj/a;

    .line 91
    .line 92
    iput-object p1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->L$0:Ljava/lang/Object;

    .line 93
    .line 94
    iput-object p2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->L$1:Ljava/lang/Object;

    .line 95
    .line 96
    iput-object v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->L$2:Ljava/lang/Object;

    .line 97
    .line 98
    iput v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->label:I

    .line 99
    .line 100
    invoke-interface {v2, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    if-ne v3, v1, :cond_5

    .line 105
    .line 106
    goto/16 :goto_3

    .line 107
    .line 108
    :cond_5
    move-object v3, p1

    .line 109
    move-object p1, v2

    .line 110
    move-object v2, p2

    .line 111
    :goto_1
    :try_start_0
    iget p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->idCounter:I

    .line 112
    .line 113
    add-int/lit8 v7, p2, 0x1

    .line 114
    .line 115
    iput v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->idCounter:I

    .line 116
    .line 117
    new-instance v7, Ljava/lang/Integer;

    .line 118
    .line 119
    invoke-direct {v7, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 120
    .line 121
    .line 122
    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->callServiceResultMap:Ljava/util/Map;

    .line 123
    .line 124
    invoke-interface {v8, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 125
    .line 126
    .line 127
    invoke-interface {p1, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    new-instance p1, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    const-string v7, "\n            (()=>{\n                (async () => {\n                    "

    .line 133
    .line 134
    invoke-direct {p1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string v3, "\n                })()\n                .then((result)=> {\n                    AMSCoreCallService.callServiceResponse("

    .line 141
    .line 142
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string v3, ", result ? JSON.stringify(result) : null)\n                }).catch((e)=> {\n                    AMSCoreCallService.callServiceError("

    .line 149
    .line 150
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string v3, ", e.toString())\n                });\n                return 0;\n            })();\n        "

    .line 157
    .line 158
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-static {p1}, LGj/s;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->webView:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 170
    .line 171
    iput-object v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->L$0:Ljava/lang/Object;

    .line 172
    .line 173
    iput-object v6, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->L$1:Ljava/lang/Object;

    .line 174
    .line 175
    iput-object v6, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->L$2:Ljava/lang/Object;

    .line 176
    .line 177
    iput p2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->I$0:I

    .line 178
    .line 179
    iput v5, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->label:I

    .line 180
    .line 181
    invoke-virtual {v3, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;->evaluateJavascriptAsync(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    if-ne p1, v1, :cond_6

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_6
    move v9, p2

    .line 189
    move-object p2, p1

    .line 190
    move p1, v9

    .line 191
    :goto_2
    check-cast p2, Ljava/lang/String;

    .line 192
    .line 193
    const-string v3, "0"

    .line 194
    .line 195
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    if-nez v3, :cond_7

    .line 200
    .line 201
    new-instance v3, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    const-string v5, "JS failed to execute. Result="

    .line 204
    .line 205
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->callServiceError(ILjava/lang/String;)V

    .line 216
    .line 217
    .line 218
    :cond_7
    iput-object v6, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->L$0:Ljava/lang/Object;

    .line 219
    .line 220
    iput v4, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1;->label:I

    .line 221
    .line 222
    invoke-interface {v2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    if-ne p0, v1, :cond_8

    .line 227
    .line 228
    :goto_3
    return-object v1

    .line 229
    :cond_8
    return-object p0

    .line 230
    :catchall_0
    move-exception p0

    .line 231
    invoke-interface {p1, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    throw p0
.end method

.method public final callServiceError(ILjava/lang/String;)V
    .locals 10
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "errorMessage"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 7
    .line 8
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->unknown:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 9
    .line 10
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 11
    .line 12
    const/16 v8, 0x38

    .line 13
    .line 14
    const/4 v9, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    move-object v4, p2

    .line 19
    invoke-direct/range {v1 .. v9}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 20
    .line 21
    .line 22
    sget-object p2, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 23
    .line 24
    invoke-virtual {p2, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->handleCallServiceResponse(ILcom/apple/mediaservices/amskit/bindings/Expected;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final callServiceResponse(ILjava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    sget-object p2, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 4
    .line 5
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Ljava/lang/Void;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;

    .line 17
    .line 18
    invoke-virtual {v0, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    :goto_0
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;->handleCallServiceResponse(ILcom/apple/mediaservices/amskit/bindings/Expected;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
