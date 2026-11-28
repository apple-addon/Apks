.class Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/MmqStateTools;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyMmqEventListener"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;
    }
.end annotation


# instance fields
.field private handler:Landroid/os/Handler;

.field ismmq:Z

.field private mMyRunnable:Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;

.field private oldValue:Z

.field final synthetic this$0:Lcom/auraudio/music/tools/MmqStateTools;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/MmqStateTools;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->this$0:Lcom/auraudio/music/tools/MmqStateTools;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->ismmq:Z

    .line 8
    .line 9
    iput-boolean p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->oldValue:Z

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->oldValue:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$402(Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->oldValue:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public onActivedChanged(I)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    iput-boolean v0, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->ismmq:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->this$0:Lcom/auraudio/music/tools/MmqStateTools;

    .line 9
    .line 10
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/MmqStateTools;->access$002(Lcom/auraudio/music/tools/MmqStateTools;I)I

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->this$0:Lcom/auraudio/music/tools/MmqStateTools;

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/MmqStateTools;->access$102(Lcom/auraudio/music/tools/MmqStateTools;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->this$0:Lcom/auraudio/music/tools/MmqStateTools;

    .line 27
    .line 28
    iget-boolean v0, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->ismmq:Z

    .line 29
    .line 30
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/MmqStateTools;->access$200(Lcom/auraudio/music/tools/MmqStateTools;Z)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->handler:Landroid/os/Handler;

    .line 34
    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    new-instance p1, Landroid/os/Handler;

    .line 38
    .line 39
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->handler:Landroid/os/Handler;

    .line 43
    .line 44
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->mMyRunnable:Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;

    .line 45
    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    new-instance p1, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;-><init>(Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;Lcom/auraudio/music/tools/MmqStateTools$1;)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->mMyRunnable:Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;

    .line 55
    .line 56
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->handler:Landroid/os/Handler;

    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener;->mMyRunnable:Lcom/auraudio/music/tools/MmqStateTools$MyMmqEventListener$MyRunnable;

    .line 59
    .line 60
    const-wide/16 v1, 0x1f4

    .line 61
    .line 62
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public onFsChanged(I)V
    .locals 0

    return-void
.end method

.method public onLightChanged(I)V
    .locals 0

    return-void
.end method

.method public onOrfsChanged(ILjava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onOrfsStringChanged(Ljava/lang/String;)V
    .locals 0

    return-void
.end method
