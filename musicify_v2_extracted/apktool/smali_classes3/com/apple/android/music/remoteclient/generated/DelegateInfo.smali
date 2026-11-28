.class public final Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/DelegateInfoOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;,
        Lcom/apple/android/music/remoteclient/generated/DelegateInfo$SystemReleaseType;,
        Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;
    }
.end annotation


# static fields
.field public static final ACCOUNTCAPABILITIES_FIELD_NUMBER:I = 0xa

.field public static final ACCOUNTID_FIELD_NUMBER:I = 0x2

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

.field public static final DELEGATEINFOID_FIELD_NUMBER:I = 0x1

.field public static final DEVICEGUID_FIELD_NUMBER:I = 0x4

.field public static final DEVICENAME_FIELD_NUMBER:I = 0x5

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/DelegateInfo;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PRIVATELISTENINGENABLED_FIELD_NUMBER:I = 0x9

.field public static final REQUESTUSERAGENT_FIELD_NUMBER:I = 0x7

.field public static final SYSTEMRELEASETYPE_FIELD_NUMBER:I = 0x6

.field public static final TIMEZONENAME_FIELD_NUMBER:I = 0x8

.field public static final UUID_FIELD_NUMBER:I = 0x3

.field private static final accountCapabilities_converter_:Lcom/google/protobuf/K$h$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$h$a<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J


# instance fields
.field private accountCapabilities_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private accountID_:J

.field private bitField0_:I

.field private delegateInfoID_:J

.field private volatile deviceGUID_:Ljava/lang/Object;

.field private volatile deviceName_:Ljava/lang/Object;

.field private memoizedIsInitialized:B

.field private privateListeningEnabled_:Z

.field private volatile requestUserAgent_:Ljava/lang/Object;

.field private systemReleaseType_:I

.field private volatile timeZoneName_:Ljava/lang/Object;

.field private volatile uuid_:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_converter_:Lcom/google/protobuf/K$h$a;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    .line 14
    .line 15
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$2;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$2;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 21
    .line 22
    return-void
.end method

