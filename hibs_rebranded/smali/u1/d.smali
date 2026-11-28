.class public Lu1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu1/c;


# annotations
.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# instance fields
.field public final a:Ls1/z;

.field public final b:LRc/N;

.field public final c:Landroid/os/Handler;

.field public final d:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;)V
    .locals 2
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "backgroundExecutor"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lu1/d;->c:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v0, Lu1/d$a;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lu1/d$a;-><init>(Lu1/d;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lu1/d;->d:Ljava/util/concurrent/Executor;

    .line 21
    .line 22
    new-instance v0, Ls1/z;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Ls1/z;-><init>(Ljava/util/concurrent/Executor;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lu1/d;->a:Ls1/z;

    .line 28
    .line 29
    invoke-static {v0}, LRc/A0;->c(Ljava/util/concurrent/Executor;)LRc/N;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lu1/d;->b:LRc/N;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public a()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Lu1/d;->d:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LRc/N;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Lu1/d;->b:LRc/N;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic c()Lu1/a;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lu1/d;->e()Ls1/z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public synthetic d(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lu1/b;->a(Lu1/c;Ljava/lang/Runnable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e()Ls1/z;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Lu1/d;->a:Ls1/z;

    .line 2
    .line 3
    return-object v0
.end method
