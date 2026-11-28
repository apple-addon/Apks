.class public LLb/v0;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public a:[B

.field public b:I

.field public c:Z

.field public d:LLb/U;

.field public e:LLb/O;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "JCIFS-WriterThread"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LLb/v0;->e:LLb/O;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, LLb/v0;->c:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/v0;->e:LLb/O;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    throw v0
.end method

.method public b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LLb/v0;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public declared-synchronized c([BILLb/U;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, LLb/v0;->a:[B

    .line 3
    .line 4
    iput p2, p0, LLb/v0;->b:I

    .line 5
    .line 6
    iput-object p3, p0, LLb/v0;->d:LLb/U;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, LLb/v0;->c:Z

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    monitor-exit p0

    .line 18
    throw p1
.end method

.method public run()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :goto_0
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LLb/v0;->c:Z

    .line 7
    .line 8
    :goto_1
    iget-boolean v0, p0, LLb/v0;->c:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->wait()V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_5

    .line 18
    :catch_0
    move-exception v0

    .line 19
    goto :goto_2

    .line 20
    :catch_1
    move-exception v0

    .line 21
    goto :goto_3

    .line 22
    :cond_0
    iget v0, p0, LLb/v0;->b:I
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    const/4 v1, -0x1

    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    return-void

    .line 29
    :cond_1
    :try_start_2
    iget-object v1, p0, LLb/v0;->d:LLb/U;

    .line 30
    .line 31
    iget-object v2, p0, LLb/v0;->a:[B

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-virtual {v1, v2, v3, v0}, LLb/U;->write([BII)V
    :try_end_2
    .catch LLb/O; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :goto_2
    :try_start_3
    new-instance v1, LLb/O;

    .line 39
    .line 40
    const-string v2, "WriterThread"

    .line 41
    .line 42
    invoke-direct {v1, v2, v0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    iput-object v1, p0, LLb/v0;->e:LLb/O;

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :goto_3
    iput-object v0, p0, LLb/v0;->e:LLb/O;

    .line 49
    .line 50
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 51
    .line 52
    .line 53
    monitor-exit p0

    .line 54
    return-void

    .line 55
    :goto_5
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 56
    throw v0
.end method
