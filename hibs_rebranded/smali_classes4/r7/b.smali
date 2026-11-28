.class public Lr7/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/A;


# instance fields
.field public a:Ljava/net/InetSocketAddress;

.field public b:Lr7/H;

.field public c:Ljava/nio/channels/SelectionKey;

.field public d:Lr7/y;

.field public e:Lr7/G;

.field public f:LD7/a;

.field public g:Z

.field public h:Ls7/j;

.field public i:Ls7/d;

.field public j:Ls7/a;

.field public k:Z

.field public l:Ljava/lang/Exception;

.field public m:Ls7/a;

.field public n:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lr7/G;

    .line 5
    .line 6
    invoke-direct {v0}, Lr7/G;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lr7/b;->e:Lr7/G;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lr7/b;->n:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public G()V
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/b;->b:Lr7/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/H;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lr7/b;->c:Ljava/nio/channels/SelectionKey;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->interestOps()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, -0x5

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/nio/channels/SelectionKey;->interestOps(I)Ljava/nio/channels/SelectionKey;

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lr7/b;->h:Ls7/j;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Ls7/j;->a()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public H()I
    .locals 7

    .line 1
    invoke-virtual {p0}, Lr7/b;->P()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lr7/b;->n:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return v1

    .line 10
    :cond_0
    iget-object v0, p0, Lr7/b;->f:LD7/a;

    .line 11
    .line 12
    invoke-virtual {v0}, LD7/a;->a()Ljava/nio/ByteBuffer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    iget-object v2, p0, Lr7/b;->b:Lr7/H;

    .line 17
    .line 18
    invoke-interface {v2, v0}, Ljava/nio/channels/ReadableByteChannel;->read(Ljava/nio/ByteBuffer;)I

    .line 19
    .line 20
    .line 21
    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    int-to-long v2, v2

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception v2

    .line 25
    invoke-virtual {p0}, Lr7/b;->l()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v2}, Lr7/b;->N(Ljava/lang/Exception;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v2}, Lr7/b;->I(Ljava/lang/Exception;)V

    .line 32
    .line 33
    .line 34
    const-wide/16 v2, -0x1

    .line 35
    .line 36
    :goto_0
    const-wide/16 v4, 0x0

    .line 37
    .line 38
    cmp-long v6, v2, v4

    .line 39
    .line 40
    if-gez v6, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Lr7/b;->l()V

    .line 43
    .line 44
    .line 45
    const/4 v4, 0x1

    .line 46
    const/4 v1, 0x1

    .line 47
    const/4 v5, 0x0

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    int-to-long v4, v1

    .line 50
    add-long/2addr v4, v2

    .line 51
    long-to-int v5, v4

    .line 52
    :goto_1
    if-lez v6, :cond_2

    .line 53
    .line 54
    iget-object v4, p0, Lr7/b;->f:LD7/a;

    .line 55
    .line 56
    invoke-virtual {v4, v2, v3}, LD7/a;->g(J)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, Lr7/b;->e:Lr7/G;

    .line 63
    .line 64
    invoke-virtual {v2, v0}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lr7/b;->e:Lr7/G;

    .line 68
    .line 69
    invoke-static {p0, v0}, Lr7/b0;->a(Lr7/I;Lr7/G;)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    invoke-static {v0}, Lr7/G;->M(Ljava/nio/ByteBuffer;)V

    .line 74
    .line 75
    .line 76
    :goto_2
    if-eqz v1, :cond_3

    .line 77
    .line 78
    const/4 v0, 0x0

    .line 79
    invoke-virtual {p0, v0}, Lr7/b;->N(Ljava/lang/Exception;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v0}, Lr7/b;->I(Ljava/lang/Exception;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    return v5
.end method

.method public I(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lr7/b;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lr7/b;->g:Z

    .line 8
    .line 9
    iget-object v0, p0, Lr7/b;->j:Ls7/a;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput-object p1, p0, Lr7/b;->j:Ls7/a;

    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public K()Ls7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->i:Ls7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public L(Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/b;->m:Ls7/a;

    .line 2
    .line 3
    return-void
.end method

.method public M(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lr7/b;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lr7/b;->k:Z

    .line 8
    .line 9
    iget-object v0, p0, Lr7/b;->m:Ls7/a;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    if-eqz p1, :cond_2

    .line 18
    .line 19
    const-string v0, "NIO"

    .line 20
    .line 21
    const-string v1, "Unhandled exception"

    .line 22
    .line 23
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 24
    .line 25
    .line 26
    :cond_2
    :goto_0
    return-void
.end method

.method public N(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->e:Lr7/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/G;->w()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lr7/b;->l:Ljava/lang/Exception;

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lr7/b;->M(Ljava/lang/Exception;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public O(Lr7/y;Ljava/nio/channels/SelectionKey;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/b;->d:Lr7/y;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/b;->c:Ljava/nio/channels/SelectionKey;

    .line 4
    .line 5
    return-void
.end method

.method public final P()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->e:Lr7/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/G;->w()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lr7/b;->e:Lr7/G;

    .line 10
    .line 11
    invoke-static {p0, v0}, Lr7/b0;->a(Lr7/I;Lr7/G;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr7/b;->l()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lr7/b;->I(Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e(Ljava/nio/channels/DatagramChannel;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lr7/N;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lr7/N;-><init>(Ljava/nio/channels/DatagramChannel;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lr7/b;->b:Lr7/H;

    .line 7
    .line 8
    new-instance p1, LD7/a;

    .line 9
    .line 10
    const/16 v0, 0x2000

    .line 11
    .line 12
    invoke-direct {p1, v0}, LD7/a;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lr7/b;->f:LD7/a;

    .line 16
    .line 17
    return-void
.end method

.method public end()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->b:Lr7/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/H;->j()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Ljava/nio/channels/SocketChannel;Ljava/net/InetSocketAddress;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iput-object p2, p0, Lr7/b;->a:Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    new-instance p2, LD7/a;

    .line 4
    .line 5
    invoke-direct {p2}, LD7/a;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Lr7/b;->f:LD7/a;

    .line 9
    .line 10
    new-instance p2, Lr7/Y;

    .line 11
    .line 12
    invoke-direct {p2, p1}, Lr7/Y;-><init>(Ljava/nio/channels/SocketChannel;)V

    .line 13
    .line 14
    .line 15
    iput-object p2, p0, Lr7/b;->b:Lr7/H;

    .line 16
    .line 17
    return-void
.end method

.method public getClosedCallback()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->j:Ls7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->d:Lr7/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWriteableCallback()Ls7/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->h:Ls7/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->m:Ls7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public isChunked()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->b:Lr7/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/H;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->b:Lr7/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/H;->isConnected()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lr7/b;->c:Ljava/nio/channels/SelectionKey;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->isValid()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public isPaused()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lr7/b;->n:Z

    .line 2
    .line 3
    return v0
.end method

.method public final l()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->c:Ljava/nio/channels/SelectionKey;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lr7/b;->b:Lr7/H;

    .line 7
    .line 8
    invoke-virtual {v0}, Lr7/H;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    :catch_0
    return-void
.end method

.method public m(Ls7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/b;->i:Ls7/d;

    .line 2
    .line 3
    return-void
.end method

.method public pause()V
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/b;->d:Lr7/y;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/y;->A()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lr7/b;->d:Lr7/y;

    .line 14
    .line 15
    new-instance v1, Lr7/b$b;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lr7/b$b;-><init>(Lr7/b;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-boolean v0, p0, Lr7/b;->n:Z

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    const/4 v0, 0x1

    .line 30
    iput-boolean v0, p0, Lr7/b;->n:Z

    .line 31
    .line 32
    :try_start_0
    iget-object v0, p0, Lr7/b;->c:Ljava/nio/channels/SelectionKey;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->interestOps()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    and-int/lit8 v1, v1, -0x2

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/nio/channels/SelectionKey;->interestOps(I)Ljava/nio/channels/SelectionKey;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    :catch_0
    return-void
.end method

.method public q()Lr7/H;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->b:Lr7/H;

    .line 2
    .line 3
    return-object v0
.end method

.method public r()Ljava/net/InetAddress;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->b:Lr7/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/H;->getLocalAddress()Ljava/net/InetAddress;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public resume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/b;->d:Lr7/y;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/y;->A()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lr7/b;->d:Lr7/y;

    .line 14
    .line 15
    new-instance v1, Lr7/b$c;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lr7/b$c;-><init>(Lr7/b;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-boolean v0, p0, Lr7/b;->n:Z

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    iput-boolean v0, p0, Lr7/b;->n:Z

    .line 31
    .line 32
    :try_start_0
    iget-object v0, p0, Lr7/b;->c:Ljava/nio/channels/SelectionKey;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->interestOps()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    or-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/nio/channels/SelectionKey;->interestOps(I)Ljava/nio/channels/SelectionKey;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catch_0
    nop

    .line 45
    :goto_0
    invoke-virtual {p0}, Lr7/b;->P()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lr7/b;->isOpen()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    iget-object v0, p0, Lr7/b;->l:Ljava/lang/Exception;

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Lr7/b;->N(Ljava/lang/Exception;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void
.end method

.method public s()I
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->b:Lr7/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/H;->getLocalPort()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public setClosedCallback(Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/b;->j:Ls7/a;

    .line 2
    .line 3
    return-void
.end method

.method public setWriteableCallback(Ls7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/b;->h:Ls7/j;

    .line 2
    .line 3
    return-void
.end method

.method public t()Ljava/net/InetSocketAddress;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b;->a:Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    return-object v0
.end method

.method public v()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public w()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr7/b;->q()Lr7/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lr7/H;->c()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public write(Lr7/G;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lr7/b;->d:Lr7/y;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/y;->A()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lr7/b;->d:Lr7/y;

    .line 14
    .line 15
    new-instance v1, Lr7/b$a;

    .line 16
    .line 17
    invoke-direct {v1, p0, p1}, Lr7/b$a;-><init>(Lr7/b;Lr7/G;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v0, p0, Lr7/b;->b:Lr7/H;

    .line 25
    .line 26
    invoke-virtual {v0}, Lr7/H;->isConnected()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    :try_start_0
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {p1}, Lr7/G;->o()[Ljava/nio/ByteBuffer;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v2, p0, Lr7/b;->b:Lr7/H;

    .line 42
    .line 43
    invoke-virtual {v2, v1}, Lr7/H;->k([Ljava/nio/ByteBuffer;)I

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v1}, Lr7/G;->c([Ljava/nio/ByteBuffer;)Lr7/G;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p0, v1}, Lr7/b;->z(I)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lr7/b;->d:Lr7/y;

    .line 57
    .line 58
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    sub-int/2addr v0, p1

    .line 63
    invoke-virtual {v1, v0}, Lr7/y;->Y(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catch_0
    move-exception p1

    .line 68
    invoke-virtual {p0}, Lr7/b;->l()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p1}, Lr7/b;->N(Ljava/lang/Exception;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lr7/b;->I(Ljava/lang/Exception;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method

.method public final z(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr7/b;->c:Ljava/nio/channels/SelectionKey;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->isValid()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-lez p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lr7/b;->c:Ljava/nio/channels/SelectionKey;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/nio/channels/SelectionKey;->interestOps()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    or-int/lit8 v0, v0, 0x4

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/nio/channels/SelectionKey;->interestOps(I)Ljava/nio/channels/SelectionKey;

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, Lr7/b;->c:Ljava/nio/channels/SelectionKey;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/nio/channels/SelectionKey;->interestOps()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    and-int/lit8 v0, v0, -0x5

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/nio/channels/SelectionKey;->interestOps(I)Ljava/nio/channels/SelectionKey;

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void

    .line 35
    :cond_1
    new-instance p1, Ljava/io/IOException;

    .line 36
    .line 37
    new-instance v0, Ljava/nio/channels/CancelledKeyException;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/nio/channels/CancelledKeyException;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method
