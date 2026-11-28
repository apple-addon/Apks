.class public final Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;
    }
.end annotation


# static fields
.field public static final CAPABILITIES_FIELD_NUMBER:I = 0x1

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

.field public static final ENDPOINTUID_FIELD_NUMBER:I = 0x3

.field public static final OUTPUTDEVICEUID_FIELD_NUMBER:I = 0x4

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final serialVersionUID:J


# instance fields
.field private bitField0_:I

.field private capabilities_:Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;

.field private volatile endpointUID_:Ljava/lang/Object;

.field private memoizedIsInitialized:B

.field private volatile outputDeviceUID_:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 6
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    .line 7
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->endpointUID_:Ljava/lang/Object;

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->outputDeviceUID_:Ljava/lang/Object;

    const/4 v1, -0x1

    .line 9
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->memoizedIsInitialized:B

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->endpointUID_:Ljava/lang/Object;

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->outputDeviceUID_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$b;)V
    .locals 0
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

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->endpointUID_:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->outputDeviceUID_:Ljava/lang/Object;

    const/4 p1, -0x1

    .line 5
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->bitField0_:I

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

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->endpointUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->outputDeviceUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->capabilities_:Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->endpointUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->outputDeviceUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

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
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasCapabilities()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasCapabilities()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasCapabilities()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getCapabilities()Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getCapabilities()Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;->equals(Ljava/lang/Object;)Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasEndpointUID()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasEndpointUID()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasEndpointUID()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getEndpointUID()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getEndpointUID()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasOutputDeviceUID()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasOutputDeviceUID()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasOutputDeviceUID()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_7

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getOutputDeviceUID()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getOutputDeviceUID()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    if-nez p0, :cond_8

    .line 126
    .line 127
    return v3

    .line 128
    :cond_8
    return v0
.end method

.method public getCapabilities()Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->capabilities_:Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getCapabilitiesOrBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->capabilities_:Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getEndpointUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->endpointUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->endpointUID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getEndpointUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->endpointUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->endpointUID_:Ljava/lang/Object;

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

.method public getOutputDeviceUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->outputDeviceUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->outputDeviceUID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getOutputDeviceUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->outputDeviceUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->outputDeviceUID_:Ljava/lang/Object;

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

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSerializedSize()I
    .locals 3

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getCapabilities()Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;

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
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->bitField0_:I

    .line 24
    .line 25
    and-int/lit8 v1, v1, 0x2

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    const/4 v1, 0x3

    .line 30
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->endpointUID_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {v1, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    add-int/2addr v0, v1

    .line 37
    :cond_2
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->bitField0_:I

    .line 38
    .line 39
    const/4 v2, 0x4

    .line 40
    and-int/2addr v1, v2

    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->outputDeviceUID_:Ljava/lang/Object;

    .line 44
    .line 45
    invoke-static {v2, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    add-int/2addr v0, v1

    .line 50
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    add-int/2addr v1, v0

    .line 59
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 60
    .line 61
    return v1
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasCapabilities()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->bitField0_:I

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

.method public hasEndpointUID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->bitField0_:I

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

.method public hasOutputDeviceUID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasCapabilities()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getCapabilities()Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasEndpointUID()Z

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
    const/4 v3, 0x3

    .line 49
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getEndpointUID()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->hasOutputDeviceUID()Z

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
    const/4 v3, 0x4

    .line 71
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getOutputDeviceUID()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    add-int/2addr v0, v1

    .line 84
    :cond_3
    mul-int/lit8 v0, v0, 0x1d

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    add-int/2addr v1, v0

    .line 95
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 96
    .line 97
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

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
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->memoizedIsInitialized:B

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
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getCapabilities()Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->bitField0_:I

    .line 15
    .line 16
    and-int/lit8 v0, v0, 0x2

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->endpointUID_:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->bitField0_:I

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    and-int/2addr v0, v1

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->outputDeviceUID_:Ljava/lang/Object;

    .line 33
    .line 34
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method
