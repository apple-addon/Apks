.class public Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field connectPost:Lcom/apple/android/music/model/ConnectPost;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getConnectPost()Lcom/apple/android/music/model/ConnectPost;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;->connectPost:Lcom/apple/android/music/model/ConnectPost;

    .line 2
    .line 3
    return-object p0
.end method

.method public setConnectPost(Lcom/apple/android/music/model/ConnectPost;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;->connectPost:Lcom/apple/android/music/model/ConnectPost;

    .line 2
    .line 3
    return-void
.end method
