.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;
    }
.end annotation


# static fields
.field private static final COL_PLITEM_POSITION:Ljava/lang/String; = "index_value"

.field private static final COL_PL_ITEM_COUNT:Ljava/lang/String; = "item_counts"

.field private static final COL_PL_LAST_INDEX_VALUE:Ljava/lang/String; = "last_index_value"

.field private static final COL_PL_NAME:Ljava/lang/String; = "playlist_name"

.field private static final COL_PL_ORDER_TB_NAME:Ljava/lang/String; = "tb_order_name"

.field private static final COL_PL_ORDER_TB_NAME_PAGE:Ljava/lang/String; = "tb_name_order_page"

.field private static final COL_PL_TB_NAME:Ljava/lang/String; = "tb_name"

.field private static final COL_PL_TB_NAME_PAGE:Ljava/lang/String; = "tb_name_page"

.field public static final INDEX_START_VALUE:I = 0x186a0

.field public static final PAGE_COUNT:I = 0x64

.field private static final PL_INFO_TB:Ljava/lang/String; = "tb_playlistnamemap"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private isInPatchMode:Z

.field private mContext:Landroid/content/Context;

.field private mName2Size:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mPageName2PageInfo:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;>;"
        }
    .end annotation
.end field

.field private mPlaylistName2TableName:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;",
            ">;"
        }
    .end annotation
.end field

