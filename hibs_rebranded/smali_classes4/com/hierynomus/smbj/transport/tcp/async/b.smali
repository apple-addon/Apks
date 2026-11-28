.class public final synthetic Lcom/hierynomus/smbj/transport/tcp/async/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic a(Ljava/nio/channels/AsynchronousSocketChannel;Ljava/net/SocketAddress;)Ljava/util/concurrent/Future;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ljava/nio/channels/AsynchronousSocketChannel;->connect(Ljava/net/SocketAddress;)Ljava/util/concurrent/Future;

    move-result-object p0

    return-object p0
.end method
