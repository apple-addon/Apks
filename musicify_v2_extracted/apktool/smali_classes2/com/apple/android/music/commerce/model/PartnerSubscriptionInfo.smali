.class public Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private currentSkuId:Ljava/lang/String;

.field private expireDateMillis:J

.field private isActive:Z

.field private isAutoRenewing:Z

.field private isOnFreeTrial:Z

.field private renewingSkuId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x1

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    move v0, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v0, v1

    .line 27
    :goto_0
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    move v0, v2

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v0, v1

    .line 38
    :goto_1
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isActive:Z

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    move v1, v2

    .line 47
    :cond_2
    iput-boolean v1, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    iput-wide v0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getCurrentSkuId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExpireDateMillis()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRenewingSkuId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isActive:Z

    .line 2
    .line 3
    return p0
.end method

.method public isAutoRenewing()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 2
    .line 3
    return p0
.end method

.method public isOnFreeTrial()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 2
    .line 3
    return p0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-boolean p2, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 12
    .line 13
    int-to-byte p2, p2

    .line 14
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 15
    .line 16
    .line 17
    iget-boolean p2, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isActive:Z

    .line 18
    .line 19
    int-to-byte p2, p2

    .line 20
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 21
    .line 22
    .line 23
    iget-boolean p2, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 24
    .line 25
    int-to-byte p2, p2

    .line 26
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 27
    .line 28
    .line 29
    iget-wide v0, p0, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
