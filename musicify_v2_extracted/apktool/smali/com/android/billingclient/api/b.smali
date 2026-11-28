.class public Lcom/android/billingclient/api/b;
.super Lcom/android/billingclient/api/a;
.source "MusicApp"


# instance fields
.field public A:Z

.field public B:Z

.field public C:Z

.field public final D:LBh/b;

.field public E:Lcom/google/android/gms/internal/play_billing/H;

.field public F:Ljava/util/concurrent/ExecutorService;

.field public final G:Ljava/lang/Long;

.field public final H:Lcom/google/android/gms/internal/play_billing/w;

.field public final a:Ljava/lang/Object;

.field public volatile b:I

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Landroid/os/Handler;

.field public volatile f:Ls6/a0;

.field public final g:Landroid/content/Context;

.field public final h:Ls6/T;

.field public volatile i:Lcom/google/android/gms/internal/play_billing/f;

.field public volatile j:Ls6/D;

.field public k:Z

.field public l:Z

.field public m:I

.field public n:Z

.field public o:Z

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:Z

.field public y:Z

.field public z:Z


# direct methods
.method public constructor <init>(LBh/b;Landroid/content/Context;Lcom/android/billingclient/api/a$a;)V
    .locals 7

    .line 39
    const-string v0, "BillingClient"

    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    const/4 v1, 0x0

    iput v1, p0, Lcom/android/billingclient/api/b;->b:I

    new-instance v2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v2, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    iput v1, p0, Lcom/android/billingclient/api/b;->m:I

    .line 42
    sget v2, Lcom/google/android/gms/internal/play_billing/H;->c:I

    .line 43
    sget-object v2, Lcom/google/android/gms/internal/play_billing/P;->k:Lcom/google/android/gms/internal/play_billing/P;

    .line 44
    iput-object v2, p0, Lcom/android/billingclient/api/b;->E:Lcom/google/android/gms/internal/play_billing/H;

    new-instance v2, Ljava/util/Random;

    .line 45
    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    invoke-virtual {v2}, Ljava/util/Random;->nextLong()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    iput-object v4, p0, Lcom/android/billingclient/api/b;->G:Ljava/lang/Long;

    .line 46
    sget-object v4, Lcom/google/android/gms/internal/play_billing/q;->a:Lcom/google/android/gms/internal/play_billing/w;

    .line 47
    iput-object v4, p0, Lcom/android/billingclient/api/b;->H:Lcom/google/android/gms/internal/play_billing/w;

    const-string v4, "9.1.0"

    iput-object v4, p0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 48
    invoke-static {}, Lcom/android/billingclient/api/b;->n()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 49
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    iput-object v5, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 50
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/L2;->D()Lcom/google/android/gms/internal/play_billing/K2;

    move-result-object v5

    .line 51
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/K2;->n()V

    if-eqz v4, :cond_0

    .line 52
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    iget-object v6, v5, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 53
    check-cast v6, Lcom/google/android/gms/internal/play_billing/L2;

    invoke-static {v6, v4}, Lcom/google/android/gms/internal/play_billing/L2;->C(Lcom/google/android/gms/internal/play_billing/L2;Ljava/lang/String;)V

    .line 54
    :cond_0
    iget-object v4, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 55
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/play_billing/K2;->l(Ljava/lang/String;)V

    .line 56
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    iget-object v4, v5, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 57
    check-cast v4, Lcom/google/android/gms/internal/play_billing/L2;

    invoke-static {v4, v2, v3}, Lcom/google/android/gms/internal/play_billing/L2;->H(Lcom/google/android/gms/internal/play_billing/L2;J)V

    .line 58
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    iget-object p3, v5, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 60
    check-cast p3, Lcom/google/android/gms/internal/play_billing/L2;

    invoke-static {p3}, Lcom/google/android/gms/internal/play_billing/L2;->A(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 61
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 62
    invoke-virtual {v5, p3}, Lcom/google/android/gms/internal/play_billing/K2;->g(I)V

    .line 63
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/K2;->j()V

    .line 64
    invoke-static {v5, p2}, Lcom/android/billingclient/api/b;->r(Lcom/google/android/gms/internal/play_billing/K2;Landroid/content/Context;)V

    :try_start_0
    iget-object p2, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 65
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p2

    iget-object p3, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 66
    invoke-virtual {p3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p3

    .line 67
    invoke-virtual {p2, p3, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p2

    iget p2, p2, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 68
    invoke-virtual {v5, p2}, Lcom/google/android/gms/internal/play_billing/K2;->h(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 69
    :catchall_0
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 70
    :goto_0
    iget-object p2, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 71
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    move-result-object p3

    check-cast p3, Lcom/google/android/gms/internal/play_billing/L2;

    new-instance v1, Ls6/T;

    .line 72
    invoke-direct {v1, p2, p3}, Ls6/T;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/L2;)V

    iput-object v1, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 73
    sget p2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    const/4 p2, 0x5

    .line 74
    invoke-static {v0, p2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 75
    iget-object p2, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    iget-object p3, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    new-instance v0, Ls6/a0;

    const/4 v1, 0x0

    .line 76
    invoke-direct {v0, p2, v1, p3}, Ls6/a0;-><init>(Landroid/content/Context;Ls6/n;Ls6/T;)V

    iput-object v0, p0, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    iput-object p1, p0, Lcom/android/billingclient/api/b;->D:LBh/b;

    iget-object p0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 77
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(LBh/b;Landroid/content/Context;Ls6/n;Lcom/android/billingclient/api/a$a;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, p0, Lcom/android/billingclient/api/b;->b:I

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    iput v0, p0, Lcom/android/billingclient/api/b;->m:I

    .line 3
    sget v1, Lcom/google/android/gms/internal/play_billing/H;->c:I

    .line 4
    sget-object v1, Lcom/google/android/gms/internal/play_billing/P;->k:Lcom/google/android/gms/internal/play_billing/P;

    .line 5
    iput-object v1, p0, Lcom/android/billingclient/api/b;->E:Lcom/google/android/gms/internal/play_billing/H;

    new-instance v1, Ljava/util/Random;

    .line 6
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, p0, Lcom/android/billingclient/api/b;->G:Ljava/lang/Long;

    .line 7
    sget-object v3, Lcom/google/android/gms/internal/play_billing/q;->a:Lcom/google/android/gms/internal/play_billing/w;

    .line 8
    iput-object v3, p0, Lcom/android/billingclient/api/b;->H:Lcom/google/android/gms/internal/play_billing/w;

    const-string v3, "9.1.0"

    iput-object v3, p0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 9
    invoke-static {}, Lcom/android/billingclient/api/b;->n()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 10
    const-string v4, "BillingClient"

    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    iput-object v5, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 11
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/L2;->D()Lcom/google/android/gms/internal/play_billing/K2;

    move-result-object v5

    .line 12
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/K2;->n()V

    if-eqz v3, :cond_0

    .line 13
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    iget-object v6, v5, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 14
    check-cast v6, Lcom/google/android/gms/internal/play_billing/L2;

    invoke-static {v6, v3}, Lcom/google/android/gms/internal/play_billing/L2;->C(Lcom/google/android/gms/internal/play_billing/L2;Ljava/lang/String;)V

    .line 15
    :cond_0
    iget-object v3, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 16
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Lcom/google/android/gms/internal/play_billing/K2;->l(Ljava/lang/String;)V

    .line 17
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    iget-object v3, v5, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 18
    check-cast v3, Lcom/google/android/gms/internal/play_billing/L2;

    invoke-static {v3, v1, v2}, Lcom/google/android/gms/internal/play_billing/L2;->H(Lcom/google/android/gms/internal/play_billing/L2;J)V

    .line 19
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    iget-object p4, v5, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 21
    check-cast p4, Lcom/google/android/gms/internal/play_billing/L2;

    invoke-static {p4}, Lcom/google/android/gms/internal/play_billing/L2;->A(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 22
    sget p4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    invoke-virtual {v5, p4}, Lcom/google/android/gms/internal/play_billing/K2;->g(I)V

    .line 24
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/K2;->j()V

    .line 25
    invoke-static {v5, p2}, Lcom/android/billingclient/api/b;->r(Lcom/google/android/gms/internal/play_billing/K2;Landroid/content/Context;)V

    :try_start_0
    iget-object p2, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 26
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p2

    iget-object p4, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 27
    invoke-virtual {p4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p4

    .line 28
    invoke-virtual {p2, p4, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p2

    iget p2, p2, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 29
    invoke-virtual {v5, p2}, Lcom/google/android/gms/internal/play_billing/K2;->h(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 30
    :catchall_0
    invoke-static {v4}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 31
    :goto_0
    iget-object p2, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 32
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    move-result-object p4

    check-cast p4, Lcom/google/android/gms/internal/play_billing/L2;

    new-instance v0, Ls6/T;

    .line 33
    invoke-direct {v0, p2, p4}, Ls6/T;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/L2;)V

    iput-object v0, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    if-nez p3, :cond_1

    .line 34
    sget p2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    const/4 p2, 0x5

    .line 35
    invoke-static {v4, p2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 36
    :cond_1
    iget-object p2, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    iget-object p4, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    new-instance v0, Ls6/a0;

    .line 37
    invoke-direct {v0, p2, p3, p4}, Ls6/a0;-><init>(Landroid/content/Context;Ls6/n;Ls6/T;)V

    iput-object v0, p0, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    iput-object p1, p0, Lcom/android/billingclient/api/b;->D:LBh/b;

    iget-object p0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 38
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    return-void
.end method

.method public static h(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;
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
    new-instance p5, LRe/p3;

    .line 7
    .line 8
    invoke-direct {p5, p0, p3}, LRe/p3;-><init>(Ljava/util/concurrent/Future;Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    const-wide v0, 0x3fee666666666666L    # 0.95

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    mul-double/2addr p1, v0

    .line 17
    double-to-long p1, p1

    .line 18
    invoke-virtual {p4, p5, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 19
    .line 20
    .line 21
    return-object p0

    .line 22
    :catch_0
    const-string p0, "BillingClient"

    .line 23
    .line 24
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public static n()Ljava/lang/String;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "PrivateApi"
        }
    .end annotation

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

.method public static bridge synthetic p(Lcom/android/billingclient/api/b;I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/android/billingclient/api/b;->m:I

    .line 2
    .line 3
    const/16 v0, 0x1c

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-lt p1, v0, :cond_0

    .line 8
    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->C:Z

    .line 13
    .line 14
    const/16 v0, 0x1a

    .line 15
    .line 16
    if-lt p1, v0, :cond_1

    .line 17
    .line 18
    move v0, v2

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move v0, v1

    .line 21
    :goto_1
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->B:Z

    .line 22
    .line 23
    const/16 v0, 0x18

    .line 24
    .line 25
    if-lt p1, v0, :cond_2

    .line 26
    .line 27
    move v0, v2

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    move v0, v1

    .line 30
    :goto_2
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->A:Z

    .line 31
    .line 32
    const/16 v0, 0x17

    .line 33
    .line 34
    if-lt p1, v0, :cond_3

    .line 35
    .line 36
    move v0, v2

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    move v0, v1

    .line 39
    :goto_3
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->z:Z

    .line 40
    .line 41
    const/16 v0, 0x15

    .line 42
    .line 43
    if-lt p1, v0, :cond_4

    .line 44
    .line 45
    move v0, v2

    .line 46
    goto :goto_4

    .line 47
    :cond_4
    move v0, v1

    .line 48
    :goto_4
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->y:Z

    .line 49
    .line 50
    const/16 v0, 0x14

    .line 51
    .line 52
    if-lt p1, v0, :cond_5

    .line 53
    .line 54
    move v0, v2

    .line 55
    goto :goto_5

    .line 56
    :cond_5
    move v0, v1

    .line 57
    :goto_5
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->x:Z

    .line 58
    .line 59
    const/16 v0, 0x13

    .line 60
    .line 61
    if-lt p1, v0, :cond_6

    .line 62
    .line 63
    move v0, v2

    .line 64
    goto :goto_6

    .line 65
    :cond_6
    move v0, v1

    .line 66
    :goto_6
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->w:Z

    .line 67
    .line 68
    const/16 v0, 0x12

    .line 69
    .line 70
    if-lt p1, v0, :cond_7

    .line 71
    .line 72
    move v0, v2

    .line 73
    goto :goto_7

    .line 74
    :cond_7
    move v0, v1

    .line 75
    :goto_7
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->v:Z

    .line 76
    .line 77
    const/16 v0, 0x11

    .line 78
    .line 79
    if-lt p1, v0, :cond_8

    .line 80
    .line 81
    move v0, v2

    .line 82
    goto :goto_8

    .line 83
    :cond_8
    move v0, v1

    .line 84
    :goto_8
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->u:Z

    .line 85
    .line 86
    const/16 v0, 0x10

    .line 87
    .line 88
    if-lt p1, v0, :cond_9

    .line 89
    .line 90
    move v0, v2

    .line 91
    goto :goto_9

    .line 92
    :cond_9
    move v0, v1

    .line 93
    :goto_9
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->t:Z

    .line 94
    .line 95
    const/16 v0, 0xf

    .line 96
    .line 97
    if-lt p1, v0, :cond_a

    .line 98
    .line 99
    move v0, v2

    .line 100
    goto :goto_a

    .line 101
    :cond_a
    move v0, v1

    .line 102
    :goto_a
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->s:Z

    .line 103
    .line 104
    const/16 v0, 0xe

    .line 105
    .line 106
    if-lt p1, v0, :cond_b

    .line 107
    .line 108
    move v0, v2

    .line 109
    goto :goto_b

    .line 110
    :cond_b
    move v0, v1

    .line 111
    :goto_b
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->r:Z

    .line 112
    .line 113
    const/16 v0, 0xc

    .line 114
    .line 115
    if-lt p1, v0, :cond_c

    .line 116
    .line 117
    move v0, v2

    .line 118
    goto :goto_c

    .line 119
    :cond_c
    move v0, v1

    .line 120
    :goto_c
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->q:Z

    .line 121
    .line 122
    const/16 v0, 0x9

    .line 123
    .line 124
    if-lt p1, v0, :cond_d

    .line 125
    .line 126
    move v0, v2

    .line 127
    goto :goto_d

    .line 128
    :cond_d
    move v0, v1

    .line 129
    :goto_d
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->p:Z

    .line 130
    .line 131
    const/16 v0, 0x8

    .line 132
    .line 133
    if-lt p1, v0, :cond_e

    .line 134
    .line 135
    move v0, v2

    .line 136
    goto :goto_e

    .line 137
    :cond_e
    move v0, v1

    .line 138
    :goto_e
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->o:Z

    .line 139
    .line 140
    const/4 v0, 0x6

    .line 141
    if-lt p1, v0, :cond_f

    .line 142
    .line 143
    move v1, v2

    .line 144
    :cond_f
    iput-boolean v1, p0, Lcom/android/billingclient/api/b;->n:Z

    .line 145
    .line 146
    return-void
.end method

.method public static q(Lcom/android/billingclient/api/b;I)V
    .locals 9

    .line 1
    if-nez p1, :cond_7

    .line 2
    .line 3
    iget-object p1, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    iget v0, p0, Lcom/android/billingclient/api/b;->b:I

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
    move-exception v0

    .line 14
    move-object p0, v0

    .line 15
    goto :goto_3

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/b;->E(I)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object v1, v2

    .line 29
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    if-eqz v1, :cond_6

    .line 31
    .line 32
    iget-boolean p0, p0, Lcom/android/billingclient/api/b;->y:Z

    .line 33
    .line 34
    new-instance v5, Landroid/content/IntentFilter;

    .line 35
    .line 36
    const-string p1, "com.android.vending.billing.PURCHASES_UPDATED"

    .line 37
    .line 38
    invoke-direct {v5, p1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance p1, Landroid/content/IntentFilter;

    .line 42
    .line 43
    const-string v3, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"

    .line 44
    .line 45
    invoke-direct {p1, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v3, "com.android.vending.billing.ALTERNATIVE_BILLING"

    .line 49
    .line 50
    invoke-virtual {p1, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iput-boolean p0, v1, Ls6/a0;->f:Z

    .line 54
    .line 55
    iget-object p0, v1, Ls6/a0;->e:Ls6/Z;

    .line 56
    .line 57
    iget-object v3, v1, Ls6/a0;->a:Landroid/content/Context;

    .line 58
    .line 59
    invoke-virtual {p0, v3, p1}, Ls6/Z;->a(Landroid/content/Context;Landroid/content/IntentFilter;)V

    .line 60
    .line 61
    .line 62
    iget-boolean p0, v1, Ls6/a0;->f:Z

    .line 63
    .line 64
    if-eqz p0, :cond_5

    .line 65
    .line 66
    iget-object v4, v1, Ls6/a0;->d:Ls6/Z;

    .line 67
    .line 68
    monitor-enter v4

    .line 69
    :try_start_1
    iget-boolean p0, v4, Ls6/Z;->a:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    .line 71
    if-eqz p0, :cond_2

    .line 72
    .line 73
    monitor-exit v4

    .line 74
    return-void

    .line 75
    :cond_2
    :try_start_2
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 76
    .line 77
    const-string v6, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST"

    .line 78
    .line 79
    const/16 p1, 0x21

    .line 80
    .line 81
    const/4 v1, 0x1

    .line 82
    if-lt p0, p1, :cond_4

    .line 83
    .line 84
    iget-boolean p0, v4, Ls6/Z;->b:Z

    .line 85
    .line 86
    if-eq v1, p0, :cond_3

    .line 87
    .line 88
    const/4 v0, 0x4

    .line 89
    :cond_3
    move v8, v0

    .line 90
    const/4 v7, 0x0

    .line 91
    invoke-virtual/range {v3 .. v8}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :catchall_1
    move-exception v0

    .line 96
    move-object p0, v0

    .line 97
    goto :goto_2

    .line 98
    :cond_4
    invoke-virtual {v3, v4, v5, v6, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    .line 99
    .line 100
    .line 101
    :goto_1
    iput-boolean v1, v4, Ls6/Z;->a:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 102
    .line 103
    monitor-exit v4

    .line 104
    return-void

    .line 105
    :goto_2
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 106
    throw p0

    .line 107
    :cond_5
    iget-object p0, v1, Ls6/a0;->d:Ls6/Z;

    .line 108
    .line 109
    invoke-virtual {p0, v3, v5}, Ls6/Z;->a(Landroid/content/Context;Landroid/content/IntentFilter;)V

    .line 110
    .line 111
    .line 112
    :cond_6
    return-void

    .line 113
    :goto_3
    :try_start_4
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 114
    throw p0

    .line 115
    :cond_7
    const/4 p1, 0x0

    .line 116
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/b;->E(I)V

    .line 117
    .line 118
    .line 119
    return-void
.end method

.method public static final r(Lcom/google/android/gms/internal/play_billing/K2;Landroid/content/Context;)V
    .locals 4

    .line 1
    :try_start_0
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/app/ActivityManager;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance v0, Landroid/app/ActivityManager$MemoryInfo;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    .line 17
    .line 18
    .line 19
    iget-wide v0, v0, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    .line 20
    .line 21
    const-wide/32 v2, 0x100000

    .line 22
    .line 23
    .line 24
    div-long/2addr v0, v2

    .line 25
    long-to-int p1, v0

    .line 26
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 30
    .line 31
    check-cast v0, Lcom/google/android/gms/internal/play_billing/L2;

    .line 32
    .line 33
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/play_billing/L2;->z(Lcom/google/android/gms/internal/play_billing/L2;I)V

    .line 34
    .line 35
    .line 36
    sget-object p1, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 42
    .line 43
    check-cast p1, Lcom/google/android/gms/internal/play_billing/L2;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/L2;->v(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 46
    .line 47
    .line 48
    sget-object p1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 54
    .line 55
    check-cast p1, Lcom/google/android/gms/internal/play_billing/L2;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/L2;->y(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 58
    .line 59
    .line 60
    sget-object p1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 66
    .line 67
    check-cast p1, Lcom/google/android/gms/internal/play_billing/L2;

    .line 68
    .line 69
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/L2;->x(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 70
    .line 71
    .line 72
    sget-object p1, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 75
    .line 76
    .line 77
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 78
    .line 79
    check-cast p0, Lcom/google/android/gms/internal/play_billing/L2;

    .line 80
    .line 81
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/L2;->w(Lcom/google/android/gms/internal/play_billing/L2;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    .line 84
    :cond_0
    return-void

    .line 85
    :catch_0
    const-string p0, "BillingClient"

    .line 86
    .line 87
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method


# virtual methods
.method public final A(ILcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 7
    .line 8
    invoke-static {p3}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/B2;->u()Lcom/google/android/gms/internal/play_billing/y2;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/y2;->h(I)V

    .line 17
    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/play_billing/y2;->g(Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    if-eqz p3, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 27
    .line 28
    .line 29
    iget-object p1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 30
    .line 31
    check-cast p1, Lcom/google/android/gms/internal/play_billing/B2;

    .line 32
    .line 33
    invoke-static {p1, p3}, Lcom/google/android/gms/internal/play_billing/B2;->v(Lcom/google/android/gms/internal/play_billing/B2;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u2;->w()Lcom/google/android/gms/internal/play_billing/t2;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/play_billing/t2;->g(Lcom/google/android/gms/internal/play_billing/y2;)V

    .line 41
    .line 42
    .line 43
    const/16 p2, 0x1e

    .line 44
    .line 45
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/play_billing/t2;->i(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lcom/google/android/gms/internal/play_billing/u2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    const-string p1, "BillingLogger"

    .line 56
    .line 57
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const/4 p1, 0x0

    .line 61
    :goto_0
    invoke-virtual {p0, p1}, Ls6/T;->a(Lcom/google/android/gms/internal/play_billing/u2;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final B(Lcom/google/android/gms/internal/play_billing/u2;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 2
    .line 3
    iget p0, p0, Lcom/android/billingclient/api/b;->m:I

    .line 4
    .line 5
    invoke-virtual {v0, p1, p0}, Ls6/T;->b(Lcom/google/android/gms/internal/play_billing/u2;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    const-string p0, "BillingClient"

    .line 10
    .line 11
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final C(Lcom/google/android/gms/internal/play_billing/x2;)V
    .locals 4

    .line 1
    const-string v0, "BillingLogger"

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 4
    .line 5
    iget p0, p0, Lcom/android/billingclient/api/b;->m:I

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 8
    .line 9
    .line 10
    :try_start_1
    iget-object v2, v1, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 11
    .line 12
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lcom/google/android/gms/internal/play_billing/K2;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 19
    .line 20
    .line 21
    iget-object v3, v2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 22
    .line 23
    check-cast v3, Lcom/google/android/gms/internal/play_billing/L2;

    .line 24
    .line 25
    invoke-static {v3, p0}, Lcom/google/android/gms/internal/play_billing/L2;->G(Lcom/google/android/gms/internal/play_billing/L2;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Lcom/google/android/gms/internal/play_billing/L2;

    .line 33
    .line 34
    iput-object p0, v1, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 35
    .line 36
    :try_start_2
    invoke-virtual {v1, p1, p0}, Ls6/T;->j(Lcom/google/android/gms/internal/play_billing/x2;Lcom/google/android/gms/internal/play_billing/L2;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    :try_start_3
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_1
    :try_start_4
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void

    .line 48
    :catchall_2
    const-string p0, "BillingClient"

    .line 49
    .line 50
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final D(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V
    .locals 3

    .line 1
    :try_start_0
    sget v0, Ls6/O;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 4
    .line 5
    const/4 v1, 0x6

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {p2, v1, p1, v2, v0}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/google/android/gms/internal/play_billing/t2;

    .line 16
    .line 17
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/k3;->t()Lcom/google/android/gms/internal/play_billing/j3;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p2, v0}, Lcom/google/android/gms/internal/play_billing/j3;->g(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/j3;->h()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/play_billing/t2;->h(Lcom/google/android/gms/internal/play_billing/j3;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/google/android/gms/internal/play_billing/u2;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/b;->B(Lcom/google/android/gms/internal/play_billing/u2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catchall_0
    const-string p0, "BillingClient"

    .line 42
    .line 43
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final E(I)V
    .locals 6

    .line 1
    const-string v0, "Setting clientState from "

    .line 2
    .line 3
    iget-object v1, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget v2, p0, Lcom/android/billingclient/api/b;->b:I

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
    move-exception p0

    .line 14
    goto :goto_2

    .line 15
    :cond_0
    const-string v2, "BillingClient"

    .line 16
    .line 17
    iget v3, p0, Lcom/android/billingclient/api/b;->b:I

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
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iput p1, p0, Lcom/android/billingclient/api/b;->b:I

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
    throw p0
.end method

.method public final F(Ls6/d;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->J()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->k()Lcom/android/billingclient/api/d;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    monitor-exit v0

    .line 15
    goto/16 :goto_3

    .line 16
    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto/16 :goto_4

    .line 19
    .line 20
    :cond_0
    iget v1, p0, Lcom/android/billingclient/api/b;->b:I

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, 0x5

    .line 24
    if-ne v1, v2, :cond_1

    .line 25
    .line 26
    const-string v1, "BillingClient"

    .line 27
    .line 28
    sget v2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 29
    .line 30
    invoke-static {v1, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 31
    .line 32
    .line 33
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzK:Lcom/google/android/gms/internal/play_billing/A2;

    .line 34
    .line 35
    sget-object v2, Lcom/android/billingclient/api/i;->d:Lcom/android/billingclient/api/d;

    .line 36
    .line 37
    invoke-virtual {p0, v2, v1}, Lcom/android/billingclient/api/b;->D(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 38
    .line 39
    .line 40
    monitor-exit v0

    .line 41
    :goto_0
    move-object p0, v2

    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :cond_1
    iget v1, p0, Lcom/android/billingclient/api/b;->b:I

    .line 45
    .line 46
    const/4 v4, 0x3

    .line 47
    if-ne v1, v4, :cond_2

    .line 48
    .line 49
    const-string v1, "BillingClient"

    .line 50
    .line 51
    sget v2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 52
    .line 53
    invoke-static {v1, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 54
    .line 55
    .line 56
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzL:Lcom/google/android/gms/internal/play_billing/A2;

    .line 57
    .line 58
    sget-object v2, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 59
    .line 60
    invoke-virtual {p0, v2, v1}, Lcom/android/billingclient/api/b;->D(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 61
    .line 62
    .line 63
    monitor-exit v0

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-virtual {p0, v2}, Lcom/android/billingclient/api/b;->E(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->G()V

    .line 69
    .line 70
    .line 71
    const-string v1, "BillingClient"

    .line 72
    .line 73
    const-string v4, "Starting in-app billing setup."

    .line 74
    .line 75
    invoke-static {v1, v4}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v1, Ls6/D;

    .line 79
    .line 80
    invoke-direct {v1, p0, p1}, Ls6/D;-><init>(Lcom/android/billingclient/api/b;Ls6/d;)V

    .line 81
    .line 82
    .line 83
    iput-object v1, p0, Lcom/android/billingclient/api/b;->j:Ls6/D;

    .line 84
    .line 85
    iget-object v1, p0, Lcom/android/billingclient/api/b;->j:Ls6/D;

    .line 86
    .line 87
    iget-object v4, v1, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 88
    .line 89
    iget-object v4, v4, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 90
    .line 91
    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    :try_start_1
    iget-object v1, v1, Ls6/D;->b:Lcom/google/android/gms/internal/play_billing/t;

    .line 93
    .line 94
    const-wide/16 v5, 0x0

    .line 95
    .line 96
    iput-wide v5, v1, Lcom/google/android/gms/internal/play_billing/t;->c:J

    .line 97
    .line 98
    const/4 v5, 0x0

    .line 99
    iput-boolean v5, v1, Lcom/google/android/gms/internal/play_billing/t;->b:Z

    .line 100
    .line 101
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/t;->a()V

    .line 102
    .line 103
    .line 104
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 105
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 106
    new-instance v0, Landroid/content/Intent;

    .line 107
    .line 108
    const-string v1, "com.android.vending.billing.InAppBillingService.BIND"

    .line 109
    .line 110
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const-string v1, "com.android.vending"

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 119
    .line 120
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1, v0, v5}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    if-eqz v1, :cond_8

    .line 129
    .line 130
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    if-nez v4, :cond_8

    .line 135
    .line 136
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    check-cast v1, Landroid/content/pm/ResolveInfo;

    .line 141
    .line 142
    iget-object v1, v1, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 143
    .line 144
    if-eqz v1, :cond_7

    .line 145
    .line 146
    iget-object v4, v1, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 147
    .line 148
    iget-object v1, v1, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 149
    .line 150
    const-string v6, "com.android.vending"

    .line 151
    .line 152
    invoke-static {v4, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    if-eqz v6, :cond_6

    .line 157
    .line 158
    if-eqz v1, :cond_6

    .line 159
    .line 160
    new-instance v6, Landroid/content/ComponentName;

    .line 161
    .line 162
    invoke-direct {v6, v4, v1}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    new-instance v1, Landroid/content/Intent;

    .line 166
    .line 167
    invoke-direct {v1, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, v6}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 171
    .line 172
    .line 173
    iget-object v0, p0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 174
    .line 175
    const-string v4, "playBillingLibraryVersion"

    .line 176
    .line 177
    invoke-virtual {v1, v4, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 178
    .line 179
    .line 180
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 181
    .line 182
    monitor-enter v0

    .line 183
    :try_start_3
    iget v4, p0, Lcom/android/billingclient/api/b;->b:I

    .line 184
    .line 185
    const/4 v6, 0x2

    .line 186
    if-ne v4, v6, :cond_3

    .line 187
    .line 188
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->k()Lcom/android/billingclient/api/d;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    monitor-exit v0

    .line 193
    goto :goto_3

    .line 194
    :catchall_1
    move-exception p0

    .line 195
    goto :goto_1

    .line 196
    :cond_3
    iget v4, p0, Lcom/android/billingclient/api/b;->b:I

    .line 197
    .line 198
    if-eq v4, v2, :cond_4

    .line 199
    .line 200
    const-string v1, "BillingClient"

    .line 201
    .line 202
    invoke-static {v1, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 203
    .line 204
    .line 205
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzba:Lcom/google/android/gms/internal/play_billing/A2;

    .line 206
    .line 207
    sget-object v2, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 208
    .line 209
    invoke-virtual {p0, v2, v1}, Lcom/android/billingclient/api/b;->D(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 210
    .line 211
    .line 212
    monitor-exit v0

    .line 213
    goto/16 :goto_0

    .line 214
    .line 215
    :cond_4
    iget-object v4, p0, Lcom/android/billingclient/api/b;->j:Ls6/D;

    .line 216
    .line 217
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 218
    iget-object v0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 219
    .line 220
    invoke-virtual {v0, v1, v4, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    if-eqz v0, :cond_5

    .line 225
    .line 226
    const-string p0, "BillingClient"

    .line 227
    .line 228
    const-string v0, "Service was bonded successfully."

    .line 229
    .line 230
    invoke-static {p0, v0}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    const/4 p0, 0x0

    .line 234
    goto :goto_3

    .line 235
    :cond_5
    const-string v0, "BillingClient"

    .line 236
    .line 237
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzM:Lcom/google/android/gms/internal/play_billing/A2;

    .line 238
    .line 239
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 240
    .line 241
    .line 242
    goto :goto_2

    .line 243
    :goto_1
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 244
    throw p0

    .line 245
    :cond_6
    const-string v0, "BillingClient"

    .line 246
    .line 247
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzN:Lcom/google/android/gms/internal/play_billing/A2;

    .line 248
    .line 249
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 250
    .line 251
    .line 252
    goto :goto_2

    .line 253
    :cond_7
    const-string v0, "BillingClient"

    .line 254
    .line 255
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzN:Lcom/google/android/gms/internal/play_billing/A2;

    .line 256
    .line 257
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 258
    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_8
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzO:Lcom/google/android/gms/internal/play_billing/A2;

    .line 262
    .line 263
    :goto_2
    invoke-virtual {p0, v5}, Lcom/android/billingclient/api/b;->E(I)V

    .line 264
    .line 265
    .line 266
    const-string v0, "BillingClient"

    .line 267
    .line 268
    const-string v2, "Billing service unavailable on device."

    .line 269
    .line 270
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    sget-object v0, Lcom/android/billingclient/api/i;->b:Lcom/android/billingclient/api/d;

    .line 274
    .line 275
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/b;->D(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 276
    .line 277
    .line 278
    move-object p0, v0

    .line 279
    :goto_3
    if-eqz p0, :cond_9

    .line 280
    .line 281
    invoke-interface {p1, p0}, Ls6/d;->onBillingSetupFinished(Lcom/android/billingclient/api/d;)V

    .line 282
    .line 283
    .line 284
    :cond_9
    return-void

    .line 285
    :catchall_2
    move-exception p0

    .line 286
    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 287
    :try_start_6
    throw p0

    .line 288
    :goto_4
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 289
    throw p0
.end method

.method public final G()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/b;->j:Ls6/D;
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
    iget-object v2, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/android/billingclient/api/b;->j:Ls6/D;

    .line 12
    .line 13
    invoke-virtual {v2, v3}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 14
    .line 15
    .line 16
    :try_start_2
    iput-object v1, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 17
    .line 18
    iput-object v1, p0, Lcom/android/billingclient/api/b;->j:Ls6/D;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :catchall_1
    :try_start_3
    const-string v2, "BillingClient"

    .line 24
    .line 25
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 26
    .line 27
    .line 28
    :try_start_4
    iput-object v1, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 29
    .line 30
    iput-object v1, p0, Lcom/android/billingclient/api/b;->j:Ls6/D;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_2
    move-exception v2

    .line 34
    iput-object v1, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 35
    .line 36
    iput-object v1, p0, Lcom/android/billingclient/api/b;->j:Ls6/D;

    .line 37
    .line 38
    throw v2

    .line 39
    :cond_0
    :goto_0
    monitor-exit v0

    .line 40
    return-void

    .line 41
    :goto_1
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 42
    throw p0
.end method

.method public final H()Z
    .locals 4

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Reconnection succeeded with result: "

    .line 4
    .line 5
    :try_start_0
    const-string v2, "Already connected or not opted into auto reconnection."

    .line 6
    .line 7
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 11
    .line 12
    new-instance v3, Lcom/google/android/gms/internal/play_billing/n0;

    .line 13
    .line 14
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget v2, v2, Lcom/android/billingclient/api/d;->a:I

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    new-instance v3, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catch_0
    move-exception v1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v1, 0x5

    .line 42
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :goto_0
    instance-of v1, v1, Ljava/lang/InterruptedException;

    .line 47
    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    .line 55
    .line 56
    .line 57
    :cond_1
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :goto_1
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->J()Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    return p0
.end method

.method public final I(J)Z
    .locals 19

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    iget-object v3, v2, Lcom/android/billingclient/api/b;->H:Lcom/google/android/gms/internal/play_billing/w;

    .line 4
    .line 5
    if-eqz v3, :cond_6

    .line 6
    .line 7
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/w;->a()J

    .line 8
    .line 9
    .line 10
    move-result-wide v4

    .line 11
    sget v6, LGj/a;->d:I

    .line 12
    .line 13
    move-wide/from16 v8, p1

    .line 14
    .line 15
    const/4 v7, 0x1

    .line 16
    :goto_0
    const-string v10, "BillingClient"

    .line 17
    .line 18
    const/4 v11, 0x5

    .line 19
    if-gt v7, v6, :cond_5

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
    sget v0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 32
    .line 33
    invoke-static {v10, v11}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/android/billingclient/api/b;->J()Z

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
    const-string v0, "Already connected or not opted into auto reconnection."

    .line 44
    .line 45
    invoke-static {v10, v0}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    sget-object v0, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 49
    .line 50
    new-instance v8, Lcom/google/android/gms/internal/play_billing/n0;

    .line 51
    .line 52
    sget-object v8, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 53
    .line 54
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    iget v0, v0, Lcom/android/billingclient/api/d;->a:I

    .line 58
    .line 59
    if-nez v0, :cond_1

    .line 60
    .line 61
    new-instance v8, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v9, "Reconnection succeeded with result: "

    .line 67
    .line 68
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {v10, v0}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, Lcom/android/billingclient/api/b;->J()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    return v0

    .line 86
    :cond_1
    invoke-static {v10, v11}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :goto_1
    instance-of v0, v0, Ljava/lang/InterruptedException;

    .line 91
    .line 92
    if-eqz v0, :cond_2

    .line 93
    .line 94
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 99
    .line 100
    .line 101
    :cond_2
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :goto_2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 105
    .line 106
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/w;->a()J

    .line 107
    .line 108
    .line 109
    move-result-wide v8

    .line 110
    sub-long/2addr v8, v4

    .line 111
    add-long/2addr v8, v12

    .line 112
    sget-object v14, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 113
    .line 114
    invoke-virtual {v0, v8, v9, v14}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 115
    .line 116
    .line 117
    move-result-wide v8

    .line 118
    sub-long v8, p1, v8

    .line 119
    .line 120
    add-int/lit8 v15, v7, -0x1

    .line 121
    .line 122
    const/16 v16, 0x1

    .line 123
    .line 124
    int-to-double v1, v15

    .line 125
    move-wide/from16 v17, v12

    .line 126
    .line 127
    const-wide/high16 v12, 0x4000000000000000L    # 2.0

    .line 128
    .line 129
    invoke-static {v12, v13, v1, v2}, Ljava/lang/Math;->pow(DD)D

    .line 130
    .line 131
    .line 132
    move-result-wide v1

    .line 133
    double-to-long v1, v1

    .line 134
    const-wide/16 v12, 0x3e8

    .line 135
    .line 136
    mul-long/2addr v1, v12

    .line 137
    cmp-long v12, v8, v1

    .line 138
    .line 139
    if-gez v12, :cond_3

    .line 140
    .line 141
    invoke-static {v10, v11}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 142
    .line 143
    .line 144
    invoke-virtual/range {p0 .. p0}, Lcom/android/billingclient/api/b;->J()Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    return v0

    .line 149
    :cond_3
    if-ge v7, v6, :cond_4

    .line 150
    .line 151
    cmp-long v12, v1, v17

    .line 152
    .line 153
    if-lez v12, :cond_4

    .line 154
    .line 155
    :try_start_1
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/w;->a()J

    .line 159
    .line 160
    .line 161
    move-result-wide v1

    .line 162
    sub-long/2addr v1, v4

    .line 163
    add-long v1, v1, v17

    .line 164
    .line 165
    invoke-virtual {v0, v1, v2, v14}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 166
    .line 167
    .line 168
    move-result-wide v0
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 169
    sub-long v0, p1, v0

    .line 170
    .line 171
    move-wide v8, v0

    .line 172
    goto :goto_3

    .line 173
    :catch_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 178
    .line 179
    .line 180
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_4
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 185
    .line 186
    move-object/from16 v2, p0

    .line 187
    .line 188
    goto/16 :goto_0

    .line 189
    .line 190
    :cond_5
    :goto_4
    sget v0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 191
    .line 192
    invoke-static {v10, v11}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 193
    .line 194
    .line 195
    invoke-virtual/range {p0 .. p0}, Lcom/android/billingclient/api/b;->J()Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    return v0

    .line 200
    :cond_6
    new-instance v0, Ljava/lang/NullPointerException;

    .line 201
    .line 202
    const-string v1, "ticker"

    .line 203
    .line 204
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw v0
.end method

.method public final J()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/android/billingclient/api/b;->b:I

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x0

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/android/billingclient/api/b;->j:Ls6/D;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p0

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
    throw p0
.end method

.method public final K(Lcom/android/billingclient/api/d;)V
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
    new-instance v0, Lge/G;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Lge/G;-><init>(Lcom/android/billingclient/api/b;Lcom/android/billingclient/api/d;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public a(Ls6/b;Ls6/c;)V
    .locals 6

    .line 1
    new-instance v0, Ls6/t;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Ls6/t;-><init>(Lcom/android/billingclient/api/b;Ls6/c;Ls6/b;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, LRe/m3;

    .line 7
    .line 8
    const/4 p1, 0x2

    .line 9
    invoke-direct {v3, p0, p1, p2}, LRe/m3;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->i()Landroid/os/Handler;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->g()Ljava/util/concurrent/ExecutorService;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    const-wide/16 v1, 0x7530

    .line 21
    .line 22
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/b;->h(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->l()Lcom/android/billingclient/api/d;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzy:Lcom/google/android/gms/internal/play_billing/A2;

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p2, p1}, Ls6/c;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/d;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public b()V
    .locals 4

    .line 1
    :try_start_0
    sget v0, Ls6/O;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 4
    .line 5
    const/16 v1, 0xc

    .line 6
    .line 7
    invoke-static {v1, v0}, Ls6/O;->c(ILcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/x2;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/b;->C(Lcom/google/android/gms/internal/play_billing/x2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    const-string v0, "BillingClient"

    .line 16
    .line 17
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 21
    .line 22
    monitor-enter v0

    .line 23
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    iget-object v1, p0, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    .line 28
    .line 29
    iget-object v2, v1, Ls6/a0;->d:Ls6/Z;

    .line 30
    .line 31
    iget-object v3, v1, Ls6/a0;->a:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ls6/Z;->b(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, v1, Ls6/a0;->e:Ls6/Z;

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Ls6/Z;->b(Landroid/content/Context;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_1
    :try_start_2
    const-string v1, "BillingClient"

    .line 43
    .line 44
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 45
    .line 46
    .line 47
    :cond_0
    :goto_1
    :try_start_3
    const-string v1, "BillingClient"

    .line 48
    .line 49
    const-string v2, "Unbinding from service."

    .line 50
    .line 51
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->G()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :catchall_2
    :try_start_4
    const-string v1, "BillingClient"

    .line 59
    .line 60
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 61
    .line 62
    .line 63
    :goto_2
    const/4 v1, 0x3

    .line 64
    const/4 v2, 0x0

    .line 65
    :try_start_5
    monitor-enter p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 66
    :try_start_6
    iget-object v3, p0, Lcom/android/billingclient/api/b;->F:Ljava/util/concurrent/ExecutorService;

    .line 67
    .line 68
    if-eqz v3, :cond_1

    .line 69
    .line 70
    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    iput-object v2, p0, Lcom/android/billingclient/api/b;->F:Ljava/util/concurrent/ExecutorService;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 74
    .line 75
    :cond_1
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 76
    goto :goto_3

    .line 77
    :catchall_3
    move-exception v2

    .line 78
    goto :goto_4

    .line 79
    :goto_3
    :try_start_8
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/b;->E(I)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 80
    .line 81
    .line 82
    goto :goto_5

    .line 83
    :catchall_4
    move-exception p0

    .line 84
    goto :goto_6

    .line 85
    :goto_4
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 86
    :try_start_a
    throw v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 87
    :catchall_5
    :try_start_b
    const-string v2, "BillingClient"

    .line 88
    .line 89
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 90
    .line 91
    .line 92
    goto :goto_3

    .line 93
    :goto_5
    :try_start_c
    monitor-exit v0

    .line 94
    return-void

    .line 95
    :catchall_6
    move-exception v2

    .line 96
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/b;->E(I)V

    .line 97
    .line 98
    .line 99
    throw v2

    .line 100
    :goto_6
    monitor-exit v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 101
    throw p0
.end method

.method public c(Landroid/app/Activity;Lcom/android/billingclient/api/c;)Lcom/android/billingclient/api/d;
    .locals 28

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
    const/4 v0, 0x0

    .line 8
    const/4 v8, 0x5

    .line 9
    const/4 v2, 0x1

    .line 10
    new-instance v3, Ljava/util/Random;

    .line 11
    .line 12
    invoke-direct {v3}, Ljava/util/Random;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/util/Random;->nextLong()J

    .line 16
    .line 17
    .line 18
    move-result-wide v3

    .line 19
    iget-object v6, v1, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    .line 20
    .line 21
    if-eqz v6, :cond_49

    .line 22
    .line 23
    iget-object v6, v1, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    .line 24
    .line 25
    iget-object v6, v6, Ls6/a0;->b:Ls6/n;

    .line 26
    .line 27
    if-eqz v6, :cond_49

    .line 28
    .line 29
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/android/billingclient/api/b;->H()Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-nez v6, :cond_0

    .line 37
    .line 38
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzb:Lcom/google/android/gms/internal/play_billing/A2;

    .line 39
    .line 40
    sget-object v2, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 41
    .line 42
    invoke-virtual {v1, v0, v2, v3, v4}, Lcom/android/billingclient/api/b;->v(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;J)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v2}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 46
    .line 47
    .line 48
    return-object v2

    .line 49
    :cond_0
    iget-object v6, v1, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 50
    .line 51
    monitor-enter v6

    .line 52
    :try_start_0
    iget-object v10, v1, Lcom/android/billingclient/api/b;->j:Ls6/D;

    .line 53
    .line 54
    if-eqz v10, :cond_1

    .line 55
    .line 56
    iget-object v10, v1, Lcom/android/billingclient/api/b;->j:Ls6/D;

    .line 57
    .line 58
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    goto/16 :goto_21

    .line 64
    .line 65
    :cond_1
    :goto_0
    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    new-instance v6, Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 69
    .line 70
    .line 71
    iget-object v10, v5, Lcom/android/billingclient/api/c;->d:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 74
    .line 75
    .line 76
    iget-object v10, v5, Lcom/android/billingclient/api/c;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 77
    .line 78
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v11

    .line 82
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v12

    .line 86
    if-eqz v12, :cond_2

    .line 87
    .line 88
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    goto :goto_1

    .line 93
    :cond_2
    const/4 v11, 0x0

    .line 94
    :goto_1
    check-cast v11, Ls6/X;

    .line 95
    .line 96
    invoke-virtual {v10}, Lcom/google/android/gms/internal/play_billing/D;->iterator()Ljava/util/Iterator;

    .line 97
    .line 98
    .line 99
    move-result-object v12

    .line 100
    check-cast v12, Lcom/google/android/gms/internal/play_billing/A;

    .line 101
    .line 102
    invoke-virtual {v12}, Lcom/google/android/gms/internal/play_billing/A;->hasNext()Z

    .line 103
    .line 104
    .line 105
    move-result v13

    .line 106
    if-eqz v13, :cond_3

    .line 107
    .line 108
    invoke-virtual {v12}, Lcom/google/android/gms/internal/play_billing/A;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v12

    .line 112
    goto :goto_2

    .line 113
    :cond_3
    const/4 v12, 0x0

    .line 114
    :goto_2
    check-cast v12, Lcom/android/billingclient/api/c$b;

    .line 115
    .line 116
    if-nez v11, :cond_48

    .line 117
    .line 118
    iget-object v11, v12, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 119
    .line 120
    move-object v13, v5

    .line 121
    move-wide v4, v3

    .line 122
    iget-object v3, v11, Lcom/android/billingclient/api/e;->c:Ljava/lang/String;

    .line 123
    .line 124
    iget-object v11, v11, Lcom/android/billingclient/api/e;->d:Ljava/lang/String;

    .line 125
    .line 126
    const-string v14, "subs"

    .line 127
    .line 128
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v14

    .line 132
    move-object v15, v6

    .line 133
    const/4 v6, 0x0

    .line 134
    if-eqz v14, :cond_5

    .line 135
    .line 136
    iget-boolean v14, v1, Lcom/android/billingclient/api/b;->k:Z

    .line 137
    .line 138
    if-eqz v14, :cond_4

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_4
    const-string v0, "BillingClient"

    .line 142
    .line 143
    sget v2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 144
    .line 145
    invoke-static {v0, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 146
    .line 147
    .line 148
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzi:Lcom/google/android/gms/internal/play_billing/A2;

    .line 149
    .line 150
    sget-object v3, Lcom/android/billingclient/api/i;->l:Lcom/android/billingclient/api/d;

    .line 151
    .line 152
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/b;->x(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;JZ)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 156
    .line 157
    .line 158
    return-object v3

    .line 159
    :cond_5
    :goto_3
    iget-object v14, v13, Lcom/android/billingclient/api/c;->b:Lcom/android/billingclient/api/c$c;

    .line 160
    .line 161
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    iget v14, v14, Lcom/android/billingclient/api/c$c;->b:I

    .line 165
    .line 166
    if-nez v14, :cond_8

    .line 167
    .line 168
    iget-boolean v14, v13, Lcom/android/billingclient/api/c;->a:Z

    .line 169
    .line 170
    if-nez v14, :cond_8

    .line 171
    .line 172
    iget-object v14, v13, Lcom/android/billingclient/api/c;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 173
    .line 174
    if-eqz v14, :cond_6

    .line 175
    .line 176
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 177
    .line 178
    .line 179
    move-result v6

    .line 180
    move v9, v0

    .line 181
    const/16 v17, 0x0

    .line 182
    .line 183
    :goto_4
    if-ge v9, v6, :cond_7

    .line 184
    .line 185
    invoke-interface {v14, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v18

    .line 189
    check-cast v18, Lcom/android/billingclient/api/c$b;

    .line 190
    .line 191
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    add-int/2addr v9, v2

    .line 195
    goto :goto_4

    .line 196
    :cond_6
    const/16 v17, 0x0

    .line 197
    .line 198
    :cond_7
    const/4 v6, 0x0

    .line 199
    goto :goto_5

    .line 200
    :cond_8
    const/16 v17, 0x0

    .line 201
    .line 202
    iget-boolean v6, v1, Lcom/android/billingclient/api/b;->n:Z

    .line 203
    .line 204
    if-nez v6, :cond_7

    .line 205
    .line 206
    const-string v0, "BillingClient"

    .line 207
    .line 208
    sget v2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 209
    .line 210
    invoke-static {v0, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 211
    .line 212
    .line 213
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzr:Lcom/google/android/gms/internal/play_billing/A2;

    .line 214
    .line 215
    sget-object v3, Lcom/android/billingclient/api/i;->f:Lcom/android/billingclient/api/d;

    .line 216
    .line 217
    const/4 v6, 0x0

    .line 218
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/b;->x(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;JZ)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 222
    .line 223
    .line 224
    return-object v3

    .line 225
    :goto_5
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 226
    .line 227
    .line 228
    move-result v9

    .line 229
    if-le v9, v2, :cond_9

    .line 230
    .line 231
    iget-boolean v9, v1, Lcom/android/billingclient/api/b;->t:Z

    .line 232
    .line 233
    if-nez v9, :cond_9

    .line 234
    .line 235
    const-string v0, "BillingClient"

    .line 236
    .line 237
    sget v2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 238
    .line 239
    invoke-static {v0, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 240
    .line 241
    .line 242
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzs:Lcom/google/android/gms/internal/play_billing/A2;

    .line 243
    .line 244
    sget-object v3, Lcom/android/billingclient/api/i;->p:Lcom/android/billingclient/api/d;

    .line 245
    .line 246
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/b;->x(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;JZ)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 250
    .line 251
    .line 252
    return-object v3

    .line 253
    :cond_9
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    .line 254
    .line 255
    .line 256
    move-result v9

    .line 257
    if-nez v9, :cond_a

    .line 258
    .line 259
    iget-boolean v9, v1, Lcom/android/billingclient/api/b;->u:Z

    .line 260
    .line 261
    if-nez v9, :cond_a

    .line 262
    .line 263
    const-string v0, "BillingClient"

    .line 264
    .line 265
    sget v2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 266
    .line 267
    invoke-static {v0, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 268
    .line 269
    .line 270
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzt:Lcom/google/android/gms/internal/play_billing/A2;

    .line 271
    .line 272
    sget-object v3, Lcom/android/billingclient/api/i;->s:Lcom/android/billingclient/api/d;

    .line 273
    .line 274
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/b;->x(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;JZ)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 278
    .line 279
    .line 280
    return-object v3

    .line 281
    :cond_a
    invoke-virtual {v10, v0}, Lcom/google/android/gms/internal/play_billing/D;->A(I)Lcom/google/android/gms/internal/play_billing/A;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    :cond_b
    :goto_6
    invoke-virtual {v9}, Lcom/google/android/gms/internal/play_billing/A;->hasNext()Z

    .line 286
    .line 287
    .line 288
    move-result v14

    .line 289
    if-eqz v14, :cond_d

    .line 290
    .line 291
    invoke-virtual {v9}, Lcom/google/android/gms/internal/play_billing/A;->next()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v14

    .line 295
    check-cast v14, Lcom/android/billingclient/api/c$b;

    .line 296
    .line 297
    iget-object v14, v14, Lcom/android/billingclient/api/c$b;->b:Ljava/lang/String;

    .line 298
    .line 299
    if-eqz v14, :cond_b

    .line 300
    .line 301
    const-string v6, ":"

    .line 302
    .line 303
    invoke-virtual {v14, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 304
    .line 305
    .line 306
    move-result v6

    .line 307
    if-eqz v6, :cond_c

    .line 308
    .line 309
    iget-boolean v6, v1, Lcom/android/billingclient/api/b;->C:Z

    .line 310
    .line 311
    if-nez v6, :cond_c

    .line 312
    .line 313
    const-string v0, "BillingClient"

    .line 314
    .line 315
    sget v2, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 316
    .line 317
    invoke-static {v0, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 318
    .line 319
    .line 320
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzbM:Lcom/google/android/gms/internal/play_billing/A2;

    .line 321
    .line 322
    sget-object v3, Lcom/android/billingclient/api/i;->r:Lcom/android/billingclient/api/d;

    .line 323
    .line 324
    const/4 v6, 0x0

    .line 325
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/b;->x(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;JZ)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 329
    .line 330
    .line 331
    return-object v3

    .line 332
    :cond_c
    const/4 v6, 0x0

    .line 333
    goto :goto_6

    .line 334
    :cond_d
    iget-object v9, v13, Lcom/android/billingclient/api/c;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 335
    .line 336
    invoke-virtual {v9}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 337
    .line 338
    .line 339
    move-result v9

    .line 340
    if-eqz v9, :cond_e

    .line 341
    .line 342
    sget-object v9, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 343
    .line 344
    move/from16 v19, v2

    .line 345
    .line 346
    :goto_7
    move-object/from16 v20, v3

    .line 347
    .line 348
    move-wide/from16 v21, v4

    .line 349
    .line 350
    move-object v3, v9

    .line 351
    move-object/from16 v23, v11

    .line 352
    .line 353
    goto/16 :goto_d

    .line 354
    .line 355
    :cond_e
    iget-object v9, v13, Lcom/android/billingclient/api/c;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 356
    .line 357
    invoke-interface {v9, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v9

    .line 361
    check-cast v9, Lcom/android/billingclient/api/c$b;

    .line 362
    .line 363
    move v14, v2

    .line 364
    :goto_8
    iget-object v6, v13, Lcom/android/billingclient/api/c;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 365
    .line 366
    invoke-virtual {v6}, Ljava/util/AbstractCollection;->size()I

    .line 367
    .line 368
    .line 369
    move-result v6

    .line 370
    const-string v0, "play_pass_subs"

    .line 371
    .line 372
    if-ge v14, v6, :cond_10

    .line 373
    .line 374
    iget-object v6, v13, Lcom/android/billingclient/api/c;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 375
    .line 376
    invoke-interface {v6, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v6

    .line 380
    check-cast v6, Lcom/android/billingclient/api/c$b;

    .line 381
    .line 382
    move/from16 v19, v2

    .line 383
    .line 384
    iget-object v2, v6, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 385
    .line 386
    iget-object v2, v2, Lcom/android/billingclient/api/e;->d:Ljava/lang/String;

    .line 387
    .line 388
    iget-object v8, v9, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 389
    .line 390
    iget-object v8, v8, Lcom/android/billingclient/api/e;->d:Ljava/lang/String;

    .line 391
    .line 392
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v2

    .line 396
    if-nez v2, :cond_f

    .line 397
    .line 398
    iget-object v2, v6, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 399
    .line 400
    iget-object v2, v2, Lcom/android/billingclient/api/e;->d:Ljava/lang/String;

    .line 401
    .line 402
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result v0

    .line 406
    if-nez v0, :cond_f

    .line 407
    .line 408
    const-string v0, "All products should have same ProductType."

    .line 409
    .line 410
    const/4 v2, 0x5

    .line 411
    invoke-static {v2, v0}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 412
    .line 413
    .line 414
    move-result-object v9

    .line 415
    goto :goto_7

    .line 416
    :cond_f
    add-int/lit8 v14, v14, 0x1

    .line 417
    .line 418
    move/from16 v2, v19

    .line 419
    .line 420
    const/4 v0, 0x0

    .line 421
    const/4 v8, 0x5

    .line 422
    goto :goto_8

    .line 423
    :cond_10
    move/from16 v19, v2

    .line 424
    .line 425
    iget-object v2, v9, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 426
    .line 427
    iget-object v2, v2, Lcom/android/billingclient/api/e;->b:Lorg/json/JSONObject;

    .line 428
    .line 429
    const-string v6, "packageName"

    .line 430
    .line 431
    invoke-virtual {v2, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v2

    .line 435
    new-instance v8, Ljava/util/HashMap;

    .line 436
    .line 437
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 438
    .line 439
    .line 440
    new-instance v14, Ljava/util/HashSet;

    .line 441
    .line 442
    invoke-direct {v14}, Ljava/util/HashSet;-><init>()V

    .line 443
    .line 444
    .line 445
    iget-object v1, v13, Lcom/android/billingclient/api/c;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 446
    .line 447
    move-object/from16 v20, v3

    .line 448
    .line 449
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 450
    .line 451
    .line 452
    move-result v3

    .line 453
    move-wide/from16 v21, v4

    .line 454
    .line 455
    const/4 v4, 0x0

    .line 456
    :goto_9
    const-string v5, "."

    .line 457
    .line 458
    move-object/from16 v23, v11

    .line 459
    .line 460
    iget-object v11, v9, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 461
    .line 462
    if-ge v4, v3, :cond_16

    .line 463
    .line 464
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v24

    .line 468
    move-object/from16 v25, v1

    .line 469
    .line 470
    move-object/from16 v1, v24

    .line 471
    .line 472
    check-cast v1, Lcom/android/billingclient/api/c$b;

    .line 473
    .line 474
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 475
    .line 476
    .line 477
    move/from16 v24, v3

    .line 478
    .line 479
    iget-object v3, v1, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 480
    .line 481
    move/from16 v26, v4

    .line 482
    .line 483
    iget-object v4, v3, Lcom/android/billingclient/api/e;->j:Ljava/util/ArrayList;

    .line 484
    .line 485
    move-object/from16 v27, v4

    .line 486
    .line 487
    iget-object v4, v3, Lcom/android/billingclient/api/e;->c:Ljava/lang/String;

    .line 488
    .line 489
    if-eqz v27, :cond_11

    .line 490
    .line 491
    move-object/from16 v27, v14

    .line 492
    .line 493
    iget-object v14, v1, Lcom/android/billingclient/api/c$b;->b:Ljava/lang/String;

    .line 494
    .line 495
    if-nez v14, :cond_12

    .line 496
    .line 497
    new-instance v0, Ljava/lang/StringBuilder;

    .line 498
    .line 499
    const-string v1, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: "

    .line 500
    .line 501
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 505
    .line 506
    .line 507
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    const/4 v2, 0x5

    .line 512
    invoke-static {v2, v0}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 513
    .line 514
    .line 515
    move-result-object v9

    .line 516
    :goto_a
    move-object v3, v9

    .line 517
    goto/16 :goto_d

    .line 518
    .line 519
    :cond_11
    move-object/from16 v27, v14

    .line 520
    .line 521
    :cond_12
    invoke-virtual {v8, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    move-result v14

    .line 525
    if-eqz v14, :cond_13

    .line 526
    .line 527
    new-instance v0, Ljava/lang/StringBuilder;

    .line 528
    .line 529
    const-string v1, "ProductId can not be duplicated. Invalid product id: "

    .line 530
    .line 531
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 532
    .line 533
    .line 534
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 535
    .line 536
    .line 537
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 538
    .line 539
    .line 540
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    const/4 v2, 0x5

    .line 545
    invoke-static {v2, v0}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 546
    .line 547
    .line 548
    move-result-object v9

    .line 549
    goto :goto_a

    .line 550
    :cond_13
    invoke-virtual {v8, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    iget-object v1, v11, Lcom/android/billingclient/api/e;->d:Ljava/lang/String;

    .line 554
    .line 555
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 556
    .line 557
    .line 558
    move-result v1

    .line 559
    if-nez v1, :cond_15

    .line 560
    .line 561
    iget-object v1, v3, Lcom/android/billingclient/api/e;->d:Ljava/lang/String;

    .line 562
    .line 563
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 564
    .line 565
    .line 566
    move-result v1

    .line 567
    if-nez v1, :cond_15

    .line 568
    .line 569
    iget-object v1, v3, Lcom/android/billingclient/api/e;->b:Lorg/json/JSONObject;

    .line 570
    .line 571
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v1

    .line 575
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 576
    .line 577
    .line 578
    move-result v1

    .line 579
    if-eqz v1, :cond_14

    .line 580
    .line 581
    goto :goto_b

    .line 582
    :cond_14
    const-string v0, "All products must have the same package name."

    .line 583
    .line 584
    const/4 v2, 0x5

    .line 585
    invoke-static {v2, v0}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 586
    .line 587
    .line 588
    move-result-object v9

    .line 589
    goto :goto_a

    .line 590
    :cond_15
    :goto_b
    add-int/lit8 v4, v26, 0x1

    .line 591
    .line 592
    move-object/from16 v11, v23

    .line 593
    .line 594
    move/from16 v3, v24

    .line 595
    .line 596
    move-object/from16 v1, v25

    .line 597
    .line 598
    move-object/from16 v14, v27

    .line 599
    .line 600
    goto/16 :goto_9

    .line 601
    .line 602
    :cond_16
    move-object/from16 v27, v14

    .line 603
    .line 604
    invoke-virtual/range {v27 .. v27}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 605
    .line 606
    .line 607
    move-result-object v0

    .line 608
    :cond_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 609
    .line 610
    .line 611
    move-result v1

    .line 612
    if-eqz v1, :cond_18

    .line 613
    .line 614
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    move-result-object v1

    .line 618
    check-cast v1, Ljava/lang/String;

    .line 619
    .line 620
    invoke-virtual {v8, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 621
    .line 622
    .line 623
    move-result v2

    .line 624
    if-eqz v2, :cond_17

    .line 625
    .line 626
    invoke-virtual {v8, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    check-cast v0, Lcom/android/billingclient/api/c$b;

    .line 631
    .line 632
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 633
    .line 634
    .line 635
    new-instance v0, Ljava/lang/StringBuilder;

    .line 636
    .line 637
    const-string v2, "OldProductId must not be one of the products to be purchased. Invalid old product id: "

    .line 638
    .line 639
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 643
    .line 644
    .line 645
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 646
    .line 647
    .line 648
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v0

    .line 652
    const/4 v2, 0x5

    .line 653
    invoke-static {v2, v0}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 654
    .line 655
    .line 656
    move-result-object v9

    .line 657
    goto/16 :goto_a

    .line 658
    .line 659
    :cond_18
    iget-object v0, v11, Lcom/android/billingclient/api/e;->k:Ljava/util/ArrayList;

    .line 660
    .line 661
    iget-object v1, v9, Lcom/android/billingclient/api/c$b;->b:Ljava/lang/String;

    .line 662
    .line 663
    if-eqz v1, :cond_1b

    .line 664
    .line 665
    if-eqz v0, :cond_1b

    .line 666
    .line 667
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 668
    .line 669
    .line 670
    move-result-object v0

    .line 671
    :cond_19
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 672
    .line 673
    .line 674
    move-result v2

    .line 675
    if-eqz v2, :cond_1a

    .line 676
    .line 677
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object v2

    .line 681
    check-cast v2, Lcom/android/billingclient/api/e$a;

    .line 682
    .line 683
    iget-object v3, v2, Lcom/android/billingclient/api/e$a;->d:Ljava/lang/String;

    .line 684
    .line 685
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 686
    .line 687
    .line 688
    move-result v3

    .line 689
    if-eqz v3, :cond_19

    .line 690
    .line 691
    goto :goto_c

    .line 692
    :cond_1a
    move-object/from16 v2, v17

    .line 693
    .line 694
    :goto_c
    if-eqz v2, :cond_1b

    .line 695
    .line 696
    iget-object v0, v2, Lcom/android/billingclient/api/e$a;->g:Lcom/android/billingclient/api/j;

    .line 697
    .line 698
    if-eqz v0, :cond_1b

    .line 699
    .line 700
    const-string v0, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay."

    .line 701
    .line 702
    const/4 v2, 0x5

    .line 703
    invoke-static {v2, v0}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 704
    .line 705
    .line 706
    move-result-object v9

    .line 707
    goto/16 :goto_a

    .line 708
    .line 709
    :cond_1b
    sget-object v9, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 710
    .line 711
    goto/16 :goto_a

    .line 712
    .line 713
    :goto_d
    sget-object v0, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 714
    .line 715
    if-eq v3, v0, :cond_1c

    .line 716
    .line 717
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzbd:Lcom/google/android/gms/internal/play_billing/A2;

    .line 718
    .line 719
    const/4 v6, 0x0

    .line 720
    move-object/from16 v1, p0

    .line 721
    .line 722
    move-wide/from16 v4, v21

    .line 723
    .line 724
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/b;->x(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;JZ)V

    .line 725
    .line 726
    .line 727
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 728
    .line 729
    .line 730
    return-object v3

    .line 731
    :cond_1c
    const/4 v6, 0x0

    .line 732
    move-object/from16 v1, p0

    .line 733
    .line 734
    move-wide/from16 v4, v21

    .line 735
    .line 736
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->n:Z

    .line 737
    .line 738
    if-eqz v0, :cond_40

    .line 739
    .line 740
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->p:Z

    .line 741
    .line 742
    iget-object v2, v1, Lcom/android/billingclient/api/b;->D:LBh/b;

    .line 743
    .line 744
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 745
    .line 746
    .line 747
    iget-object v2, v1, Lcom/android/billingclient/api/b;->D:LBh/b;

    .line 748
    .line 749
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 750
    .line 751
    .line 752
    iget-object v2, v1, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 753
    .line 754
    iget-object v3, v1, Lcom/android/billingclient/api/b;->G:Ljava/lang/Long;

    .line 755
    .line 756
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 757
    .line 758
    .line 759
    move-result-wide v8

    .line 760
    iget-object v3, v1, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 761
    .line 762
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    sget v3, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 766
    .line 767
    move/from16 v16, v6

    .line 768
    .line 769
    new-instance v6, Landroid/os/Bundle;

    .line 770
    .line 771
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 772
    .line 773
    .line 774
    invoke-static {v6, v2, v8, v9}, Lcom/google/android/gms/internal/play_billing/C;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 775
    .line 776
    .line 777
    const-string v2, "billingClientTransactionId"

    .line 778
    .line 779
    invoke-virtual {v6, v2, v4, v5}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 780
    .line 781
    .line 782
    iget-object v2, v13, Lcom/android/billingclient/api/c;->b:Lcom/android/billingclient/api/c$c;

    .line 783
    .line 784
    iget v2, v2, Lcom/android/billingclient/api/c$c;->b:I

    .line 785
    .line 786
    if-eqz v2, :cond_1d

    .line 787
    .line 788
    const-string v3, "prorationMode"

    .line 789
    .line 790
    invoke-virtual {v6, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 791
    .line 792
    .line 793
    :cond_1d
    invoke-static/range {v17 .. v17}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 794
    .line 795
    .line 796
    move-result v2

    .line 797
    if-nez v2, :cond_1e

    .line 798
    .line 799
    const-string v2, "accountId"

    .line 800
    .line 801
    move-object/from16 v3, v17

    .line 802
    .line 803
    invoke-virtual {v6, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 804
    .line 805
    .line 806
    goto :goto_e

    .line 807
    :cond_1e
    move-object/from16 v3, v17

    .line 808
    .line 809
    :goto_e
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 810
    .line 811
    .line 812
    move-result v2

    .line 813
    if-nez v2, :cond_1f

    .line 814
    .line 815
    const-string v2, "obfuscatedProfileId"

    .line 816
    .line 817
    invoke-virtual {v6, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 818
    .line 819
    .line 820
    :cond_1f
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 821
    .line 822
    .line 823
    move-result v2

    .line 824
    if-nez v2, :cond_20

    .line 825
    .line 826
    new-instance v2, Ljava/util/ArrayList;

    .line 827
    .line 828
    filled-new-array {v3}, [Ljava/lang/String;

    .line 829
    .line 830
    .line 831
    move-result-object v8

    .line 832
    invoke-static {v8}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 833
    .line 834
    .line 835
    move-result-object v3

    .line 836
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 837
    .line 838
    .line 839
    const-string v3, "skusToReplace"

    .line 840
    .line 841
    invoke-virtual {v6, v3, v2}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 842
    .line 843
    .line 844
    :cond_20
    iget-object v2, v13, Lcom/android/billingclient/api/c;->b:Lcom/android/billingclient/api/c$c;

    .line 845
    .line 846
    iget-object v2, v2, Lcom/android/billingclient/api/c$c;->a:Ljava/lang/String;

    .line 847
    .line 848
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 849
    .line 850
    .line 851
    move-result v2

    .line 852
    if-nez v2, :cond_21

    .line 853
    .line 854
    iget-object v2, v13, Lcom/android/billingclient/api/c;->b:Lcom/android/billingclient/api/c$c;

    .line 855
    .line 856
    iget-object v2, v2, Lcom/android/billingclient/api/c$c;->a:Ljava/lang/String;

    .line 857
    .line 858
    const-string v3, "oldSkuPurchaseToken"

    .line 859
    .line 860
    invoke-virtual {v6, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 861
    .line 862
    .line 863
    :cond_21
    const/4 v3, 0x0

    .line 864
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 865
    .line 866
    .line 867
    move-result v2

    .line 868
    if-nez v2, :cond_22

    .line 869
    .line 870
    const-string v2, "oldSkuPurchaseId"

    .line 871
    .line 872
    invoke-virtual {v6, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 873
    .line 874
    .line 875
    :cond_22
    iget-object v2, v13, Lcom/android/billingclient/api/c;->b:Lcom/android/billingclient/api/c$c;

    .line 876
    .line 877
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 878
    .line 879
    .line 880
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 881
    .line 882
    .line 883
    move-result v2

    .line 884
    if-nez v2, :cond_23

    .line 885
    .line 886
    iget-object v2, v13, Lcom/android/billingclient/api/c;->b:Lcom/android/billingclient/api/c$c;

    .line 887
    .line 888
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 889
    .line 890
    .line 891
    const-string v2, "originalExternalTransactionId"

    .line 892
    .line 893
    invoke-virtual {v6, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 894
    .line 895
    .line 896
    :cond_23
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 897
    .line 898
    .line 899
    move-result v2

    .line 900
    if-nez v2, :cond_24

    .line 901
    .line 902
    const-string v2, "paymentsPurchaseParams"

    .line 903
    .line 904
    invoke-virtual {v6, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 905
    .line 906
    .line 907
    :cond_24
    if-eqz v0, :cond_25

    .line 908
    .line 909
    const-string v0, "enablePendingPurchases"

    .line 910
    .line 911
    move/from16 v2, v19

    .line 912
    .line 913
    invoke-virtual {v6, v0, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 914
    .line 915
    .line 916
    :cond_25
    new-instance v0, Ljava/util/ArrayList;

    .line 917
    .line 918
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 919
    .line 920
    .line 921
    iget-object v2, v13, Lcom/android/billingclient/api/c;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 922
    .line 923
    const/4 v3, 0x0

    .line 924
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/play_billing/D;->A(I)Lcom/google/android/gms/internal/play_billing/A;

    .line 925
    .line 926
    .line 927
    move-result-object v2

    .line 928
    :goto_f
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/A;->hasNext()Z

    .line 929
    .line 930
    .line 931
    move-result v3

    .line 932
    if-eqz v3, :cond_26

    .line 933
    .line 934
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/A;->next()Ljava/lang/Object;

    .line 935
    .line 936
    .line 937
    move-result-object v3

    .line 938
    check-cast v3, Lcom/android/billingclient/api/c$b;

    .line 939
    .line 940
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 941
    .line 942
    .line 943
    goto :goto_f

    .line 944
    :cond_26
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 945
    .line 946
    .line 947
    move-result v2

    .line 948
    if-nez v2, :cond_27

    .line 949
    .line 950
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/A0;->t()Lcom/google/android/gms/internal/play_billing/z0;

    .line 951
    .line 952
    .line 953
    move-result-object v2

    .line 954
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 955
    .line 956
    .line 957
    iget-object v3, v2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 958
    .line 959
    check-cast v3, Lcom/google/android/gms/internal/play_billing/A0;

    .line 960
    .line 961
    invoke-static {v3, v0}, Lcom/google/android/gms/internal/play_billing/A0;->u(Lcom/google/android/gms/internal/play_billing/A0;Ljava/util/ArrayList;)V

    .line 962
    .line 963
    .line 964
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 965
    .line 966
    .line 967
    move-result-object v0

    .line 968
    check-cast v0, Lcom/google/android/gms/internal/play_billing/A0;

    .line 969
    .line 970
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/K0;->b()[B

    .line 971
    .line 972
    .line 973
    move-result-object v0

    .line 974
    const-string v2, "subscriptionProductReplacementParamsList"

    .line 975
    .line 976
    invoke-virtual {v6, v2, v0}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 977
    .line 978
    .line 979
    :cond_27
    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    .line 980
    .line 981
    .line 982
    move-result v0

    .line 983
    if-nez v0, :cond_2c

    .line 984
    .line 985
    new-instance v0, Ljava/util/ArrayList;

    .line 986
    .line 987
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 988
    .line 989
    .line 990
    new-instance v2, Ljava/util/ArrayList;

    .line 991
    .line 992
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 993
    .line 994
    .line 995
    new-instance v2, Ljava/util/ArrayList;

    .line 996
    .line 997
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 998
    .line 999
    .line 1000
    new-instance v2, Ljava/util/ArrayList;

    .line 1001
    .line 1002
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 1003
    .line 1004
    .line 1005
    new-instance v2, Ljava/util/ArrayList;

    .line 1006
    .line 1007
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 1008
    .line 1009
    .line 1010
    invoke-virtual {v15}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v2

    .line 1014
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1015
    .line 1016
    .line 1017
    move-result v3

    .line 1018
    if-nez v3, :cond_2b

    .line 1019
    .line 1020
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1021
    .line 1022
    .line 1023
    move-result v2

    .line 1024
    if-nez v2, :cond_28

    .line 1025
    .line 1026
    const-string v2, "skuDetailsTokens"

    .line 1027
    .line 1028
    invoke-virtual {v6, v2, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1029
    .line 1030
    .line 1031
    :cond_28
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 1032
    .line 1033
    .line 1034
    move-result v0

    .line 1035
    const/4 v2, 0x1

    .line 1036
    if-le v0, v2, :cond_2a

    .line 1037
    .line 1038
    new-instance v0, Ljava/util/ArrayList;

    .line 1039
    .line 1040
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 1041
    .line 1042
    .line 1043
    move-result v3

    .line 1044
    add-int/lit8 v3, v3, -0x1

    .line 1045
    .line 1046
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 1047
    .line 1048
    .line 1049
    new-instance v3, Ljava/util/ArrayList;

    .line 1050
    .line 1051
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 1052
    .line 1053
    .line 1054
    move-result v8

    .line 1055
    add-int/lit8 v8, v8, -0x1

    .line 1056
    .line 1057
    invoke-direct {v3, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 1058
    .line 1059
    .line 1060
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 1061
    .line 1062
    .line 1063
    move-result v8

    .line 1064
    if-gt v8, v2, :cond_29

    .line 1065
    .line 1066
    const-string v8, "additionalSkus"

    .line 1067
    .line 1068
    invoke-virtual {v6, v8, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1069
    .line 1070
    .line 1071
    const-string v0, "additionalSkuTypes"

    .line 1072
    .line 1073
    invoke-virtual {v6, v0, v3}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1074
    .line 1075
    .line 1076
    :goto_10
    move/from16 v19, v2

    .line 1077
    .line 1078
    move-wide/from16 v21, v4

    .line 1079
    .line 1080
    goto/16 :goto_14

    .line 1081
    .line 1082
    :cond_29
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v0

    .line 1086
    check-cast v0, Ls6/X;

    .line 1087
    .line 1088
    const/16 v17, 0x0

    .line 1089
    .line 1090
    throw v17

    .line 1091
    :cond_2a
    const/16 v17, 0x0

    .line 1092
    .line 1093
    goto :goto_10

    .line 1094
    :cond_2b
    const/16 v17, 0x0

    .line 1095
    .line 1096
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v0

    .line 1100
    check-cast v0, Ls6/X;

    .line 1101
    .line 1102
    throw v17

    .line 1103
    :cond_2c
    new-instance v0, Ljava/util/ArrayList;

    .line 1104
    .line 1105
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 1106
    .line 1107
    .line 1108
    move-result v2

    .line 1109
    add-int/lit8 v2, v2, -0x1

    .line 1110
    .line 1111
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 1112
    .line 1113
    .line 1114
    new-instance v2, Ljava/util/ArrayList;

    .line 1115
    .line 1116
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 1117
    .line 1118
    .line 1119
    move-result v3

    .line 1120
    add-int/lit8 v3, v3, -0x1

    .line 1121
    .line 1122
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 1123
    .line 1124
    .line 1125
    new-instance v3, Ljava/util/ArrayList;

    .line 1126
    .line 1127
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 1128
    .line 1129
    .line 1130
    new-instance v8, Ljava/util/ArrayList;

    .line 1131
    .line 1132
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 1133
    .line 1134
    .line 1135
    new-instance v9, Ljava/util/ArrayList;

    .line 1136
    .line 1137
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 1138
    .line 1139
    .line 1140
    new-instance v11, Ljava/util/ArrayList;

    .line 1141
    .line 1142
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 1143
    .line 1144
    .line 1145
    const/4 v14, 0x0

    .line 1146
    :goto_11
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 1147
    .line 1148
    .line 1149
    move-result v15

    .line 1150
    if-ge v14, v15, :cond_32

    .line 1151
    .line 1152
    invoke-interface {v10, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v15

    .line 1156
    check-cast v15, Lcom/android/billingclient/api/c$b;

    .line 1157
    .line 1158
    move-wide/from16 v21, v4

    .line 1159
    .line 1160
    iget-object v4, v15, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 1161
    .line 1162
    iget-object v5, v4, Lcom/android/billingclient/api/e;->h:Ljava/lang/String;

    .line 1163
    .line 1164
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 1165
    .line 1166
    .line 1167
    move-result v5

    .line 1168
    if-nez v5, :cond_2d

    .line 1169
    .line 1170
    iget-object v5, v4, Lcom/android/billingclient/api/e;->h:Ljava/lang/String;

    .line 1171
    .line 1172
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1173
    .line 1174
    .line 1175
    :cond_2d
    iget-object v5, v15, Lcom/android/billingclient/api/c$b;->b:Ljava/lang/String;

    .line 1176
    .line 1177
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1178
    .line 1179
    .line 1180
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1181
    .line 1182
    .line 1183
    move-result v15

    .line 1184
    if-nez v15, :cond_2f

    .line 1185
    .line 1186
    iget-object v15, v4, Lcom/android/billingclient/api/e;->k:Ljava/util/ArrayList;

    .line 1187
    .line 1188
    if-eqz v15, :cond_2f

    .line 1189
    .line 1190
    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1191
    .line 1192
    .line 1193
    move-result v24

    .line 1194
    if-nez v24, :cond_2f

    .line 1195
    .line 1196
    invoke-virtual {v15}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v15

    .line 1200
    :goto_12
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 1201
    .line 1202
    .line 1203
    move-result v24

    .line 1204
    if-eqz v24, :cond_2f

    .line 1205
    .line 1206
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v24

    .line 1210
    move-object/from16 v13, v24

    .line 1211
    .line 1212
    check-cast v13, Lcom/android/billingclient/api/e$a;

    .line 1213
    .line 1214
    move-object/from16 v24, v15

    .line 1215
    .line 1216
    iget-object v15, v13, Lcom/android/billingclient/api/e$a;->f:Ljava/lang/String;

    .line 1217
    .line 1218
    invoke-static {v15}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1219
    .line 1220
    .line 1221
    move-result v15

    .line 1222
    if-nez v15, :cond_2e

    .line 1223
    .line 1224
    iget-object v15, v13, Lcom/android/billingclient/api/e$a;->d:Ljava/lang/String;

    .line 1225
    .line 1226
    invoke-static {v15, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1227
    .line 1228
    .line 1229
    move-result v15

    .line 1230
    if-eqz v15, :cond_2e

    .line 1231
    .line 1232
    iget-object v4, v13, Lcom/android/billingclient/api/e$a;->f:Ljava/lang/String;

    .line 1233
    .line 1234
    goto :goto_13

    .line 1235
    :cond_2e
    move-object/from16 v13, p2

    .line 1236
    .line 1237
    move-object/from16 v15, v24

    .line 1238
    .line 1239
    goto :goto_12

    .line 1240
    :cond_2f
    iget-object v4, v4, Lcom/android/billingclient/api/e;->i:Ljava/lang/String;

    .line 1241
    .line 1242
    :goto_13
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1243
    .line 1244
    .line 1245
    move-result v5

    .line 1246
    if-nez v5, :cond_30

    .line 1247
    .line 1248
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1249
    .line 1250
    .line 1251
    :cond_30
    if-lez v14, :cond_31

    .line 1252
    .line 1253
    invoke-interface {v10, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v4

    .line 1257
    check-cast v4, Lcom/android/billingclient/api/c$b;

    .line 1258
    .line 1259
    iget-object v4, v4, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 1260
    .line 1261
    iget-object v4, v4, Lcom/android/billingclient/api/e;->c:Ljava/lang/String;

    .line 1262
    .line 1263
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1264
    .line 1265
    .line 1266
    invoke-interface {v10, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v4

    .line 1270
    check-cast v4, Lcom/android/billingclient/api/c$b;

    .line 1271
    .line 1272
    iget-object v4, v4, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 1273
    .line 1274
    iget-object v4, v4, Lcom/android/billingclient/api/e;->d:Ljava/lang/String;

    .line 1275
    .line 1276
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1277
    .line 1278
    .line 1279
    :cond_31
    const/16 v19, 0x1

    .line 1280
    .line 1281
    add-int/lit8 v14, v14, 0x1

    .line 1282
    .line 1283
    move-object/from16 v13, p2

    .line 1284
    .line 1285
    move-wide/from16 v4, v21

    .line 1286
    .line 1287
    goto/16 :goto_11

    .line 1288
    .line 1289
    :cond_32
    move-wide/from16 v21, v4

    .line 1290
    .line 1291
    const/16 v19, 0x1

    .line 1292
    .line 1293
    const-string v4, "SKU_OFFER_ID_TOKEN_LIST"

    .line 1294
    .line 1295
    invoke-virtual {v6, v4, v8}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1296
    .line 1297
    .line 1298
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1299
    .line 1300
    .line 1301
    move-result v4

    .line 1302
    if-nez v4, :cond_33

    .line 1303
    .line 1304
    const-string v4, "autoPayBalanceThresholdList"

    .line 1305
    .line 1306
    invoke-virtual {v6, v4, v11}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1307
    .line 1308
    .line 1309
    :cond_33
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1310
    .line 1311
    .line 1312
    move-result v4

    .line 1313
    if-nez v4, :cond_34

    .line 1314
    .line 1315
    const-string v4, "skuDetailsTokens"

    .line 1316
    .line 1317
    invoke-virtual {v6, v4, v3}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1318
    .line 1319
    .line 1320
    :cond_34
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1321
    .line 1322
    .line 1323
    move-result v3

    .line 1324
    if-nez v3, :cond_35

    .line 1325
    .line 1326
    const-string v3, "SKU_SERIALIZED_DOCID_LIST"

    .line 1327
    .line 1328
    invoke-virtual {v6, v3, v9}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1329
    .line 1330
    .line 1331
    :cond_35
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1332
    .line 1333
    .line 1334
    move-result v3

    .line 1335
    if-nez v3, :cond_36

    .line 1336
    .line 1337
    const-string v3, "additionalSkus"

    .line 1338
    .line 1339
    invoke-virtual {v6, v3, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1340
    .line 1341
    .line 1342
    const-string v0, "additionalSkuTypes"

    .line 1343
    .line 1344
    invoke-virtual {v6, v0, v2}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1345
    .line 1346
    .line 1347
    :cond_36
    :goto_14
    const-string v0, "SKU_OFFER_ID_TOKEN_LIST"

    .line 1348
    .line 1349
    invoke-virtual {v6, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 1350
    .line 1351
    .line 1352
    move-result v0

    .line 1353
    if-eqz v0, :cond_37

    .line 1354
    .line 1355
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->r:Z

    .line 1356
    .line 1357
    if-nez v0, :cond_37

    .line 1358
    .line 1359
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzu:Lcom/google/android/gms/internal/play_billing/A2;

    .line 1360
    .line 1361
    sget-object v3, Lcom/android/billingclient/api/i;->q:Lcom/android/billingclient/api/d;

    .line 1362
    .line 1363
    move/from16 v6, v16

    .line 1364
    .line 1365
    move-wide/from16 v4, v21

    .line 1366
    .line 1367
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/b;->x(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;JZ)V

    .line 1368
    .line 1369
    .line 1370
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 1371
    .line 1372
    .line 1373
    return-object v3

    .line 1374
    :cond_37
    iget-object v0, v12, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 1375
    .line 1376
    iget-object v0, v0, Lcom/android/billingclient/api/e;->b:Lorg/json/JSONObject;

    .line 1377
    .line 1378
    const-string v2, "packageName"

    .line 1379
    .line 1380
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1381
    .line 1382
    .line 1383
    move-result-object v0

    .line 1384
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1385
    .line 1386
    .line 1387
    move-result v0

    .line 1388
    if-nez v0, :cond_38

    .line 1389
    .line 1390
    iget-object v0, v12, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 1391
    .line 1392
    iget-object v0, v0, Lcom/android/billingclient/api/e;->b:Lorg/json/JSONObject;

    .line 1393
    .line 1394
    const-string v2, "packageName"

    .line 1395
    .line 1396
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1397
    .line 1398
    .line 1399
    move-result-object v0

    .line 1400
    const-string v2, "skuPackageName"

    .line 1401
    .line 1402
    invoke-virtual {v6, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1403
    .line 1404
    .line 1405
    move/from16 v2, v19

    .line 1406
    .line 1407
    :goto_15
    const/4 v3, 0x0

    .line 1408
    goto :goto_16

    .line 1409
    :cond_38
    const/4 v2, 0x0

    .line 1410
    goto :goto_15

    .line 1411
    :goto_16
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1412
    .line 1413
    .line 1414
    move-result v0

    .line 1415
    if-nez v0, :cond_39

    .line 1416
    .line 1417
    const-string v0, "accountName"

    .line 1418
    .line 1419
    invoke-virtual {v6, v0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1420
    .line 1421
    .line 1422
    :cond_39
    invoke-virtual {v7}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 1423
    .line 1424
    .line 1425
    move-result-object v0

    .line 1426
    if-nez v0, :cond_3a

    .line 1427
    .line 1428
    const-string v0, "BillingClient"

    .line 1429
    .line 1430
    const/4 v3, 0x5

    .line 1431
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1432
    .line 1433
    .line 1434
    goto :goto_17

    .line 1435
    :cond_3a
    const-string v3, "PROXY_PACKAGE"

    .line 1436
    .line 1437
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1438
    .line 1439
    .line 1440
    move-result-object v3

    .line 1441
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1442
    .line 1443
    .line 1444
    move-result v3

    .line 1445
    if-nez v3, :cond_3b

    .line 1446
    .line 1447
    const-string v3, "PROXY_PACKAGE"

    .line 1448
    .line 1449
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1450
    .line 1451
    .line 1452
    move-result-object v0

    .line 1453
    const-string v3, "proxyPackage"

    .line 1454
    .line 1455
    invoke-virtual {v6, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1456
    .line 1457
    .line 1458
    :try_start_1
    iget-object v3, v1, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 1459
    .line 1460
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 1461
    .line 1462
    .line 1463
    move-result-object v3

    .line 1464
    const/4 v4, 0x0

    .line 1465
    invoke-virtual {v3, v0, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 1466
    .line 1467
    .line 1468
    move-result-object v0

    .line 1469
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 1470
    .line 1471
    const-string v3, "proxyPackageVersion"

    .line 1472
    .line 1473
    invoke-virtual {v6, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 1474
    .line 1475
    .line 1476
    goto :goto_17

    .line 1477
    :catch_0
    const-string v0, "proxyPackageVersion"

    .line 1478
    .line 1479
    const-string v3, "package not found"

    .line 1480
    .line 1481
    invoke-virtual {v6, v0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1482
    .line 1483
    .line 1484
    :cond_3b
    :goto_17
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->C:Z

    .line 1485
    .line 1486
    if-eqz v0, :cond_3c

    .line 1487
    .line 1488
    const/16 v0, 0x1c

    .line 1489
    .line 1490
    :goto_18
    move v2, v0

    .line 1491
    goto :goto_19

    .line 1492
    :cond_3c
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->u:Z

    .line 1493
    .line 1494
    if-eqz v0, :cond_3d

    .line 1495
    .line 1496
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    .line 1497
    .line 1498
    .line 1499
    move-result v0

    .line 1500
    if-nez v0, :cond_3d

    .line 1501
    .line 1502
    const/16 v0, 0x11

    .line 1503
    .line 1504
    goto :goto_18

    .line 1505
    :cond_3d
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->s:Z

    .line 1506
    .line 1507
    if-eqz v0, :cond_3e

    .line 1508
    .line 1509
    if-eqz v2, :cond_3e

    .line 1510
    .line 1511
    const/16 v0, 0xf

    .line 1512
    .line 1513
    goto :goto_18

    .line 1514
    :cond_3e
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->p:Z

    .line 1515
    .line 1516
    if-eqz v0, :cond_3f

    .line 1517
    .line 1518
    const/16 v0, 0x9

    .line 1519
    .line 1520
    goto :goto_18

    .line 1521
    :cond_3f
    const/4 v0, 0x6

    .line 1522
    goto :goto_18

    .line 1523
    :goto_19
    new-instance v0, Ls6/r;

    .line 1524
    .line 1525
    move-object/from16 v5, p2

    .line 1526
    .line 1527
    move-object/from16 v3, v20

    .line 1528
    .line 1529
    move-object/from16 v4, v23

    .line 1530
    .line 1531
    invoke-direct/range {v0 .. v6}, Ls6/r;-><init>(Lcom/android/billingclient/api/b;ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/c;Landroid/os/Bundle;)V

    .line 1532
    .line 1533
    .line 1534
    iget-object v12, v1, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    .line 1535
    .line 1536
    invoke-virtual {v1}, Lcom/android/billingclient/api/b;->g()Ljava/util/concurrent/ExecutorService;

    .line 1537
    .line 1538
    .line 1539
    move-result-object v13

    .line 1540
    const-wide/16 v9, 0x1388

    .line 1541
    .line 1542
    const/4 v11, 0x0

    .line 1543
    move-object v8, v0

    .line 1544
    invoke-static/range {v8 .. v13}, Lcom/android/billingclient/api/b;->h(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v0

    .line 1548
    goto :goto_1a

    .line 1549
    :cond_40
    move-wide/from16 v21, v4

    .line 1550
    .line 1551
    move/from16 v16, v6

    .line 1552
    .line 1553
    move-object/from16 v3, v20

    .line 1554
    .line 1555
    move-object/from16 v4, v23

    .line 1556
    .line 1557
    new-instance v8, Ls6/s;

    .line 1558
    .line 1559
    invoke-direct {v8, v1, v3, v4}, Ls6/s;-><init>(Lcom/android/billingclient/api/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 1560
    .line 1561
    .line 1562
    iget-object v12, v1, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    .line 1563
    .line 1564
    invoke-virtual {v1}, Lcom/android/billingclient/api/b;->g()Ljava/util/concurrent/ExecutorService;

    .line 1565
    .line 1566
    .line 1567
    move-result-object v13

    .line 1568
    const-wide/16 v9, 0x1388

    .line 1569
    .line 1570
    const/4 v11, 0x0

    .line 1571
    invoke-static/range {v8 .. v13}, Lcom/android/billingclient/api/b;->h(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 1572
    .line 1573
    .line 1574
    move-result-object v0

    .line 1575
    :goto_1a
    if-nez v0, :cond_41

    .line 1576
    .line 1577
    :try_start_2
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzy:Lcom/google/android/gms/internal/play_billing/A2;

    .line 1578
    .line 1579
    sget-object v3, Lcom/android/billingclient/api/i;->c:Lcom/android/billingclient/api/d;
    :try_end_2
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    .line 1580
    .line 1581
    move/from16 v6, v16

    .line 1582
    .line 1583
    move-wide/from16 v4, v21

    .line 1584
    .line 1585
    :try_start_3
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/b;->x(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;JZ)V

    .line 1586
    .line 1587
    .line 1588
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 1589
    .line 1590
    .line 1591
    return-object v3

    .line 1592
    :catch_1
    move-exception v0

    .line 1593
    goto/16 :goto_1f

    .line 1594
    .line 1595
    :catch_2
    move-exception v0

    .line 1596
    goto/16 :goto_20

    .line 1597
    .line 1598
    :catch_3
    move-exception v0

    .line 1599
    move/from16 v6, v16

    .line 1600
    .line 1601
    move-wide/from16 v4, v21

    .line 1602
    .line 1603
    goto/16 :goto_1f

    .line 1604
    .line 1605
    :catch_4
    move-exception v0

    .line 1606
    move/from16 v6, v16

    .line 1607
    .line 1608
    move-wide/from16 v4, v21

    .line 1609
    .line 1610
    goto/16 :goto_20

    .line 1611
    .line 1612
    :cond_41
    move/from16 v6, v16

    .line 1613
    .line 1614
    move-wide/from16 v4, v21

    .line 1615
    .line 1616
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 1617
    .line 1618
    const-wide/16 v8, 0x1388

    .line 1619
    .line 1620
    invoke-interface {v0, v8, v9, v2}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 1621
    .line 1622
    .line 1623
    move-result-object v0

    .line 1624
    move-object v2, v0

    .line 1625
    check-cast v2, Landroid/os/Bundle;

    .line 1626
    .line 1627
    const-string v0, "BillingClient"

    .line 1628
    .line 1629
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/C;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 1630
    .line 1631
    .line 1632
    move-result v0

    .line 1633
    const-string v3, "BillingClient"

    .line 1634
    .line 1635
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/C;->f(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 1636
    .line 1637
    .line 1638
    move-result-object v3

    .line 1639
    if-eqz v0, :cond_47

    .line 1640
    .line 1641
    const-string v7, "BillingClient"

    .line 1642
    .line 1643
    const-string v8, "Unable to buy item, Error response code: "

    .line 1644
    .line 1645
    invoke-static {v0, v8}, LBi/e;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 1646
    .line 1647
    .line 1648
    const/4 v8, 0x5

    .line 1649
    invoke-static {v7, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1650
    .line 1651
    .line 1652
    invoke-static {v0, v3}, Lcom/android/billingclient/api/i;->a(ILjava/lang/String;)Lcom/android/billingclient/api/d;

    .line 1653
    .line 1654
    .line 1655
    move-result-object v3

    .line 1656
    const-string v7, "BillingClient"
    :try_end_3
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 1657
    .line 1658
    if-nez v2, :cond_42

    .line 1659
    .line 1660
    :try_start_4
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zza:Lcom/google/android/gms/internal/play_billing/A2;

    .line 1661
    .line 1662
    goto :goto_1c

    .line 1663
    :catchall_1
    move-exception v0

    .line 1664
    goto :goto_1b

    .line 1665
    :cond_42
    const-string v0, "LOG_REASON"

    .line 1666
    .line 1667
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 1668
    .line 1669
    .line 1670
    move-result-object v0

    .line 1671
    if-nez v0, :cond_43

    .line 1672
    .line 1673
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zza:Lcom/google/android/gms/internal/play_billing/A2;

    .line 1674
    .line 1675
    goto :goto_1c

    .line 1676
    :cond_43
    instance-of v8, v0, Ljava/lang/Integer;

    .line 1677
    .line 1678
    if-eqz v8, :cond_44

    .line 1679
    .line 1680
    check-cast v0, Ljava/lang/Integer;

    .line 1681
    .line 1682
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1683
    .line 1684
    .line 1685
    move-result v0

    .line 1686
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/A2;->e(I)Lcom/google/android/gms/internal/play_billing/A2;

    .line 1687
    .line 1688
    .line 1689
    move-result-object v0

    .line 1690
    goto :goto_1c

    .line 1691
    :cond_44
    const/4 v8, 0x5

    .line 1692
    invoke-static {v7, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1693
    .line 1694
    .line 1695
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zza:Lcom/google/android/gms/internal/play_billing/A2;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 1696
    .line 1697
    goto :goto_1c

    .line 1698
    :goto_1b
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1699
    .line 1700
    .line 1701
    move-result-object v0

    .line 1702
    const-string v8, "Failed to get log reason from bundle: "

    .line 1703
    .line 1704
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1705
    .line 1706
    .line 1707
    move-result-object v0

    .line 1708
    invoke-virtual {v8, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1709
    .line 1710
    .line 1711
    const/4 v8, 0x5

    .line 1712
    invoke-static {v7, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1713
    .line 1714
    .line 1715
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zza:Lcom/google/android/gms/internal/play_billing/A2;

    .line 1716
    .line 1717
    :goto_1c
    sget-object v7, Lcom/google/android/gms/internal/play_billing/A2;->zza:Lcom/google/android/gms/internal/play_billing/A2;

    .line 1718
    .line 1719
    if-ne v0, v7, :cond_45

    .line 1720
    .line 1721
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzw:Lcom/google/android/gms/internal/play_billing/A2;

    .line 1722
    .line 1723
    :cond_45
    move-object v7, v0

    .line 1724
    const-string v8, "BillingClient"
    :try_end_5
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 1725
    .line 1726
    if-nez v2, :cond_46

    .line 1727
    .line 1728
    :goto_1d
    move-object v2, v7

    .line 1729
    move v7, v6

    .line 1730
    move-wide v5, v4

    .line 1731
    const/4 v4, 0x0

    .line 1732
    goto :goto_1e

    .line 1733
    :cond_46
    :try_start_6
    const-string v0, "ADDITIONAL_LOG_DETAILS"

    .line 1734
    .line 1735
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1736
    .line 1737
    .line 1738
    move-result-object v9
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 1739
    move-object v2, v7

    .line 1740
    move v7, v6

    .line 1741
    move-wide v5, v4

    .line 1742
    move-object v4, v9

    .line 1743
    goto :goto_1e

    .line 1744
    :catchall_2
    move-exception v0

    .line 1745
    :try_start_7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1746
    .line 1747
    .line 1748
    move-result-object v0

    .line 1749
    const-string v2, "Failed to get additional log details from bundle: "

    .line 1750
    .line 1751
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1752
    .line 1753
    .line 1754
    move-result-object v0

    .line 1755
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1756
    .line 1757
    .line 1758
    const/4 v2, 0x5

    .line 1759
    invoke-static {v8, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_7
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_7 .. :try_end_7} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_2
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 1760
    .line 1761
    .line 1762
    goto :goto_1d

    .line 1763
    :goto_1e
    :try_start_8
    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/b;->y(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;Ljava/lang/String;JZ)V
    :try_end_8
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_8 .. :try_end_8} :catch_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_6
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_5

    .line 1764
    .line 1765
    .line 1766
    move-wide v4, v5

    .line 1767
    move v6, v7

    .line 1768
    :try_start_9
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 1769
    .line 1770
    .line 1771
    return-object v3

    .line 1772
    :catch_5
    move-exception v0

    .line 1773
    move-wide v4, v5

    .line 1774
    move v6, v7

    .line 1775
    goto :goto_1f

    .line 1776
    :catch_6
    move-exception v0

    .line 1777
    move-wide v4, v5

    .line 1778
    move v6, v7

    .line 1779
    goto :goto_20

    .line 1780
    :cond_47
    new-instance v0, Landroid/content/Intent;

    .line 1781
    .line 1782
    const-class v3, Lcom/android/billingclient/api/ProxyBillingActivity;

    .line 1783
    .line 1784
    invoke-direct {v0, v7, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 1785
    .line 1786
    .line 1787
    const-string v3, "BUY_INTENT"

    .line 1788
    .line 1789
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 1790
    .line 1791
    .line 1792
    move-result-object v2

    .line 1793
    check-cast v2, Landroid/app/PendingIntent;

    .line 1794
    .line 1795
    const-string v3, "BUY_INTENT"

    .line 1796
    .line 1797
    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 1798
    .line 1799
    .line 1800
    const-string v2, "billingClientTransactionId"

    .line 1801
    .line 1802
    invoke-virtual {v0, v2, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 1803
    .line 1804
    .line 1805
    const-string v2, "wasServiceAutoReconnected"

    .line 1806
    .line 1807
    invoke-virtual {v0, v2, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 1808
    .line 1809
    .line 1810
    invoke-virtual {v7, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_9
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_9 .. :try_end_9} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_2
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1

    .line 1811
    .line 1812
    .line 1813
    sget-object v0, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 1814
    .line 1815
    return-object v0

    .line 1816
    :goto_1f
    const-string v2, "BillingClient"

    .line 1817
    .line 1818
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 1819
    .line 1820
    .line 1821
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zze:Lcom/google/android/gms/internal/play_billing/A2;

    .line 1822
    .line 1823
    sget-object v3, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 1824
    .line 1825
    invoke-static {v0}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 1826
    .line 1827
    .line 1828
    move-result-object v0

    .line 1829
    move v7, v6

    .line 1830
    move-wide v5, v4

    .line 1831
    move-object v4, v0

    .line 1832
    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/b;->y(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;Ljava/lang/String;JZ)V

    .line 1833
    .line 1834
    .line 1835
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 1836
    .line 1837
    .line 1838
    return-object v3

    .line 1839
    :goto_20
    const-string v2, "BillingClient"

    .line 1840
    .line 1841
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 1842
    .line 1843
    .line 1844
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzd:Lcom/google/android/gms/internal/play_billing/A2;

    .line 1845
    .line 1846
    sget-object v3, Lcom/android/billingclient/api/i;->k:Lcom/android/billingclient/api/d;

    .line 1847
    .line 1848
    invoke-static {v0}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 1849
    .line 1850
    .line 1851
    move-result-object v0

    .line 1852
    move v7, v6

    .line 1853
    move-wide v5, v4

    .line 1854
    move-object v4, v0

    .line 1855
    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/b;->y(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;Ljava/lang/String;JZ)V

    .line 1856
    .line 1857
    .line 1858
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/b;->K(Lcom/android/billingclient/api/d;)V

    .line 1859
    .line 1860
    .line 1861
    return-object v3

    .line 1862
    :cond_48
    const/16 v17, 0x0

    .line 1863
    .line 1864
    throw v17

    .line 1865
    :goto_21
    :try_start_a
    monitor-exit v6
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 1866
    throw v0

    .line 1867
    :cond_49
    move-wide v4, v3

    .line 1868
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzl:Lcom/google/android/gms/internal/play_billing/A2;

    .line 1869
    .line 1870
    sget-object v2, Lcom/android/billingclient/api/i;->E:Lcom/android/billingclient/api/d;

    .line 1871
    .line 1872
    invoke-virtual {v1, v0, v2, v4, v5}, Lcom/android/billingclient/api/b;->v(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;J)V

    .line 1873
    .line 1874
    .line 1875
    return-object v2
.end method

.method public d(Lcom/android/billingclient/api/f;Ls6/j;)V
    .locals 6

    .line 1
    new-instance v0, Ls6/v;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Ls6/v;-><init>(Lcom/android/billingclient/api/b;Ls6/j;Lcom/android/billingclient/api/f;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Ls6/w;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Ls6/w;-><init>(Lcom/android/billingclient/api/b;Ls6/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->i()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->g()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/b;->h(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->l()Lcom/android/billingclient/api/d;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzy:Lcom/google/android/gms/internal/play_billing/A2;

    .line 32
    .line 33
    const/4 v1, 0x7

    .line 34
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, Ls6/o;

    .line 38
    .line 39
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 40
    .line 41
    sget-object v0, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 42
    .line 43
    invoke-direct {p0, v0, v0}, Ls6/o;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p2, p1, p0}, Ls6/j;->onProductDetailsResponse(Lcom/android/billingclient/api/d;Ls6/o;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public final e(Ls6/p;Ls6/m;)V
    .locals 6

    .line 1
    new-instance v0, Ls6/z;

    .line 2
    .line 3
    iget-object p1, p1, Ls6/p;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2, p1}, Ls6/z;-><init>(Lcom/android/billingclient/api/b;Ls6/m;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v3, LRe/N1;

    .line 9
    .line 10
    invoke-direct {v3, p0, p2}, LRe/N1;-><init>(Lcom/android/billingclient/api/b;Ls6/m;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->i()Landroid/os/Handler;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->g()Ljava/util/concurrent/ExecutorService;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    const-wide/16 v1, 0x7530

    .line 22
    .line 23
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/b;->h(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->l()Lcom/android/billingclient/api/d;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzy:Lcom/google/android/gms/internal/play_billing/A2;

    .line 34
    .line 35
    const/16 v1, 0x9

    .line 36
    .line 37
    invoke-virtual {p0, v1, p1, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 41
    .line 42
    sget-object p0, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 43
    .line 44
    invoke-interface {p2, p1, p0}, Ls6/m;->onQueryPurchasesResponse(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method public f(Ls6/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/b;->F(Ls6/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final declared-synchronized g()Ljava/util/concurrent/ExecutorService;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->F:Ljava/util/concurrent/ExecutorService;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget v0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 7
    .line 8
    new-instance v1, Ls6/y;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Ls6/y;-><init>(Lcom/android/billingclient/api/b;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/android/billingclient/api/b;->F:Ljava/util/concurrent/ExecutorService;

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
    iget-object v0, p0, Lcom/android/billingclient/api/b;->F:Ljava/util/concurrent/ExecutorService;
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

.method public final i()Landroid/os/Handler;
    .locals 1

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
    iget-object p0, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p0, Landroid/os/Handler;

    .line 11
    .line 12
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-direct {p0, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public final j(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)Ls6/G;
    .locals 1

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x7

    .line 7
    invoke-static {p3}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-virtual {p0, p2, v0, p1, p3}, Lcom/android/billingclient/api/b;->w(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance p0, Ls6/G;

    .line 15
    .line 16
    iget p2, p1, Lcom/android/billingclient/api/d;->a:I

    .line 17
    .line 18
    iget-object p1, p1, Lcom/android/billingclient/api/d;->c:Ljava/lang/String;

    .line 19
    .line 20
    new-instance p3, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0, p2, p1, p3, v0}, Ls6/G;-><init>(ILjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public final k()Lcom/android/billingclient/api/d;
    .locals 3

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Service connection is valid. No need to re-initialize."

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/x2;->u()Lcom/google/android/gms/internal/play_billing/w2;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 16
    .line 17
    check-cast v1, Lcom/google/android/gms/internal/play_billing/x2;

    .line 18
    .line 19
    const/4 v2, 0x6

    .line 20
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/x2;->t(Lcom/google/android/gms/internal/play_billing/x2;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/k3;->t()Lcom/google/android/gms/internal/play_billing/j3;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 28
    .line 29
    .line 30
    iget-object v2, v1, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 31
    .line 32
    check-cast v2, Lcom/google/android/gms/internal/play_billing/k3;

    .line 33
    .line 34
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/k3;->y(Lcom/google/android/gms/internal/play_billing/k3;)V

    .line 35
    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/j3;->g(Z)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/j3;->h()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 45
    .line 46
    .line 47
    iget-object v2, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 48
    .line 49
    check-cast v2, Lcom/google/android/gms/internal/play_billing/x2;

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Lcom/google/android/gms/internal/play_billing/k3;

    .line 56
    .line 57
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/play_billing/x2;->z(Lcom/google/android/gms/internal/play_billing/x2;Lcom/google/android/gms/internal/play_billing/k3;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/google/android/gms/internal/play_billing/x2;

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/b;->C(Lcom/google/android/gms/internal/play_billing/x2;)V

    .line 67
    .line 68
    .line 69
    sget-object p0, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 70
    .line 71
    return-object p0
.end method

.method public final l()Lcom/android/billingclient/api/d;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x3

    .line 3
    filled-new-array {v0, v1}, [I

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    :goto_0
    const/4 v3, 0x2

    .line 11
    if-ge v0, v3, :cond_1

    .line 12
    .line 13
    :try_start_0
    aget v3, v1, v0

    .line 14
    .line 15
    iget v4, p0, Lcom/android/billingclient/api/b;->b:I

    .line 16
    .line 17
    if-ne v4, v3, :cond_0

    .line 18
    .line 19
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    sget-object p0, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 21
    .line 22
    return-object p0

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    add-int/lit8 v0, v0, 0x1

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
    sget-object p0, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 30
    .line 31
    return-object p0

    .line 32
    :goto_1
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    throw p0
.end method

.method public final m()V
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
    iget-object p0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final o(Ls6/c;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    invoke-static {p4}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/b;->w(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, p2}, Ls6/c;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/d;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final s(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)LN5/w;
    .locals 1

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    invoke-static {p3}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    invoke-virtual {p0, p2, v0, p1, p3}, Lcom/android/billingclient/api/b;->w(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p0, "BillingClient"

    .line 11
    .line 12
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance p0, LN5/w;

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-direct {p0, p1, p2}, LN5/w;-><init>(Lcom/android/billingclient/api/d;Ljava/util/ArrayList;)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public final t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V
    .locals 6

    .line 1
    iget v0, p2, Lcom/android/billingclient/api/d;->a:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "BillingLogger"

    .line 5
    .line 6
    const/4 v3, 0x5

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget v0, Ls6/O;->a:I

    .line 10
    .line 11
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u2;->w()Lcom/google/android/gms/internal/play_billing/t2;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/B2;->u()Lcom/google/android/gms/internal/play_billing/y2;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    iget v5, p2, Lcom/android/billingclient/api/d;->a:I

    .line 20
    .line 21
    invoke-virtual {v4, v5}, Lcom/google/android/gms/internal/play_billing/y2;->h(I)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p2, Lcom/android/billingclient/api/d;->c:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 27
    .line 28
    .line 29
    iget-object v5, v4, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 30
    .line 31
    check-cast v5, Lcom/google/android/gms/internal/play_billing/B2;

    .line 32
    .line 33
    invoke-static {v5, p2}, Lcom/google/android/gms/internal/play_billing/B2;->w(Lcom/google/android/gms/internal/play_billing/B2;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4, p3}, Lcom/google/android/gms/internal/play_billing/y2;->g(Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v4}, Lcom/google/android/gms/internal/play_billing/t2;->g(Lcom/google/android/gms/internal/play_billing/y2;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v3}, Lcom/google/android/gms/internal/play_billing/t2;->i(I)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/Q2;->t()Lcom/google/android/gms/internal/play_billing/O2;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 50
    .line 51
    .line 52
    iget-object p3, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 53
    .line 54
    check-cast p3, Lcom/google/android/gms/internal/play_billing/Q2;

    .line 55
    .line 56
    invoke-static {p3, p1}, Lcom/google/android/gms/internal/play_billing/Q2;->u(Lcom/google/android/gms/internal/play_billing/Q2;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lcom/google/android/gms/internal/play_billing/Q2;

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 66
    .line 67
    .line 68
    iget-object p2, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 69
    .line 70
    check-cast p2, Lcom/google/android/gms/internal/play_billing/u2;

    .line 71
    .line 72
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/play_billing/u2;->B(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/Q2;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Lcom/google/android/gms/internal/play_billing/u2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    .line 81
    move-object v1, p1

    .line 82
    goto :goto_0

    .line 83
    :catch_0
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/b;->B(Lcom/google/android/gms/internal/play_billing/u2;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_0
    sget p2, Ls6/O;->a:I

    .line 91
    .line 92
    :try_start_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/x2;->u()Lcom/google/android/gms/internal/play_billing/w2;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 97
    .line 98
    .line 99
    iget-object p3, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 100
    .line 101
    check-cast p3, Lcom/google/android/gms/internal/play_billing/x2;

    .line 102
    .line 103
    invoke-static {p3, v3}, Lcom/google/android/gms/internal/play_billing/x2;->t(Lcom/google/android/gms/internal/play_billing/x2;I)V

    .line 104
    .line 105
    .line 106
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/Q2;->t()Lcom/google/android/gms/internal/play_billing/O2;

    .line 107
    .line 108
    .line 109
    move-result-object p3

    .line 110
    invoke-virtual {p3}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 111
    .line 112
    .line 113
    iget-object v0, p3, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 114
    .line 115
    check-cast v0, Lcom/google/android/gms/internal/play_billing/Q2;

    .line 116
    .line 117
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/play_billing/Q2;->u(Lcom/google/android/gms/internal/play_billing/Q2;I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p3}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Lcom/google/android/gms/internal/play_billing/Q2;

    .line 125
    .line 126
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 127
    .line 128
    .line 129
    iget-object p3, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 130
    .line 131
    check-cast p3, Lcom/google/android/gms/internal/play_billing/x2;

    .line 132
    .line 133
    invoke-static {p3, p1}, Lcom/google/android/gms/internal/play_billing/x2;->x(Lcom/google/android/gms/internal/play_billing/x2;Lcom/google/android/gms/internal/play_billing/Q2;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Lcom/google/android/gms/internal/play_billing/x2;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 141
    .line 142
    move-object v1, p1

    .line 143
    goto :goto_1

    .line 144
    :catch_1
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    :goto_1
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/b;->C(Lcom/google/android/gms/internal/play_billing/x2;)V

    .line 148
    .line 149
    .line 150
    return-void
.end method

.method public final u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V
    .locals 2

    .line 1
    :try_start_0
    sget v0, Ls6/O;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p3, p1, p2, v1, v0}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/b;->B(Lcom/google/android/gms/internal/play_billing/u2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    const-string p0, "BillingClient"

    .line 15
    .line 16
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final v(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;J)V
    .locals 4

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    :try_start_0
    sget v1, Ls6/O;->a:I

    .line 4
    .line 5
    sget-object v1, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-static {p1, v2, p2, v3, v1}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 10
    .line 11
    .line 12
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    :try_start_1
    iget-object p2, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 14
    .line 15
    iget p0, p0, Lcom/android/billingclient/api/b;->m:I

    .line 16
    .line 17
    invoke-virtual {p2, p1, p0, p3, p4}, Ls6/T;->c(Lcom/google/android/gms/internal/play_billing/u2;IJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    :try_start_2
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_1
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final w(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;)V
    .locals 1

    .line 1
    :try_start_0
    sget v0, Ls6/O;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 4
    .line 5
    invoke-static {p1, p2, p3, p4, v0}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/b;->B(Lcom/google/android/gms/internal/play_billing/u2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    const-string p0, "BillingClient"

    .line 14
    .line 15
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final x(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;JZ)V
    .locals 4

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    :try_start_0
    sget v1, Ls6/O;->a:I

    .line 4
    .line 5
    sget-object v1, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-static {p1, v2, p2, v3, v1}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 10
    .line 11
    .line 12
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    move-object p2, p0

    .line 14
    :try_start_1
    iget-object p0, p2, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 15
    .line 16
    iget p2, p2, Lcom/android/billingclient/api/b;->m:I

    .line 17
    .line 18
    invoke-virtual/range {p0 .. p5}, Ls6/T;->e(Lcom/google/android/gms/internal/play_billing/u2;IJZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    :try_start_2
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void

    .line 26
    :catchall_1
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final y(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;Ljava/lang/String;JZ)V
    .locals 3

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    :try_start_0
    sget v1, Ls6/O;->a:I

    .line 4
    .line 5
    sget-object v1, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-static {p1, v2, p2, p3, v1}, Ls6/O;->b(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/u2;

    .line 9
    .line 10
    .line 11
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    move-object p2, p0

    .line 13
    :try_start_1
    iget-object p0, p2, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 14
    .line 15
    iget p2, p2, Lcom/android/billingclient/api/b;->m:I

    .line 16
    .line 17
    move-wide p3, p4

    .line 18
    move p5, p6

    .line 19
    invoke-virtual/range {p0 .. p5}, Ls6/T;->e(Lcom/google/android/gms/internal/play_billing/u2;IJZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    :try_start_2
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void

    .line 27
    :catchall_1
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final z(Ls6/f;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, 0xd

    .line 7
    .line 8
    invoke-static {p4}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/b;->w(Lcom/google/android/gms/internal/play_billing/A2;ILcom/android/billingclient/api/d;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    invoke-interface {p1, p2, p0}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
