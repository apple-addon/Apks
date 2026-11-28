.class public final synthetic LJ4/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/k;

.field public final synthetic b:LJ4/k$a;

.field public final synthetic c:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic d:LJ4/k$b;

.field public final synthetic e:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public synthetic constructor <init>(LJ4/k;LJ4/k$a;Ljava/util/concurrent/atomic/AtomicBoolean;LJ4/k$b;Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/i;->a:LJ4/k;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/i;->b:LJ4/k$a;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/i;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/i;->d:LJ4/k$b;

    .line 11
    .line 12
    iput-object p5, p0, LJ4/i;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LJ4/i;->a:LJ4/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/i;->b:LJ4/k$a;

    .line 7
    .line 8
    invoke-interface {v1}, LJ4/k$a;->run()LZf/q;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, LJ4/j;

    .line 13
    .line 14
    iget-object v3, p0, LJ4/i;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    .line 16
    iget-object v4, p0, LJ4/i;->d:LJ4/k$b;

    .line 17
    .line 18
    iget-object p0, p0, LJ4/i;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 19
    .line 20
    invoke-direct {v2, v0, v3, v4, p0}, LJ4/j;-><init>(LJ4/k;Ljava/util/concurrent/atomic/AtomicBoolean;LJ4/k$b;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 21
    .line 22
    .line 23
    sget-object p0, LZf/h;->INSTANCE:LZf/h;

    .line 24
    .line 25
    invoke-interface {v1, v2, p0}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
