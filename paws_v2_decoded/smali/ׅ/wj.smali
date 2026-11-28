.class public final synthetic Lׅ/wj;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/wj;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/wj;->A:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/wj;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/wj;->A:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 9
    .line 10
    iput-boolean v2, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->m:Z

    .line 11
    .line 12
    return-void

    .line 13
    :pswitch_0
    iget-object v0, p0, Lׅ/wj;->A:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_1
    iget-object v0, p0, Lׅ/wj;->A:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 20
    .line 21
    iput-boolean v2, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->d:Z

    .line 22
    .line 23
    iget-object v3, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->x:Lׅ/gk;

    .line 24
    .line 25
    if-eqz v3, :cond_7

    .line 26
    .line 27
    iget-boolean v3, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->d:Z

    .line 28
    .line 29
    if-nez v3, :cond_0

    .line 30
    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :cond_0
    const-string v3, "CcPluginService"

    .line 34
    .line 35
    iget-object v4, v0, Lׅ/jg0;->B:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-static {v5}, Lׅ/qj;->B(Landroid/content/Context;)Lׅ/qj;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    iput-object v5, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->H:Lׅ/qj;

    .line 46
    .line 47
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lׅ/vp0;->x()V

    .line 51
    .line 52
    .line 53
    iget-object v5, v5, Lׅ/qj;->А:Lׅ/ao1;

    .line 54
    .line 55
    invoke-virtual {v5}, Lׅ/ao1;->А()Lׅ/rj;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    if-nez v6, :cond_1

    .line 60
    .line 61
    const-string v2, "Failed to get cast session"

    .line 62
    .line 63
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_2

    .line 70
    .line 71
    :cond_1
    const v7, 0x7f0d0033

    .line 72
    .line 73
    .line 74
    invoke-static {v4, v7}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    iput-object v7, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->О:Lcom/maxmpz/widget/StateBus;

    .line 79
    .line 80
    invoke-interface {v7}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    invoke-interface {v7, v0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 85
    .line 86
    .line 87
    const v7, 0x7f0d0034

    .line 88
    .line 89
    .line 90
    invoke-static {v4, v7}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    iput-object v7, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 95
    .line 96
    const v7, 0x7f0d015b

    .line 97
    .line 98
    .line 99
    invoke-static {v4, v7}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    iput-object v4, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->O:Lcom/maxmpz/widget/MsgBus;

    .line 104
    .line 105
    invoke-interface {v4, v0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v6}, Lׅ/zn1;->В()Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-eqz v4, :cond_2

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->у()V

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_2
    invoke-static {}, Lׅ/vp0;->x()V

    .line 119
    .line 120
    .line 121
    iget-object v4, v6, Lׅ/zn1;->В:Lׅ/qg2;

    .line 122
    .line 123
    if-eqz v4, :cond_4

    .line 124
    .line 125
    :try_start_0
    check-cast v4, Lׅ/hg2;

    .line 126
    .line 127
    invoke-virtual {v4}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    const/4 v7, 0x6

    .line 132
    invoke-virtual {v4, v7, v6}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    sget v6, Lׅ/wi2;->В:I

    .line 137
    .line 138
    invoke-virtual {v4}, Landroid/os/Parcel;->readInt()I

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-eqz v6, :cond_3

    .line 143
    .line 144
    const/4 v6, 0x1

    .line 145
    goto :goto_0

    .line 146
    :cond_3
    const/4 v6, 0x0

    .line 147
    :goto_0
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 148
    .line 149
    .line 150
    move v1, v6

    .line 151
    goto :goto_1

    .line 152
    :catch_0
    move-exception v4

    .line 153
    sget-object v6, Lׅ/zn1;->B:Lׅ/zm0;

    .line 154
    .line 155
    const-class v7, Lׅ/qg2;

    .line 156
    .line 157
    invoke-virtual {v7}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    const/4 v8, 0x2

    .line 162
    new-array v8, v8, [Ljava/lang/Object;

    .line 163
    .line 164
    const-string v9, "isConnecting"

    .line 165
    .line 166
    aput-object v9, v8, v1

    .line 167
    .line 168
    aput-object v7, v8, v2

    .line 169
    .line 170
    const-string v2, "Unable to call %s on %s."

    .line 171
    .line 172
    invoke-virtual {v6, v4, v2, v8}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_4
    :goto_1
    if-eqz v1, :cond_6

    .line 176
    .line 177
    iget-object v1, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р:Lׅ/z4;

    .line 178
    .line 179
    if-nez v1, :cond_5

    .line 180
    .line 181
    new-instance v1, Lׅ/z4;

    .line 182
    .line 183
    const/16 v2, 0xf

    .line 184
    .line 185
    invoke-direct {v1, v2, v0}, Lׅ/z4;-><init>(ILjava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    iput-object v1, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р:Lׅ/z4;

    .line 189
    .line 190
    :cond_5
    iget-object v0, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р:Lׅ/z4;

    .line 191
    .line 192
    invoke-static {}, Lׅ/vp0;->x()V

    .line 193
    .line 194
    .line 195
    const-class v1, Lׅ/zn1;

    .line 196
    .line 197
    invoke-virtual {v5, v0, v1}, Lׅ/ao1;->В(Lׅ/bo1;Ljava/lang/Class;)V

    .line 198
    .line 199
    .line 200
    goto :goto_2

    .line 201
    :cond_6
    const-string v0, "Bad cast session state"

    .line 202
    .line 203
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 204
    .line 205
    .line 206
    :cond_7
    :goto_2
    return-void

    .line 207
    :pswitch_2
    iget-object v0, p0, Lׅ/wj;->A:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 208
    .line 209
    iget-object v1, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->K:Ljava/lang/Object;

    .line 210
    .line 211
    monitor-enter v1

    .line 212
    :try_start_1
    iget-object v0, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->y:Lׅ/yj;

    .line 213
    .line 214
    if-eqz v0, :cond_8

    .line 215
    .line 216
    const-string v2, "FLUSH"

    .line 217
    .line 218
    invoke-virtual {v0, v2}, Lׅ/j92;->e(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :catchall_0
    move-exception v0

    .line 223
    goto :goto_4

    .line 224
    :cond_8
    :goto_3
    monitor-exit v1

    .line 225
    return-void

    .line 226
    :goto_4
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 227
    throw v0

    .line 228
    nop

    .line 229
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
