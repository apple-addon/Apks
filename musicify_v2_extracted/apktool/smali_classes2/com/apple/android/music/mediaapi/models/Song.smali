.class public Lcom/apple/android/music/mediaapi/models/Song;
.super Lcom/apple/android/music/mediaapi/models/MediaEntity;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/Song$$serializer;,
        Lcom/apple/android/music/mediaapi/models/Song$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\n\u0008\u0017\u0018\u0000 A2\u00020\u0001:\u0002BAB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0006B\u0011\u0008\u0016\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\tB\u00bf\u0001\u0008\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u0001\u0012\u0008\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\u0008\u0002\u0010!J\'\u0010(\u001a\u00020\'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0007\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008.\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008/\u0010-J\u000f\u00100\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00080\u00101J#\u00106\u001a\u0004\u0018\u0001052\u0008\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u00086\u00107J\u000f\u00108\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00088\u00101J\u001a\u0010;\u001a\u00020\u00192\u0008\u0010:\u001a\u0004\u0018\u000109H\u0096\u0002\u00a2\u0006\u0004\u0008;\u0010<R$\u0010\u001e\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010=\u001a\u0004\u0008>\u0010+\"\u0004\u0008?\u0010@\u00a8\u0006C"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/Song;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/model/Song;",
        "song",
        "(Lcom/apple/android/music/model/Song;)V",
        "",
        "id",
        "(Ljava/lang/String;)V",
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
        "parentEntity",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/android/music/mediaapi/models/Song;Lek/b;Ldk/e;)V",
        "shallowCopy",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getSubtitle",
        "()Ljava/lang/String;",
        "getShortName",
        "getDescription",
        "getContentType",
        "()I",
        "Landroid/os/Bundle;",
        "extras",
        "shouldMapRelationship",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "toCollectionItemView",
        "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;",
        "hashCode",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getParentEntity",
        "setParentEntity",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/Song$Companion;


