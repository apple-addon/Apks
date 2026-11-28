.class public Lcom/apple/android/music/model/SocialProfileResponse$ProfileRelationshipData;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/SocialProfileResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ProfileRelationshipData"
.end annotation


# instance fields
.field public followRequestCount:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "followRequestCount"
    .end annotation
.end field

.field public hasRequestedToFollow:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasOwnerRequestedToFollowUser"
    .end annotation
.end field

.field public profileFollowState:Lcom/apple/android/music/model/SocialProfileStatus;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/SocialProfileFollowStatusTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "followState"
    .end annotation
.end field

.field public profileId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "socialProfileId"
    .end annotation
.end field

.field public profileReverseFollowState:Lcom/apple/android/music/model/SocialProfileStatus;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/SocialProfileFollowStatusTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "reverseFollowState"
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/model/SocialProfileResponse;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/SocialProfileResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SocialProfileResponse$ProfileRelationshipData;->this$0:Lcom/apple/android/music/model/SocialProfileResponse;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
