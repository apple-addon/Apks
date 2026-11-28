.class public Lcom/auraudio/music/smartplayer/utils/SortCursor;
.super Landroid/database/CursorWrapper;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/database/CursorWrapper;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;",
        ">;"
    }
.end annotation


# instance fields
.field private mCursor:Landroid/database/Cursor;

.field private mDefaultName:Ljava/lang/String;

.field private mPos:I

.field private sortList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;",
            ">;"
        }
    .end annotation
.end field

.field private sortSuccess:Z


# direct methods
.method public constructor <init>(Landroid/database/Cursor;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/database/CursorWrapper;-><init>(Landroid/database/Cursor;)V

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortList:Ljava/util/ArrayList;

    const/4 p1, 0x0

    .line 3
    iput p1, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mPos:I

    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortSuccess:Z

    return-void
.end method

.method public constructor <init>(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 5
    invoke-direct {p0, p1}, Landroid/database/CursorWrapper;-><init>(Landroid/database/Cursor;)V

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortList:Ljava/util/ArrayList;

    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mPos:I

    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortSuccess:Z

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mCursor:Landroid/database/Cursor;

    .line 10
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mDefaultName:Ljava/lang/String;

    const/4 p3, 0x1

    if-eqz p1, :cond_1

    .line 11
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result v1

    if-lez v1, :cond_1

    .line 12
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    move-result p2

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mCursor:Landroid/database/Cursor;

    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mCursor:Landroid/database/Cursor;

    invoke-interface {v2}, Landroid/database/Cursor;->isAfterLast()Z

    move-result v2

    if-nez v2, :cond_1

    .line 14
    new-instance v2, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;

    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;-><init>()V

    .line 15
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_0

    .line 16
    const-string v3, ""

    iput-object v3, v2, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    goto :goto_1

    .line 17
    :cond_0
    iput-object v3, v2, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    .line 18
    :goto_1
    iput v1, v2, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->order:I

    .line 19
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortList:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mCursor:Landroid/database/Cursor;

    .line 21
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    add-int/2addr v1, p3

    goto :goto_0

    .line 22
    :cond_1
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortList:Ljava/util/ArrayList;

    invoke-static {p1, p0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 23
    const-string p1, "SortCursor"

    const-string p2, "sortSuccess"

    invoke-static {p1, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortSuccess:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    .line 25
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortSuccess:Z

    .line 27
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortList:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    :goto_2
    return-void
.end method


# virtual methods
.method public compare(Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;)I
    .locals 5

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mDefaultName:Ljava/lang/String;

    if-eqz v0, :cond_7

    .line 3
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    const-string v1, ""

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mDefaultName:Ljava/lang/String;

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 4
    :goto_1
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    if-eqz v4, :cond_3

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p2, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mDefaultName:Ljava/lang/String;

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    goto :goto_3

    :cond_3
    :goto_2
    const/4 v1, 0x1

    :goto_3
    if-eqz v0, :cond_4

    if-nez v1, :cond_4

    goto :goto_4

    :cond_4
    if-nez v0, :cond_5

    if-eqz v1, :cond_5

    const/4 v2, -0x1

    goto :goto_4

    :cond_5
    if-nez v0, :cond_6

    if-nez v1, :cond_6

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/SortCursor;->compareKey(Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;)I

    move-result v2

    goto :goto_4

    :cond_6
    const/4 v2, 0x0

    goto :goto_4

    .line 6
    :cond_7
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/SortCursor;->compareKey(Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;)I

    move-result v2

    :goto_4
    return v2
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;

    check-cast p2, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/SortCursor;->compare(Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;)I

    move-result p1

    return p1
.end method

.method public compareKey(Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;)I
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    .line 18
    .line 19
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/util/PinyinUtil;->compare(Ljava/lang/String;Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-lez p1, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_1
    if-gez p1, :cond_2

    .line 30
    .line 31
    const/4 p1, -0x1

    .line 32
    return p1

    .line 33
    :cond_2
    return v1
.end method

.method public compareOrder(II)I
    .locals 0

    if-ge p1, p2, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    if-le p1, p2, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public getIsSortSuccess()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortSuccess:Z

    .line 2
    .line 3
    return v0
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mPos:I

    .line 2
    .line 3
    return v0
.end method

.method public move(I)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mPos:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/utils/SortCursor;->moveToPosition(I)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public moveToFirst()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/utils/SortCursor;->moveToPosition(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public moveToLast()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/database/CursorWrapper;->getCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/utils/SortCursor;->moveToPosition(I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public moveToNext()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mPos:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/utils/SortCursor;->moveToPosition(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public moveToPosition(I)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortSuccess:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortList:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-ge p1, v0, :cond_0

    .line 14
    .line 15
    iput p1, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mPos:I

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortList:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;

    .line 24
    .line 25
    iget p1, p1, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->order:I

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mCursor:Landroid/database/Cursor;

    .line 28
    .line 29
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1

    .line 34
    :cond_0
    if-gez p1, :cond_1

    .line 35
    .line 36
    const/4 v0, -0x1

    .line 37
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mPos:I

    .line 38
    .line 39
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortList:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-lt p1, v0, :cond_2

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->sortList:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mPos:I

    .line 54
    .line 55
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mCursor:Landroid/database/Cursor;

    .line 56
    .line 57
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    return p1

    .line 62
    :cond_3
    iput p1, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mPos:I

    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mCursor:Landroid/database/Cursor;

    .line 65
    .line 66
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    return p1
.end method

.method public moveToPrevious()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor;->mPos:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/utils/SortCursor;->moveToPosition(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method
