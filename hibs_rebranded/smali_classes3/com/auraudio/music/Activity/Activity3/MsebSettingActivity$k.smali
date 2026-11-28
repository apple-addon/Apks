.class public Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 14
    .line 15
    new-instance p2, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k$a;

    .line 16
    .line 17
    invoke-direct {p2, p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k$a;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 29
    .line 30
    const-string v1, "Mseb_is_open"

    .line 31
    .line 32
    invoke-virtual {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 48
    .line 49
    invoke-virtual {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    if-eqz p2, :cond_2

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->V3()V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p1}, Lt5/G;->setAllDataToNative()V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->U3()V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 75
    .line 76
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-interface {p1}, Lt5/G;->saveAllProgressDataToLocal()V

    .line 81
    .line 82
    .line 83
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 84
    .line 85
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-interface {p1, p2}, Lt5/G;->enlableMseb(Z)V

    .line 90
    .line 91
    .line 92
    :goto_1
    return-void
.end method
