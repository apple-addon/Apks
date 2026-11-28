.class Lcom/auraudio/music/tools/VolumeAjustDialog$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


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
.method public constructor <init>(Lcom/auraudio/music/tools/VolumeAjustDialog;Landroid/os/Handler;Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->this$0:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->val$handler:Landroid/os/Handler;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->val$mPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->val$activity:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 1

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->val$handler:Landroid/os/Handler;

    .line 4
    .line 5
    const/4 p3, 0x1

    .line 6
    invoke-virtual {p1, p3}, Landroid/os/Handler;->hasMessages(I)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->val$handler:Landroid/os/Handler;

    .line 13
    .line 14
    invoke-virtual {p1, p3}, Landroid/os/Handler;->removeMessages(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->val$mPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 18
    .line 19
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setCurVolLevel(I)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->this$0:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 23
    .line 24
    iget-object p3, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->val$activity:Landroid/app/Activity;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->val$mPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 27
    .line 28
    invoke-static {p1, p3, v0, p2}, Lcom/auraudio/music/tools/VolumeAjustDialog;->access$000(Lcom/auraudio/music/tools/VolumeAjustDialog;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;I)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->val$handler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Handler;->hasMessages(I)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->val$handler:Landroid/os/Handler;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$3;->val$handler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const-wide/16 v1, 0xfa0

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method
