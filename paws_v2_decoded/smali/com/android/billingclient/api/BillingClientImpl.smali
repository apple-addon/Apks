.class Lcom/android/billingclient/api/BillingClientImpl;
.super Lcom/android/billingclient/api/BillingClient;
.source "_"


# instance fields
.field public final A:Ljava/lang/String;

.field public volatile B:I

.field public C:Z

.field public H:Z

.field public K:Z

.field public O:Z

.field public P:Z

.field public final X:Landroid/content/Context;

.field public a:Z

.field public b:Z

.field public c:Z

.field public d:Z

.field public final e:Lcom/android/billingclient/api/PendingPurchasesParams;

.field public final f:Z

.field public final g:Z

.field public volatile h:Lcom/android/billingclient/api/BillingClientStateListener;

.field public i:Ljava/util/concurrent/ExecutorService;

.field public final j:Ljava/lang/Long;

.field public final k:Lׅ/iy1;

.field public o:Z

.field public p:Z

.field public final x:Lcom/android/billingclient/api/zzcl;

.field public volatile y:Lׅ/of2;

.field public final А:Ljava/lang/String;

.field public final В:Ljava/lang/Object;

.field public К:Z

.field public Н:I

.field public О:Z

.field public Р:Z

.field public С:Z

.field public volatile Х:Lcom/android/billingclient/api/zzs;

.field public о:Z

.field public р:Z

.field public с:Z

.field public volatile у:Lcom/android/billingclient/api/zzbf;

