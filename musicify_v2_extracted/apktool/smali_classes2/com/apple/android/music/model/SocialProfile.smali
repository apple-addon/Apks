.class public Lcom/apple/android/music/model/SocialProfile;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/model/SocialProfile;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private contactDetails:Lcom/apple/android/music/model/ContactRequestBodyModel;

.field private followRequestCount:I

.field private followState:Lcom/apple/android/music/model/SocialProfileStatus;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "followState"
    .end annotation
.end field

.field public genreExplanation:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "topGenres"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected handle:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "handle"
    .end annotation
.end field

.field private hasLinkedEntities:Z

.field private hasOwnerRequestedToFollow:Z

.field public isLightProfile:Z

.field public isPrivate:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isPrivate"
    .end annotation
.end field

.field public isVerified:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isVerified"
    .end annotation
.end field

.field public networkBadgeUrl:Ljava/lang/String;

.field private reverseFollowState:Lcom/apple/android/music/model/SocialProfileStatus;

.field private shortUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "shortUrl"
    .end annotation
.end field

.field public socialProfileId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "socialProfileId"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/model/SocialProfile$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/model/SocialProfile$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/model/SocialProfile;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x25

    .line 1
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 2
    sget-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    iput-object v0, p0, Lcom/apple/android/music/model/SocialProfile;->followState:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 3
    iput-object v0, p0, Lcom/apple/android/music/model/SocialProfile;->reverseFollowState:Lcom/apple/android/music/model/SocialProfileStatus;

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lcom/apple/android/music/model/SocialProfile;->hasOwnerRequestedToFollow:Z

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/model/SocialProfile;->hasLinkedEntities:Z

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/model/SocialProfile;-><init>()V

    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/model/SocialProfile;

    .line 8
    iget-object v0, p1, Lcom/apple/android/music/model/SocialProfile;->handle:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/model/SocialProfile;->handle:Ljava/lang/String;

    .line 9
    iget-object v0, p1, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    .line 10
    iget-object p1, p1, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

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

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/model/SocialProfile;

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
    check-cast p1, Lcom/apple/android/music/model/SocialProfile;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p0, v1, v3}, Lcom/apple/android/music/model/SocialProfile;->isEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v3, p1, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p0, v1, v3}, Lcom/apple/android/music/model/SocialProfile;->isEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/model/SocialProfile;->handle:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v3, p1, Lcom/apple/android/music/model/SocialProfile;->handle:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0, v1, v3}, Lcom/apple/android/music/model/SocialProfile;->isEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    iget-object v1, p0, Lcom/apple/android/music/model/SocialProfile;->followState:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 44
    .line 45
    iget-object v3, p1, Lcom/apple/android/music/model/SocialProfile;->followState:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 46
    .line 47
    invoke-virtual {p0, v1, v3}, Lcom/apple/android/music/model/SocialProfile;->isEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    iget-boolean v1, p0, Lcom/apple/android/music/model/SocialProfile;->isPrivate:Z

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfile;->isPrivate()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-ne v1, v3, :cond_2

    .line 60
    .line 61
    iget v1, p0, Lcom/apple/android/music/model/SocialProfile;->followRequestCount:I

    .line 62
    .line 63
    iget v3, p1, Lcom/apple/android/music/model/SocialProfile;->followRequestCount:I

    .line 64
    .line 65
    if-ne v1, v3, :cond_2

    .line 66
    .line 67
    iget-boolean p0, p0, Lcom/apple/android/music/model/SocialProfile;->hasOwnerRequestedToFollow:Z

    .line 68
    .line 69
    iget-boolean p1, p1, Lcom/apple/android/music/model/SocialProfile;->hasOwnerRequestedToFollow:Z

    .line 70
    .line 71
    if-ne p0, p1, :cond_2

    .line 72
    .line 73
    return v0

    .line 74
    :cond_2
    return v2
.end method

