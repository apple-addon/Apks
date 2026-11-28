.class public final Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final REQUESTBYIDENTIFIERS_FIELD_NUMBER:I = 0x2

.field public static final REQUESTBYRANGE_FIELD_NUMBER:I = 0x1

.field public static final REQUESTBYREQUEST_FIELD_NUMBER:I = 0x3

.field private static final serialVersionUID:J


# instance fields
.field private bitField0_:I

.field private memoizedIsInitialized:B

.field private requestByIdentifiers_:Z

.field private requestByRange_:Z

.field private requestByRequest_:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 7
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByRange_:Z

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByIdentifiers_:Z

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByRequest_:Z

    const/4 v0, -0x1

    .line 11
    iput-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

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

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByRange_:Z

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByIdentifiers_:Z

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByRequest_:Z

    const/4 p1, -0x1

    .line 6
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByIdentifiers_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByRange_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByRequest_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueCapabilitiesProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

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
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByRange()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByRange()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByRange()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getRequestByRange()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getRequestByRange()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eq v1, v2, :cond_3

    .line 43
    .line 44
    return v3

    .line 45
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByIdentifiers()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByIdentifiers()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eq v1, v2, :cond_4

    .line 54
    .line 55
    return v3

    .line 56
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByIdentifiers()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_5

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getRequestByIdentifiers()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getRequestByIdentifiers()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eq v1, v2, :cond_5

    .line 71
    .line 72
    return v3

    .line 73
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByRequest()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByRequest()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eq v1, v2, :cond_6

    .line 82
    .line 83
    return v3

    .line 84
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByRequest()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_7

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getRequestByRequest()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getRequestByRequest()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eq v1, v2, :cond_7

    .line 99
    .line 100
    return v3

    .line 101
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    if-nez p0, :cond_8

    .line 114
    .line 115
    return v3

    .line 116
    :cond_8
    return v0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRequestByIdentifiers()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByIdentifiers_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getRequestByRange()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByRange_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getRequestByRequest()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByRequest_:Z

    .line 2
    .line 3
    return p0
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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    :goto_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->bitField0_:I

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    and-int/2addr v1, v2

    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    add-int/2addr v0, v1

    .line 30
    :cond_2
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->bitField0_:I

    .line 31
    .line 32
    and-int/lit8 v1, v1, 0x4

    .line 33
    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    const/4 v1, 0x3

    .line 37
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    add-int/2addr v0, v1

    .line 42
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    add-int/2addr v1, v0

    .line 51
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 52
    .line 53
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

.method public hasRequestByIdentifiers()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->bitField0_:I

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

.method public hasRequestByRange()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->bitField0_:I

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

.method public hasRequestByRequest()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByRange()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getRequestByRange()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByIdentifiers()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getRequestByIdentifiers()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->hasRequestByRequest()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getRequestByRequest()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueCapabilitiesProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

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
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->memoizedIsInitialized:B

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
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf$Builder;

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByRange_:Z

    .line 8
    .line 9
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->x(IZ)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->bitField0_:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByIdentifiers_:Z

    .line 19
    .line 20
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->x(IZ)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->bitField0_:I

    .line 24
    .line 25
    and-int/lit8 v0, v0, 0x4

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 v0, 0x3

    .line 30
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->requestByRequest_:Z

    .line 31
    .line 32
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->x(IZ)V

    .line 33
    .line 34
    .line 35
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
