.class public final Lׅ/wv1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/wv1;->В:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/wv1;->B:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final В(Landroid/os/Message;)Z
    .locals 3

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    iget-object v0, p0, Lׅ/wv1;->B:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lׅ/p01;

    .line 10
    .line 11
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lׅ/xv1;

    .line 14
    .line 15
    iget-object v1, v0, Lׅ/p01;->A:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter v1

    .line 18
    :try_start_0
    iget-object v2, v0, Lׅ/p01;->x:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Lׅ/xv1;

    .line 21
    .line 22
    if-eq v2, p1, :cond_1

    .line 23
    .line 24
    iget-object v2, v0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, Lׅ/xv1;

    .line 27
    .line 28
    if-ne v2, p1, :cond_2

    .line 29
    .line 30
    :cond_1
    const/4 v2, 0x2

    .line 31
    invoke-virtual {v0, p1, v2}, Lׅ/p01;->х(Lׅ/xv1;I)Z

    .line 32
    .line 33
    .line 34
    :cond_2
    monitor-exit v1

    .line 35
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw p1
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 8

    .line 1
    iget v0, p0, Lׅ/wv1;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget v0, p1, Landroid/os/Message;->what:I

    .line 7
    .line 8
    const-string v1, "Timeout waiting for ServiceConnection callback "

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-eqz v0, :cond_4

    .line 13
    .line 14
    if-eq v0, v3, :cond_0

    .line 15
    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lׅ/wv1;->B:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lׅ/rq2;

    .line 21
    .line 22
    iget-object v4, v0, Lׅ/rq2;->В:Ljava/util/HashMap;

    .line 23
    .line 24
    monitor-enter v4

    .line 25
    :try_start_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Lׅ/vp2;

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/rq2;->В:Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lׅ/zp2;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget v2, v0, Lׅ/zp2;->B:I

    .line 40
    .line 41
    const/4 v5, 0x3

    .line 42
    if-ne v2, v5, :cond_3

    .line 43
    .line 44
    const-string v2, "GmsClientSupervisor"

    .line 45
    .line 46
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    add-int/lit8 v6, v6, 0x2f

    .line 55
    .line 56
    new-instance v7, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v7, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    new-instance v5, Ljava/lang/Exception;

    .line 72
    .line 73
    invoke-direct {v5}, Ljava/lang/Exception;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-static {v2, v1, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 77
    .line 78
    .line 79
    iget-object v1, v0, Lׅ/zp2;->Х:Landroid/content/ComponentName;

    .line 80
    .line 81
    if-nez v1, :cond_1

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    goto :goto_0

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    goto :goto_2

    .line 90
    :cond_1
    :goto_0
    if-nez v1, :cond_2

    .line 91
    .line 92
    new-instance v1, Landroid/content/ComponentName;

    .line 93
    .line 94
    iget-object p1, p1, Lׅ/vp2;->B:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {p1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    const-string v2, "unknown"

    .line 100
    .line 101
    invoke-direct {v1, p1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :cond_2
    invoke-virtual {v0, v1}, Lׅ/zp2;->onServiceDisconnected(Landroid/content/ComponentName;)V

    .line 105
    .line 106
    .line 107
    :cond_3
    monitor-exit v4

    .line 108
    :goto_1
    const/4 v2, 0x1

    .line 109
    goto :goto_4

    .line 110
    :goto_2
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 111
    throw p1

    .line 112
    :cond_4
    iget-object v0, p0, Lׅ/wv1;->B:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Lׅ/rq2;

    .line 115
    .line 116
    iget-object v1, v0, Lׅ/rq2;->В:Ljava/util/HashMap;

    .line 117
    .line 118
    monitor-enter v1

    .line 119
    :try_start_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast p1, Lׅ/vp2;

    .line 122
    .line 123
    iget-object v4, v0, Lׅ/rq2;->В:Ljava/util/HashMap;

    .line 124
    .line 125
    invoke-virtual {v4, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    check-cast v4, Lׅ/zp2;

    .line 130
    .line 131
    if-eqz v4, :cond_6

    .line 132
    .line 133
    iget-object v5, v4, Lׅ/zp2;->В:Ljava/util/HashMap;

    .line 134
    .line 135
    invoke-virtual {v5}, Ljava/util/HashMap;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    if-eqz v5, :cond_6

    .line 140
    .line 141
    iget-boolean v5, v4, Lׅ/zp2;->А:Z

    .line 142
    .line 143
    if-eqz v5, :cond_5

    .line 144
    .line 145
    iget-object v5, v4, Lׅ/zp2;->х:Lׅ/vp2;

    .line 146
    .line 147
    iget-object v6, v4, Lׅ/zp2;->X:Lׅ/rq2;

    .line 148
    .line 149
    iget-object v7, v6, Lׅ/rq2;->А:Lׅ/fd;

    .line 150
    .line 151
    invoke-virtual {v7, v3, v5}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    iget-object v5, v6, Lׅ/rq2;->A:Lׅ/xn;

    .line 155
    .line 156
    iget-object v6, v6, Lׅ/rq2;->B:Landroid/content/Context;

    .line 157
    .line 158
    invoke-virtual {v5, v6, v4}, Lׅ/xn;->В(Landroid/content/Context;Lׅ/zp2;)V

    .line 159
    .line 160
    .line 161
    iput-boolean v2, v4, Lׅ/zp2;->А:Z

    .line 162
    .line 163
    const/4 v2, 0x2

    .line 164
    iput v2, v4, Lׅ/zp2;->B:I

    .line 165
    .line 166
    :cond_5
    iget-object v0, v0, Lׅ/rq2;->В:Ljava/util/HashMap;

    .line 167
    .line 168
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    goto :goto_3

    .line 172
    :catchall_1
    move-exception p1

    .line 173
    goto :goto_5

    .line 174
    :cond_6
    :goto_3
    monitor-exit v1

    .line 175
    goto :goto_1

    .line 176
    :goto_4
    return v2

    .line 177
    :goto_5
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 178
    throw p1

    .line 179
    :pswitch_0
    invoke-direct {p0, p1}, Lׅ/wv1;->В(Landroid/os/Message;)Z

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    return p1

    .line 184
    nop

    .line 185
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
