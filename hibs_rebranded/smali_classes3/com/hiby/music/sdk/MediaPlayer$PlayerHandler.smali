.class Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayerHandler"
.end annotation


# instance fields
.field public Error:I
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/MachineState;
        name = "Error"
    .end annotation
.end field

.field public INITED:I
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/MachineState;
        name = "INITED"
    .end annotation
.end field

.field public Pause:I
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/MachineState;
        name = "Pause"
    .end annotation
.end field

.field public Playing:I
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/MachineState;
        name = "Playing"
    .end annotation
.end field

.field public Preparing:I
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/MachineState;
        name = "Preparing"
    .end annotation
.end field

.field public Stop:I
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/InitState;
    .end annotation

    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/MachineState;
        name = "Stop"
    .end annotation
.end field

.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;

.field private final useEventQueue:Z


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->useEventQueue:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public declared-synchronized error(I)V
    .locals 1
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/Transitions;
        value = {
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Preparing"
                to = "Error"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Playing"
                to = "Error"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Pause"
                to = "Error"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Stop"
                to = "Error"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Error"
                to = "Error"
            .end subannotation
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 3
    .line 4
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->Error:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$3002(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;)Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->releaseWakeLock()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    monitor-exit p0

    .line 18
    throw p1
.end method

.method public declared-synchronized pause()V
    .locals 2
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/Transitions;
        value = {
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Playing"
                to = "Pause"
            .end subannotation
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 3
    .line 4
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->clearEvents()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 12
    .line 13
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$3002(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;)Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->native_pause()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->releaseWakeLock()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    monitor-exit p0

    .line 34
    throw v0
.end method

.method public declared-synchronized play(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)I
    .locals 14
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/Transitions;
        value = {
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "INITED"
                to = "Preparing"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Preparing"
                to = "Preparing"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Playing"
                to = "Preparing"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Pause"
                to = "Preparing"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Stop"
                to = "Preparing"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Error"
                to = "Preparing"
            .end subannotation
        }
    .end annotation

    .line 1
    move-object v1, p0

    .line 2
    move-object v0, p1

    .line 3
    move/from16 v4, p2

    .line 4
    .line 5
    move/from16 v5, p3

    .line 6
    .line 7
    move/from16 v6, p4

    .line 8
    .line 9
    move-object/from16 v7, p5

    .line 10
    .line 11
    move-object/from16 v2, p6

    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    new-instance v8, Ljava/lang/Exception;

    .line 19
    .line 20
    invoke-direct {v8}, Ljava/lang/Exception;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3, v8}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/Exception;)V

    .line 24
    .line 25
    .line 26
    iget-object v3, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 27
    .line 28
    invoke-static {v3}, Lcom/hiby/music/sdk/MediaPlayer;->access$1800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-static {v3}, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->access$1900(Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v8, 0x0

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    const-string v3, "[common]"

    .line 42
    .line 43
    invoke-virtual {p1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_0

    .line 48
    .line 49
    iget-object v3, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 50
    .line 51
    invoke-static {v3}, Lcom/hiby/music/sdk/MediaPlayer;->access$2000(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-static {v3, p1}, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->access$2102(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    iget-object v0, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 59
    .line 60
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$2000(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {v0, v4}, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->access$2202(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;I)I

    .line 65
    .line 66
    .line 67
    iget-object v0, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 68
    .line 69
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$2000(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v0, v5}, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->access$2302(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;I)I

    .line 74
    .line 75
    .line 76
    iget-object v0, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 77
    .line 78
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$2000(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0, v6}, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->access$2402(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;I)I

    .line 83
    .line 84
    .line 85
    iget-object v0, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 86
    .line 87
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$2000(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {v0, v7}, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->access$2502(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    iget-object v0, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 95
    .line 96
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$2000(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {v0, v2}, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->access$2602(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    iget-object v0, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 104
    .line 105
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iget-object v2, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 110
    .line 111
    invoke-static {v2}, Lcom/hiby/music/sdk/MediaPlayer;->access$2000(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->put(Lcom/hiby/music/sdk/MediaPlayer$PlayerOPEvent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 116
    .line 117
    .line 118
    monitor-exit p0

    .line 119
    return v8

    .line 120
    :catchall_0
    move-exception v0

    .line 121
    goto/16 :goto_1

    .line 122
    .line 123
    :cond_0
    :try_start_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    new-instance v9, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v10, "tag-n debug 8-28 uri: "

    .line 133
    .line 134
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string v10, ", start_pos: "

    .line 141
    .line 142
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string v10, ", stop_pos: "

    .line 149
    .line 150
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string v10, ", index: "

    .line 157
    .line 158
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    const-string v10, ", extra: "

    .line 165
    .line 166
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    invoke-virtual {v3, v9}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    iget-object v3, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 180
    .line 181
    const-string v9, "playNextFromUser"

    .line 182
    .line 183
    const/4 v10, 0x1

    .line 184
    invoke-static {v3, v2, v9, v10}, Lcom/hiby/music/sdk/MediaPlayer;->access$2700(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;I)I

    .line 185
    .line 186
    .line 187
    move-result v9

    .line 188
    iget-object v3, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 189
    .line 190
    const-string v10, "isMmqFormat"

    .line 191
    .line 192
    invoke-static {v3, v2, v10, v8}, Lcom/hiby/music/sdk/MediaPlayer;->access$2700(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;I)I

    .line 193
    .line 194
    .line 195
    move-result v10

    .line 196
    iget-object v3, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 197
    .line 198
    const-string v11, "sony_audition"

    .line 199
    .line 200
    invoke-static {v3, v2, v11, v8}, Lcom/hiby/music/sdk/MediaPlayer;->access$2700(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;I)I

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    iget-object v8, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 205
    .line 206
    invoke-static {v8}, Lcom/hiby/music/sdk/MediaPlayer;->access$2800(Lcom/hiby/music/sdk/MediaPlayer;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v11

    .line 210
    invoke-static {v8, v2, v11}, Lcom/hiby/music/sdk/MediaPlayer;->access$2900(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v11

    .line 214
    iget-object v8, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 215
    .line 216
    sget-object v12, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PREPARING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 217
    .line 218
    invoke-static {v8, v12}, Lcom/hiby/music/sdk/MediaPlayer;->access$3002(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;)Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 219
    .line 220
    .line 221
    iget-object v8, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 222
    .line 223
    invoke-static {v8, p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$3102(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    iget-object v8, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 227
    .line 228
    invoke-static {v8, v6}, Lcom/hiby/music/sdk/MediaPlayer;->access$3202(Lcom/hiby/music/sdk/MediaPlayer;I)I

    .line 229
    .line 230
    .line 231
    iget-object v8, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 232
    .line 233
    invoke-virtual {v8}, Lcom/hiby/music/sdk/MediaPlayer;->getWakeLock()V

    .line 234
    .line 235
    .line 236
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 237
    .line 238
    .line 239
    move-result v8

    .line 240
    if-nez v8, :cond_1

    .line 241
    .line 242
    if-nez v3, :cond_1

    .line 243
    .line 244
    iget-object v3, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 245
    .line 246
    const-string v7, "securityKey"

    .line 247
    .line 248
    invoke-static {v3, v2, v7}, Lcom/hiby/music/sdk/MediaPlayer;->access$2900(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v12

    .line 252
    iget-object v3, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 253
    .line 254
    const-string v7, "initVector"

    .line 255
    .line 256
    invoke-static {v3, v2, v7}, Lcom/hiby/music/sdk/MediaPlayer;->access$2900(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    move-object v3, p1

    .line 265
    move/from16 v4, p2

    .line 266
    .line 267
    move/from16 v5, p3

    .line 268
    .line 269
    move/from16 v6, p4

    .line 270
    .line 271
    move v7, v9

    .line 272
    move v8, v10

    .line 273
    move-object v9, v11

    .line 274
    move-object v10, v12

    .line 275
    move-object v11, v13

    .line 276
    invoke-virtual/range {v2 .. v11}, Lcom/hiby/music/sdk/SmartAv;->native_SonyPlay(Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    goto :goto_0

    .line 281
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    const-string v8, ".hsc"

    .line 286
    .line 287
    invoke-virtual {v3, v8}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 288
    .line 289
    .line 290
    move-result v3

    .line 291
    if-eqz v3, :cond_2

    .line 292
    .line 293
    iget-object v3, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 294
    .line 295
    const-string v7, "initVector"

    .line 296
    .line 297
    invoke-static {v3, v2, v7}, Lcom/hiby/music/sdk/MediaPlayer;->access$2900(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v11

    .line 301
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    iget-object v3, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 306
    .line 307
    invoke-static {v3}, Lcom/hiby/music/sdk/MediaPlayer;->access$2800(Lcom/hiby/music/sdk/MediaPlayer;)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v12

    .line 311
    const-string v13, ""

    .line 312
    .line 313
    move-object v3, p1

    .line 314
    move/from16 v4, p2

    .line 315
    .line 316
    move/from16 v5, p3

    .line 317
    .line 318
    move/from16 v6, p4

    .line 319
    .line 320
    move v7, v9

    .line 321
    move v8, v10

    .line 322
    move-object v9, v12

    .line 323
    move-object v10, v13

    .line 324
    invoke-virtual/range {v2 .. v11}, Lcom/hiby/music/sdk/SmartAv;->native_SonyPlay(Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    goto :goto_0

    .line 329
    :cond_2
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    move-object v3, p1

    .line 334
    move/from16 v4, p2

    .line 335
    .line 336
    move/from16 v5, p3

    .line 337
    .line 338
    move/from16 v6, p4

    .line 339
    .line 340
    move-object/from16 v7, p5

    .line 341
    .line 342
    move v8, v9

    .line 343
    move v9, v10

    .line 344
    invoke-virtual/range {v2 .. v9}, Lcom/hiby/music/sdk/SmartAv;->native_play(Ljava/lang/String;IIILjava/lang/String;II)I

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    :goto_0
    iget-object v2, v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 349
    .line 350
    invoke-static {v2}, Lcom/hiby/music/sdk/MediaPlayer;->access$3300(Lcom/hiby/music/sdk/MediaPlayer;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 351
    .line 352
    .line 353
    monitor-exit p0

    .line 354
    return v0

    .line 355
    :goto_1
    monitor-exit p0

    .line 356
    throw v0
.end method

.method public declared-synchronized prepared()V
    .locals 2
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/Transitions;
        value = {
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Preparing"
                to = "Playing"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Stop"
                to = "Playing"
            .end subannotation
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 3
    .line 4
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$3002(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;)Lcom/hiby/music/sdk/MediaPlayer$PlayerState;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    monitor-exit p0

    .line 13
    throw v0
.end method

.method public declared-synchronized resume()V
    .locals 2
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/Transitions;
        value = {
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Pause"
                to = "Playing"
            .end subannotation
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 3
    .line 4
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->clearEvents()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 12
    .line 13
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$3002(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;)Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->native_resume()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getWakeLock()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    monitor-exit p0

    .line 34
    throw v0
.end method

.method public declared-synchronized seek(I)V
    .locals 1
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/Transitions;
        NotChange = true
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 3
    .line 4
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->access$1900(Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$3400(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;->access$3502(Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;I)I

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$1800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$3400(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->put(Lcom/hiby/music/sdk/MediaPlayer$PlayerOPEvent;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_seek(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    :goto_0
    monitor-exit p0

    .line 52
    return-void

    .line 53
    :goto_1
    monitor-exit p0

    .line 54
    throw p1
.end method

.method public declared-synchronized stop()V
    .locals 2
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/Transitions;
        value = {
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Preparing"
                to = "Stop"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Playing"
                to = "Stop"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Pause"
                to = "Stop"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Stop"
                to = "Stop"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Error"
                to = "Stop"
            .end subannotation
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 3
    .line 4
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->clearEvents()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 12
    .line 13
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->STOP:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$3002(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;)Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->native_stop()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->releaseWakeLock()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    monitor-exit p0

    .line 34
    throw v0
.end method

.method public stopNow()V
    .locals 2
    .annotation runtime Lcom/hiby/music/sdk/util/statemachine/Transitions;
        value = {
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Preparing"
                to = "Stop"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Playing"
                to = "Stop"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Pause"
                to = "Stop"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Stop"
                to = "Stop"
            .end subannotation,
            .subannotation Lcom/hiby/music/sdk/util/statemachine/Transition;
                from = "Error"
                to = "Stop"
            .end subannotation
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->clearEvents()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 11
    .line 12
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->STOP:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$3002(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;)Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->native_stop()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->releaseWakeLock()V

    .line 27
    .line 28
    .line 29
    return-void
.end method
