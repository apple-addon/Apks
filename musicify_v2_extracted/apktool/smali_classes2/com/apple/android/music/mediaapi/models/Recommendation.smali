.class public Lcom/apple/android/music/mediaapi/models/Recommendation;
.super Lcom/apple/android/music/mediaapi/models/MediaEntity;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/Recommendation$$serializer;,
        Lcom/apple/android/music/mediaapi/models/Recommendation$AttributeKind;,
        Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;,
        Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayDecoration;,
        Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayKind;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001d\u0008\u0017\u0018\u0000 \\2\u00020\u0001:\u0005]^_`\\B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B!\u0008\u0016\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0007B/\u0008\u0016\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\u000e\u0008\u0002\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00010\n\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u000cB\u00f7\u0001\u0008\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001c\u0012\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010 \u001a\u0004\u0018\u00010\r\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010!\u001a\u0004\u0018\u00010\u0018\u0012\u0008\u0010\"\u001a\u0004\u0018\u00010\r\u0012\u0008\u0010$\u001a\u0004\u0018\u00010#\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n\u0012\u0008\u0010&\u001a\u0004\u0018\u00010%\u00a2\u0006\u0004\u0008\u0002\u0010\'J\'\u0010.\u001a\u00020-2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0007\u00a2\u0006\u0004\u0008.\u0010/J\r\u00100\u001a\u00020\u001c\u00a2\u0006\u0004\u00080\u00101J\u0011\u00102\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u00082\u00103J\u0011\u00104\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u00084\u00103J\u0011\u00105\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u00085\u00103J\u000f\u00106\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u00086\u00107J\u000f\u00108\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u00088\u00103J\u000f\u00109\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u00089\u00103J\u000f\u0010:\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008<\u00103J\r\u0010=\u001a\u00020\u0008\u00a2\u0006\u0004\u0008=\u0010>J\u0013\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\u00010\n\u00a2\u0006\u0004\u0008?\u0010@J#\u0010E\u001a\u0004\u0018\u00010D2\u0008\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010C\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008E\u0010FR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010G\u001a\u0004\u0008H\u00103\"\u0004\u0008I\u0010JR$\u0010!\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010K\u001a\u0004\u0008L\u0010M\"\u0004\u0008N\u0010OR$\u0010\"\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010P\u001a\u0004\u0008Q\u0010R\"\u0004\u0008S\u0010TR$\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010U\u001a\u0004\u0008V\u0010W\"\u0004\u0008X\u0010YR\u0016\u0010\t\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\t\u0010ZR\u001c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010[\u00a8\u0006a"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "<init>",
        "()V",
        "",
        "id",
        "parentId",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "Lz9/e;",
        "offlineEntityType",
        "",
        "offlineEntities",
        "(Lz9/e;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V",
        "",
        "seen0",
        "type",
        "href",
        "next",
        "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "attributes",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "relationships",
        "views",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "meta",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "libraryAttributes",
        "",
        "continuousPlayback",
        "isFromLibrary",
        "searchPrefix",
        "associatedMonth",
        "parentMeta",
        "index",
        "",
        "expiration",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Meta;Ljava/lang/Integer;Ljava/lang/Long;Lz9/e;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;Lek/b;Ldk/e;)V",
        "useParentId",
        "()Z",
        "getTitle",
        "()Ljava/lang/String;",
        "getSubtitle",
        "getDescription",
        "getContentType",
        "()I",
        "getDisplayKind",
        "getRecommendationKind",
        "hasSeeAll",
        "()Ljava/lang/Boolean;",
        "getParentRecommendationId",
        "getOfflineEntityType",
        "()Lz9/e;",
        "getEntities",
        "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Landroid/os/Bundle;",
        "extras",
        "shouldMapRelationship",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "toCollectionItemView",
        "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;",
        "Ljava/lang/String;",
        "getParentId",
        "setParentId",
        "(Ljava/lang/String;)V",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "getParentMeta",
        "()Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "setParentMeta",
        "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V",
        "Ljava/lang/Integer;",
        "getIndex",
        "()Ljava/lang/Integer;",
        "setIndex",
        "(Ljava/lang/Integer;)V",
        "Ljava/lang/Long;",
        "getExpiration",
        "()Ljava/lang/Long;",
        "setExpiration",
        "(Ljava/lang/Long;)V",
        "Lz9/e;",
        "[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Companion",
        "DisplayKind",
        "DisplayDecoration",
        "AttributeKind",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;


# instance fields
.field private expiration:Ljava/lang/Long;

.field private index:Ljava/lang/Integer;

.field private offlineEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private offlineEntityType:Lz9/e;

.field private parentId:Ljava/lang/String;

.field private parentMeta:Lcom/apple/android/music/mediaapi/models/internals/Meta;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->Companion:Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;

    .line 8
    .line 9
    const-string v0, "com.apple.android.music.mediaapi.others.OfflineEntityTypes"

    .line 10
    .line 11
    invoke-static {}, Lz9/e;->values()[Lz9/e;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {v0, v2}, LL0/a;->k(Ljava/lang/String;[Ljava/lang/Enum;)Lfk/y;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v2, Lfk/i0;

    .line 20
    .line 21
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 22
    .line 23
    const-class v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    sget-object v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    .line 30
    .line 31
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-direct {v2, v3, v4}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 36
    .line 37
    .line 38
    const/16 v3, 0x13

    .line 39
    .line 40
    new-array v3, v3, [Lbk/c;

    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    aput-object v1, v3, v4

    .line 44
    .line 45
    const/4 v4, 0x1

    .line 46
    aput-object v1, v3, v4

    .line 47
    .line 48
    const/4 v4, 0x2

    .line 49
    aput-object v1, v3, v4

    .line 50
    .line 51
    const/4 v4, 0x3

    .line 52
    aput-object v1, v3, v4

    .line 53
    .line 54
    const/4 v4, 0x4

    .line 55
    aput-object v1, v3, v4

    .line 56
    .line 57
    const/4 v4, 0x5

    .line 58
    aput-object v1, v3, v4

    .line 59
    .line 60
    const/4 v4, 0x6

    .line 61
    aput-object v1, v3, v4

    .line 62
    .line 63
    const/4 v4, 0x7

    .line 64
    aput-object v1, v3, v4

    .line 65
    .line 66
    const/16 v4, 0x8

    .line 67
    .line 68
    aput-object v1, v3, v4

    .line 69
    .line 70
    const/16 v4, 0x9

    .line 71
    .line 72
    aput-object v1, v3, v4

    .line 73
    .line 74
    const/16 v4, 0xa

    .line 75
    .line 76
    aput-object v1, v3, v4

    .line 77
    .line 78
    const/16 v4, 0xb

    .line 79
    .line 80
    aput-object v1, v3, v4

    .line 81
    .line 82
    const/16 v4, 0xc

    .line 83
    .line 84
    aput-object v1, v3, v4

    .line 85
    .line 86
    const/16 v4, 0xd

    .line 87
    .line 88
    aput-object v1, v3, v4

    .line 89
    .line 90
    const/16 v4, 0xe

    .line 91
    .line 92
    aput-object v1, v3, v4

    .line 93
    .line 94
    const/16 v4, 0xf

    .line 95
    .line 96
    aput-object v1, v3, v4

    .line 97
    .line 98
    const/16 v4, 0x10

    .line 99
    .line 100
    aput-object v1, v3, v4

    .line 101
    .line 102
    const/16 v1, 0x11

    .line 103
    .line 104
    aput-object v0, v3, v1

    .line 105
    .line 106
    const/16 v0, 0x12

    .line 107
    .line 108
    aput-object v2, v3, v0

    .line 109
    .line 110
    sput-object v3, Lcom/apple/android/music/mediaapi/models/Recommendation;->$childSerializers:[Lbk/c;

    .line 111
    .line 112
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;-><init>()V

    .line 7
    sget-object v0, Lz9/e;->NONE:Lz9/e;

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntityType:Lz9/e;

    const/4 v0, 0x0

    .line 8
    new-array v0, v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Meta;Ljava/lang/Integer;Ljava/lang/Long;Lz9/e;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V
    .locals 16

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p21

    .line 1
    invoke-direct/range {v0 .. v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V

    and-int/lit16 v2, v1, 0x2000

    const/4 v3, 0x0

    if-nez v2, :cond_0

    iput-object v3, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentId:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p15

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentId:Ljava/lang/String;

    :goto_0
    and-int/lit16 v2, v1, 0x4000

    if-nez v2, :cond_1

    iput-object v3, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentMeta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    goto :goto_1

    :cond_1
    move-object/from16 v2, p16

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentMeta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    :goto_1
    const v2, 0x8000

    and-int/2addr v2, v1

    if-nez v2, :cond_2

    iput-object v3, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->index:Ljava/lang/Integer;

    goto :goto_2

    :cond_2
    move-object/from16 v2, p17

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->index:Ljava/lang/Integer;

    :goto_2
    const/high16 v2, 0x10000

    and-int/2addr v2, v1

    if-nez v2, :cond_3

    iput-object v3, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->expiration:Ljava/lang/Long;

    goto :goto_3

    :cond_3
    move-object/from16 v2, p18

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->expiration:Ljava/lang/Long;

    :goto_3
    const/high16 v2, 0x20000

    and-int/2addr v2, v1

    if-nez v2, :cond_4

    .line 2
    sget-object v2, Lz9/e;->NONE:Lz9/e;

    .line 3
    :goto_4
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntityType:Lz9/e;

    goto :goto_5

    :cond_4
    move-object/from16 v2, p19

    goto :goto_4

    :goto_5
    const/high16 v2, 0x40000

    and-int/2addr v1, v2

    if-nez v1, :cond_5

    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void

    :cond_5
    move-object/from16 v1, p20

    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/Recommendation;-><init>()V

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 11
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentId:Ljava/lang/String;

    .line 12
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->PERSONAL_RECOMMENDATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p4, p3, 0x1

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    move-object p2, v0

    .line 13
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/Recommendation;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lz9/e;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V
    .locals 1

    const-string v0, "offlineEntityType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "offlineEntities"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/Recommendation;-><init>()V

    .line 15
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntityType:Lz9/e;

    .line 17
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentId:Ljava/lang/String;

    .line 18
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->PERSONAL_RECOMMENDATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    return-void
.end method

.method public synthetic constructor <init>(Lz9/e;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    .line 19
    sget-object p1, Lz9/e;->NONE:Lz9/e;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    const/4 p2, 0x0

    new-array p2, p2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    const/4 p3, 0x0

    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/models/Recommendation;-><init>(Lz9/e;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic write$Self(Lcom/apple/android/music/mediaapi/models/Recommendation;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->write$Self(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lek/b;Ldk/e;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->$childSerializers:[Lbk/c;

    .line 5
    .line 6
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentId:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    :goto_0
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentId:Ljava/lang/String;

    .line 20
    .line 21
    const/16 v3, 0xd

    .line 22
    .line 23
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentMeta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    :goto_1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    .line 38
    .line 39
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentMeta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 40
    .line 41
    const/16 v3, 0xe

    .line 42
    .line 43
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_4

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->index:Ljava/lang/Integer;

    .line 54
    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    :goto_2
    sget-object v1, Lfk/J;->a:Lfk/J;

    .line 58
    .line 59
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->index:Ljava/lang/Integer;

    .line 60
    .line 61
    const/16 v3, 0xf

    .line 62
    .line 63
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_6

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->expiration:Ljava/lang/Long;

    .line 74
    .line 75
    if-eqz v1, :cond_7

    .line 76
    .line 77
    :goto_3
    sget-object v1, Lfk/S;->a:Lfk/S;

    .line 78
    .line 79
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->expiration:Ljava/lang/Long;

    .line 80
    .line 81
    const/16 v3, 0x10

    .line 82
    .line 83
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_8

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntityType:Lz9/e;

    .line 94
    .line 95
    sget-object v2, Lz9/e;->NONE:Lz9/e;

    .line 96
    .line 97
    if-eq v1, v2, :cond_9

    .line 98
    .line 99
    :goto_4
    const/16 v1, 0x11

    .line 100
    .line 101
    aget-object v2, v0, v1

    .line 102
    .line 103
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntityType:Lz9/e;

    .line 104
    .line 105
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->v(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_a

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 116
    .line 117
    const/4 v2, 0x0

    .line 118
    new-array v2, v2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 119
    .line 120
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-nez v1, :cond_b

    .line 125
    .line 126
    :goto_5
    const/16 v1, 0x12

    .line 127
    .line 128
    aget-object v0, v0, v1

    .line 129
    .line 130
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 131
    .line 132
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->v(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_b
    return-void
.end method


# virtual methods
.method public getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0xd

    .line 2
    .line 3
    return p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getDisplayKind()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getKind()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExpiration()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->expiration:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIndex()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->index:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOfflineEntityType()Lz9/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->offlineEntityType:Lz9/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getParentId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getParentMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentMeta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getParentRecommendationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentMeta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getRecommendationKind()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public getSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReason()Lcom/apple/android/music/mediaapi/models/internals/Reason;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Reason;->getStringForDisplay()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object v0

    .line 21
    :cond_1
    :goto_0
    invoke-super {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public final hasSeeAll()Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasSeeAll()Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final setExpiration(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->expiration:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final setIndex(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->index:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setParentId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setParentMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentMeta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-void
.end method

.method public toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Recommendation$toCollectionItemView$1;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Lcom/apple/android/music/mediaapi/models/Recommendation$toCollectionItemView$1;-><init>(Lcom/apple/android/music/mediaapi/models/Recommendation;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public final useParentId()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->parentId:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz p0, :cond_2

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method
