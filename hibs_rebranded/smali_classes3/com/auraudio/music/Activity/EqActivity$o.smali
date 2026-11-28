.class public Lcom/auraudio/music/Activity/EqActivity$o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/EqActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "o"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/EqActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/EqActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$o;->a:Lcom/auraudio/music/Activity/EqActivity;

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
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity$o;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const v1, 0x7f1303e3

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$o;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/Activity/EqActivity;->A4(Lcom/auraudio/music/Activity/EqActivity;)Lcom/kyleduo/switchbutton/SwitchButton;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    if-eqz p2, :cond_1

    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$o;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/EqActivity;->I4()V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const/4 v0, 0x1

    .line 56
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqEnable(Z)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$o;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/EqActivity;->G4()V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqEnable(Z)V

    .line 70
    .line 71
    .line 72
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    const-string v0, "equalizer"

    .line 77
    .line 78
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity$o;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 79
    .line 80
    invoke-virtual {p1, v0, p2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 81
    .line 82
    .line 83
    new-instance p1, Landroid/content/Intent;

    .line 84
    .line 85
    const-string v0, "equalizer_enable"

    .line 86
    .line 87
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const-string v0, "isenable"

    .line 91
    .line 92
    invoke-virtual {p1, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 93
    .line 94
    .line 95
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity$o;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 96
    .line 97
    invoke-static {p2}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p2, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 102
    .line 103
    .line 104
    :goto_1
    return-void
.end method
