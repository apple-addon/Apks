.class public final Lcom/apple/android/music/mediaapi/models/QueryContext;
.super Lcom/apple/android/music/mediaapi/models/MediaEntity;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;,
        Lcom/apple/android/music/mediaapi/models/QueryContext$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001c\u0008\u0007\u0018\u0000 O2\u00020\u0001:\u0002POB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0087\u0002\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001c\u0012\u0008\u0010!\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010%\u001a\u0004\u0018\u00010$\u00a2\u0006\u0004\u0008\u0002\u0010&J\'\u0010/\u001a\u00020,2\u0006\u0010\'\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0001\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u00100\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u00080\u00101J#\u00106\u001a\u0004\u0018\u0001052\u0008\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u00086\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u00088\u00109J\u0011\u0010:\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008:\u00109R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010;\u001a\u0004\u0008<\u00109R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010;\u001a\u0004\u0008=\u00109R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010>\u001a\u0004\u0008?\u0010@\"\u0004\u0008A\u0010BR*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008 \u0010C\u001a\u0004\u0008D\u0010E\"\u0004\u0008F\u0010GR$\u0010!\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010;\u001a\u0004\u0008H\u00109\"\u0004\u0008I\u0010JR$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010;\u001a\u0004\u0008K\u00109\"\u0004\u0008L\u0010JR$\u0010#\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010;\u001a\u0004\u0008M\u00109\"\u0004\u0008N\u0010J\u00a8\u0006Q"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/QueryContext;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "id",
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
        "answer",
        "text",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Citation;",
        "citations",
        "Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;",
        "links",
        "disclaimer",
        "dataSetId",
        "searchTerm",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/Citation;[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/QueryContext;Lek/b;Ldk/e;)V",
        "write$Self",
        "getContentType",
        "()I",
        "Landroid/os/Bundle;",
        "extras",
        "shouldMapRelationship",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "toCollectionItemView",
        "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;",
        "getSubtitle",
        "()Ljava/lang/String;",
        "getDescription",
        "Ljava/lang/String;",
        "getAnswer",
        "getText",
        "[Lcom/apple/android/music/mediaapi/models/internals/Citation;",
        "getCitations",
        "()[Lcom/apple/android/music/mediaapi/models/internals/Citation;",
        "setCitations",
        "([Lcom/apple/android/music/mediaapi/models/internals/Citation;)V",
        "[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;",
        "getLinks",
        "()[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;",
        "setLinks",
        "([Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;)V",
        "getDisclaimer",
        "setDisclaimer",
        "(Ljava/lang/String;)V",
        "getDataSetId",
        "setDataSetId",
        "getSearchTerm",
        "setSearchTerm",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/QueryContext$Companion;


# instance fields
.field private final answer:Ljava/lang/String;

.field private citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

.field private dataSetId:Ljava/lang/String;

.field private disclaimer:Ljava/lang/String;

.field private links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

.field private searchTerm:Ljava/lang/String;

