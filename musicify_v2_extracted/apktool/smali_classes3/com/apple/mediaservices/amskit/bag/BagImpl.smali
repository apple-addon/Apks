.class public final Lcom/apple/mediaservices/amskit/bag/BagImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bag/Bag;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bag/BagImpl$Helpers;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0016\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0008\u0010\u001e\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0008\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000bR\u0014\u0010\u000c\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\u000e\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bag/BagImpl;",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bag",
        "Lcom/apple/mediaservices/amskit/bindings/IBag;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/IBag;)V",
        "getBag",
        "()Lcom/apple/mediaservices/amskit/bindings/IBag;",
        "expiry",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "getExpiry",
        "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "isExpired",
        "",
        "()Z",
        "arrayForKey",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;",
        "key",
        "",
        "boolForKey",
        "dictionaryForKey",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "doubleForKey",
        "",
        "intForKey",
        "",
        "stringForKey",
        "urlForKey",
        "Ljava/net/URL;",
        "getUnderlyingMap",
        "Helpers",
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
.field private final bag:Lcom/apple/mediaservices/amskit/bindings/IBag;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/IBag;)V
    .locals 1

    .line 1
    const-string v0, "bag"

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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Ljava/net/URL;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->urlForKey$lambda$2(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Ljava/net/URL;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final arrayForKey$lambda$0(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->dictionaryForKey$lambda$1(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->arrayForKey$lambda$0(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final dictionaryForKey$lambda$1(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final urlForKey$lambda$2(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Ljava/net/URL;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->getStringRepresentation()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/net/URL;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public arrayForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IBag;->getVectorValueForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyVectorImpl;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance p1, LX/c;

    .line 17
    .line 18
    const/4 v0, 0x3

    .line 19
    invoke-direct {p1, v0}, LX/c;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public boolForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IBag;->getBoolValueForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedBoolean;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public dictionaryForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IBag;->getMapValueForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance p1, LSa/D;

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    invoke-direct {p1, v0}, LSa/D;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public doubleForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IBag;->getDoubleValueForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedDouble;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final getBag()Lcom/apple/mediaservices/amskit/bindings/IBag;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExpiry()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IBag;->getExpirationTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getExpirationTimePoint(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public getUnderlyingMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IBag;->getUnderlyingMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;->get()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public intForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IBag;->getIntValueForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedLong;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public isExpired()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IBag;->getIsExpired()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public stringForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IBag;->getStringValueForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedString;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public urlForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/net/URL;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IBag;->getURLValueForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSURL;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance p1, LSa/C;

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    invoke-direct {p1, v0}, LSa/C;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
