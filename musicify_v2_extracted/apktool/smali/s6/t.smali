.class public final synthetic Ls6/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/b;

.field public final synthetic b:Ls6/c;

.field public final synthetic c:Ls6/b;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;Ls6/c;Ls6/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/t;->a:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    iput-object p2, p0, Ls6/t;->b:Ls6/c;

    .line 7
    .line 8
    iput-object p3, p0, Ls6/t;->c:Ls6/b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Ls6/t;->a:Lcom/android/billingclient/api/b;

    .line 2
    .line 3
    iget-object v1, p0, Ls6/t;->b:Ls6/c;

    .line 4
    .line 5
    iget-object p0, p0, Ls6/t;->c:Ls6/b;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    :try_start_0
    sget-wide v3, LGj/a;->c:J

    .line 12
    .line 13
    invoke-virtual {v0, v3, v4}, Lcom/android/billingclient/api/b;->I(J)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/4 v4, 0x3

    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    sget-object p0, Lcom/google/android/gms/internal/play_billing/A2;->zzb:Lcom/google/android/gms/internal/play_billing/A2;

    .line 21
    .line 22
    sget-object v3, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 23
    .line 24
    invoke-virtual {v0, v4, v3, p0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v1, v3}, Ls6/c;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/d;)V

    .line 28
    .line 29
    .line 30
    return-object v2

    .line 31
    :catch_0
    move-exception p0

    .line 32
    goto :goto_0

    .line 33
    :catch_1
    move-exception p0

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-object v3, p0, Ls6/b;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    const-string p0, "BillingClient"

    .line 44
    .line 45
    sget v3, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 46
    .line 47
    const/4 v3, 0x5

    .line 48
    invoke-static {p0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 49
    .line 50
    .line 51
    sget-object p0, Lcom/google/android/gms/internal/play_billing/A2;->zzz:Lcom/google/android/gms/internal/play_billing/A2;

    .line 52
    .line 53
    sget-object v3, Lcom/android/billingclient/api/i;->g:Lcom/android/billingclient/api/d;

    .line 54
    .line 55
    invoke-virtual {v0, v4, v3, p0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v1, v3}, Ls6/c;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/d;)V

    .line 59
    .line 60
    .line 61
    return-object v2

    .line 62
    :cond_1
    iget-boolean v3, v0, Lcom/android/billingclient/api/b;->p:Z

    .line 63
    .line 64
    if-nez v3, :cond_2

    .line 65
    .line 66
    sget-object p0, Lcom/google/android/gms/internal/play_billing/A2;->zzA:Lcom/google/android/gms/internal/play_billing/A2;

    .line 67
    .line 68
    sget-object v3, Lcom/android/billingclient/api/i;->a:Lcom/android/billingclient/api/d;

    .line 69
    .line 70
    invoke-virtual {v0, v4, v3, p0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v1, v3}, Ls6/c;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/d;)V

    .line 74
    .line 75
    .line 76
    return-object v2

    .line 77
    :cond_2
    iget-object v3, v0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 78
    .line 79
    monitor-enter v3
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    :try_start_1
    iget-object v4, v0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 81
    .line 82
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    if-nez v4, :cond_3

    .line 84
    .line 85
    :try_start_2
    sget-object p0, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 86
    .line 87
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzbc:Lcom/google/android/gms/internal/play_billing/A2;

    .line 88
    .line 89
    invoke-virtual {v0, v1, p0, v3, v2}, Lcom/android/billingclient/api/b;->o(Ls6/c;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V

    .line 90
    .line 91
    .line 92
    return-object v2

    .line 93
    :cond_3
    iget-object v3, v0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 94
    .line 95
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    iget-object p0, p0, Ls6/b;->a:Ljava/lang/String;

    .line 100
    .line 101
    iget-object v5, v0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 102
    .line 103
    iget-object v6, v0, Lcom/android/billingclient/api/b;->G:Ljava/lang/Long;

    .line 104
    .line 105
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 106
    .line 107
    .line 108
    move-result-wide v6

    .line 109
    sget v8, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 110
    .line 111
    new-instance v8, Landroid/os/Bundle;

    .line 112
    .line 113
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-static {v8, v5, v6, v7}, Lcom/google/android/gms/internal/play_billing/C;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v4, v3, p0, v8}, Lcom/google/android/gms/internal/play_billing/f;->P(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 120
    .line 121
    .line 122
    move-result-object p0
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 123
    const-string v0, "BillingClient"

    .line 124
    .line 125
    invoke-static {v0, p0}, Lcom/google/android/gms/internal/play_billing/C;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    const-string v3, "BillingClient"

    .line 130
    .line 131
    invoke-static {v3, p0}, Lcom/google/android/gms/internal/play_billing/C;->f(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-static {v0, p0}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-interface {v1, p0}, Ls6/c;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/d;)V

    .line 140
    .line 141
    .line 142
    return-object v2

    .line 143
    :catchall_0
    move-exception p0

    .line 144
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 145
    :try_start_4
    throw p0
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 146
    :goto_0
    sget-object v3, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 147
    .line 148
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzB:Lcom/google/android/gms/internal/play_billing/A2;

    .line 149
    .line 150
    invoke-virtual {v0, v1, v3, v4, p0}, Lcom/android/billingclient/api/b;->o(Ls6/c;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V

    .line 151
    .line 152
    .line 153
    goto :goto_2

    .line 154
    :goto_1
    sget-object v3, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 155
    .line 156
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzB:Lcom/google/android/gms/internal/play_billing/A2;

    .line 157
    .line 158
    invoke-virtual {v0, v1, v3, v4, p0}, Lcom/android/billingclient/api/b;->o(Ls6/c;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V

    .line 159
    .line 160
    .line 161
    :goto_2
    return-object v2
.end method
