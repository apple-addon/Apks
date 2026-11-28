.class public final Landroidx/work/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/work/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/util/concurrent/Executor;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public b:Lh1/M;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public c:Lh1/o;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public d:Ljava/util/concurrent/Executor;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public e:Lh1/b;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public f:Lh1/D;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public g:Lh0/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/e<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public h:Lh0/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/e<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public i:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x4

    .line 2
    iput v0, p0, Landroidx/work/a$a;->j:I

    const v0, 0x7fffffff

    .line 3
    iput v0, p0, Landroidx/work/a$a;->l:I

    const/16 v0, 0x14

    .line 4
    iput v0, p0, Landroidx/work/a$a;->m:I

    .line 5
    invoke-static {}, Lh1/c;->c()I

    move-result v0

    iput v0, p0, Landroidx/work/a$a;->n:I

    return-void
.end method

.method public constructor <init>(Landroidx/work/a;)V
    .locals 1
    .param p1    # Landroidx/work/a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    const-string v0, "configuration"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x4

    .line 7
    iput v0, p0, Landroidx/work/a$a;->j:I

    const v0, 0x7fffffff

    .line 8
    iput v0, p0, Landroidx/work/a$a;->l:I

    const/16 v0, 0x14

    .line 9
    iput v0, p0, Landroidx/work/a$a;->m:I

    .line 10
    invoke-static {}, Lh1/c;->c()I

    move-result v0

    iput v0, p0, Landroidx/work/a$a;->n:I

    .line 11
    invoke-virtual {p1}, Landroidx/work/a;->d()Ljava/util/concurrent/Executor;

    move-result-object v0

    iput-object v0, p0, Landroidx/work/a$a;->a:Ljava/util/concurrent/Executor;

    .line 12
    invoke-virtual {p1}, Landroidx/work/a;->n()Lh1/M;

    move-result-object v0

    iput-object v0, p0, Landroidx/work/a$a;->b:Lh1/M;

    .line 13
    invoke-virtual {p1}, Landroidx/work/a;->f()Lh1/o;

    move-result-object v0

    iput-object v0, p0, Landroidx/work/a$a;->c:Lh1/o;

    .line 14
    invoke-virtual {p1}, Landroidx/work/a;->m()Ljava/util/concurrent/Executor;

    move-result-object v0

    iput-object v0, p0, Landroidx/work/a$a;->d:Ljava/util/concurrent/Executor;

    .line 15
    invoke-virtual {p1}, Landroidx/work/a;->a()Lh1/b;

    move-result-object v0

    iput-object v0, p0, Landroidx/work/a$a;->e:Lh1/b;

    .line 16
    invoke-virtual {p1}, Landroidx/work/a;->j()I

    move-result v0

    iput v0, p0, Landroidx/work/a$a;->j:I

    .line 17
    invoke-virtual {p1}, Landroidx/work/a;->i()I

    move-result v0

    iput v0, p0, Landroidx/work/a$a;->k:I

    .line 18
    invoke-virtual {p1}, Landroidx/work/a;->g()I

    move-result v0

    iput v0, p0, Landroidx/work/a$a;->l:I

    .line 19
    invoke-virtual {p1}, Landroidx/work/a;->h()I

    move-result v0

    iput v0, p0, Landroidx/work/a$a;->m:I

    .line 20
    invoke-virtual {p1}, Landroidx/work/a;->k()Lh1/D;

    move-result-object v0

    iput-object v0, p0, Landroidx/work/a$a;->f:Lh1/D;

    .line 21
    invoke-virtual {p1}, Landroidx/work/a;->e()Lh0/e;

    move-result-object v0

    iput-object v0, p0, Landroidx/work/a$a;->g:Lh0/e;

    .line 22
    invoke-virtual {p1}, Landroidx/work/a;->l()Lh0/e;

    move-result-object v0

    iput-object v0, p0, Landroidx/work/a$a;->h:Lh0/e;

    .line 23
    invoke-virtual {p1}, Landroidx/work/a;->c()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Landroidx/work/a$a;->i:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final A(Lh1/o;)V
    .locals 0
    .param p1    # Lh1/o;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/work/a$a;->c:Lh1/o;

    .line 2
    .line 3
    return-void
.end method

.method public final B(II)Landroidx/work/a$a;
    .locals 2
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    sub-int v0, p2, p1

    .line 2
    .line 3
    const/16 v1, 0x3e8

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iput p1, p0, Landroidx/work/a$a;->k:I

    .line 8
    .line 9
    iput p2, p0, Landroidx/work/a$a;->l:I

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string p2, "WorkManager needs a range of at least 1000 job ids."

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1
.end method

