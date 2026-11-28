.class public final Lׅ/gk;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/jd0;


# static fields
.field public static final O:Ljava/util/logging/Logger;


# instance fields
.field public final A:Lׅ/fb0;

.field public B:I

.field public final H:I

.field public final K:Landroid/content/Context;

.field public final P:I

.field public final X:Ljava/util/ArrayList;

.field public p:Ljava/lang/String;

.field public final x:Lׅ/j41;

.field public final y:Lׅ/gb0;

.field public volatile А:Ljava/net/ServerSocket;

.field public final В:Ljava/lang/String;

.field public final К:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final Н:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final О:Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;

.field public final Р:I

.field public Х:Lׅ/jd0;

.field public final р:I

.field public final у:Lcom/maxmpz/audioplayer/output/cc/NativeRef;

.field public х:Ljava/lang/Thread;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "([ |\t]*Content-Disposition[ |\t]*:)(.*)"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 5
    .line 6
    .line 7
    const-string v0, "([ |\t]*content-type[ |\t]*:)(.*)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 10
    .line 11
    .line 12
    const-string v0, "[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*[\'|\"]([^\"^\']*)[\'|\"]"

    .line 13
    .line 14
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 15
    .line 16
    .line 17
    const-class v0, Lׅ/gk;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lׅ/gk;->O:Ljava/util/logging/Logger;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/output/cc/NativeRef;Ljava/lang/String;IIILjava/util/concurrent/atomic/AtomicInteger;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/fb0;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/gk;->A:Lׅ/fb0;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/gk;->X:Ljava/util/ArrayList;

    .line 18
    .line 19
    iput-object p3, p0, Lׅ/gk;->В:Ljava/lang/String;

    .line 20
    .line 21
    const/16 p3, 0x49c8

    .line 22
    .line 23
    iput p3, p0, Lׅ/gk;->B:I

    .line 24
    .line 25
    new-instance p3, Lׅ/gb0;

    .line 26
    .line 27
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p3, p0, Lׅ/gk;->y:Lׅ/gb0;

    .line 31
    .line 32
    new-instance p3, Lׅ/j41;

    .line 33
    .line 34
    const/4 v0, 0x2

    .line 35
    invoke-direct {p3, v0}, Lׅ/j41;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object p3, p0, Lׅ/gk;->x:Lׅ/j41;

    .line 39
    .line 40
    new-instance p3, Lׅ/wv0;

    .line 41
    .line 42
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p3, p0, Lׅ/gk;->Х:Lׅ/jd0;

    .line 46
    .line 47
    new-instance p3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 48
    .line 49
    invoke-direct {p3}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p3, p0, Lׅ/gk;->К:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 53
    .line 54
    iput-object p1, p0, Lׅ/gk;->K:Landroid/content/Context;

    .line 55
    .line 56
    iput-object p2, p0, Lׅ/gk;->у:Lcom/maxmpz/audioplayer/output/cc/NativeRef;

    .line 57
    .line 58
    iput-object p7, p0, Lׅ/gk;->Н:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 59
    .line 60
    iput p4, p0, Lׅ/gk;->P:I

    .line 61
    .line 62
    iput p5, p0, Lׅ/gk;->H:I

    .line 63
    .line 64
    iput p6, p0, Lׅ/gk;->Р:I

    .line 65
    .line 66
    const/4 p2, 0x2

    .line 67
    packed-switch p6, :pswitch_data_0

    .line 68
    .line 69
    .line 70
    packed-switch p6, :pswitch_data_1

    .line 71
    .line 72
    .line 73
    const/4 p3, 0x0

    .line 74
    goto :goto_0

    .line 75
    :pswitch_0
    const/4 p3, 0x3

    .line 76
    goto :goto_0

    .line 77
    :pswitch_1
    const/16 p3, 0x8

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :pswitch_2
    const/4 p3, 0x4

    .line 81
    goto :goto_0

    .line 82
    :pswitch_3
    const/4 p3, 0x2

    .line 83
    goto :goto_0

    .line 84
    :pswitch_4
    const/4 p3, 0x1

    .line 85
    :goto_0
    mul-int/lit8 p3, p3, 0x2

    .line 86
    .line 87
    iput p3, p0, Lׅ/gk;->р:I

    .line 88
    .line 89
    new-instance p2, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;

    .line 90
    .line 91
    invoke-direct {p2, p1}, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;-><init>(Landroid/content/Context;)V

    .line 92
    .line 93
    .line 94
    iput-object p2, p0, Lׅ/gk;->О:Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;

    .line 95
    .line 96
    new-instance p1, Lׅ/dk;

    .line 97
    .line 98
    invoke-direct {p1, p0}, Lׅ/dk;-><init>(Lׅ/gk;)V

    .line 99
    .line 100
    .line 101
    iput-object p1, p0, Lׅ/gk;->Х:Lׅ/jd0;

    .line 102
    .line 103
    return-void

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    :pswitch_data_1
    .packed-switch 0x13
        :pswitch_2
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_4
    .end packed-switch
.end method

