.class public Lcom/apple/android/music/commerce/model/UserInfo;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/commerce/model/UserInfo;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private isEligibleForFreeTrial:Z
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field private isStudent:Z
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field private isValidStudent:Z
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field private partnerSubscriptionInfo:Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "subscriptionInfo"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/model/UserInfo$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/commerce/model/UserInfo$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/commerce/model/UserInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/model/UserInfo;->isEligibleForFreeTrial:Z

    .line 14
    .line 15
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

.method public getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public isEligibleForFreeTrial()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/UserInfo;->isEligibleForFreeTrial:Z

    .line 2
    .line 3
    return p0
.end method

.method public isStudent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/UserInfo;->isStudent:Z

    .line 2
    .line 3
    return p0
.end method

.method public isValidStudent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/UserInfo;->isValidStudent:Z

    .line 2
    .line 3
    return p0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/UserInfo;->isEligibleForFreeTrial:Z

    .line 2
    .line 3
    int-to-byte p0, p0

    .line 4
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeByte(B)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
