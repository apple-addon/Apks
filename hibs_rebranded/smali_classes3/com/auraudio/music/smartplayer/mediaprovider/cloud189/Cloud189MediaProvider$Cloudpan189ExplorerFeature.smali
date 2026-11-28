.class Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider$Cloudpan189ExplorerFeature;
.super Lcom/auraudio/music/smartplayer/mediaprovider/Feature;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Cloudpan189ExplorerFeature"
.end annotation


# instance fields
.field mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider$Cloudpan189ExplorerFeature;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider;

    .line 2
    .line 3
    const-string v0, "media_explorer"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider$Cloudpan189ExplorerFeature;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public func()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider$Cloudpan189ExplorerFeature;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;

    .line 2
    .line 3
    return-object v0
.end method
