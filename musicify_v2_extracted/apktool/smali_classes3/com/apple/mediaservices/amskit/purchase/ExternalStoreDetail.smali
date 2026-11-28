.class public final Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\r\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0086\u0008\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0010\u0010\u000c\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u000bJ2\u0010\u0012\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0006H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0014H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001b\u001a\u0004\u0008\u001d\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u001b\u001a\u0004\u0008\u001e\u0010\u000b\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;",
        "",
        "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;",
        "skuId",
        "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;",
        "offerId",
        "",
        "partner",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/g;)V",
        "component1-XDnIXWU",
        "()Ljava/lang/String;",
        "component1",
        "component2-T_o1NVU",
        "component2",
        "component3",
        "copy-tmYz-EA",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;",
        "copy",
        "toString",
        "",
        "hashCode",
        "()I",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/lang/String;",
        "getSkuId-XDnIXWU",
        "getOfferId-T_o1NVU",
        "getPartner",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail$Companion;

.field public static final PARTNER_GOOGLE_PLAY:Ljava/lang/String; = "EXTERNAL_STORE_PARTNER_GOOGLE_PLAY"


# instance fields
.field private final offerId:Ljava/lang/String;

.field private final partner:Ljava/lang/String;

.field private final skuId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->Companion:Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "skuId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->skuId:Ljava/lang/String;

    iput-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->offerId:Ljava/lang/String;

    iput-object p3, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->partner:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy-tmYz-EA$default(Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->skuId:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->offerId:Ljava/lang/String;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->partner:Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->copy-tmYz-EA(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final component1-XDnIXWU()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->skuId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2-T_o1NVU()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->offerId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->partner:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy-tmYz-EA(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;
    .locals 1

    .line 1
    const-string p0, "skuId"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/g;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->skuId:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->skuId:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;->equals-impl0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->offerId:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->offerId:Ljava/lang/String;

    .line 27
    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    if-nez v3, :cond_4

    .line 31
    .line 32
    move v1, v0

    .line 33
    goto :goto_0

    .line 34
    :cond_3
    if-nez v3, :cond_5

    .line 35
    .line 36
    :cond_4
    move v1, v2

    .line 37
    goto :goto_0

    .line 38
    :cond_5
    invoke-static {v1, v3}, Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;->equals-impl0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    :goto_0
    if-nez v1, :cond_6

    .line 43
    .line 44
    return v2

    .line 45
    :cond_6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->partner:Ljava/lang/String;

    .line 46
    .line 47
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->partner:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-nez p0, :cond_7

    .line 54
    .line 55
    return v2

    .line 56
    :cond_7
    return v0
.end method

.method public final getOfferId-T_o1NVU()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->offerId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPartner()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->partner:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSkuId-XDnIXWU()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->skuId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->skuId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;->hashCode-impl(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->offerId:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    move v1, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;->hashCode-impl(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    :goto_0
    add-int/2addr v0, v1

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->partner:Ljava/lang/String;

    .line 24
    .line 25
    if-nez p0, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    :goto_1
    add-int/2addr v0, v2

    .line 33
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ExternalStoreDetail(skuId="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->skuId:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;->toString-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, ", offerId="

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->offerId:Ljava/lang/String;

    .line 23
    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    const-string v1, "null"

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;->toString-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", partner="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->partner:Ljava/lang/String;

    .line 42
    .line 43
    const/16 v1, 0x29

    .line 44
    .line 45
    invoke-static {v0, p0, v1}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method
