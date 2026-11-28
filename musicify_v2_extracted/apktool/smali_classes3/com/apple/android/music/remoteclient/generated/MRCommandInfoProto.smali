.class public final Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_CommandInfoProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_CommandInfoProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 40

    .line 1
    const-string v0, "\n\u0013MRCommandInfo.proto\u001a\u000fMRCommand.proto\u001a\u0016MRCommandOptions.proto\u001a\u0012MRRepeatMode.proto\u001a\u0013MRShuffleMode.proto\u001a\u0016MRQueueEndAction.proto\u001a\u0016MRDisabledReason.proto\u001a MRPreloadedPlaybackSession.proto\u001a\u001aMRSleepTimerStopMode.proto\"\u00a3\n\n\u0013CommandInfoProtobuf\u0012!\n\u0007command\u0018\u0001 \u0001(\u000e2\u0010.CommandProtobuf\u0012\u000f\n\u0007enabled\u0018\u0002 \u0001(\u0008\u0012\u000e\n\u0006active\u0018\u0003 \u0001(\u0008\u0012\u0019\n\u0011preferredInterval\u0018\u0004 \u0003(\u0001\u0012\u0016\n\u000elocalizedTitle\u0018\u0005 \u0001(\t\u0012\u001b\n\u0013localizedShortTitle\u0018\t \u0001(\t\u0012\u0015\n\rminimumRating\u0018\u0006 \u0001(\u0002\u0012\u0015\n\rmaximumRating\u0018\u0007 \u0001(\u0002\u0012\u0015\n\rsupportedRate\u0018\u0008 \u0003(\u0002\u0012\'\n\nrepeatMode\u0018\n \u0001(\u000e2\u0013.RepeatModeProtobuf\u0012)\n\u000bshuffleMode\u0018\u000b \u0001(\u000e2\u0014.ShuffleModeProtobuf\u0012\u0019\n\u0011presentationStyle\u0018\u000c \u0001(\u0005\u0012\u0014\n\u000cskipInterval\u0018\r \u0001(\u0005\u0012\u0019\n\u0011numAvailableSkips\u0018\u000e \u0001(\u0005\u0012\u0015\n\rskipFrequency\u0018\u000f \u0001(\u0005\u0012\u0010\n\u0008canScrub\u0018\u0010 \u0001(\u0005\u0012#\n\u001bsupportedPlaybackQueueTypes\u0018\u0011 \u0003(\u0005\u0012&\n\u001esupportedCustomQueueIdentifier\u0018\u0012 \u0003(\t\u0012#\n\u001bsupportedInsertionPositions\u0018\u0013 \u0003(\u0005\u0012\u0017\n\u000fupNextItemCount\u0018\u0015 \u0001(\u0005\u0012\u001d\n\u0015preferredPlaybackRate\u0018\u0016 \u0001(\u0002\u0012%\n\u001dsupportedPlaybackSessionTypes\u0018\u0017 \u0003(\t\u0012#\n\u001bcurrentPlaybackSessionTypes\u0018\u0018 \u0003(\t\u0012!\n\u0019playbackSessionIdentifier\u0018\u0019 \u0001(\t\u00126\n\u0015currentQueueEndAction\u0018\u001a \u0001(\u000e2\u0017.QueueEndActionProtobuf\u00129\n\u0018supportedQueueEndActions\u0018\u001b \u0003(\u000e2\u0017.QueueEndActionProtobuf\u0012/\n\u000edisabledReason\u0018\u001c \u0001(\u000e2\u0017.DisabledReasonProtobuf\u0012J\n#supportedPlaybackSessionIdentifiers\u0018\u001d \u0003(\u000b2\u001d.PreloadedPlaybackSessionInfo\u00128\n\u0017proactiveCommandOptions\u0018\u001e \u0001(\u000b2\u0017.CommandOptionsProtobuf\u0012\u001b\n\u0013vocalsControlActive\u0018\u001f \u0001(\u0008\u0012\u001a\n\u0012vocalsControlLevel\u0018  \u0001(\u0002\u0012\u001d\n\u0015vocalsControlMaxLevel\u0018! \u0001(\u0002\u0012\u001d\n\u0015vocalsControlMinLevel\u0018\" \u0001(\u0002\u0012\u001f\n\u0017vocalsControlContinuous\u0018# \u0001(\u0008\u0012\u0016\n\u000esleepTimerTime\u0018$ \u0001(\u0001\u00127\n\u0012sleepTimerStopMode\u0018& \u0001(\u000e2\u001b.SleepTimerStopModeProtobuf\u0012\u001a\n\u0012sleepTimerFireDate\u0018\' \u0001(\u0001\u0012\"\n\u001atailInsertionContentItemID\u0018( \u0001(\tBF\n.com.apple.android.music.remoteclient.generatedB\u0012MRCommandInfoProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRCommandProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRRepeatModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRShuffleModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRQueueEndActionProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRDisabledReasonProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPreloadedPlaybackSessionInfo;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSleepTimerStopModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    filled-new-array/range {v1 .. v8}, [Lcom/google/protobuf/q$h;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v0, v1}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 48
    .line 49
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const/4 v1, 0x0

    .line 58
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 63
    .line 64
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->internal_static_CommandInfoProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 65
    .line 66
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 67
    .line 68
    const-string v38, "SleepTimerFireDate"

    .line 69
    .line 70
    const-string v39, "TailInsertionContentItemID"

    .line 71
    .line 72
    const-string v2, "Command"

    .line 73
    .line 74
    const-string v3, "Enabled"

    .line 75
    .line 76
    const-string v4, "Active"

    .line 77
    .line 78
    const-string v5, "PreferredInterval"

    .line 79
    .line 80
    const-string v6, "LocalizedTitle"

    .line 81
    .line 82
    const-string v7, "LocalizedShortTitle"

    .line 83
    .line 84
    const-string v8, "MinimumRating"

    .line 85
    .line 86
    const-string v9, "MaximumRating"

    .line 87
    .line 88
    const-string v10, "SupportedRate"

    .line 89
    .line 90
    const-string v11, "RepeatMode"

    .line 91
    .line 92
    const-string v12, "ShuffleMode"

    .line 93
    .line 94
    const-string v13, "PresentationStyle"

    .line 95
    .line 96
    const-string v14, "SkipInterval"

    .line 97
    .line 98
    const-string v15, "NumAvailableSkips"

    .line 99
    .line 100
    const-string v16, "SkipFrequency"

    .line 101
    .line 102
    const-string v17, "CanScrub"

    .line 103
    .line 104
    const-string v18, "SupportedPlaybackQueueTypes"

    .line 105
    .line 106
    const-string v19, "SupportedCustomQueueIdentifier"

    .line 107
    .line 108
    const-string v20, "SupportedInsertionPositions"

    .line 109
    .line 110
    const-string v21, "UpNextItemCount"

    .line 111
    .line 112
    const-string v22, "PreferredPlaybackRate"

    .line 113
    .line 114
    const-string v23, "SupportedPlaybackSessionTypes"

    .line 115
    .line 116
    const-string v24, "CurrentPlaybackSessionTypes"

    .line 117
    .line 118
    const-string v25, "PlaybackSessionIdentifier"

    .line 119
    .line 120
    const-string v26, "CurrentQueueEndAction"

    .line 121
    .line 122
    const-string v27, "SupportedQueueEndActions"

    .line 123
    .line 124
    const-string v28, "DisabledReason"

    .line 125
    .line 126
    const-string v29, "SupportedPlaybackSessionIdentifiers"

    .line 127
    .line 128
    const-string v30, "ProactiveCommandOptions"

    .line 129
    .line 130
    const-string v31, "VocalsControlActive"

    .line 131
    .line 132
    const-string v32, "VocalsControlLevel"

    .line 133
    .line 134
    const-string v33, "VocalsControlMaxLevel"

    .line 135
    .line 136
    const-string v34, "VocalsControlMinLevel"

    .line 137
    .line 138
    const-string v35, "VocalsControlContinuous"

    .line 139
    .line 140
    const-string v36, "SleepTimerTime"

    .line 141
    .line 142
    const-string v37, "SleepTimerStopMode"

    .line 143
    .line 144
    filled-new-array/range {v2 .. v39}, [Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->internal_static_CommandInfoProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 152
    .line 153
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRCommandProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 154
    .line 155
    .line 156
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 157
    .line 158
    .line 159
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRRepeatModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 160
    .line 161
    .line 162
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRShuffleModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 163
    .line 164
    .line 165
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRQueueEndActionProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 166
    .line 167
    .line 168
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRDisabledReasonProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 169
    .line 170
    .line 171
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPreloadedPlaybackSessionInfo;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 172
    .line 173
    .line 174
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSleepTimerStopModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 175
    .line 176
    .line 177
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
