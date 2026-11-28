.class public Lcom/apple/android/music/data/subscription/SubscriptionsResponse;
.super Lcom/apple/android/music/model/BaseResponse;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/data/subscription/SubscriptionsResponse;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private active:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/subscription/SubscriptionDetail;",
            ">;"
        }
    .end annotation
.end field

.field private subscriptions:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/SubscriptionsTypeAdapter;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/subscription/Subscription2;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field userInfo:Lcom/apple/android/music/data/subscription/UserInfo;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/data/subscription/SubscriptionsResponse$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/data/subscription/SubscriptionsResponse$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/data/subscription/SubscriptionsResponse;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Ljava/util/List;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/SubscriptionsResponse;->subscriptions:Ljava/util/List;

    .line 11
    .line 12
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

.method public getActive()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/subscription/SubscriptionDetail;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionsResponse;->active:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubscriptions()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/subscription/Subscription2;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionsResponse;->subscriptions:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUserInfo()Lcom/apple/android/music/data/subscription/UserInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionsResponse;->userInfo:Lcom/apple/android/music/data/subscription/UserInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public setSubscriptions(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/subscription/Subscription2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/SubscriptionsResponse;->subscriptions:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionsResponse;->subscriptions:Ljava/util/List;

    .line 2
    .line 3
    check-cast p0, Ljava/io/Serializable;

    .line 4
    .line 5
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeSerializable(Ljava/io/Serializable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
