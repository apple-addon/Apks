.class Lcom/auraudio/music/media/dlna/DlnaManager$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/media/dlna/DlnaManager;->startDmc(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/media/dlna/DlnaManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/dlna/DlnaManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$3;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public changeTo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$3;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$1200(Lcom/auraudio/music/media/dlna/DlnaManager;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$3;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$1000(Lcom/auraudio/music/media/dlna/DlnaManager;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public pause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager$3;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$1100(Lcom/auraudio/music/media/dlna/DlnaManager;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public play()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager$3;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$1000(Lcom/auraudio/music/media/dlna/DlnaManager;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public seek(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager$3;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$1300(Lcom/auraudio/music/media/dlna/DlnaManager;J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
