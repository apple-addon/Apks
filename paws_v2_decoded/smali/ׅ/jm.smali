.class public final Lׅ/jm;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public B:I

.field public final X:Ljava/lang/Object;

.field public А:Z

.field public final synthetic В:I

.field public final Х:Ljava/lang/Object;

.field public final х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/h11;Lcom/maxmpz/widget/StateBus;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/jm;->В:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lׅ/jm;->х:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Lׅ/jm;->Х:Ljava/lang/Object;

    .line 4
    iput-object p3, p0, Lׅ/jm;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/m40;Ljava/util/TreeSet;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/jm;->В:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lׅ/jm;->Х:Ljava/lang/Object;

    .line 7
    iput-object p1, p0, Lׅ/jm;->х:Ljava/lang/Object;

    .line 8
    iput-object p2, p0, Lׅ/jm;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public A(Lׅ/m40;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jm;->Х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget p1, p0, Lׅ/jm;->B:I

    .line 9
    .line 10
    add-int/lit8 p1, p1, 0x1

    .line 11
    .line 12
    iput p1, p0, Lׅ/jm;->B:I

    .line 13
    .line 14
    return-void
.end method

.method public B(IZ)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/jm;->Х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/h11;

    .line 4
    .line 5
    const/16 v1, 0x15

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput v2, p0, Lׅ/jm;->B:I

    .line 12
    .line 13
    iput-boolean v2, p0, Lׅ/jm;->А:Z

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-lez p1, :cond_1

    .line 17
    .line 18
    iget-object v4, p0, Lׅ/jm;->х:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 21
    .line 22
    invoke-virtual {v4}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    const/4 v5, 0x1

    .line 27
    if-ne v4, v5, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0, v1, p2, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    mul-int/lit16 v2, p1, 0x3e8

    .line 34
    .line 35
    int-to-long v2, v2

    .line 36
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 37
    .line 38
    .line 39
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    add-long/2addr v0, v2

    .line 44
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iput p1, p0, Lׅ/jm;->B:I

    .line 50
    .line 51
    iput-boolean p2, p0, Lׅ/jm;->А:Z

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 p1, 0x0

    .line 55
    :goto_0
    iget-object v0, p0, Lׅ/jm;->X:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v0, Lcom/maxmpz/widget/StateBus;

    .line 58
    .line 59
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const v1, 0x7f0d009c

    .line 64
    .line 65
    .line 66
    invoke-interface {v0, v1, p1, p2, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/jm;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v1, "CollectedScanInfo@"

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, " mInitialFolderId="

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lׅ/jm;->х:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Lׅ/m40;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v1, " mSequentiallyAddedNodesAndParents.size="

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lׅ/jm;->Х:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v1, " debugFolderCount="

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget v1, p0, Lׅ/jm;->B:I

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v1, " mIsInvalid="

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-boolean v1, p0, Lׅ/jm;->А:Z

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    return-object v0

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public А(Lׅ/ue0;)V
    .locals 12

    .line 1
    iget-boolean v0, p0, Lׅ/jm;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_8

    .line 6
    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lׅ/jm;->A:Z

    .line 9
    .line 10
    new-instance v1, Lׅ/c7;

    .line 11
    .line 12
    invoke-direct {v1, p1}, Lׅ/c7;-><init>(Lׅ/ue0;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lׅ/jm;->х:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Lׅ/m40;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    if-eqz v2, :cond_4

    .line 22
    .line 23
    iput-boolean v4, v2, Lׅ/m40;->H:Z

    .line 24
    .line 25
    invoke-virtual {p1, v2}, Lׅ/ue0;->A(Ljava/lang/Object;)Lׅ/te0;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Lׅ/te0;->В()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Ljava/util/LinkedList;

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/util/LinkedList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-ne v5, v0, :cond_c

    .line 40
    .line 41
    invoke-virtual {v2, v4}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Lׅ/m40;

    .line 46
    .line 47
    instance-of v5, v2, Lׅ/k40;

    .line 48
    .line 49
    if-eqz v5, :cond_c

    .line 50
    .line 51
    invoke-virtual {p1, v2}, Lׅ/ue0;->А(Ljava/lang/Object;)Lׅ/te0;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-virtual {p1, v5}, Lׅ/ue0;->y(Lׅ/te0;)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    iget-object v5, v5, Lׅ/te0;->x:Lׅ/te0;

    .line 60
    .line 61
    if-eqz v5, :cond_1

    .line 62
    .line 63
    iget-object v5, v5, Lׅ/te0;->B:Ljava/lang/Object;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    move-object v5, v3

    .line 67
    :goto_0
    invoke-virtual {p1, v5}, Lׅ/ue0;->A(Ljava/lang/Object;)Lׅ/te0;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    monitor-enter v5

    .line 72
    :try_start_0
    check-cast v2, Lׅ/k40;

    .line 73
    .line 74
    invoke-virtual {v5}, Lׅ/te0;->В()Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    check-cast v7, Ljava/util/LinkedList;

    .line 79
    .line 80
    invoke-virtual {v7, v2}, Ljava/util/LinkedList;->indexOf(Ljava/lang/Object;)I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    const/4 v7, -0x1

    .line 85
    if-eq v2, v7, :cond_2

    .line 86
    .line 87
    iget-object v7, v5, Lׅ/te0;->y:Ljava/util/LinkedList;

    .line 88
    .line 89
    invoke-virtual {v7, v2}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    iput-object v3, v5, Lׅ/te0;->K:Ljava/util/LinkedList;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :catchall_0
    move-exception p1

    .line 96
    goto :goto_2

    .line 97
    :cond_2
    :goto_1
    monitor-exit v5

    .line 98
    if-eqz v6, :cond_3

    .line 99
    .line 100
    invoke-virtual {p1}, Lׅ/ue0;->x()V

    .line 101
    .line 102
    .line 103
    :cond_3
    iget-object v2, p0, Lׅ/jm;->х:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v2, Lׅ/m40;

    .line 106
    .line 107
    iput-object v2, v1, Lׅ/c7;->A:Ljava/lang/Object;

    .line 108
    .line 109
    if-eqz v2, :cond_4

    .line 110
    .line 111
    invoke-virtual {p1, v2}, Lׅ/ue0;->А(Ljava/lang/Object;)Lׅ/te0;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    iget v2, v2, Lׅ/te0;->A:I

    .line 116
    .line 117
    iput v2, v1, Lׅ/c7;->B:I

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :goto_2
    :try_start_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 121
    throw p1

    .line 122
    :cond_4
    :goto_3
    iget-object v2, p0, Lׅ/jm;->Х:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v2, Ljava/util/ArrayList;

    .line 125
    .line 126
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    const/4 v5, 0x0

    .line 131
    :goto_4
    if-ge v5, v2, :cond_b

    .line 132
    .line 133
    iget-object v6, p0, Lׅ/jm;->Х:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v6, Ljava/util/ArrayList;

    .line 136
    .line 137
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    check-cast v6, Lׅ/m40;

    .line 142
    .line 143
    if-nez v6, :cond_5

    .line 144
    .line 145
    goto :goto_7

    .line 146
    :cond_5
    iget v7, v6, Lׅ/m40;->A:I

    .line 147
    .line 148
    if-lez v7, :cond_6

    .line 149
    .line 150
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 151
    .line 152
    .line 153
    move-result-wide v7

    .line 154
    iput-wide v7, v6, Lׅ/m40;->O:J

    .line 155
    .line 156
    :cond_6
    iget v7, v6, Lׅ/m40;->A:I

    .line 157
    .line 158
    iget-object v8, v1, Lׅ/c7;->A:Ljava/lang/Object;

    .line 159
    .line 160
    if-nez v8, :cond_7

    .line 161
    .line 162
    invoke-virtual {v1, v3, v6, v7}, Lׅ/c7;->В(Ljava/lang/Object;Lׅ/m40;I)V

    .line 163
    .line 164
    .line 165
    goto :goto_7

    .line 166
    :cond_7
    iget v9, v1, Lׅ/c7;->B:I

    .line 167
    .line 168
    if-gt v7, v9, :cond_a

    .line 169
    .line 170
    add-int/lit8 v9, v7, -0x1

    .line 171
    .line 172
    iget-object v10, v1, Lׅ/c7;->А:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v10, Lׅ/ue0;

    .line 175
    .line 176
    invoke-virtual {v10, v8}, Lׅ/ue0;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    :goto_5
    if-eqz v8, :cond_9

    .line 181
    .line 182
    invoke-virtual {v10, v8}, Lׅ/ue0;->А(Ljava/lang/Object;)Lׅ/te0;

    .line 183
    .line 184
    .line 185
    move-result-object v11

    .line 186
    iget v11, v11, Lׅ/te0;->A:I

    .line 187
    .line 188
    if-ne v11, v9, :cond_8

    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_8
    invoke-virtual {v10, v8}, Lׅ/ue0;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    goto :goto_5

    .line 196
    :cond_9
    :goto_6
    invoke-virtual {v1, v8, v6, v7}, Lׅ/c7;->В(Ljava/lang/Object;Lׅ/m40;I)V

    .line 197
    .line 198
    .line 199
    goto :goto_7

    .line 200
    :cond_a
    invoke-virtual {v1, v8, v6, v7}, Lׅ/c7;->В(Ljava/lang/Object;Lׅ/m40;I)V

    .line 201
    .line 202
    .line 203
    :goto_7
    add-int/lit8 v5, v5, 0x1

    .line 204
    .line 205
    goto :goto_4

    .line 206
    :cond_b
    iget-object v1, p0, Lׅ/jm;->х:Ljava/lang/Object;

    .line 207
    .line 208
    check-cast v1, Lׅ/m40;

    .line 209
    .line 210
    if-eqz v1, :cond_c

    .line 211
    .line 212
    invoke-virtual {p1, v1}, Lׅ/ue0;->A(Ljava/lang/Object;)Lׅ/te0;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-static {v1, v0, v4}, Lׅ/ue0;->у(Lׅ/te0;ZZ)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1}, Lׅ/ue0;->x()V

    .line 220
    .line 221
    .line 222
    :cond_c
    :goto_8
    return-void
.end method

.method public В()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "PSSleepTimer"

    .line 3
    .line 4
    const-string v2, "sleep timer"

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-static {v0, v1, v2, v3}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iput-boolean v0, p0, Lׅ/jm;->A:Z

    .line 11
    .line 12
    iget-object v1, p0, Lׅ/jm;->X:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    invoke-interface {v1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const v2, 0x7f0d009c

    .line 21
    .line 22
    .line 23
    invoke-interface {v1, v2, v0, v0, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lׅ/jm;->х:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 29
    .line 30
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 31
    .line 32
    const v2, 0x7f0d015d

    .line 33
    .line 34
    .line 35
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const v3, 0x7f0809ca

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const v4, 0x7f0804ed

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    filled-new-array {v3, v1}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const v3, 0x7f0d0056

    .line 58
    .line 59
    .line 60
    invoke-interface {v2, v3, v0, v0, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method
