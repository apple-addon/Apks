.class public Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 2
    .line 3
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->D3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;I)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 7
    .line 8
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->E3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;I)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 12
    .line 13
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->F3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;I)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->saveDefaultGainValue(Landroid/content/Context;I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->y3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    return-void
.end method
