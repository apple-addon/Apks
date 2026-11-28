.class public final Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_PlaybackQueueParticipantProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueueParticipantProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlayerClientParticipantsUpdateMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlayerClientParticipantsUpdateMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "\n MRPlaybackQueueParticipant.proto\u001a\u0014MRUserIdentity.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"_\n PlaybackQueueParticipantProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012\'\n\u0008identity\u0018\u0002 \u0001(\u000b2\u0015.UserIdentityProtobuf\"\u009b\u0001\n-PlayerClientParticipantsUpdateMessageProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u00127\n\u000cparticipants\u0018\u0002 \u0003(\u000b2!.PlaybackQueueParticipantProtobufBS\n.com.apple.android.music.remoteclient.generatedB\u001fMRPlaybackQueueParticipantProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRUserIdentityProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->internal_static_PlaybackQueueParticipantProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 41
    .line 42
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 43
    .line 44
    const-string v2, "Identifier"

    .line 45
    .line 46
    const-string v3, "Identity"

    .line 47
    .line 48
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->internal_static_PlaybackQueueParticipantProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 56
    .line 57
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/4 v1, 0x1

    .line 66
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 71
    .line 72
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->internal_static_PlayerClientParticipantsUpdateMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 73
    .line 74
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 75
    .line 76
    const-string v2, "PlayerPath"

    .line 77
    .line 78
    const-string v3, "Participants"

    .line 79
    .line 80
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->internal_static_PlayerClientParticipantsUpdateMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 88
    .line 89
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRUserIdentityProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 93
    .line 94
    .line 95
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueParticipantProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
