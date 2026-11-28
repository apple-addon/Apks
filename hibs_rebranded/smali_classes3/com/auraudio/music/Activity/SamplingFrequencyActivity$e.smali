.class public Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/SamplingFrequencyActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object p2, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 26
    .line 27
    invoke-virtual {p2}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const v0, 0x7f1303e3

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->z3()V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    if-eqz p2, :cond_1

    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 50
    .line 51
    invoke-static {v0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->x3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)Landroid/widget/ListView;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->getSupportRateList()[I

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 64
    .line 65
    invoke-static {v1}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->w3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->setUseSampling([I)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 73
    .line 74
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->y3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 79
    .line 80
    invoke-static {v0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->x3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)Landroid/widget/ListView;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const/4 v1, 0x4

    .line 85
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 86
    .line 87
    .line 88
    :goto_0
    if-eqz p1, :cond_2

    .line 89
    .line 90
    invoke-virtual {p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->enableForceRate(Z)V

    .line 91
    .line 92
    .line 93
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 94
    .line 95
    invoke-static {p1}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->w3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 100
    .line 101
    .line 102
    return-void
.end method