.method public getCaption()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/SocialProfile;->genreExplanation:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string v0, ", "

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfile;->genreExplanation:Ljava/util/List;

    .line 14
    .line 15
    invoke-static {v0, p0}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public getContactDetails()Lcom/apple/android/music/model/ContactRequestBodyModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfile;->contactDetails:Lcom/apple/android/music/model/ContactRequestBodyModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFollowRequestCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/SocialProfile;->followRequestCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getHandle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfile;->handle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getNetworkBadgeUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfile;->networkBadgeUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getReverseFollowState()Lcom/apple/android/music/model/SocialProfileStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfile;->reverseFollowState:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSecondaryImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfile;->networkBadgeUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/SocialProfile;->shortUrl:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfile;->shortUrl:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->url:Ljava/lang/String;

    .line 15
    .line 16
    return-object p0
.end method

.method public getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfile;->followState:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSocialProfileId()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfile;->handle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    const/16 v2, 0x20f

    .line 13
    .line 14
    add-int/2addr v2, v0

    .line 15
    mul-int/lit8 v2, v2, 0x1f

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move v0, v1

    .line 27
    :goto_1
    add-int/2addr v2, v0

    .line 28
    mul-int/lit8 v2, v2, 0x1f

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/model/SocialProfile;->handle:Ljava/lang/String;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move v0, v1

    .line 40
    :goto_2
    add-int/2addr v2, v0

    .line 41
    mul-int/lit8 v2, v2, 0x1f

    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/model/SocialProfile;->followState:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    :cond_3
    add-int/2addr v2, v1

    .line 52
    mul-int/lit8 v2, v2, 0x1f

    .line 53
    .line 54
    iget-boolean v0, p0, Lcom/apple/android/music/model/SocialProfile;->isPrivate:Z

    .line 55
    .line 56
    xor-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    add-int/2addr v2, v0

    .line 59
    mul-int/lit8 v2, v2, 0x1f

    .line 60
    .line 61
    iget v0, p0, Lcom/apple/android/music/model/SocialProfile;->followRequestCount:I

    .line 62
    .line 63
    add-int/2addr v2, v0

    .line 64
    mul-int/lit8 v2, v2, 0x1f

    .line 65
    .line 66
    iget-boolean p0, p0, Lcom/apple/android/music/model/SocialProfile;->hasOwnerRequestedToFollow:Z

    .line 67
    .line 68
    xor-int/lit8 p0, p0, 0x1

    .line 69
    .line 70
    add-int/2addr v2, p0

    .line 71
    return v2
.end method

.method public isEquals(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-eq p1, p2, :cond_1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method public isHasLinkedEntities()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/SocialProfile;->hasLinkedEntities:Z

    .line 2
    .line 3
    return p0
.end method

.method public isHasOwnerRequestedToFollow()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/SocialProfile;->hasOwnerRequestedToFollow:Z

    .line 2
    .line 3
    return p0
.end method

.method public isPrivate()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/SocialProfile;->isPrivate:Z

    .line 2
    .line 3
    return p0
.end method

.method public setContactDetails(Lcom/apple/android/music/model/ContactRequestBodyModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SocialProfile;->contactDetails:Lcom/apple/android/music/model/ContactRequestBodyModel;

    .line 2
    .line 3
    return-void
.end method

.method public setFollowRequestCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/SocialProfile;->followRequestCount:I

    .line 2
    .line 3
    const/16 p1, 0x8e

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setHandle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SocialProfile;->handle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHasLinkedEntities(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/SocialProfile;->hasLinkedEntities:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHasOwnerRequestedToFollow(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/SocialProfile;->hasOwnerRequestedToFollow:Z

    .line 2
    .line 3
    const/16 p1, 0x9d

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setNetworkBadgeUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SocialProfile;->networkBadgeUrl:Ljava/lang/String;

    .line 2
    .line 3
    const/16 p1, 0x12d

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setPrivate(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/SocialProfile;->isPrivate:Z

    .line 2
    .line 3
    return-void
.end method

.method public setReverseFollowState(Lcom/apple/android/music/model/SocialProfileStatus;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SocialProfile;->reverseFollowState:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    return-void
.end method

.method public setShortUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SocialProfile;->shortUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/apple/android/music/model/SocialProfile;->followState:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/model/SocialProfile;->followState:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p0}, Landroidx/databinding/a;->notifyChange()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SocialProfile;->handle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeSerializable(Ljava/io/Serializable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
