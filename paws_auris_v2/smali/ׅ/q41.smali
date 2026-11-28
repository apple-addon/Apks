.class public final synthetic Lׅ/q41;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Ljava/util/ArrayList;

.field public final synthetic B:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic X:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic x:Ljava/util/concurrent/Semaphore;

.field public final synthetic y:Lׅ/n41;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/ArrayList;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/Semaphore;Lׅ/n41;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/q41;->B:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/q41;->A:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/q41;->X:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/q41;->x:Ljava/util/concurrent/Semaphore;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/q41;->y:Lׅ/n41;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/q41;->B:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/q41;->A:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/q41;->X:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/q41;->x:Ljava/util/concurrent/Semaphore;

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/q41;->y:Lׅ/n41;

    .line 10
    .line 11
    const-string v5, "PlaylistProcessor"

    .line 12
    .line 13
    :try_start_0
    sget v6, Lׅ/v41;->В:I

    .line 14
    .line 15
    new-instance v6, Lׅ/b0;

    .line 16
    .line 17
    const/16 v7, 0xd

    .line 18
    .line 19
    invoke-direct {v6, v7}, Lׅ/b0;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {v6}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    new-instance v7, Lׅ/gk1;

    .line 27
    .line 28
    invoke-direct {v7}, Lׅ/gk1;-><init>()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 29
    .line 30
    .line 31
    :goto_0
    :try_start_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    invoke-virtual {v8}, Ljava/lang/Thread;->isInterrupted()Z

    .line 36
    .line 37
    .line 38
    move-result v8

    .line 39
    if-nez v8, :cond_1

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/util/concurrent/Semaphore;->acquire()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 49
    .line 50
    .line 51
    move-result v9

    .line 52
    if-lt v8, v9, :cond_0

    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/util/concurrent/Semaphore;->release()V

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :catchall_0
    move-exception v3

    .line 59
    goto :goto_4

    .line 60
    :cond_0
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    check-cast v8, Lׅ/o41;

    .line 65
    .line 66
    const/4 v9, 0x1

    .line 67
    iput-boolean v9, v8, Lׅ/o41;->x:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    :try_start_2
    invoke-static {v8, v7, v4, v6}, Lׅ/v41;->B(Lׅ/o41;Lׅ/gk1;Lׅ/n41;Lׅ/ka1;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 70
    .line 71
    .line 72
    :goto_1
    :try_start_3
    iget-object v8, v8, Lׅ/o41;->y:Ljava/util/concurrent/CountDownLatch;

    .line 73
    .line 74
    invoke-virtual {v8}, Ljava/util/concurrent/CountDownLatch;->countDown()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :catchall_1
    move-exception v9

    .line 79
    :try_start_4
    iget-object v10, v8, Lׅ/o41;->A:Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {v5, v10, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :catchall_2
    move-exception v3

    .line 86
    :try_start_5
    iget-object v4, v8, Lׅ/o41;->y:Ljava/util/concurrent/CountDownLatch;

    .line 87
    .line 88
    invoke-virtual {v4}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 89
    .line 90
    .line 91
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 92
    :cond_1
    :goto_2
    const/4 v3, 0x0

    .line 93
    :try_start_6
    invoke-static {v7, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_6
    .catch Ljava/lang/InterruptedException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-nez v0, :cond_3

    .line 101
    .line 102
    :goto_3
    invoke-static {v1, v2}, Lׅ/v41;->В(Ljava/util/List;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 103
    .line 104
    .line 105
    goto :goto_7

    .line 106
    :catchall_3
    move-exception v3

    .line 107
    goto :goto_5

    .line 108
    :catch_0
    nop

    .line 109
    goto :goto_6

    .line 110
    :goto_4
    :try_start_7
    throw v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 111
    :catchall_4
    move-exception v4

    .line 112
    :try_start_8
    invoke-static {v7, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    throw v4
    :try_end_8
    .catch Ljava/lang/InterruptedException; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 116
    :goto_5
    :try_start_9
    const-string v4, ""

    .line 117
    .line 118
    invoke-static {v5, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_3

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :catchall_5
    move-exception v3

    .line 129
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-nez v0, :cond_2

    .line 134
    .line 135
    invoke-static {v1, v2}, Lׅ/v41;->В(Ljava/util/List;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 136
    .line 137
    .line 138
    :cond_2
    throw v3

    .line 139
    :goto_6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-nez v0, :cond_3

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_3
    :goto_7
    return-void
.end method
