.class public final LVe/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/B;


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:Ljava/lang/Object;

.field public final c:LVe/e;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;LVe/e;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LVe/v;->b:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p1, p0, LVe/v;->a:Ljava/util/concurrent/Executor;

    .line 12
    .line 13
    iput-object p2, p0, LVe/v;->c:LVe/e;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LVe/k;)V
    .locals 2

    .line 1
    iget-object v0, p0, LVe/v;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    iget-object v0, p0, LVe/v;->a:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    new-instance v1, LRe/f1;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, LRe/f1;-><init>(LVe/v;LVe/k;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw p0
.end method
