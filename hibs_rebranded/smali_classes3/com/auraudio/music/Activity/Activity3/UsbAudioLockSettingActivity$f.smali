.class public Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;
.super Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onRenderChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;->onRenderChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const/16 v0, 0xe3

    .line 9
    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const/16 p2, 0xe6

    .line 17
    .line 18
    if-ne p1, p2, :cond_1

    .line 19
    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 21
    .line 22
    new-instance p2, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f$a;

    .line 23
    .line 24
    invoke-direct {p2, p0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f$a;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method
