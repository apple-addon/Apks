.class public final Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion$make$1;
.super Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion;->make(Loi/p;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;)Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\u0008"
    }
    d2 = {
        "com/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion$make$1",
        "Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;",
        "call",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebAction;",
        "jsObject",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "context",
        "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;",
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
.field final synthetic $amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field final synthetic $func:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic $scope:LNj/G;


# direct methods
.method public constructor <init>(Loi/p;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "-",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            "+",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
            ">;>;",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "LNj/G;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion$make$1;->$func:Loi/p;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion$make$1;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion$make$1;->$scope:LNj/G;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public call(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebAction;
    .locals 5

    .line 1
    const-string v0, "jsObject"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion$make$1;->$func:Loi/p;

    .line 12
    .line 13
    new-instance v1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 14
    .line 15
    invoke-direct {v1, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    .line 16
    .line 17
    .line 18
    new-instance v2, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion$make$1;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 21
    .line 22
    iget-object v4, p0, Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion$make$1;->$scope:LNj/G;

    .line 23
    .line 24
    invoke-direct {v2, v3, v4, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, v1, v2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 32
    .line 33
    instance-of v1, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion$make$1;->$scope:LNj/G;

    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion$make$1;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 48
    .line 49
    invoke-static {v0, p1, p2, v1, p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebActionKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;)Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    :try_start_0
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebAction;

    .line 54
    .line 55
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    const/4 p2, 0x0

    .line 59
    invoke-static {p0, p2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    return-object p1

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 65
    :catchall_1
    move-exception p2

    .line 66
    invoke-static {p0, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    throw p2

    .line 70
    :cond_0
    instance-of p0, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 71
    .line 72
    if-eqz p0, :cond_1

    .line 73
    .line 74
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebAction;

    .line 81
    .line 82
    sget-object p2, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 83
    .line 84
    invoke-virtual {p2, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 89
    .line 90
    .line 91
    return-object p1

    .line 92
    :cond_1
    new-instance p0, Lai/n;

    .line 93
    .line 94
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 95
    .line 96
    .line 97
    throw p0
.end method