.field private final text:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/QueryContext$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/QueryContext$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->Companion:Lcom/apple/android/music/mediaapi/models/QueryContext$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/i0;

    .line 10
    .line 11
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 12
    .line 13
    const-class v3, Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/Citation$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Citation$$serializer;

    .line 20
    .line 21
    invoke-direct {v0, v3, v4}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, Lfk/i0;

    .line 25
    .line 26
    const-class v4, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 27
    .line 28
    invoke-virtual {v2, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink$$serializer;

    .line 33
    .line 34
    invoke-direct {v3, v2, v4}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 35
    .line 36
    .line 37
    const/16 v2, 0x14

    .line 38
    .line 39
    new-array v2, v2, [Lbk/c;

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    aput-object v1, v2, v4

    .line 43
    .line 44
    const/4 v4, 0x1

    .line 45
    aput-object v1, v2, v4

    .line 46
    .line 47
    const/4 v4, 0x2

    .line 48
    aput-object v1, v2, v4

    .line 49
    .line 50
    const/4 v4, 0x3

    .line 51
    aput-object v1, v2, v4

    .line 52
    .line 53
    const/4 v4, 0x4

    .line 54
    aput-object v1, v2, v4

    .line 55
    .line 56
    const/4 v4, 0x5

    .line 57
    aput-object v1, v2, v4

    .line 58
    .line 59
    const/4 v4, 0x6

    .line 60
    aput-object v1, v2, v4

    .line 61
    .line 62
    const/4 v4, 0x7

    .line 63
    aput-object v1, v2, v4

    .line 64
    .line 65
    const/16 v4, 0x8

    .line 66
    .line 67
    aput-object v1, v2, v4

    .line 68
    .line 69
    const/16 v4, 0x9

    .line 70
    .line 71
    aput-object v1, v2, v4

    .line 72
    .line 73
    const/16 v4, 0xa

    .line 74
    .line 75
    aput-object v1, v2, v4

    .line 76
    .line 77
    const/16 v4, 0xb

    .line 78
    .line 79
    aput-object v1, v2, v4

    .line 80
    .line 81
    const/16 v4, 0xc

    .line 82
    .line 83
    aput-object v1, v2, v4

    .line 84
    .line 85
    const/16 v4, 0xd

    .line 86
    .line 87
    aput-object v1, v2, v4

    .line 88
    .line 89
    const/16 v4, 0xe

    .line 90
    .line 91
    aput-object v1, v2, v4

    .line 92
    .line 93
    const/16 v4, 0xf

    .line 94
    .line 95
    aput-object v0, v2, v4

    .line 96
    .line 97
    const/16 v0, 0x10

    .line 98
    .line 99
    aput-object v3, v2, v0

    .line 100
    .line 101
    const/16 v0, 0x11

    .line 102
    .line 103
    aput-object v1, v2, v0

    .line 104
    .line 105
    const/16 v0, 0x12

    .line 106
    .line 107
    aput-object v1, v2, v0

    .line 108
    .line 109
    const/16 v0, 0x13

    .line 110
    .line 111
    aput-object v1, v2, v0

    .line 112
    .line 113
    sput-object v2, Lcom/apple/android/music/mediaapi/models/QueryContext;->$childSerializers:[Lbk/c;

    .line 114
    .line 115
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/Citation;[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V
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

    move-object/from16 v15, p22

    .line 1
    invoke-direct/range {v0 .. v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V

    and-int/lit16 v2, v1, 0x2000

    const/4 v3, 0x0

    if-nez v2, :cond_0

    iput-object v3, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->answer:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p15

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->answer:Ljava/lang/String;

    :goto_0
    and-int/lit16 v2, v1, 0x4000

    if-nez v2, :cond_1

    iput-object v3, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->text:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object/from16 v2, p16

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->text:Ljava/lang/String;

    :goto_1
    const v2, 0x8000

    and-int/2addr v2, v1

    if-nez v2, :cond_2

    iput-object v3, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    goto :goto_2

    :cond_2
    move-object/from16 v2, p17

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    :goto_2
    const/high16 v2, 0x10000

    and-int/2addr v2, v1

    if-nez v2, :cond_3

    iput-object v3, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    goto :goto_3

    :cond_3
    move-object/from16 v2, p18

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    :goto_3
    const/high16 v2, 0x20000

    and-int/2addr v2, v1

    if-nez v2, :cond_4

    iput-object v3, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->disclaimer:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v2, p19

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->disclaimer:Ljava/lang/String;

    :goto_4
    const/high16 v2, 0x40000

    and-int/2addr v2, v1

    if-nez v2, :cond_5

    iput-object v3, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->dataSetId:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object/from16 v2, p20

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->dataSetId:Ljava/lang/String;

    :goto_5
    const/high16 v2, 0x80000

    and-int/2addr v1, v2

    if-nez v1, :cond_6

    iput-object v3, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->searchTerm:Ljava/lang/String;

    return-void

    :cond_6
    move-object/from16 v1, p21

    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->searchTerm:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/QueryContext;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->write$Self(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lek/b;Ldk/e;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/mediaapi/models/QueryContext;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->answer:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    :goto_0
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->answer:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->text:Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    :goto_1
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 38
    .line 39
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->text:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 54
    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    :goto_2
    const/16 v1, 0xf

    .line 58
    .line 59
    aget-object v2, v0, v1

    .line 60
    .line 61
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 62
    .line 63
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 74
    .line 75
    if-eqz v1, :cond_7

    .line 76
    .line 77
    :goto_3
    const/16 v1, 0x10

    .line 78
    .line 79
    aget-object v0, v0, v1

    .line 80
    .line 81
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 82
    .line 83
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_8

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->disclaimer:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v0, :cond_9

    .line 96
    .line 97
    :goto_4
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 98
    .line 99
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->disclaimer:Ljava/lang/String;

    .line 100
    .line 101
    const/16 v2, 0x11

    .line 102
    .line 103
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_a

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->dataSetId:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz v0, :cond_b

    .line 116
    .line 117
    :goto_5
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 118
    .line 119
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->dataSetId:Ljava/lang/String;

    .line 120
    .line 121
    const/16 v2, 0x12

    .line 122
    .line 123
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_c

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->searchTerm:Ljava/lang/String;

    .line 134
    .line 135
    if-eqz v0, :cond_d

    .line 136
    .line 137
    :goto_6
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 138
    .line 139
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->searchTerm:Ljava/lang/String;

    .line 140
    .line 141
    const/16 v1, 0x13

    .line 142
    .line 143
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_d
    return-void
.end method


# virtual methods
.method public final getAnswer()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->answer:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0x37

    .line 2
    .line 3
    return p0
.end method

.method public final getDataSetId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->dataSetId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getDisclaimer()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->disclaimer:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLinks()[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->searchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->text:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setCitations([Lcom/apple/android/music/mediaapi/models/internals/Citation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 2
    .line 3
    return-void
.end method

.method public final setDataSetId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->dataSetId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setDisclaimer(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->disclaimer:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setLinks([Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 2
    .line 3
    return-void
.end method

.method public final setSearchTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->searchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;
    .locals 9

    .line 1
    new-instance p1, Lcom/apple/android/music/model/QueryContext;

    .line 2
    .line 3
    invoke-direct {p1}, Lcom/apple/android/music/model/QueryContext;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->answer:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/apple/android/music/model/QueryContext;->setAnswer(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->text:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lcom/apple/android/music/model/QueryContext;->setText(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->dataSetId:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lcom/apple/android/music/model/QueryContext;->setDataSetId(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->searchTerm:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Lcom/apple/android/music/model/QueryContext;->setSearchTerm(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->disclaimer:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Lcom/apple/android/music/model/QueryContext;->setDisclaimer(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    const/4 v1, 0x0

    .line 35
    const/4 v2, 0x0

    .line 36
    if-eqz p2, :cond_3

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/model/QueryContext;->getCitations()[Lcom/apple/android/music/model/QueryContext$Citation;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    if-nez v3, :cond_1

    .line 43
    .line 44
    array-length v3, p2

    .line 45
    if-nez v3, :cond_0

    .line 46
    .line 47
    move v3, v0

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move v3, v1

    .line 50
    :goto_0
    if-nez v3, :cond_1

    .line 51
    .line 52
    new-instance v3, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move-object v3, v2

    .line 59
    :goto_1
    array-length v4, p2

    .line 60
    move v5, v1

    .line 61
    :goto_2
    if-ge v5, v4, :cond_4

    .line 62
    .line 63
    aget-object v6, p2, v5

    .line 64
    .line 65
    new-instance v7, Lcom/apple/android/music/model/QueryContext$Citation;

    .line 66
    .line 67
    invoke-direct {v7}, Lcom/apple/android/music/model/QueryContext$Citation;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getId()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    invoke-virtual {v7, v8}, Lcom/apple/android/music/model/QueryContext$Citation;->setId(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getSource()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    invoke-virtual {v7, v8}, Lcom/apple/android/music/model/QueryContext$Citation;->setSource(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getUrl()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {v7, v6}, Lcom/apple/android/music/model/QueryContext$Citation;->setUrl(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    if-eqz v3, :cond_2

    .line 92
    .line 93
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    move-object v3, v2

    .line 100
    :cond_4
    if-eqz v3, :cond_5

    .line 101
    .line 102
    new-array p2, v1, [Lcom/apple/android/music/model/QueryContext$Citation;

    .line 103
    .line 104
    invoke-interface {v3, p2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    check-cast p2, [Lcom/apple/android/music/model/QueryContext$Citation;

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_5
    move-object p2, v2

    .line 112
    :goto_3
    invoke-virtual {p1, p2}, Lcom/apple/android/music/model/QueryContext;->setCitations([Lcom/apple/android/music/model/QueryContext$Citation;)V

    .line 113
    .line 114
    .line 115
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/QueryContext;->links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 116
    .line 117
    if-eqz p0, :cond_b

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/apple/android/music/model/QueryContext;->getLinks()[Lcom/apple/android/music/model/QueryContext$QueryContextLink;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    if-nez p2, :cond_7

    .line 124
    .line 125
    array-length p2, p0

    .line 126
    if-nez p2, :cond_6

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_6
    move v0, v1

    .line 130
    :goto_4
    if-nez v0, :cond_7

    .line 131
    .line 132
    new-instance p2, Ljava/util/ArrayList;

    .line 133
    .line 134
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 135
    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_7
    move-object p2, v2

    .line 139
    :goto_5
    array-length v0, p0

    .line 140
    move v3, v1

    .line 141
    :goto_6
    if-ge v3, v0, :cond_9

    .line 142
    .line 143
    aget-object v4, p0, v3

    .line 144
    .line 145
    new-instance v5, Lcom/apple/android/music/model/QueryContext$QueryContextLink;

    .line 146
    .line 147
    invoke-direct {v5}, Lcom/apple/android/music/model/QueryContext$QueryContextLink;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;->getLabel()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    invoke-virtual {v5, v6}, Lcom/apple/android/music/model/QueryContext$QueryContextLink;->setLabel(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;->getText()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    invoke-virtual {v5, v6}, Lcom/apple/android/music/model/QueryContext$QueryContextLink;->setText(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;->getUrl()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-virtual {v5, v4}, Lcom/apple/android/music/model/QueryContext$QueryContextLink;->setUrl(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    if-eqz p2, :cond_8

    .line 172
    .line 173
    invoke-virtual {p2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    :cond_8
    add-int/lit8 v3, v3, 0x1

    .line 177
    .line 178
    goto :goto_6

    .line 179
    :cond_9
    if-eqz p2, :cond_a

    .line 180
    .line 181
    new-array p0, v1, [Lcom/apple/android/music/model/QueryContext$QueryContextLink;

    .line 182
    .line 183
    invoke-interface {p2, p0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    move-object v2, p0

    .line 188
    check-cast v2, [Lcom/apple/android/music/model/QueryContext$QueryContextLink;

    .line 189
    .line 190
    :cond_a
    invoke-virtual {p1, v2}, Lcom/apple/android/music/model/QueryContext;->setLinks([Lcom/apple/android/music/model/QueryContext$QueryContextLink;)V

    .line 191
    .line 192
    .line 193
    :cond_b
    return-object p1
.end method
