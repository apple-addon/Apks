.class public final Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    }
.end annotation


# static fields
.field public static final ARTWORKHEIGHT_FIELD_NUMBER:I = 0x5

.field public static final ARTWORKWIDTH_FIELD_NUMBER:I = 0x4

.field public static final CACHINGPOLICY_FIELD_NUMBER:I = 0xf

.field public static final CONTENTITEMIDENTIFIERS_FIELD_NUMBER:I = 0xc

.field public static final CONTEXT_FIELD_NUMBER:I = 0xa

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

.field public static final INCLUDEAVAILABLEARTWORKFORMATS_FIELD_NUMBER:I = 0x13

.field public static final INCLUDEINFO_FIELD_NUMBER:I = 0x8

.field public static final INCLUDELANGUAGEOPTIONS_FIELD_NUMBER:I = 0x9

.field public static final INCLUDELYRICS_FIELD_NUMBER:I = 0x6

.field public static final INCLUDEMETADATA_FIELD_NUMBER:I = 0x3

.field public static final INCLUDEPARTICIPANTS_FIELD_NUMBER:I = 0x12

.field public static final INCLUDESECTIONS_FIELD_NUMBER:I = 0x7

.field public static final ISLEGACYNOWPLAYINGINFOREQUEST_FIELD_NUMBER:I = 0x11

.field public static final LABEL_FIELD_NUMBER:I = 0x10

.field public static final LENGTH_FIELD_NUMBER:I = 0x2

.field public static final LOCATION_FIELD_NUMBER:I = 0x1

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PLAYERPATH_FIELD_NUMBER:I = 0xe

.field public static final REQUESTEDARTWORKFORMATS_FIELD_NUMBER:I = 0x14

.field public static final REQUESTEDREMOTEARTWORKFORMATS_FIELD_NUMBER:I = 0x15

.field public static final REQUESTID_FIELD_NUMBER:I = 0xb

.field public static final RETURNCONTENTITEMASSETSINUSERCOMPLETION_FIELD_NUMBER:I = 0xd

.field private static final serialVersionUID:J


# instance fields
.field private artworkHeight_:D

.field private artworkWidth_:D

.field private bitField0_:I

.field private cachingPolicy_:I

.field private contentItemIdentifiers_:Lcom/google/protobuf/Q;

.field private context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

.field private includeAvailableArtworkFormats_:Z

.field private includeInfo_:Z

.field private includeLanguageOptions_:Z

.field private includeLyrics_:Z

.field private includeMetadata_:Z

.field private includeParticipants_:Z

.field private includeSections_:Z

.field private isLegacyNowPlayingInfoRequest_:Z

.field private volatile label_:Ljava/lang/Object;

.field private length_:I

.field private location_:I

.field private memoizedIsInitialized:B

.field private playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

.field private volatile requestID_:Ljava/lang/Object;

.field private requestedArtworkFormats_:Lcom/google/protobuf/Q;

.field private requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

