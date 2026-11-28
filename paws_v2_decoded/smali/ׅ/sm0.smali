.class public final Lׅ/sm0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/qm0;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Landroid/view/ViewTreeObserver$OnWindowAttachListener;


# instance fields
.field public A:Landroid/os/PowerManager;

.field public final B:Lcom/maxmpz/audioplayer/MainActivity;

.field public H:Lcom/maxmpz/widget/MsgBus;

.field public K:Z

.field public final P:Lׅ/v8;

.field public X:Landroid/app/KeyguardManager;

.field public x:Lcom/maxmpz/widget/StateBus;

.field public y:Z

.field public Р:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/MainActivity;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/sm0;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    new-instance v0, Lׅ/v8;

    .line 9
    .line 10
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x7

    .line 15
    invoke-direct {v0, p0, v1, v2}, Lׅ/v8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/sm0;->P:Lׅ/v8;

    .line 19
    .line 20
    iput-object p1, p0, Lׅ/sm0;->B:Lcom/maxmpz/audioplayer/MainActivity;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lׅ/sm0;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Lׅ/sm0;->А(Z)V

    .line 7
    .line 8
    .line 9
    iput-boolean v0, p0, Lׅ/sm0;->y:Z

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/sm0;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    const v3, 0x7f0d022b

    .line 16
    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    move-object v2, p0

    .line 20
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 24
    .line 25
    iput-object v0, v2, Lׅ/sm0;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    move-object v2, p0

    .line 29
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lׅ/sm0;->y:Z

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/sm0;->B:Lcom/maxmpz/audioplayer/MainActivity;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->isActivityResumed()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    const p1, 0x7f0d0097

    .line 14
    .line 15
    .line 16
    if-ne p2, p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    if-eq p3, p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lׅ/sm0;->B()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object p2, p0, Lׅ/sm0;->A:Landroid/os/PowerManager;

    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    invoke-virtual {p2}, Landroid/os/PowerManager;->isInteractive()Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Lׅ/sm0;->А(Z)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public final onWindowAttached()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onWindowDetached()V
    .locals 0

    .line 1
    return-void
.end method

