.class final Lcom/android/billingclient/api/zzca;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/wj2;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Ljava/lang/Runnable;

.field public final synthetic А:Lcom/android/billingclient/api/zzce;

.field public final synthetic В:Lׅ/bo;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/zzce;ILׅ/bo;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lcom/android/billingclient/api/zzca;->A:I

    .line 5
    .line 6
    iput-object p3, p0, Lcom/android/billingclient/api/zzca;->В:Lׅ/bo;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/android/billingclient/api/zzca;->B:Ljava/lang/Runnable;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/android/billingclient/api/zzca;->А:Lcom/android/billingclient/api/zzce;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final zza(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    instance-of v0, p1, Ljava/util/concurrent/TimeoutException;

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    const-string v2, "BillingClientTesting"

    .line 6
    .line 7
    iget-object v3, p0, Lcom/android/billingclient/api/zzca;->А:Lcom/android/billingclient/api/zzce;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lׅ/ho2;->S0:Lׅ/ho2;

    .line 12
    .line 13
    sget-object v4, Lcom/android/billingclient/api/zzcj;->g:Lcom/android/billingclient/api/BillingResult;

    .line 14
    .line 15
    invoke-virtual {v3, v1, v4, v0}, Lcom/android/billingclient/api/zzce;->s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "Asynchronous call to Billing Override Service timed out."

    .line 19
    .line 20
    invoke-static {v2, v0, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object v0, Lׅ/ho2;->L0:Lׅ/ho2;

    .line 25
    .line 26
    sget-object v4, Lcom/android/billingclient/api/zzcj;->g:Lcom/android/billingclient/api/BillingResult;

    .line 27
    .line 28
    invoke-virtual {v3, v1, v4, v0}, Lcom/android/billingclient/api/zzce;->s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "An error occurred while retrieving billing override."

    .line 32
    .line 33
    invoke-static {v2, v0, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-object p1, p0, Lcom/android/billingclient/api/zzca;->B:Ljava/lang/Runnable;

    .line 37
    .line 38
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final zzb(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const-string v0, "Billing override value was set by a license tester."

    .line 14
    .line 15
    invoke-static {p1, v0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lׅ/ho2;->J0:Lׅ/ho2;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/android/billingclient/api/zzca;->А:Lcom/android/billingclient/api/zzce;

    .line 22
    .line 23
    iget v2, p0, Lcom/android/billingclient/api/zzca;->A:I

    .line 24
    .line 25
    invoke-virtual {v1, v2, p1, v0}, Lcom/android/billingclient/api/zzce;->s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/android/billingclient/api/zzca;->В:Lׅ/bo;

    .line 29
    .line 30
    invoke-interface {v0, p1}, Lׅ/bo;->accept(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iget-object p1, p0, Lcom/android/billingclient/api/zzca;->B:Ljava/lang/Runnable;

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 37
    .line 38
    .line 39
    return-void
.end method
