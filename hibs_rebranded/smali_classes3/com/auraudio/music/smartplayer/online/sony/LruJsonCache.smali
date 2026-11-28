.class public Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;,
        Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;,
        Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;
    }
.end annotation


# static fields
.field private static final MAX_COUNT:I = 0x7fffffff

.field private static final MAX_SIZE:I = 0x2faf080

.field public static final TIME_DAY:I = 0x15180

.field public static final TIME_HOUR:I = 0xe10

.field private static mInstanceMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private mCache:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->mInstanceMap:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>(Ljava/io/File;JI)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/io/File;->mkdirs()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p2, Ljava/lang/RuntimeException;

    .line 24
    .line 25
    new-instance p3, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string p4, "can\'t make dirs in "

    .line 31
    .line 32
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p2

    .line 50
    :cond_1
    :goto_0
    new-instance v7, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 51
    .line 52
    const/4 v6, 0x0

    .line 53
    move-object v0, v7

    .line 54
    move-object v1, p0

    .line 55
    move-object v2, p1

    .line 56
    move-wide v3, p2

    .line 57
    move v5, p4

    .line 58
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;-><init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Ljava/io/File;JILcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;)V

    .line 59
    .line 60
    .line 61
    iput-object v7, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->mCache:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 62
    .line 63
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->mCache:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;
    .locals 1

    .line 1
    const-string v0, "cache"

    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object p0

    return-object p0
.end method

.method public static get(Landroid/content/Context;JI)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;
    .locals 2

    .line 5
    new-instance v0, Ljava/io/File;

    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object p0

    const-string v1, "cache"

    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 6
    invoke-static {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Ljava/io/File;JI)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object p0

    return-object p0
.end method

