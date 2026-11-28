.class public Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/UsbAudioSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onRenderChange(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d$a;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d$a;-><init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
