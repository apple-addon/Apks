.class final Lcom/android/billingclient/api/zzbg;
.super Lׅ/wu2;
.source "_"


# instance fields
.field public final A:Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;

.field public final Х:I

.field public final х:Lcom/android/billingclient/api/zzch;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;Lcom/android/billingclient/api/zzcl;I)V
    .locals 1

    .line 1
    const-string v0, "com.android.vending.billing.IInAppBillingCreateAlternativeBillingOnlyTokenCallback"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lׅ/wf2;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/android/billingclient/api/zzbg;->A:Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/android/billingclient/api/zzbg;->х:Lcom/android/billingclient/api/zzch;

    .line 9
    .line 10
    iput p3, p0, Lcom/android/billingclient/api/zzbg;->Х:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final zza(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    iget v0, p0, Lcom/android/billingclient/api/zzbg;->Х:I

    .line 2
    .line 3
    sget-object v1, Lׅ/ko2;->A:Lׅ/ko2;

    .line 4
    .line 5
    const/16 v2, 0xf

    .line 6
    .line 7
    iget-object v3, p0, Lcom/android/billingclient/api/zzbg;->х:Lcom/android/billingclient/api/zzch;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/android/billingclient/api/zzbg;->A:Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;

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
    sget-object v6, Lׅ/ho2;->n0:Lׅ/ho2;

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
    invoke-interface {v4, p1, v5}, Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;->onAlternativeBillingOnlyTokenResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetails;)V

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
    invoke-static {v7, v8}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    if-eqz v7, :cond_1

    .line 44
    .line 45
    new-instance p1, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v9, "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: "

    .line 48
    .line 49
    invoke-direct {p1, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {v6, p1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget-object p1, Lׅ/ho2;->f:Lׅ/ho2;

    .line 63
    .line 64
    invoke-static {p1, v2, v8, v5, v1}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-interface {v3, p1, v0}, Lcom/android/billingclient/api/zzch;->zzb(Lׅ/do2;I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v4, v8, v5}, Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;->onAlternativeBillingOnlyTokenResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetails;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_1
    const-string v7, "CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS"

    .line 76
    .line 77
    invoke-virtual {p1, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    :try_start_0
    new-instance v7, Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetails;

    .line 82
    .line 83
    invoke-direct {v7, p1}, Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetails;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    invoke-interface {v4, v8, v7}, Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;->onAlternativeBillingOnlyTokenResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetails;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :catch_0
    move-exception p1

    .line 91
    const-string v7, "Error when parsing invalid alternative billing only reporting details. \n Exception: "

    .line 92
    .line 93
    invoke-static {v6, v7, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    sget-object p1, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 97
    .line 98
    sget-object v6, Lׅ/ho2;->o0:Lׅ/ho2;

    .line 99
    .line 100
    invoke-static {v6, v2, p1, v5, v1}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-interface {v3, v1, v0}, Lcom/android/billingclient/api/zzch;->zzb(Lׅ/do2;I)V

    .line 105
    .line 106
    .line 107
    invoke-interface {v4, p1, v5}, Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;->onAlternativeBillingOnlyTokenResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetails;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method
