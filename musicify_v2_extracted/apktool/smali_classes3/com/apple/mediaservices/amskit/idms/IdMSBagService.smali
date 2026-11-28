.class public final Lcom/apple/mediaservices/amskit/idms/IdMSBagService;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0019\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0004\u0010\nJ\u0014\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;)V",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "environment",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;",
        "getStaticBag",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getEnvironment",
        "Environment",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;)V
    .locals 1

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "environment"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object p1

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->getValue()B

    move-result p2

    invoke-static {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->createIdMSBagService(Lcom/apple/mediaservices/amskit/bindings/Session;B)Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;

    move-result-object p1

    const-string p2, "createIdMSBagService(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;-><init>(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;->internal:Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;

    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;)Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;->getStaticBag$lambda$0(Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;)Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getStaticBag$lambda$0(Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;)Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;-><init>(Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getEnvironment()Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->Companion:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment$Companion;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;->internal:Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;->getEnvironment()B

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment$Companion;->fromValue(B)Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;->internal:Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStaticBag(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$getStaticBag$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$getStaticBag$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$getStaticBag$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$getStaticBag$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$getStaticBag$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$getStaticBag$1;-><init>(Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$getStaticBag$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$getStaticBag$1;->label:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;->internal:Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;->getConfiguration()Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBagTask;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;->internal:Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;

    .line 58
    .line 59
    iput v3, v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$getStaticBag$1;->label:I

    .line 60
    .line 61
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-ne p1, v1, :cond_3

    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 69
    .line 70
    new-instance p0, LI/W0;

    .line 71
    .line 72
    const/4 v0, 0x5

    .line 73
    invoke-direct {p0, v0}, LI/W0;-><init>(I)V

    .line 74
    .line 75
    .line 76
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method
