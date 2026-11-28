.class public final Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReferenceOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/RadioContentReference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LibraryItemContentReference"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;,
        Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;
    }
.end annotation


# static fields
.field public static final ALBUMARTISTNAME_FIELD_NUMBER:I = 0x1

.field public static final ALBUMDISCCOUNT_FIELD_NUMBER:I = 0x7

.field public static final ALBUMNAME_FIELD_NUMBER:I = 0x2

.field public static final ALBUMTRACKCOUNT_FIELD_NUMBER:I = 0x11

.field public static final ARTISTNAME_FIELD_NUMBER:I = 0x3

.field public static final CLOUDID_FIELD_NUMBER:I = 0x10

.field public static final COMPOSERNAME_FIELD_NUMBER:I = 0x4

.field public static final CONTENTTYPE_FIELD_NUMBER:I = 0x5

.field public static final COPYRIGHTTEXT_FIELD_NUMBER:I = 0x6

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

.field public static final DISCNUMBER_FIELD_NUMBER:I = 0x8

.field public static final DURATION_FIELD_NUMBER:I = 0xc

.field public static final FILESIZE_FIELD_NUMBER:I = 0x9

.field public static final GENRENAME_FIELD_NUMBER:I = 0xa

.field public static final ISCOMPILATION_FIELD_NUMBER:I = 0xb

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER:I = 0x14

.field public static final STOREADAMID_FIELD_NUMBER:I = 0xe

.field public static final TITLE_FIELD_NUMBER:I = 0xd

.field public static final TRACKNUMBER_FIELD_NUMBER:I = 0x12

.field public static final YEAR_FIELD_NUMBER:I = 0x13

.field private static final serialVersionUID:J


# instance fields
.field private volatile albumArtistName_:Ljava/lang/Object;

.field private albumDiscCount_:I

.field private volatile albumName_:Ljava/lang/Object;

.field private albumTrackCount_:I

.field private volatile artistName_:Ljava/lang/Object;

.field private bitField0_:I

.field private cloudID_:J

.field private volatile composerName_:Ljava/lang/Object;

.field private contentType_:I

.field private volatile copyrightText_:Ljava/lang/Object;

.field private discNumber_:I

.field private duration_:D

.field private fileSize_:D

.field private volatile genreName_:Ljava/lang/Object;

.field private isCompilation_:Z

.field private memoizedIsInitialized:B

.field private volatile playbackAuthorizationToken_:Ljava/lang/Object;

.field private storeAdamID_:J

.field private volatile title_:Ljava/lang/Object;

.field private trackNumber_:I

