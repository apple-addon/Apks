.class public final Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u001f\u0008\u0086\u0008\u0018\u0000 )2\u00020\u0001:\u0001)BU\u0012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010 \u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\\\u0010#\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00052\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u00032\u0008\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\'\u001a\u00020\u0005H\u00d6\u0001J\t\u0010(\u001a\u00020\u0007H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0002\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u0013R\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0013R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017R\u001a\u0010\u000c\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\u0008\u0018\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010\u000f\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;",
        "",
        "isBundlePartner",
        "",
        "fuseCarrierBundleStatus",
        "",
        "carrierDisplayName",
        "",
        "carrierCodeName",
        "fuseCarrierOfferMonths",
        "carrierStatus",
        "Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;",
        "status",
        "<init>",
        "(ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;)V",
        "()Z",
        "getFuseCarrierBundleStatus",
        "()I",
        "getCarrierDisplayName",
        "()Ljava/lang/String;",
        "getCarrierCodeName",
        "getFuseCarrierOfferMonths",
        "getCarrierStatus",
        "()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;",
        "getStatus",
        "()Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "isSuccess",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "copy",
        "(ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;",
        "equals",
        "other",
        "hashCode",
        "toString",
        "Companion",
        "StoreApi_musicRelease"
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse$Companion;


# instance fields
.field private final carrierCodeName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "carrierCodeName"
    .end annotation
.end field

.field private final carrierDisplayName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "carrierDisplayName"
    .end annotation
.end field

.field private final carrierStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "carrierStatus"
    .end annotation
.end field

.field private final fuseCarrierBundleStatus:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fuseCarrierBundleStatus"
    .end annotation
.end field

.field private final fuseCarrierOfferMonths:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fuseCarrierOfferMonths"
    .end annotation
.end field

.field private final isBundlePartner:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isBundlePartner"
    .end annotation
.end field

