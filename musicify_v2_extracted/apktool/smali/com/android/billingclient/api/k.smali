.class public final Lcom/android/billingclient/api/k;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# instance fields
.field public a:Lcom/android/billingclient/api/d;

.field public b:Z

.field public final c:Ls6/T;


# direct methods
.method public constructor <init>(Ls6/T;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/android/billingclient/api/k;->b:Z

    .line 6
    .line 7
    iput-object p1, p0, Lcom/android/billingclient/api/k;->c:Ls6/T;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 7

    .line 1
    const/4 p1, 0x5

    .line 2
    const-string v0, "ProxyBillingReceiver"

    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    sget p0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 7
    .line 8
    invoke-static {v0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "Received intent action: "

    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v2, "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION"

    .line 34
    .line 35
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const-string v2, "billingClientTransactionId"

    .line 40
    .line 41
    iget-object v3, p0, Lcom/android/billingclient/api/k;->c:Ls6/T;

    .line 42
    .line 43
    const-wide/16 v4, 0x0

    .line 44
    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    const-string v1, "RESPONSE_CODE"

    .line 48
    .line 49
    invoke-virtual {p2, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-nez v6, :cond_1

    .line 54
    .line 55
    invoke-static {v0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 56
    .line 57
    .line 58
    if-eqz v3, :cond_5

    .line 59
    .line 60
    invoke-virtual {p2, v2, v4, v5}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 61
    .line 62
    .line 63
    move-result-wide p0

    .line 64
    const/4 p2, 0x0

    .line 65
    invoke-virtual {v3, p2, p0, p1}, Ls6/T;->f(Lcom/android/billingclient/api/d;J)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    invoke-static {}, Lcom/android/billingclient/api/d;->a()Lcom/android/billingclient/api/d$a;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const/4 v0, 0x0

    .line 74
    invoke-virtual {p2, v1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iput v0, p1, Lcom/android/billingclient/api/d$a;->a:I

    .line 79
    .line 80
    const-string v0, "DEBUG_MESSAGE"

    .line 81
    .line 82
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-nez v0, :cond_2

    .line 87
    .line 88
    const-string v0, ""

    .line 89
    .line 90
    :cond_2
    iput-object v0, p1, Lcom/android/billingclient/api/d$a;->c:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/android/billingclient/api/d$a;->a()Lcom/android/billingclient/api/d;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    iput-object p1, p0, Lcom/android/billingclient/api/k;->a:Lcom/android/billingclient/api/d;

    .line 97
    .line 98
    if-eqz v3, :cond_5

    .line 99
    .line 100
    invoke-virtual {p2, v2, v4, v5}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 101
    .line 102
    .line 103
    move-result-wide v0

    .line 104
    invoke-virtual {v3, p1, v0, v1}, Ls6/T;->f(Lcom/android/billingclient/api/d;J)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_3
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    const-string v6, "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION"

    .line 113
    .line 114
    invoke-static {v1, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_6

    .line 119
    .line 120
    const/4 p1, 0x1

    .line 121
    iput-boolean p1, p0, Lcom/android/billingclient/api/k;->b:Z

    .line 122
    .line 123
    if-eqz v3, :cond_5

    .line 124
    .line 125
    invoke-virtual {p2, v2, v4, v5}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 126
    .line 127
    .line 128
    move-result-wide p0

    .line 129
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/J2;->t()Lcom/google/android/gms/internal/play_billing/H2;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 134
    .line 135
    .line 136
    iget-object v0, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 137
    .line 138
    check-cast v0, Lcom/google/android/gms/internal/play_billing/J2;

    .line 139
    .line 140
    const/4 v1, 0x4

    .line 141
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/J2;->y(Lcom/google/android/gms/internal/play_billing/J2;I)V

    .line 142
    .line 143
    .line 144
    sget-object v0, Lcom/google/android/gms/internal/play_billing/F2;->zzf:Lcom/google/android/gms/internal/play_billing/F2;

    .line 145
    .line 146
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 147
    .line 148
    .line 149
    iget-object v1, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 150
    .line 151
    check-cast v1, Lcom/google/android/gms/internal/play_billing/J2;

    .line 152
    .line 153
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/J2;->u(Lcom/google/android/gms/internal/play_billing/J2;Lcom/google/android/gms/internal/play_billing/F2;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    check-cast p2, Lcom/google/android/gms/internal/play_billing/J2;

    .line 161
    .line 162
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X2;->v()Lcom/google/android/gms/internal/play_billing/W2;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    cmp-long v1, p0, v4

    .line 167
    .line 168
    if-nez v1, :cond_4

    .line 169
    .line 170
    iget-object p0, v3, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_4
    iget-object v1, v3, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 174
    .line 175
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    check-cast v1, Lcom/google/android/gms/internal/play_billing/K2;

    .line 180
    .line 181
    invoke-virtual {v1, p0, p1}, Lcom/google/android/gms/internal/play_billing/K2;->i(J)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    check-cast p0, Lcom/google/android/gms/internal/play_billing/L2;

    .line 189
    .line 190
    :goto_0
    invoke-virtual {v0, p0}, Lcom/google/android/gms/internal/play_billing/W2;->g(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 194
    .line 195
    .line 196
    iget-object p0, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 197
    .line 198
    check-cast p0, Lcom/google/android/gms/internal/play_billing/X2;

    .line 199
    .line 200
    invoke-static {p0, p2}, Lcom/google/android/gms/internal/play_billing/X2;->z(Lcom/google/android/gms/internal/play_billing/X2;Lcom/google/android/gms/internal/play_billing/J2;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    check-cast p0, Lcom/google/android/gms/internal/play_billing/X2;

    .line 208
    .line 209
    iget-object p1, v3, Ls6/T;->c:Ls6/U;

    .line 210
    .line 211
    invoke-virtual {p1, p0}, Ls6/U;->a(Lcom/google/android/gms/internal/play_billing/X2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :catchall_0
    const-string p0, "BillingLogger"

    .line 216
    .line 217
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    :cond_5
    return-void

    .line 221
    :cond_6
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    const-string p2, "Unexpected broadcast action: "

    .line 230
    .line 231
    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    invoke-static {v0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 235
    .line 236
    .line 237
    return-void
.end method
