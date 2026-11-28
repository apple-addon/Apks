.class public final Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_SendCommandMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SendCommandMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const-string v0, "\n\u001aMRSendCommandMessage.proto\u001a\u000fMRCommand.proto\u001a\u0016MRCommandOptions.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"\u009c\u0001\n\u001aSendCommandMessageProtobuf\u0012!\n\u0007command\u0018\u0001 \u0001(\u000e2\u0010.CommandProtobuf\u0012(\n\u0007options\u0018\u0002 \u0001(\u000b2\u0017.CommandOptionsProtobuf\u00121\n\nplayerPath\u0018\u0003 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobufBM\n.com.apple.android.music.remoteclient.generatedB\u0019MRSendCommandMessageProtoP\u0001"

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 28
    .line 29
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->internal_static_SendCommandMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 45
    .line 46
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 47
    .line 48
    const-string v2, "Options"

    .line 49
    .line 50
    const-string v3, "PlayerPath"

    .line 51
    .line 52
    const-string v4, "Command"

    .line 53
    .line 54
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->internal_static_SendCommandMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 62
    .line 63
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRCommandProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 70
    .line 71
    .line 72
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
