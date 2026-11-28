.class public final Lcom/apple/mediaservices/amskit/bag/BagService$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bag/BagService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0002\u0010\n\u001a\u00020\u000bH\u0086\u0002J5\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0002\u0010\n\u001a\u00020\u000bH\u0086\u0002J3\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0012H\u0087\u0002J\r\u0010\u0013\u001a\u00020\u0014H\u0000\u00a2\u0006\u0002\u0008\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bag/BagService$Companion;",
        "",
        "<init>",
        "()V",
        "invoke",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "bundleInfo",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "accountSource",
        "Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;",
        "profile",
        "",
        "profileVersion",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "json",
        "expirationTime",
        "Ljava/util/Date;",
        "clearCache",
        "",
        "clearCache$AMSKit_fullRelease",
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
.field static final synthetic $$INSTANCE:Lcom/apple/mediaservices/amskit/bag/BagService$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;->$$INSTANCE:Lcom/apple/mediaservices/amskit/bag/BagService$Companion;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic invoke$default(Lcom/apple/mediaservices/amskit/bag/BagService$Companion;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bag/BagService;
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    .line 1
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    move-result-object p2

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    .line 2
    sget-object p3, Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource$ActiveAccount;->INSTANCE:Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource$ActiveAccount;

    .line 3
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;->invoke(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;)Lcom/apple/mediaservices/amskit/bag/BagService;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic invoke$default(Lcom/apple/mediaservices/amskit/bag/BagService$Companion;Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bag/BagService;
    .locals 6

    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_0

    .line 4
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    move-result-object p4

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p6, 0x10

    if-eqz p4, :cond_1

    .line 5
    sget-object p5, Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource$ActiveAccount;->INSTANCE:Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource$ActiveAccount;

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p5

    .line 6
    invoke-virtual/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;->invoke(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;)Lcom/apple/mediaservices/amskit/bag/BagService;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic invoke$default(Lcom/apple/mediaservices/amskit/bag/BagService$Companion;Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/util/Date;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 2

    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_0

    .line 7
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    move-result-object p3

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    .line 8
    new-instance p4, Ljava/util/Date;

    invoke-direct {p4}, Ljava/util/Date;-><init>()V

    .line 9
    invoke-virtual {p4}, Ljava/util/Date;->getTime()J

    move-result-wide p5

    sget v0, LHj/a;->d:I

    sget-object v0, LHj/c;->SECONDS:LHj/c;

    const/16 v1, 0xa

    invoke-static {v1, v0}, LGj/a;->u(ILHj/c;)J

    move-result-wide v0

    invoke-static {v0, v1}, LHj/a;->n(J)J

    move-result-wide v0

    add-long/2addr v0, p5

    invoke-virtual {p4, v0, v1}, Ljava/util/Date;->setTime(J)V

    .line 10
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;->invoke(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/util/Date;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final clearCache$AMSKit_fullRelease()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/BagService;->clearCache()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final invoke(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;)Lcom/apple/mediaservices/amskit/bag/BagService;
    .locals 7

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "accountSource"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-interface {p2}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getBagProfile()Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v3, v0, Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;->name:Ljava/lang/String;

    const-string v1, "name"

    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v0, Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;->version:Ljava/lang/String;

    const-string v0, "version"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, p0

    move-object v2, p1

    move-object v5, p2

    move-object v6, p3

    invoke-virtual/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;->invoke(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;)Lcom/apple/mediaservices/amskit/bag/BagService;

    move-result-object p0

    return-object p0

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Bag profile was null"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;)Lcom/apple/mediaservices/amskit/bag/BagService;
    .locals 0

    const-string p0, "amsKit"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "profile"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "profileVersion"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "bundleInfo"

    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "accountSource"

    invoke-static {p5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    return-object p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/util/Date;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Ljava/util/Date;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            ">;"
        }
    .end annotation

    const-string p0, "amsKit"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "json"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "bundleInfo"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "expirationTime"

    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object p0

    .line 6
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    invoke-virtual {p1, p3}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    move-result-object p1

    .line 7
    new-instance p3, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    invoke-direct {p3, p4}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;-><init>(Ljava/util/Date;)V

    .line 8
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bag/BagImpl$Helpers;->bagFromString(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/ExpectedBagService;

    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    .line 10
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    if-eqz p1, :cond_0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 12
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    new-instance p2, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-direct {p2, p0}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/BagService;)V

    invoke-virtual {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0

    .line 13
    :cond_0
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    if-eqz p1, :cond_1

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    move-result-object p0

    .line 14
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0

    .line 15
    :cond_1
    new-instance p0, Lai/n;

    .line 16
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 17
    throw p0
.end method
