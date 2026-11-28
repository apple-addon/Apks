.class public LXb/j0$a;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXb/j0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:[B

.field public b:I

.field public c:J

.field public d:Z

.field public e:LXb/j0;

.field public f:LXb/i0;

.field public g:Z

.field public h:LXb/e0;

.field public i:LXb/d0;

.field public j:LXb/y;

.field public final synthetic k:LXb/j0;


# direct methods
.method public constructor <init>(LXb/j0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iput-object p1, p0, LXb/j0$a;->k:LXb/j0;

    .line 2
    .line 3
    const-string v0, "JCIFS-WriterThread"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LXb/j0$a;->f:LXb/i0;

    .line 10
    .line 11
    iget-object p1, p1, LXb/j0;->n:LXb/t0;

    .line 12
    .line 13
    iget-object p1, p1, LXb/t0;->f:LXb/q0;

    .line 14
    .line 15
    iget-object p1, p1, LXb/q0;->h:LXb/s0;

    .line 16
    .line 17
    const/16 v0, 0x10

    .line 18
    .line 19
    invoke-virtual {p1, v0}, LXb/s0;->w(I)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput-boolean p1, p0, LXb/j0$a;->g:Z

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    new-instance p1, LXb/e0;

    .line 28
    .line 29
    invoke-direct {p1}, LXb/e0;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, LXb/j0$a;->h:LXb/e0;

    .line 33
    .line 34
    new-instance p1, LXb/f0;

    .line 35
    .line 36
    invoke-direct {p1}, LXb/f0;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, LXb/j0$a;->j:LXb/y;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p1, LXb/d0;

    .line 43
    .line 44
    invoke-direct {p1}, LXb/d0;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, LXb/j0$a;->i:LXb/d0;

    .line 48
    .line 49
    new-instance p1, LXb/g0;

    .line 50
    .line 51
    invoke-direct {p1}, LXb/g0;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, LXb/j0$a;->j:LXb/y;

    .line 55
    .line 56
    :goto_0
    const/4 p1, 0x0

    .line 57
    iput-boolean p1, p0, LXb/j0$a;->d:Z

    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public declared-synchronized a([BILXb/j0;J)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, LXb/j0$a;->a:[B

    .line 3
    .line 4
    iput p2, p0, LXb/j0$a;->b:I

    .line 5
    .line 6
    iput-object p3, p0, LXb/j0$a;->e:LXb/j0;

    .line 7
    .line 8
    iput-wide p4, p0, LXb/j0$a;->c:J

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, LXb/j0$a;->d:Z

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    monitor-exit p0

    .line 20
    throw p1
.end method

.method public run()V
    .locals 9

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
    iput-boolean v0, p0, LXb/j0$a;->d:Z

    .line 7
    .line 8
    :goto_1
    iget-boolean v0, p0, LXb/j0$a;->d:Z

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
    iget v8, p0, LXb/j0$a;->b:I
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    const/4 v0, -0x1

    .line 25
    if-ne v8, v0, :cond_1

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
    iget-boolean v0, p0, LXb/j0$a;->g:Z

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object v1, p0, LXb/j0$a;->h:LXb/e0;

    .line 34
    .line 35
    iget-object v0, p0, LXb/j0$a;->e:LXb/j0;

    .line 36
    .line 37
    iget v2, v0, LXb/j0;->p:I

    .line 38
    .line 39
    iget-wide v3, p0, LXb/j0$a;->c:J

    .line 40
    .line 41
    iget-object v6, p0, LXb/j0$a;->a:[B

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    move v5, v8

    .line 45
    invoke-virtual/range {v1 .. v8}, LXb/e0;->G(IJI[BII)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, LXb/j0$a;->e:LXb/j0;

    .line 49
    .line 50
    iget-object v1, p0, LXb/j0$a;->h:LXb/e0;

    .line 51
    .line 52
    iget-object v2, p0, LXb/j0$a;->j:LXb/y;

    .line 53
    .line 54
    invoke-virtual {v0, v1, v2}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    iget-object v1, p0, LXb/j0$a;->i:LXb/d0;

    .line 59
    .line 60
    iget-object v0, p0, LXb/j0$a;->e:LXb/j0;

    .line 61
    .line 62
    iget v2, v0, LXb/j0;->p:I

    .line 63
    .line 64
    iget-wide v3, p0, LXb/j0$a;->c:J

    .line 65
    .line 66
    iget-object v6, p0, LXb/j0$a;->a:[B

    .line 67
    .line 68
    const/4 v7, 0x0

    .line 69
    move v5, v8

    .line 70
    invoke-virtual/range {v1 .. v8}, LXb/d0;->D(IJI[BII)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, LXb/j0$a;->e:LXb/j0;

    .line 74
    .line 75
    iget-object v1, p0, LXb/j0$a;->i:LXb/d0;

    .line 76
    .line 77
    iget-object v2, p0, LXb/j0$a;->j:LXb/y;

    .line 78
    .line 79
    invoke-virtual {v0, v1, v2}, LXb/j0;->s0(LXb/y;LXb/y;)V
    :try_end_2
    .catch LXb/i0; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :goto_2
    :try_start_3
    new-instance v1, LXb/i0;

    .line 84
    .line 85
    const-string v2, "WriterThread"

    .line 86
    .line 87
    invoke-direct {v1, v2, v0}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    iput-object v1, p0, LXb/j0$a;->f:LXb/i0;

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :goto_3
    iput-object v0, p0, LXb/j0$a;->f:LXb/i0;

    .line 94
    .line 95
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 96
    .line 97
    .line 98
    monitor-exit p0

    .line 99
    return-void

    .line 100
    :goto_5
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    throw v0
.end method
