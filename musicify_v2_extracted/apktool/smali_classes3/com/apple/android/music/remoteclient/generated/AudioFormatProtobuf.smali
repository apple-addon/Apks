.class public final Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;,
        Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;,
        Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;
    }
.end annotation


# static fields
.field public static final AUDIOCHANNELLAYOUTDESCRIPTION_FIELD_NUMBER:I = 0x9

.field public static final BITDEPTH_FIELD_NUMBER:I = 0x4

.field public static final BITRATE_FIELD_NUMBER:I = 0x2

.field public static final CHANNELLAYOUT_FIELD_NUMBER:I = 0x8

.field public static final CODEC_FIELD_NUMBER:I = 0x5

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

.field public static final GROUPID_FIELD_NUMBER:I = 0xa

.field public static final MULTICHANNEL_FIELD_NUMBER:I = 0x7

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final RENDERINGMODE_FIELD_NUMBER:I = 0xc

.field public static final SAMPLERATE_FIELD_NUMBER:I = 0x3

.field public static final SPATIALIZED_FIELD_NUMBER:I = 0x6

.field public static final STABLEVARIANTID_FIELD_NUMBER:I = 0xb

.field public static final TIER_FIELD_NUMBER:I = 0x1

.field private static final serialVersionUID:J


# instance fields
.field private volatile audioChannelLayoutDescription_:Ljava/lang/Object;

.field private bitDepth_:J

.field private bitField0_:I

.field private bitrate_:J

.field private channelLayout_:I

.field private codec_:I

.field private volatile groupID_:Ljava/lang/Object;

.field private memoizedIsInitialized:B

.field private multiChannel_:Z

.field private renderingMode_:I

.field private sampleRate_:J

.field private spatialized_:Z

.field private volatile stableVariantID_:Ljava/lang/Object;

