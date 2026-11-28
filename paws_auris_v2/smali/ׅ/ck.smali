.class public final Lׅ/ck;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public A:Ljava/lang/Throwable;

.field public final B:Lׅ/gk;

.field public X:Z

.field public final synthetic x:Lׅ/gk;


# direct methods
.method public constructor <init>(Lׅ/gk;Lׅ/gk;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ck;->x:Lׅ/gk;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lׅ/ck;->X:Z

    .line 8
    .line 9
    iput-object p2, p0, Lׅ/ck;->B:Lׅ/gk;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "CcWebServer"

    .line 4
    .line 5
    const/16 v2, 0x64

    .line 6
    .line 7
    :goto_0
    add-int/lit8 v3, v2, -0x1

    .line 8
    .line 9
    if-lez v2, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/ck;->В()V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Lׅ/ck;->A:Ljava/lang/Throwable;

    .line 15
    .line 16
    instance-of v2, v2, Ljava/net/SocketException;

    .line 17
    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    iget-object v2, p0, Lׅ/ck;->x:Lׅ/gk;

    .line 21
    .line 22
    iget-object v2, v2, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    iget-object v2, p0, Lׅ/ck;->x:Lׅ/gk;

    .line 27
    .line 28
    iget-object v2, v2, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/net/ServerSocket;->isClosed()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    :cond_0
    :try_start_0
    iget-object v2, p0, Lׅ/ck;->x:Lׅ/gk;

    .line 37
    .line 38
    iget-object v4, v2, Lׅ/gk;->A:Lׅ/fb0;

    .line 39
    .line 40
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    new-instance v4, Ljava/net/ServerSocket;

    .line 44
    .line 45
    invoke-direct {v4}, Ljava/net/ServerSocket;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v4, v2, Lׅ/gk;->А:Ljava/net/ServerSocket;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    :try_start_1
    iget-object v2, p0, Lׅ/ck;->x:Lׅ/gk;

    .line 51
    .line 52
    iget-object v2, v2, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-virtual {v2, v4}, Ljava/net/ServerSocket;->setReuseAddress(Z)V
    :try_end_1
    .catch Ljava/net/SocketException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :catch_0
    move-exception v2

    .line 60
    goto :goto_2

    .line 61
    :catch_1
    move-exception v2

    .line 62
    :try_start_2
    invoke-static {v1, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 63
    .line 64
    .line 65
    :cond_1
    :goto_1
    iget-object v2, p0, Lׅ/ck;->x:Lׅ/gk;

    .line 66
    .line 67
    iget v4, v2, Lׅ/gk;->B:I

    .line 68
    .line 69
    add-int/lit8 v4, v4, 0x1

    .line 70
    .line 71
    iput v4, v2, Lׅ/gk;->B:I

    .line 72
    .line 73
    move v2, v3

    .line 74
    goto :goto_0

    .line 75
    :goto_2
    invoke-static {v1, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 76
    .line 77
    .line 78
    :cond_2
    return-void
.end method

.method public final В()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/ck;->A:Ljava/lang/Throwable;

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lׅ/ck;->X:Z

    .line 6
    .line 7
    :try_start_0
    iget-object v0, p0, Lׅ/ck;->B:Lׅ/gk;

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/ck;->B:Lׅ/gk;

    .line 12
    .line 13
    iget-object v1, v1, Lׅ/gk;->В:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    new-instance v1, Ljava/net/InetSocketAddress;

    .line 18
    .line 19
    iget-object v2, p0, Lׅ/ck;->B:Lׅ/gk;

    .line 20
    .line 21
    iget-object v3, v2, Lׅ/gk;->В:Ljava/lang/String;

    .line 22
    .line 23
    iget v2, v2, Lׅ/gk;->B:I

    .line 24
    .line 25
    invoke-direct {v1, v3, v2}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    goto :goto_2

    .line 31
    :cond_0
    new-instance v1, Ljava/net/InetSocketAddress;

    .line 32
    .line 33
    iget-object v2, p0, Lׅ/ck;->B:Lׅ/gk;

    .line 34
    .line 35
    iget v2, v2, Lׅ/gk;->B:I

    .line 36
    .line 37
    invoke-direct {v1, v2}, Ljava/net/InetSocketAddress;-><init>(I)V

    .line 38
    .line 39
    .line 40
    :goto_0
    invoke-virtual {v0, v1}, Ljava/net/ServerSocket;->bind(Ljava/net/SocketAddress;)V

    .line 41
    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    iput-boolean v0, p0, Lׅ/ck;->X:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    :cond_1
    :try_start_1
    iget-object v0, p0, Lׅ/ck;->B:Lׅ/gk;

    .line 47
    .line 48
    iget-object v0, v0, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/net/ServerSocket;->accept()Ljava/net/Socket;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const/16 v1, 0x1388

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget-object v2, p0, Lׅ/ck;->B:Lׅ/gk;

    .line 64
    .line 65
    iget-object v3, v2, Lׅ/gk;->x:Lׅ/j41;

    .line 66
    .line 67
    new-instance v4, Lׅ/ul;

    .line 68
    .line 69
    invoke-direct {v4, v2, v1, v0}, Lׅ/ul;-><init>(Lׅ/gk;Ljava/io/InputStream;Ljava/net/Socket;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, v4}, Lׅ/j41;->х(Lׅ/ul;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catch_0
    move-exception v0

    .line 77
    sget-object v1, Lׅ/gk;->O:Ljava/util/logging/Logger;

    .line 78
    .line 79
    sget-object v2, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 80
    .line 81
    const-string v3, "Communication with the client broken"

    .line 82
    .line 83
    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    :goto_1
    iget-object v0, p0, Lׅ/ck;->B:Lׅ/gk;

    .line 87
    .line 88
    iget-object v0, v0, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/net/ServerSocket;->isClosed()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_1

    .line 95
    .line 96
    return-void

    .line 97
    :goto_2
    iput-object v0, p0, Lׅ/ck;->A:Ljava/lang/Throwable;

    .line 98
    .line 99
    return-void
.end method
