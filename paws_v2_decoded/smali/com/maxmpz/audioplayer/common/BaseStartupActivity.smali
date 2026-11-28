.class public abstract Lcom/maxmpz/audioplayer/common/BaseStartupActivity;
.super Lcom/maxmpz/audioplayer/common/BaseActivity;
.source "_"


# static fields
.field public static r:Z = true


# instance fields
.field public final d:Lׅ/cb0;

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:Z

.field public l:J

.field public m:I

.field public n:Z

.field public final q:Lׅ/re;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/cb0;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->d:Lׅ/cb0;

    .line 10
    .line 11
    new-instance v0, Lׅ/re;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lׅ/re;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->q:Lׅ/re;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic y(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;Z[Ljava/lang/String;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-virtual {p0, p2, p1}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    :cond_0
    return-void
.end method


# virtual methods
.method public final B(Lׅ/v02;Landroid/content/res/Resources$Theme;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f01047c

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    const p1, 0x7f0e0162

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p2, p1, v0}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public H()V
    .locals 7

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const-class v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 9
    .line 10
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Lcom/maxmpz/app/base/BaseApplication;->о(Z)[Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    array-length v2, v0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    :goto_0
    const/4 v5, 0x1

    .line 25
    if-ge v3, v2, :cond_2

    .line 26
    .line 27
    aget-object v6, v0, v3

    .line 28
    .line 29
    invoke-virtual {p0, v6}, Landroid/app/Activity;->shouldShowRequestPermissionRationale(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eqz v6, :cond_1

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    iget v2, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->m:I

    .line 40
    .line 41
    add-int/2addr v2, v5

    .line 42
    iput v2, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->m:I

    .line 43
    .line 44
    if-eqz v4, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->Р(Z)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_3
    invoke-virtual {p0, v0, v5}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final K()V
    .locals 7

    .line 1
    const-class v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 8
    .line 9
    iget v1, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->m:I

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-static {v0, v3}, Lׅ/s21;->i(Lcom/maxmpz/app/base/BaseApplication;Z)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    sget-object v1, Lׅ/p20;->U1:Lׅ/gh;

    .line 22
    .line 23
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v1, 0x0

    .line 30
    :goto_0
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->i:Z

    .line 31
    .line 32
    sget-object v1, Lׅ/p20;->d0:Lׅ/mt1;

    .line 33
    .line 34
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 35
    .line 36
    if-eqz v1, :cond_4

    .line 37
    .line 38
    sget-boolean v1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 39
    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_1
    sput-boolean v3, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 44
    .line 45
    const-string v1, "ErrorReporter"

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lcom/maxmpz/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Lׅ/l00;

    .line 52
    .line 53
    if-eqz v4, :cond_4

    .line 54
    .line 55
    :try_start_0
    invoke-virtual {v4}, Lׅ/l00;->B()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-eqz v4, :cond_2

    .line 60
    .line 61
    new-instance v5, Ljava/io/File;

    .line 62
    .line 63
    const-string v6, "has.stacktrace"

    .line 64
    .line 65
    invoke-direct {v5, v4, v6}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 69
    .line 70
    .line 71
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    goto :goto_1

    .line 73
    :catchall_0
    move-exception v4

    .line 74
    const-string v5, ""

    .line 75
    .line 76
    invoke-static {v1, v5, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 77
    .line 78
    .line 79
    :cond_2
    const/4 v1, 0x0

    .line 80
    :goto_1
    if-nez v1, :cond_3

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    const/4 v1, 0x1

    .line 84
    goto :goto_3

    .line 85
    :cond_4
    :goto_2
    const/4 v1, 0x0

    .line 86
    :goto_3
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->j:Z

    .line 87
    .line 88
    sget v1, Lׅ/cb0;->Р:I

    .line 89
    .line 90
    if-eqz v1, :cond_5

    .line 91
    .line 92
    if-ne v1, v2, :cond_6

    .line 93
    .line 94
    :cond_5
    invoke-virtual {v0}, Lcom/maxmpz/app/base/BaseApplication;->O()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    invoke-static {v0}, Lcom/maxmpz/app/base/BaseApplication;->О(Landroid/content/Context;)I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-ne v1, v0, :cond_7

    .line 103
    .line 104
    :cond_6
    const/4 v0, 0x0

    .line 105
    goto :goto_4

    .line 106
    :cond_7
    const/4 v0, 0x1

    .line 107
    :goto_4
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->k:Z

    .line 108
    .line 109
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->i:Z

    .line 110
    .line 111
    if-nez v1, :cond_8

    .line 112
    .line 113
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->j:Z

    .line 114
    .line 115
    if-nez v1, :cond_8

    .line 116
    .line 117
    if-nez v0, :cond_8

    .line 118
    .line 119
    const/4 v0, 0x0

    .line 120
    goto :goto_5

    .line 121
    :cond_8
    const/4 v0, 0x1

    .line 122
    :goto_5
    if-eqz v0, :cond_c

    .line 123
    .line 124
    const-string v0, "BaseStartupActivity"

    .line 125
    .line 126
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->e:Z

    .line 127
    .line 128
    if-nez v1, :cond_9

    .line 129
    .line 130
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->e:Z

    .line 131
    .line 132
    const v1, 0x7f040028

    .line 133
    .line 134
    .line 135
    :try_start_1
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->х(I)Z

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    if-nez v1, :cond_9

    .line 140
    .line 141
    const-string v1, "Killing process due to critical skin failure"

    .line 142
    .line 143
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 144
    .line 145
    .line 146
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    invoke-static {v1}, Landroid/os/Process;->killProcess(I)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 151
    .line 152
    .line 153
    goto :goto_6

    .line 154
    :catch_0
    move-exception v1

    .line 155
    const-string v4, "Killing process due to critical resource failure"

    .line 156
    .line 157
    invoke-static {v0, v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 158
    .line 159
    .line 160
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    .line 165
    .line 166
    .line 167
    goto :goto_6

    .line 168
    :cond_9
    const/4 v3, 0x1

    .line 169
    :goto_6
    if-nez v3, :cond_a

    .line 170
    .line 171
    goto :goto_7

    .line 172
    :cond_a
    invoke-virtual {p0, v2}, Landroid/app/Activity;->setVisible(Z)V

    .line 173
    .line 174
    .line 175
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->h:Z

    .line 176
    .line 177
    if-eqz v0, :cond_b

    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->К()V

    .line 180
    .line 181
    .line 182
    goto :goto_7

    .line 183
    :cond_b
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->g:Z

    .line 184
    .line 185
    goto :goto_7

    .line 186
    :cond_c
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->у()V

    .line 187
    .line 188
    .line 189
    :goto_7
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 1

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
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->G(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-class p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    const-string v0, "BaseStartupActivity"

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v2, "IGNORE wrong app="

    .line 19
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    sget-object p1, Lׅ/yn1;->y:Ljava/lang/Object;

    .line 38
    .line 39
    monitor-enter p1

    .line 40
    :try_start_0
    sget v0, Lׅ/yn1;->x:I

    .line 41
    .line 42
    const/4 v1, -0x1

    .line 43
    const/4 v2, 0x0

    .line 44
    const/4 v3, 0x1

    .line 45
    if-ne v0, v1, :cond_1

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v0, 0x0

    .line 50
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    if-nez v0, :cond_4

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->K()V

    .line 54
    .line 55
    .line 56
    sget p1, Lׅ/z42;->х:I

    .line 57
    .line 58
    sget-object p1, Lׅ/p20;->w1:Lׅ/mt1;

    .line 59
    .line 60
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 61
    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 65
    .line 66
    .line 67
    move-result-wide v0

    .line 68
    sget-object p1, Lׅ/p20;->y1:Lׅ/fn0;

    .line 69
    .line 70
    iget-wide v4, p1, Lׅ/gn0;->B:J

    .line 71
    .line 72
    sub-long/2addr v0, v4

    .line 73
    const-wide/32 v4, 0x240c8400

    .line 74
    .line 75
    .line 76
    cmp-long p1, v0, v4

    .line 77
    .line 78
    if-gez p1, :cond_2

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string v0, "UpdateCheckHelper"

    .line 86
    .line 87
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Lׅ/z42;

    .line 92
    .line 93
    sget-object v0, Lׅ/p20;->x1:Lׅ/mt1;

    .line 94
    .line 95
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 96
    .line 97
    invoke-virtual {p1, v0, v3}, Lׅ/z42;->В(ZZ)V

    .line 98
    .line 99
    .line 100
    :cond_3
    :goto_1
    return-void

    .line 101
    :cond_4
    new-instance p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 102
    .line 103
    invoke-direct {p1, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 104
    .line 105
    .line 106
    const v0, 0x7f080273

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const v0, 0x7f080274

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    const v0, 0x7f010827

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIconAttribute(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    const v0, 0x7f080001

    .line 136
    .line 137
    .line 138
    const/4 v1, 0x0

    .line 139
    invoke-virtual {p1, v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p1, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setBackgroundShim(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    const/16 v0, 0x10

    .line 152
    .line 153
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferGravity(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :catchall_0
    move-exception v0

    .line 165
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 166
    throw v0
.end method

.method public final onPause()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->h:Z

    .line 3
    .line 4
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onPause()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 7

    .line 1
    const/4 p2, 0x1

    .line 2
    if-ne p1, p2, :cond_8

    .line 3
    .line 4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 p3, 0x17

    .line 7
    .line 8
    if-ge p1, p3, :cond_0

    .line 9
    .line 10
    goto/16 :goto_3

    .line 11
    .line 12
    :cond_0
    const-class p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 13
    .line 14
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 19
    .line 20
    const/4 p3, 0x0

    .line 21
    invoke-virtual {p1, p3}, Lcom/maxmpz/app/base/BaseApplication;->о(Z)[Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    array-length v1, v0

    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x1

    .line 28
    const/4 v4, 0x0

    .line 29
    :goto_0
    if-ge v2, v1, :cond_3

    .line 30
    .line 31
    aget-object v5, v0, v2

    .line 32
    .line 33
    invoke-static {p1, v5, p3}, Lcom/maxmpz/utils/AUtils;->х(Lcom/maxmpz/app/base/BaseApplication;Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-nez v6, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0, v5}, Landroid/app/Activity;->shouldShowRequestPermissionRationale(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_1

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x1

    .line 49
    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    if-eqz v3, :cond_4

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Lcom/maxmpz/app/base/BaseApplication;->C(Z)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->K()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_4
    if-nez v4, :cond_5

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->H()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    sget-object v0, Lׅ/p20;->U1:Lׅ/gh;

    .line 68
    .line 69
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 70
    .line 71
    if-eqz v0, :cond_6

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->K()V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_6
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 80
    .line 81
    .line 82
    const v1, 0x7f080503

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-instance v1, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    const v2, 0x7f080272

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v2, "\n\n"

    .line 105
    .line 106
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const v3, 0x7f0800c8

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const v3, 0x7f080247

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-static {p1}, Lׅ/ip0;->А(Landroid/content/Context;)Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-eqz p1, :cond_7

    .line 137
    .line 138
    new-instance p1, Ljava/lang/StringBuilder;

    .line 139
    .line 140
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    const v2, 0x7f080057

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    goto :goto_2

    .line 158
    :cond_7
    const-string p1, ""

    .line 159
    .line 160
    :goto_2
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    new-instance v0, Lׅ/pe;

    .line 172
    .line 173
    invoke-direct {v0, p0, p3}, Lׅ/pe;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;I)V

    .line 174
    .line 175
    .line 176
    const v1, 0x7f0801dd

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1, v1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    new-instance v0, Lׅ/pe;

    .line 184
    .line 185
    invoke-direct {v0, p0, p2}, Lׅ/pe;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;I)V

    .line 186
    .line 187
    .line 188
    const v1, 0x7f08020a

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, v1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    new-instance v0, Lׅ/qe;

    .line 196
    .line 197
    invoke-direct {v0, p3}, Lׅ/qe;-><init>(I)V

    .line 198
    .line 199
    .line 200
    const p3, 0x7f08021f

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1, p3, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCheckbox(ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    new-instance p3, Lׅ/oe;

    .line 208
    .line 209
    invoke-direct {p3, p2, p0}, Lׅ/oe;-><init>(ILjava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 217
    .line 218
    .line 219
    :cond_8
    :goto_3
    return-void
.end method

.method public final onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->h:Z

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->g:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->g:Z

    .line 13
    .line 14
    new-instance v0, Lׅ/le;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-direct {v0, p0, v1}, Lׅ/le;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const v2, 0x10e0001

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    int-to-long v1, v1

    .line 32
    iget-object v3, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 33
    .line 34
    invoke-virtual {v3, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final К()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->g:Z

    .line 3
    .line 4
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->i:Z

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->j:Z

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->k:Z

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->у()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->H()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->k:Z

    .line 27
    .line 28
    const/4 v2, 0x2

    .line 29
    const/4 v3, 0x1

    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    iget-object v5, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->d:Lׅ/cb0;

    .line 33
    .line 34
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    sget v1, Lׅ/cb0;->Р:I

    .line 38
    .line 39
    if-ne v1, v2, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const/4 v4, -0x1

    .line 43
    if-ne v1, v4, :cond_4

    .line 44
    .line 45
    :cond_3
    :goto_0
    move-object v6, p0

    .line 46
    goto :goto_2

    .line 47
    :cond_4
    if-ne v1, v3, :cond_5

    .line 48
    .line 49
    move-object v6, p0

    .line 50
    goto :goto_1

    .line 51
    :cond_5
    sput v3, Lׅ/cb0;->Р:I

    .line 52
    .line 53
    new-instance v7, Landroid/os/Handler;

    .line 54
    .line 55
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-direct {v7, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 60
    .line 61
    .line 62
    new-instance v4, Lׅ/kr;

    .line 63
    .line 64
    const/4 v9, 0x0

    .line 65
    iget-object v8, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->q:Lׅ/re;

    .line 66
    .line 67
    move-object v6, p0

    .line 68
    invoke-direct/range {v4 .. v9}, Lׅ/kr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4}, Ljava/lang/Thread;->start()V

    .line 72
    .line 73
    .line 74
    :goto_1
    const/4 v1, 0x1

    .line 75
    goto :goto_3

    .line 76
    :goto_2
    const/4 v1, 0x0

    .line 77
    :goto_3
    if-nez v1, :cond_7

    .line 78
    .line 79
    iget-boolean v1, v6, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->j:Z

    .line 80
    .line 81
    if-eqz v1, :cond_6

    .line 82
    .line 83
    sput-boolean v0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 84
    .line 85
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-string v1, "ErrorReporter"

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Lׅ/l00;

    .line 96
    .line 97
    new-instance v1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 98
    .line 99
    invoke-direct {v1, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 100
    .line 101
    .line 102
    const v4, 0x7f080954

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    new-instance v4, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    .line 113
    .line 114
    const v5, 0x7f080957

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v5, "\n\n"

    .line 125
    .line 126
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const v5, 0x7f08084d

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    invoke-virtual {v1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    new-instance v4, Lׅ/z2;

    .line 148
    .line 149
    const/4 v5, 0x3

    .line 150
    invoke-direct {v4, p0, v5, v0}, Lׅ/z2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    const v0, 0x7f080953

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1, v0, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    new-instance v1, Lׅ/pe;

    .line 161
    .line 162
    invoke-direct {v1, p0, v2}, Lׅ/pe;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;I)V

    .line 163
    .line 164
    .line 165
    const v2, 0x7f080499

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, v2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    new-instance v1, Lׅ/pe;

    .line 173
    .line 174
    invoke-direct {v1, p0, v5}, Lׅ/pe;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;I)V

    .line 175
    .line 176
    .line 177
    const v2, 0x7f08046f

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    new-instance v1, Lׅ/ja;

    .line 185
    .line 186
    invoke-direct {v1, v3, p0}, Lׅ/ja;-><init>(ILjava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    iput-boolean v3, v6, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->f:Z

    .line 202
    .line 203
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 204
    .line 205
    .line 206
    return-void

    .line 207
    :cond_6
    iget-boolean v0, v6, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->f:Z

    .line 208
    .line 209
    if-nez v0, :cond_8

    .line 210
    .line 211
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->у()V

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :cond_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 216
    .line 217
    .line 218
    move-result-wide v1

    .line 219
    iput-wide v1, v6, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->l:J

    .line 220
    .line 221
    const v1, 0x7f0d021d

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    if-eqz v1, :cond_8

    .line 229
    .line 230
    check-cast v1, Lׅ/dm1;

    .line 231
    .line 232
    check-cast v1, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 233
    .line 234
    iget-object v1, v1, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 235
    .line 236
    const/4 v2, 0x0

    .line 237
    const/4 v3, 0x0

    .line 238
    const v4, 0x7f0d0220

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1, v4, v2, v0, v3}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 242
    .line 243
    .line 244
    :cond_8
    return-void
.end method

.method public final Н()V
    .locals 8

    .line 1
    const-class v0, Lcom/maxmpz/audioplayer/MainActivity;

    .line 2
    .line 3
    const/high16 v1, 0x24000000

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "com.maxmpz.audioplayer.EXTRA_REDIRECT_TO"

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->getCallingActivity()Landroid/content/ComponentName;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    invoke-virtual {v4}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    instance-of v4, v3, Landroid/content/Intent;

    .line 46
    .line 47
    if-eqz v4, :cond_0

    .line 48
    .line 49
    check-cast v3, Landroid/content/Intent;

    .line 50
    .line 51
    invoke-virtual {v3, v6}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move-object v3, v5

    .line 57
    :goto_0
    if-eqz v3, :cond_1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    new-instance v3, Landroid/content/Intent;

    .line 61
    .line 62
    invoke-direct {v3, v2}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3, p0, v0}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    move-object v2, p0

    .line 72
    check-cast v2, Lcom/maxmpz/audioplayer/StartupActivity;

    .line 73
    .line 74
    invoke-virtual {v2}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v4}, Landroid/content/Intent;->getFlags()I

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    const/high16 v7, 0x20000

    .line 83
    .line 84
    and-int/2addr v4, v7

    .line 85
    if-eqz v4, :cond_2

    .line 86
    .line 87
    const v4, 0x7f0d015c

    .line 88
    .line 89
    .line 90
    invoke-static {v2, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    const v4, 0xf0d0153

    .line 95
    .line 96
    .line 97
    invoke-interface {v2, v4, v6, v6, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_2
    :goto_1
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    .line 102
    .line 103
    goto :goto_2

    .line 104
    :catch_0
    move-exception v2

    .line 105
    const-string v3, "BaseStartupActivity"

    .line 106
    .line 107
    const-string v4, ""

    .line 108
    .line 109
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 110
    .line 111
    .line 112
    new-instance v5, Landroid/content/Intent;

    .line 113
    .line 114
    invoke-direct {v5}, Landroid/content/Intent;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5, p0, v0}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v5, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 121
    .line 122
    .line 123
    :try_start_1
    invoke-virtual {p0, v5}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :catch_1
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 128
    .line 129
    .line 130
    :goto_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 131
    .line 132
    .line 133
    move-result-wide v0

    .line 134
    sput-wide v0, Lׅ/s21;->с:J

    .line 135
    .line 136
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method public final Р(Z)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v3, 0x17

    .line 8
    .line 9
    if-ge v0, v3, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    new-instance v4, Landroid/text/SpannableStringBuilder;

    .line 17
    .line 18
    invoke-direct {v4}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const v0, 0x7f080505

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v4, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v5, "\n\n"

    .line 33
    .line 34
    invoke-virtual {v0, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 46
    .line 47
    const/high16 v6, 0x41800000    # 16.0f

    .line 48
    .line 49
    mul-float v0, v0, v6

    .line 50
    .line 51
    const/high16 v6, 0x3f000000    # 0.5f

    .line 52
    .line 53
    add-float/2addr v0, v6

    .line 54
    float-to-int v7, v0

    .line 55
    const-class v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 56
    .line 57
    invoke-static {v1, v0}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 62
    .line 63
    const/4 v8, 0x0

    .line 64
    invoke-virtual {v0, v8}, Lcom/maxmpz/app/base/BaseApplication;->о(Z)[Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    array-length v10, v9

    .line 69
    const/4 v11, 0x0

    .line 70
    const/4 v12, 0x0

    .line 71
    :goto_0
    if-ge v11, v10, :cond_11

    .line 72
    .line 73
    aget-object v13, v9, v11

    .line 74
    .line 75
    :try_start_0
    invoke-static {v13}, Lׅ/vp0;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    new-instance v14, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v15, "required_permission_"

    .line 85
    .line 86
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v15, "_s"

    .line 93
    .line 94
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v14

    .line 101
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 102
    .line 103
    .line 104
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 105
    const/high16 v16, 0x3f000000    # 0.5f

    .line 106
    .line 107
    :try_start_1
    invoke-virtual {v15, v13, v8}, Landroid/content/pm/PackageManager;->getPermissionInfo(Ljava/lang/String;I)Landroid/content/pm/PermissionInfo;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    const/16 v17, 0x0

    .line 112
    .line 113
    if-eqz v6, :cond_1

    .line 114
    .line 115
    invoke-virtual {v6, v15}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    invoke-static {v6}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 120
    .line 121
    .line 122
    move-result v18

    .line 123
    if-nez v18, :cond_1

    .line 124
    .line 125
    invoke-virtual {v13, v6}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    .line 126
    .line 127
    .line 128
    move-result v18

    .line 129
    if-nez v18, :cond_1

    .line 130
    .line 131
    invoke-interface {v6}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    invoke-static {v6}, Lcom/maxmpz/utils/TUtils;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 139
    goto :goto_1

    .line 140
    :catchall_0
    move-exception v0

    .line 141
    move-object/from16 v19, v5

    .line 142
    .line 143
    move/from16 v20, v10

    .line 144
    .line 145
    goto/16 :goto_e

    .line 146
    .line 147
    :cond_1
    move-object/from16 v6, v17

    .line 148
    .line 149
    :goto_1
    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    .line 150
    .line 151
    .line 152
    move-result v18

    .line 153
    sparse-switch v18, :sswitch_data_0

    .line 154
    .line 155
    .line 156
    :goto_2
    const/4 v8, -0x1

    .line 157
    goto :goto_3

    .line 158
    :sswitch_0
    const-string v8, "android.permission.RECORD_AUDIO"

    .line 159
    .line 160
    invoke-virtual {v13, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v8

    .line 164
    if-nez v8, :cond_2

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_2
    const/4 v8, 0x2

    .line 168
    goto :goto_3

    .line 169
    :sswitch_1
    const-string v8, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 170
    .line 171
    invoke-virtual {v13, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v8

    .line 175
    if-nez v8, :cond_3

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_3
    const/4 v8, 0x1

    .line 179
    goto :goto_3

    .line 180
    :sswitch_2
    const-string v8, "android.permission.BLUETOOTH_CONNECT"

    .line 181
    .line 182
    invoke-virtual {v13, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v8

    .line 186
    if-nez v8, :cond_4

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_4
    const/4 v8, 0x0

    .line 190
    :goto_3
    packed-switch v8, :pswitch_data_0

    .line 191
    .line 192
    .line 193
    move-object/from16 v19, v6

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :pswitch_0
    :try_start_2
    const-string v8, "android.permission-group.MICROPHONE"

    .line 197
    .line 198
    :goto_4
    move-object/from16 v19, v6

    .line 199
    .line 200
    goto :goto_6

    .line 201
    :pswitch_1
    const-string v8, "android.permission-group.STORAGE"

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :pswitch_2
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 205
    .line 206
    move-object/from16 v19, v6

    .line 207
    .line 208
    const/16 v6, 0x1f

    .line 209
    .line 210
    if-lt v8, v6, :cond_5

    .line 211
    .line 212
    const-string v8, "android.permission-group.NEARBY_DEVICES"

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_5
    :goto_5
    move-object/from16 v8, v17

    .line 216
    .line 217
    :goto_6
    if-eqz v8, :cond_7

    .line 218
    .line 219
    const/4 v6, 0x0

    .line 220
    invoke-virtual {v15, v8, v6}, Landroid/content/pm/PackageManager;->getPermissionGroupInfo(Ljava/lang/String;I)Landroid/content/pm/PermissionGroupInfo;

    .line 221
    .line 222
    .line 223
    move-result-object v8

    .line 224
    if-eqz v8, :cond_7

    .line 225
    .line 226
    invoke-virtual {v8, v15}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 227
    .line 228
    .line 229
    move-result-object v17

    .line 230
    invoke-virtual {v8, v15}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    if-eqz v6, :cond_6

    .line 235
    .line 236
    goto :goto_7

    .line 237
    :cond_6
    const-string v6, ""

    .line 238
    .line 239
    :goto_7
    invoke-interface {v6}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v6

    .line 243
    invoke-static {v6}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 244
    .line 245
    .line 246
    move-result v8

    .line 247
    if-nez v8, :cond_7

    .line 248
    .line 249
    invoke-static {v6}, Lcom/maxmpz/utils/TUtils;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    goto :goto_8

    .line 254
    :cond_7
    move-object/from16 v6, v19

    .line 255
    .line 256
    :goto_8
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 257
    .line 258
    .line 259
    move-result-object v8

    .line 260
    check-cast v8, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 261
    .line 262
    invoke-virtual {v8}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->Х()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v8

    .line 266
    invoke-static {v6}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 267
    .line 268
    .line 269
    move-result v15
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 270
    move-object/from16 v19, v6

    .line 271
    .line 272
    const-string v6, "string"

    .line 273
    .line 274
    if-eqz v15, :cond_8

    .line 275
    .line 276
    :try_start_3
    new-instance v15, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 279
    .line 280
    .line 281
    move/from16 v20, v10

    .line 282
    .line 283
    :try_start_4
    const-string v10, "permission_"

    .line 284
    .line 285
    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v10

    .line 295
    invoke-virtual {v3, v10, v6, v8}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 296
    .line 297
    .line 298
    move-result v10

    .line 299
    if-eqz v10, :cond_9

    .line 300
    .line 301
    invoke-virtual {v3, v10}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v10

    .line 305
    move-object/from16 v19, v10

    .line 306
    .line 307
    goto :goto_a

    .line 308
    :catchall_1
    move-exception v0

    .line 309
    :goto_9
    move-object/from16 v19, v5

    .line 310
    .line 311
    goto/16 :goto_e

    .line 312
    .line 313
    :catchall_2
    move-exception v0

    .line 314
    move/from16 v20, v10

    .line 315
    .line 316
    goto :goto_9

    .line 317
    :cond_8
    move/from16 v20, v10

    .line 318
    .line 319
    :cond_9
    :goto_a
    invoke-static/range {v19 .. v19}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 320
    .line 321
    .line 322
    move-result v10

    .line 323
    if-eqz v10, :cond_a

    .line 324
    .line 325
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v19

    .line 329
    :cond_a
    invoke-static/range {v19 .. v19}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    if-eqz v0, :cond_b

    .line 334
    .line 335
    move-object v0, v13

    .line 336
    goto :goto_b

    .line 337
    :cond_b
    move-object/from16 v0, v19

    .line 338
    .line 339
    :goto_b
    if-nez v17, :cond_c

    .line 340
    .line 341
    const v10, 0x7f02035d

    .line 342
    .line 343
    .line 344
    invoke-virtual {v1, v10}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 345
    .line 346
    .line 347
    move-result-object v17

    .line 348
    :cond_c
    move-object/from16 v10, v17

    .line 349
    .line 350
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 351
    .line 352
    .line 353
    move-result-object v15

    .line 354
    iget v15, v15, Landroid/util/DisplayMetrics;->density:F

    .line 355
    .line 356
    const/high16 v17, 0x42000000    # 32.0f

    .line 357
    .line 358
    mul-float v15, v15, v17

    .line 359
    .line 360
    add-float v15, v15, v16

    .line 361
    .line 362
    float-to-int v15, v15

    .line 363
    invoke-virtual {v3, v14, v6, v8}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 364
    .line 365
    .line 366
    move-result v6

    .line 367
    if-eqz v6, :cond_10

    .line 368
    .line 369
    if-eqz v12, :cond_d

    .line 370
    .line 371
    invoke-virtual {v4, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 372
    .line 373
    .line 374
    goto :goto_c

    .line 375
    :cond_d
    const/4 v12, 0x1

    .line 376
    :goto_c
    new-instance v8, Landroid/text/SpannableStringBuilder;

    .line 377
    .line 378
    invoke-direct {v8}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 379
    .line 380
    .line 381
    if-eqz v10, :cond_e

    .line 382
    .line 383
    new-instance v14, Lׅ/ew;

    .line 384
    .line 385
    invoke-direct {v14, v10, v15, v15}, Lׅ/ew;-><init>(Landroid/graphics/drawable/Drawable;II)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 389
    .line 390
    .line 391
    move-result-object v10

    .line 392
    invoke-virtual {v10}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 393
    .line 394
    .line 395
    move-result-object v10

    .line 396
    const v15, 0x7f010461

    .line 397
    .line 398
    .line 399
    filled-new-array {v15}, [I

    .line 400
    .line 401
    .line 402
    move-result-object v15

    .line 403
    invoke-virtual {v10, v15}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 404
    .line 405
    .line 406
    move-result-object v10
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 407
    const v15, -0x777778

    .line 408
    .line 409
    .line 410
    move-object/from16 v19, v5

    .line 411
    .line 412
    const/4 v5, 0x0

    .line 413
    :try_start_5
    invoke-virtual {v10, v5, v15}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 414
    .line 415
    .line 416
    move-result v15

    .line 417
    invoke-virtual {v14, v15}, Lׅ/dw;->setTint(I)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v10}, Landroid/content/res/TypedArray;->recycle()V

    .line 421
    .line 422
    .line 423
    const-string v5, "\u200b"

    .line 424
    .line 425
    invoke-virtual {v8, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 426
    .line 427
    .line 428
    invoke-virtual {v8}, Landroid/text/SpannableStringBuilder;->length()I

    .line 429
    .line 430
    .line 431
    move-result v5

    .line 432
    new-instance v10, Landroid/text/style/DrawableMarginSpan;

    .line 433
    .line 434
    invoke-direct {v10, v14, v7}, Landroid/text/style/DrawableMarginSpan;-><init>(Landroid/graphics/drawable/Drawable;I)V

    .line 435
    .line 436
    .line 437
    const/16 v14, 0x21

    .line 438
    .line 439
    const/4 v15, 0x0

    .line 440
    invoke-virtual {v8, v10, v15, v5, v14}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 441
    .line 442
    .line 443
    goto :goto_d

    .line 444
    :catchall_3
    move-exception v0

    .line 445
    goto :goto_e

    .line 446
    :cond_e
    move-object/from16 v19, v5

    .line 447
    .line 448
    const/4 v5, 0x0

    .line 449
    :goto_d
    invoke-virtual {v3, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v6

    .line 453
    invoke-virtual {v8, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 454
    .line 455
    .line 456
    const-string v10, "%s"

    .line 457
    .line 458
    invoke-virtual {v6, v10}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 459
    .line 460
    .line 461
    move-result v6

    .line 462
    const/4 v10, -0x1

    .line 463
    if-eq v6, v10, :cond_f

    .line 464
    .line 465
    add-int/2addr v6, v5

    .line 466
    new-instance v5, Landroid/text/style/StyleSpan;

    .line 467
    .line 468
    const/4 v10, 0x1

    .line 469
    invoke-direct {v5, v10}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 470
    .line 471
    .line 472
    add-int/lit8 v10, v6, 0x2

    .line 473
    .line 474
    const/16 v14, 0x21

    .line 475
    .line 476
    invoke-virtual {v8, v5, v6, v10, v14}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v8, v6, v10, v0}, Landroid/text/SpannableStringBuilder;->replace(IILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 480
    .line 481
    .line 482
    :cond_f
    invoke-virtual {v4, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 483
    .line 484
    .line 485
    goto :goto_f

    .line 486
    :cond_10
    move-object/from16 v19, v5

    .line 487
    .line 488
    goto :goto_f

    .line 489
    :catchall_4
    move-exception v0

    .line 490
    move-object/from16 v19, v5

    .line 491
    .line 492
    move/from16 v20, v10

    .line 493
    .line 494
    const/high16 v16, 0x3f000000    # 0.5f

    .line 495
    .line 496
    :goto_e
    const-string v5, "BaseStartupActivity"

    .line 497
    .line 498
    invoke-static {v5, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 499
    .line 500
    .line 501
    :goto_f
    add-int/lit8 v11, v11, 0x1

    .line 502
    .line 503
    move-object/from16 v5, v19

    .line 504
    .line 505
    move/from16 v10, v20

    .line 506
    .line 507
    const/high16 v6, 0x3f000000    # 0.5f

    .line 508
    .line 509
    const/4 v8, 0x0

    .line 510
    goto/16 :goto_0

    .line 511
    .line 512
    :cond_11
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 513
    .line 514
    invoke-direct {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 515
    .line 516
    .line 517
    const v3, 0x7f080503

    .line 518
    .line 519
    .line 520
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    invoke-virtual {v0, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 525
    .line 526
    .line 527
    move-result-object v0

    .line 528
    new-instance v3, Lׅ/me;

    .line 529
    .line 530
    invoke-direct {v3, v1, v2}, Lׅ/me;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;Z)V

    .line 531
    .line 532
    .line 533
    const v4, 0x7f0801dd

    .line 534
    .line 535
    .line 536
    invoke-virtual {v0, v4, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    new-instance v3, Lׅ/ne;

    .line 541
    .line 542
    invoke-direct {v3, v1, v2, v9}, Lׅ/ne;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;Z[Ljava/lang/String;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    new-instance v2, Lׅ/oe;

    .line 550
    .line 551
    const/4 v15, 0x0

    .line 552
    invoke-direct {v2, v15, v1}, Lׅ/oe;-><init>(ILjava/lang/Object;)V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 560
    .line 561
    .line 562
    return-void

    .line 563
    :sswitch_data_0
    .sparse-switch
        -0x2f9abb27 -> :sswitch_2
        0x516a29a7 -> :sswitch_1
        0x6d24f988 -> :sswitch_0
    .end sparse-switch

    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final у()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "theme_pak"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const-string v1, "BaseStartupActivity"

    .line 12
    .line 13
    const/4 v10, 0x0

    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    const-string v2, "theme_id"

    .line 17
    .line 18
    invoke-virtual {v0, v2, v10}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const-string v2, "checkForAPIsExtras setting theme_pak="

    .line 23
    .line 24
    const-string v5, " id=0x"

    .line 25
    .line 26
    invoke-static {v2, v3, v5}, Lׅ/hw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const-string v5, "__ThemeManager"

    .line 49
    .line 50
    invoke-virtual {v2, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Lׅ/sv1;

    .line 55
    .line 56
    sget-object v5, Lׅ/q20;->P:Lׅ/st1;

    .line 57
    .line 58
    iget-object v5, v5, Lׅ/zx1;->А:Ljava/lang/String;

    .line 59
    .line 60
    const/4 v8, 0x0

    .line 61
    const/4 v9, 0x1

    .line 62
    const/4 v6, 0x1

    .line 63
    const/4 v7, 0x1

    .line 64
    invoke-virtual/range {v2 .. v9}, Lׅ/sv1;->H(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 65
    .line 66
    .line 67
    sput-boolean v10, Lcom/maxmpz/preference/PrefSearchIndexer;->x:Z

    .line 68
    .line 69
    :cond_0
    const-string v2, "vis_presets_pak"

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-lez v2, :cond_1

    .line 82
    .line 83
    const-string v2, "checkForAPIsExtras vis_presets_pak="

    .line 84
    .line 85
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    new-instance v1, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    const-string v2, "apk://"

    .line 95
    .line 96
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-static {v0}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const-string v1, "API request"

    .line 111
    .line 112
    const/4 v2, 0x1

    .line 113
    invoke-static {p0, v1, v10, v0, v2}, Lcom/maxmpz/milk/scanner/MilkScanService;->В(Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;Z)V

    .line 114
    .line 115
    .line 116
    :cond_1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->e:Z

    .line 117
    .line 118
    if-nez v0, :cond_2

    .line 119
    .line 120
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->Н()V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 125
    .line 126
    .line 127
    move-result-wide v0

    .line 128
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->l:J

    .line 129
    .line 130
    sub-long/2addr v0, v2

    .line 131
    const-wide/16 v2, 0x2ee

    .line 132
    .line 133
    cmp-long v4, v0, v2

    .line 134
    .line 135
    if-gez v4, :cond_3

    .line 136
    .line 137
    new-instance v4, Lׅ/le;

    .line 138
    .line 139
    invoke-direct {v4, p0, v10}, Lׅ/le;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;I)V

    .line 140
    .line 141
    .line 142
    sub-long/2addr v2, v0

    .line 143
    iget-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 144
    .line 145
    invoke-virtual {v0, v4, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_3
    const-wide/16 v0, 0x0

    .line 150
    .line 151
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->l:J

    .line 152
    .line 153
    const v0, 0x7f0d021d

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    if-eqz v0, :cond_5

    .line 161
    .line 162
    check-cast v0, Lׅ/dm1;

    .line 163
    .line 164
    check-cast v0, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 165
    .line 166
    iget-object v0, v0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 167
    .line 168
    iget v1, v0, Lׅ/rm1;->X:I

    .line 169
    .line 170
    if-eqz v1, :cond_4

    .line 171
    .line 172
    new-instance v1, Lׅ/re;

    .line 173
    .line 174
    invoke-direct {v1, p0}, Lׅ/re;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;)V

    .line 175
    .line 176
    .line 177
    const v2, 0x3e4ccccd    # 0.2f

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v10, v2, v10, v1}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :cond_4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->Н()V

    .line 185
    .line 186
    .line 187
    :cond_5
    return-void
.end method
