.class public final Lcom/apple/android/music/remoteclient/generated/MRDisabledReasonProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "\n\u0016MRDisabledReason.proto*`\n\u0016DisabledReasonProtobuf\u0012\u000b\n\u0007Unknown\u0010\u0000\u0012\u000e\n\nAdPlayback\u0010\u0001\u0012\u0014\n\u0010SkipLimitReached\u0010\u0002\u0012\u0013\n\u000fInvalidAdRanges\u0010\u0003BI\n.com.apple.android.music.remoteclient.generatedB\u0015MRDisabledReasonProtoP\u0001"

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
    new-array v1, v1, [Lcom/google/protobuf/q$h;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRDisabledReasonProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 15
    .line 16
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRDisabledReasonProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRDisabledReasonProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
