.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static volatile result:Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;


# instance fields
.field private mDeleteCountInCatch:I

.field private mFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

.field private tag:Ljava/lang/String;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "FilterRootFolderResult"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->tag:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method private ChangeMusicFromCatch(Ljava/util/List;Ljava/lang/String;I)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;",
            ">;",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 24
    .line 25
    invoke-direct {p0, v3, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->startToChangeMusicCount(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_1
    return-object v1

    .line 41
    :cond_2
    return-object v0
.end method

.method private deleteFileFromCatch(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->getFolder()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->startDeleteFileFromCatch(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iput-object p2, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 10
    .line 11
    return-object p1
.end method

.method public static getInstances()Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->result:Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->result:Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->result:Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->result:Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 27
    .line 28
    return-object v0
.end method

.method private parseFolderArray(Lorg/json/JSONArray;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONArray;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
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
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lorg/json/JSONObject;

    .line 18
    .line 19
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->stringToFolder(Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-object v0
.end method

.method private readData(Ljava/io/File;)Ljava/lang/StringBuilder;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/InputStreamReader;

    .line 3
    .line 4
    new-instance v2, Ljava/io/FileInputStream;

    .line 5
    .line 6
    invoke-direct {v2, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    .line 11
    .line 12
    const/16 p1, 0x400

    .line 13
    .line 14
    :try_start_1
    new-array p1, p1, [C

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    :goto_0
    invoke-virtual {v1, p1}, Ljava/io/Reader;->read([C)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/4 v4, -0x1

    .line 26
    if-eq v3, v4, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append([C)Ljava/lang/StringBuilder;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    move-object v0, v1

    .line 34
    goto :goto_4

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_2

    .line 37
    :cond_0
    :try_start_2
    invoke-virtual {v1}, Ljava/io/InputStreamReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catch_1
    move-exception p1

    .line 42
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :goto_1
    return-object v2

    .line 46
    :catchall_1
    move-exception p1

    .line 47
    goto :goto_4

    .line 48
    :catch_2
    move-exception p1

    .line 49
    move-object v1, v0

    .line 50
    :goto_2
    :try_start_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 51
    .line 52
    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    :try_start_4
    invoke-virtual {v1}, Ljava/io/InputStreamReader;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 56
    .line 57
    .line 58
    goto :goto_3

    .line 59
    :catch_3
    move-exception p1

    .line 60
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    :goto_3
    return-object v0

    .line 64
    :goto_4
    if-eqz v0, :cond_2

    .line 65
    .line 66
    :try_start_5
    invoke-virtual {v0}, Ljava/io/InputStreamReader;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 67
    .line 68
    .line 69
    goto :goto_5

    .line 70
    :catch_4
    move-exception v0

    .line 71
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    :goto_5
    throw p1
.end method

.method private startDeleteFileFromCatch(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_2

    .line 18
    .line 19
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 24
    .line 25
    iget-object v4, v3, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-nez v4, :cond_0

    .line 32
    .line 33
    invoke-direct {p0, v3, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->deleteFileFromCatch(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->getFolder()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    if-nez v4, :cond_1

    .line 46
    .line 47
    iget v3, v3, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 48
    .line 49
    iput v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mDeleteCountInCatch:I

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget v4, v3, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 53
    .line 54
    iget v3, v3, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 55
    .line 56
    add-int/2addr v4, v3

    .line 57
    iput v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mDeleteCountInCatch:I

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_3

    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_3
    return-object v1

    .line 68
    :cond_4
    return-object v0
.end method

.method private startToChangeMusicCount(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->getFolder()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->ChangeMusicFromCatch(Ljava/util/List;Ljava/lang/String;I)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 10
    .line 11
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    iget p2, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 20
    .line 21
    sub-int/2addr p2, p3

    .line 22
    iput p2, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 23
    .line 24
    :cond_0
    return-object p1
.end method

.method private stringToFolder(Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "audioCount"

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iput v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 19
    .line 20
    :cond_0
    const-string v1, "audioCountIncludingChildren"

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iput v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 33
    .line 34
    :cond_1
    const-string v1, "path"

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 47
    .line 48
    :cond_2
    const-string v1, "folder"

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_3

    .line 55
    .line 56
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->parseFolderArray(Lorg/json/JSONArray;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 65
    .line 66
    :cond_3
    return-object v0
.end method

.method private toChangeMmusicCount(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/util/ArrayList;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    invoke-direct {p0, p1, v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->startToChangeMusicCount(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method


# virtual methods
.method public deleteFilteFolder(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getFilterRootFolder()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const-string p1, "FileterRootFolderResult"

    .line 16
    .line 17
    const-string v0, "Get filter root folder is null"

    .line 18
    .line 19
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->deleteFileFromCatch(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getNeedtoChangeMusicCountPath(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mDeleteCountInCatch:I

    .line 32
    .line 33
    invoke-direct {p0, v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->toChangeMmusicCount(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/util/ArrayList;I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public getFilterRootFolder()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    new-instance v0, Ljava/io/File;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "filestructure.txt"

    .line 20
    .line 21
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x0

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    return-object v2

    .line 32
    :cond_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->readData(Ljava/io/File;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-direct {v1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->stringToFolder(Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception v0

    .line 55
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    return-object v2

    .line 60
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 61
    .line 62
    return-object v0
.end method

.method public getNeedtoChangeMusicCountPath(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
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
    new-instance v1, Ljava/io/File;

    .line 7
    .line 8
    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string p1, "/"

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public reFreshFilterRootFolder()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getFilterRootFolder()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->mFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 9
    .line 10
    return-void
.end method
