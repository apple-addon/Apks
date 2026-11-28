.class public final Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J,\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;",
        "didReceiveAction",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "view",
        "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;",
        "action",
        "",
        "body",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "didRedirectToSchemeWithURL",
        "",
        "url",
        "Ljava/net/URL;",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;->didReceiveAction$lambda$0(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final didReceiveAction$lambda$0(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final didReceiveAction(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler$didReceiveAction$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler$didReceiveAction$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler$didReceiveAction$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler$didReceiveAction$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler$didReceiveAction$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler$didReceiveAction$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler$didReceiveAction$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler$didReceiveAction$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p4, p0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebViewKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;)Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebView;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    invoke-virtual {p4, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;->didReceiveAction(Lcom/apple/mediaservices/amskit/bindings/ISandboxedWebView;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;

    .line 66
    .line 67
    iput v3, v0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler$didReceiveAction$1;->label:I

    .line 68
    .line 69
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p4

    .line 73
    if-ne p4, v1, :cond_3

    .line 74
    .line 75
    return-object v1

    .line 76
    :cond_3
    :goto_1
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 77
    .line 78
    new-instance p0, LFj/o;

    .line 79
    .line 80
    const/16 p1, 0x9

    .line 81
    .line 82
    invoke-direct {p0, p1}, LFj/o;-><init>(I)V

    .line 83
    .line 84
    .line 85
    invoke-static {p4, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0
.end method

.method public final didRedirectToSchemeWithURL(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;Ljava/net/URL;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "url"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebViewKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;)Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebView;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p2}, Lcom/apple/mediaservices/amskit/bindings/AMSURLKt;->toAMSURL(Ljava/net/URL;)Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;->didRedirectToSchemeWithURL(Lcom/apple/mediaservices/amskit/bindings/ISandboxedWebView;Lcom/apple/mediaservices/amskit/bindings/AMSURL;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;

    .line 2
    .line 3
    return-object p0
.end method
