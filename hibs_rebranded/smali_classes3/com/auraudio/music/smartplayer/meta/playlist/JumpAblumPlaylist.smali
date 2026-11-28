.class public Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;
.super Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist$ItemInfo;
    }
.end annotation


# static fields
.field private static logger:Lorg/apache/log4j/Logger; = null

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private final AUDIO:I

.field private final CUE:I

.field private final ISO:I

.field private transient mAutoSaveWhenChanged:Z

.field private mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

.field private mDirty:Z

.field private transient mItemState:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private mName:Ljava/lang/String;

.field private transient mPosition:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    .line 3
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mAutoSaveWhenChanged:Z

    .line 4
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->AUDIO:I

    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->CUE:I

    const/4 v1, 0x2

    .line 6
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->ISO:I

    .line 7
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mItemState:Ljava/util/HashMap;

    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mName:Ljava/lang/String;

    .line 9
    new-instance p1, Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_uri()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_projection()[Ljava/lang/String;

    move-result-object v4

    .line 10
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_selection()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_selectionArgs()[Ljava/lang/String;

    move-result-object v6

    .line 11
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_sortOrder()Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x0

    move-object v2, p1

    invoke-direct/range {v2 .. v8}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;-><init>(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/database/Cursor;)V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 12
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getIsNewSort()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 14
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_columnName()Ljava/lang/String;

    move-result-object v1

    .line 15
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_defaultName()Ljava/lang/String;

    move-result-object v2

    .line 16
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getIsSortSuccess()Z

    move-result p2

    .line 17
    invoke-virtual {p1, v1, v2, p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_column_default_name(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 18
    :cond_0
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mDirty:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZZ)V
    .locals 8

    const/4 v0, 0x0

    .line 19
    invoke-direct {p0, p3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;Z)V

    .line 20
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    .line 21
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mAutoSaveWhenChanged:Z

    .line 22
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->AUDIO:I

    const/4 p3, 0x1

    .line 23
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->CUE:I

    const/4 p3, 0x2

    .line 24
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->ISO:I

    .line 25
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mItemState:Ljava/util/HashMap;

    .line 26
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mName:Ljava/lang/String;

    .line 27
    new-instance p1, Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_uri()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_projection()[Ljava/lang/String;

    move-result-object v3

    .line 28
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_selection()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_selectionArgs()[Ljava/lang/String;

    move-result-object v5

    .line 29
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_sortOrder()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    move-object v1, p1

    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;-><init>(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/database/Cursor;)V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 30
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getIsNewSort()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 31
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 32
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_columnName()Ljava/lang/String;

    move-result-object p3

    .line 33
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getCursor_defaultName()Ljava/lang/String;

    move-result-object v1

    .line 34
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getIsSortSuccess()Z

    move-result p2

    .line 35
    invoke-virtual {p1, p3, v1, p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_column_default_name(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 36
    :cond_0
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mDirty:Z

    .line 37
    invoke-virtual {p0, p6}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->setAutoSaveWhenChanged(Z)V

    .line 38
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->preProcessFiles()V

    if-eqz p4, :cond_2

    if-eqz p5, :cond_1

    const/4 p1, 0x0

    .line 39
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->sortAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;)V

    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->forceSort()V

    :cond_2
    :goto_0
    return-void
.end method

.method private JumpNextAblum()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->getCurrentAblumName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->getNextAblum(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 39
    .line 40
    .line 41
    return v2

    .line 42
    :cond_0
    filled-new-array {v0}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v3, "sDefaultsAlbumsName"

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 55
    .line 56
    const-string v3, "Ascii_Name"

    .line 57
    .line 58
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_sortOrder(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_selectionArgs([Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setmCursor(Landroid/database/Cursor;)V

    .line 70
    .line 71
    .line 72
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    .line 73
    .line 74
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->playIndex(I)Z

    .line 75
    .line 76
    .line 77
    const/4 v0, 0x1

    .line 78
    return v0

    .line 79
    :cond_2
    return v2
.end method

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private getNextAblum(Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    .line 1
    const-string v0, "Name"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    new-instance v4, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v5, "content://"

    .line 18
    .line 19
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v2, "/album"

    .line 30
    .line 31
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const-string v8, "Ascii_Name"

    .line 43
    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v6, 0x0

    .line 46
    const/4 v7, 0x0

    .line 47
    invoke-virtual/range {v3 .. v8}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 48
    .line 49
    .line 50
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 51
    :try_start_1
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 52
    .line 53
    .line 54
    :cond_0
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_2

    .line 67
    .line 68
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_1

    .line 73
    .line 74
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    invoke-interface {v2, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 82
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 83
    .line 84
    .line 85
    return-object p1

    .line 86
    :catchall_0
    move-exception p1

    .line 87
    move-object v1, v2

    .line 88
    goto :goto_3

    .line 89
    :catch_0
    move-exception p1

    .line 90
    goto :goto_1

    .line 91
    :cond_1
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 92
    .line 93
    .line 94
    return-object v1

    .line 95
    :cond_2
    :try_start_2
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 96
    .line 97
    .line 98
    move-result v3
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 99
    if-nez v3, :cond_0

    .line 100
    .line 101
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :catchall_1
    move-exception p1

    .line 106
    goto :goto_3

    .line 107
    :catch_1
    move-exception p1

    .line 108
    move-object v2, v1

    .line 109
    :goto_1
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 110
    .line 111
    .line 112
    if-eqz v2, :cond_3

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    :goto_2
    return-object v1

    .line 116
    :goto_3
    if-eqz v1, :cond_4

    .line 117
    .line 118
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 119
    .line 120
    .line 121
    :cond_4
    throw p1
.end method

.method private preProcessFiles()V
    .locals 0

    return-void
.end method


# virtual methods
.method public add(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public add(Ljava/util/List;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 2
    const/4 p1, 0x0

    return p1
.end method

.method public clear()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    return-void
.end method

.method public clearPlayedState()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mItemState:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public destroy()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->destroy()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mDirty:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "Name=? AND Path=? AND Length=? AND _id=?"

    .line 6
    .line 7
    const-class v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 8
    .line 9
    const-string v4, "_id"

    .line 10
    .line 11
    const-string v5, "Length"

    .line 12
    .line 13
    const-string v6, "Path"

    .line 14
    .line 15
    const-string v7, "Name"

    .line 16
    .line 17
    iget-object v8, v0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 18
    .line 19
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    .line 20
    .line 21
    .line 22
    move-result-object v8

    .line 23
    if-ltz v1, :cond_0

    .line 24
    .line 25
    invoke-interface {v8}, Landroid/database/Cursor;->getCount()I

    .line 26
    .line 27
    .line 28
    move-result v10

    .line 29
    if-lt v1, v10, :cond_1

    .line 30
    .line 31
    :cond_0
    const/4 v1, 0x0

    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_1
    const/4 v12, 0x4

    .line 35
    const/4 v13, 0x1

    .line 36
    const/4 v14, 0x0

    .line 37
    :try_start_0
    invoke-interface {v8, v1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 38
    .line 39
    .line 40
    invoke-interface {v8, v7}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v15

    .line 44
    invoke-interface {v8, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v15

    .line 48
    invoke-interface {v8, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v9

    .line 52
    invoke-interface {v8, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    invoke-interface {v8, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    invoke-interface {v8, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 61
    .line 62
    .line 63
    move-result v10

    .line 64
    invoke-interface {v8, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v11

    .line 68
    invoke-interface {v8, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 69
    .line 70
    .line 71
    move-result-wide v16

    .line 72
    new-instance v8, Lcom/activeandroid/query/Select;

    .line 73
    .line 74
    invoke-direct {v8}, Lcom/activeandroid/query/Select;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v8, v3}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    new-array v11, v12, [Ljava/lang/Object;

    .line 82
    .line 83
    aput-object v15, v11, v14

    .line 84
    .line 85
    aput-object v9, v11, v13

    .line 86
    .line 87
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v9

    .line 91
    const/4 v10, 0x2

    .line 92
    aput-object v9, v11, v10

    .line 93
    .line 94
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 95
    .line 96
    .line 97
    move-result-object v9

    .line 98
    const/4 v10, 0x3

    .line 99
    aput-object v9, v11, v10

    .line 100
    .line 101
    invoke-virtual {v8, v2, v11}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    invoke-virtual {v8}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    goto :goto_0

    .line 110
    :catch_0
    iget-object v8, v0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 111
    .line 112
    const/4 v9, 0x0

    .line 113
    invoke-virtual {v8, v9}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setmCursor(Landroid/database/Cursor;)V

    .line 114
    .line 115
    .line 116
    iget-object v8, v0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 117
    .line 118
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    :try_start_1
    invoke-interface {v8, v1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 123
    .line 124
    .line 125
    invoke-interface {v8, v7}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    invoke-interface {v8, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-interface {v8, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    invoke-interface {v8, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    invoke-interface {v8, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    invoke-interface {v8, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    invoke-interface {v8, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    invoke-interface {v8, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 154
    .line 155
    .line 156
    move-result-wide v7

    .line 157
    new-instance v4, Lcom/activeandroid/query/Select;

    .line 158
    .line 159
    invoke-direct {v4}, Lcom/activeandroid/query/Select;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v4, v3}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    new-array v4, v12, [Ljava/lang/Object;

    .line 167
    .line 168
    aput-object v1, v4, v14

    .line 169
    .line 170
    aput-object v6, v4, v13

    .line 171
    .line 172
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    const/4 v5, 0x2

    .line 177
    aput-object v1, v4, v5

    .line 178
    .line 179
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    const/4 v5, 0x3

    .line 184
    aput-object v1, v4, v5

    .line 185
    .line 186
    invoke-virtual {v3, v2, v4}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {v1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 191
    .line 192
    .line 193
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 194
    :goto_0
    if-eqz v1, :cond_2

    .line 195
    .line 196
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    if-ne v2, v13, :cond_2

    .line 201
    .line 202
    invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 207
    .line 208
    return-object v1

    .line 209
    :cond_2
    const/4 v1, 0x0

    .line 210
    return-object v1

    .line 211
    :catch_1
    const/4 v1, 0x0

    .line 212
    :goto_1
    return-object v1
.end method

.method public getAudioListByOriginalIndex(I)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public getCurrentAblumName()Ljava/lang/String;
    .locals 6

    .line 1
    const-string v0, "getCurrentAblumName   ablumName="

    .line 2
    .line 3
    const-string v1, "Album"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 7
    .line 8
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 13
    .line 14
    .line 15
    invoke-interface {v3, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    :try_start_1
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 24
    .line 25
    new-instance v5, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 41
    .line 42
    .line 43
    return-object v3

    .line 44
    :catch_0
    move-object v3, v2

    .line 45
    :catch_1
    :try_start_2
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 46
    .line 47
    invoke-virtual {v4, v2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setmCursor(Landroid/database/Cursor;)V

    .line 48
    .line 49
    .line 50
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 57
    .line 58
    .line 59
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 68
    .line 69
    new-instance v2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 85
    .line 86
    .line 87
    return-object v3

    .line 88
    :catch_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 89
    .line 90
    const-string v1, "getCurrentAblumName   ablumName is null"

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    return-object v3
.end method

.method public getCurrentPositionOrigIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    .line 2
    .line 3
    return v0
.end method

.method public getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist$ItemInfo;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist$ItemInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return-object v0
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    .line 2
    .line 3
    return v0
.end method

.method public getPositionOrigIndex(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ltz p1, :cond_1

    .line 8
    .line 9
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lt p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return p1

    .line 17
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 18
    return p1
.end method

.method public index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const-string v0, "Path"

    .line 2
    .line 3
    const-string v1, "Name"

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 6
    .line 7
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 8
    .line 9
    if-eq v2, v3, :cond_4

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    :try_start_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 16
    .line 17
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 22
    .line 23
    .line 24
    :goto_0
    invoke-interface {v3}, Landroid/database/Cursor;->isAfterLast()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-nez v4, :cond_3

    .line 29
    .line 30
    invoke-interface {v3, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    iget-object v6, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_1

    .line 53
    .line 54
    iget-object v5, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_1

    .line 61
    .line 62
    invoke-interface {v3}, Landroid/database/Cursor;->getPosition()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    return p1

    .line 67
    :cond_1
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catch_0
    :try_start_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setmCursor(Landroid/database/Cursor;)V

    .line 75
    .line 76
    .line 77
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 78
    .line 79
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 84
    .line 85
    .line 86
    :goto_1
    invoke-interface {v3}, Landroid/database/Cursor;->isAfterLast()Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_3

    .line 91
    .line 92
    invoke-interface {v3, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    iget-object v6, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-eqz v5, :cond_2

    .line 115
    .line 116
    iget-object v5, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_2

    .line 123
    .line 124
    invoke-interface {v3}, Landroid/database/Cursor;->getPosition()I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    return p1

    .line 129
    :cond_2
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :catch_1
    :cond_3
    return v2

    .line 134
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 135
    .line 136
    const-string v0, "Playlist already destroyed."

    .line 137
    .line 138
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw p1
.end method

.method public initIfNeeded()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mAutoSaveWhenChanged:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mItemState:Ljava/util/HashMap;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mItemState:Ljava/util/HashMap;

    .line 17
    .line 18
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->initIfNeeded()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public isAllAudioBeenPlayed()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    if-ne v0, v2, :cond_0

    .line 23
    .line 24
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    .line 25
    .line 26
    add-int/lit8 v2, v1, -0x1

    .line 27
    .line 28
    if-ne v0, v2, :cond_0

    .line 29
    .line 30
    return v3

    .line 31
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mItemState:Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-ne v0, v1, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v3, 0x0

    .line 41
    :goto_0
    return v3
.end method

.method public isAutoSaveWhenChanged()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mAutoSaveWhenChanged:Z

    .line 2
    .line 3
    return v0
.end method

.method public items()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    const/4 v0, 0x0

    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    return-object v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public originalIndex2RealIndex(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ltz p1, :cond_1

    .line 8
    .line 9
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lt p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return p1

    .line 17
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 18
    return p1
.end method

.method public playIndex(I)Z
    .locals 2

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->playIndex(IILjava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public playIndex(IILjava/lang/String;)Z
    .locals 21

    move-object/from16 v1, p0

    move/from16 v0, p1

    move/from16 v2, p2

    .line 3
    const-string v3, ", index="

    const-string v4, "playIndex, cursorCount="

    const-string v5, "null"

    const-string v6, "audios "

    const-string v7, "Name=? AND Path=? AND Length=? AND _id=?"

    const-class v8, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    const-string v9, "_id"

    const-string v10, "Length"

    const-string v11, "Path"

    const-string v12, "Name"

    const/4 v14, 0x0

    .line 4
    :try_start_0
    iget-object v13, v1, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    invoke-virtual {v13}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    move-result-object v13

    if-nez v13, :cond_0

    return v14

    .line 5
    :cond_0
    invoke-interface {v13}, Landroid/database/Cursor;->getCount()I

    move-result v14

    if-lez v14, :cond_5

    if-le v14, v0, :cond_5

    .line 6
    invoke-interface {v13, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 7
    invoke-interface {v13, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v14

    invoke-interface {v13, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v14

    .line 8
    invoke-interface {v13, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v15

    invoke-interface {v13, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v15
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_4

    move-object/from16 v16, v5

    .line 9
    :try_start_1
    invoke-interface {v13, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v5

    invoke-interface {v13, v5}, Landroid/database/Cursor;->getInt(I)I

    move-result v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    move-object/from16 v17, v10

    .line 10
    :try_start_2
    invoke-interface {v13, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v10

    invoke-interface {v13, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v18

    .line 11
    new-instance v10, Lcom/activeandroid/query/Select;

    invoke-direct {v10}, Lcom/activeandroid/query/Select;-><init>()V

    invoke-virtual {v10, v8}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    move-result-object v10
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    move-object/from16 v20, v8

    const/4 v13, 0x4

    :try_start_3
    new-array v8, v13, [Ljava/lang/Object;

    const/4 v13, 0x0

    aput-object v14, v8, v13

    const/4 v13, 0x1

    aput-object v15, v8, v13

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 v13, 0x2

    aput-object v5, v8, v13

    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    const/4 v13, 0x3

    aput-object v5, v8, v13

    invoke-virtual {v10, v7, v8}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    move-result-object v5

    invoke-virtual {v5}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    move-result-object v5

    if-eqz v5, :cond_1

    .line 12
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v8

    const/4 v10, 0x1

    if-ne v8, v10, :cond_1

    const/4 v8, 0x0

    .line 13
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    goto :goto_2

    :catch_0
    :goto_0
    nop

    const/4 v13, 0x0

    goto/16 :goto_7

    .line 14
    :cond_1
    sget-object v8, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->logger:Lorg/apache/log4j/Logger;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez v5, :cond_2

    move-object/from16 v5, v16

    goto :goto_1

    :cond_2
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    :goto_1
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v8, v5}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    const/4 v5, 0x0

    :goto_2
    if-eqz v5, :cond_3

    const/4 v8, 0x1

    goto :goto_3

    :cond_3
    const/4 v8, 0x0

    .line 15
    :goto_3
    :try_start_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object v10

    iget v13, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    if-le v2, v13, :cond_4

    move v13, v2

    goto :goto_4

    :cond_4
    add-int/2addr v13, v2

    :goto_4
    invoke-interface {v10, v5, v13}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)Z

    move-result v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_6

    :catch_1
    nop

    move v13, v8

    goto :goto_7

    :catch_2
    move-object/from16 v20, v8

    goto :goto_0

    :catch_3
    :goto_5
    move-object/from16 v20, v8

    move-object/from16 v17, v10

    goto :goto_0

    :catch_4
    move-object/from16 v16, v5

    goto :goto_5

    :cond_5
    move-object/from16 v16, v5

    move-object/from16 v20, v8

    move-object/from16 v17, v10

    .line 16
    :try_start_5
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->logger:Lorg/apache/log4j/Logger;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 17
    invoke-direct/range {p0 .. p0}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->JumpNextAblum()Z
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    const/4 v0, 0x0

    const/4 v8, 0x0

    :goto_6
    move v13, v0

    goto/16 :goto_e

    .line 18
    :goto_7
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    const/4 v8, 0x0

    invoke-virtual {v5, v8}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setmCursor(Landroid/database/Cursor;)V

    .line 19
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    move-result-object v5

    if-nez v5, :cond_6

    const/4 v8, 0x0

    return v8

    .line 20
    :cond_6
    invoke-interface {v5}, Landroid/database/Cursor;->getCount()I

    move-result v8

    if-lez v8, :cond_c

    if-le v8, v0, :cond_c

    .line 21
    :try_start_6
    invoke-interface {v5, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 22
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v0

    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 23
    invoke-interface {v5, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v5, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v4, v17

    .line 24
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v4

    invoke-interface {v5, v4}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    .line 25
    invoke-interface {v5, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v8

    invoke-interface {v5, v8}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v8

    .line 26
    new-instance v5, Lcom/activeandroid/query/Select;

    invoke-direct {v5}, Lcom/activeandroid/query/Select;-><init>()V

    move-object/from16 v10, v20

    invoke-virtual {v5, v10}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    move-result-object v5

    const/4 v10, 0x4

    new-array v10, v10, [Ljava/lang/Object;

    const/4 v11, 0x0

    aput-object v0, v10, v11

    const/4 v11, 0x1

    aput-object v3, v10, v11

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v3, 0x2

    aput-object v0, v10, v3

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const/4 v3, 0x3

    aput-object v0, v10, v3

    invoke-virtual {v5, v7, v10}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    move-result-object v0

    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_7

    .line 27
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x1

    if-ne v3, v4, :cond_8

    const/4 v3, 0x0

    .line 28
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    goto :goto_9

    :catch_5
    move-exception v0

    goto :goto_c

    :cond_7
    const/4 v4, 0x1

    .line 29
    :cond_8
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->logger:Lorg/apache/log4j/Logger;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez v0, :cond_9

    move-object/from16 v0, v16

    goto :goto_8

    :cond_9
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    :goto_8
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    const/4 v8, 0x0

    :goto_9
    if-eqz v8, :cond_b

    .line 30
    :try_start_7
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object v0

    iget v3, v8, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    if-le v2, v3, :cond_a

    goto :goto_a

    :cond_a
    add-int/2addr v2, v3

    :goto_a
    invoke-interface {v0, v8, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)Z

    move-result v13
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_6

    goto :goto_b

    :catch_6
    move-exception v0

    const/4 v13, 0x1

    goto :goto_c

    :cond_b
    move v4, v13

    const/4 v13, 0x0

    :goto_b
    move v8, v4

    goto :goto_e

    .line 31
    :goto_c
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_d
    move v8, v13

    const/4 v13, 0x0

    goto :goto_e

    .line 32
    :cond_c
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->logger:Lorg/apache/log4j/Logger;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 33
    invoke-direct/range {p0 .. p0}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->JumpNextAblum()Z

    goto :goto_d

    :goto_e
    if-nez v8, :cond_d

    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-interface {v0, v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)Z

    :cond_d
    return v13
.end method

.method public playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_2

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->next(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->size()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-lt p1, p2, :cond_0

    .line 18
    .line 19
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v1, "playNext, index "

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string p1, ", size "

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->size()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->JumpNextAblum()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    return p1

    .line 58
    :cond_0
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    .line 59
    .line 60
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->playIndex(I)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    return p1

    .line 65
    :cond_1
    const/4 p1, 0x0

    .line 66
    return p1

    .line 67
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    const-string p2, "Playlist already destroyed."

    .line 70
    .line 71
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p1
.end method

.method public playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->previous(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->playIndex(I)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return p1

    .line 22
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p2, "Playlist already destroyed."

    .line 25
    .line 26
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1
.end method

.method public playRealIndex(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->playIndex(I)Z

    move-result p1

    return p1
.end method

.method public playRealIndex(II)Z
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->playIndex(IILjava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public remove([I)I
    .locals 1

    .line 16
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "NetworkPlaylist cannot be modified."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    if-eq v0, v1, :cond_3

    .line 3
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    if-gt p1, v0, :cond_0

    add-int/lit8 v1, v0, -0x1

    .line 4
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    .line 5
    :cond_0
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    if-gez v1, :cond_1

    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    :cond_1
    if-ne p1, v0, :cond_2

    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->name()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 11
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setmCursor(Landroid/database/Cursor;)V

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    return-object v0

    .line 13
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Playlist already destroyed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 14
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    move-result p1

    .line 15
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    const/4 p1, 0x0

    return p1
.end method

.method public remove(Ljava/util/List;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultStorePolicy()Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;->rename(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public setAutoSaveWhenChanged(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mAutoSaveWhenChanged:Z

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/JumpAblumPlaylist;->mCursorInfo:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor()Landroid/database/Cursor;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method
