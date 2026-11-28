.class public Li1/T;
.super Lh1/J;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li1/T$c;
    }
.end annotation

.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# static fields
.field public static final l:Ljava/lang/String;

.field public static final m:I = 0x16

.field public static final n:I = 0x17

.field public static final o:I = 0x18

.field public static final p:Ljava/lang/String; = "androidx.work.multiprocess.RemoteWorkManagerClient"

.field public static q:Li1/T;

.field public static r:Li1/T;

.field public static final s:Ljava/lang/Object;


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroidx/work/a;

.field public c:Landroidx/work/impl/WorkDatabase;

.field public d:Lu1/c;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Li1/w;",
            ">;"
        }
    .end annotation
.end field

.field public f:Li1/u;

.field public g:Ls1/v;

.field public h:Z

.field public i:Landroid/content/BroadcastReceiver$PendingResult;

.field public volatile j:Lw1/e;

.field public final k:Lp1/n;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "WorkManagerImpl"

    .line 2
    .line 3
    invoke-static {v0}, Lh1/s;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Li1/T;->l:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput-object v0, Li1/T;->q:Li1/T;

    .line 11
    .line 12
    sput-object v0, Li1/T;->r:Li1/T;

    .line 13
    .line 14
    new-instance v0, Ljava/lang/Object;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v0, Li1/T;->s:Ljava/lang/Object;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/a;Lu1/c;Landroidx/work/impl/WorkDatabase;Ljava/util/List;Li1/u;Lp1/n;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroidx/work/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Lu1/c;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p4    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p5    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p6    # Li1/u;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p7    # Lp1/n;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "configuration",
            "workTaskExecutor",
            "workDatabase",
            "schedulers",
            "processor",
            "trackers"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/work/a;",
            "Lu1/c;",
            "Landroidx/work/impl/WorkDatabase;",
            "Ljava/util/List<",
            "Li1/w;",
            ">;",
            "Li1/u;",
            "Lp1/n;",
            ")V"
        }
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lh1/J;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Li1/T;->h:Z

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v1, 0x18

    .line 14
    .line 15
    if-lt v0, v1, :cond_1

    .line 16
    .line 17
    invoke-static {p1}, Li1/T$c;->a(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p2, "Cannot initialize WorkManager in direct boot mode"

    .line 27
    .line 28
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1

    .line 32
    :cond_1
    :goto_0
    new-instance v0, Lh1/s$a;

    .line 33
    .line 34
    invoke-virtual {p2}, Landroidx/work/a;->j()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-direct {v0, v1}, Lh1/s$a;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, Lh1/s;->h(Lh1/s;)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Li1/T;->a:Landroid/content/Context;

    .line 45
    .line 46
    iput-object p3, p0, Li1/T;->d:Lu1/c;

    .line 47
    .line 48
    iput-object p4, p0, Li1/T;->c:Landroidx/work/impl/WorkDatabase;

    .line 49
    .line 50
    iput-object p6, p0, Li1/T;->f:Li1/u;

    .line 51
    .line 52
    iput-object p7, p0, Li1/T;->k:Lp1/n;

    .line 53
    .line 54
    iput-object p2, p0, Li1/T;->b:Landroidx/work/a;

    .line 55
    .line 56
    iput-object p5, p0, Li1/T;->e:Ljava/util/List;

    .line 57
    .line 58
    new-instance p6, Ls1/v;

    .line 59
    .line 60
    invoke-direct {p6, p4}, Ls1/v;-><init>(Landroidx/work/impl/WorkDatabase;)V

    .line 61
    .line 62
    .line 63
    iput-object p6, p0, Li1/T;->g:Ls1/v;

    .line 64
    .line 65
    iget-object p4, p0, Li1/T;->f:Li1/u;

    .line 66
    .line 67
    invoke-interface {p3}, Lu1/c;->c()Lu1/a;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    iget-object p6, p0, Li1/T;->c:Landroidx/work/impl/WorkDatabase;

    .line 72
    .line 73
    invoke-static {p5, p4, p3, p6, p2}, Li1/z;->g(Ljava/util/List;Li1/u;Ljava/util/concurrent/Executor;Landroidx/work/impl/WorkDatabase;Landroidx/work/a;)V

    .line 74
    .line 75
    .line 76
    iget-object p2, p0, Li1/T;->d:Lu1/c;

    .line 77
    .line 78
    new-instance p3, Landroidx/work/impl/utils/ForceStopRunnable;

    .line 79
    .line 80
    invoke-direct {p3, p1, p0}, Landroidx/work/impl/utils/ForceStopRunnable;-><init>(Landroid/content/Context;Li1/T;)V

    .line 81
    .line 82
    .line 83
    invoke-interface {p2, p3}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public static F(Landroid/content/Context;Landroidx/work/a;)V
    .locals 3
    .param p0    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # Landroidx/work/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "context",
            "configuration"
        }
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    sget-object v0, Li1/T;->s:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Li1/T;->q:Li1/T;

    .line 5
    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    sget-object v2, Li1/T;->r:Li1/T;

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string p1, "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    if-nez v1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object v1, Li1/T;->r:Li1/T;

    .line 30
    .line 31
    if-nez v1, :cond_2

    .line 32
    .line 33
    invoke-static {p0, p1}, Landroidx/work/impl/a;->d(Landroid/content/Context;Landroidx/work/a;)Li1/T;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    sput-object p0, Li1/T;->r:Li1/T;

    .line 38
    .line 39
    :cond_2
    sget-object p0, Li1/T;->r:Li1/T;

    .line 40
    .line 41
    sput-object p0, Li1/T;->q:Li1/T;

    .line 42
    .line 43
    :cond_3
    monitor-exit v0

    .line 44
    return-void

    .line 45
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p0
.end method

