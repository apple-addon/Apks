.class Lcom/auraudio/music/tools/VolumeAjustDialog$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/VolumeAjustDialog;->showVolDialog(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/os/Handler;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/VolumeAjustDialog;

.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$handler:Landroid/os/Handler;

.field final synthetic val$mPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/VolumeAjustDialog;Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/os/Handler;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->this$0:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$mPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$handler:Landroid/os/Handler;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$activity:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$mPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_2

    .line 5
    .line 6
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->hasVolCtrl()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_2

    .line 11
    .line 12
    const/16 p1, 0x19

    .line 13
    .line 14
    if-ne p2, p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$mPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 23
    .line 24
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->volDown()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/16 p1, 0x18

    .line 29
    .line 30
    if-ne p2, p1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$mPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 39
    .line 40
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->volUp()V

    .line 41
    .line 42
    .line 43
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$handler:Landroid/os/Handler;

    .line 44
    .line 45
    const/4 p2, 0x1

    .line 46
    invoke-virtual {p1, p2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$handler:Landroid/os/Handler;

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 55
    .line 56
    .line 57
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->this$0:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 58
    .line 59
    iget-object p3, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$activity:Landroid/app/Activity;

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$mPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 62
    .line 63
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurVolLevel()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    iget-object v2, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$mPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 68
    .line 69
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getMaxVolLevel()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-virtual {p1, p3, v0, v1, v2}, Lcom/auraudio/music/tools/VolumeAjustDialog;->setProgress(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;II)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$2;->val$handler:Landroid/os/Handler;

    .line 77
    .line 78
    const-wide/16 v0, 0xfa0

    .line 79
    .line 80
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 81
    .line 82
    .line 83
    return p2

    .line 84
    :cond_2
    return v0
.end method
