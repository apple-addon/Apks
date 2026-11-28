.class public Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hierynomus/protocol/transport/TransportLayer;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<D::",
        "Lcom/hierynomus/protocol/PacketData<",
        "*>;P::",
        "Lcom/hierynomus/protocol/Packet<",
        "*>;>",
        "Ljava/lang/Object;",
        "Lcom/hierynomus/protocol/transport/TransportLayer<",
        "TP;>;"
    }
.end annotation


# static fields
.field private static final INITIAL_BUFFER_SIZE:I = 0x2328


# instance fields
.field private final handlers:Lcom/hierynomus/protocol/transport/PacketHandlers;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hierynomus/protocol/transport/PacketHandlers<",
            "TD;TP;>;"
        }
    .end annotation
.end field

.field private final logger:Lorg/slf4j/Logger;

.field private output:Ljava/io/BufferedOutputStream;

.field private packetReaderThread:Lcom/hierynomus/smbj/transport/PacketReader;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hierynomus/smbj/transport/PacketReader<",
            "TD;>;"
        }
    .end annotation
.end field

.field private soTimeout:I

.field private socket:Ljava/net/Socket;

.field private socketFactory:Ljavax/net/SocketFactory;

.field private final writeLock:Ljava/util/concurrent/locks/ReentrantLock;


