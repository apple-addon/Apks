.class public final Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/authentication/AuthContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0008\u001a\u00020\u00052\u0008\u0010\t\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\n\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000cH\u0002\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;",
        "",
        "<init>",
        "()V",
        "cip",
        "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
        "token",
        "",
        "purchaseOrFreeTrial",
        "code",
        "organic",
        "makeBinding",
        "Lcom/apple/mediaservices/amskit/bindings/AuthContext;",
        "origin",
        "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;",
        "readOrigin",
        "binding",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$makeBinding(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;)Lcom/apple/mediaservices/amskit/bindings/AuthContext;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;->makeBinding(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;)Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$readOrigin(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;->readOrigin(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final makeBinding(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;)Lcom/apple/mediaservices/amskit/bindings/AuthContext;
    .locals 0

    .line 1
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$CIP;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$CIP;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$CIP;->getToken()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->makeCIP(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string p1, "makeCIP(...)"

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$PurchaseOrFreeTrial;

    .line 22
    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    check-cast p1, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$PurchaseOrFreeTrial;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$PurchaseOrFreeTrial;->getCode()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->makePurchaseOrFreeTrial(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string p1, "makePurchaseOrFreeTrial(...)"

    .line 36
    .line 37
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_1
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$Organic;

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->makeOrganic()Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string p1, "makeOrganic(...)"

    .line 50
    .line 51
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-object p0

    .line 55
    :cond_2
    new-instance p0, Lai/n;

    .line 56
    .line 57
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 58
    .line 59
    .line 60
    throw p0
.end method

.method private final readOrigin(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->getOriginType(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)B

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->getOriginCIP(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthContextCIP;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AuthContext$CIP;

    .line 20
    .line 21
    new-instance p1, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$CIP;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthContext$CIP;->token()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$CIP;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_0
    const/4 v0, 0x1

    .line 32
    if-ne p0, v0, :cond_1

    .line 33
    .line 34
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->getOriginPurchaseOrFreeTrial(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthContextPurchaseOrFreeTrial;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AuthContext$PurchaseOrFreeTrial;

    .line 47
    .line 48
    new-instance p1, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$PurchaseOrFreeTrial;

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthContext$PurchaseOrFreeTrial;->code()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$PurchaseOrFreeTrial;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object p1

    .line 58
    :cond_1
    sget-object p0, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$Organic;->INSTANCE:Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$Organic;

    .line 59
    .line 60
    return-object p0
.end method


# virtual methods
.method public final cip(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->makeCIP(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "makeCIP(...)"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public final organic()Lcom/apple/mediaservices/amskit/authentication/AuthContext;
    .locals 2

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->makeOrganic()Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "makeOrganic(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public final purchaseOrFreeTrial(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->makePurchaseOrFreeTrial(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "makePurchaseOrFreeTrial(...)"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method
