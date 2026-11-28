.class public final Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;,
        Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

.field public static final DETAILS_FIELD_NUMBER:I = 0x1

.field public static final FADEAUDIO_FIELD_NUMBER:I = 0x4

.field public static final MUTEUNTILFINISHED_FIELD_NUMBER:I = 0x8

.field public static final OUTPUTDEVICEUIDS_FIELD_NUMBER:I = 0x3

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PASSWORD_FIELD_NUMBER:I = 0x5

.field public static final SHOULDNOTPAUSEIFLASTDEVICEREMOVED_FIELD_NUMBER:I = 0x7

.field public static final SUPPRESSERRORDIALOG_FIELD_NUMBER:I = 0x6

.field public static final TYPE_FIELD_NUMBER:I = 0x2

.field private static final serialVersionUID:J


# instance fields
.field private bitField0_:I

.field private details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

.field private fadeAudio_:Z

.field private memoizedIsInitialized:B

.field private muteUntilFinished_:Z

.field private outputDeviceUIDs_:Lcom/google/protobuf/Q;

.field private volatile password_:Ljava/lang/Object;

.field private shouldNotPauseIfLastDeviceRemoved_:Z

.field private suppressErrorDialog_:Z

.field private type_:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 3

    .line 10
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    const/4 v0, 0x0

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->type_:I

    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->fadeAudio_:Z

    .line 13
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->password_:Ljava/lang/Object;

    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->suppressErrorDialog_:Z

    .line 15
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->shouldNotPauseIfLastDeviceRemoved_:Z

    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->muteUntilFinished_:Z

    const/4 v2, -0x1

    .line 17
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->memoizedIsInitialized:B

    .line 18
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->type_:I

    .line 19
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 20
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->password_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/I$b<",
            "*>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    const/4 p1, 0x0

    .line 3
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->type_:I

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->fadeAudio_:Z

    .line 5
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->password_:Ljava/lang/Object;

    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->suppressErrorDialog_:Z

    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->shouldNotPauseIfLastDeviceRemoved_:Z

    .line 8
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->muteUntilFinished_:Z

    const/4 p1, -0x1

    .line 9
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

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

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)Lcom/google/protobuf/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->password_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->fadeAudio_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->muteUntilFinished_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->internal_static_GroupTopologyModificationRequestProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Lcom/google/protobuf/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->password_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->shouldNotPauseIfLastDeviceRemoved_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->suppressErrorDialog_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->type_:I

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasDetails()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasDetails()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasDetails()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDetails()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDetails()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;->equals(Ljava/lang/Object;)Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasType()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasType()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasType()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->type_:I

    .line 67
    .line 68
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->type_:I

    .line 69
    .line 70
    if-eq v1, v2, :cond_5

    .line 71
    .line 72
    return v3

    .line 73
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getOutputDeviceUIDsList()Lcom/google/protobuf/w0;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getOutputDeviceUIDsList()Lcom/google/protobuf/w0;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-nez v1, :cond_6

    .line 86
    .line 87
    return v3

    .line 88
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasFadeAudio()Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasFadeAudio()Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eq v1, v2, :cond_7

    .line 97
    .line 98
    return v3

    .line 99
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasFadeAudio()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_8

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getFadeAudio()Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getFadeAudio()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eq v1, v2, :cond_8

    .line 114
    .line 115
    return v3

    .line 116
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasPassword()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasPassword()Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-eq v1, v2, :cond_9

    .line 125
    .line 126
    return v3

    .line 127
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasPassword()Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_a

    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getPassword()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getPassword()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-nez v1, :cond_a

    .line 146
    .line 147
    return v3

    .line 148
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasSuppressErrorDialog()Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasSuppressErrorDialog()Z

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    if-eq v1, v2, :cond_b

    .line 157
    .line 158
    return v3

    .line 159
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasSuppressErrorDialog()Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_c

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getSuppressErrorDialog()Z

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getSuppressErrorDialog()Z

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-eq v1, v2, :cond_c

    .line 174
    .line 175
    return v3

    .line 176
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasShouldNotPauseIfLastDeviceRemoved()Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasShouldNotPauseIfLastDeviceRemoved()Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    if-eq v1, v2, :cond_d

    .line 185
    .line 186
    return v3

    .line 187
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasShouldNotPauseIfLastDeviceRemoved()Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-eqz v1, :cond_e

    .line 192
    .line 193
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getShouldNotPauseIfLastDeviceRemoved()Z

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getShouldNotPauseIfLastDeviceRemoved()Z

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    if-eq v1, v2, :cond_e

    .line 202
    .line 203
    return v3

    .line 204
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasMuteUntilFinished()Z

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasMuteUntilFinished()Z

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    if-eq v1, v2, :cond_f

    .line 213
    .line 214
    return v3

    .line 215
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasMuteUntilFinished()Z

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    if-eqz v1, :cond_10

    .line 220
    .line 221
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getMuteUntilFinished()Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getMuteUntilFinished()Z

    .line 226
    .line 227
    .line 228
    move-result v2

    .line 229
    if-eq v1, v2, :cond_10

    .line 230
    .line 231
    return v3

    .line 232
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    if-nez p0, :cond_11

    .line 245
    .line 246
    return v3

    .line 247
    :cond_11
    return v0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDetails()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getDetailsOrBuilder()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getFadeAudio()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->fadeAudio_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getMuteUntilFinished()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->muteUntilFinished_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getOutputDeviceUIDs(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public getOutputDeviceUIDsBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/protobuf/Q;->t(I)Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getOutputDeviceUIDsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getOutputDeviceUIDsList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    return-object p0
.end method

.method public bridge synthetic getOutputDeviceUIDsList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getOutputDeviceUIDsList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPassword()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->password_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->password_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getPasswordBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->password_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->password_:Ljava/lang/Object;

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDetails()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move v0, v2

    .line 24
    :goto_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 25
    .line 26
    const/4 v3, 0x2

    .line 27
    and-int/2addr v1, v3

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->type_:I

    .line 31
    .line 32
    invoke-static {v3, v1}, Lcom/google/protobuf/k;->f(II)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    add-int/2addr v0, v1

    .line 37
    :cond_2
    move v1, v2

    .line 38
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 39
    .line 40
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-ge v2, v3, :cond_3

    .line 45
    .line 46
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 47
    .line 48
    invoke-interface {v3, v2}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-static {v3}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    add-int/2addr v1, v3

    .line 57
    add-int/lit8 v2, v2, 0x1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    add-int/2addr v0, v1

    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getOutputDeviceUIDsList()Lcom/google/protobuf/w0;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    add-int/2addr v1, v0

    .line 70
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 71
    .line 72
    const/4 v2, 0x4

    .line 73
    and-int/2addr v0, v2

    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    add-int/2addr v1, v0

    .line 81
    :cond_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 82
    .line 83
    const/16 v2, 0x8

    .line 84
    .line 85
    and-int/2addr v0, v2

    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    const/4 v0, 0x5

    .line 89
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->password_:Ljava/lang/Object;

    .line 90
    .line 91
    invoke-static {v0, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    add-int/2addr v1, v0

    .line 96
    :cond_5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 97
    .line 98
    and-int/lit8 v0, v0, 0x10

    .line 99
    .line 100
    if-eqz v0, :cond_6

    .line 101
    .line 102
    const/4 v0, 0x6

    .line 103
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    add-int/2addr v1, v0

    .line 108
    :cond_6
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 109
    .line 110
    and-int/lit8 v0, v0, 0x20

    .line 111
    .line 112
    if-eqz v0, :cond_7

    .line 113
    .line 114
    const/4 v0, 0x7

    .line 115
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    add-int/2addr v1, v0

    .line 120
    :cond_7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 121
    .line 122
    and-int/lit8 v0, v0, 0x40

    .line 123
    .line 124
    if-eqz v0, :cond_8

    .line 125
    .line 126
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    add-int/2addr v1, v0

    .line 131
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    add-int/2addr v0, v1

    .line 140
    iput v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 141
    .line 142
    return v0
.end method

.method public getShouldNotPauseIfLastDeviceRemoved()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->shouldNotPauseIfLastDeviceRemoved_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSuppressErrorDialog()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->suppressErrorDialog_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->type_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;->Unknown:Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;

    .line 10
    .line 11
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

.method public hasDetails()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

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

.method public hasFadeAudio()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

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

.method public hasMuteUntilFinished()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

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

.method public hasPassword()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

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

.method public hasShouldNotPauseIfLastDeviceRemoved()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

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

.method public hasSuppressErrorDialog()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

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

.method public hasType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasDetails()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDetails()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasType()Z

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
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->type_:I

    .line 54
    .line 55
    add-int/2addr v0, v1

    .line 56
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getOutputDeviceUIDsCount()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-lez v1, :cond_3

    .line 61
    .line 62
    const/16 v1, 0x25

    .line 63
    .line 64
    const/4 v3, 0x3

    .line 65
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getOutputDeviceUIDsList()Lcom/google/protobuf/w0;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    add-int/2addr v0, v1

    .line 78
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasFadeAudio()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_4

    .line 83
    .line 84
    const/16 v1, 0x25

    .line 85
    .line 86
    const/4 v3, 0x4

    .line 87
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getFadeAudio()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    add-int/2addr v0, v1

    .line 100
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasPassword()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_5

    .line 105
    .line 106
    const/16 v1, 0x25

    .line 107
    .line 108
    const/4 v3, 0x5

    .line 109
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getPassword()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    add-int/2addr v0, v1

    .line 122
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasSuppressErrorDialog()Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-eqz v1, :cond_6

    .line 127
    .line 128
    const/16 v1, 0x25

    .line 129
    .line 130
    const/4 v3, 0x6

    .line 131
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getSuppressErrorDialog()Z

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    add-int/2addr v0, v1

    .line 144
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasShouldNotPauseIfLastDeviceRemoved()Z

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
    const/4 v3, 0x7

    .line 153
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getShouldNotPauseIfLastDeviceRemoved()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    add-int/2addr v0, v1

    .line 166
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasMuteUntilFinished()Z

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    if-eqz v1, :cond_8

    .line 171
    .line 172
    const/16 v1, 0x25

    .line 173
    .line 174
    const/16 v3, 0x8

    .line 175
    .line 176
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getMuteUntilFinished()Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    add-int/2addr v0, v1

    .line 189
    :cond_8
    mul-int/lit8 v0, v0, 0x1d

    .line 190
    .line 191
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    add-int/2addr v1, v0

    .line 200
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 201
    .line 202
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->internal_static_GroupTopologyModificationRequestProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 2

    .line 1
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->memoizedIsInitialized:B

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
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDetails()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    and-int/2addr v0, v1

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->type_:I

    .line 21
    .line 22
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 23
    .line 24
    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-ge v0, v1, :cond_2

    .line 33
    .line 34
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 35
    .line 36
    invoke-interface {v1, v0}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const/4 v2, 0x3

    .line 41
    invoke-static {p1, v2, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    add-int/lit8 v0, v0, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 48
    .line 49
    const/4 v1, 0x4

    .line 50
    and-int/2addr v0, v1

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    iget-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->fadeAudio_:Z

    .line 54
    .line 55
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->x(IZ)V

    .line 56
    .line 57
    .line 58
    :cond_3
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 59
    .line 60
    const/16 v1, 0x8

    .line 61
    .line 62
    and-int/2addr v0, v1

    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    const/4 v0, 0x5

    .line 66
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->password_:Ljava/lang/Object;

    .line 67
    .line 68
    invoke-static {p1, v0, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 72
    .line 73
    and-int/lit8 v0, v0, 0x10

    .line 74
    .line 75
    if-eqz v0, :cond_5

    .line 76
    .line 77
    const/4 v0, 0x6

    .line 78
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->suppressErrorDialog_:Z

    .line 79
    .line 80
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 81
    .line 82
    .line 83
    :cond_5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 84
    .line 85
    and-int/lit8 v0, v0, 0x20

    .line 86
    .line 87
    if-eqz v0, :cond_6

    .line 88
    .line 89
    const/4 v0, 0x7

    .line 90
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->shouldNotPauseIfLastDeviceRemoved_:Z

    .line 91
    .line 92
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 93
    .line 94
    .line 95
    :cond_6
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->bitField0_:I

    .line 96
    .line 97
    and-int/lit8 v0, v0, 0x40

    .line 98
    .line 99
    if-eqz v0, :cond_7

    .line 100
    .line 101
    iget-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->muteUntilFinished_:Z

    .line 102
    .line 103
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->x(IZ)V

    .line 104
    .line 105
    .line 106
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method
