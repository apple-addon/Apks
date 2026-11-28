.class public abstract Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/database/Cursor;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor$SelfContentObserver;
    }
.end annotation


# static fields
.field public static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field protected mClosed:Z

.field private final mContentObservable:Landroid/database/ContentObservable;

.field protected mContentResolver:Landroid/content/ContentResolver;

.field private mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

.field private final mDataSetObservable:Landroid/database/DataSetObservable;

.field private mExtras:Landroid/os/Bundle;

.field private mNotifyUri:Landroid/net/Uri;

.field protected mPos:I

.field private mQuery:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;

.field private mSelfObserver:Landroid/database/ContentObserver;

.field private final mSelfObserverLock:Ljava/lang/Object;

.field private mSelfObserverRegistered:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 6
    .line 7
    new-instance v0, Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserverLock:Ljava/lang/Object;

    .line 13
    .line 14
    new-instance v0, Landroid/database/DataSetObservable;

    .line 15
    .line 16
    invoke-direct {v0}, Landroid/database/DataSetObservable;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mDataSetObservable:Landroid/database/DataSetObservable;

    .line 20
    .line 21
    new-instance v0, Landroid/database/ContentObservable;

    .line 22
    .line 23
    invoke-direct {v0}, Landroid/database/ContentObservable;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mContentObservable:Landroid/database/ContentObservable;

    .line 27
    .line 28
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mExtras:Landroid/os/Bundle;

    .line 31
    .line 32
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 33
    .line 34
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mQuery:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public checkPosition()V
    .locals 3

    .line 1
    const/4 v0, -0x1

    .line 2
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 3
    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->getCount()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance v0, Landroid/database/CursorIndexOutOfBoundsException;

    .line 16
    .line 17
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->getCount()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-direct {v0, v1, v2}, Landroid/database/CursorIndexOutOfBoundsException;-><init>(II)V

    .line 24
    .line 25
    .line 26
    throw v0
.end method