.method public final C(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/work/a$a;->j:I

    .line 2
    .line 3
    return-void
.end method

.method public final D(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/work/a$a;->l:I

    .line 2
    .line 3
    return-void
.end method

.method public final E(I)Landroidx/work/a$a;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    if-lt p1, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x32

    .line 6
    .line 7
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iput p1, p0, Landroidx/work/a$a;->m:I

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string v0, "WorkManager needs to be able to schedule at least 20 jobs in JobScheduler."

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public final F(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/work/a$a;->m:I

    .line 2
    .line 3
    return-void
.end method

.method public final G(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/work/a$a;->k:I

    .line 2
    .line 3
    return-void
.end method

.method public final H(I)Landroidx/work/a$a;
    .locals 0
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iput p1, p0, Landroidx/work/a$a;->j:I

    .line 2
    .line 3
    return-object p0
.end method

.method public final I(Lh1/D;)Landroidx/work/a$a;
    .locals 1
    .param p1    # Lh1/D;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "runnableScheduler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/work/a$a;->f:Lh1/D;

    .line 7
    .line 8
    return-object p0
.end method

.method public final J(Lh1/D;)V
    .locals 0
    .param p1    # Lh1/D;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/work/a$a;->f:Lh1/D;

    .line 2
    .line 3
    return-void
.end method

.method public final K(Lh0/e;)Landroidx/work/a$a;
    .locals 1
    .param p1    # Lh0/e;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh0/e<",
            "Ljava/lang/Throwable;",
            ">;)",
            "Landroidx/work/a$a;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "schedulingExceptionHandler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/work/a$a;->h:Lh0/e;

    .line 7
    .line 8
    return-object p0
.end method

.method public final L(Lh0/e;)V
    .locals 0
    .param p1    # Lh0/e;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh0/e<",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/work/a$a;->h:Lh0/e;

    .line 2
    .line 3
    return-void
.end method

.method public final M(Ljava/util/concurrent/Executor;)Landroidx/work/a$a;
    .locals 1
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "taskExecutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/work/a$a;->d:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    return-object p0
.end method

.method public final N(Ljava/util/concurrent/Executor;)V
    .locals 0
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/work/a$a;->d:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-void
.end method

.method public final O(Lh1/M;)Landroidx/work/a$a;
    .locals 1
    .param p1    # Lh1/M;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "workerFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/work/a$a;->b:Lh1/M;

    .line 7
    .line 8
    return-object p0
.end method

.method public final P(Lh1/M;)V
    .locals 0
    .param p1    # Lh1/M;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/work/a$a;->b:Lh1/M;

    .line 2
    .line 3
    return-void
.end method

.method public final a()Landroidx/work/a;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, Landroidx/work/a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroidx/work/a;-><init>(Landroidx/work/a$a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final b()Lh1/b;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/a$a;->e:Lh1/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/work/a$a;->n:I

    .line 2
    .line 3
    return v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/a$a;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/a$a;->a:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Lh0/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh0/e<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/a$a;->g:Lh0/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Lh1/o;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/a$a;->c:Lh1/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/work/a$a;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public final i()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/work/a$a;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public final j()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/work/a$a;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public final k()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/work/a$a;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public final l()Lh1/D;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/a$a;->f:Lh1/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()Lh0/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh0/e<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/a$a;->h:Lh0/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/a$a;->d:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()Lh1/M;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/a$a;->b:Lh1/M;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p(Lh1/b;)Landroidx/work/a$a;
    .locals 1
    .param p1    # Lh1/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "clock"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/work/a$a;->e:Lh1/b;

    .line 7
    .line 8
    return-object p0
.end method

.method public final q(Lh1/b;)V
    .locals 0
    .param p1    # Lh1/b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/work/a$a;->e:Lh1/b;

    .line 2
    .line 3
    return-void
.end method

.method public final r(I)Landroidx/work/a$a;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iput p1, p0, Landroidx/work/a$a;->n:I

    .line 7
    .line 8
    return-object p0
.end method

.method public final s(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/work/a$a;->n:I

    .line 2
    .line 3
    return-void
.end method

.method public final t(Ljava/lang/String;)Landroidx/work/a$a;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "processName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/work/a$a;->i:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public final u(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/work/a$a;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final v(Ljava/util/concurrent/Executor;)Landroidx/work/a$a;
    .locals 1
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "executor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/work/a$a;->a:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    return-object p0
.end method

.method public final w(Ljava/util/concurrent/Executor;)V
    .locals 0
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/work/a$a;->a:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-void
.end method

.method public final x(Lh0/e;)Landroidx/work/a$a;
    .locals 1
    .param p1    # Lh0/e;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh0/e<",
            "Ljava/lang/Throwable;",
            ">;)",
            "Landroidx/work/a$a;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "exceptionHandler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/work/a$a;->g:Lh0/e;

    .line 7
    .line 8
    return-object p0
.end method

.method public final y(Lh0/e;)V
    .locals 0
    .param p1    # Lh0/e;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh0/e<",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/work/a$a;->g:Lh0/e;

    .line 2
    .line 3
    return-void
.end method

.method public final z(Lh1/o;)Landroidx/work/a$a;
    .locals 1
    .param p1    # Lh1/o;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "inputMergerFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/work/a$a;->c:Lh1/o;

    .line 7
    .line 8
    return-object p0
.end method
