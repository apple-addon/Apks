.class public final LVe/l;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TResult:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LVe/F;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LVe/F;

    invoke-direct {v0}, LVe/F;-><init>()V

    iput-object v0, p0, LVe/l;->a:LVe/F;

    return-void
.end method

.method public constructor <init>(LE5/b;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LVe/F;

    invoke-direct {v0}, LVe/F;-><init>()V

    iput-object v0, p0, LVe/l;->a:LVe/F;

    new-instance v0, LPe/d;

    invoke-direct {v0, p0}, LPe/d;-><init>(LVe/l;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    new-instance p0, LM0/k;

    invoke-direct {p0, p1, v0}, LM0/k;-><init>(LE5/b;LVe/h;)V

    .line 4
    sget-object v0, LVe/m;->a:LVe/E;

    iget-object p1, p1, LE5/b;->a:Ljava/lang/Object;

    check-cast p1, LVe/F;

    invoke-virtual {p1, v0, p0}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iget-object p0, p0, LVe/l;->a:LVe/F;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LVe/F;->t(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTResult;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LVe/l;->a:LVe/F;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LVe/F;->r(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object p0, p0, LVe/l;->a:LVe/F;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-string v0, "Exception must not be null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LVe/F;->a:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v0

    .line 14
    :try_start_0
    iget-boolean v1, p0, LVe/F;->c:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    monitor-exit v0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x1

    .line 23
    iput-boolean v1, p0, LVe/F;->c:Z

    .line 24
    .line 25
    iput-object p1, p0, LVe/F;->f:Ljava/lang/Exception;

    .line 26
    .line 27
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    iget-object p1, p0, LVe/F;->b:LVe/C;

    .line 29
    .line 30
    invoke-virtual {p1, p0}, LVe/C;->b(LVe/k;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw p0
.end method

.method public final d(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LVe/l;->a:LVe/F;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LVe/F;->s(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