.method public static get(Landroid/content/Context;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;
    .locals 2

    .line 2
    new-instance v0, Ljava/io/File;

    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object p0

    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    const-wide/32 p0, 0x2faf080

    const v1, 0x7fffffff

    .line 3
    invoke-static {v0, p0, p1, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Ljava/io/File;JI)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object p0

    return-object p0
.end method

.method public static get(Ljava/io/File;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;
    .locals 3

    const-wide/32 v0, 0x2faf080

    const v2, 0x7fffffff

    .line 4
    invoke-static {p0, v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Ljava/io/File;JI)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object p0

    return-object p0
.end method

.method public static declared-synchronized get(Ljava/io/File;JI)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;
    .locals 4

    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    monitor-enter v0

    .line 7
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->mInstanceMap:Ljava/util/Map;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/io/File;->getAbsoluteFile()Ljava/io/File;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->myPid()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    if-nez v1, :cond_0

    .line 8
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;-><init>(Ljava/io/File;JI)V

    .line 9
    sget-object p1, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->mInstanceMap:Ljava/util/Map;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->myPid()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p1, p0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    .line 10
    :cond_0
    :goto_0
    monitor-exit v0

    return-object v1

    :goto_1
    monitor-exit v0

    throw p0
.end method

.method private static myPid()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "_"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method


# virtual methods
.method public clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->mCache:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;->access$1600(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public file(Ljava/lang/String;)Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->mCache:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;->access$200(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;Ljava/lang/String;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public getAsBinary(Ljava/lang/String;)[B
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->mCache:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 3
    .line 4
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;->access$500(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;Ljava/lang/String;)Ljava/io/File;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance v2, Ljava/io/RandomAccessFile;

    .line 16
    .line 17
    const-string v3, "r"

    .line 18
    .line 19
    invoke-direct {v2, v1, v3}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 20
    .line 21
    .line 22
    :try_start_1
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->length()J

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    long-to-int v1, v3

    .line 27
    new-array v1, v1, [B

    .line 28
    .line 29
    invoke-virtual {v2, v1}, Ljava/io/RandomAccessFile;->read([B)I

    .line 30
    .line 31
    .line 32
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$900([B)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$1000([B)[B

    .line 39
    .line 40
    .line 41
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    :try_start_2
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 43
    .line 44
    .line 45
    :catch_0
    return-object p1

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    move-object v0, v2

    .line 48
    goto :goto_1

    .line 49
    :catch_1
    move-exception p1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    :try_start_3
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 52
    .line 53
    .line 54
    :catch_2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :catchall_1
    move-exception p1

    .line 59
    goto :goto_1

    .line 60
    :catch_3
    move-exception p1

    .line 61
    move-object v2, v0

    .line 62
    :goto_0
    :try_start_4
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 63
    .line 64
    .line 65
    if-eqz v2, :cond_2

    .line 66
    .line 67
    :try_start_5
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 68
    .line 69
    .line 70
    :catch_4
    :cond_2
    return-object v0

    .line 71
    :goto_1
    if-eqz v0, :cond_3

    .line 72
    .line 73
    :try_start_6
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_5

    .line 74
    .line 75
    .line 76
    :catch_5
    :cond_3
    throw p1
.end method

.method public getAsBitmap(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsBinary(Ljava/lang/String;)[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsBinary(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$1200([B)Landroid/graphics/Bitmap;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public getAsDrawable(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsBinary(Ljava/lang/String;)[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsBinary(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$1200([B)Landroid/graphics/Bitmap;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$1400(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public getAsJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    .line 6
    .line 7
    invoke-direct {v0, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    return-object v0

    .line 11
    :catch_0
    const/4 p1, 0x0

    .line 12
    return-object p1
.end method

.method public getAsJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 1

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public getAsJSONObject(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult<",
            "Lorg/json/JSONObject;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$8;

    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$8;-><init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V

    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsStringSync(Ljava/lang/String;Lja/J;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V

    return-void
.end method

.method public getAsObject(Ljava/lang/String;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsBinary(Ljava/lang/String;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_4

    .line 7
    .line 8
    :try_start_0
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 11
    .line 12
    .line 13
    :try_start_1
    new-instance p1, Ljava/io/ObjectInputStream;

    .line 14
    .line 15
    invoke-direct {p1, v1}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 16
    .line 17
    .line 18
    :try_start_2
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 22
    :try_start_3
    invoke-virtual {v1}, Ljava/io/ByteArrayInputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception v1

    .line 27
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    :try_start_4
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :catch_1
    move-exception p1

    .line 35
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :goto_1
    return-object v0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_5

    .line 41
    :catch_2
    move-exception v2

    .line 42
    goto :goto_2

    .line 43
    :catchall_1
    move-exception p1

    .line 44
    move-object v3, v0

    .line 45
    move-object v0, p1

    .line 46
    move-object p1, v3

    .line 47
    goto :goto_5

    .line 48
    :catch_3
    move-exception v2

    .line 49
    move-object p1, v0

    .line 50
    goto :goto_2

    .line 51
    :catchall_2
    move-exception p1

    .line 52
    move-object v1, v0

    .line 53
    move-object v0, p1

    .line 54
    move-object p1, v1

    .line 55
    goto :goto_5

    .line 56
    :catch_4
    move-exception v2

    .line 57
    move-object p1, v0

    .line 58
    move-object v1, p1

    .line 59
    :goto_2
    :try_start_5
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 60
    .line 61
    .line 62
    if-eqz v1, :cond_0

    .line 63
    .line 64
    :try_start_6
    invoke-virtual {v1}, Ljava/io/ByteArrayInputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_5

    .line 65
    .line 66
    .line 67
    goto :goto_3

    .line 68
    :catch_5
    move-exception v1

    .line 69
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    :cond_0
    :goto_3
    if-eqz p1, :cond_1

    .line 73
    .line 74
    :try_start_7
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_6

    .line 75
    .line 76
    .line 77
    goto :goto_4

    .line 78
    :catch_6
    move-exception p1

    .line 79
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    :goto_4
    return-object v0

    .line 83
    :goto_5
    if-eqz v1, :cond_2

    .line 84
    .line 85
    :try_start_8
    invoke-virtual {v1}, Ljava/io/ByteArrayInputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_7

    .line 86
    .line 87
    .line 88
    goto :goto_6

    .line 89
    :catch_7
    move-exception v1

    .line 90
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    :goto_6
    if-eqz p1, :cond_3

    .line 94
    .line 95
    :try_start_9
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_8

    .line 96
    .line 97
    .line 98
    goto :goto_7

    .line 99
    :catch_8
    move-exception p1

    .line 100
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    :cond_3
    :goto_7
    throw v0

    .line 104
    :cond_4
    return-object v0
.end method

.method public getAsString(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->mCache:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;->access$500(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;Ljava/lang/String;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    return-object v2

    .line 15
    :cond_0
    :try_start_0
    new-instance v1, Ljava/io/BufferedReader;

    .line 16
    .line 17
    new-instance v3, Ljava/io/FileReader;

    .line 18
    .line 19
    invoke-direct {v3, v0}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v1, v3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 23
    .line 24
    .line 25
    :try_start_1
    const-string v0, ""

    .line 26
    .line 27
    :goto_0
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    new-instance v4, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    move-object v2, v1

    .line 51
    goto :goto_5

    .line 52
    :catch_0
    move-exception p1

    .line 53
    goto :goto_3

    .line 54
    :cond_1
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$600(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_2

    .line 59
    .line 60
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$700(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    :try_start_2
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catch_1
    move-exception v0

    .line 69
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    :goto_1
    return-object p1

    .line 73
    :cond_2
    :try_start_3
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :catch_2
    move-exception v0

    .line 78
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    :goto_2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    return-object v2

    .line 85
    :catchall_1
    move-exception p1

    .line 86
    goto :goto_5

    .line 87
    :catch_3
    move-exception p1

    .line 88
    move-object v1, v2

    .line 89
    :goto_3
    :try_start_4
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 90
    .line 91
    .line 92
    if-eqz v1, :cond_3

    .line 93
    .line 94
    :try_start_5
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 95
    .line 96
    .line 97
    goto :goto_4

    .line 98
    :catch_4
    move-exception p1

    .line 99
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    :goto_4
    return-object v2

    .line 103
    :goto_5
    if-eqz v2, :cond_4

    .line 104
    .line 105
    :try_start_6
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_5

    .line 106
    .line 107
    .line 108
    goto :goto_6

    .line 109
    :catch_5
    move-exception v0

    .line 110
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 111
    .line 112
    .line 113
    :cond_4
    :goto_6
    throw p1
.end method

.method public getAsStringAsyn(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$4;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$4;-><init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$2;

    .line 27
    .line 28
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$2;-><init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$3;

    .line 32
    .line 33
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$3;-><init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public getAsStringSync(Ljava/lang/String;Lja/J;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lja/J;",
            "Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$7;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$7;-><init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance p2, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$5;

    .line 23
    .line 24
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$5;-><init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V

    .line 25
    .line 26
    .line 27
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$6;

    .line 28
    .line 29
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$6;-><init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public put(Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 22
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$1100(Landroid/graphics/Bitmap;)[B

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;[B)V

    return-void
.end method

.method public put(Ljava/lang/String;Landroid/graphics/Bitmap;I)V
    .locals 0

    .line 23
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$1100(Landroid/graphics/Bitmap;)[B

    move-result-object p2

    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;[BI)V

    return-void
.end method

.method public put(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 24
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$1300(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public put(Ljava/lang/String;Landroid/graphics/drawable/Drawable;I)V
    .locals 0

    .line 25
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$1300(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;

    move-result-object p2

    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Landroid/graphics/Bitmap;I)V

    return-void
.end method

.method public put(Ljava/lang/String;Ljava/io/Serializable;)V
    .locals 1

    const/4 v0, -0x1

    .line 11
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/io/Serializable;I)V

    return-void
.end method

.method public put(Ljava/lang/String;Ljava/io/Serializable;I)V
    .locals 3

    const/4 v0, 0x0

    .line 12
    :try_start_0
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 13
    new-instance v2, Ljava/io/ObjectOutputStream;

    invoke-direct {v2, v1}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    :try_start_1
    invoke-virtual {v2, p2}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p2

    const/4 v0, -0x1

    if-eq p3, v0, :cond_0

    .line 16
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;[BI)V

    goto :goto_0

    :catchall_0
    move-exception p1

    move-object v0, v2

    goto :goto_3

    :catch_0
    move-exception p1

    move-object v0, v2

    goto :goto_1

    .line 17
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;[B)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    :goto_0
    :try_start_2
    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catchall_1
    move-exception p1

    goto :goto_3

    :catch_1
    move-exception p1

    .line 19
    :goto_1
    :try_start_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 20
    :try_start_4
    invoke-virtual {v0}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    :catch_2
    :goto_2
    return-void

    :goto_3
    :try_start_5
    invoke-virtual {v0}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 21
    :catch_3
    throw p1
.end method

.method public put(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;

    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;-><init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    move-result-object p1

    .line 2
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    invoke-virtual {p1}, Lja/B;->subscribe()Loa/c;

    return-void
.end method

.method public put(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 3
    invoke-static {p3, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$400(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public put(Ljava/lang/String;Lorg/json/JSONArray;)V
    .locals 0

    .line 6
    invoke-virtual {p2}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public put(Ljava/lang/String;Lorg/json/JSONArray;I)V
    .locals 0

    .line 7
    invoke-virtual {p2}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public put(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 0

    .line 4
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public put(Ljava/lang/String;Lorg/json/JSONObject;I)V
    .locals 0

    .line 5
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public put(Ljava/lang/String;[B)V
    .locals 1

    .line 8
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$9;

    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$9;-><init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Ljava/lang/String;[B)V

    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    move-result-object p1

    .line 9
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p2

    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    invoke-virtual {p1}, Lja/B;->subscribe()Loa/c;

    return-void
.end method

.method public put(Ljava/lang/String;[BI)V
    .locals 0

    .line 10
    invoke-static {p3, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$800(I[B)[B

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;[B)V

    return-void
.end method

.method public remove(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->mCache:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;->access$1500(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
