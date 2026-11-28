.class public final Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0008\u0018\u00002\u00020\u0001B1\u0012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J3\u0010\u0011\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00032\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;",
        "",
        "isEligibleForFreeTrial",
        "",
        "isStudent",
        "isValidStudent",
        "partnerSubscriptionInfo",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;",
        "<init>",
        "(ZZZLcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;)V",
        "()Z",
        "getPartnerSubscriptionInfo",
        "()Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;",
        "component1",
        "component2",
        "component3",
        "component4",
        "copy",
        "equals",
        "other",
        "hashCode",
        "",
        "toString",
        "",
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


# instance fields
.field private final isEligibleForFreeTrial:Z

.field private final isStudent:Z

.field private final isValidStudent:Z

.field private final partnerSubscriptionInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "subscriptionInfo"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    const/16 v5, 0xf

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;-><init>(ZZZLcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(ZZZLcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 4
    iput-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isStudent:Z

    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isValidStudent:Z

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;

    return-void
.end method

.method public synthetic constructor <init>(ZZZLcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p6, p5, 0x1

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    move p2, v0

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    move p3, v0

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    const/4 p4, 0x0

    .line 7
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;-><init>(ZZZLcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;ZZZLcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    iget-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isStudent:Z

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p6, p5, 0x4

    .line 14
    .line 15
    if-eqz p6, :cond_2

    .line 16
    .line 17
    iget-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isValidStudent:Z

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p5, p5, 0x8

    .line 20
    .line 21
    if-eqz p5, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;

    .line 24
    .line 25
    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->copy(ZZZLcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;)Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method


# virtual methods
.method public final component1()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component2()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isStudent:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component3()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isValidStudent:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component4()Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(ZZZLcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;)Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;-><init>(ZZZLcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;)V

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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;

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
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 14
    .line 15
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isStudent:Z

    .line 21
    .line 22
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isStudent:Z

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isValidStudent:Z

    .line 28
    .line 29
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isValidStudent:Z

    .line 30
    .line 31
    if-eq v1, v3, :cond_4

    .line 32
    .line 33
    return v2

    .line 34
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;

    .line 35
    .line 36
    iget-object p1, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;

    .line 37
    .line 38
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_5

    .line 43
    .line 44
    return v2

    .line 45
    :cond_5
    return v0
.end method

.method public final getPartnerSubscriptionInfo()Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isEligibleForFreeTrial:Z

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
    iget-boolean v2, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isStudent:Z

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-boolean v2, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isValidStudent:Z

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;

    .line 23
    .line 24
    if-nez p0, :cond_0

    .line 25
    .line 26
    const/4 p0, 0x0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;->hashCode()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    :goto_0
    add-int/2addr v0, p0

    .line 33
    return v0
.end method

.method public final isEligibleForFreeTrial()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isStudent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isStudent:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isValidStudent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isValidStudent:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isStudent:Z

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->isValidStudent:Z

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;

    .line 8
    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v4, "UserInfo(isEligibleForFreeTrial="

    .line 12
    .line 13
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v0, ", isStudent="

    .line 20
    .line 21
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, ", isValidStudent="

    .line 28
    .line 29
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, ", partnerSubscriptionInfo="

    .line 36
    .line 37
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p0, ")"

    .line 44
    .line 45
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method
