.class public final Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

.field public static final DISPLAYID_FIELD_NUMBER:I = 0x4

.field public static final DISPLAYNAME_FIELD_NUMBER:I = 0x5

.field public static final NOWPLAYINGINFO_FIELD_NUMBER:I = 0x1

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PLAYBACKQUEUECAPABILITIES_FIELD_NUMBER:I = 0x8

.field public static final PLAYBACKQUEUE_FIELD_NUMBER:I = 0x3

.field public static final PLAYBACKSTATETIMESTAMP_FIELD_NUMBER:I = 0xb

.field public static final PLAYBACKSTATE_FIELD_NUMBER:I = 0x6

.field public static final PLAYERPATH_FIELD_NUMBER:I = 0x9

.field public static final REQUEST_FIELD_NUMBER:I = 0xa

.field public static final SUPPORTEDCOMMANDS_FIELD_NUMBER:I = 0x2

.field private static final serialVersionUID:J


# instance fields
.field private bitField0_:I

.field private volatile displayID_:Ljava/lang/Object;

.field private volatile displayName_:Ljava/lang/Object;

.field private memoizedIsInitialized:B

.field private nowPlayingInfo_:Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

.field private playbackQueueCapabilities_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

.field private playbackQueue_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

.field private playbackStateTimestamp_:D

.field private playbackState_:I

.field private playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

.field private request_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

