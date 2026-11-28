.class public Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$c;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;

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
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 v0, 0xe3

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
