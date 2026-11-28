.class public Lcom/auraudio/music/smartplayer/utils/CursorInfo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = -0x3eb27c75b6c615f5L


# instance fields
.field private cursor_columnName:Ljava/lang/String;

.field private cursor_defaultName:Ljava/lang/String;

.field private cursor_projection:[Ljava/lang/String;

.field private cursor_selection:Ljava/lang/String;

.field private cursor_selectionArgs:[Ljava/lang/String;

.field private cursor_sortOrder:Ljava/lang/String;

.field private cursor_uri:Ljava/lang/String;

.field private isSortSuccess:Z

.field private transient mCursor:Landroid/database/Cursor;

.field private newSort:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_uri:Ljava/lang/String;

    .line 3
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_projection:[Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selection:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selectionArgs:[Ljava/lang/String;

    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_sortOrder:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->isSortSuccess:Z

    .line 9
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->newSort:Z

    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_columnName:Ljava/lang/String;

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_defaultName:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/database/Cursor;)V
    .locals 2

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_projection:[Ljava/lang/String;

    const/4 v1, 0x0

    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->isSortSuccess:Z

    .line 15
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->newSort:Z

    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_columnName:Ljava/lang/String;

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_defaultName:Ljava/lang/String;

    .line 18
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_uri:Ljava/lang/String;

    .line 19
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selection:Ljava/lang/String;

    .line 20
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selectionArgs:[Ljava/lang/String;

    .line 21
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_sortOrder:Ljava/lang/String;

    .line 22
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/database/Cursor;)V
    .locals 1

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->isSortSuccess:Z

    .line 25
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->newSort:Z

    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_columnName:Ljava/lang/String;

    .line 27
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_defaultName:Ljava/lang/String;

    .line 28
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_uri:Ljava/lang/String;

    .line 29
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_projection:[Ljava/lang/String;

    .line 30
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selection:Ljava/lang/String;

    .line 31
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selectionArgs:[Ljava/lang/String;

    .line 32
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_sortOrder:Ljava/lang/String;

    .line 33
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    return-void
.end method


# virtual methods
.method public getCursor_columnName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_columnName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCursor_defaultName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_defaultName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCursor_projection()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_projection:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCursor_selection()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selection:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCursor_selectionArgs()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selectionArgs:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCursor_sortOrder()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_sortOrder:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCursor_uri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_uri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsNewSort()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->newSort:Z

    .line 2
    .line 3
    return v0
.end method

.method public getIsSortSuccess()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->isSortSuccess:Z

    .line 2
    .line 3
    return v0
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_uri:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_uri:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return-object v0
.end method

.method public getmCursor()Landroid/database/Cursor;
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->newSort:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->isSortSuccess:Z

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_columnName:Ljava/lang/String;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_defaultName:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor(Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    move-result-object v0

    return-object v0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    if-nez v0, :cond_1

    .line 4
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_uri:Ljava/lang/String;

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_projection:[Ljava/lang/String;

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selection:Ljava/lang/String;

    iget-object v5, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selectionArgs:[Ljava/lang/String;

    iget-object v6, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_sortOrder:Ljava/lang/String;

    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    .line 7
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    return-object v0
.end method

.method public getmCursor(Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;
    .locals 6

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    if-eqz v0, :cond_0

    if-eqz p3, :cond_1

    .line 16
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    move-result-object p3

    .line 17
    invoke-virtual {p3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    .line 18
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_uri:Ljava/lang/String;

    invoke-static {p3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_projection:[Ljava/lang/String;

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selection:Ljava/lang/String;

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selectionArgs:[Ljava/lang/String;

    iget-object v5, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_sortOrder:Ljava/lang/String;

    invoke-virtual/range {v0 .. v5}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p3

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    .line 19
    new-instance p3, Lcom/auraudio/music/smartplayer/utils/SortCursor;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    invoke-direct {p3, v0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/SortCursor;-><init>(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;)V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    .line 20
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    return-object p1
.end method

.method public getmCursor(Z)Landroid/database/Cursor;
    .locals 6

    .line 8
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->newSort:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->isSortSuccess:Z

    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_columnName:Ljava/lang/String;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_defaultName:Ljava/lang/String;

    invoke-virtual {p0, v0, v1, p1}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->getmCursor(Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    move-result-object p1

    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_2

    .line 11
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_uri:Ljava/lang/String;

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_projection:[Ljava/lang/String;

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selection:Ljava/lang/String;

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selectionArgs:[Ljava/lang/String;

    iget-object v5, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_sortOrder:Ljava/lang/String;

    invoke-virtual/range {v0 .. v5}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    .line 14
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    return-object p1
.end method

.method public setCursor_column_default_name(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->newSort:Z

    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_columnName:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_defaultName:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->isSortSuccess:Z

    .line 9
    .line 10
    return-void
.end method

.method public setCursor_projection([Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_projection:[Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCursor_selection(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selection:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCursor_selectionArgs([Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_selectionArgs:[Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCursor_sortOrder(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_sortOrder:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCursor_uri(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->cursor_uri:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setmCursor(Landroid/database/Cursor;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->mCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/utils/SortCursor;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/utils/SortCursor;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/utils/SortCursor;->getIsSortSuccess()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->isSortSuccess:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method
