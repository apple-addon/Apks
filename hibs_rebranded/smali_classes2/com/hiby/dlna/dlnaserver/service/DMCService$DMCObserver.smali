.class Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCObserver;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/dlna/dlnaserver/service/DMCService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DMCObserver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;


# direct methods
.method private constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMCService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMCService;)V

    return-void
.end method


# virtual methods
.method public AVTStatusChangesNotify(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1300(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 9
    .line 10
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1300(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x0

    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 30
    .line 31
    invoke-virtual {v2, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->hitThisDevice(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    invoke-virtual {v2, p2, p3, p4, p5}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->update(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 41
    .line 42
    invoke-static {p2}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    monitor-enter p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 47
    :try_start_1
    iget-object p3, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 48
    .line 49
    invoke-static {p3}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-virtual {p3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result p4

    .line 61
    if-eqz p4, :cond_1

    .line 62
    .line 63
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p4

    .line 67
    check-cast p4, Lcom/hiby/dlna/dlnaserver/IDMCCallback;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    :try_start_2
    iget-object p5, v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    .line 70
    .line 71
    invoke-interface {p4, p1, p5}, Lcom/hiby/dlna/dlnaserver/IDMCCallback;->PlayStatusNotify(Ljava/lang/String;Lcom/hiby/dlna/dlnaserver/RenderStatus;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    goto :goto_1

    .line 77
    :catch_0
    move-exception p1

    .line 78
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 82
    .line 83
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 88
    .line 89
    .line 90
    monitor-exit p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 91
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 92
    return v3

    .line 93
    :catchall_1
    move-exception p1

    .line 94
    goto :goto_2

    .line 95
    :cond_1
    :try_start_5
    monitor-exit p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 96
    :try_start_6
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 97
    return v3

    .line 98
    :goto_1
    :try_start_7
    monitor-exit p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 99
    :try_start_8
    throw p1

    .line 100
    :cond_2
    monitor-exit v0

    .line 101
    return v3

    .line 102
    :goto_2
    monitor-exit v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 103
    throw p1
.end method

.method public Nortify(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)I
    .locals 8

    .line 1
    const-string v0, "DMCService"

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Notify an dlnaDevice:"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v2, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, " ,typeString:"

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v2, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->typeString:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->confirmTypes()V

    .line 36
    .line 37
    .line 38
    const-string v0, "DMCService"

    .line 39
    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v2, "Notify an dlnaDevice:"

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget-object v2, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v2, " ,type:"

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    iget v2, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    iget v0, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    .line 73
    .line 74
    sget v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_DMS:I

    .line 75
    .line 76
    const/4 v2, 0x0

    .line 77
    const/4 v3, 0x0

    .line 78
    const/4 v4, 0x1

    .line 79
    const/4 v5, -0x1

    .line 80
    if-ne v0, v1, :cond_5

    .line 81
    .line 82
    const-string v0, "DMCService"

    .line 83
    .line 84
    new-instance v1, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string v6, "Notify an DMS:"

    .line 90
    .line 91
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    iget-object v6, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 107
    .line 108
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    monitor-enter v1

    .line 113
    :try_start_0
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 114
    .line 115
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    if-eqz v6, :cond_2

    .line 128
    .line 129
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    check-cast v6, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 134
    .line 135
    iget-object v7, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v6, v7}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->hitThisDevice(Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    if-eqz v7, :cond_0

    .line 142
    .line 143
    invoke-virtual {v6, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->update(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V

    .line 144
    .line 145
    .line 146
    iget v0, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    .line 147
    .line 148
    if-nez v0, :cond_1

    .line 149
    .line 150
    const-string v0, "DMCService"

    .line 151
    .line 152
    const-string v2, "Notify DEVICE_OFFLINE"

    .line 153
    .line 154
    invoke-static {v0, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 158
    .line 159
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    invoke-virtual {v6}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->stopFetchInfo()V

    .line 167
    .line 168
    .line 169
    new-instance v0, Landroid/content/Intent;

    .line 170
    .line 171
    const-string v2, "com.easydlna.CurrentDMSServerDown"

    .line 172
    .line 173
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 177
    .line 178
    invoke-virtual {v2, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 179
    .line 180
    .line 181
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 182
    .line 183
    invoke-static {v0, v6}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1200(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)V

    .line 184
    .line 185
    .line 186
    move-object v2, v6

    .line 187
    const/4 v0, 0x1

    .line 188
    goto :goto_0

    .line 189
    :catchall_0
    move-exception p1

    .line 190
    goto :goto_1

    .line 191
    :cond_1
    const-string v0, "DMCService"

    .line 192
    .line 193
    const-string v2, "Notify not DEVICE_OFFLINE"

    .line 194
    .line 195
    invoke-static {v0, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 196
    .line 197
    .line 198
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 199
    .line 200
    invoke-static {v0, v6}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1200(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)V

    .line 201
    .line 202
    .line 203
    move-object v2, v6

    .line 204
    const/4 v0, 0x0

    .line 205
    goto :goto_0

    .line 206
    :cond_2
    const/4 v0, -0x1

    .line 207
    :goto_0
    if-ne v0, v5, :cond_3

    .line 208
    .line 209
    new-instance v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 210
    .line 211
    iget-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 212
    .line 213
    invoke-direct {v2, v6, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V

    .line 214
    .line 215
    .line 216
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 217
    .line 218
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    :cond_3
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 226
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 227
    .line 228
    invoke-static {p1, v2}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1200(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)V

    .line 229
    .line 230
    .line 231
    if-ne v0, v5, :cond_4

    .line 232
    .line 233
    const/4 p1, 0x3

    .line 234
    invoke-virtual {v2, p1, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->startFetchInfo(II)V

    .line 235
    .line 236
    .line 237
    goto/16 :goto_4

    .line 238
    .line 239
    :cond_4
    if-ne v0, v4, :cond_a

    .line 240
    .line 241
    invoke-virtual {v2, v4}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->destroyResources(Z)V

    .line 242
    .line 243
    .line 244
    goto :goto_4

    .line 245
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 246
    throw p1

    .line 247
    :cond_5
    sget v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_DMR:I

    .line 248
    .line 249
    if-ne v0, v1, :cond_a

    .line 250
    .line 251
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 252
    .line 253
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1300(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    monitor-enter v0

    .line 258
    :try_start_2
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 259
    .line 260
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1300(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    :cond_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 269
    .line 270
    .line 271
    move-result v6

    .line 272
    if-eqz v6, :cond_8

    .line 273
    .line 274
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v6

    .line 278
    check-cast v6, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 279
    .line 280
    iget-object v7, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 281
    .line 282
    invoke-virtual {v6, v7}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->hitThisDevice(Ljava/lang/String;)Z

    .line 283
    .line 284
    .line 285
    move-result v7

    .line 286
    if-eqz v7, :cond_6

    .line 287
    .line 288
    invoke-virtual {v6, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->update(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V

    .line 289
    .line 290
    .line 291
    iget v1, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    .line 292
    .line 293
    if-nez v1, :cond_7

    .line 294
    .line 295
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 296
    .line 297
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1300(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 305
    .line 306
    invoke-static {v1, v6}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1200(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)V

    .line 307
    .line 308
    .line 309
    move-object v2, v6

    .line 310
    goto :goto_2

    .line 311
    :catchall_1
    move-exception p1

    .line 312
    goto :goto_3

    .line 313
    :cond_7
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 314
    .line 315
    invoke-static {v1, v6}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1200(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)V

    .line 316
    .line 317
    .line 318
    move-object v2, v6

    .line 319
    const/4 v4, 0x0

    .line 320
    goto :goto_2

    .line 321
    :cond_8
    const/4 v4, -0x1

    .line 322
    :goto_2
    if-ne v4, v5, :cond_9

    .line 323
    .line 324
    new-instance v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 325
    .line 326
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 327
    .line 328
    invoke-direct {v2, v1, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V

    .line 329
    .line 330
    .line 331
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 332
    .line 333
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1300(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    :cond_9
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 341
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 342
    .line 343
    invoke-static {p1, v2}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1200(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)V

    .line 344
    .line 345
    .line 346
    goto :goto_4

    .line 347
    :goto_3
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 348
    throw p1

    .line 349
    :cond_a
    :goto_4
    return v3
.end method
