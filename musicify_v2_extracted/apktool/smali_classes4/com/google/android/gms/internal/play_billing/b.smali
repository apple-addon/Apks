.class public abstract Lcom/google/android/gms/internal/play_billing/b;
.super Lcom/google/android/gms/internal/play_billing/i;
.source "MusicApp"


# virtual methods
.method public final s(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_3

    .line 3
    .line 4
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 5
    .line 6
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/j;->a(Landroid/os/Parcel;)Landroid/os/Parcelable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/i;->A(Landroid/os/Parcel;)V

    .line 13
    .line 14
    .line 15
    check-cast p0, Lcom/android/billingclient/api/g;

    .line 16
    .line 17
    iget-object p2, p0, Lcom/android/billingclient/api/g;->f:Ls6/f;

    .line 18
    .line 19
    iget v1, p0, Lcom/android/billingclient/api/g;->h:I

    .line 20
    .line 21
    const/16 v2, 0xd

    .line 22
    .line 23
    iget-object p0, p0, Lcom/android/billingclient/api/g;->g:Ls6/T;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    sget-object p1, Lcom/google/android/gms/internal/play_billing/A2;->zzak:Lcom/google/android/gms/internal/play_billing/A2;

    .line 29
    .line 30
    sget-object v4, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 31
    .line 32
    sget v5, Ls6/O;->a:I

    .line 33
    .line 34
    sget-object v5, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 35
    .line 36
    invoke-static {p1, v2, v4, v3, v5}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p0, p1, v1}, Ls6/T;->b(Lcom/google/android/gms/internal/play_billing/u2;I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p2, v4, v3}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_0

    .line 47
    .line 48
    :cond_0
    const-string v4, "BillingClient"

    .line 49
    .line 50
    invoke-static {v4, p1}, Lcom/google/android/gms/internal/play_billing/C;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    invoke-static {v4, p1}, Lcom/google/android/gms/internal/play_billing/C;->f(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    invoke-static {}, Lcom/android/billingclient/api/d;->a()Lcom/android/billingclient/api/d$a;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    iput v5, v7, Lcom/android/billingclient/api/d$a;->a:I

    .line 63
    .line 64
    iput-object v6, v7, Lcom/android/billingclient/api/d$a;->c:Ljava/lang/String;

    .line 65
    .line 66
    const/4 v6, 0x5

    .line 67
    if-eqz v5, :cond_1

    .line 68
    .line 69
    const-string p1, "getBillingConfig() failed. Response code: "

    .line 70
    .line 71
    invoke-static {v5, p1}, LBi/e;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    invoke-static {v4, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 75
    .line 76
    .line 77
    invoke-virtual {v7}, Lcom/android/billingclient/api/d$a;->a()Lcom/android/billingclient/api/d;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzw:Lcom/google/android/gms/internal/play_billing/A2;

    .line 82
    .line 83
    sget v5, Ls6/O;->a:I

    .line 84
    .line 85
    sget-object v5, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 86
    .line 87
    invoke-static {v4, v2, p1, v3, v5}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {p0, v2, v1}, Ls6/T;->b(Lcom/google/android/gms/internal/play_billing/u2;I)V

    .line 92
    .line 93
    .line 94
    invoke-interface {p2, p1, v3}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    const-string v5, "BILLING_CONFIG"

    .line 99
    .line 100
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    if-nez v8, :cond_2

    .line 105
    .line 106
    invoke-static {v4, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 107
    .line 108
    .line 109
    const/4 p1, 0x6

    .line 110
    iput p1, v7, Lcom/android/billingclient/api/d$a;->a:I

    .line 111
    .line 112
    invoke-virtual {v7}, Lcom/android/billingclient/api/d$a;->a()Lcom/android/billingclient/api/d;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzal:Lcom/google/android/gms/internal/play_billing/A2;

    .line 117
    .line 118
    sget v5, Ls6/O;->a:I

    .line 119
    .line 120
    sget-object v5, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 121
    .line 122
    invoke-static {v4, v2, p1, v3, v5}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {p0, v2, v1}, Ls6/T;->b(Lcom/google/android/gms/internal/play_billing/u2;I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {p2, p1, v3}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V

    .line 130
    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_2
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    :try_start_0
    new-instance v5, Ls6/e;

    .line 138
    .line 139
    invoke-direct {v5, p1}, Ls6/e;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v7}, Lcom/android/billingclient/api/d$a;->a()Lcom/android/billingclient/api/d;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-interface {p2, p1, v5}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :catch_0
    invoke-static {v4}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    sget-object p1, Lcom/google/android/gms/internal/play_billing/A2;->zzam:Lcom/google/android/gms/internal/play_billing/A2;

    .line 154
    .line 155
    sget-object v4, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 156
    .line 157
    sget v5, Ls6/O;->a:I

    .line 158
    .line 159
    sget-object v5, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 160
    .line 161
    invoke-static {p1, v2, v4, v3, v5}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {p0, p1, v1}, Ls6/T;->b(Lcom/google/android/gms/internal/play_billing/u2;I)V

    .line 166
    .line 167
    .line 168
    invoke-interface {p2, v4, v3}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V

    .line 169
    .line 170
    .line 171
    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 172
    .line 173
    .line 174
    return v0

    .line 175
    :cond_3
    const/4 p0, 0x0

    .line 176
    return p0
.end method
