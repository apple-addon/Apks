.class public final Lcom/apple/android/music/commerce/model/mappers/GoogleProductDetailsMapper;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/commerce/model/mappers/DataMapper;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/apple/android/music/commerce/model/mappers/DataMapper<",
        "Lcom/android/billingclient/api/e;",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/mappers/GoogleProductDetailsMapper;",
        "Lcom/apple/android/music/commerce/model/mappers/DataMapper;",
        "Lcom/android/billingclient/api/e;",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "",
        "",
        "Lcom/apple/android/music/commerce/model/CommerceOffer;",
        "skuIdToCommerceOfferMap",
        "<init>",
        "(Ljava/util/Map;)V",
        "input",
        "map",
        "(Lcom/android/billingclient/api/e;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "Ljava/util/Map;",
        "getSkuIdToCommerceOfferMap",
        "()Ljava/util/Map;",
        "SV_MediaApi_release"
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
.field private final skuIdToCommerceOfferMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "skuIdToCommerceOfferMap"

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
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/mappers/GoogleProductDetailsMapper;->skuIdToCommerceOfferMap:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getSkuIdToCommerceOfferMap()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/mappers/GoogleProductDetailsMapper;->skuIdToCommerceOfferMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public map(Lcom/android/billingclient/api/e;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;
    .locals 2

    const-string v0, "input"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->toString()Ljava/lang/String;

    .line 3
    new-instance v0, Lcom/apple/android/music/commerce/model/GoogleProductDetails;

    iget-object p0, p0, Lcom/apple/android/music/commerce/model/mappers/GoogleProductDetailsMapper;->skuIdToCommerceOfferMap:Ljava/util/Map;

    iget-object v1, p1, Lcom/android/billingclient/api/e;->c:Ljava/lang/String;

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/commerce/model/CommerceOffer;

    invoke-direct {v0, p1, p0}, Lcom/apple/android/music/commerce/model/GoogleProductDetails;-><init>(Lcom/android/billingclient/api/e;Lcom/apple/android/music/commerce/model/CommerceOffer;)V

    return-object v0
.end method

.method public bridge synthetic map(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/android/billingclient/api/e;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/mappers/GoogleProductDetailsMapper;->map(Lcom/android/billingclient/api/e;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    move-result-object p0

    return-object p0
.end method
