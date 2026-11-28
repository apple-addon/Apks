.class public Lcom/apple/android/music/mediaapi/models/Playlist;
.super Lcom/apple/android/music/mediaapi/models/MediaEntity;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/Playlist$$serializer;,
        Lcom/apple/android/music/mediaapi/models/Playlist$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0000\n\u0002\u0008\u000f\u0008\u0017\u0018\u0000 O2\u00020\u0001:\u0002POB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0006B\u0011\u0008\u0016\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\tB\u00b5\u0001\u0008\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u00a2\u0006\u0004\u0008\u0002\u0010 J\'\u0010\'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0007\u00a2\u0006\u0004\u0008\'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008+\u0010*J\u000f\u0010,\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u0010.\u001a\u00020\u00192\u0006\u0010\u000c\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008.\u0010/J\r\u00100\u001a\u00020\n\u00a2\u0006\u0004\u00080\u0010-J\u001b\u00104\u001a\u0004\u0018\u0001032\u0008\u00102\u001a\u0004\u0018\u000101H\u0016\u00a2\u0006\u0004\u00084\u00105J#\u00104\u001a\u0004\u0018\u0001032\u0008\u00102\u001a\u0004\u0018\u0001012\u0006\u00106\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u00084\u00107J\u000f\u00108\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u00088\u00109J\u0017\u0010;\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020:H\u0004\u00a2\u0006\u0004\u0008;\u0010<J\u0017\u0010=\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020:H\u0004\u00a2\u0006\u0004\u0008=\u0010>J%\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020:H\u0004\u00a2\u0006\u0004\u0008?\u0010@J\u000f\u0010A\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008A\u0010-J\u001a\u0010D\u001a\u00020\u00192\u0008\u0010C\u001a\u0004\u0018\u00010BH\u0096\u0002\u00a2\u0006\u0004\u0008D\u0010EJ\u000f\u0010F\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008F\u00109J\r\u0010G\u001a\u00020\u0019\u00a2\u0006\u0004\u0008G\u00109J\r\u0010H\u001a\u00020\u0019\u00a2\u0006\u0004\u0008H\u00109J\r\u0010I\u001a\u00020\u0019\u00a2\u0006\u0004\u0008I\u00109J\r\u0010J\u001a\u00020\u0019\u00a2\u0006\u0004\u0008J\u00109J\r\u0010K\u001a\u00020\u0019\u00a2\u0006\u0004\u0008K\u00109J\r\u0010L\u001a\u00020\u0019\u00a2\u0006\u0004\u0008L\u00109J\r\u0010M\u001a\u00020\u0019\u00a2\u0006\u0004\u0008M\u00109J\r\u0010N\u001a\u00020\u0019\u00a2\u0006\u0004\u0008N\u00109\u00a8\u0006Q"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/Playlist;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/model/Playlist;",
        "playlist",
        "(Lcom/apple/android/music/model/Playlist;)V",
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
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;Lek/b;Ldk/e;)V",
        "getSubtitle",
        "()Ljava/lang/String;",
        "getDescription",
        "getContentType",
        "()I",
        "shouldMergeRelationship",
        "(Ljava/lang/String;)Z",
        "getItemCount",
        "Landroid/os/Bundle;",
        "extras",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "toCollectionItemView",
        "(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;",
        "shouldMapRelationship",
        "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;",
        "isAvailable",
        "()Z",
        "Lcom/apple/android/music/model/PlaylistCollectionItem;",
        "createAttributes",
        "(Lcom/apple/android/music/model/PlaylistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "createLibraryAttributes",
        "(Lcom/apple/android/music/model/PlaylistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "createRelationships",
        "(Lcom/apple/android/music/model/PlaylistCollectionItem;)Ljava/util/Map;",
        "hashCode",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "adjustLibrarySource",
        "isCollaborated",
        "isHost",
        "isPending",
        "hasValidCollaboration",
        "isOwner",
        "isCollaborator",
        "canRemoveItems",
        "isFavoritePlaylist",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/Playlist$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Playlist$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/Playlist$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/Playlist;->Companion:Lcom/apple/android/music/mediaapi/models/Playlist$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/Playlist;)V
    .locals 1

    const-string v0, "playlist"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/Playlist;-><init>()V

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 5
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/Playlist;->createAttributes(Lcom/apple/android/music/model/PlaylistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setAttributes(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/Playlist;->createLibraryAttributes(Lcom/apple/android/music/model/PlaylistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/Playlist;->createRelationships(Lcom/apple/android/music/model/PlaylistCollectionItem;)Ljava/util/Map;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setRelationships(Ljava/util/Map;)V

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    move-result-object p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "id"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/Playlist;-><init>()V

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 12
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic write$Self(Lcom/apple/android/music/mediaapi/models/Playlist;Lek/b;Ldk/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->write$Self(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lek/b;Ldk/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public adjustLibrarySource()Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    const/4 v1, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getSortDescriptor()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    move v0, v1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move v0, v3

    .line 27
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    instance-of v4, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 32
    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    move-object v2, p0

    .line 36
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 37
    .line 38
    :cond_2
    if-eqz v2, :cond_3

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getSortOrder()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    sget-object v2, LN6/l$b;->ASCENDING_ORDER:LN6/l$b;

    .line 45
    .line 46
    invoke-virtual {v2}, LN6/l$b;->a()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-ne p0, v2, :cond_3

    .line 51
    .line 52
    move p0, v1

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    move p0, v3

    .line 55
    :goto_2
    if-eqz v0, :cond_5

    .line 56
    .line 57
    if-nez p0, :cond_4

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_4
    return v3

    .line 61
    :cond_5
    :goto_3
    return v1
.end method

.method public final canRemoveItems()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    const/4 v0, 0x0

    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCanRemoveItems()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne p0, v1, :cond_1

    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    return v0
.end method

.method public final createAttributes(Lcom/apple/android/music/model/PlaylistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;
    .locals 194

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "playlist"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v2, Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 9
    .line 10
    const v192, 0xffffff

    .line 11
    .line 12
    .line 13
    const/16 v193, 0x0

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v11, 0x0

    .line 24
    const/4 v12, 0x0

    .line 25
    const/4 v13, 0x0

    .line 26
    const/4 v14, 0x0

    .line 27
    const/4 v15, 0x0

    .line 28
    const/16 v16, 0x0

    .line 29
    .line 30
    const/16 v17, 0x0

    .line 31
    .line 32
    const/16 v18, 0x0

    .line 33
    .line 34
    const/16 v19, 0x0

    .line 35
    .line 36
    const/16 v20, 0x0

    .line 37
    .line 38
    const/16 v21, 0x0

    .line 39
    .line 40
    const/16 v22, 0x0

    .line 41
    .line 42
    const/16 v23, 0x0

    .line 43
    .line 44
    const/16 v24, 0x0

    .line 45
    .line 46
    const/16 v25, 0x0

    .line 47
    .line 48
    const/16 v26, 0x0

    .line 49
    .line 50
    const/16 v27, 0x0

    .line 51
    .line 52
    const/16 v28, 0x0

    .line 53
    .line 54
    const/16 v29, 0x0

    .line 55
    .line 56
    const/16 v30, 0x0

    .line 57
    .line 58
    const/16 v31, 0x0

    .line 59
    .line 60
    const/16 v32, 0x0

    .line 61
    .line 62
    const/16 v33, 0x0

    .line 63
    .line 64
    const/16 v34, 0x0

    .line 65
    .line 66
    const/16 v35, 0x0

    .line 67
    .line 68
    const/16 v36, 0x0

    .line 69
    .line 70
    const/16 v37, 0x0

    .line 71
    .line 72
    const/16 v38, 0x0

    .line 73
    .line 74
    const/16 v39, 0x0

    .line 75
    .line 76
    const/16 v40, 0x0

    .line 77
    .line 78
    const/16 v41, 0x0

    .line 79
    .line 80
    const/16 v42, 0x0

    .line 81
    .line 82
    const/16 v43, 0x0

    .line 83
    .line 84
    const/16 v44, 0x0

    .line 85
    .line 86
    const/16 v45, 0x0

    .line 87
    .line 88
    const/16 v46, 0x0

    .line 89
    .line 90
    const/16 v47, 0x0

    .line 91
    .line 92
    const/16 v48, 0x0

    .line 93
    .line 94
    const/16 v49, 0x0

    .line 95
    .line 96
    const/16 v50, 0x0

    .line 97
    .line 98
    const/16 v51, 0x0

    .line 99
    .line 100
    const/16 v52, 0x0

    .line 101
    .line 102
    const/16 v53, 0x0

    .line 103
    .line 104
    const/16 v54, 0x0

    .line 105
    .line 106
    const/16 v55, 0x0

    .line 107
    .line 108
    const/16 v56, 0x0

    .line 109
    .line 110
    const/16 v57, 0x0

    .line 111
    .line 112
    const/16 v58, 0x0

    .line 113
    .line 114
    const/16 v59, 0x0

    .line 115
    .line 116
    const/16 v60, 0x0

    .line 117
    .line 118
    const/16 v61, 0x0

    .line 119
    .line 120
    const/16 v62, 0x0

    .line 121
    .line 122
    const/16 v63, 0x0

    .line 123
    .line 124
    const/16 v64, 0x0

    .line 125
    .line 126
    const/16 v65, 0x0

    .line 127
    .line 128
    const/16 v66, 0x0

    .line 129
    .line 130
    const/16 v67, 0x0

    .line 131
    .line 132
    const/16 v68, 0x0

    .line 133
    .line 134
    const/16 v69, 0x0

    .line 135
    .line 136
    const/16 v70, 0x0

    .line 137
    .line 138
    const/16 v71, 0x0

    .line 139
    .line 140
    const/16 v72, 0x0

    .line 141
    .line 142
    const/16 v73, 0x0

    .line 143
    .line 144
    const/16 v74, 0x0

    .line 145
    .line 146
    const/16 v75, 0x0

    .line 147
    .line 148
    const/16 v76, 0x0

    .line 149
    .line 150
    const/16 v77, 0x0

    .line 151
    .line 152
    const/16 v78, 0x0

    .line 153
    .line 154
    const/16 v79, 0x0

    .line 155
    .line 156
    const/16 v80, 0x0

    .line 157
    .line 158
    const/16 v81, 0x0

    .line 159
    .line 160
    const/16 v82, 0x0

    .line 161
    .line 162
    const/16 v83, 0x0

    .line 163
    .line 164
    const/16 v84, 0x0

    .line 165
    .line 166
    const/16 v85, 0x0

    .line 167
    .line 168
    const/16 v86, 0x0

    .line 169
    .line 170
    const/16 v87, 0x0

    .line 171
    .line 172
    const/16 v88, 0x0

    .line 173
    .line 174
    const/16 v89, 0x0

    .line 175
    .line 176
    const/16 v90, 0x0

    .line 177
    .line 178
    const/16 v91, 0x0

    .line 179
    .line 180
    const/16 v92, 0x0

    .line 181
    .line 182
    const/16 v93, 0x0

    .line 183
    .line 184
    const/16 v94, 0x0

    .line 185
    .line 186
    const/16 v95, 0x0

    .line 187
    .line 188
    const/16 v96, 0x0

    .line 189
    .line 190
    const/16 v97, 0x0

    .line 191
    .line 192
    const/16 v98, 0x0

    .line 193
    .line 194
    const/16 v99, 0x0

    .line 195
    .line 196
    const/16 v100, 0x0

    .line 197
    .line 198
    const/16 v101, 0x0

    .line 199
    .line 200
    const/16 v102, 0x0

    .line 201
    .line 202
    const/16 v103, 0x0

    .line 203
    .line 204
    const/16 v104, 0x0

    .line 205
    .line 206
    const/16 v105, 0x0

    .line 207
    .line 208
    const/16 v106, 0x0

    .line 209
    .line 210
    const/16 v107, 0x0

    .line 211
    .line 212
    const/16 v108, 0x0

    .line 213
    .line 214
    const/16 v109, 0x0

    .line 215
    .line 216
    const/16 v110, 0x0

    .line 217
    .line 218
    const/16 v111, 0x0

    .line 219
    .line 220
    const/16 v112, 0x0

    .line 221
    .line 222
    const/16 v113, 0x0

    .line 223
    .line 224
    const/16 v114, 0x0

    .line 225
    .line 226
    const/16 v115, 0x0

    .line 227
    .line 228
    const/16 v116, 0x0

    .line 229
    .line 230
    const/16 v117, 0x0

    .line 231
    .line 232
    const/16 v118, 0x0

    .line 233
    .line 234
    const/16 v119, 0x0

    .line 235
    .line 236
    const/16 v120, 0x0

    .line 237
    .line 238
    const/16 v121, 0x0

    .line 239
    .line 240
    const/16 v122, 0x0

    .line 241
    .line 242
    const/16 v123, 0x0

    .line 243
    .line 244
    const/16 v124, 0x0

    .line 245
    .line 246
    const/16 v125, 0x0

    .line 247
    .line 248
    const/16 v126, 0x0

    .line 249
    .line 250
    const/16 v127, 0x0

    .line 251
    .line 252
    const/16 v128, 0x0

    .line 253
    .line 254
    const/16 v129, 0x0

    .line 255
    .line 256
    const/16 v130, 0x0

    .line 257
    .line 258
    const/16 v131, 0x0

    .line 259
    .line 260
    const/16 v132, 0x0

    .line 261
    .line 262
    const/16 v133, 0x0

    .line 263
    .line 264
    const/16 v134, 0x0

    .line 265
    .line 266
    const/16 v135, 0x0

    .line 267
    .line 268
    const/16 v136, 0x0

    .line 269
    .line 270
    const/16 v137, 0x0

    .line 271
    .line 272
    const/16 v138, 0x0

    .line 273
    .line 274
    const/16 v139, 0x0

    .line 275
    .line 276
    const/16 v140, 0x0

    .line 277
    .line 278
    const/16 v141, 0x0

    .line 279
    .line 280
    const/16 v142, 0x0

    .line 281
    .line 282
    const/16 v143, 0x0

    .line 283
    .line 284
    const/16 v144, 0x0

    .line 285
    .line 286
    const/16 v145, 0x0

    .line 287
    .line 288
    const/16 v146, 0x0

    .line 289
    .line 290
    const/16 v147, 0x0

    .line 291
    .line 292
    const/16 v148, 0x0

    .line 293
    .line 294
    const/16 v149, 0x0

    .line 295
    .line 296
    const/16 v150, 0x0

    .line 297
    .line 298
    const/16 v151, 0x0

    .line 299
    .line 300
    const/16 v152, 0x0

    .line 301
    .line 302
    const/16 v153, 0x0

    .line 303
    .line 304
    const/16 v154, 0x0

    .line 305
    .line 306
    const/16 v155, 0x0

    .line 307
    .line 308
    const/16 v156, 0x0

    .line 309
    .line 310
    const/16 v157, 0x0

    .line 311
    .line 312
    const/16 v158, 0x0

    .line 313
    .line 314
    const/16 v159, 0x0

    .line 315
    .line 316
    const/16 v160, 0x0

    .line 317
    .line 318
    const/16 v161, 0x0

    .line 319
    .line 320
    const/16 v162, 0x0

    .line 321
    .line 322
    const/16 v163, 0x0

    .line 323
    .line 324
    const/16 v164, 0x0

    .line 325
    .line 326
    const/16 v165, 0x0

    .line 327
    .line 328
    const/16 v166, 0x0

    .line 329
    .line 330
    const/16 v167, 0x0

    .line 331
    .line 332
    const/16 v168, 0x0

    .line 333
    .line 334
    const/16 v169, 0x0

    .line 335
    .line 336
    const/16 v170, 0x0

    .line 337
    .line 338
    const/16 v171, 0x0

    .line 339
    .line 340
    const/16 v172, 0x0

    .line 341
    .line 342
    const/16 v173, 0x0

    .line 343
    .line 344
    const/16 v174, 0x0

    .line 345
    .line 346
    const/16 v175, 0x0

    .line 347
    .line 348
    const/16 v176, 0x0

    .line 349
    .line 350
    const/16 v177, 0x0

    .line 351
    .line 352
    const/16 v178, 0x0

    .line 353
    .line 354
    const/16 v179, 0x0

    .line 355
    .line 356
    const/16 v180, 0x0

    .line 357
    .line 358
    const/16 v181, 0x0

    .line 359
    .line 360
    const/16 v182, 0x0

    .line 361
    .line 362
    const/16 v183, 0x0

    .line 363
    .line 364
    const/16 v184, 0x0

    .line 365
    .line 366
    const/16 v185, 0x0

    .line 367
    .line 368
    const/16 v186, 0x0

    .line 369
    .line 370
    const/16 v187, -0x1

    .line 371
    .line 372
    const/16 v188, -0x1

    .line 373
    .line 374
    const/16 v189, -0x1

    .line 375
    .line 376
    const/16 v190, -0x1

    .line 377
    .line 378
    const/16 v191, -0x1

    .line 379
    .line 380
    invoke-direct/range {v2 .. v193}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/PlayParams;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Description;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/AirTime;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Display;Lcom/apple/android/music/mediaapi/models/internals/Title;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Title;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Link;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;[Lcom/apple/android/music/mediaapi/models/internals/MovieClip;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;[Lcom/apple/android/music/mediaapi/models/Link;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/Ticket;[Lcom/apple/android/music/mediaapi/models/DataProvider;Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;Lcom/apple/android/music/mediaapi/models/GeoLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/AiTrait;IIIIIILkotlin/jvm/internal/g;)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isChart()Z

    .line 384
    .line 385
    .line 386
    move-result v1

    .line 387
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setChart(Ljava/lang/Boolean;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getLastModifiedDate()Ljava/util/Date;

    .line 395
    .line 396
    .line 397
    move-result-object v1

    .line 398
    if-eqz v1, :cond_0

    .line 399
    .line 400
    sget-object v3, Ljava/time/format/DateTimeFormatter;->ISO_INSTANT:Ljava/time/format/DateTimeFormatter;

    .line 401
    .line 402
    invoke-virtual {v1}, Ljava/util/Date;->toInstant()Ljava/time/Instant;

    .line 403
    .line 404
    .line 405
    move-result-object v1

    .line 406
    invoke-virtual {v3, v1}, Ljava/time/format/DateTimeFormatter;->format(Ljava/time/temporal/TemporalAccessor;)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    const-string v3, "format(...)"

    .line 411
    .line 412
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setLastModifiedDate(Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    :cond_0
    iget-object v1, v0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 419
    .line 420
    if-eqz v1, :cond_1

    .line 421
    .line 422
    new-instance v3, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 423
    .line 424
    iget v4, v1, Lcom/apple/android/music/model/Artwork;->width:I

    .line 425
    .line 426
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 427
    .line 428
    .line 429
    move-result-object v4

    .line 430
    iget v5, v1, Lcom/apple/android/music/model/Artwork;->height:I

    .line 431
    .line 432
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 433
    .line 434
    .line 435
    move-result-object v5

    .line 436
    iget-object v6, v1, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 437
    .line 438
    iget-object v7, v1, Lcom/apple/android/music/model/Artwork;->bgColor:Ljava/lang/String;

    .line 439
    .line 440
    const/16 v19, 0x7f00

    .line 441
    .line 442
    const/16 v20, 0x0

    .line 443
    .line 444
    const/4 v8, 0x0

    .line 445
    const/4 v9, 0x0

    .line 446
    const/4 v10, 0x0

    .line 447
    const/4 v11, 0x0

    .line 448
    const/4 v12, 0x0

    .line 449
    const/4 v13, 0x0

    .line 450
    const/4 v14, 0x0

    .line 451
    const/4 v15, 0x0

    .line 452
    const/16 v16, 0x0

    .line 453
    .line 454
    const/16 v17, 0x0

    .line 455
    .line 456
    const/16 v18, 0x0

    .line 457
    .line 458
    invoke-direct/range {v3 .. v20}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 459
    .line 460
    .line 461
    invoke-virtual {v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V

    .line 462
    .line 463
    .line 464
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 465
    .line 466
    .line 467
    move-result v1

    .line 468
    const/4 v3, 0x1

    .line 469
    if-ne v1, v3, :cond_2

    .line 470
    .line 471
    const-string v1, "library-playlists"

    .line 472
    .line 473
    goto :goto_0

    .line 474
    :cond_2
    const-string v1, "editorial"

    .line 475
    .line 476
    :goto_0
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPlaylistType(Ljava/lang/String;)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCuratorName()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v1

    .line 483
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setCuratorName(Ljava/lang/String;)V

    .line 484
    .line 485
    .line 486
    new-instance v1, Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 487
    .line 488
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getDescription()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v3

    .line 492
    const/4 v4, 0x2

    .line 493
    const/4 v5, 0x0

    .line 494
    invoke-direct {v1, v3, v5, v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/Description;-><init>(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDescription(Lcom/apple/android/music/mediaapi/models/internals/Description;)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    invoke-virtual {v2, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setName(Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    return-object v2
.end method

.method public final createLibraryAttributes(Lcom/apple/android/music/model/PlaylistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;
    .locals 0

    .line 1
    const-string p0, "playlist"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;-><init>(Lcom/apple/android/music/model/PlaylistCollectionItem;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final createRelationships(Lcom/apple/android/music/model/PlaylistCollectionItem;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/PlaylistCollectionItem;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "playlist"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_6

    .line 3
    .line 4
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 5
    .line 6
    if-eqz v1, :cond_6

    .line 7
    .line 8
    invoke-super {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_6

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_6

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v2, 0x0

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object v1, v2

    .line 43
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    move-object v3, v2

    .line 55
    :goto_1
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_6

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 66
    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    move-object p0, v2

    .line 73
    :goto_2
    if-eqz p0, :cond_3

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getItemCount()I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    goto :goto_3

    .line 84
    :cond_3
    move-object p0, v2

    .line 85
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 90
    .line 91
    if-eqz v1, :cond_4

    .line 92
    .line 93
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_4
    move-object p1, v2

    .line 97
    :goto_4
    if-eqz p1, :cond_5

    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getItemCount()I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    :cond_5
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    if-eqz p0, :cond_6

    .line 112
    .line 113
    const/4 p0, 0x1

    .line 114
    return p0

    .line 115
    :cond_6
    return v0
.end method

.method public getContentType()I
    .locals 0

    .line 1
    const/4 p0, 0x4

    .line 2
    return p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlaylistType()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    const-string v2, "personal-mix"

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v2, 0x1

    .line 21
    const/4 v3, 0x0

    .line 22
    if-nez v0, :cond_4

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlaylistType()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object v0, v1

    .line 36
    :goto_1
    const-string v4, "replay"

    .line 37
    .line 38
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_4

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isChart()Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    move v0, v3

    .line 62
    :goto_2
    if-eqz v0, :cond_3

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    move v0, v3

    .line 66
    goto :goto_4

    .line 67
    :cond_4
    :goto_3
    move v0, v2

    .line 68
    :goto_4
    if-eqz v0, :cond_5

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistNames()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    goto :goto_5

    .line 81
    :cond_5
    move-object v0, v1

    .line 82
    :goto_5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    if-eqz v4, :cond_6

    .line 87
    .line 88
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    if-eqz v4, :cond_6

    .line 93
    .line 94
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    goto :goto_6

    .line 99
    :cond_6
    move-object v4, v1

    .line 100
    :goto_6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    if-eqz v5, :cond_7

    .line 105
    .line 106
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    if-eqz v5, :cond_7

    .line 111
    .line 112
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Description;->getShort()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    goto :goto_7

    .line 117
    :cond_7
    move-object v5, v1

    .line 118
    :goto_7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    if-eqz p0, :cond_8

    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCuratorName()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    goto :goto_8

    .line 129
    :cond_8
    move-object p0, v1

    .line 130
    :goto_8
    filled-new-array {v0, v4, v5, p0}, [Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    move v0, v3

    .line 135
    :goto_9
    const/4 v4, 0x4

    .line 136
    if-ge v0, v4, :cond_b

    .line 137
    .line 138
    aget-object v4, p0, v0

    .line 139
    .line 140
    if-eqz v4, :cond_9

    .line 141
    .line 142
    move v5, v2

    .line 143
    goto :goto_a

    .line 144
    :cond_9
    move v5, v3

    .line 145
    :goto_a
    if-eqz v5, :cond_a

    .line 146
    .line 147
    return-object v4

    .line 148
    :cond_a
    add-int/lit8 v0, v0, 0x1

    .line 149
    .line 150
    goto :goto_9

    .line 151
    :cond_b
    return-object v1
.end method

.method public final getItemCount()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getItemCount()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_1
    const/4 p0, 0x0

    .line 21
    return p0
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
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCuratorName()Ljava/lang/String;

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

.method public final hasValidCollaboration()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isCollaborated()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isCollaborator()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isPending()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isHost()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    :cond_0
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_1
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public hashCode()I
    .locals 5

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
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v2, v3

    .line 26
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    instance-of v4, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 31
    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object p0, v3

    .line 38
    :goto_1
    if-eqz p0, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getItemCount()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    :cond_2
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    return p0
.end method

.method public isAvailable()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    invoke-super {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_2

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    return v1

    .line 24
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 25
    return p0
.end method

.method public final isCollaborated()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_1
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final isCollaborator()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    const/4 v0, 0x0

    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getContainerCollaboratorStatus()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    sget-object v1, LB6/a;->ActiveCollaborator:LB6/a;

    .line 27
    .line 28
    invoke-virtual {v1}, LB6/a;->a()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-ne p0, v1, :cond_1

    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    :cond_1
    return v0
.end method

.method public final isFavoritePlaylist()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    const/4 v0, 0x0

    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isFavoritePlaylist()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne p0, v1, :cond_1

    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    return v0
.end method

.method public final isHost()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    const/4 v0, 0x0

    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getContainerCollaboratorStatus()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    sget-object v1, LB6/a;->Host:LB6/a;

    .line 27
    .line 28
    invoke-virtual {v1}, LB6/a;->a()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-ne p0, v1, :cond_1

    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    :cond_1
    return v0
.end method

.method public final isOwner()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isOwner()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_1
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final isPending()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    const/4 v0, 0x0

    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getContainerCollaboratorStatus()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    sget-object v1, LB6/a;->PendingApproval:LB6/a;

    .line 27
    .line 28
    invoke-virtual {v1}, LB6/a;->a()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-ne p0, v1, :cond_1

    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    :cond_1
    return v0
.end method

.method public shouldMergeRelationship(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "tracks"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    instance-of p1, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    :goto_0
    if-eqz p0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-ne p0, v0, :cond_1

    .line 34
    .line 35
    const/4 p0, 0x0

    .line 36
    return p0

    .line 37
    :cond_1
    return v0
.end method

.method public toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/mediaapi/models/Playlist;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    return-object p0
.end method

.method public toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;
    .locals 11

    .line 2
    new-instance v0, Lcom/apple/android/music/model/Playlist;

    invoke-direct {v0}, Lcom/apple/android/music/model/Playlist;-><init>()V

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcom/apple/android/music/model/Playlist;->playlistId:Ljava/lang/String;

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Playlist;->getSubtitle()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCuratorName(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlaylistType()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setPlaylistCuratorType(Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasCollaboration()Ljava/lang/Boolean;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    goto :goto_2

    :cond_2
    move v1, v3

    :goto_2
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsCollaborativeInCatalog(Z)V

    if-eqz p1, :cond_3

    .line 12
    const-string v1, "KEY_RECOMMENDATION_ID"

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseCollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 13
    const-string v1, "KEY_PERSISTENT_ID"

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 14
    const-string v1, "adamId"

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 15
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    const/4 v1, 0x0

    if-eqz p1, :cond_26

    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    const-wide/16 v4, 0x0

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPersistentId()J

    move-result-wide v6

    goto :goto_3

    :cond_4
    move-wide v6, v4

    :goto_3
    invoke-virtual {v0, v6, v7}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    move-result p1

    goto :goto_4

    :cond_5
    move p1, v1

    :goto_4
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    move-result p1

    goto :goto_5

    :cond_6
    move p1, v1

    :goto_5
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getCloudId()Ljava/lang/String;

    move-result-object p1

    goto :goto_6

    :cond_7
    move-object p1, v2

    :goto_6
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/Playlist;->setCloudId(Ljava/lang/String;)V

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v6, :cond_8

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_7

    :cond_8
    move-object p1, v2

    :goto_7
    if-eqz p1, :cond_9

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isOwner()Z

    move-result p1

    goto :goto_8

    :cond_9
    move p1, v1

    :goto_8
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setOwner(Z)V

    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v6, :cond_a

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_9

    :cond_a
    move-object p1, v2

    :goto_9
    if-eqz p1, :cond_b

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getSortDescriptor()I

    move-result p1

    goto :goto_a

    :cond_b
    move p1, v1

    :goto_a
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSortDescriptor(I)V

    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v6, :cond_c

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_b

    :cond_c
    move-object p1, v2

    :goto_b
    if-eqz p1, :cond_d

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getSortOrder()I

    move-result p1

    goto :goto_c

    :cond_d
    move p1, v1

    :goto_c
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSortOrder(I)V

    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v6, :cond_e

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_d

    :cond_e
    move-object p1, v2

    :goto_d
    if-eqz p1, :cond_f

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getAvailableSortDescriptors()[I

    move-result-object p1

    goto :goto_e

    :cond_f
    move-object p1, v2

    :goto_e
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setAvailableSortDescriptors([I)V

    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v6, :cond_10

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_f

    :cond_10
    move-object p1, v2

    :goto_f
    if-eqz p1, :cond_11

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isFolder()Z

    move-result p1

    goto :goto_10

    :cond_11
    move p1, v1

    :goto_10
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsFolder(Z)V

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v6, :cond_12

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_11

    :cond_12
    move-object p1, v2

    :goto_11
    if-eqz p1, :cond_13

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    move-result p1

    goto :goto_12

    :cond_13
    move p1, v1

    :goto_12
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSmart(Z)V

    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v6, :cond_14

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_13

    :cond_14
    move-object p1, v2

    :goto_13
    if-eqz p1, :cond_15

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmartGenius()Z

    move-result p1

    goto :goto_14

    :cond_15
    move p1, v1

    :goto_14
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsSmartGenius(Z)V

    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v6, :cond_16

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_15

    :cond_16
    move-object p1, v2

    :goto_15
    if-eqz p1, :cond_17

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isPersonalMix()Z

    move-result p1

    goto :goto_16

    :cond_17
    move p1, v1

    :goto_16
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setPersonalMix(Z)V

    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v6, :cond_18

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_17

    :cond_18
    move-object p1, v2

    :goto_17
    if-eqz p1, :cond_19

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    move-result p1

    goto :goto_18

    :cond_19
    move p1, v1

    :goto_18
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsCollaborative(Z)V

    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v6, :cond_1a

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_19

    :cond_1a
    move-object p1, v2

    :goto_19
    if-eqz p1, :cond_1b

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getNonCollaborativeTracksCount()J

    move-result-wide v4

    :cond_1b
    invoke-virtual {v0, v4, v5}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setNonCollaborativeTracksCount(J)V

    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v4, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v4, :cond_1c

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_1a

    :cond_1c
    move-object p1, v2

    :goto_1a
    if-eqz p1, :cond_1d

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;

    move-result-object p1

    goto :goto_1b

    :cond_1d
    move-object p1, v2

    :goto_1b
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCoverArtworkRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v4, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v4, :cond_1e

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_1c

    :cond_1e
    move-object p1, v2

    :goto_1c
    if-eqz p1, :cond_1f

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isFavoritePlaylist()Z

    move-result p1

    goto :goto_1d

    :cond_1f
    move p1, v1

    :goto_1d
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setFavoritesPlaylist(Z)V

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v4, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v4, :cond_20

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_1e

    :cond_20
    move-object p1, v2

    :goto_1e
    if-eqz p1, :cond_21

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCollaborationInviteUrl()Ljava/lang/String;

    move-result-object p1

    goto :goto_1f

    :cond_21
    move-object p1, v2

    :goto_1f
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCollaborationInviteUrl(Ljava/lang/String;)V

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v4, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v4, :cond_22

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_20

    :cond_22
    move-object p1, v2

    :goto_20
    if-eqz p1, :cond_23

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getItemCount()I

    move-result p1

    goto :goto_21

    :cond_23
    move p1, v1

    :goto_21
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setItemCount(I)V

    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of v4, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v4, :cond_24

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_22

    :cond_24
    move-object p1, v2

    :goto_22
    if-eqz p1, :cond_25

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getTrackCount()I

    move-result p1

    goto :goto_23

    :cond_25
    move p1, v1

    :goto_23
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/Playlist;->setLibraryTrackCount(I)V

    :cond_26
    if-eqz p2, :cond_2b

    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_27

    const-string p2, "tracks"

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    goto :goto_24

    :cond_27
    move-object p1, v2

    :goto_24
    if-eqz p1, :cond_2b

    .line 36
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 37
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 38
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    const-string v6, "KEY_CONTAINER_ID"

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v6, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v6

    if-eqz v6, :cond_29

    .line 40
    array-length v7, v6

    move v8, v1

    :goto_25
    if-ge v8, v7, :cond_29

    aget-object v9, v6, v8

    .line 41
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_28

    .line 42
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    invoke-virtual {v9, v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v9

    if-eqz v9, :cond_28

    invoke-virtual {p2, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_28
    add-int/lit8 v8, v8, 0x1

    goto :goto_25

    .line 44
    :cond_29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2a

    goto :goto_26

    :cond_2a
    move v3, v1

    :goto_26
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsPartial(Z)V

    .line 45
    invoke-virtual {v0, v4}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setChildrenIds(Ljava/util/List;)V

    .line 46
    invoke-virtual {v0, p2}, Lcom/apple/android/music/model/Playlist;->setChildren(Ljava/util/Map;)V

    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getChildrenIds()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    invoke-virtual {v0}, Lcom/apple/android/music/model/Playlist;->getChildren()Ljava/util/Map;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 48
    :cond_2b
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_2d

    const-string p2, "curator"

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz p1, :cond_2d

    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p1

    if-eqz p1, :cond_2c

    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz p1, :cond_2c

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object p1

    goto :goto_27

    :cond_2c
    move-object p1, v2

    :goto_27
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCuratorId(Ljava/lang/String;)V

    .line 50
    :cond_2d
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_2f

    const-string p2, "editorial"

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz p1, :cond_2f

    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p1

    if-eqz p1, :cond_2e

    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz p1, :cond_2e

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object p1

    goto :goto_28

    :cond_2e
    move-object p1, v2

    :goto_28
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCuratorId(Ljava/lang/String;)V

    .line 52
    :cond_2f
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    invoke-virtual {v0}, Lcom/apple/android/music/model/Playlist;->getTitle()Ljava/lang/String;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    invoke-virtual {v0}, Lcom/apple/android/music/model/Playlist;->getCloudId()Ljava/lang/String;

    invoke-virtual {v0}, Lcom/apple/android/music/model/Playlist;->getChildren()Ljava/util/Map;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    if-eqz p1, :cond_30

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getFetchableArtworkToken()Ljava/lang/String;

    move-result-object p1

    goto :goto_29

    :cond_30
    move-object p1, v2

    :goto_29
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Ljava/lang/String;)V

    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    if-eqz p1, :cond_31

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_31

    .line 55
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2a
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_31

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map$Entry;

    .line 56
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/model/ArtworkVariantType;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    .line 57
    invoke-virtual {v0, v3, p2}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V

    goto :goto_2a

    .line 58
    :cond_31
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    if-eqz p1, :cond_32

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getUniversalCloudId()Ljava/lang/String;

    move-result-object p1

    goto :goto_2b

    :cond_32
    move-object p1, v2

    :goto_2b
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/Playlist;->setCloudLibraryUniversalId(Ljava/lang/String;)V

    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    if-eqz p1, :cond_33

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsPublic(Z)V

    .line 60
    :cond_33
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    if-eqz p1, :cond_34

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isSubscribed()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSubscribed(Z)V

    .line 61
    :cond_34
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p1

    if-eqz p1, :cond_35

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayParams()Lcom/apple/android/music/mediaapi/models/internals/PlayParams;

    move-result-object p1

    if-eqz p1, :cond_35

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlayParams;->getVersionHash()Ljava/lang/String;

    move-result-object p1

    goto :goto_2c

    :cond_35
    move-object p1, v2

    :goto_2c
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setVersionHash(Ljava/lang/String;)V

    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of p1, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz p1, :cond_3b

    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getVersionHash()Ljava/lang/String;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes"

    if-nez p1, :cond_36

    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCloudVersionHash()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setVersionHash(Ljava/lang/String;)V

    .line 65
    :cond_36
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isFolder()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsFolder(Z)V

    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSmart(Z)V

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isPersonalMix()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setPersonalMix(Z)V

    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmartGenius()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsSmartGenius(Z)V

    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSharedPlaylist()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSharedPlaylist(Z)V

    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isShareable()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setShareable(Z)V

    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getParentPersistentId()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setParentPersistentId(J)V

    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isEditable()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setEditable(Z)V

    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getContainerCollaboratorStatus()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setContainerCollaboratorStatus(I)V

    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCollaborationInviteExpiry()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCollaborationInviteExpiry(J)V

    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCollaborationInviteType()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCollaborationInviteType(I)V

    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz p2, :cond_37

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_2d

    :cond_37
    move-object p1, v2

    :goto_2d
    if-eqz p1, :cond_38

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getTrackCount()I

    move-result p1

    goto :goto_2e

    :cond_38
    move p1, v1

    :goto_2e
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/Playlist;->setLibraryTrackCount(I)V

    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz p2, :cond_39

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_2f

    :cond_39
    move-object p1, v2

    :goto_2f
    if-eqz p1, :cond_3a

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getItemCount()I

    move-result p1

    goto :goto_30

    :cond_3a
    move p1, v1

    :goto_30
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setItemCount(I)V

    .line 78
    :cond_3b
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p1

    if-eqz p1, :cond_3c

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAudioTraits()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_3c

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_31

    :cond_3c
    sget-object p1, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    invoke-virtual {p1}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    move-result p1

    :goto_31
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setAudioTraits(I)V

    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p1

    if-eqz p1, :cond_3d

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    move-result-object p1

    goto :goto_32

    :cond_3d
    move-object p1, v2

    :goto_32
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/Playlist;->setEditorialVideos(Ljava/util/Map;)V

    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setFavoritesPlaylist(Z)V

    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    if-eqz p1, :cond_3e

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getLikeState()I

    move-result p1

    goto :goto_33

    :cond_3e
    move p1, v1

    :goto_33
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setLikeState(I)V

    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    if-eqz p1, :cond_3f

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    move-result v1

    :cond_3f
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setPinAction(I)V

    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p0

    instance-of p1, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz p1, :cond_40

    move-object v2, p0

    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    :cond_40
    if-eqz v2, :cond_41

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getArtworkVariants()Lcom/apple/android/music/model/ArtworkVariantsInfo;

    move-result-object p0

    if-eqz p0, :cond_41

    .line 84
    invoke-static {p0}, Lcom/apple/android/music/model/ArtworkVariantsInfoKt;->toJsonString(Lcom/apple/android/music/model/ArtworkVariantsInfo;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkVariantsInfo(Ljava/lang/String;)V

    :cond_41
    return-object v0
.end method
