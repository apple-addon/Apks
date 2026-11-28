.class final Lcom/android/billingclient/api/zzbj;
.super Lׅ/ae2;
.source "_"


# instance fields
.field public final A:Lcom/android/billingclient/api/BillingConfigResponseListener;

.field public final Х:I

.field public final х:Lcom/android/billingclient/api/zzch;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/BillingConfigResponseListener;Lcom/android/billingclient/api/zzcl;I)V
    .locals 1

    .line 1
    const-string v0, "com.android.vending.billing.IInAppBillingGetBillingConfigCallback"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lׅ/wf2;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/android/billingclient/api/zzbj;->A:Lcom/android/billingclient/api/BillingConfigResponseListener;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/android/billingclient/api/zzbj;->х:Lcom/android/billingclient/api/zzch;

    .line 9
    .line 10
    iput p3, p0, Lcom/android/billingclient/api/zzbj;->Х:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final zza(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    iget v0, p0, Lcom/android/billingclient/api/zzbj;->Х:I

    .line 2
    .line 3
    sget-object v1, Lׅ/ko2;->A:Lׅ/ko2;

    .line 4
    .line 5
    const/16 v2, 0xd

    .line 6
    .line 7
    iget-object v3, p0, Lcom/android/billingclient/api/zzbj;->х:Lcom/android/billingclient/api/zzch;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/android/billingclient/api/zzbj;->A:Lcom/android/billingclient/api/BillingConfigResponseListener;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    sget-object p1, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 15
    .line 16
    sget-object v6, Lׅ/ho2;->f0:Lׅ/ho2;

    .line 17
    .line 18
    invoke-static {v6, v2, p1, v5, v1}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v3, v1, v0}, Lcom/android/billingclient/api/zzch;->zzb(Lׅ/do2;I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v4, p1, v5}, Lcom/android/billingclient/api/BillingConfigResponseListener;->onBillingConfigResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/BillingConfig;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const-string v6, "BillingClient"

    .line 30
    .line 31
    invoke-static {v6, p1}, Lׅ/zi2;->В(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    invoke-static {v6, p1}, Lׅ/zi2;->Х(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    invoke-static {}, Lcom/android/billingclient/api/BillingResult;->newBuilder()Lcom/android/billingclient/api/BillingResult$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    invoke-virtual {v9, v7}, Lcom/android/billingclient/api/BillingResult$Builder;->setResponseCode(I)Lcom/android/billingclient/api/BillingResult$Builder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v9, v8}, Lcom/android/billingclient/api/BillingResult$Builder;->setDebugMessage(Ljava/lang/String;)Lcom/android/billingclient/api/BillingResult$Builder;

    .line 47
    .line 48
    .line 49
    if-eqz v7, :cond_1

    .line 50
    .line 51
    new-instance p1, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v8, "getBillingConfig() failed. Response code: "

    .line 54
    .line 55
    invoke-direct {p1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {v6, p1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v9}, Lcom/android/billingclient/api/BillingResult$Builder;->build()Lcom/android/billingclient/api/BillingResult;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    sget-object v6, Lׅ/ho2;->f:Lׅ/ho2;

    .line 73
    .line 74
    invoke-static {v6, v2, p1, v5, v1}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-interface {v3, v1, v0}, Lcom/android/billingclient/api/zzch;->zzb(Lׅ/do2;I)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v4, p1, v5}, Lcom/android/billingclient/api/BillingConfigResponseListener;->onBillingConfigResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/BillingConfig;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    const-string v7, "BILLING_CONFIG"

    .line 86
    .line 87
    invoke-virtual {p1, v7}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    if-nez v8, :cond_2

    .line 92
    .line 93
    const-string p1, "getBillingConfig() returned a bundle with neither an error nor a billing config response"

    .line 94
    .line 95
    invoke-static {v6, p1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    const/4 p1, 0x6

    .line 99
    invoke-virtual {v9, p1}, Lcom/android/billingclient/api/BillingResult$Builder;->setResponseCode(I)Lcom/android/billingclient/api/BillingResult$Builder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v9}, Lcom/android/billingclient/api/BillingResult$Builder;->build()Lcom/android/billingclient/api/BillingResult;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    sget-object v6, Lׅ/ho2;->g0:Lׅ/ho2;

    .line 107
    .line 108
    invoke-static {v6, v2, p1, v5, v1}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-interface {v3, v1, v0}, Lcom/android/billingclient/api/zzch;->zzb(Lׅ/do2;I)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v4, p1, v5}, Lcom/android/billingclient/api/BillingConfigResponseListener;->onBillingConfigResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/BillingConfig;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_2
    invoke-virtual {p1, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    :try_start_0
    new-instance v7, Lcom/android/billingclient/api/BillingConfig;

    .line 124
    .line 125
    invoke-direct {v7, p1}, Lcom/android/billingclient/api/BillingConfig;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v9}, Lcom/android/billingclient/api/BillingResult$Builder;->build()Lcom/android/billingclient/api/BillingResult;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-interface {v4, p1, v7}, Lcom/android/billingclient/api/BillingConfigResponseListener;->onBillingConfigResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/BillingConfig;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :catch_0
    move-exception p1

    .line 137
    const-string v7, "Got a JSON exception trying to decode BillingConfig. \n Exception: "

    .line 138
    .line 139
    invoke-static {v6, v7, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 140
    .line 141
    .line 142
    sget-object p1, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 143
    .line 144
    sget-object v6, Lׅ/ho2;->h0:Lׅ/ho2;

    .line 145
    .line 146
    invoke-static {v6, v2, p1, v5, v1}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-interface {v3, v1, v0}, Lcom/android/billingclient/api/zzch;->zzb(Lׅ/do2;I)V

    .line 151
    .line 152
    .line 153
    invoke-interface {v4, p1, v5}, Lcom/android/billingclient/api/BillingConfigResponseListener;->onBillingConfigResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/BillingConfig;)V

    .line 154
    .line 155
    .line 156
    return-void
.end method
