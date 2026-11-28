.class public LLb/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/J;


# static fields
.field public static final e:Lorg/slf4j/Logger;


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LLb/h0;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LLb/h0;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/concurrent/ConcurrentLinkedQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentLinkedQueue<",
            "LLb/h0;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/j0;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LLb/j0;->a:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/LinkedList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LLb/j0;->b:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LLb/j0;->c:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 24
    .line 25
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, LLb/j0;->d:Ljava/util/Map;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public a(Ldb/I;)V
    .locals 3

    .line 1
    sget-object v0, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "Scheduling transport connection for removal "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, " ("

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, ")"

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object v0, p0, LLb/j0;->c:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 47
    .line 48
    check-cast p1, LLb/h0;

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public b(Ldb/d;Ldb/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LLb/j0;->i(Ldb/d;Ldb/b;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public c(Ldb/d;Ldb/b;)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LLb/j0;->j(Ldb/d;Ldb/b;I)[B

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public close()Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/j0;->a:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, LLb/j0;->k()V

    .line 5
    .line 6
    .line 7
    sget-object v1, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 8
    .line 9
    const-string v2, "Closing pool"

    .line 10
    .line 11
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, Ljava/util/LinkedList;

    .line 15
    .line 16
    iget-object v2, p0, LLb/j0;->a:Ljava/util/List;

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/util/LinkedList;-><init>(Ljava/util/Collection;)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, LLb/j0;->b:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, LLb/j0;->a:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, LLb/j0;->b:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 34
    .line 35
    .line 36
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 37
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const/4 v1, 0x0

    .line 42
    const/4 v2, 0x0

    .line 43
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_0

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, LLb/h0;

    .line 54
    .line 55
    :try_start_1
    invoke-virtual {v3, v1, v1}, LOb/f;->J0(ZZ)Z

    .line 56
    .line 57
    .line 58
    move-result v3
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 59
    or-int/2addr v2, v3

    .line 60
    goto :goto_0

    .line 61
    :catch_0
    move-exception v3

    .line 62
    sget-object v4, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 63
    .line 64
    const-string v5, "Failed to close connection"

    .line 65
    .line 66
    invoke-interface {v4, v5, v3}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    iget-object v1, p0, LLb/j0;->a:Ljava/util/List;

    .line 71
    .line 72
    monitor-enter v1

    .line 73
    :try_start_2
    invoke-virtual {p0}, LLb/j0;->k()V

    .line 74
    .line 75
    .line 76
    monitor-exit v1

    .line 77
    return v2

    .line 78
    :catchall_0
    move-exception v0

    .line 79
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    throw v0

    .line 81
    :catchall_1
    move-exception v1

    .line 82
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 83
    throw v1
.end method

.method public bridge synthetic d(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;ZZ)Ldb/I;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p8}, LLb/j0;->o(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;ZZ)LLb/h0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(Ldb/d;Ldb/b;IZZ)Ldb/I;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LLb/j0;->q(Ldb/d;Ldb/b;IZZ)LLb/h0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic f(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;Z)Ldb/I;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p7}, LLb/j0;->n(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;Z)LLb/h0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic g(Ldb/d;Ldb/b;IZ)Ldb/I;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LLb/j0;->p(Ldb/d;Ldb/b;IZ)LLb/h0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic h(Ldb/d;Ljava/lang/String;IZZ)Ldb/I;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p5}, LLb/j0;->r(Ldb/d;Ljava/lang/String;IZZ)LLb/h0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i(Ldb/d;Ldb/b;I)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-interface {p1}, Ldb/d;->j()Ldb/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Ldb/i;->r0()Z

    .line 10
    .line 11
    .line 12
    move-result v5

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p1

    .line 15
    move-object v2, p2

    .line 16
    move v3, p3

    .line 17
    invoke-interface/range {v0 .. v5}, Ldb/J;->e(Ldb/d;Ldb/b;IZZ)Ldb/I;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    const-class v0, LLb/i0;

    .line 22
    .line 23
    invoke-interface {p3, v0}, Ldb/I;->a(Ljava/lang/Class;)Ldb/I;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    check-cast p3, LLb/i0;

    .line 28
    .line 29
    :try_start_0
    invoke-interface {p2}, Ldb/b;->f()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-interface {p3, p1, p2, v0}, LLb/i0;->W2(Ldb/d;Ljava/lang/String;Ljava/lang/String;)Ldb/H;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    const-class v1, LLb/g0;

    .line 39
    .line 40
    invoke-interface {p2, v1}, Ldb/H;->a(Ljava/lang/Class;)Ldb/H;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, LLb/g0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    :try_start_1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v1}, Ldb/i;->w0()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {p2, v1, v0}, LLb/g0;->Z(Ljava/lang/String;Ljava/lang/String;)Ldb/K;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-class v1, LLb/p0;

    .line 59
    .line 60
    invoke-interface {v0, v1}, Ldb/K;->a(Ljava/lang/Class;)Ldb/K;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, LLb/p0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 65
    .line 66
    :try_start_2
    invoke-interface {v0, p1}, LLb/p0;->b0(Ldb/d;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 67
    .line 68
    .line 69
    :try_start_3
    invoke-interface {v0}, Ldb/K;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 70
    .line 71
    .line 72
    :try_start_4
    invoke-interface {p2}, Ldb/H;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 73
    .line 74
    .line 75
    invoke-interface {p3}, Ldb/I;->close()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :catchall_0
    move-exception p1

    .line 80
    goto :goto_3

    .line 81
    :catchall_1
    move-exception p1

    .line 82
    goto :goto_1

    .line 83
    :catchall_2
    move-exception p1

    .line 84
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 85
    :catchall_3
    move-exception v1

    .line 86
    if-eqz v0, :cond_0

    .line 87
    .line 88
    :try_start_6
    invoke-interface {v0}, Ldb/K;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :catchall_4
    move-exception v0

    .line 93
    :try_start_7
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    :cond_0
    :goto_0
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 97
    :goto_1
    :try_start_8
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 98
    :catchall_5
    move-exception v0

    .line 99
    if-eqz p2, :cond_1

    .line 100
    .line 101
    :try_start_9
    invoke-interface {p2}, Ldb/H;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :catchall_6
    move-exception p2

    .line 106
    :try_start_a
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    :cond_1
    :goto_2
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 110
    :goto_3
    :try_start_b
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    .line 111
    :catchall_7
    move-exception p2

    .line 112
    if-eqz p3, :cond_2

    .line 113
    .line 114
    :try_start_c
    invoke-interface {p3}, Ldb/I;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    .line 115
    .line 116
    .line 117
    goto :goto_4

    .line 118
    :catchall_8
    move-exception p3

    .line 119
    invoke-virtual {p1, p3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 120
    .line 121
    .line 122
    :cond_2
    :goto_4
    throw p2
.end method

.method public j(Ldb/d;Ldb/b;I)[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1}, Ldb/d;->j()Ldb/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Ldb/d;->getCredentials()Ldb/j;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Ldb/j;->c()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Ldb/i;->r0()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    const/4 v5, 0x1

    .line 27
    goto :goto_0

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto :goto_2

    .line 30
    :catch_1
    move-exception p1

    .line 31
    goto :goto_3

    .line 32
    :cond_0
    const/4 v1, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    :goto_0
    const/4 v4, 0x0

    .line 35
    move-object v1, p1

    .line 36
    move-object v2, p2

    .line 37
    move v3, p3

    .line 38
    invoke-interface/range {v0 .. v5}, Ldb/J;->e(Ldb/d;Ldb/b;IZZ)Ldb/I;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-class p2, LLb/i0;

    .line 43
    .line 44
    invoke-interface {p1, p2}, Ldb/I;->a(Ljava/lang/Class;)Ldb/I;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, LLb/i0;
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    :try_start_1
    invoke-interface {p1}, LLb/i0;->S2()Z

    .line 51
    .line 52
    .line 53
    invoke-interface {p1}, LLb/i0;->H0()[B

    .line 54
    .line 55
    .line 56
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    :try_start_2
    invoke-interface {p1}, Ldb/I;->close()V
    :try_end_2
    .catch LLb/O; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 58
    .line 59
    .line 60
    return-object p2

    .line 61
    :catchall_0
    move-exception p2

    .line 62
    :try_start_3
    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    :catchall_1
    move-exception p3

    .line 64
    if-eqz p1, :cond_1

    .line 65
    .line 66
    :try_start_4
    invoke-interface {p1}, Ldb/I;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :catchall_2
    move-exception p1

    .line 71
    :try_start_5
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    :goto_1
    throw p3
    :try_end_5
    .catch LLb/O; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0

    .line 75
    :goto_2
    new-instance p2, LLb/O;

    .line 76
    .line 77
    const-string p3, "Connection failed"

    .line 78
    .line 79
    invoke-direct {p2, p3, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    throw p2

    .line 83
    :goto_3
    throw p1
.end method

.method public final k()V
    .locals 5

    .line 1
    iget-object v0, p0, LLb/j0;->a:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :goto_0
    :try_start_0
    iget-object v1, p0, LLb/j0;->c:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LLb/h0;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    sget-object v2, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 15
    .line 16
    invoke-interface {v2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    new-instance v3, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v4, "Removing transport connection "

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v4, " ("

    .line 36
    .line 37
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v4, ")"

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :catchall_0
    move-exception v1

    .line 61
    goto :goto_2

    .line 62
    :cond_0
    :goto_1
    iget-object v2, p0, LLb/j0;->a:Ljava/util/List;

    .line 63
    .line 64
    invoke-interface {v2, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    iget-object v2, p0, LLb/j0;->b:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v2, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    monitor-exit v0

    .line 74
    return-void

    .line 75
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    throw v1
.end method

.method public l(Ldb/I;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LLb/j0;->a:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, LLb/j0;->k()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LLb/j0;->a:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    monitor-exit v0

    .line 14
    return p1

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p1
.end method

.method public final m(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;ZZ)LLb/h0;
    .locals 10

    .line 1
    move/from16 v1, p7

    .line 2
    .line 3
    move-object v2, p0

    .line 4
    iget-object v0, v2, LLb/j0;->a:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_8

    .line 15
    .line 16
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, LLb/h0;

    .line 21
    .line 22
    move-object v4, v0

    .line 23
    move-object v5, p2

    .line 24
    move v6, p3

    .line 25
    move-object v7, p4

    .line 26
    move v8, p5

    .line 27
    move-object/from16 v9, p6

    .line 28
    .line 29
    invoke-virtual/range {v4 .. v9}, LLb/h0;->j2(Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-interface {v4}, Ldb/i;->l()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    invoke-virtual {v0}, LLb/h0;->I1()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-interface {v5}, Ldb/i;->l()I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-ge v4, v5, :cond_2

    .line 58
    .line 59
    :cond_1
    :try_start_0
    invoke-virtual {v0}, LLb/h0;->H()Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-nez v4, :cond_2

    .line 64
    .line 65
    if-eqz p8, :cond_3

    .line 66
    .line 67
    invoke-virtual {v0}, LLb/h0;->W0()Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_3

    .line 72
    .line 73
    :cond_2
    move-object v5, p1

    .line 74
    goto :goto_0

    .line 75
    :catch_0
    move-exception v0

    .line 76
    move-object v5, p1

    .line 77
    goto/16 :goto_1

    .line 78
    .line 79
    :cond_3
    if-eqz v1, :cond_4

    .line 80
    .line 81
    invoke-virtual {v0}, LLb/h0;->h()Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-nez v4, :cond_4

    .line 86
    .line 87
    sget-object v4, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 88
    .line 89
    invoke-interface {v4}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-eqz v5, :cond_0

    .line 94
    .line 95
    new-instance v5, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    const-string v6, "Cannot reuse, signing enforced but connection does not have it enabled "

    .line 101
    .line 102
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-interface {v4, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_4
    if-nez v1, :cond_5

    .line 117
    .line 118
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    invoke-interface {v4}, Ldb/i;->h()Z

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    if-nez v4, :cond_5

    .line 127
    .line 128
    invoke-virtual {v0}, LLb/h0;->h()Z

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    if-eqz v4, :cond_5

    .line 133
    .line 134
    invoke-virtual {v0}, LLb/h0;->H1()Llb/m;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    invoke-interface {v4}, Llb/m;->C()Z

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    if-nez v4, :cond_5

    .line 143
    .line 144
    sget-object v4, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 145
    .line 146
    invoke-interface {v4}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-eqz v5, :cond_0

    .line 151
    .line 152
    new-instance v5, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    .line 156
    .line 157
    const-string v6, "Cannot reuse, signing enforced on connection "

    .line 158
    .line 159
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-interface {v4, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    goto/16 :goto_0

    .line 173
    .line 174
    :cond_5
    invoke-virtual {v0}, LLb/h0;->H1()Llb/m;

    .line 175
    .line 176
    .line 177
    move-result-object v4
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 178
    move-object v5, p1

    .line 179
    :try_start_1
    invoke-interface {v4, p1, v1}, Llb/m;->m(Ldb/d;Z)Z

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    if-nez v4, :cond_6

    .line 184
    .line 185
    sget-object v4, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 186
    .line 187
    invoke-interface {v4}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 188
    .line 189
    .line 190
    move-result v6

    .line 191
    if-eqz v6, :cond_0

    .line 192
    .line 193
    new-instance v6, Ljava/lang/StringBuilder;

    .line 194
    .line 195
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 196
    .line 197
    .line 198
    const-string v7, "Cannot reuse, different config "

    .line 199
    .line 200
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-interface {v4, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V
    :try_end_1
    .catch Ldb/e; {:try_start_1 .. :try_end_1} :catch_1

    .line 211
    .line 212
    .line 213
    goto/16 :goto_0

    .line 214
    .line 215
    :catch_1
    move-exception v0

    .line 216
    goto :goto_1

    .line 217
    :cond_6
    sget-object v1, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 218
    .line 219
    invoke-interface {v1}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    if-eqz v3, :cond_7

    .line 224
    .line 225
    new-instance v3, Ljava/lang/StringBuilder;

    .line 226
    .line 227
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 228
    .line 229
    .line 230
    const-string v4, "Reusing transport connection "

    .line 231
    .line 232
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    invoke-interface {v1, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    :cond_7
    invoke-virtual {v0}, LLb/h0;->y0()LLb/h0;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    return-object v0

    .line 250
    :goto_1
    sget-object v4, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 251
    .line 252
    const-string v6, "Error while checking for reuse"

    .line 253
    .line 254
    invoke-interface {v4, v6, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 255
    .line 256
    .line 257
    goto/16 :goto_0

    .line 258
    .line 259
    :cond_8
    const/4 v0, 0x0

    .line 260
    return-object v0
.end method

.method public n(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;Z)LLb/h0;
    .locals 9

    .line 1
    const/4 v8, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move v5, p5

    .line 8
    move-object v6, p6

    .line 9
    move/from16 v7, p7

    .line 10
    .line 11
    invoke-virtual/range {v0 .. v8}, LLb/j0;->o(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;ZZ)LLb/h0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public o(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;ZZ)LLb/h0;
    .locals 15

    .line 1
    move-object v10, p0

    .line 2
    move/from16 v0, p7

    .line 3
    .line 4
    if-gtz p3, :cond_0

    .line 5
    .line 6
    const/16 v1, 0x1bd

    .line 7
    .line 8
    const/16 v11, 0x1bd

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move/from16 v11, p3

    .line 12
    .line 13
    :goto_0
    iget-object v12, v10, LLb/j0;->a:Ljava/util/List;

    .line 14
    .line 15
    monitor-enter v12

    .line 16
    :try_start_0
    invoke-virtual {p0}, LLb/j0;->k()V

    .line 17
    .line 18
    .line 19
    sget-object v13, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 20
    .line 21
    invoke-interface {v13}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v2, "Exclusive "

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, " enforced signing "

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    move/from16 v14, p8

    .line 46
    .line 47
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {v13, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    goto :goto_3

    .line 60
    :cond_1
    move/from16 v14, p8

    .line 61
    .line 62
    :goto_1
    if-nez v0, :cond_2

    .line 63
    .line 64
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-interface {v1}, Ldb/i;->l()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    const/4 v2, 0x1

    .line 73
    if-eq v1, v2, :cond_2

    .line 74
    .line 75
    const/4 v9, 0x0

    .line 76
    move-object v1, p0

    .line 77
    move-object/from16 v2, p1

    .line 78
    .line 79
    move-object/from16 v3, p2

    .line 80
    .line 81
    move v4, v11

    .line 82
    move-object/from16 v5, p4

    .line 83
    .line 84
    move/from16 v6, p5

    .line 85
    .line 86
    move-object/from16 v7, p6

    .line 87
    .line 88
    move/from16 v8, p8

    .line 89
    .line 90
    invoke-virtual/range {v1 .. v9}, LLb/j0;->m(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;ZZ)LLb/h0;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    if-eqz v1, :cond_2

    .line 95
    .line 96
    monitor-exit v12

    .line 97
    return-object v1

    .line 98
    :cond_2
    new-instance v1, LLb/h0;

    .line 99
    .line 100
    move-object v2, v1

    .line 101
    move-object/from16 v3, p1

    .line 102
    .line 103
    move-object/from16 v4, p2

    .line 104
    .line 105
    move v5, v11

    .line 106
    move-object/from16 v6, p4

    .line 107
    .line 108
    move/from16 v7, p5

    .line 109
    .line 110
    move/from16 v8, p8

    .line 111
    .line 112
    invoke-direct/range {v2 .. v8}, LLb/h0;-><init>(Ldb/d;Ldb/b;ILjava/net/InetAddress;IZ)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v13}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-eqz v2, :cond_3

    .line 120
    .line 121
    new-instance v2, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    const-string v3, "New transport connection "

    .line 127
    .line 128
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-interface {v13, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    :cond_3
    if-eqz v0, :cond_4

    .line 142
    .line 143
    iget-object v0, v10, LLb/j0;->b:Ljava/util/List;

    .line 144
    .line 145
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_4
    iget-object v0, v10, LLb/j0;->a:Ljava/util/List;

    .line 150
    .line 151
    const/4 v2, 0x0

    .line 152
    invoke-interface {v0, v2, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :goto_2
    monitor-exit v12

    .line 156
    return-object v1

    .line 157
    :goto_3
    monitor-exit v12
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 158
    throw v0
.end method

.method public p(Ldb/d;Ldb/b;IZ)LLb/h0;
    .locals 9

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->getLocalAddr()Ljava/net/InetAddress;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ldb/i;->getLocalPort()I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    const/4 v7, 0x0

    .line 18
    move-object v1, p0

    .line 19
    move-object v2, p1

    .line 20
    move-object v3, p2

    .line 21
    move v4, p3

    .line 22
    move v8, p4

    .line 23
    invoke-virtual/range {v1 .. v8}, LLb/j0;->n(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;Z)LLb/h0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public q(Ldb/d;Ldb/b;IZZ)LLb/h0;
    .locals 10

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->getLocalAddr()Ljava/net/InetAddress;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ldb/i;->getLocalPort()I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    const/4 v7, 0x0

    .line 18
    move-object v1, p0

    .line 19
    move-object v2, p1

    .line 20
    move-object v3, p2

    .line 21
    move v4, p3

    .line 22
    move v8, p4

    .line 23
    move v9, p5

    .line 24
    invoke-virtual/range {v1 .. v9}, LLb/j0;->o(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;ZZ)LLb/h0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public r(Ldb/d;Ljava/lang/String;IZZ)LLb/h0;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v10, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    invoke-interface/range {p1 .. p1}, Ldb/d;->g()Ldb/r;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v11, 0x1

    .line 10
    invoke-interface {v1, v0, v11}, Ldb/r;->h(Ljava/lang/String;Z)[Ldb/b;

    .line 11
    .line 12
    .line 13
    move-result-object v12

    .line 14
    if-eqz v12, :cond_7

    .line 15
    .line 16
    array-length v1, v12

    .line 17
    if-eqz v1, :cond_7

    .line 18
    .line 19
    new-instance v1, LLb/j0$a;

    .line 20
    .line 21
    invoke-direct {v1, v10}, LLb/j0$a;-><init>(LLb/j0;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v12, v1}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    .line 25
    .line 26
    .line 27
    iget-object v13, v10, LLb/j0;->a:Ljava/util/List;

    .line 28
    .line 29
    monitor-enter v13

    .line 30
    :try_start_0
    array-length v14, v12

    .line 31
    const/4 v15, 0x0

    .line 32
    const/4 v9, 0x0

    .line 33
    :goto_0
    if-ge v9, v14, :cond_1

    .line 34
    .line 35
    aget-object v3, v12, v9

    .line 36
    .line 37
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v1}, Ldb/i;->getLocalAddr()Ljava/net/InetAddress;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v1}, Ldb/i;->getLocalPort()I

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    const/16 v16, 0x1

    .line 54
    .line 55
    move-object/from16 v1, p0

    .line 56
    .line 57
    move-object/from16 v2, p1

    .line 58
    .line 59
    move/from16 v4, p3

    .line 60
    .line 61
    move-object/from16 v7, p2

    .line 62
    .line 63
    move/from16 v8, p5

    .line 64
    .line 65
    move/from16 v17, v9

    .line 66
    .line 67
    move/from16 v9, v16

    .line 68
    .line 69
    invoke-virtual/range {v1 .. v9}, LLb/j0;->m(Ldb/d;Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;ZZ)LLb/h0;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    if-eqz v1, :cond_0

    .line 74
    .line 75
    monitor-exit v13

    .line 76
    return-object v1

    .line 77
    :catchall_0
    move-exception v0

    .line 78
    goto/16 :goto_6

    .line 79
    .line 80
    :cond_0
    add-int/lit8 v9, v17, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    monitor-exit v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    array-length v7, v12

    .line 85
    const/4 v0, 0x0

    .line 86
    :goto_1
    if-ge v15, v7, :cond_5

    .line 87
    .line 88
    aget-object v8, v12, v15

    .line 89
    .line 90
    sget-object v0, LLb/j0;->e:Lorg/slf4j/Logger;

    .line 91
    .line 92
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_2

    .line 97
    .line 98
    const-string v1, "Trying address {}"

    .line 99
    .line 100
    invoke-interface {v0, v1, v8}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    move-object/from16 v1, p0

    .line 104
    .line 105
    move-object/from16 v2, p1

    .line 106
    .line 107
    move-object v3, v8

    .line 108
    move/from16 v4, p3

    .line 109
    .line 110
    move/from16 v5, p4

    .line 111
    .line 112
    move/from16 v6, p5

    .line 113
    .line 114
    :try_start_1
    invoke-virtual/range {v1 .. v6}, LLb/j0;->q(Ldb/d;Ldb/b;IZZ)LLb/h0;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    const-class v1, LLb/h0;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, LLb/h0;->a(Ljava/lang/Class;)Ldb/I;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    move-object v1, v0

    .line 125
    check-cast v1, LLb/h0;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 126
    .line 127
    :try_start_2
    invoke-virtual {v1}, LLb/h0;->S2()Z
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 128
    .line 129
    .line 130
    :try_start_3
    invoke-virtual {v1}, LLb/h0;->y0()LLb/h0;

    .line 131
    .line 132
    .line 133
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 134
    :try_start_4
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 135
    .line 136
    .line 137
    return-object v0

    .line 138
    :catch_0
    move-exception v0

    .line 139
    goto :goto_4

    .line 140
    :catchall_1
    move-exception v0

    .line 141
    move-object v2, v0

    .line 142
    goto :goto_2

    .line 143
    :catch_1
    move-exception v0

    .line 144
    move-object v2, v0

    .line 145
    :try_start_5
    invoke-virtual {v10, v1}, LLb/j0;->a(Ldb/I;)V

    .line 146
    .line 147
    .line 148
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 149
    :goto_2
    :try_start_6
    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 150
    :catchall_2
    move-exception v0

    .line 151
    move-object v3, v0

    .line 152
    if-eqz v1, :cond_3

    .line 153
    .line 154
    :try_start_7
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 155
    .line 156
    .line 157
    goto :goto_3

    .line 158
    :catchall_3
    move-exception v0

    .line 159
    move-object v1, v0

    .line 160
    :try_start_8
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 161
    .line 162
    .line 163
    :cond_3
    :goto_3
    throw v3
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0

    .line 164
    :goto_4
    invoke-interface {v8}, Ldb/b;->e()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    iget-object v2, v10, LLb/j0;->d:Ljava/util/Map;

    .line 169
    .line 170
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    check-cast v2, Ljava/lang/Integer;

    .line 175
    .line 176
    if-nez v2, :cond_4

    .line 177
    .line 178
    iget-object v2, v10, LLb/j0;->d:Ljava/util/Map;

    .line 179
    .line 180
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-interface {v2, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    goto :goto_5

    .line 188
    :cond_4
    iget-object v3, v10, LLb/j0;->d:Ljava/util/Map;

    .line 189
    .line 190
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    add-int/2addr v2, v11

    .line 195
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-interface {v3, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    :goto_5
    add-int/lit8 v15, v15, 0x1

    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_5
    if-eqz v0, :cond_6

    .line 206
    .line 207
    throw v0

    .line 208
    :cond_6
    new-instance v0, LOb/g;

    .line 209
    .line 210
    const-string v1, "All connection attempts failed"

    .line 211
    .line 212
    invoke-direct {v0, v1}, LOb/g;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw v0

    .line 216
    :goto_6
    :try_start_9
    monitor-exit v13
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 217
    throw v0

    .line 218
    :cond_7
    new-instance v1, Ljava/net/UnknownHostException;

    .line 219
    .line 220
    invoke-direct {v1, v0}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw v1
.end method
