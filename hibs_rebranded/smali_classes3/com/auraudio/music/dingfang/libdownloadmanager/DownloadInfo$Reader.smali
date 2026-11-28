.class public Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Reader"
.end annotation


# instance fields
.field private mCursor:Landroid/database/Cursor;

.field private mNewChars:Landroid/database/CharArrayBuffer;

.field private mOldChars:Landroid/database/CharArrayBuffer;

.field private mResolver:Landroid/content/ContentResolver;


# direct methods
.method public constructor <init>(Landroid/content/ContentResolver;Landroid/database/Cursor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mResolver:Landroid/content/ContentResolver;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mCursor:Landroid/database/Cursor;

    .line 7
    .line 8
    return-void
.end method

.method private addHeader(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->access$100(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p2, p3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private getInt(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method private getLong(Ljava/lang/String;)Ljava/lang/Long;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method private getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mCursor:Landroid/database/Cursor;

    .line 10
    .line 11
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mNewChars:Landroid/database/CharArrayBuffer;

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    new-instance v0, Landroid/database/CharArrayBuffer;

    .line 21
    .line 22
    const/16 v1, 0x80

    .line 23
    .line 24
    invoke-direct {v0, v1}, Landroid/database/CharArrayBuffer;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mNewChars:Landroid/database/CharArrayBuffer;

    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mCursor:Landroid/database/Cursor;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mNewChars:Landroid/database/CharArrayBuffer;

    .line 32
    .line 33
    invoke-interface {v0, p2, v1}, Landroid/database/Cursor;->copyStringToBuffer(ILandroid/database/CharArrayBuffer;)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mNewChars:Landroid/database/CharArrayBuffer;

    .line 37
    .line 38
    iget p2, p2, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/4 v1, 0x0

    .line 45
    if-eq p2, v0, :cond_2

    .line 46
    .line 47
    new-instance p1, Ljava/lang/String;

    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mNewChars:Landroid/database/CharArrayBuffer;

    .line 50
    .line 51
    iget-object v0, v0, Landroid/database/CharArrayBuffer;->data:[C

    .line 52
    .line 53
    invoke-direct {p1, v0, v1, p2}, Ljava/lang/String;-><init>([CII)V

    .line 54
    .line 55
    .line 56
    return-object p1

    .line 57
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mOldChars:Landroid/database/CharArrayBuffer;

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget v0, v0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 62
    .line 63
    if-ge v0, p2, :cond_4

    .line 64
    .line 65
    :cond_3
    new-instance v0, Landroid/database/CharArrayBuffer;

    .line 66
    .line 67
    invoke-direct {v0, p2}, Landroid/database/CharArrayBuffer;-><init>(I)V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mOldChars:Landroid/database/CharArrayBuffer;

    .line 71
    .line 72
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mOldChars:Landroid/database/CharArrayBuffer;

    .line 73
    .line 74
    iget-object v0, v0, Landroid/database/CharArrayBuffer;->data:[C

    .line 75
    .line 76
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mNewChars:Landroid/database/CharArrayBuffer;

    .line 77
    .line 78
    iget-object v2, v2, Landroid/database/CharArrayBuffer;->data:[C

    .line 79
    .line 80
    invoke-virtual {p1, v1, p2, v0, v1}, Ljava/lang/String;->getChars(II[CI)V

    .line 81
    .line 82
    .line 83
    add-int/lit8 v3, p2, -0x1

    .line 84
    .line 85
    :goto_0
    if-ltz v3, :cond_6

    .line 86
    .line 87
    aget-char v4, v0, v3

    .line 88
    .line 89
    aget-char v5, v2, v3

    .line 90
    .line 91
    if-eq v4, v5, :cond_5

    .line 92
    .line 93
    new-instance p1, Ljava/lang/String;

    .line 94
    .line 95
    invoke-direct {p1, v2, v1, p2}, Ljava/lang/String;-><init>([CII)V

    .line 96
    .line 97
    .line 98
    return-object p1

    .line 99
    :cond_5
    add-int/lit8 v3, v3, -0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_6
    return-object p1
.end method

.method private readRequestHeaders(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;)V
    .locals 8

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->access$100(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->getAllDownloadsUri()Landroid/net/Uri;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "headers"

    .line 13
    .line 14
    invoke-static {v0, v1}, Landroid/net/Uri;->withAppendedPath(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->mResolver:Landroid/content/ContentResolver;

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-virtual/range {v2 .. v7}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :try_start_0
    const-string v1, "header"

    .line 29
    .line 30
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const-string v2, "value"

    .line 35
    .line 36
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 41
    .line 42
    .line 43
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->isAfterLast()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_0

    .line 48
    .line 49
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-direct {p0, p1, v3, v4}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->addHeader(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 67
    .line 68
    .line 69
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mCookies:Ljava/lang/String;

    .line 70
    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    const-string v1, "Cookie"

    .line 74
    .line 75
    invoke-direct {p0, p1, v1, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->addHeader(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mReferer:Ljava/lang/String;

    .line 79
    .line 80
    if-eqz v0, :cond_2

    .line 81
    .line 82
    const-string v1, "Referer"

    .line 83
    .line 84
    invoke-direct {p0, p1, v1, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->addHeader(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_2
    return-void

    .line 88
    :goto_1
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 89
    .line 90
    .line 91
    throw p1
.end method


# virtual methods
.method public newDownloadInfo(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p2, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;-><init>(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$1;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->updateFromDatabase(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->readRequestHeaders(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public updateFromDatabase(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;)V
    .locals 5

    .line 1
    const-string v0, "_id"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getLong(Ljava/lang/String;)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iput-wide v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mId:J

    .line 12
    .line 13
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUri:Ljava/lang/String;

    .line 14
    .line 15
    const-string v1, "uri"

    .line 16
    .line 17
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUri:Ljava/lang/String;

    .line 22
    .line 23
    const-string v0, "no_integrity"

    .line 24
    .line 25
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x0

    .line 34
    const/4 v2, 0x1

    .line 35
    if-ne v0, v2, :cond_0

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v0, 0x0

    .line 40
    :goto_0
    iput-boolean v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mNoIntegrity:Z

    .line 41
    .line 42
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mHint:Ljava/lang/String;

    .line 43
    .line 44
    const-string v3, "hint"

    .line 45
    .line 46
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mHint:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mFileName:Ljava/lang/String;

    .line 53
    .line 54
    const-string v3, "_data"

    .line 55
    .line 56
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mFileName:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mMimeType:Ljava/lang/String;

    .line 63
    .line 64
    const-string v3, "mimetype"

    .line 65
    .line 66
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mMimeType:Ljava/lang/String;

    .line 71
    .line 72
    const-string v0, "destination"

    .line 73
    .line 74
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    iput v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mDestination:I

    .line 83
    .line 84
    const-string v0, "visibility"

    .line 85
    .line 86
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    iput v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mVisibility:I

    .line 95
    .line 96
    const-string v0, "status"

    .line 97
    .line 98
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iput v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mStatus:I

    .line 107
    .line 108
    const-string v0, "numfailed"

    .line 109
    .line 110
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    iput v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mNumFailed:I

    .line 119
    .line 120
    const-string v0, "method"

    .line 121
    .line 122
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    const v3, 0xfffffff

    .line 131
    .line 132
    .line 133
    and-int/2addr v0, v3

    .line 134
    iput v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mRetryAfter:I

    .line 135
    .line 136
    const-string v0, "lastmod"

    .line 137
    .line 138
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getLong(Ljava/lang/String;)Ljava/lang/Long;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 143
    .line 144
    .line 145
    move-result-wide v3

    .line 146
    iput-wide v3, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mLastMod:J

    .line 147
    .line 148
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mPackage:Ljava/lang/String;

    .line 149
    .line 150
    const-string v3, "notificationpackage"

    .line 151
    .line 152
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mPackage:Ljava/lang/String;

    .line 157
    .line 158
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mClass:Ljava/lang/String;

    .line 159
    .line 160
    const-string v3, "notificationclass"

    .line 161
    .line 162
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mClass:Ljava/lang/String;

    .line 167
    .line 168
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mExtras:Ljava/lang/String;

    .line 169
    .line 170
    const-string v3, "notificationextras"

    .line 171
    .line 172
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mExtras:Ljava/lang/String;

    .line 177
    .line 178
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mCookies:Ljava/lang/String;

    .line 179
    .line 180
    const-string v3, "cookiedata"

    .line 181
    .line 182
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mCookies:Ljava/lang/String;

    .line 187
    .line 188
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUserAgent:Ljava/lang/String;

    .line 189
    .line 190
    const-string v3, "useragent"

    .line 191
    .line 192
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUserAgent:Ljava/lang/String;

    .line 197
    .line 198
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mReferer:Ljava/lang/String;

    .line 199
    .line 200
    const-string v3, "referer"

    .line 201
    .line 202
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mReferer:Ljava/lang/String;

    .line 207
    .line 208
    const-string v0, "total_bytes"

    .line 209
    .line 210
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getLong(Ljava/lang/String;)Ljava/lang/Long;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 215
    .line 216
    .line 217
    move-result-wide v3

    .line 218
    iput-wide v3, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mTotalBytes:J

    .line 219
    .line 220
    const-string v0, "current_bytes"

    .line 221
    .line 222
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getLong(Ljava/lang/String;)Ljava/lang/Long;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 227
    .line 228
    .line 229
    move-result-wide v3

    .line 230
    iput-wide v3, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mCurrentBytes:J

    .line 231
    .line 232
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mETag:Ljava/lang/String;

    .line 233
    .line 234
    const-string v3, "etag"

    .line 235
    .line 236
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mETag:Ljava/lang/String;

    .line 241
    .line 242
    const-string v0, "deleted"

    .line 243
    .line 244
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-ne v0, v2, :cond_1

    .line 253
    .line 254
    const/4 v0, 0x1

    .line 255
    goto :goto_1

    .line 256
    :cond_1
    const/4 v0, 0x0

    .line 257
    :goto_1
    iput-boolean v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mDeleted:Z

    .line 258
    .line 259
    const-string v0, "is_public_api"

    .line 260
    .line 261
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    if-eqz v0, :cond_2

    .line 270
    .line 271
    const/4 v0, 0x1

    .line 272
    goto :goto_2

    .line 273
    :cond_2
    const/4 v0, 0x0

    .line 274
    :goto_2
    iput-boolean v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mIsPublicApi:Z

    .line 275
    .line 276
    const-string v0, "allowed_network_types"

    .line 277
    .line 278
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    iput v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mAllowedNetworkTypes:I

    .line 287
    .line 288
    const-string v0, "allow_roaming"

    .line 289
    .line 290
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    if-eqz v0, :cond_3

    .line 299
    .line 300
    const/4 v1, 0x1

    .line 301
    :cond_3
    iput-boolean v1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mAllowRoaming:Z

    .line 302
    .line 303
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mTitle:Ljava/lang/String;

    .line 304
    .line 305
    const-string v1, "title"

    .line 306
    .line 307
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mTitle:Ljava/lang/String;

    .line 312
    .line 313
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mDescription:Ljava/lang/String;

    .line 314
    .line 315
    const-string v1, "description"

    .line 316
    .line 317
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mDescription:Ljava/lang/String;

    .line 322
    .line 323
    const-string v0, "bypass_recommended_size_limit"

    .line 324
    .line 325
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    iput v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mBypassRecommendedSizeLimit:I

    .line 334
    .line 335
    monitor-enter p0

    .line 336
    :try_start_0
    const-string v0, "control"

    .line 337
    .line 338
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;->getInt(Ljava/lang/String;)Ljava/lang/Integer;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 343
    .line 344
    .line 345
    move-result v0

    .line 346
    iput v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mControl:I

    .line 347
    .line 348
    monitor-exit p0

    .line 349
    return-void

    .line 350
    :catchall_0
    move-exception p1

    .line 351
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 352
    throw p1
.end method
