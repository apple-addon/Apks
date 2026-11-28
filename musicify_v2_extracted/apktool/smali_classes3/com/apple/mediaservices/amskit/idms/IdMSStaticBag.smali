.class public final Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0014\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u000cR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;",
        "getURL",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Ljava/net/URL;",
        "bagKey",
        "",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;)V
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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;->internal:Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Ljava/net/URL;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;->getURL$lambda$0(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Ljava/net/URL;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getURL$lambda$0(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Ljava/net/URL;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->toURL$AMSKit_fullRelease()Ljava/net/URL;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;->internal:Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getURL(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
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
    const-string v0, "bagKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;->internal:Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;->getURL(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSURL;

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
    new-instance p1, LI/X0;

    .line 17
    .line 18
    const/4 v0, 0x3

    .line 19
    invoke-direct {p1, v0}, LI/X0;-><init>(I)V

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