.field private mTableExistMap:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mTableExistMap:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPlaylistName2TableName:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mName2Size:Ljava/util/HashMap;

    .line 24
    .line 25
    new-instance v0, Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPageName2PageInfo:Ljava/util/HashMap;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isInPatchMode:Z

    .line 34
    .line 35
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mContext:Landroid/content/Context;

    .line 36
    .line 37
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->createMapTable()Z

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method private addDeleteItemInfo(Ljava/util/List;II)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;",
            ">;II)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;II)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private addDeletePageInfo(Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;",
            ">;II",
            "Ljava/util/List<",
            "Landroid/content/ContentValues;",
            ">;II)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;II)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    new-instance p1, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const-string p3, "page"

    .line 19
    .line 20
    invoke-virtual {p1, p3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    const-string p3, "index_value"

    .line 28
    .line 29
    invoke-virtual {p1, p3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p4, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;",
            "Ljava/util/List<",
            "Landroid/content/ContentValues;",
            ">;III)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 2
    .line 3
    invoke-direct {v0, p0, p3, p4, p5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;III)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    new-instance p1, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    const-string v0, "page"

    .line 19
    .line 20
    invoke-virtual {p1, v0, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    const-string p4, "start_index"

    .line 28
    .line 29
    invoke-virtual {p1, p4, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    const-string p4, "end_index"

    .line 37
    .line 38
    invoke-virtual {p1, p4, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method private calculateAllDeleteItems(Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;",
            ">;",
            "Landroid/util/SparseArray<",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_1

    .line 10
    .line 11
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    div-int/lit8 v1, v1, 0x64

    .line 22
    .line 23
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ljava/lang/Integer;

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    rem-int/lit8 v2, v2, 0x64

    .line 34
    .line 35
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 40
    .line 41
    iget v3, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 42
    .line 43
    add-int/2addr v2, v3

    .line 44
    invoke-virtual {p4, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Ljava/util/ArrayList;

    .line 49
    .line 50
    if-nez v3, :cond_0

    .line 51
    .line 52
    new-instance v3, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p4, v1, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v5, "calculateAllDeleteItems index "

    .line 66
    .line 67
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    const-string v5, "lwp"

    .line 78
    .line 79
    invoke-static {v5, v4}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    invoke-direct {p0, p3, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addDeleteItemInfo(Ljava/util/List;II)V

    .line 90
    .line 91
    .line 92
    add-int/lit8 v0, v0, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_1
    return-void
.end method

.method private calculateAllDeletePages(Ljava/util/List;ILjava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;I",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ltz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 21
    .line 22
    iget v3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 23
    .line 24
    iget v4, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 25
    .line 26
    sub-int/2addr v3, v4

    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    add-int/2addr v1, v3

    .line 30
    if-gt v1, p2, :cond_0

    .line 31
    .line 32
    invoke-interface {p3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    add-int/lit8 v0, v0, -0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-void
.end method

.method private calculateAllUpdateItems(Ljava/util/LinkedList;Ljava/util/LinkedList;Ljava/util/List;Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/LinkedList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;",
            ">;",
            "Ljava/util/LinkedList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;",
            ">;",
            "Ljava/util/List<",
            "Landroid/content/ContentValues;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    .line 26
    .line 27
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    .line 32
    .line 33
    iget v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->page:I

    .line 34
    .line 35
    iget v5, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->index:I

    .line 36
    .line 37
    iget v7, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->page:I

    .line 38
    .line 39
    iget v8, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->index:I

    .line 40
    .line 41
    move-object v2, p0

    .line 42
    move-object v3, p3

    .line 43
    move-object v6, p4

    .line 44
    invoke-direct/range {v2 .. v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-void
.end method

.method private calculateAllUpdatePages(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;",
            "Ljava/util/List<",
            "Landroid/content/ContentValues;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_2

    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 13
    .line 14
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 19
    .line 20
    iget v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 21
    .line 22
    iget v5, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 23
    .line 24
    if-ne v3, v5, :cond_0

    .line 25
    .line 26
    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 27
    .line 28
    iget v3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 29
    .line 30
    if-eq v1, v3, :cond_1

    .line 31
    .line 32
    :cond_0
    iget v6, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 33
    .line 34
    move-object v1, p0

    .line 35
    move-object v2, p3

    .line 36
    move-object v3, p4

    .line 37
    move v4, v0

    .line 38
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    .line 39
    .line 40
    .line 41
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-void
.end method

.method private checkColumnExists(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SELECT name FROM pragma_table_info(\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p2, "\') WHERE name = \'"

    .line 15
    .line 16
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p2, "\'"

    .line 23
    .line 24
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const/4 p3, 0x0

    .line 32
    invoke-virtual {p1, p2, p3}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 41
    .line 42
    .line 43
    return p2
.end method

.method private checkIsExistInUpdateItems(Ljava/util/LinkedList;Ljava/util/LinkedList;IIII)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/LinkedList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;",
            ">;",
            "Ljava/util/LinkedList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;",
            ">;IIII)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    .line 26
    .line 27
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    .line 32
    .line 33
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->page:I

    .line 34
    .line 35
    if-ne v1, p3, :cond_0

    .line 36
    .line 37
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->index:I

    .line 38
    .line 39
    if-ne v1, p4, :cond_0

    .line 40
    .line 41
    iput p5, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->page:I

    .line 42
    .line 43
    iput p6, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->index:I

    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 p1, 0x0

    .line 48
    :goto_0
    return p1
.end method

.method private checkPageInfos(Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->createPlaylistTableIfNotExist(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v3, "can not create table "

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 44
    .line 45
    const-string v0, "!!! Fxxk You !!!"

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-object v1

    .line 51
    :cond_1
    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_3

    .line 58
    .line 59
    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 69
    .line 70
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    return-object p1

    .line 75
    :cond_3
    :goto_0
    return-object v1
.end method

.method private copyPageInfos(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 21
    .line 22
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 23
    .line 24
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-object v0
.end method

.method private createMapTable()Z
    .locals 3

    .line 1
    const-string v0, "tb_playlistnamemap"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "create table if not exists tb_playlistnamemap (_id INTEGER PRIMARY KEY AUTOINCREMENT, playlist_name TEXT, tb_name TEXT, tb_name_page TEXT, item_counts INTEGER,last_index_value INTEGER)"

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    new-array v2, v1, [Ljava/lang/Object;

    .line 13
    .line 14
    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :try_start_0
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    return v1

    .line 27
    :cond_0
    :goto_0
    const/4 v0, 0x1

    .line 28
    return v0
.end method

.method private createPlaylistTableIfNotExist(Ljava/lang/String;)Z
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "|.StatisticsPlayList.|"

    .line 4
    .line 5
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->createStatisticsListTableIfNotExist(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->createMapTable()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-string v3, "-"

    .line 31
    .line 32
    const-string v4, ""

    .line 33
    .line 34
    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    new-instance v3, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v4, "pl_"

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    new-instance v5, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v2, "_page"

    .line 67
    .line 68
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    new-instance v4, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v5, "create table if not exists "

    .line 81
    .line 82
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v5, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,display_name TEXT,artist TEXT,album TEXT, sample_size INTEGER, type INTEGER, quality INTEGER, seq INTEGER, uuid TEXT NOT NULL UNIQUE, extra_type TEXT, extra_id TEXT, index_value INTEGER, IsMmqEncoding INTEGER, AlbumArtist TEXT, alia_name TEXT, page INTEGER)"

    .line 89
    .line 90
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    new-array v5, v1, [Ljava/lang/Object;

    .line 98
    .line 99
    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    const/4 v5, 0x4

    .line 104
    new-array v5, v5, [Ljava/lang/Object;

    .line 105
    .line 106
    aput-object v2, v5, v1

    .line 107
    .line 108
    const-string v6, "page"

    .line 109
    .line 110
    aput-object v6, v5, v0

    .line 111
    .line 112
    const-string v6, "start_index"

    .line 113
    .line 114
    const/4 v7, 0x2

    .line 115
    aput-object v6, v5, v7

    .line 116
    .line 117
    const-string v6, "end_index"

    .line 118
    .line 119
    const/4 v7, 0x3

    .line 120
    aput-object v6, v5, v7

    .line 121
    .line 122
    const-string v6, "create table if not exists %1$s (_id INTEGER PRIMARY KEY AUTOINCREMENT, %2$s INTEGER NOT NULL UNIQUE, %3$s INTEGER, %4$s INTEGER)"

    .line 123
    .line 124
    invoke-static {v6, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    :try_start_0
    invoke-static {v4}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v5}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    new-instance v4, Landroid/content/ContentValues;

    .line 135
    .line 136
    invoke-direct {v4}, Landroid/content/ContentValues;-><init>()V

    .line 137
    .line 138
    .line 139
    const-string v5, "playlist_name"

    .line 140
    .line 141
    invoke-virtual {v4, v5, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    const-string v5, "tb_name"

    .line 145
    .line 146
    invoke-virtual {v4, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    const-string v5, "tb_name_page"

    .line 150
    .line 151
    invoke-virtual {v4, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const-string v5, "item_counts"

    .line 155
    .line 156
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    invoke-virtual {v4, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 161
    .line 162
    .line 163
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    const-string v6, "tb_playlistnamemap"

    .line 168
    .line 169
    const/4 v7, 0x0

    .line 170
    invoke-virtual {v5, v6, v7, v4}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 171
    .line 172
    .line 173
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mTableExistMap:Ljava/util/HashMap;

    .line 174
    .line 175
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 176
    .line 177
    invoke-virtual {v4, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPlaylistName2TableName:Ljava/util/HashMap;

    .line 181
    .line 182
    new-instance v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 183
    .line 184
    invoke-direct {v5, p0, v3, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;Ljava/lang/String;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v4, p1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 188
    .line 189
    .line 190
    goto :goto_0

    .line 191
    :catch_0
    move-exception p1

    .line 192
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 193
    .line 194
    .line 195
    :cond_1
    const/4 v0, 0x0

    .line 196
    :goto_0
    return v0
.end method

.method private createStatisticsListTableIfNotExist(Ljava/lang/String;)Z
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->createMapTable()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v3, "-"

    .line 18
    .line 19
    const-string v4, ""

    .line 20
    .line 21
    invoke-virtual {v1, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v3, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v4, "statistics_"

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    new-instance v5, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, "_page"

    .line 54
    .line 55
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    new-instance v4, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v5, "create table if not exists "

    .line 68
    .line 69
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v5, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,display_name TEXT,artist TEXT,album TEXT, sample_size INTEGER, type INTEGER, quality INTEGER, seq INTEGER, uuid TEXT NOT NULL UNIQUE, extra_type TEXT, extra_id TEXT, index_value INTEGER, IsMmqEncoding INTEGER, AlbumArtist TEXT, alia_name TEXT, page INTEGER,play_count INTEGER,last_played INTEGER)"

    .line 76
    .line 77
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    new-array v5, v2, [Ljava/lang/Object;

    .line 85
    .line 86
    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    const/4 v5, 0x4

    .line 91
    new-array v5, v5, [Ljava/lang/Object;

    .line 92
    .line 93
    aput-object v1, v5, v2

    .line 94
    .line 95
    const-string v6, "page"

    .line 96
    .line 97
    aput-object v6, v5, v0

    .line 98
    .line 99
    const-string v6, "start_index"

    .line 100
    .line 101
    const/4 v7, 0x2

    .line 102
    aput-object v6, v5, v7

    .line 103
    .line 104
    const-string v6, "end_index"

    .line 105
    .line 106
    const/4 v7, 0x3

    .line 107
    aput-object v6, v5, v7

    .line 108
    .line 109
    const-string v6, "create table if not exists %1$s (_id INTEGER PRIMARY KEY AUTOINCREMENT, %2$s INTEGER NOT NULL UNIQUE, %3$s INTEGER, %4$s INTEGER)"

    .line 110
    .line 111
    invoke-static {v6, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    :try_start_0
    invoke-static {v4}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v5}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    new-instance v4, Landroid/content/ContentValues;

    .line 122
    .line 123
    invoke-direct {v4}, Landroid/content/ContentValues;-><init>()V

    .line 124
    .line 125
    .line 126
    const-string v5, "playlist_name"

    .line 127
    .line 128
    invoke-virtual {v4, v5, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    const-string v5, "tb_name"

    .line 132
    .line 133
    invoke-virtual {v4, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    const-string v5, "tb_name_page"

    .line 137
    .line 138
    invoke-virtual {v4, v5, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    const-string v5, "item_counts"

    .line 142
    .line 143
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    invoke-virtual {v4, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 148
    .line 149
    .line 150
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    const-string v6, "tb_playlistnamemap"

    .line 155
    .line 156
    const/4 v7, 0x0

    .line 157
    invoke-virtual {v5, v6, v7, v4}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 158
    .line 159
    .line 160
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mTableExistMap:Ljava/util/HashMap;

    .line 161
    .line 162
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 163
    .line 164
    invoke-virtual {v4, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPlaylistName2TableName:Ljava/util/HashMap;

    .line 168
    .line 169
    new-instance v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 170
    .line 171
    invoke-direct {v5, p0, v3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v4, p1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 175
    .line 176
    .line 177
    goto :goto_0

    .line 178
    :catch_0
    move-exception p1

    .line 179
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 180
    .line 181
    .line 182
    :cond_0
    const/4 v0, 0x0

    .line 183
    :goto_0
    return v0
.end method

.method private deleteTableValues(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_3

    .line 3
    .line 4
    if-eqz p5, :cond_3

    .line 5
    .line 6
    invoke-interface {p5}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-le v1, v2, :cond_0

    .line 15
    .line 16
    goto/16 :goto_5

    .line 17
    .line 18
    :cond_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->beginTransaction()V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    :goto_0
    :try_start_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    const/4 v3, 0x0

    .line 27
    const-string v4, "page="

    .line 28
    .line 29
    if-ge v1, v2, :cond_1

    .line 30
    .line 31
    :try_start_1
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    .line 36
    .line 37
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    new-instance v6, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget v4, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->page:I

    .line 50
    .line 51
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v4, " and "

    .line 55
    .line 56
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v4, "index_value"

    .line 60
    .line 61
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v4, "="

    .line 65
    .line 66
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget v2, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->index:I

    .line 70
    .line 71
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v5, p1, v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    add-int/lit8 v1, v1, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catchall_0
    move-exception p1

    .line 85
    goto :goto_4

    .line 86
    :catch_0
    move-exception p1

    .line 87
    goto :goto_2

    .line 88
    :cond_1
    const/4 p1, 0x0

    .line 89
    :goto_1
    invoke-interface {p5}, Ljava/util/List;->size()I

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    if-ge p1, p2, :cond_2

    .line 94
    .line 95
    invoke-interface {p5, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 100
    .line 101
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    new-instance v2, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    .line 114
    .line 115
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    invoke-virtual {v1, p3, p2, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 123
    .line 124
    .line 125
    add-int/lit8 p1, p1, 0x1

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_2
    invoke-interface {p4, p5}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 129
    .line 130
    .line 131
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->setTransactionSuccessful()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 132
    .line 133
    .line 134
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 135
    .line 136
    .line 137
    const/4 v0, 0x1

    .line 138
    goto :goto_3

    .line 139
    :goto_2
    :try_start_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 140
    .line 141
    .line 142
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 143
    .line 144
    .line 145
    :goto_3
    return v0

    .line 146
    :goto_4
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 147
    .line 148
    .line 149
    throw p1

    .line 150
    :cond_3
    :goto_5
    return v0
.end method

.method private getPageInfos(Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "page"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPageName2PageInfo:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    if-nez v1, :cond_5

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    :try_start_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    new-instance v4, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v5, "SELECT * from "

    .line 24
    .line 25
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v5, " order by "

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v3, v4, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 44
    .line 45
    .line 46
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    :try_start_1
    new-instance v1, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-lez v4, :cond_1

    .line 59
    .line 60
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_1

    .line 65
    .line 66
    :cond_0
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    const-string v5, "start_index"

    .line 75
    .line 76
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    const-string v6, "end_index"

    .line 85
    .line 86
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    new-instance v7, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 95
    .line 96
    invoke-direct {v7, p0, v4, v5, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;III)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-nez v4, :cond_0

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :catchall_0
    move-exception p1

    .line 110
    move-object v2, v3

    .line 111
    goto :goto_1

    .line 112
    :catch_0
    nop

    .line 113
    goto :goto_2

    .line 114
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPageName2PageInfo:Ljava/util/HashMap;

    .line 115
    .line 116
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 117
    .line 118
    .line 119
    :cond_2
    if-eqz v3, :cond_5

    .line 120
    .line 121
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :catchall_1
    move-exception p1

    .line 126
    goto :goto_1

    .line 127
    :catch_1
    nop

    .line 128
    move-object v3, v2

    .line 129
    goto :goto_2

    .line 130
    :goto_1
    if-eqz v2, :cond_3

    .line 131
    .line 132
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 133
    .line 134
    .line 135
    :cond_3
    throw p1

    .line 136
    :goto_2
    if-eqz v3, :cond_4

    .line 137
    .line 138
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 139
    .line 140
    .line 141
    :cond_4
    move-object v1, v2

    .line 142
    :cond_5
    :goto_3
    return-object v1
.end method

.method private getPlayCount(Ljava/lang/String;Ljava/lang/String;)I
    .locals 10

    .line 1
    const-string v0, "play_count"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    const/4 v3, 0x1

    .line 9
    new-array v4, v3, [Ljava/lang/String;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    aput-object v0, v4, v3

    .line 13
    .line 14
    const-string v5, "display_name = ?"

    .line 15
    .line 16
    filled-new-array {p2}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    move-object v3, p1

    .line 24
    invoke-virtual/range {v2 .. v9}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-interface {v1, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 41
    .line 42
    .line 43
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    const/4 p1, -0x1

    .line 48
    :goto_0
    if-eqz v1, :cond_1

    .line 49
    .line 50
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 51
    .line 52
    .line 53
    :cond_1
    return p1

    .line 54
    :goto_1
    if-eqz v1, :cond_2

    .line 55
    .line 56
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 57
    .line 58
    .line 59
    :cond_2
    throw p1
.end method

.method private getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;
    .locals 5

    .line 1
    const-string v0, "tb_playlistnamemap"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-object v1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPlaylistName2TableName:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_1
    :try_start_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-string v3, "SELECT * from tb_playlistnamemap where playlist_name=?"

    .line 27
    .line 28
    filled-new-array {p1}, [Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v2, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 33
    .line 34
    .line 35
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 36
    :try_start_1
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-lez v3, :cond_2

    .line 41
    .line 42
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    const-string v0, "tb_name"

    .line 49
    .line 50
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v3, "tb_name_page"

    .line 59
    .line 60
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    new-instance v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 73
    .line 74
    invoke-direct {v4, p0, v0, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPlaylistName2TableName:Ljava/util/HashMap;

    .line 78
    .line 79
    invoke-virtual {v0, p1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    .line 81
    .line 82
    move-object v1, v4

    .line 83
    goto :goto_0

    .line 84
    :catchall_0
    move-exception p1

    .line 85
    move-object v1, v2

    .line 86
    goto :goto_1

    .line 87
    :catch_0
    nop

    .line 88
    goto :goto_2

    .line 89
    :cond_2
    move-object v1, v0

    .line 90
    :cond_3
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :catchall_1
    move-exception p1

    .line 95
    goto :goto_1

    .line 96
    :catch_1
    nop

    .line 97
    move-object v2, v1

    .line 98
    goto :goto_2

    .line 99
    :goto_1
    if-eqz v1, :cond_4

    .line 100
    .line 101
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 102
    .line 103
    .line 104
    :cond_4
    throw p1

    .line 105
    :goto_2
    if-eqz v2, :cond_5

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_5
    :goto_3
    return-object v1
.end method

.method private isTableExist(Ljava/lang/String;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 5
    .line 6
    const-string v1, "isTableExist, table is null"

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mTableExistMap:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/Boolean;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_2

    .line 27
    .line 28
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mTableExistMap:Ljava/util/HashMap;

    .line 35
    .line 36
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :cond_2
    const/4 p1, 0x1

    .line 42
    return p1

    .line 43
    :cond_3
    return v0
.end method

.method private move(Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)Z
    .locals 28
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "II",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;)Z"
        }
    .end annotation

    move/from16 v0, p2

    move/from16 v1, p3

    move-object/from16 v2, p4

    move-object/from16 v5, p5

    const/4 v3, 0x1

    if-ne v0, v1, :cond_0

    return v3

    :cond_0
    if-eqz v5, :cond_17

    .line 6
    div-int/lit8 v4, v0, 0x64

    div-int/lit8 v13, v1, 0x64

    const/16 v14, 0x64

    .line 7
    rem-int/2addr v0, v14

    rem-int/2addr v1, v14

    .line 8
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    move-result v6

    if-ge v4, v6, :cond_17

    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    move-result v6

    if-ge v13, v6, :cond_17

    .line 9
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v15, v6

    check-cast v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 10
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v12, v6

    check-cast v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 11
    iget v6, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/2addr v0, v6

    .line 12
    iget v6, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/2addr v1, v6

    .line 13
    iget v6, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    if-gt v0, v6, :cond_17

    iget v6, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    if-gt v1, v6, :cond_17

    .line 14
    new-instance v23, Ljava/util/ArrayList;

    invoke-direct/range {v23 .. v23}, Ljava/util/ArrayList;-><init>()V

    .line 15
    new-instance v24, Ljava/util/ArrayList;

    invoke-direct/range {v24 .. v24}, Ljava/util/ArrayList;-><init>()V

    .line 16
    new-instance v25, Ljava/util/ArrayList;

    invoke-direct/range {v25 .. v25}, Ljava/util/ArrayList;-><init>()V

    .line 17
    new-instance v26, Ljava/util/ArrayList;

    invoke-direct/range {v26 .. v26}, Ljava/util/ArrayList;-><init>()V

    const/4 v11, -0x1

    const/16 v16, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v4

    move v9, v0

    move-object/from16 v10, v24

    move-object/from16 v27, v12

    move/from16 v12, v16

    .line 18
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    if-ne v4, v13, :cond_9

    sub-int v6, v0, v1

    .line 19
    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    move-result v6

    mul-int/lit8 v6, v6, 0x2

    if-le v1, v0, :cond_4

    if-gt v6, v14, :cond_1

    add-int/2addr v0, v3

    :goto_0
    if-gt v0, v1, :cond_8

    add-int/lit8 v12, v0, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v4

    move v9, v0

    move-object/from16 v10, v24

    move v11, v13

    .line 20
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    sub-int/2addr v0, v3

    .line 21
    :goto_1
    iget v6, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    if-lt v0, v6, :cond_2

    add-int/lit8 v12, v0, 0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v4

    move v9, v0

    move-object/from16 v10, v24

    move v11, v13

    .line 22
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    .line 23
    :cond_2
    iget v0, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    :goto_2
    if-le v0, v1, :cond_3

    add-int/lit8 v12, v0, 0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v4

    move v9, v0

    move-object/from16 v10, v24

    move v11, v13

    .line 24
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_2

    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 25
    iget v0, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v10, v0, 0x1

    iget v0, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v11, v0, 0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v25

    move-object/from16 v8, v26

    move v9, v4

    invoke-direct/range {v6 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    goto/16 :goto_6

    :cond_4
    if-gt v6, v14, :cond_5

    sub-int/2addr v0, v3

    :goto_3
    if-lt v0, v1, :cond_8

    add-int/lit8 v12, v0, 0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v4

    move v9, v0

    move-object/from16 v10, v24

    move v11, v13

    .line 26
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_3

    .line 27
    :cond_5
    iget v6, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    move v14, v6

    :goto_4
    if-ge v14, v1, :cond_6

    add-int/lit8 v12, v14, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v4

    move v9, v14

    move-object/from16 v10, v24

    move v11, v13

    .line 28
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v14, v14, 0x1

    goto :goto_4

    :cond_6
    add-int/2addr v0, v3

    .line 29
    :goto_5
    iget v6, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    if-gt v0, v6, :cond_7

    add-int/lit8 v12, v0, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v4

    move v9, v0

    move-object/from16 v10, v24

    move v11, v13

    .line 30
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    :cond_7
    add-int/lit8 v1, v1, -0x1

    .line 31
    iget v0, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v10, v0, -0x1

    add-int/lit8 v11, v6, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v25

    move-object/from16 v8, v26

    move v9, v4

    invoke-direct/range {v6 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    :cond_8
    :goto_6
    move v12, v1

    goto/16 :goto_13

    :cond_9
    if-ge v4, v13, :cond_10

    .line 32
    iget v6, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    sub-int v6, v0, v6

    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    move-result v6

    mul-int/lit8 v6, v6, 0x2

    if-gt v6, v14, :cond_b

    sub-int/2addr v0, v3

    .line 33
    :goto_7
    iget v6, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    if-lt v0, v6, :cond_a

    add-int/lit8 v12, v0, 0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v4

    move v9, v0

    move-object/from16 v10, v24

    move v11, v4

    .line 34
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_7

    :cond_a
    add-int/lit8 v8, v4, 0x1

    .line 35
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v9, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 36
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v12, v0, 0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move-object/from16 v10, v24

    move v11, v4

    .line 37
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    .line 38
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v10, v0, 0x1

    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v11, v0, 0x1

    move-object/from16 v7, v25

    move-object/from16 v8, v26

    move v9, v4

    .line 39
    invoke-direct/range {v6 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    goto :goto_9

    :cond_b
    add-int/2addr v0, v3

    .line 40
    :goto_8
    iget v6, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    if-gt v0, v6, :cond_c

    add-int/lit8 v12, v0, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v4

    move v9, v0

    move-object/from16 v10, v24

    move v11, v4

    .line 41
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_8

    :cond_c
    add-int/lit8 v8, v4, 0x1

    .line 42
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v9, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 43
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v12, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move-object/from16 v10, v24

    move v11, v4

    .line 44
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    :goto_9
    add-int/lit8 v4, v4, 0x2

    :goto_a
    if-gt v4, v13, :cond_d

    .line 45
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v9, v4, -0x1

    .line 46
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v6, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v22, v6, 0x1

    move-object/from16 v16, p0

    move-object/from16 v17, v23

    move/from16 v18, v4

    move/from16 v19, v0

    move-object/from16 v20, v24

    move/from16 v21, v9

    .line 47
    invoke-direct/range {v16 .. v22}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    .line 48
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v10, v0, 0x1

    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v11, v0, 0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v25

    move-object/from16 v8, v26

    .line 49
    invoke-direct/range {v6 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_a

    :cond_d
    move-object/from16 v0, v27

    .line 50
    iget v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    sub-int v4, v1, v4

    add-int/2addr v4, v3

    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    move-result v4

    mul-int/lit8 v4, v4, 0x2

    if-gt v4, v14, :cond_e

    .line 51
    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/2addr v0, v3

    :goto_b
    if-gt v0, v1, :cond_8

    add-int/lit8 v12, v0, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v13

    move v9, v0

    move-object/from16 v10, v24

    move v11, v13

    .line 52
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_b

    .line 53
    :cond_e
    iget v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    :goto_c
    if-le v4, v1, :cond_f

    add-int/lit8 v12, v4, 0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v13

    move v9, v4

    move-object/from16 v10, v24

    move v11, v13

    .line 54
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v4, v4, -0x1

    goto :goto_c

    :cond_f
    add-int/lit8 v1, v1, 0x1

    .line 55
    iget v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v10, v4, 0x1

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v11, v0, 0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v25

    move-object/from16 v8, v26

    move v9, v13

    invoke-direct/range {v6 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    goto/16 :goto_6

    :cond_10
    move-object/from16 v12, v27

    .line 56
    iget v6, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    sub-int v6, v0, v6

    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    move-result v6

    mul-int/lit8 v6, v6, 0x2

    if-gt v6, v14, :cond_12

    sub-int/2addr v0, v3

    .line 57
    :goto_d
    iget v6, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    if-lt v0, v6, :cond_11

    add-int/lit8 v16, v0, 0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v4

    move v9, v0

    move-object/from16 v10, v24

    move v11, v4

    move-object v14, v12

    move/from16 v12, v16

    .line 58
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, -0x1

    move-object v12, v14

    const/16 v14, 0x64

    goto :goto_d

    :cond_11
    move-object v14, v12

    add-int/lit8 v8, v4, -0x1

    .line 59
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v9, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 60
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v12, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move-object/from16 v10, v24

    move v11, v4

    .line 61
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    goto :goto_f

    :cond_12
    move-object v14, v12

    add-int/2addr v0, v3

    .line 62
    :goto_e
    iget v6, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    if-gt v0, v6, :cond_13

    add-int/lit8 v12, v0, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v4

    move v9, v0

    move-object/from16 v10, v24

    move v11, v4

    .line 63
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_e

    :cond_13
    add-int/lit8 v8, v4, -0x1

    .line 64
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v9, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 65
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v12, v0, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move-object/from16 v10, v24

    move v11, v4

    .line 66
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    .line 67
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v10, v0, -0x1

    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v11, v0, -0x1

    move-object/from16 v7, v25

    move-object/from16 v8, v26

    move v9, v4

    .line 68
    invoke-direct/range {v6 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    :goto_f
    add-int/lit8 v4, v4, -0x2

    :goto_10
    if-lt v4, v13, :cond_14

    .line 69
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v9, v4, 0x1

    .line 70
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v6, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v22, v6, -0x1

    move-object/from16 v16, p0

    move-object/from16 v17, v23

    move/from16 v18, v4

    move/from16 v19, v0

    move-object/from16 v20, v24

    move/from16 v21, v9

    .line 71
    invoke-direct/range {v16 .. v22}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    .line 72
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v10, v0, -0x1

    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v11, v0, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v25

    move-object/from16 v8, v26

    .line 73
    invoke-direct/range {v6 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    add-int/lit8 v4, v4, -0x1

    goto :goto_10

    .line 74
    :cond_14
    iget v0, v14, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    sub-int v0, v1, v0

    add-int/2addr v0, v3

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    mul-int/lit8 v0, v0, 0x2

    const/16 v4, 0x64

    if-gt v0, v4, :cond_16

    .line 75
    iget v0, v14, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    :goto_11
    if-ge v0, v1, :cond_15

    add-int/lit8 v12, v0, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v13

    move v9, v0

    move-object/from16 v10, v24

    move v11, v13

    .line 76
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_11

    :cond_15
    add-int/lit8 v1, v1, -0x1

    .line 77
    iget v0, v14, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v10, v0, -0x1

    iget v0, v14, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v11, v0, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v25

    move-object/from16 v8, v26

    move v9, v13

    invoke-direct/range {v6 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    goto/16 :goto_6

    .line 78
    :cond_16
    iget v0, v14, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    sub-int/2addr v0, v3

    :goto_12
    if-lt v0, v1, :cond_8

    add-int/lit8 v12, v0, 0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move v8, v13

    move v9, v0

    move-object/from16 v10, v24

    move v11, v13

    .line 79
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_12

    :goto_13
    const/4 v8, -0x1

    const/4 v9, -0x1

    move-object/from16 v6, p0

    move-object/from16 v7, v23

    move-object/from16 v10, v24

    move v11, v13

    .line 80
    invoke-direct/range {v6 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    .line 81
    iget-object v1, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    iget-object v4, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    move-object/from16 v0, p0

    move-object/from16 v2, v23

    move-object/from16 v3, v24

    move-object/from16 v5, p5

    move-object/from16 v6, v25

    move-object/from16 v7, v26

    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->updateTablesValues(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z

    move-result v0

    goto :goto_14

    :cond_17
    const/4 v0, 0x0

    :goto_14
    return v0
.end method

.method private position(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/lang/String;Ljava/util/List;)J
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;)J"
        }
    .end annotation

    .line 6
    const-string v0, "index_value"

    const-string v1, "page"

    const-wide/16 v2, -0x1

    const/4 v4, 0x0

    .line 7
    :try_start_0
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "SELECT * from "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " where "

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "uuid"

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "=\""

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\" order by "

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ","

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 8
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object p2

    invoke-virtual {p2, p1, v4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v4

    .line 9
    invoke-interface {v4}, Landroid/database/Cursor;->getCount()I

    move-result p1

    if-lez p1, :cond_0

    invoke-interface {v4}, Landroid/database/Cursor;->moveToFirst()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 10
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result p1

    invoke-interface {v4, p1}, Landroid/database/Cursor;->getInt(I)I

    move-result p1

    .line 11
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result p2

    invoke-interface {v4, p2}, Landroid/database/Cursor;->getInt(I)I

    move-result p2

    .line 12
    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_0

    .line 13
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    mul-int/lit8 p1, p1, 0x64

    add-int/2addr p1, p2

    .line 14
    iget p2, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sub-int/2addr p1, p2

    int-to-long v2, p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    goto :goto_2

    .line 16
    :goto_1
    :try_start_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v4, :cond_1

    goto :goto_0

    :cond_1
    :goto_2
    return-wide v2

    :goto_3
    if-eqz v4, :cond_2

    .line 17
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 18
    :cond_2
    throw p1
.end method

.method private saveItem(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)Z
    .locals 40
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;)Z"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    .line 10
    const-string v5, "last_played"

    const/4 v6, 0x0

    if-eqz v4, :cond_15

    .line 11
    const-string v0, "PersistenceManager"

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    if-nez v0, :cond_0

    .line 12
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    const-string v2, "wtf?! pm is null"

    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return v6

    .line 13
    :cond_0
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    move-result v7

    invoke-virtual {v0, v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findItemPersistenceBySupportType(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;

    move-result-object v7

    if-nez v7, :cond_1

    .line 14
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "wtf?! no ItemExtraPersistence for type "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return v6

    .line 15
    :cond_1
    :try_start_0
    iget-object v0, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    move-object/from16 v9, p2

    invoke-interface {v7, v0, v9}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;->save(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Ljava/lang/String;

    move-result-object v10
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_e

    if-nez v10, :cond_2

    .line 16
    :try_start_1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "can not save extra for item "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return v6

    :catch_0
    nop

    move-object v3, v1

    move-object v5, v7

    move-object v8, v10

    goto/16 :goto_16

    .line 17
    :cond_2
    :try_start_2
    const-string v0, "|.StatisticsPlayList.|"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_d

    const-string v11, "IsMmqEncoding"

    const-string v12, "alia_name"

    const-string v13, "extra_id"

    const-string v14, "extra_type"

    const-string v15, "uuid"

    const-string v8, "seq"

    const-string v6, "quality"

    const-string v9, "type"

    move-object/from16 v17, v11

    const-string v11, "sample_size"

    move-object/from16 v18, v12

    const-string v12, "album"

    move-object/from16 v19, v10

    const-string v10, "artist"

    move-object/from16 v20, v13

    const-string v13, "index_value"

    move-object/from16 v21, v14

    const-string v14, "display_name"

    const-wide/16 v23, -0x1

    move-object/from16 v25, v7

    const-string v7, "page"

    const v26, 0x186a0

    move-object/from16 v27, v15

    const/4 v15, 0x1

    if-eqz v0, :cond_f

    .line 18
    :try_start_3
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_3

    move-object/from16 v29, v8

    const/4 v4, 0x1

    const v8, 0x186a0

    const/4 v15, 0x0

    :goto_0
    const v22, 0x186a0

    goto :goto_1

    .line 19
    :cond_3
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    move-result v0

    sub-int/2addr v0, v15

    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 20
    iget v15, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    .line 21
    iget v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 22
    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    sub-int v29, v0, v4

    move/from16 v30, v4

    const/16 v28, 0x1

    add-int/lit8 v4, v29, 0x1

    move-object/from16 v29, v8

    const/16 v8, 0x64

    if-lt v4, v8, :cond_4

    add-int/lit8 v0, v15, 0x1

    move v15, v0

    const/4 v4, 0x1

    const v8, 0x186a0

    goto :goto_0

    :cond_4
    add-int/lit8 v26, v0, 0x1

    move/from16 v8, v26

    move/from16 v22, v30

    const/4 v4, 0x0

    .line 23
    :goto_1
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    move/from16 v26, v4

    iget-object v4, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-direct {v1, v0, v4, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->checkColumnExists(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_7

    if-nez v0, :cond_5

    .line 24
    :try_start_4
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v30, v6

    const-string v6, "ALTER TABLE "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " ADD COLUMN last_played INTEGER"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_2

    :catch_1
    nop

    move-object v3, v1

    move-object/from16 v8, v19

    move-object/from16 v5, v25

    goto/16 :goto_16

    :cond_5
    move-object/from16 v30, v6

    .line 25
    :goto_2
    :try_start_5
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v31

    iget-object v0, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    const/4 v4, 0x1

    new-array v6, v4, [Ljava/lang/String;

    const/16 v16, 0x0

    aput-object v14, v6, v16

    const-string v34, "display_name=?"
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    move-object/from16 v39, v9

    :try_start_6
    new-array v9, v4, [Ljava/lang/String;

    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v4

    aput-object v4, v9, v16

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v36, 0x0

    move-object/from16 v32, v0

    move-object/from16 v33, v6

    move-object/from16 v35, v9

    invoke-virtual/range {v31 .. v38}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v4
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    if-eqz v4, :cond_6

    .line 26
    :try_start_7
    invoke-interface {v4}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    if-eqz v0, :cond_6

    const/4 v0, 0x1

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object v8, v4

    move-object/from16 v6, v19

    move-object/from16 v5, v25

    goto/16 :goto_d

    :catch_2
    move-exception v0

    goto :goto_5

    :cond_6
    const/4 v0, 0x0

    :goto_3
    if-eqz v4, :cond_8

    .line 27
    :try_start_8
    invoke-interface {v4}, Landroid/database/Cursor;->close()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1

    goto :goto_6

    :catchall_1
    move-exception v0

    move-object/from16 v6, v19

    move-object/from16 v5, v25

    const/4 v8, 0x0

    goto/16 :goto_d

    :catch_3
    move-exception v0

    :goto_4
    const/4 v4, 0x0

    goto :goto_5

    :catch_4
    move-exception v0

    move-object/from16 v39, v9

    goto :goto_4

    .line 28
    :goto_5
    :try_start_9
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    if-eqz v4, :cond_7

    .line 29
    :try_start_a
    invoke-interface {v4}, Landroid/database/Cursor;->close()V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_1

    :cond_7
    const/4 v0, 0x0

    .line 30
    :cond_8
    :goto_6
    :try_start_b
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v31
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_7

    .line 31
    const-string v4, "play_count"

    if-eqz v0, :cond_9

    .line 32
    :try_start_c
    iget-object v0, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v1, v0, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPlayCount(Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    .line 33
    new-instance v6, Landroid/content/ContentValues;

    invoke-direct {v6}, Landroid/content/ContentValues;-><init>()V

    const/4 v7, 0x1

    add-int/2addr v0, v7

    .line 34
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v6, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 35
    invoke-static/range {v31 .. v32}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v6, v5, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 36
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    iget-object v3, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    const-string v4, "display_name=?"

    const/4 v5, 0x1

    new-array v7, v5, [Ljava/lang/String;

    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x0

    aput-object v5, v7, v8

    invoke-virtual {v0, v3, v6, v4, v7}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    move-result v0

    if-gtz v0, :cond_c

    .line 37
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "updatePlaylistCount pl="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", count="

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x17

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " failed."

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1

    goto/16 :goto_a

    .line 38
    :cond_9
    :try_start_d
    new-instance v0, Landroid/content/ContentValues;

    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 39
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 40
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v13, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 41
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v14, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v10, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v12, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v11, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 45
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    move-object/from16 v9, v39

    invoke-virtual {v0, v9, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 46
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->quality()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    move-object/from16 v9, v30

    invoke-virtual {v0, v9, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 47
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->seq()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    move-object/from16 v9, v29

    invoke-virtual {v0, v9, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 48
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object v6

    move-object/from16 v9, v27

    invoke-virtual {v0, v9, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    invoke-interface/range {v25 .. v25}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;->type()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    move-object/from16 v9, v21

    invoke-virtual {v0, v9, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_7

    move-object/from16 v6, v19

    move-object/from16 v9, v20

    .line 50
    :try_start_e
    invoke-virtual {v0, v9, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->aliaName()Ljava/lang/String;

    move-result-object v9

    move-object/from16 v10, v18

    invoke-virtual {v0, v10, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    move-object/from16 v10, v17

    invoke-virtual {v0, v10, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 53
    const-string v9, "AlbumArtist"

    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->albumArtist()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v0, v9, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->playCount()I

    move-result v9

    const/4 v10, 0x1

    add-int/2addr v9, v10

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v0, v4, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 55
    invoke-static/range {v31 .. v32}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v0, v5, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_6

    .line 56
    :try_start_f
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v4

    iget-object v5, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    const/4 v9, 0x0

    invoke-virtual {v4, v5, v9, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    move-result-wide v4
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    goto :goto_7

    :catchall_2
    move-exception v0

    .line 57
    :try_start_10
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_6

    move-wide/from16 v4, v23

    :goto_7
    cmp-long v0, v4, v23

    if-nez v0, :cond_a

    move-object/from16 v5, v25

    .line 58
    :try_start_11
    invoke-interface {v5, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;->delete(Ljava/lang/String;)V

    const/4 v2, 0x0

    return v2

    :catch_5
    :goto_8
    nop

    move-object v3, v1

    move-object v8, v6

    goto/16 :goto_16

    :cond_a
    move-object/from16 v5, v25

    .line 59
    new-instance v0, Landroid/content/ContentValues;

    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 60
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v0, v7, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 61
    const-string v4, "start_index"

    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v0, v4, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 62
    const-string v4, "end_index"

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v0, v4, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    if-eqz v26, :cond_b

    .line 63
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v4

    iget-object v3, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    const/4 v7, 0x0

    invoke-virtual {v4, v3, v7, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 64
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    move/from16 v3, v22

    invoke-direct {v0, v1, v15, v3, v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;III)V

    move-object/from16 v4, p4

    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_b
    move-object/from16 v4, p4

    .line 65
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v7

    iget-object v3, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "page="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    invoke-virtual {v7, v3, v0, v8, v9}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 66
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    move-result v0

    const/4 v3, 0x1

    sub-int/2addr v0, v3

    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/2addr v4, v3

    iput v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 67
    :goto_9
    iget-boolean v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isInPatchMode:Z

    if-nez v0, :cond_c

    .line 68
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->updatePlaylistCount(Ljava/lang/String;)V

    :cond_c
    :goto_a
    move-object v3, v1

    :cond_d
    :goto_b
    const/4 v1, 0x1

    goto/16 :goto_15

    :catch_6
    :goto_c
    move-object/from16 v5, v25

    goto :goto_8

    :catch_7
    move-object/from16 v6, v19

    goto :goto_c

    :catchall_3
    move-exception v0

    move-object/from16 v6, v19

    move-object/from16 v5, v25

    move-object v8, v4

    :goto_d
    if-eqz v8, :cond_e

    .line 69
    invoke-interface {v8}, Landroid/database/Cursor;->close()V

    .line 70
    :cond_e
    throw v0
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_5

    :cond_f
    move-object v15, v6

    move-object/from16 v6, v19

    move-object/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v5, v25

    move-object/from16 v3, v27

    .line 71
    :try_start_12
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_10

    move-object/from16 v20, v2

    move-object/from16 v19, v6

    const v2, 0x186a0

    const/4 v4, 0x0

    :goto_e
    const v6, 0x186a0

    const/16 v21, 0x1

    goto :goto_f

    .line 72
    :cond_10
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    move-result v0

    const/16 v19, 0x1

    add-int/lit8 v0, v0, -0x1

    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 73
    iget v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    move-object/from16 v20, v2

    .line 74
    iget v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 75
    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_c

    sub-int v19, v0, v2

    move/from16 v21, v2

    const/16 v28, 0x1

    add-int/lit8 v2, v19, 0x1

    move-object/from16 v19, v6

    const/16 v6, 0x64

    if-lt v2, v6, :cond_11

    add-int/lit8 v0, v4, 0x1

    move v4, v0

    const v2, 0x186a0

    goto :goto_e

    :cond_11
    add-int/lit8 v26, v0, 0x1

    move/from16 v6, v21

    move/from16 v2, v26

    const/16 v21, 0x0

    .line 76
    :goto_f
    :try_start_13
    new-instance v0, Landroid/content/ContentValues;

    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    move/from16 v22, v6

    .line 77
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 78
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v13, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 79
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v14, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v10, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v12, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v11, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 83
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v9, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 84
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->quality()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v15, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 85
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->seq()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v8, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 86
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v3, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    invoke-interface {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;->type()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_b

    move-object/from16 v1, v19

    move-object/from16 v3, v20

    .line 88
    :try_start_14
    invoke-virtual {v0, v3, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->aliaName()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v6, v18

    invoke-virtual {v0, v6, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    move-object/from16 v6, v17

    invoke-virtual {v0, v6, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 91
    const-string v3, "AlbumArtist"

    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->albumArtist()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v3, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_a

    .line 92
    :try_start_15
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v3
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_5

    move-object/from16 v6, p3

    :try_start_16
    iget-object v8, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    const/4 v9, 0x0

    invoke-virtual {v3, v8, v9, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    move-result-wide v10
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_4

    goto :goto_11

    :catchall_4
    move-exception v0

    goto :goto_10

    :catchall_5
    move-exception v0

    move-object/from16 v6, p3

    .line 93
    :goto_10
    :try_start_17
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_a

    move-wide/from16 v10, v23

    :goto_11
    cmp-long v0, v10, v23

    if-nez v0, :cond_12

    .line 94
    :try_start_18
    invoke-interface {v5, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;->delete(Ljava/lang/String;)V
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_8

    const/4 v1, 0x0

    return v1

    :catch_8
    nop

    move-object/from16 v3, p0

    :goto_12
    move-object v8, v1

    goto/16 :goto_16

    .line 95
    :cond_12
    :try_start_19
    new-instance v0, Landroid/content/ContentValues;

    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 96
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v7, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 97
    const-string v3, "start_index"

    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v0, v3, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 98
    const-string v3, "end_index"

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v0, v3, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    if-eqz v21, :cond_13

    .line 99
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v3

    iget-object v6, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    const/4 v7, 0x0

    invoke-virtual {v3, v6, v7, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 100
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_a

    move-object/from16 v3, p0

    move/from16 v6, v22

    :try_start_1a
    invoke-direct {v0, v3, v4, v6, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;III)V

    move-object/from16 v2, p4

    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_14

    :catch_9
    :goto_13
    nop

    goto :goto_12

    :catch_a
    move-object/from16 v3, p0

    goto :goto_13

    :cond_13
    move-object/from16 v3, p0

    move-object/from16 v2, p4

    .line 101
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v7

    iget-object v6, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "page="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const/4 v8, 0x0

    invoke-virtual {v7, v6, v0, v4, v8}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 102
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    move-result v0

    const/4 v4, 0x1

    sub-int/2addr v0, v4

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/2addr v2, v4

    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 103
    :goto_14
    iget-boolean v0, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isInPatchMode:Z

    if-nez v0, :cond_d

    .line 104
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->updatePlaylistCount(Ljava/lang/String;)V
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_9

    goto/16 :goto_b

    :goto_15
    return v1

    :catch_b
    move-object/from16 v3, p0

    move-object/from16 v1, v19

    goto :goto_13

    :catch_c
    move-object/from16 v3, p0

    move-object v1, v6

    goto :goto_13

    :catch_d
    move-object v3, v1

    move-object v5, v7

    move-object v1, v10

    goto :goto_13

    :catch_e
    move-object v3, v1

    move-object v5, v7

    const/4 v8, 0x0

    nop

    :goto_16
    if-eqz v8, :cond_14

    .line 105
    invoke-interface {v5, v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;->delete(Ljava/lang/String;)V

    :cond_14
    const/4 v1, 0x0

    return v1

    :cond_15
    move-object v3, v1

    const/4 v1, 0x0

    return v1
.end method

.method private saveItems(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;)I"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_3

    .line 3
    .line 4
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge v0, v2, :cond_2

    .line 17
    .line 18
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 23
    .line 24
    invoke-direct {p0, p1, v2, p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->saveItem(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    return v1

    .line 36
    :cond_3
    :goto_1
    return v0
.end method

.method private updateAllPlaylistCount()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-string v2, "SELECT playlist_name from tb_playlistnamemap"

    .line 7
    .line 8
    invoke-virtual {v1, v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-lez v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    :cond_0
    const-string v1, "playlist_name"

    .line 25
    .line 26
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->updatePlaylistCount(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 38
    .line 39
    .line 40
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    if-nez v1, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v1

    .line 45
    goto :goto_3

    .line 46
    :catch_0
    move-exception v1

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :goto_1
    :try_start_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    :goto_2
    return-void

    .line 59
    :goto_3
    if-eqz v0, :cond_3

    .line 60
    .line 61
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 62
    .line 63
    .line 64
    :cond_3
    throw v1
.end method

.method private updatePlaylistCount(Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getSizeFromDB(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Landroid/content/ContentValues;

    .line 6
    .line 7
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "item_counts"

    .line 15
    .line 16
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 17
    .line 18
    .line 19
    filled-new-array {p1}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-string v4, "tb_playlistnamemap"

    .line 28
    .line 29
    const-string v5, "playlist_name=?"

    .line 30
    .line 31
    invoke-virtual {v3, v4, v1, v5, v2}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-gtz v1, :cond_0

    .line 36
    .line 37
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 38
    .line 39
    new-instance v2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v3, "updatePlaylistCount pl="

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string p1, ", count="

    .line 53
    .line 54
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string p1, " failed."

    .line 61
    .line 62
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {v1, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mName2Size:Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    :goto_0
    return-void
.end method

.method private updateTablesValues(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;",
            ">;",
            "Ljava/util/List<",
            "Landroid/content/ContentValues;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;",
            ">;",
            "Ljava/util/List<",
            "Landroid/content/ContentValues;",
            ">;)Z"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    move-object/from16 v5, p7

    .line 12
    .line 13
    const-string v6, "Cost time : "

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v8

    .line 23
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v9

    .line 27
    if-eq v8, v9, :cond_1

    .line 28
    .line 29
    :cond_0
    const/4 v2, 0x0

    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_1
    if-eqz v4, :cond_2

    .line 33
    .line 34
    if-eqz v5, :cond_2

    .line 35
    .line 36
    invoke-interface/range {p6 .. p6}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    invoke-interface/range {p7 .. p7}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v9

    .line 44
    if-ne v8, v9, :cond_2

    .line 45
    .line 46
    invoke-interface/range {p6 .. p6}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result v9

    .line 54
    if-le v8, v9, :cond_3

    .line 55
    .line 56
    :cond_2
    const/4 v2, 0x0

    .line 57
    goto/16 :goto_5

    .line 58
    .line 59
    :cond_3
    iget-boolean v8, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isInPatchMode:Z

    .line 60
    .line 61
    if-nez v8, :cond_4

    .line 62
    .line 63
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->beginTransaction()V

    .line 64
    .line 65
    .line 66
    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 67
    .line 68
    .line 69
    move-result-wide v8

    .line 70
    const/4 v10, 0x0

    .line 71
    :goto_0
    :try_start_0
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v11
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    const/4 v12, 0x0

    .line 76
    const-string v13, "page="

    .line 77
    .line 78
    if-ge v10, v11, :cond_5

    .line 79
    .line 80
    :try_start_1
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    check-cast v11, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    .line 85
    .line 86
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v14

    .line 90
    check-cast v14, Landroid/content/ContentValues;

    .line 91
    .line 92
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 93
    .line 94
    .line 95
    move-result-object v15

    .line 96
    new-instance v7, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    iget v13, v11, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->page:I

    .line 105
    .line 106
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v13, " and "

    .line 110
    .line 111
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v13, "index_value"

    .line 115
    .line 116
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v13, "="

    .line 120
    .line 121
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    iget v11, v11, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->index:I

    .line 125
    .line 126
    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    move-object/from16 v11, p1

    .line 134
    .line 135
    invoke-virtual {v15, v11, v14, v7, v12}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    add-int/lit8 v10, v10, 0x1

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :catchall_0
    move-exception v0

    .line 142
    goto/16 :goto_4

    .line 143
    .line 144
    :catch_0
    move-exception v0

    .line 145
    goto :goto_2

    .line 146
    :cond_5
    const/4 v0, 0x0

    .line 147
    :goto_1
    invoke-interface/range {p6 .. p6}, Ljava/util/List;->size()I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    if-ge v0, v2, :cond_6

    .line 152
    .line 153
    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 158
    .line 159
    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    check-cast v7, Landroid/content/ContentValues;

    .line 164
    .line 165
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 166
    .line 167
    .line 168
    move-result-object v10

    .line 169
    new-instance v11, Ljava/lang/StringBuilder;

    .line 170
    .line 171
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    iget v14, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    .line 178
    .line 179
    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v11

    .line 186
    move-object/from16 v14, p4

    .line 187
    .line 188
    invoke-virtual {v10, v14, v7, v11, v12}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 189
    .line 190
    .line 191
    iget v7, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    .line 192
    .line 193
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    check-cast v7, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 198
    .line 199
    iget v10, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 200
    .line 201
    iput v10, v7, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 202
    .line 203
    iget v7, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    .line 204
    .line 205
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v7

    .line 209
    check-cast v7, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 210
    .line 211
    iget v2, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 212
    .line 213
    iput v2, v7, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 214
    .line 215
    add-int/lit8 v0, v0, 0x1

    .line 216
    .line 217
    goto :goto_1

    .line 218
    :cond_6
    iget-boolean v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isInPatchMode:Z

    .line 219
    .line 220
    if-nez v0, :cond_7

    .line 221
    .line 222
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->setTransactionSuccessful()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 223
    .line 224
    .line 225
    :cond_7
    iget-boolean v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isInPatchMode:Z

    .line 226
    .line 227
    if-nez v0, :cond_8

    .line 228
    .line 229
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 230
    .line 231
    .line 232
    :cond_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 233
    .line 234
    .line 235
    move-result-wide v2

    .line 236
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 237
    .line 238
    new-instance v4, Ljava/lang/StringBuilder;

    .line 239
    .line 240
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    sub-long/2addr v2, v8

    .line 247
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    const/4 v7, 0x1

    .line 258
    goto :goto_3

    .line 259
    :goto_2
    :try_start_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 260
    .line 261
    .line 262
    iget-boolean v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isInPatchMode:Z

    .line 263
    .line 264
    if-nez v0, :cond_9

    .line 265
    .line 266
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 267
    .line 268
    .line 269
    :cond_9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 270
    .line 271
    .line 272
    move-result-wide v2

    .line 273
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 274
    .line 275
    new-instance v4, Ljava/lang/StringBuilder;

    .line 276
    .line 277
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    sub-long/2addr v2, v8

    .line 284
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    const/4 v7, 0x0

    .line 295
    :goto_3
    return v7

    .line 296
    :goto_4
    iget-boolean v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isInPatchMode:Z

    .line 297
    .line 298
    if-nez v2, :cond_a

    .line 299
    .line 300
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 301
    .line 302
    .line 303
    :cond_a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 304
    .line 305
    .line 306
    move-result-wide v2

    .line 307
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 308
    .line 309
    new-instance v5, Ljava/lang/StringBuilder;

    .line 310
    .line 311
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    sub-long/2addr v2, v8

    .line 318
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    invoke-virtual {v4, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    throw v0

    .line 329
    :goto_5
    return v2
.end method


# virtual methods
.method public addPlayCount(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 12

    .line 1
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "last_played"

    .line 6
    .line 7
    invoke-direct {p0, v0, p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->checkColumnExists(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v3, "ALTER TABLE "

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v3, " ADD COLUMN last_played INTEGER"

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    new-instance v2, Landroid/content/ContentValues;

    .line 51
    .line 52
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 53
    .line 54
    .line 55
    filled-new-array {v0, p2}, [Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    const-string v3, "play_count"

    .line 60
    .line 61
    filled-new-array {v3}, [Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    filled-new-array {v0}, [Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    const/4 v10, 0x0

    .line 74
    const/4 v11, 0x0

    .line 75
    const-string v7, "display_name = ?"

    .line 76
    .line 77
    const/4 v9, 0x0

    .line 78
    move-object v5, p1

    .line 79
    invoke-virtual/range {v4 .. v11}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const/4 v4, 0x0

    .line 84
    if-eqz v0, :cond_2

    .line 85
    .line 86
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_1

    .line 91
    .line 92
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    :cond_1
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 101
    .line 102
    .line 103
    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 104
    .line 105
    .line 106
    move-result-wide v5

    .line 107
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v2, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 112
    .line 113
    .line 114
    add-int/lit8 v4, v4, 0x1

    .line 115
    .line 116
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v2, v3, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 121
    .line 122
    .line 123
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    const-string v1, "display_name = ? AND artist = ?"

    .line 128
    .line 129
    invoke-virtual {v0, p1, v2, v1, p2}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    const-string p2, "DatabasePersistenceImpl"

    .line 134
    .line 135
    if-lez p1, :cond_3

    .line 136
    .line 137
    const-string p1, "\u66f4\u65b0\u6210\u529f"

    .line 138
    .line 139
    invoke-static {p2, p1}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_3
    const-string p1, "\u66f4\u65b0\u5931\u8d25\u6216\u8005\u6ca1\u6709\u5339\u914d\u7684\u884c"

    .line 144
    .line 145
    invoke-static {p2, p1}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    :goto_0
    return-void
.end method

.method public beginTransaction()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isInPatchMode:Z

    .line 3
    .line 4
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public clear(Ljava/lang/String;)Z
    .locals 6

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 9
    .line 10
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_2

    .line 15
    .line 16
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 17
    .line 18
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    goto/16 :goto_0

    .line 25
    .line 26
    :cond_0
    const-string v2, "PersistenceManager"

    .line 27
    .line 28
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    .line 33
    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 37
    .line 38
    const-string v0, "wtf?! pm is null"

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return v1

    .line 44
    :cond_1
    const/4 v1, 0x1

    .line 45
    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findItemPersistenceByType(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 50
    .line 51
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;->deleteAll(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    new-instance v3, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v4, "DELETE FROM "

    .line 64
    .line 65
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    new-instance v3, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-virtual {v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    new-instance v3, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v4, "UPDATE sqlite_sequence SET seq = 0 WHERE name = \'"

    .line 114
    .line 115
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v5, "\'"

    .line 124
    .line 125
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    new-instance v3, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    invoke-virtual {v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPageName2PageInfo:Ljava/util/HashMap;

    .line 163
    .line 164
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 165
    .line 166
    const/4 v3, 0x0

    .line 167
    invoke-virtual {v2, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->updatePlaylistCount(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    :cond_2
    :goto_0
    return v1
.end method

.method public clearMostPlayedSongByName(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "|.StatisticsPlayList.|"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "UPDATE "

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v0, " SET play_count = 0 WHERE display_name = ?"

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v2, "deleteMostPlayedSongByName display_name:"

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, " ;artist:"

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    const-string v1, "lwp"

    .line 57
    .line 58
    invoke-static {v1, p2}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    const/4 v1, 0x1

    .line 66
    new-array v1, v1, [Ljava/lang/Object;

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    aput-object p1, v1, v2

    .line 70
    .line 71
    invoke-virtual {p2, v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    new-instance p2, Lcom/auraudio/music/smartplayer/event/OnAudioPlayComplete;

    .line 79
    .line 80
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-direct {p2, v0}, Lcom/auraudio/music/smartplayer/event/OnAudioPlayComplete;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public createPlaylistIfNotExist(Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 16
    .line 17
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->createPlaylistTableIfNotExist(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 30
    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v2, "can not create table "

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    return p1

    .line 53
    :cond_1
    const/4 p1, 0x1

    .line 54
    return p1
.end method

.method public delete(Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 2
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 3
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    const-string v1, "PersistenceManager"

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    if-nez v1, :cond_1

    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    const-string v0, "wtf?! pm is null"

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return-void

    .line 6
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "drop table "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 7
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v4

    invoke-virtual {v4, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 9
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 10
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v2

    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    const-string v4, "tb_playlistnamemap"

    const-string v5, "tb_name=?"

    invoke-virtual {v2, v4, v5, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    const/4 v2, 0x1

    .line 11
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findItemPersistenceByType(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;

    move-result-object v1

    .line 12
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;->deleteAll(Ljava/lang/String;)V

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mName2Size:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPlaylistName2TableName:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mTableExistMap:Ljava/util/HashMap;

    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPageName2PageInfo:Ljava/util/HashMap;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    :goto_0
    return-void
.end method

.method public delete(Ljava/lang/String;I)Z
    .locals 21

    move-object/from16 v8, p0

    .line 17
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    move-result-object v7

    if-eqz v7, :cond_0

    .line 18
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-direct {v8, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, v7, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 19
    invoke-direct {v8, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    goto/16 :goto_9

    .line 20
    :cond_1
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    invoke-direct {v8, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    move-result-object v10

    .line 21
    div-int/lit8 v11, p2, 0x64

    const/16 v12, 0x64

    .line 22
    rem-int/lit8 v0, p2, 0x64

    if-eqz v10, :cond_d

    .line 23
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v1

    if-ge v11, v1, :cond_d

    .line 24
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 25
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 26
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 27
    new-instance v16, Ljava/util/ArrayList;

    invoke-direct/range {v16 .. v16}, Ljava/util/ArrayList;-><init>()V

    .line 28
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 29
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 30
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object v4, v1

    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 31
    iget v1, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/2addr v1, v0

    .line 32
    invoke-direct {v8, v6, v11, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addDeleteItemInfo(Ljava/util/List;II)V

    .line 33
    iget v2, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    iget v3, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    if-ne v2, v3, :cond_2

    .line 34
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    invoke-direct {v8, v5, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addDeletePageInfo(Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;)V

    move-object/from16 v20, v6

    move-object v6, v7

    move-object v7, v5

    goto/16 :goto_7

    :cond_2
    mul-int/lit8 v3, v0, 0x2

    if-gt v3, v12, :cond_4

    add-int/lit8 v1, v1, -0x1

    move v2, v1

    .line 35
    :goto_0
    iget v0, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    if-lt v2, v0, :cond_3

    add-int/lit8 v17, v2, 0x1

    move-object/from16 v0, p0

    move-object v1, v13

    move/from16 v18, v2

    move v2, v11

    move v9, v3

    move/from16 v3, v18

    move-object v12, v4

    move-object v4, v14

    move-object/from16 v19, v7

    move-object v7, v5

    move v5, v11

    move-object/from16 v20, v6

    move/from16 v6, v17

    .line 36
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v2, v18, -0x1

    move-object v5, v7

    move v3, v9

    move-object v4, v12

    move-object/from16 v7, v19

    move-object/from16 v6, v20

    const/16 v12, 0x64

    goto :goto_0

    :cond_3
    move v9, v3

    move-object v12, v4

    move-object/from16 v20, v6

    move-object/from16 v19, v7

    move-object v7, v5

    goto :goto_2

    :cond_4
    move v9, v3

    move-object v12, v4

    move-object/from16 v20, v6

    move-object/from16 v19, v7

    move-object v7, v5

    add-int/lit8 v1, v1, 0x1

    move v6, v1

    .line 37
    :goto_1
    iget v0, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    if-gt v6, v0, :cond_5

    add-int/lit8 v17, v6, -0x1

    move-object/from16 v0, p0

    move-object v1, v13

    move v2, v11

    move v3, v6

    move-object v4, v14

    move v5, v11

    move/from16 v18, v6

    move/from16 v6, v17

    .line 38
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    add-int/lit8 v6, v18, 0x1

    goto :goto_1

    .line 39
    :cond_5
    :goto_2
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    if-ne v11, v0, :cond_8

    const/16 v0, 0x64

    if-gt v9, v0, :cond_7

    .line 40
    iget v0, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v4, v0, 0x1

    iget v5, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    move-object/from16 v0, p0

    move-object v1, v15

    move-object/from16 v2, v16

    move v3, v11

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    :cond_6
    :goto_3
    move-object/from16 v6, v19

    goto/16 :goto_7

    .line 41
    :cond_7
    iget v4, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    iget v0, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v5, v0, -0x1

    move-object/from16 v0, p0

    move-object v1, v15

    move-object/from16 v2, v16

    move v3, v11

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    goto :goto_3

    :cond_8
    const/16 v0, 0x64

    if-gt v9, v0, :cond_9

    add-int/lit8 v2, v11, 0x1

    .line 42
    invoke-interface {v10, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 43
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v6, v0, 0x1

    move-object/from16 v0, p0

    move-object v1, v13

    move-object v4, v14

    move v5, v11

    .line 44
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    .line 45
    iget v0, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v4, v0, 0x1

    iget v0, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v5, v0, 0x1

    move-object/from16 v0, p0

    move-object v1, v15

    move-object/from16 v2, v16

    move v3, v11

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    goto :goto_4

    :cond_9
    add-int/lit8 v2, v11, 0x1

    .line 46
    invoke-interface {v10, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 47
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v6, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    move-object/from16 v0, p0

    move-object v1, v13

    move-object v4, v14

    move v5, v11

    .line 48
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    :goto_4
    add-int/lit8 v11, v11, 0x1

    move v9, v11

    .line 49
    :goto_5
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v0

    if-ge v9, v0, :cond_6

    if-eq v9, v11, :cond_a

    .line 50
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v5, v9, -0x1

    .line 51
    invoke-interface {v10, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v6, v0, 0x1

    move-object/from16 v0, p0

    move-object v1, v13

    move v2, v9

    move-object v4, v14

    .line 52
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdateItemInfo(Ljava/util/List;IILjava/util/List;II)V

    .line 53
    :cond_a
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    if-ne v9, v0, :cond_c

    .line 54
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    if-ne v0, v1, :cond_b

    .line 55
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    invoke-direct {v8, v7, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addDeletePageInfo(Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;)V

    goto :goto_6

    .line 56
    :cond_b
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v4, v0, 0x1

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v5, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    move-object/from16 v0, p0

    move-object v1, v15

    move-object/from16 v2, v16

    move v3, v9

    .line 57
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    goto :goto_6

    .line 58
    :cond_c
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v4, v0, 0x1

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v5, v0, 0x1

    move-object/from16 v0, p0

    move-object v1, v15

    move-object/from16 v2, v16

    move v3, v9

    .line 59
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addUpdatePageInfo(Ljava/util/List;Ljava/util/List;III)V

    :goto_6
    add-int/lit8 v9, v9, 0x1

    goto/16 :goto_5

    .line 60
    :goto_7
    iget-object v1, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    iget-object v3, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    move-object/from16 v0, p0

    move-object/from16 v2, v20

    move-object v4, v10

    move-object v5, v7

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->deleteTableValues(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_d

    .line 61
    iget-object v1, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    iget-object v4, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    move-object/from16 v0, p0

    move-object v2, v13

    move-object v3, v14

    move-object v5, v10

    move-object v6, v15

    move-object/from16 v7, v16

    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->updateTablesValues(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z

    move-result v9

    .line 62
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->updatePlaylistCount(Ljava/lang/String;)V

    goto :goto_8

    :cond_d
    const/4 v9, 0x0

    :goto_8
    return v9

    :goto_9
    return v0
.end method

.method public delete(Ljava/lang/String;II)Z
    .locals 2

    .line 74
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :goto_0
    if-gt p2, p3, :cond_0

    .line 75
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    .line 76
    :cond_0
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->delete(Ljava/lang/String;Ljava/util/List;)Z

    move-result p1

    return p1
.end method

.method public delete(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 5

    .line 63
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    .line 64
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 65
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_0

    goto/16 :goto_4

    :cond_0
    const/4 v2, 0x0

    .line 66
    :try_start_0
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "SELECT * from "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " where "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "uuid"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "=\'"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\'"

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 67
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    invoke-virtual {v0, p2, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 68
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    move-result p2

    if-lez p2, :cond_1

    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result p2

    if-eqz p2, :cond_1

    .line 69
    const-string p2, "page"

    invoke-interface {v2, p2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result p2

    invoke-interface {v2, p2}, Landroid/database/Cursor;->getInt(I)I

    move-result p2

    .line 70
    const-string v0, "index_value"

    invoke-interface {v2, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v0

    invoke-interface {v2, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    mul-int/lit8 p2, p2, 0x64

    add-int/2addr p2, v0

    const v0, 0x186a0

    sub-int/2addr p2, v0

    .line 71
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->delete(Ljava/lang/String;I)Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    nop

    goto :goto_3

    :cond_1
    :goto_0
    if-eqz v2, :cond_3

    .line 72
    :goto_1
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    goto :goto_4

    :goto_2
    if-eqz v2, :cond_2

    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 73
    :cond_2
    throw p1

    :goto_3
    if-eqz v2, :cond_3

    goto :goto_1

    :cond_3
    :goto_4
    return v1
.end method

.method public delete(Ljava/lang/String;Ljava/util/List;)Z
    .locals 29
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    move-object/from16 v8, p0

    .line 81
    invoke-virtual/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getSize(Ljava/lang/String;)I

    move-result v0

    .line 82
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v1

    if-ne v0, v1, :cond_0

    .line 83
    const-string v0, "###totalSize == positions.size()"

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 84
    invoke-virtual/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->clear(Ljava/lang/String;)Z

    move-result v0

    return v0

    .line 85
    :cond_0
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    move-result-object v7

    const/4 v9, 0x0

    if-nez v7, :cond_1

    .line 86
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "###tableName == null name:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v10, p1

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    return v9

    :cond_1
    move-object/from16 v10, p1

    .line 87
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_11

    iget-object v0, v7, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 88
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_b

    .line 89
    :cond_2
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    invoke-direct {v8, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    move-result-object v11

    .line 90
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "###pageInfos : "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    if-eqz v11, :cond_10

    .line 91
    new-instance v12, Landroid/util/SparseArray;

    invoke-direct {v12}, Landroid/util/SparseArray;-><init>()V

    .line 92
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 93
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v0, p2

    .line 94
    invoke-direct {v8, v11, v0, v13, v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->calculateAllDeleteItems(Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;)V

    .line 95
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v0

    invoke-direct {v8, v11, v0, v14}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->calculateAllDeletePages(Ljava/util/List;ILjava/util/List;)V

    .line 96
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 97
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 98
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 99
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 100
    invoke-direct {v8, v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->copyPageInfos(Ljava/util/List;)Ljava/util/List;

    move-result-object v3

    .line 101
    new-instance v2, Ljava/util/LinkedList;

    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    .line 102
    new-instance v1, Ljava/util/LinkedList;

    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 103
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 104
    iget v9, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    move-object/from16 p2, v4

    const/4 v4, 0x0

    .line 105
    invoke-virtual {v12, v9, v4}, Landroid/util/SparseArray;->get(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/ArrayList;

    move-object/from16 v17, v5

    .line 106
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v18, v6

    const-string v6, "###pageInfo indexs: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    if-eqz v4, :cond_e

    .line 107
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v19

    :goto_1
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_e

    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    .line 108
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object v5

    .line 109
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object v6

    .line 110
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_4

    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_4

    .line 111
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v21, v1

    move-object/from16 v1, v20

    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    .line 112
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    move/from16 v22, v9

    move-object/from16 v9, v20

    check-cast v9, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    .line 113
    iget v10, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->page:I

    move-object/from16 v20, v12

    iget v12, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    if-ne v10, v12, :cond_3

    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->index:I

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v10

    if-ne v1, v10, :cond_3

    .line 114
    iget v1, v9, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->page:I

    .line 115
    iget v4, v9, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;->index:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 116
    invoke-interface {v5}, Ljava/util/Iterator;->remove()V

    .line 117
    invoke-interface {v6}, Ljava/util/Iterator;->remove()V

    move v9, v1

    goto :goto_3

    :cond_3
    move-object/from16 v10, p1

    move-object/from16 v12, v20

    move-object/from16 v1, v21

    move/from16 v9, v22

    goto :goto_2

    :cond_4
    move-object/from16 v21, v1

    move/from16 v22, v9

    move-object/from16 v20, v12

    move/from16 v9, v22

    .line 118
    :goto_3
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    move v10, v1

    :goto_4
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    if-gt v10, v1, :cond_6

    add-int/lit8 v12, v10, -0x1

    move-object/from16 v22, v0

    move-object/from16 v0, p0

    move-object/from16 v6, v21

    move-object v1, v2

    move-object v5, v2

    move-object v2, v6

    move-object v4, v3

    move v3, v9

    move-object/from16 v21, v14

    move-object/from16 v14, p2

    move-object/from16 p2, v4

    move v4, v10

    move-object/from16 v23, v13

    move-object/from16 v13, v17

    move-object/from16 v17, v7

    move-object v7, v5

    move v5, v9

    move-object/from16 v24, v11

    move-object/from16 v11, v18

    move-object/from16 v18, v13

    move-object v13, v6

    move v6, v12

    .line 119
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->checkIsExistInUpdateItems(Ljava/util/LinkedList;Ljava/util/LinkedList;IIII)Z

    move-result v0

    if-nez v0, :cond_5

    .line 120
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    invoke-direct {v0, v8, v9, v10}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;II)V

    invoke-virtual {v7, v0}, Ljava/util/LinkedList;->offer(Ljava/lang/Object;)Z

    .line 121
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    invoke-direct {v0, v8, v9, v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;II)V

    invoke-virtual {v13, v0}, Ljava/util/LinkedList;->offer(Ljava/lang/Object;)Z

    :cond_5
    add-int/lit8 v10, v10, 0x1

    move-object/from16 v3, p2

    move-object v2, v7

    move-object/from16 p2, v14

    move-object/from16 v7, v17

    move-object/from16 v17, v18

    move-object/from16 v14, v21

    move-object/from16 v0, v22

    move-object/from16 v18, v11

    move-object/from16 v21, v13

    move-object/from16 v13, v23

    move-object/from16 v11, v24

    goto :goto_4

    :cond_6
    move-object/from16 v22, v0

    move-object/from16 v24, v11

    move-object/from16 v23, v13

    move-object/from16 v11, v18

    move-object/from16 v13, v21

    move-object/from16 v21, v14

    move-object/from16 v18, v17

    move-object/from16 v14, p2

    move-object/from16 p2, v3

    move-object/from16 v17, v7

    move-object v7, v2

    .line 122
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    if-ne v9, v0, :cond_8

    move-object/from16 v10, p2

    .line 123
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 124
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 125
    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    if-le v0, v1, :cond_7

    .line 126
    invoke-interface {v10, v9}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    :cond_7
    move-object/from16 v28, v14

    goto/16 :goto_9

    :cond_8
    move-object/from16 v10, p2

    add-int/lit8 v12, v9, 0x1

    move v6, v12

    .line 127
    :goto_5
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v0

    if-ge v6, v0, :cond_7

    .line 128
    invoke-interface {v10, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 129
    iget v4, v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v3, v6, -0x1

    if-ne v6, v12, :cond_9

    .line 130
    invoke-interface {v10, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    :goto_6
    move v2, v0

    goto :goto_7

    .line 131
    :cond_9
    invoke-interface {v10, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :goto_7
    move-object/from16 v0, p0

    move-object v1, v7

    move/from16 p2, v2

    move-object v2, v13

    move/from16 v25, v3

    move v3, v6

    move/from16 v26, v4

    move/from16 v27, v12

    move-object v12, v5

    move/from16 v5, v25

    move-object/from16 v28, v14

    move v14, v6

    move/from16 v6, p2

    .line 132
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->checkIsExistInUpdateItems(Ljava/util/LinkedList;Ljava/util/LinkedList;IIII)Z

    move-result v0

    if-nez v0, :cond_a

    .line 133
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    move/from16 v1, v26

    invoke-direct {v0, v8, v14, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;II)V

    invoke-virtual {v7, v0}, Ljava/util/LinkedList;->offer(Ljava/lang/Object;)Z

    .line 134
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;

    move/from16 v1, p2

    move/from16 v6, v25

    invoke-direct {v0, v8, v6, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$ItemInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;II)V

    invoke-virtual {v13, v0}, Ljava/util/LinkedList;->offer(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_a
    move/from16 v6, v25

    .line 135
    :goto_8
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    if-ne v14, v0, :cond_c

    if-eq v6, v9, :cond_b

    .line 136
    invoke-interface {v10, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 137
    invoke-interface {v10, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 138
    :cond_b
    iget v0, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v0, v0, 0x1

    iput v0, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 139
    iget v1, v12, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    if-le v0, v1, :cond_d

    .line 140
    invoke-interface {v10, v14}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_9

    :cond_c
    if-eq v6, v9, :cond_d

    .line 141
    invoke-interface {v10, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 142
    invoke-interface {v10, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    :cond_d
    add-int/lit8 v6, v14, 0x1

    move/from16 v12, v27

    move-object/from16 v14, v28

    goto/16 :goto_5

    :goto_9
    move-object v2, v7

    move-object v3, v10

    move-object v1, v13

    move-object/from16 v7, v17

    move-object/from16 v17, v18

    move-object/from16 v12, v20

    move-object/from16 v14, v21

    move-object/from16 v0, v22

    move-object/from16 v13, v23

    move-object/from16 p2, v28

    move-object/from16 v10, p1

    move-object/from16 v18, v11

    move-object/from16 v11, v24

    goto/16 :goto_1

    :cond_e
    move-object/from16 v28, p2

    move-object v10, v3

    move-object/from16 v24, v11

    move-object/from16 v20, v12

    move-object/from16 v23, v13

    move-object/from16 v21, v14

    move-object/from16 v11, v18

    move-object v13, v1

    move-object/from16 v18, v17

    move-object/from16 v17, v7

    move-object v7, v2

    move-object v2, v7

    move-object v3, v10

    move-object v6, v11

    move-object v1, v13

    move-object/from16 v7, v17

    move-object/from16 v5, v18

    move-object/from16 v12, v20

    move-object/from16 v14, v21

    move-object/from16 v13, v23

    move-object/from16 v11, v24

    move-object/from16 v4, v28

    const/4 v9, 0x0

    move-object/from16 v10, p1

    goto/16 :goto_0

    :cond_f
    move-object v10, v3

    move-object/from16 v28, v4

    move-object/from16 v18, v5

    move-object/from16 v17, v7

    move-object/from16 v24, v11

    move-object/from16 v23, v13

    move-object/from16 v21, v14

    move-object v13, v1

    move-object v7, v2

    move-object v11, v6

    .line 143
    invoke-direct {v8, v7, v13, v15, v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->calculateAllUpdateItems(Ljava/util/LinkedList;Ljava/util/LinkedList;Ljava/util/List;Ljava/util/List;)V

    move-object/from16 v7, v18

    move-object/from16 v6, v24

    move-object/from16 v9, v28

    .line 144
    invoke-direct {v8, v6, v10, v7, v9}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->calculateAllUpdatePages(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    move-object/from16 v10, v17

    .line 145
    iget-object v1, v10, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    iget-object v3, v10, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    move-object/from16 v0, p0

    move-object/from16 v2, v23

    move-object v4, v6

    move-object/from16 v5, v21

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->deleteTableValues(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z

    move-result v0

    .line 146
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "###deleted: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    if-eqz v0, :cond_10

    .line 147
    iget-object v1, v10, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    iget-object v4, v10, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    move-object/from16 v0, p0

    move-object v2, v15

    move-object v3, v11

    move-object v5, v6

    move-object v6, v7

    move-object v7, v9

    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->updateTablesValues(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z

    move-result v9

    .line 148
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->updatePlaylistCount(Ljava/lang/String;)V

    goto :goto_a

    :cond_10
    const/4 v9, 0x0

    :goto_a
    return v9

    .line 149
    :cond_11
    :goto_b
    const-string v0, "###isTableExist false"

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    const/4 v0, 0x0

    return v0
.end method

.method public delete(Ljava/lang/String;[I)Z
    .locals 3

    .line 77
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    .line 78
    :goto_0
    array-length v2, p2

    if-ge v1, v2, :cond_0

    .line 79
    aget v2, p2, v1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 80
    :cond_0
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->delete(Ljava/lang/String;Ljava/util/List;)Z

    move-result p1

    return p1
.end method

.method public deleteMostPlay(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "|.StatisticsPlayList.|"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->delete(Ljava/lang/String;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public deleteMostPlayedSongByName(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "|.StatisticsPlayList.|"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "DELETE FROM "

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v0, " WHERE display_name = ? AND artist = ?"

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v2, "deleteMostPlayedSongByName display_name:"

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, " ;artist:"

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v2, "lwp"

    .line 57
    .line 58
    invoke-static {v2, v1}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const/4 v2, 0x2

    .line 66
    new-array v2, v2, [Ljava/lang/Object;

    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    aput-object p1, v2, v3

    .line 70
    .line 71
    const/4 p1, 0x1

    .line 72
    aput-object p2, v2, p1

    .line 73
    .line 74
    invoke-virtual {v1, v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    new-instance p2, Lcom/auraudio/music/smartplayer/event/OnAudioPlayComplete;

    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-direct {p2, v0}, Lcom/auraudio/music/smartplayer/event/OnAudioPlayComplete;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public endTransaction()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isInPatchMode:Z

    .line 17
    .line 18
    return-void
.end method

.method public exist(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 16
    .line 17
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 27
    return p1
.end method

.method public findAudioInfoByUuid(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_4

    .line 9
    .line 10
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {v1, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_4

    .line 17
    .line 18
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 19
    .line 20
    invoke-direct {v1, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    goto/16 :goto_4

    .line 27
    .line 28
    :cond_0
    :try_start_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v4, "SELECT * from "

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, " where "

    .line 44
    .line 45
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v0, "uuid"

    .line 49
    .line 50
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v0, "=\'"

    .line 54
    .line 55
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    move-object/from16 v0, p2

    .line 59
    .line 60
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v4, "\'"

    .line 64
    .line 65
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {v4, v3, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 77
    .line 78
    .line 79
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 80
    :try_start_1
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-lez v4, :cond_2

    .line 85
    .line 86
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_2

    .line 91
    .line 92
    const-string v4, "_id"

    .line 93
    .line 94
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 99
    .line 100
    .line 101
    move-result-wide v6

    .line 102
    const-string v4, "display_name"

    .line 103
    .line 104
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    const-string v4, "artist"

    .line 113
    .line 114
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v10

    .line 122
    const-string v4, "album"

    .line 123
    .line 124
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    const-string v4, "sample_size"

    .line 133
    .line 134
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 139
    .line 140
    .line 141
    move-result v11

    .line 142
    const-string v4, "type"

    .line 143
    .line 144
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 149
    .line 150
    .line 151
    move-result v13

    .line 152
    const-string v4, "seq"

    .line 153
    .line 154
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 159
    .line 160
    .line 161
    move-result v14

    .line 162
    const-string v4, "quality"

    .line 163
    .line 164
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 169
    .line 170
    .line 171
    move-result v15

    .line 172
    const-string v4, "extra_id"

    .line 173
    .line 174
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v12

    .line 182
    const-string v4, "alia_name"

    .line 183
    .line 184
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 185
    .line 186
    .line 187
    move-result v4

    .line 188
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v17

    .line 192
    const-string v4, "play_count"

    .line 193
    .line 194
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 199
    .line 200
    .line 201
    move-result v20

    .line 202
    const-string v4, "last_played"

    .line 203
    .line 204
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 209
    .line 210
    .line 211
    move-result v21

    .line 212
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    if-eqz v4, :cond_1

    .line 217
    .line 218
    const-string v4, "IsMmqEncoding"

    .line 219
    .line 220
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 221
    .line 222
    .line 223
    move-result v4

    .line 224
    const/4 v5, -0x1

    .line 225
    if-eq v4, v5, :cond_1

    .line 226
    .line 227
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 228
    .line 229
    .line 230
    move-result v4

    .line 231
    move/from16 v18, v4

    .line 232
    .line 233
    goto :goto_0

    .line 234
    :catchall_0
    move-exception v0

    .line 235
    move-object v2, v3

    .line 236
    goto :goto_2

    .line 237
    :catch_0
    nop

    .line 238
    goto :goto_3

    .line 239
    :cond_1
    const/4 v4, 0x0

    .line 240
    const/16 v18, 0x0

    .line 241
    .line 242
    :goto_0
    const-string v4, "AlbumArtist"

    .line 243
    .line 244
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 245
    .line 246
    .line 247
    move-result v4

    .line 248
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v19

    .line 252
    new-instance v22, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 253
    .line 254
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    sget-object v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 259
    .line 260
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    move-object/from16 v4, v22

    .line 265
    .line 266
    move-object/from16 v16, p2

    .line 267
    .line 268
    invoke-direct/range {v4 .. v21}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;II)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 269
    .line 270
    .line 271
    move-object/from16 v2, v22

    .line 272
    .line 273
    :cond_2
    :goto_1
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 274
    .line 275
    .line 276
    goto :goto_4

    .line 277
    :catchall_1
    move-exception v0

    .line 278
    goto :goto_2

    .line 279
    :catch_1
    nop

    .line 280
    move-object v3, v2

    .line 281
    goto :goto_3

    .line 282
    :goto_2
    if-eqz v2, :cond_3

    .line 283
    .line 284
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 285
    .line 286
    .line 287
    :cond_3
    throw v0

    .line 288
    :goto_3
    if-eqz v3, :cond_4

    .line 289
    .line 290
    goto :goto_1

    .line 291
    :cond_4
    :goto_4
    return-object v2
.end method

.method public getSize(Ljava/lang/String;)I
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getSize(Ljava/lang/String;Z)I

    move-result p1

    return p1
.end method

.method public getSize(Ljava/lang/String;Z)I
    .locals 0

    if-eqz p2, :cond_0

    .line 2
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mName2Size:Ljava/util/HashMap;

    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Integer;

    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    .line 4
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getSizeFromDB(Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public getSizeFromDB(Ljava/lang/String;)I
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 32
    .line 33
    iget v3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 34
    .line 35
    iget v2, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 36
    .line 37
    sub-int/2addr v3, v2

    .line 38
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    add-int/2addr v1, v3

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mName2Size:Ljava/util/HashMap;

    .line 43
    .line 44
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v0, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    return v1
.end method

.method public insert(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 8

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->createPlaylistTableIfNotExist(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 15
    .line 16
    new-instance p3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v0, "can not create table "

    .line 22
    .line 23
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return v1

    .line 37
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 44
    .line 45
    const-string p2, "!!! Fxxk You !!!"

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return v1

    .line 51
    :cond_1
    move-object v6, v0

    .line 52
    iget-object v0, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    iget-object v0, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_2

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    iget-object v0, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 70
    .line 71
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-direct {p0, p1, p2, v6, v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->saveItem(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)Z

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    if-eqz p2, :cond_3

    .line 80
    .line 81
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getSize(Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    add-int/lit8 v4, p2, -0x1

    .line 86
    .line 87
    move-object v2, p0

    .line 88
    move-object v3, p1

    .line 89
    move v5, p3

    .line 90
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->move(Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)Z

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    :cond_3
    return p2

    .line 95
    :cond_4
    :goto_0
    return v1
.end method

.method public insertAll(Ljava/lang/String;Ljava/util/List;IZ)I
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;IZ)I"
        }
    .end annotation

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v8, -0x1

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->createPlaylistTableIfNotExist(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "can not create table "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return v8

    .line 41
    :cond_0
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 48
    .line 49
    const-string v1, "!!! Fxxk You !!!"

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return v8

    .line 55
    :cond_1
    move-object v9, v0

    .line 56
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_9

    .line 63
    .line 64
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_2

    .line 71
    .line 72
    goto/16 :goto_4

    .line 73
    .line 74
    :cond_2
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 75
    .line 76
    invoke-direct {v6, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    invoke-virtual/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getSize(Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    add-int/lit8 v1, p3, -0x1

    .line 85
    .line 86
    invoke-virtual {v6, v7, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->restoreIndex(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-eqz v1, :cond_3

    .line 91
    .line 92
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    :goto_0
    move-object v11, v1

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    const-string v1, ""

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->beginTransaction()V

    .line 102
    .line 103
    .line 104
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 105
    .line 106
    .line 107
    move-result-object v12

    .line 108
    const/4 v1, 0x0

    .line 109
    move/from16 v13, p3

    .line 110
    .line 111
    move v15, v0

    .line 112
    const/4 v14, 0x0

    .line 113
    :cond_4
    :goto_2
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_8

    .line 118
    .line 119
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 124
    .line 125
    invoke-direct {v6, v7, v0, v9, v10}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->saveItem(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-eqz v1, :cond_5

    .line 130
    .line 131
    add-int/lit8 v16, v15, 0x1

    .line 132
    .line 133
    move-object/from16 v0, p0

    .line 134
    .line 135
    move-object/from16 v1, p1

    .line 136
    .line 137
    move v2, v15

    .line 138
    move v3, v13

    .line 139
    move-object v4, v9

    .line 140
    move-object v5, v10

    .line 141
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->move(Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    move/from16 v15, v16

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_5
    if-nez p4, :cond_7

    .line 149
    .line 150
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-nez v2, :cond_7

    .line 159
    .line 160
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-direct {v6, v9, v0, v10}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->position(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/lang/String;Ljava/util/List;)J

    .line 165
    .line 166
    .line 167
    move-result-wide v2

    .line 168
    long-to-int v2, v2

    .line 169
    if-eq v2, v8, :cond_7

    .line 170
    .line 171
    if-ge v2, v13, :cond_6

    .line 172
    .line 173
    add-int/lit8 v13, v13, -0x1

    .line 174
    .line 175
    :cond_6
    move-object/from16 v0, p0

    .line 176
    .line 177
    move-object/from16 v1, p1

    .line 178
    .line 179
    move v3, v13

    .line 180
    move-object v4, v9

    .line 181
    move-object v5, v10

    .line 182
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->move(Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    :cond_7
    :goto_3
    if-eqz v1, :cond_4

    .line 187
    .line 188
    add-int/lit8 v14, v14, 0x1

    .line 189
    .line 190
    add-int/lit8 v13, v13, 0x1

    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_8
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->endTransaction()V

    .line 194
    .line 195
    .line 196
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->updatePlaylistCount(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    return v14

    .line 200
    :cond_9
    :goto_4
    return v8
.end method

.method public move(Ljava/lang/String;II)Z
    .locals 6

    if-ne p2, p3, :cond_0

    const/4 p1, 0x1

    return p1

    .line 1
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    move-result-object v4

    const/4 v0, 0x0

    if-nez v4, :cond_1

    return v0

    .line 2
    :cond_1
    iget-object v1, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 3
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    .line 4
    :cond_2
    iget-object v0, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    .line 5
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->move(Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)Z

    move-result p1

    return p1

    :cond_3
    :goto_0
    return v0
.end method

.method public position(Ljava/lang/String;Ljava/lang/String;)J
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 2
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    .line 5
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->position(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/lang/String;Ljava/util/List;)J

    move-result-wide p1

    return-wide p1

    :cond_1
    :goto_0
    const-wide/16 p1, -0x1

    return-wide p1
.end method

.method public queryPlayCountByDisplayName(Ljava/lang/String;)I
    .locals 2

    .line 1
    const-string v0, "|.StatisticsPlayList.|"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    :try_start_0
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPlayCount(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    if-gez p1, :cond_1

    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    return p1

    .line 25
    :catch_0
    move-exception p1

    .line 26
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    return v1
.end method

.method public rename(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 8

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 9
    .line 10
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_2

    .line 15
    .line 16
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 17
    .line 18
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getSizeFromDB(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    new-instance v3, Landroid/content/ContentValues;

    .line 30
    .line 31
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v4, "playlist_name"

    .line 35
    .line 36
    invoke-virtual {v3, v4, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 40
    .line 41
    filled-new-array {v4}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const-string v6, "tb_playlistnamemap"

    .line 50
    .line 51
    const-string v7, "tb_name=?"

    .line 52
    .line 53
    invoke-virtual {v5, v6, v3, v7, v4}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-gtz v3, :cond_1

    .line 58
    .line 59
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    .line 60
    .line 61
    new-instance v2, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v3, "rename pl="

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string p1, " to new name "

    .line 75
    .line 76
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string p1, " failed."

    .line 83
    .line 84
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    return v1

    .line 95
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mName2Size:Ljava/util/HashMap;

    .line 96
    .line 97
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {v1, p2, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mName2Size:Ljava/util/HashMap;

    .line 105
    .line 106
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mPlaylistName2TableName:Ljava/util/HashMap;

    .line 110
    .line 111
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 116
    .line 117
    invoke-virtual {v1, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->mTableExistMap:Ljava/util/HashMap;

    .line 121
    .line 122
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 123
    .line 124
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 125
    .line 126
    invoke-virtual {p1, p2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    const/4 p1, 0x1

    .line 130
    return p1

    .line 131
    :cond_2
    :goto_0
    return v1
.end method

.method public restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
    .locals 4

    .line 55
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 56
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 57
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->isTableExist(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    .line 58
    :cond_0
    :try_start_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->create(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 59
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-object v1

    .line 60
    :cond_1
    :goto_1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "restore playlist "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " error : not exist!"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return-object v1
.end method

.method public restore(Ljava/lang/String;II)Ljava/util/List;
    .locals 36
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "II)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p1

    .line 1
    const-string v1, "="

    const-string v2, ") or ("

    const-string v3, "index_value"

    const-string v4, " and "

    const-string v5, "page"

    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    move-result-object v6

    const/4 v7, 0x0

    if-nez v6, :cond_0

    .line 2
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "can\'t find table for playlist "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return-object v7

    .line 3
    :cond_0
    iget-object v8, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    move-object/from16 v9, p0

    invoke-direct {v9, v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    move-result-object v8

    .line 4
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 5
    div-int/lit8 v11, p2, 0x64

    .line 6
    rem-int/lit8 v12, p2, 0x64

    .line 7
    div-int/lit8 v13, p3, 0x64

    .line 8
    rem-int/lit8 v14, p3, 0x64

    if-eqz v8, :cond_9

    if-lt v13, v11, :cond_9

    .line 9
    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v15

    if-le v15, v13, :cond_9

    .line 10
    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v15, v15, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/2addr v12, v15

    .line 11
    invoke-interface {v8, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    iget v8, v8, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    add-int/2addr v14, v8

    .line 12
    :try_start_0
    const-string v8, "|.StatisticsPlayList.|"

    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-eqz v0, :cond_1

    .line 13
    :try_start_1
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "SELECT * FROM "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " WHERE (play_count != 0) ORDER BY play_count DESC , last_played DESC  LIMIT 100"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v7}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    move-object v1, v0

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :catch_0
    move-exception v0

    move-object v1, v7

    goto/16 :goto_7

    .line 14
    :cond_1
    :try_start_2
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v15, "SELECT * from "

    invoke-virtual {v8, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " where ("

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ">"

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "<"

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ">="

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "<="

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ") order by "

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", "

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v7}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto/16 :goto_0

    :goto_1
    if-eqz v1, :cond_6

    .line 15
    :try_start_3
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    move-result v0

    if-lez v0, :cond_6

    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 16
    const-string v0, "_id"

    invoke-interface {v1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v0

    .line 17
    const-string v2, "display_name"

    invoke-interface {v1, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v2

    .line 18
    const-string v3, "artist"

    invoke-interface {v1, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    .line 19
    const-string v4, "album"

    invoke-interface {v1, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v4

    .line 20
    const-string v5, "sample_size"

    invoke-interface {v1, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v5

    .line 21
    const-string v6, "type"

    invoke-interface {v1, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v6

    .line 22
    const-string v8, "seq"

    invoke-interface {v1, v8}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v8

    .line 23
    const-string v11, "uuid"

    invoke-interface {v1, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v11

    .line 24
    const-string v12, "quality"

    invoke-interface {v1, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v12

    .line 25
    const-string v13, "extra_id"

    invoke-interface {v1, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v13

    .line 26
    const-string v14, "alia_name"

    invoke-interface {v1, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v14

    .line 27
    const-string v15, "AlbumArtist"

    invoke-interface {v1, v15}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v15

    .line 28
    const-string v7, "play_count"

    invoke-interface {v1, v7}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v7

    .line 29
    const-string v9, "last_played"

    invoke-interface {v1, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v9

    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    move-result v16

    move-object/from16 v17, v10

    if-eqz v16, :cond_2

    .line 31
    const-string v10, "IsMmqEncoding"

    invoke-interface {v1, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v10

    goto :goto_2

    :catchall_1
    move-exception v0

    move-object v7, v1

    goto/16 :goto_8

    :catch_1
    move-exception v0

    goto/16 :goto_7

    :cond_2
    const/4 v10, -0x1

    .line 32
    :goto_2
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v20

    .line 33
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v22

    .line 34
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v24

    .line 35
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v23

    .line 36
    invoke-interface {v1, v5}, Landroid/database/Cursor;->getInt(I)I

    move-result v25

    .line 37
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getInt(I)I

    move-result v27

    .line 38
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getInt(I)I

    move-result v28

    .line 39
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v30

    .line 40
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    .line 41
    invoke-interface {v1, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v26

    .line 42
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v31

    move/from16 p2, v0

    const/4 v0, -0x1

    if-eq v10, v0, :cond_3

    .line 43
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    move/from16 v32, v0

    goto :goto_3

    :cond_3
    const/4 v0, 0x0

    const/16 v32, 0x0

    .line 44
    :goto_3
    invoke-interface {v1, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v33

    const/4 v0, -0x1

    if-ne v7, v0, :cond_4

    .line 45
    new-instance v16, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    move/from16 p3, v2

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v19

    move-object/from16 v18, v16

    invoke-direct/range {v18 .. v33}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    :goto_4
    move-object/from16 v0, v16

    move-object/from16 v2, v17

    goto :goto_5

    :cond_4
    move/from16 p3, v2

    .line 46
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v34

    .line 47
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getInt(I)I

    move-result v35

    .line 48
    new-instance v16, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v19

    move-object/from16 v18, v16

    invoke-direct/range {v18 .. v35}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;II)V

    goto :goto_4

    .line 49
    :goto_5
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-nez v0, :cond_5

    goto :goto_6

    :cond_5
    move/from16 v0, p2

    move-object/from16 v17, v2

    move/from16 v2, p3

    goto/16 :goto_2

    :cond_6
    move-object v2, v10

    :goto_6
    if-eqz v1, :cond_a

    .line 51
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    goto :goto_9

    :catchall_2
    move-exception v0

    const/4 v7, 0x0

    goto :goto_8

    :catch_2
    move-exception v0

    const/4 v1, 0x0

    .line 52
    :goto_7
    :try_start_4
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    if-eqz v1, :cond_7

    .line 53
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    :cond_7
    const/4 v7, 0x0

    goto :goto_a

    :goto_8
    if-eqz v7, :cond_8

    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 54
    :cond_8
    throw v0

    :cond_9
    move-object v2, v10

    :cond_a
    :goto_9
    move-object v7, v2

    :goto_a
    return-object v7
.end method

.method public restoreIndex(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 25

    .line 1
    const-string v0, "last_played"

    .line 2
    .line 3
    const-string v1, "play_count"

    .line 4
    .line 5
    const-string v2, "="

    .line 6
    .line 7
    invoke-direct/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const/4 v4, 0x0

    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    return-object v4

    .line 15
    :cond_0
    iget-object v5, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 16
    .line 17
    move-object/from16 v6, p0

    .line 18
    .line 19
    invoke-direct {v6, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    div-int/lit8 v7, p2, 0x64

    .line 24
    .line 25
    rem-int/lit8 v8, p2, 0x64

    .line 26
    .line 27
    if-eqz v5, :cond_5

    .line 28
    .line 29
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v9

    .line 33
    if-le v9, v7, :cond_5

    .line 34
    .line 35
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;

    .line 40
    .line 41
    iget v5, v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 42
    .line 43
    add-int/2addr v8, v5

    .line 44
    :try_start_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    new-instance v9, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v10, "SELECT * from "

    .line 54
    .line 55
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v3, " where "

    .line 64
    .line 65
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v3, "page"

    .line 69
    .line 70
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v3, " and "

    .line 80
    .line 81
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v3, "index_value"

    .line 85
    .line 86
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v5, v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 100
    .line 101
    .line 102
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 103
    if-eqz v2, :cond_3

    .line 104
    .line 105
    :try_start_1
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-lez v3, :cond_3

    .line 110
    .line 111
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    if-eqz v3, :cond_3

    .line 116
    .line 117
    const-string v3, "_id"

    .line 118
    .line 119
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 124
    .line 125
    .line 126
    move-result-wide v9

    .line 127
    const-string v3, "display_name"

    .line 128
    .line 129
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v11

    .line 137
    const-string v3, "artist"

    .line 138
    .line 139
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v13

    .line 147
    const-string v3, "album"

    .line 148
    .line 149
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v12

    .line 157
    const-string v3, "sample_size"

    .line 158
    .line 159
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 164
    .line 165
    .line 166
    move-result v14

    .line 167
    const-string v3, "type"

    .line 168
    .line 169
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 174
    .line 175
    .line 176
    move-result v16

    .line 177
    const-string v3, "seq"

    .line 178
    .line 179
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 184
    .line 185
    .line 186
    move-result v17

    .line 187
    const-string v3, "uuid"

    .line 188
    .line 189
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v19

    .line 197
    const-string v3, "quality"

    .line 198
    .line 199
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 204
    .line 205
    .line 206
    move-result v18

    .line 207
    const-string v3, "extra_id"

    .line 208
    .line 209
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v15

    .line 217
    const-string v3, "alia_name"

    .line 218
    .line 219
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v20

    .line 227
    const-string v3, "AlbumArtist"

    .line 228
    .line 229
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v22

    .line 237
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 238
    .line 239
    .line 240
    move-result v3

    .line 241
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 242
    .line 243
    .line 244
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 245
    .line 246
    .line 247
    move-result v5

    .line 248
    const/4 v7, -0x1

    .line 249
    if-eqz v5, :cond_1

    .line 250
    .line 251
    const-string v5, "IsMmqEncoding"

    .line 252
    .line 253
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    if-eq v5, v7, :cond_1

    .line 258
    .line 259
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 260
    .line 261
    .line 262
    move-result v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 263
    move/from16 v21, v5

    .line 264
    .line 265
    goto :goto_0

    .line 266
    :catchall_0
    move-exception v0

    .line 267
    move-object v4, v2

    .line 268
    goto :goto_4

    .line 269
    :catch_0
    nop

    .line 270
    goto :goto_5

    .line 271
    :cond_1
    const/4 v5, 0x0

    .line 272
    const/16 v21, 0x0

    .line 273
    .line 274
    :goto_0
    const-string v5, "CursorCheck"

    .line 275
    .line 276
    if-ne v3, v7, :cond_2

    .line 277
    .line 278
    :try_start_2
    const-string v0, "play_count \u5217\u4e0d\u5b58\u5728"

    .line 279
    .line 280
    invoke-static {v5, v0}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 281
    .line 282
    .line 283
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 284
    .line 285
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 290
    .line 291
    invoke-virtual {v1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    move-object v7, v0

    .line 296
    invoke-direct/range {v7 .. v22}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 297
    .line 298
    .line 299
    :goto_1
    move-object v4, v0

    .line 300
    goto :goto_2

    .line 301
    :cond_2
    const-string v3, "play_count \u5217\u5b58\u5728"

    .line 302
    .line 303
    invoke-static {v5, v3}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 304
    .line 305
    .line 306
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 311
    .line 312
    .line 313
    move-result v23

    .line 314
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 319
    .line 320
    .line 321
    move-result v24

    .line 322
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 323
    .line 324
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 329
    .line 330
    invoke-virtual {v1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 331
    .line 332
    .line 333
    move-result-object v8

    .line 334
    move-object v7, v0

    .line 335
    invoke-direct/range {v7 .. v24}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;II)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 336
    .line 337
    .line 338
    goto :goto_1

    .line 339
    :cond_3
    :goto_2
    if-eqz v2, :cond_5

    .line 340
    .line 341
    :goto_3
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 342
    .line 343
    .line 344
    goto :goto_6

    .line 345
    :catchall_1
    move-exception v0

    .line 346
    goto :goto_4

    .line 347
    :catch_1
    nop

    .line 348
    move-object v2, v4

    .line 349
    goto :goto_5

    .line 350
    :goto_4
    if-eqz v4, :cond_4

    .line 351
    .line 352
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 353
    .line 354
    .line 355
    :cond_4
    throw v0

    .line 356
    :goto_5
    if-eqz v2, :cond_5

    .line 357
    .line 358
    goto :goto_3

    .line 359
    :cond_5
    :goto_6
    return-object v4
.end method

.method public saveAudioInfoList(Ljava/lang/String;Ljava/util/List;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->createPlaylistTableIfNotExist(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance p2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v0, "can not create table "

    .line 20
    .line 21
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return v1

    .line 35
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    const-string p1, "!!! Fxxk You !!!"

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return v1

    .line 47
    :cond_1
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 65
    .line 66
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->beginTransaction()V

    .line 71
    .line 72
    .line 73
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->saveItems(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)I

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->endTransaction()V

    .line 78
    .line 79
    .line 80
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->updatePlaylistCount(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return p2

    .line 84
    :cond_3
    :goto_0
    return v1
.end method

.method public saveItem(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->createPlaylistTableIfNotExist(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "can not create table "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return v1

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getTableNames(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;

    move-result-object v0

    if-nez v0, :cond_1

    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->logger:Lorg/apache/log4j/Logger;

    const-string p2, "tableName null"

    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return v1

    .line 6
    :cond_1
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_infoName:Ljava/lang/String;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    .line 7
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_0

    .line 8
    :cond_2
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;->tb_pageName:Ljava/lang/String;

    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getPageInfos(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    .line 9
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->saveItem(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$TableName;Ljava/util/List;)Z

    move-result p1

    return p1

    :cond_3
    :goto_0
    return v1
.end method
