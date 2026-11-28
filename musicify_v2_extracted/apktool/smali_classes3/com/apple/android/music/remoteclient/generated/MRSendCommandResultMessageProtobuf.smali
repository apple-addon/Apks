.class public final Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_SendCommandResultHandlerDialogActionProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SendCommandResultHandlerDialogActionProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SendCommandResultHandlerDialogProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SendCommandResultHandlerDialogProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SendCommandResultMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SendCommandResultMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SendCommandResultProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SendCommandResultProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SendCommandResultStatusProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SendCommandResultStatusProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const-string v0, "\n MRSendCommandResultMessage.proto\u001a\u001cMRNowPlayingPlayerPath.proto\u001a\u001aMRSendCommandMessage.proto\u001a\rMRError.proto\"\u00c7\u000c\n SendCommandResultMessageProtobuf\u0012>\n\tsendError\u0018\u0001 \u0001(\u000e2+.SendCommandResultMessageProtobuf.SendError\u0012S\n\u0013handlerReturnStatus\u0018\u0002 \u0003(\u000e26.SendCommandResultMessageProtobuf.CommandHandlerStatus\u0012\u001f\n\u0017handlerReturnStatusData\u0018\u0003 \u0003(\u000c\u0012\u0011\n\tcommandID\u0018\u0004 \u0001(\t\u00121\n\nplayerPath\u0018\u0005 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u00121\n\rcommandResult\u0018\u0006 \u0001(\u000b2\u001a.SendCommandResultProtobuf\"\u00de\u0002\n\tSendError\u0012\u0012\n\u000eSendError_None\u0010\u0000\u0012!\n\u001dSendError_ApplicationNotFound\u0010\u0001\u0012\u001e\n\u001aSendError_ConnectionFailed\u0010\u0002\u0012\u0015\n\u0011SendError_Ignored\u0010\u0003\u0012\'\n#SendError_CouldNotLaunchApplication\u0010\u0004\u0012\u0016\n\u0012SendError_TimedOut\u0010\u0005\u0012 \n\u001cSendError_OriginDoesNotExist\u0010\u0006\u0012\u001c\n\u0018SendError_InvalidOptions\u0010\u0007\u0012\u001f\n\u001bSendError_NoCommandHandlers\u0010\u0008\u0012%\n!SendError_ApplicationNotInstalled\u0010\t\u0012\u001a\n\u0016SendError_NotSupported\u0010\n\"\u0092\u0007\n\u0014CommandHandlerStatus\u0012 \n\u001cCommandHandlerStatus_Success\u0010\u0000\u0012&\n\"CommandHandlerStatus_NoSuchContent\u0010\u0001\u0012&\n\"CommandHandlerStatus_CommandFailed\u0010\u0002\u00123\n/CommandHandlerStatus_NoActionableNowPlayingItem\u0010\n\u0012\'\n#CommandHandlerStatus_DeviceNotFound\u0010\u0014\u0012$\n CommandHandlerStatus_UIKitLegacy\u0010\u0003\u0012)\n%CommandHandlerStatus_SkipAdProhibited\u0010d\u0012+\n\'CommandHandlerStatus_QueueIsUserCurated\u0010e\u00121\n-CommandHandlerStatus_UserModifiedQueueDisable\u0010f\u0012H\nDCommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem\u0010g\u0012;\n7CommandHandlerStatus_SubscriptionRequiredForSharedQueue\u0010h\u00126\n2CommandHandlerStatus_InsertionPositionNotSpecified\u0010i\u00121\n-CommandHandlerStatus_InvalidInsertionPosition\u0010j\u00125\n1CommandHandlerStatus_RequestParametersOutOfBounds\u0010k\u0012)\n%CommandHandlerStatus_SkipLimitReached\u0010l\u0012@\n<CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems\u0010m\u0012/\n*CommandHandlerStatus_AuthenticationFailure\u0010\u0091\u0003\u00122\n-CommandHandlerStatus_MediaServicesUnavailable\u0010\u00f5\u0003\"\u00e0\u0001\n\u0019SendCommandResultProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u0012>\n\tsendError\u0018\u0002 \u0001(\u000e2+.SendCommandResultMessageProtobuf.SendError\u00122\n\u0008statuses\u0018\u0003 \u0003(\u000b2 .SendCommandResultStatusProtobuf\u0012\u001c\n\u0014sendErrorDescription\u0018\u0004 \u0001(\t\"\u00da\u0003\n\u001fSendCommandResultStatusProtobuf\u0012J\n\nstatusCode\u0018\u0001 \u0001(\u000e26.SendCommandResultMessageProtobuf.CommandHandlerStatus\u0012D\n\u0004type\u0018\u0002 \u0001(\u000e26.SendCommandResultStatusProtobuf.SendCommandResultType\u00127\n\u0006dialog\u0018\u0003 \u0001(\u000b2\'.SendCommandResultHandlerDialogProtobuf\u0012\u001d\n\u0005error\u0018\u0004 \u0001(\u000b2\u000e.ErrorProtobuf\u0012\u0012\n\ncustomData\u0018\u0005 \u0001(\u000c\u0012\u0016\n\u000ecustomDataType\u0018\u0006 \u0001(\t\"\u00a0\u0001\n\u0015SendCommandResultType\u0012!\n\u001dSendCommandResultType_Unknown\u0010\u0000\u0012 \n\u001cSendCommandResultType_Dialog\u0010\u0001\u0012\u001f\n\u001bSendCommandResultType_Error\u0010\u0002\u0012!\n\u001cSendCommandResultType_Custom\u0010\u00e7\u0007\"\u00a1\u0003\n,SendCommandResultHandlerDialogActionProtobuf\u0012d\n\u0004type\u0018\u0001 \u0002(\u000e2V.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType\u0012\r\n\u0005title\u0018\u0002 \u0002(\t\u0012*\n\u0005event\u0018\u0003 \u0001(\u000b2\u001b.SendCommandMessageProtobuf\"\u00cf\u0001\n(SendCommandResultHandlerDialogActionType\u00124\n0SendCommandResultHandlerDialogActionType_Default\u0010\u0000\u00123\n/SendCommandResultHandlerDialogActionType_Cancel\u0010\u0001\u00128\n4SendCommandResultHandlerDialogActionType_Destructive\u0010\u0002\"\u009a\u0001\n&SendCommandResultHandlerDialogProtobuf\u0012>\n\u0007actions\u0018\u0001 \u0003(\u000b2-.SendCommandResultHandlerDialogActionProtobuf\u0012\u0016\n\u000elocalizedTitle\u0018\u0002 \u0001(\t\u0012\u0018\n\u0010localizedMessage\u0018\u0003 \u0001(\tBV\n.com.apple.android.music.remoteclient.generatedB\"MRSendCommandResultMessageProtobufP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRErrorProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    filled-new-array {v1, v2, v3}, [Lcom/google/protobuf/q$h;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->descriptor:Lcom/google/protobuf/q$h;

    .line 28
    .line 29
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 43
    .line 44
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 45
    .line 46
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 47
    .line 48
    const-string v6, "PlayerPath"

    .line 49
    .line 50
    const-string v7, "CommandResult"

    .line 51
    .line 52
    const-string v2, "SendError"

    .line 53
    .line 54
    const-string v3, "HandlerReturnStatus"

    .line 55
    .line 56
    const-string v4, "HandlerReturnStatusData"

    .line 57
    .line 58
    const-string v5, "CommandID"

    .line 59
    .line 60
    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 68
    .line 69
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const/4 v1, 0x1

    .line 78
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 83
    .line 84
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 85
    .line 86
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 87
    .line 88
    const-string v2, "Statuses"

    .line 89
    .line 90
    const-string v3, "SendErrorDescription"

    .line 91
    .line 92
    const-string v4, "PlayerPath"

    .line 93
    .line 94
    const-string v5, "SendError"

    .line 95
    .line 96
    filled-new-array {v4, v5, v2, v3}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 104
    .line 105
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const/4 v1, 0x2

    .line 114
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 119
    .line 120
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultStatusProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 121
    .line 122
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 123
    .line 124
    const-string v6, "CustomData"

    .line 125
    .line 126
    const-string v7, "CustomDataType"

    .line 127
    .line 128
    const-string v2, "StatusCode"

    .line 129
    .line 130
    const-string v3, "Type"

    .line 131
    .line 132
    const-string v4, "Dialog"

    .line 133
    .line 134
    const-string v5, "Error"

    .line 135
    .line 136
    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultStatusProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 144
    .line 145
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    const/4 v1, 0x3

    .line 154
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 159
    .line 160
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultHandlerDialogActionProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 161
    .line 162
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 163
    .line 164
    const-string v2, "Title"

    .line 165
    .line 166
    const-string v3, "Event"

    .line 167
    .line 168
    const-string v4, "Type"

    .line 169
    .line 170
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultHandlerDialogActionProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 178
    .line 179
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    const/4 v1, 0x4

    .line 188
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 193
    .line 194
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultHandlerDialogProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 195
    .line 196
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 197
    .line 198
    const-string v2, "LocalizedTitle"

    .line 199
    .line 200
    const-string v3, "LocalizedMessage"

    .line 201
    .line 202
    const-string v4, "Actions"

    .line 203
    .line 204
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultHandlerDialogProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 212
    .line 213
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 214
    .line 215
    .line 216
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 217
    .line 218
    .line 219
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRErrorProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 220
    .line 221
    .line 222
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
