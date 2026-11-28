.class public final Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008&\u0008\u0086\u0008\u0018\u0000 02\u00020\u0001:\u00010B\u0083\u0001\u0012\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\u000b\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000b\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010%\u001a\u00020\u000bH\u00c6\u0003J\t\u0010&\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\'\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010)\u001a\u00020\u000bH\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0085\u0001\u0010+\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00052\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000b2\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010,\u001a\u00020\u00052\u0008\u0010-\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010.\u001a\u00020\u000bH\u00d6\u0001J\t\u0010/\u001a\u00020\u0007H\u00d6\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0004\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017R\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0017R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u0017R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u001bR\u0016\u0010\u000c\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001c\u0010\u0017R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001d\u0010\u0017R\u0016\u0010\u000f\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u001bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001f\u0010\u0017\u00a8\u00061"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;",
        "",
        "fuseCarrierBundleStatus",
        "Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;",
        "isAcceptedFuseTnC",
        "",
        "fuseHeaderEnrichmentUrl",
        "",
        "fuseHeaderEnrichmentMessage",
        "fuseHeaderEnrichmentSessionId",
        "waitTime",
        "",
        "isFamily",
        "msisdn",
        "fuseCarrierSubscribeUrl",
        "errorCode",
        "errorMessageKey",
        "<init>",
        "(Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V",
        "getFuseCarrierBundleStatus",
        "()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;",
        "()Z",
        "getFuseHeaderEnrichmentUrl",
        "()Ljava/lang/String;",
        "getFuseHeaderEnrichmentMessage",
        "getFuseHeaderEnrichmentSessionId",
        "getWaitTime",
        "()I",
        "getMsisdn",
        "getFuseCarrierSubscribeUrl",
        "getErrorCode",
        "getErrorMessageKey",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "component8",
        "component9",
        "component10",
        "component11",
        "copy",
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;


# instance fields
.field private final errorCode:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "errorCode"
    .end annotation
.end field

.field private final errorMessageKey:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "errorMessageKey"
    .end annotation
.end field

.field private final fuseCarrierBundleStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fuseCarrierBundleStatus"
    .end annotation
.end field

.field private final fuseCarrierSubscribeUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fuseCarrierSubscribeUrl"
    .end annotation
.end field

.field private final fuseHeaderEnrichmentMessage:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fuseHeaderEnrichmentMessage"
    .end annotation
.end field

.field private final fuseHeaderEnrichmentSessionId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fuseHeaderEnrichmentSessionId"
    .end annotation
.end field

.field private final fuseHeaderEnrichmentUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fuseHeaderEnrichmentUrl"
    .end annotation
.end field

.field private final isAcceptedFuseTnC:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isAcceptedFuseTnC"
    .end annotation
.end field

.field private final isFamily:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isFamily"
    .end annotation
.end field

.field private final msisdn:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "msisdn"
    .end annotation
.end field

