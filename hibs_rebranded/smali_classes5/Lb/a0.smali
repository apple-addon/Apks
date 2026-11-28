.class public LLb/a0;
.super LLb/U;
.source "SourceFile"


# instance fields
.field public r:LLb/X;


# direct methods
.method public constructor <init>(LLb/X;LLb/m0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LLb/X;->f()LLb/W;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const/4 v5, 0x0

    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v2, p2

    .line 11
    invoke-direct/range {v0 .. v6}, LLb/U;-><init>(LLb/P;LLb/m0;LLb/S;III)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LLb/a0;->r:LLb/X;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public declared-synchronized c()LLb/S;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/a0;->r:LLb/X;

    .line 3
    .line 4
    invoke-virtual {v0}, LLb/X;->c()LLb/S;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0

    .line 12
    throw v0
.end method

.method public close()V
    .locals 0

    .line 1
    return-void
.end method

.method public declared-synchronized e()LLb/m0;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/a0;->r:LLb/X;

    .line 3
    .line 4
    invoke-virtual {v0}, LLb/X;->e()LLb/m0;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0

    .line 12
    throw v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/a0;->r:LLb/X;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/X;->isOpen()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j()LLb/X;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/a0;->r:LLb/X;

    .line 2
    .line 3
    return-object v0
.end method
