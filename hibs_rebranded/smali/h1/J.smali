.class public abstract Lh1/J;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "AddedAbstractMethod"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh1/J$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static F(Landroid/content/Context;Landroidx/work/a;)V
    .locals 0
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

    .line 1
    invoke-static {p0, p1}, Li1/T;->F(Landroid/content/Context;Landroidx/work/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static G()Z
    .locals 1

    .line 1
    invoke-static {}, Li1/T;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static p()Lh1/J;
    .locals 2
    .annotation build Lf/O;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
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
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v1, "WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider."

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method

.method public static q(Landroid/content/Context;)Lh1/J;
    .locals 0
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

    .line 1
    invoke-static {p0}, Li1/T;->M(Landroid/content/Context;)Li1/T;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public abstract A(Lh1/K;)LWc/i;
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
.end method

.method public abstract B(Ljava/lang/String;)Lcom/google/common/util/concurrent/ListenableFuture;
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
.end method

.method public abstract C(Ljava/lang/String;)LWc/i;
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
.end method

.method public abstract D(Ljava/lang/String;)Landroidx/lifecycle/LiveData;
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
.end method

.method public abstract E(Lh1/K;)Landroidx/lifecycle/LiveData;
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
.end method

.method public abstract H()Lh1/x;
    .annotation build Lf/O;
    .end annotation
.end method

.method public abstract I(Lh1/L;)Lcom/google/common/util/concurrent/ListenableFuture;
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
.end method

.method public final a(Ljava/lang/String;Lh1/k;Lh1/v;)Lh1/G;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lh1/k;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Lh1/v;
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

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lh1/J;->b(Ljava/lang/String;Lh1/k;Ljava/util/List;)Lh1/G;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract b(Ljava/lang/String;Lh1/k;Ljava/util/List;)Lh1/G;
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
.end method

.method public final c(Lh1/v;)Lh1/G;
    .locals 0
    .param p1    # Lh1/v;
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

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lh1/J;->d(Ljava/util/List;)Lh1/G;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract d(Ljava/util/List;)Lh1/G;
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
.end method

.method public abstract e()Lh1/x;
    .annotation build Lf/O;
    .end annotation
.end method

.method public abstract f(Ljava/lang/String;)Lh1/x;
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

    .annotation build Lf/O;
    .end annotation
.end method

.method public abstract g(Ljava/lang/String;)Lh1/x;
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
.end method

.method public abstract h(Ljava/util/UUID;)Lh1/x;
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
.end method

.method public abstract i(Ljava/util/UUID;)Landroid/app/PendingIntent;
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
.end method

.method public final j(Lh1/L;)Lh1/x;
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
            "workRequest"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lh1/J;->k(Ljava/util/List;)Lh1/x;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract k(Ljava/util/List;)Lh1/x;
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
.end method

.method public abstract l(Ljava/lang/String;Lh1/j;Lh1/A;)Lh1/x;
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
.end method

.method public m(Ljava/lang/String;Lh1/k;Lh1/v;)Lh1/x;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lh1/k;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Lh1/v;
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

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lh1/J;->n(Ljava/lang/String;Lh1/k;Ljava/util/List;)Lh1/x;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract n(Ljava/lang/String;Lh1/k;Ljava/util/List;)Lh1/x;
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
.end method

.method public abstract o()Landroidx/work/a;
    .annotation build Lf/O;
    .end annotation
.end method

.method public abstract r()Lcom/google/common/util/concurrent/ListenableFuture;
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
.end method

.method public abstract s()Landroidx/lifecycle/LiveData;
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
.end method

.method public abstract t(Ljava/util/UUID;)Lcom/google/common/util/concurrent/ListenableFuture;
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
.end method

.method public abstract u(Ljava/util/UUID;)LWc/i;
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
.end method

.method public abstract v(Ljava/util/UUID;)Landroidx/lifecycle/LiveData;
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
.end method

.method public abstract w(Lh1/K;)Lcom/google/common/util/concurrent/ListenableFuture;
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
.end method

.method public abstract x(Ljava/lang/String;)Lcom/google/common/util/concurrent/ListenableFuture;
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
.end method

.method public abstract y(Ljava/lang/String;)LWc/i;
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
.end method

.method public abstract z(Ljava/lang/String;)Landroidx/lifecycle/LiveData;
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
.end method
