.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000b\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B!\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0016\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0086@\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00178F\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u001eR\u0011\u0010\"\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010!\u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;",
        "internal",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "LNj/G;",
        "scope",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)V",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "getPresentingSceneIdentifier",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "getAmsKit$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/AMSKit;",
        "LNj/G;",
        "getScope$AMSKit_fullRelease",
        "()LNj/G;",
        "",
        "",
        "getAcceptedResponseVersions",
        "()Ljava/util/List;",
        "acceptedResponseVersions",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "getContext",
        "()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "context",
        "getPresentingSceneBundleIdentifier",
        "()Ljava/lang/String;",
        "presentingSceneBundleIdentifier",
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

.field private final internal:Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "amsKit"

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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->internal:Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->scope:LNj/G;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final getAcceptedResponseVersions()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->internal:Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;->getAcceptedResponseVersions()Lcom/apple/mediaservices/amskit/bindings/LongVector;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/LongVector;->size()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Lui/j;->o(J)Lui/i;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    const/16 v2, 0xa

    .line 18
    .line 19
    invoke-static {v0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lui/g;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    move-object v2, v0

    .line 31
    check-cast v2, Lui/h;

    .line 32
    .line 33
    iget-boolean v2, v2, Lui/h;->c:Z

    .line 34
    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    move-object v2, v0

    .line 38
    check-cast v2, Lbi/E;

    .line 39
    .line 40
    invoke-virtual {v2}, Lbi/E;->a()J

    .line 41
    .line 42
    .line 43
    move-result-wide v2

    .line 44
    invoke-virtual {p0, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/LongVector;->get(J)J

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    return-object v1
.end method

.method public final getAmsKit$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AMSKit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContext()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->scope:LNj/G;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->internal:Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;->getContext()Lcom/apple/mediaservices/amskit/bindings/WebClientContext;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, v1, v2, p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->internal:Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPresentingSceneBundleIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->internal:Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;->getPresentingSceneBundleIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getPresentingSceneIdentifier(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/lang/String;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->internal:Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;->getPresentingSceneIdentifier()Lcom/apple/mediaservices/amskit/bindings/StringTask;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->internal:Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;

    .line 8
    .line 9
    invoke-virtual {v0, p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final getScope$AMSKit_fullRelease()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method
