.class Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;
.super Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScanInfoUpdate(Lcom/hiby/music/smartlink/source/ScanInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 7

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$2;->$SwitchMap$com$hiby$music$smartlink$client$SmartLinkUI:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p2, v0, :cond_8

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p2, v0, :cond_6

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq p2, v1, :cond_4

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    if-eq p2, v1, :cond_0

    .line 20
    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/ScanInfo;->getIsFinish()Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz p2, :cond_1

    .line 29
    .line 30
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 31
    .line 32
    sget-object v2, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCAN_DONE:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 33
    .line 34
    invoke-static {p2, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$202(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 35
    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 38
    .line 39
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$600(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    if-nez p2, :cond_3

    .line 44
    .line 45
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    new-instance v2, Lcom/auraudio/music/smartplayer/event/ScanEvent;

    .line 50
    .line 51
    invoke-direct {v2, v0, v1}, Lcom/auraudio/music/smartplayer/event/ScanEvent;-><init>(II)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, v2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 59
    .line 60
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$200(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCANNING:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 65
    .line 66
    if-eq p2, v0, :cond_2

    .line 67
    .line 68
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 69
    .line 70
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$200(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    sget-object v2, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCAN_STOPING:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 75
    .line 76
    if-eq p2, v2, :cond_2

    .line 77
    .line 78
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    new-instance v2, Lcom/auraudio/music/smartplayer/event/ScanEvent;

    .line 83
    .line 84
    invoke-direct {v2, v1, v1}, Lcom/auraudio/music/smartplayer/event/ScanEvent;-><init>(II)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, v2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 91
    .line 92
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$202(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 93
    .line 94
    .line 95
    :cond_3
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 96
    .line 97
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$600(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    if-eqz p2, :cond_b

    .line 102
    .line 103
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 104
    .line 105
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$600(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/ScanInfo;->getShowName()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/ScanInfo;->getScanCount()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->isScan()Z

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    const/4 v5, 0x0

    .line 124
    const/4 v6, 0x0

    .line 125
    const/4 v4, 0x0

    .line 126
    invoke-interface/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;->onScanState(Ljava/lang/String;IZZII)V

    .line 127
    .line 128
    .line 129
    goto/16 :goto_1

    .line 130
    .line 131
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 132
    .line 133
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    if-eqz p2, :cond_b

    .line 138
    .line 139
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/ScanInfo;->getStopResult()Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-eqz p1, :cond_5

    .line 144
    .line 145
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 146
    .line 147
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;->onCancelComplete()V

    .line 152
    .line 153
    .line 154
    goto/16 :goto_1

    .line 155
    .line 156
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 157
    .line 158
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;->onCancelFail()V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_1

    .line 166
    .line 167
    :cond_6
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 168
    .line 169
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    if-eqz p2, :cond_b

    .line 174
    .line 175
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/ScanInfo;->getStartResult()Z

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    if-eqz p1, :cond_7

    .line 180
    .line 181
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 182
    .line 183
    sget-object p2, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCANNING:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 184
    .line 185
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$202(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 186
    .line 187
    .line 188
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnPauseAll()V

    .line 193
    .line 194
    .line 195
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnClearAll()V

    .line 196
    .line 197
    .line 198
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 199
    .line 200
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;->onStartReady()V

    .line 205
    .line 206
    .line 207
    goto :goto_1

    .line 208
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 209
    .line 210
    sget-object p2, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCAN_DONE:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 211
    .line 212
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$202(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 213
    .line 214
    .line 215
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 216
    .line 217
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;->onStartFail()V

    .line 222
    .line 223
    .line 224
    goto :goto_1

    .line 225
    :cond_8
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 226
    .line 227
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$700(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)V

    .line 228
    .line 229
    .line 230
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 231
    .line 232
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$300(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 233
    .line 234
    .line 235
    move-result-object p2

    .line 236
    if-eqz p2, :cond_b

    .line 237
    .line 238
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 239
    .line 240
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$800(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    if-nez p2, :cond_9

    .line 245
    .line 246
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 247
    .line 248
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 249
    .line 250
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/ScanInfo;->getDirectory()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$802(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 258
    .line 259
    .line 260
    :cond_9
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/ScanInfo;->getIsReady()Z

    .line 261
    .line 262
    .line 263
    move-result p1

    .line 264
    if-eqz p1, :cond_a

    .line 265
    .line 266
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 267
    .line 268
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$300(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;->onEnable()V

    .line 273
    .line 274
    .line 275
    goto :goto_1

    .line 276
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 277
    .line 278
    sget-object p2, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCAN_DONE:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 279
    .line 280
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$202(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 281
    .line 282
    .line 283
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 284
    .line 285
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$300(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;->onDisable()V

    .line 290
    .line 291
    .line 292
    :cond_b
    :goto_1
    return-void
.end method
