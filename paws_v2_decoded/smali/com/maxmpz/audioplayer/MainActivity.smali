.class public final Lcom/maxmpz/audioplayer/MainActivity;
.super Lcom/maxmpz/audioplayer/common/BaseMainActivity;
.source "_"

# interfaces
.implements Lׅ/pm0;


# static fields
.field public static final Companion:Lׅ/dp0;

.field public static j:Z = true


# instance fields
.field public e:Lׅ/cp0;

.field public f:Ljava/lang/Boolean;

.field public g:Lcom/maxmpz/widget/MsgBus;

.field public h:Z

.field public final i:Lׅ/sm0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/dp0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/MainActivity;->Companion:Lׅ/dp0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/common/BaseMainActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/sm0;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/sm0;-><init>(Lcom/maxmpz/audioplayer/MainActivity;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->i:Lׅ/sm0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic getLockScreenHelper()Lׅ/qm0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/MainActivity;->getLockScreenHelper()Lׅ/sm0;

    move-result-object v0

    return-object v0
.end method

.method public getLockScreenHelper()Lׅ/sm0;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->i:Lׅ/sm0;

    return-object v0
.end method

.method public initialScanIfNeeded(Lcom/maxmpz/app/base/BaseApplication;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/maxmpz/audioplayer/Application;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/maxmpz/audioplayer/Application;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-eqz p1, :cond_1

    .line 10
    .line 11
    iget-object p1, p1, Lcom/maxmpz/audioplayer/Application;->v:Lׅ/w8;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Lׅ/w8;->х()V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final isBlendedPortraitWindow()Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-lez v4, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-lez v4, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-le v1, v0, :cond_1

    .line 39
    .line 40
    return v3

    .line 41
    :cond_1
    return v2

    .line 42
    :cond_2
    invoke-virtual {p0}, Landroid/app/Activity;->getLastNonConfigurationInstance()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    instance-of v4, v0, Lׅ/cp0;

    .line 47
    .line 48
    if-eqz v4, :cond_3

    .line 49
    .line 50
    move-object v1, v0

    .line 51
    check-cast v1, Lׅ/cp0;

    .line 52
    .line 53
    :cond_3
    if-eqz v1, :cond_4

    .line 54
    .line 55
    iget-boolean v0, v1, Lׅ/cp0;->В:Z

    .line 56
    .line 57
    return v0

    .line 58
    :cond_4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 59
    .line 60
    const/16 v1, 0x1e

    .line 61
    .line 62
    if-lt v0, v1, :cond_6

    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const-class v1, Landroid/view/WindowManager;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Landroid/view/WindowManager;

    .line 75
    .line 76
    invoke-interface {v0}, Landroid/view/WindowManager;->getCurrentWindowMetrics()Landroid/view/WindowMetrics;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getBounds()Landroid/graphics/Rect;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-lez v1, :cond_5

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-le v1, v0, :cond_5

    .line 99
    .line 100
    return v3

    .line 101
    :cond_5
    return v2

    .line 102
    :cond_6
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getSuperResources()Landroid/content/res/Resources;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iget v1, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 111
    .line 112
    if-lez v1, :cond_7

    .line 113
    .line 114
    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 115
    .line 116
    if-le v0, v1, :cond_7

    .line 117
    .line 118
    return v3

    .line 119
    :cond_7
    return v2
.end method

.method public onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Landroid/view/ViewGroup;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->G(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->h:Z

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->h:Z

    .line 28
    .line 29
    const-class v0, Lcom/maxmpz/audioplayer/Application;

    .line 30
    .line 31
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/maxmpz/audioplayer/Application;

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {v0, v1}, Lcom/maxmpz/app/base/BaseApplication;->p(Z)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 6

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    move-object v1, p1

    .line 5
    move-object p1, p0

    .line 6
    iget-object v0, p1, Lcom/maxmpz/audioplayer/MainActivity;->i:Lׅ/sm0;

    .line 7
    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-virtual/range {v0 .. v5}, Lׅ/sm0;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/common/BaseMainActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/common/BaseMainActivity;->d:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->i:Lׅ/sm0;

    .line 12
    .line 13
    iput-object p1, v0, Lׅ/sm0;->H:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    iget-object p1, v0, Lׅ/sm0;->B:Lcom/maxmpz/audioplayer/MainActivity;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "ls"

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v0, p1}, Lׅ/sm0;->В(Landroid/content/Intent;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    :goto_0
    const p1, 0x7f040024

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->х(I)Z

    .line 46
    .line 47
    .line 48
    sget-object p1, Lׅ/p20;->t0:Lׅ/mt1;

    .line 49
    .line 50
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 51
    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    new-instance p1, Lׅ/f50;

    .line 55
    .line 56
    const/16 v0, 0xb

    .line 57
    .line 58
    invoke-direct {p1, v0, p0}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const-wide/16 v0, 0x64

    .line 62
    .line 63
    iget-object v2, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 64
    .line 65
    invoke-virtual {v2, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 66
    .line 67
    .line 68
    :cond_3
    sget-boolean p1, Lcom/maxmpz/audioplayer/MainActivity;->j:Z

    .line 69
    .line 70
    if-eqz p1, :cond_4

    .line 71
    .line 72
    invoke-static {p0}, Lׅ/jp;->y(Landroid/content/Context;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    sput-boolean v3, Lcom/maxmpz/audioplayer/MainActivity;->j:Z

    .line 79
    .line 80
    invoke-static {p0}, Lׅ/jp;->y(Landroid/content/Context;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_4

    .line 85
    .line 86
    const-class p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 87
    .line 88
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/maxmpz/app/base/BaseApplication;->O()I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-gez p1, :cond_4

    .line 99
    .line 100
    new-instance p1, Landroid/content/Intent;

    .line 101
    .line 102
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const-string v1, "com.maxmpz.audioplayer.dialogs.MusicFoldersActivity"

    .line 110
    .line 111
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 116
    .line 117
    .line 118
    :cond_4
    :goto_1
    return-void
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->g:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 7

    .line 1
    const/16 v0, 0x52

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0d015d

    .line 6
    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    const v3, 0x7f0d0050

    .line 15
    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    move-object v2, p0

    .line 19
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->i:Lׅ/sm0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-string v1, "ls"

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lׅ/sm0;->В(Landroid/content/Intent;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    :goto_0
    invoke-super {p0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onPause()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->i:Lׅ/sm0;

    .line 5
    .line 6
    iget-boolean v1, v0, Lׅ/sm0;->y:Z

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/sm0;->x:Lcom/maxmpz/widget/StateBus;

    .line 11
    .line 12
    iget-object v2, v0, Lׅ/sm0;->X:Landroid/app/KeyguardManager;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const v3, 0x7f0d00a7

    .line 17
    .line 18
    .line 19
    invoke-interface {v1, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v3, 0x1

    .line 24
    if-ne v1, v3, :cond_0

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/app/KeyguardManager;->isKeyguardLocked()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    :cond_0
    invoke-virtual {v0}, Lׅ/sm0;->B()V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->i:Lׅ/sm0;

    .line 5
    .line 6
    iget-boolean v1, v0, Lׅ/sm0;->y:Z

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/sm0;->X:Landroid/app/KeyguardManager;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/app/KeyguardManager;->isKeyguardLocked()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    :cond_0
    invoke-virtual {v0}, Lׅ/sm0;->B()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public onRetainNonConfigurationInstance()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->e:Lׅ/cp0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Landroid/app/Activity;->onRetainNonConfigurationInstance()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    return-object v0
.end method

.method public final onStop()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->g:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0d0034

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->g:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    :cond_0
    move-object v1, v0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const v3, 0x7f0d048d

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    move-object v2, p0

    .line 22
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onStop()V

    .line 26
    .line 27
    .line 28
    iget-object v0, v2, Lcom/maxmpz/audioplayer/MainActivity;->i:Lׅ/sm0;

    .line 29
    .line 30
    iget-object v1, v0, Lׅ/sm0;->B:Lcom/maxmpz/audioplayer/MainActivity;

    .line 31
    .line 32
    sget-object v3, Lׅ/p20;->q0:Lׅ/mt1;

    .line 33
    .line 34
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 35
    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    iget-boolean v3, v0, Lׅ/sm0;->y:Z

    .line 39
    .line 40
    if-nez v3, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    instance-of v4, v3, Lׅ/rm0;

    .line 51
    .line 52
    if-eqz v4, :cond_1

    .line 53
    .line 54
    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v3, Lׅ/rm0;

    .line 59
    .line 60
    iget-object v3, v3, Lׅ/rm0;->A:Landroid/view/Window$Callback;

    .line 61
    .line 62
    invoke-virtual {v1, v3}, Landroid/view/Window;->setCallback(Landroid/view/Window$Callback;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    iget-object v0, v0, Lׅ/sm0;->P:Lׅ/v8;

    .line 66
    .line 67
    const/4 v1, 0x1

    .line 68
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 69
    .line 70
    .line 71
    :cond_2
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final recreateForBlendedWindow(Z)V
    .locals 1

    .line 1
    new-instance v0, Lׅ/cp0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lׅ/cp0;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->e:Lׅ/cp0;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->recreate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setDarkMainArtworkBars(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/MainActivity;->f:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x1

    .line 19
    const/4 v2, 0x0

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    const v3, 0x10104e0

    .line 23
    .line 24
    .line 25
    invoke-static {p0, v3}, Lcom/maxmpz/utils/AUtils;->t(Landroid/content/Context;I)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v3, 0x0

    .line 34
    :goto_0
    if-nez p1, :cond_2

    .line 35
    .line 36
    const v4, 0x7f010473

    .line 37
    .line 38
    .line 39
    invoke-static {p0, v4}, Lcom/maxmpz/utils/AUtils;->t(Landroid/content/Context;I)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const/4 v1, 0x0

    .line 47
    :goto_1
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 48
    .line 49
    const/16 v5, 0x1e

    .line 50
    .line 51
    if-lt v4, v5, :cond_6

    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/view/Window;->getInsetsController()Landroid/view/WindowInsetsController;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    :goto_2
    return-void

    .line 60
    :cond_3
    if-eqz v3, :cond_4

    .line 61
    .line 62
    const/16 v3, 0x8

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/4 v3, 0x0

    .line 66
    :goto_3
    if-eqz v1, :cond_5

    .line 67
    .line 68
    const/16 v2, 0x10

    .line 69
    .line 70
    :cond_5
    or-int v1, v3, v2

    .line 71
    .line 72
    const/16 v2, 0x18

    .line 73
    .line 74
    invoke-interface {v0, v1, v2}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 75
    .line 76
    .line 77
    goto :goto_7

    .line 78
    :cond_6
    const/16 v2, 0x17

    .line 79
    .line 80
    if-lt v4, v2, :cond_a

    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v3, :cond_7

    .line 91
    .line 92
    or-int/lit16 v2, v2, 0x2000

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_7
    and-int/lit16 v2, v2, -0x2001

    .line 96
    .line 97
    :goto_4
    const/16 v3, 0x1a

    .line 98
    .line 99
    if-lt v4, v3, :cond_9

    .line 100
    .line 101
    if-eqz v1, :cond_8

    .line 102
    .line 103
    or-int/lit8 v1, v2, 0x10

    .line 104
    .line 105
    :goto_5
    move v2, v1

    .line 106
    goto :goto_6

    .line 107
    :cond_8
    and-int/lit8 v1, v2, -0x11

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_9
    :goto_6
    invoke-virtual {v0, v2}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 111
    .line 112
    .line 113
    :cond_a
    :goto_7
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    iput-object p1, p0, Lcom/maxmpz/audioplayer/MainActivity;->f:Ljava/lang/Boolean;

    .line 118
    .line 119
    return-void
.end method
