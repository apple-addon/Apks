.class public final Lcom/apple/android/music/remoteclient/generated/MROriginClientPropertiesMessageProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_OriginClientPropertiesMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_OriginClientPropertiesMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "\n%MROriginClientPropertiesMessage.proto\"f\n%OriginClientPropertiesMessageProtobuf\u0012\u001c\n\u0014lastPlayingTimestamp\u0018\u0001 \u0001(\u0001\u0012\u001f\n\u0017devicePlaybackSessionID\u0018\u0002 \u0001(\tBX\n.com.apple.android.music.remoteclient.generatedB$MROriginClientPropertiesMessageProtoP\u0001"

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MROriginClientPropertiesMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MROriginClientPropertiesMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MROriginClientPropertiesMessageProto;->internal_static_OriginClientPropertiesMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 31
    .line 32
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 33
    .line 34
    const-string v2, "LastPlayingTimestamp"

    .line 35
    .line 36
    const-string v3, "DevicePlaybackSessionID"

    .line 37
    .line 38
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MROriginClientPropertiesMessageProto;->internal_static_OriginClientPropertiesMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 46
    .line 47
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MROriginClientPropertiesMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MROriginClientPropertiesMessageProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
