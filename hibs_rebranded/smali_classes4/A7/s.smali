.class public LA7/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA7/y;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LA7/s$d;,
        LA7/s$c;,
        LA7/s$f;,
        LA7/s$b;,
        LA7/s$e;
    }
.end annotation


# static fields
.field public static c:Ljava/util/Hashtable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Hashtable<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static d:Ljava/util/Hashtable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Hashtable<",
            "Ljava/lang/String;",
            "Lu7/B<",
            "Ljava/util/jar/Manifest;",
            ">;>;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LA7/s$e;",
            ">;"
        }
    .end annotation
.end field

.field public b:LA7/s$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 7
    .line 8
    new-instance v0, Ljava/util/Hashtable;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LA7/s;->d:Ljava/util/Hashtable;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LA7/s;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 12
    .line 13
    const-string v1, "js"

    .line 14
    .line 15
    const-string v2, "application/javascript"

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 21
    .line 22
    const-string v1, "json"

    .line 23
    .line 24
    const-string v2, "application/json"

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 30
    .line 31
    const-string v1, "png"

    .line 32
    .line 33
    const-string v2, "image/png"

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 39
    .line 40
    const-string v1, "jpg"

    .line 41
    .line 42
    const-string v2, "image/jpeg"

    .line 43
    .line 44
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 48
    .line 49
    const-string v1, "jpeg"

    .line 50
    .line 51
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 55
    .line 56
    const-string v1, "html"

    .line 57
    .line 58
    const-string v2, "text/html"

    .line 59
    .line 60
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 64
    .line 65
    const-string v1, "css"

    .line 66
    .line 67
    const-string v2, "text/css"

    .line 68
    .line 69
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 73
    .line 74
    const-string v1, "mp4"

    .line 75
    .line 76
    const-string v2, "video/mp4"

    .line 77
    .line 78
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 82
    .line 83
    const-string v1, "mov"

    .line 84
    .line 85
    const-string v2, "video/quicktime"

    .line 86
    .line 87
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 91
    .line 92
    const-string v1, "wmv"

    .line 93
    .line 94
    const-string v2, "video/x-ms-wmv"

    .line 95
    .line 96
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 100
    .line 101
    const-string v1, "txt"

    .line 102
    .line 103
    const-string v2, "text/plain"

    .line 104
    .line 105
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    new-instance v0, LA7/s$d;

    .line 109
    .line 110
    invoke-direct {v0, p0}, LA7/s$d;-><init>(LA7/s;)V

    .line 111
    .line 112
    .line 113
    iput-object v0, p0, LA7/s;->b:LA7/s$d;

    .line 114
    .line 115
    return-void
.end method

