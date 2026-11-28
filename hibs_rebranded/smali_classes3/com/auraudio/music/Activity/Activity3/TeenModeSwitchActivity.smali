.class public Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# static fields
.field public static final d:I = 0xa


# instance fields
.field public final a:[I

.field public b:Z

.field public final c:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    filled-new-array {v0}, [I

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->a:[I

    .line 10
    .line 11
    new-instance v0, LB4/E4;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LB4/E4;-><init>(Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->c:Ljava/lang/Runnable;

    .line 17
    .line 18
    return-void
.end method

.method private synthetic A3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->onBackPressed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic B3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->b:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/TeenModeManager;->getInstance()Lcom/auraudio/music/tools/TeenModeManager;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/tools/TeenModeManager;->isTeenModeEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/TeenModeManager;->getInstance()Lcom/auraudio/music/tools/TeenModeManager;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/TeenModeManager;->setTeenModeEnable(Z)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->updateUI()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p1, Landroid/content/Intent;

    .line 28
    .line 29
    const-class v0, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;

    .line 30
    .line 31
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private synthetic C3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->z3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->clear()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static F3(Landroid/content/Context;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->D3()V

    return-void
.end method

.method private updateUI()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/TeenModeManager;->getInstance()Lcom/auraudio/music/tools/TeenModeManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/TeenModeManager;->isTeenModeEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const v1, 0x7f0a08fb

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroid/widget/TextView;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const v2, 0x7f13011a

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const v2, 0x7f130104

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    const v1, 0x7f0a08f9

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Landroid/widget/TextView;

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    const v2, 0x7f1306a9

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const v2, 0x7f1306aa

    .line 52
    .line 53
    .line 54
    :goto_1
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    if-eqz v0, :cond_3

    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/tools/TeenModeManager;->getInstance()Lcom/auraudio/music/tools/TeenModeManager;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/tools/TeenModeManager;->isAllTeenModeOk()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_3

    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const/4 v1, 0x0

    .line 78
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setCurrentPlayingAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 79
    .line 80
    .line 81
    new-instance v0, Ljava/lang/Thread;

    .line 82
    .line 83
    new-instance v1, LB4/F4;

    .line 84
    .line 85
    invoke-direct {v1}, LB4/F4;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 92
    .line 93
    .line 94
    :cond_3
    return-void
.end method

.method private v2()V
    .locals 2

    .line 1
    const v0, 0x7f0a094a

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    const v1, 0x7f1306a3

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 14
    .line 15
    .line 16
    const v0, 0x7f0a03e9

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, LB4/G4;

    .line 24
    .line 25
    invoke-direct {v1, p0}, LB4/G4;-><init>(Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    const v0, 0x7f0a08f9

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, LB4/H4;

    .line 39
    .line 40
    invoke-direct {v1, p0}, LB4/H4;-><init>(Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    const v0, 0x7f0a08fb

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-instance v1, LB4/I4;

    .line 54
    .line 55
    invoke-direct {v1, p0}, LB4/I4;-><init>(Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 59
    .line 60
    .line 61
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->updateUI()V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public static synthetic v3()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->E3()V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->C3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->B3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->A3(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final synthetic D3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->a:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aput v1, v0, v1

    .line 5
    .line 6
    iput-boolean v1, p0, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->b:Z

    .line 7
    .line 8
    return-void
.end method

.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d006b

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->v2()V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0a01ec

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->updateUI()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final z3()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->a:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget v2, v0, v1

    .line 5
    .line 6
    const/4 v3, 0x1

    .line 7
    add-int/2addr v2, v3

    .line 8
    aput v2, v0, v1

    .line 9
    .line 10
    const/16 v0, 0xa

    .line 11
    .line 12
    if-lt v2, v0, :cond_0

    .line 13
    .line 14
    iput-boolean v3, p0, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->b:Z

    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->c:Ljava/lang/Runnable;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->c:Ljava/lang/Runnable;

    .line 38
    .line 39
    const-wide/16 v2, 0x3e8

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 42
    .line 43
    .line 44
    return-void
.end method
