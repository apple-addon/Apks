.class public final Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;
.super Lcom/apple/android/music/storeapi/model/responses/ErrorBase;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0010\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u0086\u0008\u0018\u0000 ,2\u00020\u0001:\u0001,B[\u0012\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000c\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000cH\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J]\u0010&\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000c2\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\'\u001a\u00020\u001d2\u0008\u0010(\u001a\u0004\u0018\u00010\u000cH\u00d6\u0003J\t\u0010)\u001a\u00020*H\u00d6\u0001J\t\u0010+\u001a\u00020\u0007H\u00d6\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015R\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u000c8\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001b\u0010\u0015R\u0011\u0010\u001c\u001a\u00020\u001d8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u001e\u00a8\u0006-"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;",
        "Lcom/apple/android/music/storeapi/model/responses/ErrorBase;",
        "redeemedCredit",
        "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;",
        "totalCredit",
        "Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;",
        "customizedThankYouPageURL",
        "",
        "postRedemptionRedirectURL",
        "thankYouAMCData",
        "Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;",
        "status",
        "",
        "userPresentableErrorMessage",
        "<init>",
        "(Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;Ljava/lang/Object;Ljava/lang/String;)V",
        "getRedeemedCredit",
        "()Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;",
        "getTotalCredit",
        "()Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;",
        "getCustomizedThankYouPageURL",
        "()Ljava/lang/String;",
        "getPostRedemptionRedirectURL",
        "getThankYouAMCData",
        "()Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;",
        "getStatus",
        "()Ljava/lang/Object;",
        "getUserPresentableErrorMessage",
        "isSuccess",
        "",
        "()Z",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "copy",
        "equals",
        "other",
        "hashCode",
        "",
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse$Companion;


# instance fields
.field private final customizedThankYouPageURL:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "customizedThankYouPageURL"
    .end annotation
.end field

.field private final postRedemptionRedirectURL:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "postRedemptionRedirectURL"
    .end annotation
.end field

.field private final redeemedCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "redeemedCredit"
    .end annotation
.end field

.field private final status:Ljava/lang/Object;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "status"
    .end annotation
.end field

.field private final thankYouAMCData:Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "thankYouAMCData"
    .end annotation
.end field

.field private final totalCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "totalCredit"
    .end annotation
.end field