.field private year_:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 4

    .line 23
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    .line 24
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumArtistName_:Ljava/lang/Object;

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumName_:Ljava/lang/Object;

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->artistName_:Ljava/lang/Object;

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->composerName_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 28
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->contentType_:I

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->copyrightText_:Ljava/lang/Object;

    .line 30
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumDiscCount_:I

    .line 31
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->discNumber_:I

    const-wide/16 v2, 0x0

    .line 32
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->fileSize_:D

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->genreName_:Ljava/lang/Object;

    .line 34
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->isCompilation_:Z

    .line 35
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->duration_:D

    .line 36
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->title_:Ljava/lang/Object;

    const-wide/16 v2, 0x0

    .line 37
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->storeAdamID_:J

    .line 38
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->cloudID_:J

    .line 39
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumTrackCount_:I

    .line 40
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->trackNumber_:I

    .line 41
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->year_:I

    .line 42
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->playbackAuthorizationToken_:Ljava/lang/Object;

    const/4 v2, -0x1

    .line 43
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->memoizedIsInitialized:B

    .line 44
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumArtistName_:Ljava/lang/Object;

    .line 45
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumName_:Ljava/lang/Object;

    .line 46
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->artistName_:Ljava/lang/Object;

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->composerName_:Ljava/lang/Object;

    .line 48
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->contentType_:I

    .line 49
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->copyrightText_:Ljava/lang/Object;

    .line 50
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->genreName_:Ljava/lang/Object;

    .line 51
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->title_:Ljava/lang/Object;

    .line 52
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->playbackAuthorizationToken_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;-><init>(Lcom/google/protobuf/I$b;)V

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

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumArtistName_:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumName_:Ljava/lang/Object;

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->artistName_:Ljava/lang/Object;

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->composerName_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->contentType_:I

    .line 8
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->copyrightText_:Ljava/lang/Object;

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumDiscCount_:I

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->discNumber_:I

    const-wide/16 v1, 0x0

    .line 11
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->fileSize_:D

    .line 12
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->genreName_:Ljava/lang/Object;

    .line 13
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->isCompilation_:Z

    .line 14
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->duration_:D

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->title_:Ljava/lang/Object;

    const-wide/16 v1, 0x0

    .line 16
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->storeAdamID_:J

    .line 17
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->cloudID_:J

    .line 18
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumTrackCount_:I

    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->trackNumber_:I

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->year_:I

    .line 21
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->playbackAuthorizationToken_:Ljava/lang/Object;

    const/4 p1, -0x1

    .line 22
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic A(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->title_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic B(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->trackNumber_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic C(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->year_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumArtistName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->artistName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->composerName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->copyrightText_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->genreName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->title_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumArtistName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumDiscCount_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumTrackCount_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->artistName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->toBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->toBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic o(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic p(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->cloudID_:J

    .line 2
    .line 3
    return-void
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic q(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->composerName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic r(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->contentType_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic s(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->copyrightText_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic t(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->discNumber_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic u(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->duration_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic v(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->fileSize_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic w(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->genreName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic x(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->isCompilation_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic y(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic z(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->storeAdamID_:J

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
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumArtistName()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumArtistName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumArtistName()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumArtistName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumArtistName()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumName()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumName()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumName()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasArtistName()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasArtistName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasArtistName()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_7

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getArtistName()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getArtistName()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasComposerName()Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasComposerName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasComposerName()Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_9

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getComposerName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getComposerName()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasContentType()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasContentType()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasContentType()Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_b

    .line 161
    .line 162
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->contentType_:I

    .line 163
    .line 164
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->contentType_:I

    .line 165
    .line 166
    if-eq v1, v2, :cond_b

    .line 167
    .line 168
    return v3

    .line 169
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasCopyrightText()Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasCopyrightText()Z

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    if-eq v1, v2, :cond_c

    .line 178
    .line 179
    return v3

    .line 180
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasCopyrightText()Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-eqz v1, :cond_d

    .line 185
    .line 186
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getCopyrightText()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getCopyrightText()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    if-nez v1, :cond_d

    .line 199
    .line 200
    return v3

    .line 201
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumDiscCount()Z

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumDiscCount()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumDiscCount()Z

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    if-eqz v1, :cond_f

    .line 217
    .line 218
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumDiscCount()I

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumDiscCount()I

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    if-eq v1, v2, :cond_f

    .line 227
    .line 228
    return v3

    .line 229
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasDiscNumber()Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasDiscNumber()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasDiscNumber()Z

    .line 241
    .line 242
    .line 243
    move-result v1

    .line 244
    if-eqz v1, :cond_11

    .line 245
    .line 246
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDiscNumber()I

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDiscNumber()I

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    if-eq v1, v2, :cond_11

    .line 255
    .line 256
    return v3

    .line 257
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasFileSize()Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasFileSize()Z

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    if-eq v1, v2, :cond_12

    .line 266
    .line 267
    return v3

    .line 268
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasFileSize()Z

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    if-eqz v1, :cond_13

    .line 273
    .line 274
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getFileSize()D

    .line 275
    .line 276
    .line 277
    move-result-wide v1

    .line 278
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 279
    .line 280
    .line 281
    move-result-wide v1

    .line 282
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getFileSize()D

    .line 283
    .line 284
    .line 285
    move-result-wide v4

    .line 286
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 287
    .line 288
    .line 289
    move-result-wide v4

    .line 290
    cmp-long v1, v1, v4

    .line 291
    .line 292
    if-eqz v1, :cond_13

    .line 293
    .line 294
    return v3

    .line 295
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasGenreName()Z

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasGenreName()Z

    .line 300
    .line 301
    .line 302
    move-result v2

    .line 303
    if-eq v1, v2, :cond_14

    .line 304
    .line 305
    return v3

    .line 306
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasGenreName()Z

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    if-eqz v1, :cond_15

    .line 311
    .line 312
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getGenreName()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getGenreName()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    if-nez v1, :cond_15

    .line 325
    .line 326
    return v3

    .line 327
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasIsCompilation()Z

    .line 328
    .line 329
    .line 330
    move-result v1

    .line 331
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasIsCompilation()Z

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    if-eq v1, v2, :cond_16

    .line 336
    .line 337
    return v3

    .line 338
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasIsCompilation()Z

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    if-eqz v1, :cond_17

    .line 343
    .line 344
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getIsCompilation()Z

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getIsCompilation()Z

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    if-eq v1, v2, :cond_17

    .line 353
    .line 354
    return v3

    .line 355
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasDuration()Z

    .line 356
    .line 357
    .line 358
    move-result v1

    .line 359
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasDuration()Z

    .line 360
    .line 361
    .line 362
    move-result v2

    .line 363
    if-eq v1, v2, :cond_18

    .line 364
    .line 365
    return v3

    .line 366
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasDuration()Z

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    if-eqz v1, :cond_19

    .line 371
    .line 372
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDuration()D

    .line 373
    .line 374
    .line 375
    move-result-wide v1

    .line 376
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 377
    .line 378
    .line 379
    move-result-wide v1

    .line 380
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDuration()D

    .line 381
    .line 382
    .line 383
    move-result-wide v4

    .line 384
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 385
    .line 386
    .line 387
    move-result-wide v4

    .line 388
    cmp-long v1, v1, v4

    .line 389
    .line 390
    if-eqz v1, :cond_19

    .line 391
    .line 392
    return v3

    .line 393
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasTitle()Z

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasTitle()Z

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    if-eq v1, v2, :cond_1a

    .line 402
    .line 403
    return v3

    .line 404
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasTitle()Z

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    if-eqz v1, :cond_1b

    .line 409
    .line 410
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getTitle()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getTitle()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    move-result v1

    .line 422
    if-nez v1, :cond_1b

    .line 423
    .line 424
    return v3

    .line 425
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasStoreAdamID()Z

    .line 426
    .line 427
    .line 428
    move-result v1

    .line 429
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasStoreAdamID()Z

    .line 430
    .line 431
    .line 432
    move-result v2

    .line 433
    if-eq v1, v2, :cond_1c

    .line 434
    .line 435
    return v3

    .line 436
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasStoreAdamID()Z

    .line 437
    .line 438
    .line 439
    move-result v1

    .line 440
    if-eqz v1, :cond_1d

    .line 441
    .line 442
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getStoreAdamID()J

    .line 443
    .line 444
    .line 445
    move-result-wide v1

    .line 446
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getStoreAdamID()J

    .line 447
    .line 448
    .line 449
    move-result-wide v4

    .line 450
    cmp-long v1, v1, v4

    .line 451
    .line 452
    if-eqz v1, :cond_1d

    .line 453
    .line 454
    return v3

    .line 455
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasCloudID()Z

    .line 456
    .line 457
    .line 458
    move-result v1

    .line 459
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasCloudID()Z

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    if-eq v1, v2, :cond_1e

    .line 464
    .line 465
    return v3

    .line 466
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasCloudID()Z

    .line 467
    .line 468
    .line 469
    move-result v1

    .line 470
    if-eqz v1, :cond_1f

    .line 471
    .line 472
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getCloudID()J

    .line 473
    .line 474
    .line 475
    move-result-wide v1

    .line 476
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getCloudID()J

    .line 477
    .line 478
    .line 479
    move-result-wide v4

    .line 480
    cmp-long v1, v1, v4

    .line 481
    .line 482
    if-eqz v1, :cond_1f

    .line 483
    .line 484
    return v3

    .line 485
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumTrackCount()Z

    .line 486
    .line 487
    .line 488
    move-result v1

    .line 489
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumTrackCount()Z

    .line 490
    .line 491
    .line 492
    move-result v2

    .line 493
    if-eq v1, v2, :cond_20

    .line 494
    .line 495
    return v3

    .line 496
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumTrackCount()Z

    .line 497
    .line 498
    .line 499
    move-result v1

    .line 500
    if-eqz v1, :cond_21

    .line 501
    .line 502
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumTrackCount()I

    .line 503
    .line 504
    .line 505
    move-result v1

    .line 506
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumTrackCount()I

    .line 507
    .line 508
    .line 509
    move-result v2

    .line 510
    if-eq v1, v2, :cond_21

    .line 511
    .line 512
    return v3

    .line 513
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasTrackNumber()Z

    .line 514
    .line 515
    .line 516
    move-result v1

    .line 517
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasTrackNumber()Z

    .line 518
    .line 519
    .line 520
    move-result v2

    .line 521
    if-eq v1, v2, :cond_22

    .line 522
    .line 523
    return v3

    .line 524
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasTrackNumber()Z

    .line 525
    .line 526
    .line 527
    move-result v1

    .line 528
    if-eqz v1, :cond_23

    .line 529
    .line 530
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getTrackNumber()I

    .line 531
    .line 532
    .line 533
    move-result v1

    .line 534
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getTrackNumber()I

    .line 535
    .line 536
    .line 537
    move-result v2

    .line 538
    if-eq v1, v2, :cond_23

    .line 539
    .line 540
    return v3

    .line 541
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasYear()Z

    .line 542
    .line 543
    .line 544
    move-result v1

    .line 545
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasYear()Z

    .line 546
    .line 547
    .line 548
    move-result v2

    .line 549
    if-eq v1, v2, :cond_24

    .line 550
    .line 551
    return v3

    .line 552
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasYear()Z

    .line 553
    .line 554
    .line 555
    move-result v1

    .line 556
    if-eqz v1, :cond_25

    .line 557
    .line 558
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getYear()I

    .line 559
    .line 560
    .line 561
    move-result v1

    .line 562
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getYear()I

    .line 563
    .line 564
    .line 565
    move-result v2

    .line 566
    if-eq v1, v2, :cond_25

    .line 567
    .line 568
    return v3

    .line 569
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasPlaybackAuthorizationToken()Z

    .line 570
    .line 571
    .line 572
    move-result v1

    .line 573
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasPlaybackAuthorizationToken()Z

    .line 574
    .line 575
    .line 576
    move-result v2

    .line 577
    if-eq v1, v2, :cond_26

    .line 578
    .line 579
    return v3

    .line 580
    :cond_26
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasPlaybackAuthorizationToken()Z

    .line 581
    .line 582
    .line 583
    move-result v1

    .line 584
    if-eqz v1, :cond_27

    .line 585
    .line 586
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getPlaybackAuthorizationToken()Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v1

    .line 590
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getPlaybackAuthorizationToken()Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v2

    .line 594
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 595
    .line 596
    .line 597
    move-result v1

    .line 598
    if-nez v1, :cond_27

    .line 599
    .line 600
    return v3

    .line 601
    :cond_27
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 602
    .line 603
    .line 604
    move-result-object p0

    .line 605
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 606
    .line 607
    .line 608
    move-result-object p1

    .line 609
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 610
    .line 611
    .line 612
    move-result p0

    .line 613
    if-nez p0, :cond_28

    .line 614
    .line 615
    return v3

    .line 616
    :cond_28
    return v0
.end method

.method public getAlbumArtistName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumArtistName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumArtistName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getAlbumArtistNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumArtistName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumArtistName_:Ljava/lang/Object;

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

.method public getAlbumDiscCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumDiscCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getAlbumName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getAlbumNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumName_:Ljava/lang/Object;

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

.method public getAlbumTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumTrackCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->artistName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->artistName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getArtistNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->artistName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->artistName_:Ljava/lang/Object;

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

.method public getCloudID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->cloudID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getComposerName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->composerName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->composerName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getComposerNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->composerName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->composerName_:Ljava/lang/Object;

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

.method public getContentType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->contentType_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getCopyrightText()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->copyrightText_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->copyrightText_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getCopyrightTextBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->copyrightText_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->copyrightText_:Ljava/lang/Object;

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

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p0

    return-object p0
.end method

.method public getDiscNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->discNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public getDuration()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->duration_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getFileSize()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->fileSize_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getGenreName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->genreName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->genreName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getGenreNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->genreName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->genreName_:Ljava/lang/Object;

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

.method public getIsCompilation()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->isCompilation_:Z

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
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackAuthorizationToken()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getPlaybackAuthorizationTokenBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumArtistName_:Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumName_:Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->artistName_:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-static {v1, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    add-int/2addr v0, v1

    .line 48
    :cond_3
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->composerName_:Ljava/lang/Object;

    .line 56
    .line 57
    invoke-static {v2, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 63
    .line 64
    const/16 v2, 0x10

    .line 65
    .line 66
    and-int/2addr v1, v2

    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    const/4 v1, 0x5

    .line 70
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->contentType_:I

    .line 71
    .line 72
    invoke-static {v1, v4}, Lcom/google/protobuf/k;->f(II)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    add-int/2addr v0, v1

    .line 77
    :cond_5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->copyrightText_:Ljava/lang/Object;

    .line 85
    .line 86
    invoke-static {v1, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    add-int/2addr v0, v1

    .line 91
    :cond_6
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumDiscCount_:I

    .line 99
    .line 100
    invoke-static {v1, v4}, Lcom/google/protobuf/k;->k(II)I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    add-int/2addr v0, v1

    .line 105
    :cond_7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 106
    .line 107
    and-int/lit16 v1, v1, 0x80

    .line 108
    .line 109
    if-eqz v1, :cond_8

    .line 110
    .line 111
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->discNumber_:I

    .line 112
    .line 113
    invoke-static {v3, v1}, Lcom/google/protobuf/k;->k(II)I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    add-int/2addr v0, v1

    .line 118
    :cond_8
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    invoke-static {v1}, Lcom/google/protobuf/k;->e(I)I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    add-int/2addr v0, v1

    .line 131
    :cond_9
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 132
    .line 133
    and-int/lit16 v1, v1, 0x200

    .line 134
    .line 135
    if-eqz v1, :cond_a

    .line 136
    .line 137
    const/16 v1, 0xa

    .line 138
    .line 139
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->genreName_:Ljava/lang/Object;

    .line 140
    .line 141
    invoke-static {v1, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    add-int/2addr v0, v1

    .line 146
    :cond_a
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 147
    .line 148
    and-int/lit16 v1, v1, 0x400

    .line 149
    .line 150
    if-eqz v1, :cond_b

    .line 151
    .line 152
    const/16 v1, 0xb

    .line 153
    .line 154
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    add-int/2addr v0, v1

    .line 159
    :cond_b
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 160
    .line 161
    and-int/lit16 v1, v1, 0x800

    .line 162
    .line 163
    if-eqz v1, :cond_c

    .line 164
    .line 165
    const/16 v1, 0xc

    .line 166
    .line 167
    invoke-static {v1}, Lcom/google/protobuf/k;->e(I)I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    add-int/2addr v0, v1

    .line 172
    :cond_c
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 173
    .line 174
    and-int/lit16 v1, v1, 0x1000

    .line 175
    .line 176
    if-eqz v1, :cond_d

    .line 177
    .line 178
    const/16 v1, 0xd

    .line 179
    .line 180
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->title_:Ljava/lang/Object;

    .line 181
    .line 182
    invoke-static {v1, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    add-int/2addr v0, v1

    .line 187
    :cond_d
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 188
    .line 189
    and-int/lit16 v1, v1, 0x2000

    .line 190
    .line 191
    if-eqz v1, :cond_e

    .line 192
    .line 193
    const/16 v1, 0xe

    .line 194
    .line 195
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->storeAdamID_:J

    .line 196
    .line 197
    invoke-static {v1, v3, v4}, Lcom/google/protobuf/k;->m(IJ)I

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    add-int/2addr v0, v1

    .line 202
    :cond_e
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 203
    .line 204
    and-int/lit16 v1, v1, 0x4000

    .line 205
    .line 206
    if-eqz v1, :cond_f

    .line 207
    .line 208
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->cloudID_:J

    .line 209
    .line 210
    invoke-static {v2, v3, v4}, Lcom/google/protobuf/k;->m(IJ)I

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    add-int/2addr v0, v1

    .line 215
    :cond_f
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 216
    .line 217
    const v2, 0x8000

    .line 218
    .line 219
    .line 220
    and-int/2addr v1, v2

    .line 221
    if-eqz v1, :cond_10

    .line 222
    .line 223
    const/16 v1, 0x11

    .line 224
    .line 225
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumTrackCount_:I

    .line 226
    .line 227
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->k(II)I

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    add-int/2addr v0, v1

    .line 232
    :cond_10
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 233
    .line 234
    const/high16 v2, 0x10000

    .line 235
    .line 236
    and-int/2addr v1, v2

    .line 237
    if-eqz v1, :cond_11

    .line 238
    .line 239
    const/16 v1, 0x12

    .line 240
    .line 241
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->trackNumber_:I

    .line 242
    .line 243
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->k(II)I

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    add-int/2addr v0, v1

    .line 248
    :cond_11
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 249
    .line 250
    const/high16 v2, 0x20000

    .line 251
    .line 252
    and-int/2addr v1, v2

    .line 253
    if-eqz v1, :cond_12

    .line 254
    .line 255
    const/16 v1, 0x13

    .line 256
    .line 257
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->year_:I

    .line 258
    .line 259
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->k(II)I

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    add-int/2addr v0, v1

    .line 264
    :cond_12
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 265
    .line 266
    const/high16 v2, 0x40000

    .line 267
    .line 268
    and-int/2addr v1, v2

    .line 269
    if-eqz v1, :cond_13

    .line 270
    .line 271
    const/16 v1, 0x14

    .line 272
    .line 273
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 274
    .line 275
    invoke-static {v1, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    add-int/2addr v0, v1

    .line 280
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    add-int/2addr v1, v0

    .line 289
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 290
    .line 291
    return v1
.end method

.method public getStoreAdamID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->storeAdamID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->title_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->title_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getTitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->title_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->title_:Ljava/lang/Object;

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

.method public getTrackNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->trackNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getYear()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->year_:I

    .line 2
    .line 3
    return p0
.end method

.method public hasAlbumArtistName()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasAlbumDiscCount()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasAlbumName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasAlbumTrackCount()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasArtistName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasCloudID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasComposerName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasContentType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasCopyrightText()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasDiscNumber()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasDuration()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasFileSize()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasGenreName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasIsCompilation()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasPlaybackAuthorizationToken()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x40000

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

.method public hasStoreAdamID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasTitle()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasTrackNumber()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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

.method public hasYear()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumArtistName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumArtistName()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumName()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasArtistName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getArtistName()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasComposerName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getComposerName()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasContentType()Z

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
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->contentType_:I

    .line 120
    .line 121
    add-int/2addr v0, v1

    .line 122
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasCopyrightText()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getCopyrightText()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    add-int/2addr v0, v1

    .line 144
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumDiscCount()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumDiscCount()I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    add-int/2addr v0, v1

    .line 162
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasDiscNumber()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDiscNumber()I

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    add-int/2addr v0, v1

    .line 181
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasFileSize()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getFileSize()D

    .line 196
    .line 197
    .line 198
    move-result-wide v3

    .line 199
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 200
    .line 201
    .line 202
    move-result-wide v3

    .line 203
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    add-int/2addr v0, v1

    .line 208
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasGenreName()Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-eqz v1, :cond_a

    .line 213
    .line 214
    const/16 v1, 0x25

    .line 215
    .line 216
    const/16 v3, 0xa

    .line 217
    .line 218
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getGenreName()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    add-int/2addr v0, v1

    .line 231
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasIsCompilation()Z

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    if-eqz v1, :cond_b

    .line 236
    .line 237
    const/16 v1, 0x25

    .line 238
    .line 239
    const/16 v3, 0xb

    .line 240
    .line 241
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getIsCompilation()Z

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    add-int/2addr v0, v1

    .line 254
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasDuration()Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-eqz v1, :cond_c

    .line 259
    .line 260
    const/16 v1, 0x25

    .line 261
    .line 262
    const/16 v3, 0xc

    .line 263
    .line 264
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDuration()D

    .line 269
    .line 270
    .line 271
    move-result-wide v3

    .line 272
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 273
    .line 274
    .line 275
    move-result-wide v3

    .line 276
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 277
    .line 278
    .line 279
    move-result v1

    .line 280
    add-int/2addr v0, v1

    .line 281
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasTitle()Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-eqz v1, :cond_d

    .line 286
    .line 287
    const/16 v1, 0x25

    .line 288
    .line 289
    const/16 v3, 0xd

    .line 290
    .line 291
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getTitle()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    add-int/2addr v0, v1

    .line 304
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasStoreAdamID()Z

    .line 305
    .line 306
    .line 307
    move-result v1

    .line 308
    if-eqz v1, :cond_e

    .line 309
    .line 310
    const/16 v1, 0x25

    .line 311
    .line 312
    const/16 v3, 0xe

    .line 313
    .line 314
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getStoreAdamID()J

    .line 319
    .line 320
    .line 321
    move-result-wide v3

    .line 322
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 323
    .line 324
    .line 325
    move-result v1

    .line 326
    add-int/2addr v0, v1

    .line 327
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasCloudID()Z

    .line 328
    .line 329
    .line 330
    move-result v1

    .line 331
    if-eqz v1, :cond_f

    .line 332
    .line 333
    const/16 v1, 0x25

    .line 334
    .line 335
    const/16 v3, 0x10

    .line 336
    .line 337
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 338
    .line 339
    .line 340
    move-result v0

    .line 341
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getCloudID()J

    .line 342
    .line 343
    .line 344
    move-result-wide v3

    .line 345
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 346
    .line 347
    .line 348
    move-result v1

    .line 349
    add-int/2addr v0, v1

    .line 350
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumTrackCount()Z

    .line 351
    .line 352
    .line 353
    move-result v1

    .line 354
    if-eqz v1, :cond_10

    .line 355
    .line 356
    const/16 v1, 0x25

    .line 357
    .line 358
    const/16 v3, 0x11

    .line 359
    .line 360
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumTrackCount()I

    .line 365
    .line 366
    .line 367
    move-result v1

    .line 368
    add-int/2addr v0, v1

    .line 369
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasTrackNumber()Z

    .line 370
    .line 371
    .line 372
    move-result v1

    .line 373
    if-eqz v1, :cond_11

    .line 374
    .line 375
    const/16 v1, 0x25

    .line 376
    .line 377
    const/16 v3, 0x12

    .line 378
    .line 379
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 380
    .line 381
    .line 382
    move-result v0

    .line 383
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getTrackNumber()I

    .line 384
    .line 385
    .line 386
    move-result v1

    .line 387
    add-int/2addr v0, v1

    .line 388
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasYear()Z

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    if-eqz v1, :cond_12

    .line 393
    .line 394
    const/16 v1, 0x25

    .line 395
    .line 396
    const/16 v3, 0x13

    .line 397
    .line 398
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getYear()I

    .line 403
    .line 404
    .line 405
    move-result v1

    .line 406
    add-int/2addr v0, v1

    .line 407
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasPlaybackAuthorizationToken()Z

    .line 408
    .line 409
    .line 410
    move-result v1

    .line 411
    if-eqz v1, :cond_13

    .line 412
    .line 413
    const/16 v1, 0x25

    .line 414
    .line 415
    const/16 v3, 0x14

    .line 416
    .line 417
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 418
    .line 419
    .line 420
    move-result v0

    .line 421
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getPlaybackAuthorizationToken()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v1

    .line 425
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 426
    .line 427
    .line 428
    move-result v1

    .line 429
    add-int/2addr v0, v1

    .line 430
    :cond_13
    mul-int/lit8 v0, v0, 0x1d

    .line 431
    .line 432
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 437
    .line 438
    .line 439
    move-result v1

    .line 440
    add-int/2addr v1, v0

    .line 441
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 442
    .line 443
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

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
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->memoizedIsInitialized:B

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
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->newBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->toBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->toBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumArtistName_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumName_:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->artistName_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v0, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->composerName_:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_3
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->contentType_:I

    .line 55
    .line 56
    const/4 v3, 0x5

    .line 57
    invoke-virtual {p1, v3, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 58
    .line 59
    .line 60
    :cond_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->copyrightText_:Ljava/lang/Object;

    .line 68
    .line 69
    invoke-static {p1, v0, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :cond_5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumDiscCount_:I

    .line 80
    .line 81
    invoke-virtual {p1, v0, v3}, Lcom/google/protobuf/k;->H(II)V

    .line 82
    .line 83
    .line 84
    :cond_6
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 85
    .line 86
    and-int/lit16 v0, v0, 0x80

    .line 87
    .line 88
    if-eqz v0, :cond_7

    .line 89
    .line 90
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->discNumber_:I

    .line 91
    .line 92
    invoke-virtual {p1, v2, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 93
    .line 94
    .line 95
    :cond_7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->fileSize_:D

    .line 104
    .line 105
    invoke-virtual {p1, v0, v2, v3}, Lcom/google/protobuf/k;->B(ID)V

    .line 106
    .line 107
    .line 108
    :cond_8
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->genreName_:Ljava/lang/Object;

    .line 117
    .line 118
    invoke-static {p1, v0, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    :cond_9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->isCompilation_:Z

    .line 130
    .line 131
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 132
    .line 133
    .line 134
    :cond_a
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->duration_:D

    .line 143
    .line 144
    invoke-virtual {p1, v0, v2, v3}, Lcom/google/protobuf/k;->B(ID)V

    .line 145
    .line 146
    .line 147
    :cond_b
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 148
    .line 149
    and-int/lit16 v0, v0, 0x1000

    .line 150
    .line 151
    if-eqz v0, :cond_c

    .line 152
    .line 153
    const/16 v0, 0xd

    .line 154
    .line 155
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->title_:Ljava/lang/Object;

    .line 156
    .line 157
    invoke-static {p1, v0, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    :cond_c
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 161
    .line 162
    and-int/lit16 v0, v0, 0x2000

    .line 163
    .line 164
    if-eqz v0, :cond_d

    .line 165
    .line 166
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->storeAdamID_:J

    .line 167
    .line 168
    const/16 v0, 0xe

    .line 169
    .line 170
    invoke-virtual {p1, v0, v2, v3}, Lcom/google/protobuf/k;->T(IJ)V

    .line 171
    .line 172
    .line 173
    :cond_d
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 174
    .line 175
    and-int/lit16 v0, v0, 0x4000

    .line 176
    .line 177
    if-eqz v0, :cond_e

    .line 178
    .line 179
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->cloudID_:J

    .line 180
    .line 181
    invoke-virtual {p1, v1, v2, v3}, Lcom/google/protobuf/k;->T(IJ)V

    .line 182
    .line 183
    .line 184
    :cond_e
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 185
    .line 186
    const v1, 0x8000

    .line 187
    .line 188
    .line 189
    and-int/2addr v0, v1

    .line 190
    if-eqz v0, :cond_f

    .line 191
    .line 192
    const/16 v0, 0x11

    .line 193
    .line 194
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->albumTrackCount_:I

    .line 195
    .line 196
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->H(II)V

    .line 197
    .line 198
    .line 199
    :cond_f
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    const/16 v0, 0x12

    .line 207
    .line 208
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->trackNumber_:I

    .line 209
    .line 210
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->H(II)V

    .line 211
    .line 212
    .line 213
    :cond_10
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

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
    const/16 v0, 0x13

    .line 221
    .line 222
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->year_:I

    .line 223
    .line 224
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->H(II)V

    .line 225
    .line 226
    .line 227
    :cond_11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->bitField0_:I

    .line 228
    .line 229
    const/high16 v1, 0x40000

    .line 230
    .line 231
    and-int/2addr v0, v1

    .line 232
    if-eqz v0, :cond_12

    .line 233
    .line 234
    const/16 v0, 0x14

    .line 235
    .line 236
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 237
    .line 238
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 246
    .line 247
    .line 248
    return-void
.end method
