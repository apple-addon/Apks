.class public abstract Lcom/google/android/gms/internal/play_billing/a;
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
    const/4 p3, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    if-ne p1, v0, :cond_7

    .line 4
    .line 5
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 6
    .line 7
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/j;->a(Landroid/os/Parcel;)Landroid/os/Parcelable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroid/os/Bundle;

    .line 12
    .line 13
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/i;->A(Landroid/os/Parcel;)V

    .line 14
    .line 15
    .line 16
    check-cast p0, Ls6/V;

    .line 17
    .line 18
    iget-object p2, p0, Ls6/V;->g:Ls6/T;

    .line 19
    .line 20
    iget v1, p0, Ls6/V;->h:I

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    sget-object p1, Lcom/google/android/gms/internal/play_billing/A2;->zzaT:Lcom/google/android/gms/internal/play_billing/A2;

    .line 25
    .line 26
    sget-object p3, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 27
    .line 28
    sget-object v2, Ls6/Q;->zza:Ls6/Q;

    .line 29
    .line 30
    invoke-virtual {v2}, Ls6/Q;->e()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-static {p1, p3, p2, v2, v1}, LJi/e;->j(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;Ls6/T;II)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p3}, Ls6/V;->j1(Lcom/android/billingclient/api/d;)V

    .line 38
    .line 39
    .line 40
    return v0

    .line 41
    :cond_0
    sget-object v2, Ls6/Q;->zza:Ls6/Q;

    .line 42
    .line 43
    invoke-virtual {v2}, Ls6/Q;->e()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const-string v3, "BILLING_RESULT"

    .line 48
    .line 49
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    const-string v5, "RESPONSE_DATA"

    .line 54
    .line 55
    const-string v6, "GetBillingConfigDelegateToBackendCallback"

    .line 56
    .line 57
    const/4 v7, 0x5

    .line 58
    if-eqz v4, :cond_3

    .line 59
    .line 60
    :try_start_0
    invoke-virtual {p1, v3}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    if-eqz v3, :cond_2

    .line 65
    .line 66
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/C0;->u([B)Lcom/google/android/gms/internal/play_billing/C0;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-static {}, Lcom/android/billingclient/api/d;->a()Lcom/android/billingclient/api/d$a;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/C0;->t()I

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    iput v8, v4, Lcom/android/billingclient/api/d$a;->a:I

    .line 79
    .line 80
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/C0;->v()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    iput-object v3, v4, Lcom/android/billingclient/api/d$a;->c:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v4}, Lcom/android/billingclient/api/d$a;->a()Lcom/android/billingclient/api/d;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    iget v4, v3, Lcom/android/billingclient/api/d;->a:I

    .line 91
    .line 92
    if-eqz v4, :cond_1

    .line 93
    .line 94
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzw:Lcom/google/android/gms/internal/play_billing/A2;

    .line 95
    .line 96
    invoke-static {v4, v3, p2, v2, v1}, LJi/e;->j(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;Ls6/T;II)V

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :catch_0
    move-exception v3

    .line 101
    goto :goto_1

    .line 102
    :cond_1
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-nez v4, :cond_4

    .line 107
    .line 108
    sget v3, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 109
    .line 110
    invoke-static {v6, v7}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 111
    .line 112
    .line 113
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzaW:Lcom/google/android/gms/internal/play_billing/A2;

    .line 114
    .line 115
    sget-object v4, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 116
    .line 117
    invoke-static {v3, v4, p2, v2, v1}, LJi/e;->j(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;Ls6/T;II)V

    .line 118
    .line 119
    .line 120
    :goto_0
    move-object v3, v4

    .line 121
    goto :goto_2

    .line 122
    :cond_2
    new-instance v3, Ljava/lang/Exception;

    .line 123
    .line 124
    const-string v4, "Billing result is null"

    .line 125
    .line 126
    invoke-direct {v3, v4}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 130
    :goto_1
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    sget-object v4, Lcom/google/android/gms/internal/play_billing/A2;->zzaV:Lcom/google/android/gms/internal/play_billing/A2;

    .line 134
    .line 135
    sget-object v7, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 136
    .line 137
    invoke-static {v3}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    sget-object v8, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 142
    .line 143
    invoke-static {v4, v2, v7, v3, v8}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {p2, v2, v1}, Ls6/T;->b(Lcom/google/android/gms/internal/play_billing/u2;I)V

    .line 148
    .line 149
    .line 150
    move-object v3, v7

    .line 151
    goto :goto_2

    .line 152
    :cond_3
    sget v3, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 153
    .line 154
    invoke-static {v6, v7}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 155
    .line 156
    .line 157
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzaU:Lcom/google/android/gms/internal/play_billing/A2;

    .line 158
    .line 159
    sget-object v4, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 160
    .line 161
    invoke-static {v3, v4, p2, v2, v1}, LJi/e;->j(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;Ls6/T;II)V

    .line 162
    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_4
    :goto_2
    iget v2, v3, Lcom/android/billingclient/api/d;->a:I

    .line 166
    .line 167
    if-nez v2, :cond_6

    .line 168
    .line 169
    :try_start_1
    invoke-virtual {p1, v5}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    if-eqz p1, :cond_5

    .line 174
    .line 175
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/w0;->t([B)Lcom/google/android/gms/internal/play_billing/w0;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/w0;->u()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    new-instance v2, Ls6/e;

    .line 184
    .line 185
    invoke-direct {v2, p1, p3}, Ls6/e;-><init>(Ljava/lang/String;I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 186
    .line 187
    .line 188
    iget-object p0, p0, Ls6/V;->f:Ls6/f;

    .line 189
    .line 190
    invoke-interface {p0, v3, v2}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V

    .line 191
    .line 192
    .line 193
    goto :goto_4

    .line 194
    :catch_1
    move-exception p1

    .line 195
    goto :goto_3

    .line 196
    :cond_5
    :try_start_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 197
    .line 198
    const-string p3, "Response data is null"

    .line 199
    .line 200
    invoke-direct {p1, p3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 204
    :goto_3
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    sget-object p3, Lcom/google/android/gms/internal/play_billing/A2;->zzaS:Lcom/google/android/gms/internal/play_billing/A2;

    .line 208
    .line 209
    sget-object v2, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 210
    .line 211
    sget-object v3, Ls6/Q;->zza:Ls6/Q;

    .line 212
    .line 213
    invoke-virtual {v3}, Ls6/Q;->e()I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    invoke-static {p1}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    sget-object v4, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 222
    .line 223
    invoke-static {p3, v3, v2, p1, v4}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-virtual {p2, p1, v1}, Ls6/T;->b(Lcom/google/android/gms/internal/play_billing/u2;I)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {p0, v2}, Ls6/V;->j1(Lcom/android/billingclient/api/d;)V

    .line 231
    .line 232
    .line 233
    goto :goto_4

    .line 234
    :cond_6
    invoke-virtual {p0, v3}, Ls6/V;->j1(Lcom/android/billingclient/api/d;)V

    .line 235
    .line 236
    .line 237
    :goto_4
    return v0

    .line 238
    :cond_7
    return p3
.end method
