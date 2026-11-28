.class Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/SmartPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$102(Lcom/auraudio/music/smartplayer/SmartPlayer;J)J

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$200(Lcom/auraudio/music/smartplayer/SmartPlayer;)Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;->requestNotifyErr(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onRenderChange(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$600(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyRenderChanged(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$700(Lcom/auraudio/music/smartplayer/SmartPlayer;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onStreamEnd()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyAuidoComplete()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$500(Lcom/auraudio/music/smartplayer/SmartPlayer;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$502(Lcom/auraudio/music/smartplayer/SmartPlayer;Z)Z

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$402(Lcom/auraudio/music/smartplayer/SmartPlayer;Z)Z

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getCurrentPositionOrigIndex()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(II)Z

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->next(Z)Z

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public onStreamStart(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$102(Lcom/auraudio/music/smartplayer/SmartPlayer;J)J

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$300(Lcom/auraudio/music/smartplayer/SmartPlayer;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyAudioStarted(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyStreamOutStart()V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$400(Lcom/auraudio/music/smartplayer/SmartPlayer;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$402(Lcom/auraudio/music/smartplayer/SmartPlayer;Z)Z

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public onUsbStateChanged(ILandroid/hardware/usb/UsbDevice;)V
    .locals 3

    .line 1
    const/4 p2, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$800()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$800()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->usb_devices_connected:I

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {p1, v1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 31
    .line 32
    iput-boolean v0, p1, Lcom/auraudio/music/smartplayer/SmartPlayer;->isUsbConnected:Z

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_1

    .line 42
    .line 43
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->updateRender()V

    .line 48
    .line 49
    .line 50
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$800()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$800()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->usb_devices_disconnected:I

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {p1, v0, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 76
    .line 77
    iput-boolean p2, p1, Lcom/auraudio/music/smartplayer/SmartPlayer;->isUsbConnected:Z

    .line 78
    .line 79
    :goto_0
    return-void
.end method
