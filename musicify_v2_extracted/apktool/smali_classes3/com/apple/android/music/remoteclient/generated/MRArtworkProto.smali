.class public final Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_DataArtworkProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_DataArtworkProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_RemoteArtworkProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_RemoteArtworkProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const-string v0, "\n\u000fMRArtwork.proto\"6\n\u0013DataArtworkProtobuf\u0012\u000c\n\u0004type\u0018\u0001 \u0001(\t\u0012\u0011\n\timageData\u0018\u0002 \u0001(\u000c\"_\n\u0015RemoteArtworkProtobuf\u0012\u000c\n\u0004type\u0018\u0001 \u0001(\t\u0012\u0018\n\u0010artworkURLString\u0018\u0002 \u0001(\t\u0012\u001e\n\u0016artworkURLTemplateData\u0018\u0003 \u0001(\u000cBB\n.com.apple.android.music.remoteclient.generatedB\u000eMRArtworkProtoP\u0001"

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;->internal_static_DataArtworkProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 31
    .line 32
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 33
    .line 34
    const-string v2, "ImageData"

    .line 35
    .line 36
    const-string v3, "Type"

    .line 37
    .line 38
    filled-new-array {v3, v2}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;->internal_static_DataArtworkProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const/4 v1, 0x1

    .line 56
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 61
    .line 62
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;->internal_static_RemoteArtworkProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 63
    .line 64
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 65
    .line 66
    const-string v2, "ArtworkURLString"

    .line 67
    .line 68
    const-string v4, "ArtworkURLTemplateData"

    .line 69
    .line 70
    filled-new-array {v3, v2, v4}, [Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;->internal_static_RemoteArtworkProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 78
    .line 79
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