.method public static G()Z
    .locals 1
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    invoke-static {}, Li1/T;->L()Li1/T;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public static L()Li1/T;
    .locals 2
    .annotation build Lf/Q;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Li1/T;->s:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Li1/T;->q:Li1/T;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-object v1

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v1, Li1/T;->r:Li1/T;

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-object v1

    .line 16
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v1
.end method

.method public static M(Landroid/content/Context;)Li1/T;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "context"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    sget-object v0, Li1/T;->s:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, Li1/T;->L()Li1/T;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    instance-of v1, p0, Landroidx/work/a$c;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    move-object v1, p0

    .line 19
    check-cast v1, Landroidx/work/a$c;

    .line 20
    .line 21
    invoke-interface {v1}, Landroidx/work/a$c;->getWorkManagerConfiguration()Landroidx/work/a;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {p0, v1}, Li1/T;->F(Landroid/content/Context;Landroidx/work/a;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Li1/T;->M(Landroid/content/Context;)Li1/T;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    const-string v1, "WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider."

    .line 38
    .line 39
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :cond_1
    :goto_0
    monitor-exit v0

    .line 44
    return-object v1

    .line 45
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p0
.end method

.method public static X(Li1/T;)V
    .locals 1
    .param p0    # Li1/T;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "delegate"
        }
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    sget-object v0, Li1/T;->s:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sput-object p0, Li1/T;->q:Li1/T;

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw p0
.end method


