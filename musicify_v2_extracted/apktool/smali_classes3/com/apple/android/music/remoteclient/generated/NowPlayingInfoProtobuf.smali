.class public final Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    }
.end annotation


# static fields
.field public static final ALBUM_FIELD_NUMBER:I = 0x1

.field public static final ARTIST_FIELD_NUMBER:I = 0x2

.field public static final ARTWORKDATADIGEST_FIELD_NUMBER:I = 0x10

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

.field public static final DURATION_FIELD_NUMBER:I = 0x3

.field public static final ELAPSEDTIME_FIELD_NUMBER:I = 0x4

.field public static final ISADVERTISEMENT_FIELD_NUMBER:I = 0x12

.field public static final ISALWAYSLIVE_FIELD_NUMBER:I = 0x11

.field public static final ISEXPLICITTRACK_FIELD_NUMBER:I = 0xb

.field public static final ISMUSICAPP_FIELD_NUMBER:I = 0xc

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PLAYBACKRATE_FIELD_NUMBER:I = 0x5

.field public static final RADIOSTATIONHASH_FIELD_NUMBER:I = 0xe

.field public static final RADIOSTATIONIDENTIFIER_FIELD_NUMBER:I = 0xd

.field public static final RADIOSTATIONNAME_FIELD_NUMBER:I = 0xf

.field public static final REPEATMODE_FIELD_NUMBER:I = 0x6

.field public static final SHUFFLEMODE_FIELD_NUMBER:I = 0x7

.field public static final TIMESTAMP_FIELD_NUMBER:I = 0x8

.field public static final TITLE_FIELD_NUMBER:I = 0x9

.field public static final UNIQUEIDENTIFIER_FIELD_NUMBER:I = 0xa

.field private static final serialVersionUID:J


# instance fields
.field private volatile album_:Ljava/lang/Object;

.field private volatile artist_:Ljava/lang/Object;

.field private artworkDataDigest_:Lcom/google/protobuf/h;

.field private bitField0_:I

.field private duration_:D

.field private elapsedTime_:D

.field private isAdvertisement_:Z

.field private isAlwaysLive_:Z

.field private isExplicitTrack_:Z

.field private isMusicApp_:Z

.field private memoizedIsInitialized:B

.field private playbackRate_:F

.field private volatile radioStationHash_:Ljava/lang/Object;

.field private radioStationIdentifier_:J

.field private volatile radioStationName_:Ljava/lang/Object;

.field private repeatMode_:I

.field private shuffleMode_:I

.field private timestamp_:D

.field private volatile title_:Ljava/lang/Object;

