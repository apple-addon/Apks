.class public final Lׅ/g;
.super Landroid/os/Handler;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/z5;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/z5;Landroid/os/Looper;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/g;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/g;->B:Lׅ/z5;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final В(Landroid/os/Message;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/g;->B:Lׅ/z5;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/z5;->n:Lׅ/fv;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Lׅ/fv;

    .line 8
    .line 9
    iget-object v2, v0, Lׅ/i;->C:Landroid/content/Context;

    .line 10
    .line 11
    invoke-direct {v1, v2, v0}, Lׅ/fv;-><init>(Landroid/content/Context;Lׅ/n;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, v0, Lׅ/z5;->n:Lׅ/fv;

    .line 15
    .line 16
    :cond_0
    iget v0, p1, Landroid/os/Message;->what:I

    .line 17
    .line 18
    const/4 v2, -0x1

    .line 19
    if-eq v0, v2, :cond_4

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lׅ/g;->B:Lׅ/z5;

    .line 24
    .line 25
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Lׅ/q;

    .line 28
    .line 29
    invoke-static {v0, v1, p1}, Lׅ/z5;->c(Lׅ/z5;Lׅ/fv;Lׅ/q;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    iget-object p1, p0, Lׅ/g;->B:Lׅ/z5;

    .line 34
    .line 35
    iget-object p1, p1, Lׅ/z5;->v:Ljava/lang/Object;

    .line 36
    .line 37
    monitor-enter p1

    .line 38
    :try_start_0
    iget-object v0, p0, Lׅ/g;->B:Lׅ/z5;

    .line 39
    .line 40
    iget-object v2, v0, Lׅ/z5;->r:Lׅ/g;

    .line 41
    .line 42
    if-eq v2, p0, :cond_2

    .line 43
    .line 44
    monitor-exit p1

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const/4 v2, 0x0

    .line 49
    iput-object v2, v0, Lׅ/z5;->r:Lׅ/g;

    .line 50
    .line 51
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    iget-object p1, v1, Lׅ/fv;->X:Lׅ/e90;

    .line 53
    .line 54
    iget-object p1, p1, Lׅ/e90;->K:Lokhttp3/OkHttpClient;

    .line 55
    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    invoke-virtual {p1}, Lokhttp3/OkHttpClient;->connectionPool()Lokhttp3/ConnectionPool;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Lokhttp3/ConnectionPool;->evictAll()V

    .line 63
    .line 64
    .line 65
    :cond_3
    iget-object p1, v1, Lׅ/fv;->Х:Lׅ/d12;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->close()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Landroid/os/HandlerThread;

    .line 79
    .line 80
    invoke-virtual {p1}, Landroid/os/HandlerThread;->quit()Z

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :goto_0
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    throw v0

    .line 86
    :cond_4
    iget-object p1, v1, Lׅ/fv;->X:Lׅ/e90;

    .line 87
    .line 88
    iget-object v0, p1, Lׅ/e90;->у:Lׅ/cy0;

    .line 89
    .line 90
    invoke-virtual {v0}, Lׅ/cy0;->B()V

    .line 91
    .line 92
    .line 93
    iget-object p1, p1, Lׅ/e90;->К:Lׅ/cy0;

    .line 94
    .line 95
    invoke-virtual {p1}, Lׅ/cy0;->B()V

    .line 96
    .line 97
    .line 98
    return-void
.end method


# virtual methods
.method public dispatchMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/g;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/os/Handler;->dispatchMessage(Landroid/os/Message;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    invoke-direct {p0, p1}, Lׅ/g;->В(Landroid/os/Message;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    if-eq v0, v1, :cond_2

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p1, Lׅ/q;

    .line 24
    .line 25
    if-eqz p1, :cond_4

    .line 26
    .line 27
    iget-object v1, p0, Lׅ/g;->B:Lׅ/z5;

    .line 28
    .line 29
    invoke-static {v1, p1, v0}, Lׅ/i;->B(Lׅ/z5;Lׅ/q;I)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-object p1, p0, Lׅ/g;->B:Lׅ/z5;

    .line 34
    .line 35
    iget-object p1, p1, Lׅ/i;->K:Ljava/lang/Object;

    .line 36
    .line 37
    monitor-enter p1

    .line 38
    :try_start_0
    iget-object v0, p0, Lׅ/g;->B:Lׅ/z5;

    .line 39
    .line 40
    iget-object v1, v0, Lׅ/i;->x:Lׅ/g;

    .line 41
    .line 42
    if-eq v1, p0, :cond_1

    .line 43
    .line 44
    monitor-exit p1

    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 v1, 0x0

    .line 49
    iput-object v1, v0, Lׅ/i;->x:Lׅ/g;

    .line 50
    .line 51
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Landroid/os/HandlerThread;

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/os/HandlerThread;->quit()Z

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :goto_0
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    throw v0

    .line 68
    :cond_2
    iget-object p1, p0, Lׅ/g;->B:Lׅ/z5;

    .line 69
    .line 70
    iget-object v0, p1, Lׅ/i;->A:Lׅ/zg;

    .line 71
    .line 72
    iget-object v0, v0, Lׅ/ah;->В:Landroid/graphics/Bitmap;

    .line 73
    .line 74
    if-nez v0, :cond_3

    .line 75
    .line 76
    iget v0, p1, Lׅ/i;->о:I

    .line 77
    .line 78
    iget v1, p1, Lׅ/i;->o:I

    .line 79
    .line 80
    invoke-virtual {p1, v0, v1}, Lׅ/i;->Н(II)V

    .line 81
    .line 82
    .line 83
    :cond_3
    iget-object p1, p1, Lׅ/z5;->m:Lׅ/s;

    .line 84
    .line 85
    if-eqz p1, :cond_4

    .line 86
    .line 87
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 88
    .line 89
    .line 90
    :cond_4
    :goto_1
    return-void

    .line 91
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public handleMessage(Landroid/os/Message;)V
    .locals 9

    .line 1
    iget v0, p0, Lׅ/g;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget v0, p1, Landroid/os/Message;->what:I

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    check-cast p1, Lׅ/q;

    .line 21
    .line 22
    iget-object v7, p1, Lׅ/q;->Х:Lׅ/ah;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    move-object v2, v0

    .line 29
    check-cast v2, Lׅ/t;

    .line 30
    .line 31
    iget-object v0, p0, Lׅ/g;->B:Lׅ/z5;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    if-eqz v7, :cond_1

    .line 36
    .line 37
    iget-wide v3, p1, Lׅ/q;->B:J

    .line 38
    .line 39
    iget v5, p1, Lׅ/q;->А:I

    .line 40
    .line 41
    iget v6, p1, Lׅ/q;->A:I

    .line 42
    .line 43
    iget-object v8, p1, Lׅ/q;->х:Ljava/lang/Object;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-virtual/range {v0 .. v8}, Lׅ/i;->х(ZLׅ/t;JIILׅ/ah;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    if-eqz v7, :cond_2

    .line 51
    .line 52
    invoke-virtual {v0, v7}, Lׅ/i;->О(Lׅ/ah;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    :goto_0
    return-void

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
