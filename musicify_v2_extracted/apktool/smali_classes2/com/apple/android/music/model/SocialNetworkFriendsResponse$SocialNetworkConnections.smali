.class Lcom/apple/android/music/model/SocialNetworkFriendsResponse$SocialNetworkConnections;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/SocialNetworkFriendsResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SocialNetworkConnections"
.end annotation


# instance fields
.field private id:Ljava/lang/String;

.field stringForDisplay:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ReasonTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "reason"
    .end annotation
.end field

.field private subscriberId:Ljava/lang/String;

.field final synthetic this$0:Lcom/apple/android/music/model/SocialNetworkFriendsResponse;


# direct methods
.method private constructor <init>(Lcom/apple/android/music/model/SocialNetworkFriendsResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SocialNetworkFriendsResponse$SocialNetworkConnections;->this$0:Lcom/apple/android/music/model/SocialNetworkFriendsResponse;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetworkFriendsResponse$SocialNetworkConnections;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubscriberId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialNetworkFriendsResponse$SocialNetworkConnections;->subscriberId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
