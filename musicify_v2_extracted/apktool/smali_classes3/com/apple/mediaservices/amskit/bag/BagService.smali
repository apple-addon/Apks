.class public interface abstract Lcom/apple/mediaservices/amskit/bag/BagService;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;,
        Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;,
        Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;,
        Lcom/apple/mediaservices/amskit/bag/BagService$Companion;,
        Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\u0008v\u0018\u0000 \u00162\u00020\u0001:\u0005\u0017\u0018\u0019\u001a\u0016J4\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\'\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f2\u0010\u0008\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000cH&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u000fH\'\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u0082\u0001\u0001\u001b\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u001c\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "",
        "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;",
        "expiredDataUsage",
        "Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;",
        "autoUpdatePolicy",
        "",
        "permitPersistedData",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "createBag",
        "(Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "",
        "limitedToKeys",
        "LQj/g;",
        "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;",
        "addChangeObserver",
        "(Ljava/util/Set;)LQj/g;",
        "",
        "addInvalidatedObserver",
        "()LQj/g;",
        "Companion",
        "ExpiredDataUsage",
        "AutoUpdatePolicy",
        "AccountSource",
        "BagChange",
        "Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/bag/BagService$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;->$$INSTANCE:Lcom/apple/mediaservices/amskit/bag/BagService$Companion;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/mediaservices/amskit/bag/BagService;->Companion:Lcom/apple/mediaservices/amskit/bag/BagService$Companion;

    .line 4
    .line 5
    return-void
.end method

.method public static synthetic addChangeObserver$default(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/util/Set;ILjava/lang/Object;)LQj/g;
    .locals 0

    .line 1
    if-nez p3, :cond_1

    .line 2
    .line 3
    and-int/lit8 p2, p2, 0x1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    :cond_0
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amskit/bag/BagService;->addChangeObserver(Ljava/util/Set;)LQj/g;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: addChangeObserver"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic createBag$default(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    if-nez p6, :cond_3

    .line 2
    .line 3
    and-int/lit8 p6, p5, 0x1

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$NotPermitted;->INSTANCE:Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$NotPermitted;

    .line 8
    .line 9
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 10
    .line 11
    if-eqz p6, :cond_1

    .line 12
    .line 13
    sget-object p2, Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;->Never:Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;

    .line 14
    .line 15
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 16
    .line 17
    if-eqz p5, :cond_2

    .line 18
    .line 19
    const/4 p3, 0x1

    .line 20
    :cond_2
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bag/BagService;->createBag(Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_3
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 26
    .line 27
    const-string p1, "Super calls with default arguments not supported in this target, function: createBag"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0
.end method


# virtual methods
.method public abstract addChangeObserver(Ljava/util/Set;)LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LQj/g<",
            "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;",
            ">;"
        }
    .end annotation
.end method

.method public abstract addInvalidatedObserver()LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end method

.method public abstract createBag(Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;",
            "Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method
