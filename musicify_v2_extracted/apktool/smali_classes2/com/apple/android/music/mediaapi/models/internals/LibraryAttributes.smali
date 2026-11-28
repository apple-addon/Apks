.class public Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0006\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u00084\u0008\u0017\u0018\u0000 W2\u00020\u0001:\u0002XWB\u00af\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000b\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0008\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f\u0012\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u000b\u0012\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u0019\u0010\u001aB\u0011\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001bB\u00a9\u0001\u0008\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u000b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u000b\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0004\u0008\u0019\u0010\u001fJ\'\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0007\u00a2\u0006\u0004\u0008&\u0010\'R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010(\u001a\u0004\u0008)\u0010*\"\u0004\u0008+\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010,\u001a\u0004\u0008-\u0010.\"\u0004\u0008/\u00100R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010,\u001a\u0004\u00081\u0010.\"\u0004\u00082\u00100R\"\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u00103\u001a\u0004\u00084\u00105\"\u0004\u00086\u00107R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u00103\u001a\u0004\u0008\t\u00105\"\u0004\u00088\u00107R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010(\u001a\u0004\u00089\u0010*\"\u0004\u0008:\u0010\u001bR\"\u0010\u000c\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010;\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010;\u001a\u0004\u0008@\u0010=\"\u0004\u0008A\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010,\u001a\u0004\u0008B\u0010.\"\u0004\u0008C\u00100R.\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010D\u001a\u0004\u0008E\u0010F\"\u0004\u0008G\u0010HR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010I\u001a\u0004\u0008J\u0010K\"\u0004\u0008L\u0010MR\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u00103\u001a\u0004\u0008\u0014\u00105\"\u0004\u0008N\u00107R\"\u0010\u0015\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u00103\u001a\u0004\u0008\u0015\u00105\"\u0004\u0008O\u00107R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010;\u001a\u0004\u0008P\u0010=\"\u0004\u0008Q\u0010?R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010R\u001a\u0004\u0008S\u0010T\"\u0004\u0008U\u0010V\u00a8\u0006Y"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "Ljava/io/Serializable;",
        "",
        "persistentId",
        "",
        "cloudId",
        "universalCloudId",
        "",
        "inMyLibrary",
        "isDownloaded",
        "fileSize",
        "",
        "likeState",
        "pinAction",
        "fetchableArtworkToken",
        "",
        "Lcom/apple/android/music/model/ArtworkVariantType;",
        "allArtworkTokens",
        "Lcom/apple/android/music/model/ArtworkVariantsInfo;",
        "artworkVariants",
        "isPublic",
        "isSubscribed",
        "actionButtonState",
        "",
        "relevanceScore",
        "<init>",
        "(JLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZID)V",
        "(J)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IJLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZIDLfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Lek/b;Ldk/e;)V",
        "J",
        "getPersistentId",
        "()J",
        "setPersistentId",
        "Ljava/lang/String;",
        "getCloudId",
        "()Ljava/lang/String;",
        "setCloudId",
        "(Ljava/lang/String;)V",
        "getUniversalCloudId",
        "setUniversalCloudId",
        "Z",
        "getInMyLibrary",
        "()Z",
        "setInMyLibrary",
        "(Z)V",
        "setDownloaded",
        "getFileSize",
        "setFileSize",
        "I",
        "getLikeState",
        "()I",
        "setLikeState",
        "(I)V",
        "getPinAction",
        "setPinAction",
        "getFetchableArtworkToken",
        "setFetchableArtworkToken",
        "Ljava/util/Map;",
        "getAllArtworkTokens",
        "()Ljava/util/Map;",
        "setAllArtworkTokens",
        "(Ljava/util/Map;)V",
        "Lcom/apple/android/music/model/ArtworkVariantsInfo;",
        "getArtworkVariants",
        "()Lcom/apple/android/music/model/ArtworkVariantsInfo;",
        "setArtworkVariants",
        "(Lcom/apple/android/music/model/ArtworkVariantsInfo;)V",
        "setPublic",
        "setSubscribed",
        "getActionButtonState",
        "setActionButtonState",
        "D",
        "getRelevanceScore",
        "()D",
        "setRelevanceScore",
        "(D)V",
        "Companion",
        "$serializer",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final $childSerializers:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$Companion;


