.class public Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/sync/SyncClientImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "InternalSyncClientListener"
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/CountDownLatch;

.field public final synthetic b:Lio/objectbox/sync/SyncClientImpl;


# direct methods
.method public constructor <init>(Lio/objectbox/sync/SyncClientImpl;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->b:Lio/objectbox/sync/SyncClientImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    iput-object p1, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->a:Ljava/util/concurrent/CountDownLatch;

    return-void
.end method

.method public synthetic constructor <init>(Lio/objectbox/sync/SyncClientImpl;Lio/objectbox/sync/SyncClientImpl$a;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;-><init>(Lio/objectbox/sync/SyncClientImpl;)V

    return-void
.end method


# virtual methods
.method public a(J)Z
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->a:Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, v1}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 6
    .line 7
    .line 8
    move-result p1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return p1

    .line 10
    :catch_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->b:Lio/objectbox/sync/SyncClientImpl;

    .line 2
    .line 3
    invoke-static {v0}, Lio/objectbox/sync/SyncClientImpl;->k(Lio/objectbox/sync/SyncClientImpl;)Lga/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Lga/c;->d()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->b:Lio/objectbox/sync/SyncClientImpl;

    .line 2
    .line 3
    const-wide/16 v1, 0x14

    .line 4
    .line 5
    invoke-static {v0, v1, v2}, Lio/objectbox/sync/SyncClientImpl;->f(Lio/objectbox/sync/SyncClientImpl;J)J

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->a:Ljava/util/concurrent/CountDownLatch;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->b:Lio/objectbox/sync/SyncClientImpl;

    .line 14
    .line 15
    invoke-static {v0}, Lio/objectbox/sync/SyncClientImpl;->g(Lio/objectbox/sync/SyncClientImpl;)Lga/e;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Lga/e;->a()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public d(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->b:Lio/objectbox/sync/SyncClientImpl;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lio/objectbox/sync/SyncClientImpl;->f(Lio/objectbox/sync/SyncClientImpl;J)J

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->a:Ljava/util/concurrent/CountDownLatch;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->b:Lio/objectbox/sync/SyncClientImpl;

    .line 12
    .line 13
    invoke-static {v0}, Lio/objectbox/sync/SyncClientImpl;->g(Lio/objectbox/sync/SyncClientImpl;)Lga/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {v0, p1, p2}, Lga/e;->b(J)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public e(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->b:Lio/objectbox/sync/SyncClientImpl;

    .line 2
    .line 3
    invoke-static {v0}, Lio/objectbox/sync/SyncClientImpl;->j(Lio/objectbox/sync/SyncClientImpl;)Lga/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, p1, p2}, Lga/f;->e(J)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public f()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->b:Lio/objectbox/sync/SyncClientImpl;

    .line 2
    .line 3
    invoke-static {v0}, Lio/objectbox/sync/SyncClientImpl;->i(Lio/objectbox/sync/SyncClientImpl;)Lga/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Lga/b;->f()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
