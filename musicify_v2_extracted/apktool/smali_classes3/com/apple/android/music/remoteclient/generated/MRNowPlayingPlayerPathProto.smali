.class public final Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_NowPlayingClientProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_NowPlayingClientProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_NowPlayingPlayerPathProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_NowPlayingPlayerPathProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_NowPlayingPlayerProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_NowPlayingPlayerProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_OriginProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_OriginProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const-string v0, "\n\u001cMRNowPlayingPlayerPath.proto\u001a\rMRColor.proto\u001a\u0019MRDeviceInfoMessage.proto\"\u00a7\u0001\n\u000eOriginProtobuf\u0012\u0019\n\u0004type\u0018\u0001 \u0001(\u000e2\u000b.OriginType\u0012\u0013\n\u000bdisplayName\u0018\u0002 \u0001(\t\u0012\u0012\n\nidentifier\u0018\u0003 \u0001(\u0005\u00128\n\u0014deviceInfoDeprecated\u0018\u0004 \u0001(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012\u0017\n\u000fisLocallyHosted\u0018\u0005 \u0001(\u0008\"\u00e3\u0002\n\u0018NowPlayingClientProtobuf\u0012\u0019\n\u0011processIdentifier\u0018\u0001 \u0001(\u0005\u0012\u0018\n\u0010bundleIdentifier\u0018\u0002 \u0001(\t\u0012)\n!parentApplicationBundleIdentifier\u0018\u0003 \u0001(\t\u0012\u001d\n\u0015processUserIdentifier\u0018\u0004 \u0001(\u0005\u00129\n\u0014nowPlayingVisibility\u0018\u0005 \u0001(\u000e2\u001b.NowPlayingClientVisibility\u0012!\n\ttintColor\u0018\u0006 \u0001(\u000b2\u000e.ColorProtobuf\u0012\u0013\n\u000bdisplayName\u0018\u0007 \u0001(\t\u0012)\n!extendedBundleIdentifierHierarchy\u0018\u0008 \u0003(\t\u0012\u0019\n\u0011isEmptyDeprecated\u0018\t \u0001(\u0008\u0012\u000f\n\u0007iconURL\u0018\n \u0001(\t\"\u0087\u0002\n\u0018NowPlayingPlayerProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012\u0013\n\u000bdisplayName\u0018\u0002 \u0001(\t\u0012D\n\u0010audioSessionType\u0018\u0004 \u0001(\u000e2*.NowPlayingPlayerProtobuf.AudioSessionType\u0012\u0013\n\u000bmxSessionID\u0018\u0005 \u0003(\u0003\u0012\u0016\n\u000eaudioSessionID\u0018\u0006 \u0001(\r\u0012\u000f\n\u0007iconURL\u0018\u0007 \u0001(\t\">\n\u0010AudioSessionType\u0012\u000b\n\u0007Default\u0010\u0000\u0012\u000c\n\u0008LongForm\u0010\u0001\u0012\u000f\n\u000bIndependent\u0010\u0002\"\u0095\u0001\n\u001cNowPlayingPlayerPathProtobuf\u0012\u001f\n\u0006origin\u0018\u0001 \u0001(\u000b2\u000f.OriginProtobuf\u0012)\n\u0006client\u0018\u0002 \u0001(\u000b2\u0019.NowPlayingClientProtobuf\u0012)\n\u0006player\u0018\u0003 \u0001(\u000b2\u0019.NowPlayingPlayerProtobuf*#\n\nOriginType\u0012\t\n\u0005Local\u0010\u0001\u0012\n\n\u0006Custom\u0010\u0002*m\n\u001aNowPlayingClientVisibility\u0012\r\n\tUndefined\u0010\u0000\u0012\u0011\n\rAlwaysVisible\u0010\u0001\u0012\u001b\n\u0017VisibleWhenBackgrounded\u0010\u0002\u0012\u0010\n\u000cNeverVisible\u0010\u0003BO\n.com.apple.android.music.remoteclient.generatedB\u001bMRNowPlayingPlayerPathProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRColorProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    filled-new-array {v1, v2}, [Lcom/google/protobuf/q$h;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 39
    .line 40
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_OriginProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 41
    .line 42
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 43
    .line 44
    const-string v2, "DeviceInfoDeprecated"

    .line 45
    .line 46
    const-string v3, "IsLocallyHosted"

    .line 47
    .line 48
    const-string v4, "Type"

    .line 49
    .line 50
    const-string v5, "DisplayName"

    .line 51
    .line 52
    const-string v6, "Identifier"

    .line 53
    .line 54
    filled-new-array {v4, v5, v6, v2, v3}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_OriginProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 62
    .line 63
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const/4 v1, 0x1

    .line 72
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 77
    .line 78
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingClientProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 79
    .line 80
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 81
    .line 82
    const-string v10, "IsEmptyDeprecated"

    .line 83
    .line 84
    const-string v11, "IconURL"

    .line 85
    .line 86
    const-string v2, "ProcessIdentifier"

    .line 87
    .line 88
    const-string v3, "BundleIdentifier"

    .line 89
    .line 90
    const-string v4, "ParentApplicationBundleIdentifier"

    .line 91
    .line 92
    const-string v5, "ProcessUserIdentifier"

    .line 93
    .line 94
    const-string v6, "NowPlayingVisibility"

    .line 95
    .line 96
    const-string v7, "TintColor"

    .line 97
    .line 98
    const-string v8, "DisplayName"

    .line 99
    .line 100
    const-string v9, "ExtendedBundleIdentifierHierarchy"

    .line 101
    .line 102
    filled-new-array/range {v2 .. v11}, [Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingClientProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 110
    .line 111
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    const/4 v1, 0x2

    .line 120
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 125
    .line 126
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingPlayerProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 127
    .line 128
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 129
    .line 130
    const-string v6, "AudioSessionID"

    .line 131
    .line 132
    const-string v7, "IconURL"

    .line 133
    .line 134
    const-string v2, "Identifier"

    .line 135
    .line 136
    const-string v3, "DisplayName"

    .line 137
    .line 138
    const-string v4, "AudioSessionType"

    .line 139
    .line 140
    const-string v5, "MxSessionID"

    .line 141
    .line 142
    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingPlayerProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 150
    .line 151
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    const/4 v1, 0x3

    .line 160
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 165
    .line 166
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingPlayerPathProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 167
    .line 168
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 169
    .line 170
    const-string v2, "Client"

    .line 171
    .line 172
    const-string v3, "Player"

    .line 173
    .line 174
    const-string v4, "Origin"

    .line 175
    .line 176
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingPlayerPathProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 184
    .line 185
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRColorProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 186
    .line 187
    .line 188
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 189
    .line 190
    .line 191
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