.method public static synthetic a(LA7/e;LA7/s$b;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LA7/s;->u(LA7/e;LA7/s$b;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;LA7/c;LA7/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LA7/s;->t(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;LA7/c;LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ljava/lang/String;LA7/b$c;LA7/c;LA7/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LA7/s;->v(Ljava/lang/String;LA7/b$c;LA7/c;LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;LA7/c;LA7/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LA7/s;->s(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;LA7/c;LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static h(Ljava/lang/String;LA7/c;LA7/e;)Lv7/O;
    .locals 6

    .line 1
    invoke-interface {p1}, LA7/c;->getHeaders()Lv7/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Connection"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "Upgrade"

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const-string v3, ","

    .line 17
    .line 18
    invoke-virtual {v0, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    array-length v3, v0

    .line 23
    const/4 v4, 0x0

    .line 24
    :goto_0
    if-ge v4, v3, :cond_1

    .line 25
    .line 26
    aget-object v5, v0, v4

    .line 27
    .line 28
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {v1, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_0

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    invoke-interface {p1}, LA7/c;->getHeaders()Lv7/B;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0, v1}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-string v1, "websocket"

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    const/4 v1, 0x0

    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    if-nez v2, :cond_2

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    invoke-interface {p1}, LA7/c;->getHeaders()Lv7/B;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const-string v2, "Sec-WebSocket-Protocol"

    .line 68
    .line 69
    invoke-virtual {v0, v2}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {p0, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-nez p0, :cond_3

    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_3
    new-instance p0, Lv7/W;

    .line 81
    .line 82
    invoke-direct {p0, p1, p2}, Lv7/W;-><init>(LA7/c;LA7/e;)V

    .line 83
    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_4
    :goto_2
    return-object v1
.end method

.method public static declared-synchronized l(Landroid/content/Context;)Ljava/util/jar/Manifest;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-class v2, LA7/s;

    .line 4
    .line 5
    monitor-enter v2

    .line 6
    :try_start_0
    sget-object v3, LA7/s;->d:Ljava/util/Hashtable;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    invoke-virtual {v3, v4}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    check-cast v3, Lu7/B;

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    invoke-interface {v3}, Lu7/B;->P2()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Ljava/util/jar/Manifest;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    monitor-exit v2

    .line 27
    return-object p0

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    goto :goto_2

    .line 30
    :cond_0
    :try_start_1
    new-instance v3, Lu7/Y;

    .line 31
    .line 32
    invoke-direct {v3}, Lu7/Y;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    :try_start_2
    new-instance v5, Ljava/util/zip/ZipFile;

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/content/Context;->getPackageResourcePath()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    invoke-direct {v5, v6}, Ljava/util/zip/ZipFile;-><init>(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 43
    .line 44
    .line 45
    :try_start_3
    const-string v6, "META-INF/MANIFEST.MF"

    .line 46
    .line 47
    invoke-virtual {v5, v6}, Ljava/util/zip/ZipFile;->getEntry(Ljava/lang/String;)Ljava/util/zip/ZipEntry;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    new-instance v7, Ljava/util/jar/Manifest;

    .line 52
    .line 53
    invoke-virtual {v5, v6}, Ljava/util/zip/ZipFile;->getInputStream(Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    invoke-direct {v7, v6}, Ljava/util/jar/Manifest;-><init>(Ljava/io/InputStream;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v7}, Lu7/Y;->R(Ljava/lang/Object;)Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 61
    .line 62
    .line 63
    :try_start_4
    new-array v1, v1, [Ljava/io/Closeable;

    .line 64
    .line 65
    aput-object v5, v1, v0

    .line 66
    .line 67
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 68
    .line 69
    .line 70
    sget-object v0, LA7/s;->d:Ljava/util/Hashtable;

    .line 71
    .line 72
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {v0, p0, v3}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 77
    .line 78
    .line 79
    monitor-exit v2

    .line 80
    return-object v7

    .line 81
    :catchall_1
    move-exception v4

    .line 82
    goto :goto_1

    .line 83
    :catch_0
    move-exception v6

    .line 84
    goto :goto_0

    .line 85
    :catchall_2
    move-exception v5

    .line 86
    move-object v8, v5

    .line 87
    move-object v5, v4

    .line 88
    move-object v4, v8

    .line 89
    goto :goto_1

    .line 90
    :catch_1
    move-exception v6

    .line 91
    move-object v5, v4

    .line 92
    :goto_0
    :try_start_5
    invoke-virtual {v3, v6}, Lu7/Y;->O(Ljava/lang/Exception;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 93
    .line 94
    .line 95
    :try_start_6
    new-array v1, v1, [Ljava/io/Closeable;

    .line 96
    .line 97
    aput-object v5, v1, v0

    .line 98
    .line 99
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 100
    .line 101
    .line 102
    sget-object v0, LA7/s;->d:Ljava/util/Hashtable;

    .line 103
    .line 104
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-virtual {v0, p0, v3}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 109
    .line 110
    .line 111
    monitor-exit v2

    .line 112
    return-object v4

    .line 113
    :goto_1
    :try_start_7
    new-array v1, v1, [Ljava/io/Closeable;

    .line 114
    .line 115
    aput-object v5, v1, v0

    .line 116
    .line 117
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 118
    .line 119
    .line 120
    sget-object v0, LA7/s;->d:Ljava/util/Hashtable;

    .line 121
    .line 122
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-virtual {v0, p0, v3}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    throw v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 130
    :goto_2
    monitor-exit v2

    .line 131
    throw p0
.end method

.method public static n(Landroid/content/Context;Ljava/lang/String;)LA7/s$b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1}, LA7/s;->o(Landroid/content/res/AssetManager;Ljava/lang/String;)LA7/s$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static o(Landroid/content/res/AssetManager;Ljava/lang/String;)LA7/s$b;
    .locals 9

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LA7/s$b;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-direct {v1, v2, v0, p1}, LA7/s$b;-><init>(ILjava/io/InputStream;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    return-object v1

    .line 15
    :catch_0
    const-string v7, ".htm"

    .line 16
    .line 17
    const-string v8, ".html"

    .line 18
    .line 19
    const-string v3, "/index.htm"

    .line 20
    .line 21
    const-string v4, "/index.html"

    .line 22
    .line 23
    const-string v5, "index.htm"

    .line 24
    .line 25
    const-string v6, "index.html"

    .line 26
    .line 27
    filled-new-array/range {v3 .. v8}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x0

    .line 32
    :goto_0
    const/4 v2, 0x6

    .line 33
    if-ge v1, v2, :cond_0

    .line 34
    .line 35
    aget-object v2, v0, v1

    .line 36
    .line 37
    :try_start_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {p0, v3}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    new-instance v4, LA7/s$b;

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/io/InputStream;->available()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    new-instance v6, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-direct {v4, v5, v3, v2}, LA7/s$b;-><init>(ILjava/io/InputStream;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 78
    .line 79
    .line 80
    return-object v4

    .line 81
    :catch_1
    add-int/lit8 v1, v1, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    const/4 p0, 0x0

    .line 85
    return-object p0
.end method

.method public static q(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, LA7/s;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static r(Landroid/content/Context;LA7/c;LA7/e;Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-static {p0}, LA7/s;->l(Landroid/content/Context;)Ljava/util/jar/Manifest;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Ljava/util/jar/Manifest;->getEntries()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "assets/"

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    invoke-interface {p0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljava/util/jar/Attributes;

    .line 35
    .line 36
    const-string p3, "SHA-256-Digest"

    .line 37
    .line 38
    invoke-virtual {p0, p3}, Ljava/util/jar/Attributes;->getValue(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    if-eqz p3, :cond_1

    .line 47
    .line 48
    return v0

    .line 49
    :cond_1
    const-string p3, "\"%s\""

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    new-array v1, v1, [Ljava/lang/Object;

    .line 53
    .line 54
    aput-object p0, v1, v0

    .line 55
    .line 56
    invoke-static {p3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-interface {p2}, LA7/e;->getHeaders()Lv7/B;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    const-string p3, "ETag"

    .line 65
    .line 66
    invoke-virtual {p2, p3, p0}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 67
    .line 68
    .line 69
    invoke-interface {p1}, LA7/c;->getHeaders()Lv7/B;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const-string p2, "If-None-Match"

    .line 74
    .line 75
    invoke-virtual {p1, p2}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {p1, p0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 80
    .line 81
    .line 82
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    return p0

    .line 84
    :catch_0
    move-exception p0

    .line 85
    const-class p1, LA7/s;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const-string p2, "Error getting ETag for apk asset"

    .line 92
    .line 93
    invoke-static {p1, p2, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 94
    .line 95
    .line 96
    return v0
.end method

.method public static synthetic s(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;LA7/c;LA7/e;)V
    .locals 2

    .line 1
    invoke-interface {p3}, LA7/c;->i()Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, ""

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p0, p1}, LA7/s;->o(Landroid/content/res/AssetManager;Ljava/lang/String;)LA7/s$b;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    if-eqz p0, :cond_2

    .line 31
    .line 32
    iget-object p1, p0, LA7/s$b;->b:Ljava/io/InputStream;

    .line 33
    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p1, p0, LA7/s$b;->c:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {p2, p3, p4, p1}, LA7/s;->r(Landroid/content/Context;LA7/c;LA7/e;Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    iget-object p0, p0, LA7/s$b;->b:Ljava/io/InputStream;

    .line 46
    .line 47
    const/4 p1, 0x1

    .line 48
    new-array p1, p1, [Ljava/io/Closeable;

    .line 49
    .line 50
    const/4 p2, 0x0

    .line 51
    aput-object p0, p1, p2

    .line 52
    .line 53
    invoke-static {p1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 54
    .line 55
    .line 56
    const/16 p0, 0x130

    .line 57
    .line 58
    invoke-interface {p4, p0}, LA7/e;->code(I)LA7/e;

    .line 59
    .line 60
    .line 61
    invoke-interface {p4}, LA7/e;->end()V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    invoke-interface {p4}, LA7/e;->getHeaders()Lv7/B;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget p2, p0, LA7/s$b;->a:I

    .line 70
    .line 71
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    const-string p3, "Content-Length"

    .line 76
    .line 77
    invoke-virtual {p1, p3, p2}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 78
    .line 79
    .line 80
    invoke-interface {p4}, LA7/e;->getHeaders()Lv7/B;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iget-object p2, p0, LA7/s$b;->c:Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {p2}, LA7/s;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    const-string p3, "Content-Type"

    .line 91
    .line 92
    invoke-virtual {p1, p3, p2}, Lv7/B;->a(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 93
    .line 94
    .line 95
    const/16 p1, 0xc8

    .line 96
    .line 97
    invoke-interface {p4, p1}, LA7/e;->code(I)LA7/e;

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, LA7/s$b;->b:Ljava/io/InputStream;

    .line 101
    .line 102
    iget p2, p0, LA7/s$b;->a:I

    .line 103
    .line 104
    int-to-long p2, p2

    .line 105
    new-instance v0, LA7/r;

    .line 106
    .line 107
    invoke-direct {v0, p4, p0}, LA7/r;-><init>(LA7/e;LA7/s$b;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p1, p2, p3, p4, v0}, Lr7/b0;->g(Ljava/io/InputStream;JLr7/L;Ls7/a;)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_2
    :goto_0
    const/16 p0, 0x194

    .line 115
    .line 116
    invoke-interface {p4, p0}, LA7/e;->code(I)LA7/e;

    .line 117
    .line 118
    .line 119
    invoke-interface {p4}, LA7/e;->end()V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public static synthetic t(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;LA7/c;LA7/e;)V
    .locals 2

    .line 1
    invoke-interface {p3}, LA7/c;->i()Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, ""

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p0, p1}, LA7/s;->o(Landroid/content/res/AssetManager;Ljava/lang/String;)LA7/s$b;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    if-eqz p0, :cond_2

    .line 31
    .line 32
    iget-object p1, p0, LA7/s$b;->b:Ljava/io/InputStream;

    .line 33
    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    const/4 v0, 0x1

    .line 38
    new-array v0, v0, [Ljava/io/Closeable;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    aput-object p1, v0, v1

    .line 42
    .line 43
    invoke-static {v0}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, LA7/s$b;->c:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {p2, p3, p4, p1}, LA7/s;->r(Landroid/content/Context;LA7/c;LA7/e;Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    const/16 p0, 0x130

    .line 55
    .line 56
    invoke-interface {p4, p0}, LA7/e;->code(I)LA7/e;

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-interface {p4}, LA7/e;->getHeaders()Lv7/B;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget p2, p0, LA7/s$b;->a:I

    .line 65
    .line 66
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    const-string p3, "Content-Length"

    .line 71
    .line 72
    invoke-virtual {p1, p3, p2}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 73
    .line 74
    .line 75
    invoke-interface {p4}, LA7/e;->getHeaders()Lv7/B;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iget-object p0, p0, LA7/s$b;->c:Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {p0}, LA7/s;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    const-string p2, "Content-Type"

    .line 86
    .line 87
    invoke-virtual {p1, p2, p0}, Lv7/B;->a(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 88
    .line 89
    .line 90
    const/16 p0, 0xc8

    .line 91
    .line 92
    invoke-interface {p4, p0}, LA7/e;->code(I)LA7/e;

    .line 93
    .line 94
    .line 95
    :goto_0
    invoke-interface {p4}, LA7/e;->end()V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_2
    :goto_1
    const/16 p0, 0x194

    .line 100
    .line 101
    invoke-interface {p4, p0}, LA7/e;->code(I)LA7/e;

    .line 102
    .line 103
    .line 104
    invoke-interface {p4}, LA7/e;->end()V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public static synthetic u(LA7/e;LA7/s$b;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-interface {p0}, LA7/e;->end()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p1, LA7/s$b;->b:Ljava/io/InputStream;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    new-array p1, p1, [Ljava/io/Closeable;

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    aput-object p0, p1, p2

    .line 11
    .line 12
    invoke-static {p1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic v(Ljava/lang/String;LA7/b$c;LA7/c;LA7/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p2, p3}, LA7/s;->h(Ljava/lang/String;LA7/c;LA7/e;)Lv7/O;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/16 p0, 0x194

    .line 8
    .line 9
    invoke-interface {p3, p0}, LA7/e;->code(I)LA7/e;

    .line 10
    .line 11
    .line 12
    invoke-interface {p3}, LA7/e;->end()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {p1, p0, p2}, LA7/b$c;->a(Lv7/O;LA7/c;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static y(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "."

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object v0, LA7/s;->c:Ljava/util/Hashtable;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Ljava/lang/String;

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method


# virtual methods
.method public A(Ljava/lang/String;Ljava/lang/String;LA7/b$c;)V
    .locals 1

    .line 1
    new-instance v0, LA7/o;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3}, LA7/o;-><init>(Ljava/lang/String;LA7/b$c;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, LA7/s;->m(Ljava/lang/String;LA7/v;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;)LA7/s$f;
    .locals 11

    .line 1
    iget-object v0, p0, LA7/s;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LA7/s;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_3

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, LA7/s$e;

    .line 21
    .line 22
    iget-object v3, v2, LA7/s$e;->a:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {p1, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_1

    .line 29
    .line 30
    iget-object v3, v2, LA7/s$e;->a:Ljava/lang/String;

    .line 31
    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iget-object v3, v2, LA7/s$e;->b:Ljava/util/regex/Pattern;

    .line 38
    .line 39
    invoke-virtual {v3, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->matches()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_0

    .line 48
    .line 49
    iget-object v8, v2, LA7/s$e;->c:LA7/v;

    .line 50
    .line 51
    instance-of v1, v8, LA7/y;

    .line 52
    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    const/4 p2, 0x1

    .line 56
    invoke-virtual {v7, p2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    iget-object v1, v2, LA7/s$e;->c:LA7/v;

    .line 61
    .line 62
    check-cast v1, LA7/y;

    .line 63
    .line 64
    invoke-interface {v1, p1, p2}, LA7/y;->b(Ljava/lang/String;Ljava/lang/String;)LA7/s$f;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    monitor-exit v0

    .line 69
    return-object p1

    .line 70
    :cond_2
    new-instance v1, LA7/s$f;

    .line 71
    .line 72
    iget-object v9, v2, LA7/s$e;->d:LA7/a;

    .line 73
    .line 74
    const/4 v10, 0x0

    .line 75
    move-object v4, v1

    .line 76
    move-object v5, p1

    .line 77
    move-object v6, p2

    .line 78
    invoke-direct/range {v4 .. v10}, LA7/s$f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/regex/Matcher;LA7/v;LA7/a;LA7/s$a;)V

    .line 79
    .line 80
    .line 81
    monitor-exit v0

    .line 82
    return-object v1

    .line 83
    :cond_3
    monitor-exit v0

    .line 84
    const/4 p1, 0x0

    .line 85
    return-object p1

    .line 86
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    throw p1
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;LA7/v;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, LA7/s;->g(Ljava/lang/String;Ljava/lang/String;LA7/v;LA7/a;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public g(Ljava/lang/String;Ljava/lang/String;LA7/v;LA7/a;)V
    .locals 3

    .line 1
    new-instance v0, LA7/s$e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LA7/s$e;-><init>(LA7/s$a;)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "^"

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-static {p2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    iput-object p2, v0, LA7/s$e;->b:Ljava/util/regex/Pattern;

    .line 29
    .line 30
    iput-object p3, v0, LA7/s$e;->c:LA7/v;

    .line 31
    .line 32
    iput-object p1, v0, LA7/s$e;->a:Ljava/lang/String;

    .line 33
    .line 34
    iput-object p4, v0, LA7/s$e;->d:LA7/a;

    .line 35
    .line 36
    iget-object p1, p0, LA7/s;->a:Ljava/util/ArrayList;

    .line 37
    .line 38
    monitor-enter p1

    .line 39
    :try_start_0
    iget-object p2, p0, LA7/s;->a:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    monitor-exit p1

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception p2

    .line 47
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    throw p2
.end method

.method public i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LA7/p;

    .line 6
    .line 7
    invoke-direct {v1, v0, p3, p1}, LA7/p;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "GET"

    .line 11
    .line 12
    invoke-virtual {p0, v2, p2, v1}, LA7/s;->f(Ljava/lang/String;Ljava/lang/String;LA7/v;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, LA7/q;

    .line 16
    .line 17
    invoke-direct {v1, v0, p3, p1}, LA7/q;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    const-string p1, "HEAD"

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2, v1}, LA7/s;->f(Ljava/lang/String;Ljava/lang/String;LA7/v;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public j(Ljava/lang/String;Ljava/io/File;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LA7/s;->k(Ljava/lang/String;Ljava/io/File;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public k(Ljava/lang/String;Ljava/io/File;Z)V
    .locals 1

    .line 1
    new-instance v0, LA7/s$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p3}, LA7/s$a;-><init>(LA7/s;Ljava/io/File;Z)V

    .line 4
    .line 5
    .line 6
    const-string p2, "GET"

    .line 7
    .line 8
    invoke-virtual {p0, p2, p1, v0}, LA7/s;->f(Ljava/lang/String;Ljava/lang/String;LA7/v;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public m(Ljava/lang/String;LA7/v;)V
    .locals 1

    .line 1
    const-string v0, "GET"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1, p2}, LA7/s;->f(Ljava/lang/String;Ljava/lang/String;LA7/v;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p()LA7/v;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/s;->b:LA7/s$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public w(Ljava/lang/String;LA7/v;)V
    .locals 1

    .line 1
    const-string v0, "POST"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1, p2}, LA7/s;->f(Ljava/lang/String;Ljava/lang/String;LA7/v;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public x(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, LA7/s;->a:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, LA7/s;->a:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, LA7/s$e;

    .line 17
    .line 18
    iget-object v2, v1, LA7/s$e;->a:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v2, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    iget-object v1, v1, LA7/s$e;->b:Ljava/util/regex/Pattern;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/util/regex/Pattern;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    iget-object p1, p0, LA7/s;->a:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-void
.end method

.method public z(Ljava/lang/String;LA7/b$c;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, p2}, LA7/s;->A(Ljava/lang/String;Ljava/lang/String;LA7/b$c;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
