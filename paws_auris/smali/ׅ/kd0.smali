.class public final synthetic Lׅ/kd0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/kd0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/kd0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/kd0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final B()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/kd0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/iw1;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/kd0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/ke0;

    .line 8
    .line 9
    iget-object v2, v0, Lׅ/iw1;->H:Lׅ/ke0;

    .line 10
    .line 11
    if-eq v2, v1, :cond_0

    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    iget-object v2, v0, Lׅ/nf;->B:Lׅ/wv;

    .line 16
    .line 17
    iget-object v2, v2, Lׅ/wv;->о:Lׅ/e92;

    .line 18
    .line 19
    if-eq v2, v0, :cond_1

    .line 20
    .line 21
    goto/16 :goto_2

    .line 22
    .line 23
    :cond_1
    iget-boolean v2, v1, Lׅ/ke0;->A:Z

    .line 24
    .line 25
    if-nez v2, :cond_7

    .line 26
    .line 27
    iget-object v2, v1, Lׅ/ke0;->А:Landroid/os/IBinder;

    .line 28
    .line 29
    if-eqz v2, :cond_7

    .line 30
    .line 31
    iget-boolean v2, v1, Lׅ/ke0;->A:Z

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    move-object v2, v3

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    iget-object v2, v1, Lׅ/ke0;->А:Landroid/os/IBinder;

    .line 39
    .line 40
    :goto_0
    const/4 v4, 0x0

    .line 41
    const/4 v5, -0x1

    .line 42
    if-nez v2, :cond_3

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    :try_start_0
    const-string v8, "com.sony.walkman.volumectrlpanel.IMasterVolumeService"

    .line 54
    .line 55
    invoke-virtual {v6, v8}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const/4 v8, 0x5

    .line 59
    invoke-interface {v2, v8, v6, v7, v4}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_4

    .line 64
    .line 65
    invoke-virtual {v7}, Landroid/os/Parcel;->readException()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v7}, Landroid/os/Parcel;->readInt()I

    .line 69
    .line 70
    .line 71
    move-result v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    :catch_0
    :cond_4
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 84
    .line 85
    .line 86
    throw v0

    .line 87
    :goto_1
    const/16 v2, 0x78

    .line 88
    .line 89
    if-eq v5, v2, :cond_6

    .line 90
    .line 91
    const-string v2, "SonyDAPVolumeControllerHelper"

    .line 92
    .line 93
    new-instance v6, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    const-string v7, "IMasterVolumeService validation failed maxVolume="

    .line 96
    .line 97
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v5, " expected=120"

    .line 104
    .line 105
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-static {v2, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Lׅ/ke0;->А()V

    .line 116
    .line 117
    .line 118
    iget-object v2, v0, Lׅ/iw1;->H:Lׅ/ke0;

    .line 119
    .line 120
    if-ne v2, v1, :cond_5

    .line 121
    .line 122
    iput-object v3, v0, Lׅ/iw1;->H:Lׅ/ke0;

    .line 123
    .line 124
    :cond_5
    iput-boolean v4, v0, Lׅ/iw1;->Р:Z

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_6
    const/4 v1, 0x1

    .line 128
    iput-boolean v1, v0, Lׅ/iw1;->Р:Z

    .line 129
    .line 130
    iget-object v0, v0, Lׅ/nf;->B:Lׅ/wv;

    .line 131
    .line 132
    iget-object v1, v0, Lׅ/wv;->х:Ljava/lang/Object;

    .line 133
    .line 134
    monitor-enter v1

    .line 135
    :try_start_1
    invoke-virtual {v0}, Lׅ/wv;->у()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 136
    .line 137
    .line 138
    monitor-exit v1

    .line 139
    goto :goto_2

    .line 140
    :catchall_1
    move-exception v0

    .line 141
    monitor-exit v1

    .line 142
    throw v0

    .line 143
    :cond_7
    :goto_2
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 144
    .line 145
    return-object v0
.end method

.method private final В()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/kd0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/os/IBinder;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/kd0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/ke0;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    iget-boolean v2, v1, Lׅ/ke0;->A:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    monitor-exit v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    :try_start_1
    iput-object v0, v1, Lׅ/ke0;->А:Landroid/os/IBinder;

    .line 17
    .line 18
    iget-object v0, v1, Lׅ/ke0;->Х:Lkotlin/jvm/functions/Function0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    .line 20
    monitor-exit v1

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v2, v1, Lׅ/ke0;->В:Landroid/os/Handler;

    .line 25
    .line 26
    new-instance v3, Lׅ/ka;

    .line 27
    .line 28
    const/16 v4, 0xb

    .line 29
    .line 30
    invoke-direct {v3, v1, v4, v0}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 34
    .line 35
    .line 36
    :goto_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 37
    .line 38
    return-object v0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    monitor-exit v1

    .line 41
    throw v0
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/kd0;->B:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, Lׅ/kd0;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 11
    .line 12
    iget-object v2, v1, Lׅ/kd0;->X:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lׅ/jy1;

    .line 15
    .line 16
    sget v3, Lcom/auris/widget/player/SubAAButtonsLayout;->k0:I

    .line 17
    .line 18
    iget v2, v2, Lׅ/jy1;->Н:F

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationZ(F)V

    .line 21
    .line 22
    .line 23
    :goto_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 24
    .line 25
    return-object v0

    .line 26
    :pswitch_0
    invoke-direct {v1}, Lׅ/kd0;->B()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0

    .line 31
    :pswitch_1
    iget-object v0, v1, Lׅ/kd0;->A:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lׅ/mg1;

    .line 34
    .line 35
    iget-object v2, v1, Lׅ/kd0;->X:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v2, Lׅ/eg1;

    .line 38
    .line 39
    new-instance v3, Lׅ/ig1;

    .line 40
    .line 41
    invoke-direct {v3, v0, v2}, Lׅ/ig1;-><init>(Lׅ/mg1;Lׅ/eg1;)V

    .line 42
    .line 43
    .line 44
    return-object v3

    .line 45
    :pswitch_2
    iget-object v0, v1, Lׅ/kd0;->A:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Lׅ/mg1;

    .line 48
    .line 49
    iget-object v2, v1, Lׅ/kd0;->X:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v2, Lׅ/ne1;

    .line 52
    .line 53
    new-instance v3, Lׅ/pe1;

    .line 54
    .line 55
    invoke-direct {v3, v0, v2}, Lׅ/pe1;-><init>(Lׅ/mg1;Lׅ/ne1;)V

    .line 56
    .line 57
    .line 58
    return-object v3

    .line 59
    :pswitch_3
    invoke-direct {v1}, Lׅ/kd0;->В()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    return-object v0

    .line 64
    :pswitch_4
    iget-object v0, v1, Lׅ/kd0;->A:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, Lׅ/md0;

    .line 67
    .line 68
    iget-object v2, v1, Lׅ/kd0;->X:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 71
    .line 72
    iget-object v3, v0, Lׅ/md0;->B:Lׅ/id0;

    .line 73
    .line 74
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v2, Lׅ/qp1;

    .line 77
    .line 78
    invoke-virtual {v3, v0, v2}, Lׅ/id0;->В(Lׅ/md0;Lׅ/qp1;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :pswitch_5
    iget-object v0, v1, Lׅ/kd0;->A:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Lׅ/ld0;

    .line 85
    .line 86
    iget-object v2, v1, Lׅ/kd0;->X:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v2, Lׅ/qp1;

    .line 89
    .line 90
    new-instance v3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 91
    .line 92
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 93
    .line 94
    .line 95
    iget-object v4, v0, Lׅ/ld0;->A:Lׅ/md0;

    .line 96
    .line 97
    iget-object v5, v4, Lׅ/md0;->f:Lׅ/ud0;

    .line 98
    .line 99
    monitor-enter v5

    .line 100
    :try_start_0
    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 101
    :try_start_1
    iget-object v0, v4, Lׅ/md0;->с:Lׅ/qp1;

    .line 102
    .line 103
    new-instance v6, Lׅ/qp1;

    .line 104
    .line 105
    invoke-direct {v6}, Lׅ/qp1;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v6, v0}, Lׅ/qp1;->B(Lׅ/qp1;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v6, v2}, Lׅ/qp1;->B(Lׅ/qp1;)V

    .line 112
    .line 113
    .line 114
    iput-object v6, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 115
    .line 116
    invoke-virtual {v6}, Lׅ/qp1;->В()I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    int-to-long v6, v2

    .line 121
    invoke-virtual {v0}, Lׅ/qp1;->В()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    int-to-long v8, v0

    .line 126
    sub-long/2addr v6, v8

    .line 127
    const-wide/16 v8, 0x0

    .line 128
    .line 129
    const/4 v2, 0x0

    .line 130
    cmp-long v10, v6, v8

    .line 131
    .line 132
    if-eqz v10, :cond_1

    .line 133
    .line 134
    iget-object v0, v4, Lׅ/md0;->A:Ljava/util/LinkedHashMap;

    .line 135
    .line 136
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_0

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_0
    iget-object v0, v4, Lׅ/md0;->A:Ljava/util/LinkedHashMap;

    .line 144
    .line 145
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    new-array v8, v2, [Lׅ/td0;

    .line 150
    .line 151
    invoke-interface {v0, v8}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, [Lׅ/td0;

    .line 156
    .line 157
    :goto_1
    move-object v8, v0

    .line 158
    goto :goto_3

    .line 159
    :catchall_0
    move-exception v0

    .line 160
    goto :goto_6

    .line 161
    :cond_1
    :goto_2
    const/4 v0, 0x0

    .line 162
    goto :goto_1

    .line 163
    :goto_3
    iget-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v0, Lׅ/qp1;

    .line 166
    .line 167
    const-string v9, "<set-?>"

    .line 168
    .line 169
    invoke-static {v0, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    iput-object v0, v4, Lׅ/md0;->с:Lׅ/qp1;

    .line 173
    .line 174
    iget-object v11, v4, Lׅ/md0;->р:Lׅ/d02;

    .line 175
    .line 176
    new-instance v0, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 179
    .line 180
    .line 181
    iget-object v9, v4, Lׅ/md0;->X:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string v9, " onSettings"

    .line 187
    .line 188
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v12

    .line 195
    new-instance v15, Lׅ/kd0;

    .line 196
    .line 197
    const/4 v0, 0x2

    .line 198
    invoke-direct {v15, v4, v0, v3}, Lׅ/kd0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    const/16 v16, 0x6

    .line 202
    .line 203
    const-wide/16 v13, 0x0

    .line 204
    .line 205
    invoke-static/range {v11 .. v16}, Lׅ/d02;->А(Lׅ/d02;Ljava/lang/String;JLkotlin/jvm/functions/Function0;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 206
    .line 207
    .line 208
    :try_start_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 209
    :try_start_3
    iget-object v0, v4, Lׅ/md0;->f:Lׅ/ud0;

    .line 210
    .line 211
    iget-object v3, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast v3, Lׅ/qp1;

    .line 214
    .line 215
    invoke-virtual {v0, v3}, Lׅ/ud0;->В(Lׅ/qp1;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 216
    .line 217
    .line 218
    goto :goto_4

    .line 219
    :catchall_1
    move-exception v0

    .line 220
    goto :goto_7

    .line 221
    :catch_0
    move-exception v0

    .line 222
    :try_start_4
    sget-object v3, Lׅ/t10;->x:Lׅ/t10;

    .line 223
    .line 224
    invoke-virtual {v4, v3, v3, v0}, Lׅ/md0;->В(Lׅ/t10;Lׅ/t10;Ljava/io/IOException;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 225
    .line 226
    .line 227
    :goto_4
    monitor-exit v5

    .line 228
    if-eqz v8, :cond_3

    .line 229
    .line 230
    array-length v0, v8

    .line 231
    :goto_5
    if-ge v2, v0, :cond_3

    .line 232
    .line 233
    aget-object v3, v8, v2

    .line 234
    .line 235
    monitor-enter v3

    .line 236
    :try_start_5
    iget-wide v4, v3, Lׅ/td0;->y:J

    .line 237
    .line 238
    add-long/2addr v4, v6

    .line 239
    iput-wide v4, v3, Lׅ/td0;->y:J

    .line 240
    .line 241
    if-lez v10, :cond_2

    .line 242
    .line 243
    invoke-virtual {v3}, Ljava/lang/Object;->notifyAll()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 244
    .line 245
    .line 246
    :cond_2
    monitor-exit v3

    .line 247
    add-int/lit8 v2, v2, 0x1

    .line 248
    .line 249
    goto :goto_5

    .line 250
    :catchall_2
    move-exception v0

    .line 251
    monitor-exit v3

    .line 252
    throw v0

    .line 253
    :cond_3
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 254
    .line 255
    return-object v0

    .line 256
    :goto_6
    :try_start_6
    monitor-exit v4

    .line 257
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 258
    :goto_7
    monitor-exit v5

    .line 259
    throw v0

    .line 260
    :pswitch_6
    iget-object v0, v1, Lׅ/kd0;->A:Ljava/lang/Object;

    .line 261
    .line 262
    move-object v2, v0

    .line 263
    check-cast v2, Lׅ/md0;

    .line 264
    .line 265
    iget-object v0, v1, Lׅ/kd0;->X:Ljava/lang/Object;

    .line 266
    .line 267
    move-object v3, v0

    .line 268
    check-cast v3, Lׅ/td0;

    .line 269
    .line 270
    :try_start_7
    iget-object v0, v2, Lׅ/md0;->B:Lׅ/id0;

    .line 271
    .line 272
    invoke-virtual {v0, v3}, Lׅ/id0;->B(Lׅ/td0;)V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1

    .line 273
    .line 274
    .line 275
    goto :goto_8

    .line 276
    :catch_1
    move-exception v0

    .line 277
    sget-object v4, Lׅ/r41;->В:Lׅ/r41;

    .line 278
    .line 279
    sget-object v4, Lׅ/r41;->В:Lׅ/r41;

    .line 280
    .line 281
    new-instance v5, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    const-string v6, "Http2Connection.Listener failure for "

    .line 284
    .line 285
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    iget-object v2, v2, Lׅ/md0;->X:Ljava/lang/String;

    .line 289
    .line 290
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    const/4 v5, 0x4

    .line 298
    invoke-virtual {v4, v2, v5, v0}, Lׅ/r41;->у(Ljava/lang/String;ILjava/lang/Throwable;)V

    .line 299
    .line 300
    .line 301
    :try_start_8
    sget-object v2, Lׅ/t10;->x:Lׅ/t10;

    .line 302
    .line 303
    invoke-virtual {v3, v2, v0}, Lׅ/td0;->А(Lׅ/t10;Ljava/io/IOException;)V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_2

    .line 304
    .line 305
    .line 306
    :catch_2
    :goto_8
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 307
    .line 308
    return-object v0

    .line 309
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