# instance fields
.field private actionButtonState:I

.field private allArtworkTokens:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private artworkVariants:Lcom/apple/android/music/model/ArtworkVariantsInfo;

.field private cloudId:Ljava/lang/String;

.field private fetchableArtworkToken:Ljava/lang/String;

.field private fileSize:J

.field private inMyLibrary:Z

.field private isDownloaded:Z

.field private isPublic:Z

.field private isSubscribed:Z

.field private likeState:I

.field private persistentId:J

.field private pinAction:I

.field private relevanceScore:D

.field private universalCloudId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->Companion:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/L;

    .line 10
    .line 11
    const-string v2, "com.apple.android.music.model.ArtworkVariantType"

    .line 12
    .line 13
    invoke-static {}, Lcom/apple/android/music/model/ArtworkVariantType;->values()[Lcom/apple/android/music/model/ArtworkVariantType;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {v2, v3}, LL0/a;->k(Ljava/lang/String;[Ljava/lang/Enum;)Lfk/y;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    .line 22
    .line 23
    invoke-direct {v0, v2, v3}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 24
    .line 25
    .line 26
    const/16 v2, 0xf

    .line 27
    .line 28
    new-array v2, v2, [Lbk/c;

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    aput-object v1, v2, v3

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    aput-object v1, v2, v3

    .line 35
    .line 36
    const/4 v3, 0x2

    .line 37
    aput-object v1, v2, v3

    .line 38
    .line 39
    const/4 v3, 0x3

    .line 40
    aput-object v1, v2, v3

    .line 41
    .line 42
    const/4 v3, 0x4

    .line 43
    aput-object v1, v2, v3

    .line 44
    .line 45
    const/4 v3, 0x5

    .line 46
    aput-object v1, v2, v3

    .line 47
    .line 48
    const/4 v3, 0x6

    .line 49
    aput-object v1, v2, v3

    .line 50
    .line 51
    const/4 v3, 0x7

    .line 52
    aput-object v1, v2, v3

    .line 53
    .line 54
    const/16 v3, 0x8

    .line 55
    .line 56
    aput-object v1, v2, v3

    .line 57
    .line 58
    const/16 v3, 0x9

    .line 59
    .line 60
    aput-object v0, v2, v3

    .line 61
    .line 62
    const/16 v0, 0xa

    .line 63
    .line 64
    aput-object v1, v2, v0

    .line 65
    .line 66
    const/16 v0, 0xb

    .line 67
    .line 68
    aput-object v1, v2, v0

    .line 69
    .line 70
    const/16 v0, 0xc

    .line 71
    .line 72
    aput-object v1, v2, v0

    .line 73
    .line 74
    const/16 v0, 0xd

    .line 75
    .line 76
    aput-object v1, v2, v0

    .line 77
    .line 78
    const/16 v0, 0xe

    .line 79
    .line 80
    aput-object v1, v2, v0

    .line 81
    .line 82
    sput-object v2, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->$childSerializers:[Lbk/c;

    .line 83
    .line 84
    return-void
.end method

.method public constructor <init>(IJLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZIDLfk/k0;)V
    .locals 3

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v2, v0, :cond_f

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->persistentId:J

    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_0

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->cloudId:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->cloudId:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->universalCloudId:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->universalCloudId:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x8

    const/4 p3, 0x0

    if-nez p2, :cond_2

    iput-boolean p3, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->inMyLibrary:Z

    goto :goto_2

    :cond_2
    iput-boolean p6, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->inMyLibrary:Z

    :goto_2
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_3

    iput-boolean p3, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded:Z

    goto :goto_3

    :cond_3
    iput-boolean p7, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded:Z

    :goto_3
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_4

    const-wide/16 p4, 0x0

    iput-wide p4, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fileSize:J

    goto :goto_4

    :cond_4
    iput-wide p8, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fileSize:J

    :goto_4
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_5

    iput p3, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->likeState:I

    goto :goto_5

    :cond_5
    iput p10, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->likeState:I

    :goto_5
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_6

    iput p3, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->pinAction:I

    goto :goto_6

    :cond_6
    iput p11, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->pinAction:I

    :goto_6
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_7

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fetchableArtworkToken:Ljava/lang/String;

    goto :goto_7

    :cond_7
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fetchableArtworkToken:Ljava/lang/String;

    :goto_7
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fetchableArtworkToken:Ljava/lang/String;

    if-eqz p2, :cond_8

    .line 2
    sget-object p4, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 3
    new-instance p5, Lkotlin/Pair;

    invoke-direct {p5, p4, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    invoke-static {p5}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p2

    goto :goto_8

    .line 5
    :cond_8
    sget-object p2, Lbi/y;->a:Lbi/y;

    .line 6
    :goto_8
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->allArtworkTokens:Ljava/util/Map;

    goto :goto_9

    :cond_9
    move-object/from16 p2, p13

    goto :goto_8

    :goto_9
    and-int/lit16 p2, p1, 0x400

    if-nez p2, :cond_a

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->artworkVariants:Lcom/apple/android/music/model/ArtworkVariantsInfo;

    goto :goto_a

    :cond_a
    move-object/from16 p2, p14

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->artworkVariants:Lcom/apple/android/music/model/ArtworkVariantsInfo;

    :goto_a
    and-int/lit16 p2, p1, 0x800

    if-nez p2, :cond_b

    iput-boolean p3, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic:Z

    goto :goto_b

    :cond_b
    move/from16 p2, p15

    iput-boolean p2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic:Z

    :goto_b
    and-int/lit16 p2, p1, 0x1000

    if-nez p2, :cond_c

    iput-boolean p3, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isSubscribed:Z

    goto :goto_c

    :cond_c
    move/from16 p2, p16

    iput-boolean p2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isSubscribed:Z

    :goto_c
    and-int/lit16 p2, p1, 0x2000

    if-nez p2, :cond_d

    iput p3, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->actionButtonState:I

    goto :goto_d

    :cond_d
    move/from16 p2, p17

    iput p2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->actionButtonState:I

    :goto_d
    and-int/lit16 p1, p1, 0x4000

    if-nez p1, :cond_e

    const-wide/16 p1, 0x0

    :goto_e
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->relevanceScore:D

    return-void

    :cond_e
    move-wide/from16 p1, p18

    goto :goto_e

    :cond_f
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v2, p0}, LJi/e;->h(IILdk/e;)V

    throw v1
.end method

.method public constructor <init>(J)V
    .locals 21

    const/16 v19, 0x7ffc

    const/16 v20, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    .line 27
    invoke-direct/range {v0 .. v20}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;-><init>(JLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZIDILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(JLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZID)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "ZZJII",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/apple/android/music/model/ArtworkVariantsInfo;",
            "ZZID)V"
        }
    .end annotation

    const-string v0, "allArtworkTokens"

    invoke-static {p12, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->persistentId:J

    .line 8
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->cloudId:Ljava/lang/String;

    .line 9
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->universalCloudId:Ljava/lang/String;

    .line 10
    iput-boolean p5, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->inMyLibrary:Z

    .line 11
    iput-boolean p6, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded:Z

    .line 12
    iput-wide p7, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fileSize:J

    .line 13
    iput p9, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->likeState:I

    .line 14
    iput p10, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->pinAction:I

    .line 15
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fetchableArtworkToken:Ljava/lang/String;

    .line 16
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->allArtworkTokens:Ljava/util/Map;

    .line 17
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->artworkVariants:Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 18
    iput-boolean p14, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic:Z

    move/from16 p1, p15

    .line 19
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isSubscribed:Z

    move/from16 p1, p16

    .line 20
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->actionButtonState:I

    move-wide/from16 p1, p17

    .line 21
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->relevanceScore:D

    return-void
.end method

.method public constructor <init>(JLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZIDILkotlin/jvm/internal/g;)V
    .locals 22

    move/from16 v0, p19

    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v6, v2

    goto :goto_0

    :cond_0
    move-object/from16 v6, p3

    :goto_0
    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_1

    move-object v7, v2

    goto :goto_1

    :cond_1
    move-object/from16 v7, p4

    :goto_1
    and-int/lit8 v1, v0, 0x8

    const/4 v3, 0x0

    if-eqz v1, :cond_2

    move v8, v3

    goto :goto_2

    :cond_2
    move/from16 v8, p5

    :goto_2
    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_3

    move v9, v3

    goto :goto_3

    :cond_3
    move/from16 v9, p6

    :goto_3
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_4

    const-wide/16 v4, 0x0

    move-wide v10, v4

    goto :goto_4

    :cond_4
    move-wide/from16 v10, p7

    :goto_4
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_5

    move v12, v3

    goto :goto_5

    :cond_5
    move/from16 v12, p9

    :goto_5
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_6

    move v13, v3

    goto :goto_6

    :cond_6
    move/from16 v13, p10

    :goto_6
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_7

    move-object v14, v2

    goto :goto_7

    :cond_7
    move-object/from16 v14, p11

    :goto_7
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_9

    if-eqz v14, :cond_8

    .line 22
    sget-object v1, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 23
    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v1, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    invoke-static {v4}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    goto :goto_8

    .line 25
    :cond_8
    sget-object v1, Lbi/y;->a:Lbi/y;

    :goto_8
    move-object v15, v1

    goto :goto_9

    :cond_9
    move-object/from16 v15, p12

    :goto_9
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_a

    move-object/from16 v16, v2

    goto :goto_a

    :cond_a
    move-object/from16 v16, p13

    :goto_a
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_b

    move/from16 v17, v3

    goto :goto_b

    :cond_b
    move/from16 v17, p14

    :goto_b
    and-int/lit16 v1, v0, 0x1000

    if-eqz v1, :cond_c

    move/from16 v18, v3

    goto :goto_c

    :cond_c
    move/from16 v18, p15

    :goto_c
    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_d

    move/from16 v19, v3

    goto :goto_d

    :cond_d
    move/from16 v19, p16

    :goto_d
    and-int/lit16 v0, v0, 0x4000

    if-eqz v0, :cond_e

    const-wide/16 v0, 0x0

    move-wide/from16 v20, v0

    :goto_e
    move-object/from16 v3, p0

    move-wide/from16 v4, p1

    goto :goto_f

    :cond_e
    move-wide/from16 v20, p17

    goto :goto_e

    .line 26
    :goto_f
    invoke-direct/range {v3 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;-><init>(JLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZID)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final write$Self(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Lek/b;Ldk/e;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->persistentId:J

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->S(Ldk/e;IJ)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->cloudId:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    :goto_0
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->cloudId:Ljava/lang/String;

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->universalCloudId:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    :goto_1
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->universalCloudId:Ljava/lang/String;

    .line 42
    .line 43
    const/4 v3, 0x2

    .line 44
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_4
    iget-boolean v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->inMyLibrary:Z

    .line 55
    .line 56
    if-eqz v1, :cond_5

    .line 57
    .line 58
    :goto_2
    iget-boolean v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->inMyLibrary:Z

    .line 59
    .line 60
    const/4 v2, 0x3

    .line 61
    invoke-interface {p1, p2, v2, v1}, Lek/b;->y(Ldk/e;IZ)V

    .line 62
    .line 63
    .line 64
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_6

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_6
    iget-boolean v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded:Z

    .line 72
    .line 73
    if-eqz v1, :cond_7

    .line 74
    .line 75
    :goto_3
    iget-boolean v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded:Z

    .line 76
    .line 77
    const/4 v2, 0x4

    .line 78
    invoke-interface {p1, p2, v2, v1}, Lek/b;->y(Ldk/e;IZ)V

    .line 79
    .line 80
    .line 81
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_8

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_8
    iget-wide v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fileSize:J

    .line 89
    .line 90
    const-wide/16 v3, 0x0

    .line 91
    .line 92
    cmp-long v1, v1, v3

    .line 93
    .line 94
    if-eqz v1, :cond_9

    .line 95
    .line 96
    :goto_4
    iget-wide v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fileSize:J

    .line 97
    .line 98
    const/4 v3, 0x5

    .line 99
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->S(Ldk/e;IJ)V

    .line 100
    .line 101
    .line 102
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_a

    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_a
    iget v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->likeState:I

    .line 110
    .line 111
    if-eqz v1, :cond_b

    .line 112
    .line 113
    :goto_5
    iget v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->likeState:I

    .line 114
    .line 115
    const/4 v2, 0x6

    .line 116
    invoke-interface {p1, v2, v1, p2}, Lek/b;->Y(IILdk/e;)V

    .line 117
    .line 118
    .line 119
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    if-eqz v1, :cond_c

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_c
    iget v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->pinAction:I

    .line 127
    .line 128
    if-eqz v1, :cond_d

    .line 129
    .line 130
    :goto_6
    iget v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->pinAction:I

    .line 131
    .line 132
    const/4 v2, 0x7

    .line 133
    invoke-interface {p1, v2, v1, p2}, Lek/b;->Y(IILdk/e;)V

    .line 134
    .line 135
    .line 136
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_e

    .line 141
    .line 142
    goto :goto_7

    .line 143
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fetchableArtworkToken:Ljava/lang/String;

    .line 144
    .line 145
    if-eqz v1, :cond_f

    .line 146
    .line 147
    :goto_7
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 148
    .line 149
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fetchableArtworkToken:Ljava/lang/String;

    .line 150
    .line 151
    const/16 v3, 0x8

    .line 152
    .line 153
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_10

    .line 161
    .line 162
    goto :goto_9

    .line 163
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->allArtworkTokens:Ljava/util/Map;

    .line 164
    .line 165
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fetchableArtworkToken:Ljava/lang/String;

    .line 166
    .line 167
    if-eqz v2, :cond_11

    .line 168
    .line 169
    sget-object v3, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 170
    .line 171
    new-instance v4, Lkotlin/Pair;

    .line 172
    .line 173
    invoke-direct {v4, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    invoke-static {v4}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    goto :goto_8

    .line 181
    :cond_11
    sget-object v2, Lbi/y;->a:Lbi/y;

    .line 182
    .line 183
    :goto_8
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    if-nez v1, :cond_12

    .line 188
    .line 189
    :goto_9
    const/16 v1, 0x9

    .line 190
    .line 191
    aget-object v0, v0, v1

    .line 192
    .line 193
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->allArtworkTokens:Ljava/util/Map;

    .line 194
    .line 195
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->v(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :cond_12
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_13

    .line 203
    .line 204
    goto :goto_a

    .line 205
    :cond_13
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->artworkVariants:Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 206
    .line 207
    if-eqz v0, :cond_14

    .line 208
    .line 209
    :goto_a
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantsInfo$$serializer;->INSTANCE:Lcom/apple/android/music/model/ArtworkVariantsInfo$$serializer;

    .line 210
    .line 211
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->artworkVariants:Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 212
    .line 213
    const/16 v2, 0xa

    .line 214
    .line 215
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    :cond_14
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-eqz v0, :cond_15

    .line 223
    .line 224
    goto :goto_b

    .line 225
    :cond_15
    iget-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic:Z

    .line 226
    .line 227
    if-eqz v0, :cond_16

    .line 228
    .line 229
    :goto_b
    iget-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic:Z

    .line 230
    .line 231
    const/16 v1, 0xb

    .line 232
    .line 233
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 234
    .line 235
    .line 236
    :cond_16
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 237
    .line 238
    .line 239
    move-result v0

    .line 240
    if-eqz v0, :cond_17

    .line 241
    .line 242
    goto :goto_c

    .line 243
    :cond_17
    iget-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isSubscribed:Z

    .line 244
    .line 245
    if-eqz v0, :cond_18

    .line 246
    .line 247
    :goto_c
    iget-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isSubscribed:Z

    .line 248
    .line 249
    const/16 v1, 0xc

    .line 250
    .line 251
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 252
    .line 253
    .line 254
    :cond_18
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    if-eqz v0, :cond_19

    .line 259
    .line 260
    goto :goto_d

    .line 261
    :cond_19
    iget v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->actionButtonState:I

    .line 262
    .line 263
    if-eqz v0, :cond_1a

    .line 264
    .line 265
    :goto_d
    iget v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->actionButtonState:I

    .line 266
    .line 267
    const/16 v1, 0xd

    .line 268
    .line 269
    invoke-interface {p1, v1, v0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 270
    .line 271
    .line 272
    :cond_1a
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_1b

    .line 277
    .line 278
    goto :goto_e

    .line 279
    :cond_1b
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->relevanceScore:D

    .line 280
    .line 281
    const-wide/16 v2, 0x0

    .line 282
    .line 283
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Double;->compare(DD)I

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_1c

    .line 288
    .line 289
    :goto_e
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->relevanceScore:D

    .line 290
    .line 291
    const/16 p0, 0xe

    .line 292
    .line 293
    invoke-interface {p1, p2, p0, v0, v1}, Lek/b;->N(Ldk/e;ID)V

    .line 294
    .line 295
    .line 296
    :cond_1c
    return-void
.end method


# virtual methods
.method public final getActionButtonState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->actionButtonState:I

    .line 2
    .line 3
    return p0
.end method

.method public final getAllArtworkTokens()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->allArtworkTokens:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getArtworkVariants()Lcom/apple/android/music/model/ArtworkVariantsInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->artworkVariants:Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCloudId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFetchableArtworkToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fetchableArtworkToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFileSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fileSize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getInMyLibrary()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->inMyLibrary:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getLikeState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->likeState:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->persistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPinAction()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->pinAction:I

    .line 2
    .line 3
    return p0
.end method

.method public final getRelevanceScore()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->relevanceScore:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getUniversalCloudId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->universalCloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isDownloaded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isPublic()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isSubscribed()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isSubscribed:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setActionButtonState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->actionButtonState:I

    .line 2
    .line 3
    return-void
.end method

.method public final setAllArtworkTokens(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->allArtworkTokens:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method

.method public final setArtworkVariants(Lcom/apple/android/music/model/ArtworkVariantsInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->artworkVariants:Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 2
    .line 3
    return-void
.end method

.method public final setCloudId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setDownloaded(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setFetchableArtworkToken(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fetchableArtworkToken:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setFileSize(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->fileSize:J

    .line 2
    .line 3
    return-void
.end method

.method public final setInMyLibrary(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->inMyLibrary:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setLikeState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->likeState:I

    .line 2
    .line 3
    return-void
.end method

.method public final setPersistentId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->persistentId:J

    .line 2
    .line 3
    return-void
.end method

.method public final setPinAction(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->pinAction:I

    .line 2
    .line 3
    return-void
.end method

.method public final setPublic(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setRelevanceScore(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->relevanceScore:D

    .line 2
    .line 3
    return-void
.end method

.method public final setSubscribed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isSubscribed:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setUniversalCloudId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->universalCloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
