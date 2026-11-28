.class Lcom/hiby/music/sdk/MediaPlayer$EventListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "EventListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onData([BIIII)V
    .locals 0

    return-void
.end method

.method public onError(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1400(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;->error(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$1500(Lcom/hiby/music/sdk/MediaPlayer;I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onOutputChanged(II)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$1000(Lcom/hiby/music/sdk/MediaPlayer;)Landroid/util/SparseArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 12
    .line 13
    if-eqz p1, :cond_4

    .line 14
    .line 15
    iget-object p2, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 16
    .line 17
    invoke-static {p2}, Lcom/hiby/music/sdk/MediaPlayer;->access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    and-int/lit16 p2, p2, 0xe7

    .line 26
    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p2}, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDisconnected()V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object p2, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 37
    .line 38
    invoke-static {p2, p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$302(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 39
    .line 40
    .line 41
    iget-object p2, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 42
    .line 43
    invoke-static {p2}, Lcom/hiby/music/sdk/MediaPlayer;->access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->init()V

    .line 48
    .line 49
    .line 50
    instance-of p2, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;

    .line 51
    .line 52
    if-eqz p2, :cond_1

    .line 53
    .line 54
    move-object p2, p1

    .line 55
    check-cast p2, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;

    .line 56
    .line 57
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->initVolIfNeeded()V

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    const/16 v0, 0xe6

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    if-eq p2, v0, :cond_2

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    const/16 v0, 0xe8

    .line 74
    .line 75
    if-eq p2, v0, :cond_2

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    const/16 v0, 0xe3

    .line 82
    .line 83
    if-eq p2, v0, :cond_2

    .line 84
    .line 85
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    const-string v0, "set_digital_vol"

    .line 90
    .line 91
    invoke-virtual {p2, v0, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 92
    .line 93
    .line 94
    :cond_2
    iget-object p2, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 95
    .line 96
    invoke-static {p2, p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$1200(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_3

    .line 106
    .line 107
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, Lcom/hiby/music/sdk/SmartAv;->native_resume()V

    .line 112
    .line 113
    .line 114
    :cond_3
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 115
    .line 116
    invoke-static {p1, v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$1302(Lcom/hiby/music/sdk/MediaPlayer;Z)Z

    .line 117
    .line 118
    .line 119
    :cond_4
    return-void
.end method

.method public onStreamEnd()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1700(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStreamStart(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1400(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;->prepared()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$EventListener;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$1600(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
