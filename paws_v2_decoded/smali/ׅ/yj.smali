.class public final Lׅ/yj;
.super Lׅ/j92;
.source "_"


# instance fields
.field public final g:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic h:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;Ljava/net/InetSocketAddress;ILjava/util/concurrent/atomic/AtomicInteger;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lׅ/yj;->h:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lׅ/j92;-><init>(Ljava/net/InetSocketAddress;)V

    .line 4
    .line 5
    .line 6
    if-lez p3, :cond_3

    .line 7
    .line 8
    iput-object p4, p0, Lׅ/yj;->g:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/i1;->Р:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter p1

    .line 13
    const/16 p2, 0x14

    .line 14
    .line 15
    :try_start_0
    iput p2, p0, Lׅ/i1;->K:I

    .line 16
    .line 17
    iget-boolean p2, p0, Lׅ/i1;->H:Z

    .line 18
    .line 19
    if-eqz p2, :cond_2

    .line 20
    .line 21
    sget-object p2, Lׅ/i1;->P:Lׅ/vv0;

    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    :try_start_1
    new-instance p2, Ljava/util/ArrayList;

    .line 27
    .line 28
    new-instance p3, Ljava/util/ArrayList;

    .line 29
    .line 30
    iget-object p4, p0, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 31
    .line 32
    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 33
    .line 34
    .line 35
    invoke-static {p3}, Lj$/util/DesugarCollections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    const/4 p4, 0x0

    .line 47
    :cond_0
    :goto_0
    if-ge p4, p3, :cond_1

    .line 48
    .line 49
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    add-int/lit8 p4, p4, 0x1

    .line 54
    .line 55
    check-cast v0, Lׅ/c92;

    .line 56
    .line 57
    instance-of v1, v0, Lׅ/e92;

    .line 58
    .line 59
    if-eqz v1, :cond_0

    .line 60
    .line 61
    check-cast v0, Lׅ/e92;

    .line 62
    .line 63
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 64
    .line 65
    .line 66
    move-result-wide v1

    .line 67
    iput-wide v1, v0, Lׅ/e92;->P:J
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catchall_0
    move-exception p2

    .line 71
    goto :goto_1

    .line 72
    :catch_0
    move-exception p2

    .line 73
    :try_start_2
    sget-object p3, Lׅ/i1;->P:Lׅ/vv0;

    .line 74
    .line 75
    const-string p4, "Exception during connection lost restart"

    .line 76
    .line 77
    invoke-virtual {p3, p4, p2}, Lׅ/vv0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    invoke-virtual {p0}, Lׅ/i1;->b()V

    .line 81
    .line 82
    .line 83
    :cond_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 84
    const/4 p1, 0x1

    .line 85
    iput-boolean p1, p0, Lׅ/i1;->X:Z

    .line 86
    .line 87
    return-void

    .line 88
    :goto_1
    :try_start_3
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 89
    throw p2

    .line 90
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 91
    .line 92
    const-string p2, "bad packetBytes="

    .line 93
    .line 94
    invoke-static {p3, p2}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p1
.end method


# virtual methods
.method public final n(Lׅ/c92;Ljava/lang/Exception;)V
    .locals 2

    .line 1
    const-string v0, "CcWSServer"

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-static {v0, v1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 6
    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/yj;->h:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 11
    .line 12
    iget-object p2, p1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->P:Landroid/os/Handler;

    .line 13
    .line 14
    new-instance v0, Lׅ/wj;

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    invoke-direct {v0, p1, v1}, Lׅ/wj;-><init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final q()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/yj;->h:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->y:Lׅ/yj;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    monitor-enter v1

    .line 9
    :try_start_0
    iget-object v2, v1, Lׅ/j92;->p:Ljava/net/InetSocketAddress;

    .line 10
    .line 11
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    invoke-virtual {v2}, Ljava/net/InetSocketAddress;->getPort()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    iget-object v1, v1, Lׅ/j92;->О:Ljava/nio/channels/ServerSocketChannel;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/nio/channels/ServerSocketChannel;->socket()Ljava/net/ServerSocket;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Ljava/net/ServerSocket;->getLocalPort()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    :cond_1
    iput v2, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->C:I

    .line 31
    .line 32
    iget-object v1, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->P:Landroid/os/Handler;

    .line 33
    .line 34
    new-instance v2, Lׅ/wj;

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    invoke-direct {v2, v0, v3}, Lׅ/wj;-><init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw v0
.end method
