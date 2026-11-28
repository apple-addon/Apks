.class public LPb/b$a;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LPb/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:LPb/b$b;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:I

.field public e:LVb/g;

.field public f:Ljava/net/InetAddress;

.field public g:Ljava/net/UnknownHostException;


# direct methods
.method public constructor <init>(LPb/b$b;Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)V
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
    iput-object v0, p0, LPb/b$a;->e:LVb/g;

    .line 23
    .line 24
    iput-object p1, p0, LPb/b$a;->a:LPb/b$b;

    .line 25
    .line 26
    iput-object p2, p0, LPb/b$a;->b:Ljava/lang/String;

    .line 27
    .line 28
    iput p3, p0, LPb/b$a;->d:I

    .line 29
    .line 30
    iput-object p4, p0, LPb/b$a;->c:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p5, p0, LPb/b$a;->f:Ljava/net/InetAddress;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, LPb/b$a;->b:Ljava/lang/String;

    .line 2
    .line 3
    iget v1, p0, LPb/b$a;->d:I

    .line 4
    .line 5
    iget-object v2, p0, LPb/b$a;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, LPb/b$a;->f:Ljava/net/InetAddress;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, LVb/g;->p(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)LVb/g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LPb/b$a;->e:LVb/g;
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    .line 15
    iget-object v0, p0, LPb/b$a;->a:LPb/b$b;

    .line 16
    .line 17
    monitor-enter v0

    .line 18
    :try_start_1
    iget-object v1, p0, LPb/b$a;->a:LPb/b$b;

    .line 19
    .line 20
    iget v2, v1, LPb/b$b;->a:I

    .line 21
    .line 22
    add-int/lit8 v2, v2, -0x1

    .line 23
    .line 24
    iput v2, v1, LPb/b$b;->a:I

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 27
    .line 28
    .line 29
    monitor-exit v0

    .line 30
    goto :goto_2

    .line 31
    :catchall_0
    move-exception v1

    .line 32
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw v1

    .line 34
    :catchall_1
    move-exception v0

    .line 35
    goto :goto_3

    .line 36
    :catch_0
    move-exception v0

    .line 37
    goto :goto_0

    .line 38
    :catch_1
    move-exception v0

    .line 39
    goto :goto_1

    .line 40
    :goto_0
    :try_start_2
    new-instance v1, Ljava/net/UnknownHostException;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-direct {v1, v0}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iput-object v1, p0, LPb/b$a;->g:Ljava/net/UnknownHostException;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    .line 51
    iget-object v0, p0, LPb/b$a;->a:LPb/b$b;

    .line 52
    .line 53
    monitor-enter v0

    .line 54
    :try_start_3
    iget-object v1, p0, LPb/b$a;->a:LPb/b$b;

    .line 55
    .line 56
    iget v2, v1, LPb/b$b;->a:I

    .line 57
    .line 58
    add-int/lit8 v2, v2, -0x1

    .line 59
    .line 60
    iput v2, v1, LPb/b$b;->a:I

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 63
    .line 64
    .line 65
    monitor-exit v0

    .line 66
    goto :goto_2

    .line 67
    :catchall_2
    move-exception v1

    .line 68
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 69
    throw v1

    .line 70
    :goto_1
    :try_start_4
    iput-object v0, p0, LPb/b$a;->g:Ljava/net/UnknownHostException;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 71
    .line 72
    iget-object v0, p0, LPb/b$a;->a:LPb/b$b;

    .line 73
    .line 74
    monitor-enter v0

    .line 75
    :try_start_5
    iget-object v1, p0, LPb/b$a;->a:LPb/b$b;

    .line 76
    .line 77
    iget v2, v1, LPb/b$b;->a:I

    .line 78
    .line 79
    add-int/lit8 v2, v2, -0x1

    .line 80
    .line 81
    iput v2, v1, LPb/b$b;->a:I

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 84
    .line 85
    .line 86
    monitor-exit v0

    .line 87
    :goto_2
    return-void

    .line 88
    :catchall_3
    move-exception v1

    .line 89
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 90
    throw v1

    .line 91
    :goto_3
    iget-object v1, p0, LPb/b$a;->a:LPb/b$b;

    .line 92
    .line 93
    monitor-enter v1

    .line 94
    :try_start_6
    iget-object v2, p0, LPb/b$a;->a:LPb/b$b;

    .line 95
    .line 96
    iget v3, v2, LPb/b$b;->a:I

    .line 97
    .line 98
    add-int/lit8 v3, v3, -0x1

    .line 99
    .line 100
    iput v3, v2, LPb/b$b;->a:I

    .line 101
    .line 102
    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    .line 103
    .line 104
    .line 105
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 106
    throw v0

    .line 107
    :catchall_4
    move-exception v0

    .line 108
    :try_start_7
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 109
    throw v0
.end method