.method public static A(Ljava/lang/Object;)V
    .locals 3

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    :try_start_0
    instance-of v0, p0, Ljava/io/Closeable;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Ljava/io/Closeable;

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    instance-of v0, p0, Ljava/net/Socket;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    check-cast p0, Ljava/net/Socket;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/net/Socket;->close()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    instance-of v0, p0, Ljava/net/ServerSocket;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    check-cast p0, Ljava/net/ServerSocket;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/net/ServerSocket;->close()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 34
    .line 35
    const-string v0, "Unknown object to close"

    .line 36
    .line 37
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    :catch_0
    move-exception p0

    .line 42
    sget-object v0, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 43
    .line 44
    const-string v1, "Could not close"

    .line 45
    .line 46
    sget-object v2, Lׅ/gk;->O:Ljava/util/logging/Logger;

    .line 47
    .line 48
    invoke-virtual {v2, v0, v1, p0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    :cond_3
    return-void
.end method

.method public static B(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    :try_start_0
    const-string v0, "UTF8"

    .line 2
    .line 3
    invoke-static {p0, v0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p0

    .line 8
    :catch_0
    move-exception p0

    .line 9
    sget-object v0, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 10
    .line 11
    const-string v1, "Encoding not supported, ignored"

    .line 12
    .line 13
    sget-object v2, Lׅ/gk;->O:Ljava/util/logging/Logger;

    .line 14
    .line 15
    invoke-virtual {v2, v0, v1, p0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method


# virtual methods
.method public final А(Lׅ/q90;)Lׅ/xc1;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/gk;->X:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lׅ/jd0;

    .line 17
    .line 18
    invoke-interface {v3, p1}, Lׅ/jd0;->В(Lׅ/q90;)Lׅ/xc1;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    return-object v3

    .line 25
    :cond_1
    iget-object v0, p0, Lׅ/gk;->Х:Lׅ/jd0;

    .line 26
    .line 27
    invoke-interface {v0, p1}, Lׅ/jd0;->В(Lׅ/q90;)Lׅ/xc1;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public bridge synthetic В(Lׅ/q90;)Lׅ/xc1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/gk;->А(Lׅ/q90;)Lׅ/xc1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final Х()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/gk;->К:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/gk;->Н:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 10
    .line 11
    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    :try_start_1
    iget-object v0, p0, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 14
    .line 15
    invoke-static {v0}, Lׅ/gk;->A(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lׅ/gk;->x:Lׅ/j41;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/j41;->А:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Ljava/util/List;

    .line 28
    .line 29
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/4 v2, 0x0

    .line 37
    :goto_0
    if-ge v2, v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    check-cast v3, Lׅ/ul;

    .line 46
    .line 47
    iget-object v4, v3, Lׅ/ul;->A:Ljava/io/InputStream;

    .line 48
    .line 49
    invoke-static {v4}, Lׅ/gk;->A(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object v3, v3, Lׅ/ul;->X:Ljava/net/Socket;

    .line 53
    .line 54
    invoke-static {v3}, Lׅ/gk;->A(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget-object v0, p0, Lׅ/gk;->х:Ljava/lang/Thread;

    .line 59
    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    const-wide/16 v1, 0x3e8

    .line 63
    .line 64
    invoke-virtual {v0, v1, v2}, Ljava/lang/Thread;->join(J)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :catch_0
    move-exception v0

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    return-void

    .line 71
    :goto_1
    sget-object v1, Lׅ/gk;->O:Ljava/util/logging/Logger;

    .line 72
    .line 73
    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 74
    .line 75
    const-string v3, "Could not stop all connections"

    .line 76
    .line 77
    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :catchall_0
    move-exception v1

    .line 82
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 83
    throw v1
.end method

.method public final х()V
    .locals 4

    .line 1
    new-instance v0, Ljava/net/ServerSocket;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/net/ServerSocket;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, Ljava/net/ServerSocket;->setReuseAddress(Z)V

    .line 12
    .line 13
    .line 14
    :try_start_0
    iget-object v0, p0, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v0, v2}, Ljava/net/ServerSocket;->setReuseAddress(Z)V
    :try_end_0
    .catch Ljava/net/SocketException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception v0

    .line 22
    const-string v2, "CcWebServer"

    .line 23
    .line 24
    const-string v3, ""

    .line 25
    .line 26
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 27
    .line 28
    .line 29
    :goto_0
    new-instance v0, Lׅ/ck;

    .line 30
    .line 31
    invoke-direct {v0, p0, p0}, Lׅ/ck;-><init>(Lׅ/gk;Lׅ/gk;)V

    .line 32
    .line 33
    .line 34
    new-instance v2, Ljava/lang/Thread;

    .line 35
    .line 36
    invoke-direct {v2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 37
    .line 38
    .line 39
    iput-object v2, p0, Lׅ/gk;->х:Ljava/lang/Thread;

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v1, p0, Lׅ/gk;->х:Ljava/lang/Thread;

    .line 45
    .line 46
    const-string v2, "NanoHttpd Main Listener"

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lׅ/gk;->х:Ljava/lang/Thread;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 54
    .line 55
    .line 56
    :goto_1
    iget-boolean v1, v0, Lׅ/ck;->X:Z

    .line 57
    .line 58
    if-nez v1, :cond_0

    .line 59
    .line 60
    iget-object v1, v0, Lׅ/ck;->A:Ljava/lang/Throwable;

    .line 61
    .line 62
    if-nez v1, :cond_0

    .line 63
    .line 64
    const-wide/16 v1, 0x64

    .line 65
    .line 66
    :try_start_1
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :catchall_0
    nop

    .line 71
    goto :goto_1

    .line 72
    :cond_0
    iget-object v1, v0, Lׅ/ck;->A:Ljava/lang/Throwable;

    .line 73
    .line 74
    if-nez v1, :cond_1

    .line 75
    .line 76
    return-void

    .line 77
    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 78
    .line 79
    iget-object v0, v0, Lׅ/ck;->A:Ljava/lang/Throwable;

    .line 80
    .line 81
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    throw v1
.end method
