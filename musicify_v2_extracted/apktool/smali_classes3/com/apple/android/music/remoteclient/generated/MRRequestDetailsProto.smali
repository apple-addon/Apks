.class public final Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_GroupTopologyModificationRequestProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_GroupTopologyModificationRequestProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_RequestDetailsProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_RequestDetailsProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const-string v0, "\n\u0016MRRequestDetails.proto\"\u0080\u0001\n\u0016RequestDetailsProtobuf\u0012\u000c\n\u0004name\u0018\u0001 \u0001(\t\u0012\u0011\n\trequestID\u0018\u0002 \u0001(\t\u0012\u000e\n\u0006reason\u0018\u0003 \u0001(\t\u0012\u000b\n\u0003qos\u0018\u0004 \u0001(\r\u0012\u0011\n\tstartDate\u0018\u0005 \u0001(\u0004\u0012\u0015\n\ruserInitiated\u0018\u0006 \u0001(\u0008\"\u00a7\u0003\n(GroupTopologyModificationRequestProtobuf\u0012(\n\u0007details\u0018\u0001 \u0001(\u000b2\u0017.RequestDetailsProtobuf\u0012\\\n\u0004type\u0018\u0002 \u0001(\u000e2N.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType\u0012\u0018\n\u0010outputDeviceUIDs\u0018\u0003 \u0003(\t\u0012\u0011\n\tfadeAudio\u0018\u0004 \u0001(\u0008\u0012\u0010\n\u0008password\u0018\u0005 \u0001(\t\u0012\u001b\n\u0013suppressErrorDialog\u0018\u0006 \u0001(\u0008\u0012)\n!shouldNotPauseIfLastDeviceRemoved\u0018\u0007 \u0001(\u0008\u0012\u0019\n\u0011muteUntilFinished\u0018\u0008 \u0001(\u0008\"Q\n$GroupTopologyModificationRequestType\u0012\u000b\n\u0007Unknown\u0010\u0000\u0012\u0007\n\u0003Add\u0010\u0001\u0012\n\n\u0006Remove\u0010\u0002\u0012\u0007\n\u0003Set\u0010\u0003BI\n.com.apple.android.music.remoteclient.generatedB\u0015MRRequestDetailsProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    new-array v2, v1, [Lcom/google/protobuf/q$h;

    .line 9
    .line 10
    invoke-static {v0, v2}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 29
    .line 30
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->internal_static_RequestDetailsProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 31
    .line 32
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 33
    .line 34
    const-string v6, "StartDate"

    .line 35
    .line 36
    const-string v7, "UserInitiated"

    .line 37
    .line 38
    const-string v2, "Name"

    .line 39
    .line 40
    const-string v3, "RequestID"

    .line 41
    .line 42
    const-string v4, "Reason"

    .line 43
    .line 44
    const-string v5, "Qos"

    .line 45
    .line 46
    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->internal_static_RequestDetailsProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 54
    .line 55
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const/4 v1, 0x1

    .line 64
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 69
    .line 70
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->internal_static_GroupTopologyModificationRequestProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 71
    .line 72
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 73
    .line 74
    const-string v8, "ShouldNotPauseIfLastDeviceRemoved"

    .line 75
    .line 76
    const-string v9, "MuteUntilFinished"

    .line 77
    .line 78
    const-string v2, "Details"

    .line 79
    .line 80
    const-string v3, "Type"

    .line 81
    .line 82
    const-string v4, "OutputDeviceUIDs"

    .line 83
    .line 84
    const-string v5, "FadeAudio"

    .line 85
    .line 86
    const-string v6, "Password"

    .line 87
    .line 88
    const-string v7, "SuppressErrorDialog"

    .line 89
    .line 90
    filled-new-array/range {v2 .. v9}, [Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->internal_static_GroupTopologyModificationRequestProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 98
    .line 99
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
