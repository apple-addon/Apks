.class public final Lׅ/jm;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final A:Ljava/io/InputStream;

.field public final B:Lׅ/lk;

.field public final X:Ljava/net/Socket;


# direct methods
.method public constructor <init>(Lׅ/lk;Ljava/io/InputStream;Ljava/net/Socket;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/jm;->B:Lׅ/lk;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/jm;->A:Ljava/io/InputStream;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/jm;->X:Ljava/net/Socket;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v1, p0, Lׅ/jm;->A:Ljava/io/InputStream;

    .line 2
    .line 3
    iget-object v3, p0, Lׅ/jm;->B:Lׅ/lk;

    .line 4
    .line 5
    iget-object v8, p0, Lׅ/jm;->X:Ljava/net/Socket;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    :try_start_0
    invoke-virtual {v8}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 9
    .line 10
    .line 11
    move-result-object v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    :try_start_1
    iget-object v0, v3, Lׅ/lk;->y:Lׅ/sc0;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    new-instance v4, Lׅ/fu;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-direct {v4, v0}, Lׅ/fu;-><init>(I)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lׅ/ab0;

    .line 24
    .line 25
    iget-object v5, p0, Lׅ/jm;->A:Ljava/io/InputStream;

    .line 26
    .line 27
    invoke-virtual {v8}, Ljava/net/Socket;->getInetAddress()Ljava/net/InetAddress;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    invoke-direct/range {v2 .. v7}, Lׅ/ab0;-><init>(Lׅ/lk;Lׅ/fu;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/net/InetAddress;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    invoke-virtual {v8}, Ljava/net/Socket;->isClosed()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {v2}, Lׅ/ab0;->А()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    move-object v2, v6

    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception v0

    .line 48
    move-object v2, v6

    .line 49
    goto :goto_2

    .line 50
    :cond_0
    invoke-static {v6}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :goto_1
    invoke-static {v1}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v8}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, v3, Lׅ/lk;->x:Lׅ/m51;

    .line 60
    .line 61
    iget-object v0, v0, Lׅ/m51;->А:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Ljava/util/List;

    .line 64
    .line 65
    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :catchall_1
    move-exception v0

    .line 70
    goto :goto_3

    .line 71
    :catch_1
    move-exception v0

    .line 72
    :goto_2
    :try_start_2
    instance-of v4, v0, Ljava/net/SocketException;

    .line 73
    .line 74
    if-eqz v4, :cond_1

    .line 75
    .line 76
    const-string v4, "NanoHttpd Shutdown"

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-nez v4, :cond_2

    .line 87
    .line 88
    :cond_1
    instance-of v4, v0, Ljava/net/SocketTimeoutException;

    .line 89
    .line 90
    if-nez v4, :cond_2

    .line 91
    .line 92
    sget-object v4, Lׅ/lk;->O:Ljava/util/logging/Logger;

    .line 93
    .line 94
    sget-object v5, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 95
    .line 96
    const-string v6, "Communication with the client broken, or an bug in the handler code"

    .line 97
    .line 98
    invoke-virtual {v4, v5, v6, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 99
    .line 100
    .line 101
    :cond_2
    invoke-static {v2}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :goto_3
    invoke-static {v2}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-static {v1}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v8}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object v1, v3, Lׅ/lk;->x:Lׅ/m51;

    .line 115
    .line 116
    iget-object v1, v1, Lׅ/m51;->А:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v1, Ljava/util/List;

    .line 119
    .line 120
    invoke-interface {v1, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    throw v0
.end method