# direct methods
.method public constructor <init>(Ljavax/net/SocketFactory;ILcom/hierynomus/protocol/transport/PacketHandlers;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/net/SocketFactory;",
            "I",
            "Lcom/hierynomus/protocol/transport/PacketHandlers<",
            "TD;TP;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->logger:Lorg/slf4j/Logger;

    .line 13
    .line 14
    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->writeLock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 20
    .line 21
    new-instance v0, Lcom/hierynomus/protocol/commons/socket/ProxySocketFactory;

    .line 22
    .line 23
    invoke-direct {v0}, Lcom/hierynomus/protocol/commons/socket/ProxySocketFactory;-><init>()V

    .line 24
    .line 25
    .line 26
    iput p2, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->soTimeout:I

    .line 27
    .line 28
    iput-object p1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socketFactory:Ljavax/net/SocketFactory;

    .line 29
    .line 30
    iput-object p3, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->handlers:Lcom/hierynomus/protocol/transport/PacketHandlers;

    .line 31
    .line 32
    return-void
.end method

.method private initWithSocket(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socket:Ljava/net/Socket;

    .line 2
    .line 3
    iget v1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->soTimeout:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/io/BufferedOutputStream;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socket:Ljava/net/Socket;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/16 v2, 0x2328

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;I)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->output:Ljava/io/BufferedOutputStream;

    .line 22
    .line 23
    new-instance v0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpPacketReader;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socket:Ljava/net/Socket;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v2, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->handlers:Lcom/hierynomus/protocol/transport/PacketHandlers;

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/hierynomus/protocol/transport/PacketHandlers;->getPacketFactory()Lcom/hierynomus/protocol/transport/PacketFactory;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget-object v3, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->handlers:Lcom/hierynomus/protocol/transport/PacketHandlers;

    .line 38
    .line 39
    invoke-virtual {v3}, Lcom/hierynomus/protocol/transport/PacketHandlers;->getReceiver()Lcom/hierynomus/protocol/transport/PacketReceiver;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-direct {v0, p1, v1, v2, v3}, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpPacketReader;-><init>(Ljava/lang/String;Ljava/io/InputStream;Lcom/hierynomus/protocol/transport/PacketFactory;Lcom/hierynomus/protocol/transport/PacketReceiver;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->packetReaderThread:Lcom/hierynomus/smbj/transport/PacketReader;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/hierynomus/smbj/transport/PacketReader;->start()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private writeDirectTcpPacketHeader(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->output:Ljava/io/BufferedOutputStream;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/io/BufferedOutputStream;->write(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->output:Ljava/io/BufferedOutputStream;

    .line 8
    .line 9
    shr-int/lit8 v1, p1, 0x10

    .line 10
    .line 11
    int-to-byte v1, v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/io/BufferedOutputStream;->write(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->output:Ljava/io/BufferedOutputStream;

    .line 16
    .line 17
    shr-int/lit8 v1, p1, 0x8

    .line 18
    .line 19
    int-to-byte v1, v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/io/BufferedOutputStream;->write(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->output:Ljava/io/BufferedOutputStream;

    .line 24
    .line 25
    and-int/lit16 p1, p1, 0xff

    .line 26
    .line 27
    int-to-byte p1, p1

    .line 28
    invoke-virtual {v0, p1}, Ljava/io/BufferedOutputStream;->write(I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private writePacketData(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hierynomus/protocol/commons/buffer/Buffer<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->output:Ljava/io/BufferedOutputStream;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->array()[B

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->available()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-virtual {v0, v1, v2, p1}, Ljava/io/BufferedOutputStream;->write([BII)V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public connect(Ljava/net/InetSocketAddress;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getHostString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socketFactory:Ljavax/net/SocketFactory;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {v1, v0, p1}, Ljavax/net/SocketFactory;->createSocket(Ljava/lang/String;I)Ljava/net/Socket;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socket:Ljava/net/Socket;

    .line 16
    .line 17
    invoke-direct {p0, v0}, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->initWithSocket(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public disconnect()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->writeLock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->isConnected()Z

    .line 7
    .line 8
    .line 9
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->writeLock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->packetReaderThread:Lcom/hierynomus/smbj/transport/PacketReader;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/hierynomus/smbj/transport/PacketReader;->stop()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socket:Ljava/net/Socket;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socket:Ljava/net/Socket;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->output:Ljava/io/BufferedOutputStream;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 49
    .line 50
    .line 51
    iput-object v1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->output:Ljava/io/BufferedOutputStream;

    .line 52
    .line 53
    :cond_2
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socket:Ljava/net/Socket;

    .line 54
    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/net/Socket;->close()V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socket:Ljava/net/Socket;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    .line 62
    :cond_3
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->writeLock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :goto_1
    iget-object v1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->writeLock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 71
    .line 72
    .line 73
    throw v0
.end method

.method public isConnected()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socket:Ljava/net/Socket;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/net/Socket;->isConnected()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socket:Ljava/net/Socket;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/net/Socket;->isClosed()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    return v0
.end method

.method public setSoTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->soTimeout:I

    .line 2
    .line 3
    return-void
.end method

.method public setSocketFactory(Ljavax/net/SocketFactory;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->socketFactory:Ljavax/net/SocketFactory;

    .line 2
    .line 3
    return-void
.end method

.method public write(Lcom/hierynomus/protocol/Packet;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TP;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    const-string v1, "Acquiring write lock to send packet << {} >>"

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->writeLock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p0}, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->isConnected()Z

    .line 14
    .line 15
    .line 16
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    :try_start_1
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->logger:Lorg/slf4j/Logger;

    .line 20
    .line 21
    const-string v1, "Writing packet {}"

    .line 22
    .line 23
    invoke-interface {v0, v1, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->handlers:Lcom/hierynomus/protocol/transport/PacketHandlers;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/hierynomus/protocol/transport/PacketHandlers;->getSerializer()Lcom/hierynomus/protocol/transport/PacketSerializer;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0, p1}, Lcom/hierynomus/protocol/transport/PacketSerializer;->write(Lcom/hierynomus/protocol/Packet;)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->available()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-direct {p0, v1}, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->writeDirectTcpPacketHeader(I)V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0, v0}, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->writePacketData(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->output:Ljava/io/BufferedOutputStream;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/io/BufferedOutputStream;->flush()V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->logger:Lorg/slf4j/Logger;

    .line 52
    .line 53
    const-string v1, "Packet {} sent, lock released."

    .line 54
    .line 55
    invoke-interface {v0, v1, p1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->writeLock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-exception p1

    .line 67
    :try_start_2
    new-instance v0, Lcom/hierynomus/protocol/transport/TransportException;

    .line 68
    .line 69
    invoke-direct {v0, p1}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    throw v0

    .line 73
    :cond_0
    new-instance v0, Lcom/hierynomus/protocol/transport/TransportException;

    .line 74
    .line 75
    const-string v1, "Cannot write %s as transport is disconnected"

    .line 76
    .line 77
    const/4 v2, 0x1

    .line 78
    new-array v2, v2, [Ljava/lang/Object;

    .line 79
    .line 80
    const/4 v3, 0x0

    .line 81
    aput-object p1, v2, v3

    .line 82
    .line 83
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-direct {v0, p1}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 91
    :goto_0
    iget-object v0, p0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransport;->writeLock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 94
    .line 95
    .line 96
    throw p1
.end method
