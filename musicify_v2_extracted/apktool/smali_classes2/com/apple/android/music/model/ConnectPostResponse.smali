.class public Lcom/apple/android/music/model/ConnectPostResponse;
.super Lcom/apple/android/music/model/BaseStorePlatformResponse;
.source "MusicApp"


# instance fields
.field private post:Lcom/apple/android/music/model/ConnectPost;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "activity"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseStorePlatformResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getPost()Lcom/apple/android/music/model/ConnectPost;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPostResponse;->post:Lcom/apple/android/music/model/ConnectPost;

    .line 2
    .line 3
    return-object p0
.end method
