.class public final Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_CommandOptionsProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_CommandOptionsProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 82

    .line 1
    const-string v0, "\n\u0016MRCommandOptions.proto\u001a\u0012MRRepeatMode.proto\u001a\u0013MRShuffleMode.proto\u001a\u0016MRQueueEndAction.proto\u001a\u0015MRPlaybackQueue.proto\u001a\u001aMRSleepTimerStopMode.proto\"\u00a3\u0017\n\u0016CommandOptionsProtobuf\u0012\u0010\n\u0008sourceID\u0018\u0002 \u0001(\t\u0012\u0011\n\tmediaType\u0018\u0003 \u0001(\t\u0012\u001d\n\u0015externalPlayerCommand\u0018\u0004 \u0001(\u0008\u0012\u0014\n\u000cskipInterval\u0018\u0005 \u0001(\u0002\u0012\u0014\n\u000cplaybackRate\u0018\u0006 \u0001(\u0002\u0012\u000e\n\u0006rating\u0018\u0007 \u0001(\u0002\u0012\u0010\n\u0008negative\u0018\u0008 \u0001(\u0008\u0012\u0018\n\u0010playbackPosition\u0018\t \u0001(\u0001\u0012\'\n\nrepeatMode\u0018\n \u0001(\u000e2\u0013.RepeatModeProtobuf\u0012)\n\u000bshuffleMode\u0018\u000b \u0001(\u000e2\u0014.ShuffleModeProtobuf\u0012\u0011\n\tcontextID\u0018\u0013 \u0001(\t\u0012\u000f\n\u0007trackID\u0018\u000c \u0001(\u0004\u0012\u0016\n\u000eradioStationID\u0018\r \u0001(\u0003\u0012\u0018\n\u0010radioStationHash\u0018\u000e \u0001(\t\u0012\"\n\u001asystemAppPlaybackQueueData\u0018\u000f \u0001(\u000c\u0012\u001f\n\u0017destinationAppDisplayID\u0018\u0010 \u0001(\t\u00128\n\u000bsendOptions\u0018\u0011 \u0001(\u000e2#.CommandOptionsProtobuf.SendOptions\u0012/\n\'requestDefermentToPlaybackQueuePosition\u0018\u0012 \u0001(\u0008\u0012*\n\"shouldOverrideManuallyCuratedQueue\u0018\u0014 \u0001(\u0008\u0012\u0012\n\nstationURL\u0018\u0015 \u0001(\t\u0012 \n\u0018shouldBeginRadioPlayback\u0018\u0016 \u0001(\u0008\u0012&\n\u001eplaybackQueueInsertionPosition\u0018\u0017 \u0001(\u0005\u0012\u0015\n\rcontentItemID\u0018\u0018 \u0001(\t\u0012\u001b\n\u0013playbackQueueOffset\u0018\u0019 \u0001(\u0005\u0012&\n\u001eplaybackQueueDestinationOffset\u0018\u001a \u0001(\u0005\u0012\u0016\n\u000elanguageOption\u0018\u001b \u0001(\u000c\u0012\u001c\n\u0014playbackQueueContext\u0018\u001c \u0001(\u000c\u0012 \n\u0018insertAfterContentItemID\u0018\u001d \u0001(\t\u0012\u001f\n\u0017nowPlayingContentItemID\u0018\u001e \u0001(\t\u0012<\n\rreplaceIntent\u0018\u001f \u0001(\u000e2%.CommandOptionsProtobuf.ReplaceIntent\u0012\u0011\n\tcommandID\u0018  \u0001(\t\u0012\u0010\n\u0008senderID\u0018! \u0001(\t\u0012\u001e\n\u0016remoteControlInterface\u0018\" \u0001(\t\u0012\u0011\n\tbeginSeek\u0018( \u0001(\u0008\u0012\u000f\n\u0007endSeek\u0018) \u0001(\u0008\u0012\u0017\n\u000fplaybackSession\u0018* \u0001(\u000c\u0012\u0018\n\u0010userIdentityData\u0018+ \u0001(\u000c\u0012!\n\u0019insertBeforeContentItemID\u0018, \u0001(\t\u0012/\n\u000equeueEndAction\u0018- \u0001(\u000e2\u0017.QueueEndActionProtobuf\u0012\u001b\n\u0013preservesRepeatMode\u0018. \u0001(\u0008\u0012\u001c\n\u0014preservesShuffleMode\u0018/ \u0001(\u0008\u0012\u001f\n\u0017preservesQueueEndAction\u00180 \u0001(\u0008\u0012\u001d\n\u0015homeKitUserIdentifier\u00181 \u0001(\t\u0012\u001f\n\u0017verifySupportedCommands\u00182 \u0001(\u0008\u0012!\n\u0019playbackSessionIdentifier\u00183 \u0001(\t\u0012H\n\u0017playbackSessionPriority\u00184 \u0001(\u000e2\'.CommandOptionsProtobuf.SessionPriority\u0012\u001f\n\u0017playbackSessionFilePath\u00185 \u0001(\t\u0012\u001f\n\u0017playbackSessionRevision\u00186 \u0001(\t\u0012\u001f\n\u0017playbackSessionMetadata\u00187 \u0001(\u000c\u0012\u001b\n\u0013playbackSessionType\u00188 \u0001(\t\u0012\u0016\n\u000etrueCompletion\u00189 \u0001(\u0008\u0012\"\n\u001aplaybackAuthorizationToken\u0018: \u0001(\t\u0012\u0017\n\u000feventNoticeType\u0018; \u0001(\t\u0012\u001d\n\u0015eventNoticeIdentifier\u0018< \u0001(\t\u0012\'\n\u001fsharedPlaybackSessionIdentifier\u0018= \u0001(\t\u0012\u0016\n\u000ecommandTimeout\u0018> \u0001(\u0001\u0012 \n\u0018assistantTTSEndTimestamp\u0018? \u0001(\u0001\u0012%\n\u001dassistantCommandSendTimestamp\u0018@ \u0001(\u0001\u0012\u001c\n\u0014originatingDeviceUID\u0018A \u0001(\t\u0012\u001d\n\u0015destinationDeviceUIDs\u0018B \u0001(\u000c\u0012\u0018\n\u0010desiredSessionID\u0018C \u0001(\t\u0012\u001e\n\u0016alwaysIgnoreDuringCall\u0018D \u0001(\u0008\u0012#\n\u001balwaysIgnoreDuringSharePlay\u0018E \u0001(\u0008\u0012\u001b\n\u0013commandSequenceUUID\u0018F \u0001(\t\u0012\"\n\u001aoriginatedFromRemoteDevice\u0018G \u0001(\u0008\u0012\u001a\n\u0012siriTurnIdentifier\u0018H \u0001(\t\u0012#\n\u001bsiriSearchDataSetIdentifier\u0018I \u0001(\t\u0012%\n\u001dprepareForSetQueueIsProactive\u0018J \u0001(\u0008\u0012)\n!prepareForSetQueueProactiveReason\u0018K \u0001(\t\u0012l\n%prepareForSetQueueProactiveReasonType\u0018L \u0001(\u000e2=.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType\u0012\u001f\n\u0017applicationUserIdentity\u0018M \u0001(\u000c\u0012<\n\u0016systemAppPlaybackQueue\u0018N \u0001(\u000b2\u001c.SystemPlaybackQueueProtobuf\u0012\u001b\n\u0013vocalsControlActive\u0018O \u0001(\u0008\u0012\u001a\n\u0012vocalsControlLevel\u0018P \u0001(\u0002\u0012\u001d\n\u0015vocalsControlMinLevel\u0018Q \u0001(\u0002\u0012\u001d\n\u0015vocalsControlMaxLevel\u0018R \u0001(\u0002\u0012\u001f\n\u0017vocalsControlContinuous\u0018S \u0001(\u0008\u0012\'\n\u001fassociatedParticipantIdentifier\u0018T \u0001(\t\u0012\u0016\n\u000esleepTimerTime\u0018U \u0001(\u0001\u00127\n\u0012sleepTimerStopMode\u0018V \u0001(\u000e2\u001b.SleepTimerStopModeProtobuf\".\n\u000bSendOptions\u0012\u0008\n\u0004None\u0010\u0000\u0012\u0015\n\u0011LaunchApplication\u0010\u0001\"\\\n\rReplaceIntent\u0012\u0012\n\u000eNonDestructive\u0010\u0000\u0012\u000f\n\u000bClearUpNext\u0010\u0001\u0012\u000e\n\nKeepUpNext\u0010\u0002\u0012\u0016\n\u0012LeaveSharedSession\u0010\u0003\"5\n\u000fSessionPriority\u0012\u0007\n\u0003Low\u0010\u0000\u0012\t\n\u0004High\u0010\u0080\u0004\u0012\u000e\n\tImmediate\u0010\u0080\u0008\"[\n%PrepareForSetQueueProactiveReasonType\u0012\u000b\n\u0007Unknown\u0010\u0000\u0012\u0008\n\u0004Boot\u0010\u0001\u0012\u0007\n\u0003ASE\u0010\u0002\u0012\u0012\n\u000eSiriActivation\u0010\u0003BI\n.com.apple.android.music.remoteclient.generatedB\u0015MRCommandOptionsProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRRepeatModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRShuffleModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRQueueEndActionProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSleepTimerStopModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 36
    .line 37
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->internal_static_CommandOptionsProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 53
    .line 54
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 55
    .line 56
    const-string v80, "SleepTimerTime"

    .line 57
    .line 58
    const-string v81, "SleepTimerStopMode"

    .line 59
    .line 60
    const-string v2, "SourceID"

    .line 61
    .line 62
    const-string v3, "MediaType"

    .line 63
    .line 64
    const-string v4, "ExternalPlayerCommand"

    .line 65
    .line 66
    const-string v5, "SkipInterval"

    .line 67
    .line 68
    const-string v6, "PlaybackRate"

    .line 69
    .line 70
    const-string v7, "Rating"

    .line 71
    .line 72
    const-string v8, "Negative"

    .line 73
    .line 74
    const-string v9, "PlaybackPosition"

    .line 75
    .line 76
    const-string v10, "RepeatMode"

    .line 77
    .line 78
    const-string v11, "ShuffleMode"

    .line 79
    .line 80
    const-string v12, "ContextID"

    .line 81
    .line 82
    const-string v13, "TrackID"

    .line 83
    .line 84
    const-string v14, "RadioStationID"

    .line 85
    .line 86
    const-string v15, "RadioStationHash"

    .line 87
    .line 88
    const-string v16, "SystemAppPlaybackQueueData"

    .line 89
    .line 90
    const-string v17, "DestinationAppDisplayID"

    .line 91
    .line 92
    const-string v18, "SendOptions"

    .line 93
    .line 94
    const-string v19, "RequestDefermentToPlaybackQueuePosition"

    .line 95
    .line 96
    const-string v20, "ShouldOverrideManuallyCuratedQueue"

    .line 97
    .line 98
    const-string v21, "StationURL"

    .line 99
    .line 100
    const-string v22, "ShouldBeginRadioPlayback"

    .line 101
    .line 102
    const-string v23, "PlaybackQueueInsertionPosition"

    .line 103
    .line 104
    const-string v24, "ContentItemID"

    .line 105
    .line 106
    const-string v25, "PlaybackQueueOffset"

    .line 107
    .line 108
    const-string v26, "PlaybackQueueDestinationOffset"

    .line 109
    .line 110
    const-string v27, "LanguageOption"

    .line 111
    .line 112
    const-string v28, "PlaybackQueueContext"

    .line 113
    .line 114
    const-string v29, "InsertAfterContentItemID"

    .line 115
    .line 116
    const-string v30, "NowPlayingContentItemID"

    .line 117
    .line 118
    const-string v31, "ReplaceIntent"

    .line 119
    .line 120
    const-string v32, "CommandID"

    .line 121
    .line 122
    const-string v33, "SenderID"

    .line 123
    .line 124
    const-string v34, "RemoteControlInterface"

    .line 125
    .line 126
    const-string v35, "BeginSeek"

    .line 127
    .line 128
    const-string v36, "EndSeek"

    .line 129
    .line 130
    const-string v37, "PlaybackSession"

    .line 131
    .line 132
    const-string v38, "UserIdentityData"

    .line 133
    .line 134
    const-string v39, "InsertBeforeContentItemID"

    .line 135
    .line 136
    const-string v40, "QueueEndAction"

    .line 137
    .line 138
    const-string v41, "PreservesRepeatMode"

    .line 139
    .line 140
    const-string v42, "PreservesShuffleMode"

    .line 141
    .line 142
    const-string v43, "PreservesQueueEndAction"

    .line 143
    .line 144
    const-string v44, "HomeKitUserIdentifier"

    .line 145
    .line 146
    const-string v45, "VerifySupportedCommands"

    .line 147
    .line 148
    const-string v46, "PlaybackSessionIdentifier"

    .line 149
    .line 150
    const-string v47, "PlaybackSessionPriority"

    .line 151
    .line 152
    const-string v48, "PlaybackSessionFilePath"

    .line 153
    .line 154
    const-string v49, "PlaybackSessionRevision"

    .line 155
    .line 156
    const-string v50, "PlaybackSessionMetadata"

    .line 157
    .line 158
    const-string v51, "PlaybackSessionType"

    .line 159
    .line 160
    const-string v52, "TrueCompletion"

    .line 161
    .line 162
    const-string v53, "PlaybackAuthorizationToken"

    .line 163
    .line 164
    const-string v54, "EventNoticeType"

    .line 165
    .line 166
    const-string v55, "EventNoticeIdentifier"

    .line 167
    .line 168
    const-string v56, "SharedPlaybackSessionIdentifier"

    .line 169
    .line 170
    const-string v57, "CommandTimeout"

    .line 171
    .line 172
    const-string v58, "AssistantTTSEndTimestamp"

    .line 173
    .line 174
    const-string v59, "AssistantCommandSendTimestamp"

    .line 175
    .line 176
    const-string v60, "OriginatingDeviceUID"

    .line 177
    .line 178
    const-string v61, "DestinationDeviceUIDs"

    .line 179
    .line 180
    const-string v62, "DesiredSessionID"

    .line 181
    .line 182
    const-string v63, "AlwaysIgnoreDuringCall"

    .line 183
    .line 184
    const-string v64, "AlwaysIgnoreDuringSharePlay"

    .line 185
    .line 186
    const-string v65, "CommandSequenceUUID"

    .line 187
    .line 188
    const-string v66, "OriginatedFromRemoteDevice"

    .line 189
    .line 190
    const-string v67, "SiriTurnIdentifier"

    .line 191
    .line 192
    const-string v68, "SiriSearchDataSetIdentifier"

    .line 193
    .line 194
    const-string v69, "PrepareForSetQueueIsProactive"

    .line 195
    .line 196
    const-string v70, "PrepareForSetQueueProactiveReason"

    .line 197
    .line 198
    const-string v71, "PrepareForSetQueueProactiveReasonType"

    .line 199
    .line 200
    const-string v72, "ApplicationUserIdentity"

    .line 201
    .line 202
    const-string v73, "SystemAppPlaybackQueue"

    .line 203
    .line 204
    const-string v74, "VocalsControlActive"

    .line 205
    .line 206
    const-string v75, "VocalsControlLevel"

    .line 207
    .line 208
    const-string v76, "VocalsControlMinLevel"

    .line 209
    .line 210
    const-string v77, "VocalsControlMaxLevel"

    .line 211
    .line 212
    const-string v78, "VocalsControlContinuous"

    .line 213
    .line 214
    const-string v79, "AssociatedParticipantIdentifier"

    .line 215
    .line 216
    filled-new-array/range {v2 .. v81}, [Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->internal_static_CommandOptionsProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 224
    .line 225
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRRepeatModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 226
    .line 227
    .line 228
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRShuffleModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 229
    .line 230
    .line 231
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRQueueEndActionProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 232
    .line 233
    .line 234
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 235
    .line 236
    .line 237
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSleepTimerStopModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 238
    .line 239
    .line 240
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