.field private supportedCommands_:Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 4

    .line 8
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    .line 9
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayID_:Ljava/lang/Object;

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayName_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 11
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackState_:I

    const-wide/16 v2, 0x0

    .line 12
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackStateTimestamp_:D

    const/4 v2, -0x1

    .line 13
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->memoizedIsInitialized:B

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayID_:Ljava/lang/Object;

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayName_:Ljava/lang/Object;

    .line 16
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackState_:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/I$b<",
            "*>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    .line 3
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayID_:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayName_:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackState_:I

    const-wide/16 v0, 0x0

    .line 6
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackStateTimestamp_:D

    const/4 p1, -0x1

    .line 7
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$000()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->nowPlayingInfo_:Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetStateMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackQueueCapabilities_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackQueue_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackStateTimestamp_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackState_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->request_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->supportedCommands_:Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    invoke-super {p0, p1}, Lcom/google/protobuf/a;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_1
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasNowPlayingInfo()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasNowPlayingInfo()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    if-eq v1, v2, :cond_2

    .line 26
    .line 27
    return v3

    .line 28
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasNowPlayingInfo()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getNowPlayingInfo()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getNowPlayingInfo()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_3

    .line 47
    .line 48
    return v3

    .line 49
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasSupportedCommands()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasSupportedCommands()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eq v1, v2, :cond_4

    .line 58
    .line 59
    return v3

    .line 60
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasSupportedCommands()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getSupportedCommands()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getSupportedCommands()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_5

    .line 79
    .line 80
    return v3

    .line 81
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackQueue()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackQueue()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eq v1, v2, :cond_6

    .line 90
    .line 91
    return v3

    .line 92
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackQueue()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_7

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-nez v1, :cond_7

    .line 111
    .line 112
    return v3

    .line 113
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasDisplayID()Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasDisplayID()Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eq v1, v2, :cond_8

    .line 122
    .line 123
    return v3

    .line 124
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasDisplayID()Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_9

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDisplayID()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDisplayID()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-nez v1, :cond_9

    .line 143
    .line 144
    return v3

    .line 145
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasDisplayName()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasDisplayName()Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-eq v1, v2, :cond_a

    .line 154
    .line 155
    return v3

    .line 156
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasDisplayName()Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_b

    .line 161
    .line 162
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDisplayName()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDisplayName()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-nez v1, :cond_b

    .line 175
    .line 176
    return v3

    .line 177
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackState()Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackState()Z

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-eq v1, v2, :cond_c

    .line 186
    .line 187
    return v3

    .line 188
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackState()Z

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-eqz v1, :cond_d

    .line 193
    .line 194
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackState_:I

    .line 195
    .line 196
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackState_:I

    .line 197
    .line 198
    if-eq v1, v2, :cond_d

    .line 199
    .line 200
    return v3

    .line 201
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackQueueCapabilities()Z

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackQueueCapabilities()Z

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-eq v1, v2, :cond_e

    .line 210
    .line 211
    return v3

    .line 212
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackQueueCapabilities()Z

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    if-eqz v1, :cond_f

    .line 217
    .line 218
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueueCapabilities()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueueCapabilities()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    if-nez v1, :cond_f

    .line 231
    .line 232
    return v3

    .line 233
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlayerPath()Z

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlayerPath()Z

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-eq v1, v2, :cond_10

    .line 242
    .line 243
    return v3

    .line 244
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlayerPath()Z

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    if-eqz v1, :cond_11

    .line 249
    .line 250
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->equals(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-nez v1, :cond_11

    .line 263
    .line 264
    return v3

    .line 265
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasRequest()Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasRequest()Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    if-eq v1, v2, :cond_12

    .line 274
    .line 275
    return v3

    .line 276
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasRequest()Z

    .line 277
    .line 278
    .line 279
    move-result v1

    .line 280
    if-eqz v1, :cond_13

    .line 281
    .line 282
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    if-nez v1, :cond_13

    .line 295
    .line 296
    return v3

    .line 297
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackStateTimestamp()Z

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackStateTimestamp()Z

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    if-eq v1, v2, :cond_14

    .line 306
    .line 307
    return v3

    .line 308
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackStateTimestamp()Z

    .line 309
    .line 310
    .line 311
    move-result v1

    .line 312
    if-eqz v1, :cond_15

    .line 313
    .line 314
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackStateTimestamp()D

    .line 315
    .line 316
    .line 317
    move-result-wide v1

    .line 318
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 319
    .line 320
    .line 321
    move-result-wide v1

    .line 322
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackStateTimestamp()D

    .line 323
    .line 324
    .line 325
    move-result-wide v4

    .line 326
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 327
    .line 328
    .line 329
    move-result-wide v4

    .line 330
    cmp-long v1, v1, v4

    .line 331
    .line 332
    if-eqz v1, :cond_15

    .line 333
    .line 334
    return v3

    .line 335
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 336
    .line 337
    .line 338
    move-result-object p0

    .line 339
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result p0

    .line 347
    if-nez p0, :cond_16

    .line 348
    .line 349
    return v3

    .line 350
    :cond_16
    return v0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDisplayID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayID_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getDisplayIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayID_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayID_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getDisplayName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getDisplayNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayName_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getNowPlayingInfo()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->nowPlayingInfo_:Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getNowPlayingInfoOrBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->nowPlayingInfo_:Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackQueue_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getPlaybackQueueCapabilities()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackQueueCapabilities_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getPlaybackQueueCapabilitiesOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackQueueCapabilities_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getPlaybackQueueOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackQueue_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getPlaybackState()Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackState_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getPlaybackStateTimestamp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackStateTimestamp_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getPlayerPathOrBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->request_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getRequestOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->request_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSerializedSize()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getNowPlayingInfo()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    :goto_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    and-int/2addr v1, v2

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getSupportedCommands()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v2, v1}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    add-int/2addr v0, v1

    .line 38
    :cond_2
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 39
    .line 40
    const/4 v2, 0x4

    .line 41
    and-int/2addr v1, v2

    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    const/4 v1, 0x3

    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-static {v1, v3}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    add-int/2addr v0, v1

    .line 54
    :cond_3
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 55
    .line 56
    const/16 v3, 0x8

    .line 57
    .line 58
    and-int/2addr v1, v3

    .line 59
    if-eqz v1, :cond_4

    .line 60
    .line 61
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayID_:Ljava/lang/Object;

    .line 62
    .line 63
    invoke-static {v2, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    add-int/2addr v0, v1

    .line 68
    :cond_4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 69
    .line 70
    and-int/lit8 v1, v1, 0x10

    .line 71
    .line 72
    if-eqz v1, :cond_5

    .line 73
    .line 74
    const/4 v1, 0x5

    .line 75
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayName_:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {v1, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    add-int/2addr v0, v1

    .line 82
    :cond_5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 83
    .line 84
    and-int/lit8 v1, v1, 0x20

    .line 85
    .line 86
    if-eqz v1, :cond_6

    .line 87
    .line 88
    const/4 v1, 0x6

    .line 89
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackState_:I

    .line 90
    .line 91
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->f(II)I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    add-int/2addr v0, v1

    .line 96
    :cond_6
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 97
    .line 98
    and-int/lit8 v1, v1, 0x40

    .line 99
    .line 100
    if-eqz v1, :cond_7

    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueueCapabilities()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-static {v3, v1}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    add-int/2addr v0, v1

    .line 111
    :cond_7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 112
    .line 113
    and-int/lit16 v1, v1, 0x80

    .line 114
    .line 115
    if-eqz v1, :cond_8

    .line 116
    .line 117
    const/16 v1, 0x9

    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    add-int/2addr v0, v1

    .line 128
    :cond_8
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 129
    .line 130
    and-int/lit16 v1, v1, 0x100

    .line 131
    .line 132
    if-eqz v1, :cond_9

    .line 133
    .line 134
    const/16 v1, 0xa

    .line 135
    .line 136
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    add-int/2addr v0, v1

    .line 145
    :cond_9
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 146
    .line 147
    and-int/lit16 v1, v1, 0x200

    .line 148
    .line 149
    if-eqz v1, :cond_a

    .line 150
    .line 151
    const/16 v1, 0xb

    .line 152
    .line 153
    invoke-static {v1}, Lcom/google/protobuf/k;->e(I)I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    add-int/2addr v0, v1

    .line 158
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    add-int/2addr v1, v0

    .line 167
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 168
    .line 169
    return v1
.end method

.method public getSupportedCommands()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->supportedCommands_:Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSupportedCommandsOrBuilder()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->supportedCommands_:Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasDisplayID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasDisplayName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x10

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasNowPlayingInfo()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public hasPlaybackQueue()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasPlaybackQueueCapabilities()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x40

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasPlaybackState()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x20

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasPlaybackStateTimestamp()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x200

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasPlayerPath()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x80

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasRequest()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x100

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasSupportedCommands()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    add-int/lit16 v0, v0, 0x30b

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasNowPlayingInfo()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/16 v2, 0x35

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x25

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getNowPlayingInfo()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasSupportedCommands()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    const/16 v1, 0x25

    .line 47
    .line 48
    const/4 v3, 0x2

    .line 49
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getSupportedCommands()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackQueue()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    const/16 v1, 0x25

    .line 69
    .line 70
    const/4 v3, 0x3

    .line 71
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->hashCode()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    add-int/2addr v0, v1

    .line 84
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasDisplayID()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_4

    .line 89
    .line 90
    const/16 v1, 0x25

    .line 91
    .line 92
    const/4 v3, 0x4

    .line 93
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDisplayID()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    add-int/2addr v0, v1

    .line 106
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasDisplayName()Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_5

    .line 111
    .line 112
    const/16 v1, 0x25

    .line 113
    .line 114
    const/4 v3, 0x5

    .line 115
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDisplayName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    add-int/2addr v0, v1

    .line 128
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackState()Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_6

    .line 133
    .line 134
    const/16 v1, 0x25

    .line 135
    .line 136
    const/4 v3, 0x6

    .line 137
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackState_:I

    .line 142
    .line 143
    add-int/2addr v0, v1

    .line 144
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackQueueCapabilities()Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-eqz v1, :cond_7

    .line 149
    .line 150
    const/16 v1, 0x25

    .line 151
    .line 152
    const/16 v3, 0x8

    .line 153
    .line 154
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueueCapabilities()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hashCode()I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    add-int/2addr v0, v1

    .line 167
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlayerPath()Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-eqz v1, :cond_8

    .line 172
    .line 173
    const/16 v1, 0x25

    .line 174
    .line 175
    const/16 v3, 0x9

    .line 176
    .line 177
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->hashCode()I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    add-int/2addr v0, v1

    .line 190
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasRequest()Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-eqz v1, :cond_9

    .line 195
    .line 196
    const/16 v1, 0x25

    .line 197
    .line 198
    const/16 v3, 0xa

    .line 199
    .line 200
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hashCode()I

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    add-int/2addr v0, v1

    .line 213
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackStateTimestamp()Z

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    if-eqz v1, :cond_a

    .line 218
    .line 219
    const/16 v1, 0x25

    .line 220
    .line 221
    const/16 v3, 0xb

    .line 222
    .line 223
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackStateTimestamp()D

    .line 228
    .line 229
    .line 230
    move-result-wide v1

    .line 231
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 232
    .line 233
    .line 234
    move-result-wide v1

    .line 235
    invoke-static {v1, v2}, Lcom/google/protobuf/K;->c(J)I

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    add-int/2addr v0, v1

    .line 240
    :cond_a
    mul-int/lit8 v0, v0, 0x1d

    .line 241
    .line 242
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    add-int/2addr v1, v0

    .line 251
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 252
    .line 253
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->internal_static_SetStateMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 3

    .line 1
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->memoizedIsInitialized:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasSupportedCommands()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getSupportedCommands()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;->isInitialized()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->memoizedIsInitialized:B

    .line 28
    .line 29
    return v2

    .line 30
    :cond_2
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->memoizedIsInitialized:B

    .line 31
    .line 32
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getNowPlayingInfo()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    and-int/2addr v0, v1

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getSupportedCommands()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 28
    .line 29
    const/4 v1, 0x4

    .line 30
    and-int/2addr v0, v1

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    const/4 v0, 0x3

    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 42
    .line 43
    const/16 v2, 0x8

    .line 44
    .line 45
    and-int/2addr v0, v2

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayID_:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 54
    .line 55
    and-int/lit8 v0, v0, 0x10

    .line 56
    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    const/4 v0, 0x5

    .line 60
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->displayName_:Ljava/lang/Object;

    .line 61
    .line 62
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :cond_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 66
    .line 67
    and-int/lit8 v0, v0, 0x20

    .line 68
    .line 69
    if-eqz v0, :cond_5

    .line 70
    .line 71
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackState_:I

    .line 72
    .line 73
    const/4 v1, 0x6

    .line 74
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 75
    .line 76
    .line 77
    :cond_5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 78
    .line 79
    and-int/lit8 v0, v0, 0x40

    .line 80
    .line 81
    if-eqz v0, :cond_6

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueueCapabilities()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p1, v2, v0}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 88
    .line 89
    .line 90
    :cond_6
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 91
    .line 92
    and-int/lit16 v0, v0, 0x80

    .line 93
    .line 94
    if-eqz v0, :cond_7

    .line 95
    .line 96
    const/16 v0, 0x9

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 103
    .line 104
    .line 105
    :cond_7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 106
    .line 107
    and-int/lit16 v0, v0, 0x100

    .line 108
    .line 109
    if-eqz v0, :cond_8

    .line 110
    .line 111
    const/16 v0, 0xa

    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 118
    .line 119
    .line 120
    :cond_8
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->bitField0_:I

    .line 121
    .line 122
    and-int/lit16 v0, v0, 0x200

    .line 123
    .line 124
    if-eqz v0, :cond_9

    .line 125
    .line 126
    const/16 v0, 0xb

    .line 127
    .line 128
    iget-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->playbackStateTimestamp_:D

    .line 129
    .line 130
    invoke-virtual {p1, v0, v1, v2}, Lcom/google/protobuf/k;->B(ID)V

    .line 131
    .line 132
    .line 133
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 138
    .line 139
    .line 140
    return-void
.end method
