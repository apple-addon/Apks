.class public final LJh/b;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "MusicApp"

# interfaces
.implements Lzh/h;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "LAh/b;",
        ">;",
        "Lzh/h<",
        "TT;>;",
        "LAh/b;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x5455abeb2f86e01aL


# instance fields
.field public final a:LDh/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/e<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:LDh/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/e<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LFh/a$d;


# direct methods
.method public constructor <init>(LDh/e;LDh/e;)V
    .locals 1

    .line 1
    sget-object v0, LFh/a;->c:LFh/a$d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LJh/b;->a:LDh/e;

    .line 7
    .line 8
    iput-object p2, p0, LJh/b;->b:LDh/e;

    .line 9
    .line 10
    iput-object v0, p0, LJh/b;->c:LFh/a$d;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LEh/b;->o(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    sget-object v0, LEh/b;->DISPOSED:LEh/b;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object p0, p0, LJh/b;->c:LFh/a$d;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final dispose()V
    .locals 0

    .line 1
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LAh/b;

    .line 6
    .line 7
    invoke-static {p0}, LEh/b;->g(LAh/b;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    sget-object v0, LEh/b;->DISPOSED:LEh/b;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object p0, p0, LJh/b;->b:LDh/e;

    .line 7
    .line 8
    invoke-interface {p0, p1}, LDh/e;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LBh/a;

    .line 17
    .line 18
    filled-new-array {p1, p0}, [Ljava/lang/Throwable;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {v0, p0}, LBh/a;-><init>([Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    sget-object v0, LEh/b;->DISPOSED:LEh/b;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object p0, p0, LJh/b;->a:LDh/e;

    .line 7
    .line 8
    invoke-interface {p0, p1}, LDh/e;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
