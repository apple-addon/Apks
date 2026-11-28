.class Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;->delete(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

.field final synthetic val$src:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$3;->val$src:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Boolean;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->stopBatchMode()V

    .line 3
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Aliyunpan:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$3;->val$src:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$3;->accept(Ljava/lang/Boolean;)V

    return-void
.end method
