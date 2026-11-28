.class final Lcom/android/billingclient/api/zzce;
.super Lcom/android/billingclient/api/BillingClientImpl;
.source "_"


# instance fields
.field public final l:Landroid/content/Context;

.field public volatile m:I

.field public volatile n:Lׅ/kg2;

.field public volatile q:Lcom/android/billingclient/api/zzcc;

.field public volatile r:Ljava/util/concurrent/ScheduledExecutorService;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/android/billingclient/api/BillingClient$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/android/billingclient/api/BillingClientImpl;-><init>(Landroid/content/Context;Lcom/android/billingclient/api/BillingClient$Builder;)V

    const/4 p2, 0x0

    iput p2, p0, Lcom/android/billingclient/api/zzce;->m:I

    iput-object p1, p0, Lcom/android/billingclient/api/zzce;->l:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Lcom/android/billingclient/api/PendingPurchasesParams;Landroid/content/Context;Lcom/android/billingclient/api/BillingClient$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/android/billingclient/api/BillingClientImpl;-><init>(Lcom/android/billingclient/api/PendingPurchasesParams;Landroid/content/Context;Lcom/android/billingclient/api/BillingClient$Builder;)V

    const/4 p1, 0x0

    iput p1, p0, Lcom/android/billingclient/api/zzce;->m:I

    iput-object p2, p0, Lcom/android/billingclient/api/zzce;->l:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Lcom/android/billingclient/api/PendingPurchasesParams;Landroid/content/Context;Lcom/android/billingclient/api/PurchasesUpdatedListener;Lcom/android/billingclient/api/BillingClient$Builder;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/android/billingclient/api/BillingClientImpl;-><init>(Lcom/android/billingclient/api/PendingPurchasesParams;Landroid/content/Context;Lcom/android/billingclient/api/PurchasesUpdatedListener;Lcom/android/billingclient/api/BillingClient$Builder;)V

    const/4 p1, 0x0

    iput p1, p0, Lcom/android/billingclient/api/zzce;->m:I

    iput-object p2, p0, Lcom/android/billingclient/api/zzce;->l:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Lcom/android/billingclient/api/PendingPurchasesParams;Landroid/content/Context;Lcom/android/billingclient/api/PurchasesUpdatedListener;Lcom/android/billingclient/api/UserChoiceBillingListener;Lcom/android/billingclient/api/BillingClient$Builder;)V
    .locals 0

    .line 4
    invoke-direct/range {p0 .. p5}, Lcom/android/billingclient/api/BillingClientImpl;-><init>(Lcom/android/billingclient/api/PendingPurchasesParams;Landroid/content/Context;Lcom/android/billingclient/api/PurchasesUpdatedListener;Lcom/android/billingclient/api/UserChoiceBillingListener;Lcom/android/billingclient/api/BillingClient$Builder;)V

    move-object p1, p0

    const/4 p3, 0x0

    iput p3, p1, Lcom/android/billingclient/api/zzce;->m:I

    iput-object p2, p1, Lcom/android/billingclient/api/zzce;->l:Landroid/content/Context;

    return-void
.end method