.field public final х:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/android/billingclient/api/BillingClient$Builder;)V
    .locals 5

    .line 38
    invoke-direct {p0}, Lcom/android/billingclient/api/BillingClient;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    iput v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    new-instance v1, Ljava/util/Random;

    .line 39
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 40
    sget-object v3, Lׅ/bh2;->В:Lׅ/iy1;

    .line 41
    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->k:Lׅ/iy1;

    const-string v3, "8.0.0"

    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 42
    invoke-static {}, Lcom/android/billingclient/api/BillingClientImpl;->g()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 43
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 44
    invoke-static {}, Lׅ/no2;->С()Lׅ/mo2;

    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lׅ/rl2;->А()V

    .line 46
    iget-object v4, p1, Lׅ/rl2;->A:Lׅ/tl2;

    .line 47
    check-cast v4, Lׅ/no2;

    invoke-static {v4}, Lׅ/no2;->o(Lׅ/no2;)V

    if-eqz v3, :cond_0

    .line 48
    invoke-virtual {p1}, Lׅ/rl2;->А()V

    iget-object v4, p1, Lׅ/rl2;->A:Lׅ/tl2;

    .line 49
    check-cast v4, Lׅ/no2;

    invoke-static {v4, v3}, Lׅ/no2;->C(Lׅ/no2;Ljava/lang/String;)V

    .line 50
    :cond_0
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 51
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    .line 52
    invoke-virtual {p1}, Lׅ/rl2;->А()V

    iget-object v4, p1, Lׅ/rl2;->A:Lׅ/tl2;

    .line 53
    check-cast v4, Lׅ/no2;

    invoke-static {v4, v3}, Lׅ/no2;->O(Lׅ/no2;Ljava/lang/String;)V

    .line 54
    invoke-virtual {p1}, Lׅ/rl2;->А()V

    iget-object v3, p1, Lׅ/rl2;->A:Lׅ/tl2;

    .line 55
    check-cast v3, Lׅ/no2;

    invoke-static {v3, v1, v2}, Lׅ/no2;->р(Lׅ/no2;J)V

    .line 56
    iget-boolean v1, p2, Lcom/android/billingclient/api/BillingClient$Builder;->X:Z

    .line 57
    invoke-virtual {p1}, Lׅ/rl2;->А()V

    iget-object v2, p1, Lׅ/rl2;->A:Lׅ/tl2;

    .line 58
    check-cast v2, Lׅ/no2;

    invoke-static {v2, v1}, Lׅ/no2;->о(Lׅ/no2;Z)V

    .line 59
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 60
    invoke-virtual {p1}, Lׅ/rl2;->А()V

    iget-object v2, p1, Lׅ/rl2;->A:Lׅ/tl2;

    .line 61
    check-cast v2, Lׅ/no2;

    invoke-static {v2, v1}, Lׅ/no2;->H(Lׅ/no2;I)V

    .line 62
    invoke-virtual {p1}, Lׅ/mo2;->A()V

    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 63
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 64
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 65
    invoke-virtual {v1, v2, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    iget v0, v0, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 66
    invoke-virtual {p1}, Lׅ/rl2;->А()V

    iget-object v1, p1, Lׅ/rl2;->A:Lׅ/tl2;

    .line 67
    check-cast v1, Lׅ/no2;

    invoke-static {v1, v0}, Lׅ/no2;->Р(Lׅ/no2;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 68
    const-string v1, "BillingClient"

    const-string v2, "Error getting app version code."

    invoke-static {v1, v2, v0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 69
    :goto_0
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 70
    invoke-virtual {p1}, Lׅ/rl2;->В()Lׅ/tl2;

    move-result-object p1

    check-cast p1, Lׅ/no2;

    new-instance v1, Lcom/android/billingclient/api/zzcl;

    .line 71
    invoke-direct {v1, v0, p1}, Lcom/android/billingclient/api/zzcl;-><init>(Landroid/content/Context;Lׅ/no2;)V

    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    iget-object p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 72
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    iget-boolean p1, p2, Lcom/android/billingclient/api/BillingClient$Builder;->X:Z

    iput-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->f:Z

    return-void
.end method

.method public constructor <init>(Lcom/android/billingclient/api/PendingPurchasesParams;Landroid/content/Context;Lcom/android/billingclient/api/BillingClient$Builder;)V
    .locals 6

    .line 73
    const-string v0, "BillingClient"

    invoke-direct {p0}, Lcom/android/billingclient/api/BillingClient;-><init>()V

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    const/4 v1, 0x0

    iput v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    new-instance v2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    iput v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    new-instance v2, Ljava/util/Random;

    .line 74
    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    invoke-virtual {v2}, Ljava/util/Random;->nextLong()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    iput-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 75
    sget-object v4, Lׅ/bh2;->В:Lׅ/iy1;

    .line 76
    iput-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->k:Lׅ/iy1;

    const-string v4, "8.0.0"

    iput-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 77
    invoke-static {}, Lcom/android/billingclient/api/BillingClientImpl;->g()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 78
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    iput-object p2, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 79
    invoke-static {}, Lׅ/no2;->С()Lׅ/mo2;

    move-result-object p2

    .line 80
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    .line 81
    iget-object v5, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 82
    check-cast v5, Lׅ/no2;

    invoke-static {v5}, Lׅ/no2;->o(Lׅ/no2;)V

    if-eqz v4, :cond_0

    .line 83
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v5, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 84
    check-cast v5, Lׅ/no2;

    invoke-static {v5, v4}, Lׅ/no2;->C(Lׅ/no2;Ljava/lang/String;)V

    .line 85
    :cond_0
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 86
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    .line 87
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v5, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 88
    check-cast v5, Lׅ/no2;

    invoke-static {v5, v4}, Lׅ/no2;->O(Lׅ/no2;Ljava/lang/String;)V

    .line 89
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v4, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 90
    check-cast v4, Lׅ/no2;

    invoke-static {v4, v2, v3}, Lׅ/no2;->р(Lׅ/no2;J)V

    .line 91
    iget-boolean v2, p3, Lcom/android/billingclient/api/BillingClient$Builder;->X:Z

    .line 92
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v3, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 93
    check-cast v3, Lׅ/no2;

    invoke-static {v3, v2}, Lׅ/no2;->о(Lׅ/no2;Z)V

    .line 94
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 95
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v3, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 96
    check-cast v3, Lׅ/no2;

    invoke-static {v3, v2}, Lׅ/no2;->H(Lׅ/no2;I)V

    .line 97
    invoke-virtual {p2}, Lׅ/mo2;->A()V

    :try_start_0
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 98
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 99
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    .line 100
    invoke-virtual {v2, v3, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v1

    iget v1, v1, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 101
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v2, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 102
    check-cast v2, Lׅ/no2;

    invoke-static {v2, v1}, Lׅ/no2;->Р(Lׅ/no2;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    .line 103
    const-string v2, "Error getting app version code."

    invoke-static {v0, v2, v1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 104
    :goto_0
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 105
    invoke-virtual {p2}, Lׅ/rl2;->В()Lׅ/tl2;

    move-result-object p2

    check-cast p2, Lׅ/no2;

    new-instance v2, Lcom/android/billingclient/api/zzcl;

    .line 106
    invoke-direct {v2, v1, p2}, Lcom/android/billingclient/api/zzcl;-><init>(Landroid/content/Context;Lׅ/no2;)V

    iput-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 107
    const-string p2, "Billing client should have a valid listener but the provided is null."

    invoke-static {v0, p2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p2, Lcom/android/billingclient/api/zzs;

    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    const/4 v2, 0x0

    .line 108
    invoke-direct {p2, v0, v2, v2, v1}, Lcom/android/billingclient/api/zzs;-><init>(Landroid/content/Context;Lcom/android/billingclient/api/PurchasesUpdatedListener;Lcom/android/billingclient/api/UserChoiceBillingListener;Lcom/android/billingclient/api/zzcl;)V

    iput-object p2, p0, Lcom/android/billingclient/api/BillingClientImpl;->Х:Lcom/android/billingclient/api/zzs;

    iput-object p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->e:Lcom/android/billingclient/api/PendingPurchasesParams;

    iget-object p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 109
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    iget-boolean p1, p3, Lcom/android/billingclient/api/BillingClient$Builder;->X:Z

    iput-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->f:Z

    return-void
.end method

.method public constructor <init>(Lcom/android/billingclient/api/PendingPurchasesParams;Landroid/content/Context;Lcom/android/billingclient/api/PurchasesUpdatedListener;Lcom/android/billingclient/api/BillingClient$Builder;)V
    .locals 6

    .line 110
    invoke-direct {p0}, Lcom/android/billingclient/api/BillingClient;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    iput v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    new-instance v1, Ljava/util/Random;

    .line 111
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 112
    sget-object v3, Lׅ/bh2;->В:Lׅ/iy1;

    .line 113
    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->k:Lׅ/iy1;

    const-string v3, "8.0.0"

    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 114
    invoke-static {}, Lcom/android/billingclient/api/BillingClientImpl;->g()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 115
    const-string v4, "BillingClient"

    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    iput-object p2, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 116
    invoke-static {}, Lׅ/no2;->С()Lׅ/mo2;

    move-result-object p2

    .line 117
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    .line 118
    iget-object v5, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 119
    check-cast v5, Lׅ/no2;

    invoke-static {v5}, Lׅ/no2;->o(Lׅ/no2;)V

    if-eqz v3, :cond_0

    .line 120
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v5, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 121
    check-cast v5, Lׅ/no2;

    invoke-static {v5, v3}, Lׅ/no2;->C(Lׅ/no2;Ljava/lang/String;)V

    .line 122
    :cond_0
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 123
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    .line 124
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v5, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 125
    check-cast v5, Lׅ/no2;

    invoke-static {v5, v3}, Lׅ/no2;->O(Lׅ/no2;Ljava/lang/String;)V

    .line 126
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v3, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 127
    check-cast v3, Lׅ/no2;

    invoke-static {v3, v1, v2}, Lׅ/no2;->р(Lׅ/no2;J)V

    .line 128
    iget-boolean v1, p4, Lcom/android/billingclient/api/BillingClient$Builder;->X:Z

    .line 129
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v2, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 130
    check-cast v2, Lׅ/no2;

    invoke-static {v2, v1}, Lׅ/no2;->о(Lׅ/no2;Z)V

    .line 131
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 132
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v2, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 133
    check-cast v2, Lׅ/no2;

    invoke-static {v2, v1}, Lׅ/no2;->H(Lׅ/no2;I)V

    .line 134
    invoke-virtual {p2}, Lׅ/mo2;->A()V

    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 135
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 136
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 137
    invoke-virtual {v1, v2, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v1

    iget v1, v1, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 138
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v2, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 139
    check-cast v2, Lׅ/no2;

    invoke-static {v2, v1}, Lׅ/no2;->Р(Lׅ/no2;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    .line 140
    const-string v2, "Error getting app version code."

    invoke-static {v4, v2, v1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 141
    :goto_0
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 142
    invoke-virtual {p2}, Lׅ/rl2;->В()Lׅ/tl2;

    move-result-object p2

    check-cast p2, Lׅ/no2;

    new-instance v2, Lcom/android/billingclient/api/zzcl;

    .line 143
    invoke-direct {v2, v1, p2}, Lcom/android/billingclient/api/zzcl;-><init>(Landroid/content/Context;Lׅ/no2;)V

    iput-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    if-nez p3, :cond_1

    .line 144
    const-string p2, "Billing client should have a valid listener but the provided is null."

    invoke-static {v4, p2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    new-instance p2, Lcom/android/billingclient/api/zzs;

    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    const/4 v3, 0x0

    .line 145
    invoke-direct {p2, v1, p3, v3, v2}, Lcom/android/billingclient/api/zzs;-><init>(Landroid/content/Context;Lcom/android/billingclient/api/PurchasesUpdatedListener;Lcom/android/billingclient/api/UserChoiceBillingListener;Lcom/android/billingclient/api/zzcl;)V

    iput-object p2, p0, Lcom/android/billingclient/api/BillingClientImpl;->Х:Lcom/android/billingclient/api/zzs;

    iput-object p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->e:Lcom/android/billingclient/api/PendingPurchasesParams;

    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->g:Z

    iget-object p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 146
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 147
    iget-boolean p1, p4, Lcom/android/billingclient/api/BillingClient$Builder;->X:Z

    iput-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->f:Z

    return-void
.end method

.method public constructor <init>(Lcom/android/billingclient/api/PendingPurchasesParams;Landroid/content/Context;Lcom/android/billingclient/api/PurchasesUpdatedListener;Lcom/android/billingclient/api/UserChoiceBillingListener;Lcom/android/billingclient/api/BillingClient$Builder;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/android/billingclient/api/BillingClient;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    iput v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    new-instance v1, Ljava/util/Random;

    .line 2
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 3
    sget-object v3, Lׅ/bh2;->В:Lׅ/iy1;

    .line 4
    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->k:Lׅ/iy1;

    const-string v3, "8.0.0"

    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 5
    invoke-static {}, Lcom/android/billingclient/api/BillingClientImpl;->g()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 6
    const-string v4, "BillingClient"

    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    iput-object p2, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 7
    invoke-static {}, Lׅ/no2;->С()Lׅ/mo2;

    move-result-object p2

    .line 8
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    .line 9
    iget-object v5, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 10
    check-cast v5, Lׅ/no2;

    invoke-static {v5}, Lׅ/no2;->o(Lׅ/no2;)V

    if-eqz v3, :cond_0

    .line 11
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v5, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 12
    check-cast v5, Lׅ/no2;

    invoke-static {v5, v3}, Lׅ/no2;->C(Lׅ/no2;Ljava/lang/String;)V

    .line 13
    :cond_0
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 14
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    .line 15
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v5, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 16
    check-cast v5, Lׅ/no2;

    invoke-static {v5, v3}, Lׅ/no2;->O(Lׅ/no2;Ljava/lang/String;)V

    .line 17
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v3, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 18
    check-cast v3, Lׅ/no2;

    invoke-static {v3, v1, v2}, Lׅ/no2;->р(Lׅ/no2;J)V

    .line 19
    iget-boolean v1, p5, Lcom/android/billingclient/api/BillingClient$Builder;->X:Z

    .line 20
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v2, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 21
    check-cast v2, Lׅ/no2;

    invoke-static {v2, v1}, Lׅ/no2;->о(Lׅ/no2;Z)V

    .line 22
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v2, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 24
    check-cast v2, Lׅ/no2;

    invoke-static {v2, v1}, Lׅ/no2;->H(Lׅ/no2;I)V

    .line 25
    invoke-virtual {p2}, Lׅ/mo2;->A()V

    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 26
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 27
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 28
    invoke-virtual {v1, v2, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v1

    iget v1, v1, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 29
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    iget-object v2, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 30
    check-cast v2, Lׅ/no2;

    invoke-static {v2, v1}, Lׅ/no2;->Р(Lׅ/no2;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    .line 31
    const-string v2, "Error getting app version code."

    invoke-static {v4, v2, v1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 32
    :goto_0
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 33
    invoke-virtual {p2}, Lׅ/rl2;->В()Lׅ/tl2;

    move-result-object p2

    check-cast p2, Lׅ/no2;

    new-instance v2, Lcom/android/billingclient/api/zzcl;

    .line 34
    invoke-direct {v2, v1, p2}, Lcom/android/billingclient/api/zzcl;-><init>(Landroid/content/Context;Lׅ/no2;)V

    iput-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    if-nez p3, :cond_1

    .line 35
    const-string p2, "Billing client should have a valid listener but the provided is null."

    invoke-static {v4, p2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    new-instance p2, Lcom/android/billingclient/api/zzs;

    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 36
    invoke-direct {p2, v1, p3, p4, v2}, Lcom/android/billingclient/api/zzs;-><init>(Landroid/content/Context;Lcom/android/billingclient/api/PurchasesUpdatedListener;Lcom/android/billingclient/api/UserChoiceBillingListener;Lcom/android/billingclient/api/zzcl;)V

    iput-object p2, p0, Lcom/android/billingclient/api/BillingClientImpl;->Х:Lcom/android/billingclient/api/zzs;

    iput-object p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->e:Lcom/android/billingclient/api/PendingPurchasesParams;

    if-eqz p4, :cond_2

    const/4 v0, 0x1

    :cond_2
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->g:Z

    .line 37
    iget-boolean p1, p5, Lcom/android/billingclient/api/BillingClient$Builder;->X:Z

    iput-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->f:Z

    return-void
.end method

.method public static B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;
    .locals 2

    .line 1
    :try_start_0
    invoke-interface {p5, p0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    long-to-double p1, p1

    .line 6
    new-instance p5, Lcom/android/billingclient/api/zzaj;

    .line 7
    .line 8
    invoke-direct {p5, p0, p3}, Lcom/android/billingclient/api/zzaj;-><init>(Ljava/util/concurrent/Future;Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    const-wide v0, 0x3fee666666666666L    # 0.95

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    mul-double p1, p1, v0

    .line 17
    .line 18
    double-to-long p1, p1

    .line 19
    invoke-virtual {p4, p5, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :catch_0
    move-exception p0

    .line 24
    const-string p1, "BillingClient"

    .line 25
    .line 26
    const-string p2, "Async task throws exception!"

    .line 27
    .line 28
    invoke-static {p1, p2, p0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    return-object p0
.end method

.method public static bridge synthetic C(Lcom/android/billingclient/api/BillingClientImpl;I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 2
    .line 3
    const/16 v0, 0x1a

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-lt p1, v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->d:Z

    .line 13
    .line 14
    const/16 v0, 0x18

    .line 15
    .line 16
    if-lt p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_1
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->b:Z

    .line 22
    .line 23
    const/16 v0, 0x17

    .line 24
    .line 25
    if-lt p1, v0, :cond_2

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    const/4 v0, 0x0

    .line 30
    :goto_2
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->a:Z

    .line 31
    .line 32
    const/16 v0, 0x16

    .line 33
    .line 34
    if-lt p1, v0, :cond_3

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    const/4 v0, 0x0

    .line 39
    :goto_3
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->с:Z

    .line 40
    .line 41
    const/16 v0, 0x15

    .line 42
    .line 43
    if-lt p1, v0, :cond_4

    .line 44
    .line 45
    const/4 v0, 0x1

    .line 46
    goto :goto_4

    .line 47
    :cond_4
    const/4 v0, 0x0

    .line 48
    :goto_4
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->c:Z

    .line 49
    .line 50
    const/16 v0, 0x14

    .line 51
    .line 52
    if-lt p1, v0, :cond_5

    .line 53
    .line 54
    const/4 v0, 0x1

    .line 55
    goto :goto_5

    .line 56
    :cond_5
    const/4 v0, 0x0

    .line 57
    :goto_5
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->С:Z

    .line 58
    .line 59
    const/16 v0, 0x13

    .line 60
    .line 61
    if-lt p1, v0, :cond_6

    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    goto :goto_6

    .line 65
    :cond_6
    const/4 v0, 0x0

    .line 66
    :goto_6
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->C:Z

    .line 67
    .line 68
    const/16 v0, 0x12

    .line 69
    .line 70
    if-lt p1, v0, :cond_7

    .line 71
    .line 72
    const/4 v0, 0x1

    .line 73
    goto :goto_7

    .line 74
    :cond_7
    const/4 v0, 0x0

    .line 75
    :goto_7
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->o:Z

    .line 76
    .line 77
    const/16 v0, 0x11

    .line 78
    .line 79
    if-lt p1, v0, :cond_8

    .line 80
    .line 81
    const/4 v0, 0x1

    .line 82
    goto :goto_8

    .line 83
    :cond_8
    const/4 v0, 0x0

    .line 84
    :goto_8
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->о:Z

    .line 85
    .line 86
    const/16 v0, 0x10

    .line 87
    .line 88
    if-lt p1, v0, :cond_9

    .line 89
    .line 90
    const/4 v0, 0x1

    .line 91
    goto :goto_9

    .line 92
    :cond_9
    const/4 v0, 0x0

    .line 93
    :goto_9
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->O:Z

    .line 94
    .line 95
    const/16 v0, 0xf

    .line 96
    .line 97
    if-lt p1, v0, :cond_a

    .line 98
    .line 99
    const/4 v0, 0x1

    .line 100
    goto :goto_a

    .line 101
    :cond_a
    const/4 v0, 0x0

    .line 102
    :goto_a
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->О:Z

    .line 103
    .line 104
    const/16 v0, 0xe

    .line 105
    .line 106
    if-lt p1, v0, :cond_b

    .line 107
    .line 108
    const/4 v0, 0x1

    .line 109
    goto :goto_b

    .line 110
    :cond_b
    const/4 v0, 0x0

    .line 111
    :goto_b
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->p:Z

    .line 112
    .line 113
    const/16 v0, 0xc

    .line 114
    .line 115
    if-lt p1, v0, :cond_c

    .line 116
    .line 117
    const/4 v0, 0x1

    .line 118
    goto :goto_c

    .line 119
    :cond_c
    const/4 v0, 0x0

    .line 120
    :goto_c
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->р:Z

    .line 121
    .line 122
    const/16 v0, 0x9

    .line 123
    .line 124
    if-lt p1, v0, :cond_d

    .line 125
    .line 126
    const/4 v0, 0x1

    .line 127
    goto :goto_d

    .line 128
    :cond_d
    const/4 v0, 0x0

    .line 129
    :goto_d
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->P:Z

    .line 130
    .line 131
    const/16 v0, 0x8

    .line 132
    .line 133
    if-lt p1, v0, :cond_e

    .line 134
    .line 135
    const/4 v0, 0x1

    .line 136
    goto :goto_e

    .line 137
    :cond_e
    const/4 v0, 0x0

    .line 138
    :goto_e
    iput-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->Р:Z

    .line 139
    .line 140
    const/4 v0, 0x6

    .line 141
    if-lt p1, v0, :cond_f

    .line 142
    .line 143
    const/4 v1, 0x1

    .line 144
    :cond_f
    iput-boolean v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->H:Z

    .line 145
    .line 146
    return-void
.end method

.method public static bridge synthetic c(Lcom/android/billingclient/api/BillingClientImpl;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget p0, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne p0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    monitor-exit v0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw p0
.end method

.method public static g()Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "com.android.billingclient.ktx.BuildConfig"

    .line 3
    .line 4
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "VERSION_NAME"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    return-object v1

    .line 21
    :catch_0
    return-object v0
.end method

.method public static zzA(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;)Ljava/lang/Void;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->о()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    sget-object v1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 12
    .line 13
    sget-object v2, Lׅ/ho2;->X:Lׅ/ho2;

    .line 14
    .line 15
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->x(Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :catch_0
    move-exception v1

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    iget-boolean v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->b:Z

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    const-string v1, "BillingClient"

    .line 28
    .line 29
    const-string v2, "Current client doesn\'t support launching external offer flow."

    .line 30
    .line 31
    invoke-static {v1, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sget-object v1, Lcom/android/billingclient/api/zzcj;->a:Lcom/android/billingclient/api/BillingResult;

    .line 35
    .line 36
    sget-object v2, Lׅ/ho2;->l1:Lׅ/ho2;

    .line 37
    .line 38
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->x(Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_1
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 46
    .line 47
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    if-nez v2, :cond_2

    .line 49
    .line 50
    :try_start_2
    sget-object v1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 51
    .line 52
    sget-object v2, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 53
    .line 54
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->x(Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_2
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 69
    .line 70
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide v5

    .line 74
    sget v7, Lׅ/zi2;->В:I

    .line 75
    .line 76
    new-instance v7, Landroid/os/Bundle;

    .line 77
    .line 78
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-static {v7, v3, v4, v5, v6}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V

    .line 82
    .line 83
    .line 84
    new-instance v3, Lcom/android/billingclient/api/zzbm;

    .line 85
    .line 86
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 87
    .line 88
    iget v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 89
    .line 90
    invoke-direct {v3, p1, v4, v5}, Lcom/android/billingclient/api/zzbm;-><init>(Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;Lcom/android/billingclient/api/zzcl;I)V

    .line 91
    .line 92
    .line 93
    check-cast v2, Lׅ/gf2;

    .line 94
    .line 95
    invoke-virtual {v2, v1, v7, v3}, Lׅ/gf2;->D0(Ljava/lang/String;Landroid/os/Bundle;Lׅ/df2;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 96
    .line 97
    .line 98
    return-object v0

    .line 99
    :catchall_0
    move-exception v2

    .line 100
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    :try_start_4
    throw v2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 102
    :goto_0
    sget-object v2, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 103
    .line 104
    sget-object v3, Lׅ/ho2;->x0:Lׅ/ho2;

    .line 105
    .line 106
    invoke-virtual {p0, p1, v2, v3, v1}, Lcom/android/billingclient/api/BillingClientImpl;->x(Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :goto_1
    sget-object v2, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 111
    .line 112
    sget-object v3, Lׅ/ho2;->x0:Lׅ/ho2;

    .line 113
    .line 114
    invoke-virtual {p0, p1, v2, v3, v1}, Lcom/android/billingclient/api/BillingClientImpl;->x(Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 115
    .line 116
    .line 117
    :goto_2
    return-object v0
.end method

.method public static zzB(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Void;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 9
    .line 10
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    :try_start_2
    sget-object p2, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 14
    .line 15
    sget-object p3, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/android/billingclient/api/BillingClientImpl;->y(Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :catch_0
    move-exception p2

    .line 22
    goto :goto_0

    .line 23
    :catch_1
    move-exception p2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 36
    .line 37
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 38
    .line 39
    .line 40
    move-result-wide v5

    .line 41
    sget v7, Lׅ/zi2;->В:I

    .line 42
    .line 43
    new-instance v7, Landroid/os/Bundle;

    .line 44
    .line 45
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-static {v7, v3, v4, v5, v6}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V

    .line 49
    .line 50
    .line 51
    new-instance v3, Lcom/android/billingclient/api/zzbk;

    .line 52
    .line 53
    new-instance v4, Ljava/lang/ref/WeakReference;

    .line 54
    .line 55
    invoke-direct {v4, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-direct {v3, v4, p3}, Lcom/android/billingclient/api/zzbk;-><init>(Ljava/lang/ref/WeakReference;Landroid/os/ResultReceiver;)V

    .line 59
    .line 60
    .line 61
    check-cast v2, Lׅ/gf2;

    .line 62
    .line 63
    invoke-virtual {v2, v1, v7, v3}, Lׅ/gf2;->B0(Ljava/lang/String;Landroid/os/Bundle;Lׅ/je2;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 64
    .line 65
    .line 66
    return-object v0

    .line 67
    :catchall_0
    move-exception p2

    .line 68
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 69
    :try_start_4
    throw p2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 70
    :goto_0
    sget-object p3, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 71
    .line 72
    sget-object v1, Lׅ/ho2;->E0:Lׅ/ho2;

    .line 73
    .line 74
    invoke-virtual {p0, p1, p3, v1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->y(Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :goto_1
    sget-object p3, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 79
    .line 80
    sget-object v1, Lׅ/ho2;->E0:Lׅ/ho2;

    .line 81
    .line 82
    invoke-virtual {p0, p1, p3, v1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->y(Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 83
    .line 84
    .line 85
    :goto_2
    return-object v0
.end method

.method public static synthetic zzC(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;Ljava/lang/String;)Ljava/lang/Void;
    .locals 9

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->о()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 12
    .line 13
    sget-object v1, Lׅ/ho2;->X:Lׅ/ho2;

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0, v1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->X(Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 16
    .line 17
    .line 18
    return-object p2

    .line 19
    :catch_0
    move-exception v0

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->с:Z

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    const-string v0, "BillingClient"

    .line 28
    .line 29
    const-string v1, "Current client doesn\'t support external offer."

    .line 30
    .line 31
    invoke-static {v0, v1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sget-object v0, Lcom/android/billingclient/api/zzcj;->O:Lcom/android/billingclient/api/BillingResult;

    .line 35
    .line 36
    sget-object v1, Lׅ/ho2;->z0:Lׅ/ho2;

    .line 37
    .line 38
    invoke-virtual {p0, p1, v0, v1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->X(Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 39
    .line 40
    .line 41
    return-object p2

    .line 42
    :cond_1
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 46
    .line 47
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    :try_start_2
    sget-object v0, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 51
    .line 52
    sget-object v1, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 53
    .line 54
    invoke-virtual {p0, p1, v0, v1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->X(Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 55
    .line 56
    .line 57
    return-object p2

    .line 58
    :cond_2
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 65
    .line 66
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 71
    .line 72
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    const/4 v4, 0x0

    .line 77
    invoke-virtual {v2, v3, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    iget-wide v2, v2, Landroid/content/pm/PackageInfo;->firstInstallTime:J

    .line 82
    .line 83
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v6, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 88
    .line 89
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 90
    .line 91
    .line 92
    move-result-wide v6

    .line 93
    sget v8, Lׅ/zi2;->В:I

    .line 94
    .line 95
    new-instance v8, Landroid/os/Bundle;

    .line 96
    .line 97
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-static {v8, v4, v5, v6, v7}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V

    .line 101
    .line 102
    .line 103
    const-string v4, "appInstallTimeMillis"

    .line 104
    .line 105
    invoke-virtual {v8, v4, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 106
    .line 107
    .line 108
    new-instance v2, Lcom/android/billingclient/api/zzbh;

    .line 109
    .line 110
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 111
    .line 112
    iget v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 113
    .line 114
    invoke-direct {v2, p1, v3, v4}, Lcom/android/billingclient/api/zzbh;-><init>(Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;Lcom/android/billingclient/api/zzcl;I)V

    .line 115
    .line 116
    .line 117
    check-cast v1, Lׅ/gf2;

    .line 118
    .line 119
    invoke-virtual {v1, v0, v8, v2}, Lׅ/gf2;->y0(Ljava/lang/String;Landroid/os/Bundle;Lׅ/hw2;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 120
    .line 121
    .line 122
    return-object p2

    .line 123
    :catchall_0
    move-exception v1

    .line 124
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 125
    :try_start_4
    throw v1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 126
    :goto_0
    sget-object v1, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 127
    .line 128
    sget-object v2, Lׅ/ho2;->A0:Lׅ/ho2;

    .line 129
    .line 130
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->X(Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :goto_1
    sget-object v1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 135
    .line 136
    sget-object v2, Lׅ/ho2;->A0:Lׅ/ho2;

    .line 137
    .line 138
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->X(Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 139
    .line 140
    .line 141
    :goto_2
    return-object p2
.end method

.method public static zzD(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;)Ljava/lang/Void;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->о()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    sget-object v1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 12
    .line 13
    sget-object v2, Lׅ/ho2;->X:Lׅ/ho2;

    .line 14
    .line 15
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->Х(Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :catch_0
    move-exception v1

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    iget-boolean v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->c:Z

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    const-string v1, "BillingClient"

    .line 28
    .line 29
    const-string v2, "Current client doesn\'t support alternative billing only."

    .line 30
    .line 31
    invoke-static {v1, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sget-object v1, Lcom/android/billingclient/api/zzcj;->e:Lcom/android/billingclient/api/BillingResult;

    .line 35
    .line 36
    sget-object v2, Lׅ/ho2;->i0:Lׅ/ho2;

    .line 37
    .line 38
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->Х(Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_1
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 46
    .line 47
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    if-nez v2, :cond_2

    .line 49
    .line 50
    :try_start_2
    sget-object v1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 51
    .line 52
    sget-object v2, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 53
    .line 54
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->Х(Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_2
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 69
    .line 70
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide v5

    .line 74
    sget v7, Lׅ/zi2;->В:I

    .line 75
    .line 76
    new-instance v7, Landroid/os/Bundle;

    .line 77
    .line 78
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-static {v7, v3, v4, v5, v6}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V

    .line 82
    .line 83
    .line 84
    new-instance v3, Lcom/android/billingclient/api/zzbg;

    .line 85
    .line 86
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 87
    .line 88
    iget v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 89
    .line 90
    invoke-direct {v3, p1, v4, v5}, Lcom/android/billingclient/api/zzbg;-><init>(Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;Lcom/android/billingclient/api/zzcl;I)V

    .line 91
    .line 92
    .line 93
    check-cast v2, Lׅ/gf2;

    .line 94
    .line 95
    invoke-virtual {v2, v1, v7, v3}, Lׅ/gf2;->x0(Ljava/lang/String;Landroid/os/Bundle;Lׅ/gv2;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 96
    .line 97
    .line 98
    return-object v0

    .line 99
    :catchall_0
    move-exception v2

    .line 100
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    :try_start_4
    throw v2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 102
    :goto_0
    sget-object v2, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 103
    .line 104
    sget-object v3, Lׅ/ho2;->m0:Lׅ/ho2;

    .line 105
    .line 106
    invoke-virtual {p0, p1, v2, v3, v1}, Lcom/android/billingclient/api/BillingClientImpl;->Х(Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :goto_1
    sget-object v2, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 111
    .line 112
    sget-object v3, Lׅ/ho2;->m0:Lׅ/ho2;

    .line 113
    .line 114
    invoke-virtual {p0, p1, v2, v3, v1}, Lcom/android/billingclient/api/BillingClientImpl;->Х(Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 115
    .line 116
    .line 117
    :goto_2
    return-object v0
.end method

.method public static zzE(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;)Ljava/lang/Void;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->о()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    sget-object v1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 12
    .line 13
    sget-object v2, Lׅ/ho2;->X:Lׅ/ho2;

    .line 14
    .line 15
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->A(Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :catch_0
    move-exception v1

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    iget-boolean v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->c:Z

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    const-string v1, "BillingClient"

    .line 28
    .line 29
    const-string v2, "Current client doesn\'t support alternative billing only."

    .line 30
    .line 31
    invoke-static {v1, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sget-object v1, Lcom/android/billingclient/api/zzcj;->e:Lcom/android/billingclient/api/BillingResult;

    .line 35
    .line 36
    sget-object v2, Lׅ/ho2;->i0:Lׅ/ho2;

    .line 37
    .line 38
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->A(Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_1
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 46
    .line 47
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    if-nez v2, :cond_2

    .line 49
    .line 50
    :try_start_2
    sget-object v1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 51
    .line 52
    sget-object v2, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 53
    .line 54
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->A(Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_2
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 69
    .line 70
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide v5

    .line 74
    sget v7, Lׅ/zi2;->В:I

    .line 75
    .line 76
    new-instance v7, Landroid/os/Bundle;

    .line 77
    .line 78
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-static {v7, v3, v4, v5, v6}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V

    .line 82
    .line 83
    .line 84
    new-instance v3, Lcom/android/billingclient/api/zzbl;

    .line 85
    .line 86
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 87
    .line 88
    iget v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 89
    .line 90
    invoke-direct {v3, p1, v4, v5}, Lcom/android/billingclient/api/zzbl;-><init>(Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;Lcom/android/billingclient/api/zzcl;I)V

    .line 91
    .line 92
    .line 93
    check-cast v2, Lׅ/gf2;

    .line 94
    .line 95
    invoke-virtual {v2, v1, v7, v3}, Lׅ/gf2;->C0(Ljava/lang/String;Landroid/os/Bundle;Lׅ/se2;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 96
    .line 97
    .line 98
    return-object v0

    .line 99
    :catchall_0
    move-exception v2

    .line 100
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    :try_start_4
    throw v2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 102
    :goto_0
    sget-object v2, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 103
    .line 104
    sget-object v3, Lׅ/ho2;->l0:Lׅ/ho2;

    .line 105
    .line 106
    invoke-virtual {p0, p1, v2, v3, v1}, Lcom/android/billingclient/api/BillingClientImpl;->A(Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :goto_1
    sget-object v2, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 111
    .line 112
    sget-object v3, Lׅ/ho2;->l0:Lׅ/ho2;

    .line 113
    .line 114
    invoke-virtual {p0, p1, v2, v3, v1}, Lcom/android/billingclient/api/BillingClientImpl;->A(Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 115
    .line 116
    .line 117
    :goto_2
    return-object v0
.end method

.method public static synthetic zzH(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ConsumeResponseListener;Lcom/android/billingclient/api/ConsumeParams;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    sget-object v2, Lׅ/ho2;->g:Lׅ/ho2;

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0, v2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/android/billingclient/api/ConsumeParams;->getPurchaseToken()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p1, v0, p0}, Lcom/android/billingclient/api/ConsumeResponseListener;->onConsumeResponse(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static zzI(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/PurchasesResponseListener;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    sget-object v2, Lׅ/ho2;->g:Lׅ/ho2;

    .line 6
    .line 7
    invoke-virtual {p0, v1, v0, v2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lׅ/mi2;->A:Lׅ/gi2;

    .line 11
    .line 12
    sget-object p0, Lׅ/aj2;->y:Lׅ/aj2;

    .line 13
    .line 14
    invoke-interface {p1, v0, p0}, Lcom/android/billingclient/api/PurchasesResponseListener;->onQueryPurchasesResponse(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic zzJ(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/BillingConfigResponseListener;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    const/16 v1, 0xd

    .line 4
    .line 5
    sget-object v2, Lׅ/ho2;->g:Lׅ/ho2;

    .line 6
    .line 7
    invoke-virtual {p0, v1, v0, v2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    invoke-interface {p1, v0, p0}, Lcom/android/billingclient/api/BillingConfigResponseListener;->onBillingConfigResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/BillingConfig;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic zzK(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    sget-object v1, Lׅ/ho2;->g:Lׅ/ho2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/BillingClientImpl;->A(Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic zzL(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    sget-object v2, Lׅ/ho2;->g:Lׅ/ho2;

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0, v2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic zzM(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    sget-object v1, Lׅ/ho2;->g:Lׅ/ho2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/BillingClientImpl;->x(Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static zzN(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ProductDetailsResponseListener;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    sget-object v2, Lׅ/ho2;->g:Lׅ/ho2;

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0, v2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 7
    .line 8
    .line 9
    new-instance p0, Lcom/android/billingclient/api/QueryProductDetailsResult;

    .line 10
    .line 11
    sget-object v1, Lׅ/mi2;->A:Lׅ/gi2;

    .line 12
    .line 13
    sget-object v1, Lׅ/aj2;->y:Lׅ/aj2;

    .line 14
    .line 15
    invoke-direct {p0, v1, v1}, Lcom/android/billingclient/api/QueryProductDetailsResult;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v0, p0}, Lcom/android/billingclient/api/ProductDetailsResponseListener;->onProductDetailsResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/QueryProductDetailsResult;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static synthetic zzO(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    sget-object v1, Lׅ/ho2;->g:Lׅ/ho2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/BillingClientImpl;->К(Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static zzP(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/BillingResult;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->Х:Lcom/android/billingclient/api/zzs;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/android/billingclient/api/zzs;->B:Lcom/android/billingclient/api/PurchasesUpdatedListener;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/android/billingclient/api/BillingClientImpl;->Х:Lcom/android/billingclient/api/zzs;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/android/billingclient/api/zzs;->B:Lcom/android/billingclient/api/PurchasesUpdatedListener;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-interface {p0, p1, v0}, Lcom/android/billingclient/api/PurchasesUpdatedListener;->onPurchasesUpdated(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const-string p0, "BillingClient"

    .line 17
    .line 18
    const-string p1, "No valid listener is set in BroadcastManager"

    .line 19
    .line 20
    invoke-static {p0, p1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static synthetic zzQ(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    sget-object v1, Lׅ/ho2;->g:Lׅ/ho2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/BillingClientImpl;->y(Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic zzR(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    sget-object v1, Lׅ/ho2;->g:Lׅ/ho2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/BillingClientImpl;->X(Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic zzS(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2
    .line 3
    sget-object v1, Lׅ/ho2;->g:Lׅ/ho2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/BillingClientImpl;->Х(Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static zzd(Lcom/android/billingclient/api/BillingClientImpl;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 8
    .line 9
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    :try_start_2
    sget-object p0, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 13
    .line 14
    sget-object p1, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 15
    .line 16
    invoke-static {p0, p1}, Lׅ/zi2;->А(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;)Landroid/os/Bundle;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    iget-object p0, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast v1, Lׅ/gf2;

    .line 28
    .line 29
    invoke-virtual {v1, p0, p1, p2}, Lׅ/gf2;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 30
    .line 31
    .line 32
    move-result-object p0
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 33
    return-object p0

    .line 34
    :catchall_0
    move-exception p0

    .line 35
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 36
    :try_start_4
    throw p0
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 37
    :catch_0
    move-exception p0

    .line 38
    sget-object p1, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 39
    .line 40
    invoke-static {p0}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    sget-object p2, Lׅ/ho2;->K:Lׅ/ho2;

    .line 45
    .line 46
    invoke-static {p1, p2}, Lׅ/zi2;->А(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;)Landroid/os/Bundle;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p0, :cond_1

    .line 51
    .line 52
    const-string p2, "ADDITIONAL_LOG_DETAILS"

    .line 53
    .line 54
    invoke-virtual {p1, p2, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catch_1
    move-exception p0

    .line 59
    sget-object p1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 60
    .line 61
    invoke-static {p0}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    sget-object p2, Lׅ/ho2;->K:Lׅ/ho2;

    .line 66
    .line 67
    invoke-static {p1, p2}, Lׅ/zi2;->А(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;)Landroid/os/Bundle;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-eqz p0, :cond_1

    .line 72
    .line 73
    const-string p2, "ADDITIONAL_LOG_DETAILS"

    .line 74
    .line 75
    invoke-virtual {p1, p2, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    :goto_0
    return-object p1
.end method

.method public static zze(Lcom/android/billingclient/api/BillingClientImpl;ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/BillingFlowParams;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object p4, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter p4
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    :try_start_1
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 8
    .line 9
    monitor-exit p4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    :try_start_2
    sget-object p0, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 13
    .line 14
    sget-object p1, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 15
    .line 16
    invoke-static {p0, p1}, Lׅ/zi2;->А(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;)Landroid/os/Bundle;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    iget-object p0, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    move-object v1, v0

    .line 28
    check-cast v1, Lׅ/gf2;

    .line 29
    .line 30
    move v2, p1

    .line 31
    move-object v4, p2

    .line 32
    move-object v5, p3

    .line 33
    move-object v6, p5

    .line 34
    invoke-virtual/range {v1 .. v6}, Lׅ/gf2;->t0(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 35
    .line 36
    .line 37
    move-result-object p0
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 38
    return-object p0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    move-object p0, v0

    .line 41
    :try_start_3
    monitor-exit p4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 42
    :try_start_4
    throw p0
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 43
    :catch_0
    move-exception v0

    .line 44
    move-object p0, v0

    .line 45
    sget-object p1, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 46
    .line 47
    invoke-static {p0}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    sget-object p2, Lׅ/ho2;->K:Lׅ/ho2;

    .line 52
    .line 53
    invoke-static {p1, p2}, Lׅ/zi2;->А(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;)Landroid/os/Bundle;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p0, :cond_1

    .line 58
    .line 59
    const-string p2, "ADDITIONAL_LOG_DETAILS"

    .line 60
    .line 61
    invoke-virtual {p1, p2, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catch_1
    move-exception v0

    .line 66
    move-object p0, v0

    .line 67
    sget-object p1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 68
    .line 69
    invoke-static {p0}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    sget-object p2, Lׅ/ho2;->K:Lׅ/ho2;

    .line 74
    .line 75
    invoke-static {p1, p2}, Lׅ/zi2;->А(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;)Landroid/os/Bundle;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-eqz p0, :cond_1

    .line 80
    .line 81
    const-string p2, "ADDITIONAL_LOG_DETAILS"

    .line 82
    .line 83
    invoke-virtual {p1, p2, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    :cond_1
    :goto_0
    return-object p1
.end method

.method public static synthetic zzq(Lcom/android/billingclient/api/BillingClientImpl;ILׅ/cq2;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzbc;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/android/billingclient/api/zzbc;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lׅ/cq2;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Lcom/android/billingclient/api/BillingClientImpl;->p(Lcom/android/billingclient/api/BillingClientStateListener;I)V

    .line 7
    .line 8
    .line 9
    const-string p0, "reconnectIfNeeded"

    .line 10
    .line 11
    return-object p0
.end method

.method public static zzr(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ConsumeResponseListener;Lcom/android/billingclient/api/ConsumeParams;)Ljava/lang/Object;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->о()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lׅ/ho2;->X:Lׅ/ho2;

    .line 8
    .line 9
    sget-object v1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {p0, v2, v1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/android/billingclient/api/ConsumeParams;->getPurchaseToken()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p1, v1, p0}, Lcom/android/billingclient/api/ConsumeResponseListener;->onConsumeResponse(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_6

    .line 23
    .line 24
    :cond_0
    const-string v0, "Error consuming purchase with token. Response code: "

    .line 25
    .line 26
    const-string v1, "Consuming purchase with token: "

    .line 27
    .line 28
    invoke-virtual {p2}, Lcom/android/billingclient/api/ConsumeParams;->getPurchaseToken()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    :try_start_0
    const-string p2, "BillingClient"

    .line 33
    .line 34
    new-instance v2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-static {p2, v1}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 50
    .line 51
    monitor-enter p2
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 52
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 53
    .line 54
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    if-nez v1, :cond_1

    .line 56
    .line 57
    :try_start_2
    sget-object v5, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 58
    .line 59
    sget-object v6, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 60
    .line 61
    const-string v7, "Service has been reset to null."
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 62
    .line 63
    const/4 v8, 0x0

    .line 64
    move-object v2, p0

    .line 65
    move-object v3, p1

    .line 66
    :try_start_3
    invoke-virtual/range {v2 .. v8}, Lcom/android/billingclient/api/BillingClientImpl;->х(Lcom/android/billingclient/api/ConsumeResponseListener;Ljava/lang/String;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_6

    .line 70
    .line 71
    :catch_0
    move-exception v0

    .line 72
    :goto_0
    move-object p0, v0

    .line 73
    move-object v8, p0

    .line 74
    goto/16 :goto_4

    .line 75
    .line 76
    :catch_1
    move-exception v0

    .line 77
    :goto_1
    move-object p0, v0

    .line 78
    move-object v8, p0

    .line 79
    goto/16 :goto_5

    .line 80
    .line 81
    :catch_2
    move-exception v0

    .line 82
    move-object v2, p0

    .line 83
    move-object v3, p1

    .line 84
    goto :goto_0

    .line 85
    :catch_3
    move-exception v0

    .line 86
    move-object v2, p0

    .line 87
    move-object v3, p1

    .line 88
    goto :goto_1

    .line 89
    :cond_1
    move-object v2, p0

    .line 90
    move-object v3, p1

    .line 91
    iget-boolean p0, v2, Lcom/android/billingclient/api/BillingClientImpl;->P:Z

    .line 92
    .line 93
    if-eqz p0, :cond_3

    .line 94
    .line 95
    iget-object p0, v2, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 96
    .line 97
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    iget-boolean p1, v2, Lcom/android/billingclient/api/BillingClientImpl;->P:Z

    .line 102
    .line 103
    iget-object p2, v2, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 104
    .line 105
    iget-object v5, v2, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v6, v2, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 108
    .line 109
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 110
    .line 111
    .line 112
    move-result-wide v6

    .line 113
    new-instance v8, Landroid/os/Bundle;

    .line 114
    .line 115
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 116
    .line 117
    .line 118
    if-eqz p1, :cond_2

    .line 119
    .line 120
    invoke-static {v8, p2, v5, v6, v7}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V
    :try_end_3
    .catch Landroid/os/DeadObjectException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 121
    .line 122
    .line 123
    :cond_2
    :try_start_4
    check-cast v1, Lׅ/gf2;

    .line 124
    .line 125
    invoke-virtual {v1, p0, v4, v8}, Lׅ/gf2;->r0(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 126
    .line 127
    .line 128
    move-result-object p0
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 129
    :try_start_5
    const-string p1, "RESPONSE_CODE"

    .line 130
    .line 131
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    const-string p2, "BillingClient"

    .line 136
    .line 137
    invoke-static {p2, p0}, Lׅ/zi2;->Х(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    goto :goto_2

    .line 142
    :catch_4
    move-exception v0

    .line 143
    goto :goto_0

    .line 144
    :catch_5
    move-exception v0

    .line 145
    goto :goto_1

    .line 146
    :cond_3
    iget-object p0, v2, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 147
    .line 148
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p0
    :try_end_5
    .catch Landroid/os/DeadObjectException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 152
    :try_start_6
    check-cast v1, Lׅ/gf2;

    .line 153
    .line 154
    invoke-virtual {v1}, Lׅ/kc2;->l0()Landroid/os/Parcel;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    const/4 p2, 0x3

    .line 159
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, v4}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    const/4 p0, 0x5

    .line 169
    invoke-virtual {v1, p0, p1}, Lׅ/kc2;->m0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    invoke-virtual {p0}, Landroid/os/Parcel;->recycle()V
    :try_end_6
    .catch Landroid/os/DeadObjectException; {:try_start_6 .. :try_end_6} :catch_5
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_4

    .line 178
    .line 179
    .line 180
    :try_start_7
    const-string p0, ""

    .line 181
    .line 182
    :goto_2
    invoke-static {p1, p0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    if-nez p1, :cond_4

    .line 187
    .line 188
    const-string p0, "BillingClient"

    .line 189
    .line 190
    const-string p1, "Successfully consumed purchase."

    .line 191
    .line 192
    invoke-static {p0, p1}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-interface {v3, v5, v4}, Lcom/android/billingclient/api/ConsumeResponseListener;->onConsumeResponse(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    goto :goto_6

    .line 199
    :cond_4
    sget-object v6, Lׅ/ho2;->f:Lׅ/ho2;

    .line 200
    .line 201
    new-instance p0, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    const/4 v8, 0x0

    .line 214
    invoke-virtual/range {v2 .. v8}, Lcom/android/billingclient/api/BillingClientImpl;->х(Lcom/android/billingclient/api/ConsumeResponseListener;Ljava/lang/String;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)V
    :try_end_7
    .catch Landroid/os/DeadObjectException; {:try_start_7 .. :try_end_7} :catch_1
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    .line 215
    .line 216
    .line 217
    goto :goto_6

    .line 218
    :catchall_0
    move-exception v0

    .line 219
    move-object v2, p0

    .line 220
    move-object v3, p1

    .line 221
    :goto_3
    move-object p0, v0

    .line 222
    :try_start_8
    monitor-exit p2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 223
    :try_start_9
    throw p0
    :try_end_9
    .catch Landroid/os/DeadObjectException; {:try_start_9 .. :try_end_9} :catch_1
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0

    .line 224
    :catchall_1
    move-exception v0

    .line 225
    goto :goto_3

    .line 226
    :goto_4
    sget-object v5, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 227
    .line 228
    sget-object v6, Lׅ/ho2;->l:Lׅ/ho2;

    .line 229
    .line 230
    const-string v7, "Error consuming purchase!"

    .line 231
    .line 232
    invoke-virtual/range {v2 .. v8}, Lcom/android/billingclient/api/BillingClientImpl;->х(Lcom/android/billingclient/api/ConsumeResponseListener;Ljava/lang/String;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 233
    .line 234
    .line 235
    goto :goto_6

    .line 236
    :goto_5
    sget-object v5, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 237
    .line 238
    sget-object v6, Lׅ/ho2;->l:Lׅ/ho2;

    .line 239
    .line 240
    const-string v7, "Error consuming purchase!"

    .line 241
    .line 242
    invoke-virtual/range {v2 .. v8}, Lcom/android/billingclient/api/BillingClientImpl;->х(Lcom/android/billingclient/api/ConsumeResponseListener;Ljava/lang/String;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 243
    .line 244
    .line 245
    :goto_6
    const/4 p0, 0x0

    .line 246
    return-object p0
.end method

.method public static zzs(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ProductDetailsResponseListener;Lcom/android/billingclient/api/QueryProductDetailsParams;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->о()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x7

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lׅ/ho2;->X:Lׅ/ho2;

    .line 14
    .line 15
    sget-object v5, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 16
    .line 17
    invoke-virtual {v1, v4, v5, v0}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lcom/android/billingclient/api/QueryProductDetailsResult;

    .line 21
    .line 22
    sget-object v1, Lׅ/mi2;->A:Lׅ/gi2;

    .line 23
    .line 24
    sget-object v1, Lׅ/aj2;->y:Lׅ/aj2;

    .line 25
    .line 26
    invoke-direct {v0, v1, v1}, Lcom/android/billingclient/api/QueryProductDetailsResult;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v2, v5, v0}, Lcom/android/billingclient/api/ProductDetailsResponseListener;->onProductDetailsResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/QueryProductDetailsResult;)V

    .line 30
    .line 31
    .line 32
    return-object v3

    .line 33
    :cond_0
    iget-boolean v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->о:Z

    .line 34
    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    const-string v0, "BillingClient"

    .line 38
    .line 39
    const-string v5, "Querying product details is not supported."

    .line 40
    .line 41
    invoke-static {v0, v5}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sget-object v0, Lׅ/ho2;->b:Lׅ/ho2;

    .line 45
    .line 46
    sget-object v5, Lcom/android/billingclient/api/zzcj;->p:Lcom/android/billingclient/api/BillingResult;

    .line 47
    .line 48
    invoke-virtual {v1, v4, v5, v0}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 49
    .line 50
    .line 51
    new-instance v0, Lcom/android/billingclient/api/QueryProductDetailsResult;

    .line 52
    .line 53
    sget-object v1, Lׅ/mi2;->A:Lׅ/gi2;

    .line 54
    .line 55
    sget-object v1, Lׅ/aj2;->y:Lׅ/aj2;

    .line 56
    .line 57
    invoke-direct {v0, v1, v1}, Lcom/android/billingclient/api/QueryProductDetailsResult;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v2, v5, v0}, Lcom/android/billingclient/api/ProductDetailsResponseListener;->onProductDetailsResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/QueryProductDetailsResult;)V

    .line 61
    .line 62
    .line 63
    return-object v3

    .line 64
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 67
    .line 68
    .line 69
    new-instance v4, Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/QueryProductDetailsParams;->zzb()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/QueryProductDetailsParams;->zza()Lׅ/mi2;

    .line 79
    .line 80
    .line 81
    move-result-object v11

    .line 82
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 83
    .line 84
    .line 85
    move-result v12

    .line 86
    const/4 v5, 0x0

    .line 87
    :goto_0
    if-ge v5, v12, :cond_10

    .line 88
    .line 89
    add-int/lit8 v14, v5, 0x14

    .line 90
    .line 91
    if-le v14, v12, :cond_2

    .line 92
    .line 93
    move v6, v12

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    move v6, v14

    .line 96
    :goto_1
    new-instance v7, Ljava/util/ArrayList;

    .line 97
    .line 98
    invoke-interface {v11, v5, v6}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    invoke-direct {v7, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 103
    .line 104
    .line 105
    new-instance v5, Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    const/4 v9, 0x0

    .line 115
    :goto_2
    if-ge v9, v6, :cond_3

    .line 116
    .line 117
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v10

    .line 121
    check-cast v10, Lcom/android/billingclient/api/QueryProductDetailsParams$Product;

    .line 122
    .line 123
    invoke-virtual {v10}, Lcom/android/billingclient/api/QueryProductDetailsParams$Product;->zza()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    add-int/lit8 v9, v9, 0x1

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_3
    new-instance v9, Landroid/os/Bundle;

    .line 134
    .line 135
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 136
    .line 137
    .line 138
    const-string v6, "ITEM_ID_LIST"

    .line 139
    .line 140
    invoke-virtual {v9, v6, v5}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 141
    .line 142
    .line 143
    iget-object v15, v1, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 144
    .line 145
    const-string v5, "playBillingLibraryVersion"

    .line 146
    .line 147
    invoke-virtual {v9, v5, v15}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :try_start_0
    iget-object v5, v1, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 151
    .line 152
    monitor-enter v5
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 153
    :try_start_1
    iget-object v6, v1, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 154
    .line 155
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 156
    if-nez v6, :cond_4

    .line 157
    .line 158
    :try_start_2
    sget-object v0, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 159
    .line 160
    sget-object v4, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 161
    .line 162
    const-string v5, "Service has been reset to null."

    .line 163
    .line 164
    invoke-virtual {v1, v0, v4, v5, v3}, Lcom/android/billingclient/api/BillingClientImpl;->a(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzbo;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    goto/16 :goto_d

    .line 169
    .line 170
    :catch_0
    move-exception v0

    .line 171
    goto/16 :goto_b

    .line 172
    .line 173
    :catch_1
    move-exception v0

    .line 174
    goto/16 :goto_c

    .line 175
    .line 176
    :cond_4
    iget-boolean v5, v1, Lcom/android/billingclient/api/BillingClientImpl;->C:Z

    .line 177
    .line 178
    const/4 v10, 0x1

    .line 179
    if-eqz v5, :cond_5

    .line 180
    .line 181
    iget-object v5, v1, Lcom/android/billingclient/api/BillingClientImpl;->e:Lcom/android/billingclient/api/PendingPurchasesParams;

    .line 182
    .line 183
    iget-boolean v5, v5, Lcom/android/billingclient/api/PendingPurchasesParams;->В:Z

    .line 184
    .line 185
    if-eqz v5, :cond_5

    .line 186
    .line 187
    const/4 v5, 0x1

    .line 188
    goto :goto_3

    .line 189
    :cond_5
    const/4 v5, 0x0

    .line 190
    :goto_3
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->f()V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->f()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->f()V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->f()V

    .line 200
    .line 201
    .line 202
    new-instance v13, Lׅ/x41;

    .line 203
    .line 204
    invoke-direct {v13, v5}, Lׅ/x41;-><init>(Z)V

    .line 205
    .line 206
    .line 207
    iget-boolean v5, v1, Lcom/android/billingclient/api/BillingClientImpl;->С:Z

    .line 208
    .line 209
    if-eq v10, v5, :cond_6

    .line 210
    .line 211
    const/16 v5, 0x11

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_6
    const/16 v5, 0x14

    .line 215
    .line 216
    :goto_4
    iget-object v10, v1, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 217
    .line 218
    invoke-virtual {v10}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v10

    .line 222
    iget-object v3, v1, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 223
    .line 224
    move-object/from16 v16, v3

    .line 225
    .line 226
    iget-object v3, v1, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 227
    .line 228
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 229
    .line 230
    .line 231
    move-result-wide v19

    .line 232
    move-object/from16 v17, v7

    .line 233
    .line 234
    move-object/from16 v18, v13

    .line 235
    .line 236
    invoke-static/range {v15 .. v20}, Lׅ/zi2;->A(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Lׅ/x41;J)Landroid/os/Bundle;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    move-object/from16 v13, v17

    .line 241
    .line 242
    check-cast v6, Lׅ/gf2;

    .line 243
    .line 244
    move-object v7, v6

    .line 245
    move v6, v5

    .line 246
    move-object v5, v7

    .line 247
    move-object v7, v10

    .line 248
    move-object v10, v3

    .line 249
    invoke-virtual/range {v5 .. v10}, Lׅ/gf2;->w0(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 250
    .line 251
    .line 252
    move-result-object v3
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 253
    if-nez v3, :cond_7

    .line 254
    .line 255
    sget-object v0, Lcom/android/billingclient/api/zzcj;->b:Lcom/android/billingclient/api/BillingResult;

    .line 256
    .line 257
    sget-object v3, Lׅ/ho2;->I:Lׅ/ho2;

    .line 258
    .line 259
    const-string v4, "queryProductDetailsAsync got empty product details response."

    .line 260
    .line 261
    const/4 v5, 0x0

    .line 262
    invoke-virtual {v1, v0, v3, v4, v5}, Lcom/android/billingclient/api/BillingClientImpl;->a(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzbo;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    goto/16 :goto_d

    .line 267
    .line 268
    :cond_7
    const-string v5, "DETAILS_LIST"

    .line 269
    .line 270
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 271
    .line 272
    .line 273
    move-result v5

    .line 274
    const/4 v6, 0x6

    .line 275
    if-nez v5, :cond_9

    .line 276
    .line 277
    const-string v0, "BillingClient"

    .line 278
    .line 279
    invoke-static {v0, v3}, Lׅ/zi2;->В(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    const-string v4, "BillingClient"

    .line 284
    .line 285
    invoke-static {v4, v3}, Lׅ/zi2;->Х(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    if-eqz v0, :cond_8

    .line 290
    .line 291
    invoke-static {v0, v3}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    sget-object v4, Lׅ/ho2;->f:Lׅ/ho2;

    .line 296
    .line 297
    const-string v5, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "

    .line 298
    .line 299
    invoke-static {v0, v5}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    const/4 v5, 0x0

    .line 304
    invoke-virtual {v1, v3, v4, v0, v5}, Lcom/android/billingclient/api/BillingClientImpl;->a(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzbo;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    goto/16 :goto_d

    .line 309
    .line 310
    :cond_8
    const/4 v5, 0x0

    .line 311
    invoke-static {v6, v3}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    sget-object v3, Lׅ/ho2;->J:Lׅ/ho2;

    .line 316
    .line 317
    const-string v4, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync."

    .line 318
    .line 319
    invoke-virtual {v1, v0, v3, v4, v5}, Lcom/android/billingclient/api/BillingClientImpl;->a(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzbo;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    goto/16 :goto_d

    .line 324
    .line 325
    :cond_9
    const/4 v5, 0x0

    .line 326
    const-string v7, "DETAILS_LIST"

    .line 327
    .line 328
    invoke-virtual {v3, v7}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 329
    .line 330
    .line 331
    move-result-object v7

    .line 332
    if-nez v7, :cond_a

    .line 333
    .line 334
    sget-object v0, Lcom/android/billingclient/api/zzcj;->b:Lcom/android/billingclient/api/BillingResult;

    .line 335
    .line 336
    sget-object v3, Lׅ/ho2;->L:Lׅ/ho2;

    .line 337
    .line 338
    const-string v4, "queryProductDetailsAsync got null response list"

    .line 339
    .line 340
    invoke-virtual {v1, v0, v3, v4, v5}, Lcom/android/billingclient/api/BillingClientImpl;->a(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzbo;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    goto/16 :goto_d

    .line 345
    .line 346
    :cond_a
    new-instance v5, Ljava/util/ArrayList;

    .line 347
    .line 348
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 349
    .line 350
    .line 351
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 352
    .line 353
    .line 354
    move-result v9

    .line 355
    const/4 v10, 0x0

    .line 356
    :goto_5
    if-ge v10, v9, :cond_b

    .line 357
    .line 358
    invoke-interface {v7, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v15

    .line 362
    check-cast v15, Ljava/lang/String;

    .line 363
    .line 364
    :try_start_3
    new-instance v6, Lcom/android/billingclient/api/ProductDetails;

    .line 365
    .line 366
    invoke-direct {v6, v15}, Lcom/android/billingclient/api/ProductDetails;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 367
    .line 368
    .line 369
    invoke-virtual {v6}, Lcom/android/billingclient/api/ProductDetails;->toString()Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v15

    .line 373
    move-object/from16 v17, v7

    .line 374
    .line 375
    const-string v7, "Got product details: "

    .line 376
    .line 377
    invoke-virtual {v7, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v7

    .line 381
    const-string v15, "BillingClient"

    .line 382
    .line 383
    invoke-static {v15, v7}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    add-int/lit8 v10, v10, 0x1

    .line 390
    .line 391
    move-object/from16 v7, v17

    .line 392
    .line 393
    const/4 v6, 0x6

    .line 394
    goto :goto_5

    .line 395
    :catch_2
    move-exception v0

    .line 396
    const-string v3, "Error trying to decode SkuDetails."

    .line 397
    .line 398
    const/4 v4, 0x6

    .line 399
    invoke-static {v4, v3}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 400
    .line 401
    .line 402
    move-result-object v3

    .line 403
    sget-object v4, Lׅ/ho2;->M:Lׅ/ho2;

    .line 404
    .line 405
    const-string v5, "Got a JSON exception trying to decode ProductDetails. \n Exception: "

    .line 406
    .line 407
    invoke-virtual {v1, v3, v4, v5, v0}, Lcom/android/billingclient/api/BillingClientImpl;->a(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzbo;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    goto/16 :goto_d

    .line 412
    .line 413
    :cond_b
    const-string v6, "UNFETCHED_PRODUCT_LIST"

    .line 414
    .line 415
    invoke-virtual {v3, v6}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 416
    .line 417
    .line 418
    move-result-object v3

    .line 419
    new-instance v6, Ljava/util/ArrayList;

    .line 420
    .line 421
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 422
    .line 423
    .line 424
    :try_start_4
    new-instance v6, Ljava/util/ArrayList;

    .line 425
    .line 426
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 427
    .line 428
    .line 429
    if-eqz v3, :cond_c

    .line 430
    .line 431
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 432
    .line 433
    .line 434
    move-result v7

    .line 435
    const/4 v9, 0x0

    .line 436
    :goto_6
    if-ge v9, v7, :cond_f

    .line 437
    .line 438
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v10

    .line 442
    add-int/lit8 v9, v9, 0x1

    .line 443
    .line 444
    check-cast v10, Ljava/lang/String;

    .line 445
    .line 446
    new-instance v13, Lcom/android/billingclient/api/UnfetchedProduct;

    .line 447
    .line 448
    invoke-direct {v13, v10}, Lcom/android/billingclient/api/UnfetchedProduct;-><init>(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    const-string v10, "BillingClient"

    .line 452
    .line 453
    invoke-virtual {v13}, Lcom/android/billingclient/api/UnfetchedProduct;->toString()Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v15

    .line 457
    move-object/from16 v17, v3

    .line 458
    .line 459
    const-string v3, "Got unfetchedProduct: "

    .line 460
    .line 461
    invoke-virtual {v3, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v3

    .line 465
    invoke-static {v10, v3}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v6, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    move-object/from16 v3, v17

    .line 472
    .line 473
    goto :goto_6

    .line 474
    :catch_3
    move-exception v0

    .line 475
    goto/16 :goto_a

    .line 476
    .line 477
    :cond_c
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 478
    .line 479
    .line 480
    move-result v3

    .line 481
    const/4 v7, 0x0

    .line 482
    :goto_7
    if-ge v7, v3, :cond_f

    .line 483
    .line 484
    invoke-virtual {v13, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v9

    .line 488
    add-int/lit8 v7, v7, 0x1

    .line 489
    .line 490
    check-cast v9, Lcom/android/billingclient/api/QueryProductDetailsParams$Product;

    .line 491
    .line 492
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 493
    .line 494
    .line 495
    move-result v10

    .line 496
    const/4 v15, 0x0

    .line 497
    :goto_8
    if-ge v15, v10, :cond_e

    .line 498
    .line 499
    invoke-virtual {v5, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v17

    .line 503
    add-int/lit8 v15, v15, 0x1

    .line 504
    .line 505
    check-cast v17, Lcom/android/billingclient/api/ProductDetails;

    .line 506
    .line 507
    move/from16 v18, v3

    .line 508
    .line 509
    invoke-virtual {v9}, Lcom/android/billingclient/api/QueryProductDetailsParams$Product;->zza()Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v3

    .line 513
    move/from16 v19, v7

    .line 514
    .line 515
    invoke-virtual/range {v17 .. v17}, Lcom/android/billingclient/api/ProductDetails;->getProductId()Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v7

    .line 519
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 520
    .line 521
    .line 522
    move-result v3

    .line 523
    if-eqz v3, :cond_d

    .line 524
    .line 525
    invoke-virtual {v9}, Lcom/android/billingclient/api/QueryProductDetailsParams$Product;->zzb()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v3

    .line 529
    invoke-virtual/range {v17 .. v17}, Lcom/android/billingclient/api/ProductDetails;->getProductType()Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v7

    .line 533
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result v3

    .line 537
    if-eqz v3, :cond_d

    .line 538
    .line 539
    :goto_9
    move/from16 v3, v18

    .line 540
    .line 541
    move/from16 v7, v19

    .line 542
    .line 543
    goto :goto_7

    .line 544
    :cond_d
    move/from16 v3, v18

    .line 545
    .line 546
    move/from16 v7, v19

    .line 547
    .line 548
    goto :goto_8

    .line 549
    :cond_e
    move/from16 v18, v3

    .line 550
    .line 551
    move/from16 v19, v7

    .line 552
    .line 553
    new-instance v3, Lorg/json/JSONObject;

    .line 554
    .line 555
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 556
    .line 557
    .line 558
    const-string v7, "productId"

    .line 559
    .line 560
    invoke-virtual {v9}, Lcom/android/billingclient/api/QueryProductDetailsParams$Product;->zza()Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v10

    .line 564
    invoke-virtual {v3, v7, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 565
    .line 566
    .line 567
    move-result-object v3

    .line 568
    const-string v7, "type"

    .line 569
    .line 570
    invoke-virtual {v9}, Lcom/android/billingclient/api/QueryProductDetailsParams$Product;->zzb()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v9

    .line 574
    invoke-virtual {v3, v7, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 575
    .line 576
    .line 577
    move-result-object v3

    .line 578
    const-string v7, "statusCode"

    .line 579
    .line 580
    const/4 v9, 0x0

    .line 581
    invoke-virtual {v3, v7, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 582
    .line 583
    .line 584
    move-result-object v3

    .line 585
    new-instance v7, Lcom/android/billingclient/api/UnfetchedProduct;

    .line 586
    .line 587
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    move-result-object v3

    .line 591
    invoke-direct {v7, v3}, Lcom/android/billingclient/api/UnfetchedProduct;-><init>(Ljava/lang/String;)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_3

    .line 595
    .line 596
    .line 597
    goto :goto_9

    .line 598
    :cond_f
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 599
    .line 600
    .line 601
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 602
    .line 603
    .line 604
    move v5, v14

    .line 605
    const/4 v3, 0x0

    .line 606
    goto/16 :goto_0

    .line 607
    .line 608
    :goto_a
    const-string v3, "Error trying to decode SkuDetails."

    .line 609
    .line 610
    const/4 v4, 0x6

    .line 611
    invoke-static {v4, v3}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 612
    .line 613
    .line 614
    move-result-object v3

    .line 615
    sget-object v4, Lׅ/ho2;->M:Lׅ/ho2;

    .line 616
    .line 617
    const-string v5, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: "

    .line 618
    .line 619
    invoke-virtual {v1, v3, v4, v5, v0}, Lcom/android/billingclient/api/BillingClientImpl;->a(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzbo;

    .line 620
    .line 621
    .line 622
    move-result-object v0

    .line 623
    goto :goto_d

    .line 624
    :catchall_0
    move-exception v0

    .line 625
    :try_start_5
    monitor-exit v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 626
    :try_start_6
    throw v0
    :try_end_6
    .catch Landroid/os/DeadObjectException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 627
    :goto_b
    sget-object v3, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 628
    .line 629
    sget-object v4, Lׅ/ho2;->G:Lׅ/ho2;

    .line 630
    .line 631
    const-string v5, "queryProductDetailsAsync got a remote exception (try to reconnect)."

    .line 632
    .line 633
    invoke-virtual {v1, v3, v4, v5, v0}, Lcom/android/billingclient/api/BillingClientImpl;->a(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzbo;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    goto :goto_d

    .line 638
    :goto_c
    sget-object v3, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 639
    .line 640
    sget-object v4, Lׅ/ho2;->G:Lׅ/ho2;

    .line 641
    .line 642
    const-string v5, "queryProductDetailsAsync got a remote exception (try to reconnect)."

    .line 643
    .line 644
    invoke-virtual {v1, v3, v4, v5, v0}, Lcom/android/billingclient/api/BillingClientImpl;->a(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzbo;

    .line 645
    .line 646
    .line 647
    move-result-object v0

    .line 648
    goto :goto_d

    .line 649
    :cond_10
    const-string v1, ""

    .line 650
    .line 651
    new-instance v3, Lcom/android/billingclient/api/zzbo;

    .line 652
    .line 653
    const/4 v9, 0x0

    .line 654
    invoke-direct {v3, v9, v1, v0, v4}, Lcom/android/billingclient/api/zzbo;-><init>(ILjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 655
    .line 656
    .line 657
    move-object v0, v3

    .line 658
    :goto_d
    iget v1, v0, Lcom/android/billingclient/api/zzbo;->А:I

    .line 659
    .line 660
    iget-object v3, v0, Lcom/android/billingclient/api/zzbo;->A:Ljava/lang/String;

    .line 661
    .line 662
    invoke-static {v1, v3}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 663
    .line 664
    .line 665
    move-result-object v1

    .line 666
    new-instance v3, Lcom/android/billingclient/api/QueryProductDetailsResult;

    .line 667
    .line 668
    iget-object v4, v0, Lcom/android/billingclient/api/zzbo;->В:Ljava/util/ArrayList;

    .line 669
    .line 670
    iget-object v0, v0, Lcom/android/billingclient/api/zzbo;->B:Ljava/util/ArrayList;

    .line 671
    .line 672
    invoke-direct {v3, v4, v0}, Lcom/android/billingclient/api/QueryProductDetailsResult;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 673
    .line 674
    .line 675
    invoke-interface {v2, v1, v3}, Lcom/android/billingclient/api/ProductDetailsResponseListener;->onProductDetailsResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/QueryProductDetailsResult;)V

    .line 676
    .line 677
    .line 678
    const/16 v21, 0x0

    .line 679
    .line 680
    return-object v21
.end method

.method public static synthetic zzt(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;Lcom/android/billingclient/api/AcknowledgePurchaseParams;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->о()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x3

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    sget-object p2, Lׅ/ho2;->X:Lׅ/ho2;

    .line 13
    .line 14
    sget-object v1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 15
    .line 16
    invoke-virtual {p0, v2, v1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v1}, Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :catch_0
    move-exception p2

    .line 24
    goto/16 :goto_0

    .line 25
    .line 26
    :catch_1
    move-exception p2

    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :cond_0
    invoke-virtual {p2}, Lcom/android/billingclient/api/AcknowledgePurchaseParams;->getPurchaseToken()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    const-string p2, "BillingClient"

    .line 40
    .line 41
    const-string v1, "Please provide a valid purchase token."

    .line 42
    .line 43
    invoke-static {p2, v1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object p2, Lׅ/ho2;->i:Lׅ/ho2;

    .line 47
    .line 48
    sget-object v1, Lcom/android/billingclient/api/zzcj;->X:Lcom/android/billingclient/api/BillingResult;

    .line 49
    .line 50
    invoke-virtual {p0, v2, v1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p1, v1}, Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 54
    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_1
    iget-boolean v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->P:Z

    .line 58
    .line 59
    if-nez v1, :cond_2

    .line 60
    .line 61
    sget-object p2, Lׅ/ho2;->j:Lׅ/ho2;

    .line 62
    .line 63
    sget-object v1, Lcom/android/billingclient/api/zzcj;->В:Lcom/android/billingclient/api/BillingResult;

    .line 64
    .line 65
    invoke-virtual {p0, v2, v1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {p1, v1}, Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 69
    .line 70
    .line 71
    return-object v0

    .line 72
    :cond_2
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 73
    .line 74
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 76
    .line 77
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    if-nez v2, :cond_3

    .line 79
    .line 80
    :try_start_2
    sget-object p2, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 81
    .line 82
    sget-object v1, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 83
    .line 84
    invoke-virtual {p0, p1, p2, v1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->А(Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 85
    .line 86
    .line 87
    return-object v0

    .line 88
    :cond_3
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 89
    .line 90
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {p2}, Lcom/android/billingclient/api/AcknowledgePurchaseParams;->getPurchaseToken()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 99
    .line 100
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 101
    .line 102
    iget-object v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 103
    .line 104
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 105
    .line 106
    .line 107
    move-result-wide v5

    .line 108
    sget v7, Lׅ/zi2;->В:I

    .line 109
    .line 110
    new-instance v7, Landroid/os/Bundle;

    .line 111
    .line 112
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-static {v7, v3, v4, v5, v6}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V

    .line 116
    .line 117
    .line 118
    check-cast v2, Lׅ/gf2;

    .line 119
    .line 120
    invoke-virtual {v2, v1, p2, v7}, Lׅ/gf2;->q0(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 121
    .line 122
    .line 123
    move-result-object p0
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 124
    const-string p2, "BillingClient"

    .line 125
    .line 126
    invoke-static {p2, p0}, Lׅ/zi2;->В(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    const-string v1, "BillingClient"

    .line 131
    .line 132
    invoke-static {v1, p0}, Lׅ/zi2;->Х(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-static {p2, p0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-interface {p1, p0}, Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 141
    .line 142
    .line 143
    return-object v0

    .line 144
    :catchall_0
    move-exception p2

    .line 145
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 146
    :try_start_4
    throw p2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 147
    :goto_0
    sget-object v1, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 148
    .line 149
    sget-object v2, Lׅ/ho2;->k:Lׅ/ho2;

    .line 150
    .line 151
    invoke-virtual {p0, p1, v1, v2, p2}, Lcom/android/billingclient/api/BillingClientImpl;->А(Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :goto_1
    sget-object v1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 156
    .line 157
    sget-object v2, Lׅ/ho2;->k:Lׅ/ho2;

    .line 158
    .line 159
    invoke-virtual {p0, p1, v1, v2, p2}, Lcom/android/billingclient/api/BillingClientImpl;->А(Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 160
    .line 161
    .line 162
    :goto_2
    return-object v0
.end method

.method public static synthetic zzu(Lcom/android/billingclient/api/BillingClientImpl;Landroid/os/Bundle;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v2
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    :try_start_1
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 10
    .line 11
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    :try_start_2
    sget-object p1, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1, v1}, Lcom/android/billingclient/api/BillingClientImpl;->K(ILׅ/ho2;Ljava/lang/Exception;)V

    .line 17
    .line 18
    .line 19
    return-object v1

    .line 20
    :catch_0
    move-exception p1

    .line 21
    goto :goto_0

    .line 22
    :catch_1
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    new-instance v4, Lcom/android/billingclient/api/zzbn;

    .line 31
    .line 32
    new-instance v5, Ljava/lang/ref/WeakReference;

    .line 33
    .line 34
    invoke-direct {v5, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {v4, v5, p3}, Lcom/android/billingclient/api/zzbn;-><init>(Ljava/lang/ref/WeakReference;Landroid/os/ResultReceiver;)V

    .line 38
    .line 39
    .line 40
    check-cast v3, Lׅ/gf2;

    .line 41
    .line 42
    invoke-virtual {v3, v2, p1, v4}, Lׅ/gf2;->E0(Ljava/lang/String;Landroid/os/Bundle;Lׅ/sf2;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 43
    .line 44
    .line 45
    return-object v1

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 48
    :try_start_4
    throw p1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 49
    :goto_0
    const/4 p2, 0x6

    .line 50
    sget-object p3, Lׅ/ho2;->W0:Lׅ/ho2;

    .line 51
    .line 52
    invoke-virtual {p0, p2, p3, p1}, Lcom/android/billingclient/api/BillingClientImpl;->K(ILׅ/ho2;Ljava/lang/Exception;)V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :goto_1
    sget-object p2, Lׅ/ho2;->W0:Lׅ/ho2;

    .line 57
    .line 58
    invoke-virtual {p0, v0, p2, p1}, Lcom/android/billingclient/api/BillingClientImpl;->K(ILׅ/ho2;Ljava/lang/Exception;)V

    .line 59
    .line 60
    .line 61
    :goto_2
    return-object v1
.end method

.method public static synthetic zzv(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/BillingConfigResponseListener;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->о()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/16 v2, 0xd

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const-string v1, "BillingClient"

    .line 14
    .line 15
    const-string v3, "Service disconnected."

    .line 16
    .line 17
    invoke-static {v1, v3}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v1, Lׅ/ho2;->X:Lׅ/ho2;

    .line 21
    .line 22
    sget-object v3, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 23
    .line 24
    invoke-virtual {p0, v2, v3, v1}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p1, v3, v0}, Lcom/android/billingclient/api/BillingConfigResponseListener;->onBillingConfigResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/BillingConfig;)V

    .line 28
    .line 29
    .line 30
    return-object v0

    .line 31
    :catch_0
    move-exception v1

    .line 32
    goto :goto_0

    .line 33
    :catch_1
    move-exception v1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-boolean v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->o:Z

    .line 36
    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    const-string v1, "BillingClient"

    .line 40
    .line 41
    const-string v3, "Current client doesn\'t support get billing config."

    .line 42
    .line 43
    invoke-static {v1, v3}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object v1, Lׅ/ho2;->q:Lׅ/ho2;

    .line 47
    .line 48
    sget-object v3, Lcom/android/billingclient/api/zzcj;->c:Lcom/android/billingclient/api/BillingResult;

    .line 49
    .line 50
    invoke-virtual {p0, v2, v3, v1}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p1, v3, v0}, Lcom/android/billingclient/api/BillingConfigResponseListener;->onBillingConfigResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/BillingConfig;)V

    .line 54
    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_1
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 58
    .line 59
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 61
    .line 62
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    if-nez v2, :cond_2

    .line 64
    .line 65
    :try_start_2
    sget-object v1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 66
    .line 67
    sget-object v2, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 68
    .line 69
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/BillingClientImpl;->у(Lcom/android/billingclient/api/BillingConfigResponseListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 70
    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_2
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 74
    .line 75
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 84
    .line 85
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 86
    .line 87
    .line 88
    move-result-wide v5

    .line 89
    sget v7, Lׅ/zi2;->В:I

    .line 90
    .line 91
    new-instance v7, Landroid/os/Bundle;

    .line 92
    .line 93
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-static {v7, v3, v4, v5, v6}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V

    .line 97
    .line 98
    .line 99
    new-instance v3, Lcom/android/billingclient/api/zzbj;

    .line 100
    .line 101
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 102
    .line 103
    iget v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 104
    .line 105
    invoke-direct {v3, p1, v4, v5}, Lcom/android/billingclient/api/zzbj;-><init>(Lcom/android/billingclient/api/BillingConfigResponseListener;Lcom/android/billingclient/api/zzcl;I)V

    .line 106
    .line 107
    .line 108
    check-cast v2, Lׅ/gf2;

    .line 109
    .line 110
    invoke-virtual {v2, v1, v7, v3}, Lׅ/gf2;->A0(Ljava/lang/String;Landroid/os/Bundle;Lׅ/de2;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 111
    .line 112
    .line 113
    return-object v0

    .line 114
    :catchall_0
    move-exception v2

    .line 115
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 116
    :try_start_4
    throw v2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 117
    :goto_0
    sget-object v2, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 118
    .line 119
    sget-object v3, Lׅ/ho2;->e0:Lׅ/ho2;

    .line 120
    .line 121
    invoke-virtual {p0, p1, v2, v3, v1}, Lcom/android/billingclient/api/BillingClientImpl;->у(Lcom/android/billingclient/api/BillingConfigResponseListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :goto_1
    sget-object v2, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 126
    .line 127
    sget-object v3, Lׅ/ho2;->e0:Lׅ/ho2;

    .line 128
    .line 129
    invoke-virtual {p0, p1, v2, v3, v1}, Lcom/android/billingclient/api/BillingClientImpl;->у(Lcom/android/billingclient/api/BillingConfigResponseListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 130
    .line 131
    .line 132
    :goto_2
    return-object v0
.end method

.method public static zzz(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Void;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 9
    .line 10
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    :try_start_2
    sget-object p2, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 14
    .line 15
    sget-object p3, Lׅ/ho2;->X0:Lׅ/ho2;

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/android/billingclient/api/BillingClientImpl;->К(Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :catch_0
    move-exception p2

    .line 22
    goto :goto_0

    .line 23
    :catch_1
    move-exception p2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 36
    .line 37
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 38
    .line 39
    .line 40
    move-result-wide v5

    .line 41
    sget v7, Lׅ/zi2;->В:I

    .line 42
    .line 43
    new-instance v7, Landroid/os/Bundle;

    .line 44
    .line 45
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-static {v7, v3, v4, v5, v6}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V

    .line 49
    .line 50
    .line 51
    new-instance v3, Lcom/android/billingclient/api/zzbi;

    .line 52
    .line 53
    new-instance v4, Ljava/lang/ref/WeakReference;

    .line 54
    .line 55
    invoke-direct {v4, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-direct {v3, v4, p3}, Lcom/android/billingclient/api/zzbi;-><init>(Ljava/lang/ref/WeakReference;Landroid/os/ResultReceiver;)V

    .line 59
    .line 60
    .line 61
    check-cast v2, Lׅ/gf2;

    .line 62
    .line 63
    invoke-virtual {v2, v1, v7, v3}, Lׅ/gf2;->z0(Ljava/lang/String;Landroid/os/Bundle;Lׅ/zd2;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 64
    .line 65
    .line 66
    return-object v0

    .line 67
    :catchall_0
    move-exception p2

    .line 68
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 69
    :try_start_4
    throw p2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 70
    :goto_0
    sget-object p3, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 71
    .line 72
    sget-object v1, Lׅ/ho2;->q0:Lׅ/ho2;

    .line 73
    .line 74
    invoke-virtual {p0, p1, p3, v1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->К(Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :goto_1
    sget-object p3, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 79
    .line 80
    sget-object v1, Lׅ/ho2;->q0:Lׅ/ho2;

    .line 81
    .line 82
    invoke-virtual {p0, p1, p3, v1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->К(Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 83
    .line 84
    .line 85
    :goto_2
    return-object v0
.end method

.method public static С(Lcom/android/billingclient/api/BillingClientImpl;I)V
    .locals 4

    .line 1
    if-nez p1, :cond_4

    .line 2
    .line 3
    iget-object p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    iget v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    monitor-exit p1

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v0, 0x2

    .line 16
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/BillingClientImpl;->P(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->Х:Lcom/android/billingclient/api/zzs;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->Х:Lcom/android/billingclient/api/zzs;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    iget-boolean p0, p0, Lcom/android/billingclient/api/BillingClientImpl;->c:Z

    .line 31
    .line 32
    iget-object p1, v0, Lcom/android/billingclient/api/zzs;->х:Lcom/android/billingclient/api/zzr;

    .line 33
    .line 34
    new-instance v1, Landroid/content/IntentFilter;

    .line 35
    .line 36
    const-string v2, "com.android.vending.billing.PURCHASES_UPDATED"

    .line 37
    .line 38
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance v2, Landroid/content/IntentFilter;

    .line 42
    .line 43
    const-string v3, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"

    .line 44
    .line 45
    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v3, "com.android.vending.billing.ALTERNATIVE_BILLING"

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iput-boolean p0, v0, Lcom/android/billingclient/api/zzs;->X:Z

    .line 54
    .line 55
    iget-object p0, v0, Lcom/android/billingclient/api/zzs;->Х:Lcom/android/billingclient/api/zzr;

    .line 56
    .line 57
    iget-object v3, v0, Lcom/android/billingclient/api/zzs;->В:Landroid/content/Context;

    .line 58
    .line 59
    invoke-virtual {p0, v3, v2}, Lcom/android/billingclient/api/zzr;->zza(Landroid/content/Context;Landroid/content/IntentFilter;)V

    .line 60
    .line 61
    .line 62
    iget-boolean p0, v0, Lcom/android/billingclient/api/zzs;->X:Z

    .line 63
    .line 64
    if-eqz p0, :cond_2

    .line 65
    .line 66
    const-string p0, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST"

    .line 67
    .line 68
    invoke-virtual {p1, v3, v1, p0}, Lcom/android/billingclient/api/zzr;->zzb(Landroid/content/Context;Landroid/content/IntentFilter;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_2
    invoke-virtual {p1, v3, v1}, Lcom/android/billingclient/api/zzr;->zza(Landroid/content/Context;Landroid/content/IntentFilter;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    return-void

    .line 76
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    throw p0

    .line 78
    :cond_4
    const/4 p1, 0x0

    .line 79
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/BillingClientImpl;->P(I)V

    .line 80
    .line 81
    .line 82
    return-void
.end method


# virtual methods
.method public final A(Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/BillingClientImpl;->l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;->onAlternativeBillingOnlyAvailabilityResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final H(Lׅ/fo2;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 2
    .line 3
    iget v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 4
    .line 5
    invoke-interface {v0, p1, v1}, Lcom/android/billingclient/api/zzch;->zzg(Lׅ/fo2;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    const-string v0, "BillingClient"

    .line 11
    .line 12
    const-string v1, "Unable to log."

    .line 13
    .line 14
    invoke-static {v0, v1, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final K(ILׅ/ho2;Ljava/lang/Exception;)V
    .locals 2

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "showInAppMessages error."

    .line 4
    .line 5
    invoke-static {v0, v1, p3}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p3}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    :try_start_0
    invoke-static {}, Lׅ/io2;->О()Lׅ/go2;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, p1}, Lׅ/go2;->х(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Lׅ/go2;->A(Lׅ/ho2;)V

    .line 20
    .line 21
    .line 22
    if-eqz p3, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Lׅ/rl2;->А()V

    .line 25
    .line 26
    .line 27
    iget-object p1, v0, Lׅ/rl2;->A:Lׅ/tl2;

    .line 28
    .line 29
    check-cast p1, Lׅ/io2;

    .line 30
    .line 31
    invoke-static {p1, p3}, Lׅ/io2;->H(Lׅ/io2;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-static {}, Lׅ/do2;->o()Lׅ/bo2;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1, v0}, Lׅ/bo2;->A(Lׅ/go2;)V

    .line 39
    .line 40
    .line 41
    const/16 p2, 0x1e

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Lׅ/bo2;->Х(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Lׅ/do2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    const-string p2, "BillingLogger"

    .line 55
    .line 56
    const-string p3, "Unable to create logging payload"

    .line 57
    .line 58
    invoke-static {p2, p3, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    const/4 p1, 0x0

    .line 62
    :goto_0
    iget-object p2, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 63
    .line 64
    invoke-interface {p2, p1}, Lcom/android/billingclient/api/zzch;->zza(Lׅ/do2;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final O()Z
    .locals 7

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Reconnection failed with result: "

    .line 4
    .line 5
    const-string v2, "Reconnection succeeded with result: "

    .line 6
    .line 7
    :try_start_0
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v4, 0x1d

    .line 10
    .line 11
    if-ge v3, v4, :cond_0

    .line 12
    .line 13
    const-wide/16 v3, 0x0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-wide/16 v3, 0xbb8

    .line 17
    .line 18
    :goto_0
    const/4 v5, 0x1

    .line 19
    invoke-virtual {p0, v5}, Lcom/android/billingclient/api/BillingClientImpl;->e(I)Lׅ/zj2;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 24
    .line 25
    invoke-interface {v5, v3, v4, v6}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lcom/android/billingclient/api/BillingResult;

    .line 30
    .line 31
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-nez v4, :cond_1

    .line 36
    .line 37
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    new-instance v3, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v0, v1}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :catch_0
    move-exception v1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    new-instance v3, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-static {v0, v1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :goto_1
    instance-of v2, v1, Ljava/lang/InterruptedException;

    .line 80
    .line 81
    if-eqz v2, :cond_2

    .line 82
    .line 83
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    .line 88
    .line 89
    .line 90
    :cond_2
    const-string v2, "Error during reconnection attempt: "

    .line 91
    .line 92
    invoke-static {v0, v2, v1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    :goto_2
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->o()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    return v0
.end method

.method public final P(I)V
    .locals 6

    .line 1
    const-string v0, "Setting clientState from "

    .line 2
    .line 3
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 7
    .line 8
    const/4 v3, 0x3

    .line 9
    if-ne v2, v3, :cond_0

    .line 10
    .line 11
    monitor-exit v1

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_2

    .line 15
    :cond_0
    const-string v2, "BillingClient"

    .line 16
    .line 17
    iget v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    const/4 v5, 0x1

    .line 21
    if-eqz v3, :cond_3

    .line 22
    .line 23
    if-eq v3, v5, :cond_2

    .line 24
    .line 25
    if-eq v3, v4, :cond_1

    .line 26
    .line 27
    const-string v3, "CLOSED"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string v3, "CONNECTED"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const-string v3, "CONNECTING"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    const-string v3, "DISCONNECTED"

    .line 37
    .line 38
    :goto_0
    if-eqz p1, :cond_6

    .line 39
    .line 40
    if-eq p1, v5, :cond_5

    .line 41
    .line 42
    if-eq p1, v4, :cond_4

    .line 43
    .line 44
    const-string v4, "CLOSED"

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_4
    const-string v4, "CONNECTED"

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_5
    const-string v4, "CONNECTING"

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_6
    const-string v4, "DISCONNECTED"

    .line 54
    .line 55
    :goto_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, " to "

    .line 64
    .line 65
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v2, v0}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iput p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 79
    .line 80
    monitor-exit v1

    .line 81
    return-void

    .line 82
    :goto_2
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    throw p1
.end method

.method public final X(Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/BillingClientImpl;->l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    invoke-interface {p1, p2, p3}, Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;->onExternalOfferReportingDetailsResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/ExternalOfferReportingDetails;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final a(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzbo;
    .locals 1

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0, p3, p4}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    const/4 p3, 0x7

    .line 7
    invoke-static {p4}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    invoke-virtual {p0, p2, p3, p1, p4}, Lcom/android/billingclient/api/BillingClientImpl;->l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance p2, Lcom/android/billingclient/api/zzbo;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getDebugMessage()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance p4, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v0, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-direct {p2, p3, p1, p4, v0}, Lcom/android/billingclient/api/zzbo;-><init>(ILjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 35
    .line 36
    .line 37
    return-object p2
.end method

.method public acknowledgePurchase(Lcom/android/billingclient/api/AcknowledgePurchaseParams;Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzaa;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/android/billingclient/api/zzaa;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;Lcom/android/billingclient/api/AcknowledgePurchaseParams;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/zzab;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Lcom/android/billingclient/api/zzab;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->с()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v0, Lׅ/ho2;->h:Lׅ/ho2;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p2, p1}, Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public final b(I)Lcom/android/billingclient/api/BillingResult;
    .locals 3

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Service connection is valid. No need to re-initialize."

    .line 4
    .line 5
    invoke-static {v0, v1}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lׅ/fo2;->O()Lׅ/eo2;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lׅ/rl2;->А()V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Lׅ/rl2;->A:Lׅ/tl2;

    .line 16
    .line 17
    check-cast v1, Lׅ/fo2;

    .line 18
    .line 19
    const/4 v2, 0x6

    .line 20
    invoke-static {v1, v2}, Lׅ/fo2;->О(Lׅ/fo2;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lׅ/ep2;->p()Lׅ/dp2;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lׅ/rl2;->А()V

    .line 28
    .line 29
    .line 30
    iget-object v2, v1, Lׅ/rl2;->A:Lׅ/tl2;

    .line 31
    .line 32
    check-cast v2, Lׅ/ep2;

    .line 33
    .line 34
    invoke-static {v2}, Lׅ/ep2;->р(Lׅ/ep2;)V

    .line 35
    .line 36
    .line 37
    if-lez p1, :cond_0

    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v2, 0x0

    .line 42
    :goto_0
    invoke-virtual {v1, v2}, Lׅ/dp2;->A(Z)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, p1}, Lׅ/dp2;->х(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Lׅ/rl2;->А()V

    .line 49
    .line 50
    .line 51
    iget-object p1, v0, Lׅ/rl2;->A:Lׅ/tl2;

    .line 52
    .line 53
    check-cast p1, Lׅ/fo2;

    .line 54
    .line 55
    invoke-virtual {v1}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Lׅ/ep2;

    .line 60
    .line 61
    invoke-static {p1, v1}, Lׅ/fo2;->p(Lׅ/fo2;Lׅ/ep2;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Lׅ/fo2;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/BillingClientImpl;->H(Lׅ/fo2;)V

    .line 71
    .line 72
    .line 73
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 74
    .line 75
    return-object p1
.end method

.method public consumeAsync(Lcom/android/billingclient/api/ConsumeParams;Lcom/android/billingclient/api/ConsumeResponseListener;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzak;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/android/billingclient/api/zzak;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ConsumeResponseListener;Lcom/android/billingclient/api/ConsumeParams;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/zzam;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2, p1}, Lcom/android/billingclient/api/zzam;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ConsumeResponseListener;Lcom/android/billingclient/api/ConsumeParams;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->с()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lׅ/ho2;->h:Lׅ/ho2;

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    invoke-virtual {p0, v2, v0, v1}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/android/billingclient/api/ConsumeParams;->getPurchaseToken()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p2, v0, p1}, Lcom/android/billingclient/api/ConsumeResponseListener;->onConsumeResponse(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public createAlternativeBillingOnlyReportingDetailsAsync(Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;)V
    .locals 6
    .annotation build Lcom/android/billingclient/api/zzf;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzaf;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/zzaf;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/zzag;

    .line 7
    .line 8
    invoke-direct {v3, p0, p1}, Lcom/android/billingclient/api/zzag;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->с()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lׅ/ho2;->h:Lׅ/ho2;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/BillingClientImpl;->Х(Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public createExternalOfferReportingDetailsAsync(Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;)V
    .locals 7
    .annotation build Lcom/android/billingclient/api/zzh;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzaq;

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v6}, Lcom/android/billingclient/api/zzaq;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v3, Lcom/android/billingclient/api/zzar;

    .line 8
    .line 9
    invoke-direct {v3, p0, p1}, Lcom/android/billingclient/api/zzar;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->с()Landroid/os/Handler;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    const-wide/16 v1, 0x7530

    .line 21
    .line 22
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Lׅ/ho2;->h:Lׅ/ho2;

    .line 33
    .line 34
    invoke-virtual {p0, p1, v0, v1, v6}, Lcom/android/billingclient/api/BillingClientImpl;->X(Lcom/android/billingclient/api/ExternalOfferReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final d()Lcom/android/billingclient/api/BillingResult;
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    filled-new-array {v1, v0}, [I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    :goto_0
    const/4 v3, 0x2

    .line 11
    if-ge v1, v3, :cond_1

    .line 12
    .line 13
    :try_start_0
    aget v3, v0, v1

    .line 14
    .line 15
    iget v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 16
    .line 17
    if-ne v4, v3, :cond_0

    .line 18
    .line 19
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    sget-object v0, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 21
    .line 22
    return-object v0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    sget-object v0, Lcom/android/billingclient/api/zzcj;->x:Lcom/android/billingclient/api/BillingResult;

    .line 30
    .line 31
    return-object v0

    .line 32
    :goto_1
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    throw v0
.end method

.method public final e(I)Lׅ/zj2;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->o()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Lcom/android/billingclient/api/zzu;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/zzu;-><init>(Lcom/android/billingclient/api/BillingClientImpl;I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lׅ/oz1;->y(Lׅ/nr2;)Lׅ/us2;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_1
    :goto_0
    const-string p1, "BillingClient"

    .line 23
    .line 24
    const-string v0, "Already connected or not opted into auto reconnection."

    .line 25
    .line 26
    invoke-static {p1, v0}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 30
    .line 31
    new-instance v0, Lׅ/yj2;

    .line 32
    .line 33
    invoke-direct {v0, p1}, Lׅ/yj2;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public endConnection()V
    .locals 6

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 2
    .line 3
    sget-object v0, Lׅ/ko2;->A:Lׅ/ko2;

    .line 4
    .line 5
    const/16 v1, 0xc

    .line 6
    .line 7
    invoke-static {v1, v0}, Lcom/android/billingclient/api/zzcg;->zzc(ILׅ/ko2;)Lׅ/fo2;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/BillingClientImpl;->H(Lׅ/fo2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    const-string v1, "BillingClient"

    .line 17
    .line 18
    const-string v2, "Unable to log."

    .line 19
    .line 20
    invoke-static {v1, v2, v0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 24
    .line 25
    monitor-enter v0

    .line 26
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->Х:Lcom/android/billingclient/api/zzs;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->Х:Lcom/android/billingclient/api/zzs;

    .line 31
    .line 32
    iget-object v2, v1, Lcom/android/billingclient/api/zzs;->х:Lcom/android/billingclient/api/zzr;

    .line 33
    .line 34
    iget-object v3, v1, Lcom/android/billingclient/api/zzs;->В:Landroid/content/Context;

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Lcom/android/billingclient/api/zzr;->zzc(Landroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, v1, Lcom/android/billingclient/api/zzs;->Х:Lcom/android/billingclient/api/zzr;

    .line 40
    .line 41
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/zzr;->zzc(Landroid/content/Context;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :catchall_1
    move-exception v1

    .line 46
    :try_start_2
    const-string v2, "BillingClient"

    .line 47
    .line 48
    const-string v3, "There was an exception while shutting down broadcast manager while ending connection!"

    .line 49
    .line 50
    invoke-static {v2, v3, v1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 51
    .line 52
    .line 53
    :cond_0
    :goto_1
    :try_start_3
    const-string v1, "BillingClient"

    .line 54
    .line 55
    const-string v2, "Unbinding from service."

    .line 56
    .line 57
    invoke-static {v1, v2}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->О()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :catchall_2
    move-exception v1

    .line 65
    :try_start_4
    const-string v2, "BillingClient"

    .line 66
    .line 67
    const-string v3, "There was an exception while unbinding from the service while ending connection!"

    .line 68
    .line 69
    invoke-static {v2, v3, v1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 70
    .line 71
    .line 72
    :goto_2
    const/4 v1, 0x0

    .line 73
    const/4 v2, 0x3

    .line 74
    :try_start_5
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->р()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 75
    .line 76
    .line 77
    :goto_3
    :try_start_6
    invoke-virtual {p0, v2}, Lcom/android/billingclient/api/BillingClientImpl;->P(I)V

    .line 78
    .line 79
    .line 80
    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->h:Lcom/android/billingclient/api/BillingClientStateListener;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :catchall_3
    move-exception v1

    .line 84
    goto :goto_5

    .line 85
    :catchall_4
    move-exception v3

    .line 86
    :try_start_7
    const-string v4, "BillingClient"

    .line 87
    .line 88
    const-string v5, "There was an exception while shutting down the executor service while ending connection!"

    .line 89
    .line 90
    invoke-static {v4, v5, v3}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :goto_4
    :try_start_8
    monitor-exit v0

    .line 95
    return-void

    .line 96
    :catchall_5
    move-exception v3

    .line 97
    invoke-virtual {p0, v2}, Lcom/android/billingclient/api/BillingClientImpl;->P(I)V

    .line 98
    .line 99
    .line 100
    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->h:Lcom/android/billingclient/api/BillingClientStateListener;

    .line 101
    .line 102
    throw v3

    .line 103
    :goto_5
    monitor-exit v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 104
    throw v1
.end method

.method public final f()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getBillingConfigAsync(Lcom/android/billingclient/api/GetBillingConfigParams;Lcom/android/billingclient/api/BillingConfigResponseListener;)V
    .locals 6
    .annotation build Lcom/android/billingclient/api/zzi;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzad;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/android/billingclient/api/zzad;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/BillingConfigResponseListener;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/zzae;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Lcom/android/billingclient/api/zzae;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/BillingConfigResponseListener;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->с()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v0, Lׅ/ho2;->h:Lׅ/ho2;

    .line 32
    .line 33
    const/16 v1, 0xd

    .line 34
    .line 35
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-interface {p2, p1, v0}, Lcom/android/billingclient/api/BillingConfigResponseListener;->onBillingConfigResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/BillingConfig;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final getConnectionState()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
.end method

.method public final h(Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/zzcw;
    .locals 2

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0, p2, v0, p1, v1}, Lcom/android/billingclient/api/BillingClientImpl;->l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p2, "BillingClient"

    .line 11
    .line 12
    invoke-static {p2, p3, p4}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    new-instance p2, Lcom/android/billingclient/api/zzcw;

    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-direct {p2, p1, p3}, Lcom/android/billingclient/api/zzcw;-><init>(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method

.method public final i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V
    .locals 7

    .line 1
    invoke-virtual {p2}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const-string v2, "Unable to create logging payload"

    .line 7
    .line 8
    const-string v3, "BillingLogger"

    .line 9
    .line 10
    const/4 v4, 0x5

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget v0, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 14
    .line 15
    :try_start_0
    invoke-static {}, Lׅ/do2;->o()Lׅ/bo2;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {}, Lׅ/io2;->О()Lׅ/go2;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {p2}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    invoke-virtual {v5, v6}, Lׅ/go2;->х(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Lcom/android/billingclient/api/BillingResult;->getDebugMessage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {v5}, Lׅ/rl2;->А()V

    .line 35
    .line 36
    .line 37
    iget-object v6, v5, Lׅ/rl2;->A:Lׅ/tl2;

    .line 38
    .line 39
    check-cast v6, Lׅ/io2;

    .line 40
    .line 41
    invoke-static {v6, p2}, Lׅ/io2;->Р(Lׅ/io2;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v5, p3}, Lׅ/go2;->A(Lׅ/ho2;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v5}, Lׅ/bo2;->A(Lׅ/go2;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v4}, Lׅ/bo2;->Х(I)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lׅ/qo2;->Р()Lׅ/po2;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    .line 58
    .line 59
    .line 60
    iget-object p3, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 61
    .line 62
    check-cast p3, Lׅ/qo2;

    .line 63
    .line 64
    invoke-static {p3, p1}, Lׅ/qo2;->H(Lׅ/qo2;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Lׅ/qo2;

    .line 72
    .line 73
    invoke-virtual {v0}, Lׅ/rl2;->А()V

    .line 74
    .line 75
    .line 76
    iget-object p2, v0, Lׅ/rl2;->A:Lׅ/tl2;

    .line 77
    .line 78
    check-cast p2, Lׅ/do2;

    .line 79
    .line 80
    invoke-static {p2, p1}, Lׅ/do2;->p(Lׅ/do2;Lׅ/qo2;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Lׅ/do2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    .line 89
    move-object v1, p1

    .line 90
    goto :goto_0

    .line 91
    :catch_0
    move-exception p1

    .line 92
    invoke-static {v3, v2, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    :goto_0
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/BillingClientImpl;->Н(Lׅ/do2;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_0
    sget p2, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 100
    .line 101
    :try_start_1
    invoke-static {}, Lׅ/fo2;->O()Lׅ/eo2;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    .line 106
    .line 107
    .line 108
    iget-object p3, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 109
    .line 110
    check-cast p3, Lׅ/fo2;

    .line 111
    .line 112
    invoke-static {p3, v4}, Lׅ/fo2;->О(Lׅ/fo2;I)V

    .line 113
    .line 114
    .line 115
    invoke-static {}, Lׅ/qo2;->Р()Lׅ/po2;

    .line 116
    .line 117
    .line 118
    move-result-object p3

    .line 119
    invoke-virtual {p3}, Lׅ/rl2;->А()V

    .line 120
    .line 121
    .line 122
    iget-object v0, p3, Lׅ/rl2;->A:Lׅ/tl2;

    .line 123
    .line 124
    check-cast v0, Lׅ/qo2;

    .line 125
    .line 126
    invoke-static {v0, p1}, Lׅ/qo2;->H(Lׅ/qo2;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p3}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Lׅ/qo2;

    .line 134
    .line 135
    invoke-virtual {p2}, Lׅ/rl2;->А()V

    .line 136
    .line 137
    .line 138
    iget-object p3, p2, Lׅ/rl2;->A:Lׅ/tl2;

    .line 139
    .line 140
    check-cast p3, Lׅ/fo2;

    .line 141
    .line 142
    invoke-static {p3, p1}, Lׅ/fo2;->P(Lׅ/fo2;Lׅ/qo2;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Lׅ/fo2;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 150
    .line 151
    move-object v1, p1

    .line 152
    goto :goto_1

    .line 153
    :catch_1
    move-exception p1

    .line 154
    invoke-static {v3, v2, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 155
    .line 156
    .line 157
    :goto_1
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/BillingClientImpl;->H(Lׅ/fo2;)V

    .line 158
    .line 159
    .line 160
    return-void
.end method

.method public isAlternativeBillingOnlyAvailableAsync(Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;)V
    .locals 6
    .annotation build Lcom/android/billingclient/api/zzf;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzah;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/zzah;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/zzai;

    .line 7
    .line 8
    invoke-direct {v3, p0, p1}, Lcom/android/billingclient/api/zzai;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->с()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lׅ/ho2;->h:Lׅ/ho2;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/BillingClientImpl;->A(Lcom/android/billingclient/api/AlternativeBillingOnlyAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public isExternalOfferAvailableAsync(Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;)V
    .locals 6
    .annotation build Lcom/android/billingclient/api/zzh;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzau;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/zzau;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/zzv;

    .line 7
    .line 8
    invoke-direct {v3, p0, p1}, Lcom/android/billingclient/api/zzv;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->с()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lׅ/ho2;->h:Lׅ/ho2;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/BillingClientImpl;->x(Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final isFeatureSupported(Ljava/lang/String;)Lcom/android/billingclient/api/BillingResult;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "BillingClient"

    .line 6
    .line 7
    const/4 v2, 0x5

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    sget-object p1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    sget-object v0, Lׅ/ho2;->X:Lׅ/ho2;

    .line 19
    .line 20
    invoke-virtual {p0, v2, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 21
    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    :try_start_0
    sget v0, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 25
    .line 26
    sget-object v0, Lׅ/ko2;->A:Lׅ/ko2;

    .line 27
    .line 28
    invoke-static {v2, v0}, Lcom/android/billingclient/api/zzcg;->zzc(ILׅ/ko2;)Lׅ/fo2;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/BillingClientImpl;->H(Lׅ/fo2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    return-object p1

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    const-string v2, "Unable to log."

    .line 38
    .line 39
    invoke-static {v1, v2, v0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_1
    sget-object v0, Lcom/android/billingclient/api/zzcj;->В:Lcom/android/billingclient/api/BillingResult;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    sparse-switch v0, :sswitch_data_0

    .line 50
    .line 51
    .line 52
    goto/16 :goto_11

    .line 53
    .line 54
    :sswitch_0
    const-string v0, "subscriptions"

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_13

    .line 61
    .line 62
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->К:Z

    .line 63
    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    sget-object p1, Lcom/android/billingclient/api/zzcj;->K:Lcom/android/billingclient/api/BillingResult;

    .line 70
    .line 71
    :goto_0
    sget-object v0, Lׅ/ho2;->р:Lׅ/ho2;

    .line 72
    .line 73
    const/4 v1, 0x2

    .line 74
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 75
    .line 76
    .line 77
    return-object p1

    .line 78
    :sswitch_1
    const-string v0, "priceChangeConfirmation"

    .line 79
    .line 80
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_13

    .line 85
    .line 86
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->Р:Z

    .line 87
    .line 88
    if-eqz p1, :cond_3

    .line 89
    .line 90
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_3
    sget-object p1, Lcom/android/billingclient/api/zzcj;->H:Lcom/android/billingclient/api/BillingResult;

    .line 94
    .line 95
    :goto_1
    sget-object v0, Lׅ/ho2;->t:Lׅ/ho2;

    .line 96
    .line 97
    const/4 v1, 0x4

    .line 98
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 99
    .line 100
    .line 101
    return-object p1

    .line 102
    :sswitch_2
    const-string v0, "nnn"

    .line 103
    .line 104
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_13

    .line 109
    .line 110
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->d:Z

    .line 111
    .line 112
    if-eqz p1, :cond_4

    .line 113
    .line 114
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_4
    sget-object p1, Lcom/android/billingclient/api/zzcj;->C:Lcom/android/billingclient/api/BillingResult;

    .line 118
    .line 119
    :goto_2
    sget-object v0, Lׅ/ho2;->C1:Lׅ/ho2;

    .line 120
    .line 121
    const/16 v1, 0x15

    .line 122
    .line 123
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 124
    .line 125
    .line 126
    return-object p1

    .line 127
    :sswitch_3
    const-string v0, "mmm"

    .line 128
    .line 129
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_13

    .line 134
    .line 135
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->b:Z

    .line 136
    .line 137
    if-eqz p1, :cond_5

    .line 138
    .line 139
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_5
    sget-object p1, Lcom/android/billingclient/api/zzcj;->o:Lcom/android/billingclient/api/BillingResult;

    .line 143
    .line 144
    :goto_3
    sget-object v0, Lׅ/ho2;->j1:Lׅ/ho2;

    .line 145
    .line 146
    const/16 v1, 0x14

    .line 147
    .line 148
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 149
    .line 150
    .line 151
    return-object p1

    .line 152
    :sswitch_4
    const-string v0, "lll"

    .line 153
    .line 154
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_13

    .line 159
    .line 160
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->a:Z

    .line 161
    .line 162
    if-eqz p1, :cond_6

    .line 163
    .line 164
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_6
    sget-object p1, Lcom/android/billingclient/api/zzcj;->о:Lcom/android/billingclient/api/BillingResult;

    .line 168
    .line 169
    :goto_4
    sget-object v0, Lׅ/ho2;->U0:Lׅ/ho2;

    .line 170
    .line 171
    const/16 v1, 0x13

    .line 172
    .line 173
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 174
    .line 175
    .line 176
    return-object p1

    .line 177
    :sswitch_5
    const-string v0, "kkk"

    .line 178
    .line 179
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-eqz v0, :cond_13

    .line 184
    .line 185
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->b:Z

    .line 186
    .line 187
    if-eqz p1, :cond_7

    .line 188
    .line 189
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_7
    sget-object p1, Lcom/android/billingclient/api/zzcj;->a:Lcom/android/billingclient/api/BillingResult;

    .line 193
    .line 194
    :goto_5
    sget-object v0, Lׅ/ho2;->l1:Lׅ/ho2;

    .line 195
    .line 196
    const/16 v1, 0x12

    .line 197
    .line 198
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 199
    .line 200
    .line 201
    return-object p1

    .line 202
    :sswitch_6
    const-string v0, "jjj"

    .line 203
    .line 204
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_13

    .line 209
    .line 210
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->c:Z

    .line 211
    .line 212
    if-eqz p1, :cond_8

    .line 213
    .line 214
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 215
    .line 216
    goto :goto_6

    .line 217
    :cond_8
    sget-object p1, Lcom/android/billingclient/api/zzcj;->e:Lcom/android/billingclient/api/BillingResult;

    .line 218
    .line 219
    :goto_6
    sget-object v0, Lׅ/ho2;->i0:Lׅ/ho2;

    .line 220
    .line 221
    const/16 v1, 0xe

    .line 222
    .line 223
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 224
    .line 225
    .line 226
    return-object p1

    .line 227
    :sswitch_7
    const-string v0, "iii"

    .line 228
    .line 229
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-eqz v0, :cond_13

    .line 234
    .line 235
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->С:Z

    .line 236
    .line 237
    if-eqz p1, :cond_9

    .line 238
    .line 239
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 240
    .line 241
    goto :goto_7

    .line 242
    :cond_9
    sget-object p1, Lcom/android/billingclient/api/zzcj;->d:Lcom/android/billingclient/api/BillingResult;

    .line 243
    .line 244
    :goto_7
    sget-object v0, Lׅ/ho2;->c0:Lׅ/ho2;

    .line 245
    .line 246
    const/16 v1, 0xd

    .line 247
    .line 248
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 249
    .line 250
    .line 251
    return-object p1

    .line 252
    :sswitch_8
    const-string v0, "hhh"

    .line 253
    .line 254
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    if-eqz v0, :cond_13

    .line 259
    .line 260
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->o:Z

    .line 261
    .line 262
    if-eqz p1, :cond_a

    .line 263
    .line 264
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 265
    .line 266
    goto :goto_8

    .line 267
    :cond_a
    sget-object p1, Lcom/android/billingclient/api/zzcj;->с:Lcom/android/billingclient/api/BillingResult;

    .line 268
    .line 269
    :goto_8
    sget-object v0, Lׅ/ho2;->r:Lׅ/ho2;

    .line 270
    .line 271
    const/16 v1, 0xc

    .line 272
    .line 273
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 274
    .line 275
    .line 276
    return-object p1

    .line 277
    :sswitch_9
    const-string v0, "ggg"

    .line 278
    .line 279
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    if-eqz v0, :cond_13

    .line 284
    .line 285
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->o:Z

    .line 286
    .line 287
    if-eqz p1, :cond_b

    .line 288
    .line 289
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 290
    .line 291
    goto :goto_9

    .line 292
    :cond_b
    sget-object p1, Lcom/android/billingclient/api/zzcj;->c:Lcom/android/billingclient/api/BillingResult;

    .line 293
    .line 294
    :goto_9
    sget-object v0, Lׅ/ho2;->q:Lׅ/ho2;

    .line 295
    .line 296
    const/16 v1, 0xb

    .line 297
    .line 298
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 299
    .line 300
    .line 301
    return-object p1

    .line 302
    :sswitch_a
    const-string v0, "fff"

    .line 303
    .line 304
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    if-eqz v0, :cond_13

    .line 309
    .line 310
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->о:Z

    .line 311
    .line 312
    if-eqz p1, :cond_c

    .line 313
    .line 314
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 315
    .line 316
    goto :goto_a

    .line 317
    :cond_c
    sget-object p1, Lcom/android/billingclient/api/zzcj;->p:Lcom/android/billingclient/api/BillingResult;

    .line 318
    .line 319
    :goto_a
    sget-object v0, Lׅ/ho2;->b:Lׅ/ho2;

    .line 320
    .line 321
    const/16 v1, 0xa

    .line 322
    .line 323
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 324
    .line 325
    .line 326
    return-object p1

    .line 327
    :sswitch_b
    const-string v0, "eee"

    .line 328
    .line 329
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    if-eqz v0, :cond_13

    .line 334
    .line 335
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->O:Z

    .line 336
    .line 337
    if-eqz p1, :cond_d

    .line 338
    .line 339
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 340
    .line 341
    goto :goto_b

    .line 342
    :cond_d
    sget-object p1, Lcom/android/billingclient/api/zzcj;->P:Lcom/android/billingclient/api/BillingResult;

    .line 343
    .line 344
    :goto_b
    sget-object v0, Lׅ/ho2;->d0:Lׅ/ho2;

    .line 345
    .line 346
    const/16 v1, 0x9

    .line 347
    .line 348
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 349
    .line 350
    .line 351
    return-object p1

    .line 352
    :sswitch_c
    const-string v0, "ddd"

    .line 353
    .line 354
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    if-eqz v0, :cond_13

    .line 359
    .line 360
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->p:Z

    .line 361
    .line 362
    if-eqz p1, :cond_e

    .line 363
    .line 364
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 365
    .line 366
    goto :goto_c

    .line 367
    :cond_e
    sget-object p1, Lcom/android/billingclient/api/zzcj;->р:Lcom/android/billingclient/api/BillingResult;

    .line 368
    .line 369
    :goto_c
    sget-object v0, Lׅ/ho2;->d:Lׅ/ho2;

    .line 370
    .line 371
    const/4 v1, 0x7

    .line 372
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 373
    .line 374
    .line 375
    return-object p1

    .line 376
    :sswitch_d
    const-string v0, "ccc"

    .line 377
    .line 378
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    if-eqz v0, :cond_13

    .line 383
    .line 384
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->O:Z

    .line 385
    .line 386
    if-eqz p1, :cond_f

    .line 387
    .line 388
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 389
    .line 390
    goto :goto_d

    .line 391
    :cond_f
    sget-object p1, Lcom/android/billingclient/api/zzcj;->P:Lcom/android/billingclient/api/BillingResult;

    .line 392
    .line 393
    :goto_d
    sget-object v0, Lׅ/ho2;->a:Lׅ/ho2;

    .line 394
    .line 395
    const/16 v1, 0x8

    .line 396
    .line 397
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 398
    .line 399
    .line 400
    return-object p1

    .line 401
    :sswitch_e
    const-string v0, "bbb"

    .line 402
    .line 403
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    if-eqz v0, :cond_13

    .line 408
    .line 409
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->р:Z

    .line 410
    .line 411
    if-eqz p1, :cond_10

    .line 412
    .line 413
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 414
    .line 415
    goto :goto_e

    .line 416
    :cond_10
    sget-object p1, Lcom/android/billingclient/api/zzcj;->О:Lcom/android/billingclient/api/BillingResult;

    .line 417
    .line 418
    :goto_e
    sget-object v0, Lׅ/ho2;->m:Lׅ/ho2;

    .line 419
    .line 420
    invoke-virtual {p0, v2, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 421
    .line 422
    .line 423
    return-object p1

    .line 424
    :sswitch_f
    const-string v0, "aaa"

    .line 425
    .line 426
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    move-result v0

    .line 430
    if-eqz v0, :cond_13

    .line 431
    .line 432
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->О:Z

    .line 433
    .line 434
    if-eqz p1, :cond_11

    .line 435
    .line 436
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 437
    .line 438
    goto :goto_f

    .line 439
    :cond_11
    sget-object p1, Lcom/android/billingclient/api/zzcj;->Р:Lcom/android/billingclient/api/BillingResult;

    .line 440
    .line 441
    :goto_f
    sget-object v0, Lׅ/ho2;->n:Lׅ/ho2;

    .line 442
    .line 443
    const/4 v1, 0x6

    .line 444
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 445
    .line 446
    .line 447
    return-object p1

    .line 448
    :sswitch_10
    const-string v0, "subscriptionsUpdate"

    .line 449
    .line 450
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    move-result v0

    .line 454
    if-eqz v0, :cond_13

    .line 455
    .line 456
    iget-boolean p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->K:Z

    .line 457
    .line 458
    if-eqz p1, :cond_12

    .line 459
    .line 460
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 461
    .line 462
    goto :goto_10

    .line 463
    :cond_12
    sget-object p1, Lcom/android/billingclient/api/zzcj;->Н:Lcom/android/billingclient/api/BillingResult;

    .line 464
    .line 465
    :goto_10
    sget-object v0, Lׅ/ho2;->p:Lׅ/ho2;

    .line 466
    .line 467
    const/4 v1, 0x3

    .line 468
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 469
    .line 470
    .line 471
    return-object p1

    .line 472
    :cond_13
    :goto_11
    const-string v0, "Unsupported feature: "

    .line 473
    .line 474
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object p1

    .line 478
    invoke-static {v1, p1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    sget-object p1, Lcom/android/billingclient/api/zzcj;->С:Lcom/android/billingclient/api/BillingResult;

    .line 482
    .line 483
    sget-object v0, Lׅ/ho2;->s:Lׅ/ho2;

    .line 484
    .line 485
    const/4 v1, 0x1

    .line 486
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->i(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 487
    .line 488
    .line 489
    return-object p1

    .line 490
    nop

    .line 491
    :sswitch_data_0
    .sparse-switch
        -0x1928a0a1 -> :sswitch_10
        0x17841 -> :sswitch_f
        0x17c22 -> :sswitch_e
        0x18003 -> :sswitch_d
        0x183e4 -> :sswitch_c
        0x187c5 -> :sswitch_b
        0x18ba6 -> :sswitch_a
        0x18f87 -> :sswitch_9
        0x19368 -> :sswitch_8
        0x19749 -> :sswitch_7
        0x19b2a -> :sswitch_6
        0x19f0b -> :sswitch_5
        0x1a2ec -> :sswitch_4
        0x1a6cd -> :sswitch_3
        0x1aaae -> :sswitch_2
        0xc5ff92e -> :sswitch_1
        0x7674caf6 -> :sswitch_0
    .end sparse-switch
.end method

.method public final isReady()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->o()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V
    .locals 2

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 2
    .line 3
    sget-object v0, Lׅ/ko2;->A:Lׅ/ko2;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p3, p1, p2, v1, v0}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/BillingClientImpl;->Н(Lׅ/do2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    const-string p2, "BillingClient"

    .line 16
    .line 17
    const-string p3, "Unable to log."

    .line 18
    .line 19
    invoke-static {p2, p3, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final k(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;J)V
    .locals 5

    .line 1
    const-string v0, "Unable to log."

    .line 2
    .line 3
    const-string v1, "BillingClient"

    .line 4
    .line 5
    :try_start_0
    sget v2, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 6
    .line 7
    sget-object v2, Lׅ/ko2;->A:Lׅ/ko2;

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x0

    .line 11
    invoke-static {p1, v3, p2, v4, v2}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    :try_start_1
    iget-object p2, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 16
    .line 17
    iget v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 18
    .line 19
    invoke-interface {p2, p1, v2, p3, p4}, Lcom/android/billingclient/api/zzch;->zzc(Lׅ/do2;IJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_2
    invoke-static {v1, v0, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catchall_1
    move-exception p1

    .line 29
    invoke-static {v1, v0, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V
    .locals 1

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 2
    .line 3
    sget-object v0, Lׅ/ko2;->A:Lׅ/ko2;

    .line 4
    .line 5
    invoke-static {p1, p2, p3, p4, v0}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/BillingClientImpl;->Н(Lׅ/do2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    const-string p2, "BillingClient"

    .line 15
    .line 16
    const-string p3, "Unable to log."

    .line 17
    .line 18
    invoke-static {p2, p3, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public launchBillingFlow(Landroid/app/Activity;Lcom/android/billingclient/api/BillingFlowParams;)Lcom/android/billingclient/api/BillingResult;
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v5, p2

    .line 6
    .line 7
    new-instance v0, Ljava/util/Random;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    iget-object v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->Х:Lcom/android/billingclient/api/zzs;

    .line 17
    .line 18
    if-eqz v0, :cond_56

    .line 19
    .line 20
    iget-object v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->Х:Lcom/android/billingclient/api/zzs;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/android/billingclient/api/zzs;->B:Lcom/android/billingclient/api/PurchasesUpdatedListener;

    .line 23
    .line 24
    if-eqz v0, :cond_56

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->O()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    sget-object v0, Lׅ/ho2;->X:Lׅ/ho2;

    .line 33
    .line 34
    sget-object v4, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 35
    .line 36
    invoke-virtual {v1, v0, v4, v2, v3}, Lcom/android/billingclient/api/BillingClientImpl;->k(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;J)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 40
    .line 41
    .line 42
    return-object v4

    .line 43
    :cond_0
    iget-object v4, v1, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 44
    .line 45
    monitor-enter v4

    .line 46
    :try_start_0
    iget-object v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->у:Lcom/android/billingclient/api/zzbf;

    .line 47
    .line 48
    const/4 v6, 0x0

    .line 49
    const/4 v8, 0x1

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    iget-object v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->у:Lcom/android/billingclient/api/zzbf;

    .line 53
    .line 54
    iget v0, v0, Lcom/android/billingclient/api/zzbf;->A:I

    .line 55
    .line 56
    if-lez v0, :cond_1

    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const/4 v0, 0x0

    .line 61
    :goto_0
    move v6, v0

    .line 62
    :cond_2
    const/4 v0, 0x0

    .line 63
    goto :goto_1

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    goto/16 :goto_29

    .line 66
    .line 67
    :goto_1
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    invoke-virtual {v5}, Lcom/android/billingclient/api/BillingFlowParams;->zzj()Ljava/util/ArrayList;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v5}, Lcom/android/billingclient/api/BillingFlowParams;->zzk()Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    if-eqz v11, :cond_3

    .line 85
    .line 86
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v10

    .line 90
    goto :goto_2

    .line 91
    :cond_3
    const/4 v10, 0x0

    .line 92
    :goto_2
    check-cast v10, Lcom/android/billingclient/api/SkuDetails;

    .line 93
    .line 94
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v11

    .line 98
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v13

    .line 102
    if-eqz v13, :cond_4

    .line 103
    .line 104
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v11

    .line 108
    goto :goto_3

    .line 109
    :cond_4
    const/4 v11, 0x0

    .line 110
    :goto_3
    check-cast v11, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;

    .line 111
    .line 112
    if-eqz v10, :cond_5

    .line 113
    .line 114
    invoke-virtual {v10}, Lcom/android/billingclient/api/SkuDetails;->getSku()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v13

    .line 118
    invoke-virtual {v10}, Lcom/android/billingclient/api/SkuDetails;->getType()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v14

    .line 122
    goto :goto_4

    .line 123
    :cond_5
    invoke-virtual {v11}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 124
    .line 125
    .line 126
    move-result-object v13

    .line 127
    invoke-virtual {v13}, Lcom/android/billingclient/api/ProductDetails;->getProductId()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v13

    .line 131
    invoke-virtual {v11}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 132
    .line 133
    .line 134
    move-result-object v14

    .line 135
    invoke-virtual {v14}, Lcom/android/billingclient/api/ProductDetails;->getProductType()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v14

    .line 139
    :goto_4
    const-string v15, "subs"

    .line 140
    .line 141
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v15

    .line 145
    if-eqz v15, :cond_7

    .line 146
    .line 147
    iget-boolean v15, v1, Lcom/android/billingclient/api/BillingClientImpl;->К:Z

    .line 148
    .line 149
    if-eqz v15, :cond_6

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_6
    const-string v0, "BillingClient"

    .line 153
    .line 154
    const-string v4, "Current client doesn\'t support subscriptions."

    .line 155
    .line 156
    invoke-static {v0, v4}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    move-wide v4, v2

    .line 160
    sget-object v2, Lׅ/ho2;->р:Lׅ/ho2;

    .line 161
    .line 162
    sget-object v3, Lcom/android/billingclient/api/zzcj;->K:Lcom/android/billingclient/api/BillingResult;

    .line 163
    .line 164
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/BillingClientImpl;->m(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;JZ)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 168
    .line 169
    .line 170
    return-object v3

    .line 171
    :cond_7
    :goto_5
    iget-object v15, v5, Lcom/android/billingclient/api/BillingFlowParams;->B:Ljava/lang/String;

    .line 172
    .line 173
    if-nez v15, :cond_8

    .line 174
    .line 175
    iget-object v15, v5, Lcom/android/billingclient/api/BillingFlowParams;->А:Ljava/lang/String;

    .line 176
    .line 177
    if-nez v15, :cond_8

    .line 178
    .line 179
    iget-object v15, v5, Lcom/android/billingclient/api/BillingFlowParams;->A:Lcom/android/billingclient/api/BillingFlowParams$SubscriptionUpdateParams;

    .line 180
    .line 181
    const/16 v16, 0x0

    .line 182
    .line 183
    iget-object v12, v15, Lcom/android/billingclient/api/BillingFlowParams$SubscriptionUpdateParams;->B:Ljava/lang/String;

    .line 184
    .line 185
    if-nez v12, :cond_9

    .line 186
    .line 187
    iget v12, v15, Lcom/android/billingclient/api/BillingFlowParams$SubscriptionUpdateParams;->А:I

    .line 188
    .line 189
    if-nez v12, :cond_9

    .line 190
    .line 191
    iget-boolean v12, v5, Lcom/android/billingclient/api/BillingFlowParams;->В:Z

    .line 192
    .line 193
    if-nez v12, :cond_9

    .line 194
    .line 195
    iget-boolean v12, v5, Lcom/android/billingclient/api/BillingFlowParams;->X:Z

    .line 196
    .line 197
    if-nez v12, :cond_9

    .line 198
    .line 199
    iget-object v12, v5, Lcom/android/billingclient/api/BillingFlowParams;->х:Lׅ/mi2;

    .line 200
    .line 201
    if-eqz v12, :cond_a

    .line 202
    .line 203
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 204
    .line 205
    .line 206
    move-result v15

    .line 207
    :goto_6
    if-ge v0, v15, :cond_a

    .line 208
    .line 209
    invoke-interface {v12, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v17

    .line 213
    check-cast v17, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;

    .line 214
    .line 215
    add-int/lit8 v0, v0, 0x1

    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_8
    const/16 v16, 0x0

    .line 219
    .line 220
    :cond_9
    iget-boolean v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->H:Z

    .line 221
    .line 222
    if-eqz v0, :cond_55

    .line 223
    .line 224
    :cond_a
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-le v0, v8, :cond_c

    .line 229
    .line 230
    iget-boolean v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->O:Z

    .line 231
    .line 232
    if-eqz v0, :cond_b

    .line 233
    .line 234
    goto :goto_7

    .line 235
    :cond_b
    const-string v0, "BillingClient"

    .line 236
    .line 237
    const-string v4, "Current client doesn\'t support multi-item purchases."

    .line 238
    .line 239
    invoke-static {v0, v4}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    move-wide v4, v2

    .line 243
    sget-object v2, Lׅ/ho2;->a:Lׅ/ho2;

    .line 244
    .line 245
    sget-object v3, Lcom/android/billingclient/api/zzcj;->P:Lcom/android/billingclient/api/BillingResult;

    .line 246
    .line 247
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/BillingClientImpl;->m(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;JZ)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 251
    .line 252
    .line 253
    return-object v3

    .line 254
    :cond_c
    :goto_7
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    if-nez v0, :cond_e

    .line 259
    .line 260
    iget-boolean v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->о:Z

    .line 261
    .line 262
    if-eqz v0, :cond_d

    .line 263
    .line 264
    goto :goto_8

    .line 265
    :cond_d
    const-string v0, "BillingClient"

    .line 266
    .line 267
    const-string v4, "Current client doesn\'t support purchases with ProductDetails."

    .line 268
    .line 269
    invoke-static {v0, v4}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    move-wide v4, v2

    .line 273
    sget-object v2, Lׅ/ho2;->b:Lׅ/ho2;

    .line 274
    .line 275
    sget-object v3, Lcom/android/billingclient/api/zzcj;->p:Lcom/android/billingclient/api/BillingResult;

    .line 276
    .line 277
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/BillingClientImpl;->m(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;JZ)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 281
    .line 282
    .line 283
    return-object v3

    .line 284
    :cond_e
    :goto_8
    const-string v0, "."

    .line 285
    .line 286
    const-string v12, "play_pass_subs"

    .line 287
    .line 288
    iget-object v15, v5, Lcom/android/billingclient/api/BillingFlowParams;->х:Lׅ/mi2;

    .line 289
    .line 290
    invoke-virtual {v15}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 291
    .line 292
    .line 293
    move-result v15

    .line 294
    if-eqz v15, :cond_f

    .line 295
    .line 296
    sget-object v0, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 297
    .line 298
    move-wide/from16 v18, v2

    .line 299
    .line 300
    :goto_9
    move-object v3, v0

    .line 301
    goto/16 :goto_10

    .line 302
    .line 303
    :cond_f
    iget-object v15, v5, Lcom/android/billingclient/api/BillingFlowParams;->х:Lׅ/mi2;

    .line 304
    .line 305
    const/4 v8, 0x0

    .line 306
    invoke-interface {v15, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v15

    .line 310
    check-cast v15, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;

    .line 311
    .line 312
    const/4 v8, 0x1

    .line 313
    :goto_a
    iget-object v1, v5, Lcom/android/billingclient/api/BillingFlowParams;->х:Lׅ/mi2;

    .line 314
    .line 315
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    move-wide/from16 v18, v2

    .line 320
    .line 321
    if-ge v8, v1, :cond_12

    .line 322
    .line 323
    iget-object v1, v5, Lcom/android/billingclient/api/BillingFlowParams;->х:Lׅ/mi2;

    .line 324
    .line 325
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    check-cast v1, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;

    .line 330
    .line 331
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    invoke-virtual {v3}, Lcom/android/billingclient/api/ProductDetails;->getProductType()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    invoke-virtual {v15}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 340
    .line 341
    .line 342
    move-result-object v20

    .line 343
    invoke-virtual/range {v20 .. v20}, Lcom/android/billingclient/api/ProductDetails;->getProductType()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v2

    .line 351
    if-nez v2, :cond_11

    .line 352
    .line 353
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    invoke-virtual {v1}, Lcom/android/billingclient/api/ProductDetails;->getProductType()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    invoke-virtual {v1, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v1

    .line 365
    if-eqz v1, :cond_10

    .line 366
    .line 367
    goto :goto_b

    .line 368
    :cond_10
    const-string v0, "All products should have same ProductType."

    .line 369
    .line 370
    const/4 v1, 0x5

    .line 371
    invoke-static {v1, v0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    goto :goto_9

    .line 376
    :cond_11
    :goto_b
    add-int/lit8 v8, v8, 0x1

    .line 377
    .line 378
    move-wide/from16 v2, v18

    .line 379
    .line 380
    goto :goto_a

    .line 381
    :cond_12
    invoke-virtual {v15}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    invoke-virtual {v1}, Lcom/android/billingclient/api/ProductDetails;->zza()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    new-instance v2, Ljava/util/HashMap;

    .line 390
    .line 391
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 392
    .line 393
    .line 394
    new-instance v3, Ljava/util/HashSet;

    .line 395
    .line 396
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 397
    .line 398
    .line 399
    iget-object v8, v5, Lcom/android/billingclient/api/BillingFlowParams;->х:Lׅ/mi2;

    .line 400
    .line 401
    move-object/from16 v20, v3

    .line 402
    .line 403
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 404
    .line 405
    .line 406
    move-result v3

    .line 407
    const/4 v5, 0x0

    .line 408
    :goto_c
    if-ge v5, v3, :cond_18

    .line 409
    .line 410
    invoke-interface {v8, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v22

    .line 414
    move/from16 v23, v3

    .line 415
    .line 416
    move-object/from16 v3, v22

    .line 417
    .line 418
    check-cast v3, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;

    .line 419
    .line 420
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 421
    .line 422
    .line 423
    move-result-object v22

    .line 424
    invoke-virtual/range {v22 .. v22}, Lcom/android/billingclient/api/ProductDetails;->getSubscriptionOfferDetails()Ljava/util/List;

    .line 425
    .line 426
    .line 427
    move-result-object v22

    .line 428
    if-eqz v22, :cond_13

    .line 429
    .line 430
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zzb()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v22

    .line 434
    if-eqz v22, :cond_14

    .line 435
    .line 436
    :cond_13
    move/from16 v22, v5

    .line 437
    .line 438
    const/4 v5, 0x5

    .line 439
    goto :goto_d

    .line 440
    :cond_14
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    invoke-virtual {v0}, Lcom/android/billingclient/api/ProductDetails;->getProductId()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    const-string v1, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: "

    .line 449
    .line 450
    invoke-static {v1, v0}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    const/4 v1, 0x5

    .line 455
    invoke-static {v1, v0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    goto/16 :goto_9

    .line 460
    .line 461
    :goto_d
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 462
    .line 463
    .line 464
    move-result-object v21

    .line 465
    invoke-virtual/range {v21 .. v21}, Lcom/android/billingclient/api/ProductDetails;->getProductId()Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v5

    .line 469
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result v5

    .line 473
    if-eqz v5, :cond_15

    .line 474
    .line 475
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 476
    .line 477
    .line 478
    move-result-object v1

    .line 479
    invoke-virtual {v1}, Lcom/android/billingclient/api/ProductDetails;->getProductId()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v1

    .line 483
    const-string v2, "ProductId can not be duplicated. Invalid product id: "

    .line 484
    .line 485
    invoke-static {v2, v1, v0}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    const/4 v1, 0x5

    .line 490
    invoke-static {v1, v0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    goto/16 :goto_9

    .line 495
    .line 496
    :cond_15
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 497
    .line 498
    .line 499
    move-result-object v5

    .line 500
    invoke-virtual {v5}, Lcom/android/billingclient/api/ProductDetails;->getProductId()Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v5

    .line 504
    invoke-virtual {v2, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    invoke-virtual {v15}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 508
    .line 509
    .line 510
    move-result-object v5

    .line 511
    invoke-virtual {v5}, Lcom/android/billingclient/api/ProductDetails;->getProductType()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v5

    .line 515
    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    move-result v5

    .line 519
    if-nez v5, :cond_17

    .line 520
    .line 521
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 522
    .line 523
    .line 524
    move-result-object v5

    .line 525
    invoke-virtual {v5}, Lcom/android/billingclient/api/ProductDetails;->getProductType()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v5

    .line 529
    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v5

    .line 533
    if-nez v5, :cond_17

    .line 534
    .line 535
    invoke-virtual {v3}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 536
    .line 537
    .line 538
    move-result-object v3

    .line 539
    invoke-virtual {v3}, Lcom/android/billingclient/api/ProductDetails;->zza()Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v3

    .line 543
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 544
    .line 545
    .line 546
    move-result v3

    .line 547
    if-eqz v3, :cond_16

    .line 548
    .line 549
    goto :goto_e

    .line 550
    :cond_16
    const-string v0, "All products must have the same package name."

    .line 551
    .line 552
    const/4 v1, 0x5

    .line 553
    invoke-static {v1, v0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    goto/16 :goto_9

    .line 558
    .line 559
    :cond_17
    :goto_e
    add-int/lit8 v5, v22, 0x1

    .line 560
    .line 561
    move/from16 v3, v23

    .line 562
    .line 563
    goto/16 :goto_c

    .line 564
    .line 565
    :cond_18
    invoke-virtual/range {v20 .. v20}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 566
    .line 567
    .line 568
    move-result-object v1

    .line 569
    :cond_19
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 570
    .line 571
    .line 572
    move-result v3

    .line 573
    if-eqz v3, :cond_1a

    .line 574
    .line 575
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 576
    .line 577
    .line 578
    move-result-object v3

    .line 579
    check-cast v3, Ljava/lang/String;

    .line 580
    .line 581
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    move-result v5

    .line 585
    if-eqz v5, :cond_19

    .line 586
    .line 587
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 588
    .line 589
    .line 590
    move-result-object v1

    .line 591
    check-cast v1, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;

    .line 592
    .line 593
    const-string v1, "OldProductId must not be one of the products to be purchased. Invalid old product id: "

    .line 594
    .line 595
    invoke-static {v1, v3, v0}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v0

    .line 599
    const/4 v1, 0x5

    .line 600
    invoke-static {v1, v0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 601
    .line 602
    .line 603
    move-result-object v0

    .line 604
    goto/16 :goto_9

    .line 605
    .line 606
    :cond_1a
    invoke-virtual {v15}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 607
    .line 608
    .line 609
    move-result-object v0

    .line 610
    invoke-virtual {v0}, Lcom/android/billingclient/api/ProductDetails;->getOneTimePurchaseOfferDetailsList()Ljava/util/List;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    invoke-virtual {v15}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zzb()Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v1

    .line 618
    if-eqz v1, :cond_1d

    .line 619
    .line 620
    if-eqz v0, :cond_1d

    .line 621
    .line 622
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    :cond_1b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 627
    .line 628
    .line 629
    move-result v2

    .line 630
    if-eqz v2, :cond_1c

    .line 631
    .line 632
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    move-result-object v2

    .line 636
    check-cast v2, Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;

    .line 637
    .line 638
    invoke-virtual {v2}, Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;->getOfferToken()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v3

    .line 642
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 643
    .line 644
    .line 645
    move-result v3

    .line 646
    if-eqz v3, :cond_1b

    .line 647
    .line 648
    goto :goto_f

    .line 649
    :cond_1c
    move-object/from16 v2, v16

    .line 650
    .line 651
    :goto_f
    if-eqz v2, :cond_1d

    .line 652
    .line 653
    invoke-virtual {v2}, Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;->zza()Lcom/android/billingclient/api/zzcs;

    .line 654
    .line 655
    .line 656
    move-result-object v0

    .line 657
    if-eqz v0, :cond_1d

    .line 658
    .line 659
    const-string v0, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay."

    .line 660
    .line 661
    const/4 v1, 0x5

    .line 662
    invoke-static {v1, v0}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    goto/16 :goto_9

    .line 667
    .line 668
    :cond_1d
    sget-object v0, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 669
    .line 670
    goto/16 :goto_9

    .line 671
    .line 672
    :goto_10
    sget-object v0, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 673
    .line 674
    if-eq v3, v0, :cond_1e

    .line 675
    .line 676
    sget-object v2, Lׅ/ho2;->Y0:Lׅ/ho2;

    .line 677
    .line 678
    move-object/from16 v1, p0

    .line 679
    .line 680
    move-wide/from16 v4, v18

    .line 681
    .line 682
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/BillingClientImpl;->m(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;JZ)V

    .line 683
    .line 684
    .line 685
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 686
    .line 687
    .line 688
    return-object v3

    .line 689
    :cond_1e
    move-object/from16 v1, p0

    .line 690
    .line 691
    move-wide/from16 v2, v18

    .line 692
    .line 693
    iget-boolean v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->H:Z

    .line 694
    .line 695
    if-eqz v0, :cond_4d

    .line 696
    .line 697
    iget-boolean v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->P:Z

    .line 698
    .line 699
    iget-boolean v5, v1, Lcom/android/billingclient/api/BillingClientImpl;->C:Z

    .line 700
    .line 701
    iget-object v8, v1, Lcom/android/billingclient/api/BillingClientImpl;->e:Lcom/android/billingclient/api/PendingPurchasesParams;

    .line 702
    .line 703
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 704
    .line 705
    .line 706
    iget-boolean v8, v8, Lcom/android/billingclient/api/PendingPurchasesParams;->В:Z

    .line 707
    .line 708
    iget-boolean v12, v1, Lcom/android/billingclient/api/BillingClientImpl;->g:Z

    .line 709
    .line 710
    iget-object v15, v1, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 711
    .line 712
    move/from16 v18, v0

    .line 713
    .line 714
    iget-object v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 715
    .line 716
    move/from16 v19, v5

    .line 717
    .line 718
    iget-object v5, v1, Lcom/android/billingclient/api/BillingClientImpl;->j:Ljava/lang/Long;

    .line 719
    .line 720
    move/from16 v20, v6

    .line 721
    .line 722
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 723
    .line 724
    .line 725
    move-result-wide v5

    .line 726
    move/from16 v21, v8

    .line 727
    .line 728
    iget-object v8, v1, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 729
    .line 730
    invoke-virtual {v8}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    sget v8, Lׅ/zi2;->В:I

    .line 734
    .line 735
    new-instance v8, Landroid/os/Bundle;

    .line 736
    .line 737
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 738
    .line 739
    .line 740
    invoke-static {v8, v15, v0, v5, v6}, Lׅ/zi2;->B(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)V

    .line 741
    .line 742
    .line 743
    const-string v0, "billingClientTransactionId"

    .line 744
    .line 745
    invoke-virtual {v8, v0, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 746
    .line 747
    .line 748
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzb()I

    .line 749
    .line 750
    .line 751
    move-result v0

    .line 752
    if-eqz v0, :cond_1f

    .line 753
    .line 754
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzb()I

    .line 755
    .line 756
    .line 757
    move-result v0

    .line 758
    const-string v5, "prorationMode"

    .line 759
    .line 760
    invoke-virtual {v8, v5, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 761
    .line 762
    .line 763
    :cond_1f
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zze()Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    move-result-object v0

    .line 767
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 768
    .line 769
    .line 770
    move-result v0

    .line 771
    if-nez v0, :cond_20

    .line 772
    .line 773
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zze()Ljava/lang/String;

    .line 774
    .line 775
    .line 776
    move-result-object v0

    .line 777
    const-string v5, "accountId"

    .line 778
    .line 779
    invoke-virtual {v8, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 780
    .line 781
    .line 782
    :cond_20
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzf()Ljava/lang/String;

    .line 783
    .line 784
    .line 785
    move-result-object v0

    .line 786
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 787
    .line 788
    .line 789
    move-result v0

    .line 790
    if-nez v0, :cond_21

    .line 791
    .line 792
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzf()Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v0

    .line 796
    const-string v5, "obfuscatedProfileId"

    .line 797
    .line 798
    invoke-virtual {v8, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 799
    .line 800
    .line 801
    :cond_21
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzs()Z

    .line 802
    .line 803
    .line 804
    move-result v0

    .line 805
    if-eqz v0, :cond_22

    .line 806
    .line 807
    const-string v0, "isOfferPersonalizedByDeveloper"

    .line 808
    .line 809
    const/4 v5, 0x1

    .line 810
    invoke-virtual {v8, v0, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 811
    .line 812
    .line 813
    :cond_22
    invoke-static/range {v16 .. v16}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 814
    .line 815
    .line 816
    move-result v0

    .line 817
    if-nez v0, :cond_23

    .line 818
    .line 819
    new-instance v0, Ljava/util/ArrayList;

    .line 820
    .line 821
    filled-new-array/range {v16 .. v16}, [Ljava/lang/String;

    .line 822
    .line 823
    .line 824
    move-result-object v5

    .line 825
    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 826
    .line 827
    .line 828
    move-result-object v5

    .line 829
    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 830
    .line 831
    .line 832
    const-string v5, "skusToReplace"

    .line 833
    .line 834
    invoke-virtual {v8, v5, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 835
    .line 836
    .line 837
    :cond_23
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzh()Ljava/lang/String;

    .line 838
    .line 839
    .line 840
    move-result-object v0

    .line 841
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 842
    .line 843
    .line 844
    move-result v0

    .line 845
    if-nez v0, :cond_24

    .line 846
    .line 847
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzh()Ljava/lang/String;

    .line 848
    .line 849
    .line 850
    move-result-object v0

    .line 851
    const-string v5, "oldSkuPurchaseToken"

    .line 852
    .line 853
    invoke-virtual {v8, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 854
    .line 855
    .line 856
    :cond_24
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzg()Ljava/lang/String;

    .line 857
    .line 858
    .line 859
    invoke-static/range {v16 .. v16}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 860
    .line 861
    .line 862
    move-result v0

    .line 863
    if-nez v0, :cond_25

    .line 864
    .line 865
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzg()Ljava/lang/String;

    .line 866
    .line 867
    .line 868
    const-string v0, "oldSkuPurchaseId"

    .line 869
    .line 870
    move-object/from16 v5, v16

    .line 871
    .line 872
    invoke-virtual {v8, v0, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 873
    .line 874
    .line 875
    goto :goto_11

    .line 876
    :cond_25
    move-object/from16 v5, v16

    .line 877
    .line 878
    :goto_11
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzi()Ljava/lang/String;

    .line 879
    .line 880
    .line 881
    move-result-object v0

    .line 882
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 883
    .line 884
    .line 885
    move-result v0

    .line 886
    if-nez v0, :cond_26

    .line 887
    .line 888
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzi()Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v0

    .line 892
    const-string v6, "originalExternalTransactionId"

    .line 893
    .line 894
    invoke-virtual {v8, v6, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 895
    .line 896
    .line 897
    :cond_26
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 898
    .line 899
    .line 900
    move-result v0

    .line 901
    if-nez v0, :cond_27

    .line 902
    .line 903
    const-string v0, "paymentsPurchaseParams"

    .line 904
    .line 905
    invoke-virtual {v8, v0, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 906
    .line 907
    .line 908
    :cond_27
    if-eqz v18, :cond_28

    .line 909
    .line 910
    const-string v0, "enablePendingPurchases"

    .line 911
    .line 912
    const/4 v5, 0x1

    .line 913
    invoke-virtual {v8, v0, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 914
    .line 915
    .line 916
    goto :goto_12

    .line 917
    :cond_28
    const/4 v5, 0x1

    .line 918
    :goto_12
    if-eqz v19, :cond_29

    .line 919
    .line 920
    if-eqz v21, :cond_29

    .line 921
    .line 922
    const-string v0, "enablePendingPurchaseForSubscriptions"

    .line 923
    .line 924
    invoke-virtual {v8, v0, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 925
    .line 926
    .line 927
    :cond_29
    if-eqz v12, :cond_2a

    .line 928
    .line 929
    const-string v0, "enableAlternativeBilling"

    .line 930
    .line 931
    invoke-virtual {v8, v0, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 932
    .line 933
    .line 934
    :cond_2a
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzc()J

    .line 935
    .line 936
    .line 937
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zza()I

    .line 938
    .line 939
    .line 940
    new-instance v0, Ljava/util/ArrayList;

    .line 941
    .line 942
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 943
    .line 944
    .line 945
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/BillingFlowParams;->zzk()Ljava/util/List;

    .line 946
    .line 947
    .line 948
    move-result-object v5

    .line 949
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 950
    .line 951
    .line 952
    move-result-object v5

    .line 953
    :goto_13
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 954
    .line 955
    .line 956
    move-result v6

    .line 957
    if-eqz v6, :cond_2b

    .line 958
    .line 959
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 960
    .line 961
    .line 962
    move-result-object v6

    .line 963
    check-cast v6, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;

    .line 964
    .line 965
    goto :goto_13

    .line 966
    :cond_2b
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 967
    .line 968
    .line 969
    move-result v5

    .line 970
    if-nez v5, :cond_2c

    .line 971
    .line 972
    invoke-static {}, Lׅ/lk2;->H()Lׅ/kk2;

    .line 973
    .line 974
    .line 975
    move-result-object v5

    .line 976
    invoke-virtual {v5}, Lׅ/rl2;->А()V

    .line 977
    .line 978
    .line 979
    iget-object v6, v5, Lׅ/rl2;->A:Lׅ/tl2;

    .line 980
    .line 981
    check-cast v6, Lׅ/lk2;

    .line 982
    .line 983
    invoke-static {v6, v0}, Lׅ/lk2;->Р(Lׅ/lk2;Ljava/util/ArrayList;)V

    .line 984
    .line 985
    .line 986
    invoke-virtual {v5}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 987
    .line 988
    .line 989
    move-result-object v0

    .line 990
    check-cast v0, Lׅ/lk2;

    .line 991
    .line 992
    invoke-virtual {v0}, Lׅ/pk2;->В()[B

    .line 993
    .line 994
    .line 995
    move-result-object v0

    .line 996
    const-string v5, "subscriptionProductReplacementParamsList"

    .line 997
    .line 998
    invoke-virtual {v8, v5, v0}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 999
    .line 1000
    .line 1001
    :cond_2c
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1002
    .line 1003
    .line 1004
    move-result v0

    .line 1005
    if-nez v0, :cond_37

    .line 1006
    .line 1007
    new-instance v0, Ljava/util/ArrayList;

    .line 1008
    .line 1009
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1010
    .line 1011
    .line 1012
    new-instance v5, Ljava/util/ArrayList;

    .line 1013
    .line 1014
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 1015
    .line 1016
    .line 1017
    new-instance v6, Ljava/util/ArrayList;

    .line 1018
    .line 1019
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 1020
    .line 1021
    .line 1022
    new-instance v12, Ljava/util/ArrayList;

    .line 1023
    .line 1024
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 1025
    .line 1026
    .line 1027
    new-instance v15, Ljava/util/ArrayList;

    .line 1028
    .line 1029
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 1030
    .line 1031
    .line 1032
    move-wide/from16 v18, v2

    .line 1033
    .line 1034
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 1035
    .line 1036
    .line 1037
    move-result v2

    .line 1038
    const/4 v3, 0x0

    .line 1039
    const/16 v21, 0x0

    .line 1040
    .line 1041
    const/16 v22, 0x0

    .line 1042
    .line 1043
    const/16 v23, 0x0

    .line 1044
    .line 1045
    const/16 v24, 0x0

    .line 1046
    .line 1047
    :goto_14
    if-ge v3, v2, :cond_2f

    .line 1048
    .line 1049
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v25

    .line 1053
    add-int/lit8 v3, v3, 0x1

    .line 1054
    .line 1055
    move/from16 v26, v2

    .line 1056
    .line 1057
    move-object/from16 v2, v25

    .line 1058
    .line 1059
    check-cast v2, Lcom/android/billingclient/api/SkuDetails;

    .line 1060
    .line 1061
    move/from16 v25, v3

    .line 1062
    .line 1063
    iget-object v3, v2, Lcom/android/billingclient/api/SkuDetails;->B:Lorg/json/JSONObject;

    .line 1064
    .line 1065
    move-object/from16 v27, v10

    .line 1066
    .line 1067
    const-string v10, "skuDetailsToken"

    .line 1068
    .line 1069
    invoke-virtual {v3, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v3

    .line 1073
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 1074
    .line 1075
    .line 1076
    move-result v3

    .line 1077
    if-nez v3, :cond_2d

    .line 1078
    .line 1079
    iget-object v3, v2, Lcom/android/billingclient/api/SkuDetails;->B:Lorg/json/JSONObject;

    .line 1080
    .line 1081
    const-string v10, "skuDetailsToken"

    .line 1082
    .line 1083
    invoke-virtual {v3, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v3

    .line 1087
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1088
    .line 1089
    .line 1090
    :cond_2d
    invoke-virtual {v2}, Lcom/android/billingclient/api/SkuDetails;->zzc()Ljava/lang/String;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v3

    .line 1094
    invoke-virtual {v2}, Lcom/android/billingclient/api/SkuDetails;->zzb()Ljava/lang/String;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v10

    .line 1098
    invoke-virtual {v2}, Lcom/android/billingclient/api/SkuDetails;->zza()I

    .line 1099
    .line 1100
    .line 1101
    move-result v28

    .line 1102
    invoke-virtual {v2}, Lcom/android/billingclient/api/SkuDetails;->zze()Ljava/lang/String;

    .line 1103
    .line 1104
    .line 1105
    move-result-object v2

    .line 1106
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1107
    .line 1108
    .line 1109
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1110
    .line 1111
    .line 1112
    move-result v3

    .line 1113
    const/16 v17, 0x1

    .line 1114
    .line 1115
    xor-int/lit8 v3, v3, 0x1

    .line 1116
    .line 1117
    or-int v24, v24, v3

    .line 1118
    .line 1119
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1120
    .line 1121
    .line 1122
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1123
    .line 1124
    .line 1125
    move-result v3

    .line 1126
    xor-int/lit8 v3, v3, 0x1

    .line 1127
    .line 1128
    or-int v21, v21, v3

    .line 1129
    .line 1130
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v3

    .line 1134
    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1135
    .line 1136
    .line 1137
    if-eqz v28, :cond_2e

    .line 1138
    .line 1139
    const/4 v3, 0x1

    .line 1140
    goto :goto_15

    .line 1141
    :cond_2e
    const/4 v3, 0x0

    .line 1142
    :goto_15
    or-int v22, v22, v3

    .line 1143
    .line 1144
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1145
    .line 1146
    .line 1147
    move-result v3

    .line 1148
    xor-int/lit8 v3, v3, 0x1

    .line 1149
    .line 1150
    or-int v23, v23, v3

    .line 1151
    .line 1152
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1153
    .line 1154
    .line 1155
    move/from16 v3, v25

    .line 1156
    .line 1157
    move/from16 v2, v26

    .line 1158
    .line 1159
    move-object/from16 v10, v27

    .line 1160
    .line 1161
    goto :goto_14

    .line 1162
    :cond_2f
    move-object/from16 v27, v10

    .line 1163
    .line 1164
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1165
    .line 1166
    .line 1167
    move-result v2

    .line 1168
    if-nez v2, :cond_30

    .line 1169
    .line 1170
    const-string v2, "skuDetailsTokens"

    .line 1171
    .line 1172
    invoke-virtual {v8, v2, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1173
    .line 1174
    .line 1175
    :cond_30
    if-eqz v24, :cond_31

    .line 1176
    .line 1177
    const-string v0, "SKU_OFFER_ID_TOKEN_LIST"

    .line 1178
    .line 1179
    invoke-virtual {v8, v0, v5}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1180
    .line 1181
    .line 1182
    :cond_31
    if-eqz v21, :cond_32

    .line 1183
    .line 1184
    const-string v0, "SKU_OFFER_ID_LIST"

    .line 1185
    .line 1186
    invoke-virtual {v8, v0, v6}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1187
    .line 1188
    .line 1189
    :cond_32
    if-eqz v22, :cond_33

    .line 1190
    .line 1191
    const-string v0, "SKU_OFFER_TYPE_LIST"

    .line 1192
    .line 1193
    invoke-virtual {v8, v0, v12}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1194
    .line 1195
    .line 1196
    :cond_33
    if-eqz v23, :cond_34

    .line 1197
    .line 1198
    const-string v0, "SKU_SERIALIZED_DOCID_LIST"

    .line 1199
    .line 1200
    invoke-virtual {v8, v0, v15}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1201
    .line 1202
    .line 1203
    :cond_34
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1204
    .line 1205
    .line 1206
    move-result v0

    .line 1207
    const/4 v5, 0x1

    .line 1208
    if-le v0, v5, :cond_36

    .line 1209
    .line 1210
    new-instance v0, Ljava/util/ArrayList;

    .line 1211
    .line 1212
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1213
    .line 1214
    .line 1215
    move-result v2

    .line 1216
    add-int/lit8 v2, v2, -0x1

    .line 1217
    .line 1218
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 1219
    .line 1220
    .line 1221
    new-instance v2, Ljava/util/ArrayList;

    .line 1222
    .line 1223
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1224
    .line 1225
    .line 1226
    move-result v3

    .line 1227
    add-int/lit8 v3, v3, -0x1

    .line 1228
    .line 1229
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 1230
    .line 1231
    .line 1232
    const/4 v3, 0x1

    .line 1233
    :goto_16
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1234
    .line 1235
    .line 1236
    move-result v6

    .line 1237
    if-ge v3, v6, :cond_35

    .line 1238
    .line 1239
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1240
    .line 1241
    .line 1242
    move-result-object v6

    .line 1243
    check-cast v6, Lcom/android/billingclient/api/SkuDetails;

    .line 1244
    .line 1245
    invoke-virtual {v6}, Lcom/android/billingclient/api/SkuDetails;->getSku()Ljava/lang/String;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v6

    .line 1249
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1250
    .line 1251
    .line 1252
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1253
    .line 1254
    .line 1255
    move-result-object v6

    .line 1256
    check-cast v6, Lcom/android/billingclient/api/SkuDetails;

    .line 1257
    .line 1258
    invoke-virtual {v6}, Lcom/android/billingclient/api/SkuDetails;->getType()Ljava/lang/String;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v6

    .line 1262
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1263
    .line 1264
    .line 1265
    add-int/lit8 v3, v3, 0x1

    .line 1266
    .line 1267
    goto :goto_16

    .line 1268
    :cond_35
    const-string v3, "additionalSkus"

    .line 1269
    .line 1270
    invoke-virtual {v8, v3, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1271
    .line 1272
    .line 1273
    const-string v0, "additionalSkuTypes"

    .line 1274
    .line 1275
    invoke-virtual {v8, v0, v2}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1276
    .line 1277
    .line 1278
    :cond_36
    move-object/from16 v21, v11

    .line 1279
    .line 1280
    goto/16 :goto_1a

    .line 1281
    .line 1282
    :cond_37
    move-wide/from16 v18, v2

    .line 1283
    .line 1284
    move-object/from16 v27, v10

    .line 1285
    .line 1286
    const/4 v5, 0x1

    .line 1287
    new-instance v0, Ljava/util/ArrayList;

    .line 1288
    .line 1289
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 1290
    .line 1291
    .line 1292
    move-result v2

    .line 1293
    add-int/lit8 v2, v2, -0x1

    .line 1294
    .line 1295
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 1296
    .line 1297
    .line 1298
    new-instance v2, Ljava/util/ArrayList;

    .line 1299
    .line 1300
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 1301
    .line 1302
    .line 1303
    move-result v3

    .line 1304
    add-int/lit8 v3, v3, -0x1

    .line 1305
    .line 1306
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 1307
    .line 1308
    .line 1309
    new-instance v3, Ljava/util/ArrayList;

    .line 1310
    .line 1311
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 1312
    .line 1313
    .line 1314
    new-instance v4, Ljava/util/ArrayList;

    .line 1315
    .line 1316
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 1317
    .line 1318
    .line 1319
    new-instance v6, Ljava/util/ArrayList;

    .line 1320
    .line 1321
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 1322
    .line 1323
    .line 1324
    new-instance v10, Ljava/util/ArrayList;

    .line 1325
    .line 1326
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 1327
    .line 1328
    .line 1329
    const/4 v12, 0x0

    .line 1330
    :goto_17
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 1331
    .line 1332
    .line 1333
    move-result v15

    .line 1334
    if-ge v12, v15, :cond_3e

    .line 1335
    .line 1336
    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1337
    .line 1338
    .line 1339
    move-result-object v15

    .line 1340
    check-cast v15, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;

    .line 1341
    .line 1342
    invoke-virtual {v15}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 1343
    .line 1344
    .line 1345
    move-result-object v5

    .line 1346
    move-object/from16 v21, v11

    .line 1347
    .line 1348
    iget-object v11, v5, Lcom/android/billingclient/api/ProductDetails;->x:Ljava/lang/String;

    .line 1349
    .line 1350
    invoke-virtual {v11}, Ljava/lang/String;->isEmpty()Z

    .line 1351
    .line 1352
    .line 1353
    move-result v11

    .line 1354
    if-nez v11, :cond_38

    .line 1355
    .line 1356
    iget-object v11, v5, Lcom/android/billingclient/api/ProductDetails;->x:Ljava/lang/String;

    .line 1357
    .line 1358
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1359
    .line 1360
    .line 1361
    :cond_38
    invoke-virtual {v15}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zzb()Ljava/lang/String;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v11

    .line 1365
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1366
    .line 1367
    .line 1368
    invoke-virtual {v5}, Lcom/android/billingclient/api/ProductDetails;->zzc()Ljava/lang/String;

    .line 1369
    .line 1370
    .line 1371
    move-result-object v11

    .line 1372
    iget-object v15, v5, Lcom/android/billingclient/api/ProductDetails;->К:Ljava/util/ArrayList;

    .line 1373
    .line 1374
    if-eqz v15, :cond_3a

    .line 1375
    .line 1376
    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1377
    .line 1378
    .line 1379
    move-result v15

    .line 1380
    if-nez v15, :cond_3a

    .line 1381
    .line 1382
    iget-object v5, v5, Lcom/android/billingclient/api/ProductDetails;->К:Ljava/util/ArrayList;

    .line 1383
    .line 1384
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 1385
    .line 1386
    .line 1387
    move-result v15

    .line 1388
    move-object/from16 v22, v11

    .line 1389
    .line 1390
    const/4 v11, 0x0

    .line 1391
    :goto_18
    if-ge v11, v15, :cond_3b

    .line 1392
    .line 1393
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1394
    .line 1395
    .line 1396
    move-result-object v23

    .line 1397
    add-int/lit8 v11, v11, 0x1

    .line 1398
    .line 1399
    move-object/from16 v24, v5

    .line 1400
    .line 1401
    move-object/from16 v5, v23

    .line 1402
    .line 1403
    check-cast v5, Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;

    .line 1404
    .line 1405
    move/from16 v23, v11

    .line 1406
    .line 1407
    iget-object v11, v5, Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;->K:Ljava/lang/String;

    .line 1408
    .line 1409
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1410
    .line 1411
    .line 1412
    move-result v11

    .line 1413
    if-nez v11, :cond_39

    .line 1414
    .line 1415
    iget-object v11, v5, Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;->K:Ljava/lang/String;

    .line 1416
    .line 1417
    goto :goto_19

    .line 1418
    :cond_39
    move/from16 v11, v23

    .line 1419
    .line 1420
    move-object/from16 v5, v24

    .line 1421
    .line 1422
    goto :goto_18

    .line 1423
    :cond_3a
    move-object/from16 v22, v11

    .line 1424
    .line 1425
    :cond_3b
    move-object/from16 v11, v22

    .line 1426
    .line 1427
    :goto_19
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1428
    .line 1429
    .line 1430
    move-result v5

    .line 1431
    if-nez v5, :cond_3c

    .line 1432
    .line 1433
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1434
    .line 1435
    .line 1436
    :cond_3c
    if-lez v12, :cond_3d

    .line 1437
    .line 1438
    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1439
    .line 1440
    .line 1441
    move-result-object v5

    .line 1442
    check-cast v5, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;

    .line 1443
    .line 1444
    invoke-virtual {v5}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v5

    .line 1448
    invoke-virtual {v5}, Lcom/android/billingclient/api/ProductDetails;->getProductId()Ljava/lang/String;

    .line 1449
    .line 1450
    .line 1451
    move-result-object v5

    .line 1452
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1453
    .line 1454
    .line 1455
    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v5

    .line 1459
    check-cast v5, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;

    .line 1460
    .line 1461
    invoke-virtual {v5}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 1462
    .line 1463
    .line 1464
    move-result-object v5

    .line 1465
    invoke-virtual {v5}, Lcom/android/billingclient/api/ProductDetails;->getProductType()Ljava/lang/String;

    .line 1466
    .line 1467
    .line 1468
    move-result-object v5

    .line 1469
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1470
    .line 1471
    .line 1472
    :cond_3d
    add-int/lit8 v12, v12, 0x1

    .line 1473
    .line 1474
    move-object/from16 v11, v21

    .line 1475
    .line 1476
    const/4 v5, 0x1

    .line 1477
    goto/16 :goto_17

    .line 1478
    .line 1479
    :cond_3e
    move-object/from16 v21, v11

    .line 1480
    .line 1481
    const-string v5, "SKU_OFFER_ID_TOKEN_LIST"

    .line 1482
    .line 1483
    invoke-virtual {v8, v5, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1484
    .line 1485
    .line 1486
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1487
    .line 1488
    .line 1489
    move-result v4

    .line 1490
    if-nez v4, :cond_3f

    .line 1491
    .line 1492
    const-string v4, "autoPayBalanceThresholdList"

    .line 1493
    .line 1494
    invoke-virtual {v8, v4, v10}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1495
    .line 1496
    .line 1497
    :cond_3f
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1498
    .line 1499
    .line 1500
    move-result v4

    .line 1501
    if-nez v4, :cond_40

    .line 1502
    .line 1503
    const-string v4, "skuDetailsTokens"

    .line 1504
    .line 1505
    invoke-virtual {v8, v4, v3}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1506
    .line 1507
    .line 1508
    :cond_40
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1509
    .line 1510
    .line 1511
    move-result v3

    .line 1512
    if-nez v3, :cond_41

    .line 1513
    .line 1514
    const-string v3, "SKU_SERIALIZED_DOCID_LIST"

    .line 1515
    .line 1516
    invoke-virtual {v8, v3, v6}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1517
    .line 1518
    .line 1519
    :cond_41
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1520
    .line 1521
    .line 1522
    move-result v3

    .line 1523
    if-nez v3, :cond_42

    .line 1524
    .line 1525
    const-string v3, "additionalSkus"

    .line 1526
    .line 1527
    invoke-virtual {v8, v3, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1528
    .line 1529
    .line 1530
    const-string v0, "additionalSkuTypes"

    .line 1531
    .line 1532
    invoke-virtual {v8, v0, v2}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1533
    .line 1534
    .line 1535
    :cond_42
    :goto_1a
    const-string v0, "SKU_OFFER_ID_TOKEN_LIST"

    .line 1536
    .line 1537
    invoke-virtual {v8, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 1538
    .line 1539
    .line 1540
    move-result v0

    .line 1541
    if-eqz v0, :cond_44

    .line 1542
    .line 1543
    iget-boolean v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->p:Z

    .line 1544
    .line 1545
    if-eqz v0, :cond_43

    .line 1546
    .line 1547
    goto :goto_1b

    .line 1548
    :cond_43
    sget-object v2, Lׅ/ho2;->d:Lׅ/ho2;

    .line 1549
    .line 1550
    sget-object v3, Lcom/android/billingclient/api/zzcj;->р:Lcom/android/billingclient/api/BillingResult;

    .line 1551
    .line 1552
    move-wide/from16 v4, v18

    .line 1553
    .line 1554
    move/from16 v6, v20

    .line 1555
    .line 1556
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/BillingClientImpl;->m(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;JZ)V

    .line 1557
    .line 1558
    .line 1559
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 1560
    .line 1561
    .line 1562
    return-object v3

    .line 1563
    :cond_44
    :goto_1b
    if-eqz v27, :cond_45

    .line 1564
    .line 1565
    invoke-virtual/range {v27 .. v27}, Lcom/android/billingclient/api/SkuDetails;->zzd()Ljava/lang/String;

    .line 1566
    .line 1567
    .line 1568
    move-result-object v0

    .line 1569
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1570
    .line 1571
    .line 1572
    move-result v0

    .line 1573
    if-nez v0, :cond_45

    .line 1574
    .line 1575
    invoke-virtual/range {v27 .. v27}, Lcom/android/billingclient/api/SkuDetails;->zzd()Ljava/lang/String;

    .line 1576
    .line 1577
    .line 1578
    move-result-object v0

    .line 1579
    const-string v2, "skuPackageName"

    .line 1580
    .line 1581
    invoke-virtual {v8, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1582
    .line 1583
    .line 1584
    :goto_1c
    const/4 v10, 0x0

    .line 1585
    const/16 v17, 0x1

    .line 1586
    .line 1587
    goto :goto_1d

    .line 1588
    :cond_45
    if-eqz v21, :cond_46

    .line 1589
    .line 1590
    invoke-virtual/range {v21 .. v21}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 1591
    .line 1592
    .line 1593
    move-result-object v0

    .line 1594
    invoke-virtual {v0}, Lcom/android/billingclient/api/ProductDetails;->zza()Ljava/lang/String;

    .line 1595
    .line 1596
    .line 1597
    move-result-object v0

    .line 1598
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1599
    .line 1600
    .line 1601
    move-result v0

    .line 1602
    if-nez v0, :cond_46

    .line 1603
    .line 1604
    invoke-virtual/range {v21 .. v21}, Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams;->zza()Lcom/android/billingclient/api/ProductDetails;

    .line 1605
    .line 1606
    .line 1607
    move-result-object v0

    .line 1608
    invoke-virtual {v0}, Lcom/android/billingclient/api/ProductDetails;->zza()Ljava/lang/String;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v0

    .line 1612
    const-string v2, "skuPackageName"

    .line 1613
    .line 1614
    invoke-virtual {v8, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1615
    .line 1616
    .line 1617
    goto :goto_1c

    .line 1618
    :cond_46
    const/4 v10, 0x0

    .line 1619
    const/16 v17, 0x0

    .line 1620
    .line 1621
    :goto_1d
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1622
    .line 1623
    .line 1624
    move-result v0

    .line 1625
    if-nez v0, :cond_47

    .line 1626
    .line 1627
    const-string v0, "accountName"

    .line 1628
    .line 1629
    invoke-virtual {v8, v0, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1630
    .line 1631
    .line 1632
    :cond_47
    invoke-virtual {v7}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 1633
    .line 1634
    .line 1635
    move-result-object v0

    .line 1636
    if-nez v0, :cond_48

    .line 1637
    .line 1638
    const-string v0, "BillingClient"

    .line 1639
    .line 1640
    const-string v2, "Activity\'s intent is null."

    .line 1641
    .line 1642
    invoke-static {v0, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 1643
    .line 1644
    .line 1645
    goto :goto_1e

    .line 1646
    :cond_48
    const-string v2, "PROXY_PACKAGE"

    .line 1647
    .line 1648
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1649
    .line 1650
    .line 1651
    move-result-object v2

    .line 1652
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1653
    .line 1654
    .line 1655
    move-result v2

    .line 1656
    if-nez v2, :cond_49

    .line 1657
    .line 1658
    const-string v2, "PROXY_PACKAGE"

    .line 1659
    .line 1660
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1661
    .line 1662
    .line 1663
    move-result-object v0

    .line 1664
    const-string v2, "proxyPackage"

    .line 1665
    .line 1666
    invoke-virtual {v8, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1667
    .line 1668
    .line 1669
    :try_start_1
    iget-object v2, v1, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 1670
    .line 1671
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 1672
    .line 1673
    .line 1674
    move-result-object v2

    .line 1675
    const/4 v3, 0x0

    .line 1676
    invoke-virtual {v2, v0, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 1677
    .line 1678
    .line 1679
    move-result-object v0

    .line 1680
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 1681
    .line 1682
    const-string v2, "proxyPackageVersion"

    .line 1683
    .line 1684
    invoke-virtual {v8, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 1685
    .line 1686
    .line 1687
    goto :goto_1e

    .line 1688
    :catch_0
    const-string v0, "proxyPackageVersion"

    .line 1689
    .line 1690
    const-string v2, "package not found"

    .line 1691
    .line 1692
    invoke-virtual {v8, v0, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1693
    .line 1694
    .line 1695
    :cond_49
    :goto_1e
    iget-boolean v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->о:Z

    .line 1696
    .line 1697
    if-eqz v0, :cond_4a

    .line 1698
    .line 1699
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 1700
    .line 1701
    .line 1702
    move-result v0

    .line 1703
    if-nez v0, :cond_4a

    .line 1704
    .line 1705
    const/16 v0, 0x11

    .line 1706
    .line 1707
    const/16 v2, 0x11

    .line 1708
    .line 1709
    goto :goto_1f

    .line 1710
    :cond_4a
    iget-boolean v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->О:Z

    .line 1711
    .line 1712
    if-eqz v0, :cond_4b

    .line 1713
    .line 1714
    if-eqz v17, :cond_4b

    .line 1715
    .line 1716
    const/16 v0, 0xf

    .line 1717
    .line 1718
    const/16 v2, 0xf

    .line 1719
    .line 1720
    goto :goto_1f

    .line 1721
    :cond_4b
    iget-boolean v0, v1, Lcom/android/billingclient/api/BillingClientImpl;->P:Z

    .line 1722
    .line 1723
    if-eqz v0, :cond_4c

    .line 1724
    .line 1725
    const/16 v0, 0x9

    .line 1726
    .line 1727
    const/16 v2, 0x9

    .line 1728
    .line 1729
    goto :goto_1f

    .line 1730
    :cond_4c
    const/4 v0, 0x6

    .line 1731
    const/4 v2, 0x6

    .line 1732
    :goto_1f
    new-instance v0, Lcom/android/billingclient/api/zzw;

    .line 1733
    .line 1734
    move-object/from16 v5, p2

    .line 1735
    .line 1736
    move-object v6, v8

    .line 1737
    move-object v3, v13

    .line 1738
    move-object v4, v14

    .line 1739
    invoke-direct/range {v0 .. v6}, Lcom/android/billingclient/api/zzw;-><init>(Lcom/android/billingclient/api/BillingClientImpl;ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/BillingFlowParams;Landroid/os/Bundle;)V

    .line 1740
    .line 1741
    .line 1742
    iget-object v2, v1, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    .line 1743
    .line 1744
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 1745
    .line 1746
    .line 1747
    move-result-object v26

    .line 1748
    const-wide/16 v22, 0x1388

    .line 1749
    .line 1750
    const/16 v24, 0x0

    .line 1751
    .line 1752
    move-object/from16 v21, v0

    .line 1753
    .line 1754
    move-object/from16 v25, v2

    .line 1755
    .line 1756
    invoke-static/range {v21 .. v26}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 1757
    .line 1758
    .line 1759
    move-result-object v0

    .line 1760
    goto :goto_20

    .line 1761
    :cond_4d
    move-wide/from16 v18, v2

    .line 1762
    .line 1763
    move/from16 v20, v6

    .line 1764
    .line 1765
    move-object v3, v13

    .line 1766
    move-object v4, v14

    .line 1767
    move-object/from16 v10, v16

    .line 1768
    .line 1769
    new-instance v11, Lcom/android/billingclient/api/zzx;

    .line 1770
    .line 1771
    invoke-direct {v11, v1, v3, v4}, Lcom/android/billingclient/api/zzx;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Ljava/lang/String;Ljava/lang/String;)V

    .line 1772
    .line 1773
    .line 1774
    iget-object v15, v1, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    .line 1775
    .line 1776
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 1777
    .line 1778
    .line 1779
    move-result-object v16

    .line 1780
    const-wide/16 v12, 0x1388

    .line 1781
    .line 1782
    const/4 v14, 0x0

    .line 1783
    invoke-static/range {v11 .. v16}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 1784
    .line 1785
    .line 1786
    move-result-object v0

    .line 1787
    :goto_20
    if-nez v0, :cond_4e

    .line 1788
    .line 1789
    :try_start_2
    sget-object v2, Lׅ/ho2;->h:Lׅ/ho2;

    .line 1790
    .line 1791
    sget-object v3, Lcom/android/billingclient/api/zzcj;->А:Lcom/android/billingclient/api/BillingResult;
    :try_end_2
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4

    .line 1792
    .line 1793
    move-wide/from16 v4, v18

    .line 1794
    .line 1795
    move/from16 v6, v20

    .line 1796
    .line 1797
    :try_start_3
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/BillingClientImpl;->m(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;JZ)V

    .line 1798
    .line 1799
    .line 1800
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 1801
    .line 1802
    .line 1803
    return-object v3

    .line 1804
    :catch_1
    move-exception v0

    .line 1805
    goto/16 :goto_27

    .line 1806
    .line 1807
    :catch_2
    move-exception v0

    .line 1808
    goto/16 :goto_28

    .line 1809
    .line 1810
    :catch_3
    move-exception v0

    .line 1811
    goto/16 :goto_28

    .line 1812
    .line 1813
    :catch_4
    move-exception v0

    .line 1814
    move-wide/from16 v4, v18

    .line 1815
    .line 1816
    move/from16 v6, v20

    .line 1817
    .line 1818
    goto/16 :goto_27

    .line 1819
    .line 1820
    :catch_5
    move-exception v0

    .line 1821
    :goto_21
    move-wide/from16 v4, v18

    .line 1822
    .line 1823
    move/from16 v6, v20

    .line 1824
    .line 1825
    goto/16 :goto_28

    .line 1826
    .line 1827
    :catch_6
    move-exception v0

    .line 1828
    goto :goto_21

    .line 1829
    :cond_4e
    move-wide/from16 v4, v18

    .line 1830
    .line 1831
    move/from16 v6, v20

    .line 1832
    .line 1833
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 1834
    .line 1835
    const-wide/16 v8, 0x1388

    .line 1836
    .line 1837
    invoke-interface {v0, v8, v9, v2}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 1838
    .line 1839
    .line 1840
    move-result-object v0

    .line 1841
    move-object v2, v0

    .line 1842
    check-cast v2, Landroid/os/Bundle;

    .line 1843
    .line 1844
    const-string v0, "BillingClient"

    .line 1845
    .line 1846
    invoke-static {v0, v2}, Lׅ/zi2;->В(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 1847
    .line 1848
    .line 1849
    move-result v0

    .line 1850
    const-string v3, "BillingClient"

    .line 1851
    .line 1852
    invoke-static {v3, v2}, Lׅ/zi2;->Х(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 1853
    .line 1854
    .line 1855
    move-result-object v3

    .line 1856
    if-eqz v0, :cond_54

    .line 1857
    .line 1858
    const-string v7, "BillingClient"

    .line 1859
    .line 1860
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1861
    .line 1862
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 1863
    .line 1864
    .line 1865
    const-string v9, "Unable to buy item, Error response code: "

    .line 1866
    .line 1867
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1868
    .line 1869
    .line 1870
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1871
    .line 1872
    .line 1873
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1874
    .line 1875
    .line 1876
    move-result-object v8

    .line 1877
    invoke-static {v7, v8}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 1878
    .line 1879
    .line 1880
    invoke-static {v0, v3}, Lcom/android/billingclient/api/zzcj;->В(ILjava/lang/String;)Lcom/android/billingclient/api/BillingResult;

    .line 1881
    .line 1882
    .line 1883
    move-result-object v3

    .line 1884
    const-string v7, "BillingClient"
    :try_end_3
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 1885
    .line 1886
    if-nez v2, :cond_4f

    .line 1887
    .line 1888
    :try_start_4
    sget-object v0, Lׅ/ho2;->A:Lׅ/ho2;

    .line 1889
    .line 1890
    goto :goto_23

    .line 1891
    :catchall_1
    move-exception v0

    .line 1892
    goto :goto_22

    .line 1893
    :cond_4f
    const-string v0, "LOG_REASON"

    .line 1894
    .line 1895
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 1896
    .line 1897
    .line 1898
    move-result-object v0

    .line 1899
    if-nez v0, :cond_50

    .line 1900
    .line 1901
    sget-object v0, Lׅ/ho2;->A:Lׅ/ho2;

    .line 1902
    .line 1903
    goto :goto_23

    .line 1904
    :cond_50
    instance-of v8, v0, Ljava/lang/Integer;

    .line 1905
    .line 1906
    if-eqz v8, :cond_51

    .line 1907
    .line 1908
    check-cast v0, Ljava/lang/Integer;

    .line 1909
    .line 1910
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1911
    .line 1912
    .line 1913
    move-result v0

    .line 1914
    invoke-static {v0}, Lׅ/ho2;->В(I)Lׅ/ho2;

    .line 1915
    .line 1916
    .line 1917
    move-result-object v0

    .line 1918
    goto :goto_23

    .line 1919
    :cond_51
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1920
    .line 1921
    .line 1922
    move-result-object v0

    .line 1923
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1924
    .line 1925
    .line 1926
    move-result-object v0

    .line 1927
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1928
    .line 1929
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 1930
    .line 1931
    .line 1932
    const-string v9, "Unexpected type for bundle log reason: "

    .line 1933
    .line 1934
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1935
    .line 1936
    .line 1937
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1938
    .line 1939
    .line 1940
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1941
    .line 1942
    .line 1943
    move-result-object v0

    .line 1944
    invoke-static {v7, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 1945
    .line 1946
    .line 1947
    sget-object v0, Lׅ/ho2;->A:Lׅ/ho2;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 1948
    .line 1949
    goto :goto_23

    .line 1950
    :goto_22
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1951
    .line 1952
    .line 1953
    move-result-object v0

    .line 1954
    const-string v8, "Failed to get log reason from bundle: "

    .line 1955
    .line 1956
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1957
    .line 1958
    .line 1959
    move-result-object v0

    .line 1960
    invoke-virtual {v8, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1961
    .line 1962
    .line 1963
    move-result-object v0

    .line 1964
    invoke-static {v7, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 1965
    .line 1966
    .line 1967
    sget-object v0, Lׅ/ho2;->A:Lׅ/ho2;

    .line 1968
    .line 1969
    :goto_23
    sget-object v7, Lׅ/ho2;->A:Lׅ/ho2;

    .line 1970
    .line 1971
    if-ne v0, v7, :cond_52

    .line 1972
    .line 1973
    sget-object v0, Lׅ/ho2;->f:Lׅ/ho2;

    .line 1974
    .line 1975
    :cond_52
    move-object v7, v0

    .line 1976
    const-string v8, "BillingClient"
    :try_end_5
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 1977
    .line 1978
    if-nez v2, :cond_53

    .line 1979
    .line 1980
    :goto_24
    move-object v2, v7

    .line 1981
    move v7, v6

    .line 1982
    move-wide v5, v4

    .line 1983
    move-object v4, v10

    .line 1984
    goto :goto_25

    .line 1985
    :cond_53
    :try_start_6
    const-string v0, "ADDITIONAL_LOG_DETAILS"

    .line 1986
    .line 1987
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1988
    .line 1989
    .line 1990
    move-result-object v12
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 1991
    move-object v2, v7

    .line 1992
    move v7, v6

    .line 1993
    move-wide v5, v4

    .line 1994
    move-object v4, v12

    .line 1995
    goto :goto_25

    .line 1996
    :catchall_2
    move-exception v0

    .line 1997
    :try_start_7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1998
    .line 1999
    .line 2000
    move-result-object v0

    .line 2001
    const-string v2, "Failed to get additional log details from bundle: "

    .line 2002
    .line 2003
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 2004
    .line 2005
    .line 2006
    move-result-object v0

    .line 2007
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 2008
    .line 2009
    .line 2010
    move-result-object v0

    .line 2011
    invoke-static {v8, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_7 .. :try_end_7} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_2
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 2012
    .line 2013
    .line 2014
    goto :goto_24

    .line 2015
    :goto_25
    :try_start_8
    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/BillingClientImpl;->n(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;JZ)V
    :try_end_8
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_8 .. :try_end_8} :catch_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_7

    .line 2016
    .line 2017
    .line 2018
    move-wide v4, v5

    .line 2019
    move v6, v7

    .line 2020
    :try_start_9
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 2021
    .line 2022
    .line 2023
    return-object v3

    .line 2024
    :catch_7
    move-exception v0

    .line 2025
    move-wide v4, v5

    .line 2026
    move v6, v7

    .line 2027
    goto :goto_27

    .line 2028
    :catch_8
    move-exception v0

    .line 2029
    :goto_26
    move-wide v4, v5

    .line 2030
    move v6, v7

    .line 2031
    goto :goto_28

    .line 2032
    :catch_9
    move-exception v0

    .line 2033
    goto :goto_26

    .line 2034
    :cond_54
    new-instance v0, Landroid/content/Intent;

    .line 2035
    .line 2036
    const-class v3, Lcom/android/billingclient/api/ProxyBillingActivity;

    .line 2037
    .line 2038
    invoke-direct {v0, v7, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 2039
    .line 2040
    .line 2041
    const-string v3, "BUY_INTENT"

    .line 2042
    .line 2043
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 2044
    .line 2045
    .line 2046
    move-result-object v2

    .line 2047
    check-cast v2, Landroid/app/PendingIntent;

    .line 2048
    .line 2049
    const-string v3, "BUY_INTENT"

    .line 2050
    .line 2051
    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 2052
    .line 2053
    .line 2054
    const-string v2, "billingClientTransactionId"

    .line 2055
    .line 2056
    invoke-virtual {v0, v2, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 2057
    .line 2058
    .line 2059
    const-string v2, "wasServiceAutoReconnected"

    .line 2060
    .line 2061
    invoke-virtual {v0, v2, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 2062
    .line 2063
    .line 2064
    invoke-virtual {v7, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_9
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_9 .. :try_end_9} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_2
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1

    .line 2065
    .line 2066
    .line 2067
    sget-object v0, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 2068
    .line 2069
    return-object v0

    .line 2070
    :goto_27
    const-string v2, "BillingClient"

    .line 2071
    .line 2072
    const-string v3, "Exception while launching billing flow. Try to reconnect"

    .line 2073
    .line 2074
    invoke-static {v2, v3, v0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 2075
    .line 2076
    .line 2077
    sget-object v2, Lׅ/ho2;->K:Lׅ/ho2;

    .line 2078
    .line 2079
    sget-object v3, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 2080
    .line 2081
    invoke-static {v0}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 2082
    .line 2083
    .line 2084
    move-result-object v0

    .line 2085
    move v7, v6

    .line 2086
    move-wide v5, v4

    .line 2087
    move-object v4, v0

    .line 2088
    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/BillingClientImpl;->n(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;JZ)V

    .line 2089
    .line 2090
    .line 2091
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 2092
    .line 2093
    .line 2094
    return-object v3

    .line 2095
    :goto_28
    const-string v2, "BillingClient"

    .line 2096
    .line 2097
    const-string v3, "Time out while launching billing flow. Try to reconnect"

    .line 2098
    .line 2099
    invoke-static {v2, v3, v0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 2100
    .line 2101
    .line 2102
    sget-object v2, Lׅ/ho2;->y:Lׅ/ho2;

    .line 2103
    .line 2104
    sget-object v3, Lcom/android/billingclient/api/zzcj;->К:Lcom/android/billingclient/api/BillingResult;

    .line 2105
    .line 2106
    invoke-static {v0}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 2107
    .line 2108
    .line 2109
    move-result-object v0

    .line 2110
    move v7, v6

    .line 2111
    move-wide v5, v4

    .line 2112
    move-object v4, v0

    .line 2113
    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/BillingClientImpl;->n(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;JZ)V

    .line 2114
    .line 2115
    .line 2116
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 2117
    .line 2118
    .line 2119
    return-object v3

    .line 2120
    :cond_55
    move-wide v4, v2

    .line 2121
    const-string v0, "BillingClient"

    .line 2122
    .line 2123
    const-string v2, "Current client doesn\'t support extra params for buy intent."

    .line 2124
    .line 2125
    invoke-static {v0, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 2126
    .line 2127
    .line 2128
    sget-object v2, Lׅ/ho2;->с:Lׅ/ho2;

    .line 2129
    .line 2130
    sget-object v3, Lcom/android/billingclient/api/zzcj;->Х:Lcom/android/billingclient/api/BillingResult;

    .line 2131
    .line 2132
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/BillingClientImpl;->m(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;JZ)V

    .line 2133
    .line 2134
    .line 2135
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/BillingClientImpl;->q(Lcom/android/billingclient/api/BillingResult;)V

    .line 2136
    .line 2137
    .line 2138
    return-object v3

    .line 2139
    :goto_29
    :try_start_a
    monitor-exit v4
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 2140
    throw v0

    .line 2141
    :cond_56
    sget-object v0, Lׅ/ho2;->O:Lׅ/ho2;

    .line 2142
    .line 2143
    sget-object v4, Lcom/android/billingclient/api/zzcj;->f:Lcom/android/billingclient/api/BillingResult;

    .line 2144
    .line 2145
    invoke-virtual {v1, v0, v4, v2, v3}, Lcom/android/billingclient/api/BillingClientImpl;->k(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;J)V

    .line 2146
    .line 2147
    .line 2148
    return-object v4
.end method

.method public final m(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;JZ)V
    .locals 11

    .line 1
    const-string v1, "Unable to log."

    .line 2
    .line 3
    const-string v2, "BillingClient"

    .line 4
    .line 5
    :try_start_0
    sget v0, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 6
    .line 7
    sget-object v0, Lׅ/ko2;->A:Lׅ/ko2;

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x0

    .line 11
    invoke-static {p1, v3, p2, v4, v0}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 12
    .line 13
    .line 14
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    :try_start_1
    iget-object v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 16
    .line 17
    iget v7, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 18
    .line 19
    move-wide v8, p3

    .line 20
    move/from16 v10, p5

    .line 21
    .line 22
    invoke-interface/range {v5 .. v10}, Lcom/android/billingclient/api/zzch;->zze(Lׅ/do2;IJZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    move-object p1, v0

    .line 28
    :try_start_2
    invoke-static {v2, v1, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void

    .line 32
    :catchall_1
    move-exception v0

    .line 33
    move-object p1, v0

    .line 34
    invoke-static {v2, v1, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final n(Lׅ/ho2;Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;JZ)V
    .locals 4

    .line 1
    const-string v1, "Unable to log."

    .line 2
    .line 3
    const-string v2, "BillingClient"

    .line 4
    .line 5
    :try_start_0
    sget v0, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 6
    .line 7
    sget-object v0, Lׅ/ko2;->A:Lׅ/ko2;

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    invoke-static {p1, v3, p2, p3, v0}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 11
    .line 12
    .line 13
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    :try_start_1
    iget-object p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 15
    .line 16
    iget p3, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 17
    .line 18
    invoke-interface/range {p1 .. p6}, Lcom/android/billingclient/api/zzch;->zze(Lׅ/do2;IJZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    move-object p1, v0

    .line 24
    :try_start_2
    invoke-static {v2, v1, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void

    .line 28
    :catchall_1
    move-exception v0

    .line 29
    move-object p1, v0

    .line 30
    invoke-static {v2, v1, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final o()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x0

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->у:Lcom/android/billingclient/api/zzbf;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    return v3

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1
.end method

.method public final p(Lcom/android/billingclient/api/BillingClientStateListener;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->o()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lcom/android/billingclient/api/BillingClientImpl;->b(I)Lcom/android/billingclient/api/BillingResult;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    monitor-exit v0

    .line 15
    goto/16 :goto_4

    .line 16
    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto/16 :goto_5

    .line 19
    .line 20
    :cond_0
    iget v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    const-string v1, "BillingClient"

    .line 26
    .line 27
    const-string v2, "Client is already in the process of connecting to billing service."

    .line 28
    .line 29
    invoke-static {v1, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget-object v1, Lׅ/ho2;->v:Lׅ/ho2;

    .line 33
    .line 34
    sget-object v2, Lcom/android/billingclient/api/zzcj;->A:Lcom/android/billingclient/api/BillingResult;

    .line 35
    .line 36
    invoke-virtual {p0, p2, v2, v1}, Lcom/android/billingclient/api/BillingClientImpl;->Р(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 37
    .line 38
    .line 39
    monitor-exit v0

    .line 40
    :goto_0
    move-object p2, v2

    .line 41
    goto/16 :goto_4

    .line 42
    .line 43
    :cond_1
    iget v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 44
    .line 45
    const/4 v3, 0x3

    .line 46
    if-ne v1, v3, :cond_2

    .line 47
    .line 48
    const-string v1, "BillingClient"

    .line 49
    .line 50
    const-string v2, "Client was already closed and can\'t be reused. Please create another instance."

    .line 51
    .line 52
    invoke-static {v1, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object v1, Lׅ/ho2;->w:Lׅ/ho2;

    .line 56
    .line 57
    sget-object v2, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 58
    .line 59
    invoke-virtual {p0, p2, v2, v1}, Lcom/android/billingclient/api/BillingClientImpl;->Р(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 60
    .line 61
    .line 62
    monitor-exit v0

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    invoke-virtual {p0, v2}, Lcom/android/billingclient/api/BillingClientImpl;->P(I)V

    .line 65
    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    if-nez p2, :cond_3

    .line 69
    .line 70
    iput-object p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->h:Lcom/android/billingclient/api/BillingClientStateListener;

    .line 71
    .line 72
    const/4 p2, 0x0

    .line 73
    :cond_3
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->О()V

    .line 74
    .line 75
    .line 76
    const-string v3, "BillingClient"

    .line 77
    .line 78
    const-string v4, "Starting in-app billing setup."

    .line 79
    .line 80
    invoke-static {v3, v4}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v3, Lcom/android/billingclient/api/zzbf;

    .line 84
    .line 85
    invoke-direct {v3, p0, p1, p2}, Lcom/android/billingclient/api/zzbf;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/BillingClientStateListener;I)V

    .line 86
    .line 87
    .line 88
    iput-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->у:Lcom/android/billingclient/api/zzbf;

    .line 89
    .line 90
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->у:Lcom/android/billingclient/api/zzbf;

    .line 91
    .line 92
    invoke-virtual {v3}, Lcom/android/billingclient/api/zzbf;->zzc()V

    .line 93
    .line 94
    .line 95
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    new-instance v0, Landroid/content/Intent;

    .line 97
    .line 98
    const-string v3, "com.android.vending.billing.InAppBillingService.BIND"

    .line 99
    .line 100
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    const-string v3, "com.android.vending"

    .line 104
    .line 105
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 106
    .line 107
    .line 108
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 109
    .line 110
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {v3, v0, v1}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    if-eqz v3, :cond_a

    .line 119
    .line 120
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-nez v4, :cond_a

    .line 125
    .line 126
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    check-cast v3, Landroid/content/pm/ResolveInfo;

    .line 131
    .line 132
    iget-object v3, v3, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 133
    .line 134
    if-eqz v3, :cond_9

    .line 135
    .line 136
    iget-object v4, v3, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 137
    .line 138
    iget-object v3, v3, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 139
    .line 140
    const-string v5, "com.android.vending"

    .line 141
    .line 142
    invoke-static {v4, v5}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    if-eqz v5, :cond_8

    .line 147
    .line 148
    if-eqz v3, :cond_8

    .line 149
    .line 150
    new-instance v5, Landroid/content/ComponentName;

    .line 151
    .line 152
    invoke-direct {v5, v4, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    new-instance v3, Landroid/content/Intent;

    .line 156
    .line 157
    invoke-direct {v3, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v3, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 161
    .line 162
    .line 163
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 164
    .line 165
    const-string v4, "playBillingLibraryVersion"

    .line 166
    .line 167
    invoke-virtual {v3, v4, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 168
    .line 169
    .line 170
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 171
    .line 172
    monitor-enter v0

    .line 173
    :try_start_1
    iget v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 174
    .line 175
    const/4 v5, 0x2

    .line 176
    if-ne v4, v5, :cond_4

    .line 177
    .line 178
    invoke-virtual {p0, p2}, Lcom/android/billingclient/api/BillingClientImpl;->b(I)Lcom/android/billingclient/api/BillingResult;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    monitor-exit v0

    .line 183
    goto/16 :goto_4

    .line 184
    .line 185
    :catchall_1
    move-exception p1

    .line 186
    goto :goto_2

    .line 187
    :cond_4
    iget v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->B:I

    .line 188
    .line 189
    if-eq v4, v2, :cond_5

    .line 190
    .line 191
    const-string v1, "BillingClient"

    .line 192
    .line 193
    const-string v2, "Client state no longer CONNECTING, returning service disconnected."

    .line 194
    .line 195
    invoke-static {v1, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    sget-object v1, Lׅ/ho2;->V0:Lׅ/ho2;

    .line 199
    .line 200
    sget-object v2, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 201
    .line 202
    invoke-virtual {p0, p2, v2, v1}, Lcom/android/billingclient/api/BillingClientImpl;->Р(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 203
    .line 204
    .line 205
    monitor-exit v0

    .line 206
    goto/16 :goto_0

    .line 207
    .line 208
    :cond_5
    iget-object v4, p0, Lcom/android/billingclient/api/BillingClientImpl;->у:Lcom/android/billingclient/api/zzbf;

    .line 209
    .line 210
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 211
    if-lez p2, :cond_6

    .line 212
    .line 213
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 214
    .line 215
    const/16 v5, 0x1d

    .line 216
    .line 217
    if-lt v0, v5, :cond_6

    .line 218
    .line 219
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 220
    .line 221
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    invoke-virtual {v0, v3, v2, v5, v4}, Landroid/content/Context;->bindService(Landroid/content/Intent;ILjava/util/concurrent/Executor;Landroid/content/ServiceConnection;)Z

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    goto :goto_1

    .line 230
    :cond_6
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 231
    .line 232
    invoke-virtual {v0, v3, v4, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    :goto_1
    if-eqz v0, :cond_7

    .line 237
    .line 238
    const-string p2, "BillingClient"

    .line 239
    .line 240
    const-string v0, "Service was bonded successfully."

    .line 241
    .line 242
    invoke-static {p2, v0}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    const/4 p2, 0x0

    .line 246
    goto :goto_4

    .line 247
    :cond_7
    const-string v0, "BillingClient"

    .line 248
    .line 249
    const-string v2, "Connection to Billing service is blocked."

    .line 250
    .line 251
    sget-object v3, Lׅ/ho2;->z:Lׅ/ho2;

    .line 252
    .line 253
    invoke-static {v0, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    goto :goto_3

    .line 257
    :goto_2
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 258
    throw p1

    .line 259
    :cond_8
    const-string v0, "BillingClient"

    .line 260
    .line 261
    const-string v2, "The device doesn\'t have valid Play Store."

    .line 262
    .line 263
    sget-object v3, Lׅ/ho2;->D:Lׅ/ho2;

    .line 264
    .line 265
    invoke-static {v0, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    goto :goto_3

    .line 269
    :cond_9
    const-string v0, "BillingClient"

    .line 270
    .line 271
    const-string v2, "The device doesn\'t have valid Play Store."

    .line 272
    .line 273
    sget-object v3, Lׅ/ho2;->D:Lׅ/ho2;

    .line 274
    .line 275
    invoke-static {v0, v2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    goto :goto_3

    .line 279
    :cond_a
    sget-object v3, Lׅ/ho2;->E:Lׅ/ho2;

    .line 280
    .line 281
    :goto_3
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/BillingClientImpl;->P(I)V

    .line 282
    .line 283
    .line 284
    const-string v0, "BillingClient"

    .line 285
    .line 286
    const-string v1, "Billing service unavailable on device."

    .line 287
    .line 288
    invoke-static {v0, v1}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    sget-object v0, Lcom/android/billingclient/api/zzcj;->B:Lcom/android/billingclient/api/BillingResult;

    .line 292
    .line 293
    invoke-virtual {p0, p2, v0, v3}, Lcom/android/billingclient/api/BillingClientImpl;->Р(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 294
    .line 295
    .line 296
    move-object p2, v0

    .line 297
    :goto_4
    if-eqz p2, :cond_b

    .line 298
    .line 299
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/BillingClientStateListener;->onBillingSetupFinished(Lcom/android/billingclient/api/BillingResult;)V

    .line 300
    .line 301
    .line 302
    :cond_b
    return-void

    .line 303
    :goto_5
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 304
    throw p1
.end method

.method public final q(Lcom/android/billingclient/api/BillingResult;)V
    .locals 1

    .line 1
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Lcom/android/billingclient/api/zzac;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/zzac;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/BillingResult;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public queryProductDetailsAsync(Lcom/android/billingclient/api/QueryProductDetailsParams;Lcom/android/billingclient/api/ProductDetailsResponseListener;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzal;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/android/billingclient/api/zzal;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ProductDetailsResponseListener;Lcom/android/billingclient/api/QueryProductDetailsParams;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/zzap;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Lcom/android/billingclient/api/zzap;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ProductDetailsResponseListener;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->с()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v0, Lׅ/ho2;->h:Lׅ/ho2;

    .line 32
    .line 33
    const/4 v1, 0x7

    .line 34
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lcom/android/billingclient/api/QueryProductDetailsResult;

    .line 38
    .line 39
    sget-object v1, Lׅ/mi2;->A:Lׅ/gi2;

    .line 40
    .line 41
    sget-object v1, Lׅ/aj2;->y:Lׅ/aj2;

    .line 42
    .line 43
    invoke-direct {v0, v1, v1}, Lcom/android/billingclient/api/QueryProductDetailsResult;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p2, p1, v0}, Lcom/android/billingclient/api/ProductDetailsResponseListener;->onProductDetailsResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/QueryProductDetailsResult;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public final queryPurchasesAsync(Lcom/android/billingclient/api/QueryPurchasesParams;Lcom/android/billingclient/api/PurchasesResponseListener;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/android/billingclient/api/QueryPurchasesParams;->zza()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/android/billingclient/api/zzaw;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2, p1}, Lcom/android/billingclient/api/zzaw;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/PurchasesResponseListener;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v3, Lcom/android/billingclient/api/zzat;

    .line 11
    .line 12
    invoke-direct {v3, p0, p2}, Lcom/android/billingclient/api/zzat;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/PurchasesResponseListener;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->с()Landroid/os/Handler;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    const-wide/16 v1, 0x7530

    .line 24
    .line 25
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-nez p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    sget-object v0, Lׅ/ho2;->h:Lׅ/ho2;

    .line 36
    .line 37
    const/16 v1, 0x9

    .line 38
    .line 39
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 40
    .line 41
    .line 42
    sget-object v0, Lׅ/mi2;->A:Lׅ/gi2;

    .line 43
    .line 44
    sget-object v0, Lׅ/aj2;->y:Lׅ/aj2;

    .line 45
    .line 46
    invoke-interface {p2, p1, v0}, Lcom/android/billingclient/api/PurchasesResponseListener;->onQueryPurchasesResponse(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public showAlternativeBillingOnlyInformationDialog(Landroid/app/Activity;Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;)Lcom/android/billingclient/api/BillingResult;
    .locals 8
    .annotation build Lcom/android/billingclient/api/zzf;
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x10

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 12
    .line 13
    sget-object p2, Lׅ/ho2;->X:Lׅ/ho2;

    .line 14
    .line 15
    invoke-virtual {p0, v1, p1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->c:Z

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const-string p1, "BillingClient"

    .line 24
    .line 25
    const-string p2, "Current Play Store version doesn\'t support alternative billing only."

    .line 26
    .line 27
    invoke-static {p1, p2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    sget-object p1, Lcom/android/billingclient/api/zzcj;->e:Lcom/android/billingclient/api/BillingResult;

    .line 31
    .line 32
    sget-object p2, Lׅ/ho2;->i0:Lׅ/ho2;

    .line 33
    .line 34
    invoke-virtual {p0, v1, p1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 35
    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_1
    new-instance v0, Lcom/android/billingclient/api/zzay;

    .line 39
    .line 40
    iget-object v6, p0, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    .line 41
    .line 42
    invoke-direct {v0, p0, v6, p2}, Lcom/android/billingclient/api/zzay;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Landroid/os/Handler;Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;)V

    .line 43
    .line 44
    .line 45
    new-instance v2, Lcom/android/billingclient/api/zzy;

    .line 46
    .line 47
    invoke-direct {v2, p0, p2, p1, v0}, Lcom/android/billingclient/api/zzy;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;Landroid/app/Activity;Landroid/os/ResultReceiver;)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/android/billingclient/api/zzz;

    .line 51
    .line 52
    invoke-direct {v5, p0, p2}, Lcom/android/billingclient/api/zzz;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    const-wide/16 v3, 0x7530

    .line 60
    .line 61
    invoke-static/range {v2 .. v7}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-nez p1, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    sget-object p2, Lׅ/ho2;->h:Lׅ/ho2;

    .line 72
    .line 73
    invoke-virtual {p0, v1, p1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 74
    .line 75
    .line 76
    return-object p1

    .line 77
    :cond_2
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 78
    .line 79
    return-object p1

    .line 80
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 81
    .line 82
    const-string p2, "Please provide a valid activity."

    .line 83
    .line 84
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p1
.end method

.method public showExternalOfferInformationDialog(Landroid/app/Activity;Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;)Lcom/android/billingclient/api/BillingResult;
    .locals 8
    .annotation build Lcom/android/billingclient/api/zzh;
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x19

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 12
    .line 13
    sget-object p2, Lׅ/ho2;->X:Lׅ/ho2;

    .line 14
    .line 15
    invoke-virtual {p0, v1, p1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->с:Z

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const-string p1, "BillingClient"

    .line 24
    .line 25
    const-string p2, "Current Play Store version doesn\'t support external offer."

    .line 26
    .line 27
    invoke-static {p1, p2}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    sget-object p1, Lcom/android/billingclient/api/zzcj;->O:Lcom/android/billingclient/api/BillingResult;

    .line 31
    .line 32
    sget-object p2, Lׅ/ho2;->z0:Lׅ/ho2;

    .line 33
    .line 34
    invoke-virtual {p0, v1, p1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 35
    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_1
    new-instance v0, Lcom/android/billingclient/api/zzaz;

    .line 39
    .line 40
    iget-object v6, p0, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    .line 41
    .line 42
    invoke-direct {v0, p0, v6, p2}, Lcom/android/billingclient/api/zzaz;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Landroid/os/Handler;Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;)V

    .line 43
    .line 44
    .line 45
    new-instance v2, Lcom/android/billingclient/api/zzan;

    .line 46
    .line 47
    invoke-direct {v2, p0, p2, p1, v0}, Lcom/android/billingclient/api/zzan;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;Landroid/app/Activity;Landroid/os/ResultReceiver;)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/android/billingclient/api/zzao;

    .line 51
    .line 52
    invoke-direct {v5, p0, p2}, Lcom/android/billingclient/api/zzao;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    const-wide/16 v3, 0x7530

    .line 60
    .line 61
    invoke-static/range {v2 .. v7}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-nez p1, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->d()Lcom/android/billingclient/api/BillingResult;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    sget-object p2, Lׅ/ho2;->h:Lׅ/ho2;

    .line 72
    .line 73
    invoke-virtual {p0, v1, p1, p2}, Lcom/android/billingclient/api/BillingClientImpl;->j(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V

    .line 74
    .line 75
    .line 76
    return-object p1

    .line 77
    :cond_2
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 78
    .line 79
    return-object p1

    .line 80
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 81
    .line 82
    const-string p2, "Please provide a valid activity."

    .line 83
    .line 84
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p1
.end method

.method public final showInAppMessages(Landroid/app/Activity;Lcom/android/billingclient/api/InAppMessageParams;Lcom/android/billingclient/api/InAppMessageResponseListener;)Lcom/android/billingclient/api/BillingResult;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "BillingClient"

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string p1, "Service disconnected."

    .line 10
    .line 11
    invoke-static {v1, p1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lcom/android/billingclient/api/zzcj;->у:Lcom/android/billingclient/api/BillingResult;

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->р:Z

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    const-string p1, "Current client doesn\'t support showing in-app messages."

    .line 22
    .line 23
    invoke-static {v1, p1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object p1, Lcom/android/billingclient/api/zzcj;->О:Lcom/android/billingclient/api/BillingResult;

    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_1
    const v0, 0x1020002

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v2, Landroid/graphics/Rect;

    .line 41
    .line 42
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    .line 46
    .line 47
    .line 48
    new-instance v0, Landroid/os/Bundle;

    .line 49
    .line 50
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v3, "KEY_WINDOW_TOKEN"

    .line 54
    .line 55
    invoke-virtual {v0, v3, v1}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 56
    .line 57
    .line 58
    iget v1, v2, Landroid/graphics/Rect;->left:I

    .line 59
    .line 60
    const-string v3, "KEY_DIMEN_LEFT"

    .line 61
    .line 62
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 63
    .line 64
    .line 65
    iget v1, v2, Landroid/graphics/Rect;->top:I

    .line 66
    .line 67
    const-string v3, "KEY_DIMEN_TOP"

    .line 68
    .line 69
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 70
    .line 71
    .line 72
    iget v1, v2, Landroid/graphics/Rect;->right:I

    .line 73
    .line 74
    const-string v3, "KEY_DIMEN_RIGHT"

    .line 75
    .line 76
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    iget v1, v2, Landroid/graphics/Rect;->bottom:I

    .line 80
    .line 81
    const-string v2, "KEY_DIMEN_BOTTOM"

    .line 82
    .line 83
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 84
    .line 85
    .line 86
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->А:Ljava/lang/String;

    .line 87
    .line 88
    const-string v2, "playBillingLibraryVersion"

    .line 89
    .line 90
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->A:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v1, :cond_2

    .line 96
    .line 97
    const-string v2, "playBillingLibraryWrapperVersion"

    .line 98
    .line 99
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    iget-object p2, p2, Lcom/android/billingclient/api/InAppMessageParams;->В:Ljava/util/ArrayList;

    .line 103
    .line 104
    const-string v1, "KEY_CATEGORY_IDS"

    .line 105
    .line 106
    invoke-virtual {v0, v1, p2}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 107
    .line 108
    .line 109
    new-instance p2, Lcom/android/billingclient/api/zzax;

    .line 110
    .line 111
    iget-object v5, p0, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    .line 112
    .line 113
    invoke-direct {p2, v5, p3}, Lcom/android/billingclient/api/zzax;-><init>(Landroid/os/Handler;Lcom/android/billingclient/api/InAppMessageResponseListener;)V

    .line 114
    .line 115
    .line 116
    new-instance v1, Lcom/android/billingclient/api/zzas;

    .line 117
    .line 118
    invoke-direct {v1, p0, v0, p1, p2}, Lcom/android/billingclient/api/zzas;-><init>(Lcom/android/billingclient/api/BillingClientImpl;Landroid/os/Bundle;Landroid/app/Activity;Landroid/os/ResultReceiver;)V

    .line 119
    .line 120
    .line 121
    const/4 v4, 0x0

    .line 122
    invoke-virtual {p0}, Lcom/android/billingclient/api/BillingClientImpl;->В()Ljava/util/concurrent/ExecutorService;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    const-wide/16 v2, 0x1388

    .line 127
    .line 128
    invoke-static/range {v1 .. v6}, Lcom/android/billingclient/api/BillingClientImpl;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 129
    .line 130
    .line 131
    sget-object p1, Lcom/android/billingclient/api/zzcj;->y:Lcom/android/billingclient/api/BillingResult;

    .line 132
    .line 133
    return-object p1
.end method

.method public startConnection(Lcom/android/billingclient/api/BillingClientStateListener;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/android/billingclient/api/BillingClientImpl;->p(Lcom/android/billingclient/api/BillingClientStateListener;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final x(Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const/16 v0, 0x17

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/BillingClientImpl;->l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/ExternalOfferAvailabilityListener;->onExternalOfferAvailabilityResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final y(Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/BillingClientImpl;->l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/ExternalOfferInformationDialogListener;->onExternalOfferInformationDialogResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final zzag(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final А(Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V
    .locals 2

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Error in acknowledge purchase!"

    .line 4
    .line 5
    invoke-static {v0, v1, p4}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x3

    .line 9
    invoke-static {p4}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p4

    .line 13
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/BillingClientImpl;->l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final declared-synchronized В()Ljava/util/concurrent/ExecutorService;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->i:Ljava/util/concurrent/ExecutorService;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget v0, Lׅ/zi2;->В:I

    .line 7
    .line 8
    new-instance v1, Lcom/android/billingclient/api/zzav;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/android/billingclient/api/zzav;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->i:Ljava/util/concurrent/ExecutorService;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->i:Ljava/util/concurrent/ExecutorService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-object v0

    .line 26
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw v0
.end method

.method public final К(Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/BillingClientImpl;->l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/AlternativeBillingOnlyInformationDialogListener;->onAlternativeBillingOnlyInformationDialogResponse(Lcom/android/billingclient/api/BillingResult;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final Н(Lׅ/do2;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 2
    .line 3
    iget v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->Н:I

    .line 4
    .line 5
    invoke-interface {v0, p1, v1}, Lcom/android/billingclient/api/zzch;->zzb(Lׅ/do2;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    const-string v0, "BillingClient"

    .line 11
    .line 12
    const-string v1, "Unable to log."

    .line 13
    .line 14
    invoke-static {v0, v1, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final О()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->у:Lcom/android/billingclient/api/zzbf;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/BillingClientImpl;->X:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/android/billingclient/api/BillingClientImpl;->у:Lcom/android/billingclient/api/zzbf;

    .line 12
    .line 13
    invoke-virtual {v2, v3}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 14
    .line 15
    .line 16
    :try_start_2
    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 17
    .line 18
    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->у:Lcom/android/billingclient/api/zzbf;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :catchall_1
    move-exception v2

    .line 24
    :try_start_3
    const-string v3, "BillingClient"

    .line 25
    .line 26
    const-string v4, "There was an exception while unbinding service!"

    .line 27
    .line 28
    invoke-static {v3, v4, v2}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 29
    .line 30
    .line 31
    :try_start_4
    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 32
    .line 33
    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->у:Lcom/android/billingclient/api/zzbf;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_2
    move-exception v2

    .line 37
    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->y:Lׅ/of2;

    .line 38
    .line 39
    iput-object v1, p0, Lcom/android/billingclient/api/BillingClientImpl;->у:Lcom/android/billingclient/api/zzbf;

    .line 40
    .line 41
    throw v2

    .line 42
    :cond_0
    :goto_0
    monitor-exit v0

    .line 43
    return-void

    .line 44
    :goto_1
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 45
    throw v1
.end method

.method public final Р(ILcom/android/billingclient/api/BillingResult;Lׅ/ho2;)V
    .locals 3

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 2
    .line 3
    sget-object v0, Lׅ/ko2;->A:Lׅ/ko2;

    .line 4
    .line 5
    const/4 v1, 0x6

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {p3, v1, p2, v2, v0}, Lcom/android/billingclient/api/zzcg;->zzb(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;Lׅ/ko2;)Lׅ/do2;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Lׅ/tl2;->X()Lׅ/rl2;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lׅ/bo2;

    .line 16
    .line 17
    invoke-static {}, Lׅ/ep2;->p()Lׅ/dp2;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    if-lez p1, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-virtual {p3, v0}, Lׅ/dp2;->A(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3, p1}, Lׅ/dp2;->х(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p3}, Lׅ/bo2;->х(Lׅ/dp2;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2}, Lׅ/rl2;->В()Lׅ/tl2;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lׅ/do2;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/BillingClientImpl;->Н(Lׅ/do2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    const-string p2, "BillingClient"

    .line 47
    .line 48
    const-string p3, "Unable to log."

    .line 49
    .line 50
    invoke-static {p2, p3, p1}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final Х(Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/BillingClientImpl;->l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    invoke-interface {p1, p2, p3}, Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetailsListener;->onAlternativeBillingOnlyTokenResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/AlternativeBillingOnlyReportingDetails;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final о()Z
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lcom/android/billingclient/api/BillingClientImpl;->k:Lׅ/iy1;

    .line 4
    .line 5
    if-eqz v2, :cond_6

    .line 6
    .line 7
    invoke-virtual {v2}, Lׅ/iy1;->К()J

    .line 8
    .line 9
    .line 10
    move-result-wide v3

    .line 11
    const/4 v0, 0x1

    .line 12
    const-wide/16 v5, 0x7530

    .line 13
    .line 14
    move-wide v8, v5

    .line 15
    const/4 v7, 0x1

    .line 16
    :goto_0
    const/4 v10, 0x3

    .line 17
    const-string v11, "BillingClient"

    .line 18
    .line 19
    if-gt v7, v10, :cond_5

    .line 20
    .line 21
    const-wide/16 v12, 0x0

    .line 22
    .line 23
    :try_start_0
    invoke-static {v12, v13, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 24
    .line 25
    .line 26
    move-result-wide v8

    .line 27
    cmp-long v0, v8, v12

    .line 28
    .line 29
    if-gtz v0, :cond_0

    .line 30
    .line 31
    const-string v0, "No time remaining for reconnection attempt."

    .line 32
    .line 33
    invoke-static {v11, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->o()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    return v0

    .line 41
    :catch_0
    move-exception v0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    invoke-virtual {v1, v7}, Lcom/android/billingclient/api/BillingClientImpl;->e(I)Lׅ/zj2;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sget-object v14, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 48
    .line 49
    invoke-interface {v0, v8, v9, v14}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lcom/android/billingclient/api/BillingResult;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-nez v8, :cond_1

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    new-instance v8, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v9, "Reconnection succeeded with result: "

    .line 71
    .line 72
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v11, v0}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->o()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    return v0

    .line 90
    :cond_1
    invoke-virtual {v0}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    new-instance v8, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    const-string v9, "Reconnection failed with result: "

    .line 100
    .line 101
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-static {v11, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :goto_1
    instance-of v8, v0, Ljava/lang/InterruptedException;

    .line 116
    .line 117
    if-eqz v8, :cond_2

    .line 118
    .line 119
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    invoke-virtual {v8}, Ljava/lang/Thread;->interrupt()V

    .line 124
    .line 125
    .line 126
    :cond_2
    const-string v8, "Error during reconnection attempt: "

    .line 127
    .line 128
    invoke-static {v11, v8, v0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    :goto_2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 132
    .line 133
    invoke-virtual {v2}, Lׅ/iy1;->К()J

    .line 134
    .line 135
    .line 136
    move-result-wide v8

    .line 137
    sub-long/2addr v8, v3

    .line 138
    add-long/2addr v8, v12

    .line 139
    sget-object v14, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 140
    .line 141
    invoke-virtual {v0, v8, v9, v14}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 142
    .line 143
    .line 144
    move-result-wide v8

    .line 145
    sub-long v8, v5, v8

    .line 146
    .line 147
    add-int/lit8 v15, v7, -0x1

    .line 148
    .line 149
    move-wide/from16 v16, v5

    .line 150
    .line 151
    int-to-double v5, v15

    .line 152
    move-wide/from16 v18, v12

    .line 153
    .line 154
    const-wide/high16 v12, 0x4000000000000000L    # 2.0

    .line 155
    .line 156
    invoke-static {v12, v13, v5, v6}, Ljava/lang/Math;->pow(DD)D

    .line 157
    .line 158
    .line 159
    move-result-wide v5

    .line 160
    double-to-long v5, v5

    .line 161
    const-wide/16 v12, 0x3e8

    .line 162
    .line 163
    mul-long v5, v5, v12

    .line 164
    .line 165
    cmp-long v12, v8, v5

    .line 166
    .line 167
    if-gez v12, :cond_3

    .line 168
    .line 169
    const-string v0, "Reconnection failed due to timeout limit reached."

    .line 170
    .line 171
    invoke-static {v11, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->o()Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    return v0

    .line 179
    :cond_3
    if-ge v7, v10, :cond_4

    .line 180
    .line 181
    cmp-long v10, v5, v18

    .line 182
    .line 183
    if-lez v10, :cond_4

    .line 184
    .line 185
    :try_start_1
    invoke-static {v5, v6}, Ljava/lang/Thread;->sleep(J)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2}, Lׅ/iy1;->К()J

    .line 189
    .line 190
    .line 191
    move-result-wide v5

    .line 192
    sub-long/2addr v5, v3

    .line 193
    add-long v5, v5, v18

    .line 194
    .line 195
    invoke-virtual {v0, v5, v6, v14}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 196
    .line 197
    .line 198
    move-result-wide v5
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 199
    sub-long v5, v16, v5

    .line 200
    .line 201
    move-wide v8, v5

    .line 202
    goto :goto_3

    .line 203
    :catch_1
    move-exception v0

    .line 204
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    .line 209
    .line 210
    .line 211
    const-string v2, "Error sleeping during reconnection attempt: "

    .line 212
    .line 213
    invoke-static {v11, v2, v0}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 214
    .line 215
    .line 216
    goto :goto_4

    .line 217
    :cond_4
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 218
    .line 219
    move-wide/from16 v5, v16

    .line 220
    .line 221
    goto/16 :goto_0

    .line 222
    .line 223
    :cond_5
    :goto_4
    const-string v0, "Max retries reached."

    .line 224
    .line 225
    invoke-static {v11, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v1}, Lcom/android/billingclient/api/BillingClientImpl;->o()Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    return v0

    .line 233
    :cond_6
    new-instance v0, Ljava/lang/NullPointerException;

    .line 234
    .line 235
    const-string v2, "ticker"

    .line 236
    .line 237
    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    throw v0
.end method

.method public final declared-synchronized р()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->i:Ljava/util/concurrent/ExecutorService;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->i:Ljava/util/concurrent/ExecutorService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw v0
.end method

.method public final с()Landroid/os/Handler;
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/android/billingclient/api/BillingClientImpl;->х:Landroid/os/Handler;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Landroid/os/Handler;

    .line 11
    .line 12
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final у(Lcom/android/billingclient/api/BillingConfigResponseListener;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/Exception;)V
    .locals 2

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "getBillingConfig got an exception."

    .line 4
    .line 5
    invoke-static {v0, v1, p4}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    const/16 v0, 0xd

    .line 9
    .line 10
    invoke-static {p4}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p4

    .line 14
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/BillingClientImpl;->l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-interface {p1, p2, p3}, Lcom/android/billingclient/api/BillingConfigResponseListener;->onBillingConfigResponse(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/BillingConfig;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final х(Lcom/android/billingclient/api/ConsumeResponseListener;Ljava/lang/String;Lcom/android/billingclient/api/BillingResult;Lׅ/ho2;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0, p5, p6}, Lׅ/zi2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    const/4 p5, 0x4

    .line 7
    invoke-static {p6}, Lcom/android/billingclient/api/zzcg;->zza(Ljava/lang/Exception;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p6

    .line 11
    invoke-virtual {p0, p4, p5, p3, p6}, Lcom/android/billingclient/api/BillingClientImpl;->l(Lׅ/ho2;ILcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, p3, p2}, Lcom/android/billingclient/api/ConsumeResponseListener;->onConsumeResponse(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
