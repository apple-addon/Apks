.class public Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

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
    .locals 3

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
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 17
    .line 18
    invoke-virtual {p2}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const v1, 0x7f1303e3

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)Landroid/widget/CheckBox;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_0
    if-eqz p2, :cond_1

    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->O3()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->N3()V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 60
    .line 61
    const-string v2, "sliding_eq"

    .line 62
    .line 63
    invoke-virtual {p1, v2, p2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 71
    .line 72
    invoke-virtual {p1, v2, v1, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 73
    .line 74
    .line 75
    if-eqz p2, :cond_2

    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->r4()V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/PeakingMixerTools;->getInstance()Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/PeakingMixerTools;->setPeakingSwitch(I)V

    .line 88
    .line 89
    .line 90
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->s4()V

    .line 93
    .line 94
    .line 95
    :goto_2
    return-void
.end method
