.class public final synthetic Ls6/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/b;

.field public final synthetic b:Ls6/f;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;Ls6/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/u;->a:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    iput-object p2, p0, Ls6/u;->b:Ls6/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Ls6/u;->a:Lcom/android/billingclient/api/b;

    .line 2
    .line 3
    iget-object p0, p0, Ls6/u;->b:Ls6/f;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    sget-wide v2, LGj/a;->c:J

    .line 7
    .line 8
    invoke-virtual {v0, v2, v3}, Lcom/android/billingclient/api/b;->I(J)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/16 v3, 0xd

    .line 13
    .line 14
    const/4 v4, 0x5

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    const-string v2, "BillingClient"

    .line 18
    .line 19
    sget v5, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 20
    .line 21
    invoke-static {v2, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 22
    .line 23
    .line 24
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzb:Lcom/google/android/gms/internal/play_billing/A2;

    .line 25
    .line 26
    sget-object v4, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 27
    .line 28
    invoke-virtual {v0, v3, v4, v2}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p0, v4, v1}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V

    .line 32
    .line 33
    .line 34
    return-object v1

    .line 35
    :catch_0
    move-exception v2

    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :catch_1
    move-exception v2

    .line 39
    goto/16 :goto_1

    .line 40
    .line 41
    :cond_0
    iget-boolean v2, v0, Lcom/android/billingclient/api/b;->v:Z

    .line 42
    .line 43
    if-nez v2, :cond_1

    .line 44
    .line 45
    const-string v2, "BillingClient"

    .line 46
    .line 47
    sget v5, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 48
    .line 49
    invoke-static {v2, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 50
    .line 51
    .line 52
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzF:Lcom/google/android/gms/internal/play_billing/A2;

    .line 53
    .line 54
    sget-object v4, Lcom/android/billingclient/api/i;->z:Lcom/android/billingclient/api/d;

    .line 55
    .line 56
    invoke-virtual {v0, v3, v4, v2}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p0, v4, v1}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V

    .line 60
    .line 61
    .line 62
    return-object v1

    .line 63
    :cond_1
    iget-object v2, v0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 64
    .line 65
    monitor-enter v2
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    :try_start_1
    iget-object v3, v0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 67
    .line 68
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    if-nez v3, :cond_2

    .line 70
    .line 71
    :try_start_2
    sget-object v2, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 72
    .line 73
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzbc:Lcom/google/android/gms/internal/play_billing/A2;

    .line 74
    .line 75
    invoke-virtual {v0, p0, v2, v3, v1}, Lcom/android/billingclient/api/b;->z(Ls6/f;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V

    .line 76
    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_2
    sget-boolean v2, LGj/a;->b:Z

    .line 80
    .line 81
    if-eqz v2, :cond_8

    .line 82
    .line 83
    iget-boolean v2, v0, Lcom/android/billingclient/api/b;->A:Z

    .line 84
    .line 85
    if-eqz v2, :cond_8

    .line 86
    .line 87
    iget-object v2, v0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v4, v0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 90
    .line 91
    sget-object v5, Ls6/Q;->zza:Ls6/Q;

    .line 92
    .line 93
    invoke-virtual {v5}, Ls6/Q;->a()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-static {v4, v5}, Ls6/S;->b(Landroid/content/Context;Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/E0;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/c2;->t()Lcom/google/android/gms/internal/play_billing/a2;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    const-string v6, "PLAY_BILLING_LIBRARY_VERSION"

    .line 106
    .line 107
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/q2;->t()Lcom/google/android/gms/internal/play_billing/p2;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    iget-object v8, v7, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 112
    .line 113
    invoke-virtual {v8}, Lcom/google/android/gms/internal/play_billing/p1;->g()Z

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-nez v8, :cond_3

    .line 118
    .line 119
    invoke-virtual {v7}, Lcom/google/android/gms/internal/play_billing/l1;->f()V

    .line 120
    .line 121
    .line 122
    :cond_3
    iget-object v8, v7, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 123
    .line 124
    check-cast v8, Lcom/google/android/gms/internal/play_billing/q2;

    .line 125
    .line 126
    invoke-static {v8, v2}, Lcom/google/android/gms/internal/play_billing/q2;->v(Lcom/google/android/gms/internal/play_billing/q2;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v7}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    check-cast v2, Lcom/google/android/gms/internal/play_billing/q2;

    .line 134
    .line 135
    iget-object v7, v5, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 136
    .line 137
    invoke-virtual {v7}, Lcom/google/android/gms/internal/play_billing/p1;->g()Z

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    if-nez v7, :cond_4

    .line 142
    .line 143
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/l1;->f()V

    .line 144
    .line 145
    .line 146
    :cond_4
    iget-object v7, v5, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 147
    .line 148
    check-cast v7, Lcom/google/android/gms/internal/play_billing/c2;

    .line 149
    .line 150
    invoke-static {v7}, Lcom/google/android/gms/internal/play_billing/c2;->u(Lcom/google/android/gms/internal/play_billing/c2;)Lcom/google/android/gms/internal/play_billing/I1;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    invoke-virtual {v7, v6, v2}, Lcom/google/android/gms/internal/play_billing/I1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    const-string v2, "CALLING_PACKAGE"

    .line 158
    .line 159
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/q2;->t()Lcom/google/android/gms/internal/play_billing/p2;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    iget-object v7, v0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 164
    .line 165
    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    iget-object v8, v6, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 170
    .line 171
    invoke-virtual {v8}, Lcom/google/android/gms/internal/play_billing/p1;->g()Z

    .line 172
    .line 173
    .line 174
    move-result v8

    .line 175
    if-nez v8, :cond_5

    .line 176
    .line 177
    invoke-virtual {v6}, Lcom/google/android/gms/internal/play_billing/l1;->f()V

    .line 178
    .line 179
    .line 180
    :cond_5
    iget-object v8, v6, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 181
    .line 182
    check-cast v8, Lcom/google/android/gms/internal/play_billing/q2;

    .line 183
    .line 184
    invoke-static {v8, v7}, Lcom/google/android/gms/internal/play_billing/q2;->v(Lcom/google/android/gms/internal/play_billing/q2;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v6}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    check-cast v6, Lcom/google/android/gms/internal/play_billing/q2;

    .line 192
    .line 193
    iget-object v7, v5, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 194
    .line 195
    invoke-virtual {v7}, Lcom/google/android/gms/internal/play_billing/p1;->g()Z

    .line 196
    .line 197
    .line 198
    move-result v7

    .line 199
    if-nez v7, :cond_6

    .line 200
    .line 201
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/l1;->f()V

    .line 202
    .line 203
    .line 204
    :cond_6
    iget-object v7, v5, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 205
    .line 206
    check-cast v7, Lcom/google/android/gms/internal/play_billing/c2;

    .line 207
    .line 208
    invoke-static {v7}, Lcom/google/android/gms/internal/play_billing/c2;->u(Lcom/google/android/gms/internal/play_billing/c2;)Lcom/google/android/gms/internal/play_billing/I1;

    .line 209
    .line 210
    .line 211
    move-result-object v7

    .line 212
    invoke-virtual {v7, v2, v6}, Lcom/google/android/gms/internal/play_billing/I1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    check-cast v2, Lcom/google/android/gms/internal/play_billing/c2;

    .line 220
    .line 221
    invoke-static {v4, v2}, Ls6/S;->a(Lcom/google/android/gms/internal/play_billing/E0;Lcom/google/android/gms/internal/play_billing/c2;)Landroid/os/Bundle;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    if-nez v4, :cond_7

    .line 230
    .line 231
    const-string v4, "accountName"

    .line 232
    .line 233
    invoke-virtual {v2, v4, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    :cond_7
    new-instance v4, Ls6/V;

    .line 237
    .line 238
    iget-object v5, v0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 239
    .line 240
    iget v6, v0, Lcom/android/billingclient/api/b;->m:I

    .line 241
    .line 242
    invoke-direct {v4, p0, v5, v6}, Ls6/V;-><init>(Ls6/f;Ls6/T;I)V

    .line 243
    .line 244
    .line 245
    invoke-interface {v3, v2, v4}, Lcom/google/android/gms/internal/play_billing/f;->A3(Landroid/os/Bundle;Ls6/V;)V

    .line 246
    .line 247
    .line 248
    return-object v1

    .line 249
    :cond_8
    iget-object v2, v0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 250
    .line 251
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    iget-object v4, v0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 256
    .line 257
    iget-object v5, v0, Lcom/android/billingclient/api/b;->G:Ljava/lang/Long;

    .line 258
    .line 259
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 260
    .line 261
    .line 262
    move-result-wide v5

    .line 263
    sget v7, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 264
    .line 265
    new-instance v7, Landroid/os/Bundle;

    .line 266
    .line 267
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 268
    .line 269
    .line 270
    invoke-static {v7, v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/C;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 271
    .line 272
    .line 273
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 274
    .line 275
    .line 276
    move-result v4

    .line 277
    if-nez v4, :cond_9

    .line 278
    .line 279
    const-string v4, "accountName"

    .line 280
    .line 281
    invoke-virtual {v7, v4, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    :cond_9
    new-instance v4, Lcom/android/billingclient/api/g;

    .line 285
    .line 286
    iget-object v5, v0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 287
    .line 288
    iget v6, v0, Lcom/android/billingclient/api/b;->m:I

    .line 289
    .line 290
    invoke-direct {v4, p0, v5, v6}, Lcom/android/billingclient/api/g;-><init>(Ls6/f;Ls6/T;I)V

    .line 291
    .line 292
    .line 293
    invoke-interface {v3, v2, v7, v4}, Lcom/google/android/gms/internal/play_billing/f;->T1(Ljava/lang/String;Landroid/os/Bundle;Lcom/android/billingclient/api/g;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 294
    .line 295
    .line 296
    return-object v1

    .line 297
    :catchall_0
    move-exception v3

    .line 298
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 299
    :try_start_4
    throw v3
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 300
    :goto_0
    sget-object v3, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 301
    .line 302
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzaj:Lcom/google/android/gms/internal/play_billing/A2;

    .line 303
    .line 304
    invoke-virtual {v0, p0, v3, v4, v2}, Lcom/android/billingclient/api/b;->z(Ls6/f;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V

    .line 305
    .line 306
    .line 307
    goto :goto_2

    .line 308
    :goto_1
    sget-object v3, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 309
    .line 310
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzaj:Lcom/google/android/gms/internal/play_billing/A2;

    .line 311
    .line 312
    invoke-virtual {v0, p0, v3, v4, v2}, Lcom/android/billingclient/api/b;->z(Ls6/f;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V

    .line 313
    .line 314
    .line 315
    :goto_2
    return-object v1
.end method