.field private returnContentItemAssetsInUserCompletion_:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 3

    .line 20
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    const/4 v0, 0x0

    .line 21
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->location_:I

    .line 22
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->length_:I

    .line 23
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeMetadata_:Z

    const-wide/16 v1, 0x0

    .line 24
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->artworkWidth_:D

    .line 25
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->artworkHeight_:D

    .line 26
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeLyrics_:Z

    .line 27
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeSections_:Z

    .line 28
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeInfo_:Z

    .line 29
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeLanguageOptions_:Z

    .line 30
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestID_:Ljava/lang/Object;

    .line 31
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->returnContentItemAssetsInUserCompletion_:Z

    .line 32
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->cachingPolicy_:I

    .line 33
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->label_:Ljava/lang/Object;

    .line 34
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->isLegacyNowPlayingInfoRequest_:Z

    .line 35
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeParticipants_:Z

    .line 36
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeAvailableArtworkFormats_:Z

    const/4 v0, -0x1

    .line 37
    iput-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->memoizedIsInitialized:B

    .line 38
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestID_:Ljava/lang/Object;

    .line 39
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 40
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->label_:Ljava/lang/Object;

    .line 41
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 42
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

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
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->location_:I

    .line 4
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->length_:I

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeMetadata_:Z

    const-wide/16 v0, 0x0

    .line 6
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->artworkWidth_:D

    .line 7
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->artworkHeight_:D

    .line 8
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeLyrics_:Z

    .line 9
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeSections_:Z

    .line 10
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeInfo_:Z

    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeLanguageOptions_:Z

    .line 12
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestID_:Ljava/lang/Object;

    .line 13
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->returnContentItemAssetsInUserCompletion_:Z

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->cachingPolicy_:I

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->label_:Ljava/lang/Object;

    .line 16
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->isLegacyNowPlayingInfoRequest_:Z

    .line 17
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeParticipants_:Z

    .line 18
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeAvailableArtworkFormats_:Z

    const/4 p1, -0x1

    .line 19
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic A(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Lcom/google/protobuf/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic B(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->returnContentItemAssetsInUserCompletion_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->label_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->artworkHeight_:D

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueRequestProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->artworkWidth_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->cachingPolicy_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Lcom/google/protobuf/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeAvailableArtworkFormats_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeInfo_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic o(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeLanguageOptions_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic p(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeLyrics_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic q(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeMetadata_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic r(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeParticipants_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic s(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeSections_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic t(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->isLegacyNowPlayingInfoRequest_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic u(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->label_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic v(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->length_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic w(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->location_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic x(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic y(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic z(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Lcom/google/protobuf/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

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
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLocation()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLocation()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLocation()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLocation()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLocation()I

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLength()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLength()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLength()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_5

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLength()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLength()I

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeMetadata()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeMetadata()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeMetadata()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_7

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeMetadata()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeMetadata()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasArtworkWidth()Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasArtworkWidth()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasArtworkWidth()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_9

    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getArtworkWidth()D

    .line 119
    .line 120
    .line 121
    move-result-wide v1

    .line 122
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 123
    .line 124
    .line 125
    move-result-wide v1

    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getArtworkWidth()D

    .line 127
    .line 128
    .line 129
    move-result-wide v4

    .line 130
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 131
    .line 132
    .line 133
    move-result-wide v4

    .line 134
    cmp-long v1, v1, v4

    .line 135
    .line 136
    if-eqz v1, :cond_9

    .line 137
    .line 138
    return v3

    .line 139
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasArtworkHeight()Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasArtworkHeight()Z

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    if-eq v1, v2, :cond_a

    .line 148
    .line 149
    return v3

    .line 150
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasArtworkHeight()Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_b

    .line 155
    .line 156
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getArtworkHeight()D

    .line 157
    .line 158
    .line 159
    move-result-wide v1

    .line 160
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 161
    .line 162
    .line 163
    move-result-wide v1

    .line 164
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getArtworkHeight()D

    .line 165
    .line 166
    .line 167
    move-result-wide v4

    .line 168
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 169
    .line 170
    .line 171
    move-result-wide v4

    .line 172
    cmp-long v1, v1, v4

    .line 173
    .line 174
    if-eqz v1, :cond_b

    .line 175
    .line 176
    return v3

    .line 177
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeLyrics()Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeLyrics()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeLyrics()Z

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-eqz v1, :cond_d

    .line 193
    .line 194
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeLyrics()Z

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeLyrics()Z

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    if-eq v1, v2, :cond_d

    .line 203
    .line 204
    return v3

    .line 205
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeSections()Z

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeSections()Z

    .line 210
    .line 211
    .line 212
    move-result v2

    .line 213
    if-eq v1, v2, :cond_e

    .line 214
    .line 215
    return v3

    .line 216
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeSections()Z

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    if-eqz v1, :cond_f

    .line 221
    .line 222
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeSections()Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeSections()Z

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    if-eq v1, v2, :cond_f

    .line 231
    .line 232
    return v3

    .line 233
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeInfo()Z

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeInfo()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeInfo()Z

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    if-eqz v1, :cond_11

    .line 249
    .line 250
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeInfo()Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeInfo()Z

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    if-eq v1, v2, :cond_11

    .line 259
    .line 260
    return v3

    .line 261
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeLanguageOptions()Z

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeLanguageOptions()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeLanguageOptions()Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-eqz v1, :cond_13

    .line 277
    .line 278
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeLanguageOptions()Z

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeLanguageOptions()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasContext()Z

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasContext()Z

    .line 294
    .line 295
    .line 296
    move-result v2

    .line 297
    if-eq v1, v2, :cond_14

    .line 298
    .line 299
    return v3

    .line 300
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasContext()Z

    .line 301
    .line 302
    .line 303
    move-result v1

    .line 304
    if-eqz v1, :cond_15

    .line 305
    .line 306
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;->equals(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    if-nez v1, :cond_15

    .line 319
    .line 320
    return v3

    .line 321
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasRequestID()Z

    .line 322
    .line 323
    .line 324
    move-result v1

    .line 325
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasRequestID()Z

    .line 326
    .line 327
    .line 328
    move-result v2

    .line 329
    if-eq v1, v2, :cond_16

    .line 330
    .line 331
    return v3

    .line 332
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasRequestID()Z

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    if-eqz v1, :cond_17

    .line 337
    .line 338
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestID()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestID()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v2

    .line 346
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v1

    .line 350
    if-nez v1, :cond_17

    .line 351
    .line 352
    return v3

    .line 353
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContentItemIdentifiersList()Lcom/google/protobuf/w0;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContentItemIdentifiersList()Lcom/google/protobuf/w0;

    .line 358
    .line 359
    .line 360
    move-result-object v2

    .line 361
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v1

    .line 365
    if-nez v1, :cond_18

    .line 366
    .line 367
    return v3

    .line 368
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasReturnContentItemAssetsInUserCompletion()Z

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasReturnContentItemAssetsInUserCompletion()Z

    .line 373
    .line 374
    .line 375
    move-result v2

    .line 376
    if-eq v1, v2, :cond_19

    .line 377
    .line 378
    return v3

    .line 379
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasReturnContentItemAssetsInUserCompletion()Z

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    if-eqz v1, :cond_1a

    .line 384
    .line 385
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getReturnContentItemAssetsInUserCompletion()Z

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getReturnContentItemAssetsInUserCompletion()Z

    .line 390
    .line 391
    .line 392
    move-result v2

    .line 393
    if-eq v1, v2, :cond_1a

    .line 394
    .line 395
    return v3

    .line 396
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasPlayerPath()Z

    .line 397
    .line 398
    .line 399
    move-result v1

    .line 400
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasPlayerPath()Z

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    if-eq v1, v2, :cond_1b

    .line 405
    .line 406
    return v3

    .line 407
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasPlayerPath()Z

    .line 408
    .line 409
    .line 410
    move-result v1

    .line 411
    if-eqz v1, :cond_1c

    .line 412
    .line 413
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 418
    .line 419
    .line 420
    move-result-object v2

    .line 421
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->equals(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v1

    .line 425
    if-nez v1, :cond_1c

    .line 426
    .line 427
    return v3

    .line 428
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasCachingPolicy()Z

    .line 429
    .line 430
    .line 431
    move-result v1

    .line 432
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasCachingPolicy()Z

    .line 433
    .line 434
    .line 435
    move-result v2

    .line 436
    if-eq v1, v2, :cond_1d

    .line 437
    .line 438
    return v3

    .line 439
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasCachingPolicy()Z

    .line 440
    .line 441
    .line 442
    move-result v1

    .line 443
    if-eqz v1, :cond_1e

    .line 444
    .line 445
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getCachingPolicy()I

    .line 446
    .line 447
    .line 448
    move-result v1

    .line 449
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getCachingPolicy()I

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    if-eq v1, v2, :cond_1e

    .line 454
    .line 455
    return v3

    .line 456
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLabel()Z

    .line 457
    .line 458
    .line 459
    move-result v1

    .line 460
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLabel()Z

    .line 461
    .line 462
    .line 463
    move-result v2

    .line 464
    if-eq v1, v2, :cond_1f

    .line 465
    .line 466
    return v3

    .line 467
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLabel()Z

    .line 468
    .line 469
    .line 470
    move-result v1

    .line 471
    if-eqz v1, :cond_20

    .line 472
    .line 473
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLabel()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v1

    .line 477
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLabel()Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v2

    .line 481
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 482
    .line 483
    .line 484
    move-result v1

    .line 485
    if-nez v1, :cond_20

    .line 486
    .line 487
    return v3

    .line 488
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIsLegacyNowPlayingInfoRequest()Z

    .line 489
    .line 490
    .line 491
    move-result v1

    .line 492
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIsLegacyNowPlayingInfoRequest()Z

    .line 493
    .line 494
    .line 495
    move-result v2

    .line 496
    if-eq v1, v2, :cond_21

    .line 497
    .line 498
    return v3

    .line 499
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIsLegacyNowPlayingInfoRequest()Z

    .line 500
    .line 501
    .line 502
    move-result v1

    .line 503
    if-eqz v1, :cond_22

    .line 504
    .line 505
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIsLegacyNowPlayingInfoRequest()Z

    .line 506
    .line 507
    .line 508
    move-result v1

    .line 509
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIsLegacyNowPlayingInfoRequest()Z

    .line 510
    .line 511
    .line 512
    move-result v2

    .line 513
    if-eq v1, v2, :cond_22

    .line 514
    .line 515
    return v3

    .line 516
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeParticipants()Z

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeParticipants()Z

    .line 521
    .line 522
    .line 523
    move-result v2

    .line 524
    if-eq v1, v2, :cond_23

    .line 525
    .line 526
    return v3

    .line 527
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeParticipants()Z

    .line 528
    .line 529
    .line 530
    move-result v1

    .line 531
    if-eqz v1, :cond_24

    .line 532
    .line 533
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeParticipants()Z

    .line 534
    .line 535
    .line 536
    move-result v1

    .line 537
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeParticipants()Z

    .line 538
    .line 539
    .line 540
    move-result v2

    .line 541
    if-eq v1, v2, :cond_24

    .line 542
    .line 543
    return v3

    .line 544
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeAvailableArtworkFormats()Z

    .line 545
    .line 546
    .line 547
    move-result v1

    .line 548
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeAvailableArtworkFormats()Z

    .line 549
    .line 550
    .line 551
    move-result v2

    .line 552
    if-eq v1, v2, :cond_25

    .line 553
    .line 554
    return v3

    .line 555
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeAvailableArtworkFormats()Z

    .line 556
    .line 557
    .line 558
    move-result v1

    .line 559
    if-eqz v1, :cond_26

    .line 560
    .line 561
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeAvailableArtworkFormats()Z

    .line 562
    .line 563
    .line 564
    move-result v1

    .line 565
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeAvailableArtworkFormats()Z

    .line 566
    .line 567
    .line 568
    move-result v2

    .line 569
    if-eq v1, v2, :cond_26

    .line 570
    .line 571
    return v3

    .line 572
    :cond_26
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedArtworkFormatsList()Lcom/google/protobuf/w0;

    .line 573
    .line 574
    .line 575
    move-result-object v1

    .line 576
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedArtworkFormatsList()Lcom/google/protobuf/w0;

    .line 577
    .line 578
    .line 579
    move-result-object v2

    .line 580
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 581
    .line 582
    .line 583
    move-result v1

    .line 584
    if-nez v1, :cond_27

    .line 585
    .line 586
    return v3

    .line 587
    :cond_27
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedRemoteArtworkFormatsList()Lcom/google/protobuf/w0;

    .line 588
    .line 589
    .line 590
    move-result-object v1

    .line 591
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedRemoteArtworkFormatsList()Lcom/google/protobuf/w0;

    .line 592
    .line 593
    .line 594
    move-result-object v2

    .line 595
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 596
    .line 597
    .line 598
    move-result v1

    .line 599
    if-nez v1, :cond_28

    .line 600
    .line 601
    return v3

    .line 602
    :cond_28
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 603
    .line 604
    .line 605
    move-result-object p0

    .line 606
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 607
    .line 608
    .line 609
    move-result-object p1

    .line 610
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 611
    .line 612
    .line 613
    move-result p0

    .line 614
    if-nez p0, :cond_29

    .line 615
    .line 616
    return v3

    .line 617
    :cond_29
    return v0
.end method

.method public getArtworkHeight()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->artworkHeight_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getArtworkWidth()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->artworkWidth_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getCachingPolicy()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->cachingPolicy_:I

    .line 2
    .line 3
    return p0
.end method

.method public getContentItemIdentifiers(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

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

.method public getContentItemIdentifiersBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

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

.method public getContentItemIdentifiersCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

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

.method public getContentItemIdentifiersList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    return-object p0
.end method

.method public bridge synthetic getContentItemIdentifiersList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContentItemIdentifiersList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getContextOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getIncludeAvailableArtworkFormats()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeAvailableArtworkFormats_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeInfo()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeInfo_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeLanguageOptions()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeLanguageOptions_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeLyrics()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeLyrics_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeMetadata()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeMetadata_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeParticipants()Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeParticipants_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeSections()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeSections_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsLegacyNowPlayingInfoRequest()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->isLegacyNowPlayingInfoRequest_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->label_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->label_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getLabelBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->label_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->label_:Ljava/lang/Object;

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

.method public getLength()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->length_:I

    .line 2
    .line 3
    return p0
.end method

.method public getLocation()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->location_:I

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
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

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

.method public getRequestID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getRequestIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestID_:Ljava/lang/Object;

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

.method public getRequestedArtworkFormats(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getRequestedArtworkFormatsBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getRequestedArtworkFormatsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getRequestedArtworkFormatsList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    return-object p0
.end method

.method public bridge synthetic getRequestedArtworkFormatsList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedArtworkFormatsList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getRequestedRemoteArtworkFormats(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getRequestedRemoteArtworkFormatsBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getRequestedRemoteArtworkFormatsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getRequestedRemoteArtworkFormatsList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    return-object p0
.end method

.method public bridge synthetic getRequestedRemoteArtworkFormatsList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedRemoteArtworkFormatsList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getReturnContentItemAssetsInUserCompletion()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->returnContentItemAssetsInUserCompletion_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSerializedSize()I
    .locals 7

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->location_:I

    .line 15
    .line 16
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->k(II)I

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
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    and-int/2addr v1, v3

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->length_:I

    .line 29
    .line 30
    invoke-static {v3, v1}, Lcom/google/protobuf/k;->k(II)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/2addr v0, v1

    .line 35
    :cond_2
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 36
    .line 37
    const/4 v4, 0x4

    .line 38
    and-int/2addr v1, v4

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    add-int/2addr v0, v1

    .line 47
    :cond_3
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 48
    .line 49
    const/16 v5, 0x8

    .line 50
    .line 51
    and-int/2addr v1, v5

    .line 52
    if-eqz v1, :cond_4

    .line 53
    .line 54
    invoke-static {v4}, Lcom/google/protobuf/k;->e(I)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    add-int/2addr v0, v1

    .line 59
    :cond_4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 60
    .line 61
    const/16 v4, 0x10

    .line 62
    .line 63
    and-int/2addr v1, v4

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    const/4 v1, 0x5

    .line 67
    invoke-static {v1}, Lcom/google/protobuf/k;->e(I)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    add-int/2addr v0, v1

    .line 72
    :cond_5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 73
    .line 74
    and-int/lit8 v1, v1, 0x20

    .line 75
    .line 76
    if-eqz v1, :cond_6

    .line 77
    .line 78
    const/4 v1, 0x6

    .line 79
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    add-int/2addr v0, v1

    .line 84
    :cond_6
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 85
    .line 86
    and-int/lit8 v1, v1, 0x40

    .line 87
    .line 88
    if-eqz v1, :cond_7

    .line 89
    .line 90
    const/4 v1, 0x7

    .line 91
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    add-int/2addr v0, v1

    .line 96
    :cond_7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 97
    .line 98
    and-int/lit16 v1, v1, 0x80

    .line 99
    .line 100
    if-eqz v1, :cond_8

    .line 101
    .line 102
    invoke-static {v5}, Lcom/google/protobuf/k;->b(I)I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    add-int/2addr v0, v1

    .line 107
    :cond_8
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 108
    .line 109
    and-int/lit16 v1, v1, 0x100

    .line 110
    .line 111
    if-eqz v1, :cond_9

    .line 112
    .line 113
    const/16 v1, 0x9

    .line 114
    .line 115
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    add-int/2addr v0, v1

    .line 120
    :cond_9
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 121
    .line 122
    and-int/lit16 v1, v1, 0x200

    .line 123
    .line 124
    if-eqz v1, :cond_a

    .line 125
    .line 126
    const/16 v1, 0xa

    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-static {v1, v5}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    add-int/2addr v0, v1

    .line 137
    :cond_a
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 138
    .line 139
    and-int/lit16 v1, v1, 0x400

    .line 140
    .line 141
    if-eqz v1, :cond_b

    .line 142
    .line 143
    const/16 v1, 0xb

    .line 144
    .line 145
    iget-object v5, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestID_:Ljava/lang/Object;

    .line 146
    .line 147
    invoke-static {v1, v5}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    add-int/2addr v0, v1

    .line 152
    :cond_b
    move v1, v2

    .line 153
    move v5, v1

    .line 154
    :goto_1
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 155
    .line 156
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 157
    .line 158
    .line 159
    move-result v6

    .line 160
    if-ge v1, v6, :cond_c

    .line 161
    .line 162
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 163
    .line 164
    invoke-interface {v6, v1}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    invoke-static {v6}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 169
    .line 170
    .line 171
    move-result v6

    .line 172
    add-int/2addr v5, v6

    .line 173
    add-int/lit8 v1, v1, 0x1

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_c
    add-int/2addr v0, v5

    .line 177
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContentItemIdentifiersList()Lcom/google/protobuf/w0;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    add-int/2addr v1, v0

    .line 186
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 187
    .line 188
    and-int/lit16 v0, v0, 0x800

    .line 189
    .line 190
    if-eqz v0, :cond_d

    .line 191
    .line 192
    const/16 v0, 0xd

    .line 193
    .line 194
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    add-int/2addr v1, v0

    .line 199
    :cond_d
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 200
    .line 201
    and-int/lit16 v0, v0, 0x1000

    .line 202
    .line 203
    if-eqz v0, :cond_e

    .line 204
    .line 205
    const/16 v0, 0xe

    .line 206
    .line 207
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    invoke-static {v0, v5}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    add-int/2addr v1, v0

    .line 216
    :cond_e
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 217
    .line 218
    and-int/lit16 v0, v0, 0x2000

    .line 219
    .line 220
    if-eqz v0, :cond_f

    .line 221
    .line 222
    const/16 v0, 0xf

    .line 223
    .line 224
    iget v5, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->cachingPolicy_:I

    .line 225
    .line 226
    invoke-static {v0, v5}, Lcom/google/protobuf/k;->k(II)I

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    add-int/2addr v1, v0

    .line 231
    :cond_f
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 232
    .line 233
    and-int/lit16 v0, v0, 0x4000

    .line 234
    .line 235
    if-eqz v0, :cond_10

    .line 236
    .line 237
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->label_:Ljava/lang/Object;

    .line 238
    .line 239
    invoke-static {v4, v0}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    add-int/2addr v1, v0

    .line 244
    :cond_10
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 245
    .line 246
    const v4, 0x8000

    .line 247
    .line 248
    .line 249
    and-int/2addr v0, v4

    .line 250
    if-eqz v0, :cond_11

    .line 251
    .line 252
    const/16 v0, 0x11

    .line 253
    .line 254
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    add-int/2addr v1, v0

    .line 259
    :cond_11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 260
    .line 261
    const/high16 v4, 0x10000

    .line 262
    .line 263
    and-int/2addr v0, v4

    .line 264
    if-eqz v0, :cond_12

    .line 265
    .line 266
    const/16 v0, 0x12

    .line 267
    .line 268
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    add-int/2addr v1, v0

    .line 273
    :cond_12
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 274
    .line 275
    const/high16 v4, 0x20000

    .line 276
    .line 277
    and-int/2addr v0, v4

    .line 278
    if-eqz v0, :cond_13

    .line 279
    .line 280
    const/16 v0, 0x13

    .line 281
    .line 282
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    add-int/2addr v1, v0

    .line 287
    :cond_13
    move v0, v2

    .line 288
    move v4, v0

    .line 289
    :goto_2
    iget-object v5, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 290
    .line 291
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    if-ge v0, v5, :cond_14

    .line 296
    .line 297
    iget-object v5, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 298
    .line 299
    invoke-interface {v5, v0}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    invoke-static {v5}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 304
    .line 305
    .line 306
    move-result v5

    .line 307
    add-int/2addr v4, v5

    .line 308
    add-int/lit8 v0, v0, 0x1

    .line 309
    .line 310
    goto :goto_2

    .line 311
    :cond_14
    add-int/2addr v1, v4

    .line 312
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedArtworkFormatsList()Lcom/google/protobuf/w0;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    mul-int/2addr v0, v3

    .line 321
    add-int/2addr v0, v1

    .line 322
    move v1, v2

    .line 323
    :goto_3
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 324
    .line 325
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 326
    .line 327
    .line 328
    move-result v4

    .line 329
    if-ge v2, v4, :cond_15

    .line 330
    .line 331
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 332
    .line 333
    invoke-interface {v4, v2}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v4

    .line 337
    invoke-static {v4}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 338
    .line 339
    .line 340
    move-result v4

    .line 341
    add-int/2addr v1, v4

    .line 342
    add-int/lit8 v2, v2, 0x1

    .line 343
    .line 344
    goto :goto_3

    .line 345
    :cond_15
    add-int/2addr v0, v1

    .line 346
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedRemoteArtworkFormatsList()Lcom/google/protobuf/w0;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 351
    .line 352
    .line 353
    move-result v1

    .line 354
    mul-int/2addr v1, v3

    .line 355
    add-int/2addr v1, v0

    .line 356
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-virtual {v0}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    add-int/2addr v0, v1

    .line 365
    iput v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 366
    .line 367
    return v0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasArtworkHeight()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasArtworkWidth()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasCachingPolicy()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasContext()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasIncludeAvailableArtworkFormats()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasIncludeInfo()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasIncludeLanguageOptions()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasIncludeLyrics()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasIncludeMetadata()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasIncludeParticipants()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasIncludeSections()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasIsLegacyNowPlayingInfoRequest()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasLabel()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasLength()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasLocation()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasPlayerPath()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasRequestID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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

.method public hasReturnContentItemAssetsInUserCompletion()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLocation()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLocation()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    add-int/2addr v0, v1

    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLength()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    const/16 v1, 0x25

    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLength()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    add-int/2addr v0, v1

    .line 54
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeMetadata()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    const/16 v1, 0x25

    .line 61
    .line 62
    const/4 v3, 0x3

    .line 63
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeMetadata()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    add-int/2addr v0, v1

    .line 76
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasArtworkWidth()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_4

    .line 81
    .line 82
    const/16 v1, 0x25

    .line 83
    .line 84
    const/4 v3, 0x4

    .line 85
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getArtworkWidth()D

    .line 90
    .line 91
    .line 92
    move-result-wide v3

    .line 93
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 94
    .line 95
    .line 96
    move-result-wide v3

    .line 97
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    add-int/2addr v0, v1

    .line 102
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasArtworkHeight()Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_5

    .line 107
    .line 108
    const/16 v1, 0x25

    .line 109
    .line 110
    const/4 v3, 0x5

    .line 111
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getArtworkHeight()D

    .line 116
    .line 117
    .line 118
    move-result-wide v3

    .line 119
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 120
    .line 121
    .line 122
    move-result-wide v3

    .line 123
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    add-int/2addr v0, v1

    .line 128
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeLyrics()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeLyrics()Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    add-int/2addr v0, v1

    .line 150
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeSections()Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_7

    .line 155
    .line 156
    const/16 v1, 0x25

    .line 157
    .line 158
    const/4 v3, 0x7

    .line 159
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeSections()Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    add-int/2addr v0, v1

    .line 172
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeInfo()Z

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    if-eqz v1, :cond_8

    .line 177
    .line 178
    const/16 v1, 0x25

    .line 179
    .line 180
    const/16 v3, 0x8

    .line 181
    .line 182
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeInfo()Z

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    add-int/2addr v0, v1

    .line 195
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeLanguageOptions()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeLanguageOptions()Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    add-int/2addr v0, v1

    .line 218
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasContext()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;->hashCode()I

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    add-int/2addr v0, v1

    .line 241
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasRequestID()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestID()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    add-int/2addr v0, v1

    .line 264
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContentItemIdentifiersCount()I

    .line 265
    .line 266
    .line 267
    move-result v1

    .line 268
    if-lez v1, :cond_c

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContentItemIdentifiersList()Lcom/google/protobuf/w0;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    add-int/2addr v0, v1

    .line 287
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasReturnContentItemAssetsInUserCompletion()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getReturnContentItemAssetsInUserCompletion()Z

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    add-int/2addr v0, v1

    .line 310
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasPlayerPath()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->hashCode()I

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    add-int/2addr v0, v1

    .line 333
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasCachingPolicy()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getCachingPolicy()I

    .line 348
    .line 349
    .line 350
    move-result v1

    .line 351
    add-int/2addr v0, v1

    .line 352
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLabel()Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    if-eqz v1, :cond_10

    .line 357
    .line 358
    const/16 v1, 0x25

    .line 359
    .line 360
    const/16 v3, 0x10

    .line 361
    .line 362
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLabel()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 371
    .line 372
    .line 373
    move-result v1

    .line 374
    add-int/2addr v0, v1

    .line 375
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIsLegacyNowPlayingInfoRequest()Z

    .line 376
    .line 377
    .line 378
    move-result v1

    .line 379
    if-eqz v1, :cond_11

    .line 380
    .line 381
    const/16 v1, 0x25

    .line 382
    .line 383
    const/16 v3, 0x11

    .line 384
    .line 385
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIsLegacyNowPlayingInfoRequest()Z

    .line 390
    .line 391
    .line 392
    move-result v1

    .line 393
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    add-int/2addr v0, v1

    .line 398
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeParticipants()Z

    .line 399
    .line 400
    .line 401
    move-result v1

    .line 402
    if-eqz v1, :cond_12

    .line 403
    .line 404
    const/16 v1, 0x25

    .line 405
    .line 406
    const/16 v3, 0x12

    .line 407
    .line 408
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 409
    .line 410
    .line 411
    move-result v0

    .line 412
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeParticipants()Z

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 417
    .line 418
    .line 419
    move-result v1

    .line 420
    add-int/2addr v0, v1

    .line 421
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeAvailableArtworkFormats()Z

    .line 422
    .line 423
    .line 424
    move-result v1

    .line 425
    if-eqz v1, :cond_13

    .line 426
    .line 427
    const/16 v1, 0x25

    .line 428
    .line 429
    const/16 v3, 0x13

    .line 430
    .line 431
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 432
    .line 433
    .line 434
    move-result v0

    .line 435
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeAvailableArtworkFormats()Z

    .line 436
    .line 437
    .line 438
    move-result v1

    .line 439
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 440
    .line 441
    .line 442
    move-result v1

    .line 443
    add-int/2addr v0, v1

    .line 444
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedArtworkFormatsCount()I

    .line 445
    .line 446
    .line 447
    move-result v1

    .line 448
    if-lez v1, :cond_14

    .line 449
    .line 450
    const/16 v1, 0x25

    .line 451
    .line 452
    const/16 v3, 0x14

    .line 453
    .line 454
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 455
    .line 456
    .line 457
    move-result v0

    .line 458
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedArtworkFormatsList()Lcom/google/protobuf/w0;

    .line 459
    .line 460
    .line 461
    move-result-object v1

    .line 462
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 463
    .line 464
    .line 465
    move-result v1

    .line 466
    add-int/2addr v0, v1

    .line 467
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedRemoteArtworkFormatsCount()I

    .line 468
    .line 469
    .line 470
    move-result v1

    .line 471
    if-lez v1, :cond_15

    .line 472
    .line 473
    const/16 v1, 0x25

    .line 474
    .line 475
    const/16 v3, 0x15

    .line 476
    .line 477
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestedRemoteArtworkFormatsList()Lcom/google/protobuf/w0;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 486
    .line 487
    .line 488
    move-result v1

    .line 489
    add-int/2addr v0, v1

    .line 490
    :cond_15
    mul-int/lit8 v0, v0, 0x1d

    .line 491
    .line 492
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 493
    .line 494
    .line 495
    move-result-object v1

    .line 496
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 497
    .line 498
    .line 499
    move-result v1

    .line 500
    add-int/2addr v1, v0

    .line 501
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 502
    .line 503
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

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
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->memoizedIsInitialized:B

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
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->location_:I

    .line 8
    .line 9
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->length_:I

    .line 19
    .line 20
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeMetadata_:Z

    .line 31
    .line 32
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->artworkWidth_:D

    .line 43
    .line 44
    invoke-virtual {p1, v1, v3, v4}, Lcom/google/protobuf/k;->B(ID)V

    .line 45
    .line 46
    .line 47
    :cond_3
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->artworkHeight_:D

    .line 56
    .line 57
    invoke-virtual {p1, v0, v3, v4}, Lcom/google/protobuf/k;->B(ID)V

    .line 58
    .line 59
    .line 60
    :cond_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 61
    .line 62
    and-int/lit8 v0, v0, 0x20

    .line 63
    .line 64
    if-eqz v0, :cond_5

    .line 65
    .line 66
    const/4 v0, 0x6

    .line 67
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeLyrics_:Z

    .line 68
    .line 69
    invoke-virtual {p1, v0, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 70
    .line 71
    .line 72
    :cond_5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 73
    .line 74
    and-int/lit8 v0, v0, 0x40

    .line 75
    .line 76
    if-eqz v0, :cond_6

    .line 77
    .line 78
    const/4 v0, 0x7

    .line 79
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeSections_:Z

    .line 80
    .line 81
    invoke-virtual {p1, v0, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 82
    .line 83
    .line 84
    :cond_6
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 85
    .line 86
    and-int/lit16 v0, v0, 0x80

    .line 87
    .line 88
    if-eqz v0, :cond_7

    .line 89
    .line 90
    iget-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeInfo_:Z

    .line 91
    .line 92
    invoke-virtual {p1, v2, v0}, Lcom/google/protobuf/k;->x(IZ)V

    .line 93
    .line 94
    .line 95
    :cond_7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeLanguageOptions_:Z

    .line 104
    .line 105
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 106
    .line 107
    .line 108
    :cond_8
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 121
    .line 122
    .line 123
    :cond_9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 124
    .line 125
    and-int/lit16 v0, v0, 0x400

    .line 126
    .line 127
    if-eqz v0, :cond_a

    .line 128
    .line 129
    const/16 v0, 0xb

    .line 130
    .line 131
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestID_:Ljava/lang/Object;

    .line 132
    .line 133
    invoke-static {p1, v0, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_a
    const/4 v0, 0x0

    .line 137
    move v2, v0

    .line 138
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 139
    .line 140
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    if-ge v2, v3, :cond_b

    .line 145
    .line 146
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 147
    .line 148
    invoke-interface {v3, v2}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    const/16 v4, 0xc

    .line 153
    .line 154
    invoke-static {p1, v4, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    add-int/lit8 v2, v2, 0x1

    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_b
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 161
    .line 162
    and-int/lit16 v2, v2, 0x800

    .line 163
    .line 164
    if-eqz v2, :cond_c

    .line 165
    .line 166
    const/16 v2, 0xd

    .line 167
    .line 168
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->returnContentItemAssetsInUserCompletion_:Z

    .line 169
    .line 170
    invoke-virtual {p1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 171
    .line 172
    .line 173
    :cond_c
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 174
    .line 175
    and-int/lit16 v2, v2, 0x1000

    .line 176
    .line 177
    if-eqz v2, :cond_d

    .line 178
    .line 179
    const/16 v2, 0xe

    .line 180
    .line 181
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-virtual {p1, v2, v3}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 186
    .line 187
    .line 188
    :cond_d
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 189
    .line 190
    and-int/lit16 v2, v2, 0x2000

    .line 191
    .line 192
    if-eqz v2, :cond_e

    .line 193
    .line 194
    const/16 v2, 0xf

    .line 195
    .line 196
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->cachingPolicy_:I

    .line 197
    .line 198
    invoke-virtual {p1, v2, v3}, Lcom/google/protobuf/k;->H(II)V

    .line 199
    .line 200
    .line 201
    :cond_e
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 202
    .line 203
    and-int/lit16 v2, v2, 0x4000

    .line 204
    .line 205
    if-eqz v2, :cond_f

    .line 206
    .line 207
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->label_:Ljava/lang/Object;

    .line 208
    .line 209
    invoke-static {p1, v1, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    :cond_f
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 213
    .line 214
    const v2, 0x8000

    .line 215
    .line 216
    .line 217
    and-int/2addr v1, v2

    .line 218
    if-eqz v1, :cond_10

    .line 219
    .line 220
    const/16 v1, 0x11

    .line 221
    .line 222
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->isLegacyNowPlayingInfoRequest_:Z

    .line 223
    .line 224
    invoke-virtual {p1, v1, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 225
    .line 226
    .line 227
    :cond_10
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 228
    .line 229
    const/high16 v2, 0x10000

    .line 230
    .line 231
    and-int/2addr v1, v2

    .line 232
    if-eqz v1, :cond_11

    .line 233
    .line 234
    const/16 v1, 0x12

    .line 235
    .line 236
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeParticipants_:Z

    .line 237
    .line 238
    invoke-virtual {p1, v1, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 239
    .line 240
    .line 241
    :cond_11
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->bitField0_:I

    .line 242
    .line 243
    const/high16 v2, 0x20000

    .line 244
    .line 245
    and-int/2addr v1, v2

    .line 246
    if-eqz v1, :cond_12

    .line 247
    .line 248
    const/16 v1, 0x13

    .line 249
    .line 250
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->includeAvailableArtworkFormats_:Z

    .line 251
    .line 252
    invoke-virtual {p1, v1, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 253
    .line 254
    .line 255
    :cond_12
    move v1, v0

    .line 256
    :goto_1
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 257
    .line 258
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    if-ge v1, v2, :cond_13

    .line 263
    .line 264
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 265
    .line 266
    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    const/16 v3, 0x14

    .line 271
    .line 272
    invoke-static {p1, v3, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    add-int/lit8 v1, v1, 0x1

    .line 276
    .line 277
    goto :goto_1

    .line 278
    :cond_13
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 279
    .line 280
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 281
    .line 282
    .line 283
    move-result v1

    .line 284
    if-ge v0, v1, :cond_14

    .line 285
    .line 286
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 287
    .line 288
    invoke-interface {v1, v0}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    const/16 v2, 0x15

    .line 293
    .line 294
    invoke-static {p1, v2, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    add-int/lit8 v0, v0, 0x1

    .line 298
    .line 299
    goto :goto_2

    .line 300
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 305
    .line 306
    .line 307
    return-void
.end method