.method public static synthetic zzal(Lcom/android/billingclient/api/zzce;Landroid/app/Activity;Lcom/android/billingclient/api/BillingFlowParams;)Lcom/android/billingclient/api/BillingResult;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->launchBillingFlow(Landroid/app/Activity;Lcom/android/billingclient/api/BillingFlowParams;)Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic zzam(Lcom/android/billingclient/api/zzce;Lcom/android/billingclient/api/AcknowledgePurchaseParams;Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->acknowledgePurchase(Lcom/android/billingclient/api/AcknowledgePurchaseParams;Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic zzan(Lcom/android/billingclient/api/zzce;Lcom/android/billingclient/api/ConsumeParams;Lcom/android/billingclient/api/ConsumeResponseListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->consumeAsync(Lcom/android/billingclient/api/ConsumeParams;Lcom/android/billingclient/api/ConsumeResponseListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic zzao(Lcom/android/billingclient/api/zzce;Lcom/android/billingclient/api/QueryProductDetailsParams;Lcom/android/billingclient/api/ProductDetailsResponseListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->queryProductDetailsAsync(Lcom/android/billingclient/api/QueryProductDetailsParams;Lcom/android/billingclient/api/ProductDetailsResponseListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic zzap(Lcom/android/billingclient/api/zzce;Lcom/android/billingclient/api/BillingResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static zzav(Lcom/android/billingclient/api/zzce;ILׅ/cq2;)Ljava/lang/Object;
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/zzce;->n:Lׅ/kg2;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    iget-object v0, p0, Lcom/android/billingclient/api/zzce;->n:Lׅ/kg2;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/android/billingclient/api/zzce;->l:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x2

    .line 14
    if-eq p1, v2, :cond_4

    .line 15
    .line 16
    const/4 v2, 0x3

    .line 17
    if-eq p1, v2, :cond_3

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    if-eq p1, v2, :cond_2

    .line 21
    .line 22
    const/4 v2, 0x5

    .line 23
    if-eq p1, v2, :cond_1

    .line 24
    .line 25
    const/4 v2, 0x6

    .line 26
    if-eq p1, v2, :cond_0

    .line 27
    .line 28
    const-string p1, "QUERY_PRODUCT_DETAILS_ASYNC"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p1

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    const-string p1, "START_CONNECTION"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const-string p1, "IS_FEATURE_SUPPORTED"

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const-string p1, "CONSUME_ASYNC"

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    const-string p1, "ACKNOWLEDGE_PURCHASE"

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_4
    const-string p1, "LAUNCH_BILLING_FLOW"

    .line 46
    .line 47
    :goto_0
    new-instance v2, Lcom/android/billingclient/api/zzcb;

    .line 48
    .line 49
    invoke-direct {v2, p2}, Lcom/android/billingclient/api/zzcb;-><init>(Lׅ/cq2;)V

    .line 50
    .line 51
    .line 52
    check-cast v0, Lׅ/bg2;

    .line 53
    .line 54
    invoke-virtual {v0}, Lׅ/kc2;->l0()Landroid/os/Parcel;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sget p1, Lׅ/yf2;->В:I

    .line 65
    .line 66
    invoke-virtual {v3, v2}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 67
    .line 68
    .line 69
    const/4 p1, 0x1

    .line 70
    invoke-virtual {v0, p1, v3}, Lׅ/kc2;->o0(ILandroid/os/Parcel;)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_5
    const/4 p1, 0x0

    .line 75
    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    :goto_1
    sget-object v0, Lׅ/ho2;->L0:Lׅ/ho2;

    .line 77
    .line 78
    const/16 v1, 0x1c

    .line 79
    .line 80
    sget-object v2, Lcom/android/billingclient/api/zzcj;->g:Lcom/android/billingclient/api/BillingResult;

    .line 81
    .line 82
    invoke-virtual {p0, v1, v2, v0}, Lcom/android/billingclient/api/zzce;->s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 83
    .line 84
    .line 85
    const-string p0, "BillingClientTesting"

    .line 86
    .line 87
    const-string v0, "An error occurred while retrieving billing override."

    .line 88
    .line 89
    invoke-static {p0, v0, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    const/4 p0, 0x0

    .line 93
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {p2, p0}, Lׅ/cq2;->В(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :goto_2
    const-string p0, "billingOverrideService.getBillingOverride"

    .line 101
    .line 102
    return-object p0
.end method


# virtual methods
.method public final acknowledgePurchase(Lcom/android/billingclient/api/AcknowledgePurchaseParams;Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzbw;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/android/billingclient/api/zzbw;-><init>(Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/android/billingclient/api/zzbx;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1, p2}, Lcom/android/billingclient/api/zzbx;-><init>(Lcom/android/billingclient/api/zzce;Lcom/android/billingclient/api/AcknowledgePurchaseParams;Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-virtual {p0, p1, v0, v1}, Lcom/android/billingclient/api/zzce;->t(ILׅ/bo;Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final consumeAsync(Lcom/android/billingclient/api/ConsumeParams;Lcom/android/billingclient/api/ConsumeResponseListener;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzbt;

    .line 2
    .line 3
    invoke-direct {v0, p2, p1}, Lcom/android/billingclient/api/zzbt;-><init>(Lcom/android/billingclient/api/ConsumeResponseListener;Lcom/android/billingclient/api/ConsumeParams;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/android/billingclient/api/zzbu;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1, p2}, Lcom/android/billingclient/api/zzbu;-><init>(Lcom/android/billingclient/api/zzce;Lcom/android/billingclient/api/ConsumeParams;Lcom/android/billingclient/api/ConsumeResponseListener;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x4

    .line 12
    invoke-virtual {p0, p1, v0, v1}, Lcom/android/billingclient/api/zzce;->t(ILׅ/bo;Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final endConnection()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget v0, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 3
    .line 4
    sget-object v0, Lׅ/ko2;->A:Lׅ/ko2;

    .line 5
    .line 6
    const/16 v1, 0x1b

    .line 7
    .line 8
    invoke-static {v1, v0}, Lcom/android/billingclient/api/zzcg;->zzc(ILׅ/ko2;)Lׅ/fo2;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lcom/android/billingclient/api/zzch;->zzf(Lׅ/fo2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/zzce;->q:Lcom/android/billingclient/api/zzcc;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, Lcom/android/billingclient/api/zzce;->n:Lׅ/kg2;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    const-string v1, "BillingClientTesting"

    .line 27
    .line 28
    const-string v2, "Unbinding from Billing Override Service."

    .line 29
    .line 30
    invoke-static {v1, v2}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/android/billingclient/api/zzce;->l:Landroid/content/Context;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/android/billingclient/api/zzce;->q:Lcom/android/billingclient/api/zzcc;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 38
    .line 39
    .line 40
    new-instance v1, Lcom/android/billingclient/api/zzcc;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lcom/android/billingclient/api/zzcc;-><init>(Lcom/android/billingclient/api/zzce;)V

    .line 43
    .line 44
    .line 45
    iput-object v1, p0, Lcom/android/billingclient/api/zzce;->q:Lcom/android/billingclient/api/zzcc;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception v1

    .line 49
    goto :goto_3

    .line 50
    :catch_0
    move-exception v1

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    :goto_0
    const/4 v1, 0x0

    .line 53
    iput-object v1, p0, Lcom/android/billingclient/api/zzce;->n:Lׅ/kg2;

    .line 54
    .line 55
    iget-object v2, p0, Lcom/android/billingclient/api/zzce;->r:Ljava/util/concurrent/ScheduledExecutorService;

    .line 56
    .line 57
    if-eqz v2, :cond_1

    .line 58
    .line 59
    iget-object v2, p0, Lcom/android/billingclient/api/zzce;->r:Ljava/util/concurrent/ScheduledExecutorService;

    .line 60
    .line 61
    invoke-interface {v2}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    iput-object v1, p0, Lcom/android/billingclient/api/zzce;->r:Ljava/util/concurrent/ScheduledExecutorService;
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :goto_1
    :try_start_2
    const-string v2, "BillingClientTesting"

    .line 68
    .line 69
    const-string v3, "There was an exception while ending Billing Override Service connection!"

    .line 70
    .line 71
    invoke-static {v2, v3, v1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 72
    .line 73
    .line 74
    :cond_1
    :goto_2
    :try_start_3
    iput v0, p0, Lcom/android/billingclient/api/zzce;->m:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 75
    .line 76
    monitor-exit p0

    .line 77
    invoke-super {p0}, Lcom/android/billingclient/api/BillingClientImpl;->endConnection()V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :catchall_1
    move-exception v0

    .line 82
    goto :goto_4

    .line 83
    :goto_3
    :try_start_4
    iput v0, p0, Lcom/android/billingclient/api/zzce;->m:I

    .line 84
    .line 85
    throw v1

    .line 86
    :goto_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 87
    throw v0
.end method

.method public final launchBillingFlow(Landroid/app/Activity;Lcom/android/billingclient/api/BillingFlowParams;)Lcom/android/billingclient/api/BillingResult;
    .locals 8

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzby;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/android/billingclient/api/zzby;-><init>(Lcom/android/billingclient/api/zzce;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/android/billingclient/api/zzbz;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1, p2}, Lcom/android/billingclient/api/zzbz;-><init>(Lcom/android/billingclient/api/zzce;Landroid/app/Activity;Lcom/android/billingclient/api/BillingFlowParams;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/zzce;->r(I)Lׅ/zj2;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const-string v2, "BillingClientTesting"

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    const/16 v4, 0x1c

    .line 20
    .line 21
    :try_start_0
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 22
    .line 23
    const-wide/16 v6, 0x6f54

    .line 24
    .line 25
    invoke-interface {p2, v6, v7, v5}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Ljava/lang/Integer;

    .line 30
    .line 31
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v3
    :try_end_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    goto :goto_2

    .line 36
    :catch_0
    move-exception p2

    .line 37
    goto :goto_0

    .line 38
    :catch_1
    move-exception p2

    .line 39
    goto :goto_1

    .line 40
    :goto_0
    instance-of v5, p2, Ljava/lang/InterruptedException;

    .line 41
    .line 42
    if-eqz v5, :cond_0

    .line 43
    .line 44
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5}, Ljava/lang/Thread;->interrupt()V

    .line 49
    .line 50
    .line 51
    :cond_0
    sget-object v5, Lׅ/ho2;->L0:Lׅ/ho2;

    .line 52
    .line 53
    sget-object v6, Lcom/android/billingclient/api/zzcj;->g:Lcom/android/billingclient/api/BillingResult;

    .line 54
    .line 55
    invoke-virtual {p0, v4, v6, v5}, Lcom/android/billingclient/api/zzce;->s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 56
    .line 57
    .line 58
    const-string v4, "An error occurred while retrieving billing override."

    .line 59
    .line 60
    invoke-static {v2, v4, p2}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :goto_1
    sget-object v5, Lׅ/ho2;->S0:Lׅ/ho2;

    .line 65
    .line 66
    sget-object v6, Lcom/android/billingclient/api/zzcj;->g:Lcom/android/billingclient/api/BillingResult;

    .line 67
    .line 68
    invoke-virtual {p0, v4, v6, v5}, Lcom/android/billingclient/api/zzce;->s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 69
    .line 70
    .line 71
    const-string v4, "Asynchronous call to Billing Override Service timed out."

    .line 72
    .line 73
    invoke-static {v2, v4, p2}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :goto_2
    if-lez v3, :cond_1

    .line 77
    .line 78
    const-string p2, "Billing override value was set by a license tester."

    .line 79
    .line 80
    invoke-static {v3, p2}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    sget-object v1, Lׅ/ho2;->J0:Lׅ/ho2;

    .line 85
    .line 86
    invoke-virtual {p0, p1, p2, v1}, Lcom/android/billingclient/api/zzce;->s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v0, p2}, Lׅ/bo;->accept(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_1
    :try_start_1
    invoke-interface {v1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    check-cast p2, Lcom/android/billingclient/api/BillingResult;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :catch_2
    move-exception p2

    .line 101
    sget-object v0, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 102
    .line 103
    sget-object v1, Lׅ/ho2;->T0:Lׅ/ho2;

    .line 104
    .line 105
    invoke-virtual {p0, p1, v0, v1}, Lcom/android/billingclient/api/zzce;->s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 106
    .line 107
    .line 108
    const-string p1, "An internal error occurred."

    .line 109
    .line 110
    invoke-static {v2, p1, p2}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 111
    .line 112
    .line 113
    move-object p2, v0

    .line 114
    :goto_3
    return-object p2
.end method

.method public final queryProductDetailsAsync(Lcom/android/billingclient/api/QueryProductDetailsParams;Lcom/android/billingclient/api/ProductDetailsResponseListener;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzbr;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/android/billingclient/api/zzbr;-><init>(Lcom/android/billingclient/api/ProductDetailsResponseListener;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/android/billingclient/api/zzbs;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1, p2}, Lcom/android/billingclient/api/zzbs;-><init>(Lcom/android/billingclient/api/zzce;Lcom/android/billingclient/api/QueryProductDetailsParams;Lcom/android/billingclient/api/ProductDetailsResponseListener;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x7

    .line 12
    invoke-virtual {p0, p1, v0, v1}, Lcom/android/billingclient/api/zzce;->t(ILׅ/bo;Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final r(I)Lׅ/zj2;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/android/billingclient/api/zzce;->zzat()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "BillingClientTesting"

    .line 8
    .line 9
    const-string v0, "Billing Override Service is not ready."

    .line 10
    .line 11
    invoke-static {p1, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, -0x1

    .line 15
    const-string v0, "Billing Override Service connection is disconnected."

    .line 16
    .line 17
    invoke-static {p1, v0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/16 v0, 0x1c

    .line 22
    .line 23
    sget-object v1, Lׅ/ho2;->K0:Lׅ/ho2;

    .line 24
    .line 25
    invoke-virtual {p0, v0, p1, v1}, Lcom/android/billingclient/api/zzce;->s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance v0, Lׅ/yj2;

    .line 34
    .line 35
    invoke-direct {v0, p1}, Lׅ/yj2;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_0
    new-instance v0, Lcom/android/billingclient/api/zzbv;

    .line 40
    .line 41
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/zzbv;-><init>(Lcom/android/billingclient/api/zzce;I)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, Lׅ/oz1;->y(Lׅ/nr2;)Lׅ/us2;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public final s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V
    .locals 2

    .line 1
    sget v0, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    sget-object v1, Lׅ/ko2;->A:Lׅ/ko2;

    .line 5
    .line 6
    invoke-static {p3, p1, p2, v0, v1}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p2, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 11
    .line 12
    invoke-interface {p2, p1}, Lcom/android/billingclient/api/zzch;->zza(Lׅ/do2;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final startConnection(Lcom/android/billingclient/api/BillingClientStateListener;)V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/zzce;->zzat()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/16 v1, 0x1a

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v0, "BillingClientTesting"

    .line 11
    .line 12
    const-string v2, "Billing Override Service connection is valid. No need to re-initialize."

    .line 13
    .line 14
    invoke-static {v0, v2}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget v0, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 18
    .line 19
    sget-object v0, Lׅ/ko2;->A:Lׅ/ko2;

    .line 20
    .line 21
    invoke-static {v1, v0}, Lcom/android/billingclient/api/zzcg;->zzc(ILׅ/ko2;)Lׅ/fo2;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 26
    .line 27
    invoke-interface {v1, v0}, Lcom/android/billingclient/api/zzch;->zzf(Lׅ/fo2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    monitor-exit p0

    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :catchall_0
    move-exception p1

    .line 34
    goto/16 :goto_2

    .line 35
    .line 36
    :cond_0
    :try_start_1
    iget v0, p0, Lcom/android/billingclient/api/zzce;->m:I

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    if-ne v0, v2, :cond_1

    .line 40
    .line 41
    const-string v0, "BillingClientTesting"

    .line 42
    .line 43
    const-string v1, "Client is already in the process of connecting to Billing Override Service."

    .line 44
    .line 45
    invoke-static {v0, v1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    .line 47
    .line 48
    monitor-exit p0

    .line 49
    goto/16 :goto_1

    .line 50
    .line 51
    :cond_1
    :try_start_2
    iget v0, p0, Lcom/android/billingclient/api/zzce;->m:I

    .line 52
    .line 53
    const/4 v3, 0x3

    .line 54
    if-ne v0, v3, :cond_2

    .line 55
    .line 56
    const-string v0, "BillingClientTesting"

    .line 57
    .line 58
    const-string v2, "Billing Override Service Client was already closed and can\'t be reused. Please create another instance."

    .line 59
    .line 60
    invoke-static {v0, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string v0, "Billing Override Service connection is disconnected."

    .line 64
    .line 65
    sget-object v2, Lׅ/ho2;->w:Lׅ/ho2;

    .line 66
    .line 67
    const/4 v3, -0x1

    .line 68
    invoke-static {v3, v0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p0, v1, v0, v2}, Lcom/android/billingclient/api/zzce;->s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 73
    .line 74
    .line 75
    monitor-exit p0

    .line 76
    goto/16 :goto_1

    .line 77
    .line 78
    :cond_2
    :try_start_3
    iput v2, p0, Lcom/android/billingclient/api/zzce;->m:I

    .line 79
    .line 80
    const-string v0, "BillingClientTesting"

    .line 81
    .line 82
    const-string v3, "Starting Billing Override Service setup."

    .line 83
    .line 84
    invoke-static {v0, v3}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    new-instance v0, Lcom/android/billingclient/api/zzcc;

    .line 88
    .line 89
    invoke-direct {v0, p0}, Lcom/android/billingclient/api/zzcc;-><init>(Lcom/android/billingclient/api/zzce;)V

    .line 90
    .line 91
    .line 92
    iput-object v0, p0, Lcom/android/billingclient/api/zzce;->q:Lcom/android/billingclient/api/zzcc;

    .line 93
    .line 94
    new-instance v0, Landroid/content/Intent;

    .line 95
    .line 96
    const-string v3, "com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND"

    .line 97
    .line 98
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string v3, "com.google.android.apps.play.billingtestcompanion"

    .line 102
    .line 103
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 104
    .line 105
    .line 106
    iget-object v3, p0, Lcom/android/billingclient/api/zzce;->l:Landroid/content/Context;

    .line 107
    .line 108
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    const/4 v5, 0x0

    .line 113
    invoke-virtual {v4, v0, v5}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    sget-object v6, Lׅ/ho2;->A:Lׅ/ho2;

    .line 118
    .line 119
    if-eqz v4, :cond_5

    .line 120
    .line 121
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    if-nez v7, :cond_5

    .line 126
    .line 127
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    check-cast v4, Landroid/content/pm/ResolveInfo;

    .line 132
    .line 133
    iget-object v4, v4, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 134
    .line 135
    if-eqz v4, :cond_6

    .line 136
    .line 137
    iget-object v6, v4, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v4, v4, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 140
    .line 141
    const-string v7, "com.google.android.apps.play.billingtestcompanion"

    .line 142
    .line 143
    invoke-static {v6, v7}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v7

    .line 147
    if-eqz v7, :cond_4

    .line 148
    .line 149
    if-eqz v4, :cond_4

    .line 150
    .line 151
    new-instance v7, Landroid/content/ComponentName;

    .line 152
    .line 153
    invoke-direct {v7, v6, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    new-instance v4, Landroid/content/Intent;

    .line 157
    .line 158
    invoke-direct {v4, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v4, v7}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 162
    .line 163
    .line 164
    iget-object v0, p0, Lcom/android/billingclient/api/zzce;->q:Lcom/android/billingclient/api/zzcc;

    .line 165
    .line 166
    invoke-virtual {v3, v4, v0, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_3

    .line 171
    .line 172
    const-string v0, "BillingClientTesting"

    .line 173
    .line 174
    const-string v1, "Billing Override Service was bonded successfully."

    .line 175
    .line 176
    invoke-static {v0, v1}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 177
    .line 178
    .line 179
    monitor-exit p0

    .line 180
    goto :goto_1

    .line 181
    :cond_3
    :try_start_4
    const-string v0, "BillingClientTesting"

    .line 182
    .line 183
    const-string v2, "Connection to Billing Override Service is blocked."

    .line 184
    .line 185
    sget-object v6, Lׅ/ho2;->z:Lׅ/ho2;

    .line 186
    .line 187
    invoke-static {v0, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    goto :goto_0

    .line 191
    :cond_4
    const-string v0, "BillingClientTesting"

    .line 192
    .line 193
    const-string v2, "The device doesn\'t have valid Play Billing Lab."

    .line 194
    .line 195
    sget-object v6, Lׅ/ho2;->z:Lׅ/ho2;

    .line 196
    .line 197
    invoke-static {v0, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    goto :goto_0

    .line 201
    :cond_5
    sget-object v6, Lׅ/ho2;->E:Lׅ/ho2;

    .line 202
    .line 203
    :cond_6
    :goto_0
    iput v5, p0, Lcom/android/billingclient/api/zzce;->m:I

    .line 204
    .line 205
    const-string v0, "BillingClientTesting"

    .line 206
    .line 207
    const-string v2, "Billing Override Service unavailable on device."

    .line 208
    .line 209
    invoke-static {v0, v2}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    const-string v0, "Billing Override Service unavailable on device."

    .line 213
    .line 214
    const/4 v2, 0x2

    .line 215
    invoke-static {v2, v0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-virtual {p0, v1, v0, v6}, Lcom/android/billingclient/api/zzce;->s(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 220
    .line 221
    .line 222
    monitor-exit p0

    .line 223
    :goto_1
    invoke-super {p0, p1}, Lcom/android/billingclient/api/BillingClientImpl;->startConnection(Lcom/android/billingclient/api/BillingClientStateListener;)V

    .line 224
    .line 225
    .line 226
    return-void

    .line 227
    :goto_2
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 228
    throw p1
.end method

.method public final t(ILׅ/bo;Ljava/lang/Runnable;)V
    .locals 7

    .line 1
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/zzce;->r(I)Lׅ/zj2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v2, p0, Lcom/android/billingclient/api/zzce;->r:Ljava/util/concurrent/ScheduledExecutorService;

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iput-object v2, p0, Lcom/android/billingclient/api/zzce;->r:Ljava/util/concurrent/ScheduledExecutorService;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_2

    .line 21
    :cond_0
    :goto_0
    iget-object v2, p0, Lcom/android/billingclient/api/zzce;->r:Ljava/util/concurrent/ScheduledExecutorService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    new-instance v3, Lׅ/gk2;

    .line 32
    .line 33
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v0, v3, Lׅ/gk2;->Р:Lׅ/zj2;

    .line 37
    .line 38
    new-instance v4, Lׅ/ig2;

    .line 39
    .line 40
    invoke-direct {v4}, Lׅ/ig2;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v3, v4, Lׅ/ig2;->A:Ljava/lang/Object;

    .line 44
    .line 45
    const-wide/16 v5, 0x6f54

    .line 46
    .line 47
    invoke-interface {v2, v4, v5, v6, v1}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iput-object v1, v3, Lׅ/gk2;->P:Ljava/util/concurrent/ScheduledFuture;

    .line 52
    .line 53
    sget-object v1, Lׅ/vj2;->B:Lׅ/vj2;

    .line 54
    .line 55
    invoke-interface {v0, v4, v1}, Lׅ/zj2;->В(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 56
    .line 57
    .line 58
    move-object v0, v3

    .line 59
    :goto_1
    new-instance v1, Lcom/android/billingclient/api/zzca;

    .line 60
    .line 61
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/android/billingclient/api/zzca;-><init>(Lcom/android/billingclient/api/zzce;ILׅ/bo;Ljava/lang/Runnable;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    new-instance p2, Lׅ/xj2;

    .line 69
    .line 70
    const/4 p3, 0x0

    .line 71
    invoke-direct {p2, v0, p3, v1}, Lׅ/xj2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v0, p2, p1}, Lׅ/zj2;->В(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    throw p1
.end method

.method public final declared-synchronized zzat()Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/android/billingclient/api/zzce;->m:I

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/android/billingclient/api/zzce;->n:Lׅ/kg2;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/android/billingclient/api/zzce;->q:Lcom/android/billingclient/api/zzcc;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    monitor-exit p0

    .line 21
    const/4 v0, 0x0

    .line 22
    return v0

    .line 23
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw v0
.end method
