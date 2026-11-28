.class public final Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_RemoveClientMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_RemoveClientMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_RemovePlayerMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_RemovePlayerMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SetArtworkMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SetArtworkMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SetConnectionStateMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SetConnectionStateMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SetHiliteModeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SetHiliteModeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SetNowPlayingClientMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SetNowPlayingClientMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SetNowPlayingPlayerMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SetNowPlayingPlayerMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SetReadyStateMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SetReadyStateMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SetStateMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SetStateMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_UpdateClientMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_UpdateClientMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_UpdateContentItemArtworkMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_UpdateContentItemArtworkMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_UpdateContentItemMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_UpdateContentItemMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_UpdatePlayerMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_UpdatePlayerMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_WakeDeviceMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_WakeDeviceMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    const-string v0, "\n\u0017MRSetStateMessage.proto\u001a\u0016MRNowPlayingInfo.proto\u001a\u0019MRSupportedCommands.proto\u001a\u0015MRPlaybackQueue.proto\u001a\u0013MRContentItem.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"\u00d1\u0003\n\u0017SetStateMessageProtobuf\u0012/\n\u000enowPlayingInfo\u0018\u0001 \u0001(\u000b2\u0017.NowPlayingInfoProtobuf\u00125\n\u0011supportedCommands\u0018\u0002 \u0001(\u000b2\u001a.SupportedCommandsProtobuf\u0012-\n\rplaybackQueue\u0018\u0003 \u0001(\u000b2\u0016.PlaybackQueueProtobuf\u0012\u0011\n\tdisplayID\u0018\u0004 \u0001(\t\u0012\u0013\n\u000bdisplayName\u0018\u0005 \u0001(\t\u0012-\n\rplaybackState\u0018\u0006 \u0001(\u000e2\u0016.PlaybackStateProtobuf\u0012E\n\u0019playbackQueueCapabilities\u0018\u0008 \u0001(\u000b2\".PlaybackQueueCapabilitiesProtobuf\u00121\n\nplayerPath\u0018\t \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u0012.\n\u0007request\u0018\n \u0001(\u000b2\u001d.PlaybackQueueRequestProtobuf\u0012\u001e\n\u0016playbackStateTimestamp\u0018\u000b \u0001(\u0001\"-\n\u0019SetArtworkMessageProtobuf\u0012\u0010\n\u0008jpegData\u0018\u0001 \u0001(\u000c\"\u001e\n\u001cSetReadyStateMessageProtobuf\"L\n!SetConnectionStateMessageProtobuf\u0012\'\n\u0005state\u0018\u0001 \u0001(\u000e2\u0018.ConnectionStateProtobuf\"2\n\u001cSetHiliteModeMessageProtobuf\u0012\u0012\n\nhiliteMode\u0018\u0001 \u0001(\u0008\"\u001b\n\u0019WakeDeviceMessageProtobuf\"O\n\"SetNowPlayingClientMessageProtobuf\u0012)\n\u0006client\u0018\u0001 \u0001(\u000b2\u0019.NowPlayingClientProtobuf\"W\n\"SetNowPlayingPlayerMessageProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\"H\n\u001bRemoveClientMessageProtobuf\u0012)\n\u0006client\u0018\u0001 \u0001(\u000b2\u0019.NowPlayingClientProtobuf\"P\n\u001bRemovePlayerMessageProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\"H\n\u001bUpdateClientMessageProtobuf\u0012)\n\u0006client\u0018\u0001 \u0001(\u000b2\u0019.NowPlayingClientProtobuf\"P\n\u001bUpdatePlayerMessageProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\"\u0081\u0001\n UpdateContentItemMessageProtobuf\u0012*\n\u000ccontentItems\u0018\u0001 \u0003(\u000b2\u0014.ContentItemProtobuf\u00121\n\nplayerPath\u0018\u0002 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\"\u0088\u0001\n\'UpdateContentItemArtworkMessageProtobuf\u0012*\n\u000ccontentItems\u0018\u0001 \u0003(\u000b2\u0014.ContentItemProtobuf\u00121\n\nplayerPath\u0018\u0002 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf*\u00ec\u0001\n\u0015PlaybackStateProtobuf\u0012!\n\u001dPlaybackStateProtobuf_Unknown\u0010\u0000\u0012!\n\u001dPlaybackStateProtobuf_Playing\u0010\u0001\u0012 \n\u001cPlaybackStateProtobuf_Paused\u0010\u0002\u0012!\n\u001dPlaybackStateProtobuf_Stopped\u0010\u0003\u0012%\n!PlaybackStateProtobuf_Interrupted\u0010\u0004\u0012!\n\u001dPlaybackStateProtobuf_Seeking\u0010\u0005*\u00b4\u0001\n\u0017ConnectionStateProtobuf\u0012 \n\u001cConnectionStateProtobuf_None\u0010\u0000\u0012&\n\"ConnectionStateProtobuf_Connecting\u0010\u0001\u0012%\n!ConnectionStateProtobuf_Connected\u0010\u0002\u0012(\n$ConnectionStateProtobuf_Disconnected\u0010\u0003BJ\n.com.apple.android.music.remoteclient.generatedB\u0016MRSetStateMessageProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSupportedCommandsProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    filled-new-array {v1, v2, v3, v4, v5}, [Lcom/google/protobuf/q$h;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0, v1}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 36
    .line 37
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 51
    .line 52
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetStateMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 53
    .line 54
    new-instance v2, Lcom/google/protobuf/I$f;

    .line 55
    .line 56
    const-string v11, "Request"

    .line 57
    .line 58
    const-string v12, "PlaybackStateTimestamp"

    .line 59
    .line 60
    const-string v3, "NowPlayingInfo"

    .line 61
    .line 62
    const-string v4, "SupportedCommands"

    .line 63
    .line 64
    const-string v5, "PlaybackQueue"

    .line 65
    .line 66
    const-string v6, "DisplayID"

    .line 67
    .line 68
    const-string v7, "DisplayName"

    .line 69
    .line 70
    const-string v8, "PlaybackState"

    .line 71
    .line 72
    const-string v9, "PlaybackQueueCapabilities"

    .line 73
    .line 74
    const-string v10, "PlayerPath"

    .line 75
    .line 76
    filled-new-array/range {v3 .. v12}, [Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-direct {v2, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v2, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetStateMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 84
    .line 85
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const/4 v2, 0x1

    .line 94
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 99
    .line 100
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetArtworkMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 101
    .line 102
    new-instance v2, Lcom/google/protobuf/I$f;

    .line 103
    .line 104
    const-string v3, "JpegData"

    .line 105
    .line 106
    filled-new-array {v3}, [Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-direct {v2, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    sput-object v2, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetArtworkMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 114
    .line 115
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    const/4 v2, 0x2

    .line 124
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 129
    .line 130
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetReadyStateMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 131
    .line 132
    new-instance v2, Lcom/google/protobuf/I$f;

    .line 133
    .line 134
    new-array v3, v1, [Ljava/lang/String;

    .line 135
    .line 136
    invoke-direct {v2, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    sput-object v2, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetReadyStateMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 140
    .line 141
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    const/4 v2, 0x3

    .line 150
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 155
    .line 156
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetConnectionStateMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 157
    .line 158
    new-instance v2, Lcom/google/protobuf/I$f;

    .line 159
    .line 160
    const-string v3, "State"

    .line 161
    .line 162
    filled-new-array {v3}, [Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    invoke-direct {v2, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    sput-object v2, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetConnectionStateMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 170
    .line 171
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    const/4 v2, 0x4

    .line 180
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 185
    .line 186
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetHiliteModeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 187
    .line 188
    new-instance v2, Lcom/google/protobuf/I$f;

    .line 189
    .line 190
    const-string v3, "HiliteMode"

    .line 191
    .line 192
    filled-new-array {v3}, [Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    invoke-direct {v2, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    sput-object v2, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetHiliteModeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 200
    .line 201
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    const/4 v2, 0x5

    .line 210
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 215
    .line 216
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_WakeDeviceMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 217
    .line 218
    new-instance v2, Lcom/google/protobuf/I$f;

    .line 219
    .line 220
    new-array v1, v1, [Ljava/lang/String;

    .line 221
    .line 222
    invoke-direct {v2, v0, v1}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    sput-object v2, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_WakeDeviceMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 226
    .line 227
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    const/4 v1, 0x6

    .line 236
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 241
    .line 242
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetNowPlayingClientMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 243
    .line 244
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 245
    .line 246
    const-string v2, "Client"

    .line 247
    .line 248
    filled-new-array {v2}, [Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    invoke-direct {v1, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetNowPlayingClientMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 256
    .line 257
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    const/4 v1, 0x7

    .line 266
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 271
    .line 272
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetNowPlayingPlayerMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 273
    .line 274
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 275
    .line 276
    const-string v3, "PlayerPath"

    .line 277
    .line 278
    filled-new-array {v3}, [Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    invoke-direct {v1, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetNowPlayingPlayerMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 286
    .line 287
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    const/16 v1, 0x8

    .line 296
    .line 297
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 302
    .line 303
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_RemoveClientMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 304
    .line 305
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 306
    .line 307
    filled-new-array {v2}, [Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    invoke-direct {v1, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_RemoveClientMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 315
    .line 316
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    const/16 v1, 0x9

    .line 325
    .line 326
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 331
    .line 332
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_RemovePlayerMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 333
    .line 334
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 335
    .line 336
    filled-new-array {v3}, [Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    invoke-direct {v1, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_RemovePlayerMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 344
    .line 345
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    const/16 v1, 0xa

    .line 354
    .line 355
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 360
    .line 361
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_UpdateClientMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 362
    .line 363
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 364
    .line 365
    filled-new-array {v2}, [Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_UpdateClientMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 373
    .line 374
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    const/16 v1, 0xb

    .line 383
    .line 384
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 389
    .line 390
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_UpdatePlayerMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 391
    .line 392
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 393
    .line 394
    filled-new-array {v3}, [Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v2

    .line 398
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_UpdatePlayerMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 402
    .line 403
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    const/16 v1, 0xc

    .line 412
    .line 413
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 418
    .line 419
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_UpdateContentItemMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 420
    .line 421
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 422
    .line 423
    const-string v2, "ContentItems"

    .line 424
    .line 425
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    invoke-direct {v1, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_UpdateContentItemMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 433
    .line 434
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 439
    .line 440
    .line 441
    move-result-object v0

    .line 442
    const/16 v1, 0xd

    .line 443
    .line 444
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 449
    .line 450
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_UpdateContentItemArtworkMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 451
    .line 452
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 453
    .line 454
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v2

    .line 458
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_UpdateContentItemArtworkMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 462
    .line 463
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 464
    .line 465
    .line 466
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSupportedCommandsProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 467
    .line 468
    .line 469
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 470
    .line 471
    .line 472
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 473
    .line 474
    .line 475
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 476
    .line 477
    .line 478
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getDescriptor()Lcom/google/protobuf/q$h;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
