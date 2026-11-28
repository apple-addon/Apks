.class public final Lcom/apple/android/music/remoteclient/generated/MRSupportedCommandsProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_SupportedCommandsProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SupportedCommandsProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "\n\u0019MRSupportedCommands.proto\u001a\u0013MRCommandInfo.proto\"K\n\u0019SupportedCommandsProtobuf\u0012.\n\u0010supportedCommand\u0018\u0001 \u0003(\u000b2\u0014.CommandInfoProtobufBL\n.com.apple.android.music.remoteclient.generatedB\u0018MRSupportedCommandsProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    filled-new-array {v1}, [Lcom/google/protobuf/q$h;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSupportedCommandsProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSupportedCommandsProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 35
    .line 36
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRSupportedCommandsProto;->internal_static_SupportedCommandsProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 37
    .line 38
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 39
    .line 40
    const-string v2, "SupportedCommand"

    .line 41
    .line 42
    filled-new-array {v2}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRSupportedCommandsProto;->internal_static_SupportedCommandsProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 50
    .line 51
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 52
    .line 53
    .line 54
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRSupportedCommandsProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRSupportedCommandsProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
