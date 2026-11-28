.class public Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;,
        Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;,
        Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONObjectDataListener;,
        Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestBooleanDataListener;,
        Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;
    }
.end annotation


# static fields
.field public static ALBUM_ORDER_TYPE:Ljava/lang/String; = "1"

.field public static COLLECTION_ALBUM:I = 0x1

.field public static COLLECTION_TRACK:I = 0x2

.field public static TRACK_ORDER_TYPE:Ljava/lang/String; = "5"

.field private static collectTracks:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private static mInstance:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;


# instance fields
.field private mContext:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->collectTracks:Ljava/util/Set;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->reqRealUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200()Ljava/util/Set;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->collectTracks:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->mInstance:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->mInstance:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->mInstance:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->mInstance:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 27
    .line 28
    return-object v0
.end method

.method private getKey(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "/"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    array-length v1, v0

    .line 14
    if-lez v1, :cond_0

    .line 15
    .line 16
    new-instance p1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    array-length v1, v0

    .line 22
    add-int/lit8 v1, v1, -0x1

    .line 23
    .line 24
    aget-object v0, v0, v1

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->getEmail()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :cond_0
    return-object p1
.end method

.method private reqRealUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    new-instance v2, Ljava/net/URL;

    .line 4
    .line 5
    invoke-direct {v2, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Ljava/net/HttpURLConnection;

    .line 13
    .line 14
    const-string v3, "GET"

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 20
    .line 21
    .line 22
    const-string v3, "Accept-Charset"

    .line 23
    .line 24
    const-string v4, "UTF-8;"

    .line 25
    .line 26
    invoke-virtual {v2, v3, v4}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v3, "User-Agent"

    .line 30
    .line 31
    const-string v4, "Mozilla/5.0 (Windows; U; Windows NT 5.1; zh-CN; rv:1.9.2.8) Firefox/3.6.8"

    .line 32
    .line 33
    invoke-virtual {v2, v3, v4}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v3, "Referer"

    .line 37
    .line 38
    const-string v4, "http://zuidaima.com/"

    .line 39
    .line 40
    invoke-virtual {v2, v3, v4}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/net/URLConnection;->connect()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const/16 v4, 0x12e

    .line 51
    .line 52
    if-eq v3, v4, :cond_0

    .line 53
    .line 54
    const/16 v4, 0x12d

    .line 55
    .line 56
    if-eq v3, v4, :cond_0

    .line 57
    .line 58
    const/16 v4, 0xc8

    .line 59
    .line 60
    if-ne v3, v4, :cond_1

    .line 61
    .line 62
    :cond_0
    const-string p1, "Location"

    .line 63
    .line 64
    invoke-virtual {v2, p1}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/net/ProtocolException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3

    .line 68
    :try_start_1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_1

    .line 73
    .line 74
    const-string v3, "location"

    .line 75
    .line 76
    invoke-virtual {v2, v3}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    goto :goto_0

    .line 81
    :catch_0
    move-exception v2

    .line 82
    goto :goto_1

    .line 83
    :catch_1
    move-exception v2

    .line 84
    goto :goto_2

    .line 85
    :catch_2
    move-exception v2

    .line 86
    goto :goto_3

    .line 87
    :cond_1
    :goto_0
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/net/ProtocolException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 88
    .line 89
    .line 90
    const/4 v1, 0x1

    .line 91
    goto :goto_4

    .line 92
    :catch_3
    move-exception v2

    .line 93
    move-object p1, v0

    .line 94
    goto :goto_1

    .line 95
    :catch_4
    move-exception v2

    .line 96
    move-object p1, v0

    .line 97
    goto :goto_2

    .line 98
    :catch_5
    move-exception v2

    .line 99
    move-object p1, v0

    .line 100
    goto :goto_3

    .line 101
    :goto_1
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    goto :goto_4

    .line 105
    :goto_2
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    goto :goto_4

    .line 109
    :goto_3
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    :goto_4
    if-nez v1, :cond_2

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_2
    move-object v0, p1

    .line 116
    :goto_5
    return-object v0
.end method


# virtual methods
.method public addCollectAlbumMusic(JILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, ""

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1, p3}, Lcom/auraudio/music/smartplayer/user/UserManager;->addCollectAlbumMusic(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/user/Call;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v7, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$6;

    .line 27
    .line 28
    move-object v1, v7

    .line 29
    move-object v2, p0

    .line 30
    move-object v3, p4

    .line 31
    move v4, p3

    .line 32
    move-wide v5, p1

    .line 33
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$6;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;IJ)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v0, v7}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public addOrDeleteMusicCollection(JZILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestBooleanDataListener;)V
    .locals 6

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    new-instance p3, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$9;

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    move-object v1, p0

    .line 7
    move-object v2, p5

    .line 8
    move v3, p4

    .line 9
    move-wide v4, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$9;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestBooleanDataListener;IJ)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1, p2, p4, p3}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->addCollectAlbumMusic(JILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p3, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$10;

    .line 18
    .line 19
    invoke-direct {p3, p0, p5}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$10;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestBooleanDataListener;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1, p2, p4, p3}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->deleteAlbumMusicCollection(JILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method

.method public addTrackToSongSheet(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->addTrackToSongSheet(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance p2, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$7;

    .line 10
    .line 11
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$7;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public buyAlbumMusicStatus(JLjava/lang/String;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONObjectDataListener;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p1, ""

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v0, p1, p3}, Lcom/auraudio/music/smartplayer/user/UserManager;->buyAlbumMusic(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance p2, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$5;

    .line 27
    .line 28
    invoke-direct {p2, p0, p4}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$5;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONObjectDataListener;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public deleteAlbumMusicCollection(JILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, ""

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1, p3}, Lcom/auraudio/music/smartplayer/user/UserManager;->deleteAlbumMusicCollection(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/user/Call;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v7, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$11;

    .line 27
    .line 28
    move-object v1, v7

    .line 29
    move-object v2, p0

    .line 30
    move-object v3, p4

    .line 31
    move v4, p3

    .line 32
    move-wide v5, p1

    .line 33
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$11;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;IJ)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v0, v7}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public getAlbumCollection(IILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "AlbumCollection"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->getEmail()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->mContext:Landroid/content/Context;

    .line 33
    .line 34
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_0

    .line 47
    .line 48
    if-eqz p3, :cond_0

    .line 49
    .line 50
    :try_start_0
    new-instance v2, Lorg/json/JSONArray;

    .line 51
    .line 52
    invoke-direct {v2, v1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {p3, v2}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;->onSuccess(Lorg/json/JSONArray;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catch_0
    move-exception v2

    .line 60
    invoke-interface {p3, v2}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;->onFail(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    :cond_0
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2, p1, p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->getAlbumCollection(II)Lcom/auraudio/music/smartplayer/user/Call;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance p2, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$3;

    .line 72
    .line 73
    invoke-direct {p2, p0, v1, p3, v0}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$3;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public getHiFiDownUrl(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->getHiFiPlayUrl(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$1;

    .line 10
    .line 11
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$1;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 12
    .line 13
    .line 14
    const/4 p2, 0x0

    .line 15
    invoke-interface {p1, p2, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public getHiFiPlayUrl(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "HiFiUrl"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getKey(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_0

    .line 37
    .line 38
    invoke-interface {p3, v1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;->onSuccess(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->getHiFiPlayUrl(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    new-instance v1, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    .line 51
    .line 52
    invoke-direct {v1, p0, p3, p2, v0}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;ZLjava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const/4 p2, 0x0

    .line 56
    invoke-interface {p1, p2, v1}, Lcom/auraudio/music/smartplayer/user/Call;->call(ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public getTrackCollection(IILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "TrackCollection"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->getEmail()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->mContext:Landroid/content/Context;

    .line 33
    .line 34
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_0

    .line 47
    .line 48
    if-eqz p3, :cond_0

    .line 49
    .line 50
    :try_start_0
    new-instance v2, Lorg/json/JSONArray;

    .line 51
    .line 52
    invoke-direct {v2, v1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {p3, v2}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;->onSuccess(Lorg/json/JSONArray;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catch_0
    move-exception v2

    .line 60
    invoke-interface {p3, v2}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;->onFail(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    :cond_0
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2, p1, p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->getTrackCollection(II)Lcom/auraudio/music/smartplayer/user/Call;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance p2, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$4;

    .line 72
    .line 73
    invoke-direct {p2, p0, v1, p3, v0}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$4;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public getTrackIsCollect(JLcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestBooleanDataListener;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p1, ""

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->getTrackIsCollect(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance p2, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$8;

    .line 27
    .line 28
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$8;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestBooleanDataListener;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public isFav(J)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->isLogin()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->collectTracks:Ljava/util/Set;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/Long;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 30
    .line 31
    .line 32
    move-result-wide v1

    .line 33
    cmp-long v3, v1, p1

    .line 34
    .line 35
    if-nez v3, :cond_0

    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    return p1
.end method