# virtual methods
.method public A(Lh1/K;)LWc/i;
    .locals 2
    .param p1    # Lh1/K;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workQuery"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/K;",
            ")",
            "LWc/i<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->T()Lr1/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Li1/T;->d:Lu1/c;

    .line 8
    .line 9
    invoke-interface {v1}, Lu1/c;->b()LRc/N;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {p1}, Ls1/y;->b(Lh1/K;)LY0/h;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {v0, v1, p1}, Lr1/h;->a(Lr1/g;LRc/N;LY0/h;)LWc/i;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public B(Ljava/lang/String;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "uniqueWorkName"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/common/util/concurrent/ListenableFuture<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Ls1/B;->d(Li1/T;Ljava/lang/String;)Ls1/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Li1/T;->d:Lu1/c;

    .line 6
    .line 7
    invoke-interface {v0}, Lu1/c;->c()Lu1/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ls1/B;->f()Lcom/google/common/util/concurrent/ListenableFuture;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public C(Ljava/lang/String;)LWc/i;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "uniqueWorkName"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LWc/i<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Li1/T;->d:Lu1/c;

    .line 8
    .line 9
    invoke-interface {v1}, Lu1/c;->b()LRc/N;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1, p1}, Lr1/y;->c(Lr1/x;LRc/N;Ljava/lang/String;)LWc/i;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public D(Ljava/lang/String;)Landroidx/lifecycle/LiveData;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "uniqueWorkName"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lr1/x;->A(Ljava/lang/String;)Landroidx/lifecycle/LiveData;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-object v0, Lr1/w;->A:Lp/a;

    .line 12
    .line 13
    iget-object v1, p0, Li1/T;->d:Lu1/c;

    .line 14
    .line 15
    invoke-static {p1, v0, v1}, Ls1/n;->a(Landroidx/lifecycle/LiveData;Lp/a;Lu1/c;)Landroidx/lifecycle/LiveData;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public E(Lh1/K;)Landroidx/lifecycle/LiveData;
    .locals 2
    .param p1    # Lh1/K;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workQuery"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/K;",
            ")",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->T()Lr1/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1}, Ls1/y;->b(Lh1/K;)LY0/h;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, p1}, Lr1/g;->a(LY0/h;)Landroidx/lifecycle/LiveData;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lr1/w;->A:Lp/a;

    .line 16
    .line 17
    iget-object v1, p0, Li1/T;->d:Lu1/c;

    .line 18
    .line 19
    invoke-static {p1, v0, v1}, Ls1/n;->a(Landroidx/lifecycle/LiveData;Lp/a;Lu1/c;)Landroidx/lifecycle/LiveData;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public H()Lh1/x;
    .locals 2
    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Ls1/x;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls1/x;-><init>(Li1/T;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Li1/T;->d:Lu1/c;

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ls1/x;->a()Lh1/x;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public I(Lh1/L;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 0
    .param p1    # Lh1/L;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "request"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/L;",
            ")",
            "Lcom/google/common/util/concurrent/ListenableFuture<",
            "Lh1/J$a;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Li1/a0;->g(Li1/T;Lh1/L;)Lcom/google/common/util/concurrent/ListenableFuture;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public J(Ljava/lang/String;Lh1/j;Lh1/A;)Li1/C;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lh1/j;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Lh1/A;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "uniqueWorkName",
            "existingPeriodicWorkPolicy",
            "periodicWork"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    sget-object v0, Lh1/j;->b:Lh1/j;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    sget-object p2, Lh1/k;->b:Lh1/k;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p2, Lh1/k;->a:Lh1/k;

    .line 9
    .line 10
    :goto_0
    new-instance v0, Li1/C;

    .line 11
    .line 12
    invoke-static {p3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    invoke-direct {v0, p0, p1, p2, p3}, Li1/C;-><init>(Li1/T;Ljava/lang/String;Lh1/k;Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public K()Landroid/content/Context;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public N()Ls1/v;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->g:Ls1/v;

    .line 2
    .line 3
    return-object v0
.end method

.method public O()Li1/u;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->f:Li1/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public P()Lw1/e;
    .locals 3
    .annotation build Lf/Q;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->j:Lw1/e;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    sget-object v0, Li1/T;->s:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Li1/T;->j:Lw1/e;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Li1/T;->a0()V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Li1/T;->j:Lw1/e;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Li1/T;->b:Landroidx/work/a;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroidx/work/a;->c()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-string v1, "Invalid multiprocess configuration. Define an `implementation` dependency on :work:work-multiprocess library"

    .line 33
    .line 34
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v2

    .line 40
    :catchall_0
    move-exception v1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :goto_0
    monitor-exit v0

    .line 43
    goto :goto_2

    .line 44
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    throw v1

    .line 46
    :cond_2
    :goto_2
    iget-object v0, p0, Li1/T;->j:Lw1/e;

    .line 47
    .line 48
    return-object v0
.end method

.method public Q()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Li1/w;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public R()Lp1/n;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->k:Lp1/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public S()Landroidx/work/impl/WorkDatabase;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    return-object v0
.end method

.method public T(Ljava/util/List;)Landroidx/lifecycle/LiveData;
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workSpecIds"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lr1/x;->L(Ljava/util/List;)Landroidx/lifecycle/LiveData;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-object v0, Lr1/w;->A:Lp/a;

    .line 12
    .line 13
    iget-object v1, p0, Li1/T;->d:Lu1/c;

    .line 14
    .line 15
    invoke-static {p1, v0, v1}, Ls1/n;->a(Landroidx/lifecycle/LiveData;Lp/a;Lu1/c;)Landroidx/lifecycle/LiveData;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public U()Lu1/c;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->d:Lu1/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public V()V
    .locals 2
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    sget-object v0, Li1/T;->s:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, Li1/T;->h:Z

    .line 6
    .line 7
    iget-object v1, p0, Li1/T;->i:Landroid/content/BroadcastReceiver$PendingResult;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, Li1/T;->i:Landroid/content/BroadcastReceiver$PendingResult;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v1
.end method

.method public W()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Li1/T;->K()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lm1/l;->b(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0}, Li1/T;->S()Landroidx/work/impl/WorkDatabase;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Lr1/x;->t()I

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Li1/T;->o()Landroidx/work/a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0}, Li1/T;->S()Landroidx/work/impl/WorkDatabase;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p0}, Li1/T;->Q()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {v0, v1, v2}, Li1/z;->h(Landroidx/work/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public Y(Landroid/content/BroadcastReceiver$PendingResult;)V
    .locals 2
    .param p1    # Landroid/content/BroadcastReceiver$PendingResult;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rescheduleReceiverResult"
        }
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    sget-object v0, Li1/T;->s:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Li1/T;->i:Landroid/content/BroadcastReceiver$PendingResult;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    iput-object p1, p0, Li1/T;->i:Landroid/content/BroadcastReceiver$PendingResult;

    .line 15
    .line 16
    iget-boolean v1, p0, Li1/T;->h:Z

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, Li1/T;->i:Landroid/content/BroadcastReceiver$PendingResult;

    .line 25
    .line 26
    :cond_1
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw p1
.end method

.method public Z(Lr1/o;)V
    .locals 4
    .param p1    # Lr1/o;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "id"
        }
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->d:Lu1/c;

    .line 2
    .line 3
    new-instance v1, Ls1/C;

    .line 4
    .line 5
    iget-object v2, p0, Li1/T;->f:Li1/u;

    .line 6
    .line 7
    new-instance v3, Li1/A;

    .line 8
    .line 9
    invoke-direct {v3, p1}, Li1/A;-><init>(Lr1/o;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-direct {v1, v2, v3, p1}, Ls1/C;-><init>(Li1/u;Li1/A;Z)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final a0()V
    .locals 6

    .line 1
    :try_start_0
    const-string v0, "androidx.work.multiprocess.RemoteWorkManagerClient"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x2

    .line 8
    new-array v2, v1, [Ljava/lang/Class;

    .line 9
    .line 10
    const-class v3, Landroid/content/Context;

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    aput-object v3, v2, v4

    .line 14
    .line 15
    const-class v3, Li1/T;

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    aput-object v3, v2, v5

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-array v1, v1, [Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v2, p0, Li1/T;->a:Landroid/content/Context;

    .line 27
    .line 28
    aput-object v2, v1, v4

    .line 29
    .line 30
    aput-object p0, v1, v5

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lw1/e;

    .line 37
    .line 38
    iput-object v0, p0, Li1/T;->j:Lw1/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    invoke-static {}, Lh1/s;->e()Lh1/s;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    sget-object v2, Li1/T;->l:Ljava/lang/String;

    .line 47
    .line 48
    const-string v3, "Unable to initialize multi-process support"

    .line 49
    .line 50
    invoke-virtual {v1, v2, v3, v0}, Lh1/s;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    return-void
.end method

.method public b(Ljava/lang/String;Lh1/k;Ljava/util/List;)Lh1/G;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lh1/k;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "uniqueWorkName",
            "existingWorkPolicy",
            "work"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lh1/k;",
            "Ljava/util/List<",
            "Lh1/v;",
            ">;)",
            "Lh1/G;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Li1/C;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1, p2, p3}, Li1/C;-><init>(Li1/T;Ljava/lang/String;Lh1/k;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    const-string p2, "beginUniqueWork needs at least one OneTimeWorkRequest."

    .line 16
    .line 17
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public d(Ljava/util/List;)Lh1/G;
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "work"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lh1/v;",
            ">;)",
            "Lh1/G;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Li1/C;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Li1/C;-><init>(Li1/T;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    const-string v0, "beginWith needs at least one OneTimeWorkRequest."

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public e()Lh1/x;
    .locals 2
    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p0}, Ls1/b;->b(Li1/T;)Ls1/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Li1/T;->d:Lu1/c;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ls1/b;->f()Lh1/x;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public f(Ljava/lang/String;)Lh1/x;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "tag"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p1, p0}, Ls1/b;->e(Ljava/lang/String;Li1/T;)Ls1/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Li1/T;->d:Lu1/c;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ls1/b;->f()Lh1/x;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public g(Ljava/lang/String;)Lh1/x;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "uniqueWorkName"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, p0, v0}, Ls1/b;->d(Ljava/lang/String;Li1/T;Z)Ls1/b;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Li1/T;->d:Lu1/c;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ls1/b;->f()Lh1/x;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public h(Ljava/util/UUID;)Lh1/x;
    .locals 1
    .param p1    # Ljava/util/UUID;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "id"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p1, p0}, Ls1/b;->c(Ljava/util/UUID;Li1/T;)Ls1/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Li1/T;->d:Lu1/c;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ls1/b;->f()Lh1/x;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public i(Ljava/util/UUID;)Landroid/app/PendingIntent;
    .locals 3
    .param p1    # Ljava/util/UUID;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "id"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Landroidx/work/impl/foreground/a;->e(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v1, 0x1f

    .line 14
    .line 15
    if-lt v0, v1, :cond_0

    .line 16
    .line 17
    const/high16 v0, 0xa000000

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/high16 v0, 0x8000000

    .line 21
    .line 22
    :goto_0
    iget-object v1, p0, Li1/T;->a:Landroid/content/Context;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-static {v1, v2, p1, v0}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public k(Ljava/util/List;)Lh1/x;
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "requests"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lh1/L;",
            ">;)",
            "Lh1/x;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Li1/C;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Li1/C;-><init>(Li1/T;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Li1/C;->c()Lh1/x;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string v0, "enqueue needs at least one WorkRequest."

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1
.end method

.method public l(Ljava/lang/String;Lh1/j;Lh1/A;)Lh1/x;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lh1/j;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Lh1/A;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "uniqueWorkName",
            "existingPeriodicWorkPolicy",
            "periodicWork"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    sget-object v0, Lh1/j;->c:Lh1/j;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, p1, p3}, Li1/a0;->d(Li1/T;Ljava/lang/String;Lh1/L;)Lh1/x;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Li1/T;->J(Ljava/lang/String;Lh1/j;Lh1/A;)Li1/C;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Li1/C;->c()Lh1/x;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public n(Ljava/lang/String;Lh1/k;Ljava/util/List;)Lh1/x;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lh1/k;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "uniqueWorkName",
            "existingWorkPolicy",
            "work"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lh1/k;",
            "Ljava/util/List<",
            "Lh1/v;",
            ">;)",
            "Lh1/x;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Li1/C;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Li1/C;-><init>(Li1/T;Ljava/lang/String;Lh1/k;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Li1/C;->c()Lh1/x;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public o()Landroidx/work/a;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->b:Landroidx/work/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public r()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/ListenableFuture<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {}, Lt1/c;->u()Lt1/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Li1/T;->g:Ls1/v;

    .line 6
    .line 7
    iget-object v2, p0, Li1/T;->d:Lu1/c;

    .line 8
    .line 9
    new-instance v3, Li1/T$a;

    .line 10
    .line 11
    invoke-direct {v3, p0, v0, v1}, Li1/T$a;-><init>(Li1/T;Lt1/c;Ls1/v;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v2, v3}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public s()Landroidx/lifecycle/LiveData;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->g:Ls1/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Ls1/v;->c()Landroidx/lifecycle/LiveData;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public t(Ljava/util/UUID;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1
    .param p1    # Ljava/util/UUID;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "id"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            ")",
            "Lcom/google/common/util/concurrent/ListenableFuture<",
            "Lh1/I;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Ls1/B;->c(Li1/T;Ljava/util/UUID;)Ls1/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Li1/T;->d:Lu1/c;

    .line 6
    .line 7
    invoke-interface {v0}, Lu1/c;->c()Lu1/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ls1/B;->f()Lcom/google/common/util/concurrent/ListenableFuture;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public u(Ljava/util/UUID;)LWc/i;
    .locals 1
    .param p1    # Ljava/util/UUID;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "id"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            ")",
            "LWc/i<",
            "Lh1/I;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-virtual {p0}, Li1/T;->S()Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p1}, Lr1/y;->b(Lr1/x;Ljava/util/UUID;)LWc/i;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public v(Ljava/util/UUID;)Landroidx/lifecycle/LiveData;
    .locals 2
    .param p1    # Ljava/util/UUID;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "id"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            ")",
            "Landroidx/lifecycle/LiveData<",
            "Lh1/I;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {v0, p1}, Lr1/x;->L(Ljava/util/List;)Landroidx/lifecycle/LiveData;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Li1/T$b;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Li1/T$b;-><init>(Li1/T;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Li1/T;->d:Lu1/c;

    .line 25
    .line 26
    invoke-static {p1, v0, v1}, Ls1/n;->a(Landroidx/lifecycle/LiveData;Lp/a;Lu1/c;)Landroidx/lifecycle/LiveData;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public w(Lh1/K;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1
    .param p1    # Lh1/K;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workQuery"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/K;",
            ")",
            "Lcom/google/common/util/concurrent/ListenableFuture<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Ls1/B;->e(Li1/T;Lh1/K;)Ls1/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Li1/T;->d:Lu1/c;

    .line 6
    .line 7
    invoke-interface {v0}, Lu1/c;->c()Lu1/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ls1/B;->f()Lcom/google/common/util/concurrent/ListenableFuture;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public x(Ljava/lang/String;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "tag"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/common/util/concurrent/ListenableFuture<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Ls1/B;->b(Li1/T;Ljava/lang/String;)Ls1/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Li1/T;->d:Lu1/c;

    .line 6
    .line 7
    invoke-interface {v0}, Lu1/c;->c()Lu1/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ls1/B;->f()Lcom/google/common/util/concurrent/ListenableFuture;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public y(Ljava/lang/String;)LWc/i;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "tag"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LWc/i<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Li1/T;->d:Lu1/c;

    .line 8
    .line 9
    invoke-interface {v1}, Lu1/c;->b()LRc/N;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1, p1}, Lr1/y;->d(Lr1/x;LRc/N;Ljava/lang/String;)LWc/i;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public z(Ljava/lang/String;)Landroidx/lifecycle/LiveData;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "tag"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/T;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lr1/x;->E(Ljava/lang/String;)Landroidx/lifecycle/LiveData;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-object v0, Lr1/w;->A:Lp/a;

    .line 12
    .line 13
    iget-object v1, p0, Li1/T;->d:Lu1/c;

    .line 14
    .line 15
    invoke-static {p1, v0, v1}, Ls1/n;->a(Landroidx/lifecycle/LiveData;Lp/a;Lu1/c;)Landroidx/lifecycle/LiveData;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