.field private final status:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "status"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 10

    .line 1
    const/16 v8, 0x7f

    const/4 v9, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;-><init>(ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->isBundlePartner:Z

    .line 4
    iput p2, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierBundleStatus:I

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierDisplayName:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierCodeName:Ljava/lang/String;

    .line 7
    iput p5, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierOfferMonths:I

    .line 8
    iput-object p6, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 9
    iput-object p7, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->status:Ljava/lang/Integer;

    return-void
.end method

.method public synthetic constructor <init>(ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V
    .locals 2

    and-int/lit8 p9, p8, 0x1

    const/4 v0, 0x0

    if-eqz p9, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    move p2, v0

    :cond_1
    and-int/lit8 p9, p8, 0x4

    const/4 v1, 0x0

    if-eqz p9, :cond_2

    move-object p3, v1

    :cond_2
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_3

    move-object p4, v1

    :cond_3
    and-int/lit8 p9, p8, 0x10

    if-eqz p9, :cond_4

    move p5, v0

    :cond_4
    and-int/lit8 p9, p8, 0x20

    if-eqz p9, :cond_5

    .line 10
    sget-object p6, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;->LAUNCHED:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    :cond_5
    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_6

    move-object p7, v1

    .line 11
    :cond_6
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;-><init>(ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;
    .locals 0

    .line 1
    and-int/lit8 p9, p8, 0x1

    .line 2
    .line 3
    if-eqz p9, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->isBundlePartner:Z

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x2

    .line 8
    .line 9
    if-eqz p9, :cond_1

    .line 10
    .line 11
    iget p2, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierBundleStatus:I

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p9, p8, 0x4

    .line 14
    .line 15
    if-eqz p9, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierDisplayName:Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p9, p8, 0x8

    .line 20
    .line 21
    if-eqz p9, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierCodeName:Ljava/lang/String;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p9, p8, 0x10

    .line 26
    .line 27
    if-eqz p9, :cond_4

    .line 28
    .line 29
    iget p5, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierOfferMonths:I

    .line 30
    .line 31
    :cond_4
    and-int/lit8 p9, p8, 0x20

    .line 32
    .line 33
    if-eqz p9, :cond_5

    .line 34
    .line 35
    iget-object p6, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 36
    .line 37
    :cond_5
    and-int/lit8 p8, p8, 0x40

    .line 38
    .line 39
    if-eqz p8, :cond_6

    .line 40
    .line 41
    iget-object p7, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->status:Ljava/lang/Integer;

    .line 42
    .line 43
    :cond_6
    move-object p8, p6

    .line 44
    move-object p9, p7

    .line 45
    move-object p6, p4

    .line 46
    move p7, p5

    .line 47
    move p4, p2

    .line 48
    move-object p5, p3

    .line 49
    move-object p2, p0

    .line 50
    move p3, p1

    .line 51
    invoke-virtual/range {p2 .. p9}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->copy(ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method


# virtual methods
.method public final component1()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->isBundlePartner:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component2()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierBundleStatus:I

    .line 2
    .line 3
    return p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierDisplayName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierCodeName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierOfferMonths:I

    .line 2
    .line 3
    return p0
.end method

.method public final component6()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component7()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->status:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;-><init>(ZILjava/lang/String;Ljava/lang/String;ILcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;Ljava/lang/Integer;)V

    .line 4
    .line 5
    .line 6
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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;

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
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->isBundlePartner:Z

    .line 14
    .line 15
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->isBundlePartner:Z

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierBundleStatus:I

    .line 21
    .line 22
    iget v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierBundleStatus:I

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierDisplayName:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierDisplayName:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierCodeName:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierCodeName:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_5

    .line 47
    .line 48
    return v2

    .line 49
    :cond_5
    iget v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierOfferMonths:I

    .line 50
    .line 51
    iget v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierOfferMonths:I

    .line 52
    .line 53
    if-eq v1, v3, :cond_6

    .line 54
    .line 55
    return v2

    .line 56
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 57
    .line 58
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 59
    .line 60
    if-eq v1, v3, :cond_7

    .line 61
    .line 62
    return v2

    .line 63
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->status:Ljava/lang/Integer;

    .line 64
    .line 65
    iget-object p1, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->status:Ljava/lang/Integer;

    .line 66
    .line 67
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-nez p0, :cond_8

    .line 72
    .line 73
    return v2

    .line 74
    :cond_8
    return v0
.end method

.method public final getCarrierCodeName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierCodeName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCarrierDisplayName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierDisplayName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCarrierStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFuseCarrierBundleStatus()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierBundleStatus:I

    .line 2
    .line 3
    return p0
.end method

.method public final getFuseCarrierOfferMonths()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierOfferMonths:I

    .line 2
    .line 3
    return p0
.end method

.method public final getStatus()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->status:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->isBundlePartner:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierBundleStatus:I

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierDisplayName:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    move v2, v3

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    :goto_0
    add-int/2addr v0, v2

    .line 28
    mul-int/2addr v0, v1

    .line 29
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierCodeName:Ljava/lang/String;

    .line 30
    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    move v2, v3

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    :goto_1
    add-int/2addr v0, v2

    .line 40
    mul-int/2addr v0, v1

    .line 41
    iget v2, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierOfferMonths:I

    .line 42
    .line 43
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 48
    .line 49
    if-nez v2, :cond_2

    .line 50
    .line 51
    move v2, v3

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    :goto_2
    add-int/2addr v0, v2

    .line 58
    mul-int/2addr v0, v1

    .line 59
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->status:Ljava/lang/Integer;

    .line 60
    .line 61
    if-nez p0, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    :goto_3
    add-int/2addr v0, v3

    .line 69
    return v0
.end method

.method public final isBundlePartner()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->isBundlePartner:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isSuccess()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->status:Ljava/lang/Integer;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-nez p0, :cond_1

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->isBundlePartner:Z

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierBundleStatus:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierDisplayName:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierCodeName:Ljava/lang/String;

    .line 8
    .line 9
    iget v4, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->fuseCarrierOfferMonths:I

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->carrierStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->status:Ljava/lang/Integer;

    .line 14
    .line 15
    new-instance v6, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v7, "CarrierCheckResponse(isBundlePartner="

    .line 18
    .line 19
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", fuseCarrierBundleStatus="

    .line 26
    .line 27
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, ", carrierDisplayName="

    .line 34
    .line 35
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, ", carrierCodeName="

    .line 39
    .line 40
    const-string v1, ", fuseCarrierOfferMonths="

    .line 41
    .line 42
    invoke-static {v6, v2, v0, v3, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v0, ", carrierStatus="

    .line 49
    .line 50
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v0, ", status="

    .line 57
    .line 58
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string p0, ")"

    .line 65
    .line 66
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method
