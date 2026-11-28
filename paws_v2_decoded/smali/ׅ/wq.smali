.class public final Lׅ/wq;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/jy;
.implements Lׅ/ee1;


# instance fields
.field public B:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/wq;->B:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 0

    packed-switch p2, :pswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lׅ/wq;->B:Landroid/content/Context;

    return-void

    .line 4
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lׅ/wq;->B:Landroid/content/Context;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public B(Lׅ/ww0;)V
    .locals 8

    .line 1
    new-instance v7, Lׅ/tn0;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    const-string v1, "EmojiCompatInitializer"

    .line 5
    .line 6
    invoke-direct {v7, v0, v1}, Lׅ/tn0;-><init>(ILjava/io/Serializable;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 10
    .line 11
    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 12
    .line 13
    new-instance v6, Ljava/util/concurrent/LinkedBlockingDeque;

    .line 14
    .line 15
    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingDeque;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x1

    .line 20
    const-wide/16 v3, 0xf

    .line 21
    .line 22
    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->allowCoreThreadTimeOut(Z)V

    .line 27
    .line 28
    .line 29
    new-instance v1, Lׅ/m;

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    invoke-direct {v1, p0, p1, v0, v2}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public А()Lׅ/xq;
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/wq;->B:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lׅ/xq;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lׅ/yn1;->х:Lׅ/fb0;

    .line 11
    .line 12
    invoke-static {v2}, Lׅ/ev;->В(Lׅ/r20;)Lׅ/j81;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iput-object v2, v1, Lׅ/xq;->B:Lׅ/j81;

    .line 17
    .line 18
    new-instance v2, Lׅ/q2;

    .line 19
    .line 20
    invoke-direct {v2, v0}, Lׅ/q2;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object v2, v1, Lׅ/xq;->A:Lׅ/q2;

    .line 24
    .line 25
    new-instance v0, Lׅ/z4;

    .line 26
    .line 27
    const/16 v3, 0x12

    .line 28
    .line 29
    invoke-direct {v0, v3, v2}, Lׅ/z4;-><init>(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    new-instance v3, Lׅ/g7;

    .line 33
    .line 34
    const/16 v4, 0x16

    .line 35
    .line 36
    invoke-direct {v3, v2, v4, v0}, Lׅ/g7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v3}, Lׅ/ev;->В(Lׅ/r20;)Lׅ/j81;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, v1, Lׅ/xq;->X:Lׅ/j81;

    .line 44
    .line 45
    iget-object v0, v1, Lׅ/xq;->A:Lׅ/q2;

    .line 46
    .line 47
    new-instance v2, Lׅ/s00;

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    invoke-direct {v2, v0, v3}, Lׅ/s00;-><init>(Lׅ/j81;I)V

    .line 51
    .line 52
    .line 53
    iput-object v2, v1, Lׅ/xq;->x:Lׅ/s00;

    .line 54
    .line 55
    new-instance v2, Lׅ/s00;

    .line 56
    .line 57
    const/4 v3, 0x0

    .line 58
    invoke-direct {v2, v0, v3}, Lׅ/s00;-><init>(Lׅ/j81;I)V

    .line 59
    .line 60
    .line 61
    invoke-static {v2}, Lׅ/ev;->В(Lׅ/r20;)Lׅ/j81;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object v2, v1, Lׅ/xq;->x:Lׅ/s00;

    .line 66
    .line 67
    new-instance v3, Lׅ/ka1;

    .line 68
    .line 69
    const/4 v4, 0x1

    .line 70
    invoke-direct {v3, v2, v4, v0}, Lׅ/ka1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v3}, Lׅ/ev;->В(Lׅ/r20;)Lׅ/j81;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    iput-object v7, v1, Lׅ/xq;->y:Lׅ/j81;

    .line 78
    .line 79
    new-instance v0, Lׅ/es2;

    .line 80
    .line 81
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 82
    .line 83
    .line 84
    iget-object v2, v1, Lׅ/xq;->A:Lׅ/q2;

    .line 85
    .line 86
    new-instance v8, Lׅ/ls0;

    .line 87
    .line 88
    const/16 v3, 0x18

    .line 89
    .line 90
    invoke-direct {v8, v2, v7, v0, v3}, Lׅ/ls0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    iget-object v6, v1, Lׅ/xq;->B:Lׅ/j81;

    .line 94
    .line 95
    move-object v9, v7

    .line 96
    iget-object v7, v1, Lׅ/xq;->X:Lׅ/j81;

    .line 97
    .line 98
    new-instance v5, Lׅ/mm;

    .line 99
    .line 100
    move-object v10, v9

    .line 101
    invoke-direct/range {v5 .. v10}, Lׅ/mm;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    move-object v0, v5

    .line 105
    new-instance v5, Lׅ/s12;

    .line 106
    .line 107
    move-object v11, v9

    .line 108
    move-object v12, v9

    .line 109
    move-object v9, v8

    .line 110
    move-object v8, v10

    .line 111
    move-object v10, v6

    .line 112
    move-object v6, v2

    .line 113
    invoke-direct/range {v5 .. v12}, Lׅ/s12;-><init>(Lׅ/j81;Lׅ/j81;Lׅ/j81;Lׅ/ls0;Lׅ/j81;Lׅ/j81;Lׅ/j81;)V

    .line 114
    .line 115
    .line 116
    move-object v2, v9

    .line 117
    move-object v9, v8

    .line 118
    move-object v8, v2

    .line 119
    move-object v2, v5

    .line 120
    move-object v6, v10

    .line 121
    new-instance v5, Lׅ/p01;

    .line 122
    .line 123
    const/16 v10, 0xe

    .line 124
    .line 125
    move-object v7, v9

    .line 126
    invoke-direct/range {v5 .. v10}, Lׅ/p01;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 127
    .line 128
    .line 129
    new-instance v3, Lׅ/k32;

    .line 130
    .line 131
    const/4 v4, 0x2

    .line 132
    invoke-direct {v3, v0, v2, v5, v4}, Lׅ/k32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 133
    .line 134
    .line 135
    invoke-static {v3}, Lׅ/ev;->В(Lׅ/r20;)Lׅ/j81;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iput-object v0, v1, Lׅ/xq;->K:Lׅ/j81;

    .line 140
    .line 141
    return-object v1

    .line 142
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 143
    .line 144
    new-instance v1, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 147
    .line 148
    .line 149
    const-class v2, Landroid/content/Context;

    .line 150
    .line 151
    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string v2, " must be set"

    .line 159
    .line 160
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw v0
.end method

.method public В(Ljava/io/FileReader;Ljava/lang/String;)[Lׅ/iq;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/BufferedReader;

    .line 3
    .line 4
    invoke-direct {v1, p1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 5
    .line 6
    .line 7
    :try_start_1
    iget-object p1, p0, Lׅ/wq;->B:Landroid/content/Context;

    .line 8
    .line 9
    new-instance v2, Lׅ/go;

    .line 10
    .line 11
    invoke-direct {v2, p1}, Lׅ/go;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v1, p2, v2}, Lׅ/ww0;->S(Ljava/io/BufferedReader;Ljava/lang/String;Lׅ/go;)Lׅ/iq;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p2, 0x1

    .line 21
    new-array p2, p2, [Lׅ/iq;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    aput-object p1, p2, v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    :try_start_2
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V

    .line 27
    .line 28
    .line 29
    return-object p2

    .line 30
    :cond_0
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 31
    .line 32
    .line 33
    return-object v0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 36
    :catchall_1
    move-exception p2

    .line 37
    :try_start_4
    invoke-static {v1, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 41
    :catchall_2
    return-object v0
.end method
