.class public final Lׅ/so2;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/lang/Object;

.field public final B:Ljava/util/concurrent/Executor;

.field public final А:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lׅ/qy0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/so2;->В:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lׅ/so2;->А:Ljava/lang/Object;

    iput-object p1, p0, Lׅ/so2;->B:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lׅ/so2;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;Lׅ/sy0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/so2;->В:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lׅ/so2;->А:Ljava/lang/Object;

    iput-object p1, p0, Lׅ/so2;->B:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lׅ/so2;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;Lׅ/zy0;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/so2;->В:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lׅ/so2;->А:Ljava/lang/Object;

    iput-object p1, p0, Lׅ/so2;->B:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lׅ/so2;->A:Ljava/lang/Object;

    return-void
.end method

.method private final B(Lׅ/ew0;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/so2;->А:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    iget-object v0, p0, Lׅ/so2;->B:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    new-instance v1, Lׅ/xj2;

    .line 8
    .line 9
    const/16 v2, 0x15

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v1, p0, p1, v2, v3}, Lׅ/xj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw p1
.end method

.method private final А(Lׅ/ew0;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lׅ/ew0;->К()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/so2;->А:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, p0, Lׅ/so2;->B:Ljava/util/concurrent/Executor;

    .line 12
    .line 13
    new-instance v1, Lׅ/xj2;

    .line 14
    .line 15
    const/16 v2, 0x16

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v1, p0, p1, v2, v3}, Lׅ/xj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1

    .line 28
    :cond_0
    return-void
.end method


# virtual methods
.method public final В(Lׅ/ew0;)V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/so2;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lׅ/ew0;->К()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/so2;->А:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v0

    .line 15
    :try_start_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object v0, p0, Lׅ/so2;->B:Ljava/util/concurrent/Executor;

    .line 17
    .line 18
    new-instance v1, Lׅ/xj2;

    .line 19
    .line 20
    const/16 v2, 0x17

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v1, p0, p1, v2, v3}, Lׅ/xj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw p1

    .line 33
    :cond_0
    :goto_0
    return-void

    .line 34
    :pswitch_0
    invoke-direct {p0, p1}, Lׅ/so2;->А(Lׅ/ew0;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    invoke-direct {p0, p1}, Lׅ/so2;->B(Lׅ/ew0;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