.field private final userPresentableErrorMessage:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "userPresentableErrorMessage"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse$Companion;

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

    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;-><init>(Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/responses/ErrorBase;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->redeemedCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->totalCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->customizedThankYouPageURL:Ljava/lang/String;

    .line 7
    iput-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->postRedemptionRedirectURL:Ljava/lang/String;

    .line 8
    iput-object p5, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->thankYouAMCData:Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;

    .line 9
    iput-object p6, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->status:Ljava/lang/Object;

    .line 10
    iput-object p7, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->userPresentableErrorMessage:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p9, p8, 0x1

    const/4 v0, 0x0

    if-eqz p9, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p9, p8, 0x4

    if-eqz p9, :cond_2

    move-object p3, v0

    :cond_2
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_3

    move-object p4, v0

    :cond_3
    and-int/lit8 p9, p8, 0x10

    if-eqz p9, :cond_4

    move-object p5, v0

    :cond_4
    and-int/lit8 p9, p8, 0x20

    if-eqz p9, :cond_5

    move-object p6, v0

    :cond_5
    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_6

    move-object p7, v0

    .line 2
    :cond_6
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;-><init>(Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;
    .locals 0

    .line 1
    and-int/lit8 p9, p8, 0x1

    .line 2
    .line 3
    if-eqz p9, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->redeemedCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x2

    .line 8
    .line 9
    if-eqz p9, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->totalCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p9, p8, 0x4

    .line 14
    .line 15
    if-eqz p9, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->customizedThankYouPageURL:Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p9, p8, 0x8

    .line 20
    .line 21
    if-eqz p9, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->postRedemptionRedirectURL:Ljava/lang/String;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p9, p8, 0x10

    .line 26
    .line 27
    if-eqz p9, :cond_4

    .line 28
    .line 29
    iget-object p5, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->thankYouAMCData:Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;

    .line 30
    .line 31
    :cond_4
    and-int/lit8 p9, p8, 0x20

    .line 32
    .line 33
    if-eqz p9, :cond_5

    .line 34
    .line 35
    iget-object p6, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->status:Ljava/lang/Object;

    .line 36
    .line 37
    :cond_5
    and-int/lit8 p8, p8, 0x40

    .line 38
    .line 39
    if-eqz p8, :cond_6

    .line 40
    .line 41
    iget-object p7, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->userPresentableErrorMessage:Ljava/lang/String;

    .line 42
    .line 43
    :cond_6
    move-object p8, p6

    .line 44
    move-object p9, p7

    .line 45
    move-object p6, p4

    .line 46
    move-object p7, p5

    .line 47
    move-object p4, p2

    .line 48
    move-object p5, p3

    .line 49
    move-object p2, p0

    .line 50
    move-object p3, p1

    .line 51
    invoke-virtual/range {p2 .. p9}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->copy(Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;Ljava/lang/Object;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->redeemedCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->totalCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->customizedThankYouPageURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->postRedemptionRedirectURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->thankYouAMCData:Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->status:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component7()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->userPresentableErrorMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;Ljava/lang/Object;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;-><init>(Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;Ljava/lang/Object;Ljava/lang/String;)V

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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;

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
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->redeemedCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->redeemedCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->totalCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->totalCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->customizedThankYouPageURL:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->customizedThankYouPageURL:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->postRedemptionRedirectURL:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->postRedemptionRedirectURL:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->thankYouAMCData:Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;

    .line 58
    .line 59
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->thankYouAMCData:Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;

    .line 60
    .line 61
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->status:Ljava/lang/Object;

    .line 69
    .line 70
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->status:Ljava/lang/Object;

    .line 71
    .line 72
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_7

    .line 77
    .line 78
    return v2

    .line 79
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->userPresentableErrorMessage:Ljava/lang/String;

    .line 80
    .line 81
    iget-object p1, p1, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->userPresentableErrorMessage:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-nez p0, :cond_8

    .line 88
    .line 89
    return v2

    .line 90
    :cond_8
    return v0
.end method

.method public final getCustomizedThankYouPageURL()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->customizedThankYouPageURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPostRedemptionRedirectURL()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->postRedemptionRedirectURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRedeemedCredit()Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->redeemedCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStatus()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->status:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getThankYouAMCData()Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->thankYouAMCData:Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTotalCredit()Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->totalCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUserPresentableErrorMessage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->userPresentableErrorMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->redeemedCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;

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
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->totalCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    move v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    :goto_1
    add-int/2addr v0, v2

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->customizedThankYouPageURL:Ljava/lang/String;

    .line 28
    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    move v2, v1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    :goto_2
    add-int/2addr v0, v2

    .line 38
    mul-int/lit8 v0, v0, 0x1f

    .line 39
    .line 40
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->postRedemptionRedirectURL:Ljava/lang/String;

    .line 41
    .line 42
    if-nez v2, :cond_3

    .line 43
    .line 44
    move v2, v1

    .line 45
    goto :goto_3

    .line 46
    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    :goto_3
    add-int/2addr v0, v2

    .line 51
    mul-int/lit8 v0, v0, 0x1f

    .line 52
    .line 53
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->thankYouAMCData:Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;

    .line 54
    .line 55
    if-nez v2, :cond_4

    .line 56
    .line 57
    move v2, v1

    .line 58
    goto :goto_4

    .line 59
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    :goto_4
    add-int/2addr v0, v2

    .line 64
    mul-int/lit8 v0, v0, 0x1f

    .line 65
    .line 66
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->status:Ljava/lang/Object;

    .line 67
    .line 68
    if-nez v2, :cond_5

    .line 69
    .line 70
    move v2, v1

    .line 71
    goto :goto_5

    .line 72
    :cond_5
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    :goto_5
    add-int/2addr v0, v2

    .line 77
    mul-int/lit8 v0, v0, 0x1f

    .line 78
    .line 79
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->userPresentableErrorMessage:Ljava/lang/String;

    .line 80
    .line 81
    if-nez p0, :cond_6

    .line 82
    .line 83
    goto :goto_6

    .line 84
    :cond_6
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    :goto_6
    add-int/2addr v0, v1

    .line 89
    return v0
.end method

.method public final isSuccess()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->status:Ljava/lang/Object;

    .line 2
    .line 3
    const-string v0, "success"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->redeemedCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->totalCredit:Lcom/apple/android/music/storeapi/model/responses/commerce/TotalCredit;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->customizedThankYouPageURL:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->postRedemptionRedirectURL:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->thankYouAMCData:Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->status:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->userPresentableErrorMessage:Ljava/lang/String;

    .line 14
    .line 15
    new-instance v6, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v7, "RedeemCodeResponse(redeemedCredit="

    .line 18
    .line 19
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", totalCredit="

    .line 26
    .line 27
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, ", customizedThankYouPageURL="

    .line 34
    .line 35
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, ", postRedemptionRedirectURL="

    .line 39
    .line 40
    const-string v1, ", thankYouAMCData="

    .line 41
    .line 42
    invoke-static {v6, v2, v0, v3, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v0, ", status="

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
    const-string v0, ", userPresentableErrorMessage="

    .line 57
    .line 58
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v0, ")"

    .line 62
    .line 63
    invoke-static {v6, p0, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0
.end method
