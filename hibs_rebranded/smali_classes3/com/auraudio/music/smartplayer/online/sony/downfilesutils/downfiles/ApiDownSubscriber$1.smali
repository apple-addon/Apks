.class Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->update(JJZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Long;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->access$000(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getState()Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;->PAUSE:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    if-eq v0, v1, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->access$000(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getState()Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;->STOP:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    if-ne v0, v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->access$000(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;->DOWN:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->setState(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;)V

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->access$100(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)Ljava/lang/ref/WeakReference;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV5/a;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->access$000(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getCountLength()J

    move-result-wide v3

    invoke-virtual {v0, v1, v2, v3, v4}, LV5/a;->updateProgress(JJ)V

    :cond_1
    :goto_0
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
    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber$1;->accept(Ljava/lang/Long;)V

    return-void
.end method