.method private constructor <init>()V
    .locals 3

    .line 13
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    const-wide/16 v0, 0x0

    .line 14
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->delegateInfoID_:J

    .line 15
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountID_:J

    .line 16
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->uuid_:Ljava/lang/Object;

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceGUID_:Ljava/lang/Object;

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceName_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 19
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->systemReleaseType_:I

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->requestUserAgent_:Ljava/lang/Object;

    .line 21
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->timeZoneName_:Ljava/lang/Object;

    .line 22
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->privateListeningEnabled_:Z

    const/4 v2, -0x1

    .line 23
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->memoizedIsInitialized:B

    .line 24
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->uuid_:Ljava/lang/Object;

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceGUID_:Ljava/lang/Object;

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceName_:Ljava/lang/Object;

    .line 27
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->systemReleaseType_:I

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->requestUserAgent_:Ljava/lang/Object;

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->timeZoneName_:Ljava/lang/Object;

    .line 30
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;-><init>(Lcom/google/protobuf/I$b;)V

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

    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->delegateInfoID_:J

    .line 4
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountID_:J

    .line 5
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->uuid_:Ljava/lang/Object;

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceGUID_:Ljava/lang/Object;

    .line 7
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceName_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->systemReleaseType_:I

    .line 9
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->requestUserAgent_:Ljava/lang/Object;

    .line 10
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->timeZoneName_:Ljava/lang/Object;

    .line 11
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->privateListeningEnabled_:Z

    const/4 p1, -0x1

    .line 12
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceGUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->requestUserAgent_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->timeZoneName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->uuid_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_DelegateInfo_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountID_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j(ILcom/apple/android/music/remoteclient/generated/DelegateInfo;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->delegateInfoID_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceGUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->privateListeningEnabled_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->toBuilder()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->toBuilder()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic o(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->requestUserAgent_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic p(ILcom/apple/android/music/remoteclient/generated/DelegateInfo;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->systemReleaseType_:I

    .line 2
    .line 3
    return-void
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/DelegateInfo;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic q(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->timeZoneName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic r(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->uuid_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic s()Lcom/google/protobuf/K$h$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_converter_:Lcom/google/protobuf/K$h$a;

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
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDelegateInfoID()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDelegateInfoID()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDelegateInfoID()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDelegateInfoID()J

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDelegateInfoID()J

    .line 39
    .line 40
    .line 41
    move-result-wide v4

    .line 42
    cmp-long v1, v1, v4

    .line 43
    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    return v3

    .line 47
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasAccountID()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasAccountID()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eq v1, v2, :cond_4

    .line 56
    .line 57
    return v3

    .line 58
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasAccountID()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_5

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getAccountID()J

    .line 65
    .line 66
    .line 67
    move-result-wide v1

    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getAccountID()J

    .line 69
    .line 70
    .line 71
    move-result-wide v4

    .line 72
    cmp-long v1, v1, v4

    .line 73
    .line 74
    if-eqz v1, :cond_5

    .line 75
    .line 76
    return v3

    .line 77
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasUuid()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasUuid()Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eq v1, v2, :cond_6

    .line 86
    .line 87
    return v3

    .line 88
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasUuid()Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_7

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getUuid()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getUuid()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-nez v1, :cond_7

    .line 107
    .line 108
    return v3

    .line 109
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDeviceGUID()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDeviceGUID()Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-eq v1, v2, :cond_8

    .line 118
    .line 119
    return v3

    .line 120
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDeviceGUID()Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_9

    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDeviceGUID()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDeviceGUID()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-nez v1, :cond_9

    .line 139
    .line 140
    return v3

    .line 141
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDeviceName()Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDeviceName()Z

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    if-eq v1, v2, :cond_a

    .line 150
    .line 151
    return v3

    .line 152
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDeviceName()Z

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    if-eqz v1, :cond_b

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDeviceName()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDeviceName()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    if-nez v1, :cond_b

    .line 171
    .line 172
    return v3

    .line 173
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasSystemReleaseType()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasSystemReleaseType()Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-eq v1, v2, :cond_c

    .line 182
    .line 183
    return v3

    .line 184
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasSystemReleaseType()Z

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    if-eqz v1, :cond_d

    .line 189
    .line 190
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->systemReleaseType_:I

    .line 191
    .line 192
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->systemReleaseType_:I

    .line 193
    .line 194
    if-eq v1, v2, :cond_d

    .line 195
    .line 196
    return v3

    .line 197
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasRequestUserAgent()Z

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasRequestUserAgent()Z

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    if-eq v1, v2, :cond_e

    .line 206
    .line 207
    return v3

    .line 208
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasRequestUserAgent()Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-eqz v1, :cond_f

    .line 213
    .line 214
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getRequestUserAgent()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getRequestUserAgent()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-nez v1, :cond_f

    .line 227
    .line 228
    return v3

    .line 229
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasTimeZoneName()Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasTimeZoneName()Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    if-eq v1, v2, :cond_10

    .line 238
    .line 239
    return v3

    .line 240
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasTimeZoneName()Z

    .line 241
    .line 242
    .line 243
    move-result v1

    .line 244
    if-eqz v1, :cond_11

    .line 245
    .line 246
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getTimeZoneName()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getTimeZoneName()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-nez v1, :cond_11

    .line 259
    .line 260
    return v3

    .line 261
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasPrivateListeningEnabled()Z

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasPrivateListeningEnabled()Z

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    if-eq v1, v2, :cond_12

    .line 270
    .line 271
    return v3

    .line 272
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasPrivateListeningEnabled()Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-eqz v1, :cond_13

    .line 277
    .line 278
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getPrivateListeningEnabled()Z

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getPrivateListeningEnabled()Z

    .line 283
    .line 284
    .line 285
    move-result v2

    .line 286
    if-eq v1, v2, :cond_13

    .line 287
    .line 288
    return v3

    .line 289
    :cond_13
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 290
    .line 291
    iget-object v2, p1, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 292
    .line 293
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    if-nez v1, :cond_14

    .line 298
    .line 299
    return v3

    .line 300
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result p0

    .line 312
    if-nez p0, :cond_15

    .line 313
    .line 314
    return v3

    .line 315
    :cond_15
    return v0
.end method

.method public getAccountCapabilities(I)Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_converter_:Lcom/google/protobuf/K$h$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/google/protobuf/K$h$a;->convert(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;

    .line 16
    .line 17
    return-object p0
.end method

.method public getAccountCapabilitiesCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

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

.method public getAccountCapabilitiesList()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/protobuf/K$h;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 4
    .line 5
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_converter_:Lcom/google/protobuf/K$h$a;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/K$h;-><init>(Ljava/util/List;Lcom/google/protobuf/K$h$a;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public getAccountID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    move-result-object p0

    return-object p0
.end method

.method public getDelegateInfoID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->delegateInfoID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDeviceGUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceGUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceGUID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getDeviceGUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceGUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceGUID_:Ljava/lang/Object;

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

.method public getDeviceName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getDeviceNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceName_:Ljava/lang/Object;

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
            "Lcom/apple/android/music/remoteclient/generated/DelegateInfo;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPrivateListeningEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->privateListeningEnabled_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getRequestUserAgent()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->requestUserAgent_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->requestUserAgent_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getRequestUserAgentBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->requestUserAgent_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->requestUserAgent_:Ljava/lang/Object;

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
    .locals 6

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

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
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->delegateInfoID_:J

    .line 15
    .line 16
    invoke-static {v1, v3, v4}, Lcom/google/protobuf/k;->m(IJ)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move v0, v2

    .line 22
    :goto_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    and-int/2addr v1, v3

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iget-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountID_:J

    .line 29
    .line 30
    invoke-static {v3, v4, v5}, Lcom/google/protobuf/k;->t(IJ)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/2addr v0, v1

    .line 35
    :cond_2
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 36
    .line 37
    const/4 v3, 0x4

    .line 38
    and-int/2addr v1, v3

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->uuid_:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-static {v1, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    add-int/2addr v0, v1

    .line 49
    :cond_3
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 50
    .line 51
    const/16 v4, 0x8

    .line 52
    .line 53
    and-int/2addr v1, v4

    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceGUID_:Ljava/lang/Object;

    .line 57
    .line 58
    invoke-static {v3, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    add-int/2addr v0, v1

    .line 63
    :cond_4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 64
    .line 65
    and-int/lit8 v1, v1, 0x10

    .line 66
    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    const/4 v1, 0x5

    .line 70
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceName_:Ljava/lang/Object;

    .line 71
    .line 72
    invoke-static {v1, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    add-int/2addr v0, v1

    .line 77
    :cond_5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 78
    .line 79
    and-int/lit8 v1, v1, 0x20

    .line 80
    .line 81
    if-eqz v1, :cond_6

    .line 82
    .line 83
    const/4 v1, 0x6

    .line 84
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->systemReleaseType_:I

    .line 85
    .line 86
    invoke-static {v1, v3}, Lcom/google/protobuf/k;->f(II)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    add-int/2addr v0, v1

    .line 91
    :cond_6
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 92
    .line 93
    and-int/lit8 v1, v1, 0x40

    .line 94
    .line 95
    if-eqz v1, :cond_7

    .line 96
    .line 97
    const/4 v1, 0x7

    .line 98
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->requestUserAgent_:Ljava/lang/Object;

    .line 99
    .line 100
    invoke-static {v1, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    add-int/2addr v0, v1

    .line 105
    :cond_7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 106
    .line 107
    and-int/lit16 v1, v1, 0x80

    .line 108
    .line 109
    if-eqz v1, :cond_8

    .line 110
    .line 111
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->timeZoneName_:Ljava/lang/Object;

    .line 112
    .line 113
    invoke-static {v4, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    add-int/2addr v0, v1

    .line 118
    :cond_8
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 119
    .line 120
    and-int/lit16 v1, v1, 0x100

    .line 121
    .line 122
    if-eqz v1, :cond_9

    .line 123
    .line 124
    const/16 v1, 0x9

    .line 125
    .line 126
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    add-int/2addr v0, v1

    .line 131
    :cond_9
    move v1, v2

    .line 132
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 133
    .line 134
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    if-ge v2, v3, :cond_a

    .line 139
    .line 140
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 141
    .line 142
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    check-cast v3, Ljava/lang/Integer;

    .line 147
    .line 148
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    invoke-static {v3}, Lcom/google/protobuf/k;->l(I)I

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    add-int/2addr v1, v3

    .line 157
    add-int/lit8 v2, v2, 0x1

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_a
    add-int/2addr v0, v1

    .line 161
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 162
    .line 163
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    add-int/2addr v1, v0

    .line 168
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v0}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    add-int/2addr v0, v1

    .line 177
    iput v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 178
    .line 179
    return v0
.end method

.method public getSystemReleaseType()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$SystemReleaseType;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->systemReleaseType_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$SystemReleaseType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/DelegateInfo$SystemReleaseType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$SystemReleaseType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/DelegateInfo$SystemReleaseType;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getTimeZoneName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->timeZoneName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->timeZoneName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getTimeZoneNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->timeZoneName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->timeZoneName_:Ljava/lang/Object;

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

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUuid()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->uuid_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->uuid_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getUuidBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->uuid_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->uuid_:Ljava/lang/Object;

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

.method public hasAccountID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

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

.method public hasDelegateInfoID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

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

.method public hasDeviceGUID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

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

.method public hasDeviceName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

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

.method public hasPrivateListeningEnabled()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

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

.method public hasRequestUserAgent()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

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

.method public hasSystemReleaseType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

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

.method public hasTimeZoneName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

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

.method public hasUuid()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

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
    .locals 5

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDelegateInfoID()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDelegateInfoID()J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasAccountID()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getAccountID()J

    .line 54
    .line 55
    .line 56
    move-result-wide v3

    .line 57
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasUuid()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getUuid()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDeviceGUID()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDeviceGUID()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasDeviceName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getDeviceName()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasSystemReleaseType()Z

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
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->systemReleaseType_:I

    .line 142
    .line 143
    add-int/2addr v0, v1

    .line 144
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasRequestUserAgent()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getRequestUserAgent()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    add-int/2addr v0, v1

    .line 166
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasTimeZoneName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getTimeZoneName()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    add-int/2addr v0, v1

    .line 189
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->hasPrivateListeningEnabled()Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-eqz v1, :cond_9

    .line 194
    .line 195
    const/16 v1, 0x25

    .line 196
    .line 197
    const/16 v3, 0x9

    .line 198
    .line 199
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getPrivateListeningEnabled()Z

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    add-int/2addr v0, v1

    .line 212
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getAccountCapabilitiesCount()I

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    if-lez v1, :cond_a

    .line 217
    .line 218
    const/16 v1, 0x25

    .line 219
    .line 220
    const/16 v3, 0xa

    .line 221
    .line 222
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 227
    .line 228
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    add-int/2addr v0, v1

    .line 233
    :cond_a
    mul-int/lit8 v0, v0, 0x1d

    .line 234
    .line 235
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    add-int/2addr v1, v0

    .line 244
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 245
    .line 246
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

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
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->memoizedIsInitialized:B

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
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->newBuilder()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->toBuilder()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->toBuilder()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->delegateInfoID_:J

    .line 8
    .line 9
    invoke-virtual {p1, v1, v2, v3}, Lcom/google/protobuf/k;->T(IJ)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountID_:J

    .line 19
    .line 20
    invoke-virtual {p1, v1, v2, v3}, Lcom/google/protobuf/k;->T(IJ)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    and-int/2addr v0, v1

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 v0, 0x3

    .line 30
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->uuid_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v0, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 36
    .line 37
    const/16 v2, 0x8

    .line 38
    .line 39
    and-int/2addr v0, v2

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceGUID_:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_3
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 48
    .line 49
    and-int/lit8 v0, v0, 0x10

    .line 50
    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    const/4 v0, 0x5

    .line 54
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->deviceName_:Ljava/lang/Object;

    .line 55
    .line 56
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 60
    .line 61
    and-int/lit8 v0, v0, 0x20

    .line 62
    .line 63
    if-eqz v0, :cond_5

    .line 64
    .line 65
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->systemReleaseType_:I

    .line 66
    .line 67
    const/4 v1, 0x6

    .line 68
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 69
    .line 70
    .line 71
    :cond_5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 72
    .line 73
    and-int/lit8 v0, v0, 0x40

    .line 74
    .line 75
    if-eqz v0, :cond_6

    .line 76
    .line 77
    const/4 v0, 0x7

    .line 78
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->requestUserAgent_:Ljava/lang/Object;

    .line 79
    .line 80
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_6
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 84
    .line 85
    and-int/lit16 v0, v0, 0x80

    .line 86
    .line 87
    if-eqz v0, :cond_7

    .line 88
    .line 89
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->timeZoneName_:Ljava/lang/Object;

    .line 90
    .line 91
    invoke-static {p1, v2, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->bitField0_:I

    .line 95
    .line 96
    and-int/lit16 v0, v0, 0x100

    .line 97
    .line 98
    if-eqz v0, :cond_8

    .line 99
    .line 100
    const/16 v0, 0x9

    .line 101
    .line 102
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->privateListeningEnabled_:Z

    .line 103
    .line 104
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->x(IZ)V

    .line 105
    .line 106
    .line 107
    :cond_8
    const/4 v0, 0x0

    .line 108
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 109
    .line 110
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-ge v0, v1, :cond_9

    .line 115
    .line 116
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->accountCapabilities_:Ljava/util/List;

    .line 117
    .line 118
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Ljava/lang/Integer;

    .line 123
    .line 124
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    const/16 v2, 0xa

    .line 129
    .line 130
    invoke-virtual {p1, v2, v1}, Lcom/google/protobuf/k;->H(II)V

    .line 131
    .line 132
    .line 133
    add-int/lit8 v0, v0, 0x1

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 141
    .line 142
    .line 143
    return-void
.end method
