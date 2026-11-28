.class public final Lcom/auris/audioplayer/MainActivity;
.super Lcom/auris/audioplayer/common/BaseMainActivity;
.source "_"

# interfaces
.implements Lׅ/in0;


# static fields
.field public static final Companion:Lׅ/tp0;

.field public static h:Z = true


# instance fields
.field public e:Lcom/auris/widget/MsgBus;

.field public f:Z

.field public final g:Lׅ/ln0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/tp0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auris/audioplayer/MainActivity;->Companion:Lׅ/tp0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/common/BaseMainActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/ln0;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/ln0;-><init>(Lcom/auris/audioplayer/MainActivity;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auris/audioplayer/MainActivity;->g:Lׅ/ln0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic getLockScreenHelper()Lׅ/jn0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/MainActivity;->getLockScreenHelper()Lׅ/ln0;

    move-result-object v0

    return-object v0
.end method

.method public getLockScreenHelper()Lׅ/ln0;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auris/audioplayer/MainActivity;->g:Lׅ/ln0;

    return-object v0
.end method

.method public initialScanIfNeeded(Lcom/auris/app/base/BaseApplication;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auris/audioplayer/Application;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/auris/audioplayer/Application;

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
    iget-object p1, p1, Lcom/auris/audioplayer/Application;->v:Lׅ/y8;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Lׅ/y8;->х()V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auris/audioplayer/common/BaseActivity;->onAttachedToWindow()V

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
    invoke-static {v0}, Lcom/auris/utils/AUtils;->G(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    iget-boolean v0, p0, Lcom/auris/audioplayer/MainActivity;->f:Z

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lcom/auris/audioplayer/MainActivity;->f:Z

    .line 28
    .line 29
    const-class v0, Lcom/auris/audioplayer/Application;

    .line 30
    .line 31
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/auris/audioplayer/Application;

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {v0, v1}, Lcom/auris/app/base/BaseApplication;->P(Z)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 6

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/auris/audioplayer/common/BaseActivity;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    move-object v1, p1

    .line 5
    move-object p1, p0

    .line 6
    iget-object v0, p1, Lcom/auris/audioplayer/MainActivity;->g:Lׅ/ln0;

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
    invoke-virtual/range {v0 .. v5}, Lׅ/ln0;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/common/BaseMainActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/auris/audioplayer/common/BaseMainActivity;->d:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/auris/widget/app/BasePowerWidgetActivity;->K:Lcom/auris/widget/MsgBus;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auris/audioplayer/MainActivity;->g:Lׅ/ln0;

    .line 12
    .line 13
    iput-object p1, v0, Lׅ/ln0;->H:Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    iget-object p1, v0, Lׅ/ln0;->B:Lcom/auris/audioplayer/MainActivity;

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
    invoke-virtual {v0, p1}, Lׅ/ln0;->В(Landroid/content/Intent;)Z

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
    invoke-virtual {p0, p1}, Lcom/auris/widget/app/BasePowerWidgetActivity;->х(I)Z

    .line 46
    .line 47
    .line 48
    sget-object p1, Lׅ/b40;->s0:Lׅ/xu1;

    .line 49
    .line 50
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 51
    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    new-instance p1, Lׅ/u70;

    .line 55
    .line 56
    const/16 v0, 0x9

    .line 57
    .line 58
    invoke-direct {p1, v0, p0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const-wide/16 v0, 0x64

    .line 62
    .line 63
    iget-object v2, p0, Lcom/auris/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 64
    .line 65
    invoke-virtual {v2, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 66
    .line 67
    .line 68
    :cond_3
    sget-boolean p1, Lcom/auris/audioplayer/MainActivity;->h:Z

    .line 69
    .line 70
    if-eqz p1, :cond_4

    .line 71
    .line 72
    invoke-static {p0}, Lׅ/qq;->y(Landroid/content/Context;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    sput-boolean v3, Lcom/auris/audioplayer/MainActivity;->h:Z

    .line 79
    .line 80
    invoke-static {p0}, Lׅ/qq;->y(Landroid/content/Context;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_4

    .line 85
    .line 86
    const-class p1, Lcom/auris/app/base/BaseApplication;

    .line 87
    .line 88
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Lcom/auris/app/base/BaseApplication;

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/auris/app/base/BaseApplication;->p()I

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
    const-string v1, "com.auris.audioplayer.dialogs.MusicFoldersActivity"

    .line 110
    .line 111
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V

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
    invoke-super {p0}, Lcom/auris/audioplayer/common/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auris/audioplayer/MainActivity;->e:Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auris/audioplayer/common/BaseActivity;->onDetachedFromWindow()V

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
    invoke-static {p0, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/auris/audioplayer/common/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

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
    iget-object v0, p0, Lcom/auris/audioplayer/MainActivity;->g:Lׅ/ln0;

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
    invoke-virtual {v0, p1}, Lׅ/ln0;->В(Landroid/content/Intent;)Z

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
    invoke-super {p0, p1}, Lcom/auris/widget/app/BasePowerWidgetActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onPause()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/auris/widget/app/BasePowerWidgetActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/MainActivity;->g:Lׅ/ln0;

    .line 5
    .line 6
    iget-boolean v1, v0, Lׅ/ln0;->y:Z

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/ln0;->x:Lcom/auris/widget/StateBus;

    .line 11
    .line 12
    iget-object v2, v0, Lׅ/ln0;->X:Landroid/app/KeyguardManager;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const v3, 0x7f0d00a7

    .line 17
    .line 18
    .line 19
    invoke-interface {v1, v3}, Lcom/auris/widget/StateBus;->getIntState(I)I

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
    invoke-virtual {v0}, Lׅ/ln0;->B()V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auris/audioplayer/common/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/MainActivity;->g:Lׅ/ln0;

    .line 5
    .line 6
    iget-boolean v1, v0, Lׅ/ln0;->y:Z

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/ln0;->X:Landroid/app/KeyguardManager;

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
    invoke-virtual {v0}, Lׅ/ln0;->B()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final onStop()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/MainActivity;->e:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0d0034

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/auris/widget/app/BasePowerWidgetActivity;->getMsgBus(I)Lcom/auris/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/auris/audioplayer/MainActivity;->e:Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-super {p0}, Lcom/auris/audioplayer/common/BaseActivity;->onStop()V

    .line 26
    .line 27
    .line 28
    iget-object v0, v2, Lcom/auris/audioplayer/MainActivity;->g:Lׅ/ln0;

    .line 29
    .line 30
    iget-object v1, v0, Lׅ/ln0;->B:Lcom/auris/audioplayer/MainActivity;

    .line 31
    .line 32
    sget-object v3, Lׅ/b40;->p0:Lׅ/xu1;

    .line 33
    .line 34
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 35
    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    iget-boolean v3, v0, Lׅ/ln0;->y:Z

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
    instance-of v4, v3, Lׅ/kn0;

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
    check-cast v3, Lׅ/kn0;

    .line 59
    .line 60
    iget-object v3, v3, Lׅ/kn0;->A:Landroid/view/Window$Callback;

    .line 61
    .line 62
    invoke-virtual {v1, v3}, Landroid/view/Window;->setCallback(Landroid/view/Window$Callback;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    iget-object v0, v0, Lׅ/ln0;->P:Lׅ/x8;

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
