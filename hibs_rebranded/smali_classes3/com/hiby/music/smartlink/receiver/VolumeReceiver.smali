.class public Lcom/hiby/music/smartlink/receiver/VolumeReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getCurVolume()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_vol(I)I

    .line 6
    .line 7
    .line 8
    return-void
.end method
