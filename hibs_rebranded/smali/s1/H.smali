.class public Ls1/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# static fields
.field public static final g:Ljava/lang/String;


# instance fields
.field public final a:Lt1/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt1/c<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Landroid/content/Context;

.field public final c:Lr1/w;

.field public final d:Landroidx/work/d;

.field public final e:Lh1/m;

.field public final f:Lu1/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "WorkForegroundRunnable"

    .line 2
    .line 3
    invoke-static {v0}, Lh1/s;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ls1/H;->g:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lr1/w;Landroidx/work/d;Lh1/m;Lu1/c;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lr1/w;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Landroidx/work/d;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p4    # Lh1/m;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p5    # Lu1/c;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LambdaLast"
        }
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "workSpec",
            "worker",
            "foregroundUpdater",
            "taskExecutor"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lt1/c;->u()Lt1/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Ls1/H;->a:Lt1/c;

    .line 9
    .line 10
    iput-object p1, p0, Ls1/H;->b:Landroid/content/Context;

    .line 11
    .line 12
    iput-object p2, p0, Ls1/H;->c:Lr1/w;

    .line 13
    .line 14
    iput-object p3, p0, Ls1/H;->d:Landroidx/work/d;

    .line 15
    .line 16
    iput-object p4, p0, Ls1/H;->e:Lh1/m;

    .line 17
    .line 18
    iput-object p5, p0, Ls1/H;->f:Lu1/c;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic a(Ls1/H;Lt1/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ls1/H;->c(Lt1/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/ListenableFuture<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Ls1/H;->a:Lt1/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic c(Lt1/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls1/H;->a:Lt1/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lt1/a;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ls1/H;->d:Landroidx/work/d;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/work/d;->d()Lcom/google/common/util/concurrent/ListenableFuture;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Lt1/c;->r(Lcom/google/common/util/concurrent/ListenableFuture;)Z

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p1, v0}, Lt1/a;->cancel(Z)Z

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public run()V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnsafeExperimentalUsageError"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls1/H;->c:Lr1/w;

    .line 2
    .line 3
    iget-boolean v0, v0, Lr1/w;->q:Z

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x1f

    .line 10
    .line 11
    if-lt v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Lt1/c;->u()Lt1/c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Ls1/H;->f:Lu1/c;

    .line 19
    .line 20
    invoke-interface {v1}, Lu1/c;->a()Ljava/util/concurrent/Executor;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Ls1/G;

    .line 25
    .line 26
    invoke-direct {v2, p0, v0}, Ls1/G;-><init>(Ls1/H;Lt1/c;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    new-instance v1, Ls1/H$a;

    .line 33
    .line 34
    invoke-direct {v1, p0, v0}, Ls1/H$a;-><init>(Ls1/H;Lt1/c;)V

    .line 35
    .line 36
    .line 37
    iget-object v2, p0, Ls1/H;->f:Lu1/c;

    .line 38
    .line 39
    invoke-interface {v2}, Lu1/c;->a()Ljava/util/concurrent/Executor;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v1, v2}, Lt1/a;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    :goto_0
    iget-object v0, p0, Ls1/H;->a:Lt1/c;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-virtual {v0, v1}, Lt1/c;->p(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    return-void
.end method
