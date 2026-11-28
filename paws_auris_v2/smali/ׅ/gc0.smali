.class public final Lׅ/gc0;
.super Lokio/AsyncTimeout;
.source "_"


# instance fields
.field public final synthetic H:Lׅ/hc0;


# direct methods
.method public constructor <init>(Lׅ/hc0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/gc0;->H:Lׅ/hc0;

    .line 2
    .line 3
    invoke-direct {p0}, Lokio/AsyncTimeout;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/gc0;->H:Lׅ/hc0;

    .line 2
    .line 3
    sget-object v1, Lׅ/i00;->Р:Lׅ/i00;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lׅ/hc0;->х(Lׅ/i00;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/gc0;->H:Lׅ/hc0;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/hc0;->A:Lׅ/ac0;

    .line 11
    .line 12
    monitor-enter v1

    .line 13
    :try_start_0
    iget-wide v2, v1, Lׅ/ac0;->o:J

    .line 14
    .line 15
    iget-wide v4, v1, Lׅ/ac0;->о:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    cmp-long v0, v2, v4

    .line 18
    .line 19
    if-gez v0, :cond_0

    .line 20
    .line 21
    monitor-exit v1

    .line 22
    return-void

    .line 23
    :cond_0
    const-wide/16 v2, 0x1

    .line 24
    .line 25
    add-long/2addr v4, v2

    .line 26
    :try_start_1
    iput-wide v4, v1, Lׅ/ac0;->о:J

    .line 27
    .line 28
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    const v0, 0x3b9aca00

    .line 33
    .line 34
    .line 35
    int-to-long v4, v0

    .line 36
    add-long/2addr v2, v4

    .line 37
    iput-wide v2, v1, Lׅ/ac0;->C:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    .line 39
    monitor-exit v1

    .line 40
    iget-object v4, v1, Lׅ/ac0;->Р:Lׅ/f02;

    .line 41
    .line 42
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v2, v1, Lׅ/ac0;->X:Ljava/lang/String;

    .line 48
    .line 49
    const-string v3, " ping"

    .line 50
    .line 51
    invoke-static {v0, v2, v3}, Lׅ/hw1;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    new-instance v8, Lׅ/О;

    .line 56
    .line 57
    const/16 v0, 0xe

    .line 58
    .line 59
    invoke-direct {v8, v0, v1}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    const/4 v9, 0x6

    .line 63
    const-wide/16 v6, 0x0

    .line 64
    .line 65
    invoke-static/range {v4 .. v9}, Lׅ/f02;->А(Lׅ/f02;Ljava/lang/String;JLkotlin/jvm/functions/Function0;I)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :catchall_0
    move-exception v0

    .line 70
    monitor-exit v1

    .line 71
    throw v0
.end method

.method public final А()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lokio/AsyncTimeout;->exit()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Lׅ/gc0;->В(Ljava/io/IOException;)Ljava/io/IOException;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    throw v0
.end method

.method public final В(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2

    .line 1
    new-instance v0, Ljava/net/SocketTimeoutException;

    .line 2
    .line 3
    const-string v1, "timeout"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/net/SocketTimeoutException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-object v0
.end method