.method public close()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mClosed:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mContentObservable:Landroid/database/ContentObservable;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/database/Observable;->unregisterAll()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onDeactivateOrClose()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 13
    .line 14
    invoke-interface {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->destroyCursor(Landroid/database/Cursor;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public copyStringToBuffer(ILandroid/database/CharArrayBuffer;)V
    .locals 4

    .line 1
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    iget-object v1, p2, Landroid/database/CharArrayBuffer;->data:[C

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    array-length v2, v1

    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {p1, v0, v2, v1, v0}, Ljava/lang/String;->getChars(II[CI)V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p2, Landroid/database/CharArrayBuffer;->data:[C

    .line 33
    .line 34
    :goto_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iput p1, p2, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    iput v0, p2, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 42
    .line 43
    :goto_2
    return-void
.end method

.method public deactivate()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onDeactivateOrClose()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public finalize()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserver:Landroid/database/ContentObserver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserverRegistered:Z

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mContentResolver:Landroid/content/ContentResolver;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    :try_start_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mClosed:Z

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    :catch_0
    :cond_1
    return-void
.end method

.method public getBlob(I)[B
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "getBlob is not supported"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public getColumnIndexOrThrow(Ljava/lang/String;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, "column \'"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p1, "\' does not exist"

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getExtras()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mExtras:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNotificationUri()Landroid/net/Uri;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 2
    .line 3
    return v0
.end method

.method public getType(I)I
    .locals 0

    const/4 p1, 0x3

    return p1
.end method

.method public getWantsAllOnMoveCalls()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isAfterLast()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->getCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->getCount()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ne v0, v2, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v1, 0x0

    .line 19
    :goto_0
    return v1
.end method

.method public isBeforeFirst()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->getCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    if-ne v0, v2, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 v1, 0x0

    .line 16
    :goto_0
    return v1
.end method

.method public isClosed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mClosed:Z

    .line 2
    .line 3
    return v0
.end method

.method public isFirst()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->getCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public isLast()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->getCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 6
    .line 7
    add-int/lit8 v2, v0, -0x1

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public isNull(I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public move(I)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->moveToPosition(I)Z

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
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->moveToPosition(I)Z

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->getCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->moveToPosition(I)Z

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
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->moveToPosition(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public moveToPosition(I)Z
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "moveToPosition, position = "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->getCount()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x0

    .line 28
    if-lt p1, v0, :cond_0

    .line 29
    .line 30
    return v1

    .line 31
    :cond_0
    if-gez p1, :cond_1

    .line 32
    .line 33
    const/4 p1, -0x1

    .line 34
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 35
    .line 36
    return v1

    .line 37
    :cond_1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 38
    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    return p1

    .line 43
    :cond_2
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onMove(II)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 50
    .line 51
    :cond_3
    return v0
.end method

.method public moveToPrevious()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->moveToPosition(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public onChange(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserverLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mContentObservable:Landroid/database/ContentObservable;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-virtual {v1, p1, v2}, Landroid/database/ContentObservable;->dispatchChange(ZLandroid/net/Uri;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mNotifyUri:Landroid/net/Uri;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mContentResolver:Landroid/content/ContentResolver;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserver:Landroid/database/ContentObserver;

    .line 19
    .line 20
    invoke-virtual {p1, v1, v2}, Landroid/content/ContentResolver;->notifyChange(Landroid/net/Uri;Landroid/database/ContentObserver;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw p1
.end method

.method public onDeactivateOrClose()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserver:Landroid/database/ContentObserver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mContentResolver:Landroid/content/ContentResolver;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserverRegistered:Z

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mDataSetObservable:Landroid/database/DataSetObservable;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/database/DataSetObservable;->notifyInvalidated()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onMove(II)Z
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    if-nez p1, :cond_1

    .line 17
    .line 18
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->logger:Lorg/apache/log4j/Logger;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "onMove to "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string p2, " failed."

    .line 34
    .line 35
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {v0, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return p1
.end method

.method public registerContentObserver(Landroid/database/ContentObserver;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mContentObservable:Landroid/database/ContentObservable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/database/ContentObservable;->registerObserver(Landroid/database/ContentObserver;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public registerDataSetObserver(Landroid/database/DataSetObserver;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mDataSetObservable:Landroid/database/DataSetObservable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/database/Observable;->registerObserver(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public requery()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->isClosed()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    monitor-enter p0

    .line 10
    const/4 v0, -0x1

    .line 11
    :try_start_0
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 12
    .line 13
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserver:Landroid/database/ContentObserver;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserverRegistered:Z

    .line 20
    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mContentResolver:Landroid/content/ContentResolver;

    .line 24
    .line 25
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mNotifyUri:Landroid/net/Uri;

    .line 26
    .line 27
    invoke-virtual {v2, v3, v1, v0}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 28
    .line 29
    .line 30
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserverRegistered:Z

    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mDataSetObservable:Landroid/database/DataSetObservable;

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/database/DataSetObservable;->notifyChanged()V

    .line 35
    .line 36
    .line 37
    return v1

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw v0
.end method

.method public respond(Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 0

    .line 1
    sget-object p1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p1
.end method

.method public setExtras(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 4
    .line 5
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mExtras:Landroid/os/Bundle;

    .line 6
    .line 7
    return-void
.end method

.method public setNotificationUri(Landroid/content/ContentResolver;Landroid/net/Uri;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserverLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mNotifyUri:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mContentResolver:Landroid/content/ContentResolver;

    .line 7
    .line 8
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserver:Landroid/database/ContentObserver;

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor$SelfContentObserver;

    .line 19
    .line 20
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor$SelfContentObserver;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserver:Landroid/database/ContentObserver;

    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mContentResolver:Landroid/content/ContentResolver;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mNotifyUri:Landroid/net/Uri;

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-virtual {p2, v1, v2, p1}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 31
    .line 32
    .line 33
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mSelfObserverRegistered:Z

    .line 34
    .line 35
    monitor-exit v0

    .line 36
    return-void

    .line 37
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    throw p1
.end method

.method public unregisterContentObserver(Landroid/database/ContentObserver;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mClosed:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mContentObservable:Landroid/database/ContentObservable;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/database/Observable;->unregisterObserver(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public unregisterDataSetObserver(Landroid/database/DataSetObserver;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mDataSetObservable:Landroid/database/DataSetObservable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/database/Observable;->unregisterObserver(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
