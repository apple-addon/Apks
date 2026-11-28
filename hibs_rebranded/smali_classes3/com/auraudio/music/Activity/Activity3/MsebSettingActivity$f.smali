.class public Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->a4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public Dragchange()V
    .locals 0

    return-void
.end method

.method public playMusicwillChange()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MmqStateTools;->getCurrentPlayIsMmq()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 10
    .line 11
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$f$a;

    .line 12
    .line 13
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$f$a;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$f;Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public playStateChange(Z)V
    .locals 0

    return-void
.end method
