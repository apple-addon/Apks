.class public final Lcom/android/billingclient/api/H1;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation build Lf/m0;
.end annotation


# instance fields
.field public a:Z

.field public final b:Z

.field public final synthetic c:Lcom/android/billingclient/api/I1;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/I1;Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/H1;->c:Lcom/android/billingclient/api/I1;

    .line 5
    .line 6
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-boolean p2, p0, Lcom/android/billingclient/api/H1;->b:Z

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Landroid/content/Context;Landroid/content/IntentFilter;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/H1;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x21

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-lt v0, v1, :cond_2

    .line 14
    .line 15
    iget-boolean v0, p0, Lcom/android/billingclient/api/H1;->b:Z

    .line 16
    .line 17
    if-eq v2, v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x2

    .line 22
    :goto_0
    invoke-static {p1, p0, p2, v0}, Lcom/android/billingclient/api/F1;->a(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_2

    .line 28
    :cond_2
    invoke-virtual {p1, p0, p2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    :goto_1
    iput-boolean v2, p0, Lcom/android/billingclient/api/H1;->a:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :goto_2
    monitor-exit p0

    .line 36
    throw p1
.end method

.method public final declared-synchronized b(Landroid/content/Context;Landroid/content/IntentFilter;Ljava/lang/String;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean p3, p0, Lcom/android/billingclient/api/H1;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const-string v3, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST"

    .line 11
    .line 12
    const/16 v0, 0x21

    .line 13
    .line 14
    const/4 v6, 0x1

    .line 15
    if-lt p3, v0, :cond_2

    .line 16
    .line 17
    iget-boolean p3, p0, Lcom/android/billingclient/api/H1;->b:Z

    .line 18
    .line 19
    if-eq v6, p3, :cond_1

    .line 20
    .line 21
    const/4 p3, 0x4

    .line 22
    const/4 v5, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 p3, 0x2

    .line 25
    const/4 v5, 0x2

    .line 26
    :goto_0
    const/4 v4, 0x0

    .line 27
    move-object v0, p1

    .line 28
    move-object v1, p0

    .line 29
    move-object v2, p2

    .line 30
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/G1;->a(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/4 p3, 0x0

    .line 37
    invoke-virtual {p1, p0, p2, v3, p3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    .line 38
    .line 39
    .line 40
    :goto_1
    iput-boolean v6, p0, Lcom/android/billingclient/api/H1;->a:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    monitor-exit p0

    .line 43
    return-void

    .line 44
    :goto_2
    monitor-exit p0

    .line 45
    throw p1
.end method

.method public final declared-synchronized c(Landroid/content/Context;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/H1;->a:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Lcom/android/billingclient/api/H1;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    :try_start_1
    const-string p1, "BillingBroadcastManager"

    .line 17
    .line 18
    const-string v0, "Receiver is not registered."

    .line 19
    .line 20
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :goto_0
    monitor-exit p0

    .line 26
    throw p1
.end method

.method public final d(Landroid/os/Bundle;Lcom/android/billingclient/api/o;ILcom/google/android/gms/internal/play_billing/zzil;JZ)V
    .locals 2

    .line 1
    const-string v0, "FAILURE_LOGGING_PAYLOAD"

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/android/billingclient/api/H1;->c:Lcom/android/billingclient/api/I1;

    .line 10
    .line 11
    invoke-static {p2}, Lcom/android/billingclient/api/I1;->b(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/V0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzeu;->zza()Lcom/google/android/gms/internal/play_billing/zzeu;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-static {p1, p3}, Lcom/google/android/gms/internal/play_billing/zzhx;->zzA([BLcom/google/android/gms/internal/play_billing/zzeu;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p2, p1, p5, p6, p7}, Lcom/android/billingclient/api/V0;->c(Lcom/google/android/gms/internal/play_billing/zzhx;JZ)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object p1, p0, Lcom/android/billingclient/api/H1;->c:Lcom/android/billingclient/api/I1;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/android/billingclient/api/I1;->b(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/V0;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzw:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-static {v0, p3, p2, v1, p4}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-interface {p1, p2, p5, p6, p7}, Lcom/android/billingclient/api/V0;->c(Lcom/google/android/gms/internal/play_billing/zzhx;JZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :catchall_0
    const-string p1, "BillingBroadcastManager"

    .line 49
    .line 50
    const-string p2, "Failed parsing Api failure."

    .line 51
    .line 52
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 16

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const v4, -0x58756162

    .line 14
    .line 15
    .line 16
    const/4 v5, 0x2

    .line 17
    if-eq v3, v4, :cond_2

    .line 18
    .line 19
    const v4, -0x141f9074

    .line 20
    .line 21
    .line 22
    if-eq v3, v4, :cond_1

    .line 23
    .line 24
    const v4, 0x14937179

    .line 25
    .line 26
    .line 27
    if-eq v3, v4, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-string v3, "com.android.vending.billing.ALTERNATIVE_BILLING"

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    const/4 v2, 0x2

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const-string v3, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    const/4 v2, 0x1

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    const-string v3, "com.android.vending.billing.PURCHASES_UPDATED"

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    :goto_0
    const/4 v2, -0x1

    .line 61
    :goto_1
    if-eqz v2, :cond_6

    .line 62
    .line 63
    if-eq v2, v1, :cond_5

    .line 64
    .line 65
    if-eq v2, v5, :cond_4

    .line 66
    .line 67
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzil;->zza:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 68
    .line 69
    :goto_2
    move-object v4, v2

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzil;->zzd:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_5
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzil;->zzc:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_6
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzil;->zzb:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :goto_3
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzil;->zzc:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 81
    .line 82
    invoke-virtual {v4, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-nez v3, :cond_7

    .line 87
    .line 88
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzil;->zzd:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 89
    .line 90
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-eqz v3, :cond_8

    .line 95
    .line 96
    :cond_7
    const/4 v3, 0x2

    .line 97
    goto :goto_4

    .line 98
    :cond_8
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzil;->zzb:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 99
    .line 100
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    if-eqz v3, :cond_9

    .line 105
    .line 106
    const/16 v3, 0x20

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_9
    const/4 v3, 0x1

    .line 110
    :goto_4
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    const/4 v7, 0x0

    .line 115
    const-string v9, "BillingBroadcastManager"

    .line 116
    .line 117
    if-nez v6, :cond_a

    .line 118
    .line 119
    const-string v0, "Bundle is null."

    .line 120
    .line 121
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    iget-object v0, v8, Lcom/android/billingclient/api/H1;->c:Lcom/android/billingclient/api/I1;

    .line 125
    .line 126
    invoke-static {v0}, Lcom/android/billingclient/api/I1;->b(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/V0;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzk:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 131
    .line 132
    sget-object v5, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 133
    .line 134
    invoke-static {v2, v3, v5, v7, v4}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-interface {v1, v2}, Lcom/android/billingclient/api/V0;->b(Lcom/google/android/gms/internal/play_billing/zzhx;)V

    .line 139
    .line 140
    .line 141
    invoke-static {v0}, Lcom/android/billingclient/api/I1;->c(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/E;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    if-eqz v1, :cond_18

    .line 146
    .line 147
    invoke-static {v0}, Lcom/android/billingclient/api/I1;->c(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/E;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-interface {v0, v5, v7}, Lcom/android/billingclient/api/E;->onPurchasesUpdated(Lcom/android/billingclient/api/o;Ljava/util/List;)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_a
    if-ne v3, v5, :cond_e

    .line 156
    .line 157
    sget v5, Lcom/google/android/gms/internal/play_billing/zzc;->zza:I

    .line 158
    .line 159
    invoke-static {}, Lcom/android/billingclient/api/o;->d()Lcom/android/billingclient/api/o$a;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    invoke-static {v10, v9}, Lcom/google/android/gms/internal/play_billing/zzc;->zzb(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 168
    .line 169
    .line 170
    move-result v10

    .line 171
    invoke-virtual {v5, v10}, Lcom/android/billingclient/api/o$a;->d(I)Lcom/android/billingclient/api/o$a;

    .line 172
    .line 173
    .line 174
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 175
    .line 176
    .line 177
    move-result-object v10

    .line 178
    if-nez v10, :cond_b

    .line 179
    .line 180
    const-string v10, "Unexpected null bundle received!"

    .line 181
    .line 182
    invoke-static {v9, v10}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    :goto_5
    const/4 v10, 0x0

    .line 186
    goto :goto_6

    .line 187
    :cond_b
    const-string v11, "SUB_RESPONSE_CODE"

    .line 188
    .line 189
    invoke-virtual {v10, v11}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v10

    .line 193
    if-nez v10, :cond_c

    .line 194
    .line 195
    const-string v10, "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK"

    .line 196
    .line 197
    invoke-static {v9, v10}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    goto :goto_5

    .line 201
    :cond_c
    instance-of v11, v10, Ljava/lang/Integer;

    .line 202
    .line 203
    if-eqz v11, :cond_d

    .line 204
    .line 205
    check-cast v10, Ljava/lang/Integer;

    .line 206
    .line 207
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 208
    .line 209
    .line 210
    move-result v10

    .line 211
    goto :goto_6

    .line 212
    :cond_d
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    move-result-object v10

    .line 216
    invoke-virtual {v10}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v10

    .line 220
    const-string v11, "Unexpected type for bundle sub response code: "

    .line 221
    .line 222
    invoke-virtual {v11, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v10

    .line 226
    invoke-static {v9, v10}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    goto :goto_5

    .line 230
    :goto_6
    invoke-virtual {v5, v10}, Lcom/android/billingclient/api/o$a;->c(I)Lcom/android/billingclient/api/o$a;

    .line 231
    .line 232
    .line 233
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 234
    .line 235
    .line 236
    move-result-object v10

    .line 237
    invoke-static {v10, v9}, Lcom/google/android/gms/internal/play_billing/zzc;->zzj(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v10

    .line 241
    invoke-virtual {v5, v10}, Lcom/android/billingclient/api/o$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/o$a;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v5}, Lcom/android/billingclient/api/o$a;->a()Lcom/android/billingclient/api/o;

    .line 245
    .line 246
    .line 247
    move-result-object v5

    .line 248
    :goto_7
    move-object v10, v5

    .line 249
    goto :goto_8

    .line 250
    :cond_e
    move-object/from16 v5, p2

    .line 251
    .line 252
    invoke-static {v5, v9}, Lcom/google/android/gms/internal/play_billing/zzc;->zzh(Landroid/content/Intent;Ljava/lang/String;)Lcom/android/billingclient/api/o;

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    goto :goto_7

    .line 257
    :goto_8
    const-string v5, "billingClientTransactionId"

    .line 258
    .line 259
    const-wide/16 v11, 0x0

    .line 260
    .line 261
    invoke-virtual {v6, v5, v11, v12}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 262
    .line 263
    .line 264
    move-result-wide v11

    .line 265
    const-string v5, "wasServiceAutoReconnected"

    .line 266
    .line 267
    invoke-virtual {v6, v5, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 268
    .line 269
    .line 270
    move-result v13

    .line 271
    sget-object v5, Lcom/google/android/gms/internal/play_billing/zzil;->zzb:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 272
    .line 273
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v5

    .line 277
    if-nez v5, :cond_19

    .line 278
    .line 279
    invoke-virtual {v4, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    if-eqz v2, :cond_f

    .line 284
    .line 285
    goto/16 :goto_d

    .line 286
    .line 287
    :cond_f
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzil;->zzd:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 288
    .line 289
    invoke-virtual {v4, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-eqz v2, :cond_18

    .line 294
    .line 295
    invoke-virtual {v10}, Lcom/android/billingclient/api/o;->c()I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-eqz v2, :cond_10

    .line 300
    .line 301
    move-object/from16 v0, p0

    .line 302
    .line 303
    move-object v1, v6

    .line 304
    move-object v2, v10

    .line 305
    move-wide v5, v11

    .line 306
    move v7, v13

    .line 307
    invoke-virtual/range {v0 .. v7}, Lcom/android/billingclient/api/H1;->d(Landroid/os/Bundle;Lcom/android/billingclient/api/o;ILcom/google/android/gms/internal/play_billing/zzil;JZ)V

    .line 308
    .line 309
    .line 310
    iget-object v0, v8, Lcom/android/billingclient/api/H1;->c:Lcom/android/billingclient/api/I1;

    .line 311
    .line 312
    invoke-static {v0}, Lcom/android/billingclient/api/I1;->c(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/E;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    invoke-interface {v0, v10, v1}, Lcom/android/billingclient/api/E;->onPurchasesUpdated(Lcom/android/billingclient/api/o;Ljava/util/List;)V

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :cond_10
    iget-object v2, v8, Lcom/android/billingclient/api/H1;->c:Lcom/android/billingclient/api/I1;

    .line 325
    .line 326
    invoke-static {v2}, Lcom/android/billingclient/api/I1;->a(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/n0;

    .line 327
    .line 328
    .line 329
    move-result-object v5

    .line 330
    if-nez v5, :cond_12

    .line 331
    .line 332
    invoke-static {v2}, Lcom/android/billingclient/api/I1;->e(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/M;

    .line 333
    .line 334
    .line 335
    move-result-object v5

    .line 336
    if-eqz v5, :cond_11

    .line 337
    .line 338
    goto :goto_9

    .line 339
    :cond_11
    const-string v0, "AlternativeBillingListener and UserChoiceBillingListener is null."

    .line 340
    .line 341
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    iget-object v0, v8, Lcom/android/billingclient/api/H1;->c:Lcom/android/billingclient/api/I1;

    .line 345
    .line 346
    invoke-static {v0}, Lcom/android/billingclient/api/I1;->b(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/V0;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzay:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 351
    .line 352
    sget-object v5, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 353
    .line 354
    invoke-static {v2, v3, v5, v7, v4}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    invoke-interface {v1, v2, v11, v12, v13}, Lcom/android/billingclient/api/V0;->c(Lcom/google/android/gms/internal/play_billing/zzhx;JZ)V

    .line 359
    .line 360
    .line 361
    invoke-static {v0}, Lcom/android/billingclient/api/I1;->c(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/E;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    invoke-interface {v0, v5, v1}, Lcom/android/billingclient/api/E;->onPurchasesUpdated(Lcom/android/billingclient/api/o;Ljava/util/List;)V

    .line 370
    .line 371
    .line 372
    return-void

    .line 373
    :cond_12
    :goto_9
    const-string v5, "ALTERNATIVE_BILLING_USER_CHOICE_DATA"

    .line 374
    .line 375
    invoke-virtual {v6, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v5

    .line 379
    if-eqz v5, :cond_17

    .line 380
    .line 381
    :try_start_0
    invoke-static {v2}, Lcom/android/billingclient/api/I1;->e(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/M;

    .line 382
    .line 383
    .line 384
    move-result-object v6

    .line 385
    if-eqz v6, :cond_13

    .line 386
    .line 387
    new-instance v6, Lcom/android/billingclient/api/N;

    .line 388
    .line 389
    invoke-direct {v6, v5}, Lcom/android/billingclient/api/N;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    invoke-static {v2}, Lcom/android/billingclient/api/I1;->e(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/M;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    invoke-interface {v2, v6}, Lcom/android/billingclient/api/M;->a(Lcom/android/billingclient/api/N;)V

    .line 397
    .line 398
    .line 399
    goto :goto_c

    .line 400
    :cond_13
    new-instance v6, Lorg/json/JSONObject;

    .line 401
    .line 402
    invoke-direct {v6, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    const-string v10, "products"

    .line 406
    .line 407
    invoke-virtual {v6, v10}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 408
    .line 409
    .line 410
    move-result-object v6

    .line 411
    new-instance v10, Ljava/util/ArrayList;

    .line 412
    .line 413
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 414
    .line 415
    .line 416
    if-nez v6, :cond_14

    .line 417
    .line 418
    goto :goto_b

    .line 419
    :cond_14
    const/4 v14, 0x0

    .line 420
    :goto_a
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    .line 421
    .line 422
    .line 423
    move-result v15

    .line 424
    if-ge v14, v15, :cond_16

    .line 425
    .line 426
    invoke-virtual {v6, v14}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 427
    .line 428
    .line 429
    move-result-object v15

    .line 430
    if-eqz v15, :cond_15

    .line 431
    .line 432
    new-instance v0, Lcom/android/billingclient/api/N0;

    .line 433
    .line 434
    invoke-direct {v0, v15, v7}, Lcom/android/billingclient/api/N0;-><init>(Lorg/json/JSONObject;Lcom/android/billingclient/api/o1;)V

    .line 435
    .line 436
    .line 437
    invoke-interface {v10, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    :cond_15
    add-int/2addr v14, v1

    .line 441
    const/4 v0, 0x0

    .line 442
    goto :goto_a

    .line 443
    :cond_16
    :goto_b
    invoke-static {v2}, Lcom/android/billingclient/api/I1;->a(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/n0;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    invoke-interface {v0}, Lcom/android/billingclient/api/n0;->zza()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 448
    .line 449
    .line 450
    :goto_c
    iget-object v0, v8, Lcom/android/billingclient/api/H1;->c:Lcom/android/billingclient/api/I1;

    .line 451
    .line 452
    invoke-static {v0}, Lcom/android/billingclient/api/I1;->b(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/V0;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    invoke-static {v3, v4}, Lcom/android/billingclient/api/U0;->c(ILcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzib;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    invoke-interface {v0, v1, v11, v12, v13}, Lcom/android/billingclient/api/V0;->h(Lcom/google/android/gms/internal/play_billing/zzib;JZ)V

    .line 461
    .line 462
    .line 463
    return-void

    .line 464
    :catch_0
    new-array v0, v1, [Ljava/lang/Object;

    .line 465
    .line 466
    const/4 v1, 0x0

    .line 467
    aput-object v5, v0, v1

    .line 468
    .line 469
    const-string v1, "Error when parsing invalid user choice data: [%s]"

    .line 470
    .line 471
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    iget-object v0, v8, Lcom/android/billingclient/api/H1;->c:Lcom/android/billingclient/api/I1;

    .line 479
    .line 480
    invoke-static {v0}, Lcom/android/billingclient/api/I1;->b(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/V0;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzq:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 485
    .line 486
    sget-object v5, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 487
    .line 488
    invoke-static {v2, v3, v5, v7, v4}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 489
    .line 490
    .line 491
    move-result-object v2

    .line 492
    invoke-interface {v1, v2, v11, v12, v13}, Lcom/android/billingclient/api/V0;->c(Lcom/google/android/gms/internal/play_billing/zzhx;JZ)V

    .line 493
    .line 494
    .line 495
    invoke-static {v0}, Lcom/android/billingclient/api/I1;->c(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/E;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 500
    .line 501
    .line 502
    move-result-object v1

    .line 503
    invoke-interface {v0, v5, v1}, Lcom/android/billingclient/api/E;->onPurchasesUpdated(Lcom/android/billingclient/api/o;Ljava/util/List;)V

    .line 504
    .line 505
    .line 506
    return-void

    .line 507
    :cond_17
    const-string v0, "Couldn\'t find alternative billing user choice data in bundle."

    .line 508
    .line 509
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    invoke-static {v2}, Lcom/android/billingclient/api/I1;->b(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/V0;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzp:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 517
    .line 518
    sget-object v5, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 519
    .line 520
    invoke-static {v1, v3, v5, v7, v4}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 521
    .line 522
    .line 523
    move-result-object v1

    .line 524
    invoke-interface {v0, v1, v11, v12, v13}, Lcom/android/billingclient/api/V0;->c(Lcom/google/android/gms/internal/play_billing/zzhx;JZ)V

    .line 525
    .line 526
    .line 527
    invoke-static {v2}, Lcom/android/billingclient/api/I1;->c(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/E;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 532
    .line 533
    .line 534
    move-result-object v1

    .line 535
    invoke-interface {v0, v5, v1}, Lcom/android/billingclient/api/E;->onPurchasesUpdated(Lcom/android/billingclient/api/o;Ljava/util/List;)V

    .line 536
    .line 537
    .line 538
    :cond_18
    return-void

    .line 539
    :cond_19
    :goto_d
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzl(Landroid/os/Bundle;)Ljava/util/List;

    .line 540
    .line 541
    .line 542
    move-result-object v9

    .line 543
    invoke-virtual {v10}, Lcom/android/billingclient/api/o;->c()I

    .line 544
    .line 545
    .line 546
    move-result v0

    .line 547
    if-nez v0, :cond_1a

    .line 548
    .line 549
    iget-object v0, v8, Lcom/android/billingclient/api/H1;->c:Lcom/android/billingclient/api/I1;

    .line 550
    .line 551
    invoke-static {v0}, Lcom/android/billingclient/api/I1;->b(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/V0;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    invoke-static {v3, v4}, Lcom/android/billingclient/api/U0;->c(ILcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzib;

    .line 556
    .line 557
    .line 558
    move-result-object v1

    .line 559
    invoke-interface {v0, v1, v11, v12, v13}, Lcom/android/billingclient/api/V0;->h(Lcom/google/android/gms/internal/play_billing/zzib;JZ)V

    .line 560
    .line 561
    .line 562
    goto :goto_e

    .line 563
    :cond_1a
    move-object/from16 v0, p0

    .line 564
    .line 565
    move-object v1, v6

    .line 566
    move-object v2, v10

    .line 567
    move-wide v5, v11

    .line 568
    move v7, v13

    .line 569
    invoke-virtual/range {v0 .. v7}, Lcom/android/billingclient/api/H1;->d(Landroid/os/Bundle;Lcom/android/billingclient/api/o;ILcom/google/android/gms/internal/play_billing/zzil;JZ)V

    .line 570
    .line 571
    .line 572
    :goto_e
    iget-object v0, v8, Lcom/android/billingclient/api/H1;->c:Lcom/android/billingclient/api/I1;

    .line 573
    .line 574
    invoke-static {v0}, Lcom/android/billingclient/api/I1;->c(Lcom/android/billingclient/api/I1;)Lcom/android/billingclient/api/E;

    .line 575
    .line 576
    .line 577
    move-result-object v0

    .line 578
    invoke-interface {v0, v10, v9}, Lcom/android/billingclient/api/E;->onPurchasesUpdated(Lcom/android/billingclient/api/o;Ljava/util/List;)V

    .line 579
    .line 580
    .line 581
    return-void
.end method
