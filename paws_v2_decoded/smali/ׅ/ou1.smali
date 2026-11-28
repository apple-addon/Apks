.class public final Lׅ/ou1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:I

.field public final B:Landroid/os/Handler;

.field public final K:Lׅ/pi1;

.field public X:Lkotlin/jvm/functions/Function1;

.field public x:Z

.field public y:Z

.field public final А:Ljava/lang/String;

.field public final В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public final К:Lׅ/ku1;

.field public final Н:Lׅ/lu1;

.field public Х:Lkotlin/jvm/functions/Function0;

.field public у:Z

.field public х:Z


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Landroid/os/Handler;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ou1;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ou1;->B:Landroid/os/Handler;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/ou1;->А:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lׅ/ou1;->A:I

    .line 11
    .line 12
    new-instance p1, Lׅ/ku1;

    .line 13
    .line 14
    invoke-direct {p1, p0}, Lׅ/ku1;-><init>(Lׅ/ou1;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lׅ/ou1;->К:Lׅ/ku1;

    .line 18
    .line 19
    new-instance p1, Lׅ/pi1;

    .line 20
    .line 21
    const/16 p2, 0x15

    .line 22
    .line 23
    invoke-direct {p1, p2, p0}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lׅ/ou1;->K:Lׅ/pi1;

    .line 27
    .line 28
    new-instance p1, Lׅ/lu1;

    .line 29
    .line 30
    invoke-direct {p1, p0}, Lׅ/lu1;-><init>(Lׅ/ou1;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lׅ/ou1;->Н:Lׅ/lu1;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/ou1;->х:Z

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/ou1;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 5
    .line 6
    invoke-static {v1}, Lׅ/mr;->C(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    new-instance v2, Landroid/content/Intent;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-direct {v2, v1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 16
    .line 17
    .line 18
    const-string v3, "open_path"

    .line 19
    .line 20
    iget-object v4, p0, Lׅ/ou1;->А:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-string v3, "shizuku_continue"

    .line 27
    .line 28
    invoke-virtual {v2, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    invoke-interface {p2, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    invoke-static {v1, v2, v0, p1}, Lׅ/pl2;->v(Landroid/content/Context;Landroid/content/Intent;ZLjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final B(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;
    .locals 3

    .line 1
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ou1;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 6
    .line 7
    .line 8
    iget v2, p0, Lׅ/ou1;->A:I

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v1, p1}, Lׅ/th;->i(Landroid/content/Context;I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const v0, 0x7f080205

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {p1, v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public final А(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/ou1;->B:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/ou1;->Х()V

    .line 4
    .line 5
    .line 6
    iget-boolean v1, p0, Lׅ/ou1;->у:Z

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iput-boolean v2, p0, Lׅ/ou1;->у:Z

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/ou1;->Н:Lׅ/lu1;

    .line 15
    .line 16
    invoke-static {v1}, Lׅ/cu1;->у(Lׅ/lu1;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    iput-object p3, p0, Lׅ/ou1;->Х:Lkotlin/jvm/functions/Function0;

    .line 20
    .line 21
    iput-object p2, p0, Lׅ/ou1;->X:Lkotlin/jvm/functions/Function1;

    .line 22
    .line 23
    iput-boolean p1, p0, Lׅ/ou1;->x:Z

    .line 24
    .line 25
    iget-object p1, p0, Lׅ/ou1;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 26
    .line 27
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    const-string v1, "moe.shizuku.privileged.api"

    .line 32
    .line 33
    invoke-virtual {p3, v1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lׅ/cu1;->X()Z

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    if-eqz p3, :cond_1

    .line 41
    .line 42
    invoke-static {p1}, Lׅ/mr;->C(Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lׅ/ou1;->В()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    return p1

    .line 50
    :cond_1
    sget-boolean p3, Lׅ/mr;->C:Z

    .line 51
    .line 52
    if-nez p3, :cond_2

    .line 53
    .line 54
    invoke-static {p1}, Lׅ/mr;->n(Landroid/content/Context;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    const/4 p1, 0x1

    .line 61
    iput-boolean p1, p0, Lׅ/ou1;->y:Z

    .line 62
    .line 63
    iget-object p2, p0, Lׅ/ou1;->K:Lׅ/pi1;

    .line 64
    .line 65
    const-wide/16 v3, 0xbb8

    .line 66
    .line 67
    invoke-virtual {v0, p2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 68
    .line 69
    .line 70
    iget-object p2, p0, Lׅ/ou1;->К:Lׅ/ku1;

    .line 71
    .line 72
    invoke-static {p2, p1, v0}, Lׅ/cu1;->В(Lׅ/au1;ZLandroid/os/Handler;)V

    .line 73
    .line 74
    .line 75
    return v2

    .line 76
    :cond_2
    const p1, 0x7f080970

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, p1}, Lׅ/ou1;->B(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    new-instance p3, Lׅ/mu1;

    .line 84
    .line 85
    invoke-direct {p3, p0, p2, v2}, Lׅ/mu1;-><init>(Lׅ/ou1;Lkotlin/jvm/functions/Function1;I)V

    .line 86
    .line 87
    .line 88
    const p2, 0x7f080889

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p2, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 96
    .line 97
    .line 98
    return v2

    .line 99
    :catch_0
    const p1, 0x7f08096b

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, p1}, Lׅ/ou1;->B(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 107
    .line 108
    .line 109
    return v2
.end method

.method public final В()Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-boolean v1, Lׅ/cu1;->X:Z

    .line 3
    .line 4
    const v2, 0x7f0804a8

    .line 5
    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const v1, 0x7f080978

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lׅ/ou1;->B(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v4, Lׅ/nu1;

    .line 18
    .line 19
    invoke-direct {v4, p0, v3}, Lׅ/nu1;-><init>(Lׅ/ou1;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 27
    .line 28
    .line 29
    return v0

    .line 30
    :cond_0
    invoke-static {}, Lׅ/cu1;->A()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    return v3

    .line 37
    :cond_1
    sget-boolean v1, Lׅ/cu1;->х:Z

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    sget-boolean v1, Lׅ/cu1;->Х:Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    .line 44
    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_3
    :try_start_1
    invoke-static {}, Lׅ/cu1;->К()Lׅ/ce0;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Lׅ/ae0;

    .line 54
    .line 55
    invoke-virtual {v1}, Lׅ/ae0;->n0()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    sput-boolean v1, Lׅ/cu1;->Х:Z
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 60
    .line 61
    :goto_0
    if-eqz v1, :cond_4

    .line 62
    .line 63
    const v1, 0x7f08096e

    .line 64
    .line 65
    .line 66
    :try_start_2
    invoke-virtual {p0, v1}, Lׅ/ou1;->B(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    new-instance v4, Lׅ/nu1;

    .line 71
    .line 72
    invoke-direct {v4, p0, v3}, Lׅ/nu1;-><init>(Lׅ/ou1;I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v2, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 80
    .line 81
    .line 82
    return v0

    .line 83
    :cond_4
    iput-boolean v3, p0, Lׅ/ou1;->у:Z

    .line 84
    .line 85
    iget-object v1, p0, Lׅ/ou1;->Н:Lׅ/lu1;

    .line 86
    .line 87
    iget-object v2, p0, Lׅ/ou1;->B:Landroid/os/Handler;

    .line 88
    .line 89
    sget-object v3, Lׅ/cu1;->К:Ljava/util/ArrayList;

    .line 90
    .line 91
    monitor-enter v3
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_1

    .line 92
    :try_start_3
    sget-object v4, Lׅ/cu1;->Н:Ljava/util/ArrayList;

    .line 93
    .line 94
    new-instance v5, Lׅ/zt1;

    .line 95
    .line 96
    invoke-direct {v5, v1, v2}, Lׅ/zt1;-><init>(Ljava/lang/Object;Landroid/os/Handler;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 103
    :try_start_4
    invoke-static {}, Lׅ/cu1;->К()Lׅ/ce0;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Lׅ/ae0;

    .line 108
    .line 109
    invoke-virtual {v1}, Lׅ/ae0;->m0()V
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_1

    .line 110
    .line 111
    .line 112
    return v0

    .line 113
    :catch_0
    move-exception v1

    .line 114
    :try_start_5
    new-instance v2, Ljava/lang/RuntimeException;

    .line 115
    .line 116
    invoke-direct {v2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 117
    .line 118
    .line 119
    throw v2
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_1

    .line 120
    :catchall_0
    move-exception v1

    .line 121
    :try_start_6
    monitor-exit v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 122
    :try_start_7
    throw v1

    .line 123
    :catch_1
    move-exception v1

    .line 124
    goto :goto_1

    .line 125
    :catch_2
    move-exception v1

    .line 126
    new-instance v2, Ljava/lang/RuntimeException;

    .line 127
    .line 128
    invoke-direct {v2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    throw v2
    :try_end_7
    .catch Ljava/lang/RuntimeException; {:try_start_7 .. :try_end_7} :catch_1

    .line 132
    :goto_1
    const-string v2, "ShizukuTurnOnFlow"

    .line 133
    .line 134
    const-string v3, "checkPermissionOrRequest FAIL"

    .line 135
    .line 136
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 137
    .line 138
    .line 139
    iget-boolean v1, p0, Lׅ/ou1;->у:Z

    .line 140
    .line 141
    if-nez v1, :cond_5

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_5
    iput-boolean v0, p0, Lׅ/ou1;->у:Z

    .line 145
    .line 146
    iget-object v1, p0, Lׅ/ou1;->Н:Lׅ/lu1;

    .line 147
    .line 148
    invoke-static {v1}, Lׅ/cu1;->у(Lׅ/lu1;)V

    .line 149
    .line 150
    .line 151
    :goto_2
    invoke-virtual {p0}, Lׅ/ou1;->х()V

    .line 152
    .line 153
    .line 154
    return v0
.end method

.method public final Х()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/ou1;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lׅ/ou1;->y:Z

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/ou1;->B:Landroid/os/Handler;

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/ou1;->K:Lׅ/pi1;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lׅ/ou1;->К:Lׅ/ku1;

    .line 17
    .line 18
    invoke-static {v0}, Lׅ/cu1;->y(Lׅ/au1;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final х()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ou1;->X:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const v2, 0x7f0804a8

    .line 5
    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-boolean v3, p0, Lׅ/ou1;->x:Z

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const v3, 0x7f08096d

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v3}, Lׅ/ou1;->B(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    new-instance v4, Lׅ/nu1;

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-direct {v4, p0, v5}, Lׅ/nu1;-><init>(Lׅ/ou1;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3, v2, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    new-instance v3, Lׅ/mu1;

    .line 32
    .line 33
    invoke-direct {v3, p0, v0, v1}, Lׅ/mu1;-><init>(Lׅ/ou1;Lkotlin/jvm/functions/Function1;I)V

    .line 34
    .line 35
    .line 36
    const v0, 0x7f080889

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v0, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    :goto_0
    const v0, 0x7f08096c

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v0}, Lׅ/ou1;->B(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v3, Lׅ/nu1;

    .line 55
    .line 56
    invoke-direct {v3, p0, v1}, Lׅ/nu1;-><init>(Lׅ/ou1;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 64
    .line 65
    .line 66
    return-void
.end method
