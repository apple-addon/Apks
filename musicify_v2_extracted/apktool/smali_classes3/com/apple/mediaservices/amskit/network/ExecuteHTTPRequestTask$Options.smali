.class public final Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Options"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0005\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0019\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0010R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00128F\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001a\u0010\u0010R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001c8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010\u0010\u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;",
        "native",
        "LNj/G;",
        "handlerCoroutineScope",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;LNj/G;)V",
        "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;",
        "getNative$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;",
        "LNj/G;",
        "getHandlerCoroutineScope$AMSKit_fullRelease",
        "()LNj/G;",
        "",
        "getCanPersistAccountHeaders",
        "()Z",
        "canPersistAccountHeaders",
        "",
        "getGrandSlamTokenIdentifier",
        "()Ljava/lang/String;",
        "grandSlamTokenIdentifier",
        "",
        "getMaxRetryCount",
        "()B",
        "maxRetryCount",
        "getSendLoadURLMetrics",
        "sendLoadURLMetrics",
        "LHj/a;",
        "getTimeout-FghU774",
        "()LHj/a;",
        "timeout",
        "getUrlKnownToBeTrusted",
        "urlKnownToBeTrusted",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;


# instance fields
.field private final handlerCoroutineScope:LNj/G;

.field private final native:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->Companion:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;LNj/G;)V
    .locals 1

    .line 1
    const-string v0, "native"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "handlerCoroutineScope"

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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->native:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->handlerCoroutineScope:LNj/G;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final getCanPersistAccountHeaders()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->native:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;->getCanPersistAccountHeaders()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getGrandSlamTokenIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->native:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;->getGrandSlamTokenIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getHandlerCoroutineScope$AMSKit_fullRelease()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->handlerCoroutineScope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMaxRetryCount()B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->native:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;->getMaxRetryCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    int-to-byte p0, p0

    .line 8
    return p0
.end method

.method public final getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->native:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSendLoadURLMetrics()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->native:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;->getSendLoadURLMetrics()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getTimeout-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->native:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;->getTimeout()Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;->count()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    sget p0, LHj/a;->d:I

    .line 14
    .line 15
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 16
    .line 17
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    new-instance p0, LHj/a;

    .line 22
    .line 23
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 24
    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public final getUrlKnownToBeTrusted()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->native:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;->getURLKnownToBeTrusted()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
