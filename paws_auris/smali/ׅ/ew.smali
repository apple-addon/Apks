.class public final Lׅ/ew;
.super Lׅ/uz1;
.source "_"


# instance fields
.field public final synthetic Х:Ljava/lang/Object;

.field public final synthetic х:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ew;->х:I

    iput-object p2, p0, Lׅ/ew;->Х:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p3, p1}, Lׅ/uz1;-><init>(Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Lׅ/wb1;)V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, Lׅ/ew;->х:I

    .line 2
    iput-object p1, p0, Lׅ/ew;->Х:Ljava/lang/Object;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 3
    iget-object p1, p1, Lׅ/wb1;->H:Ljava/lang/String;

    .line 4
    const-string v1, " writer"

    .line 5
    invoke-static {v0, p1, v1}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, p1, v0}, Lׅ/uz1;-><init>(Ljava/lang/String;Z)V

    return-void
.end method

.method private final B()J
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lׅ/ew;->Х:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/pb1;

    .line 6
    .line 7
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    iget-wide v4, v0, Lׅ/pb1;->А:J

    .line 12
    .line 13
    sub-long v4, v2, v4

    .line 14
    .line 15
    const-wide/16 v6, 0x1

    .line 16
    .line 17
    add-long/2addr v4, v6

    .line 18
    iget-object v6, v0, Lׅ/pb1;->Х:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 19
    .line 20
    invoke-virtual {v6}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    const-wide v8, 0x7fffffffffffffffL

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    const/4 v10, 0x0

    .line 30
    const/4 v11, 0x0

    .line 31
    const/4 v12, 0x0

    .line 32
    const/4 v13, 0x0

    .line 33
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v14

    .line 37
    if-eqz v14, :cond_3

    .line 38
    .line 39
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    check-cast v14, Lׅ/ob1;

    .line 44
    .line 45
    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    monitor-enter v14

    .line 49
    :try_start_0
    invoke-virtual {v0, v14, v2, v3}, Lׅ/pb1;->В(Lׅ/ob1;J)I

    .line 50
    .line 51
    .line 52
    move-result v15

    .line 53
    if-lez v15, :cond_0

    .line 54
    .line 55
    add-int/lit8 v11, v11, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_0
    move-wide/from16 v16, v8

    .line 59
    .line 60
    iget-wide v7, v14, Lׅ/ob1;->О:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    cmp-long v9, v7, v4

    .line 63
    .line 64
    if-gez v9, :cond_1

    .line 65
    .line 66
    move-wide v4, v7

    .line 67
    move-object v12, v14

    .line 68
    :cond_1
    add-int/lit8 v10, v10, 0x1

    .line 69
    .line 70
    cmp-long v9, v7, v16

    .line 71
    .line 72
    if-gez v9, :cond_2

    .line 73
    .line 74
    move-wide v8, v7

    .line 75
    move-object v13, v14

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    move-wide/from16 v8, v16

    .line 78
    .line 79
    :goto_1
    monitor-exit v14

    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    move-exception v0

    .line 82
    monitor-exit v14

    .line 83
    throw v0

    .line 84
    :cond_3
    move-wide/from16 v16, v8

    .line 85
    .line 86
    const-wide/16 v6, -0x1

    .line 87
    .line 88
    if-eqz v12, :cond_4

    .line 89
    .line 90
    move-object v15, v12

    .line 91
    goto :goto_2

    .line 92
    :cond_4
    iget v4, v0, Lׅ/pb1;->В:I

    .line 93
    .line 94
    if-le v10, v4, :cond_5

    .line 95
    .line 96
    move-object v15, v13

    .line 97
    move-wide/from16 v4, v16

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_5
    move-wide v4, v6

    .line 101
    const/4 v15, 0x0

    .line 102
    :goto_2
    if-eqz v15, :cond_9

    .line 103
    .line 104
    monitor-enter v15

    .line 105
    :try_start_1
    iget-object v2, v15, Lׅ/ob1;->p:Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 108
    .line 109
    .line 110
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 111
    const-wide/16 v6, 0x0

    .line 112
    .line 113
    if-nez v2, :cond_6

    .line 114
    .line 115
    monitor-exit v15

    .line 116
    return-wide v6

    .line 117
    :cond_6
    :try_start_2
    iget-wide v2, v15, Lׅ/ob1;->О:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 118
    .line 119
    cmp-long v8, v2, v4

    .line 120
    .line 121
    if-eqz v8, :cond_7

    .line 122
    .line 123
    monitor-exit v15

    .line 124
    return-wide v6

    .line 125
    :cond_7
    const/4 v2, 0x1

    .line 126
    :try_start_3
    iput-boolean v2, v15, Lׅ/ob1;->K:Z

    .line 127
    .line 128
    iget-object v2, v0, Lׅ/pb1;->Х:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 129
    .line 130
    invoke-virtual {v2, v15}, Ljava/util/concurrent/ConcurrentLinkedQueue;->remove(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 131
    .line 132
    .line 133
    monitor-exit v15

    .line 134
    iget-object v2, v15, Lׅ/ob1;->х:Ljava/net/Socket;

    .line 135
    .line 136
    invoke-static {v2}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 137
    .line 138
    .line 139
    iget-object v2, v0, Lׅ/pb1;->Х:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 140
    .line 141
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-eqz v2, :cond_8

    .line 146
    .line 147
    iget-object v0, v0, Lׅ/pb1;->A:Lׅ/d02;

    .line 148
    .line 149
    invoke-virtual {v0}, Lׅ/d02;->В()V

    .line 150
    .line 151
    .line 152
    :cond_8
    return-wide v6

    .line 153
    :catchall_1
    move-exception v0

    .line 154
    monitor-exit v15

    .line 155
    throw v0

    .line 156
    :cond_9
    if-eqz v13, :cond_a

    .line 157
    .line 158
    iget-wide v4, v0, Lׅ/pb1;->А:J

    .line 159
    .line 160
    add-long v8, v16, v4

    .line 161
    .line 162
    sub-long/2addr v8, v2

    .line 163
    return-wide v8

    .line 164
    :cond_a
    if-lez v11, :cond_b

    .line 165
    .line 166
    iget-wide v2, v0, Lׅ/pb1;->А:J

    .line 167
    .line 168
    return-wide v2

    .line 169
    :cond_b
    return-wide v6
.end method


# virtual methods
.method public final В()J
    .locals 4

    .line 1
    iget v0, p0, Lׅ/ew;->х:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ew;->Х:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/wb1;

    .line 9
    .line 10
    :try_start_0
    invoke-virtual {v0}, Lׅ/wb1;->y()Z

    .line 11
    .line 12
    .line 13
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const-wide/16 v0, 0x0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v1

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x2

    .line 22
    invoke-static {v0, v1, v2, v3}, Lׅ/wb1;->B(Lׅ/wb1;Ljava/lang/Exception;Lokhttp3/Response;I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    const-wide/16 v0, -0x1

    .line 26
    .line 27
    :goto_0
    return-wide v0

    .line 28
    :pswitch_0
    invoke-direct {p0}, Lׅ/ew;->B()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    return-wide v0

    .line 33
    :pswitch_1
    iget-object v0, p0, Lׅ/ew;->Х:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Lׅ/hw;

    .line 36
    .line 37
    monitor-enter v0

    .line 38
    :try_start_1
    iget-boolean v1, v0, Lׅ/hw;->O:Z

    .line 39
    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    iget-boolean v1, v0, Lׅ/hw;->о:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_1
    const/4 v1, 0x1

    .line 48
    :try_start_2
    invoke-virtual {v0}, Lׅ/hw;->Н()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catchall_0
    move-exception v1

    .line 53
    goto :goto_3

    .line 54
    :catch_1
    :try_start_3
    iput-boolean v1, v0, Lׅ/hw;->o:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 55
    .line 56
    :goto_1
    :try_start_4
    invoke-virtual {v0}, Lׅ/hw;->Х()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_3

    .line 61
    .line 62
    invoke-virtual {v0}, Lׅ/hw;->у()V

    .line 63
    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    iput v2, v0, Lׅ/hw;->р:I
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :catch_2
    :try_start_5
    iput-boolean v1, v0, Lׅ/hw;->C:Z

    .line 70
    .line 71
    iget-object v1, v0, Lׅ/hw;->Р:Lokio/BufferedSink;

    .line 72
    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    invoke-static {v1}, Lׅ/fc2;->B(Ljava/io/Closeable;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    invoke-static {}, Lokio/Okio;->blackhole()Lokio/Sink;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-static {v1}, Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iput-object v1, v0, Lׅ/hw;->Р:Lokio/BufferedSink;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 87
    .line 88
    :cond_3
    :goto_2
    monitor-exit v0

    .line 89
    const-wide/16 v0, -0x1

    .line 90
    .line 91
    return-wide v0

    .line 92
    :goto_3
    monitor-exit v0

    .line 93
    throw v1

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
