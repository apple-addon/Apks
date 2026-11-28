.class public final LRe/z2;
.super LRe/j0;
.source "MusicApp"


# instance fields
.field public c:Landroid/app/job/JobScheduler;


# virtual methods
.method public final m()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final p(J)V
    .locals 6
    .annotation build Landroid/annotation/TargetApi;
        value = 0x18
    .end annotation

    .line 1
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/O;->g()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRe/z2;->c:Landroid/app/job/JobScheduler;

    .line 8
    .line 9
    const-string v1, "measurement-client"

    .line 10
    .line 11
    iget-object v2, p0, LRe/u1;->a:LRe/R0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v3, v2, LRe/R0;->a:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    new-instance v4, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    invoke-virtual {v0, v3}, Landroid/app/job/JobScheduler;->getPendingJob(I)Landroid/app/job/JobInfo;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string p1, "[sgtm] There\'s an existing pending job, skip this schedule."

    .line 48
    .line 49
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 50
    .line 51
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    invoke-virtual {p0}, LRe/z2;->q()Lcom/google/android/gms/internal/measurement/S1$b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sget-object v3, Lcom/google/android/gms/internal/measurement/S1$b;->zzb:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 60
    .line 61
    if-eq v0, v3, :cond_1

    .line 62
    .line 63
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 72
    .line 73
    const-string p2, "[sgtm] Not eligible for Scion upload"

    .line 74
    .line 75
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_1
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 88
    .line 89
    const-string v4, "[sgtm] Scheduling Scion upload, millis"

    .line 90
    .line 91
    invoke-virtual {v0, v3, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    new-instance v0, Landroid/os/PersistableBundle;

    .line 95
    .line 96
    invoke-direct {v0}, Landroid/os/PersistableBundle;-><init>()V

    .line 97
    .line 98
    .line 99
    const-string v3, "action"

    .line 100
    .line 101
    const-string v4, "com.google.android.gms.measurement.SCION_UPLOAD"

    .line 102
    .line 103
    invoke-virtual {v0, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    new-instance v3, Landroid/app/job/JobInfo$Builder;

    .line 107
    .line 108
    iget-object v4, v2, LRe/R0;->a:Landroid/content/Context;

    .line 109
    .line 110
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    new-instance v5, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    new-instance v4, Landroid/content/ComponentName;

    .line 131
    .line 132
    iget-object v2, v2, LRe/R0;->a:Landroid/content/Context;

    .line 133
    .line 134
    const-string v5, "com.google.android.gms.measurement.AppMeasurementJobService"

    .line 135
    .line 136
    invoke-direct {v4, v2, v5}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-direct {v3, v1, v4}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    .line 140
    .line 141
    .line 142
    const/4 v1, 0x1

    .line 143
    invoke-virtual {v3, v1}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v2, p1, p2}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    shl-long/2addr p1, v1

    .line 152
    invoke-virtual {v2, p1, p2}, Landroid/app/job/JobInfo$Builder;->setOverrideDeadline(J)Landroid/app/job/JobInfo$Builder;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p1, v0}, Landroid/app/job/JobInfo$Builder;->setExtras(Landroid/os/PersistableBundle;)Landroid/app/job/JobInfo$Builder;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {p1}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    iget-object p2, p0, LRe/z2;->c:Landroid/app/job/JobScheduler;

    .line 165
    .line 166
    invoke-static {p2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p2, p1}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    .line 170
    .line 171
    .line 172
    move-result p1

    .line 173
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    if-ne p1, v1, :cond_2

    .line 178
    .line 179
    const-string p1, "SUCCESS"

    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_2
    const-string p1, "FAILURE"

    .line 183
    .line 184
    :goto_0
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 185
    .line 186
    const-string p2, "[sgtm] Scion upload job scheduled with result"

    .line 187
    .line 188
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    return-void
.end method

.method public final q()Lcom/google/android/gms/internal/measurement/S1$b;
    .locals 4

    .line 1
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/O;->g()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 8
    .line 9
    iget-object v1, v0, LRe/R0;->g:LRe/j;

    .line 10
    .line 11
    sget-object v2, LRe/I;->Q0:LRe/S;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-virtual {v1, v3, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1$b;->zzi:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    iget-object p0, p0, LRe/z2;->c:Landroid/app/job/JobScheduler;

    .line 24
    .line 25
    if-nez p0, :cond_1

    .line 26
    .line 27
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1$b;->zzg:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_1
    const-string p0, "google_analytics_sgtm_upload_enabled"

    .line 31
    .line 32
    iget-object v1, v0, LRe/R0;->g:LRe/j;

    .line 33
    .line 34
    invoke-virtual {v1, p0}, LRe/j;->q(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-nez p0, :cond_2

    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    :goto_0
    if-nez p0, :cond_3

    .line 47
    .line 48
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1$b;->zzh:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_3
    sget-object p0, LRe/I;->S0:LRe/S;

    .line 52
    .line 53
    invoke-virtual {v1, v3, p0}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-nez p0, :cond_4

    .line 58
    .line 59
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1$b;->zzf:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_4
    iget-object p0, v0, LRe/R0;->a:Landroid/content/Context;

    .line 63
    .line 64
    invoke-static {p0}, LRe/o4;->e0(Landroid/content/Context;)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-nez p0, :cond_5

    .line 69
    .line 70
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1$b;->zzc:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_5
    invoke-virtual {v0}, LRe/R0;->s()LRe/K2;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0}, LRe/K2;->y()Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-nez p0, :cond_6

    .line 82
    .line 83
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1$b;->zze:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_6
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1$b;->zzb:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 87
    .line 88
    return-object p0
.end method
