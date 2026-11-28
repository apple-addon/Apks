.class public final Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_PlaybackQueueCapabilitiesProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueueCapabilitiesProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueueContextProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueueContextProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueueProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueueRequestProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SystemPlaybackQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SystemPlaybackQueueProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 25

    .line 1
    const-string v0, "\n\u0015MRPlaybackQueue.proto\u001a\u0013MRContentItem.proto\u001a\u001cMRNowPlayingPlayerPath.proto\u001a\u0012MRRepeatMode.proto\u001a\u0013MRShuffleMode.proto\u001a MRPlaybackQueueParticipant.proto\"0\n\u001cPlaybackQueueContextProtobuf\u0012\u0010\n\u0008revision\u0018\u0001 \u0001(\t\"\u00e5\u0002\n\u0015PlaybackQueueProtobuf\u0012\u0010\n\u0008location\u0018\u0001 \u0001(\u0005\u0012)\n\u000bcontentItem\u0018\u0002 \u0003(\u000b2\u0014.ContentItemProtobuf\u0012.\n\u0007context\u0018\u0003 \u0001(\u000b2\u001d.PlaybackQueueContextProtobuf\u0012\u0011\n\trequestID\u0018\u0004 \u0001(\t\u00129\n\u0012resolvedPlayerPath\u0018\u0005 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u0012+\n\u001fsendingPlaybackQueueTransaction\u0018\u0006 \u0001(\u0008B\u0002\u0018\u0001\u0012\u0017\n\u000fqueueIdentifier\u0018\u0007 \u0001(\t\u0012.\n\u000cparticipants\u0018\u0008 \u0003(\u000b2\u0014.ContentItemProtobufB\u0002\u0018\u0001\u0012\u001b\n\u0013homeUserIdentifiers\u0018\t \u0003(\t\"\u0090\u0005\n\u001cPlaybackQueueRequestProtobuf\u0012\u0010\n\u0008location\u0018\u0001 \u0001(\u0005\u0012\u000e\n\u0006length\u0018\u0002 \u0001(\u0005\u0012\u0017\n\u000fincludeMetadata\u0018\u0003 \u0001(\u0008\u0012\u0014\n\u000cartworkWidth\u0018\u0004 \u0001(\u0001\u0012\u0015\n\rartworkHeight\u0018\u0005 \u0001(\u0001\u0012\u0015\n\rincludeLyrics\u0018\u0006 \u0001(\u0008\u0012\u0017\n\u000fincludeSections\u0018\u0007 \u0001(\u0008\u0012\u0013\n\u000bincludeInfo\u0018\u0008 \u0001(\u0008\u0012\u001e\n\u0016includeLanguageOptions\u0018\t \u0001(\u0008\u0012.\n\u0007context\u0018\n \u0001(\u000b2\u001d.PlaybackQueueContextProtobuf\u0012\u0011\n\trequestID\u0018\u000b \u0001(\t\u0012\u001e\n\u0016contentItemIdentifiers\u0018\u000c \u0003(\t\u0012/\n\'returnContentItemAssetsInUserCompletion\u0018\r \u0001(\u0008\u00121\n\nplayerPath\u0018\u000e \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u0012\u0015\n\rcachingPolicy\u0018\u000f \u0001(\u0005\u0012\r\n\u0005label\u0018\u0010 \u0001(\t\u0012%\n\u001disLegacyNowPlayingInfoRequest\u0018\u0011 \u0001(\u0008\u0012\u001f\n\u0013includeParticipants\u0018\u0012 \u0001(\u0008B\u0002\u0018\u0001\u0012&\n\u001eincludeAvailableArtworkFormats\u0018\u0013 \u0001(\u0008\u0012\u001f\n\u0017requestedArtworkFormats\u0018\u0014 \u0003(\t\u0012%\n\u001drequestedRemoteArtworkFormats\u0018\u0015 \u0003(\t\"s\n!PlaybackQueueCapabilitiesProtobuf\u0012\u0016\n\u000erequestByRange\u0018\u0001 \u0001(\u0008\u0012\u001c\n\u0014requestByIdentifiers\u0018\u0002 \u0001(\u0008\u0012\u0018\n\u0010requestByRequest\u0018\u0003 \u0001(\u0008\"\u008e\t\n\u001bSystemPlaybackQueueProtobuf\u0012B\n\u0004type\u0018\u0001 \u0002(\u000e24.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType\u0012T\n\rreplaceIntent\u0018\u0002 \u0001(\u000e2=.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent\u0012%\n\u001disRequestingImmediatePlayback\u0018\u0003 \u0001(\u0008\u0012\u0013\n\u000bfeatureName\u0018\u0004 \u0001(\t\u0012V\n\ncustomData\u0018\u0006 \u0001(\u000b2B.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf\u0012[\n\ttracklist\u0018\u0007 \u0001(\u000b2H.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf\u0012\u0010\n\u0008userInfo\u0018\u0008 \u0001(\u000c\u0012\u000f\n\u0007metrics\u0018\t \u0001(\u000c\u001a\u00da\u0001\n+SystemPlaybackGenericTracklistQueueProtobuf\u0012\u001c\n\u0014firstTrackIdentifier\u0018\u0001 \u0001(\t\u0012\u0018\n\u0010trackIdentifiers\u0018\u0002 \u0001(\t\u0012\u001f\n\u0017collectionIdentifierSet\u0018\u0003 \u0001(\u000c\u0012)\n\u000bshuffleMode\u0018\u0004 \u0001(\u000e2\u0014.ShuffleModeProtobuf\u0012\'\n\nrepeatMode\u0018\u0005 \u0001(\u000e2\u0013.RepeatModeProtobuf\u001aI\n%SystemPlaybackCustomDataQueueProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0002(\t\u0012\u000c\n\u0004data\u0018\u0002 \u0002(\u000c\"\u00a6\u0001\n\u0017SystemPlaybackQueueType\u0012\"\n\u001eSystemPlaybackQueueTypeUnknown\u0010\u0001\u0012\"\n\u001eSystemPlaybackQueueTypeGeneric\u0010\u0002\u0012!\n\u001dSystemPlaybackQueueTypeCustom\u0010\u0003\u0012 \n\u001cSystemPlaybackQueueTypeEmpty\u0010\u0004\"\u00ef\u0001\n SystemPlaybackQueueReplaceIntent\u00122\n.SystemPlaybackQueueReplaceIntentNonDestructive\u0010\u0001\u0012/\n+SystemPlaybackQueueReplaceIntentClearUpNext\u0010\u0002\u0012.\n*SystemPlaybackQueueReplaceIntentKeepUpNext\u0010\u0003\u00126\n2SystemPlaybackQueueReplaceIntentLeaveSharedSession\u0010\u0004BH\n.com.apple.android.music.remoteclient.generatedB\u0014MRPlaybackQueueProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 36
    .line 37
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueContextProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 53
    .line 54
    new-instance v2, Lcom/google/protobuf/I$f;

    .line 55
    .line 56
    const-string v3, "Revision"

    .line 57
    .line 58
    filled-new-array {v3}, [Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-direct {v2, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sput-object v2, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueContextProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 66
    .line 67
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const/4 v2, 0x1

    .line 76
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 81
    .line 82
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 83
    .line 84
    new-instance v3, Lcom/google/protobuf/I$f;

    .line 85
    .line 86
    const-string v11, "Participants"

    .line 87
    .line 88
    const-string v12, "HomeUserIdentifiers"

    .line 89
    .line 90
    const-string v4, "Location"

    .line 91
    .line 92
    const-string v5, "ContentItem"

    .line 93
    .line 94
    const-string v6, "Context"

    .line 95
    .line 96
    const-string v7, "RequestID"

    .line 97
    .line 98
    const-string v8, "ResolvedPlayerPath"

    .line 99
    .line 100
    const-string v9, "SendingPlaybackQueueTransaction"

    .line 101
    .line 102
    const-string v10, "QueueIdentifier"

    .line 103
    .line 104
    filled-new-array/range {v4 .. v12}, [Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-direct {v3, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    sput-object v3, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 112
    .line 113
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    const/4 v3, 0x2

    .line 122
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 127
    .line 128
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueRequestProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 129
    .line 130
    new-instance v3, Lcom/google/protobuf/I$f;

    .line 131
    .line 132
    const-string v23, "RequestedArtworkFormats"

    .line 133
    .line 134
    const-string v24, "RequestedRemoteArtworkFormats"

    .line 135
    .line 136
    const-string v4, "Location"

    .line 137
    .line 138
    const-string v5, "Length"

    .line 139
    .line 140
    const-string v6, "IncludeMetadata"

    .line 141
    .line 142
    const-string v7, "ArtworkWidth"

    .line 143
    .line 144
    const-string v8, "ArtworkHeight"

    .line 145
    .line 146
    const-string v9, "IncludeLyrics"

    .line 147
    .line 148
    const-string v10, "IncludeSections"

    .line 149
    .line 150
    const-string v11, "IncludeInfo"

    .line 151
    .line 152
    const-string v12, "IncludeLanguageOptions"

    .line 153
    .line 154
    const-string v13, "Context"

    .line 155
    .line 156
    const-string v14, "RequestID"

    .line 157
    .line 158
    const-string v15, "ContentItemIdentifiers"

    .line 159
    .line 160
    const-string v16, "ReturnContentItemAssetsInUserCompletion"

    .line 161
    .line 162
    const-string v17, "PlayerPath"

    .line 163
    .line 164
    const-string v18, "CachingPolicy"

    .line 165
    .line 166
    const-string v19, "Label"

    .line 167
    .line 168
    const-string v20, "IsLegacyNowPlayingInfoRequest"

    .line 169
    .line 170
    const-string v21, "IncludeParticipants"

    .line 171
    .line 172
    const-string v22, "IncludeAvailableArtworkFormats"

    .line 173
    .line 174
    filled-new-array/range {v4 .. v24}, [Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    invoke-direct {v3, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    sput-object v3, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 182
    .line 183
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    const/4 v3, 0x3

    .line 192
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 197
    .line 198
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueCapabilitiesProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 199
    .line 200
    new-instance v3, Lcom/google/protobuf/I$f;

    .line 201
    .line 202
    const-string v4, "RequestByIdentifiers"

    .line 203
    .line 204
    const-string v5, "RequestByRequest"

    .line 205
    .line 206
    const-string v6, "RequestByRange"

    .line 207
    .line 208
    filled-new-array {v6, v4, v5}, [Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    invoke-direct {v3, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    sput-object v3, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueCapabilitiesProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 216
    .line 217
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    const/4 v3, 0x4

    .line 226
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 231
    .line 232
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_SystemPlaybackQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 233
    .line 234
    new-instance v3, Lcom/google/protobuf/I$f;

    .line 235
    .line 236
    const-string v10, "UserInfo"

    .line 237
    .line 238
    const-string v11, "Metrics"

    .line 239
    .line 240
    const-string v4, "Type"

    .line 241
    .line 242
    const-string v5, "ReplaceIntent"

    .line 243
    .line 244
    const-string v6, "IsRequestingImmediatePlayback"

    .line 245
    .line 246
    const-string v7, "FeatureName"

    .line 247
    .line 248
    const-string v8, "CustomData"

    .line 249
    .line 250
    const-string v9, "Tracklist"

    .line 251
    .line 252
    filled-new-array/range {v4 .. v11}, [Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v4

    .line 256
    invoke-direct {v3, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    sput-object v3, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_SystemPlaybackQueueProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 260
    .line 261
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->t()Ljava/util/List;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    check-cast v1, Lcom/google/protobuf/q$b;

    .line 270
    .line 271
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 272
    .line 273
    new-instance v3, Lcom/google/protobuf/I$f;

    .line 274
    .line 275
    const-string v4, "ShuffleMode"

    .line 276
    .line 277
    const-string v5, "RepeatMode"

    .line 278
    .line 279
    const-string v6, "FirstTrackIdentifier"

    .line 280
    .line 281
    const-string v7, "TrackIdentifiers"

    .line 282
    .line 283
    const-string v8, "CollectionIdentifierSet"

    .line 284
    .line 285
    filled-new-array {v6, v7, v8, v4, v5}, [Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v4

    .line 289
    invoke-direct {v3, v1, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    sput-object v3, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 293
    .line 294
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->t()Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 303
    .line 304
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 305
    .line 306
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 307
    .line 308
    const-string v2, "Identifier"

    .line 309
    .line 310
    const-string v3, "Data"

    .line 311
    .line 312
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 320
    .line 321
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 322
    .line 323
    .line 324
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 325
    .line 326
    .line 327
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRRepeatModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 328
    .line 329
    .line 330
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRShuffleModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 331
    .line 332
    .line 333
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 334
    .line 335
    .line 336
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
