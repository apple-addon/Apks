.class public final Lnk/j;
.super Lmk/a;
.source "MusicApp"


# instance fields
.field public final synthetic e:Lnk/k;


# direct methods
.method public constructor <init>(Lnk/k;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnk/j;->e:Lnk/k;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p2, p1}, Lmk/a;-><init>(Ljava/lang/String;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object p0, p0, Lnk/j;->e:Lnk/k;

    .line 3
    .line 4
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    iget-object v3, p0, Lnk/k;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 9
    .line 10
    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const-wide/high16 v6, -0x8000000000000000L

    .line 17
    .line 18
    move-wide v7, v6

    .line 19
    move-object v6, v5

    .line 20
    move v5, v4

    .line 21
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v9

    .line 25
    if-eqz v9, :cond_2

    .line 26
    .line 27
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v9

    .line 31
    check-cast v9, Lnk/g;

    .line 32
    .line 33
    const-string v10, "connection"

    .line 34
    .line 35
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    monitor-enter v9

    .line 39
    :try_start_0
    invoke-virtual {p0, v9, v1, v2}, Lnk/k;->b(Lnk/g;J)I

    .line 40
    .line 41
    .line 42
    move-result v10

    .line 43
    if-lez v10, :cond_0

    .line 44
    .line 45
    add-int/2addr v5, v0

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    add-int/2addr v4, v0

    .line 48
    iget-wide v10, v9, Lnk/g;->q:J

    .line 49
    .line 50
    sub-long v10, v1, v10

    .line 51
    .line 52
    cmp-long v12, v10, v7

    .line 53
    .line 54
    if-lez v12, :cond_1

    .line 55
    .line 56
    move-object v6, v9

    .line 57
    move-wide v7, v10

    .line 58
    :cond_1
    sget-object v10, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    :goto_1
    monitor-exit v9

    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception p0

    .line 63
    monitor-exit v9

    .line 64
    throw p0

    .line 65
    :cond_2
    iget-wide v9, p0, Lnk/k;->b:J

    .line 66
    .line 67
    cmp-long v3, v7, v9

    .line 68
    .line 69
    if-gez v3, :cond_6

    .line 70
    .line 71
    iget v3, p0, Lnk/k;->a:I

    .line 72
    .line 73
    if-le v4, v3, :cond_3

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    if-lez v4, :cond_4

    .line 77
    .line 78
    sub-long/2addr v9, v7

    .line 79
    return-wide v9

    .line 80
    :cond_4
    if-lez v5, :cond_5

    .line 81
    .line 82
    return-wide v9

    .line 83
    :cond_5
    const-wide/16 v0, -0x1

    .line 84
    .line 85
    return-wide v0

    .line 86
    :cond_6
    :goto_2
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    monitor-enter v6

    .line 90
    :try_start_1
    iget-object v3, v6, Lnk/g;->p:Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 93
    .line 94
    .line 95
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 96
    const-wide/16 v4, 0x0

    .line 97
    .line 98
    if-nez v3, :cond_7

    .line 99
    .line 100
    monitor-exit v6

    .line 101
    return-wide v4

    .line 102
    :cond_7
    :try_start_2
    iget-wide v9, v6, Lnk/g;->q:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 103
    .line 104
    add-long/2addr v9, v7

    .line 105
    cmp-long v1, v9, v1

    .line 106
    .line 107
    if-eqz v1, :cond_8

    .line 108
    .line 109
    monitor-exit v6

    .line 110
    return-wide v4

    .line 111
    :cond_8
    :try_start_3
    iput-boolean v0, v6, Lnk/g;->j:Z

    .line 112
    .line 113
    iget-object v0, p0, Lnk/k;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 114
    .line 115
    invoke-virtual {v0, v6}, Ljava/util/concurrent/ConcurrentLinkedQueue;->remove(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 116
    .line 117
    .line 118
    monitor-exit v6

    .line 119
    iget-object v0, v6, Lnk/g;->d:Ljava/net/Socket;

    .line 120
    .line 121
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-static {v0}, Lkk/b;->e(Ljava/net/Socket;)V

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, Lnk/k;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 128
    .line 129
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_9

    .line 134
    .line 135
    iget-object p0, p0, Lnk/k;->c:Lmk/c;

    .line 136
    .line 137
    invoke-virtual {p0}, Lmk/c;->a()V

    .line 138
    .line 139
    .line 140
    :cond_9
    return-wide v4

    .line 141
    :catchall_1
    move-exception p0

    .line 142
    monitor-exit v6

    .line 143
    throw p0
.end method