.field private final waitTime:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "waitTime"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 14

    .line 1
    const/16 v12, 0x7ff

    const/4 v13, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v13}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;-><init>(Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierBundleStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 4
    iput-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isAcceptedFuseTnC:Z

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentUrl:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentMessage:Ljava/lang/String;

    .line 7
    iput-object p5, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentSessionId:Ljava/lang/String;

    .line 8
    iput p6, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->waitTime:I

    .line 9
    iput-boolean p7, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isFamily:Z

    .line 10
    iput-object p8, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->msisdn:Ljava/lang/String;

    .line 11
    iput-object p9, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierSubscribeUrl:Ljava/lang/String;

    .line 12
    iput p10, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorCode:I

    .line 13
    iput-object p11, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorMessageKey:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 2

    and-int/lit8 p13, p12, 0x1

    const/4 v0, 0x0

    if-eqz p13, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p13, p12, 0x2

    const/4 v1, 0x0

    if-eqz p13, :cond_1

    move p2, v1

    :cond_1
    and-int/lit8 p13, p12, 0x4

    if-eqz p13, :cond_2

    move-object p3, v0

    :cond_2
    and-int/lit8 p13, p12, 0x8

    if-eqz p13, :cond_3

    move-object p4, v0

    :cond_3
    and-int/lit8 p13, p12, 0x10

    if-eqz p13, :cond_4

    move-object p5, v0

    :cond_4
    and-int/lit8 p13, p12, 0x20

    if-eqz p13, :cond_5

    move p6, v1

    :cond_5
    and-int/lit8 p13, p12, 0x40

    if-eqz p13, :cond_6

    move p7, v1

    :cond_6
    and-int/lit16 p13, p12, 0x80

    if-eqz p13, :cond_7

    move-object p8, v0

    :cond_7
    and-int/lit16 p13, p12, 0x100

    if-eqz p13, :cond_8

    move-object p9, v0

    :cond_8
    and-int/lit16 p13, p12, 0x200

    if-eqz p13, :cond_9

    move p10, v1

    :cond_9
    and-int/lit16 p12, p12, 0x400

    if-eqz p12, :cond_a

    move-object p11, v0

    .line 14
    :cond_a
    invoke-direct/range {p0 .. p11}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;-><init>(Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;
    .locals 0

    .line 1
    and-int/lit8 p13, p12, 0x1

    .line 2
    .line 3
    if-eqz p13, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierBundleStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p13, p12, 0x2

    .line 8
    .line 9
    if-eqz p13, :cond_1

    .line 10
    .line 11
    iget-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isAcceptedFuseTnC:Z

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p13, p12, 0x4

    .line 14
    .line 15
    if-eqz p13, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentUrl:Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p13, p12, 0x8

    .line 20
    .line 21
    if-eqz p13, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentMessage:Ljava/lang/String;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p13, p12, 0x10

    .line 26
    .line 27
    if-eqz p13, :cond_4

    .line 28
    .line 29
    iget-object p5, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentSessionId:Ljava/lang/String;

    .line 30
    .line 31
    :cond_4
    and-int/lit8 p13, p12, 0x20

    .line 32
    .line 33
    if-eqz p13, :cond_5

    .line 34
    .line 35
    iget p6, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->waitTime:I

    .line 36
    .line 37
    :cond_5
    and-int/lit8 p13, p12, 0x40

    .line 38
    .line 39
    if-eqz p13, :cond_6

    .line 40
    .line 41
    iget-boolean p7, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isFamily:Z

    .line 42
    .line 43
    :cond_6
    and-int/lit16 p13, p12, 0x80

    .line 44
    .line 45
    if-eqz p13, :cond_7

    .line 46
    .line 47
    iget-object p8, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->msisdn:Ljava/lang/String;

    .line 48
    .line 49
    :cond_7
    and-int/lit16 p13, p12, 0x100

    .line 50
    .line 51
    if-eqz p13, :cond_8

    .line 52
    .line 53
    iget-object p9, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierSubscribeUrl:Ljava/lang/String;

    .line 54
    .line 55
    :cond_8
    and-int/lit16 p13, p12, 0x200

    .line 56
    .line 57
    if-eqz p13, :cond_9

    .line 58
    .line 59
    iget p10, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorCode:I

    .line 60
    .line 61
    :cond_9
    and-int/lit16 p12, p12, 0x400

    .line 62
    .line 63
    if-eqz p12, :cond_a

    .line 64
    .line 65
    iget-object p11, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorMessageKey:Ljava/lang/String;

    .line 66
    .line 67
    :cond_a
    move p12, p10

    .line 68
    move-object p13, p11

    .line 69
    move-object p10, p8

    .line 70
    move-object p11, p9

    .line 71
    move p8, p6

    .line 72
    move p9, p7

    .line 73
    move-object p6, p4

    .line 74
    move-object p7, p5

    .line 75
    move p4, p2

    .line 76
    move-object p5, p3

    .line 77
    move-object p2, p0

    .line 78
    move-object p3, p1

    .line 79
    invoke-virtual/range {p2 .. p13}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->copy(Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierBundleStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component10()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorCode:I

    .line 2
    .line 3
    return p0
.end method

.method public final component11()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorMessageKey:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isAcceptedFuseTnC:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentSessionId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->waitTime:I

    .line 2
    .line 3
    return p0
.end method

.method public final component7()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isFamily:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component8()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->msisdn:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component9()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierSubscribeUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p11}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;-><init>(Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;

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
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierBundleStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierBundleStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isAcceptedFuseTnC:Z

    .line 21
    .line 22
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isAcceptedFuseTnC:Z

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentUrl:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentUrl:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentMessage:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentMessage:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentSessionId:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentSessionId:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_6

    .line 58
    .line 59
    return v2

    .line 60
    :cond_6
    iget v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->waitTime:I

    .line 61
    .line 62
    iget v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->waitTime:I

    .line 63
    .line 64
    if-eq v1, v3, :cond_7

    .line 65
    .line 66
    return v2

    .line 67
    :cond_7
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isFamily:Z

    .line 68
    .line 69
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isFamily:Z

    .line 70
    .line 71
    if-eq v1, v3, :cond_8

    .line 72
    .line 73
    return v2

    .line 74
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->msisdn:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->msisdn:Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-nez v1, :cond_9

    .line 83
    .line 84
    return v2

    .line 85
    :cond_9
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierSubscribeUrl:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierSubscribeUrl:Ljava/lang/String;

    .line 88
    .line 89
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-nez v1, :cond_a

    .line 94
    .line 95
    return v2

    .line 96
    :cond_a
    iget v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorCode:I

    .line 97
    .line 98
    iget v3, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorCode:I

    .line 99
    .line 100
    if-eq v1, v3, :cond_b

    .line 101
    .line 102
    return v2

    .line 103
    :cond_b
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorMessageKey:Ljava/lang/String;

    .line 104
    .line 105
    iget-object p1, p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorMessageKey:Ljava/lang/String;

    .line 106
    .line 107
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    if-nez p0, :cond_c

    .line 112
    .line 113
    return v2

    .line 114
    :cond_c
    return v0
.end method

.method public final getErrorCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorCode:I

    .line 2
    .line 3
    return p0
.end method

.method public final getErrorMessageKey()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorMessageKey:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFuseCarrierBundleStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierBundleStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFuseCarrierSubscribeUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierSubscribeUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFuseHeaderEnrichmentMessage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFuseHeaderEnrichmentSessionId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentSessionId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFuseHeaderEnrichmentUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMsisdn()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->msisdn:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getWaitTime()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->waitTime:I

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierBundleStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 13
    .line 14
    mul-int/2addr v0, v2

    .line 15
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isAcceptedFuseTnC:Z

    .line 16
    .line 17
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentUrl:Ljava/lang/String;

    .line 22
    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    move v3, v1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    :goto_1
    add-int/2addr v0, v3

    .line 32
    mul-int/2addr v0, v2

    .line 33
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentMessage:Ljava/lang/String;

    .line 34
    .line 35
    if-nez v3, :cond_2

    .line 36
    .line 37
    move v3, v1

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    :goto_2
    add-int/2addr v0, v3

    .line 44
    mul-int/2addr v0, v2

    .line 45
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentSessionId:Ljava/lang/String;

    .line 46
    .line 47
    if-nez v3, :cond_3

    .line 48
    .line 49
    move v3, v1

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    :goto_3
    add-int/2addr v0, v3

    .line 56
    mul-int/2addr v0, v2

    .line 57
    iget v3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->waitTime:I

    .line 58
    .line 59
    invoke-static {v3, v0, v2}, LI/W;->a(III)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isFamily:Z

    .line 64
    .line 65
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->msisdn:Ljava/lang/String;

    .line 70
    .line 71
    if-nez v3, :cond_4

    .line 72
    .line 73
    move v3, v1

    .line 74
    goto :goto_4

    .line 75
    :cond_4
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    :goto_4
    add-int/2addr v0, v3

    .line 80
    mul-int/2addr v0, v2

    .line 81
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierSubscribeUrl:Ljava/lang/String;

    .line 82
    .line 83
    if-nez v3, :cond_5

    .line 84
    .line 85
    move v3, v1

    .line 86
    goto :goto_5

    .line 87
    :cond_5
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    :goto_5
    add-int/2addr v0, v3

    .line 92
    mul-int/2addr v0, v2

    .line 93
    iget v3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorCode:I

    .line 94
    .line 95
    invoke-static {v3, v0, v2}, LI/W;->a(III)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorMessageKey:Ljava/lang/String;

    .line 100
    .line 101
    if-nez p0, :cond_6

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_6
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    :goto_6
    add-int/2addr v0, v1

    .line 109
    return v0
.end method

.method public final isAcceptedFuseTnC()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isAcceptedFuseTnC:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isFamily()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isFamily:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierBundleStatus:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isAcceptedFuseTnC:Z

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentUrl:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentMessage:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseHeaderEnrichmentSessionId:Ljava/lang/String;

    .line 10
    .line 11
    iget v5, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->waitTime:I

    .line 12
    .line 13
    iget-boolean v6, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isFamily:Z

    .line 14
    .line 15
    iget-object v7, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->msisdn:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->fuseCarrierSubscribeUrl:Ljava/lang/String;

    .line 18
    .line 19
    iget v9, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorCode:I

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->errorMessageKey:Ljava/lang/String;

    .line 22
    .line 23
    new-instance v10, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    const-string v11, "HeaderEnrichmentResponse(fuseCarrierBundleStatus="

    .line 26
    .line 27
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, ", isAcceptedFuseTnC="

    .line 34
    .line 35
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v0, ", fuseHeaderEnrichmentUrl="

    .line 42
    .line 43
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v0, ", fuseHeaderEnrichmentMessage="

    .line 47
    .line 48
    const-string v1, ", fuseHeaderEnrichmentSessionId="

    .line 49
    .line 50
    invoke-static {v10, v2, v0, v3, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v0, ", waitTime="

    .line 54
    .line 55
    const-string v1, ", isFamily="

    .line 56
    .line 57
    invoke-static {v10, v4, v0, v5, v1}, LJ3/B;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, ", msisdn="

    .line 64
    .line 65
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v0, ", fuseCarrierSubscribeUrl="

    .line 72
    .line 73
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v0, ", errorCode="

    .line 77
    .line 78
    const-string v1, ", errorMessageKey="

    .line 79
    .line 80
    invoke-static {v10, v8, v0, v9, v1}, LJ3/B;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string v0, ")"

    .line 84
    .line 85
    invoke-static {v10, p0, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0
.end method
