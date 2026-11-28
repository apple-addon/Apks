.class final Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;
.super Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;",
        "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "jsObject",
        "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;",
        "context",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
        "clientImplementation",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;)V",
        "self",
        "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;",
        "runActionAndroid",
        "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "getAmsKit",
        "()Lcom/apple/mediaservices/amskit/AMSKit;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
        "getClientImplementation",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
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
.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field private final clientImplementation:Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;)V
    .locals 1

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
    const-string v0, "scope"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "amsKit"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "clientImplementation"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V

    .line 27
    .line 28
    .line 29
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;->scope:LNj/G;

    .line 30
    .line 31
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 32
    .line 33
    iput-object p5, p0, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;->clientImplementation:Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getClientImplementation()Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;->clientImplementation:Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public runActionAndroid(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;
    .locals 4

    .line 1
    const-string v0, "self"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;->scope:LNj/G;

    .line 11
    .line 12
    invoke-direct {v0, p1, v1, v2}, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;-><init>(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;->scope:LNj/G;

    .line 20
    .line 21
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl$runActionAndroid$1;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v2, p0, v0, p1, v3}, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl$runActionAndroid$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v1, p1, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string p1, "takeTask(...)"

    .line 38
    .line 39
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method
