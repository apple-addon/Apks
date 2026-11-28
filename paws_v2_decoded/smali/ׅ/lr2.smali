.class public final Lׅ/lr2;
.super Lׅ/es0;
.source "_"


# instance fields
.field public final synthetic Х:Lׅ/jt2;


# direct methods
.method public constructor <init>(Lׅ/jt2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/lr2;->Х:Lׅ/jt2;

    .line 2
    .line 3
    invoke-direct {p0}, Lׅ/es0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A(Landroid/content/Intent;)Z
    .locals 3

    .line 1
    sget-object v0, Lׅ/jt2;->o:Lׅ/zm0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "onMediaButtonEvent"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "android.intent.extra.KEY_EVENT"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Landroid/view/KeyEvent;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/16 v1, 0x7f

    .line 26
    .line 27
    if-eq v0, v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/16 v0, 0x7e

    .line 34
    .line 35
    if-ne p1, v0, :cond_1

    .line 36
    .line 37
    :cond_0
    iget-object p1, p0, Lׅ/lr2;->Х:Lׅ/jt2;

    .line 38
    .line 39
    iget-object p1, p1, Lׅ/jt2;->H:Lׅ/vb1;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Lׅ/vb1;->р()V

    .line 44
    .line 45
    .line 46
    :cond_1
    const/4 p1, 0x1

    .line 47
    return p1
.end method

.method public final B(Ljava/lang/String;)V
    .locals 9

    .line 1
    sget-object v0, Lׅ/jt2;->o:Lׅ/zm0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v2, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aput-object p1, v2, v3

    .line 8
    .line 9
    const-string v4, "onCustomAction with action = %s"

    .line 10
    .line 11
    invoke-virtual {v0, v4, v2}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const-wide/16 v4, 0x0

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    iget-object v6, p0, Lׅ/lr2;->Х:Lׅ/jt2;

    .line 22
    .line 23
    sparse-switch v0, :sswitch_data_0

    .line 24
    .line 25
    .line 26
    goto/16 :goto_1

    .line 27
    .line 28
    :sswitch_0
    const-string v0, "com.google.android.gms.cast.framework.action.FORWARD"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_5

    .line 35
    .line 36
    iget-object p1, v6, Lׅ/jt2;->х:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 37
    .line 38
    iget-wide v0, p1, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->X:J

    .line 39
    .line 40
    iget-object p1, v6, Lׅ/jt2;->H:Lׅ/vb1;

    .line 41
    .line 42
    if-nez p1, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {p1}, Lׅ/vb1;->B()J

    .line 46
    .line 47
    .line 48
    move-result-wide v7

    .line 49
    add-long/2addr v7, v0

    .line 50
    invoke-static {v4, v5, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    invoke-virtual {p1}, Lׅ/vb1;->X()J

    .line 55
    .line 56
    .line 57
    move-result-wide v3

    .line 58
    invoke-static {v3, v4, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 59
    .line 60
    .line 61
    move-result-wide v0

    .line 62
    iget-object p1, v6, Lׅ/jt2;->H:Lׅ/vb1;

    .line 63
    .line 64
    if-nez p1, :cond_1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    new-instance v3, Lׅ/bs0;

    .line 68
    .line 69
    invoke-direct {v3, v0, v1, v2}, Lׅ/bs0;-><init>(JLorg/json/JSONObject;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v3}, Lׅ/vb1;->P(Lׅ/bs0;)Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :sswitch_1
    const-string v0, "com.google.android.gms.cast.framework.action.DISCONNECT"

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    iget-object p1, v6, Lׅ/jt2;->A:Lׅ/ao1;

    .line 85
    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    invoke-virtual {p1, v3}, Lׅ/ao1;->B(Z)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :sswitch_2
    const-string v0, "com.google.android.gms.cast.framework.action.STOP_CASTING"

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    iget-object p1, v6, Lׅ/jt2;->A:Lׅ/ao1;

    .line 101
    .line 102
    if-eqz p1, :cond_3

    .line 103
    .line 104
    invoke-virtual {p1, v1}, Lׅ/ao1;->B(Z)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :sswitch_3
    const-string v0, "com.google.android.gms.cast.framework.action.REWIND"

    .line 109
    .line 110
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_5

    .line 115
    .line 116
    iget-object p1, v6, Lׅ/jt2;->х:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 117
    .line 118
    iget-wide v0, p1, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->X:J

    .line 119
    .line 120
    neg-long v0, v0

    .line 121
    iget-object p1, v6, Lׅ/jt2;->H:Lׅ/vb1;

    .line 122
    .line 123
    if-nez p1, :cond_2

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_2
    invoke-virtual {p1}, Lׅ/vb1;->B()J

    .line 127
    .line 128
    .line 129
    move-result-wide v7

    .line 130
    add-long/2addr v7, v0

    .line 131
    invoke-static {v4, v5, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 132
    .line 133
    .line 134
    move-result-wide v0

    .line 135
    invoke-virtual {p1}, Lׅ/vb1;->X()J

    .line 136
    .line 137
    .line 138
    move-result-wide v3

    .line 139
    invoke-static {v3, v4, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 140
    .line 141
    .line 142
    move-result-wide v0

    .line 143
    iget-object p1, v6, Lׅ/jt2;->H:Lׅ/vb1;

    .line 144
    .line 145
    if-nez p1, :cond_4

    .line 146
    .line 147
    :cond_3
    :goto_0
    return-void

    .line 148
    :cond_4
    new-instance v3, Lׅ/bs0;

    .line 149
    .line 150
    invoke-direct {v3, v0, v1, v2}, Lׅ/bs0;-><init>(JLorg/json/JSONObject;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1, v3}, Lׅ/vb1;->P(Lׅ/bs0;)Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :cond_5
    :goto_1
    new-instance v0, Landroid/content/Intent;

    .line 158
    .line 159
    invoke-direct {v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    iget-object p1, v6, Lׅ/jt2;->X:Landroid/content/ComponentName;

    .line 163
    .line 164
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 165
    .line 166
    .line 167
    iget-object p1, v6, Lׅ/jt2;->В:Landroid/content/Context;

    .line 168
    .line 169
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 170
    .line 171
    const/16 v4, 0x22

    .line 172
    .line 173
    if-ge v3, v4, :cond_6

    .line 174
    .line 175
    invoke-virtual {p1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_6
    invoke-static {}, Landroid/app/BroadcastOptions;->makeBasic()Landroid/app/BroadcastOptions;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    invoke-virtual {v3, v1}, Landroid/app/BroadcastOptions;->setShareIdentityEnabled(Z)Landroid/app/BroadcastOptions;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v1}, Landroid/app/BroadcastOptions;->toBundle()Landroid/os/Bundle;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {p1, v0, v2, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :sswitch_data_0
    .sparse-switch
        -0x655132e4 -> :sswitch_3
        -0x27d32f79 -> :sswitch_2
        -0x76b6783 -> :sswitch_1
        0x51303e64 -> :sswitch_0
    .end sparse-switch
.end method

.method public final P()V
    .locals 3

    .line 1
    sget-object v0, Lׅ/jt2;->o:Lׅ/zm0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "onSkipToPrevious"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/lr2;->Х:Lׅ/jt2;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/jt2;->H:Lׅ/vb1;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-static {}, Lׅ/vp0;->x()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lׅ/vb1;->o()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    new-instance v1, Lׅ/ue2;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-direct {v1, v0, v2}, Lׅ/ue2;-><init>(Lׅ/vb1;I)V

    .line 34
    .line 35
    .line 36
    invoke-static {v1}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public final К(J)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/jt2;->o:Lׅ/zm0;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    new-array v2, v2, [Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    aput-object v1, v2, v3

    .line 12
    .line 13
    const-string v1, "onSeekTo %d"

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lׅ/lr2;->Х:Lׅ/jt2;

    .line 19
    .line 20
    iget-object v0, v0, Lׅ/jt2;->H:Lׅ/vb1;

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance v1, Lׅ/bs0;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-direct {v1, p1, p2, v2}, Lׅ/bs0;-><init>(JLorg/json/JSONObject;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lׅ/vb1;->P(Lׅ/bs0;)Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final Р()V
    .locals 3

    .line 1
    sget-object v0, Lׅ/jt2;->o:Lׅ/zm0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "onSkipToNext"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/lr2;->Х:Lׅ/jt2;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/jt2;->H:Lׅ/vb1;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-static {}, Lׅ/vp0;->x()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lׅ/vb1;->o()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    new-instance v1, Lׅ/ue2;

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-direct {v1, v0, v2}, Lׅ/ue2;-><init>(Lׅ/vb1;I)V

    .line 34
    .line 35
    .line 36
    invoke-static {v1}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public final Х()V
    .locals 3

    .line 1
    sget-object v0, Lׅ/jt2;->o:Lׅ/zm0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "onPlay"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/lr2;->Х:Lׅ/jt2;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/jt2;->H:Lׅ/vb1;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lׅ/vb1;->р()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final х()V
    .locals 3

    .line 1
    sget-object v0, Lׅ/jt2;->o:Lׅ/zm0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "onPause"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/lr2;->Х:Lׅ/jt2;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/jt2;->H:Lׅ/vb1;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lׅ/vb1;->р()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
