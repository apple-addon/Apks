.class public final Lׅ/ds;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/vz;
.implements Lׅ/pf1;


# instance fields
.field public B:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ds;->B:Landroid/content/Context;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public B(Lׅ/cy0;)V
    .locals 8

    .line 1
    new-instance v7, Lׅ/ko0;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    const-string v1, "EmojiCompatInitializer"

    .line 5
    .line 6
    invoke-direct {v7, v0, v1}, Lׅ/ko0;-><init>(ILjava/io/Serializable;)V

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

.method public А()Lׅ/es;
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/ds;->B:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lׅ/es;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lׅ/cm2;->х:Lׅ/rc0;

    .line 11
    .line 12
    invoke-static {v2}, Lׅ/rw;->В(Lׅ/d40;)Lׅ/q91;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iput-object v2, v1, Lׅ/es;->B:Lׅ/q91;

    .line 17
    .line 18
    new-instance v2, Lׅ/t2;

    .line 19
    .line 20
    invoke-direct {v2, v0}, Lׅ/t2;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object v2, v1, Lׅ/es;->A:Lׅ/t2;

    .line 24
    .line 25
    new-instance v0, Lׅ/c5;

    .line 26
    .line 27
    const/16 v3, 0x15

    .line 28
    .line 29
    invoke-direct {v0, v3, v2}, Lׅ/c5;-><init>(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    new-instance v3, Lׅ/i7;

    .line 33
    .line 34
    const/16 v4, 0x17

    .line 35
    .line 36
    invoke-direct {v3, v2, v4, v0}, Lׅ/i7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v3}, Lׅ/rw;->В(Lׅ/d40;)Lׅ/q91;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, v1, Lׅ/es;->X:Lׅ/q91;

    .line 44
    .line 45
    iget-object v0, v1, Lׅ/es;->A:Lׅ/t2;

    .line 46
    .line 47
    new-instance v2, Lׅ/d20;

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    invoke-direct {v2, v0, v3}, Lׅ/d20;-><init>(Lׅ/q91;I)V

    .line 51
    .line 52
    .line 53
    iput-object v2, v1, Lׅ/es;->x:Lׅ/d20;

    .line 54
    .line 55
    new-instance v2, Lׅ/d20;

    .line 56
    .line 57
    const/4 v3, 0x0

    .line 58
    invoke-direct {v2, v0, v3}, Lׅ/d20;-><init>(Lׅ/q91;I)V

    .line 59
    .line 60
    .line 61
    invoke-static {v2}, Lׅ/rw;->В(Lׅ/d40;)Lׅ/q91;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object v2, v1, Lׅ/es;->x:Lׅ/d20;

    .line 66
    .line 67
    new-instance v3, Lׅ/vb1;

    .line 68
    .line 69
    const/4 v4, 0x1

    .line 70
    invoke-direct {v3, v2, v4, v0}, Lׅ/vb1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v3}, Lׅ/rw;->В(Lׅ/d40;)Lׅ/q91;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    iput-object v7, v1, Lׅ/es;->y:Lׅ/q91;

    .line 78
    .line 79
    new-instance v0, Lׅ/xy;

    .line 80
    .line 81
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 82
    .line 83
    .line 84
    iget-object v2, v1, Lׅ/es;->A:Lׅ/t2;

    .line 85
    .line 86
    new-instance v8, Lׅ/ft0;

    .line 87
    .line 88
    const/16 v3, 0x19

    .line 89
    .line 90
    invoke-direct {v8, v2, v7, v0, v3}, Lׅ/ft0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    iget-object v6, v1, Lׅ/es;->B:Lׅ/q91;

    .line 94
    .line 95
    move-object v9, v7

    .line 96
    iget-object v7, v1, Lׅ/es;->X:Lׅ/q91;

    .line 97
    .line 98
    new-instance v5, Lׅ/dn;

    .line 99
    .line 100
    move-object v10, v9

    .line 101
    invoke-direct/range {v5 .. v10}, Lׅ/dn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    move-object v0, v5

    .line 105
    new-instance v5, Lׅ/f22;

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
    invoke-direct/range {v5 .. v12}, Lׅ/f22;-><init>(Lׅ/q91;Lׅ/q91;Lׅ/q91;Lׅ/ft0;Lׅ/q91;Lׅ/q91;Lׅ/q91;)V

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
    new-instance v5, Lׅ/s11;

    .line 122
    .line 123
    const/16 v10, 0xf

    .line 124
    .line 125
    move-object v7, v9

    .line 126
    invoke-direct/range {v5 .. v10}, Lׅ/s11;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 127
    .line 128
    .line 129
    new-instance v3, Lׅ/l22;

    .line 130
    .line 131
    const/4 v4, 0x3

    .line 132
    invoke-direct {v3, v0, v2, v5, v4}, Lׅ/l22;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 133
    .line 134
    .line 135
    invoke-static {v3}, Lׅ/rw;->В(Lׅ/d40;)Lׅ/q91;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iput-object v0, v1, Lׅ/es;->K:Lׅ/q91;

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

.method public В(Ljava/io/FileReader;Ljava/lang/String;)[Lׅ/pr;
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
    iget-object p1, p0, Lׅ/ds;->B:Landroid/content/Context;

    .line 8
    .line 9
    new-instance v2, Lׅ/np;

    .line 10
    .line 11
    invoke-direct {v2, p1}, Lׅ/np;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v1, p2, v2}, Lׅ/cy0;->G(Ljava/io/BufferedReader;Ljava/lang/String;Lׅ/np;)Lׅ/pr;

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
    new-array p2, p2, [Lׅ/pr;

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