# instance fields
.field private parentEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Song$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/Song$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/Song;->Companion:Lcom/apple/android/music/mediaapi/models/Song$Companion;

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/16 v2, 0xe

    .line 16
    .line 17
    new-array v2, v2, [Lbk/c;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    aput-object v1, v2, v3

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    aput-object v1, v2, v3

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    aput-object v1, v2, v3

    .line 27
    .line 28
    const/4 v3, 0x3

    .line 29
    aput-object v1, v2, v3

    .line 30
    .line 31
    const/4 v3, 0x4

    .line 32
    aput-object v1, v2, v3

    .line 33
    .line 34
    const/4 v3, 0x5

    .line 35
    aput-object v1, v2, v3

    .line 36
    .line 37
    const/4 v3, 0x6

    .line 38
    aput-object v1, v2, v3

    .line 39
    .line 40
    const/4 v3, 0x7

    .line 41
    aput-object v1, v2, v3

    .line 42
    .line 43
    const/16 v3, 0x8

    .line 44
    .line 45
    aput-object v1, v2, v3

    .line 46
    .line 47
    const/16 v3, 0x9

    .line 48
    .line 49
    aput-object v1, v2, v3

    .line 50
    .line 51
    const/16 v3, 0xa

    .line 52
    .line 53
    aput-object v1, v2, v3

    .line 54
    .line 55
    const/16 v3, 0xb

    .line 56
    .line 57
    aput-object v1, v2, v3

    .line 58
    .line 59
    const/16 v3, 0xc

    .line 60
    .line 61
    aput-object v1, v2, v3

    .line 62
    .line 63
    const/16 v1, 0xd

    .line 64
    .line 65
    aput-object v0, v2, v1

    .line 66
    .line 67
    sput-object v2, Lcom/apple/android/music/mediaapi/models/Song;->$childSerializers:[Lbk/c;

    .line 68
    .line 69
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V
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

    move-object/from16 v15, p16

    .line 1
    invoke-direct/range {v0 .. v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V

    move/from16 v1, p1

    and-int/lit16 v1, v1, 0x2000

    if-nez v1, :cond_0

    const/4 v1, 0x0

    :goto_0
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/Song;->parentEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void

    :cond_0
    move-object/from16 v1, p15

    goto :goto_0
.end method

.method public constructor <init>(Lcom/apple/android/music/model/Song;)V
    .locals 195

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "song"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/Song;-><init>()V

    .line 4
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_1

    .line 6
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 7
    :cond_1
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 8
    new-instance v3, Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    const/16 v189, -0x1

    const/16 v190, -0x1

    const/16 v191, -0x1

    const/16 v192, -0x1

    const v193, 0xffffff

    const/16 v194, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const/16 v61, 0x0

    const/16 v62, 0x0

    const/16 v63, 0x0

    const/16 v64, 0x0

    const/16 v65, 0x0

    const/16 v66, 0x0

    const/16 v67, 0x0

    const/16 v68, 0x0

    const/16 v69, 0x0

    const/16 v70, 0x0

    const/16 v71, 0x0

    const/16 v72, 0x0

    const/16 v73, 0x0

    const/16 v74, 0x0

    const/16 v75, 0x0

    const/16 v76, 0x0

    const/16 v77, 0x0

    const/16 v78, 0x0

    const/16 v79, 0x0

    const/16 v80, 0x0

    const/16 v81, 0x0

    const/16 v82, 0x0

    const/16 v83, 0x0

    const/16 v84, 0x0

    const/16 v85, 0x0

    const/16 v86, 0x0

    const/16 v87, 0x0

    const/16 v88, 0x0

    const/16 v89, 0x0

    const/16 v90, 0x0

    const/16 v91, 0x0

    const/16 v92, 0x0

    const/16 v93, 0x0

    const/16 v94, 0x0

    const/16 v95, 0x0

    const/16 v96, 0x0

    const/16 v97, 0x0

    const/16 v98, 0x0

    const/16 v99, 0x0

    const/16 v100, 0x0

    const/16 v101, 0x0

    const/16 v102, 0x0

    const/16 v103, 0x0

    const/16 v104, 0x0

    const/16 v105, 0x0

    const/16 v106, 0x0

    const/16 v107, 0x0

    const/16 v108, 0x0

    const/16 v109, 0x0

    const/16 v110, 0x0

    const/16 v111, 0x0

    const/16 v112, 0x0

    const/16 v113, 0x0

    const/16 v114, 0x0

    const/16 v115, 0x0

    const/16 v116, 0x0

    const/16 v117, 0x0

    const/16 v118, 0x0

    const/16 v119, 0x0

    const/16 v120, 0x0

    const/16 v121, 0x0

    const/16 v122, 0x0

    const/16 v123, 0x0

    const/16 v124, 0x0

    const/16 v125, 0x0

    const/16 v126, 0x0

    const/16 v127, 0x0

    const/16 v128, 0x0

    const/16 v129, 0x0

    const/16 v130, 0x0

    const/16 v131, 0x0

    const/16 v132, 0x0

    const/16 v133, 0x0

    const/16 v134, 0x0

    const/16 v135, 0x0

    const/16 v136, 0x0

    const/16 v137, 0x0

    const/16 v138, 0x0

    const/16 v139, 0x0

    const/16 v140, 0x0

    const/16 v141, 0x0

    const/16 v142, 0x0

    const/16 v143, 0x0

    const/16 v144, 0x0

    const/16 v145, 0x0

    const/16 v146, 0x0

    const/16 v147, 0x0

    const/16 v148, 0x0

    const/16 v149, 0x0

    const/16 v150, 0x0

    const/16 v151, 0x0

    const/16 v152, 0x0

    const/16 v153, 0x0

    const/16 v154, 0x0

    const/16 v155, 0x0

    const/16 v156, 0x0

    const/16 v157, 0x0

    const/16 v158, 0x0

    const/16 v159, 0x0

    const/16 v160, 0x0

    const/16 v161, 0x0

    const/16 v162, 0x0

    const/16 v163, 0x0

    const/16 v164, 0x0

    const/16 v165, 0x0

    const/16 v166, 0x0

    const/16 v167, 0x0

    const/16 v168, 0x0

    const/16 v169, 0x0

    const/16 v170, 0x0

    const/16 v171, 0x0

    const/16 v172, 0x0

    const/16 v173, 0x0

    const/16 v174, 0x0

    const/16 v175, 0x0

    const/16 v176, 0x0

    const/16 v177, 0x0

    const/16 v178, 0x0

    const/16 v179, 0x0

    const/16 v180, 0x0

    const/16 v181, 0x0

    const/16 v182, 0x0

    const/16 v183, 0x0

    const/16 v184, 0x0

    const/16 v185, 0x0

    const/16 v186, 0x0

    const/16 v187, 0x0

    const/16 v188, -0x1

    invoke-direct/range {v3 .. v194}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/PlayParams;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Description;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/AirTime;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Display;Lcom/apple/android/music/mediaapi/models/internals/Title;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Title;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Link;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;[Lcom/apple/android/music/mediaapi/models/internals/MovieClip;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;[Lcom/apple/android/music/mediaapi/models/Link;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/Ticket;[Lcom/apple/android/music/mediaapi/models/DataProvider;Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;Lcom/apple/android/music/mediaapi/models/GeoLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/AiTrait;IIIIIILkotlin/jvm/internal/g;)V

    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getArtistName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setArtistName(Ljava/lang/String;)V

    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setUrl(Ljava/lang/String;)V

    .line 11
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setName(Ljava/lang/String;)V

    .line 12
    iget v2, v1, Lcom/apple/android/music/model/BasePlaybackItem;->discNumber:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDiscNumber(Ljava/lang/Integer;)V

    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackDuration()J

    move-result-wide v4

    const/16 v2, 0x3e8

    int-to-long v6, v2

    mul-long/2addr v4, v6

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDurationInMillis(Ljava/lang/Long;)V

    .line 14
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->hasLyrics()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setHasLyrics(Ljava/lang/Boolean;)V

    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->hasTimeSyncedLyrics()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setHasTimeSyncedLyrics(Ljava/lang/Boolean;)V

    .line 16
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getCollectionName()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_2

    const-string v2, ""

    :cond_2
    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setAlbumName(Ljava/lang/String;)V

    .line 17
    iget v2, v1, Lcom/apple/android/music/model/BasePlaybackItem;->trackNumber:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setTrackNumber(Ljava/lang/Integer;)V

    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/model/Song;->getComposerName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setComposerName(Ljava/lang/String;)V

    .line 19
    iget-boolean v2, v1, Lcom/apple/android/music/model/Song;->isVocalAttenuationAllowed:Z

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setVocalAttenuationAllowed(Ljava/lang/Boolean;)V

    .line 20
    iget-object v2, v1, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    if-eqz v2, :cond_3

    .line 21
    new-instance v4, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    iget-object v2, v1, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    iget v2, v2, Lcom/apple/android/music/model/Artwork;->width:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 22
    iget-object v2, v1, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    iget v2, v2, Lcom/apple/android/music/model/Artwork;->height:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    .line 23
    iget-object v2, v1, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    iget-object v7, v2, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 24
    iget-object v8, v2, Lcom/apple/android/music/model/Artwork;->bgColor:Ljava/lang/String;

    .line 25
    iget-object v9, v2, Lcom/apple/android/music/model/Artwork;->textColor1:Ljava/lang/String;

    .line 26
    iget-object v10, v2, Lcom/apple/android/music/model/Artwork;->textColor2:Ljava/lang/String;

    .line 27
    iget-object v11, v2, Lcom/apple/android/music/model/Artwork;->textColor3:Ljava/lang/String;

    .line 28
    iget-object v12, v2, Lcom/apple/android/music/model/Artwork;->textColor4:Ljava/lang/String;

    const/16 v20, 0x7f00

    const/16 v21, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    .line 29
    invoke-direct/range {v4 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    invoke-virtual {v3, v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V

    .line 30
    :cond_3
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->isExplicit()Z

    move-result v2

    const/4 v4, 0x1

    if-nez v2, :cond_6

    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getContentRating()Lcom/apple/android/music/model/ContentRating;

    move-result-object v2

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Lcom/apple/android/music/model/ContentRating;->isExplicit()Z

    move-result v2

    if-ne v2, v4, :cond_4

    goto :goto_0

    .line 32
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getContentRating()Lcom/apple/android/music/model/ContentRating;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Lcom/apple/android/music/model/ContentRating;->getValue()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const/16 v5, 0x1f4

    if-lt v2, v5, :cond_5

    goto :goto_0

    :cond_5
    const/4 v2, 0x0

    goto :goto_1

    .line 33
    :cond_6
    :goto_0
    const-string v2, "explicit"

    .line 34
    :goto_1
    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setContentRating(Ljava/lang/String;)V

    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getAudioTraits()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setAudioTraits(Ljava/lang/Integer;)V

    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->isPlaylistEditorialSpatial()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPlaylistEditorialSpatial(Ljava/lang/Boolean;)V

    .line 37
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getProgress()F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/model/Song;->getMovementNumber()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setMovementNumber(Ljava/lang/Integer;)V

    .line 39
    iget-object v2, v1, Lcom/apple/android/music/model/Song;->movementName:Ljava/lang/String;

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setMovementName(Ljava/lang/String;)V

    .line 40
    invoke-virtual {v1}, Lcom/apple/android/music/model/Song;->getMovementCount()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setMovementCount(Ljava/lang/Integer;)V

    .line 41
    iget-object v2, v1, Lcom/apple/android/music/model/Song;->workName:Ljava/lang/String;

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setWorkName(Ljava/lang/String;)V

    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getCachedAudioTraits()I

    move-result v2

    if-eqz v2, :cond_7

    goto :goto_2

    :cond_7
    const/4 v4, 0x0

    :goto_2
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setCachedAssetFile(Ljava/lang/Boolean;)V

    .line 43
    invoke-virtual {v0, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setAttributes(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V

    .line 44
    new-instance v2, Lcom/apple/android/music/mediaapi/models/internals/SongLibraryAttributes;

    invoke-direct {v2, v1}, Lcom/apple/android/music/mediaapi/models/internals/SongLibraryAttributes;-><init>(Lcom/apple/android/music/model/Song;)V

    .line 45
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 46
    new-instance v3, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getFormerIds()[Ljava/lang/String;

    move-result-object v11

    .line 47
    invoke-static {v1}, LC9/F;->a(Lcom/apple/android/music/model/BasePlaybackItem;)Ljava/util/Map;

    move-result-object v18

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const v29, 0x1ffbf7f

    const/16 v30, 0x0

    .line 48
    invoke-direct/range {v3 .. v30}, Lcom/apple/android/music/mediaapi/models/internals/Meta;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    invoke-virtual {v0, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V

    .line 49
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackDuration()J

    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v0

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 50
    :cond_8
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getCollectionId()Ljava/lang/String;

    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getContainerId()Ljava/lang/String;

    invoke-virtual {v1}, Lcom/apple/android/music/model/Song;->getComposerName()Ljava/lang/String;

    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->getCloudId()J

    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getArtworkToken()Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "id"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/Song;-><init>()V

    .line 52
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 53
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Song;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic write$Self(Lcom/apple/android/music/mediaapi/models/Song;Lek/b;Ldk/e;)V
    .locals 2

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->write$Self(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lek/b;Ldk/e;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Song;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/Song;->parentEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    :goto_0
    const/16 v1, 0xd

    .line 18
    .line 19
    aget-object v0, v0, v1

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Song;->parentEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_9

    .line 3
    .line 4
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 5
    .line 6
    if-eqz v1, :cond_9

    .line 7
    .line 8
    invoke-super {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_9

    .line 13
    .line 14
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_9

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 30
    .line 31
    .line 32
    move-result-wide v1

    .line 33
    const-wide/16 v3, 0x0

    .line 34
    .line 35
    cmp-long v1, v1, v3

    .line 36
    .line 37
    if-eqz v1, :cond_9

    .line 38
    .line 39
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_9

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const/4 v2, 0x0

    .line 58
    if-eqz v1, :cond_1

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPlaying()Ljava/lang/Boolean;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move-object v1, v2

    .line 66
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPlaying()Ljava/lang/Boolean;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    move-object v3, v2

    .line 78
    :goto_2
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_9

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    goto :goto_3

    .line 99
    :cond_3
    move-object v1, v2

    .line 100
    :goto_3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    if-eqz v3, :cond_4

    .line 105
    .line 106
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    goto :goto_4

    .line 115
    :cond_4
    move-object v3, v2

    .line 116
    :goto_4
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_9

    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    if-eqz v1, :cond_5

    .line 127
    .line 128
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    goto :goto_5

    .line 137
    :cond_5
    move-object v1, v2

    .line 138
    :goto_5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    if-eqz v3, :cond_6

    .line 143
    .line 144
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    goto :goto_6

    .line 153
    :cond_6
    move-object v3, v2

    .line 154
    :goto_6
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-eqz v1, :cond_9

    .line 159
    .line 160
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    if-eqz p1, :cond_7

    .line 165
    .line 166
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    goto :goto_7

    .line 171
    :cond_7
    move-object p1, v2

    .line 172
    :goto_7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    if-eqz p0, :cond_8

    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    :cond_8
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result p0

    .line 186
    if-eqz p0, :cond_9

    .line 187
    .line 188
    const/4 p0, 0x1

    .line 189
    return p0

    .line 190
    :cond_9
    return v0
.end method

.method public getContentType()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getParentEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Song;->parentEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShortName()Ljava/lang/String;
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
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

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
    invoke-super {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getShortName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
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
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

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

.method public hashCode()I
    .locals 7

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPlaying()Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v0, v3

    .line 26
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    if-eqz v4, :cond_1

    .line 31
    .line 32
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move-object v4, v3

    .line 42
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    if-eqz v5, :cond_2

    .line 47
    .line 48
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move-object v5, v3

    .line 58
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-eqz p0, :cond_3

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    :cond_3
    move-object v6, v3

    .line 69
    move-object v3, v0

    .line 70
    filled-new-array/range {v1 .. v6}, [Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    return p0
.end method

.method public final setParentEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/Song;->parentEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public shallowCopy()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->shallowCopy()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/Song;->parentEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    iput-object p0, v1, Lcom/apple/android/music/mediaapi/models/Song;->parentEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    :cond_0
    return-object v0
.end method

.method public toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LC9/F;->b(Lcom/apple/android/music/mediaapi/models/Song;Landroid/os/Bundle;)Lcom/apple/android/music/model/Song;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