.field private tier_:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 3

    .line 16
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->tier_:I

    const-wide/16 v1, 0x0

    .line 18
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitrate_:J

    .line 19
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->sampleRate_:J

    .line 20
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitDepth_:J

    .line 21
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->codec_:I

    .line 22
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->spatialized_:Z

    .line 23
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->multiChannel_:Z

    .line 24
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->channelLayout_:I

    .line 25
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 26
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->groupID_:Ljava/lang/Object;

    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->stableVariantID_:Ljava/lang/Object;

    .line 28
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->renderingMode_:I

    const/4 v2, -0x1

    .line 29
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->memoizedIsInitialized:B

    .line 30
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->tier_:I

    .line 31
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 32
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->groupID_:Ljava/lang/Object;

    .line 33
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->stableVariantID_:Ljava/lang/Object;

    .line 34
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->renderingMode_:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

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

    const/4 p1, 0x0

    .line 3
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->tier_:I

    const-wide/16 v0, 0x0

    .line 4
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitrate_:J

    .line 5
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->sampleRate_:J

    .line 6
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitDepth_:J

    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->codec_:I

    .line 8
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->spatialized_:Z

    .line 9
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->multiChannel_:Z

    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->channelLayout_:I

    .line 11
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->groupID_:Ljava/lang/Object;

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->stableVariantID_:Ljava/lang/Object;

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->renderingMode_:I

    const/4 p1, -0x1

    .line 15
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->groupID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->stableVariantID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitDepth_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_AudioFormatProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitrate_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->channelLayout_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->codec_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->groupID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->multiChannel_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic m(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->renderingMode_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->sampleRate_:J

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic o(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->spatialized_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic p(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->stableVariantID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic q(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->tier_:I

    .line 2
    .line 3
    return-void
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
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasTier()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasTier()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasTier()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->tier_:I

    .line 35
    .line 36
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->tier_:I

    .line 37
    .line 38
    if-eq v1, v2, :cond_3

    .line 39
    .line 40
    return v3

    .line 41
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasBitrate()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasBitrate()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eq v1, v2, :cond_4

    .line 50
    .line 51
    return v3

    .line 52
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasBitrate()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_5

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getBitrate()J

    .line 59
    .line 60
    .line 61
    move-result-wide v1

    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getBitrate()J

    .line 63
    .line 64
    .line 65
    move-result-wide v4

    .line 66
    cmp-long v1, v1, v4

    .line 67
    .line 68
    if-eqz v1, :cond_5

    .line 69
    .line 70
    return v3

    .line 71
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasSampleRate()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasSampleRate()Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eq v1, v2, :cond_6

    .line 80
    .line 81
    return v3

    .line 82
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasSampleRate()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_7

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getSampleRate()J

    .line 89
    .line 90
    .line 91
    move-result-wide v1

    .line 92
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getSampleRate()J

    .line 93
    .line 94
    .line 95
    move-result-wide v4

    .line 96
    cmp-long v1, v1, v4

    .line 97
    .line 98
    if-eqz v1, :cond_7

    .line 99
    .line 100
    return v3

    .line 101
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasBitDepth()Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasBitDepth()Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eq v1, v2, :cond_8

    .line 110
    .line 111
    return v3

    .line 112
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasBitDepth()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_9

    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getBitDepth()J

    .line 119
    .line 120
    .line 121
    move-result-wide v1

    .line 122
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getBitDepth()J

    .line 123
    .line 124
    .line 125
    move-result-wide v4

    .line 126
    cmp-long v1, v1, v4

    .line 127
    .line 128
    if-eqz v1, :cond_9

    .line 129
    .line 130
    return v3

    .line 131
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasCodec()Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasCodec()Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-eq v1, v2, :cond_a

    .line 140
    .line 141
    return v3

    .line 142
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasCodec()Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_b

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getCodec()I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getCodec()I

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasSpatialized()Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasSpatialized()Z

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    if-eq v1, v2, :cond_c

    .line 168
    .line 169
    return v3

    .line 170
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasSpatialized()Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_d

    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getSpatialized()Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getSpatialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasMultiChannel()Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasMultiChannel()Z

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    if-eq v1, v2, :cond_e

    .line 196
    .line 197
    return v3

    .line 198
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasMultiChannel()Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    if-eqz v1, :cond_f

    .line 203
    .line 204
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getMultiChannel()Z

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getMultiChannel()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasChannelLayout()Z

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasChannelLayout()Z

    .line 220
    .line 221
    .line 222
    move-result v2

    .line 223
    if-eq v1, v2, :cond_10

    .line 224
    .line 225
    return v3

    .line 226
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasChannelLayout()Z

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    if-eqz v1, :cond_11

    .line 231
    .line 232
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getChannelLayout()I

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getChannelLayout()I

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    if-eq v1, v2, :cond_11

    .line 241
    .line 242
    return v3

    .line 243
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasAudioChannelLayoutDescription()Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasAudioChannelLayoutDescription()Z

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    if-eq v1, v2, :cond_12

    .line 252
    .line 253
    return v3

    .line 254
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasAudioChannelLayoutDescription()Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-eqz v1, :cond_13

    .line 259
    .line 260
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getAudioChannelLayoutDescription()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getAudioChannelLayoutDescription()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    if-nez v1, :cond_13

    .line 273
    .line 274
    return v3

    .line 275
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasGroupID()Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasGroupID()Z

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    if-eq v1, v2, :cond_14

    .line 284
    .line 285
    return v3

    .line 286
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasGroupID()Z

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    if-eqz v1, :cond_15

    .line 291
    .line 292
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getGroupID()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getGroupID()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v1

    .line 304
    if-nez v1, :cond_15

    .line 305
    .line 306
    return v3

    .line 307
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasStableVariantID()Z

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasStableVariantID()Z

    .line 312
    .line 313
    .line 314
    move-result v2

    .line 315
    if-eq v1, v2, :cond_16

    .line 316
    .line 317
    return v3

    .line 318
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasStableVariantID()Z

    .line 319
    .line 320
    .line 321
    move-result v1

    .line 322
    if-eqz v1, :cond_17

    .line 323
    .line 324
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getStableVariantID()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getStableVariantID()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    if-nez v1, :cond_17

    .line 337
    .line 338
    return v3

    .line 339
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasRenderingMode()Z

    .line 340
    .line 341
    .line 342
    move-result v1

    .line 343
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasRenderingMode()Z

    .line 344
    .line 345
    .line 346
    move-result v2

    .line 347
    if-eq v1, v2, :cond_18

    .line 348
    .line 349
    return v3

    .line 350
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasRenderingMode()Z

    .line 351
    .line 352
    .line 353
    move-result v1

    .line 354
    if-eqz v1, :cond_19

    .line 355
    .line 356
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->renderingMode_:I

    .line 357
    .line 358
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->renderingMode_:I

    .line 359
    .line 360
    if-eq v1, v2, :cond_19

    .line 361
    .line 362
    return v3

    .line 363
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 368
    .line 369
    .line 370
    move-result-object p1

    .line 371
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result p0

    .line 375
    if-nez p0, :cond_1a

    .line 376
    .line 377
    return v3

    .line 378
    :cond_1a
    return v0
.end method

.method public getAudioChannelLayoutDescription()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->audioChannelLayoutDescription_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getAudioChannelLayoutDescriptionBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->audioChannelLayoutDescription_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->audioChannelLayoutDescription_:Ljava/lang/Object;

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

.method public getBitDepth()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitDepth_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getBitrate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitrate_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getChannelLayout()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->channelLayout_:I

    .line 2
    .line 3
    return p0
.end method

.method public getCodec()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->codec_:I

    .line 2
    .line 3
    return p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getGroupID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->groupID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->groupID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getGroupIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->groupID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->groupID_:Ljava/lang/Object;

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

.method public getMultiChannel()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->multiChannel_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRenderingMode()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->renderingMode_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->Unknown:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getSampleRate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->sampleRate_:J

    .line 2
    .line 3
    return-wide v0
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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->tier_:I

    .line 14
    .line 15
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->f(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitrate_:J

    .line 28
    .line 29
    invoke-static {v2, v3, v4}, Lcom/google/protobuf/k;->m(IJ)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_2
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    and-int/2addr v1, v2

    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    const/4 v1, 0x3

    .line 41
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->sampleRate_:J

    .line 42
    .line 43
    invoke-static {v1, v3, v4}, Lcom/google/protobuf/k;->m(IJ)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    add-int/2addr v0, v1

    .line 48
    :cond_3
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 49
    .line 50
    const/16 v3, 0x8

    .line 51
    .line 52
    and-int/2addr v1, v3

    .line 53
    if-eqz v1, :cond_4

    .line 54
    .line 55
    iget-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitDepth_:J

    .line 56
    .line 57
    invoke-static {v2, v4, v5}, Lcom/google/protobuf/k;->m(IJ)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 63
    .line 64
    and-int/lit8 v1, v1, 0x10

    .line 65
    .line 66
    if-eqz v1, :cond_5

    .line 67
    .line 68
    const/4 v1, 0x5

    .line 69
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->codec_:I

    .line 70
    .line 71
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->r(II)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    add-int/2addr v0, v1

    .line 76
    :cond_5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 77
    .line 78
    and-int/lit8 v1, v1, 0x20

    .line 79
    .line 80
    if-eqz v1, :cond_6

    .line 81
    .line 82
    const/4 v1, 0x6

    .line 83
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    add-int/2addr v0, v1

    .line 88
    :cond_6
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 89
    .line 90
    and-int/lit8 v1, v1, 0x40

    .line 91
    .line 92
    if-eqz v1, :cond_7

    .line 93
    .line 94
    const/4 v1, 0x7

    .line 95
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    add-int/2addr v0, v1

    .line 100
    :cond_7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 101
    .line 102
    and-int/lit16 v1, v1, 0x80

    .line 103
    .line 104
    if-eqz v1, :cond_8

    .line 105
    .line 106
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->channelLayout_:I

    .line 107
    .line 108
    invoke-static {v3, v1}, Lcom/google/protobuf/k;->r(II)I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    add-int/2addr v0, v1

    .line 113
    :cond_8
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 114
    .line 115
    and-int/lit16 v1, v1, 0x100

    .line 116
    .line 117
    if-eqz v1, :cond_9

    .line 118
    .line 119
    const/16 v1, 0x9

    .line 120
    .line 121
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 122
    .line 123
    invoke-static {v1, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    add-int/2addr v0, v1

    .line 128
    :cond_9
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 129
    .line 130
    and-int/lit16 v1, v1, 0x200

    .line 131
    .line 132
    if-eqz v1, :cond_a

    .line 133
    .line 134
    const/16 v1, 0xa

    .line 135
    .line 136
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->groupID_:Ljava/lang/Object;

    .line 137
    .line 138
    invoke-static {v1, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    add-int/2addr v0, v1

    .line 143
    :cond_a
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 144
    .line 145
    and-int/lit16 v1, v1, 0x400

    .line 146
    .line 147
    if-eqz v1, :cond_b

    .line 148
    .line 149
    const/16 v1, 0xb

    .line 150
    .line 151
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->stableVariantID_:Ljava/lang/Object;

    .line 152
    .line 153
    invoke-static {v1, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    add-int/2addr v0, v1

    .line 158
    :cond_b
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 159
    .line 160
    and-int/lit16 v1, v1, 0x800

    .line 161
    .line 162
    if-eqz v1, :cond_c

    .line 163
    .line 164
    const/16 v1, 0xc

    .line 165
    .line 166
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->renderingMode_:I

    .line 167
    .line 168
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->f(II)I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    add-int/2addr v0, v1

    .line 173
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    add-int/2addr v1, v0

    .line 182
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 183
    .line 184
    return v1
.end method

.method public getSpatialized()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->spatialized_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getStableVariantID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->stableVariantID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->stableVariantID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getStableVariantIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->stableVariantID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->stableVariantID_:Ljava/lang/Object;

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

.method public getTier()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->tier_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->LowBandwidthStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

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

.method public hasAudioChannelLayoutDescription()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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

.method public hasBitDepth()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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

.method public hasBitrate()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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

.method public hasChannelLayout()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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

.method public hasCodec()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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

.method public hasGroupID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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

.method public hasMultiChannel()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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

.method public hasRenderingMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x800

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

.method public hasSampleRate()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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

.method public hasSpatialized()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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

.method public hasStableVariantID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x400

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

.method public hasTier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasTier()Z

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
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->tier_:I

    .line 32
    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasBitrate()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    const/16 v1, 0x25

    .line 41
    .line 42
    const/4 v3, 0x2

    .line 43
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getBitrate()J

    .line 48
    .line 49
    .line 50
    move-result-wide v3

    .line 51
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    add-int/2addr v0, v1

    .line 56
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasSampleRate()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_3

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getSampleRate()J

    .line 70
    .line 71
    .line 72
    move-result-wide v3

    .line 73
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    add-int/2addr v0, v1

    .line 78
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasBitDepth()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getBitDepth()J

    .line 92
    .line 93
    .line 94
    move-result-wide v3

    .line 95
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    add-int/2addr v0, v1

    .line 100
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasCodec()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getCodec()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    add-int/2addr v0, v1

    .line 118
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasSpatialized()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_6

    .line 123
    .line 124
    const/16 v1, 0x25

    .line 125
    .line 126
    const/4 v3, 0x6

    .line 127
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getSpatialized()Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    add-int/2addr v0, v1

    .line 140
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasMultiChannel()Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-eqz v1, :cond_7

    .line 145
    .line 146
    const/16 v1, 0x25

    .line 147
    .line 148
    const/4 v3, 0x7

    .line 149
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getMultiChannel()Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    add-int/2addr v0, v1

    .line 162
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasChannelLayout()Z

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    if-eqz v1, :cond_8

    .line 167
    .line 168
    const/16 v1, 0x25

    .line 169
    .line 170
    const/16 v3, 0x8

    .line 171
    .line 172
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getChannelLayout()I

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    add-int/2addr v0, v1

    .line 181
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasAudioChannelLayoutDescription()Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    if-eqz v1, :cond_9

    .line 186
    .line 187
    const/16 v1, 0x25

    .line 188
    .line 189
    const/16 v3, 0x9

    .line 190
    .line 191
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getAudioChannelLayoutDescription()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    add-int/2addr v0, v1

    .line 204
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasGroupID()Z

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    if-eqz v1, :cond_a

    .line 209
    .line 210
    const/16 v1, 0x25

    .line 211
    .line 212
    const/16 v3, 0xa

    .line 213
    .line 214
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getGroupID()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    add-int/2addr v0, v1

    .line 227
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasStableVariantID()Z

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    if-eqz v1, :cond_b

    .line 232
    .line 233
    const/16 v1, 0x25

    .line 234
    .line 235
    const/16 v3, 0xb

    .line 236
    .line 237
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getStableVariantID()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    add-int/2addr v0, v1

    .line 250
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasRenderingMode()Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-eqz v1, :cond_c

    .line 255
    .line 256
    const/16 v1, 0x25

    .line 257
    .line 258
    const/16 v3, 0xc

    .line 259
    .line 260
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->renderingMode_:I

    .line 265
    .line 266
    add-int/2addr v0, v1

    .line 267
    :cond_c
    mul-int/lit8 v0, v0, 0x1d

    .line 268
    .line 269
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    add-int/2addr v1, v0

    .line 278
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 279
    .line 280
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_AudioFormatProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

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
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->memoizedIsInitialized:B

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
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->tier_:I

    .line 8
    .line 9
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitrate_:J

    .line 19
    .line 20
    invoke-virtual {p1, v1, v2, v3}, Lcom/google/protobuf/k;->T(IJ)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    and-int/2addr v0, v1

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->sampleRate_:J

    .line 30
    .line 31
    const/4 v0, 0x3

    .line 32
    invoke-virtual {p1, v0, v2, v3}, Lcom/google/protobuf/k;->T(IJ)V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitDepth_:J

    .line 43
    .line 44
    invoke-virtual {p1, v1, v3, v4}, Lcom/google/protobuf/k;->T(IJ)V

    .line 45
    .line 46
    .line 47
    :cond_3
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->codec_:I

    .line 55
    .line 56
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->R(II)V

    .line 57
    .line 58
    .line 59
    :cond_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 60
    .line 61
    and-int/lit8 v0, v0, 0x20

    .line 62
    .line 63
    if-eqz v0, :cond_5

    .line 64
    .line 65
    const/4 v0, 0x6

    .line 66
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->spatialized_:Z

    .line 67
    .line 68
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->x(IZ)V

    .line 69
    .line 70
    .line 71
    :cond_5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->multiChannel_:Z

    .line 79
    .line 80
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->x(IZ)V

    .line 81
    .line 82
    .line 83
    :cond_6
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 84
    .line 85
    and-int/lit16 v0, v0, 0x80

    .line 86
    .line 87
    if-eqz v0, :cond_7

    .line 88
    .line 89
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->channelLayout_:I

    .line 90
    .line 91
    invoke-virtual {p1, v2, v0}, Lcom/google/protobuf/k;->R(II)V

    .line 92
    .line 93
    .line 94
    :cond_7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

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
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 103
    .line 104
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_8
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 108
    .line 109
    and-int/lit16 v0, v0, 0x200

    .line 110
    .line 111
    if-eqz v0, :cond_9

    .line 112
    .line 113
    const/16 v0, 0xa

    .line 114
    .line 115
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->groupID_:Ljava/lang/Object;

    .line 116
    .line 117
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    :cond_9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 121
    .line 122
    and-int/lit16 v0, v0, 0x400

    .line 123
    .line 124
    if-eqz v0, :cond_a

    .line 125
    .line 126
    const/16 v0, 0xb

    .line 127
    .line 128
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->stableVariantID_:Ljava/lang/Object;

    .line 129
    .line 130
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_a
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->bitField0_:I

    .line 134
    .line 135
    and-int/lit16 v0, v0, 0x800

    .line 136
    .line 137
    if-eqz v0, :cond_b

    .line 138
    .line 139
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->renderingMode_:I

    .line 140
    .line 141
    const/16 v1, 0xc

    .line 142
    .line 143
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 144
    .line 145
    .line 146
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 151
    .line 152
    .line 153
    return-void
.end method
