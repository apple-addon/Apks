.class public final Ls6/Z;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# instance fields
.field public a:Z

.field public final b:Z

.field public final synthetic c:Ls6/a0;


# direct methods
.method public constructor <init>(Ls6/a0;Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/Z;->c:Ls6/a0;

    .line 5
    .line 6
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-boolean p2, p0, Ls6/Z;->b:Z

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
    iget-boolean v0, p0, Ls6/Z;->a:Z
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
    iget-boolean v0, p0, Ls6/Z;->b:Z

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
    invoke-virtual {p1, p0, p2, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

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
    iput-boolean v2, p0, Ls6/Z;->a:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    throw p1
.end method

.method public final declared-synchronized b(Landroid/content/Context;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Ls6/Z;->a:Z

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
    iput-boolean p1, p0, Ls6/Z;->a:Z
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
    sget v0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 19
    .line 20
    const/4 v0, 0x5

    .line 21
    invoke-static {p1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 27
    throw p1
.end method

.method public final c(Landroid/os/Bundle;Lcom/android/billingclient/api/d;ILcom/google/android/gms/internal/play_billing/F2;JZ)V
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
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object p0, p0, Ls6/Z;->c:Ls6/a0;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    :try_start_1
    iget-object p0, p0, Ls6/a0;->c:Ls6/T;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/u2;->x([B)Lcom/google/android/gms/internal/play_billing/u2;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0, p1, p5, p6, p7}, Ls6/T;->d(Lcom/google/android/gms/internal/play_billing/u2;JZ)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object p0, p0, Ls6/a0;->c:Ls6/T;

    .line 26
    .line 27
    sget-object p1, Lcom/google/android/gms/internal/play_billing/A2;->zzw:Lcom/google/android/gms/internal/play_billing/A2;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {p1, p3, p2, v0, p4}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0, p1, p5, p6, p7}, Ls6/T;->d(Lcom/google/android/gms/internal/play_billing/u2;JZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catchall_0
    sget p0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 39
    .line 40
    const/4 p0, 0x5

    .line 41
    const-string p1, "BillingBroadcastManager"

    .line 42
    .line 43
    invoke-static {p1, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 20

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const v3, -0x58756162

    .line 11
    .line 12
    .line 13
    const/4 v4, 0x2

    .line 14
    const/4 v5, 0x0

    .line 15
    if-eq v2, v3, :cond_2

    .line 16
    .line 17
    const v3, -0x141f9074

    .line 18
    .line 19
    .line 20
    if-eq v2, v3, :cond_1

    .line 21
    .line 22
    const v3, 0x14937179

    .line 23
    .line 24
    .line 25
    if-eq v2, v3, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-string v2, "com.android.vending.billing.ALTERNATIVE_BILLING"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    move v1, v4

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const-string v2, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    move v1, v0

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const-string v2, "com.android.vending.billing.PURCHASES_UPDATED"

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    move v1, v5

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    :goto_0
    const/4 v1, -0x1

    .line 59
    :goto_1
    if-eqz v1, :cond_6

    .line 60
    .line 61
    if-eq v1, v0, :cond_5

    .line 62
    .line 63
    if-eq v1, v4, :cond_4

    .line 64
    .line 65
    sget-object v1, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 66
    .line 67
    :goto_2
    move-object v10, v1

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    sget-object v1, Lcom/google/android/gms/internal/play_billing/F2;->zzd:Lcom/google/android/gms/internal/play_billing/F2;

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_5
    sget-object v1, Lcom/google/android/gms/internal/play_billing/F2;->zzc:Lcom/google/android/gms/internal/play_billing/F2;

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_6
    sget-object v1, Lcom/google/android/gms/internal/play_billing/F2;->zzb:Lcom/google/android/gms/internal/play_billing/F2;

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :goto_3
    sget-object v1, Lcom/google/android/gms/internal/play_billing/F2;->zzc:Lcom/google/android/gms/internal/play_billing/F2;

    .line 79
    .line 80
    invoke-virtual {v10, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-nez v2, :cond_7

    .line 85
    .line 86
    sget-object v2, Lcom/google/android/gms/internal/play_billing/F2;->zzd:Lcom/google/android/gms/internal/play_billing/F2;

    .line 87
    .line 88
    invoke-virtual {v10, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_8

    .line 93
    .line 94
    :cond_7
    move v9, v4

    .line 95
    goto :goto_4

    .line 96
    :cond_8
    sget-object v2, Lcom/google/android/gms/internal/play_billing/F2;->zzb:Lcom/google/android/gms/internal/play_billing/F2;

    .line 97
    .line 98
    invoke-virtual {v10, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_9

    .line 103
    .line 104
    const/16 v2, 0x20

    .line 105
    .line 106
    move v9, v2

    .line 107
    goto :goto_4

    .line 108
    :cond_9
    move v9, v0

    .line 109
    :goto_4
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    const/4 v2, 0x0

    .line 114
    move-object/from16 v6, p0

    .line 115
    .line 116
    iget-object v3, v6, Ls6/Z;->c:Ls6/a0;

    .line 117
    .line 118
    const/4 v14, 0x5

    .line 119
    const-string v15, "BillingBroadcastManager"

    .line 120
    .line 121
    if-nez v7, :cond_a

    .line 122
    .line 123
    sget v0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 124
    .line 125
    invoke-static {v15, v14}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 126
    .line 127
    .line 128
    iget-object v0, v3, Ls6/a0;->c:Ls6/T;

    .line 129
    .line 130
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzk:Lcom/google/android/gms/internal/play_billing/A2;

    .line 131
    .line 132
    sget-object v4, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 133
    .line 134
    invoke-static {v1, v9, v4, v2, v10}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v0, v1}, Ls6/T;->a(Lcom/google/android/gms/internal/play_billing/u2;)V

    .line 139
    .line 140
    .line 141
    iget-object v0, v3, Ls6/a0;->b:Ls6/n;

    .line 142
    .line 143
    if-eqz v0, :cond_12

    .line 144
    .line 145
    invoke-interface {v0, v4, v2}, Ls6/n;->onPurchasesUpdated(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_a
    if-ne v9, v4, :cond_e

    .line 150
    .line 151
    sget v4, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 152
    .line 153
    invoke-static {}, Lcom/android/billingclient/api/d;->a()Lcom/android/billingclient/api/d$a;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    invoke-static {v15, v8}, Lcom/google/android/gms/internal/play_billing/C;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 162
    .line 163
    .line 164
    move-result v8

    .line 165
    iput v8, v4, Lcom/android/billingclient/api/d$a;->a:I

    .line 166
    .line 167
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 168
    .line 169
    .line 170
    move-result-object v8

    .line 171
    if-nez v8, :cond_b

    .line 172
    .line 173
    invoke-static {v15, v14}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 174
    .line 175
    .line 176
    :goto_5
    move v8, v5

    .line 177
    goto :goto_6

    .line 178
    :cond_b
    const-string v11, "SUB_RESPONSE_CODE"

    .line 179
    .line 180
    invoke-virtual {v8, v11}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    if-nez v8, :cond_c

    .line 185
    .line 186
    const-string v8, "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK"

    .line 187
    .line 188
    invoke-static {v15, v8}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_c
    instance-of v11, v8, Ljava/lang/Integer;

    .line 193
    .line 194
    if-eqz v11, :cond_d

    .line 195
    .line 196
    check-cast v8, Ljava/lang/Integer;

    .line 197
    .line 198
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 199
    .line 200
    .line 201
    move-result v8

    .line 202
    goto :goto_6

    .line 203
    :cond_d
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    invoke-virtual {v8}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v8

    .line 211
    const-string v11, "Unexpected type for bundle sub response code: "

    .line 212
    .line 213
    invoke-virtual {v11, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    invoke-static {v15, v14}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 217
    .line 218
    .line 219
    goto :goto_5

    .line 220
    :goto_6
    iput v8, v4, Lcom/android/billingclient/api/d$a;->b:I

    .line 221
    .line 222
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    invoke-static {v15, v8}, Lcom/google/android/gms/internal/play_billing/C;->f(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    iput-object v8, v4, Lcom/android/billingclient/api/d$a;->c:Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {v4}, Lcom/android/billingclient/api/d$a;->a()Lcom/android/billingclient/api/d;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    :goto_7
    move-object v8, v4

    .line 237
    goto :goto_8

    .line 238
    :cond_e
    move-object/from16 v4, p2

    .line 239
    .line 240
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/play_billing/C;->e(Ljava/lang/String;Landroid/content/Intent;)Lcom/android/billingclient/api/d;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    goto :goto_7

    .line 245
    :goto_8
    const-string v4, "billingClientTransactionId"

    .line 246
    .line 247
    const-wide/16 v11, 0x0

    .line 248
    .line 249
    invoke-virtual {v7, v4, v11, v12}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 250
    .line 251
    .line 252
    move-result-wide v16

    .line 253
    const-string v4, "wasServiceAutoReconnected"

    .line 254
    .line 255
    invoke-virtual {v7, v4, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 256
    .line 257
    .line 258
    move-result v13

    .line 259
    sget-object v4, Lcom/google/android/gms/internal/play_billing/F2;->zzb:Lcom/google/android/gms/internal/play_billing/F2;

    .line 260
    .line 261
    invoke-virtual {v10, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    if-nez v4, :cond_f

    .line 266
    .line 267
    invoke-virtual {v10, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    if-eqz v1, :cond_10

    .line 272
    .line 273
    :cond_f
    move-wide v14, v11

    .line 274
    move-wide/from16 v11, v16

    .line 275
    .line 276
    goto :goto_9

    .line 277
    :cond_10
    sget-object v0, Lcom/google/android/gms/internal/play_billing/F2;->zzd:Lcom/google/android/gms/internal/play_billing/F2;

    .line 278
    .line 279
    invoke-virtual {v10, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    if-eqz v0, :cond_12

    .line 284
    .line 285
    iget v0, v8, Lcom/android/billingclient/api/d;->a:I

    .line 286
    .line 287
    if-eqz v0, :cond_11

    .line 288
    .line 289
    move-wide/from16 v11, v16

    .line 290
    .line 291
    invoke-virtual/range {v6 .. v13}, Ls6/Z;->c(Landroid/os/Bundle;Lcom/android/billingclient/api/d;ILcom/google/android/gms/internal/play_billing/F2;JZ)V

    .line 292
    .line 293
    .line 294
    iget-object v0, v3, Ls6/a0;->b:Ls6/n;

    .line 295
    .line 296
    sget-object v1, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 297
    .line 298
    sget-object v1, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 299
    .line 300
    invoke-interface {v0, v8, v1}, Ls6/n;->onPurchasesUpdated(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 301
    .line 302
    .line 303
    return-void

    .line 304
    :cond_11
    move-wide/from16 v6, v16

    .line 305
    .line 306
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 307
    .line 308
    .line 309
    invoke-static {v15, v14}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 310
    .line 311
    .line 312
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzbK:Lcom/google/android/gms/internal/play_billing/A2;

    .line 313
    .line 314
    sget-object v1, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 315
    .line 316
    invoke-static {v0, v9, v1, v2, v10}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    iget-object v2, v3, Ls6/a0;->c:Ls6/T;

    .line 321
    .line 322
    invoke-virtual {v2, v0, v6, v7, v13}, Ls6/T;->d(Lcom/google/android/gms/internal/play_billing/u2;JZ)V

    .line 323
    .line 324
    .line 325
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 326
    .line 327
    sget-object v0, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 328
    .line 329
    iget-object v2, v3, Ls6/a0;->b:Ls6/n;

    .line 330
    .line 331
    invoke-interface {v2, v1, v0}, Ls6/n;->onPurchasesUpdated(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 332
    .line 333
    .line 334
    :cond_12
    return-void

    .line 335
    :goto_9
    iget-object v1, v3, Ls6/a0;->g:Lcom/google/android/gms/internal/play_billing/H;

    .line 336
    .line 337
    const-string v4, "INAPP_PURCHASE_DATA_LIST"

    .line 338
    .line 339
    invoke-virtual {v7, v4}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 340
    .line 341
    .line 342
    move-result-object v4

    .line 343
    const-string v6, "INAPP_DATA_SIGNATURE_LIST"

    .line 344
    .line 345
    invoke-virtual {v7, v6}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 346
    .line 347
    .line 348
    move-result-object v6

    .line 349
    move/from16 p1, v0

    .line 350
    .line 351
    new-instance v0, Ljava/util/ArrayList;

    .line 352
    .line 353
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 354
    .line 355
    .line 356
    const-string v2, "BillingHelper"

    .line 357
    .line 358
    if-eqz v4, :cond_13

    .line 359
    .line 360
    if-nez v6, :cond_14

    .line 361
    .line 362
    :cond_13
    move-wide/from16 v18, v14

    .line 363
    .line 364
    goto :goto_c

    .line 365
    :cond_14
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 366
    .line 367
    .line 368
    move-result v5

    .line 369
    move-wide/from16 v18, v14

    .line 370
    .line 371
    new-instance v14, Ljava/lang/StringBuilder;

    .line 372
    .line 373
    const-string v15, "Found purchase list of "

    .line 374
    .line 375
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    const-string v5, " items"

    .line 382
    .line 383
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v5

    .line 390
    invoke-static {v2, v5}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    const/4 v5, 0x0

    .line 394
    :goto_a
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 395
    .line 396
    .line 397
    move-result v2

    .line 398
    if-ge v5, v2, :cond_16

    .line 399
    .line 400
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    if-ge v5, v2, :cond_16

    .line 405
    .line 406
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    check-cast v2, Ljava/lang/String;

    .line 411
    .line 412
    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v14

    .line 416
    check-cast v14, Ljava/lang/String;

    .line 417
    .line 418
    invoke-static {v2, v14, v1}, Lcom/google/android/gms/internal/play_billing/C;->i(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)Ls6/k;

    .line 419
    .line 420
    .line 421
    move-result-object v2

    .line 422
    if-eqz v2, :cond_15

    .line 423
    .line 424
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    :cond_15
    add-int/lit8 v5, v5, 0x1

    .line 428
    .line 429
    goto :goto_a

    .line 430
    :cond_16
    :goto_b
    move-object v2, v0

    .line 431
    goto :goto_d

    .line 432
    :goto_c
    const-string v4, "INAPP_PURCHASE_DATA"

    .line 433
    .line 434
    invoke-virtual {v7, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v4

    .line 438
    const-string v5, "INAPP_DATA_SIGNATURE"

    .line 439
    .line 440
    invoke-virtual {v7, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v5

    .line 444
    invoke-static {v4, v5, v1}, Lcom/google/android/gms/internal/play_billing/C;->i(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)Ls6/k;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    if-nez v1, :cond_17

    .line 449
    .line 450
    const-string v0, "Couldn\'t find single purchase data as well."

    .line 451
    .line 452
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    const/4 v2, 0x0

    .line 456
    goto :goto_d

    .line 457
    :cond_17
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 458
    .line 459
    .line 460
    goto :goto_b

    .line 461
    :goto_d
    iget v0, v8, Lcom/android/billingclient/api/d;->a:I

    .line 462
    .line 463
    if-nez v0, :cond_19

    .line 464
    .line 465
    invoke-static {v9, v10}, Ls6/O;->c(ILcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/x2;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    iget-object v1, v3, Ls6/a0;->c:Ls6/T;

    .line 470
    .line 471
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 472
    .line 473
    .line 474
    :try_start_0
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 475
    .line 476
    .line 477
    move-result-object v4

    .line 478
    check-cast v4, Lcom/google/android/gms/internal/play_billing/w2;

    .line 479
    .line 480
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/x2;->v()Lcom/google/android/gms/internal/play_billing/V2;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    check-cast v0, Lcom/google/android/gms/internal/play_billing/R2;

    .line 489
    .line 490
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 491
    .line 492
    .line 493
    iget-object v5, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 494
    .line 495
    check-cast v5, Lcom/google/android/gms/internal/play_billing/V2;

    .line 496
    .line 497
    invoke-static {v5, v13}, Lcom/google/android/gms/internal/play_billing/V2;->u(Lcom/google/android/gms/internal/play_billing/V2;Z)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 501
    .line 502
    .line 503
    iget-object v5, v4, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 504
    .line 505
    check-cast v5, Lcom/google/android/gms/internal/play_billing/x2;

    .line 506
    .line 507
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    check-cast v0, Lcom/google/android/gms/internal/play_billing/V2;

    .line 512
    .line 513
    invoke-static {v5, v0}, Lcom/google/android/gms/internal/play_billing/x2;->y(Lcom/google/android/gms/internal/play_billing/x2;Lcom/google/android/gms/internal/play_billing/V2;)V

    .line 514
    .line 515
    .line 516
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    check-cast v0, Lcom/google/android/gms/internal/play_billing/x2;

    .line 521
    .line 522
    cmp-long v4, v11, v18

    .line 523
    .line 524
    if-nez v4, :cond_18

    .line 525
    .line 526
    iget-object v4, v1, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 527
    .line 528
    goto :goto_e

    .line 529
    :cond_18
    iget-object v4, v1, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 530
    .line 531
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 532
    .line 533
    .line 534
    move-result-object v4

    .line 535
    check-cast v4, Lcom/google/android/gms/internal/play_billing/K2;

    .line 536
    .line 537
    invoke-virtual {v4, v11, v12}, Lcom/google/android/gms/internal/play_billing/K2;->i(J)V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 541
    .line 542
    .line 543
    move-result-object v4

    .line 544
    check-cast v4, Lcom/google/android/gms/internal/play_billing/L2;

    .line 545
    .line 546
    :goto_e
    invoke-virtual {v1, v0, v4}, Ls6/T;->j(Lcom/google/android/gms/internal/play_billing/x2;Lcom/google/android/gms/internal/play_billing/L2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 547
    .line 548
    .line 549
    goto :goto_f

    .line 550
    :catchall_0
    const-string v0, "BillingLogger"

    .line 551
    .line 552
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    goto :goto_f

    .line 556
    :cond_19
    move-object/from16 v6, p0

    .line 557
    .line 558
    invoke-virtual/range {v6 .. v13}, Ls6/Z;->c(Landroid/os/Bundle;Lcom/android/billingclient/api/d;ILcom/google/android/gms/internal/play_billing/F2;JZ)V

    .line 559
    .line 560
    .line 561
    :goto_f
    iget-object v0, v3, Ls6/a0;->b:Ls6/n;

    .line 562
    .line 563
    invoke-interface {v0, v8, v2}, Ls6/n;->onPurchasesUpdated(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 564
    .line 565
    .line 566
    return-void
.end method
