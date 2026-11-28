.class public Lcom/android/billingclient/api/j;
.super Lcom/android/billingclient/api/h;
.source "SourceFile"


# instance fields
.field public A:Z

.field public B:Z

.field public C:Z

.field public D:Lcom/android/billingclient/api/z;
    .annotation build Lf/Q;
    .end annotation
.end field

.field public E:Z

.field public F:Z

.field public volatile G:Lcom/android/billingclient/api/k;
    .annotation build Lf/Q;
    .end annotation
.end field

.field public H:Ljava/util/concurrent/ExecutorService;

.field public final I:Ljava/lang/Long;

.field public J:Lcom/google/android/gms/internal/play_billing/zzbl;

.field public final a:Ljava/lang/Object;

.field public volatile b:I

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;
    .annotation build Lf/Q;
    .end annotation
.end field

.field public final e:Landroid/os/Handler;

.field public volatile f:Lcom/android/billingclient/api/I1;
    .annotation build Lf/Q;
    .end annotation
.end field

.field public g:Landroid/content/Context;

.field public h:Lcom/android/billingclient/api/V0;

.field public volatile i:Lcom/google/android/gms/internal/play_billing/zzam;

.field public volatile j:Lcom/android/billingclient/api/t0;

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
.method public constructor <init>(Landroid/app/Activity;Lcom/android/billingclient/api/z;Ljava/lang/String;Lcom/android/billingclient/api/h$b;)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    new-instance v3, Lcom/android/billingclient/api/zzbq;

    invoke-direct {v3}, Lcom/android/billingclient/api/zzbq;-><init>()V

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v2, p2

    move-object v4, p3

    move-object v9, p4

    .line 2
    invoke-direct/range {v0 .. v9}, Lcom/android/billingclient/api/j;-><init>(Landroid/content/Context;Lcom/android/billingclient/api/z;Lcom/android/billingclient/api/E;Ljava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/M;Lcom/android/billingclient/api/V0;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/h$b;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/android/billingclient/api/z;Lcom/android/billingclient/api/E;Ljava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/M;Lcom/android/billingclient/api/V0;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/h$b;)V
    .locals 9
    .param p6    # Lcom/android/billingclient/api/M;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p7    # Lcom/android/billingclient/api/V0;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p8    # Ljava/util/concurrent/ExecutorService;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/d;
    .end annotation

    move-object v8, p0

    .line 3
    invoke-direct {p0}, Lcom/android/billingclient/api/h;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, v8, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, v8, Lcom/android/billingclient/api/j;->b:I

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, v8, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    iput v0, v8, Lcom/android/billingclient/api/j;->m:I

    new-instance v0, Ljava/util/Random;

    .line 4
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v8, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 5
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzaz;->zza()Lcom/google/android/gms/internal/play_billing/zzbl;

    move-result-object v0

    iput-object v0, v8, Lcom/android/billingclient/api/j;->J:Lcom/google/android/gms/internal/play_billing/zzbl;

    move-object v5, p4

    iput-object v5, v8, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 6
    invoke-static {}, Lcom/android/billingclient/api/j;->S0()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v8, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move-object v3, p2

    move-object v4, p6

    move-object/from16 v7, p9

    .line 7
    invoke-virtual/range {v0 .. v7}, Lcom/android/billingclient/api/j;->r(Landroid/content/Context;Lcom/android/billingclient/api/E;Lcom/android/billingclient/api/z;Lcom/android/billingclient/api/M;Ljava/lang/String;Lcom/android/billingclient/api/V0;Lcom/android/billingclient/api/h$b;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    .line 8
    invoke-direct {p0}, Lcom/android/billingclient/api/h;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, p0, Lcom/android/billingclient/api/j;->b:I

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    iput v0, p0, Lcom/android/billingclient/api/j;->m:I

    new-instance v0, Ljava/util/Random;

    .line 9
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 10
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzaz;->zza()Lcom/google/android/gms/internal/play_billing/zzbl;

    move-result-object v0

    iput-object v0, p0, Lcom/android/billingclient/api/j;->J:Lcom/google/android/gms/internal/play_billing/zzbl;

    iput-object p1, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 11
    invoke-static {}, Lcom/android/billingclient/api/j;->S0()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lcom/android/billingclient/api/V0;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/h$b;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Lcom/android/billingclient/api/V0;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p4    # Ljava/util/concurrent/ExecutorService;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/d;
    .end annotation

    .line 12
    invoke-direct {p0}, Lcom/android/billingclient/api/h;-><init>()V

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    const/4 p1, 0x0

    iput p1, p0, Lcom/android/billingclient/api/j;->b:I

    new-instance p3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p4

    invoke-direct {p3, p4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p3, p0, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    iput p1, p0, Lcom/android/billingclient/api/j;->m:I

    new-instance p3, Ljava/util/Random;

    .line 13
    invoke-direct {p3}, Ljava/util/Random;-><init>()V

    invoke-virtual {p3}, Ljava/util/Random;->nextLong()J

    move-result-wide p3

    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    iput-object p3, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 14
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzaz;->zza()Lcom/google/android/gms/internal/play_billing/zzbl;

    move-result-object p4

    iput-object p4, p0, Lcom/android/billingclient/api/j;->J:Lcom/google/android/gms/internal/play_billing/zzbl;

    const-string p4, "8.0.0"

    iput-object p4, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 15
    invoke-static {}, Lcom/android/billingclient/api/j;->S0()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 16
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    iput-object p2, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 17
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzis;->zzc()Lcom/google/android/gms/internal/play_billing/zziq;

    move-result-object p2

    .line 18
    invoke-virtual {p2, p4}, Lcom/google/android/gms/internal/play_billing/zziq;->zzs(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    if-eqz v0, :cond_0

    .line 19
    invoke-virtual {p2, v0}, Lcom/google/android/gms/internal/play_billing/zziq;->zzt(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    :cond_0
    iget-object p4, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 20
    invoke-virtual {p4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p2, p4}, Lcom/google/android/gms/internal/play_billing/zziq;->zzq(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 21
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide p3

    invoke-virtual {p2, p3, p4}, Lcom/google/android/gms/internal/play_billing/zziq;->zzn(J)Lcom/google/android/gms/internal/play_billing/zziq;

    iget-boolean p3, p5, Lcom/android/billingclient/api/h$b;->m:Z

    .line 22
    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/play_billing/zziq;->zzr(Z)Lcom/google/android/gms/internal/play_billing/zziq;

    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/play_billing/zziq;->zza(I)Lcom/google/android/gms/internal/play_billing/zziq;

    const-wide/32 p3, 0x2e0d0066

    .line 24
    invoke-virtual {p2, p3, p4}, Lcom/google/android/gms/internal/play_billing/zziq;->zzp(J)Lcom/google/android/gms/internal/play_billing/zziq;

    :try_start_0
    iget-object p3, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 25
    invoke-virtual {p3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p3

    iget-object p4, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 26
    invoke-virtual {p4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p4

    .line 27
    invoke-virtual {p3, p4, p1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p1

    iget p1, p1, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 28
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/play_billing/zziq;->zzl(I)Lcom/google/android/gms/internal/play_billing/zziq;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 29
    const-string p3, "BillingClient"

    const-string p4, "Error getting app version code."

    .line 30
    invoke-static {p3, p4, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    :goto_0
    iget-object p1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 32
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    move-result-object p2

    check-cast p2, Lcom/google/android/gms/internal/play_billing/zzis;

    new-instance p3, Lcom/android/billingclient/api/Z0;

    .line 33
    invoke-direct {p3, p1, p2}, Lcom/android/billingclient/api/Z0;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/zzis;)V

    iput-object p3, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    iget-object p1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 34
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    iget-boolean p1, p5, Lcom/android/billingclient/api/h$b;->m:Z

    iput-boolean p1, p0, Lcom/android/billingclient/api/j;->E:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/android/billingclient/api/z;Landroid/content/Context;Lcom/android/billingclient/api/E;Lcom/android/billingclient/api/M;Lcom/android/billingclient/api/V0;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/h$b;)V
    .locals 10
    .param p1    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p5    # Lcom/android/billingclient/api/M;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p6    # Lcom/android/billingclient/api/V0;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p7    # Ljava/util/concurrent/ExecutorService;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/d;
    .end annotation

    const/4 v7, 0x0

    const/4 v8, 0x0

    .line 65
    const-string v4, "8.0.0"

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p3

    move-object v2, p2

    move-object v3, p4

    move-object v6, p5

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v9}, Lcom/android/billingclient/api/j;-><init>(Landroid/content/Context;Lcom/android/billingclient/api/z;Lcom/android/billingclient/api/E;Ljava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/M;Lcom/android/billingclient/api/V0;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/h$b;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/android/billingclient/api/z;Landroid/content/Context;Lcom/android/billingclient/api/E;Lcom/android/billingclient/api/n0;Lcom/android/billingclient/api/V0;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/h$b;)V
    .locals 9
    .param p1    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p5    # Lcom/android/billingclient/api/n0;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p6    # Lcom/android/billingclient/api/V0;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p7    # Ljava/util/concurrent/ExecutorService;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/d;
    .end annotation

    move-object v8, p0

    .line 60
    invoke-direct {p0}, Lcom/android/billingclient/api/h;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, v8, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, v8, Lcom/android/billingclient/api/j;->b:I

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, v8, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    iput v0, v8, Lcom/android/billingclient/api/j;->m:I

    new-instance v0, Ljava/util/Random;

    .line 61
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v8, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 62
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzaz;->zza()Lcom/google/android/gms/internal/play_billing/zzbl;

    move-result-object v0

    iput-object v0, v8, Lcom/android/billingclient/api/j;->J:Lcom/google/android/gms/internal/play_billing/zzbl;

    const-string v5, "8.0.0"

    iput-object v5, v8, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 63
    invoke-static {}, Lcom/android/billingclient/api/j;->S0()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v8, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p3

    move-object v2, p4

    move-object v3, p2

    move-object/from16 v7, p8

    .line 64
    invoke-virtual/range {v0 .. v7}, Lcom/android/billingclient/api/j;->s(Landroid/content/Context;Lcom/android/billingclient/api/E;Lcom/android/billingclient/api/z;Lcom/android/billingclient/api/n0;Ljava/lang/String;Lcom/android/billingclient/api/V0;Lcom/android/billingclient/api/h$b;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/android/billingclient/api/z;Landroid/content/Context;Lcom/android/billingclient/api/c1;Lcom/android/billingclient/api/V0;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/h$b;)V
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p5    # Lcom/android/billingclient/api/V0;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p6    # Ljava/util/concurrent/ExecutorService;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/d;
    .end annotation

    .line 35
    const-string p1, "BillingClient"

    invoke-direct {p0}, Lcom/android/billingclient/api/h;-><init>()V

    new-instance p4, Ljava/lang/Object;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    const/4 p4, 0x0

    iput p4, p0, Lcom/android/billingclient/api/j;->b:I

    new-instance p5, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p6

    invoke-direct {p5, p6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p5, p0, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    iput p4, p0, Lcom/android/billingclient/api/j;->m:I

    new-instance p5, Ljava/util/Random;

    .line 36
    invoke-direct {p5}, Ljava/util/Random;-><init>()V

    invoke-virtual {p5}, Ljava/util/Random;->nextLong()J

    move-result-wide p5

    invoke-static {p5, p6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p5

    iput-object p5, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 37
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzaz;->zza()Lcom/google/android/gms/internal/play_billing/zzbl;

    move-result-object p6

    iput-object p6, p0, Lcom/android/billingclient/api/j;->J:Lcom/google/android/gms/internal/play_billing/zzbl;

    const-string p6, "8.0.0"

    iput-object p6, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 38
    invoke-static {}, Lcom/android/billingclient/api/j;->S0()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 39
    invoke-virtual {p3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p3

    iput-object p3, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 40
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzis;->zzc()Lcom/google/android/gms/internal/play_billing/zziq;

    move-result-object p3

    .line 41
    invoke-virtual {p3, p6}, Lcom/google/android/gms/internal/play_billing/zziq;->zzs(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    if-eqz v0, :cond_0

    .line 42
    invoke-virtual {p3, v0}, Lcom/google/android/gms/internal/play_billing/zziq;->zzt(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    :cond_0
    iget-object p6, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 43
    invoke-virtual {p6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p6

    invoke-virtual {p3, p6}, Lcom/google/android/gms/internal/play_billing/zziq;->zzq(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 44
    invoke-virtual {p5}, Ljava/lang/Long;->longValue()J

    move-result-wide p5

    invoke-virtual {p3, p5, p6}, Lcom/google/android/gms/internal/play_billing/zziq;->zzn(J)Lcom/google/android/gms/internal/play_billing/zziq;

    iget-boolean p5, p7, Lcom/android/billingclient/api/h$b;->m:Z

    .line 45
    invoke-virtual {p3, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zzr(Z)Lcom/google/android/gms/internal/play_billing/zziq;

    sget p5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 46
    invoke-virtual {p3, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zza(I)Lcom/google/android/gms/internal/play_billing/zziq;

    const-wide/32 p5, 0x2e0d0066

    .line 47
    invoke-virtual {p3, p5, p6}, Lcom/google/android/gms/internal/play_billing/zziq;->zzp(J)Lcom/google/android/gms/internal/play_billing/zziq;

    :try_start_0
    iget-object p5, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 48
    invoke-virtual {p5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p5

    iget-object p6, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 49
    invoke-virtual {p6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p6

    .line 50
    invoke-virtual {p5, p6, p4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p4

    iget p4, p4, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 51
    invoke-virtual {p3, p4}, Lcom/google/android/gms/internal/play_billing/zziq;->zzl(I)Lcom/google/android/gms/internal/play_billing/zziq;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p4

    .line 52
    const-string p5, "Error getting app version code."

    .line 53
    invoke-static {p1, p5, p4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    :goto_0
    iget-object p4, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 55
    invoke-virtual {p3}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    move-result-object p3

    check-cast p3, Lcom/google/android/gms/internal/play_billing/zzis;

    new-instance p5, Lcom/android/billingclient/api/Z0;

    .line 56
    invoke-direct {p5, p4, p3}, Lcom/android/billingclient/api/Z0;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/zzis;)V

    iput-object p5, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    const-string p3, "Billing client should have a valid listener but the provided is null."

    .line 57
    invoke-static {p1, p3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p1, Lcom/android/billingclient/api/I1;

    iget-object v1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    const/4 v5, 0x0

    iget-object v6, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p1

    .line 58
    invoke-direct/range {v0 .. v6}, Lcom/android/billingclient/api/I1;-><init>(Landroid/content/Context;Lcom/android/billingclient/api/E;Lcom/android/billingclient/api/c1;Lcom/android/billingclient/api/n0;Lcom/android/billingclient/api/M;Lcom/android/billingclient/api/V0;)V

    iput-object p1, p0, Lcom/android/billingclient/api/j;->f:Lcom/android/billingclient/api/I1;

    iput-object p2, p0, Lcom/android/billingclient/api/j;->D:Lcom/android/billingclient/api/z;

    iget-object p1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 59
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    iget-boolean p1, p7, Lcom/android/billingclient/api/h$b;->m:Z

    iput-boolean p1, p0, Lcom/android/billingclient/api/j;->E:Z

    return-void
.end method

.method public static bridge synthetic A0(Lcom/android/billingclient/api/j;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_3

    .line 2
    .line 3
    iget-object p1, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    iget v0, p0, Lcom/android/billingclient/api/j;->b:I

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
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/j;->o0(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/android/billingclient/api/j;->f:Lcom/android/billingclient/api/I1;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lcom/android/billingclient/api/j;->f:Lcom/android/billingclient/api/I1;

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
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-boolean p0, p0, Lcom/android/billingclient/api/j;->y:Z

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Lcom/android/billingclient/api/I1;->g(Z)V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void

    .line 36
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    throw p0

    .line 38
    :cond_3
    const/4 p1, 0x0

    .line 39
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->o0(I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static bridge synthetic A1(Lcom/android/billingclient/api/j;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    return-object p0
.end method

.method public static B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;
    .locals 2
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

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
    new-instance p5, Lcom/android/billingclient/api/Z;

    .line 7
    .line 8
    invoke-direct {p5, p0, p3}, Lcom/android/billingclient/api/Z;-><init>(Ljava/util/concurrent/Future;Ljava/lang/Runnable;)V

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
    invoke-static {p1, p2, p0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    return-object p0
.end method

.method public static bridge synthetic B0(Lcom/android/billingclient/api/j;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->r0()V

    return-void
.end method

.method public static bridge synthetic B1(Lcom/android/billingclient/api/j;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    return-object p0
.end method

.method public static synthetic C(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/q;Lcom/android/billingclient/api/p;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzx:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 2
    .line 3
    sget-object v1, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    invoke-virtual {p0, v0, v2, v1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/android/billingclient/api/p;->a()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p1, v1, p0}, Lcom/android/billingclient/api/q;->onConsumeResponse(Lcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static bridge synthetic C1(Lcom/android/billingclient/api/j;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    return-object p0
.end method

.method public static synthetic D(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/D;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzx:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 2
    .line 3
    sget-object v1, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    .line 4
    .line 5
    const/16 v2, 0x9

    .line 6
    .line 7
    invoke-virtual {p0, v0, v2, v1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p1, v1, p0}, Lcom/android/billingclient/api/D;->onQueryPurchasesResponse(Lcom/android/billingclient/api/o;Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static bridge synthetic D0(Lcom/android/billingclient/api/j;J)Z
    .locals 0

    .line 1
    const-wide/16 p1, 0x7530

    invoke-virtual {p0, p1, p2}, Lcom/android/billingclient/api/j;->t0(J)Z

    move-result p0

    return p0
.end method

.method public static synthetic D1(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/e;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Void;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/android/billingclient/api/j;->X(Lcom/android/billingclient/api/e;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Void;

    const/4 p0, 0x0

    return-object p0
.end method

.method public static synthetic E(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/m;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzx:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 2
    .line 3
    sget-object v1, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    .line 4
    .line 5
    const/16 v2, 0xd

    .line 6
    .line 7
    invoke-virtual {p0, v0, v2, v1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    invoke-interface {p1, v1, p0}, Lcom/android/billingclient/api/m;->a(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/l;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static bridge synthetic E0(Lcom/android/billingclient/api/j;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget p0, p0, Lcom/android/billingclient/api/j;->b:I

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

.method public static synthetic F(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/d;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzx:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->b0(Lcom/android/billingclient/api/d;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static bridge synthetic F0(Lcom/android/billingclient/api/j;Ljava/lang/String;ZI)Lcom/android/billingclient/api/k1;
    .locals 0

    .line 1
    const/4 p2, 0x0

    const/16 p3, 0x9

    invoke-virtual {p0, p1, p2, p3}, Lcom/android/billingclient/api/j;->Y0(Ljava/lang/String;ZI)Lcom/android/billingclient/api/k1;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic G(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/c;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzx:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 2
    .line 3
    sget-object v1, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    invoke-virtual {p0, v0, v2, v1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v1}, Lcom/android/billingclient/api/c;->b(Lcom/android/billingclient/api/o;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static bridge synthetic G0(Lcom/android/billingclient/api/j;Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V
    .locals 0

    .line 1
    const/16 p2, 0x9

    invoke-virtual {p0, p1, p2, p3}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    return-void
.end method

.method public static synthetic H(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/r;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzx:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->f0(Lcom/android/billingclient/api/r;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic I(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/B;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzx:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 2
    .line 3
    sget-object v1, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    invoke-virtual {p0, v0, v2, v1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 7
    .line 8
    .line 9
    new-instance p0, Lcom/android/billingclient/api/G;

    .line 10
    .line 11
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-direct {p0, v0, v2}, Lcom/android/billingclient/api/G;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, v1, p0}, Lcom/android/billingclient/api/B;->onProductDetailsResponse(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/G;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static synthetic J(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/e;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzx:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->i0(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic K(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/o;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->f:Lcom/android/billingclient/api/I1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/android/billingclient/api/I1;->d()Lcom/android/billingclient/api/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/android/billingclient/api/j;->f:Lcom/android/billingclient/api/I1;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/I1;->d()Lcom/android/billingclient/api/E;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-interface {p0, p1, v0}, Lcom/android/billingclient/api/E;->onPurchasesUpdated(Lcom/android/billingclient/api/o;Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const-string p0, "BillingClient"

    .line 21
    .line 22
    const-string p1, "No valid listener is set in BroadcastManager"

    .line 23
    .line 24
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static synthetic L(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/s;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzx:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->g0(Lcom/android/billingclient/api/s;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic M(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/u;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzx:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->e0(Lcom/android/billingclient/api/u;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic N(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/g;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzx:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->d0(Lcom/android/billingclient/api/g;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static bridge synthetic O(Lcom/android/billingclient/api/j;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/android/billingclient/api/j;->m:I

    return-void
.end method

.method public static bridge synthetic P(Lcom/android/billingclient/api/j;Lcom/google/android/gms/internal/play_billing/zzam;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    return-void
.end method

.method public static bridge synthetic Q(Lcom/android/billingclient/api/j;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/android/billingclient/api/j;->l:Z

    return-void
.end method

.method public static bridge synthetic R(Lcom/android/billingclient/api/j;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/android/billingclient/api/j;->k:Z

    return-void
.end method

.method public static bridge synthetic S(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/s;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    const/4 p4, 0x0

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/android/billingclient/api/j;->g0(Lcom/android/billingclient/api/s;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    return-void
.end method

.method public static S0()Ljava/lang/String;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "PrivateApi"
        }
    .end annotation

    .annotation build Lf/Q;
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

.method public static bridge synthetic T(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    const/4 p4, 0x0

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/android/billingclient/api/j;->i0(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    return-void
.end method

.method public static bridge synthetic U(Lcom/android/billingclient/api/j;Lcom/google/android/gms/internal/play_billing/zzhx;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->k0(Lcom/google/android/gms/internal/play_billing/zzhx;)V

    return-void
.end method

.method public static bridge synthetic V(Lcom/android/billingclient/api/j;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/android/billingclient/api/j;->b:I

    return p0
.end method

.method public static bridge synthetic W0(Lcom/android/billingclient/api/j;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/android/billingclient/api/j;->m:I

    return p0
.end method

.method public static bridge synthetic g1(Lcom/android/billingclient/api/j;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    return-object p0
.end method

.method public static synthetic h1(Lcom/android/billingclient/api/j;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/android/billingclient/api/j;->I0(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic i1(Lcom/android/billingclient/api/j;ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/n;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/android/billingclient/api/j;->H0(ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/n;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic j1(Lcom/android/billingclient/api/j;)Landroid/os/Handler;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->J0()Landroid/os/Handler;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic l1(Lcom/android/billingclient/api/j;)Lcom/android/billingclient/api/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/j;->G:Lcom/android/billingclient/api/k;

    return-object p0
.end method

.method public static bridge synthetic m1(Lcom/android/billingclient/api/j;)Lcom/android/billingclient/api/V0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    return-object p0
.end method

.method public static bridge synthetic o1(Lcom/android/billingclient/api/j;)Lcom/android/billingclient/api/o;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic p1(Ljava/lang/Exception;)Lcom/android/billingclient/api/o;
    .locals 0

    .line 1
    instance-of p0, p0, Landroid/os/DeadObjectException;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p0, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 9
    .line 10
    :goto_0
    return-object p0
.end method

.method public static bridge synthetic r1(Lcom/android/billingclient/api/j;)Lcom/google/android/gms/internal/play_billing/zzam;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    return-object p0
.end method

.method public static bridge synthetic s1(Lcom/android/billingclient/api/j;)Lcom/google/android/gms/internal/play_billing/zzbl;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/j;->J:Lcom/google/android/gms/internal/play_billing/zzbl;

    return-object p0
.end method

.method public static bridge synthetic t1(Lcom/android/billingclient/api/j;)Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    return-object p0
.end method

.method public static synthetic u1(Lcom/android/billingclient/api/j;ILcom/google/android/gms/internal/play_billing/zzp;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lcom/android/billingclient/api/q0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/android/billingclient/api/q0;-><init>(Lcom/android/billingclient/api/j;Lcom/google/android/gms/internal/play_billing/zzp;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Lcom/android/billingclient/api/j;->q0(Lcom/android/billingclient/api/k;I)V

    .line 7
    .line 8
    .line 9
    const-string p0, "reconnectIfNeeded"

    .line 10
    .line 11
    return-object p0
.end method

.method public static synthetic v(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/r;)Ljava/lang/Void;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->W(Lcom/android/billingclient/api/r;)Ljava/lang/Void;

    const/4 p0, 0x0

    return-object p0
.end method

.method public static final v0(I)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p0, :cond_2

    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v0, 0x2

    if-eq p0, v0, :cond_0

    const-string p0, "CLOSED"

    return-object p0

    :cond_0
    const-string p0, "CONNECTED"

    return-object p0

    :cond_1
    const-string p0, "CONNECTING"

    return-object p0

    :cond_2
    const-string p0, "DISCONNECTED"

    return-object p0
.end method

.method public static synthetic v1(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/q;Lcom/android/billingclient/api/p;)Ljava/lang/Object;
    .locals 3

    .line 1
    const-wide/16 v0, 0x7530

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/j;->t0(J)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 10
    .line 11
    sget-object v1, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 12
    .line 13
    const/4 v2, 0x4

    .line 14
    invoke-virtual {p0, v0, v2, v1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/android/billingclient/api/p;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-interface {p1, v1, p0}, Lcom/android/billingclient/api/q;->onConsumeResponse(Lcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0, p2, p1}, Lcom/android/billingclient/api/j;->Z(Lcom/android/billingclient/api/p;Lcom/android/billingclient/api/q;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method public static synthetic w(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/s;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Void;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/android/billingclient/api/j;->Y(Lcom/android/billingclient/api/s;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Void;

    const/4 p0, 0x0

    return-object p0
.end method

.method public static bridge synthetic w0(Lcom/android/billingclient/api/j;Lcom/google/android/gms/internal/play_billing/zzib;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->m0(Lcom/google/android/gms/internal/play_billing/zzib;)V

    return-void
.end method

.method public static synthetic w1(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/B;Lcom/android/billingclient/api/F;)Ljava/lang/Object;
    .locals 2

    .line 1
    const-wide/16 v0, 0x7530

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/j;->t0(J)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x7

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 11
    .line 12
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 13
    .line 14
    invoke-virtual {p0, p2, v1, v0}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Lcom/android/billingclient/api/G;

    .line 18
    .line 19
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {p0, p2, v1}, Lcom/android/billingclient/api/G;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v0, p0}, Lcom/android/billingclient/api/B;->onProductDetailsResponse(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/G;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->u:Z

    .line 35
    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    const-string p2, "BillingClient"

    .line 39
    .line 40
    const-string v0, "Querying product details is not supported."

    .line 41
    .line 42
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzie;->zzt:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 46
    .line 47
    sget-object v0, Lcom/android/billingclient/api/X0;->r:Lcom/android/billingclient/api/o;

    .line 48
    .line 49
    invoke-virtual {p0, p2, v1, v0}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 50
    .line 51
    .line 52
    new-instance p0, Lcom/android/billingclient/api/G;

    .line 53
    .line 54
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-direct {p0, p2, v1}, Lcom/android/billingclient/api/G;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p1, v0, p0}, Lcom/android/billingclient/api/B;->onProductDetailsResponse(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/G;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    invoke-virtual {p0, p2}, Lcom/android/billingclient/api/j;->k1(Lcom/android/billingclient/api/F;)Lcom/android/billingclient/api/C0;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {p0}, Lcom/android/billingclient/api/C0;->a()I

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    invoke-virtual {p0}, Lcom/android/billingclient/api/C0;->b()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {p2, v0}, Lcom/android/billingclient/api/X0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/o;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    new-instance v0, Lcom/android/billingclient/api/G;

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/android/billingclient/api/C0;->c()Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {p0}, Lcom/android/billingclient/api/C0;->d()Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-direct {v0, v1, p0}, Lcom/android/billingclient/api/G;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {p1, p2, v0}, Lcom/android/billingclient/api/B;->onProductDetailsResponse(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/G;)V

    .line 99
    .line 100
    .line 101
    :goto_0
    const/4 p0, 0x0

    .line 102
    return-object p0
.end method

.method public static synthetic x(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/u;Ljava/lang/String;)Ljava/lang/Void;
    .locals 0

    .line 1
    const/4 p2, 0x0

    invoke-virtual {p0, p1, p2}, Lcom/android/billingclient/api/j;->U0(Lcom/android/billingclient/api/u;Ljava/lang/String;)Ljava/lang/Void;

    return-object p2
.end method

.method public static bridge synthetic x0(Lcom/android/billingclient/api/j;Lcom/google/android/gms/internal/play_billing/zzie;Lcom/android/billingclient/api/o;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/android/billingclient/api/j;->n0(Lcom/google/android/gms/internal/play_billing/zzie;Lcom/android/billingclient/api/o;I)V

    return-void
.end method

.method public static synthetic x1(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/c;Lcom/android/billingclient/api/b;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/android/billingclient/api/j;->O0(Lcom/android/billingclient/api/c;Lcom/android/billingclient/api/b;)Ljava/lang/Object;

    const/4 p0, 0x0

    return-object p0
.end method

.method public static synthetic y(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/g;)Ljava/lang/Void;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->T0(Lcom/android/billingclient/api/g;)Ljava/lang/Void;

    const/4 p0, 0x0

    return-object p0
.end method

.method public static bridge synthetic y0(Lcom/android/billingclient/api/j;I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/android/billingclient/api/j;->m:I

    const/16 v0, 0x1a

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-lt p1, v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->C:Z

    const/16 v0, 0x18

    if-lt p1, v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->B:Z

    const/16 v0, 0x17

    if-lt p1, v0, :cond_2

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->A:Z

    const/16 v0, 0x16

    if-lt p1, v0, :cond_3

    const/4 v0, 0x1

    goto :goto_3

    :cond_3
    const/4 v0, 0x0

    :goto_3
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->z:Z

    const/16 v0, 0x15

    if-lt p1, v0, :cond_4

    const/4 v0, 0x1

    goto :goto_4

    :cond_4
    const/4 v0, 0x0

    :goto_4
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->y:Z

    const/16 v0, 0x14

    if-lt p1, v0, :cond_5

    const/4 v0, 0x1

    goto :goto_5

    :cond_5
    const/4 v0, 0x0

    :goto_5
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->x:Z

    const/16 v0, 0x13

    if-lt p1, v0, :cond_6

    const/4 v0, 0x1

    goto :goto_6

    :cond_6
    const/4 v0, 0x0

    :goto_6
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->w:Z

    const/16 v0, 0x12

    if-lt p1, v0, :cond_7

    const/4 v0, 0x1

    goto :goto_7

    :cond_7
    const/4 v0, 0x0

    :goto_7
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->v:Z

    const/16 v0, 0x11

    if-lt p1, v0, :cond_8

    const/4 v0, 0x1

    goto :goto_8

    :cond_8
    const/4 v0, 0x0

    :goto_8
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->u:Z

    const/16 v0, 0x10

    if-lt p1, v0, :cond_9

    const/4 v0, 0x1

    goto :goto_9

    :cond_9
    const/4 v0, 0x0

    :goto_9
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->t:Z

    const/16 v0, 0xf

    if-lt p1, v0, :cond_a

    const/4 v0, 0x1

    goto :goto_a

    :cond_a
    const/4 v0, 0x0

    :goto_a
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->s:Z

    const/16 v0, 0xe

    if-lt p1, v0, :cond_b

    const/4 v0, 0x1

    goto :goto_b

    :cond_b
    const/4 v0, 0x0

    :goto_b
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->r:Z

    const/16 v0, 0xc

    if-lt p1, v0, :cond_c

    const/4 v0, 0x1

    goto :goto_c

    :cond_c
    const/4 v0, 0x0

    :goto_c
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->q:Z

    const/16 v0, 0x9

    if-lt p1, v0, :cond_d

    const/4 v0, 0x1

    goto :goto_d

    :cond_d
    const/4 v0, 0x0

    :goto_d
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->p:Z

    const/16 v0, 0x8

    if-lt p1, v0, :cond_e

    const/4 v0, 0x1

    goto :goto_e

    :cond_e
    const/4 v0, 0x0

    :goto_e
    iput-boolean v0, p0, Lcom/android/billingclient/api/j;->o:Z

    const/4 v0, 0x6

    if-lt p1, v0, :cond_f

    const/4 v1, 0x1

    :cond_f
    iput-boolean v1, p0, Lcom/android/billingclient/api/j;->n:Z

    return-void
.end method

.method public static synthetic y1(Lcom/android/billingclient/api/j;Landroid/os/Bundle;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/android/billingclient/api/j;->Q0(Landroid/os/Bundle;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Object;

    const/4 p0, 0x0

    return-object p0
.end method

.method public static synthetic z(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/d;)Ljava/lang/Void;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->V0(Lcom/android/billingclient/api/d;)Ljava/lang/Void;

    const/4 p0, 0x0

    return-object p0
.end method

.method public static bridge synthetic z0(Lcom/android/billingclient/api/j;I)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->o0(I)V

    return-void
.end method

.method public static synthetic z1(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/m;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->P0(Lcom/android/billingclient/api/m;)Ljava/lang/Object;

    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public final declared-synchronized A()Ljava/util/concurrent/ExecutorService;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/j;->H:Ljava/util/concurrent/ExecutorService;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget v0, Lcom/google/android/gms/internal/play_billing/zzc;->zza:I

    .line 7
    .line 8
    new-instance v1, Lcom/android/billingclient/api/l0;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/android/billingclient/api/l0;-><init>(Lcom/android/billingclient/api/j;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/android/billingclient/api/j;->H:Ljava/util/concurrent/ExecutorService;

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
    iget-object v0, p0, Lcom/android/billingclient/api/j;->H:Ljava/util/concurrent/ExecutorService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-object v0

    .line 26
    :goto_1
    monitor-exit p0

    .line 27
    throw v0
.end method

.method public final C0(Ljava/lang/Runnable;)V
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
    iget-object v0, p0, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final synthetic H0(ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/n;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object p4, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter p4
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :try_start_1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 5
    .line 6
    monitor-exit p4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    :try_start_2
    sget-object p1, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 10
    .line 11
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 12
    .line 13
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzd(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;)Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    goto :goto_0

    .line 20
    :catch_1
    move-exception p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object p4, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {p4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const/4 v5, 0x0

    .line 29
    move v1, p1

    .line 30
    move-object v3, p2

    .line 31
    move-object v4, p3

    .line 32
    move-object v6, p5

    .line 33
    invoke-interface/range {v0 .. v6}, Lcom/google/android/gms/internal/play_billing/zzam;->zzg(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 34
    .line 35
    .line 36
    move-result-object p1
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 37
    return-object p1

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    :try_start_3
    monitor-exit p4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 40
    :try_start_4
    throw p1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 41
    :goto_0
    sget-object p2, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 42
    .line 43
    sget-object p3, Lcom/google/android/gms/internal/play_billing/zzie;->zze:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zze(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;)Landroid/os/Bundle;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :goto_1
    sget-object p2, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 55
    .line 56
    sget-object p3, Lcom/google/android/gms/internal/play_billing/zzie;->zze:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zze(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;)Landroid/os/Bundle;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1
.end method

.method public final synthetic I0(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 5
    .line 6
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    :try_start_2
    sget-object p1, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 10
    .line 11
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 12
    .line 13
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzd(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;)Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    goto :goto_0

    .line 20
    :catch_1
    move-exception p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v2, 0x3

    .line 30
    move-object v4, p1

    .line 31
    move-object v5, p2

    .line 32
    invoke-interface/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/zzam;->zzf(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object p1
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 36
    return-object p1

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 39
    :try_start_4
    throw p1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 40
    :goto_0
    sget-object p2, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 41
    .line 42
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zze:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p2, v0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zze(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;)Landroid/os/Bundle;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :goto_1
    sget-object p2, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 54
    .line 55
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zze:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p2, v0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zze(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;)Landroid/os/Bundle;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    return-object p1
.end method

.method public final J0()Landroid/os/Handler;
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
    iget-object v0, p0, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    .line 8
    .line 9
    goto :goto_0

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
    :goto_0
    return-object v0
.end method

.method public final K0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/C0;
    .locals 1
    .param p4    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0, p3, p4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    const/4 p3, 0x7

    .line 7
    invoke-static {p4}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    invoke-virtual {p0, p2, p3, p1, p4}, Lcom/android/billingclient/api/j;->c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance p2, Lcom/android/billingclient/api/C0;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/android/billingclient/api/o;->c()I

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    invoke-virtual {p1}, Lcom/android/billingclient/api/o;->a()Ljava/lang/String;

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
    invoke-direct {p2, p3, p1, p4, v0}, Lcom/android/billingclient/api/C0;-><init>(ILjava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-object p2
.end method

.method public final L0(I)Lcom/android/billingclient/api/o;
    .locals 3

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Service connection is valid. No need to re-initialize."

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzib;->zzc()Lcom/google/android/gms/internal/play_billing/zzhz;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x6

    .line 13
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzhz;->zzo(I)Lcom/google/android/gms/internal/play_billing/zzhz;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzjv;->zzc()Lcom/google/android/gms/internal/play_billing/zzjt;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzjt;->zzn(Z)Lcom/google/android/gms/internal/play_billing/zzjt;

    .line 22
    .line 23
    .line 24
    if-lez p1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    :goto_0
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzjt;->zza(Z)Lcom/google/android/gms/internal/play_billing/zzjt;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/play_billing/zzjt;->zzl(I)Lcom/google/android/gms/internal/play_billing/zzjt;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzhz;->zzn(Lcom/google/android/gms/internal/play_billing/zzjt;)Lcom/google/android/gms/internal/play_billing/zzhz;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zzib;

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->m0(Lcom/google/android/gms/internal/play_billing/zzib;)V

    .line 44
    .line 45
    .line 46
    sget-object p1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 47
    .line 48
    return-object p1
.end method

.method public final M0()Lcom/android/billingclient/api/o;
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
    iget-object v2, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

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
    iget v4, p0, Lcom/android/billingclient/api/j;->b:I

    .line 16
    .line 17
    if-ne v4, v3, :cond_0

    .line 18
    .line 19
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_2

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
    sget-object v0, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 30
    .line 31
    :goto_1
    return-object v0

    .line 32
    :goto_2
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    throw v0
.end method

.method public final N0(I)Lcom/google/android/gms/internal/play_billing/zzcz;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->E:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->u0()Z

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
    new-instance v0, Lcom/android/billingclient/api/K1;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/K1;-><init>(Lcom/android/billingclient/api/j;I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/zzu;->zza(Lcom/google/android/gms/internal/play_billing/zzr;)Lcom/google/android/gms/internal/play_billing/zzcz;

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
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/zzcu;->zza(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/zzcz;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public final synthetic O0(Lcom/android/billingclient/api/c;Lcom/android/billingclient/api/b;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x7530

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/j;->t0(J)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x3

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 12
    .line 13
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 14
    .line 15
    invoke-virtual {p0, p2, v1, v0}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v0}, Lcom/android/billingclient/api/c;->b(Lcom/android/billingclient/api/o;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception p2

    .line 23
    goto/16 :goto_1

    .line 24
    .line 25
    :catch_1
    move-exception p2

    .line 26
    goto/16 :goto_2

    .line 27
    .line 28
    :cond_0
    invoke-virtual {p2}, Lcom/android/billingclient/api/b;->a()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    const-string p2, "BillingClient"

    .line 39
    .line 40
    const-string v0, "Please provide a valid purchase token."

    .line 41
    .line 42
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzie;->zzz:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 46
    .line 47
    sget-object v0, Lcom/android/billingclient/api/X0;->g:Lcom/android/billingclient/api/o;

    .line 48
    .line 49
    invoke-virtual {p0, p2, v1, v0}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p1, v0}, Lcom/android/billingclient/api/c;->b(Lcom/android/billingclient/api/o;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->p:Z

    .line 57
    .line 58
    if-nez v0, :cond_2

    .line 59
    .line 60
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzie;->zzA:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 61
    .line 62
    sget-object v0, Lcom/android/billingclient/api/X0;->a:Lcom/android/billingclient/api/o;

    .line 63
    .line 64
    invoke-virtual {p0, p2, v1, v0}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, v0}, Lcom/android/billingclient/api/c;->b(Lcom/android/billingclient/api/o;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 72
    .line 73
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 75
    .line 76
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    if-nez v1, :cond_3

    .line 78
    .line 79
    :try_start_2
    sget-object p2, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 80
    .line 81
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 82
    .line 83
    invoke-virtual {p0, p1, p2, v0, v2}, Lcom/android/billingclient/api/j;->a0(Lcom/android/billingclient/api/c;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    return-object v2

    .line 87
    :cond_3
    iget-object v0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {p2}, Lcom/android/billingclient/api/b;->a()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    iget-object v3, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 98
    .line 99
    iget-object v4, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 100
    .line 101
    iget-object v5, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 102
    .line 103
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 104
    .line 105
    .line 106
    move-result-wide v5

    .line 107
    sget v7, Lcom/google/android/gms/internal/play_billing/zzc;->zza:I

    .line 108
    .line 109
    new-instance v7, Landroid/os/Bundle;

    .line 110
    .line 111
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-static {v7, v3, v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzc(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 115
    .line 116
    .line 117
    const/16 v3, 0x9

    .line 118
    .line 119
    invoke-interface {v1, v3, v0, p2, v7}, Lcom/google/android/gms/internal/play_billing/zzam;->zzd(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 120
    .line 121
    .line 122
    move-result-object p2
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 123
    const-string v0, "BillingClient"

    .line 124
    .line 125
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzb(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    const-string v1, "BillingClient"

    .line 130
    .line 131
    invoke-static {p2, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzj(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-static {v0, p2}, Lcom/android/billingclient/api/X0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/o;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/c;->b(Lcom/android/billingclient/api/o;)V

    .line 140
    .line 141
    .line 142
    return-object v2

    .line 143
    :catchall_0
    move-exception p2

    .line 144
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 145
    :try_start_4
    throw p2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 146
    :goto_1
    sget-object v0, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 147
    .line 148
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzB:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 149
    .line 150
    invoke-virtual {p0, p1, v0, v1, p2}, Lcom/android/billingclient/api/j;->a0(Lcom/android/billingclient/api/c;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 151
    .line 152
    .line 153
    return-object v2

    .line 154
    :goto_2
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 155
    .line 156
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzB:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 157
    .line 158
    invoke-virtual {p0, p1, v0, v1, p2}, Lcom/android/billingclient/api/j;->a0(Lcom/android/billingclient/api/c;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 159
    .line 160
    .line 161
    return-object v2
.end method

.method public final synthetic P0(Lcom/android/billingclient/api/m;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x7530

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/j;->t0(J)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0xd

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string v0, "BillingClient"

    .line 13
    .line 14
    const-string v3, "Service disconnected."

    .line 15
    .line 16
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 20
    .line 21
    sget-object v3, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 22
    .line 23
    invoke-virtual {p0, v0, v1, v3}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v3, v2}, Lcom/android/billingclient/api/m;->a(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/l;)V

    .line 27
    .line 28
    .line 29
    goto :goto_2

    .line 30
    :catch_0
    move-exception v0

    .line 31
    goto :goto_0

    .line 32
    :catch_1
    move-exception v0

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->v:Z

    .line 35
    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    const-string v0, "BillingClient"

    .line 39
    .line 40
    const-string v3, "Current client doesn\'t support get billing config."

    .line 41
    .line 42
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzF:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 46
    .line 47
    sget-object v3, Lcom/android/billingclient/api/X0;->y:Lcom/android/billingclient/api/o;

    .line 48
    .line 49
    invoke-virtual {p0, v0, v1, v3}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p1, v3, v2}, Lcom/android/billingclient/api/m;->a(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/l;)V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 57
    .line 58
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 60
    .line 61
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    if-nez v1, :cond_2

    .line 63
    .line 64
    :try_start_2
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 65
    .line 66
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 67
    .line 68
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->h0(Lcom/android/billingclient/api/m;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    iget-object v0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 73
    .line 74
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object v3, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 79
    .line 80
    iget-object v4, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 81
    .line 82
    iget-object v5, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 83
    .line 84
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 85
    .line 86
    .line 87
    move-result-wide v5

    .line 88
    sget v7, Lcom/google/android/gms/internal/play_billing/zzc;->zza:I

    .line 89
    .line 90
    new-instance v7, Landroid/os/Bundle;

    .line 91
    .line 92
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-static {v7, v3, v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzc(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 96
    .line 97
    .line 98
    new-instance v3, Lcom/android/billingclient/api/x0;

    .line 99
    .line 100
    iget-object v4, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 101
    .line 102
    iget v5, p0, Lcom/android/billingclient/api/j;->m:I

    .line 103
    .line 104
    invoke-direct {v3, p1, v4, v5, v2}, Lcom/android/billingclient/api/x0;-><init>(Lcom/android/billingclient/api/m;Lcom/android/billingclient/api/V0;ILcom/android/billingclient/api/D0;)V

    .line 105
    .line 106
    .line 107
    const/16 v4, 0x12

    .line 108
    .line 109
    invoke-interface {v1, v4, v0, v7, v3}, Lcom/google/android/gms/internal/play_billing/zzam;->zzn(ILjava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/play_billing/zzad;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 110
    .line 111
    .line 112
    goto :goto_2

    .line 113
    :catchall_0
    move-exception v1

    .line 114
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 115
    :try_start_4
    throw v1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 116
    :goto_0
    sget-object v1, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 117
    .line 118
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzaj:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 119
    .line 120
    invoke-virtual {p0, p1, v1, v3, v0}, Lcom/android/billingclient/api/j;->h0(Lcom/android/billingclient/api/m;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :goto_1
    sget-object v1, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 125
    .line 126
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzaj:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 127
    .line 128
    invoke-virtual {p0, p1, v1, v3, v0}, Lcom/android/billingclient/api/j;->h0(Lcom/android/billingclient/api/m;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 129
    .line 130
    .line 131
    :goto_2
    return-object v2
.end method

.method public final synthetic Q0(Landroid/os/Bundle;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iget-object v2, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v2
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    :try_start_1
    iget-object v3, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 7
    .line 8
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    :try_start_2
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 12
    .line 13
    invoke-virtual {p0, v0, p1, v1}, Lcom/android/billingclient/api/j;->j0(ILcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :catch_0
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :catch_1
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-object v2, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    new-instance v4, Lcom/android/billingclient/api/B0;

    .line 28
    .line 29
    new-instance v5, Ljava/lang/ref/WeakReference;

    .line 30
    .line 31
    invoke-direct {v5, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v4, v5, p3, v1}, Lcom/android/billingclient/api/B0;-><init>(Ljava/lang/ref/WeakReference;Landroid/os/ResultReceiver;Lcom/android/billingclient/api/D0;)V

    .line 35
    .line 36
    .line 37
    const/16 p2, 0xc

    .line 38
    .line 39
    invoke-interface {v3, p2, v2, p1, v4}, Lcom/google/android/gms/internal/play_billing/zzam;->zzr(ILjava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/play_billing/zzao;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 45
    :try_start_4
    throw p1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 46
    :goto_0
    const/4 p2, 0x6

    .line 47
    sget-object p3, Lcom/google/android/gms/internal/play_billing/zzie;->zzbb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 48
    .line 49
    invoke-virtual {p0, p2, p3, p1}, Lcom/android/billingclient/api/j;->j0(ILcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :goto_1
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzie;->zzbb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 54
    .line 55
    invoke-virtual {p0, v0, p2, p1}, Lcom/android/billingclient/api/j;->j0(ILcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 56
    .line 57
    .line 58
    :goto_2
    return-object v1
.end method

.method public final R0(Lcom/android/billingclient/api/F;)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final synthetic T0(Lcom/android/billingclient/api/g;)Ljava/lang/Void;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x7530

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/j;->t0(J)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 11
    .line 12
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->d0(Lcom/android/billingclient/api/g;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 15
    .line 16
    .line 17
    goto :goto_2

    .line 18
    :catch_0
    move-exception v0

    .line 19
    goto :goto_0

    .line 20
    :catch_1
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->y:Z

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    const-string v0, "BillingClient"

    .line 27
    .line 28
    const-string v1, "Current client doesn\'t support alternative billing only."

    .line 29
    .line 30
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object v0, Lcom/android/billingclient/api/X0;->D:Lcom/android/billingclient/api/o;

    .line 34
    .line 35
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzan:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 36
    .line 37
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->d0(Lcom/android/billingclient/api/g;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 38
    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 42
    .line 43
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 45
    .line 46
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    :try_start_2
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 50
    .line 51
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 52
    .line 53
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->d0(Lcom/android/billingclient/api/g;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    iget-object v0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v3, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 64
    .line 65
    iget-object v4, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 66
    .line 67
    iget-object v5, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 68
    .line 69
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 70
    .line 71
    .line 72
    move-result-wide v5

    .line 73
    invoke-static {v3, v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzg(Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    new-instance v4, Lcom/android/billingclient/api/u0;

    .line 78
    .line 79
    iget-object v5, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 80
    .line 81
    iget v6, p0, Lcom/android/billingclient/api/j;->m:I

    .line 82
    .line 83
    invoke-direct {v4, p1, v5, v6, v2}, Lcom/android/billingclient/api/u0;-><init>(Lcom/android/billingclient/api/g;Lcom/android/billingclient/api/V0;ILcom/android/billingclient/api/D0;)V

    .line 84
    .line 85
    .line 86
    const/16 v5, 0x15

    .line 87
    .line 88
    invoke-interface {v1, v5, v0, v3, v4}, Lcom/google/android/gms/internal/play_billing/zzam;->zzk(ILjava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/play_billing/zzx;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :catchall_0
    move-exception v1

    .line 93
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 94
    :try_start_4
    throw v1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 95
    :goto_0
    sget-object v1, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 96
    .line 97
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzar:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 98
    .line 99
    invoke-virtual {p0, p1, v1, v3, v0}, Lcom/android/billingclient/api/j;->d0(Lcom/android/billingclient/api/g;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :goto_1
    sget-object v1, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 104
    .line 105
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzar:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 106
    .line 107
    invoke-virtual {p0, p1, v1, v3, v0}, Lcom/android/billingclient/api/j;->d0(Lcom/android/billingclient/api/g;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 108
    .line 109
    .line 110
    :goto_2
    return-object v2
.end method

.method public final synthetic U0(Lcom/android/billingclient/api/u;Ljava/lang/String;)Ljava/lang/Void;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x7530

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/j;->t0(J)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 11
    .line 12
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, v1, p2}, Lcom/android/billingclient/api/j;->e0(Lcom/android/billingclient/api/u;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 15
    .line 16
    .line 17
    goto/16 :goto_2

    .line 18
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
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->z:Z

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
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sget-object v0, Lcom/android/billingclient/api/X0;->t:Lcom/android/billingclient/api/o;

    .line 35
    .line 36
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzaE:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 37
    .line 38
    invoke-virtual {p0, p1, v0, v1, p2}, Lcom/android/billingclient/api/j;->e0(Lcom/android/billingclient/api/u;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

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
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 51
    .line 52
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 53
    .line 54
    invoke-virtual {p0, p1, v0, v1, p2}, Lcom/android/billingclient/api/j;->e0(Lcom/android/billingclient/api/u;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    iget-object v0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget-object v2, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 65
    .line 66
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    iget-object v3, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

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
    iget-object v4, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v5, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v6, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 88
    .line 89
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 90
    .line 91
    .line 92
    move-result-wide v6

    .line 93
    sget v8, Lcom/google/android/gms/internal/play_billing/zzc;->zza:I

    .line 94
    .line 95
    new-instance v8, Landroid/os/Bundle;

    .line 96
    .line 97
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-static {v8, v4, v5, v6, v7}, Lcom/google/android/gms/internal/play_billing/zzc;->zzc(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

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
    new-instance v2, Lcom/android/billingclient/api/v0;

    .line 109
    .line 110
    iget-object v3, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 111
    .line 112
    iget v4, p0, Lcom/android/billingclient/api/j;->m:I

    .line 113
    .line 114
    invoke-direct {v2, p1, v3, v4, p2}, Lcom/android/billingclient/api/v0;-><init>(Lcom/android/billingclient/api/u;Lcom/android/billingclient/api/V0;ILcom/android/billingclient/api/D0;)V

    .line 115
    .line 116
    .line 117
    const/16 v3, 0x16

    .line 118
    .line 119
    invoke-interface {v1, v3, v0, v8, v2}, Lcom/google/android/gms/internal/play_billing/zzam;->zzl(ILjava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/play_billing/zzz;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 120
    .line 121
    .line 122
    goto :goto_2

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
    sget-object v1, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 127
    .line 128
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzaF:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 129
    .line 130
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/j;->e0(Lcom/android/billingclient/api/u;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :goto_1
    sget-object v1, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 135
    .line 136
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzaF:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 137
    .line 138
    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/j;->e0(Lcom/android/billingclient/api/u;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 139
    .line 140
    .line 141
    :goto_2
    return-object p2
.end method

.method public final synthetic V0(Lcom/android/billingclient/api/d;)Ljava/lang/Void;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x7530

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/j;->t0(J)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 11
    .line 12
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->b0(Lcom/android/billingclient/api/d;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 15
    .line 16
    .line 17
    goto :goto_2

    .line 18
    :catch_0
    move-exception v0

    .line 19
    goto :goto_0

    .line 20
    :catch_1
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->y:Z

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    const-string v0, "BillingClient"

    .line 27
    .line 28
    const-string v1, "Current client doesn\'t support alternative billing only."

    .line 29
    .line 30
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object v0, Lcom/android/billingclient/api/X0;->D:Lcom/android/billingclient/api/o;

    .line 34
    .line 35
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzan:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 36
    .line 37
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->b0(Lcom/android/billingclient/api/d;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 38
    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 42
    .line 43
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 45
    .line 46
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    :try_start_2
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 50
    .line 51
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 52
    .line 53
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->b0(Lcom/android/billingclient/api/d;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    iget-object v0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v3, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 64
    .line 65
    iget-object v4, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 66
    .line 67
    iget-object v5, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 68
    .line 69
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 70
    .line 71
    .line 72
    move-result-wide v5

    .line 73
    invoke-static {v3, v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzg(Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    new-instance v4, Lcom/android/billingclient/api/z0;

    .line 78
    .line 79
    iget-object v5, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 80
    .line 81
    iget v6, p0, Lcom/android/billingclient/api/j;->m:I

    .line 82
    .line 83
    invoke-direct {v4, p1, v5, v6, v2}, Lcom/android/billingclient/api/z0;-><init>(Lcom/android/billingclient/api/d;Lcom/android/billingclient/api/V0;ILcom/android/billingclient/api/D0;)V

    .line 84
    .line 85
    .line 86
    const/16 v5, 0x15

    .line 87
    .line 88
    invoke-interface {v1, v5, v0, v3, v4}, Lcom/google/android/gms/internal/play_billing/zzam;->zzp(ILjava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/play_billing/zzah;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :catchall_0
    move-exception v1

    .line 93
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 94
    :try_start_4
    throw v1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 95
    :goto_0
    sget-object v1, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 96
    .line 97
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzaq:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 98
    .line 99
    invoke-virtual {p0, p1, v1, v3, v0}, Lcom/android/billingclient/api/j;->b0(Lcom/android/billingclient/api/d;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :goto_1
    sget-object v1, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 104
    .line 105
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzaq:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 106
    .line 107
    invoke-virtual {p0, p1, v1, v3, v0}, Lcom/android/billingclient/api/j;->b0(Lcom/android/billingclient/api/d;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 108
    .line 109
    .line 110
    :goto_2
    return-object v2
.end method

.method public final synthetic W(Lcom/android/billingclient/api/r;)Ljava/lang/Void;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x7530

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/j;->t0(J)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 11
    .line 12
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->f0(Lcom/android/billingclient/api/r;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 15
    .line 16
    .line 17
    goto :goto_2

    .line 18
    :catch_0
    move-exception v0

    .line 19
    goto :goto_0

    .line 20
    :catch_1
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->B:Z

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    const-string v0, "BillingClient"

    .line 27
    .line 28
    const-string v1, "Current client doesn\'t support launching external offer flow."

    .line 29
    .line 30
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object v0, Lcom/android/billingclient/api/X0;->A:Lcom/android/billingclient/api/o;

    .line 34
    .line 35
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzbq:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 36
    .line 37
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->f0(Lcom/android/billingclient/api/r;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 38
    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 42
    .line 43
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 45
    .line 46
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    :try_start_2
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 50
    .line 51
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 52
    .line 53
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->f0(Lcom/android/billingclient/api/r;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    iget-object v0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v3, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 64
    .line 65
    iget-object v4, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 66
    .line 67
    iget-object v5, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 68
    .line 69
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 70
    .line 71
    .line 72
    move-result-wide v5

    .line 73
    invoke-static {v3, v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzg(Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    new-instance v4, Lcom/android/billingclient/api/A0;

    .line 78
    .line 79
    iget-object v5, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 80
    .line 81
    iget v6, p0, Lcom/android/billingclient/api/j;->m:I

    .line 82
    .line 83
    invoke-direct {v4, p1, v5, v6, v2}, Lcom/android/billingclient/api/A0;-><init>(Lcom/android/billingclient/api/r;Lcom/android/billingclient/api/V0;ILcom/android/billingclient/api/D0;)V

    .line 84
    .line 85
    .line 86
    const/16 v5, 0x18

    .line 87
    .line 88
    invoke-interface {v1, v5, v0, v3, v4}, Lcom/google/android/gms/internal/play_billing/zzam;->zzq(ILjava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/play_billing/zzaj;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :catchall_0
    move-exception v1

    .line 93
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 94
    :try_start_4
    throw v1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 95
    :goto_0
    sget-object v1, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 96
    .line 97
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzaC:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 98
    .line 99
    invoke-virtual {p0, p1, v1, v3, v0}, Lcom/android/billingclient/api/j;->f0(Lcom/android/billingclient/api/r;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :goto_1
    sget-object v1, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 104
    .line 105
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzaC:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 106
    .line 107
    invoke-virtual {p0, p1, v1, v3, v0}, Lcom/android/billingclient/api/j;->f0(Lcom/android/billingclient/api/r;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 108
    .line 109
    .line 110
    :goto_2
    return-object v2
.end method

.method public final synthetic X(Lcom/android/billingclient/api/e;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Void;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 3
    .line 4
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 6
    .line 7
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    :try_start_2
    sget-object p2, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 11
    .line 12
    sget-object p3, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 13
    .line 14
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/android/billingclient/api/j;->i0(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 15
    .line 16
    .line 17
    goto :goto_2

    .line 18
    :catch_0
    move-exception p2

    .line 19
    goto :goto_0

    .line 20
    :catch_1
    move-exception p2

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object v1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v3, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v4, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v5, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 33
    .line 34
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 35
    .line 36
    .line 37
    move-result-wide v5

    .line 38
    invoke-static {v3, v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzg(Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    new-instance v4, Lcom/android/billingclient/api/w0;

    .line 43
    .line 44
    new-instance v5, Ljava/lang/ref/WeakReference;

    .line 45
    .line 46
    invoke-direct {v5, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {v4, v5, p3, v0}, Lcom/android/billingclient/api/w0;-><init>(Ljava/lang/ref/WeakReference;Landroid/os/ResultReceiver;Lcom/android/billingclient/api/D0;)V

    .line 50
    .line 51
    .line 52
    const/16 p2, 0x15

    .line 53
    .line 54
    invoke-interface {v2, p2, v1, v3, v4}, Lcom/google/android/gms/internal/play_billing/zzam;->zzm(ILjava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/play_billing/zzab;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :catchall_0
    move-exception p2

    .line 59
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 60
    :try_start_4
    throw p2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 61
    :goto_0
    sget-object p3, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 62
    .line 63
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzav:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 64
    .line 65
    invoke-virtual {p0, p1, p3, v1, p2}, Lcom/android/billingclient/api/j;->i0(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :goto_1
    sget-object p3, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 70
    .line 71
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzav:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 72
    .line 73
    invoke-virtual {p0, p1, p3, v1, p2}, Lcom/android/billingclient/api/j;->i0(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 74
    .line 75
    .line 76
    :goto_2
    return-object v0
.end method

.method public final X0(ILcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/k1;
    .locals 1
    .param p5    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const/16 p1, 0x9

    .line 2
    .line 3
    invoke-static {p5}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, p3, p1, p2, v0}, Lcom/android/billingclient/api/j;->c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "BillingClient"

    .line 11
    .line 12
    invoke-static {p1, p4, p5}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    new-instance p1, Lcom/android/billingclient/api/k1;

    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-direct {p1, p2, p3}, Lcom/android/billingclient/api/k1;-><init>(Lcom/android/billingclient/api/o;Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public final synthetic Y(Lcom/android/billingclient/api/s;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Void;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 3
    .line 4
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 6
    .line 7
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    :try_start_2
    sget-object p2, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 11
    .line 12
    sget-object p3, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 13
    .line 14
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/android/billingclient/api/j;->g0(Lcom/android/billingclient/api/s;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 15
    .line 16
    .line 17
    goto :goto_2

    .line 18
    :catch_0
    move-exception p2

    .line 19
    goto :goto_0

    .line 20
    :catch_1
    move-exception p2

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object v1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v3, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v4, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v5, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 33
    .line 34
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 35
    .line 36
    .line 37
    move-result-wide v5

    .line 38
    invoke-static {v3, v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzg(Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    new-instance v4, Lcom/android/billingclient/api/y0;

    .line 43
    .line 44
    new-instance v5, Ljava/lang/ref/WeakReference;

    .line 45
    .line 46
    invoke-direct {v5, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {v4, v5, p3, v0}, Lcom/android/billingclient/api/y0;-><init>(Ljava/lang/ref/WeakReference;Landroid/os/ResultReceiver;Lcom/android/billingclient/api/D0;)V

    .line 50
    .line 51
    .line 52
    const/16 p2, 0x16

    .line 53
    .line 54
    invoke-interface {v2, p2, v1, v3, v4}, Lcom/google/android/gms/internal/play_billing/zzam;->zzo(ILjava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/play_billing/zzaf;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :catchall_0
    move-exception p2

    .line 59
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 60
    :try_start_4
    throw p2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 61
    :goto_0
    sget-object p3, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 62
    .line 63
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzaJ:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 64
    .line 65
    invoke-virtual {p0, p1, p3, v1, p2}, Lcom/android/billingclient/api/j;->g0(Lcom/android/billingclient/api/s;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :goto_1
    sget-object p3, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 70
    .line 71
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzaJ:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 72
    .line 73
    invoke-virtual {p0, p1, p3, v1, p2}, Lcom/android/billingclient/api/j;->g0(Lcom/android/billingclient/api/s;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 74
    .line 75
    .line 76
    :goto_2
    return-object v0
.end method

.method public final Y0(Ljava/lang/String;ZI)Lcom/android/billingclient/api/k1;
    .locals 17

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const-string v1, "Querying owned items, item type: "

    .line 5
    .line 6
    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const-string v3, "BillingClient"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v3, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-boolean v2, v7, Lcom/android/billingclient/api/j;->p:Z

    .line 25
    .line 26
    iget-boolean v3, v7, Lcom/android/billingclient/api/j;->w:Z

    .line 27
    .line 28
    iget-object v4, v7, Lcom/android/billingclient/api/j;->D:Lcom/android/billingclient/api/z;

    .line 29
    .line 30
    invoke-virtual {v4}, Lcom/android/billingclient/api/z;->a()Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    iget-object v5, v7, Lcom/android/billingclient/api/j;->D:Lcom/android/billingclient/api/z;

    .line 35
    .line 36
    invoke-virtual {v5}, Lcom/android/billingclient/api/z;->b()Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    iget-object v6, v7, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 41
    .line 42
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 43
    .line 44
    .line 45
    move-result-wide v8

    .line 46
    new-instance v6, Landroid/os/Bundle;

    .line 47
    .line 48
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 49
    .line 50
    .line 51
    iget-object v10, v7, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v11, v7, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v6, v10, v11, v8, v9}, Lcom/google/android/gms/internal/play_billing/zzc;->zzc(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 56
    .line 57
    .line 58
    const/4 v8, 0x1

    .line 59
    if-eqz v2, :cond_0

    .line 60
    .line 61
    if-eqz v4, :cond_0

    .line 62
    .line 63
    const-string v2, "enablePendingPurchases"

    .line 64
    .line 65
    invoke-virtual {v6, v2, v8}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    :cond_0
    const/4 v2, 0x0

    .line 69
    if-eqz v3, :cond_1

    .line 70
    .line 71
    if-eqz v5, :cond_1

    .line 72
    .line 73
    const-string v3, "enablePendingPurchaseForSubscriptions"

    .line 74
    .line 75
    invoke-virtual {v6, v3, v8}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    :cond_1
    move-object v14, v2

    .line 79
    :goto_0
    :try_start_0
    iget-object v2, v7, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 80
    .line 81
    monitor-enter v2
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    :try_start_1
    iget-object v10, v7, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 83
    .line 84
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    if-nez v10, :cond_2

    .line 86
    .line 87
    :try_start_2
    sget-object v3, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 88
    .line 89
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 90
    .line 91
    const-string v5, "Service has been reset to null"

    .line 92
    .line 93
    const/4 v6, 0x0

    .line 94
    const/16 v2, 0x9

    .line 95
    .line 96
    move-object/from16 v1, p0

    .line 97
    .line 98
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/j;->X0(ILcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/k1;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    return-object v0

    .line 103
    :catch_0
    move-exception v0

    .line 104
    move-object v6, v0

    .line 105
    goto/16 :goto_7

    .line 106
    .line 107
    :catch_1
    move-exception v0

    .line 108
    move-object v6, v0

    .line 109
    goto/16 :goto_8

    .line 110
    .line 111
    :cond_2
    iget-boolean v2, v7, Lcom/android/billingclient/api/j;->p:Z

    .line 112
    .line 113
    if-nez v2, :cond_3

    .line 114
    .line 115
    iget-object v2, v7, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 116
    .line 117
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    const/4 v4, 0x3

    .line 122
    move-object/from16 v5, p1

    .line 123
    .line 124
    invoke-interface {v10, v4, v2, v5, v14}, Lcom/google/android/gms/internal/play_billing/zzam;->zzh(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    goto :goto_2

    .line 129
    :cond_3
    move-object/from16 v5, p1

    .line 130
    .line 131
    iget-boolean v2, v7, Lcom/android/billingclient/api/j;->C:Z

    .line 132
    .line 133
    if-eqz v2, :cond_4

    .line 134
    .line 135
    const/16 v2, 0x1a

    .line 136
    .line 137
    const/16 v11, 0x1a

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    iget-boolean v2, v7, Lcom/android/billingclient/api/j;->B:Z

    .line 141
    .line 142
    if-eqz v2, :cond_5

    .line 143
    .line 144
    const/16 v2, 0x18

    .line 145
    .line 146
    const/16 v11, 0x18

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_5
    iget-boolean v2, v7, Lcom/android/billingclient/api/j;->w:Z

    .line 150
    .line 151
    if-eqz v2, :cond_6

    .line 152
    .line 153
    const/16 v2, 0x13

    .line 154
    .line 155
    const/16 v11, 0x13

    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_6
    const/16 v11, 0x9

    .line 159
    .line 160
    :goto_1
    iget-object v2, v7, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 161
    .line 162
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v12

    .line 166
    move-object/from16 v13, p1

    .line 167
    .line 168
    move-object v15, v6

    .line 169
    invoke-interface/range {v10 .. v15}, Lcom/google/android/gms/internal/play_billing/zzam;->zzi(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 170
    .line 171
    .line 172
    move-result-object v2
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 173
    :goto_2
    sget-object v4, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 174
    .line 175
    const-string v9, "getPurchase()"

    .line 176
    .line 177
    const-string v10, "BillingClient"

    .line 178
    .line 179
    if-nez v2, :cond_7

    .line 180
    .line 181
    new-array v11, v8, [Ljava/lang/Object;

    .line 182
    .line 183
    aput-object v9, v11, v0

    .line 184
    .line 185
    const-string v9, "%s got null owned items list"

    .line 186
    .line 187
    invoke-static {v9, v11}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v9

    .line 191
    invoke-static {v10, v9}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    sget-object v9, Lcom/google/android/gms/internal/play_billing/zzie;->zzab:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 195
    .line 196
    :goto_3
    move-object v12, v4

    .line 197
    goto/16 :goto_5

    .line 198
    .line 199
    :cond_7
    invoke-static {v2, v10}, Lcom/google/android/gms/internal/play_billing/zzc;->zzb(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 200
    .line 201
    .line 202
    move-result v11

    .line 203
    invoke-static {v2, v10}, Lcom/google/android/gms/internal/play_billing/zzc;->zzj(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v12

    .line 207
    invoke-static {}, Lcom/android/billingclient/api/o;->d()Lcom/android/billingclient/api/o$a;

    .line 208
    .line 209
    .line 210
    move-result-object v13

    .line 211
    invoke-virtual {v13, v11}, Lcom/android/billingclient/api/o$a;->d(I)Lcom/android/billingclient/api/o$a;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v13, v12}, Lcom/android/billingclient/api/o$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/o$a;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v13}, Lcom/android/billingclient/api/o$a;->a()Lcom/android/billingclient/api/o;

    .line 218
    .line 219
    .line 220
    move-result-object v12

    .line 221
    if-eqz v11, :cond_8

    .line 222
    .line 223
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 224
    .line 225
    .line 226
    move-result-object v11

    .line 227
    const/4 v13, 0x2

    .line 228
    new-array v13, v13, [Ljava/lang/Object;

    .line 229
    .line 230
    aput-object v9, v13, v0

    .line 231
    .line 232
    aput-object v11, v13, v8

    .line 233
    .line 234
    const-string v9, "%s failed. Response code: %s"

    .line 235
    .line 236
    invoke-static {v9, v13}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    invoke-static {v10, v9}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    sget-object v9, Lcom/google/android/gms/internal/play_billing/zzie;->zzw:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 244
    .line 245
    goto/16 :goto_5

    .line 246
    .line 247
    :cond_8
    const-string v11, "INAPP_PURCHASE_ITEM_LIST"

    .line 248
    .line 249
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 250
    .line 251
    .line 252
    move-result v11

    .line 253
    if-eqz v11, :cond_d

    .line 254
    .line 255
    const-string v11, "INAPP_PURCHASE_DATA_LIST"

    .line 256
    .line 257
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 258
    .line 259
    .line 260
    move-result v11

    .line 261
    if-eqz v11, :cond_d

    .line 262
    .line 263
    const-string v11, "INAPP_DATA_SIGNATURE_LIST"

    .line 264
    .line 265
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 266
    .line 267
    .line 268
    move-result v11

    .line 269
    if-nez v11, :cond_9

    .line 270
    .line 271
    goto :goto_4

    .line 272
    :cond_9
    const-string v11, "INAPP_PURCHASE_ITEM_LIST"

    .line 273
    .line 274
    invoke-virtual {v2, v11}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 275
    .line 276
    .line 277
    move-result-object v11

    .line 278
    const-string v12, "INAPP_PURCHASE_DATA_LIST"

    .line 279
    .line 280
    invoke-virtual {v2, v12}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 281
    .line 282
    .line 283
    move-result-object v12

    .line 284
    const-string v13, "INAPP_DATA_SIGNATURE_LIST"

    .line 285
    .line 286
    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 287
    .line 288
    .line 289
    move-result-object v13

    .line 290
    if-nez v11, :cond_a

    .line 291
    .line 292
    new-array v11, v8, [Ljava/lang/Object;

    .line 293
    .line 294
    aput-object v9, v11, v0

    .line 295
    .line 296
    const-string v9, "Bundle returned from %s contains null SKUs list."

    .line 297
    .line 298
    invoke-static {v9, v11}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v9

    .line 302
    invoke-static {v10, v9}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    sget-object v9, Lcom/google/android/gms/internal/play_billing/zzie;->zzad:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 306
    .line 307
    goto :goto_3

    .line 308
    :cond_a
    if-nez v12, :cond_b

    .line 309
    .line 310
    new-array v11, v8, [Ljava/lang/Object;

    .line 311
    .line 312
    aput-object v9, v11, v0

    .line 313
    .line 314
    const-string v9, "Bundle returned from %s contains null purchases list."

    .line 315
    .line 316
    invoke-static {v9, v11}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v9

    .line 320
    invoke-static {v10, v9}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    sget-object v9, Lcom/google/android/gms/internal/play_billing/zzie;->zzae:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 324
    .line 325
    goto/16 :goto_3

    .line 326
    .line 327
    :cond_b
    if-nez v13, :cond_c

    .line 328
    .line 329
    new-array v11, v8, [Ljava/lang/Object;

    .line 330
    .line 331
    aput-object v9, v11, v0

    .line 332
    .line 333
    const-string v9, "Bundle returned from %s contains null signatures list."

    .line 334
    .line 335
    invoke-static {v9, v11}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v9

    .line 339
    invoke-static {v10, v9}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    sget-object v9, Lcom/google/android/gms/internal/play_billing/zzie;->zzaf:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 343
    .line 344
    goto/16 :goto_3

    .line 345
    .line 346
    :cond_c
    sget-object v9, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 347
    .line 348
    sget-object v10, Lcom/google/android/gms/internal/play_billing/zzie;->zza:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 349
    .line 350
    move-object v12, v9

    .line 351
    move-object v9, v10

    .line 352
    goto :goto_5

    .line 353
    :cond_d
    :goto_4
    new-array v11, v8, [Ljava/lang/Object;

    .line 354
    .line 355
    aput-object v9, v11, v0

    .line 356
    .line 357
    const-string v9, "Bundle returned from %s doesn\'t contain required fields."

    .line 358
    .line 359
    invoke-static {v9, v11}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v9

    .line 363
    invoke-static {v10, v9}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    sget-object v9, Lcom/google/android/gms/internal/play_billing/zzie;->zzac:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 367
    .line 368
    goto/16 :goto_3

    .line 369
    .line 370
    :goto_5
    sget-object v10, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 371
    .line 372
    if-eq v12, v10, :cond_e

    .line 373
    .line 374
    const-string v5, "Purchase bundle invalid"

    .line 375
    .line 376
    const/4 v6, 0x0

    .line 377
    const/16 v2, 0x9

    .line 378
    .line 379
    move-object/from16 v1, p0

    .line 380
    .line 381
    move-object v3, v12

    .line 382
    move-object v4, v9

    .line 383
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/j;->X0(ILcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/k1;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    return-object v0

    .line 388
    :cond_e
    const-string v9, "INAPP_PURCHASE_ITEM_LIST"

    .line 389
    .line 390
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 391
    .line 392
    .line 393
    move-result-object v9

    .line 394
    const-string v10, "INAPP_PURCHASE_DATA_LIST"

    .line 395
    .line 396
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 397
    .line 398
    .line 399
    move-result-object v10

    .line 400
    const-string v11, "INAPP_DATA_SIGNATURE_LIST"

    .line 401
    .line 402
    invoke-virtual {v2, v11}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 403
    .line 404
    .line 405
    move-result-object v11

    .line 406
    const/4 v12, 0x0

    .line 407
    const/4 v13, 0x0

    .line 408
    :goto_6
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 409
    .line 410
    .line 411
    move-result v14

    .line 412
    if-ge v12, v14, :cond_10

    .line 413
    .line 414
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v14

    .line 418
    check-cast v14, Ljava/lang/String;

    .line 419
    .line 420
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v15

    .line 424
    check-cast v15, Ljava/lang/String;

    .line 425
    .line 426
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v16

    .line 430
    check-cast v16, Ljava/lang/String;

    .line 431
    .line 432
    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    const-string v3, "Sku is owned: "

    .line 437
    .line 438
    const-string v8, "BillingClient"

    .line 439
    .line 440
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    invoke-static {v8, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    :try_start_3
    new-instance v0, Lcom/android/billingclient/api/Purchase;

    .line 448
    .line 449
    invoke-direct {v0, v14, v15}, Lcom/android/billingclient/api/Purchase;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 450
    .line 451
    .line 452
    invoke-virtual {v0}, Lcom/android/billingclient/api/Purchase;->j()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v3

    .line 456
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 457
    .line 458
    .line 459
    move-result v3

    .line 460
    if-eqz v3, :cond_f

    .line 461
    .line 462
    const-string v3, "BillingClient"

    .line 463
    .line 464
    const-string v8, "BUG: empty/null token!"

    .line 465
    .line 466
    invoke-static {v3, v8}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 467
    .line 468
    .line 469
    const/4 v13, 0x1

    .line 470
    :cond_f
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 471
    .line 472
    .line 473
    const/4 v0, 0x1

    .line 474
    add-int/2addr v12, v0

    .line 475
    const/4 v0, 0x0

    .line 476
    const/4 v8, 0x1

    .line 477
    goto :goto_6

    .line 478
    :catch_2
    move-exception v0

    .line 479
    move-object v6, v0

    .line 480
    sget-object v3, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 481
    .line 482
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzie;->zzY:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 483
    .line 484
    const-string v5, "Got an exception trying to decode the purchase!"

    .line 485
    .line 486
    const/16 v2, 0x9

    .line 487
    .line 488
    move-object/from16 v1, p0

    .line 489
    .line 490
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/j;->X0(ILcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/k1;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    return-object v0

    .line 495
    :cond_10
    const/4 v0, 0x1

    .line 496
    if-eqz v13, :cond_11

    .line 497
    .line 498
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzz:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 499
    .line 500
    const/16 v8, 0x9

    .line 501
    .line 502
    invoke-virtual {v7, v3, v8, v4}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 503
    .line 504
    .line 505
    :cond_11
    const-string v3, "INAPP_CONTINUATION_TOKEN"

    .line 506
    .line 507
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v14

    .line 511
    invoke-static {v14}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v2

    .line 515
    const-string v3, "Continuation token: "

    .line 516
    .line 517
    const-string v4, "BillingClient"

    .line 518
    .line 519
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v2

    .line 523
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 524
    .line 525
    .line 526
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 527
    .line 528
    .line 529
    move-result v2

    .line 530
    if-eqz v2, :cond_12

    .line 531
    .line 532
    new-instance v0, Lcom/android/billingclient/api/k1;

    .line 533
    .line 534
    sget-object v2, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 535
    .line 536
    invoke-direct {v0, v2, v1}, Lcom/android/billingclient/api/k1;-><init>(Lcom/android/billingclient/api/o;Ljava/util/List;)V

    .line 537
    .line 538
    .line 539
    return-object v0

    .line 540
    :cond_12
    const/4 v0, 0x0

    .line 541
    const/4 v8, 0x1

    .line 542
    goto/16 :goto_0

    .line 543
    .line 544
    :catchall_0
    move-exception v0

    .line 545
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 546
    :try_start_5
    throw v0
    :try_end_5
    .catch Landroid/os/DeadObjectException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 547
    :goto_7
    sget-object v3, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 548
    .line 549
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzie;->zzZ:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 550
    .line 551
    const-string v5, "Got exception trying to get purchases try to reconnect"

    .line 552
    .line 553
    const/16 v2, 0x9

    .line 554
    .line 555
    move-object/from16 v1, p0

    .line 556
    .line 557
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/j;->X0(ILcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/k1;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    return-object v0

    .line 562
    :goto_8
    sget-object v3, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 563
    .line 564
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzie;->zzZ:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 565
    .line 566
    const-string v5, "Got exception trying to get purchases try to reconnect"

    .line 567
    .line 568
    const/16 v2, 0x9

    .line 569
    .line 570
    move-object/from16 v1, p0

    .line 571
    .line 572
    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/j;->X0(ILcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/k1;

    .line 573
    .line 574
    .line 575
    move-result-object v0

    .line 576
    return-object v0
.end method

.method public final Z(Lcom/android/billingclient/api/p;Lcom/android/billingclient/api/q;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Lcom/android/billingclient/api/p;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    const-string v0, "BillingClient"

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "Consuming purchase with token: "

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 28
    .line 29
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 31
    .line 32
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    :try_start_2
    sget-object v3, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 36
    .line 37
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 38
    .line 39
    const-string v5, "Service has been reset to null."

    .line 40
    .line 41
    const/4 v6, 0x0

    .line 42
    move-object v0, p0

    .line 43
    move-object v1, p2

    .line 44
    move-object v2, p1

    .line 45
    invoke-virtual/range {v0 .. v6}, Lcom/android/billingclient/api/j;->c0(Lcom/android/billingclient/api/q;Ljava/lang/String;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catch_0
    move-exception v0

    .line 50
    move-object v6, v0

    .line 51
    goto/16 :goto_1

    .line 52
    .line 53
    :catch_1
    move-exception v0

    .line 54
    move-object v6, v0

    .line 55
    goto/16 :goto_2

    .line 56
    .line 57
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->p:Z

    .line 58
    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    iget-object v0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iget-boolean v2, p0, Lcom/android/billingclient/api/j;->p:Z

    .line 68
    .line 69
    iget-object v3, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v4, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v5, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 74
    .line 75
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 76
    .line 77
    .line 78
    move-result-wide v5

    .line 79
    new-instance v7, Landroid/os/Bundle;

    .line 80
    .line 81
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 82
    .line 83
    .line 84
    if-eqz v2, :cond_1

    .line 85
    .line 86
    invoke-static {v7, v3, v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzc(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 87
    .line 88
    .line 89
    :cond_1
    const/16 v2, 0x9

    .line 90
    .line 91
    invoke-interface {v1, v2, v0, p1, v7}, Lcom/google/android/gms/internal/play_billing/zzam;->zze(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const-string v1, "RESPONSE_CODE"

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    const-string v2, "BillingClient"

    .line 102
    .line 103
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzj(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    goto :goto_0

    .line 108
    :cond_2
    iget-object v0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 109
    .line 110
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    const/4 v2, 0x3

    .line 115
    invoke-interface {v1, v2, v0, p1}, Lcom/google/android/gms/internal/play_billing/zzam;->zza(ILjava/lang/String;Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    const-string v0, ""

    .line 120
    .line 121
    :goto_0
    invoke-static {v1, v0}, Lcom/android/billingclient/api/X0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/o;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    if-nez v1, :cond_3

    .line 126
    .line 127
    const-string v0, "BillingClient"

    .line 128
    .line 129
    const-string v1, "Successfully consumed purchase."

    .line 130
    .line 131
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {p2, v3, p1}, Lcom/android/billingclient/api/q;->onConsumeResponse(Lcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_3
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzie;->zzw:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 139
    .line 140
    new-instance v0, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 143
    .line 144
    .line 145
    const-string v2, "Error consuming purchase with token. Response code: "

    .line 146
    .line 147
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    const/4 v6, 0x0

    .line 158
    move-object v0, p0

    .line 159
    move-object v1, p2

    .line 160
    move-object v2, p1

    .line 161
    invoke-virtual/range {v0 .. v6}, Lcom/android/billingclient/api/j;->c0(Lcom/android/billingclient/api/q;Ljava/lang/String;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :catchall_0
    move-exception v1

    .line 166
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 167
    :try_start_4
    throw v1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 168
    :goto_1
    sget-object v3, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 169
    .line 170
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzie;->zzC:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 171
    .line 172
    const-string v5, "Error consuming purchase!"

    .line 173
    .line 174
    move-object v0, p0

    .line 175
    move-object v1, p2

    .line 176
    move-object v2, p1

    .line 177
    invoke-virtual/range {v0 .. v6}, Lcom/android/billingclient/api/j;->c0(Lcom/android/billingclient/api/q;Ljava/lang/String;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :goto_2
    sget-object v3, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 182
    .line 183
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzie;->zzC:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 184
    .line 185
    const-string v5, "Error consuming purchase!"

    .line 186
    .line 187
    move-object v0, p0

    .line 188
    move-object v1, p2

    .line 189
    move-object v2, p1

    .line 190
    invoke-virtual/range {v0 .. v6}, Lcom/android/billingclient/api/j;->c0(Lcom/android/billingclient/api/q;Ljava/lang/String;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 191
    .line 192
    .line 193
    return-void
.end method

.method public final Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/android/billingclient/api/o;->c()I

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
    sget v0, Lcom/android/billingclient/api/U0;->a:I

    .line 14
    .line 15
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzhx;->zzc()Lcom/google/android/gms/internal/play_billing/zzhv;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzig;->zzc()Lcom/google/android/gms/internal/play_billing/zzic;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {p1}, Lcom/android/billingclient/api/o;->c()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    invoke-virtual {v5, v6}, Lcom/google/android/gms/internal/play_billing/zzic;->zzo(I)Lcom/google/android/gms/internal/play_billing/zzic;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/android/billingclient/api/o;->a()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v5, p1}, Lcom/google/android/gms/internal/play_billing/zzic;->zzl(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzic;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v5, p2}, Lcom/google/android/gms/internal/play_billing/zzic;->zzn(Lcom/google/android/gms/internal/play_billing/zzie;)Lcom/google/android/gms/internal/play_billing/zzic;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v5}, Lcom/google/android/gms/internal/play_billing/zzhv;->zzl(Lcom/google/android/gms/internal/play_billing/zzic;)Lcom/google/android/gms/internal/play_billing/zzhv;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v4}, Lcom/google/android/gms/internal/play_billing/zzhv;->zzp(I)Lcom/google/android/gms/internal/play_billing/zzhv;

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zziz;->zzc()Lcom/google/android/gms/internal/play_billing/zziw;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1, p3}, Lcom/google/android/gms/internal/play_billing/zziw;->zza(I)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zziz;

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/zzhv;->zzm(Lcom/google/android/gms/internal/play_billing/zziz;)Lcom/google/android/gms/internal/play_billing/zzhv;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zzhx;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    move-object v1, p1

    .line 69
    goto :goto_0

    .line 70
    :catch_0
    move-exception p1

    .line 71
    invoke-static {v3, v2, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :goto_0
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/j;->k0(Lcom/google/android/gms/internal/play_billing/zzhx;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_0
    sget p1, Lcom/android/billingclient/api/U0;->a:I

    .line 79
    .line 80
    :try_start_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzib;->zzc()Lcom/google/android/gms/internal/play_billing/zzhz;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1, v4}, Lcom/google/android/gms/internal/play_billing/zzhz;->zzo(I)Lcom/google/android/gms/internal/play_billing/zzhz;

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zziz;->zzc()Lcom/google/android/gms/internal/play_billing/zziw;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/play_billing/zziw;->zza(I)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    check-cast p2, Lcom/google/android/gms/internal/play_billing/zziz;

    .line 99
    .line 100
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/play_billing/zzhz;->zzl(Lcom/google/android/gms/internal/play_billing/zziz;)Lcom/google/android/gms/internal/play_billing/zzhz;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zzib;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 108
    .line 109
    move-object v1, p1

    .line 110
    goto :goto_1

    .line 111
    :catch_1
    move-exception p1

    .line 112
    invoke-static {v3, v2, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    :goto_1
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/j;->m0(Lcom/google/android/gms/internal/play_billing/zzib;)V

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public a(Lcom/android/billingclient/api/b;Lcom/android/billingclient/api/c;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/android/billingclient/api/P;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/android/billingclient/api/P;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/c;Lcom/android/billingclient/api/b;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/Q;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Lcom/android/billingclient/api/Q;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/c;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->J0()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    invoke-virtual {p0, v0, v1, p1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p2, p1}, Lcom/android/billingclient/api/c;->b(Lcom/android/billingclient/api/o;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public final a0(Lcom/android/billingclient/api/c;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V
    .locals 2
    .param p4    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Error in acknowledge purchase!"

    .line 4
    .line 5
    invoke-static {v0, v1, p4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x3

    .line 9
    invoke-static {p4}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p4

    .line 13
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/j;->c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/c;->b(Lcom/android/billingclient/api/o;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V
    .locals 2

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/U0;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzil;->zza:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p1, p2, p3, v1, v0}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->k0(Lcom/google/android/gms/internal/play_billing/zzhx;)V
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
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public b(Lcom/android/billingclient/api/p;Lcom/android/billingclient/api/q;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/android/billingclient/api/a0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/android/billingclient/api/a0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/q;Lcom/android/billingclient/api/p;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/c0;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2, p1}, Lcom/android/billingclient/api/c0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/q;Lcom/android/billingclient/api/p;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->J0()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    invoke-virtual {p0, v1, v2, v0}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/android/billingclient/api/p;->a()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p2, v0, p1}, Lcom/android/billingclient/api/q;->onConsumeResponse(Lcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public final b0(Lcom/android/billingclient/api/d;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V
    .locals 1
    .param p4    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/j;->c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/d;->a(Lcom/android/billingclient/api/o;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final b1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;J)V
    .locals 4

    .line 1
    const-string p2, "Unable to log."

    .line 2
    .line 3
    const-string v0, "BillingClient"

    .line 4
    .line 5
    :try_start_0
    sget v1, Lcom/android/billingclient/api/U0;->a:I

    .line 6
    .line 7
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzil;->zza:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {p1, v2, p3, v3, v1}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    :try_start_1
    iget-object p3, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 16
    .line 17
    iget v1, p0, Lcom/android/billingclient/api/j;->m:I

    .line 18
    .line 19
    invoke-interface {p3, p1, v1, p4, p5}, Lcom/android/billingclient/api/V0;->d(Lcom/google/android/gms/internal/play_billing/zzhx;IJ)V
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
    invoke-static {v0, p2, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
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
    invoke-static {v0, p2, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public c(Lcom/android/billingclient/api/u;)V
    .locals 7
    .annotation build Lcom/android/billingclient/api/v1;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/g0;

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v6}, Lcom/android/billingclient/api/g0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/u;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v3, Lcom/android/billingclient/api/h0;

    .line 8
    .line 9
    invoke-direct {v3, p0, p1}, Lcom/android/billingclient/api/h0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/u;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->J0()Landroid/os/Handler;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    const-wide/16 v1, 0x7530

    .line 21
    .line 22
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 33
    .line 34
    invoke-virtual {p0, p1, v0, v1, v6}, Lcom/android/billingclient/api/j;->e0(Lcom/android/billingclient/api/u;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final c0(Lcom/android/billingclient/api/q;Ljava/lang/String;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1
    .param p6    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0, p5, p6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    const/4 p5, 0x4

    .line 7
    invoke-static {p6}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p6

    .line 11
    invoke-virtual {p0, p4, p5, p3, p6}, Lcom/android/billingclient/api/j;->c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, p3, p2}, Lcom/android/billingclient/api/q;->onConsumeResponse(Lcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V
    .locals 1
    .param p4    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/U0;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzil;->zza:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 4
    .line 5
    invoke-static {p1, p2, p3, p4, v0}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->k0(Lcom/google/android/gms/internal/play_billing/zzhx;)V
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
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public createAlternativeBillingOnlyReportingDetailsAsync(Lcom/android/billingclient/api/g;)V
    .locals 6
    .annotation build Lcom/android/billingclient/api/t1;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/V;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/V;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/g;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/W;

    .line 7
    .line 8
    invoke-direct {v3, p0, p1}, Lcom/android/billingclient/api/W;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/g;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->J0()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->d0(Lcom/android/billingclient/api/g;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public d()V
    .locals 6

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/j;->f1(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/j;->f:Lcom/android/billingclient/api/I1;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/android/billingclient/api/j;->f:Lcom/android/billingclient/api/I1;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/android/billingclient/api/I1;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    :try_start_1
    const-string v2, "BillingClient"

    .line 21
    .line 22
    const-string v3, "There was an exception while shutting down broadcast manager while ending connection!"

    .line 23
    .line 24
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 25
    .line 26
    .line 27
    :cond_0
    :goto_0
    :try_start_2
    const-string v1, "BillingClient"

    .line 28
    .line 29
    const-string v2, "Unbinding from service."

    .line 30
    .line 31
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->r0()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :catchall_1
    move-exception v1

    .line 39
    :try_start_3
    const-string v2, "BillingClient"

    .line 40
    .line 41
    const-string v3, "There was an exception while unbinding from the service while ending connection!"

    .line 42
    .line 43
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 44
    .line 45
    .line 46
    :goto_1
    const/4 v1, 0x0

    .line 47
    const/4 v2, 0x3

    .line 48
    :try_start_4
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->p0()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 49
    .line 50
    .line 51
    :try_start_5
    invoke-virtual {p0, v2}, Lcom/android/billingclient/api/j;->o0(I)V

    .line 52
    .line 53
    .line 54
    :goto_2
    iput-object v1, p0, Lcom/android/billingclient/api/j;->G:Lcom/android/billingclient/api/k;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :catchall_2
    move-exception v1

    .line 58
    goto :goto_4

    .line 59
    :catchall_3
    move-exception v3

    .line 60
    :try_start_6
    const-string v4, "BillingClient"

    .line 61
    .line 62
    const-string v5, "There was an exception while shutting down the executor service while ending connection!"

    .line 63
    .line 64
    invoke-static {v4, v5, v3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 65
    .line 66
    .line 67
    :try_start_7
    invoke-virtual {p0, v2}, Lcom/android/billingclient/api/j;->o0(I)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :goto_3
    monitor-exit v0

    .line 72
    return-void

    .line 73
    :catchall_4
    move-exception v3

    .line 74
    invoke-virtual {p0, v2}, Lcom/android/billingclient/api/j;->o0(I)V

    .line 75
    .line 76
    .line 77
    iput-object v1, p0, Lcom/android/billingclient/api/j;->G:Lcom/android/billingclient/api/k;

    .line 78
    .line 79
    throw v3

    .line 80
    :goto_4
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 81
    throw v1
.end method

.method public final d0(Lcom/android/billingclient/api/g;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V
    .locals 1
    .param p4    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/j;->c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    invoke-interface {p1, p2, p3}, Lcom/android/billingclient/api/g;->a(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/f;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final d1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;JZ)V
    .locals 2

    .line 1
    :try_start_0
    sget p2, Lcom/android/billingclient/api/U0;->a:I

    .line 2
    .line 3
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzil;->zza:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {p1, v0, p3, v1, p2}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1, p4, p5, p6}, Lcom/android/billingclient/api/j;->l0(Lcom/google/android/gms/internal/play_billing/zzhx;JZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    const-string p2, "BillingClient"

    .line 17
    .line 18
    const-string p3, "Unable to log."

    .line 19
    .line 20
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public e(Lcom/android/billingclient/api/v;Lcom/android/billingclient/api/m;)V
    .locals 6
    .annotation build Lcom/android/billingclient/api/w1;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/T;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/android/billingclient/api/T;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/m;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/U;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Lcom/android/billingclient/api/U;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/m;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->J0()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 32
    .line 33
    const/16 v1, 0xd

    .line 34
    .line 35
    invoke-virtual {p0, v0, v1, p1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-interface {p2, p1, v0}, Lcom/android/billingclient/api/m;->a(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/l;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final e0(Lcom/android/billingclient/api/u;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V
    .locals 1
    .param p4    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/j;->c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    invoke-interface {p1, p2, p3}, Lcom/android/billingclient/api/u;->a(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/t;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final e1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;JZ)V
    .locals 1
    .param p4    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    :try_start_0
    sget p2, Lcom/android/billingclient/api/U0;->a:I

    .line 2
    .line 3
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzil;->zza:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    invoke-static {p1, v0, p3, p4, p2}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p5, p6, p7}, Lcom/android/billingclient/api/j;->l0(Lcom/google/android/gms/internal/play_billing/zzhx;JZ)V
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
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final f()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/android/billingclient/api/j;->b:I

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

.method public final f0(Lcom/android/billingclient/api/r;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V
    .locals 1
    .param p4    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const/16 v0, 0x17

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/j;->c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/r;->a(Lcom/android/billingclient/api/o;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final f1(I)V
    .locals 2

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/U0;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzil;->zza:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/android/billingclient/api/U0;->c(ILcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzib;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->m0(Lcom/google/android/gms/internal/play_billing/zzib;)V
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
    const-string v0, "BillingClient"

    .line 15
    .line 16
    const-string v1, "Unable to log."

    .line 17
    .line 18
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public g(Lcom/android/billingclient/api/r;)V
    .locals 6
    .annotation build Lcom/android/billingclient/api/v1;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/k0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/k0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/r;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/L1;

    .line 7
    .line 8
    invoke-direct {v3, p0, p1}, Lcom/android/billingclient/api/L1;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/r;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->J0()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->f0(Lcom/android/billingclient/api/r;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final g0(Lcom/android/billingclient/api/s;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V
    .locals 1
    .param p4    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/j;->c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/s;->a(Lcom/android/billingclient/api/o;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final h(Ljava/lang/String;)Lcom/android/billingclient/api/o;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-wide/16 v2, 0xbb8

    .line 6
    .line 7
    invoke-virtual {v0, v2, v3}, Lcom/android/billingclient/api/j;->s0(J)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x5

    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    sget-object v1, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 15
    .line 16
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/android/billingclient/api/o;->c()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v2, v3, v1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v0, v3}, Lcom/android/billingclient/api/j;->f1(I)V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-object v1

    .line 32
    :cond_1
    sget v2, Lcom/android/billingclient/api/X0;->G:I

    .line 33
    .line 34
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/4 v4, 0x1

    .line 39
    const/4 v5, 0x4

    .line 40
    const/4 v7, 0x6

    .line 41
    const/4 v8, 0x7

    .line 42
    const/16 v9, 0x8

    .line 43
    .line 44
    const/16 v10, 0x9

    .line 45
    .line 46
    const/16 v11, 0xa

    .line 47
    .line 48
    const/16 v12, 0xb

    .line 49
    .line 50
    const/16 v13, 0xc

    .line 51
    .line 52
    const/16 v14, 0xd

    .line 53
    .line 54
    const/16 v15, 0xe

    .line 55
    .line 56
    const/4 v6, 0x2

    .line 57
    sparse-switch v2, :sswitch_data_0

    .line 58
    .line 59
    .line 60
    goto/16 :goto_1

    .line 61
    .line 62
    :sswitch_0
    const-string v2, "subscriptions"

    .line 63
    .line 64
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_2

    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    goto/16 :goto_2

    .line 72
    .line 73
    :sswitch_1
    const-string v2, "priceChangeConfirmation"

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_2

    .line 80
    .line 81
    const/4 v2, 0x2

    .line 82
    goto/16 :goto_2

    .line 83
    .line 84
    :sswitch_2
    const-string v2, "nnn"

    .line 85
    .line 86
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_2

    .line 91
    .line 92
    const/16 v2, 0x10

    .line 93
    .line 94
    goto/16 :goto_2

    .line 95
    .line 96
    :sswitch_3
    const-string v2, "mmm"

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_2

    .line 103
    .line 104
    const/16 v2, 0xf

    .line 105
    .line 106
    goto/16 :goto_2

    .line 107
    .line 108
    :sswitch_4
    const-string v2, "lll"

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_2

    .line 115
    .line 116
    const/16 v2, 0xe

    .line 117
    .line 118
    goto/16 :goto_2

    .line 119
    .line 120
    :sswitch_5
    const-string v2, "kkk"

    .line 121
    .line 122
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-eqz v2, :cond_2

    .line 127
    .line 128
    const/16 v2, 0xd

    .line 129
    .line 130
    goto/16 :goto_2

    .line 131
    .line 132
    :sswitch_6
    const-string v2, "jjj"

    .line 133
    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-eqz v2, :cond_2

    .line 139
    .line 140
    const/16 v2, 0xc

    .line 141
    .line 142
    goto/16 :goto_2

    .line 143
    .line 144
    :sswitch_7
    const-string v2, "iii"

    .line 145
    .line 146
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    if-eqz v2, :cond_2

    .line 151
    .line 152
    const/16 v2, 0xb

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :sswitch_8
    const-string v2, "hhh"

    .line 156
    .line 157
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_2

    .line 162
    .line 163
    const/16 v2, 0xa

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :sswitch_9
    const-string v2, "ggg"

    .line 167
    .line 168
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-eqz v2, :cond_2

    .line 173
    .line 174
    const/16 v2, 0x9

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :sswitch_a
    const-string v2, "fff"

    .line 178
    .line 179
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-eqz v2, :cond_2

    .line 184
    .line 185
    const/16 v2, 0x8

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :sswitch_b
    const-string v2, "eee"

    .line 189
    .line 190
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    if-eqz v2, :cond_2

    .line 195
    .line 196
    const/4 v2, 0x7

    .line 197
    goto :goto_2

    .line 198
    :sswitch_c
    const-string v2, "ddd"

    .line 199
    .line 200
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    if-eqz v2, :cond_2

    .line 205
    .line 206
    const/4 v2, 0x5

    .line 207
    goto :goto_2

    .line 208
    :sswitch_d
    const-string v2, "ccc"

    .line 209
    .line 210
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    if-eqz v2, :cond_2

    .line 215
    .line 216
    const/4 v2, 0x6

    .line 217
    goto :goto_2

    .line 218
    :sswitch_e
    const-string v2, "bbb"

    .line 219
    .line 220
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    if-eqz v2, :cond_2

    .line 225
    .line 226
    const/4 v2, 0x3

    .line 227
    goto :goto_2

    .line 228
    :sswitch_f
    const-string v2, "aaa"

    .line 229
    .line 230
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result v2

    .line 234
    if-eqz v2, :cond_2

    .line 235
    .line 236
    const/4 v2, 0x4

    .line 237
    goto :goto_2

    .line 238
    :sswitch_10
    const-string v2, "subscriptionsUpdate"

    .line 239
    .line 240
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    if-eqz v2, :cond_2

    .line 245
    .line 246
    const/4 v2, 0x1

    .line 247
    goto :goto_2

    .line 248
    :cond_2
    :goto_1
    const/4 v2, -0x1

    .line 249
    :goto_2
    packed-switch v2, :pswitch_data_0

    .line 250
    .line 251
    .line 252
    const-string v2, "BillingClient"

    .line 253
    .line 254
    const-string v3, "Unsupported feature: "

    .line 255
    .line 256
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    sget-object v1, Lcom/android/billingclient/api/X0;->x:Lcom/android/billingclient/api/o;

    .line 264
    .line 265
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzH:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 266
    .line 267
    invoke-virtual {v0, v1, v2, v4}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 268
    .line 269
    .line 270
    return-object v1

    .line 271
    :pswitch_0
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->C:Z

    .line 272
    .line 273
    if-eqz v1, :cond_3

    .line 274
    .line 275
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 276
    .line 277
    goto :goto_3

    .line 278
    :cond_3
    sget-object v1, Lcom/android/billingclient/api/X0;->w:Lcom/android/billingclient/api/o;

    .line 279
    .line 280
    :goto_3
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzbH:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 281
    .line 282
    const/16 v3, 0x15

    .line 283
    .line 284
    invoke-virtual {v0, v1, v2, v3}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 285
    .line 286
    .line 287
    return-object v1

    .line 288
    :pswitch_1
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->B:Z

    .line 289
    .line 290
    if-eqz v1, :cond_4

    .line 291
    .line 292
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 293
    .line 294
    goto :goto_4

    .line 295
    :cond_4
    sget-object v1, Lcom/android/billingclient/api/X0;->v:Lcom/android/billingclient/api/o;

    .line 296
    .line 297
    :goto_4
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzbo:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 298
    .line 299
    const/16 v3, 0x14

    .line 300
    .line 301
    invoke-virtual {v0, v1, v2, v3}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 302
    .line 303
    .line 304
    return-object v1

    .line 305
    :pswitch_2
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->A:Z

    .line 306
    .line 307
    if-eqz v1, :cond_5

    .line 308
    .line 309
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 310
    .line 311
    goto :goto_5

    .line 312
    :cond_5
    sget-object v1, Lcom/android/billingclient/api/X0;->u:Lcom/android/billingclient/api/o;

    .line 313
    .line 314
    :goto_5
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzaZ:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 315
    .line 316
    const/16 v3, 0x13

    .line 317
    .line 318
    invoke-virtual {v0, v1, v2, v3}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 319
    .line 320
    .line 321
    return-object v1

    .line 322
    :pswitch_3
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->B:Z

    .line 323
    .line 324
    if-eqz v1, :cond_6

    .line 325
    .line 326
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 327
    .line 328
    goto :goto_6

    .line 329
    :cond_6
    sget-object v1, Lcom/android/billingclient/api/X0;->A:Lcom/android/billingclient/api/o;

    .line 330
    .line 331
    :goto_6
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzbq:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 332
    .line 333
    const/16 v3, 0x12

    .line 334
    .line 335
    invoke-virtual {v0, v1, v2, v3}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 336
    .line 337
    .line 338
    return-object v1

    .line 339
    :pswitch_4
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->y:Z

    .line 340
    .line 341
    if-eqz v1, :cond_7

    .line 342
    .line 343
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 344
    .line 345
    goto :goto_7

    .line 346
    :cond_7
    sget-object v1, Lcom/android/billingclient/api/X0;->D:Lcom/android/billingclient/api/o;

    .line 347
    .line 348
    :goto_7
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzan:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 349
    .line 350
    invoke-virtual {v0, v1, v2, v15}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 351
    .line 352
    .line 353
    return-object v1

    .line 354
    :pswitch_5
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->x:Z

    .line 355
    .line 356
    if-eqz v1, :cond_8

    .line 357
    .line 358
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 359
    .line 360
    goto :goto_8

    .line 361
    :cond_8
    sget-object v1, Lcom/android/billingclient/api/X0;->C:Lcom/android/billingclient/api/o;

    .line 362
    .line 363
    :goto_8
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzah:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 364
    .line 365
    invoke-virtual {v0, v1, v2, v14}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 366
    .line 367
    .line 368
    return-object v1

    .line 369
    :pswitch_6
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->v:Z

    .line 370
    .line 371
    if-eqz v1, :cond_9

    .line 372
    .line 373
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 374
    .line 375
    goto :goto_9

    .line 376
    :cond_9
    sget-object v1, Lcom/android/billingclient/api/X0;->z:Lcom/android/billingclient/api/o;

    .line 377
    .line 378
    :goto_9
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzG:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 379
    .line 380
    invoke-virtual {v0, v1, v2, v13}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 381
    .line 382
    .line 383
    return-object v1

    .line 384
    :pswitch_7
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->v:Z

    .line 385
    .line 386
    if-eqz v1, :cond_a

    .line 387
    .line 388
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 389
    .line 390
    goto :goto_a

    .line 391
    :cond_a
    sget-object v1, Lcom/android/billingclient/api/X0;->y:Lcom/android/billingclient/api/o;

    .line 392
    .line 393
    :goto_a
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzF:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 394
    .line 395
    invoke-virtual {v0, v1, v2, v12}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 396
    .line 397
    .line 398
    return-object v1

    .line 399
    :pswitch_8
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->u:Z

    .line 400
    .line 401
    if-eqz v1, :cond_b

    .line 402
    .line 403
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 404
    .line 405
    goto :goto_b

    .line 406
    :cond_b
    sget-object v1, Lcom/android/billingclient/api/X0;->r:Lcom/android/billingclient/api/o;

    .line 407
    .line 408
    :goto_b
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzt:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 409
    .line 410
    invoke-virtual {v0, v1, v2, v11}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 411
    .line 412
    .line 413
    return-object v1

    .line 414
    :pswitch_9
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->t:Z

    .line 415
    .line 416
    if-eqz v1, :cond_c

    .line 417
    .line 418
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 419
    .line 420
    goto :goto_c

    .line 421
    :cond_c
    sget-object v1, Lcom/android/billingclient/api/X0;->p:Lcom/android/billingclient/api/o;

    .line 422
    .line 423
    :goto_c
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzai:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 424
    .line 425
    invoke-virtual {v0, v1, v2, v10}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 426
    .line 427
    .line 428
    return-object v1

    .line 429
    :pswitch_a
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->t:Z

    .line 430
    .line 431
    if-eqz v1, :cond_d

    .line 432
    .line 433
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 434
    .line 435
    goto :goto_d

    .line 436
    :cond_d
    sget-object v1, Lcom/android/billingclient/api/X0;->p:Lcom/android/billingclient/api/o;

    .line 437
    .line 438
    :goto_d
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzs:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 439
    .line 440
    invoke-virtual {v0, v1, v2, v9}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 441
    .line 442
    .line 443
    return-object v1

    .line 444
    :pswitch_b
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->r:Z

    .line 445
    .line 446
    if-eqz v1, :cond_e

    .line 447
    .line 448
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 449
    .line 450
    goto :goto_e

    .line 451
    :cond_e
    sget-object v1, Lcom/android/billingclient/api/X0;->q:Lcom/android/billingclient/api/o;

    .line 452
    .line 453
    :goto_e
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzu:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 454
    .line 455
    invoke-virtual {v0, v1, v2, v8}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 456
    .line 457
    .line 458
    return-object v1

    .line 459
    :pswitch_c
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->s:Z

    .line 460
    .line 461
    if-eqz v1, :cond_f

    .line 462
    .line 463
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 464
    .line 465
    goto :goto_f

    .line 466
    :cond_f
    sget-object v1, Lcom/android/billingclient/api/X0;->o:Lcom/android/billingclient/api/o;

    .line 467
    .line 468
    :goto_f
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzE:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 469
    .line 470
    invoke-virtual {v0, v1, v2, v7}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 471
    .line 472
    .line 473
    return-object v1

    .line 474
    :pswitch_d
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->q:Z

    .line 475
    .line 476
    if-eqz v1, :cond_10

    .line 477
    .line 478
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 479
    .line 480
    goto :goto_10

    .line 481
    :cond_10
    sget-object v1, Lcom/android/billingclient/api/X0;->s:Lcom/android/billingclient/api/o;

    .line 482
    .line 483
    :goto_10
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzD:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 484
    .line 485
    invoke-virtual {v0, v1, v2, v3}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 486
    .line 487
    .line 488
    return-object v1

    .line 489
    :pswitch_e
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->o:Z

    .line 490
    .line 491
    if-eqz v1, :cond_11

    .line 492
    .line 493
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 494
    .line 495
    goto :goto_11

    .line 496
    :cond_11
    sget-object v1, Lcom/android/billingclient/api/X0;->n:Lcom/android/billingclient/api/o;

    .line 497
    .line 498
    :goto_11
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzI:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 499
    .line 500
    invoke-virtual {v0, v1, v2, v5}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 501
    .line 502
    .line 503
    return-object v1

    .line 504
    :pswitch_f
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->l:Z

    .line 505
    .line 506
    if-eqz v1, :cond_12

    .line 507
    .line 508
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 509
    .line 510
    goto :goto_12

    .line 511
    :cond_12
    sget-object v1, Lcom/android/billingclient/api/X0;->m:Lcom/android/billingclient/api/o;

    .line 512
    .line 513
    :goto_12
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzj:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 514
    .line 515
    const/4 v3, 0x3

    .line 516
    invoke-virtual {v0, v1, v2, v3}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 517
    .line 518
    .line 519
    return-object v1

    .line 520
    :pswitch_10
    iget-boolean v1, v0, Lcom/android/billingclient/api/j;->k:Z

    .line 521
    .line 522
    if-eqz v1, :cond_13

    .line 523
    .line 524
    sget-object v1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 525
    .line 526
    goto :goto_13

    .line 527
    :cond_13
    sget-object v1, Lcom/android/billingclient/api/X0;->l:Lcom/android/billingclient/api/o;

    .line 528
    .line 529
    :goto_13
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzi:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 530
    .line 531
    invoke-virtual {v0, v1, v2, v6}, Lcom/android/billingclient/api/j;->Z0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;I)V

    .line 532
    .line 533
    .line 534
    return-object v1

    .line 535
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

    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final h0(Lcom/android/billingclient/api/m;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V
    .locals 2
    .param p4    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "getBillingConfig got an exception."

    .line 4
    .line 5
    invoke-static {v0, v1, p4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    const/16 v0, 0xd

    .line 9
    .line 10
    invoke-static {p4}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p4

    .line 14
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/j;->c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-interface {p1, p2, p3}, Lcom/android/billingclient/api/m;->a(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/l;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->E:Z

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
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->u0()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final i0(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V
    .locals 1
    .param p4    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-static {p4}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/j;->c1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/e;->a(Lcom/android/billingclient/api/o;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public isAlternativeBillingOnlyAvailableAsync(Lcom/android/billingclient/api/d;)V
    .locals 6
    .annotation build Lcom/android/billingclient/api/t1;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/X;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/X;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/d;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/Y;

    .line 7
    .line 8
    invoke-direct {v3, p0, p1}, Lcom/android/billingclient/api/Y;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/d;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->J0()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/android/billingclient/api/j;->b0(Lcom/android/billingclient/api/d;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public j(Landroid/app/Activity;Lcom/android/billingclient/api/n;)Lcom/android/billingclient/api/o;
    .locals 28

    move-object/from16 v9, p0

    move-object/from16 v0, p1

    .line 1
    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v10

    iget-object v1, v9, Lcom/android/billingclient/api/j;->f:Lcom/android/billingclient/api/I1;

    if-eqz v1, :cond_40

    iget-object v1, v9, Lcom/android/billingclient/api/j;->f:Lcom/android/billingclient/api/I1;

    .line 2
    invoke-virtual {v1}, Lcom/android/billingclient/api/I1;->d()Lcom/android/billingclient/api/E;

    move-result-object v1

    if-eqz v1, :cond_40

    const-wide/16 v1, 0xbb8

    .line 3
    invoke-virtual {v9, v1, v2}, Lcom/android/billingclient/api/j;->s0(J)Z

    move-result v1

    if-nez v1, :cond_0

    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 4
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    const/4 v3, 0x2

    move-object/from16 v1, p0

    move-object v4, v0

    move-wide v5, v10

    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/j;->b1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;J)V

    .line 5
    invoke-virtual {v9, v0}, Lcom/android/billingclient/api/j;->q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;

    return-object v0

    :cond_0
    iget-object v1, v9, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, v9, Lcom/android/billingclient/api/j;->j:Lcom/android/billingclient/api/t0;

    if-eqz v2, :cond_1

    iget-object v2, v9, Lcom/android/billingclient/api/j;->j:Lcom/android/billingclient/api/t0;

    .line 6
    invoke-virtual {v2}, Lcom/android/billingclient/api/t0;->d()Z

    move-result v2

    move v12, v2

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_1c

    :cond_1
    const/4 v12, 0x0

    .line 7
    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->k()Ljava/util/ArrayList;

    move-result-object v1

    .line 9
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->l()Ljava/util/List;

    move-result-object v2

    const/4 v8, 0x0

    .line 10
    invoke-static {v1, v8}, Lcom/google/android/gms/internal/play_billing/zzby;->zza(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/android/billingclient/api/SkuDetails;

    .line 11
    invoke-static {v2, v8}, Lcom/google/android/gms/internal/play_billing/zzby;->zza(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/android/billingclient/api/n$b;

    if-eqz v4, :cond_2

    .line 12
    invoke-virtual {v4}, Lcom/android/billingclient/api/SkuDetails;->n()Ljava/lang/String;

    move-result-object v6

    .line 13
    invoke-virtual {v4}, Lcom/android/billingclient/api/SkuDetails;->q()Ljava/lang/String;

    move-result-object v7

    goto :goto_1

    .line 14
    :cond_2
    invoke-virtual {v5}, Lcom/android/billingclient/api/n$b;->b()Lcom/android/billingclient/api/A;

    move-result-object v6

    invoke-virtual {v6}, Lcom/android/billingclient/api/A;->e()Ljava/lang/String;

    move-result-object v6

    .line 15
    invoke-virtual {v5}, Lcom/android/billingclient/api/n$b;->b()Lcom/android/billingclient/api/A;

    move-result-object v7

    invoke-virtual {v7}, Lcom/android/billingclient/api/A;->f()Ljava/lang/String;

    move-result-object v7

    .line 16
    :goto_1
    const-string v13, "subs"

    .line 17
    invoke-virtual {v7, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_4

    iget-boolean v13, v9, Lcom/android/billingclient/api/j;->k:Z

    if-eqz v13, :cond_3

    goto :goto_2

    .line 18
    :cond_3
    const-string v0, "BillingClient"

    const-string v1, "Current client doesn\'t support subscriptions."

    .line 19
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzi:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 20
    sget-object v0, Lcom/android/billingclient/api/X0;->l:Lcom/android/billingclient/api/o;

    const/4 v3, 0x2

    move-object/from16 v1, p0

    move-object v4, v0

    move-wide v5, v10

    move v7, v12

    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/j;->d1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;JZ)V

    .line 21
    invoke-virtual {v9, v0}, Lcom/android/billingclient/api/j;->q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;

    return-object v0

    .line 22
    :cond_4
    :goto_2
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->u()Z

    move-result v13

    if-eqz v13, :cond_6

    iget-boolean v13, v9, Lcom/android/billingclient/api/j;->n:Z

    if-eqz v13, :cond_5

    goto :goto_3

    .line 23
    :cond_5
    const-string v0, "BillingClient"

    const-string v1, "Current client doesn\'t support extra params for buy intent."

    .line 24
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzr:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 25
    sget-object v0, Lcom/android/billingclient/api/X0;->f:Lcom/android/billingclient/api/o;

    const/4 v3, 0x2

    move-object/from16 v1, p0

    move-object v4, v0

    move-wide v5, v10

    move v7, v12

    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/j;->d1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;JZ)V

    .line 26
    invoke-virtual {v9, v0}, Lcom/android/billingclient/api/j;->q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;

    return-object v0

    .line 27
    :cond_6
    :goto_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v13

    const/4 v14, 0x1

    if-le v13, v14, :cond_8

    iget-boolean v13, v9, Lcom/android/billingclient/api/j;->t:Z

    if-eqz v13, :cond_7

    goto :goto_4

    .line 28
    :cond_7
    const-string v0, "BillingClient"

    const-string v1, "Current client doesn\'t support multi-item purchases."

    .line 29
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzs:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 30
    sget-object v0, Lcom/android/billingclient/api/X0;->p:Lcom/android/billingclient/api/o;

    const/4 v3, 0x2

    move-object/from16 v1, p0

    move-object v4, v0

    move-wide v5, v10

    move v7, v12

    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/j;->d1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;JZ)V

    .line 31
    invoke-virtual {v9, v0}, Lcom/android/billingclient/api/j;->q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;

    return-object v0

    .line 32
    :cond_8
    :goto_4
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v13

    if-nez v13, :cond_a

    iget-boolean v13, v9, Lcom/android/billingclient/api/j;->u:Z

    if-eqz v13, :cond_9

    goto :goto_5

    .line 33
    :cond_9
    const-string v0, "BillingClient"

    const-string v1, "Current client doesn\'t support purchases with ProductDetails."

    .line 34
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzt:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 35
    sget-object v0, Lcom/android/billingclient/api/X0;->r:Lcom/android/billingclient/api/o;

    const/4 v3, 0x2

    move-object/from16 v1, p0

    move-object v4, v0

    move-wide v5, v10

    move v7, v12

    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/j;->d1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;JZ)V

    .line 36
    invoke-virtual {v9, v0}, Lcom/android/billingclient/api/j;->q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;

    return-object v0

    .line 37
    :cond_a
    :goto_5
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->e()Lcom/android/billingclient/api/o;

    move-result-object v13

    .line 38
    sget-object v15, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    if-eq v13, v15, :cond_b

    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzbd:Lcom/google/android/gms/internal/play_billing/zzie;

    const/4 v3, 0x2

    move-object/from16 v1, p0

    move-object v4, v13

    move-wide v5, v10

    move v7, v12

    .line 39
    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/j;->d1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;JZ)V

    .line 40
    invoke-virtual {v9, v13}, Lcom/android/billingclient/api/j;->q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;

    return-object v13

    :cond_b
    iget-boolean v13, v9, Lcom/android/billingclient/api/j;->n:Z

    if-eqz v13, :cond_38

    iget-boolean v13, v9, Lcom/android/billingclient/api/j;->p:Z

    iget-boolean v15, v9, Lcom/android/billingclient/api/j;->w:Z

    iget-object v3, v9, Lcom/android/billingclient/api/j;->D:Lcom/android/billingclient/api/z;

    .line 41
    invoke-virtual {v3}, Lcom/android/billingclient/api/z;->a()Z

    move-result v3

    iget-object v8, v9, Lcom/android/billingclient/api/j;->D:Lcom/android/billingclient/api/z;

    .line 42
    invoke-virtual {v8}, Lcom/android/billingclient/api/z;->b()Z

    move-result v8

    iget-boolean v14, v9, Lcom/android/billingclient/api/j;->F:Z

    iget-object v0, v9, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    move-object/from16 v17, v7

    iget-object v7, v9, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    move-object/from16 v18, v6

    iget-object v6, v9, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    move-object/from16 v19, v5

    .line 43
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    move-object/from16 v20, v4

    iget-object v4, v9, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 44
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 45
    sget v4, Lcom/google/android/gms/internal/play_billing/zzc;->zza:I

    new-instance v4, Landroid/os/Bundle;

    .line 46
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 47
    invoke-static {v4, v0, v7, v5, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzc(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    const-string v0, "billingClientTransactionId"

    .line 48
    invoke-virtual {v4, v0, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 49
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->c()I

    move-result v0

    if-eqz v0, :cond_c

    .line 50
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->c()I

    move-result v0

    const-string v5, "prorationMode"

    .line 51
    invoke-virtual {v4, v5, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 52
    :cond_c
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->f()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_d

    .line 53
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->f()Ljava/lang/String;

    move-result-object v0

    const-string v5, "accountId"

    .line 54
    invoke-virtual {v4, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    :cond_d
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->g()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_e

    .line 56
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->g()Ljava/lang/String;

    move-result-object v0

    const-string v5, "obfuscatedProfileId"

    .line 57
    invoke-virtual {v4, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    :cond_e
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->t()Z

    move-result v0

    if-eqz v0, :cond_f

    const-string v0, "isOfferPersonalizedByDeveloper"

    const/4 v5, 0x1

    .line 59
    invoke-virtual {v4, v0, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    :cond_f
    const/4 v5, 0x0

    .line 60
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_10

    new-instance v0, Ljava/util/ArrayList;

    filled-new-array {v5}, [Ljava/lang/String;

    move-result-object v6

    .line 61
    invoke-static {v6}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v5, "skusToReplace"

    .line 62
    invoke-virtual {v4, v5, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 63
    :cond_10
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->i()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_11

    .line 64
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->i()Ljava/lang/String;

    move-result-object v0

    const-string v5, "oldSkuPurchaseToken"

    .line 65
    invoke-virtual {v4, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    :cond_11
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->h()Ljava/lang/String;

    const/4 v5, 0x0

    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_12

    .line 67
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->h()Ljava/lang/String;

    const-string v0, "oldSkuPurchaseId"

    .line 68
    invoke-virtual {v4, v0, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    :cond_12
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->j()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_13

    .line 70
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->j()Ljava/lang/String;

    move-result-object v0

    const-string v6, "originalExternalTransactionId"

    .line 71
    invoke-virtual {v4, v6, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    :cond_13
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_14

    const-string v0, "paymentsPurchaseParams"

    .line 73
    invoke-virtual {v4, v0, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_14
    if-eqz v13, :cond_15

    if-eqz v3, :cond_15

    const-string v0, "enablePendingPurchases"

    const/4 v3, 0x1

    .line 74
    invoke-virtual {v4, v0, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    goto :goto_6

    :cond_15
    const/4 v3, 0x1

    :goto_6
    if-eqz v15, :cond_16

    if-eqz v8, :cond_16

    const-string v0, "enablePendingPurchaseForSubscriptions"

    .line 75
    invoke-virtual {v4, v0, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    :cond_16
    if-eqz v14, :cond_17

    const-string v0, "enableAlternativeBilling"

    .line 76
    invoke-virtual {v4, v0, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 77
    :cond_17
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->d()J

    .line 78
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->b()I

    new-instance v0, Ljava/util/ArrayList;

    .line 79
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 80
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/n;->l()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/android/billingclient/api/n$b;

    goto :goto_7

    .line 81
    :cond_18
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_19

    .line 82
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzdk;->zza()Lcom/google/android/gms/internal/play_billing/zzdj;

    move-result-object v3

    .line 83
    invoke-virtual {v3, v0}, Lcom/google/android/gms/internal/play_billing/zzdj;->zza(Ljava/lang/Iterable;)Lcom/google/android/gms/internal/play_billing/zzdj;

    .line 84
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/play_billing/zzdk;

    .line 85
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/zzds;->zzM()[B

    move-result-object v0

    const-string v3, "subscriptionProductReplacementParamsList"

    .line 86
    invoke-virtual {v4, v3, v0}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 87
    :cond_19
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_23

    new-instance v0, Ljava/util/ArrayList;

    .line 88
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    .line 89
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    new-instance v5, Ljava/util/ArrayList;

    .line 90
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    new-instance v6, Ljava/util/ArrayList;

    .line 91
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    new-instance v7, Ljava/util/ArrayList;

    .line 92
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 93
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v21, 0x0

    :goto_8
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v22

    if-eqz v22, :cond_1c

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Lcom/android/billingclient/api/SkuDetails;

    .line 94
    invoke-virtual/range {v22 .. v22}, Lcom/android/billingclient/api/SkuDetails;->w()Ljava/lang/String;

    move-result-object v23

    invoke-virtual/range {v23 .. v23}, Ljava/lang/String;->isEmpty()Z

    move-result v23

    if-nez v23, :cond_1a

    move-object/from16 v23, v8

    .line 95
    invoke-virtual/range {v22 .. v22}, Lcom/android/billingclient/api/SkuDetails;->w()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_1a
    move-object/from16 v23, v8

    .line 96
    :goto_9
    invoke-virtual/range {v22 .. v22}, Lcom/android/billingclient/api/SkuDetails;->t()Ljava/lang/String;

    move-result-object v8

    move/from16 v24, v12

    .line 97
    invoke-virtual/range {v22 .. v22}, Lcom/android/billingclient/api/SkuDetails;->s()Ljava/lang/String;

    move-result-object v12

    .line 98
    invoke-virtual/range {v22 .. v22}, Lcom/android/billingclient/api/SkuDetails;->r()I

    move-result v25

    move-wide/from16 v26, v10

    .line 99
    invoke-virtual/range {v22 .. v22}, Lcom/android/billingclient/api/SkuDetails;->v()Ljava/lang/String;

    move-result-object v10

    .line 100
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 101
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v8

    const/16 v16, 0x1

    xor-int/lit8 v8, v8, 0x1

    or-int/2addr v13, v8

    .line 102
    invoke-virtual {v5, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 103
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v8

    xor-int/lit8 v8, v8, 0x1

    or-int/2addr v14, v8

    .line 104
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v25, :cond_1b

    const/4 v8, 0x1

    goto :goto_a

    :cond_1b
    const/4 v8, 0x0

    :goto_a
    or-int/2addr v15, v8

    .line 105
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v8

    xor-int/lit8 v8, v8, 0x1

    or-int v21, v21, v8

    .line 106
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v8, v23

    move/from16 v12, v24

    move-wide/from16 v10, v26

    goto :goto_8

    :cond_1c
    move-wide/from16 v26, v10

    move/from16 v24, v12

    .line 107
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_1d

    const-string v8, "skuDetailsTokens"

    .line 108
    invoke-virtual {v4, v8, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    :cond_1d
    if-eqz v13, :cond_1e

    const-string v0, "SKU_OFFER_ID_TOKEN_LIST"

    .line 109
    invoke-virtual {v4, v0, v3}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    :cond_1e
    if-eqz v14, :cond_1f

    const-string v0, "SKU_OFFER_ID_LIST"

    .line 110
    invoke-virtual {v4, v0, v5}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    :cond_1f
    if-eqz v15, :cond_20

    const-string v0, "SKU_OFFER_TYPE_LIST"

    .line 111
    invoke-virtual {v4, v0, v6}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    :cond_20
    if-eqz v21, :cond_21

    const-string v0, "SKU_SERIALIZED_DOCID_LIST"

    .line 112
    invoke-virtual {v4, v0, v7}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 113
    :cond_21
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v5, 0x1

    if-le v0, v5, :cond_2d

    new-instance v0, Ljava/util/ArrayList;

    .line 114
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v3, Ljava/util/ArrayList;

    .line 115
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v6, 0x1

    .line 116
    :goto_b
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v7

    if-ge v6, v7, :cond_22

    .line 117
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/android/billingclient/api/SkuDetails;

    invoke-virtual {v7}, Lcom/android/billingclient/api/SkuDetails;->n()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/android/billingclient/api/SkuDetails;

    invoke-virtual {v7}, Lcom/android/billingclient/api/SkuDetails;->q()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_b

    :cond_22
    const-string v1, "additionalSkus"

    .line 119
    invoke-virtual {v4, v1, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    const-string v0, "additionalSkuTypes"

    .line 120
    invoke-virtual {v4, v0, v3}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    goto/16 :goto_d

    :cond_23
    move-wide/from16 v26, v10

    move/from16 v24, v12

    const/4 v5, 0x1

    .line 121
    new-instance v0, Ljava/util/ArrayList;

    .line 122
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v1, Ljava/util/ArrayList;

    .line 123
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v3, Ljava/util/ArrayList;

    .line 124
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    new-instance v6, Ljava/util/ArrayList;

    .line 125
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    new-instance v7, Ljava/util/ArrayList;

    .line 126
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    new-instance v8, Ljava/util/ArrayList;

    .line 127
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    const/4 v10, 0x0

    .line 128
    :goto_c
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v11

    if-ge v10, v11, :cond_29

    .line 129
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/android/billingclient/api/n$b;

    .line 130
    invoke-virtual {v11}, Lcom/android/billingclient/api/n$b;->b()Lcom/android/billingclient/api/A;

    move-result-object v12

    .line 131
    invoke-virtual {v12}, Lcom/android/billingclient/api/A;->j()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/String;->isEmpty()Z

    move-result v13

    if-nez v13, :cond_24

    .line 132
    invoke-virtual {v12}, Lcom/android/billingclient/api/A;->j()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    :cond_24
    invoke-virtual {v11}, Lcom/android/billingclient/api/n$b;->c()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 134
    invoke-virtual {v12}, Lcom/android/billingclient/api/A;->k()Ljava/lang/String;

    move-result-object v11

    .line 135
    invoke-virtual {v12}, Lcom/android/billingclient/api/A;->l()Ljava/util/List;

    move-result-object v13

    if-eqz v13, :cond_26

    .line 136
    invoke-virtual {v12}, Lcom/android/billingclient/api/A;->l()Ljava/util/List;

    move-result-object v13

    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    move-result v13

    if-nez v13, :cond_26

    .line 137
    invoke-virtual {v12}, Lcom/android/billingclient/api/A;->l()Ljava/util/List;

    move-result-object v12

    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :cond_25
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_26

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/android/billingclient/api/A$b;

    .line 138
    invoke-virtual {v13}, Lcom/android/billingclient/api/A$b;->n()Ljava/lang/String;

    move-result-object v14

    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v14

    if-nez v14, :cond_25

    .line 139
    invoke-virtual {v13}, Lcom/android/billingclient/api/A$b;->n()Ljava/lang/String;

    move-result-object v11

    .line 140
    :cond_26
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v12

    if-nez v12, :cond_27

    .line 141
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_27
    if-lez v10, :cond_28

    .line 142
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/android/billingclient/api/n$b;

    invoke-virtual {v11}, Lcom/android/billingclient/api/n$b;->b()Lcom/android/billingclient/api/A;

    move-result-object v11

    invoke-virtual {v11}, Lcom/android/billingclient/api/A;->e()Ljava/lang/String;

    move-result-object v11

    .line 143
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 144
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/android/billingclient/api/n$b;

    invoke-virtual {v11}, Lcom/android/billingclient/api/n$b;->b()Lcom/android/billingclient/api/A;

    move-result-object v11

    invoke-virtual {v11}, Lcom/android/billingclient/api/A;->f()Ljava/lang/String;

    move-result-object v11

    .line 145
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_28
    add-int/lit8 v10, v10, 0x1

    goto/16 :goto_c

    :cond_29
    const-string v10, "SKU_OFFER_ID_TOKEN_LIST"

    .line 146
    invoke-virtual {v4, v10, v6}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 147
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_2a

    const-string v6, "autoPayBalanceThresholdList"

    .line 148
    invoke-virtual {v4, v6, v8}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 149
    :cond_2a
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_2b

    const-string v6, "skuDetailsTokens"

    .line 150
    invoke-virtual {v4, v6, v3}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 151
    :cond_2b
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_2c

    const-string v3, "SKU_SERIALIZED_DOCID_LIST"

    .line 152
    invoke-virtual {v4, v3, v7}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 153
    :cond_2c
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_2d

    const-string v3, "additionalSkus"

    .line 154
    invoke-virtual {v4, v3, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    const-string v0, "additionalSkuTypes"

    .line 155
    invoke-virtual {v4, v0, v1}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 156
    :cond_2d
    :goto_d
    const-string v0, "SKU_OFFER_ID_TOKEN_LIST"

    .line 157
    invoke-virtual {v4, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2f

    iget-boolean v0, v9, Lcom/android/billingclient/api/j;->r:Z

    if-eqz v0, :cond_2e

    goto :goto_e

    .line 158
    :cond_2e
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzu:Lcom/google/android/gms/internal/play_billing/zzie;

    sget-object v0, Lcom/android/billingclient/api/X0;->q:Lcom/android/billingclient/api/o;

    const/4 v3, 0x2

    move-object/from16 v1, p0

    move-object v4, v0

    move-wide/from16 v5, v26

    move/from16 v7, v24

    .line 159
    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/j;->d1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;JZ)V

    .line 160
    invoke-virtual {v9, v0}, Lcom/android/billingclient/api/j;->q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;

    return-object v0

    :cond_2f
    :goto_e
    if-eqz v20, :cond_30

    .line 161
    invoke-virtual/range {v20 .. v20}, Lcom/android/billingclient/api/SkuDetails;->u()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_30

    .line 162
    invoke-virtual/range {v20 .. v20}, Lcom/android/billingclient/api/SkuDetails;->u()Ljava/lang/String;

    move-result-object v0

    const-string v1, "skuPackageName"

    .line 163
    invoke-virtual {v4, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :goto_f
    const/4 v8, 0x0

    const/4 v14, 0x1

    goto :goto_10

    :cond_30
    if-eqz v19, :cond_31

    .line 164
    invoke-virtual/range {v19 .. v19}, Lcom/android/billingclient/api/n$b;->b()Lcom/android/billingclient/api/A;

    move-result-object v0

    .line 165
    invoke-virtual {v0}, Lcom/android/billingclient/api/A;->i()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_31

    invoke-virtual/range {v19 .. v19}, Lcom/android/billingclient/api/n$b;->b()Lcom/android/billingclient/api/A;

    move-result-object v0

    .line 166
    invoke-virtual {v0}, Lcom/android/billingclient/api/A;->i()Ljava/lang/String;

    move-result-object v0

    const-string v1, "skuPackageName"

    .line 167
    invoke-virtual {v4, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_f

    :cond_31
    const/4 v8, 0x0

    const/4 v14, 0x0

    .line 168
    :goto_10
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_32

    const-string v0, "accountName"

    .line 169
    invoke-virtual {v4, v0, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    :cond_32
    invoke-virtual/range {p1 .. p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    if-nez v0, :cond_33

    const-string v0, "BillingClient"

    const-string v1, "Activity\'s intent is null."

    .line 171
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_11

    .line 172
    :cond_33
    const-string v1, "PROXY_PACKAGE"

    .line 173
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_34

    const-string v1, "PROXY_PACKAGE"

    .line 174
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "proxyPackage"

    .line 175
    invoke-virtual {v4, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :try_start_1
    iget-object v1, v9, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 176
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    const/4 v3, 0x0

    .line 177
    invoke-virtual {v1, v0, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    const-string v1, "proxyPackageVersion"

    .line 178
    invoke-virtual {v4, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_11

    .line 179
    :catch_0
    const-string v0, "proxyPackageVersion"

    const-string v1, "package not found"

    .line 180
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 181
    :cond_34
    :goto_11
    iget-boolean v0, v9, Lcom/android/billingclient/api/j;->u:Z

    if-eqz v0, :cond_35

    .line 182
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_35

    const/16 v0, 0x11

    const/16 v3, 0x11

    goto :goto_12

    .line 183
    :cond_35
    iget-boolean v0, v9, Lcom/android/billingclient/api/j;->s:Z

    if-eqz v0, :cond_36

    if-eqz v14, :cond_36

    const/16 v0, 0xf

    const/16 v3, 0xf

    goto :goto_12

    :cond_36
    iget-boolean v0, v9, Lcom/android/billingclient/api/j;->p:Z

    if-eqz v0, :cond_37

    const/16 v0, 0x9

    const/16 v3, 0x9

    goto :goto_12

    :cond_37
    const/4 v0, 0x6

    const/4 v3, 0x6

    .line 184
    :goto_12
    new-instance v10, Lcom/android/billingclient/api/M1;

    move-object v1, v10

    move-object/from16 v2, p0

    move-object v0, v4

    move-object/from16 v4, v18

    move-object/from16 v5, v17

    move-object/from16 v6, p2

    move-object v7, v0

    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/M1;-><init>(Lcom/android/billingclient/api/j;ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/n;Landroid/os/Bundle;)V

    iget-object v14, v9, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    .line 185
    invoke-virtual/range {p0 .. p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    move-result-object v15

    const-wide/16 v11, 0x1388

    const/4 v13, 0x0

    .line 186
    invoke-static/range {v10 .. v15}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    move-result-object v0

    goto :goto_13

    :cond_38
    move-object/from16 v18, v6

    move-object/from16 v17, v7

    move-wide/from16 v26, v10

    move/from16 v24, v12

    .line 187
    new-instance v1, Lcom/android/billingclient/api/N1;

    invoke-direct {v1, v9, v6, v7}, Lcom/android/billingclient/api/N1;-><init>(Lcom/android/billingclient/api/j;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v5, v9, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    .line 188
    invoke-virtual/range {p0 .. p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    move-result-object v6

    const-wide/16 v2, 0x1388

    const/4 v4, 0x0

    .line 189
    invoke-static/range {v1 .. v6}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    move-result-object v0

    :goto_13
    if-nez v0, :cond_39

    .line 190
    :try_start_2
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    sget-object v0, Lcom/android/billingclient/api/X0;->c:Lcom/android/billingclient/api/o;

    const/4 v3, 0x2

    move-object/from16 v1, p0

    move-object v4, v0

    move-wide/from16 v5, v26

    move/from16 v7, v24

    .line 191
    invoke-virtual/range {v1 .. v7}, Lcom/android/billingclient/api/j;->d1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;JZ)V

    .line 192
    invoke-virtual {v9, v0}, Lcom/android/billingclient/api/j;->q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;

    return-object v0

    :catch_1
    move-exception v0

    move/from16 v8, v24

    move-wide/from16 v6, v26

    goto/16 :goto_1a

    :catch_2
    move-exception v0

    :goto_14
    move/from16 v8, v24

    move-wide/from16 v6, v26

    goto/16 :goto_1b

    :catch_3
    move-exception v0

    goto :goto_14

    :cond_39
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v2, 0x1388

    .line 193
    invoke-interface {v0, v2, v3, v1}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Landroid/os/Bundle;

    const-string v0, "BillingClient"

    .line 194
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzb(Landroid/os/Bundle;Ljava/lang/String;)I

    move-result v0

    const-string v2, "BillingClient"

    .line 195
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzj(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v0, :cond_3f

    const-string v3, "BillingClient"

    new-instance v4, Ljava/lang/StringBuilder;

    .line 196
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Unable to buy item, Error response code: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    invoke-static {v0, v2}, Lcom/android/billingclient/api/X0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/o;

    move-result-object v10

    const-string v2, "BillingClient"
    :try_end_2
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    if-nez v1, :cond_3a

    :try_start_3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zza:Lcom/google/android/gms/internal/play_billing/zzie;

    goto :goto_16

    :catchall_1
    move-exception v0

    goto :goto_15

    .line 198
    :cond_3a
    const-string v0, "LOG_REASON"

    .line 199
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_3b

    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zza:Lcom/google/android/gms/internal/play_billing/zzie;

    goto :goto_16

    .line 200
    :cond_3b
    instance-of v3, v0, Ljava/lang/Integer;

    if-eqz v3, :cond_3c

    .line 201
    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/zzie;->zzb(I)Lcom/google/android/gms/internal/play_billing/zzie;

    move-result-object v0

    goto :goto_16

    :cond_3c
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    .line 202
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Unexpected type for bundle log reason: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zza:Lcom/google/android/gms/internal/play_billing/zzie;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_16

    .line 203
    :goto_15
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v3, "Failed to get log reason from bundle: "

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zza:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 204
    :goto_16
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zza:Lcom/google/android/gms/internal/play_billing/zzie;

    if-ne v0, v2, :cond_3d

    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzw:Lcom/google/android/gms/internal/play_billing/zzie;

    :cond_3d
    move-object v2, v0

    const-string v3, "BillingClient"
    :try_end_4
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    if-nez v1, :cond_3e

    :goto_17
    move-object v5, v8

    goto :goto_18

    .line 205
    :cond_3e
    :try_start_5
    const-string v0, "ADDITIONAL_LOG_DETAILS"

    .line 206
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    move-object v5, v0

    goto :goto_18

    :catchall_2
    move-exception v0

    .line 207
    :try_start_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to get additional log details from bundle: "

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_17

    :goto_18
    const/4 v3, 0x2

    move-object/from16 v1, p0

    move-object v4, v10

    move-wide/from16 v6, v26

    move/from16 v8, v24

    .line 208
    invoke-virtual/range {v1 .. v8}, Lcom/android/billingclient/api/j;->e1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;JZ)V

    .line 209
    invoke-virtual {v9, v10}, Lcom/android/billingclient/api/j;->q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;

    return-object v10

    .line 210
    :cond_3f
    new-instance v0, Landroid/content/Intent;

    const-class v2, Lcom/android/billingclient/api/ProxyBillingActivity;

    move-object/from16 v3, p1

    .line 211
    invoke-direct {v0, v3, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "BUY_INTENT"

    .line 212
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v1

    check-cast v1, Landroid/app/PendingIntent;

    const-string v2, "BUY_INTENT"

    .line 213
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    const-string v1, "billingClientTransactionId"
    :try_end_6
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_2
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    move-wide/from16 v6, v26

    .line 214
    :try_start_7
    invoke-virtual {v0, v1, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    const-string v1, "wasServiceAutoReconnected"
    :try_end_7
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_7 .. :try_end_7} :catch_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_8
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_7

    move/from16 v8, v24

    .line 215
    :try_start_8
    invoke-virtual {v0, v1, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 216
    invoke-virtual {v3, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_8
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_8 .. :try_end_8} :catch_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_5
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4

    sget-object v0, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    return-object v0

    :catch_4
    move-exception v0

    goto :goto_1a

    :catch_5
    move-exception v0

    goto :goto_1b

    :catch_6
    move-exception v0

    goto :goto_1b

    :catch_7
    move-exception v0

    move/from16 v8, v24

    goto :goto_1a

    :catch_8
    move-exception v0

    :goto_19
    move/from16 v8, v24

    goto :goto_1b

    :catch_9
    move-exception v0

    goto :goto_19

    .line 217
    :goto_1a
    const-string v1, "BillingClient"

    const-string v2, "Exception while launching billing flow. Try to reconnect"

    .line 218
    invoke-static {v1, v2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zze:Lcom/google/android/gms/internal/play_billing/zzie;

    sget-object v10, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    const/4 v3, 0x2

    .line 219
    invoke-static {v0}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    move-result-object v5

    move-object/from16 v1, p0

    move-object v4, v10

    .line 220
    invoke-virtual/range {v1 .. v8}, Lcom/android/billingclient/api/j;->e1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;JZ)V

    .line 221
    invoke-virtual {v9, v10}, Lcom/android/billingclient/api/j;->q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;

    return-object v10

    .line 222
    :goto_1b
    const-string v1, "BillingClient"

    const-string v2, "Time out while launching billing flow. Try to reconnect"

    .line 223
    invoke-static {v1, v2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzd:Lcom/google/android/gms/internal/play_billing/zzie;

    sget-object v10, Lcom/android/billingclient/api/X0;->k:Lcom/android/billingclient/api/o;

    const/4 v3, 0x2

    .line 224
    invoke-static {v0}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    move-result-object v5

    move-object/from16 v1, p0

    move-object v4, v10

    .line 225
    invoke-virtual/range {v1 .. v8}, Lcom/android/billingclient/api/j;->e1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;JZ)V

    .line 226
    invoke-virtual {v9, v10}, Lcom/android/billingclient/api/j;->q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;

    return-object v10

    .line 227
    :goto_1c
    :try_start_9
    monitor-exit v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    throw v0

    :cond_40
    move-wide v6, v10

    .line 228
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzl:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 229
    sget-object v0, Lcom/android/billingclient/api/X0;->E:Lcom/android/billingclient/api/o;

    const/4 v3, 0x2

    move-object/from16 v1, p0

    move-object v4, v0

    move-wide v5, v6

    invoke-virtual/range {v1 .. v6}, Lcom/android/billingclient/api/j;->b1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;J)V

    return-object v0
.end method

.method public final j0(ILcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V
    .locals 2
    .param p3    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "showInAppMessages error."

    .line 4
    .line 5
    invoke-static {v0, v1, p3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 9
    .line 10
    invoke-static {p3}, Lcom/android/billingclient/api/U0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzig;->zzc()Lcom/google/android/gms/internal/play_billing/zzic;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/play_billing/zzic;->zzo(I)Lcom/google/android/gms/internal/play_billing/zzic;

    .line 19
    .line 20
    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1, p2}, Lcom/google/android/gms/internal/play_billing/zzic;->zzn(Lcom/google/android/gms/internal/play_billing/zzie;)Lcom/google/android/gms/internal/play_billing/zzic;

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    :goto_0
    if-eqz p3, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1, p3}, Lcom/google/android/gms/internal/play_billing/zzic;->zza(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzic;

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzhx;->zzc()Lcom/google/android/gms/internal/play_billing/zzhv;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1, v1}, Lcom/google/android/gms/internal/play_billing/zzhv;->zzl(Lcom/google/android/gms/internal/play_billing/zzic;)Lcom/google/android/gms/internal/play_billing/zzhv;

    .line 39
    .line 40
    .line 41
    const/16 p2, 0x1e

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/play_billing/zzhv;->zzp(I)Lcom/google/android/gms/internal/play_billing/zzhv;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zzhx;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :goto_1
    const-string p2, "BillingLogger"

    .line 54
    .line 55
    const-string p3, "Unable to create logging payload"

    .line 56
    .line 57
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    const/4 p1, 0x0

    .line 61
    :goto_2
    invoke-interface {v0, p1}, Lcom/android/billingclient/api/V0;->b(Lcom/google/android/gms/internal/play_billing/zzhx;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final k0(Lcom/google/android/gms/internal/play_billing/zzhx;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 2
    .line 3
    iget v1, p0, Lcom/android/billingclient/api/j;->m:I

    .line 4
    .line 5
    invoke-interface {v0, p1, v1}, Lcom/android/billingclient/api/V0;->k(Lcom/google/android/gms/internal/play_billing/zzhx;I)V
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
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final k1(Lcom/android/billingclient/api/F;)Lcom/android/billingclient/api/C0;
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .annotation build Lf/m0;
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/F;->c()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v9

    .line 17
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/F;->b()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 18
    .line 19
    .line 20
    move-result-object v10

    .line 21
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v11

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    if-ge v3, v11, :cond_e

    .line 27
    .line 28
    add-int/lit8 v13, v3, 0x14

    .line 29
    .line 30
    if-le v13, v11, :cond_0

    .line 31
    .line 32
    move v4, v11

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    move v4, v13

    .line 35
    :goto_1
    new-instance v8, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-interface {v10, v3, v4}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-direct {v8, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    const/4 v5, 0x0

    .line 54
    :goto_2
    if-ge v5, v4, :cond_1

    .line 55
    .line 56
    invoke-interface {v8, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    check-cast v6, Lcom/android/billingclient/api/F$b;

    .line 61
    .line 62
    invoke-virtual {v6}, Lcom/android/billingclient/api/F$b;->b()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    add-int/lit8 v5, v5, 0x1

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_1
    new-instance v7, Landroid/os/Bundle;

    .line 73
    .line 74
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v4, "ITEM_ID_LIST"

    .line 78
    .line 79
    invoke-virtual {v7, v4, v3}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 80
    .line 81
    .line 82
    iget-object v14, v1, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 83
    .line 84
    const-string v3, "playBillingLibraryVersion"

    .line 85
    .line 86
    invoke-virtual {v7, v3, v14}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :try_start_0
    iget-object v3, v1, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 90
    .line 91
    monitor-enter v3
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    :try_start_1
    iget-object v4, v1, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 93
    .line 94
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    const/4 v6, 0x0

    .line 96
    if-nez v4, :cond_2

    .line 97
    .line 98
    :try_start_2
    sget-object v0, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 99
    .line 100
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzbc:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 101
    .line 102
    const-string v3, "Service has been reset to null."

    .line 103
    .line 104
    invoke-virtual {v1, v0, v2, v3, v6}, Lcom/android/billingclient/api/j;->K0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/C0;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    return-object v0

    .line 109
    :catch_0
    move-exception v0

    .line 110
    goto/16 :goto_9

    .line 111
    .line 112
    :catch_1
    move-exception v0

    .line 113
    goto/16 :goto_a

    .line 114
    .line 115
    :cond_2
    iget-boolean v3, v1, Lcom/android/billingclient/api/j;->w:Z

    .line 116
    .line 117
    const/4 v5, 0x1

    .line 118
    if-eqz v3, :cond_3

    .line 119
    .line 120
    iget-object v3, v1, Lcom/android/billingclient/api/j;->D:Lcom/android/billingclient/api/z;

    .line 121
    .line 122
    invoke-virtual {v3}, Lcom/android/billingclient/api/z;->b()Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-eqz v3, :cond_3

    .line 127
    .line 128
    const/4 v15, 0x1

    .line 129
    goto :goto_3

    .line 130
    :cond_3
    const/4 v15, 0x0

    .line 131
    :goto_3
    invoke-virtual/range {p0 .. p1}, Lcom/android/billingclient/api/j;->R0(Lcom/android/billingclient/api/F;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    invoke-virtual/range {p0 .. p1}, Lcom/android/billingclient/api/j;->R0(Lcom/android/billingclient/api/F;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    invoke-virtual/range {p0 .. p1}, Lcom/android/billingclient/api/j;->R0(Lcom/android/billingclient/api/F;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    invoke-virtual/range {p0 .. p1}, Lcom/android/billingclient/api/j;->R0(Lcom/android/billingclient/api/F;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    const/16 v19, 0x0

    .line 144
    .line 145
    const/16 v20, 0x1

    .line 146
    .line 147
    const/16 v16, 0x1

    .line 148
    .line 149
    const/16 v17, 0x0

    .line 150
    .line 151
    const/16 v18, 0x1

    .line 152
    .line 153
    invoke-static/range {v15 .. v20}, Lcom/google/android/gms/internal/play_billing/zza;->zza(ZZZZZZ)Lcom/google/android/gms/internal/play_billing/zza;

    .line 154
    .line 155
    .line 156
    move-result-object v19

    .line 157
    iget-boolean v3, v1, Lcom/android/billingclient/api/j;->x:Z

    .line 158
    .line 159
    if-eq v5, v3, :cond_4

    .line 160
    .line 161
    const/16 v3, 0x11

    .line 162
    .line 163
    const/16 v5, 0x11

    .line 164
    .line 165
    goto :goto_4

    .line 166
    :cond_4
    const/16 v3, 0x14

    .line 167
    .line 168
    const/16 v5, 0x14

    .line 169
    .line 170
    :goto_4
    iget-object v3, v1, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 171
    .line 172
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v22

    .line 176
    iget-object v15, v1, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 177
    .line 178
    iget-object v3, v1, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 179
    .line 180
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 181
    .line 182
    .line 183
    move-result-wide v20

    .line 184
    const/16 v17, 0x0

    .line 185
    .line 186
    const/16 v18, 0x0

    .line 187
    .line 188
    move-object/from16 v16, v8

    .line 189
    .line 190
    invoke-static/range {v14 .. v21}, Lcom/google/android/gms/internal/play_billing/zzc;->zzf(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zza;J)Landroid/os/Bundle;

    .line 191
    .line 192
    .line 193
    move-result-object v14

    .line 194
    move-object v3, v4

    .line 195
    move v4, v5

    .line 196
    move-object/from16 v5, v22

    .line 197
    .line 198
    move-object v15, v6

    .line 199
    move-object v6, v9

    .line 200
    move-object/from16 v16, v8

    .line 201
    .line 202
    move-object v8, v14

    .line 203
    invoke-interface/range {v3 .. v8}, Lcom/google/android/gms/internal/play_billing/zzam;->zzj(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 204
    .line 205
    .line 206
    move-result-object v3
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 207
    if-nez v3, :cond_5

    .line 208
    .line 209
    sget-object v0, Lcom/android/billingclient/api/X0;->B:Lcom/android/billingclient/api/o;

    .line 210
    .line 211
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzR:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 212
    .line 213
    const-string v3, "queryProductDetailsAsync got empty product details response."

    .line 214
    .line 215
    invoke-virtual {v1, v0, v2, v3, v15}, Lcom/android/billingclient/api/j;->K0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/C0;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    return-object v0

    .line 220
    :cond_5
    const-string v4, "DETAILS_LIST"

    .line 221
    .line 222
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    const/4 v5, 0x6

    .line 227
    if-nez v4, :cond_7

    .line 228
    .line 229
    const-string v0, "BillingClient"

    .line 230
    .line 231
    invoke-static {v3, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzb(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    const-string v2, "BillingClient"

    .line 236
    .line 237
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzj(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    if-eqz v0, :cond_6

    .line 242
    .line 243
    invoke-static {v0, v2}, Lcom/android/billingclient/api/X0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/o;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzw:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 248
    .line 249
    new-instance v4, Ljava/lang/StringBuilder;

    .line 250
    .line 251
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 252
    .line 253
    .line 254
    const-string v5, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "

    .line 255
    .line 256
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    invoke-virtual {v1, v2, v3, v0, v15}, Lcom/android/billingclient/api/j;->K0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/C0;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    return-object v0

    .line 271
    :cond_6
    invoke-static {v5, v2}, Lcom/android/billingclient/api/X0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/o;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzS:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 276
    .line 277
    const-string v3, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync."

    .line 278
    .line 279
    invoke-virtual {v1, v0, v2, v3, v15}, Lcom/android/billingclient/api/j;->K0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/C0;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    return-object v0

    .line 284
    :cond_7
    const-string v4, "DETAILS_LIST"

    .line 285
    .line 286
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    if-nez v4, :cond_8

    .line 291
    .line 292
    sget-object v0, Lcom/android/billingclient/api/X0;->B:Lcom/android/billingclient/api/o;

    .line 293
    .line 294
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzie;->zzT:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 295
    .line 296
    const-string v3, "queryProductDetailsAsync got null response list"

    .line 297
    .line 298
    invoke-virtual {v1, v0, v2, v3, v15}, Lcom/android/billingclient/api/j;->K0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/C0;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    return-object v0

    .line 303
    :cond_8
    new-instance v6, Ljava/util/ArrayList;

    .line 304
    .line 305
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 306
    .line 307
    .line 308
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 309
    .line 310
    .line 311
    move-result v7

    .line 312
    const/4 v8, 0x0

    .line 313
    :goto_5
    if-ge v8, v7, :cond_9

    .line 314
    .line 315
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v14

    .line 319
    check-cast v14, Ljava/lang/String;

    .line 320
    .line 321
    :try_start_3
    new-instance v15, Lcom/android/billingclient/api/A;

    .line 322
    .line 323
    invoke-direct {v15, v14}, Lcom/android/billingclient/api/A;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 324
    .line 325
    .line 326
    invoke-virtual {v15}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v14

    .line 330
    const-string v12, "Got product details: "

    .line 331
    .line 332
    invoke-virtual {v12, v14}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v12

    .line 336
    const-string v14, "BillingClient"

    .line 337
    .line 338
    invoke-static {v14, v12}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    add-int/lit8 v8, v8, 0x1

    .line 345
    .line 346
    goto :goto_5

    .line 347
    :catch_2
    move-exception v0

    .line 348
    const-string v2, "Error trying to decode SkuDetails."

    .line 349
    .line 350
    invoke-static {v5, v2}, Lcom/android/billingclient/api/X0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/o;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzU:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 355
    .line 356
    const-string v4, "Got a JSON exception trying to decode ProductDetails. \n Exception: "

    .line 357
    .line 358
    invoke-virtual {v1, v2, v3, v4, v0}, Lcom/android/billingclient/api/j;->K0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/C0;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    return-object v0

    .line 363
    :cond_9
    const-string v4, "UNFETCHED_PRODUCT_LIST"

    .line 364
    .line 365
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    new-instance v4, Ljava/util/ArrayList;

    .line 370
    .line 371
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 372
    .line 373
    .line 374
    :try_start_4
    new-instance v4, Ljava/util/ArrayList;

    .line 375
    .line 376
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 377
    .line 378
    .line 379
    if-eqz v3, :cond_a

    .line 380
    .line 381
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 382
    .line 383
    .line 384
    move-result-object v3

    .line 385
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 386
    .line 387
    .line 388
    move-result v7

    .line 389
    if-eqz v7, :cond_d

    .line 390
    .line 391
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v7

    .line 395
    check-cast v7, Ljava/lang/String;

    .line 396
    .line 397
    new-instance v8, Lcom/android/billingclient/api/L;

    .line 398
    .line 399
    invoke-direct {v8, v7}, Lcom/android/billingclient/api/L;-><init>(Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    const-string v7, "BillingClient"

    .line 403
    .line 404
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v12

    .line 408
    const-string v14, "Got unfetchedProduct: "

    .line 409
    .line 410
    invoke-virtual {v14, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v12

    .line 414
    invoke-static {v7, v12}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    goto :goto_6

    .line 421
    :catch_3
    move-exception v0

    .line 422
    goto/16 :goto_8

    .line 423
    .line 424
    :cond_a
    invoke-interface/range {v16 .. v16}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 429
    .line 430
    .line 431
    move-result v7

    .line 432
    if-eqz v7, :cond_d

    .line 433
    .line 434
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v7

    .line 438
    check-cast v7, Lcom/android/billingclient/api/F$b;

    .line 439
    .line 440
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 441
    .line 442
    .line 443
    move-result-object v8

    .line 444
    :cond_b
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 445
    .line 446
    .line 447
    move-result v12

    .line 448
    if-eqz v12, :cond_c

    .line 449
    .line 450
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v12

    .line 454
    check-cast v12, Lcom/android/billingclient/api/A;

    .line 455
    .line 456
    invoke-virtual {v7}, Lcom/android/billingclient/api/F$b;->b()Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v14

    .line 460
    invoke-virtual {v12}, Lcom/android/billingclient/api/A;->e()Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v15

    .line 464
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    move-result v14

    .line 468
    if-eqz v14, :cond_b

    .line 469
    .line 470
    invoke-virtual {v7}, Lcom/android/billingclient/api/F$b;->c()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v14

    .line 474
    invoke-virtual {v12}, Lcom/android/billingclient/api/A;->f()Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v12

    .line 478
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result v12

    .line 482
    if-eqz v12, :cond_b

    .line 483
    .line 484
    goto :goto_7

    .line 485
    :cond_c
    new-instance v8, Lorg/json/JSONObject;

    .line 486
    .line 487
    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    .line 488
    .line 489
    .line 490
    const-string v12, "productId"

    .line 491
    .line 492
    invoke-virtual {v7}, Lcom/android/billingclient/api/F$b;->b()Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v14

    .line 496
    invoke-virtual {v8, v12, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 497
    .line 498
    .line 499
    move-result-object v8

    .line 500
    const-string v12, "type"

    .line 501
    .line 502
    invoke-virtual {v7}, Lcom/android/billingclient/api/F$b;->c()Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v7

    .line 506
    invoke-virtual {v8, v12, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 507
    .line 508
    .line 509
    move-result-object v7

    .line 510
    const-string v8, "statusCode"

    .line 511
    .line 512
    const/4 v12, 0x0

    .line 513
    invoke-virtual {v7, v8, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 514
    .line 515
    .line 516
    move-result-object v7

    .line 517
    new-instance v8, Lcom/android/billingclient/api/L;

    .line 518
    .line 519
    invoke-virtual {v7}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v7

    .line 523
    invoke-direct {v8, v7}, Lcom/android/billingclient/api/L;-><init>(Ljava/lang/String;)V

    .line 524
    .line 525
    .line 526
    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_3

    .line 527
    .line 528
    .line 529
    goto :goto_7

    .line 530
    :cond_d
    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 531
    .line 532
    .line 533
    invoke-interface {v2, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 534
    .line 535
    .line 536
    move v3, v13

    .line 537
    goto/16 :goto_0

    .line 538
    .line 539
    :goto_8
    const-string v2, "Error trying to decode SkuDetails."

    .line 540
    .line 541
    invoke-static {v5, v2}, Lcom/android/billingclient/api/X0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/o;

    .line 542
    .line 543
    .line 544
    move-result-object v2

    .line 545
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzU:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 546
    .line 547
    const-string v4, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: "

    .line 548
    .line 549
    invoke-virtual {v1, v2, v3, v4, v0}, Lcom/android/billingclient/api/j;->K0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/C0;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    return-object v0

    .line 554
    :catchall_0
    move-exception v0

    .line 555
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 556
    :try_start_6
    throw v0
    :try_end_6
    .catch Landroid/os/DeadObjectException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 557
    :goto_9
    sget-object v2, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 558
    .line 559
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzQ:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 560
    .line 561
    const-string v4, "queryProductDetailsAsync got a remote exception (try to reconnect)."

    .line 562
    .line 563
    invoke-virtual {v1, v2, v3, v4, v0}, Lcom/android/billingclient/api/j;->K0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/C0;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    return-object v0

    .line 568
    :goto_a
    sget-object v2, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 569
    .line 570
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzQ:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 571
    .line 572
    const-string v4, "queryProductDetailsAsync got a remote exception (try to reconnect)."

    .line 573
    .line 574
    invoke-virtual {v1, v2, v3, v4, v0}, Lcom/android/billingclient/api/j;->K0(Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/C0;

    .line 575
    .line 576
    .line 577
    move-result-object v0

    .line 578
    return-object v0

    .line 579
    :cond_e
    const-string v3, ""

    .line 580
    .line 581
    new-instance v4, Lcom/android/billingclient/api/C0;

    .line 582
    .line 583
    const/4 v5, 0x0

    .line 584
    invoke-direct {v4, v5, v3, v0, v2}, Lcom/android/billingclient/api/C0;-><init>(ILjava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 585
    .line 586
    .line 587
    return-object v4
.end method

.method public l(Lcom/android/billingclient/api/F;Lcom/android/billingclient/api/B;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/android/billingclient/api/b0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/android/billingclient/api/b0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/B;Lcom/android/billingclient/api/F;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/f0;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Lcom/android/billingclient/api/f0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/B;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->J0()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 32
    .line 33
    const/4 v1, 0x7

    .line 34
    invoke-virtual {p0, v0, v1, p1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lcom/android/billingclient/api/G;

    .line 38
    .line 39
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-direct {v0, v1, v2}, Lcom/android/billingclient/api/G;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p2, p1, v0}, Lcom/android/billingclient/api/B;->onProductDetailsResponse(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/G;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method

.method public final l0(Lcom/google/android/gms/internal/play_billing/zzhx;JZ)V
    .locals 6

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 2
    .line 3
    iget v2, p0, Lcom/android/billingclient/api/j;->m:I

    .line 4
    .line 5
    move-object v1, p1

    .line 6
    move-wide v3, p2

    .line 7
    move v5, p4

    .line 8
    invoke-interface/range {v0 .. v5}, Lcom/android/billingclient/api/V0;->a(Lcom/google/android/gms/internal/play_billing/zzhx;IJZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    const-string p2, "BillingClient"

    .line 14
    .line 15
    const-string p3, "Unable to log."

    .line 16
    .line 17
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final m(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/D;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/android/billingclient/api/I;->b()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/android/billingclient/api/m0;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, p2, p1, v1}, Lcom/android/billingclient/api/m0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/D;Ljava/lang/String;Z)V

    .line 9
    .line 10
    .line 11
    new-instance v3, Lcom/android/billingclient/api/j0;

    .line 12
    .line 13
    invoke-direct {v3, p0, p2}, Lcom/android/billingclient/api/j0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/D;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->J0()Landroid/os/Handler;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    const-wide/16 v1, 0x7530

    .line 25
    .line 26
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 37
    .line 38
    const/16 v1, 0x9

    .line 39
    .line 40
    invoke-virtual {p0, v0, v1, p1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbt;->zzk()Lcom/google/android/gms/internal/play_billing/zzbt;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {p2, p1, v0}, Lcom/android/billingclient/api/D;->onQueryPurchasesResponse(Lcom/android/billingclient/api/o;Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void
.end method

.method public final m0(Lcom/google/android/gms/internal/play_billing/zzib;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 2
    .line 3
    iget v1, p0, Lcom/android/billingclient/api/j;->m:I

    .line 4
    .line 5
    invoke-interface {v0, p1, v1}, Lcom/android/billingclient/api/V0;->f(Lcom/google/android/gms/internal/play_billing/zzib;I)V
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
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public n(Landroid/app/Activity;Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/o;
    .locals 8
    .annotation build Lcom/android/billingclient/api/t1;
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    const-wide/16 v0, 0xbb8

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/j;->s0(J)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x10

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 14
    .line 15
    sget-object p2, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 16
    .line 17
    invoke-virtual {p0, p1, v1, p2}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 18
    .line 19
    .line 20
    return-object p2

    .line 21
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->y:Z

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    const-string p1, "BillingClient"

    .line 26
    .line 27
    const-string p2, "Current Play Store version doesn\'t support alternative billing only."

    .line 28
    .line 29
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzie;->zzan:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 33
    .line 34
    sget-object p2, Lcom/android/billingclient/api/X0;->D:Lcom/android/billingclient/api/o;

    .line 35
    .line 36
    invoke-virtual {p0, p1, v1, p2}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 37
    .line 38
    .line 39
    return-object p2

    .line 40
    :cond_1
    iget-object v6, p0, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    .line 41
    .line 42
    new-instance v0, Lcom/android/billingclient/api/zzay;

    .line 43
    .line 44
    invoke-direct {v0, p0, v6, p2}, Lcom/android/billingclient/api/zzay;-><init>(Lcom/android/billingclient/api/j;Landroid/os/Handler;Lcom/android/billingclient/api/e;)V

    .line 45
    .line 46
    .line 47
    new-instance v2, Lcom/android/billingclient/api/O1;

    .line 48
    .line 49
    invoke-direct {v2, p0, p2, p1, v0}, Lcom/android/billingclient/api/O1;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/e;Landroid/app/Activity;Landroid/os/ResultReceiver;)V

    .line 50
    .line 51
    .line 52
    new-instance v5, Lcom/android/billingclient/api/P1;

    .line 53
    .line 54
    invoke-direct {v5, p0, p2}, Lcom/android/billingclient/api/P1;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/e;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    const-wide/16 v3, 0x7530

    .line 62
    .line 63
    invoke-static/range {v2 .. v7}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-nez p1, :cond_2

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 74
    .line 75
    invoke-virtual {p0, p2, v1, p1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 76
    .line 77
    .line 78
    return-object p1

    .line 79
    :cond_2
    sget-object p1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 80
    .line 81
    return-object p1

    .line 82
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 83
    .line 84
    const-string p2, "Please provide a valid activity."

    .line 85
    .line 86
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p1
.end method

.method public final n0(Lcom/google/android/gms/internal/play_billing/zzie;Lcom/android/billingclient/api/o;I)V
    .locals 3

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/U0;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzil;->zza:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 4
    .line 5
    const/4 v1, 0x6

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {p1, v1, p2, v2, v0}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/zzfi;->zzm()Lcom/google/android/gms/internal/play_billing/zzfe;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zzhv;

    .line 16
    .line 17
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzjv;->zzc()Lcom/google/android/gms/internal/play_billing/zzjt;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-lez p3, :cond_0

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
    invoke-virtual {p2, v0}, Lcom/google/android/gms/internal/play_billing/zzjt;->zza(Z)Lcom/google/android/gms/internal/play_billing/zzjt;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/play_billing/zzjt;->zzl(I)Lcom/google/android/gms/internal/play_billing/zzjt;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/play_billing/zzhv;->zzo(Lcom/google/android/gms/internal/play_billing/zzjt;)Lcom/google/android/gms/internal/play_billing/zzhv;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j;->k0(Lcom/google/android/gms/internal/play_billing/zzhx;)V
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
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final n1()Lcom/android/billingclient/api/V0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    return-object v0
.end method

.method public o(Landroid/app/Activity;Lcom/android/billingclient/api/s;)Lcom/android/billingclient/api/o;
    .locals 8
    .annotation build Lcom/android/billingclient/api/v1;
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    const-wide/16 v0, 0xbb8

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/j;->s0(J)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x19

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzie;->zzb:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 14
    .line 15
    sget-object p2, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 16
    .line 17
    invoke-virtual {p0, p1, v1, p2}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 18
    .line 19
    .line 20
    return-object p2

    .line 21
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->z:Z

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    const-string p1, "BillingClient"

    .line 26
    .line 27
    const-string p2, "Current Play Store version doesn\'t support external offer."

    .line 28
    .line 29
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzie;->zzaE:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 33
    .line 34
    sget-object p2, Lcom/android/billingclient/api/X0;->t:Lcom/android/billingclient/api/o;

    .line 35
    .line 36
    invoke-virtual {p0, p1, v1, p2}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 37
    .line 38
    .line 39
    return-object p2

    .line 40
    :cond_1
    iget-object v6, p0, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    .line 41
    .line 42
    new-instance v0, Lcom/android/billingclient/api/zzaz;

    .line 43
    .line 44
    invoke-direct {v0, p0, v6, p2}, Lcom/android/billingclient/api/zzaz;-><init>(Lcom/android/billingclient/api/j;Landroid/os/Handler;Lcom/android/billingclient/api/s;)V

    .line 45
    .line 46
    .line 47
    new-instance v2, Lcom/android/billingclient/api/d0;

    .line 48
    .line 49
    invoke-direct {v2, p0, p2, p1, v0}, Lcom/android/billingclient/api/d0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/s;Landroid/app/Activity;Landroid/os/ResultReceiver;)V

    .line 50
    .line 51
    .line 52
    new-instance v5, Lcom/android/billingclient/api/e0;

    .line 53
    .line 54
    invoke-direct {v5, p0, p2}, Lcom/android/billingclient/api/e0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/s;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    const-wide/16 v3, 0x7530

    .line 62
    .line 63
    invoke-static/range {v2 .. v7}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-nez p1, :cond_2

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->M0()Lcom/android/billingclient/api/o;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzie;->zzy:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 74
    .line 75
    invoke-virtual {p0, p2, v1, p1}, Lcom/android/billingclient/api/j;->a1(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;)V

    .line 76
    .line 77
    .line 78
    return-object p1

    .line 79
    :cond_2
    sget-object p1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 80
    .line 81
    return-object p1

    .line 82
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 83
    .line 84
    const-string p2, "Please provide a valid activity."

    .line 85
    .line 86
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p1
.end method

.method public final o0(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/android/billingclient/api/j;->b:I

    .line 5
    .line 6
    const/4 v2, 0x3

    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v1, "BillingClient"

    .line 14
    .line 15
    iget v2, p0, Lcom/android/billingclient/api/j;->b:I

    .line 16
    .line 17
    invoke-static {v2}, Lcom/android/billingclient/api/j;->v0(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {p1}, Lcom/android/billingclient/api/j;->v0(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    new-instance v4, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v5, "Setting clientState from "

    .line 31
    .line 32
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, " to "

    .line 39
    .line 40
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iput p1, p0, Lcom/android/billingclient/api/j;->b:I

    .line 54
    .line 55
    monitor-exit v0

    .line 56
    return-void

    .line 57
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    throw p1
.end method

.method public final p(Landroid/app/Activity;Lcom/android/billingclient/api/w;Lcom/android/billingclient/api/x;)Lcom/android/billingclient/api/o;
    .locals 8

    .line 1
    const-wide/16 v0, 0xbb8

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/j;->s0(J)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "BillingClient"

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string p1, "Service disconnected."

    .line 12
    .line 13
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/j;->q:Z

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const-string p1, "Current client doesn\'t support showing in-app messages."

    .line 24
    .line 25
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lcom/android/billingclient/api/X0;->s:Lcom/android/billingclient/api/o;

    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_1
    const v0, 0x1020002

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    new-instance v2, Landroid/graphics/Rect;

    .line 43
    .line 44
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v2}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    .line 48
    .line 49
    .line 50
    new-instance v0, Landroid/os/Bundle;

    .line 51
    .line 52
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v3, "KEY_WINDOW_TOKEN"

    .line 56
    .line 57
    invoke-static {v0, v3, v1}, LH/l;->b(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/IBinder;)V

    .line 58
    .line 59
    .line 60
    iget v1, v2, Landroid/graphics/Rect;->left:I

    .line 61
    .line 62
    const-string v3, "KEY_DIMEN_LEFT"

    .line 63
    .line 64
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    iget v1, v2, Landroid/graphics/Rect;->top:I

    .line 68
    .line 69
    const-string v3, "KEY_DIMEN_TOP"

    .line 70
    .line 71
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    iget v1, v2, Landroid/graphics/Rect;->right:I

    .line 75
    .line 76
    const-string v3, "KEY_DIMEN_RIGHT"

    .line 77
    .line 78
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    iget v1, v2, Landroid/graphics/Rect;->bottom:I

    .line 82
    .line 83
    const-string v2, "KEY_DIMEN_BOTTOM"

    .line 84
    .line 85
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 89
    .line 90
    const-string v2, "playBillingLibraryVersion"

    .line 91
    .line 92
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 96
    .line 97
    if-eqz v1, :cond_2

    .line 98
    .line 99
    const-string v2, "playBillingLibraryWrapperVersion"

    .line 100
    .line 101
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :cond_2
    invoke-virtual {p2}, Lcom/android/billingclient/api/w;->b()Ljava/util/ArrayList;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    const-string v1, "KEY_CATEGORY_IDS"

    .line 109
    .line 110
    invoke-virtual {v0, v1, p2}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 111
    .line 112
    .line 113
    iget-object v6, p0, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    .line 114
    .line 115
    new-instance p2, Lcom/android/billingclient/api/zzax;

    .line 116
    .line 117
    invoke-direct {p2, p0, v6, p3}, Lcom/android/billingclient/api/zzax;-><init>(Lcom/android/billingclient/api/j;Landroid/os/Handler;Lcom/android/billingclient/api/x;)V

    .line 118
    .line 119
    .line 120
    new-instance v2, Lcom/android/billingclient/api/i0;

    .line 121
    .line 122
    invoke-direct {v2, p0, v0, p1, p2}, Lcom/android/billingclient/api/i0;-><init>(Lcom/android/billingclient/api/j;Landroid/os/Bundle;Landroid/app/Activity;Landroid/os/ResultReceiver;)V

    .line 123
    .line 124
    .line 125
    const/4 v5, 0x0

    .line 126
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    const-wide/16 v3, 0x1388

    .line 131
    .line 132
    invoke-static/range {v2 .. v7}, Lcom/android/billingclient/api/j;->B(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 133
    .line 134
    .line 135
    sget-object p1, Lcom/android/billingclient/api/X0;->i:Lcom/android/billingclient/api/o;

    .line 136
    .line 137
    return-object p1
.end method

.method public final declared-synchronized p0()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/j;->H:Ljava/util/concurrent/ExecutorService;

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
    iput-object v0, p0, Lcom/android/billingclient/api/j;->H:Ljava/util/concurrent/ExecutorService;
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
    monitor-exit p0

    .line 19
    throw v0
.end method

.method public q(Lcom/android/billingclient/api/k;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/android/billingclient/api/j;->q0(Lcom/android/billingclient/api/k;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final q0(Lcom/android/billingclient/api/k;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->u0()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lcom/android/billingclient/api/j;->L0(I)Lcom/android/billingclient/api/o;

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
    iget v1, p0, Lcom/android/billingclient/api/j;->b:I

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
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzK:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 33
    .line 34
    sget-object v2, Lcom/android/billingclient/api/X0;->d:Lcom/android/billingclient/api/o;

    .line 35
    .line 36
    invoke-virtual {p0, v1, v2, p2}, Lcom/android/billingclient/api/j;->n0(Lcom/google/android/gms/internal/play_billing/zzie;Lcom/android/billingclient/api/o;I)V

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
    iget v1, p0, Lcom/android/billingclient/api/j;->b:I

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
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzL:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 56
    .line 57
    sget-object v2, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 58
    .line 59
    invoke-virtual {p0, v1, v2, p2}, Lcom/android/billingclient/api/j;->n0(Lcom/google/android/gms/internal/play_billing/zzie;Lcom/android/billingclient/api/o;I)V

    .line 60
    .line 61
    .line 62
    monitor-exit v0

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    invoke-virtual {p0, v2}, Lcom/android/billingclient/api/j;->o0(I)V

    .line 65
    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    if-nez p2, :cond_3

    .line 69
    .line 70
    iput-object p1, p0, Lcom/android/billingclient/api/j;->G:Lcom/android/billingclient/api/k;

    .line 71
    .line 72
    const/4 p2, 0x0

    .line 73
    :cond_3
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->r0()V

    .line 74
    .line 75
    .line 76
    const-string v3, "BillingClient"

    .line 77
    .line 78
    const-string v4, "Starting in-app billing setup."

    .line 79
    .line 80
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v3, Lcom/android/billingclient/api/t0;

    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    invoke-direct {v3, p0, p1, p2, v4}, Lcom/android/billingclient/api/t0;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/k;ILcom/android/billingclient/api/D0;)V

    .line 87
    .line 88
    .line 89
    iput-object v3, p0, Lcom/android/billingclient/api/j;->j:Lcom/android/billingclient/api/t0;

    .line 90
    .line 91
    iget-object v3, p0, Lcom/android/billingclient/api/j;->j:Lcom/android/billingclient/api/t0;

    .line 92
    .line 93
    invoke-virtual {v3}, Lcom/android/billingclient/api/t0;->c()V

    .line 94
    .line 95
    .line 96
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    new-instance v0, Landroid/content/Intent;

    .line 98
    .line 99
    const-string v3, "com.android.vending.billing.InAppBillingService.BIND"

    .line 100
    .line 101
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    const-string v3, "com.android.vending"

    .line 105
    .line 106
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 107
    .line 108
    .line 109
    iget-object v3, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 110
    .line 111
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v3, v0, v1}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    if-eqz v3, :cond_a

    .line 120
    .line 121
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-nez v5, :cond_a

    .line 126
    .line 127
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    check-cast v3, Landroid/content/pm/ResolveInfo;

    .line 132
    .line 133
    iget-object v3, v3, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 134
    .line 135
    if-eqz v3, :cond_9

    .line 136
    .line 137
    iget-object v5, v3, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v3, v3, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 140
    .line 141
    const-string v6, "com.android.vending"

    .line 142
    .line 143
    invoke-static {v5, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v6

    .line 147
    if-eqz v6, :cond_8

    .line 148
    .line 149
    if-eqz v3, :cond_8

    .line 150
    .line 151
    new-instance v6, Landroid/content/ComponentName;

    .line 152
    .line 153
    invoke-direct {v6, v5, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    new-instance v3, Landroid/content/Intent;

    .line 157
    .line 158
    invoke-direct {v3, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3, v6}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 162
    .line 163
    .line 164
    iget-object v0, p0, Lcom/android/billingclient/api/j;->c:Ljava/lang/String;

    .line 165
    .line 166
    const-string v5, "playBillingLibraryVersion"

    .line 167
    .line 168
    invoke-virtual {v3, v5, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 169
    .line 170
    .line 171
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 172
    .line 173
    monitor-enter v0

    .line 174
    :try_start_1
    iget v5, p0, Lcom/android/billingclient/api/j;->b:I

    .line 175
    .line 176
    const/4 v6, 0x2

    .line 177
    if-ne v5, v6, :cond_4

    .line 178
    .line 179
    invoke-virtual {p0, p2}, Lcom/android/billingclient/api/j;->L0(I)Lcom/android/billingclient/api/o;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    monitor-exit v0

    .line 184
    goto/16 :goto_4

    .line 185
    .line 186
    :catchall_1
    move-exception p1

    .line 187
    goto :goto_2

    .line 188
    :cond_4
    iget v5, p0, Lcom/android/billingclient/api/j;->b:I

    .line 189
    .line 190
    if-eq v5, v2, :cond_5

    .line 191
    .line 192
    const-string v1, "BillingClient"

    .line 193
    .line 194
    const-string v2, "Client state no longer CONNECTING, returning service disconnected."

    .line 195
    .line 196
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzba:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 200
    .line 201
    sget-object v2, Lcom/android/billingclient/api/X0;->j:Lcom/android/billingclient/api/o;

    .line 202
    .line 203
    invoke-virtual {p0, v1, v2, p2}, Lcom/android/billingclient/api/j;->n0(Lcom/google/android/gms/internal/play_billing/zzie;Lcom/android/billingclient/api/o;I)V

    .line 204
    .line 205
    .line 206
    monitor-exit v0

    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :cond_5
    iget-object v5, p0, Lcom/android/billingclient/api/j;->j:Lcom/android/billingclient/api/t0;

    .line 210
    .line 211
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 212
    if-lez p2, :cond_6

    .line 213
    .line 214
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 215
    .line 216
    const/16 v6, 0x1d

    .line 217
    .line 218
    if-lt v0, v6, :cond_6

    .line 219
    .line 220
    iget-object v0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 221
    .line 222
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->A()Ljava/util/concurrent/ExecutorService;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    invoke-static {v0, v3, v2, v6, v5}, Lcom/android/billingclient/api/i;->a(Landroid/content/Context;Landroid/content/Intent;ILjava/util/concurrent/Executor;Landroid/content/ServiceConnection;)Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    goto :goto_1

    .line 231
    :cond_6
    iget-object v0, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 232
    .line 233
    invoke-virtual {v0, v3, v5, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    :goto_1
    if-eqz v0, :cond_7

    .line 238
    .line 239
    const-string p2, "BillingClient"

    .line 240
    .line 241
    const-string v0, "Service was bonded successfully."

    .line 242
    .line 243
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    move-object p2, v4

    .line 247
    goto :goto_4

    .line 248
    :cond_7
    const-string v0, "BillingClient"

    .line 249
    .line 250
    const-string v2, "Connection to Billing service is blocked."

    .line 251
    .line 252
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzM:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 253
    .line 254
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    goto :goto_3

    .line 258
    :goto_2
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 259
    throw p1

    .line 260
    :cond_8
    const-string v0, "BillingClient"

    .line 261
    .line 262
    const-string v2, "The device doesn\'t have valid Play Store."

    .line 263
    .line 264
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzN:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 265
    .line 266
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    goto :goto_3

    .line 270
    :cond_9
    const-string v0, "BillingClient"

    .line 271
    .line 272
    const-string v2, "The device doesn\'t have valid Play Store."

    .line 273
    .line 274
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzN:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 275
    .line 276
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    goto :goto_3

    .line 280
    :cond_a
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzie;->zzO:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 281
    .line 282
    :goto_3
    invoke-virtual {p0, v1}, Lcom/android/billingclient/api/j;->o0(I)V

    .line 283
    .line 284
    .line 285
    const-string v0, "BillingClient"

    .line 286
    .line 287
    const-string v1, "Billing service unavailable on device."

    .line 288
    .line 289
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    sget-object v0, Lcom/android/billingclient/api/X0;->b:Lcom/android/billingclient/api/o;

    .line 293
    .line 294
    invoke-virtual {p0, v3, v0, p2}, Lcom/android/billingclient/api/j;->n0(Lcom/google/android/gms/internal/play_billing/zzie;Lcom/android/billingclient/api/o;I)V

    .line 295
    .line 296
    .line 297
    move-object p2, v0

    .line 298
    :goto_4
    if-eqz p2, :cond_b

    .line 299
    .line 300
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/k;->onBillingSetupFinished(Lcom/android/billingclient/api/o;)V

    .line 301
    .line 302
    .line 303
    :cond_b
    return-void

    .line 304
    :goto_5
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 305
    throw p1
.end method

.method public final q1(Lcom/android/billingclient/api/o;)Lcom/android/billingclient/api/o;
    .locals 2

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
    return-object p1

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/android/billingclient/api/j;->e:Landroid/os/Handler;

    .line 9
    .line 10
    new-instance v1, Lcom/android/billingclient/api/S;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, Lcom/android/billingclient/api/S;-><init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/o;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public final r(Landroid/content/Context;Lcom/android/billingclient/api/E;Lcom/android/billingclient/api/z;Lcom/android/billingclient/api/M;Ljava/lang/String;Lcom/android/billingclient/api/V0;Lcom/android/billingclient/api/h$b;)V
    .locals 8
    .param p4    # Lcom/android/billingclient/api/M;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p6    # Lcom/android/billingclient/api/V0;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzis;->zzc()Lcom/google/android/gms/internal/play_billing/zziq;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zzs(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 14
    .line 15
    .line 16
    iget-object p5, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz p5, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zzt(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p5, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {p5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p5

    .line 29
    invoke-virtual {p1, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zzq(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 30
    .line 31
    .line 32
    iget-object p5, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 33
    .line 34
    invoke-virtual {p5}, Ljava/lang/Long;->longValue()J

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    invoke-virtual {p1, v1, v2}, Lcom/google/android/gms/internal/play_billing/zziq;->zzn(J)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 39
    .line 40
    .line 41
    iget-boolean p5, p7, Lcom/android/billingclient/api/h$b;->m:Z

    .line 42
    .line 43
    invoke-virtual {p1, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zzr(Z)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 44
    .line 45
    .line 46
    sget p5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 47
    .line 48
    invoke-virtual {p1, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zza(I)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 49
    .line 50
    .line 51
    const-wide/32 v1, 0x2e0d0066

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v1, v2}, Lcom/google/android/gms/internal/play_billing/zziq;->zzp(J)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 55
    .line 56
    .line 57
    const/4 p5, 0x0

    .line 58
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iget-object v2, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 65
    .line 66
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v1, v2, p5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iget v1, v1, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 75
    .line 76
    invoke-virtual {p1, v1}, Lcom/google/android/gms/internal/play_billing/zziq;->zzl(I)Lcom/google/android/gms/internal/play_billing/zziq;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :catchall_0
    move-exception v1

    .line 81
    const-string v2, "Error getting app version code."

    .line 82
    .line 83
    invoke-static {v0, v2, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    if-eqz p6, :cond_1

    .line 87
    .line 88
    iput-object p6, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    iget-object p6, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zzis;

    .line 98
    .line 99
    new-instance v1, Lcom/android/billingclient/api/Z0;

    .line 100
    .line 101
    invoke-direct {v1, p6, p1}, Lcom/android/billingclient/api/Z0;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/zzis;)V

    .line 102
    .line 103
    .line 104
    iput-object v1, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 105
    .line 106
    :goto_1
    if-nez p2, :cond_2

    .line 107
    .line 108
    const-string p1, "Billing client should have a valid listener but the provided is null."

    .line 109
    .line 110
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    :cond_2
    new-instance p1, Lcom/android/billingclient/api/I1;

    .line 114
    .line 115
    iget-object v2, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 116
    .line 117
    const/4 v5, 0x0

    .line 118
    iget-object v7, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 119
    .line 120
    const/4 v4, 0x0

    .line 121
    move-object v1, p1

    .line 122
    move-object v3, p2

    .line 123
    move-object v6, p4

    .line 124
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/I1;-><init>(Landroid/content/Context;Lcom/android/billingclient/api/E;Lcom/android/billingclient/api/c1;Lcom/android/billingclient/api/n0;Lcom/android/billingclient/api/M;Lcom/android/billingclient/api/V0;)V

    .line 125
    .line 126
    .line 127
    iput-object p1, p0, Lcom/android/billingclient/api/j;->f:Lcom/android/billingclient/api/I1;

    .line 128
    .line 129
    iput-object p3, p0, Lcom/android/billingclient/api/j;->D:Lcom/android/billingclient/api/z;

    .line 130
    .line 131
    if-eqz p4, :cond_3

    .line 132
    .line 133
    const/4 p5, 0x1

    .line 134
    :cond_3
    iput-boolean p5, p0, Lcom/android/billingclient/api/j;->F:Z

    .line 135
    .line 136
    iget-boolean p1, p7, Lcom/android/billingclient/api/h$b;->m:Z

    .line 137
    .line 138
    iput-boolean p1, p0, Lcom/android/billingclient/api/j;->E:Z

    .line 139
    .line 140
    return-void
.end method

.method public final r0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/j;->j:Lcom/android/billingclient/api/t0;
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
    iget-object v2, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/android/billingclient/api/j;->j:Lcom/android/billingclient/api/t0;

    .line 12
    .line 13
    invoke-virtual {v2, v3}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 14
    .line 15
    .line 16
    :try_start_2
    iput-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 17
    .line 18
    iput-object v1, p0, Lcom/android/billingclient/api/j;->j:Lcom/android/billingclient/api/t0;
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
    invoke-static {v3, v4, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 29
    .line 30
    .line 31
    :try_start_4
    iput-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 32
    .line 33
    iput-object v1, p0, Lcom/android/billingclient/api/j;->j:Lcom/android/billingclient/api/t0;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_2
    move-exception v2

    .line 37
    iput-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 38
    .line 39
    iput-object v1, p0, Lcom/android/billingclient/api/j;->j:Lcom/android/billingclient/api/t0;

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

.method public final s(Landroid/content/Context;Lcom/android/billingclient/api/E;Lcom/android/billingclient/api/z;Lcom/android/billingclient/api/n0;Ljava/lang/String;Lcom/android/billingclient/api/V0;Lcom/android/billingclient/api/h$b;)V
    .locals 8
    .param p4    # Lcom/android/billingclient/api/n0;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p6    # Lcom/android/billingclient/api/V0;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzis;->zzc()Lcom/google/android/gms/internal/play_billing/zziq;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zzs(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 14
    .line 15
    .line 16
    iget-object p5, p0, Lcom/android/billingclient/api/j;->d:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz p5, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zzt(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p5, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {p5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p5

    .line 29
    invoke-virtual {p1, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zzq(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 30
    .line 31
    .line 32
    iget-object p5, p0, Lcom/android/billingclient/api/j;->I:Ljava/lang/Long;

    .line 33
    .line 34
    invoke-virtual {p5}, Ljava/lang/Long;->longValue()J

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    invoke-virtual {p1, v1, v2}, Lcom/google/android/gms/internal/play_billing/zziq;->zzn(J)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 39
    .line 40
    .line 41
    iget-boolean p5, p7, Lcom/android/billingclient/api/h$b;->m:Z

    .line 42
    .line 43
    invoke-virtual {p1, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zzr(Z)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 44
    .line 45
    .line 46
    sget p5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 47
    .line 48
    invoke-virtual {p1, p5}, Lcom/google/android/gms/internal/play_billing/zziq;->zza(I)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 49
    .line 50
    .line 51
    const-wide/32 v1, 0x2e0d0066

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v1, v2}, Lcom/google/android/gms/internal/play_billing/zziq;->zzp(J)Lcom/google/android/gms/internal/play_billing/zziq;

    .line 55
    .line 56
    .line 57
    const/4 p5, 0x0

    .line 58
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iget-object v2, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 65
    .line 66
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v1, v2, p5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iget v1, v1, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 75
    .line 76
    invoke-virtual {p1, v1}, Lcom/google/android/gms/internal/play_billing/zziq;->zzl(I)Lcom/google/android/gms/internal/play_billing/zziq;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :catchall_0
    move-exception v1

    .line 81
    const-string v2, "Error getting app version code."

    .line 82
    .line 83
    invoke-static {v0, v2, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    if-eqz p6, :cond_1

    .line 87
    .line 88
    iput-object p6, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    iget-object p6, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/zzfe;->zze()Lcom/google/android/gms/internal/play_billing/zzfi;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zzis;

    .line 98
    .line 99
    new-instance v1, Lcom/android/billingclient/api/Z0;

    .line 100
    .line 101
    invoke-direct {v1, p6, p1}, Lcom/android/billingclient/api/Z0;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/zzis;)V

    .line 102
    .line 103
    .line 104
    iput-object v1, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 105
    .line 106
    :goto_1
    if-nez p2, :cond_2

    .line 107
    .line 108
    const-string p1, "Billing client should have a valid listener but the provided is null."

    .line 109
    .line 110
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    :cond_2
    new-instance p1, Lcom/android/billingclient/api/I1;

    .line 114
    .line 115
    iget-object v2, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 116
    .line 117
    const/4 v6, 0x0

    .line 118
    iget-object v7, p0, Lcom/android/billingclient/api/j;->h:Lcom/android/billingclient/api/V0;

    .line 119
    .line 120
    const/4 v4, 0x0

    .line 121
    move-object v1, p1

    .line 122
    move-object v3, p2

    .line 123
    move-object v5, p4

    .line 124
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/I1;-><init>(Landroid/content/Context;Lcom/android/billingclient/api/E;Lcom/android/billingclient/api/c1;Lcom/android/billingclient/api/n0;Lcom/android/billingclient/api/M;Lcom/android/billingclient/api/V0;)V

    .line 125
    .line 126
    .line 127
    iput-object p1, p0, Lcom/android/billingclient/api/j;->f:Lcom/android/billingclient/api/I1;

    .line 128
    .line 129
    iput-object p3, p0, Lcom/android/billingclient/api/j;->D:Lcom/android/billingclient/api/z;

    .line 130
    .line 131
    if-eqz p4, :cond_3

    .line 132
    .line 133
    const/4 p5, 0x1

    .line 134
    :cond_3
    iput-boolean p5, p0, Lcom/android/billingclient/api/j;->F:Z

    .line 135
    .line 136
    iget-object p1, p0, Lcom/android/billingclient/api/j;->g:Landroid/content/Context;

    .line 137
    .line 138
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    iget-boolean p1, p7, Lcom/android/billingclient/api/h$b;->m:Z

    .line 142
    .line 143
    iput-boolean p1, p0, Lcom/android/billingclient/api/j;->E:Z

    .line 144
    .line 145
    return-void
.end method

.method public final s0(J)Z
    .locals 3

    .line 1
    const-string p1, "BillingClient"

    .line 2
    .line 3
    :try_start_0
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v0, 0x1d

    .line 6
    .line 7
    if-ge p2, v0, :cond_0

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-wide/16 v0, 0xbb8

    .line 13
    .line 14
    :goto_0
    const/4 p2, 0x1

    .line 15
    invoke-virtual {p0, p2}, Lcom/android/billingclient/api/j;->N0(I)Lcom/google/android/gms/internal/play_billing/zzcz;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 20
    .line 21
    invoke-interface {p2, v0, v1, v2}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Lcom/android/billingclient/api/o;

    .line 26
    .line 27
    invoke-virtual {p2}, Lcom/android/billingclient/api/o;->c()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/android/billingclient/api/o;->c()I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v1, "Reconnection succeeded with result: "

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :catch_0
    move-exception p2

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    invoke-virtual {p2}, Lcom/android/billingclient/api/o;->c()I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    new-instance v0, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v1, "Reconnection failed with result: "

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :goto_1
    instance-of v0, p2, Ljava/lang/InterruptedException;

    .line 86
    .line 87
    if-eqz v0, :cond_2

    .line 88
    .line 89
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 94
    .line 95
    .line 96
    :cond_2
    const-string v0, "Error during reconnection attempt: "

    .line 97
    .line 98
    invoke-static {p1, v0, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    :goto_2
    invoke-virtual {p0}, Lcom/android/billingclient/api/j;->u0()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    return p1
.end method

.method public final t(Landroid/app/Activity;Lcom/android/billingclient/api/n;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/android/billingclient/api/j;->j(Landroid/app/Activity;Lcom/android/billingclient/api/n;)Lcom/android/billingclient/api/o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/android/billingclient/api/o;->c()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final t0(J)Z
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lcom/android/billingclient/api/j;->J:Lcom/google/android/gms/internal/play_billing/zzbl;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/zzbi;->zzb(Lcom/google/android/gms/internal/play_billing/zzbl;)Lcom/google/android/gms/internal/play_billing/zzbi;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v0, 0x1

    .line 10
    const-wide/16 v3, 0x7530

    .line 11
    .line 12
    move-wide v6, v3

    .line 13
    const/4 v5, 0x1

    .line 14
    :goto_0
    const/4 v8, 0x3

    .line 15
    const-string v9, "BillingClient"

    .line 16
    .line 17
    if-gt v5, v8, :cond_5

    .line 18
    .line 19
    const-wide/16 v10, 0x0

    .line 20
    .line 21
    :try_start_0
    invoke-static {v10, v11, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 22
    .line 23
    .line 24
    move-result-wide v6

    .line 25
    cmp-long v0, v6, v10

    .line 26
    .line 27
    if-gtz v0, :cond_0

    .line 28
    .line 29
    const-string v0, "No time remaining for reconnection attempt."

    .line 30
    .line 31
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual/range {p0 .. p0}, Lcom/android/billingclient/api/j;->u0()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    return v0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    invoke-virtual {v1, v5}, Lcom/android/billingclient/api/j;->N0(I)Lcom/google/android/gms/internal/play_billing/zzcz;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sget-object v12, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 46
    .line 47
    invoke-interface {v0, v6, v7, v12}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lcom/android/billingclient/api/o;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/android/billingclient/api/o;->c()I

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-nez v6, :cond_1

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/android/billingclient/api/o;->c()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    new-instance v6, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v7, "Reconnection succeeded with result: "

    .line 69
    .line 70
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual/range {p0 .. p0}, Lcom/android/billingclient/api/j;->u0()Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    return v0

    .line 88
    :cond_1
    invoke-virtual {v0}, Lcom/android/billingclient/api/o;->c()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    new-instance v6, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v7, "Reconnection failed with result: "

    .line 98
    .line 99
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 110
    .line 111
    .line 112
    goto :goto_2

    .line 113
    :goto_1
    instance-of v6, v0, Ljava/lang/InterruptedException;

    .line 114
    .line 115
    if-eqz v6, :cond_2

    .line 116
    .line 117
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    invoke-virtual {v6}, Ljava/lang/Thread;->interrupt()V

    .line 122
    .line 123
    .line 124
    :cond_2
    const-string v6, "Error during reconnection attempt: "

    .line 125
    .line 126
    invoke-static {v9, v6, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    :goto_2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 130
    .line 131
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/play_billing/zzbi;->zza(Ljava/util/concurrent/TimeUnit;)J

    .line 132
    .line 133
    .line 134
    move-result-wide v6

    .line 135
    sub-long v6, v3, v6

    .line 136
    .line 137
    add-int/lit8 v12, v5, -0x1

    .line 138
    .line 139
    int-to-double v12, v12

    .line 140
    const-wide/high16 v14, 0x4000000000000000L    # 2.0

    .line 141
    .line 142
    invoke-static {v14, v15, v12, v13}, Ljava/lang/Math;->pow(DD)D

    .line 143
    .line 144
    .line 145
    move-result-wide v12

    .line 146
    double-to-long v12, v12

    .line 147
    const-wide/16 v14, 0x3e8

    .line 148
    .line 149
    mul-long v12, v12, v14

    .line 150
    .line 151
    cmp-long v14, v6, v12

    .line 152
    .line 153
    if-gez v14, :cond_3

    .line 154
    .line 155
    const-string v0, "Reconnection failed due to timeout limit reached."

    .line 156
    .line 157
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual/range {p0 .. p0}, Lcom/android/billingclient/api/j;->u0()Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    return v0

    .line 165
    :cond_3
    if-ge v5, v8, :cond_4

    .line 166
    .line 167
    cmp-long v8, v12, v10

    .line 168
    .line 169
    if-lez v8, :cond_4

    .line 170
    .line 171
    :try_start_1
    invoke-static {v12, v13}, Ljava/lang/Thread;->sleep(J)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/play_billing/zzbi;->zza(Ljava/util/concurrent/TimeUnit;)J

    .line 175
    .line 176
    .line 177
    move-result-wide v6
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 178
    sub-long v6, v3, v6

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :catch_1
    move-exception v0

    .line 182
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    .line 187
    .line 188
    .line 189
    const-string v2, "Error sleeping during reconnection attempt: "

    .line 190
    .line 191
    invoke-static {v9, v2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 192
    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_4
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 196
    .line 197
    goto/16 :goto_0

    .line 198
    .line 199
    :cond_5
    :goto_4
    const-string v0, "Max retries reached."

    .line 200
    .line 201
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual/range {p0 .. p0}, Lcom/android/billingclient/api/j;->u0()Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    return v0
.end method

.method public final u(J)V
    .locals 1

    .line 1
    new-instance v0, Lcom/android/billingclient/api/zzbq;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/android/billingclient/api/zzbq;-><init>(J)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/j;->q(Lcom/android/billingclient/api/k;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final u0()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/android/billingclient/api/j;->b:I

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x0

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/android/billingclient/api/j;->i:Lcom/google/android/gms/internal/play_billing/zzam;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/android/billingclient/api/j;->j:Lcom/android/billingclient/api/t0;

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
