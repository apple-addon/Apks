.class public Lr7/a;
.super Lr7/b;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lr7/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public Q(Ljava/net/InetSocketAddress;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lr7/b;->a:Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    invoke-virtual {p0}, Lr7/b;->q()Lr7/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lr7/N;

    .line 8
    .line 9
    iget-object v0, v0, Lr7/N;->b:Ljava/nio/channels/DatagramChannel;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/nio/channels/DatagramChannel;->connect(Ljava/net/SocketAddress;)Ljava/nio/channels/DatagramChannel;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public R()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lr7/b;->a:Ljava/net/InetSocketAddress;

    .line 3
    .line 4
    invoke-virtual {p0}, Lr7/b;->q()Lr7/H;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lr7/N;

    .line 9
    .line 10
    invoke-virtual {v0}, Lr7/N;->m()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public S(Ljava/lang/String;ILjava/nio/ByteBuffer;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lr7/b;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lr7/y;->A()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lr7/b;->getServer()Lr7/y;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lr7/a$a;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1, p2, p3}, Lr7/a$a;-><init>(Lr7/a;Ljava/lang/String;ILjava/nio/ByteBuffer;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Lr7/b;->q()Lr7/H;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lr7/N;

    .line 33
    .line 34
    iget-object v0, v0, Lr7/N;->b:Ljava/nio/channels/DatagramChannel;

    .line 35
    .line 36
    new-instance v1, Ljava/net/InetSocketAddress;

    .line 37
    .line 38
    invoke-direct {v1, p1, p2}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p3, v1}, Ljava/nio/channels/DatagramChannel;->send(Ljava/nio/ByteBuffer;Ljava/net/SocketAddress;)I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    :catch_0
    return-void
.end method

.method public T(Ljava/net/InetSocketAddress;Ljava/nio/ByteBuffer;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lr7/b;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lr7/y;->A()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lr7/b;->getServer()Lr7/y;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lr7/a$b;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1, p2}, Lr7/a$b;-><init>(Lr7/a;Ljava/net/InetSocketAddress;Ljava/nio/ByteBuffer;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Lr7/b;->q()Lr7/H;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lr7/N;

    .line 33
    .line 34
    iget-object v0, v0, Lr7/N;->b:Ljava/nio/channels/DatagramChannel;

    .line 35
    .line 36
    new-instance v1, Ljava/net/InetSocketAddress;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-direct {v1, v2, p1}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, p2, v1}, Ljava/nio/channels/DatagramChannel;->send(Ljava/nio/ByteBuffer;Ljava/net/SocketAddress;)I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    :catch_0
    return-void
.end method

.method public t()Ljava/net/InetSocketAddress;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr7/b;->isOpen()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0}, Lr7/b;->t()Ljava/net/InetSocketAddress;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lr7/b;->q()Lr7/H;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lr7/N;

    .line 17
    .line 18
    invoke-virtual {v0}, Lr7/N;->p()Ljava/net/InetSocketAddress;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method