.field private uniqueIdentifier_:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 4

    .line 22
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    .line 23
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->album_:Ljava/lang/Object;

    .line 24
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artist_:Ljava/lang/Object;

    const-wide/16 v1, 0x0

    .line 25
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->duration_:D

    .line 26
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->elapsedTime_:D

    const/4 v3, 0x0

    .line 27
    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->playbackRate_:F

    const/4 v3, 0x0

    .line 28
    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->repeatMode_:I

    .line 29
    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->shuffleMode_:I

    .line 30
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->timestamp_:D

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->title_:Ljava/lang/Object;

    const-wide/16 v1, 0x0

    .line 32
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->uniqueIdentifier_:J

    .line 33
    iput-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isExplicitTrack_:Z

    .line 34
    iput-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isMusicApp_:Z

    .line 35
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationIdentifier_:J

    .line 36
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 37
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 38
    sget-object v1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 39
    iput-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isAlwaysLive_:Z

    .line 40
    iput-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isAdvertisement_:Z

    const/4 v2, -0x1

    .line 41
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->memoizedIsInitialized:B

    .line 42
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->album_:Ljava/lang/Object;

    .line 43
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artist_:Ljava/lang/Object;

    .line 44
    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->repeatMode_:I

    .line 45
    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->shuffleMode_:I

    .line 46
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->title_:Ljava/lang/Object;

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 49
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artworkDataDigest_:Lcom/google/protobuf/h;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$b;)V
    .locals 3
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

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->album_:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artist_:Ljava/lang/Object;

    const-wide/16 v0, 0x0

    .line 5
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->duration_:D

    .line 6
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->elapsedTime_:D

    const/4 v2, 0x0

    .line 7
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->playbackRate_:F

    const/4 v2, 0x0

    .line 8
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->repeatMode_:I

    .line 9
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->shuffleMode_:I

    .line 10
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->timestamp_:D

    .line 11
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->title_:Ljava/lang/Object;

    const-wide/16 v0, 0x0

    .line 12
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->uniqueIdentifier_:J

    .line 13
    iput-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isExplicitTrack_:Z

    .line 14
    iput-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isMusicApp_:Z

    .line 15
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationIdentifier_:J

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 17
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 18
    sget-object p1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 19
    iput-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isAlwaysLive_:Z

    .line 20
    iput-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isAdvertisement_:Z

    const/4 p1, -0x1

    .line 21
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->album_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artist_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->title_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->album_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->internal_static_NowPlayingInfoProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artist_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->duration_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->elapsedTime_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isAdvertisement_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isAlwaysLive_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic o(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isExplicitTrack_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic p(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isMusicApp_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic q(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->playbackRate_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic r(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic s(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationIdentifier_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic t(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic u(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->repeatMode_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic v(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->shuffleMode_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic w(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->timestamp_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic x(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->title_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic y(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->uniqueIdentifier_:J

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
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasAlbum()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasAlbum()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasAlbum()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getAlbum()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getAlbum()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasArtist()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasArtist()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasArtist()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getArtist()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getArtist()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasDuration()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasDuration()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasDuration()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_7

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDuration()D

    .line 99
    .line 100
    .line 101
    move-result-wide v1

    .line 102
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 103
    .line 104
    .line 105
    move-result-wide v1

    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDuration()D

    .line 107
    .line 108
    .line 109
    move-result-wide v4

    .line 110
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 111
    .line 112
    .line 113
    move-result-wide v4

    .line 114
    cmp-long v1, v1, v4

    .line 115
    .line 116
    if-eqz v1, :cond_7

    .line 117
    .line 118
    return v3

    .line 119
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasElapsedTime()Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasElapsedTime()Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eq v1, v2, :cond_8

    .line 128
    .line 129
    return v3

    .line 130
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasElapsedTime()Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_9

    .line 135
    .line 136
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getElapsedTime()D

    .line 137
    .line 138
    .line 139
    move-result-wide v1

    .line 140
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 141
    .line 142
    .line 143
    move-result-wide v1

    .line 144
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getElapsedTime()D

    .line 145
    .line 146
    .line 147
    move-result-wide v4

    .line 148
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 149
    .line 150
    .line 151
    move-result-wide v4

    .line 152
    cmp-long v1, v1, v4

    .line 153
    .line 154
    if-eqz v1, :cond_9

    .line 155
    .line 156
    return v3

    .line 157
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasPlaybackRate()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasPlaybackRate()Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-eq v1, v2, :cond_a

    .line 166
    .line 167
    return v3

    .line 168
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasPlaybackRate()Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-eqz v1, :cond_b

    .line 173
    .line 174
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getPlaybackRate()F

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getPlaybackRate()F

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eq v1, v2, :cond_b

    .line 191
    .line 192
    return v3

    .line 193
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRepeatMode()Z

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRepeatMode()Z

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    if-eq v1, v2, :cond_c

    .line 202
    .line 203
    return v3

    .line 204
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRepeatMode()Z

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    if-eqz v1, :cond_d

    .line 209
    .line 210
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->repeatMode_:I

    .line 211
    .line 212
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->repeatMode_:I

    .line 213
    .line 214
    if-eq v1, v2, :cond_d

    .line 215
    .line 216
    return v3

    .line 217
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasShuffleMode()Z

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasShuffleMode()Z

    .line 222
    .line 223
    .line 224
    move-result v2

    .line 225
    if-eq v1, v2, :cond_e

    .line 226
    .line 227
    return v3

    .line 228
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasShuffleMode()Z

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    if-eqz v1, :cond_f

    .line 233
    .line 234
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->shuffleMode_:I

    .line 235
    .line 236
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->shuffleMode_:I

    .line 237
    .line 238
    if-eq v1, v2, :cond_f

    .line 239
    .line 240
    return v3

    .line 241
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasTimestamp()Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasTimestamp()Z

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    if-eq v1, v2, :cond_10

    .line 250
    .line 251
    return v3

    .line 252
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasTimestamp()Z

    .line 253
    .line 254
    .line 255
    move-result v1

    .line 256
    if-eqz v1, :cond_11

    .line 257
    .line 258
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getTimestamp()D

    .line 259
    .line 260
    .line 261
    move-result-wide v1

    .line 262
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 263
    .line 264
    .line 265
    move-result-wide v1

    .line 266
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getTimestamp()D

    .line 267
    .line 268
    .line 269
    move-result-wide v4

    .line 270
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 271
    .line 272
    .line 273
    move-result-wide v4

    .line 274
    cmp-long v1, v1, v4

    .line 275
    .line 276
    if-eqz v1, :cond_11

    .line 277
    .line 278
    return v3

    .line 279
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasTitle()Z

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasTitle()Z

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    if-eq v1, v2, :cond_12

    .line 288
    .line 289
    return v3

    .line 290
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasTitle()Z

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    if-eqz v1, :cond_13

    .line 295
    .line 296
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getTitle()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getTitle()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v1

    .line 308
    if-nez v1, :cond_13

    .line 309
    .line 310
    return v3

    .line 311
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasUniqueIdentifier()Z

    .line 312
    .line 313
    .line 314
    move-result v1

    .line 315
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasUniqueIdentifier()Z

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    if-eq v1, v2, :cond_14

    .line 320
    .line 321
    return v3

    .line 322
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasUniqueIdentifier()Z

    .line 323
    .line 324
    .line 325
    move-result v1

    .line 326
    if-eqz v1, :cond_15

    .line 327
    .line 328
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getUniqueIdentifier()J

    .line 329
    .line 330
    .line 331
    move-result-wide v1

    .line 332
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getUniqueIdentifier()J

    .line 333
    .line 334
    .line 335
    move-result-wide v4

    .line 336
    cmp-long v1, v1, v4

    .line 337
    .line 338
    if-eqz v1, :cond_15

    .line 339
    .line 340
    return v3

    .line 341
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsExplicitTrack()Z

    .line 342
    .line 343
    .line 344
    move-result v1

    .line 345
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsExplicitTrack()Z

    .line 346
    .line 347
    .line 348
    move-result v2

    .line 349
    if-eq v1, v2, :cond_16

    .line 350
    .line 351
    return v3

    .line 352
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsExplicitTrack()Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    if-eqz v1, :cond_17

    .line 357
    .line 358
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsExplicitTrack()Z

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsExplicitTrack()Z

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    if-eq v1, v2, :cond_17

    .line 367
    .line 368
    return v3

    .line 369
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsMusicApp()Z

    .line 370
    .line 371
    .line 372
    move-result v1

    .line 373
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsMusicApp()Z

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    if-eq v1, v2, :cond_18

    .line 378
    .line 379
    return v3

    .line 380
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsMusicApp()Z

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    if-eqz v1, :cond_19

    .line 385
    .line 386
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsMusicApp()Z

    .line 387
    .line 388
    .line 389
    move-result v1

    .line 390
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsMusicApp()Z

    .line 391
    .line 392
    .line 393
    move-result v2

    .line 394
    if-eq v1, v2, :cond_19

    .line 395
    .line 396
    return v3

    .line 397
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationIdentifier()Z

    .line 398
    .line 399
    .line 400
    move-result v1

    .line 401
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationIdentifier()Z

    .line 402
    .line 403
    .line 404
    move-result v2

    .line 405
    if-eq v1, v2, :cond_1a

    .line 406
    .line 407
    return v3

    .line 408
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationIdentifier()Z

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    if-eqz v1, :cond_1b

    .line 413
    .line 414
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationIdentifier()J

    .line 415
    .line 416
    .line 417
    move-result-wide v1

    .line 418
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationIdentifier()J

    .line 419
    .line 420
    .line 421
    move-result-wide v4

    .line 422
    cmp-long v1, v1, v4

    .line 423
    .line 424
    if-eqz v1, :cond_1b

    .line 425
    .line 426
    return v3

    .line 427
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationHash()Z

    .line 428
    .line 429
    .line 430
    move-result v1

    .line 431
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationHash()Z

    .line 432
    .line 433
    .line 434
    move-result v2

    .line 435
    if-eq v1, v2, :cond_1c

    .line 436
    .line 437
    return v3

    .line 438
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationHash()Z

    .line 439
    .line 440
    .line 441
    move-result v1

    .line 442
    if-eqz v1, :cond_1d

    .line 443
    .line 444
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationHash()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationHash()Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v2

    .line 452
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 453
    .line 454
    .line 455
    move-result v1

    .line 456
    if-nez v1, :cond_1d

    .line 457
    .line 458
    return v3

    .line 459
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationName()Z

    .line 460
    .line 461
    .line 462
    move-result v1

    .line 463
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationName()Z

    .line 464
    .line 465
    .line 466
    move-result v2

    .line 467
    if-eq v1, v2, :cond_1e

    .line 468
    .line 469
    return v3

    .line 470
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationName()Z

    .line 471
    .line 472
    .line 473
    move-result v1

    .line 474
    if-eqz v1, :cond_1f

    .line 475
    .line 476
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v1

    .line 480
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v2

    .line 484
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    move-result v1

    .line 488
    if-nez v1, :cond_1f

    .line 489
    .line 490
    return v3

    .line 491
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasArtworkDataDigest()Z

    .line 492
    .line 493
    .line 494
    move-result v1

    .line 495
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasArtworkDataDigest()Z

    .line 496
    .line 497
    .line 498
    move-result v2

    .line 499
    if-eq v1, v2, :cond_20

    .line 500
    .line 501
    return v3

    .line 502
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasArtworkDataDigest()Z

    .line 503
    .line 504
    .line 505
    move-result v1

    .line 506
    if-eqz v1, :cond_21

    .line 507
    .line 508
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getArtworkDataDigest()Lcom/google/protobuf/h;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getArtworkDataDigest()Lcom/google/protobuf/h;

    .line 513
    .line 514
    .line 515
    move-result-object v2

    .line 516
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    if-nez v1, :cond_21

    .line 521
    .line 522
    return v3

    .line 523
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsAlwaysLive()Z

    .line 524
    .line 525
    .line 526
    move-result v1

    .line 527
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsAlwaysLive()Z

    .line 528
    .line 529
    .line 530
    move-result v2

    .line 531
    if-eq v1, v2, :cond_22

    .line 532
    .line 533
    return v3

    .line 534
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsAlwaysLive()Z

    .line 535
    .line 536
    .line 537
    move-result v1

    .line 538
    if-eqz v1, :cond_23

    .line 539
    .line 540
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsAlwaysLive()Z

    .line 541
    .line 542
    .line 543
    move-result v1

    .line 544
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsAlwaysLive()Z

    .line 545
    .line 546
    .line 547
    move-result v2

    .line 548
    if-eq v1, v2, :cond_23

    .line 549
    .line 550
    return v3

    .line 551
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsAdvertisement()Z

    .line 552
    .line 553
    .line 554
    move-result v1

    .line 555
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsAdvertisement()Z

    .line 556
    .line 557
    .line 558
    move-result v2

    .line 559
    if-eq v1, v2, :cond_24

    .line 560
    .line 561
    return v3

    .line 562
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsAdvertisement()Z

    .line 563
    .line 564
    .line 565
    move-result v1

    .line 566
    if-eqz v1, :cond_25

    .line 567
    .line 568
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsAdvertisement()Z

    .line 569
    .line 570
    .line 571
    move-result v1

    .line 572
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsAdvertisement()Z

    .line 573
    .line 574
    .line 575
    move-result v2

    .line 576
    if-eq v1, v2, :cond_25

    .line 577
    .line 578
    return v3

    .line 579
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 580
    .line 581
    .line 582
    move-result-object p0

    .line 583
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 584
    .line 585
    .line 586
    move-result-object p1

    .line 587
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 588
    .line 589
    .line 590
    move-result p0

    .line 591
    if-nez p0, :cond_26

    .line 592
    .line 593
    return v3

    .line 594
    :cond_26
    return v0
.end method

.method public getAlbum()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->album_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->album_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getAlbumBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->album_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->album_:Ljava/lang/Object;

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

.method public getArtist()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artist_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artist_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getArtistBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artist_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artist_:Ljava/lang/Object;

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

.method public getArtworkDataDigest()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDuration()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->duration_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getElapsedTime()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->elapsedTime_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getIsAdvertisement()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isAdvertisement_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsAlwaysLive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isAlwaysLive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsExplicitTrack()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isExplicitTrack_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsMusicApp()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isMusicApp_:Z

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
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackRate()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->playbackRate_:F

    .line 2
    .line 3
    return p0
.end method

.method public getRadioStationHash()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationHash_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getRadioStationHashBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationHash_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationHash_:Ljava/lang/Object;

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

.method public getRadioStationIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRadioStationName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getRadioStationNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationName_:Ljava/lang/Object;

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

.method public getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->repeatMode_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->RepeatModeProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getSerializedSize()I
    .locals 5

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->album_:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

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
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artist_:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {v2, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_2
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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
    invoke-static {v1}, Lcom/google/protobuf/k;->e(I)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    add-int/2addr v0, v1

    .line 46
    :cond_3
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 47
    .line 48
    const/16 v3, 0x8

    .line 49
    .line 50
    and-int/2addr v1, v3

    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    invoke-static {v2}, Lcom/google/protobuf/k;->e(I)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    add-int/2addr v0, v1

    .line 58
    :cond_4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 59
    .line 60
    const/16 v2, 0x10

    .line 61
    .line 62
    and-int/2addr v1, v2

    .line 63
    if-eqz v1, :cond_5

    .line 64
    .line 65
    const/4 v1, 0x5

    .line 66
    invoke-static {v1}, Lcom/google/protobuf/k;->i(I)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    add-int/2addr v0, v1

    .line 71
    :cond_5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 72
    .line 73
    and-int/lit8 v1, v1, 0x20

    .line 74
    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    const/4 v1, 0x6

    .line 78
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->repeatMode_:I

    .line 79
    .line 80
    invoke-static {v1, v4}, Lcom/google/protobuf/k;->f(II)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    add-int/2addr v0, v1

    .line 85
    :cond_6
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 86
    .line 87
    and-int/lit8 v1, v1, 0x40

    .line 88
    .line 89
    if-eqz v1, :cond_7

    .line 90
    .line 91
    const/4 v1, 0x7

    .line 92
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->shuffleMode_:I

    .line 93
    .line 94
    invoke-static {v1, v4}, Lcom/google/protobuf/k;->f(II)I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    add-int/2addr v0, v1

    .line 99
    :cond_7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 100
    .line 101
    and-int/lit16 v1, v1, 0x80

    .line 102
    .line 103
    if-eqz v1, :cond_8

    .line 104
    .line 105
    invoke-static {v3}, Lcom/google/protobuf/k;->e(I)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    add-int/2addr v0, v1

    .line 110
    :cond_8
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 111
    .line 112
    and-int/lit16 v1, v1, 0x100

    .line 113
    .line 114
    if-eqz v1, :cond_9

    .line 115
    .line 116
    const/16 v1, 0x9

    .line 117
    .line 118
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->title_:Ljava/lang/Object;

    .line 119
    .line 120
    invoke-static {v1, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    add-int/2addr v0, v1

    .line 125
    :cond_9
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 126
    .line 127
    and-int/lit16 v1, v1, 0x200

    .line 128
    .line 129
    if-eqz v1, :cond_a

    .line 130
    .line 131
    const/16 v1, 0xa

    .line 132
    .line 133
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->uniqueIdentifier_:J

    .line 134
    .line 135
    invoke-static {v1, v3, v4}, Lcom/google/protobuf/k;->t(IJ)I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    add-int/2addr v0, v1

    .line 140
    :cond_a
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 141
    .line 142
    and-int/lit16 v1, v1, 0x400

    .line 143
    .line 144
    if-eqz v1, :cond_b

    .line 145
    .line 146
    const/16 v1, 0xb

    .line 147
    .line 148
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    add-int/2addr v0, v1

    .line 153
    :cond_b
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 154
    .line 155
    and-int/lit16 v1, v1, 0x800

    .line 156
    .line 157
    if-eqz v1, :cond_c

    .line 158
    .line 159
    const/16 v1, 0xc

    .line 160
    .line 161
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    add-int/2addr v0, v1

    .line 166
    :cond_c
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 167
    .line 168
    and-int/lit16 v1, v1, 0x1000

    .line 169
    .line 170
    if-eqz v1, :cond_d

    .line 171
    .line 172
    const/16 v1, 0xd

    .line 173
    .line 174
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationIdentifier_:J

    .line 175
    .line 176
    invoke-static {v1, v3, v4}, Lcom/google/protobuf/k;->m(IJ)I

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    add-int/2addr v0, v1

    .line 181
    :cond_d
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 182
    .line 183
    and-int/lit16 v1, v1, 0x2000

    .line 184
    .line 185
    if-eqz v1, :cond_e

    .line 186
    .line 187
    const/16 v1, 0xe

    .line 188
    .line 189
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 190
    .line 191
    invoke-static {v1, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    add-int/2addr v0, v1

    .line 196
    :cond_e
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 197
    .line 198
    and-int/lit16 v1, v1, 0x4000

    .line 199
    .line 200
    if-eqz v1, :cond_f

    .line 201
    .line 202
    const/16 v1, 0xf

    .line 203
    .line 204
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 205
    .line 206
    invoke-static {v1, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    add-int/2addr v0, v1

    .line 211
    :cond_f
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 212
    .line 213
    const v3, 0x8000

    .line 214
    .line 215
    .line 216
    and-int/2addr v1, v3

    .line 217
    if-eqz v1, :cond_10

    .line 218
    .line 219
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 220
    .line 221
    invoke-static {v2, v1}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    add-int/2addr v0, v1

    .line 226
    :cond_10
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 227
    .line 228
    const/high16 v2, 0x10000

    .line 229
    .line 230
    and-int/2addr v1, v2

    .line 231
    if-eqz v1, :cond_11

    .line 232
    .line 233
    const/16 v1, 0x11

    .line 234
    .line 235
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    add-int/2addr v0, v1

    .line 240
    :cond_11
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 241
    .line 242
    const/high16 v2, 0x20000

    .line 243
    .line 244
    and-int/2addr v1, v2

    .line 245
    if-eqz v1, :cond_12

    .line 246
    .line 247
    const/16 v1, 0x12

    .line 248
    .line 249
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    add-int/2addr v0, v1

    .line 254
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    add-int/2addr v1, v0

    .line 263
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 264
    .line 265
    return v1
.end method

.method public getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->shuffleMode_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->ShuffleModeProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getTimestamp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->timestamp_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->title_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->title_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getTitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->title_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->title_:Ljava/lang/Object;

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

.method public getUniqueIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->uniqueIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasAlbum()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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

.method public hasArtist()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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

.method public hasArtworkDataDigest()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const v0, 0x8000

    .line 4
    .line 5
    .line 6
    and-int/2addr p0, v0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public hasDuration()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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

.method public hasElapsedTime()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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

.method public hasIsAdvertisement()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x20000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasIsAlwaysLive()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x10000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasIsExplicitTrack()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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

.method public hasIsMusicApp()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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

.method public hasPlaybackRate()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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

.method public hasRadioStationHash()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x2000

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

.method public hasRadioStationIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x1000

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

.method public hasRadioStationName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x4000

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

.method public hasRepeatMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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

.method public hasShuffleMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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

.method public hasTimestamp()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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

.method public hasTitle()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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

.method public hasUniqueIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasAlbum()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getAlbum()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasArtist()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getArtist()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasDuration()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDuration()D

    .line 76
    .line 77
    .line 78
    move-result-wide v3

    .line 79
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 80
    .line 81
    .line 82
    move-result-wide v3

    .line 83
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    add-int/2addr v0, v1

    .line 88
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasElapsedTime()Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_4

    .line 93
    .line 94
    const/16 v1, 0x25

    .line 95
    .line 96
    const/4 v3, 0x4

    .line 97
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getElapsedTime()D

    .line 102
    .line 103
    .line 104
    move-result-wide v3

    .line 105
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 106
    .line 107
    .line 108
    move-result-wide v3

    .line 109
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    add-int/2addr v0, v1

    .line 114
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasPlaybackRate()Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_5

    .line 119
    .line 120
    const/16 v1, 0x25

    .line 121
    .line 122
    const/4 v3, 0x5

    .line 123
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getPlaybackRate()F

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    add-int/2addr v0, v1

    .line 136
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRepeatMode()Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_6

    .line 141
    .line 142
    const/16 v1, 0x25

    .line 143
    .line 144
    const/4 v3, 0x6

    .line 145
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->repeatMode_:I

    .line 150
    .line 151
    add-int/2addr v0, v1

    .line 152
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasShuffleMode()Z

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    if-eqz v1, :cond_7

    .line 157
    .line 158
    const/16 v1, 0x25

    .line 159
    .line 160
    const/4 v3, 0x7

    .line 161
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->shuffleMode_:I

    .line 166
    .line 167
    add-int/2addr v0, v1

    .line 168
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasTimestamp()Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-eqz v1, :cond_8

    .line 173
    .line 174
    const/16 v1, 0x25

    .line 175
    .line 176
    const/16 v3, 0x8

    .line 177
    .line 178
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getTimestamp()D

    .line 183
    .line 184
    .line 185
    move-result-wide v3

    .line 186
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 187
    .line 188
    .line 189
    move-result-wide v3

    .line 190
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    add-int/2addr v0, v1

    .line 195
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasTitle()Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-eqz v1, :cond_9

    .line 200
    .line 201
    const/16 v1, 0x25

    .line 202
    .line 203
    const/16 v3, 0x9

    .line 204
    .line 205
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getTitle()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    add-int/2addr v0, v1

    .line 218
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasUniqueIdentifier()Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    if-eqz v1, :cond_a

    .line 223
    .line 224
    const/16 v1, 0x25

    .line 225
    .line 226
    const/16 v3, 0xa

    .line 227
    .line 228
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getUniqueIdentifier()J

    .line 233
    .line 234
    .line 235
    move-result-wide v3

    .line 236
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    add-int/2addr v0, v1

    .line 241
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsExplicitTrack()Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    if-eqz v1, :cond_b

    .line 246
    .line 247
    const/16 v1, 0x25

    .line 248
    .line 249
    const/16 v3, 0xb

    .line 250
    .line 251
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsExplicitTrack()Z

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    add-int/2addr v0, v1

    .line 264
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsMusicApp()Z

    .line 265
    .line 266
    .line 267
    move-result v1

    .line 268
    if-eqz v1, :cond_c

    .line 269
    .line 270
    const/16 v1, 0x25

    .line 271
    .line 272
    const/16 v3, 0xc

    .line 273
    .line 274
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsMusicApp()Z

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    add-int/2addr v0, v1

    .line 287
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationIdentifier()Z

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    if-eqz v1, :cond_d

    .line 292
    .line 293
    const/16 v1, 0x25

    .line 294
    .line 295
    const/16 v3, 0xd

    .line 296
    .line 297
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 298
    .line 299
    .line 300
    move-result v0

    .line 301
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationIdentifier()J

    .line 302
    .line 303
    .line 304
    move-result-wide v3

    .line 305
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    add-int/2addr v0, v1

    .line 310
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationHash()Z

    .line 311
    .line 312
    .line 313
    move-result v1

    .line 314
    if-eqz v1, :cond_e

    .line 315
    .line 316
    const/16 v1, 0x25

    .line 317
    .line 318
    const/16 v3, 0xe

    .line 319
    .line 320
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationHash()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    add-int/2addr v0, v1

    .line 333
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationName()Z

    .line 334
    .line 335
    .line 336
    move-result v1

    .line 337
    if-eqz v1, :cond_f

    .line 338
    .line 339
    const/16 v1, 0x25

    .line 340
    .line 341
    const/16 v3, 0xf

    .line 342
    .line 343
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 352
    .line 353
    .line 354
    move-result v1

    .line 355
    add-int/2addr v0, v1

    .line 356
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasArtworkDataDigest()Z

    .line 357
    .line 358
    .line 359
    move-result v1

    .line 360
    if-eqz v1, :cond_10

    .line 361
    .line 362
    const/16 v1, 0x25

    .line 363
    .line 364
    const/16 v3, 0x10

    .line 365
    .line 366
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 367
    .line 368
    .line 369
    move-result v0

    .line 370
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getArtworkDataDigest()Lcom/google/protobuf/h;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 375
    .line 376
    .line 377
    move-result v1

    .line 378
    add-int/2addr v0, v1

    .line 379
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsAlwaysLive()Z

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    if-eqz v1, :cond_11

    .line 384
    .line 385
    const/16 v1, 0x25

    .line 386
    .line 387
    const/16 v3, 0x11

    .line 388
    .line 389
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsAlwaysLive()Z

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 398
    .line 399
    .line 400
    move-result v1

    .line 401
    add-int/2addr v0, v1

    .line 402
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsAdvertisement()Z

    .line 403
    .line 404
    .line 405
    move-result v1

    .line 406
    if-eqz v1, :cond_12

    .line 407
    .line 408
    const/16 v1, 0x25

    .line 409
    .line 410
    const/16 v3, 0x12

    .line 411
    .line 412
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 413
    .line 414
    .line 415
    move-result v0

    .line 416
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsAdvertisement()Z

    .line 417
    .line 418
    .line 419
    move-result v1

    .line 420
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 421
    .line 422
    .line 423
    move-result v1

    .line 424
    add-int/2addr v0, v1

    .line 425
    :cond_12
    mul-int/lit8 v0, v0, 0x1d

    .line 426
    .line 427
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 432
    .line 433
    .line 434
    move-result v1

    .line 435
    add-int/2addr v1, v0

    .line 436
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 437
    .line 438
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->internal_static_NowPlayingInfoProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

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
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->memoizedIsInitialized:B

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
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->album_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artist_:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->duration_:D

    .line 31
    .line 32
    invoke-virtual {p1, v0, v2, v3}, Lcom/google/protobuf/k;->B(ID)V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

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
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->elapsedTime_:D

    .line 43
    .line 44
    invoke-virtual {p1, v1, v3, v4}, Lcom/google/protobuf/k;->B(ID)V

    .line 45
    .line 46
    .line 47
    :cond_3
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 48
    .line 49
    const/16 v1, 0x10

    .line 50
    .line 51
    and-int/2addr v0, v1

    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    const/4 v0, 0x5

    .line 55
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->playbackRate_:F

    .line 56
    .line 57
    invoke-virtual {p1, v3, v0}, Lcom/google/protobuf/k;->G(FI)V

    .line 58
    .line 59
    .line 60
    :cond_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 61
    .line 62
    and-int/lit8 v0, v0, 0x20

    .line 63
    .line 64
    if-eqz v0, :cond_5

    .line 65
    .line 66
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->repeatMode_:I

    .line 67
    .line 68
    const/4 v3, 0x6

    .line 69
    invoke-virtual {p1, v3, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 70
    .line 71
    .line 72
    :cond_5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 73
    .line 74
    and-int/lit8 v0, v0, 0x40

    .line 75
    .line 76
    if-eqz v0, :cond_6

    .line 77
    .line 78
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->shuffleMode_:I

    .line 79
    .line 80
    const/4 v3, 0x7

    .line 81
    invoke-virtual {p1, v3, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 82
    .line 83
    .line 84
    :cond_6
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 85
    .line 86
    and-int/lit16 v0, v0, 0x80

    .line 87
    .line 88
    if-eqz v0, :cond_7

    .line 89
    .line 90
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->timestamp_:D

    .line 91
    .line 92
    invoke-virtual {p1, v2, v3, v4}, Lcom/google/protobuf/k;->B(ID)V

    .line 93
    .line 94
    .line 95
    :cond_7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 96
    .line 97
    and-int/lit16 v0, v0, 0x100

    .line 98
    .line 99
    if-eqz v0, :cond_8

    .line 100
    .line 101
    const/16 v0, 0x9

    .line 102
    .line 103
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->title_:Ljava/lang/Object;

    .line 104
    .line 105
    invoke-static {p1, v0, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_8
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 109
    .line 110
    and-int/lit16 v0, v0, 0x200

    .line 111
    .line 112
    if-eqz v0, :cond_9

    .line 113
    .line 114
    const/16 v0, 0xa

    .line 115
    .line 116
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->uniqueIdentifier_:J

    .line 117
    .line 118
    invoke-virtual {p1, v0, v2, v3}, Lcom/google/protobuf/k;->T(IJ)V

    .line 119
    .line 120
    .line 121
    :cond_9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 122
    .line 123
    and-int/lit16 v0, v0, 0x400

    .line 124
    .line 125
    if-eqz v0, :cond_a

    .line 126
    .line 127
    const/16 v0, 0xb

    .line 128
    .line 129
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isExplicitTrack_:Z

    .line 130
    .line 131
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 132
    .line 133
    .line 134
    :cond_a
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 135
    .line 136
    and-int/lit16 v0, v0, 0x800

    .line 137
    .line 138
    if-eqz v0, :cond_b

    .line 139
    .line 140
    const/16 v0, 0xc

    .line 141
    .line 142
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isMusicApp_:Z

    .line 143
    .line 144
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 145
    .line 146
    .line 147
    :cond_b
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 148
    .line 149
    and-int/lit16 v0, v0, 0x1000

    .line 150
    .line 151
    if-eqz v0, :cond_c

    .line 152
    .line 153
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationIdentifier_:J

    .line 154
    .line 155
    const/16 v0, 0xd

    .line 156
    .line 157
    invoke-virtual {p1, v0, v2, v3}, Lcom/google/protobuf/k;->T(IJ)V

    .line 158
    .line 159
    .line 160
    :cond_c
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 161
    .line 162
    and-int/lit16 v0, v0, 0x2000

    .line 163
    .line 164
    if-eqz v0, :cond_d

    .line 165
    .line 166
    const/16 v0, 0xe

    .line 167
    .line 168
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 169
    .line 170
    invoke-static {p1, v0, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    :cond_d
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 174
    .line 175
    and-int/lit16 v0, v0, 0x4000

    .line 176
    .line 177
    if-eqz v0, :cond_e

    .line 178
    .line 179
    const/16 v0, 0xf

    .line 180
    .line 181
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 182
    .line 183
    invoke-static {p1, v0, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    :cond_e
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 187
    .line 188
    const v2, 0x8000

    .line 189
    .line 190
    .line 191
    and-int/2addr v0, v2

    .line 192
    if-eqz v0, :cond_f

    .line 193
    .line 194
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 195
    .line 196
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 197
    .line 198
    .line 199
    :cond_f
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 200
    .line 201
    const/high16 v1, 0x10000

    .line 202
    .line 203
    and-int/2addr v0, v1

    .line 204
    if-eqz v0, :cond_10

    .line 205
    .line 206
    const/16 v0, 0x11

    .line 207
    .line 208
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isAlwaysLive_:Z

    .line 209
    .line 210
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->x(IZ)V

    .line 211
    .line 212
    .line 213
    :cond_10
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->bitField0_:I

    .line 214
    .line 215
    const/high16 v1, 0x20000

    .line 216
    .line 217
    and-int/2addr v0, v1

    .line 218
    if-eqz v0, :cond_11

    .line 219
    .line 220
    const/16 v0, 0x12

    .line 221
    .line 222
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isAdvertisement_:Z

    .line 223
    .line 224
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->x(IZ)V

    .line 225
    .line 226
    .line 227
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 232
    .line 233
    .line 234
    return-void
.end method
