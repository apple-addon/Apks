.class public Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;->onRenderChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f$a;->a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f$a;->a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->B3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
