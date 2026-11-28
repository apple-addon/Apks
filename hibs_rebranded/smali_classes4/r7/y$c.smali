.class public Lr7/y$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/y;->s(Ljava/net/InetSocketAddress;Ls7/b;Ls7/g;)Lr7/y$k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/y$k;

.field public final synthetic b:Ls7/b;

.field public final synthetic c:Ls7/g;

.field public final synthetic d:Ljava/net/InetSocketAddress;

.field public final synthetic e:Lr7/y;


# direct methods
.method public constructor <init>(Lr7/y;Lr7/y$k;Ls7/b;Ls7/g;Ljava/net/InetSocketAddress;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/y$c;->e:Lr7/y;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/y$c;->a:Lr7/y$k;

    .line 4
    .line 5
    iput-object p3, p0, Lr7/y$c;->b:Ls7/b;

    .line 6
    .line 7
    iput-object p4, p0, Lr7/y$c;->c:Ls7/g;

    .line 8
    .line 9
    iput-object p5, p0, Lr7/y$c;->d:Ljava/net/InetSocketAddress;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lr7/y$c;->a:Lr7/y$k;

    .line 3
    .line 4
    invoke-virtual {v1}, Lu7/M;->isCancelled()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v1, p0, Lr7/y$c;->a:Lr7/y$k;

    .line 12
    .line 13
    iget-object v2, p0, Lr7/y$c;->b:Ls7/b;

    .line 14
    .line 15
    iput-object v2, v1, Lr7/y$k;->l:Ls7/b;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    :try_start_0
    invoke-static {}, Ljava/nio/channels/SocketChannel;->open()Ljava/nio/channels/SocketChannel;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iput-object v3, v1, Lr7/y$k;->k:Ljava/nio/channels/SocketChannel;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 23
    .line 24
    :try_start_1
    invoke-virtual {v3, v0}, Ljava/nio/channels/SelectableChannel;->configureBlocking(Z)Ljava/nio/channels/SelectableChannel;

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lr7/y$c;->e:Lr7/y;

    .line 28
    .line 29
    invoke-static {v1}, Lr7/y;->l(Lr7/y;)Lr7/W;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Lr7/W;->c()Ljava/nio/channels/Selector;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const/16 v4, 0x8

    .line 38
    .line 39
    invoke-virtual {v3, v1, v4}, Ljava/nio/channels/SelectableChannel;->register(Ljava/nio/channels/Selector;I)Ljava/nio/channels/SelectionKey;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget-object v1, p0, Lr7/y$c;->a:Lr7/y$k;

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Ljava/nio/channels/SelectionKey;->attach(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lr7/y$c;->c:Ls7/g;

    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/nio/channels/SocketChannel;->socket()Ljava/net/Socket;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v4}, Ljava/net/Socket;->getLocalPort()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    invoke-interface {v1, v4}, Ls7/g;->a(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v1

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    :goto_0
    iget-object v1, p0, Lr7/y$c;->d:Ljava/net/InetSocketAddress;

    .line 67
    .line 68
    invoke-virtual {v3, v1}, Ljava/nio/channels/SocketChannel;->connect(Ljava/net/SocketAddress;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :catchall_1
    move-exception v1

    .line 73
    move-object v3, v2

    .line 74
    :goto_1
    if-eqz v2, :cond_2

    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 77
    .line 78
    .line 79
    :cond_2
    const/4 v2, 0x1

    .line 80
    new-array v2, v2, [Ljava/io/Closeable;

    .line 81
    .line 82
    aput-object v3, v2, v0

    .line 83
    .line 84
    invoke-static {v2}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, Lr7/y$c;->a:Lr7/y$k;

    .line 88
    .line 89
    new-instance v2, Ljava/lang/RuntimeException;

    .line 90
    .line 91
    invoke-direct {v2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v2}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 95
    .line 96
    .line 97
    :goto_2
    return-void
.end method