.method public final А(Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/sm0;->B:Lcom/maxmpz/audioplayer/MainActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-boolean v2, p0, Lׅ/sm0;->K:Z

    .line 8
    .line 9
    if-eq v2, p1, :cond_5

    .line 10
    .line 11
    iput-boolean p1, p0, Lׅ/sm0;->K:Z

    .line 12
    .line 13
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 v3, 0x1b

    .line 16
    .line 17
    if-lt v2, v3, :cond_0

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/high16 v4, 0x80000

    .line 22
    .line 23
    :goto_0
    sget-object v5, Lׅ/p20;->l0:Lׅ/mt1;

    .line 24
    .line 25
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 26
    .line 27
    if-eqz v5, :cond_1

    .line 28
    .line 29
    const/16 v5, 0x1a

    .line 30
    .line 31
    if-lt v2, v5, :cond_1

    .line 32
    .line 33
    :try_start_0
    const-string v2, "keyguard"

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Landroid/app/KeyguardManager;

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    invoke-virtual {v2, v0, v5}, Landroid/app/KeyguardManager;->requestDismissKeyguard(Landroid/app/Activity;Landroid/app/KeyguardManager$KeyguardDismissCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception v2

    .line 47
    const-string v5, "LockScreenHelper"

    .line 48
    .line 49
    const-string v6, ""

    .line 50
    .line 51
    invoke-static {v5, v6, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_1
    if-eqz p1, :cond_3

    .line 55
    .line 56
    sget-object v2, Lׅ/p20;->n0:Lׅ/mt1;

    .line 57
    .line 58
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 59
    .line 60
    if-nez v2, :cond_2

    .line 61
    .line 62
    const/4 v2, 0x1

    .line 63
    invoke-virtual {v0, v2}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 64
    .line 65
    .line 66
    :cond_2
    invoke-virtual {v1, v4}, Landroid/view/Window;->addFlags(I)V

    .line 67
    .line 68
    .line 69
    sget-object v1, Lׅ/p20;->q0:Lׅ/mt1;

    .line 70
    .line 71
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 72
    .line 73
    if-eqz v1, :cond_4

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    instance-of v2, v1, Lׅ/rm0;

    .line 84
    .line 85
    if-nez v2, :cond_4

    .line 86
    .line 87
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    new-instance v4, Lׅ/rm0;

    .line 92
    .line 93
    invoke-direct {v4, p0, v1}, Lׅ/rm0;-><init>(Lׅ/sm0;Landroid/view/Window$Callback;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v4}, Landroid/view/Window;->setCallback(Landroid/view/Window$Callback;)V

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_3
    invoke-virtual {v1, v4}, Landroid/view/Window;->clearFlags(I)V

    .line 101
    .line 102
    .line 103
    :cond_4
    :goto_2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 104
    .line 105
    if-lt v1, v3, :cond_5

    .line 106
    .line 107
    invoke-virtual {v0, p1}, Landroid/app/Activity;->setShowWhenLocked(Z)V

    .line 108
    .line 109
    .line 110
    :cond_5
    return-void
.end method

.method public final В(Landroid/content/Intent;)Z
    .locals 12

    .line 1
    const-string v0, "keyguard"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/sm0;->B:Lcom/maxmpz/audioplayer/MainActivity;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/app/KeyguardManager;

    .line 10
    .line 11
    iput-object v0, p0, Lׅ/sm0;->X:Landroid/app/KeyguardManager;

    .line 12
    .line 13
    const-string v2, "power"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroid/os/PowerManager;

    .line 20
    .line 21
    iput-object v2, p0, Lׅ/sm0;->A:Landroid/os/PowerManager;

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    :try_start_0
    sget-object v4, Lׅ/p20;->k0:Lׅ/mt1;

    .line 25
    .line 26
    iget-boolean v4, v4, Lׅ/hh;->А:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    :try_start_1
    invoke-virtual {v0}, Landroid/app/KeyguardManager;->inKeyguardRestrictedInputMode()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {v2}, Landroid/os/PowerManager;->isInteractive()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {v1}, Landroid/app/Activity;->finish()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 44
    .line 45
    .line 46
    return v5

    .line 47
    :catch_0
    move-exception v0

    .line 48
    move-object p1, v0

    .line 49
    move-object v7, p0

    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :cond_0
    :try_start_2
    const-string v0, "audio"

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Landroid/media/AudioManager;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/media/AudioManager;->getMode()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    sget v2, Lׅ/a01;->В:I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 65
    .line 66
    packed-switch v0, :pswitch_data_0

    .line 67
    .line 68
    .line 69
    iput-boolean v3, p0, Lׅ/sm0;->y:Z

    .line 70
    .line 71
    const v0, 0x7f0d0033

    .line 72
    .line 73
    .line 74
    invoke-static {v1, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iput-object v0, p0, Lׅ/sm0;->x:Lcom/maxmpz/widget/StateBus;

    .line 79
    .line 80
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 81
    .line 82
    const/16 v2, 0x1f

    .line 83
    .line 84
    if-lt v0, v2, :cond_1

    .line 85
    .line 86
    sget v0, Lׅ/da0;->х:I

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 90
    .line 91
    .line 92
    move-result-wide v6

    .line 93
    sget-wide v8, Lׅ/da0;->A:J

    .line 94
    .line 95
    sub-long/2addr v6, v8

    .line 96
    const-wide/16 v8, 0x2710

    .line 97
    .line 98
    cmp-long v0, v6, v8

    .line 99
    .line 100
    if-gez v0, :cond_2

    .line 101
    .line 102
    invoke-virtual {v1}, Landroid/app/Activity;->finish()V

    .line 103
    .line 104
    .line 105
    return v5

    .line 106
    :cond_2
    :goto_0
    invoke-virtual {p0, v3}, Lׅ/sm0;->А(Z)V

    .line 107
    .line 108
    .line 109
    const v0, 0x7f0d015c

    .line 110
    .line 111
    .line 112
    invoke-static {v1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    iput-object v6, p0, Lׅ/sm0;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 117
    .line 118
    const/4 v10, 0x0

    .line 119
    const/4 v11, 0x0

    .line 120
    const v8, 0x7f0d022b

    .line 121
    .line 122
    .line 123
    const/4 v9, 0x1

    .line 124
    move-object v7, p0

    .line 125
    invoke-interface/range {v6 .. v11}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    sget-object v0, Lׅ/p20;->q0:Lׅ/mt1;

    .line 129
    .line 130
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 131
    .line 132
    if-eqz v0, :cond_3

    .line 133
    .line 134
    const-string v0, "screen_on"

    .line 135
    .line 136
    invoke-virtual {p1, v0, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    if-eqz p1, :cond_3

    .line 141
    .line 142
    iget-object p1, v7, Lׅ/sm0;->P:Lׅ/v8;

    .line 143
    .line 144
    invoke-virtual {p1, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 145
    .line 146
    .line 147
    const-wide/16 v0, 0x1388

    .line 148
    .line 149
    invoke-virtual {p1, v3, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 150
    .line 151
    .line 152
    :cond_3
    return v3

    .line 153
    :pswitch_0
    move-object v7, p0

    .line 154
    :try_start_3
    invoke-virtual {v1}, Landroid/app/Activity;->finish()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 155
    .line 156
    .line 157
    return v5

    .line 158
    :catch_1
    move-exception v0

    .line 159
    :goto_1
    move-object p1, v0

    .line 160
    goto :goto_2

    .line 161
    :catch_2
    move-exception v0

    .line 162
    move-object v7, p0

    .line 163
    goto :goto_1

    .line 164
    :goto_2
    const-string v0, "LockScreenHelper"

    .line 165
    .line 166
    const-string v1, "doLockScreenSetup"

    .line 167
    .line 168
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 169
    .line 170
    .line 171
    return v3

    .line 172
    nop

    .line 173
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
