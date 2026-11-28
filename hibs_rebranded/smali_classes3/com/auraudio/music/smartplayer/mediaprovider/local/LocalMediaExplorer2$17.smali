.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$17;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->delete(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$17;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Downloaded:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
