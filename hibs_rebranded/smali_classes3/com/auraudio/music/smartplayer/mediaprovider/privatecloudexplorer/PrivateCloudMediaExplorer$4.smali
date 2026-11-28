.class Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->delete(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
        ">;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Ljava/util/List;)Ljava/lang/Boolean;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;)",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->deleteFiles(Ljava/util/List;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$4;->apply(Ljava/util/List;)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
