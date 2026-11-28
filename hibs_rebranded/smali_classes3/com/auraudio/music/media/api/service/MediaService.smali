.class public Lcom/auraudio/music/media/api/service/MediaService;
.super Lcom/auraudio/music/media/api/service/BaseService;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/api/service/MediaService$InstanceHolder;,
        Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private localContentChangedAt:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/media/api/service/BaseService;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/service/MediaService$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/api/service/MediaService;-><init>()V

    return-void
.end method

.method public static synthetic a(Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/media/api/service/MediaService;->lambda$addToNext$0(Ljava/util/List;)V

    return-void
.end method

.method public static synthetic b(Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/media/api/service/MediaService;->lambda$addToQueue$1(Ljava/util/List;)V

    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/media/api/service/MediaService;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService$InstanceHolder;->access$100()Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static synthetic lambda$addToNext$0(Ljava/util/List;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getTopActivity()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/OptionMenuUtils;->insertNextPlayToWaitPlaySongList(Landroid/content/Context;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static synthetic lambda$addToQueue$1(Ljava/util/List;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/OptionMenuUtils;->addToWaitPlaySongList(Landroid/content/Context;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public addToNext(Ljava/lang/String;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "|start:"

    .line 4
    .line 5
    invoke-virtual {p1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, -0x1

    .line 10
    if-eq v2, v3, :cond_0

    .line 11
    .line 12
    add-int/lit8 v3, v2, 0x7

    .line 13
    .line 14
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-string v3, "0"

    .line 24
    .line 25
    :goto_0
    new-instance v2, Lcom/activeandroid/query/Select;

    .line 26
    .line 27
    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 28
    .line 29
    .line 30
    const-class v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 31
    .line 32
    invoke-virtual {v2, v4}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    const-string v3, "Path = ?"

    .line 43
    .line 44
    new-array v0, v0, [Ljava/lang/Object;

    .line 45
    .line 46
    aput-object p1, v0, v1

    .line 47
    .line 48
    invoke-virtual {v2, v3, v0}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const-string v4, "Path = ? AND StartLocation = ?"

    .line 53
    .line 54
    const/4 v5, 0x2

    .line 55
    new-array v5, v5, [Ljava/lang/Object;

    .line 56
    .line 57
    aput-object p1, v5, v1

    .line 58
    .line 59
    aput-object v3, v5, v0

    .line 60
    .line 61
    invoke-virtual {v2, v4, v5}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 62
    .line 63
    .line 64
    :goto_1
    invoke-virtual {v2}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 69
    .line 70
    new-instance v0, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 76
    .line 77
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 78
    .line 79
    .line 80
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    new-instance p1, Lcom/auraudio/music/media/api/service/c;

    .line 84
    .line 85
    invoke-direct {p1, v0}, Lcom/auraudio/music/media/api/service/c;-><init>(Ljava/util/List;)V

    .line 86
    .line 87
    .line 88
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 89
    .line 90
    .line 91
    const/4 p1, 0x0

    .line 92
    return-object p1
.end method

.method public addToQueue(Ljava/lang/String;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "|start:"

    .line 4
    .line 5
    invoke-virtual {p1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, -0x1

    .line 10
    if-eq v2, v3, :cond_0

    .line 11
    .line 12
    add-int/lit8 v3, v2, 0x7

    .line 13
    .line 14
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-string v3, "0"

    .line 24
    .line 25
    :goto_0
    new-instance v2, Lcom/activeandroid/query/Select;

    .line 26
    .line 27
    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 28
    .line 29
    .line 30
    const-class v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 31
    .line 32
    invoke-virtual {v2, v4}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    const-string v3, "Path = ?"

    .line 43
    .line 44
    new-array v0, v0, [Ljava/lang/Object;

    .line 45
    .line 46
    aput-object p1, v0, v1

    .line 47
    .line 48
    invoke-virtual {v2, v3, v0}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const-string v4, "Path = ? AND StartLocation = ?"

    .line 53
    .line 54
    const/4 v5, 0x2

    .line 55
    new-array v5, v5, [Ljava/lang/Object;

    .line 56
    .line 57
    aput-object p1, v5, v1

    .line 58
    .line 59
    aput-object v3, v5, v0

    .line 60
    .line 61
    invoke-virtual {v2, v4, v5}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 62
    .line 63
    .line 64
    :goto_1
    invoke-virtual {v2}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 69
    .line 70
    new-instance v0, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 76
    .line 77
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 78
    .line 79
    .line 80
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    new-instance p1, Lcom/auraudio/music/media/api/service/b;

    .line 84
    .line 85
    invoke-direct {p1, v0}, Lcom/auraudio/music/media/api/service/b;-><init>(Ljava/util/List;)V

    .line 86
    .line 87
    .line 88
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 89
    .line 90
    .line 91
    const/4 p1, 0x0

    .line 92
    return-object p1
.end method

.method public getAlbumArtistSongList(Ljava/lang/String;II)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 3
    .line 4
    invoke-direct {v1}, Lcom/activeandroid/query/Select;-><init>()V

    .line 5
    .line 6
    .line 7
    const-class v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "AlbumArtist = ?"

    .line 14
    .line 15
    new-array v3, v0, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    aput-object p1, v3, v4

    .line 19
    .line 20
    invoke-virtual {v1, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v1, "disk_no,track_no,Ascii_Name ASC"

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p3}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sub-int/2addr p2, v0

    .line 35
    mul-int p2, p2, p3

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Lcom/activeandroid/query/From;->offset(I)Lcom/activeandroid/query/From;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance p2, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string p3, "audioItems"

    .line 51
    .line 52
    invoke-interface {p2, p3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    return-object p2
.end method

.method public getAlbumArtists(II)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2, p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAlbumArtists(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lcom/auraudio/music/media/api/service/MediaService$4;

    .line 21
    .line 22
    invoke-direct {p2, p0, v1, v0}, Lcom/auraudio/music/media/api/service/MediaService$4;-><init>(Lcom/auraudio/music/media/api/service/MediaService;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 26
    .line 27
    .line 28
    :try_start_0
    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 29
    .line 30
    const-wide/16 v2, 0xa

    .line 31
    .line 32
    invoke-virtual {v0, v2, v3, p1}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 33
    .line 34
    .line 35
    move-result p1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    return-object v1

    .line 39
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 40
    .line 41
    const-string p2, "timeout"

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :catch_0
    move-exception p1

    .line 48
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p2}, Ljava/lang/Thread;->interrupt()V

    .line 53
    .line 54
    .line 55
    new-instance p2, Ljava/lang/RuntimeException;

    .line 56
    .line 57
    const-string v0, "Interrupted while waiting"

    .line 58
    .line 59
    invoke-direct {p2, v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    throw p2
.end method

.method public getAlbumOnlineCover(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, ""

    .line 6
    .line 7
    if-nez v0, :cond_6

    .line 8
    .line 9
    const-string v0, "audio-meta-file://"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    goto/16 :goto_3

    .line 18
    .line 19
    :cond_0
    new-instance p1, Lcom/activeandroid/query/Select;

    .line 20
    .line 21
    invoke-direct {p1}, Lcom/activeandroid/query/Select;-><init>()V

    .line 22
    .line 23
    .line 24
    const-class v0, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, "~!@#$%"

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v2, 0x1

    .line 48
    new-array v2, v2, [Ljava/lang/Object;

    .line 49
    .line 50
    const/4 v3, 0x0

    .line 51
    aput-object v0, v2, v3

    .line 52
    .line 53
    const-string v0, "Name LIKE ?"

    .line 54
    .line 55
    invoke-virtual {p1, v0, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 64
    .line 65
    if-nez p1, :cond_1

    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_1
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 69
    .line 70
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p2, v0, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {}, La5/b;->c()La5/b;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p2, v0}, La5/b;->f(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    if-eqz p2, :cond_2

    .line 84
    .line 85
    iget-object p2, p2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    goto :goto_2

    .line 90
    :cond_2
    move-object p2, v1

    .line 91
    :goto_0
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_3

    .line 96
    .line 97
    iget-object p2, p1, Lcom/auraudio/music/smartplayer/meta/Album;->coverAudioPath:Ljava/lang/String;

    .line 98
    .line 99
    :cond_3
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1, p2}, LH5/e;->f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-eqz p1, :cond_6

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    if-nez p2, :cond_6

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    const-string v0, "http://"

    .line 124
    .line 125
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    if-nez p2, :cond_5

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    const-string v0, "https://"

    .line 136
    .line 137
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    if-eqz p2, :cond_4

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_4
    return-object v1

    .line 145
    :cond_5
    :goto_1
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 149
    return-object p1

    .line 150
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    :cond_6
    :goto_3
    return-object v1
.end method

.method public getAlbumSongList(JII)Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    new-instance v2, Lcom/activeandroid/query/Select;

    .line 4
    .line 5
    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 6
    .line 7
    .line 8
    const-class v3, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 9
    .line 10
    invoke-virtual {v2, v3}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-array p2, v1, [Ljava/lang/Object;

    .line 19
    .line 20
    aput-object p1, p2, v0

    .line 21
    .line 22
    const-string p1, "_id=?"

    .line 23
    .line 24
    invoke-virtual {v2, p1, p2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 33
    .line 34
    new-instance p2, Lcom/activeandroid/query/Select;

    .line 35
    .line 36
    invoke-direct {p2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 37
    .line 38
    .line 39
    const-class v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 40
    .line 41
    invoke-virtual {p2, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/Album;->name:Ljava/lang/String;

    .line 46
    .line 47
    new-array v3, v1, [Ljava/lang/Object;

    .line 48
    .line 49
    aput-object v2, v3, v0

    .line 50
    .line 51
    const-string v2, "Album = ?"

    .line 52
    .line 53
    invoke-virtual {p2, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    const-string v2, "disk_no,track_no,Ascii_Name ASC"

    .line 58
    .line 59
    invoke-virtual {p2, v2}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p2, p4}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    sub-int/2addr p3, v1

    .line 68
    mul-int p3, p3, p4

    .line 69
    .line 70
    invoke-virtual {p2, p3}, Lcom/activeandroid/query/From;->offset(I)Lcom/activeandroid/query/From;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {p2}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-eqz p2, :cond_0

    .line 79
    .line 80
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    if-nez p3, :cond_0

    .line 85
    .line 86
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    check-cast p3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 91
    .line 92
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    const-string p3, ""

    .line 96
    .line 97
    :goto_0
    new-instance p4, Ljava/util/HashMap;

    .line 98
    .line 99
    invoke-direct {p4}, Ljava/util/HashMap;-><init>()V

    .line 100
    .line 101
    .line 102
    const-string v0, "artist"

    .line 103
    .line 104
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    .line 105
    .line 106
    invoke-interface {p4, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    const-string v0, "year"

    .line 110
    .line 111
    invoke-interface {p4, v0, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    const-string p3, "name"

    .line 115
    .line 116
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/Album;->name:Ljava/lang/String;

    .line 117
    .line 118
    invoke-interface {p4, p3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    const-string p1, "audioItems"

    .line 122
    .line 123
    invoke-interface {p4, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    return-object p4
.end method

.method public getAlbums(II)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2, p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAlbums(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lcom/auraudio/music/media/api/service/MediaService$2;

    .line 21
    .line 22
    invoke-direct {p2, p0, v1, v0}, Lcom/auraudio/music/media/api/service/MediaService$2;-><init>(Lcom/auraudio/music/media/api/service/MediaService;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 26
    .line 27
    .line 28
    :try_start_0
    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 29
    .line 30
    const-wide/16 v2, 0xa

    .line 31
    .line 32
    invoke-virtual {v0, v2, v3, p1}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 33
    .line 34
    .line 35
    move-result p1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    return-object v1

    .line 39
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 40
    .line 41
    const-string p2, "timeout"

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :catch_0
    move-exception p1

    .line 48
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p2}, Ljava/lang/Thread;->interrupt()V

    .line 53
    .line 54
    .line 55
    new-instance p2, Ljava/lang/RuntimeException;

    .line 56
    .line 57
    const-string v0, "Interrupted while waiting"

    .line 58
    .line 59
    invoke-direct {p2, v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    throw p2
.end method

.method public getArtistSongList(Ljava/lang/String;II)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 3
    .line 4
    invoke-direct {v1}, Lcom/activeandroid/query/Select;-><init>()V

    .line 5
    .line 6
    .line 7
    const-class v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "Artist = ?"

    .line 14
    .line 15
    new-array v3, v0, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    aput-object p1, v3, v4

    .line 19
    .line 20
    invoke-virtual {v1, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v1, "disk_no,track_no,Ascii_Name ASC"

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p3}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sub-int/2addr p2, v0

    .line 35
    mul-int p2, p2, p3

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Lcom/activeandroid/query/From;->offset(I)Lcom/activeandroid/query/From;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance p2, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string p3, "audioItems"

    .line 51
    .line 52
    invoke-interface {p2, p3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    return-object p2
.end method

.method public getArtists(II)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2, p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getArtists(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lcom/auraudio/music/media/api/service/MediaService$3;

    .line 21
    .line 22
    invoke-direct {p2, p0, v1, v0}, Lcom/auraudio/music/media/api/service/MediaService$3;-><init>(Lcom/auraudio/music/media/api/service/MediaService;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 26
    .line 27
    .line 28
    :try_start_0
    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 29
    .line 30
    const-wide/16 v2, 0xa

    .line 31
    .line 32
    invoke-virtual {v0, v2, v3, p1}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 33
    .line 34
    .line 35
    move-result p1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    return-object v1

    .line 39
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 40
    .line 41
    const-string p2, "timeout"

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :catch_0
    move-exception p1

    .line 48
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p2}, Ljava/lang/Thread;->interrupt()V

    .line 53
    .line 54
    .line 55
    new-instance p2, Ljava/lang/RuntimeException;

    .line 56
    .line 57
    const-string v0, "Interrupted while waiting"

    .line 58
    .line 59
    invoke-direct {p2, v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    throw p2
.end method

.method public getAudioCover(J)Ljava/io/InputStream;
    .locals 2

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const/4 p2, 0x1

    .line 17
    new-array p2, p2, [Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p1, p2, v1

    .line 21
    .line 22
    const-string p1, "_id=?"

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 33
    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    return-object p1

    .line 38
    :cond_0
    new-instance p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 39
    .line 40
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 41
    .line 42
    .line 43
    new-instance p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 44
    .line 45
    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/service/MediaService;->loadCover(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/io/InputStream;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1
.end method

.method public getCurrentCover()Ljava/io/InputStream;
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    :try_start_0
    new-instance v2, Lcom/auraudio/music/musicinfofetchermaster/glide/a;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->b(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-direct {v2, v0, v3}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LK5/g;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->n(LI2/p;)Ljava/io/InputStream;

    .line 29
    .line 30
    .line 31
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    return-object v0

    .line 33
    :catch_0
    move-exception v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 35
    .line 36
    .line 37
    return-object v1
.end method

.method public getGenreSongList(Ljava/lang/String;II)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 3
    .line 4
    invoke-direct {v1}, Lcom/activeandroid/query/Select;-><init>()V

    .line 5
    .line 6
    .line 7
    const-class v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "Style = ?"

    .line 14
    .line 15
    new-array v3, v0, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    aput-object p1, v3, v4

    .line 19
    .line 20
    invoke-virtual {v1, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v1, "disk_no,track_no,Ascii_Name ASC"

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p3}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sub-int/2addr p2, v0

    .line 35
    mul-int p2, p2, p3

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Lcom/activeandroid/query/From;->offset(I)Lcom/activeandroid/query/From;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance p2, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string p3, "audioItems"

    .line 51
    .line 52
    invoke-interface {p2, p3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    return-object p2
.end method

.method public getGenres(II)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2, p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getStyles(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lcom/auraudio/music/media/api/service/MediaService$5;

    .line 21
    .line 22
    invoke-direct {p2, p0, v1, v0}, Lcom/auraudio/music/media/api/service/MediaService$5;-><init>(Lcom/auraudio/music/media/api/service/MediaService;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 26
    .line 27
    .line 28
    :try_start_0
    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 29
    .line 30
    const-wide/16 v2, 0xa

    .line 31
    .line 32
    invoke-virtual {v0, v2, v3, p1}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 33
    .line 34
    .line 35
    move-result p1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    return-object v1

    .line 39
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 40
    .line 41
    const-string p2, "timeout"

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :catch_0
    move-exception p1

    .line 48
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p2}, Ljava/lang/Thread;->interrupt()V

    .line 53
    .line 54
    .line 55
    new-instance p2, Ljava/lang/RuntimeException;

    .line 56
    .line 57
    const-string v0, "Interrupted while waiting"

    .line 58
    .line 59
    invoke-direct {p2, v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    throw p2
.end method

.method public getLocalContentChangedAt()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/media/api/service/MediaService;->localContentChangedAt:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSongInfo(Ljava/lang/String;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    const-string v2, "|start:"

    .line 13
    .line 14
    invoke-virtual {p1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, -0x1

    .line 19
    if-eq v2, v3, :cond_1

    .line 20
    .line 21
    add-int/lit8 v3, v2, 0x7

    .line 22
    .line 23
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const-string v3, "0"

    .line 33
    .line 34
    :goto_0
    new-instance v2, Lcom/activeandroid/query/Select;

    .line 35
    .line 36
    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 37
    .line 38
    .line 39
    const-class v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 40
    .line 41
    invoke-virtual {v2, v4}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_2

    .line 50
    .line 51
    const-string v3, "Path = ?"

    .line 52
    .line 53
    new-array v0, v0, [Ljava/lang/Object;

    .line 54
    .line 55
    aput-object p1, v0, v1

    .line 56
    .line 57
    invoke-virtual {v2, v3, v0}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    const-string v4, "Path = ? AND StartLocation = ?"

    .line 62
    .line 63
    const/4 v5, 0x2

    .line 64
    new-array v5, v5, [Ljava/lang/Object;

    .line 65
    .line 66
    aput-object p1, v5, v1

    .line 67
    .line 68
    aput-object v3, v5, v0

    .line 69
    .line 70
    invoke-virtual {v2, v4, v5}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 71
    .line 72
    .line 73
    :goto_1
    invoke-virtual {v2}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    return-object p1

    .line 78
    :cond_3
    :goto_2
    const/4 p1, 0x0

    .line 79
    return-object p1
.end method

.method public getSongs(II)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2, p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAudios(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lcom/auraudio/music/media/api/service/MediaService$1;

    .line 21
    .line 22
    invoke-direct {p2, p0, v1, v0}, Lcom/auraudio/music/media/api/service/MediaService$1;-><init>(Lcom/auraudio/music/media/api/service/MediaService;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 26
    .line 27
    .line 28
    :try_start_0
    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 29
    .line 30
    const-wide/16 v2, 0xa

    .line 31
    .line 32
    invoke-virtual {v0, v2, v3, p1}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 33
    .line 34
    .line 35
    move-result p1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    return-object v1

    .line 39
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 40
    .line 41
    const-string p2, "timeout"

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :catch_0
    move-exception p1

    .line 48
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p2}, Ljava/lang/Thread;->interrupt()V

    .line 53
    .line 54
    .line 55
    new-instance p2, Ljava/lang/RuntimeException;

    .line 56
    .line 57
    const-string v0, "Interrupted while waiting"

    .line 58
    .line 59
    invoke-direct {p2, v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    throw p2
.end method

.method public loadAlbumArtistCover(Ljava/lang/String;Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;)V
    .locals 7

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "name=?"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v3, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    aput-object p1, v3, v4

    .line 19
    .line 20
    invoke-virtual {v0, v1, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const v0, 0x7f080491

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {p2, p1}, Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;->onSuccess(Ljava/io/InputStream;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 52
    .line 53
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 54
    .line 55
    .line 56
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v3, "AlbumArtist=?"

    .line 63
    .line 64
    new-array v5, v2, [Ljava/lang/Object;

    .line 65
    .line 66
    aput-object p1, v5, v4

    .line 67
    .line 68
    invoke-virtual {v0, v3, v5}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const-string v3, "disk_no,track_no,Ascii_Name ASC"

    .line 73
    .line 74
    invoke-virtual {v0, v3}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 83
    .line 84
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 85
    .line 86
    invoke-direct {v3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 87
    .line 88
    .line 89
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 90
    .line 91
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;-><init>()V

    .line 92
    .line 93
    .line 94
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->name:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {}, La5/a;->c()La5/a;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v5, v0}, La5/a;->f(Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-eqz v0, :cond_1

    .line 105
    .line 106
    new-instance v5, Lcom/activeandroid/query/Select;

    .line 107
    .line 108
    invoke-direct {v5}, Lcom/activeandroid/query/Select;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    const-string v5, "Path=?"

    .line 116
    .line 117
    new-array v6, v2, [Ljava/lang/Object;

    .line 118
    .line 119
    iget-object v0, v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 120
    .line 121
    aput-object v0, v6, v4

    .line 122
    .line 123
    invoke-virtual {v1, v5, v6}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    if-eqz v0, :cond_1

    .line 132
    .line 133
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-nez v1, :cond_1

    .line 138
    .line 139
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 140
    .line 141
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 146
    .line 147
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 148
    .line 149
    .line 150
    move-object v3, v1

    .line 151
    goto :goto_0

    .line 152
    :catchall_0
    move-exception v0

    .line 153
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    :cond_1
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 157
    .line 158
    invoke-direct {v0, v3, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 159
    .line 160
    .line 161
    invoke-static {p1}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->isServerCover(Ljava/lang/String;)Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-eqz v1, :cond_2

    .line 166
    .line 167
    invoke-static {p1}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->getCoverConfig(Ljava/lang/String;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-interface {p2, p1}, Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;->onRedirect(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :cond_2
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    :try_start_1
    new-instance v0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;

    .line 180
    .line 181
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->b(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-direct {v0, p1, v1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LK5/g;)V

    .line 186
    .line 187
    .line 188
    const/4 p1, 0x0

    .line 189
    invoke-virtual {v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->n(LI2/p;)Ljava/io/InputStream;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-interface {p2, p1}, Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;->onSuccess(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 194
    .line 195
    .line 196
    goto :goto_1

    .line 197
    :catch_0
    move-exception p1

    .line 198
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 199
    .line 200
    .line 201
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    const v0, 0x7f080490

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-interface {p2, p1}, Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;->onSuccess(Ljava/io/InputStream;)V

    .line 217
    .line 218
    .line 219
    :goto_1
    return-void
.end method

.method public loadAlbumCover(JLcom/auraudio/music/media/api/service/MediaService$OnLoadCover;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const/4 p2, 0x1

    .line 17
    new-array p2, p2, [Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p1, p2, v1

    .line 21
    .line 22
    const-string p1, "_id=?"

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 33
    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const p2, 0x7f08048f

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {p3, p1}, Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;->onSuccess(Ljava/io/InputStream;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    :try_start_0
    new-instance p2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 56
    .line 57
    invoke-direct {p2}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 58
    .line 59
    .line 60
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/Album;->name:Ljava/lang/String;

    .line 61
    .line 62
    iput-object v0, p2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {}, La5/b;->c()La5/b;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0, p2}, La5/b;->f(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    if-eqz p2, :cond_1

    .line 73
    .line 74
    iget-object p2, p2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :catchall_0
    move-exception p2

    .line 78
    goto :goto_1

    .line 79
    :cond_1
    const-string p2, ""

    .line 80
    .line 81
    :goto_0
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_2

    .line 86
    .line 87
    iget-object p2, p1, Lcom/auraudio/music/smartplayer/meta/Album;->coverAudioPath:Ljava/lang/String;

    .line 88
    .line 89
    :cond_2
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0, p2}, LH5/e;->f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    if-eqz p2, :cond_4

    .line 98
    .line 99
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_4

    .line 108
    .line 109
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const-string v1, "http://"

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_3

    .line 120
    .line 121
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    const-string v0, "https://"

    .line 126
    .line 127
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 128
    .line 129
    .line 130
    :cond_3
    return-void

    .line 131
    :goto_1
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    :cond_4
    iget-object p2, p1, Lcom/auraudio/music/smartplayer/meta/Album;->name:Ljava/lang/String;

    .line 135
    .line 136
    invoke-static {p2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {p2, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    new-instance v0, Lcom/auraudio/music/media/api/service/MediaService$8;

    .line 149
    .line 150
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/media/api/service/MediaService$8;-><init>(Lcom/auraudio/music/media/api/service/MediaService;Lcom/auraudio/music/smartplayer/meta/Album;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p2, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    new-instance v0, Lcom/auraudio/music/media/api/service/MediaService$7;

    .line 158
    .line 159
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/media/api/service/MediaService$7;-><init>(Lcom/auraudio/music/media/api/service/MediaService;Lcom/auraudio/music/smartplayer/meta/Album;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p2, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    new-instance p2, Lcom/auraudio/music/media/api/service/MediaService$6;

    .line 175
    .line 176
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/media/api/service/MediaService$6;-><init>(Lcom/auraudio/music/media/api/service/MediaService;Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lja/I;)V

    .line 180
    .line 181
    .line 182
    return-void
.end method

.method public loadArtistCover(Ljava/lang/String;Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;)V
    .locals 7

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "name=?"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v3, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    aput-object p1, v3, v4

    .line 19
    .line 20
    invoke-virtual {v0, v1, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const v0, 0x7f080491

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {p2, p1}, Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;->onSuccess(Ljava/io/InputStream;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 52
    .line 53
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 54
    .line 55
    .line 56
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v3, "Artist=?"

    .line 63
    .line 64
    new-array v5, v2, [Ljava/lang/Object;

    .line 65
    .line 66
    aput-object p1, v5, v4

    .line 67
    .line 68
    invoke-virtual {v0, v3, v5}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const-string v3, "disk_no,track_no,Ascii_Name ASC"

    .line 73
    .line 74
    invoke-virtual {v0, v3}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 83
    .line 84
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 85
    .line 86
    invoke-direct {v3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 87
    .line 88
    .line 89
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/ArtistConfigModel;

    .line 90
    .line 91
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/ArtistConfigModel;-><init>()V

    .line 92
    .line 93
    .line 94
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/ArtistConfigModel;->name:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {}, La5/c;->c()La5/c;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v5, v0}, La5/c;->f(Lcom/auraudio/music/database/entity/local/ArtistConfigModel;)Lcom/auraudio/music/database/entity/local/ArtistConfigModel;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-eqz v0, :cond_1

    .line 105
    .line 106
    new-instance v5, Lcom/activeandroid/query/Select;

    .line 107
    .line 108
    invoke-direct {v5}, Lcom/activeandroid/query/Select;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    const-string v5, "Path=?"

    .line 116
    .line 117
    new-array v6, v2, [Ljava/lang/Object;

    .line 118
    .line 119
    iget-object v0, v0, Lcom/auraudio/music/database/entity/local/ArtistConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 120
    .line 121
    aput-object v0, v6, v4

    .line 122
    .line 123
    invoke-virtual {v1, v5, v6}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    if-eqz v0, :cond_1

    .line 132
    .line 133
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-nez v1, :cond_1

    .line 138
    .line 139
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 140
    .line 141
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 146
    .line 147
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 148
    .line 149
    .line 150
    move-object v3, v1

    .line 151
    goto :goto_0

    .line 152
    :catchall_0
    move-exception v0

    .line 153
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    :cond_1
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 157
    .line 158
    invoke-direct {v0, v3, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 159
    .line 160
    .line 161
    invoke-static {p1}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->isServerCover(Ljava/lang/String;)Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-eqz v1, :cond_2

    .line 166
    .line 167
    invoke-static {p1}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->getCoverConfig(Ljava/lang/String;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-interface {p2, p1}, Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;->onRedirect(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :cond_2
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    :try_start_1
    new-instance v0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;

    .line 180
    .line 181
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->b(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-direct {v0, p1, v1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LK5/g;)V

    .line 186
    .line 187
    .line 188
    const/4 p1, 0x0

    .line 189
    invoke-virtual {v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->n(LI2/p;)Ljava/io/InputStream;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-interface {p2, p1}, Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;->onSuccess(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 194
    .line 195
    .line 196
    goto :goto_1

    .line 197
    :catch_0
    move-exception p1

    .line 198
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 199
    .line 200
    .line 201
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    const v0, 0x7f080490

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-interface {p2, p1}, Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;->onSuccess(Ljava/io/InputStream;)V

    .line 217
    .line 218
    .line 219
    :goto_1
    return-void
.end method

.method public loadCover(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/io/InputStream;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Lcom/auraudio/music/musicinfofetchermaster/glide/a;

    .line 3
    .line 4
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->b(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-direct {v1, p1, v2}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LK5/g;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->n(LI2/p;)Ljava/io/InputStream;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-object p1

    .line 16
    :catch_0
    move-exception p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public setLocalContentChangedAt(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/media/api/service/MediaService;->localContentChangedAt:J

    .line 2
    .line 3
    return-void
.end method
