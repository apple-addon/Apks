.class public Lcom/apple/android/music/model/SocialProfileFollowResponse;
.super LZ6/c;
.source "MusicApp"


# instance fields
.field public followState:Lcom/apple/android/music/model/SocialProfileStatus;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/SocialProfileFollowStatusTypeAdapter;
    .end annotation
.end field

.field public id:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field public serviceErrorLabel:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field public serviceErrorMessage:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
