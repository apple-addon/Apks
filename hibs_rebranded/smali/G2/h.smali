.class public LG2/h;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/concurrent/BlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/BlockingQueue<",
            "LG2/m<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final b:LG2/g;

.field public final c:LG2/c;

.field public final d:LG2/p;

.field public volatile e:Z


# direct methods
.method public constructor <init>(Ljava/util/concurrent/BlockingQueue;LG2/g;LG2/c;LG2/p;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/BlockingQueue<",
            "LG2/m<",
            "*>;>;",
            "LG2/g;",
            "LG2/c;",
            "LG2/p;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LG2/h;->e:Z

    .line 6
    .line 7
    iput-object p1, p0, LG2/h;->a:Ljava/util/concurrent/BlockingQueue;

    .line 8
    .line 9
    iput-object p2, p0, LG2/h;->b:LG2/g;

    .line 10
    .line 11
    iput-object p3, p0, LG2/h;->c:LG2/c;

    .line 12
    .line 13
    iput-object p4, p0, LG2/h;->d:LG2/p;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LG2/m;)V
    .locals 0
    .annotation build Landroid/annotation/TargetApi;
        value = 0xe
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG2/m<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG2/m;->getTrafficStatsTag()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final b(LG2/m;LG2/t;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG2/m<",
            "*>;",
            "LG2/t;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, LG2/m;->parseNetworkError(LG2/t;)LG2/t;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, LG2/h;->d:LG2/p;

    .line 6
    .line 7
    invoke-interface {v0, p1, p2}, LG2/p;->c(LG2/m;LG2/t;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public c()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LG2/h;->e:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public run()V
    .locals 7

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    .line 4
    .line 5
    .line 6
    :cond_0
    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    :try_start_0
    iget-object v2, p0, LG2/h;->a:Ljava/util/concurrent/BlockingQueue;

    .line 11
    .line 12
    invoke-interface {v2}, Ljava/util/concurrent/BlockingQueue;->take()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, LG2/m;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_2

    .line 17
    .line 18
    :try_start_1
    const-string v3, "network-queue-take"

    .line 19
    .line 20
    invoke-virtual {v2, v3}, LG2/m;->addMarker(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, LG2/m;->isCanceled()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    const-string v3, "network-discard-cancelled"

    .line 30
    .line 31
    invoke-virtual {v2, v3}, LG2/m;->finish(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catch_0
    move-exception v3

    .line 36
    goto :goto_1

    .line 37
    :catch_1
    move-exception v3

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    invoke-virtual {p0, v2}, LG2/h;->a(LG2/m;)V

    .line 40
    .line 41
    .line 42
    iget-object v3, p0, LG2/h;->b:LG2/g;

    .line 43
    .line 44
    invoke-interface {v3, v2}, LG2/g;->a(LG2/m;)LG2/j;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const-string v4, "network-http-complete"

    .line 49
    .line 50
    invoke-virtual {v2, v4}, LG2/m;->addMarker(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iget-boolean v4, v3, LG2/j;->d:Z

    .line 54
    .line 55
    if-eqz v4, :cond_2

    .line 56
    .line 57
    invoke-virtual {v2}, LG2/m;->hasHadResponseDelivered()Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_2

    .line 62
    .line 63
    const-string v3, "not-modified"

    .line 64
    .line 65
    invoke-virtual {v2, v3}, LG2/m;->finish(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {v2, v3}, LG2/m;->parseNetworkResponse(LG2/j;)LG2/o;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    const-string v4, "network-parse-complete"

    .line 74
    .line 75
    invoke-virtual {v2, v4}, LG2/m;->addMarker(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2}, LG2/m;->shouldCache()Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    if-eqz v4, :cond_3

    .line 83
    .line 84
    iget-object v4, v3, LG2/o;->b:LG2/c$a;

    .line 85
    .line 86
    if-eqz v4, :cond_3

    .line 87
    .line 88
    iget-object v4, p0, LG2/h;->c:LG2/c;

    .line 89
    .line 90
    invoke-virtual {v2}, LG2/m;->getCacheKey()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    iget-object v6, v3, LG2/o;->b:LG2/c$a;

    .line 95
    .line 96
    invoke-interface {v4, v5, v6}, LG2/c;->b(Ljava/lang/String;LG2/c$a;)V

    .line 97
    .line 98
    .line 99
    const-string v4, "network-cache-written"

    .line 100
    .line 101
    invoke-virtual {v2, v4}, LG2/m;->addMarker(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    invoke-virtual {v2}, LG2/m;->markDelivered()V

    .line 105
    .line 106
    .line 107
    iget-object v4, p0, LG2/h;->d:LG2/p;

    .line 108
    .line 109
    invoke-interface {v4, v2, v3}, LG2/p;->b(LG2/m;LG2/o;)V
    :try_end_1
    .catch LG2/t; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :goto_1
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    const/4 v5, 0x1

    .line 118
    new-array v5, v5, [Ljava/lang/Object;

    .line 119
    .line 120
    const/4 v6, 0x0

    .line 121
    aput-object v4, v5, v6

    .line 122
    .line 123
    const-string v4, "Unhandled exception %s"

    .line 124
    .line 125
    invoke-static {v3, v4, v5}, LG2/u;->d(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    new-instance v4, LG2/t;

    .line 129
    .line 130
    invoke-direct {v4, v3}, LG2/t;-><init>(Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 134
    .line 135
    .line 136
    move-result-wide v5

    .line 137
    sub-long/2addr v5, v0

    .line 138
    invoke-virtual {v4, v5, v6}, LG2/t;->b(J)V

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, LG2/h;->d:LG2/p;

    .line 142
    .line 143
    invoke-interface {v0, v2, v4}, LG2/p;->c(LG2/m;LG2/t;)V

    .line 144
    .line 145
    .line 146
    goto/16 :goto_0

    .line 147
    .line 148
    :goto_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 149
    .line 150
    .line 151
    move-result-wide v4

    .line 152
    sub-long/2addr v4, v0

    .line 153
    invoke-virtual {v3, v4, v5}, LG2/t;->b(J)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0, v2, v3}, LG2/h;->b(LG2/m;LG2/t;)V

    .line 157
    .line 158
    .line 159
    goto/16 :goto_0

    .line 160
    .line 161
    :catch_2
    nop

    .line 162
    iget-boolean v0, p0, LG2/h;->e:Z

    .line 163
    .line 164
    if-eqz v0, :cond_0

    .line 165
    .line 166
    return-void
.end method
