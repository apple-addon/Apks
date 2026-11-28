.class final Lcom/android/billingclient/api/zzbl;
.super Lׅ/ne2;
.source "_"


# instance fields
.field public final A:Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;

.field public final Х:I

.field public final х:Lcom/android/billingclient/api/zzch;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;Lcom/android/billingclient/api/zzcl;I)V
    .locals 1

    .line 1
    const-string v0, "com.android.vending.billing.IInAppBillingIsAlternativeBillingOnlyAvailableCallback"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lׅ/wf2;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/android/billingclient/api/zzbl;->A:Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/android/billingclient/api/zzbl;->х:Lcom/android/billingclient/api/zzch;

    .line 9
    .line 10
    iput p3, p0, Lcom/android/billingclient/api/zzbl;->Х:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final zza(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/zzbl;->A:Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;

    .line 2
    .line 3
    iget v1, p0, Lcom/android/billingclient/api/zzbl;->Х:I

    .line 4
    .line 5
    sget-object v2, Lׅ/ko2;->A:Lׅ/ko2;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/16 v4, 0xe

    .line 9
    .line 10
    iget-object v5, p0, Lcom/android/billingclient/api/zzbl;->х:Lcom/android/billingclient/api/zzch;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    sget-object p1, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 15
    .line 16
    sget-object v6, Lׅ/ho2;->j0:Lׅ/ho2;

    .line 17
    .line 18
    invoke-static {v6, v4, p1, v3, v2}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v5, v2, v1}, Lcom/android/billingclient/api/zzch;->zzb(Lׅ/do2;I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, p1}, Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;->onAlternativeBillingOnlyAvailabilityResponse(Lcom/android/billingclient/api/BillingResult;)V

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
    move-result-object p1

    .line 39
    invoke-static {v7, p1}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz v7, :cond_1

    .line 44
    .line 45
    new-instance v8, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v9, "isAlternativeBillingOnlyAvailableAsync() failed. Response code: "

    .line 48
    .line 49
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-static {v6, v7}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget-object v6, Lׅ/ho2;->f:Lׅ/ho2;

    .line 63
    .line 64
    invoke-static {v6, v4, p1, v3, v2}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-interface {v5, v2, v1}, Lcom/android/billingclient/api/zzch;->zzb(Lׅ/do2;I)V

    .line 69
    .line 70
    .line 71
    :cond_1
    invoke-interface {v0, p1}, Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;->onAlternativeBillingOnlyAvailabilityResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method
