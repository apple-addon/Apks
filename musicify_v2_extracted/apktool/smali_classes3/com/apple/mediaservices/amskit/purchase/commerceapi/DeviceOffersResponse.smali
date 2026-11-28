.class public final Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;
.super Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse$$serializer;,
        Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\u0008\u0001\u0018\u0000  2\u00020\u0001:\u0002! B\u0019\u0012\u0010\u0008\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006BY\u0008\u0010\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0005\u0010\u0013J\'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001f\u00a8\u0006\""
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;",
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
        "",
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer;",
        "offers",
        "<init>",
        "(Ljava/util/List;)V",
        "",
        "seen0",
        "responseCode",
        "",
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;",
        "errors",
        "",
        "error",
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;",
        "dialog",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Ljava/util/List;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$AMSKit_fullRelease",
        "(Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/util/List;",
        "getOffers",
        "()Ljava/util/List;",
        "Companion",
        "$serializer",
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
.field private static final $childSerializers:[Lai/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lai/k<",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse$Companion;


# instance fields
.field private final offers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/4 v0, 0x5

    .line 2
    new-instance v1, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse$Companion;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v1, v2}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 6
    .line 7
    .line 8
    sput-object v1, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->Companion:Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse$Companion;

    .line 9
    .line 10
    sget-object v1, Lai/m;->PUBLICATION:Lai/m;

    .line 11
    .line 12
    new-instance v3, LRb/g;

    .line 13
    .line 14
    invoke-direct {v3, v0}, LRb/g;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v1, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    new-instance v4, LRb/h;

    .line 22
    .line 23
    const/4 v5, 0x6

    .line 24
    invoke-direct {v4, v5}, LRb/h;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-static {v1, v4}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-array v0, v0, [Lai/k;

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    aput-object v2, v0, v4

    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    aput-object v3, v0, v4

    .line 38
    .line 39
    const/4 v3, 0x2

    .line 40
    aput-object v2, v0, v3

    .line 41
    .line 42
    const/4 v3, 0x3

    .line 43
    aput-object v2, v0, v3

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    aput-object v1, v0, v2

    .line 47
    .line 48
    sput-object v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->$childSerializers:[Lai/k;

    .line 49
    .line 50
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-direct {p0, v0, v1, v0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;-><init>(Ljava/util/List;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Ljava/util/List;Lfk/k0;)V
    .locals 7

    move-object v0, p0

    move v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p7

    .line 2
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;-><init>(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Lfk/k0;)V

    and-int/lit8 p0, v1, 0x10

    if-nez p0, :cond_0

    const/4 p0, 0x0

    .line 3
    iput-object p0, v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->offers:Ljava/util/List;

    return-void

    :cond_0
    iput-object p6, v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->offers:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer;",
            ">;)V"
        }
    .end annotation

    const/16 v5, 0xf

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    .line 4
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;-><init>(Ljava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;ILkotlin/jvm/internal/g;)V

    iput-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->offers:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;-><init>(Ljava/util/List;)V

    return-void
.end method

.method private static final _childSerializers$_anonymous_()Lbk/c;
    .locals 3

    .line 1
    new-instance v0, Lfk/i0;

    .line 2
    .line 3
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 4
    .line 5
    const-class v2, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError$$serializer;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError$$serializer;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method private static final synthetic _childSerializers$_anonymous_$0()Lbk/c;
    .locals 2

    .line 1
    new-instance v0, Lfk/e;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer$$serializer;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer$$serializer;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lfk/e;-><init>(Lbk/c;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lai/k;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->$childSerializers:[Lai/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b()Lbk/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->_childSerializers$_anonymous_$0()Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic c()Lbk/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->_childSerializers$_anonymous_()Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic write$Self$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;Lek/b;Ldk/e;)V
    .locals 2

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->write$Self(Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lek/b;Ldk/e;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->$childSerializers:[Lai/k;

    .line 5
    .line 6
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->offers:Ljava/util/List;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    :goto_0
    const/4 v1, 0x4

    .line 18
    aget-object v0, v0, v1

    .line 19
    .line 20
    invoke-interface {v0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lbk/j;

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->offers:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method


# virtual methods
.method public final getOffers()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;->offers:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
