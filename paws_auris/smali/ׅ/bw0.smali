.class public final Lׅ/bw0;
.super Landroid/os/Handler;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBus;


# instance fields
.field public final A:Ljava/lang/Thread;

.field public final synthetic B:I

.field public final X:I

.field public final x:Lׅ/sm0;


# direct methods
.method public constructor <init>(II)V
    .locals 2

    .line 1
    iput p2, p0, Lׅ/bw0;->B:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    iput-object p2, p0, Lׅ/bw0;->A:Ljava/lang/Thread;

    .line 22
    .line 23
    iput p1, p0, Lׅ/bw0;->X:I

    .line 24
    .line 25
    new-instance p1, Lׅ/sm0;

    .line 26
    .line 27
    const/16 p2, 0x8

    .line 28
    .line 29
    const-class v0, Lcom/auris/widget/MsgBusSubscriber;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-direct {p1, v1, p2, v0}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lׅ/bw0;->x:Lׅ/sm0;

    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    iput-object p2, p0, Lׅ/bw0;->A:Ljava/lang/Thread;

    .line 54
    .line 55
    iput p1, p0, Lׅ/bw0;->X:I

    .line 56
    .line 57
    new-instance p1, Lׅ/sm0;

    .line 58
    .line 59
    const/16 p2, 0x8

    .line 60
    .line 61
    const-class v0, Lcom/auris/widget/MsgBusSubscriber;

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    invoke-direct {p1, v1, p2, v0}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Lׅ/bw0;->x:Lׅ/sm0;

    .line 68
    .line 69
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public A(Ljava/lang/Object;IIILjava/lang/Object;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/bw0;->x:Lׅ/sm0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/oy;->A:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    if-ge v2, v1, :cond_1

    .line 7
    .line 8
    iget-object v3, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 9
    .line 10
    aget-object v3, v3, v2

    .line 11
    .line 12
    move-object v4, v3

    .line 13
    check-cast v4, Lcom/auris/widget/MsgBusSubscriber;

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    if-eq p1, v4, :cond_0

    .line 18
    .line 19
    move-object v5, p0

    .line 20
    move v6, p2

    .line 21
    move v7, p3

    .line 22
    move v8, p4

    .line 23
    move-object v9, p5

    .line 24
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBusSubscriber;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    move v6, p2

    .line 29
    move v7, p3

    .line 30
    move v8, p4

    .line 31
    move-object v9, p5

    .line 32
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 33
    .line 34
    move p2, v6

    .line 35
    move p3, v7

    .line 36
    move p4, v8

    .line 37
    move-object p5, v9

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v0}, Lׅ/sm0;->y()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final B(Ljava/lang/Object;IIILjava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/bw0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    if-ltz p2, :cond_1

    .line 7
    .line 8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lׅ/bw0;->A:Ljava/lang/Thread;

    .line 13
    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual/range {p0 .. p5}, Lׅ/bw0;->х(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    move-object p1, p0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p1, p0

    .line 22
    invoke-virtual {p0, p2, p3, p4, p5}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    const/4 p3, 0x1

    .line 27
    invoke-virtual {p2, p3}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void

    .line 34
    :cond_1
    move-object p1, p0

    .line 35
    const-string p3, "msgId="

    .line 36
    .line 37
    const-string p4, " <0"

    .line 38
    .line 39
    invoke-static {p2, p3, p4}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-direct {p3, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p3

    .line 53
    :pswitch_0
    move-object v0, p0

    .line 54
    if-ltz p2, :cond_3

    .line 55
    .line 56
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iget-object v2, v0, Lׅ/bw0;->A:Ljava/lang/Thread;

    .line 61
    .line 62
    if-ne v1, v2, :cond_2

    .line 63
    .line 64
    invoke-virtual/range {p0 .. p5}, Lׅ/bw0;->A(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    move-object p1, p0

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    move-object p1, v0

    .line 70
    invoke-virtual {p0, p2, p3, p4, p5}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    const/4 p3, 0x1

    .line 75
    invoke-virtual {p2, p3}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 79
    .line 80
    .line 81
    :goto_1
    return-void

    .line 82
    :cond_3
    move-object p1, v0

    .line 83
    const-string p3, "msgId="

    .line 84
    .line 85
    const-string p4, " <0"

    .line 86
    .line 87
    invoke-static {p2, p3, p4}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-direct {p3, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p3

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final dispatchMessage(Landroid/os/Message;)V
    .locals 13

    .line 1
    iget v0, p0, Lׅ/bw0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget v3, p1, Landroid/os/Message;->what:I

    .line 7
    .line 8
    const/4 v0, -0x2

    .line 9
    iget-object v1, p0, Lׅ/bw0;->x:Lׅ/sm0;

    .line 10
    .line 11
    if-eq v3, v0, :cond_1

    .line 12
    .line 13
    const/4 v0, -0x1

    .line 14
    if-eq v3, v0, :cond_0

    .line 15
    .line 16
    iget v4, p1, Landroid/os/Message;->arg1:I

    .line 17
    .line 18
    iget v5, p1, Landroid/os/Message;->arg2:I

    .line 19
    .line 20
    iget-object v6, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    move-object v1, p0

    .line 24
    invoke-virtual/range {v1 .. v6}, Lׅ/bw0;->х(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    move-object v7, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v7, p0

    .line 30
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    check-cast p1, Lcom/auris/widget/MsgBusSubscriber;

    .line 35
    .line 36
    invoke-virtual {v1, p1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-object v7, p0

    .line 41
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 42
    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    check-cast p1, Lcom/auris/widget/MsgBusSubscriber;

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    invoke-virtual {v1, p1, v0}, Lׅ/sm0;->X(Ljava/lang/Object;Z)Z

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    return-void

    .line 52
    :pswitch_0
    move-object v7, p0

    .line 53
    iget v9, p1, Landroid/os/Message;->what:I

    .line 54
    .line 55
    const/4 v0, -0x2

    .line 56
    iget-object v1, v7, Lׅ/bw0;->x:Lׅ/sm0;

    .line 57
    .line 58
    if-eq v9, v0, :cond_4

    .line 59
    .line 60
    const/4 v0, -0x1

    .line 61
    if-eq v9, v0, :cond_3

    .line 62
    .line 63
    iget v10, p1, Landroid/os/Message;->arg1:I

    .line 64
    .line 65
    iget v11, p1, Landroid/os/Message;->arg2:I

    .line 66
    .line 67
    iget-object v12, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 68
    .line 69
    const/4 v8, 0x0

    .line 70
    invoke-virtual/range {v7 .. v12}, Lׅ/bw0;->A(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 75
    .line 76
    if-eqz p1, :cond_5

    .line 77
    .line 78
    check-cast p1, Lcom/auris/widget/MsgBusSubscriber;

    .line 79
    .line 80
    invoke-virtual {v1, p1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_4
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 85
    .line 86
    if-eqz p1, :cond_5

    .line 87
    .line 88
    check-cast p1, Lcom/auris/widget/MsgBusSubscriber;

    .line 89
    .line 90
    const/4 v0, 0x1

    .line 91
    invoke-virtual {v1, p1, v0}, Lׅ/sm0;->X(Ljava/lang/Object;Z)Z

    .line 92
    .line 93
    .line 94
    :cond_5
    :goto_1
    return-void

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final getId()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/bw0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lׅ/bw0;->X:I

    .line 7
    .line 8
    return v0

    .line 9
    :pswitch_0
    iget v0, p0, Lׅ/bw0;->X:I

    .line 10
    .line 11
    return v0

    .line 12
    nop

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final post(IIILjava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/bw0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    if-ltz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 p2, 0x1

    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const-string p2, "msgId="

    .line 21
    .line 22
    const-string p3, " <0"

    .line 23
    .line 24
    invoke-static {p1, p2, p3}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p2

    .line 38
    :pswitch_0
    if-ltz p1, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/4 p2, 0x1

    .line 45
    invoke-virtual {p1, p2}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    const-string p2, "msgId="

    .line 53
    .line 54
    const-string p3, " <0"

    .line 55
    .line 56
    invoke-static {p1, p2, p3}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p2

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/bw0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lׅ/bw0;->A:Ljava/lang/Thread;

    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Lׅ/bw0;->x:Lׅ/sm0;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-object p0

    .line 33
    :pswitch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lׅ/bw0;->A:Ljava/lang/Thread;

    .line 38
    .line 39
    if-eq v0, v1, :cond_1

    .line 40
    .line 41
    const/4 v0, -0x1

    .line 42
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/4 v0, 0x1

    .line 47
    invoke-virtual {p1, v0}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    iget-object v0, p0, Lׅ/bw0;->x:Lׅ/sm0;

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :goto_1
    return-object p0

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget v0, p0, Lׅ/bw0;->B:I

    .line 2
    .line 3
    const-string v1, " "

    .line 4
    .line 5
    const-string v2, " id=0x"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget v4, p0, Lׅ/bw0;->X:I

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Landroid/os/Handler;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget v5, Lkotlin/text/HexFormat;->В:I

    .line 18
    .line 19
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-static {v4, v5}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    new-instance v5, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    return-object v0

    .line 52
    :pswitch_0
    invoke-super {p0}, Landroid/os/Handler;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sget v5, Lkotlin/text/HexFormat;->В:I

    .line 57
    .line 58
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-static {v4, v5}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    new-instance v5, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    return-object v0

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;
    .locals 3

    .line 1
    iget v0, p0, Lׅ/bw0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lׅ/bw0;->A:Ljava/lang/Thread;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, -0x2

    .line 16
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, v2}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Lׅ/bw0;->x:Lׅ/sm0;

    .line 28
    .line 29
    invoke-virtual {v0, p1, v2}, Lׅ/sm0;->X(Ljava/lang/Object;Z)Z

    .line 30
    .line 31
    .line 32
    :goto_0
    return-object p0

    .line 33
    :pswitch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lׅ/bw0;->A:Ljava/lang/Thread;

    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    if-eq v0, v1, :cond_1

    .line 41
    .line 42
    const/4 v0, -0x2

    .line 43
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1, v2}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    iget-object v0, p0, Lׅ/bw0;->x:Lׅ/sm0;

    .line 55
    .line 56
    invoke-virtual {v0, p1, v2}, Lׅ/sm0;->X(Ljava/lang/Object;Z)Z

    .line 57
    .line 58
    .line 59
    :goto_1
    return-object p0

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final А(I)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/bw0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    invoke-virtual {p0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    nop

    .line 15
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final В(Ljava/lang/Object;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/bw0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    if-ltz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual/range {p0 .. p5}, Lׅ/bw0;->х(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const-string p1, "msgId="

    .line 13
    .line 14
    const-string p3, " <0"

    .line 15
    .line 16
    invoke-static {p2, p1, p3}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p2

    .line 30
    :pswitch_0
    if-ltz p2, :cond_1

    .line 31
    .line 32
    invoke-virtual/range {p0 .. p5}, Lׅ/bw0;->A(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    const-string p1, "msgId="

    .line 37
    .line 38
    const-string p3, " <0"

    .line 39
    .line 40
    invoke-static {p2, p1, p3}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p2

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public х(Ljava/lang/Object;IIILjava/lang/Object;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/bw0;->x:Lׅ/sm0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/oy;->A:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    if-ge v2, v1, :cond_1

    .line 7
    .line 8
    iget-object v3, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 9
    .line 10
    aget-object v3, v3, v2

    .line 11
    .line 12
    move-object v4, v3

    .line 13
    check-cast v4, Lcom/auris/widget/MsgBusSubscriber;

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    if-eq p1, v4, :cond_0

    .line 18
    .line 19
    move-object v5, p0

    .line 20
    move v6, p2

    .line 21
    move v7, p3

    .line 22
    move v8, p4

    .line 23
    move-object v9, p5

    .line 24
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBusSubscriber;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    move v6, p2

    .line 29
    move v7, p3

    .line 30
    move v8, p4

    .line 31
    move-object v9, p5

    .line 32
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 33
    .line 34
    move p2, v6

    .line 35
    move p3, v7

    .line 36
    move p4, v8

    .line 37
    move-object p5, v9

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v0}, Lׅ/sm0;->y()V

    .line 40
    .line 41
    .line 42
    return-void
.end method
