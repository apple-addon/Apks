.class public LGb/e$c;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LGb/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public a:LGb/e$d;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:I

.field public e:[Ldb/s;

.field public f:Ljava/net/InetAddress;

.field public g:Ljava/net/UnknownHostException;

.field public h:Ldb/d;


# direct methods
.method public constructor <init>(LGb/e$d;Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;Ldb/d;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "JCIFS-QueryThread: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, LGb/e$c;->e:[Ldb/s;

    .line 23
    .line 24
    iput-object p1, p0, LGb/e$c;->a:LGb/e$d;

    .line 25
    .line 26
    iput-object p2, p0, LGb/e$c;->b:Ljava/lang/String;

    .line 27
    .line 28
    iput p3, p0, LGb/e$c;->d:I

    .line 29
    .line 30
    iput-object p4, p0, LGb/e$c;->c:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p5, p0, LGb/e$c;->f:Ljava/net/InetAddress;

    .line 33
    .line 34
    iput-object p6, p0, LGb/e$c;->h:Ldb/d;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public a()[Ldb/s;
    .locals 1

    .line 1
    iget-object v0, p0, LGb/e$c;->e:[Ldb/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ljava/net/UnknownHostException;
    .locals 1

    .line 1
    iget-object v0, p0, LGb/e$c;->g:Ljava/net/UnknownHostException;

    .line 2
    .line 3
    return-object v0
.end method

.method public run()V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, LGb/e$c;->h:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->g()Ldb/r;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LGb/e$c;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget v2, p0, LGb/e$c;->d:I

    .line 10
    .line 11
    iget-object v3, p0, LGb/e$c;->c:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v4, p0, LGb/e$c;->f:Ljava/net/InetAddress;

    .line 14
    .line 15
    invoke-interface {v0, v1, v2, v3, v4}, Ldb/r;->e(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)[Ldb/s;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, LGb/e$c;->e:[Ldb/s;
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 20
    .line 21
    iget-object v0, p0, LGb/e$c;->a:LGb/e$d;

    .line 22
    .line 23
    monitor-enter v0

    .line 24
    :try_start_1
    iget-object v1, p0, LGb/e$c;->a:LGb/e$d;

    .line 25
    .line 26
    iget v2, v1, LGb/e$d;->a:I

    .line 27
    .line 28
    add-int/lit8 v2, v2, -0x1

    .line 29
    .line 30
    iput v2, v1, LGb/e$d;->a:I

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 33
    .line 34
    .line 35
    monitor-exit v0

    .line 36
    goto :goto_2

    .line 37
    :catchall_0
    move-exception v1

    .line 38
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw v1

    .line 40
    :catchall_1
    move-exception v0

    .line 41
    goto :goto_3

    .line 42
    :catch_0
    move-exception v0

    .line 43
    goto :goto_0

    .line 44
    :catch_1
    move-exception v0

    .line 45
    goto :goto_1

    .line 46
    :goto_0
    :try_start_2
    new-instance v1, Ljava/net/UnknownHostException;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-direct {v1, v0}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iput-object v1, p0, LGb/e$c;->g:Ljava/net/UnknownHostException;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    .line 57
    iget-object v0, p0, LGb/e$c;->a:LGb/e$d;

    .line 58
    .line 59
    monitor-enter v0

    .line 60
    :try_start_3
    iget-object v1, p0, LGb/e$c;->a:LGb/e$d;

    .line 61
    .line 62
    iget v2, v1, LGb/e$d;->a:I

    .line 63
    .line 64
    add-int/lit8 v2, v2, -0x1

    .line 65
    .line 66
    iput v2, v1, LGb/e$d;->a:I

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 69
    .line 70
    .line 71
    monitor-exit v0

    .line 72
    goto :goto_2

    .line 73
    :catchall_2
    move-exception v1

    .line 74
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 75
    throw v1

    .line 76
    :goto_1
    :try_start_4
    iput-object v0, p0, LGb/e$c;->g:Ljava/net/UnknownHostException;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 77
    .line 78
    iget-object v0, p0, LGb/e$c;->a:LGb/e$d;

    .line 79
    .line 80
    monitor-enter v0

    .line 81
    :try_start_5
    iget-object v1, p0, LGb/e$c;->a:LGb/e$d;

    .line 82
    .line 83
    iget v2, v1, LGb/e$d;->a:I

    .line 84
    .line 85
    add-int/lit8 v2, v2, -0x1

    .line 86
    .line 87
    iput v2, v1, LGb/e$d;->a:I

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 90
    .line 91
    .line 92
    monitor-exit v0

    .line 93
    :goto_2
    return-void

    .line 94
    :catchall_3
    move-exception v1

    .line 95
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 96
    throw v1

    .line 97
    :goto_3
    iget-object v1, p0, LGb/e$c;->a:LGb/e$d;

    .line 98
    .line 99
    monitor-enter v1

    .line 100
    :try_start_6
    iget-object v2, p0, LGb/e$c;->a:LGb/e$d;

    .line 101
    .line 102
    iget v3, v2, LGb/e$d;->a:I

    .line 103
    .line 104
    add-int/lit8 v3, v3, -0x1

    .line 105
    .line 106
    iput v3, v2, LGb/e$d;->a:I

    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    .line 109
    .line 110
    .line 111
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 112
    throw v0

    .line 113
    :catchall_4
    move-exception v0

    .line 114
    :try_start_7
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 115
    throw v0
.end method
