.class public Lhb/s;
.super Lgb/l$a;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final c:Lgb/f;

.field public d:Z


# direct methods
.method public constructor <init>(Lgb/f;Ljava/lang/String;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lgb/l$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/s;->c:Lgb/f;

    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    const-string p2, "\\\\"

    .line 9
    .line 10
    :cond_0
    new-instance v0, Lhb/l;

    .line 11
    .line 12
    invoke-direct {v0, p2, p3, p0}, Lhb/l;-><init>(Ljava/lang/String;ILhb/s;)V

    .line 13
    .line 14
    .line 15
    :try_start_0
    invoke-virtual {p1, v0}, Lgb/f;->a0(Lgb/g;)V
    :try_end_0
    .catch Lgb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v0

    .line 20
    invoke-virtual {v0}, Lgb/e;->a()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const v2, 0x1c010002

    .line 25
    .line 26
    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    new-instance v0, Lhb/k;

    .line 30
    .line 31
    invoke-direct {v0, p2, p3, p0}, Lhb/k;-><init>(Ljava/lang/String;ILhb/s;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lgb/f;->a0(Lgb/g;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    const/4 p1, 0x1

    .line 38
    iput-boolean p1, p0, Lhb/s;->d:Z

    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    throw v0
.end method


# virtual methods
.method public declared-synchronized close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lhb/s;->d:Z

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lhb/s;->d:Z

    .line 8
    .line 9
    new-instance v1, Lhb/j;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lhb/j;-><init>(Lgb/l$a;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Lhb/s;->c:Lgb/f;

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Lgb/f;->a0(Lgb/g;)V

    .line 17
    .line 18
    .line 19
    iget v2, v1, Lhb/v$a;->g:I

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LLb/O;

    .line 25
    .line 26
    iget v1, v1, Lhb/v$a;->g:I

    .line 27
    .line 28
    invoke-direct {v2, v1, v0}, LLb/O;-><init>(IZ)V

    .line 29
    .line 30
    .line 31
    throw v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit p0

    .line 37
    throw v0
.end method
