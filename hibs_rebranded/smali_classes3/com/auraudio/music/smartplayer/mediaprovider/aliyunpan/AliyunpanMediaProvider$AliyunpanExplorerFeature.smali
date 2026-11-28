.class Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider$AliyunpanExplorerFeature;
.super Lcom/auraudio/music/smartplayer/mediaprovider/Feature;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "AliyunpanExplorerFeature"
.end annotation


# instance fields
.field mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider$AliyunpanExplorerFeature;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider;

    .line 2
    .line 3
    const-string v0, "media_explorer"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider$AliyunpanExplorerFeature;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public func()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider$AliyunpanExplorerFeature;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

    .line 2
    .line 3
    return-object v0
.end method
