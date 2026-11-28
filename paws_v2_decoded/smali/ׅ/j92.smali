.class public abstract Lׅ/j92;
.super Lׅ/i1;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final e:Lׅ/vv0;

.field public static final f:I


# instance fields
.field public final C:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public O:Ljava/nio/channels/Selector;

.field public a:I

.field public final b:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final c:Ljava/util/LinkedList;

.field public final d:Lׅ/es2;

.field public o:Ljava/lang/Thread;

.field public p:Ljava/net/InetSocketAddress;

.field public О:Ljava/nio/channels/ServerSocketChannel;

.field public final С:Ljava/util/ArrayList;

.field public final о:Ljava/util/List;

.field public final р:Ljava/util/HashSet;

.field public final с:Ljava/util/concurrent/LinkedBlockingQueue;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lׅ/an0;->В:I

    .line 2
    .line 3
    const-class v0, Lׅ/j92;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lׅ/an0;->B(Ljava/lang/String;)Lׅ/vv0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lׅ/j92;->e:Lׅ/vv0;

    .line 14
    .line 15
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    sput v0, Lׅ/j92;->f:I

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(Ljava/net/InetSocketAddress;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lׅ/i1;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lׅ/j92;->C:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    .line 17
    iput v2, p0, Lׅ/j92;->a:I

    .line 18
    .line 19
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    .line 21
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lׅ/j92;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 25
    .line 26
    new-instance v1, Lׅ/es2;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lׅ/j92;->d:Lׅ/es2;

    .line 32
    .line 33
    sget v1, Lׅ/j92;->f:I

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    if-lt v1, v3, :cond_1

    .line 37
    .line 38
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 39
    .line 40
    iput-object v3, p0, Lׅ/j92;->о:Ljava/util/List;

    .line 41
    .line 42
    iput-object p1, p0, Lׅ/j92;->p:Ljava/net/InetSocketAddress;

    .line 43
    .line 44
    iput-object v0, p0, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 45
    .line 46
    iput-boolean v2, p0, Lׅ/i1;->X:Z

    .line 47
    .line 48
    new-instance p1, Ljava/util/LinkedList;

    .line 49
    .line 50
    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lׅ/j92;->c:Ljava/util/LinkedList;

    .line 54
    .line 55
    new-instance p1, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Lׅ/j92;->С:Ljava/util/ArrayList;

    .line 61
    .line 62
    new-instance p1, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 63
    .line 64
    invoke-direct {p1}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Lׅ/j92;->с:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 68
    .line 69
    :goto_0
    if-ge v2, v1, :cond_0

    .line 70
    .line 71
    new-instance p1, Lׅ/i92;

    .line 72
    .line 73
    invoke-direct {p1, p0}, Lׅ/i92;-><init>(Lׅ/j92;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lׅ/j92;->С:Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    add-int/lit8 v2, v2, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    return-void

    .line 85
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 86
    .line 87
    const-string v0, "address and connectionscontainer must not be null and you need at least 1 decoder"

    .line 88
    .line 89
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p1
.end method

.method public static k(Ljava/nio/channels/SelectionKey;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lׅ/e92;

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/e92;->х:Ljava/nio/channels/SocketChannel;

    .line 8
    .line 9
    iget-object v2, v0, Lׅ/e92;->В:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/util/concurrent/LinkedBlockingQueue;->peek()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    check-cast v3, Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-interface {v1, v3}, Ljava/nio/channels/WritableByteChannel;->write(Ljava/nio/ByteBuffer;)I

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/nio/Buffer;->remaining()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-lez v3, :cond_1

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    invoke-virtual {v2}, Ljava/util/concurrent/LinkedBlockingQueue;->poll()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/util/concurrent/LinkedBlockingQueue;->peek()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/nio/ByteBuffer;

    .line 38
    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    :goto_0
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    iget-boolean v1, v0, Lׅ/e92;->X:Z

    .line 48
    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    iget-object v1, v0, Lׅ/e92;->у:Lׅ/mv;

    .line 52
    .line 53
    if-eqz v1, :cond_3

    .line 54
    .line 55
    iget v1, v1, Lׅ/lv;->В:I

    .line 56
    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    const/4 v2, 0x2

    .line 60
    if-ne v1, v2, :cond_3

    .line 61
    .line 62
    iget-object v1, v0, Lׅ/e92;->Р:Ljava/lang/Boolean;

    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    iget-object v1, v0, Lׅ/e92;->H:Ljava/lang/Integer;

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    iget-object v2, v0, Lׅ/e92;->Н:Ljava/lang/String;

    .line 73
    .line 74
    iget-object v3, v0, Lׅ/e92;->Р:Ljava/lang/Boolean;

    .line 75
    .line 76
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    invoke-virtual {v0, v2, v1, v3}, Lׅ/e92;->B(Ljava/lang/String;IZ)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    const-string v0, "this method must be used in conjunction with flushAndClose"

    .line 87
    .line 88
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p0

    .line 92
    :cond_3
    :goto_1
    invoke-virtual {p0}, Ljava/nio/channels/SelectionKey;->isValid()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_4

    .line 97
    .line 98
    const/4 v0, 0x1

    .line 99
    invoke-virtual {p0, v0}, Ljava/nio/channels/SelectionKey;->interestOps(I)Ljava/nio/channels/SelectionKey;

    .line 100
    .line 101
    .line 102
    :cond_4
    :goto_2
    return-void
.end method

.method public static m(Ljava/nio/channels/SelectionKey;Lׅ/e92;Ljava/io/IOException;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 p2, 0x0

    .line 8
    const/16 v0, 0x3ee

    .line 9
    .line 10
    invoke-virtual {p1, p0, v0, p2}, Lׅ/e92;->B(Ljava/lang/String;IZ)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/nio/channels/SelectionKey;->channel()Ljava/nio/channels/SelectableChannel;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->isOpen()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    :try_start_0
    invoke-virtual {p0}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    :catch_0
    sget-object p0, Lׅ/j92;->e:Lׅ/vv0;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/String;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    new-instance v1, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lׅ/c92;

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    move-object v3, v2

    .line 29
    check-cast v3, Lׅ/e92;

    .line 30
    .line 31
    iget-object v3, v3, Lׅ/e92;->у:Lׅ/mv;

    .line 32
    .line 33
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-nez v4, :cond_1

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    new-instance v4, Lׅ/sg;

    .line 43
    .line 44
    const/4 v5, 0x2

    .line 45
    invoke-direct {v4, v5, v5}, Lׅ/sg;-><init>(II)V

    .line 46
    .line 47
    .line 48
    sget-object v5, Lׅ/rk;->В:Ljava/nio/charset/CodingErrorAction;

    .line 49
    .line 50
    :try_start_0
    const-string v5, "UTF8"

    .line 51
    .line 52
    invoke-virtual {p1, v5}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 53
    .line 54
    .line 55
    move-result-object v5
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_1

    .line 56
    invoke-static {v5}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    iput-object v5, v4, Lׅ/ro;->А:Ljava/nio/ByteBuffer;

    .line 61
    .line 62
    :try_start_1
    invoke-virtual {v4}, Lׅ/sg;->B()V
    :try_end_1
    .catch Lׅ/qg0; {:try_start_1 .. :try_end_1} :catch_0

    .line 63
    .line 64
    .line 65
    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-eqz v4, :cond_1

    .line 70
    .line 71
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :catch_0
    move-exception p1

    .line 76
    new-instance v0, Lׅ/vw0;

    .line 77
    .line 78
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :catch_1
    new-instance p1, Lׅ/zm;

    .line 83
    .line 84
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 85
    .line 86
    .line 87
    throw p1

    .line 88
    :cond_1
    :goto_1
    :try_start_2
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    check-cast v3, Ljava/util/Collection;

    .line 93
    .line 94
    check-cast v2, Lׅ/e92;

    .line 95
    .line 96
    invoke-virtual {v2, v3}, Lׅ/e92;->у(Ljava/util/Collection;)V
    :try_end_2
    .catch Lׅ/m92; {:try_start_2 .. :try_end_2} :catch_2

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :catch_2
    nop

    .line 101
    goto :goto_0

    .line 102
    :cond_2
    return-void

    .line 103
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 104
    .line 105
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 106
    .line 107
    .line 108
    throw p1
.end method

.method public final f(Ljava/util/Iterator;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/j92;->О:Ljava/nio/channels/ServerSocketChannel;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/ServerSocketChannel;->accept()Ljava/nio/channels/SocketChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Ljava/nio/channels/SelectableChannel;->configureBlocking(Z)Ljava/nio/channels/SelectableChannel;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/nio/channels/SocketChannel;->socket()Ljava/net/Socket;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-boolean v2, p0, Lׅ/i1;->X:Z

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/net/Socket;->setTcpNoDelay(Z)V

    .line 21
    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {v1, v2}, Ljava/net/Socket;->setKeepAlive(Z)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lׅ/j92;->d:Lׅ/es2;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    new-instance v1, Lׅ/e92;

    .line 33
    .line 34
    iget-object v3, p0, Lׅ/j92;->о:Ljava/util/List;

    .line 35
    .line 36
    invoke-direct {v1, p0, v3}, Lׅ/e92;-><init>(Lׅ/j92;Ljava/util/List;)V

    .line 37
    .line 38
    .line 39
    iget-object v3, p0, Lׅ/j92;->O:Ljava/nio/channels/Selector;

    .line 40
    .line 41
    invoke-virtual {v0, v3, v2, v1}, Ljava/nio/channels/SelectableChannel;->register(Ljava/nio/channels/Selector;ILjava/lang/Object;)Ljava/nio/channels/SelectionKey;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    iput-object v3, v1, Lׅ/e92;->A:Ljava/nio/channels/SelectionKey;

    .line 46
    .line 47
    :try_start_0
    iput-object v0, v1, Lׅ/e92;->х:Ljava/nio/channels/SocketChannel;

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lׅ/j92;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iget-object v3, p0, Lׅ/j92;->С:Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    mul-int/lit8 v3, v3, 0x2

    .line 65
    .line 66
    add-int/2addr v3, v2

    .line 67
    if-lt v0, v3, :cond_1

    .line 68
    .line 69
    :goto_0
    return-void

    .line 70
    :cond_1
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lׅ/j92;->с:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 74
    .line 75
    const/16 v0, 0x4000

    .line 76
    .line 77
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p1, v0}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :catch_0
    move-exception p1

    .line 86
    iget-object v0, v1, Lׅ/e92;->A:Ljava/nio/channels/SelectionKey;

    .line 87
    .line 88
    if-eqz v0, :cond_2

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 91
    .line 92
    .line 93
    :cond_2
    iget-object v0, v1, Lׅ/e92;->A:Ljava/nio/channels/SelectionKey;

    .line 94
    .line 95
    const/4 v1, 0x0

    .line 96
    invoke-static {v0, v1, p1}, Lׅ/j92;->m(Ljava/nio/channels/SelectionKey;Lׅ/e92;Ljava/io/IOException;)V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final g()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/j92;->c:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lׅ/e92;

    .line 16
    .line 17
    iget-object v0, v0, Lׅ/e92;->х:Ljava/nio/channels/SocketChannel;

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lׅ/j92;->с:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/concurrent/LinkedBlockingQueue;->take()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 28
    .line 29
    :try_start_0
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    throw v0

    .line 34
    :catch_0
    move-exception v1

    .line 35
    invoke-virtual {p0, v0}, Lׅ/j92;->u(Ljava/nio/ByteBuffer;)V

    .line 36
    .line 37
    .line 38
    throw v1

    .line 39
    :cond_1
    new-instance v0, Ljava/lang/ClassCastException;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 42
    .line 43
    .line 44
    throw v0
.end method

.method public final h(Ljava/nio/channels/SelectionKey;Ljava/util/Iterator;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lׅ/e92;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/j92;->с:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/concurrent/LinkedBlockingQueue;->take()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/nio/ByteBuffer;

    .line 14
    .line 15
    iget-object v2, v0, Lׅ/e92;->х:Ljava/nio/channels/SocketChannel;

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 20
    .line 21
    .line 22
    new-instance p2, Ljava/io/IOException;

    .line 23
    .line 24
    invoke-direct {p2}, Ljava/io/IOException;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-static {p1, v0, p2}, Lׅ/j92;->m(Ljava/nio/channels/SelectionKey;Lׅ/e92;Ljava/io/IOException;)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    return p1

    .line 32
    :cond_0
    :try_start_0
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 33
    .line 34
    .line 35
    invoke-interface {v2, v1}, Ljava/nio/channels/ReadableByteChannel;->read(Ljava/nio/ByteBuffer;)I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 40
    .line 41
    .line 42
    const/4 v2, -0x1

    .line 43
    const/4 v3, 0x1

    .line 44
    if-ne p1, v2, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, Lׅ/e92;->Х()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    if-eqz p1, :cond_4

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    iget-object p1, v0, Lׅ/e92;->B:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 59
    .line 60
    invoke-virtual {p1, v1}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object p1, v0, Lׅ/e92;->Х:Lׅ/i92;

    .line 64
    .line 65
    if-nez p1, :cond_2

    .line 66
    .line 67
    iget-object p1, p0, Lׅ/j92;->С:Ljava/util/ArrayList;

    .line 68
    .line 69
    iget v2, p0, Lׅ/j92;->a:I

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    rem-int/2addr v2, v4

    .line 76
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Lׅ/i92;

    .line 81
    .line 82
    iput-object p1, v0, Lׅ/e92;->Х:Lׅ/i92;

    .line 83
    .line 84
    iget p1, p0, Lׅ/j92;->a:I

    .line 85
    .line 86
    add-int/2addr p1, v3

    .line 87
    iput p1, p0, Lׅ/j92;->a:I

    .line 88
    .line 89
    :cond_2
    iget-object p1, v0, Lׅ/e92;->Х:Lׅ/i92;

    .line 90
    .line 91
    iget-object p1, p1, Lׅ/i92;->B:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {p2}, Ljava/util/Iterator;->remove()V

    .line 97
    .line 98
    .line 99
    return v3

    .line 100
    :catch_0
    move-exception p1

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    invoke-virtual {p0, v1}, Lׅ/j92;->u(Ljava/nio/ByteBuffer;)V

    .line 103
    .line 104
    .line 105
    return v3

    .line 106
    :cond_4
    :goto_0
    invoke-virtual {p0, v1}, Lׅ/j92;->u(Ljava/nio/ByteBuffer;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 107
    .line 108
    .line 109
    return v3

    .line 110
    :goto_1
    invoke-virtual {p0, v1}, Lׅ/j92;->u(Ljava/nio/ByteBuffer;)V

    .line 111
    .line 112
    .line 113
    throw p1
.end method

.method public final i()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/i1;->Р:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/i1;->x:Ljava/util/Timer;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/i1;->y:Lׅ/h1;

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_4

    .line 17
    :cond_0
    :goto_0
    iput-boolean v3, p0, Lׅ/i1;->H:Z

    .line 18
    .line 19
    sget-object v1, Lׅ/i1;->P:Lׅ/vv0;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lׅ/i1;->x:Ljava/util/Timer;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/util/Timer;->cancel()V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, Lׅ/i1;->x:Ljava/util/Timer;

    .line 32
    .line 33
    :cond_1
    iget-object v1, p0, Lׅ/i1;->y:Lׅ/h1;

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/util/TimerTask;->cancel()Z

    .line 38
    .line 39
    .line 40
    iput-object v2, p0, Lׅ/i1;->y:Lׅ/h1;

    .line 41
    .line 42
    :cond_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    iget-object v0, p0, Lׅ/j92;->С:Ljava/util/ArrayList;

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    :goto_1
    if-ge v3, v1, :cond_3

    .line 52
    .line 53
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    add-int/lit8 v3, v3, 0x1

    .line 58
    .line 59
    check-cast v4, Lׅ/i92;

    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/lang/Thread;->interrupt()V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    iget-object v0, p0, Lׅ/j92;->O:Ljava/nio/channels/Selector;

    .line 66
    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    :try_start_1
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :catch_0
    move-exception v0

    .line 74
    sget-object v1, Lׅ/j92;->e:Lׅ/vv0;

    .line 75
    .line 76
    const-string v3, "IOException during selector.close"

    .line 77
    .line 78
    invoke-virtual {v1, v3, v0}, Lׅ/vv0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v2, v0}, Lׅ/j92;->n(Lׅ/c92;Ljava/lang/Exception;)V

    .line 82
    .line 83
    .line 84
    :cond_4
    :goto_2
    iget-object v0, p0, Lׅ/j92;->О:Ljava/nio/channels/ServerSocketChannel;

    .line 85
    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    :try_start_2
    invoke-virtual {v0}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 89
    .line 90
    .line 91
    goto :goto_3

    .line 92
    :catch_1
    move-exception v0

    .line 93
    sget-object v1, Lׅ/j92;->e:Lׅ/vv0;

    .line 94
    .line 95
    const-string v3, "IOException during server.close"

    .line 96
    .line 97
    invoke-virtual {v1, v3, v0}, Lׅ/vv0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v2, v0}, Lׅ/j92;->n(Lׅ/c92;Ljava/lang/Exception;)V

    .line 101
    .line 102
    .line 103
    :cond_5
    :goto_3
    return-void

    .line 104
    :goto_4
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 105
    throw v1
.end method

.method public final j()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/j92;->o:Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "WebSocketSelector-"

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lׅ/j92;->o:Ljava/lang/Thread;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Thread;->getId()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    :try_start_0
    invoke-static {}, Ljava/nio/channels/ServerSocketChannel;->open()Ljava/nio/channels/ServerSocketChannel;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lׅ/j92;->О:Ljava/nio/channels/ServerSocketChannel;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/nio/channels/SelectableChannel;->configureBlocking(Z)Ljava/nio/channels/SelectableChannel;

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lׅ/j92;->О:Ljava/nio/channels/ServerSocketChannel;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/nio/channels/ServerSocketChannel;->socket()Ljava/net/ServerSocket;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const/16 v2, 0x4000

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/net/ServerSocket;->setReceiveBufferSize(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v0}, Ljava/net/ServerSocket;->setReuseAddress(Z)V

    .line 48
    .line 49
    .line 50
    iget-object v2, p0, Lׅ/j92;->p:Ljava/net/InetSocketAddress;

    .line 51
    .line 52
    const/16 v3, 0x64

    .line 53
    .line 54
    :goto_0
    add-int/lit8 v4, v3, -0x1

    .line 55
    .line 56
    const/4 v5, 0x1

    .line 57
    if-lez v3, :cond_1

    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/net/ServerSocket;->isBound()Z

    .line 60
    .line 61
    .line 62
    move-result v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 63
    if-nez v3, :cond_1

    .line 64
    .line 65
    :try_start_1
    invoke-virtual {v1, v2}, Ljava/net/ServerSocket;->bind(Ljava/net/SocketAddress;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/net/ServerSocket;->isClosed()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-nez v3, :cond_0

    .line 73
    .line 74
    :goto_1
    move v3, v4

    .line 75
    goto :goto_0

    .line 76
    :cond_0
    new-instance v3, Ljava/net/BindException;

    .line 77
    .line 78
    invoke-direct {v3}, Ljava/net/BindException;-><init>()V

    .line 79
    .line 80
    .line 81
    throw v3
    :try_end_1
    .catch Ljava/net/BindException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 82
    :catch_0
    :try_start_2
    new-instance v3, Ljava/net/InetSocketAddress;

    .line 83
    .line 84
    invoke-virtual {v2}, Ljava/net/InetSocketAddress;->getHostString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {v2}, Ljava/net/InetSocketAddress;->getPort()I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    add-int/2addr v2, v5

    .line 93
    invoke-direct {v3, v6, v2}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 94
    .line 95
    .line 96
    move-object v2, v3

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    invoke-virtual {v1}, Ljava/net/ServerSocket;->isBound()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_4

    .line 103
    .line 104
    iget-object v1, p0, Lׅ/j92;->p:Ljava/net/InetSocketAddress;

    .line 105
    .line 106
    if-eq v2, v1, :cond_2

    .line 107
    .line 108
    monitor-enter p0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 109
    :try_start_3
    iput-object v2, p0, Lׅ/j92;->p:Ljava/net/InetSocketAddress;

    .line 110
    .line 111
    monitor-exit p0

    .line 112
    goto :goto_2

    .line 113
    :catchall_0
    move-exception v1

    .line 114
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 115
    :try_start_4
    throw v1

    .line 116
    :catch_1
    move-exception v1

    .line 117
    goto :goto_4

    .line 118
    :cond_2
    :goto_2
    invoke-static {}, Ljava/nio/channels/Selector;->open()Ljava/nio/channels/Selector;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    iput-object v1, p0, Lׅ/j92;->O:Ljava/nio/channels/Selector;

    .line 123
    .line 124
    iget-object v2, p0, Lׅ/j92;->О:Ljava/nio/channels/ServerSocketChannel;

    .line 125
    .line 126
    invoke-virtual {v2}, Ljava/nio/channels/ServerSocketChannel;->validOps()I

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    invoke-virtual {v2, v1, v3}, Ljava/nio/channels/SelectableChannel;->register(Ljava/nio/channels/Selector;I)Ljava/nio/channels/SelectionKey;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, Lׅ/i1;->d()V

    .line 134
    .line 135
    .line 136
    iget-object v1, p0, Lׅ/j92;->С:Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    const/4 v3, 0x0

    .line 143
    :goto_3
    if-ge v3, v2, :cond_3

    .line 144
    .line 145
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    add-int/lit8 v3, v3, 0x1

    .line 150
    .line 151
    check-cast v4, Lׅ/i92;

    .line 152
    .line 153
    invoke-virtual {v4}, Ljava/lang/Thread;->start()V

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_3
    invoke-virtual {p0}, Lׅ/j92;->q()V

    .line 158
    .line 159
    .line 160
    return v5

    .line 161
    :cond_4
    new-instance v1, Ljava/net/BindException;

    .line 162
    .line 163
    invoke-direct {v1}, Ljava/net/BindException;-><init>()V

    .line 164
    .line 165
    .line 166
    throw v1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    .line 167
    :goto_4
    const/4 v2, 0x0

    .line 168
    invoke-virtual {p0, v2, v1}, Lׅ/j92;->l(Lׅ/e92;Ljava/lang/Exception;)V

    .line 169
    .line 170
    .line 171
    return v0
.end method

.method public final l(Lׅ/e92;Ljava/lang/Exception;)V
    .locals 5

    .line 1
    const-string v0, "Shutdown due to fatal error"

    .line 2
    .line 3
    sget-object v1, Lׅ/j92;->e:Lׅ/vv0;

    .line 4
    .line 5
    invoke-virtual {v1, v0, p2}, Lׅ/vv0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lׅ/j92;->n(Lׅ/c92;Ljava/lang/Exception;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iget-object v0, p0, Lׅ/j92;->С:Ljava/util/ArrayList;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    if-ge v3, v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    check-cast v4, Lׅ/i92;

    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/Thread;->interrupt()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v0, p0, Lׅ/j92;->o:Ljava/lang/Thread;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 40
    .line 41
    .line 42
    :cond_1
    :try_start_0
    invoke-virtual {p0, p1}, Lׅ/j92;->v(I)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :catch_0
    move-exception p1

    .line 47
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 52
    .line 53
    .line 54
    const-string v0, "Interrupt during stop"

    .line 55
    .line 56
    invoke-virtual {v1, v0, p2}, Lׅ/vv0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 57
    .line 58
    .line 59
    const/4 p2, 0x0

    .line 60
    invoke-virtual {p0, p2, p1}, Lׅ/j92;->n(Lׅ/c92;Ljava/lang/Exception;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public abstract n(Lׅ/c92;Ljava/lang/Exception;)V
.end method

.method public abstract q()V
.end method

.method public final r(Lׅ/e92;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/j92;->O:Ljava/nio/channels/Selector;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->wakeup()Ljava/nio/channels/Selector;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    sget-object p1, Lׅ/j92;->e:Lׅ/vv0;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    iget-object v0, p0, Lׅ/j92;->C:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget-object v0, p0, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    iget-object v0, p0, Lׅ/j92;->o:Ljava/lang/Thread;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 52
    .line 53
    .line 54
    :cond_1
    if-eqz p1, :cond_2

    .line 55
    .line 56
    move-object p1, p0

    .line 57
    check-cast p1, Lׅ/yj;

    .line 58
    .line 59
    const/16 v0, 0x3ee

    .line 60
    .line 61
    if-ne p2, v0, :cond_2

    .line 62
    .line 63
    iget-object p2, p1, Lׅ/yj;->h:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 64
    .line 65
    iget-object p2, p2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->P:Landroid/os/Handler;

    .line 66
    .line 67
    new-instance v0, Lׅ/Н;

    .line 68
    .line 69
    const/16 v1, 0x10

    .line 70
    .line 71
    invoke-direct {v0, v1, p1}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 75
    .line 76
    .line 77
    :cond_2
    return-void

    .line 78
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    throw p1
.end method

.method public final run()V
    .locals 7

    .line 1
    const-string v0, " can only be started once."

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/j92;->o:Ljava/lang/Thread;

    .line 5
    .line 6
    if-nez v1, :cond_b

    .line 7
    .line 8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lׅ/j92;->o:Ljava/lang/Thread;

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/j92;->C:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto/16 :goto_9

    .line 26
    .line 27
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    invoke-virtual {p0}, Lׅ/j92;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    goto/16 :goto_7

    .line 35
    .line 36
    :cond_1
    const/4 v0, 0x5

    .line 37
    const/4 v1, 0x0

    .line 38
    const/4 v2, 0x5

    .line 39
    :catch_0
    :goto_0
    const/4 v3, 0x0

    .line 40
    :try_start_1
    iget-object v4, p0, Lׅ/j92;->o:Ljava/lang/Thread;

    .line 41
    .line 42
    invoke-virtual {v4}, Ljava/lang/Thread;->isInterrupted()Z

    .line 43
    .line 44
    .line 45
    move-result v4
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 46
    if-nez v4, :cond_a

    .line 47
    .line 48
    if-eqz v2, :cond_a

    .line 49
    .line 50
    :try_start_2
    iget-object v4, p0, Lׅ/j92;->C:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 51
    .line 52
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_2

    .line 57
    .line 58
    const/4 v1, 0x5

    .line 59
    :cond_2
    iget-object v4, p0, Lׅ/j92;->O:Ljava/nio/channels/Selector;

    .line 60
    .line 61
    int-to-long v5, v1

    .line 62
    invoke-virtual {v4, v5, v6}, Ljava/nio/channels/Selector;->select(J)I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-nez v4, :cond_3

    .line 67
    .line 68
    iget-object v4, p0, Lׅ/j92;->C:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 69
    .line 70
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-eqz v4, :cond_3

    .line 75
    .line 76
    add-int/lit8 v2, v2, -0x1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catchall_1
    move-exception v0

    .line 80
    goto/16 :goto_8

    .line 81
    .line 82
    :catch_1
    move-exception v0

    .line 83
    goto/16 :goto_6

    .line 84
    .line 85
    :catch_2
    move-exception v4

    .line 86
    move-object v5, v3

    .line 87
    goto :goto_4

    .line 88
    :cond_3
    :goto_1
    iget-object v4, p0, Lׅ/j92;->O:Ljava/nio/channels/Selector;

    .line 89
    .line 90
    invoke-virtual {v4}, Ljava/nio/channels/Selector;->selectedKeys()Ljava/util/Set;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v4
    :try_end_2
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/nio/channels/ClosedByInterruptException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 98
    move-object v5, v3

    .line 99
    :goto_2
    :try_start_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    if-eqz v6, :cond_8

    .line 104
    .line 105
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    check-cast v6, Ljava/nio/channels/SelectionKey;
    :try_end_3
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/nio/channels/ClosedByInterruptException; {:try_start_3 .. :try_end_3} :catch_6
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 110
    .line 111
    :try_start_4
    invoke-virtual {v6}, Ljava/nio/channels/SelectionKey;->isValid()Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-nez v5, :cond_4

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_4
    invoke-virtual {v6}, Ljava/nio/channels/SelectionKey;->isAcceptable()Z

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    if-eqz v5, :cond_5

    .line 123
    .line 124
    invoke-virtual {p0, v4}, Lׅ/j92;->f(Ljava/util/Iterator;)V

    .line 125
    .line 126
    .line 127
    goto :goto_3

    .line 128
    :catch_3
    move-exception v4

    .line 129
    move-object v5, v6

    .line 130
    goto :goto_4

    .line 131
    :cond_5
    invoke-virtual {v6}, Ljava/nio/channels/SelectionKey;->isReadable()Z

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    if-eqz v5, :cond_6

    .line 136
    .line 137
    invoke-virtual {p0, v6, v4}, Lׅ/j92;->h(Ljava/nio/channels/SelectionKey;Ljava/util/Iterator;)Z

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    if-nez v5, :cond_6

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_6
    invoke-virtual {v6}, Ljava/nio/channels/SelectionKey;->isWritable()Z

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-eqz v5, :cond_7

    .line 149
    .line 150
    invoke-static {v6}, Lׅ/j92;->k(Ljava/nio/channels/SelectionKey;)V
    :try_end_4
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/nio/channels/ClosedByInterruptException; {:try_start_4 .. :try_end_4} :catch_6
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/InterruptedException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 151
    .line 152
    .line 153
    :cond_7
    :goto_3
    move-object v5, v6

    .line 154
    goto :goto_2

    .line 155
    :catch_4
    move-exception v4

    .line 156
    goto :goto_4

    .line 157
    :cond_8
    :try_start_5
    invoke-virtual {p0}, Lׅ/j92;->g()V
    :try_end_5
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Ljava/nio/channels/ClosedByInterruptException; {:try_start_5 .. :try_end_5} :catch_6
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 158
    .line 159
    .line 160
    goto :goto_0

    .line 161
    :catch_5
    :try_start_6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    invoke-virtual {v4}, Ljava/lang/Thread;->interrupt()V

    .line 166
    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :goto_4
    if-eqz v5, :cond_9

    .line 171
    .line 172
    invoke-virtual {v5}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 173
    .line 174
    .line 175
    :cond_9
    invoke-static {v5, v3, v4}, Lׅ/j92;->m(Ljava/nio/channels/SelectionKey;Lׅ/e92;Ljava/io/IOException;)V
    :try_end_6
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 176
    .line 177
    .line 178
    goto/16 :goto_0

    .line 179
    .line 180
    :catch_6
    invoke-virtual {p0}, Lׅ/j92;->i()V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :cond_a
    :goto_5
    invoke-virtual {p0}, Lׅ/j92;->i()V

    .line 185
    .line 186
    .line 187
    goto :goto_7

    .line 188
    :goto_6
    :try_start_7
    invoke-virtual {p0, v3, v0}, Lׅ/j92;->l(Lׅ/e92;Ljava/lang/Exception;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 189
    .line 190
    .line 191
    goto :goto_5

    .line 192
    :goto_7
    return-void

    .line 193
    :goto_8
    invoke-virtual {p0}, Lׅ/j92;->i()V

    .line 194
    .line 195
    .line 196
    throw v0

    .line 197
    :cond_b
    :try_start_8
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 198
    .line 199
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    throw v1

    .line 215
    :goto_9
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 216
    throw v0
.end method

.method public final s(Lׅ/e92;Ljava/lang/String;)V
    .locals 2

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Lׅ/yj;

    .line 3
    .line 4
    if-eqz p2, :cond_2

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-lez p1, :cond_1

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Ljava/lang/Character;->isDigit(C)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/16 p1, 0xa

    .line 24
    .line 25
    :try_start_0
    invoke-static {p2, p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iget-object v0, v0, Lׅ/yj;->g:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    monitor-enter v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    :try_start_1
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 38
    .line 39
    .line 40
    monitor-exit v0

    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    :try_start_2
    throw p1
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_0

    .line 45
    :cond_0
    return-void

    .line 46
    :catch_0
    move-exception p1

    .line 47
    const-string v0, "CcWSServer"

    .line 48
    .line 49
    const-string v1, ""

    .line 50
    .line 51
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    :cond_1
    const-string p1, "CcWSServer"

    .line 55
    .line 56
    const-string v0, "onMessage unknown msg="

    .line 57
    .line 58
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    const-string p2, "CcWSServer"

    .line 67
    .line 68
    new-instance v0, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    const-string v1, "onMessage !msg conn="

    .line 71
    .line 72
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public final t(Lׅ/e92;Lׅ/x90;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/j92;->C:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 10
    .line 11
    monitor-enter v0

    .line 12
    :try_start_0
    iget-object v1, p0, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    monitor-exit v0

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p1

    .line 23
    :cond_0
    const-string v0, ""

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    const/16 v2, 0x3e9

    .line 27
    .line 28
    invoke-virtual {p1, v0, v2, v1}, Lׅ/e92;->В(Ljava/lang/String;IZ)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    :goto_0
    if-eqz p1, :cond_1

    .line 33
    .line 34
    check-cast p2, Lׅ/v90;

    .line 35
    .line 36
    move-object p1, p0

    .line 37
    check-cast p1, Lׅ/yj;

    .line 38
    .line 39
    iget-object p1, p1, Lׅ/yj;->h:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 40
    .line 41
    iget-object p2, p1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->P:Landroid/os/Handler;

    .line 42
    .line 43
    new-instance v0, Lׅ/wj;

    .line 44
    .line 45
    const/4 v1, 0x3

    .line 46
    invoke-direct {v0, p1, v1}, Lׅ/wj;-><init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public final u(Ljava/nio/ByteBuffer;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/j92;->с:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/LinkedBlockingQueue;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, Lׅ/j92;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-le v1, v2, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final v(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/j92;->C:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 13
    .line 14
    monitor-enter v0

    .line 15
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    iget-object v3, p0, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 18
    .line 19
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 20
    .line 21
    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 23
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v3, 0x0

    .line 28
    :goto_0
    if-ge v3, v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    add-int/lit8 v3, v3, 0x1

    .line 35
    .line 36
    check-cast v4, Lׅ/c92;

    .line 37
    .line 38
    check-cast v4, Lׅ/e92;

    .line 39
    .line 40
    const/16 v5, 0x3e9

    .line 41
    .line 42
    const-string v6, ""

    .line 43
    .line 44
    invoke-virtual {v4, v6, v5, v2}, Lׅ/e92;->В(Ljava/lang/String;IZ)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-object v0, p0, Lׅ/j92;->d:Lׅ/es2;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    monitor-enter p0

    .line 54
    :try_start_1
    iget-object v0, p0, Lׅ/j92;->o:Ljava/lang/Thread;

    .line 55
    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    iget-object v0, p0, Lׅ/j92;->O:Ljava/nio/channels/Selector;

    .line 59
    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->wakeup()Ljava/nio/channels/Selector;

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lׅ/j92;->o:Ljava/lang/Thread;

    .line 66
    .line 67
    int-to-long v1, p1

    .line 68
    invoke-virtual {v0, v1, v2}, Ljava/lang/Thread;->join(J)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :catchall_0
    move-exception p1

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    :goto_1
    monitor-exit p0

    .line 75
    return-void

    .line 76
    :goto_2
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    throw p1

    .line 78
    :catchall_1
    move-exception p1

    .line 79
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 80
    throw p1
.end method
