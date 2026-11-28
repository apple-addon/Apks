.class public final Lcom/apple/android/music/remoteclient/generated/MRMediaRemoteMessageProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_MediaRemoteMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_MediaRemoteMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 26

    .line 1
    const-string v0, "\n\u001aMRMediaRemoteMessage.proto\u001a\"MRClientUpdatesConfiguration.proto\u001a\u0019MRDeviceInfoMessage.proto\u001a\rMRError.proto\u001a\u001aMRSendCommandMessage.proto\u001a MRSendCommandResultMessage.proto\u001a%MRPlayerClientPropertiesMessage.proto\u001a%MROriginClientPropertiesMessage.proto\u001a\u0015MRVolumeMessage.proto\u001a\u0017MRSetStateMessage.proto\u001a\u001bMRNotificationMessage.proto\u001a\u0015MRPlaybackQueue.proto\u001a\u0017MRGetStateMessage.proto\u001a MRPlaybackQueueParticipant.proto\"\u008f\n\n\u001aMediaRemoteMessageProtobuf\u0012%\n\u0004type\u0018\u0001 \u0001(\u000e2\u0017.MediaRemoteMessageType\u0012\u0017\n\u000freplyIdentifier\u0018\u0002 \u0001(\t\u0012\u001b\n\u0013authenticationToken\u0018\u0003 \u0001(\t\u0012\u0011\n\terrorCode\u0018\u0004 \u0001(\r\u0012\u0011\n\ttimestamp\u0018\u0005 \u0001(\u0004\u0012\u0018\n\u0010uniqueIdentifier\u0018U \u0001(\t\u00127\n\u0012sendCommandMessage\u0018\u0006 \u0001(\u000b2\u001b.SendCommandMessageProtobuf\u0012C\n\u0018sendCommandResultMessage\u0018\u0007 \u0001(\u000b2!.SendCommandResultMessageProtobuf\u00121\n\u000fsetStateMessage\u0018\t \u0001(\u000b2\u0018.SetStateMessageProtobuf\u00129\n\u0013notificationMessage\u0018\u0010 \u0001(\u000b2\u001c.NotificationMessageProtobuf\u0012F\n&contentItemsChangedNotificationMessage\u0018\u0011 \u0001(\u000b2\u0016.PlaybackQueueProtobuf\u00125\n\u0011deviceInfoMessage\u0018\u0014 \u0001(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012G\n\u001aclientUpdatesConfigMessage\u0018\u0015 \u0001(\u000b2#.ClientUpdatesConfigurationProtobuf\u0012;\n\u0014playbackQueueRequest\u0018% \u0001(\u000b2\u001d.PlaybackQueueRequestProtobuf\u0012;\n\u000fconnectionState\u0018* \u0001(\u000b2\".SetConnectionStateMessageProtobuf\u00123\n\u0010getVolumeMessage\u00185 \u0001(\u000b2\u0019.GetVolumeMessageProtobuf\u0012?\n\u0016getVolumeResultMessage\u00186 \u0001(\u000b2\u001f.GetVolumeResultMessageProtobuf\u00123\n\u0010setVolumeMessage\u00187 \u0001(\u000b2\u0019.SetVolumeMessageProtobuf\u0012?\n\u0016volumeDidChangeMessage\u00188 \u0001(\u000b2\u001f.VolumeDidChangeMessageProtobuf\u0012C\n\u0018updateContentItemMessage\u0018< \u0001(\u000b2!.UpdateContentItemMessageProtobuf\u0012D\n\"setDefaultSupportedCommandsMessage\u0018K \u0001(\u000b2\u0018.SetStateMessageProtobuf\u00121\n\u000fgetStateMessage\u0018\u0008 \u0001(\u000b2\u0018.GetStateMessageProtobuf\u0012\u001d\n\u0005error\u0018] \u0001(\u000b2\u000e.ErrorProtobuf\u0012]\n%playerClientParticipantsUpdateMessage\u0018g \u0001(\u000b2..PlayerClientParticipantsUpdateMessageProtobuf*\u00aa$\n\u0016MediaRemoteMessageType\u0012\"\n\u001eMediaRemoteMessageType_Unknown\u0010\u0000\u0012&\n\"MediaRemoteMessageType_SendCommand\u0010\u0001\u0012,\n(MediaRemoteMessageType_SendCommandResult\u0010\u0002\u0012#\n\u001fMediaRemoteMessageType_GetState\u0010\u0003\u0012#\n\u001fMediaRemoteMessageType_SetState\u0010\u0004\u0012%\n!MediaRemoteMessageType_SetArtwork\u0010\u0005\u0012,\n(MediaRemoteMessageType_RegisterHIDDevice\u0010\u0006\u00122\n.MediaRemoteMessageType_RegisterHIDDeviceResult\u0010\u0007\u0012\'\n#MediaRemoteMessageType_SendHIDEvent\u0010\u0008\u0012(\n$MediaRemoteMessageType_SendHIDReport\u0010\t\u00120\n,MediaRemoteMessageType_SendVirtualTouchEvent\u0010\n\u0012\'\n#MediaRemoteMessageType_Notification\u0010\u000b\u0012%\n!MediaRemoteMessageType_DeviceInfo\u0010\u000f\u00125\n1MediaRemoteMessageType_ClientUpdatesConfiguration\u0010\u0010\u0012C\n?MediaRemoteMessageType_LegacyVolumeControlCapabilitiesDidChange\u0010\u0011\u0012)\n%MediaRemoteMessageType_GameController\u0010\u0012\u00121\n-MediaRemoteMessageType_RegisterGameController\u0010\u0013\u00129\n5MediaRemoteMessageType_RegisterGameControllerResponse\u0010\u0014\u00123\n/MediaRemoteMessageType_UnregisterGameController\u0010\u0015\u0012:\n6MediaRemoteMessageType_RegisterForGameControllerEvents\u0010\u0016\u0012#\n\u001fMediaRemoteMessageType_Keyboard\u0010\u0017\u0012-\n)MediaRemoteMessageType_GetKeyboardSession\u0010\u0018\u0012$\n MediaRemoteMessageType_TextInput\u0010\u0019\u0012/\n+MediaRemoteMessageType_GetVoiceInputDevices\u0010\u001a\u00127\n3MediaRemoteMessageType_GetVoiceInputDevicesResponse\u0010\u001b\u00123\n/MediaRemoteMessageType_RegisterVoiceInputDevice\u0010\u001c\u0012;\n7MediaRemoteMessageType_RegisterVoiceInputDeviceResponse\u0010\u001d\u00126\n2MediaRemoteMessageType_SetVoiceInputRecordingState\u0010\u001e\u0012)\n%MediaRemoteMessageType_SendVoiceInput\u0010\u001f\u0012/\n+MediaRemoteMessageType_PlaybackQueueRequest\u0010 \u0012&\n\"MediaRemoteMessageType_Transaction\u0010!\u0012(\n$MediaRemoteMessageType_CryptoPairing\u0010\"\u00123\n/MediaRemoteMessageType_GameControllerProperties\u0010#\u0012(\n$MediaRemoteMessageType_SetReadyState\u0010$\u0012+\n\'MediaRemoteMessageType_DeviceInfoUpdate\u0010%\u0012-\n)MediaRemoteMessageType_SetConnectionState\u0010&\u0012*\n&MediaRemoteMessageType_SendButtonEvent\u0010\'\u0012(\n$MediaRemoteMessageType_SetHiliteMode\u0010(\u0012%\n!MediaRemoteMessageType_WakeDevice\u0010)\u0012\"\n\u001eMediaRemoteMessageType_Generic\u0010*\u00126\n2MediaRemoteMessageType_SendPackedVirtualTouchEvent\u0010+\u00121\n-MediaRemoteMessageType_SendLyricsEventMessage\u0010,\u0012.\n*MediaRemoteMessageType_SetNowPlayingClient\u0010.\u0012.\n*MediaRemoteMessageType_SetNowPlayingPlayer\u0010/\u00125\n1MediaRemoteMessageType_ModifyOutputContextRequest\u00100\u0012$\n MediaRemoteMessageType_GetVolume\u00101\u0012*\n&MediaRemoteMessageType_GetVolumeResult\u00102\u0012$\n MediaRemoteMessageType_SetVolume\u00103\u0012*\n&MediaRemoteMessageType_VolumeDidChange\u00104\u0012\'\n#MediaRemoteMessageType_RemoveClient\u00105\u0012\'\n#MediaRemoteMessageType_RemovePlayer\u00106\u0012\'\n#MediaRemoteMessageType_UpdateClient\u00107\u0012-\n)MediaRemoteMessageType_UpdateContentItems\u00108\u00123\n/MediaRemoteMessageType_UpdateContentItemArtwork\u00109\u0012\'\n#MediaRemoteMessageType_UpdatePlayer\u0010:\u00126\n2MediaRemoteMessageType_PromptForRouteAuthorization\u0010;\u0012>\n:MediaRemoteMessageType_PromptForRouteAuthorizationResponse\u0010<\u0012:\n6MediaRemoteMessageType_PresentRouteAuthorizationStatus\u0010=\u00127\n3MediaRemoteMessageType_GetVolumeControlCapabilities\u0010>\u0012=\n9MediaRemoteMessageType_GetVolumeControlCapabilitiesResult\u0010?\u0012=\n9MediaRemoteMessageType_VolumeControlCapabilitiesDidChange\u0010@\u0012.\n*MediaRemoteMessageType_UpdateOutputDevices\u0010A\u0012.\n*MediaRemoteMessageType_RemoveOutputDevices\u0010B\u0012*\n&MediaRemoteMessageType_RemoteTextInput\u0010C\u00124\n0MediaRemoteMessageType_GetRemoteTextInputSession\u0010D\u00120\n,MediaRemoteMessageType_RemoveFromParentGroup\u0010E\u00121\n-MediaRemoteMessageType_PlaybackSessionRequest\u0010F\u00122\n.MediaRemoteMessageType_PlaybackSessionResponse\u0010G\u00126\n2MediaRemoteMessageType_SetDefaultSupportedCommands\u0010H\u00128\n4MediaRemoteMessageType_PlaybackSessionMigrateRequest\u0010I\u00129\n5MediaRemoteMessageType_PlaybackSessionMigrateResponse\u0010J\u00126\n2MediaRemoteMessageType_PlaybackSessionMigrateBegin\u0010K\u00124\n0MediaRemoteMessageType_PlaybackSessionMigrateEnd\u0010L\u00125\n1MediaRemoteMessageType_UpdateActiveSystemEndpoint\u0010M\u0012+\n\'MediaRemoteMessageType_SetDiscoveryMode\u0010e\u0012*\n&MediaRemoteMessageType_UpdateEndpoints\u0010f\u0012*\n&MediaRemoteMessageType_RemoveEndpoints\u0010g\u00124\n0MediaRemoteMessageType_SetPlayerClientProperties\u0010h\u00124\n0MediaRemoteMessageType_SetOriginClientProperties\u0010i\u0012$\n MediaRemoteMessageType_AudioFade\u0010j\u0012,\n(MediaRemoteMessageType_AudioFadeResponse\u0010k\u00123\n/MediaRemoteMessageType_DiscoveryUpdateEndpoints\u0010l\u00127\n3MediaRemoteMessageType_DiscoveryUpdateOutputDevices\u0010m\u0012+\n\'MediaRemoteMessageType_SetListeningMode\u0010n\u0012.\n*MediaRemoteMessageType_ConfigureConnection\u0010x\u00127\n3MediaRemoteMessageType_CreatedHostedEndpointRequest\u0010y\u00128\n4MediaRemoteMessageType_CreatedHostedEndpointResponse\u0010z\u0012\'\n#MediaRemoteMessageType_AdjustVolume\u0010}\u0012)\n%MediaRemoteMessageType_GetVolumeMuted\u0010~\u0012/\n+MediaRemoteMessageType_GetVolumeMutedResult\u0010\u007f\u0012*\n%MediaRemoteMessageType_SetVolumeMuted\u0010\u0080\u0001\u00120\n+MediaRemoteMessageType_VolumeMutedDidChange\u0010\u0081\u0001\u0012;\n6MediaRemoteMessageType_SetConversationDetectionEnabled\u0010\u0082\u0001\u0012:\n5MediaRemoteMessageType_PlayerClientParticipantsUpdate\u0010\u0083\u0001\u0012+\n&MediaRemoteMessageType_LastMessageType\u0010\u0084\u0001BM\n.com.apple.android.music.remoteclient.generatedB\u0019MRMediaRemoteMessageProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRClientUpdatesConfigurationProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlayerClientPropertiesMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MROriginClientPropertiesMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNotificationMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 44
    .line 45
    .line 46
    move-result-object v10

    .line 47
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 48
    .line 49
    .line 50
    move-result-object v11

    .line 51
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRGetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 52
    .line 53
    .line 54
    move-result-object v12

    .line 55
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 56
    .line 57
    .line 58
    move-result-object v13

    .line 59
    filled-new-array/range {v1 .. v13}, [Lcom/google/protobuf/q$h;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v0, v1}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRMediaRemoteMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 68
    .line 69
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRMediaRemoteMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    const/4 v1, 0x0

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRMediaRemoteMessageProto;->internal_static_MediaRemoteMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 85
    .line 86
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 87
    .line 88
    const-string v24, "Error"

    .line 89
    .line 90
    const-string v25, "PlayerClientParticipantsUpdateMessage"

    .line 91
    .line 92
    const-string v2, "Type"

    .line 93
    .line 94
    const-string v3, "ReplyIdentifier"

    .line 95
    .line 96
    const-string v4, "AuthenticationToken"

    .line 97
    .line 98
    const-string v5, "ErrorCode"

    .line 99
    .line 100
    const-string v6, "Timestamp"

    .line 101
    .line 102
    const-string v7, "UniqueIdentifier"

    .line 103
    .line 104
    const-string v8, "SendCommandMessage"

    .line 105
    .line 106
    const-string v9, "SendCommandResultMessage"

    .line 107
    .line 108
    const-string v10, "SetStateMessage"

    .line 109
    .line 110
    const-string v11, "NotificationMessage"

    .line 111
    .line 112
    const-string v12, "ContentItemsChangedNotificationMessage"

    .line 113
    .line 114
    const-string v13, "DeviceInfoMessage"

    .line 115
    .line 116
    const-string v14, "ClientUpdatesConfigMessage"

    .line 117
    .line 118
    const-string v15, "PlaybackQueueRequest"

    .line 119
    .line 120
    const-string v16, "ConnectionState"

    .line 121
    .line 122
    const-string v17, "GetVolumeMessage"

    .line 123
    .line 124
    const-string v18, "GetVolumeResultMessage"

    .line 125
    .line 126
    const-string v19, "SetVolumeMessage"

    .line 127
    .line 128
    const-string v20, "VolumeDidChangeMessage"

    .line 129
    .line 130
    const-string v21, "UpdateContentItemMessage"

    .line 131
    .line 132
    const-string v22, "SetDefaultSupportedCommandsMessage"

    .line 133
    .line 134
    const-string v23, "GetStateMessage"

    .line 135
    .line 136
    filled-new-array/range {v2 .. v25}, [Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRMediaRemoteMessageProto;->internal_static_MediaRemoteMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 144
    .line 145
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRClientUpdatesConfigurationProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 146
    .line 147
    .line 148
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 149
    .line 150
    .line 151
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRErrorProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 152
    .line 153
    .line 154
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 155
    .line 156
    .line 157
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 158
    .line 159
    .line 160
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlayerClientPropertiesMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 161
    .line 162
    .line 163
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MROriginClientPropertiesMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 164
    .line 165
    .line 166
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 167
    .line 168
    .line 169
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 170
    .line 171
    .line 172
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNotificationMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 173
    .line 174
    .line 175
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 176
    .line 177
    .line 178
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRGetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 179
    .line 180
    .line 181
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 182
    .line 183
    .line 184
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRMediaRemoteMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRMediaRemoteMessageProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
