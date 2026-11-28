.class public Lcom/auraudio/music/musicinfofetchermaster/glide/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN2/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LN2/c<",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# static fields
.field public static final h:Lorg/apache/log4j/Logger;

.field public static i:[Ljava/lang/String;


# instance fields
.field public a:Ljava/io/InputStream;

.field public b:Z

.field public c:Lokhttp3/Call;

.field public d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public e:LK5/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK5/g<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public f:Loa/c;

.field public final g:Landroid/content/SharedPreferences;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    const-class v0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->h:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v18, "ai"

    .line 10
    .line 11
    const-string v19, "raw"

    .line 12
    .line 13
    const-string v1, "bmp"

    .line 14
    .line 15
    const-string v2, "jpg"

    .line 16
    .line 17
    const-string v3, "jpeg"

    .line 18
    .line 19
    const-string v4, "png"

    .line 20
    .line 21
    const-string v5, "tiff"

    .line 22
    .line 23
    const-string v6, "gif"

    .line 24
    .line 25
    const-string v7, "pcx"

    .line 26
    .line 27
    const-string v8, "tga"

    .line 28
    .line 29
    const-string v9, "exif"

    .line 30
    .line 31
    const-string v10, "fpx"

    .line 32
    .line 33
    const-string v11, "svg"

    .line 34
    .line 35
    const-string v12, "psd"

    .line 36
    .line 37
    const-string v13, "cdr"

    .line 38
    .line 39
    const-string v14, "pcd"

    .line 40
    .line 41
    const-string v15, "dxf"

    .line 42
    .line 43
    const-string v16, "ufo"

    .line 44
    .line 45
    const-string v17, "eps"

    .line 46
    .line 47
    filled-new-array/range {v1 .. v19}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i:[Ljava/lang/String;

    .line 52
    .line 53
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LK5/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "LK5/g<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->e:LK5/g;

    .line 10
    .line 11
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string p2, "OPTION"

    .line 16
    .line 17
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->g:Landroid/content/SharedPreferences;

    .line 22
    .line 23
    return-void
.end method

.method public static i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "coverFile"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "embedded"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    :catch_0
    iput-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    iput-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 14
    .line 15
    throw v0

    .line 16
    :cond_0
    :goto_0
    return-void
.end method

.method public bridge synthetic b(LI2/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->n(LI2/p;)Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final c(I)Z
    .locals 2

    .line 1
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isHasMobileData()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, LO5/g;->o(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :cond_2
    const/4 v0, 0x1

    .line 32
    if-eqz p1, :cond_4

    .line 33
    .line 34
    if-eq p1, v0, :cond_3

    .line 35
    .line 36
    :goto_0
    return v1

    .line 37
    :cond_3
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1}, LO5/g;->o(Landroid/content/Context;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    return p1

    .line 46
    :cond_4
    return v0
.end method

.method public cancel()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->c:Lokhttp3/Call;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lokhttp3/Call;->cancel()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->f:Loa/c;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->f:Loa/c;

    .line 22
    .line 23
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->f:Loa/c;

    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public final d(Ljava/lang/String;)Ljava/io/InputStream;
    .locals 5

    .line 1
    :try_start_0
    const-string v0, "audio-meta-file://"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x12

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getArtwork(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaArtworkData;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-boolean v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    return-object v2

    .line 34
    :cond_1
    if-eqz v0, :cond_2

    .line 35
    .line 36
    iget v1, v0, Lcom/hiby/music/sdk/MediaArtworkData;->size:I

    .line 37
    .line 38
    if-lez v1, :cond_2

    .line 39
    .line 40
    :try_start_1
    new-instance v1, LJ5/a;

    .line 41
    .line 42
    invoke-direct {v1, p1, v0}, LJ5/a;-><init>(Ljava/lang/String;Lcom/hiby/music/sdk/MediaArtworkData;)V

    .line 43
    .line 44
    .line 45
    new-instance v0, Ljava/io/BufferedInputStream;

    .line 46
    .line 47
    const/16 v3, 0x400

    .line 48
    .line 49
    invoke-direct {v0, v1, v3}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/io/InputStream;->available()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    int-to-long v3, v1

    .line 57
    invoke-static {v0, v3, v4}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;->g(Ljava/io/InputStream;J)Ljava/io/InputStream;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;

    .line 62
    .line 63
    invoke-virtual {v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;->k(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 64
    .line 65
    .line 66
    return-object v0

    .line 67
    :catch_0
    move-exception p1

    .line 68
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    return-object v2
.end method

.method public final e(Ljava/lang/String;)Ljava/io/InputStream;
    .locals 5

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_1
    const-string v0, "http://"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_6

    .line 21
    .line 22
    const-string v0, "https://"

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    const-string v0, "audio-meta-file://"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    const/16 v0, 0x12

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    :cond_3
    new-instance v0, Ljava/io/File;

    .line 46
    .line 47
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_5

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v3, "/"

    .line 61
    .line 62
    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    array-length v3, v2

    .line 67
    const/4 v4, 0x1

    .line 68
    sub-int/2addr v3, v4

    .line 69
    aget-object v2, v2, v3

    .line 70
    .line 71
    const-string v3, "\\."

    .line 72
    .line 73
    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    array-length v3, v2

    .line 78
    if-le v3, v4, :cond_5

    .line 79
    .line 80
    const/4 v3, 0x0

    .line 81
    aget-object v3, v2, v3

    .line 82
    .line 83
    aget-object v2, v2, v4

    .line 84
    .line 85
    iget-boolean v4, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 86
    .line 87
    if-eqz v4, :cond_4

    .line 88
    .line 89
    return-object v1

    .line 90
    :cond_4
    invoke-virtual {p0, v0, v3, v2}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->p(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/InputStream;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    goto :goto_0

    .line 95
    :cond_5
    move-object v0, v1

    .line 96
    :goto_0
    if-eqz v0, :cond_6

    .line 97
    .line 98
    :try_start_0
    new-instance v1, Ljava/io/BufferedInputStream;

    .line 99
    .line 100
    const/16 v2, 0x400

    .line 101
    .line 102
    invoke-direct {v1, v0, v2}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    int-to-long v2, v2

    .line 110
    invoke-static {v1, v2, v3}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;->g(Ljava/io/InputStream;J)Ljava/io/InputStream;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;

    .line 115
    .line 116
    invoke-virtual {v1, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;->k(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 117
    .line 118
    .line 119
    return-object v1

    .line 120
    :catch_0
    move-exception p1

    .line 121
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    return-object v0

    .line 125
    :cond_6
    :goto_1
    return-object v1
.end method

.method public final f(Ljava/lang/String;)Ljava/io/InputStream;
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_1
    const-string v0, "audio-meta-file://"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    const/16 v0, 0x12

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :cond_2
    new-instance v0, Ljava/io/File;

    .line 29
    .line 30
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->q(Ljava/io/File;)Ljava/io/InputStream;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 38
    .line 39
    return-object p1
.end method

.method public final g(ZLjava/lang/String;)Ljava/io/InputStream;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->e:LK5/g;

    .line 35
    .line 36
    invoke-interface {p1}, LK5/g;->a()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    move-object p2, p1

    .line 41
    check-cast p2, Ljava/lang/String;

    .line 42
    .line 43
    :cond_2
    iget-boolean p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 44
    .line 45
    if-nez p1, :cond_7

    .line 46
    .line 47
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    :try_start_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->h(Ljava/lang/String;)Landroid/util/LongSparseArray;

    .line 55
    .line 56
    .line 57
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    iget-boolean v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 59
    .line 60
    if-eqz v1, :cond_4

    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_4
    invoke-virtual {p1}, Landroid/util/LongSparseArray;->size()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_5

    .line 68
    .line 69
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->addFakeUrl(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_5
    const/4 v0, 0x0

    .line 76
    invoke-virtual {p1, v0}, Landroid/util/LongSparseArray;->valueAt(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Ljava/io/InputStream;

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroid/util/LongSparseArray;->keyAt(I)J

    .line 83
    .line 84
    .line 85
    move-result-wide v2

    .line 86
    if-eqz v1, :cond_6

    .line 87
    .line 88
    const-wide/16 v4, 0x3e8

    .line 89
    .line 90
    cmp-long p1, v2, v4

    .line 91
    .line 92
    if-lez p1, :cond_6

    .line 93
    .line 94
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 95
    .line 96
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setImgUrl(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 104
    .line 105
    invoke-virtual {p1, p2}, LH5/e;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 110
    .line 111
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->addFakeUrl(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :goto_0
    return-object v1

    .line 115
    :catch_0
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 116
    .line 117
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->addFakeUrl(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    :cond_7
    :goto_1
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final h(Ljava/lang/String;)Landroid/util/LongSparseArray;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/LongSparseArray<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/util/LongSparseArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/LongSparseArray;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->r(Ljava/lang/String;)Lokhttp3/Call;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->c:Lokhttp3/Call;

    .line 11
    .line 12
    iget-boolean v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-interface {p1}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->contentLength()J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, v1, v2, p1}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public final j(Ljava/io/File;Ljava/lang/String;)Ljava/io/InputStream;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-string v0, "tiff"

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    :try_start_0
    new-instance p2, Ljava/io/ByteArrayOutputStream;

    .line 10
    .line 11
    invoke-direct {p2}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    :try_start_1
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lorg/beyka/tiffbitmapfactory/TiffBitmapFactory;->decodePath(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object v0, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 23
    .line 24
    const/16 v1, 0x50

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1, p2}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 27
    .line 28
    .line 29
    new-instance p1, Ljava/io/ByteArrayInputStream;

    .line 30
    .line 31
    invoke-virtual {p2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-direct {p1, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    .line 37
    .line 38
    :try_start_2
    invoke-virtual {p2}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 39
    .line 40
    .line 41
    return-object p1

    .line 42
    :catch_0
    move-exception p1

    .line 43
    goto :goto_1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    :try_start_3
    invoke-virtual {p2}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_1
    move-exception p2

    .line 50
    :try_start_4
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 54
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_0
    :try_start_5
    new-instance p2, Ljava/io/FileInputStream;

    .line 59
    .line 60
    invoke-direct {p2, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_5
    .catch Ljava/io/FileNotFoundException; {:try_start_5 .. :try_end_5} :catch_1

    .line 61
    .line 62
    .line 63
    return-object p2

    .line 64
    :catch_1
    move-exception p1

    .line 65
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    throw p1
.end method

.method public l()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m(Ljava/io/File;Ljava/io/File;)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x2e

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    const-string v3, ""

    .line 13
    .line 14
    const/4 v4, -0x1

    .line 15
    if-le v0, v4, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-ge v0, v5, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object p1, v3

    .line 37
    :goto_0
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-le v0, v4, :cond_1

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-ge v0, v1, :cond_1

    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p2, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    :cond_1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    if-nez p2, :cond_2

    .line 70
    .line 71
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    if-nez p2, :cond_2

    .line 76
    .line 77
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_2

    .line 82
    .line 83
    const/4 v2, 0x1

    .line 84
    :cond_2
    return v2
.end method

.method public n(LI2/p;)Ljava/io/InputStream;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-boolean p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget-object v1, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_13

    .line 28
    .line 29
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string v1, "defaultImg"

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_13

    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v1, "[HL"

    .line 64
    .line 65
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    const/4 v2, 0x1

    .line 70
    if-eqz v1, :cond_3

    .line 71
    .line 72
    const-string v1, "]"

    .line 73
    .line 74
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    add-int/2addr v1, v2

    .line 79
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    invoke-virtual {p1, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 88
    .line 89
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_b

    .line 98
    .line 99
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 100
    .line 101
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 106
    .line 107
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_4

    .line 116
    .line 117
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d(Ljava/lang/String;)Ljava/io/InputStream;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 131
    .line 132
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->e(Ljava/lang/String;)Ljava/io/InputStream;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 141
    .line 142
    if-nez p1, :cond_5

    .line 143
    .line 144
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d(Ljava/lang/String;)Ljava/io/InputStream;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 155
    .line 156
    :cond_5
    :goto_0
    iget-boolean p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 157
    .line 158
    if-eqz p1, :cond_6

    .line 159
    .line 160
    return-object v0

    .line 161
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 162
    .line 163
    iget-boolean p1, p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->onlyLocal:Z

    .line 164
    .line 165
    if-nez p1, :cond_7

    .line 166
    .line 167
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 168
    .line 169
    if-eqz p1, :cond_b

    .line 170
    .line 171
    invoke-virtual {p1}, Ljava/io/InputStream;->available()I

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    if-lez p1, :cond_b

    .line 176
    .line 177
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 178
    .line 179
    if-eqz p1, :cond_a

    .line 180
    .line 181
    invoke-virtual {p1}, Ljava/io/InputStream;->available()I

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    if-lez p1, :cond_a

    .line 186
    .line 187
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 188
    .line 189
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-static {p1}, LF5/b;->k(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    if-nez p1, :cond_8

    .line 198
    .line 199
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 204
    .line 205
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {p1, v0}, LH5/e;->f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    :cond_8
    if-eqz p1, :cond_9

    .line 214
    .line 215
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->isHasLocal()Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-nez v0, :cond_a

    .line 220
    .line 221
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->copyOf()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    invoke-virtual {p1, v2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setHasLocal(Z)V

    .line 226
    .line 227
    .line 228
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-virtual {v0, p1}, LH5/e;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 233
    .line 234
    .line 235
    goto :goto_1

    .line 236
    :cond_9
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 237
    .line 238
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->isHasLocal()Z

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    if-nez p1, :cond_a

    .line 243
    .line 244
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 245
    .line 246
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->copyOf()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-virtual {p1, v2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setHasLocal(Z)V

    .line 251
    .line 252
    .line 253
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {v0, p1}, LH5/e;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 258
    .line 259
    .line 260
    :cond_a
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 261
    .line 262
    return-object p1

    .line 263
    :cond_b
    iget-boolean p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 264
    .line 265
    if-eqz p1, :cond_c

    .line 266
    .line 267
    return-object v0

    .line 268
    :cond_c
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 269
    .line 270
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    invoke-static {p1}, LO5/f;->b(Ljava/lang/String;)Z

    .line 275
    .line 276
    .line 277
    move-result p1

    .line 278
    if-eqz p1, :cond_d

    .line 279
    .line 280
    return-object v0

    .line 281
    :cond_d
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->g:Landroid/content/SharedPreferences;

    .line 282
    .line 283
    const-string v0, "auto_match"

    .line 284
    .line 285
    const/4 v1, 0x2

    .line 286
    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 287
    .line 288
    .line 289
    move-result p1

    .line 290
    invoke-virtual {p0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->c(I)Z

    .line 291
    .line 292
    .line 293
    move-result p1

    .line 294
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 295
    .line 296
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 301
    .line 302
    invoke-static {v1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    if-eqz v1, :cond_e

    .line 311
    .line 312
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 313
    .line 314
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-virtual {p0, v1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d(Ljava/lang/String;)Ljava/io/InputStream;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    iput-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 323
    .line 324
    goto :goto_2

    .line 325
    :cond_e
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 326
    .line 327
    invoke-static {v1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v1

    .line 335
    if-eqz v1, :cond_f

    .line 336
    .line 337
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 338
    .line 339
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-virtual {p0, v1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->e(Ljava/lang/String;)Ljava/io/InputStream;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    iput-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 348
    .line 349
    goto :goto_2

    .line 350
    :cond_f
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->g(ZLjava/lang/String;)Ljava/io/InputStream;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    iput-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 355
    .line 356
    :goto_2
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 357
    .line 358
    if-eqz v1, :cond_10

    .line 359
    .line 360
    return-object v1

    .line 361
    :cond_10
    if-nez v0, :cond_11

    .line 362
    .line 363
    if-nez p1, :cond_11

    .line 364
    .line 365
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 366
    .line 367
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object p1

    .line 371
    invoke-virtual {p0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d(Ljava/lang/String;)Ljava/io/InputStream;

    .line 372
    .line 373
    .line 374
    move-result-object p1

    .line 375
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 376
    .line 377
    :cond_11
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 378
    .line 379
    if-eqz p1, :cond_12

    .line 380
    .line 381
    return-object p1

    .line 382
    :cond_12
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 383
    .line 384
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    invoke-virtual {p0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->f(Ljava/lang/String;)Ljava/io/InputStream;

    .line 389
    .line 390
    .line 391
    move-result-object p1

    .line 392
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->a:Ljava/io/InputStream;

    .line 393
    .line 394
    return-object p1

    .line 395
    :cond_13
    :goto_3
    return-object v0
.end method

.method public o(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LK5/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "LK5/g<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->c:Lokhttp3/Call;

    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->e:LK5/g;

    .line 7
    .line 8
    return-void
.end method

.method public final p(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/InputStream;
    .locals 10

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/auraudio/music/musicinfofetchermaster/glide/a$a;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2, p3}, Lcom/auraudio/music/musicinfofetchermaster/glide/a$a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/glide/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-boolean v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    return-object v1

    .line 20
    :cond_0
    if-eqz p1, :cond_13

    .line 21
    .line 22
    array-length v0, p1

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_0
    if-ge v3, v0, :cond_3

    .line 26
    .line 27
    aget-object v4, p1, v3

    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v5}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-virtual {p2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v5}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-virtual {p3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-nez v5, :cond_2

    .line 64
    .line 65
    sget-object v5, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i:[Ljava/lang/String;

    .line 66
    .line 67
    array-length v6, v5

    .line 68
    const/4 v7, 0x0

    .line 69
    :goto_1
    if-ge v7, v6, :cond_2

    .line 70
    .line 71
    aget-object v8, v5, v7

    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v9

    .line 77
    invoke-virtual {v9}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    invoke-virtual {v9, v8}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    if-eqz v9, :cond_1

    .line 86
    .line 87
    :try_start_0
    invoke-virtual {p0, v4, v8}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->j(Ljava/io/File;Ljava/lang/String;)Ljava/io/InputStream;

    .line 88
    .line 89
    .line 90
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    return-object p1

    .line 92
    :catch_0
    move-exception v8

    .line 93
    invoke-static {v8}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    iget-boolean p2, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 103
    .line 104
    if-eqz p2, :cond_4

    .line 105
    .line 106
    return-object v1

    .line 107
    :cond_4
    array-length p2, p1

    .line 108
    const/4 p3, 0x0

    .line 109
    :goto_2
    if-ge p3, p2, :cond_7

    .line 110
    .line 111
    aget-object v0, p1, p3

    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    const-string v4, "front"

    .line 122
    .line 123
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    if-eqz v3, :cond_6

    .line 128
    .line 129
    sget-object v3, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i:[Ljava/lang/String;

    .line 130
    .line 131
    array-length v4, v3

    .line 132
    const/4 v5, 0x0

    .line 133
    :goto_3
    if-ge v5, v4, :cond_6

    .line 134
    .line 135
    aget-object v6, v3, v5

    .line 136
    .line 137
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    if-eqz v7, :cond_5

    .line 150
    .line 151
    :try_start_1
    invoke-virtual {p0, v0, v6}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->j(Ljava/io/File;Ljava/lang/String;)Ljava/io/InputStream;

    .line 152
    .line 153
    .line 154
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 155
    return-object p1

    .line 156
    :catch_1
    move-exception v6

    .line 157
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 158
    .line 159
    .line 160
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_6
    add-int/lit8 p3, p3, 0x1

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_7
    iget-boolean p2, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 167
    .line 168
    if-eqz p2, :cond_8

    .line 169
    .line 170
    return-object v1

    .line 171
    :cond_8
    array-length p2, p1

    .line 172
    const/4 p3, 0x0

    .line 173
    :goto_4
    if-ge p3, p2, :cond_b

    .line 174
    .line 175
    aget-object v0, p1, p3

    .line 176
    .line 177
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    const-string v4, "cover"

    .line 186
    .line 187
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    if-eqz v3, :cond_a

    .line 192
    .line 193
    sget-object v3, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i:[Ljava/lang/String;

    .line 194
    .line 195
    array-length v4, v3

    .line 196
    const/4 v5, 0x0

    .line 197
    :goto_5
    if-ge v5, v4, :cond_a

    .line 198
    .line 199
    aget-object v6, v3, v5

    .line 200
    .line 201
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v7

    .line 209
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 210
    .line 211
    .line 212
    move-result v7

    .line 213
    if-eqz v7, :cond_9

    .line 214
    .line 215
    :try_start_2
    invoke-virtual {p0, v0, v6}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->j(Ljava/io/File;Ljava/lang/String;)Ljava/io/InputStream;

    .line 216
    .line 217
    .line 218
    move-result-object p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 219
    return-object p1

    .line 220
    :catch_2
    move-exception v6

    .line 221
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 222
    .line 223
    .line 224
    :cond_9
    add-int/lit8 v5, v5, 0x1

    .line 225
    .line 226
    goto :goto_5

    .line 227
    :cond_a
    add-int/lit8 p3, p3, 0x1

    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_b
    iget-boolean p2, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 231
    .line 232
    if-eqz p2, :cond_c

    .line 233
    .line 234
    return-object v1

    .line 235
    :cond_c
    array-length p2, p1

    .line 236
    const/4 p3, 0x0

    .line 237
    :goto_6
    if-ge p3, p2, :cond_f

    .line 238
    .line 239
    aget-object v0, p1, p3

    .line 240
    .line 241
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    const-string v4, "folder"

    .line 250
    .line 251
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 252
    .line 253
    .line 254
    move-result v3

    .line 255
    if-eqz v3, :cond_e

    .line 256
    .line 257
    sget-object v3, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i:[Ljava/lang/String;

    .line 258
    .line 259
    array-length v4, v3

    .line 260
    const/4 v5, 0x0

    .line 261
    :goto_7
    if-ge v5, v4, :cond_e

    .line 262
    .line 263
    aget-object v6, v3, v5

    .line 264
    .line 265
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v7

    .line 273
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 274
    .line 275
    .line 276
    move-result v7

    .line 277
    if-eqz v7, :cond_d

    .line 278
    .line 279
    :try_start_3
    invoke-virtual {p0, v0, v6}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->j(Ljava/io/File;Ljava/lang/String;)Ljava/io/InputStream;

    .line 280
    .line 281
    .line 282
    move-result-object p1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 283
    return-object p1

    .line 284
    :catch_3
    move-exception v6

    .line 285
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 286
    .line 287
    .line 288
    :cond_d
    add-int/lit8 v5, v5, 0x1

    .line 289
    .line 290
    goto :goto_7

    .line 291
    :cond_e
    add-int/lit8 p3, p3, 0x1

    .line 292
    .line 293
    goto :goto_6

    .line 294
    :cond_f
    iget-boolean p2, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->b:Z

    .line 295
    .line 296
    if-eqz p2, :cond_10

    .line 297
    .line 298
    return-object v1

    .line 299
    :cond_10
    array-length p2, p1

    .line 300
    const/4 p3, 0x0

    .line 301
    :goto_8
    if-ge p3, p2, :cond_13

    .line 302
    .line 303
    aget-object v0, p1, p3

    .line 304
    .line 305
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    const-string v4, "back"

    .line 314
    .line 315
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 316
    .line 317
    .line 318
    move-result v3

    .line 319
    if-eqz v3, :cond_12

    .line 320
    .line 321
    sget-object v3, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i:[Ljava/lang/String;

    .line 322
    .line 323
    array-length v4, v3

    .line 324
    const/4 v5, 0x0

    .line 325
    :goto_9
    if-ge v5, v4, :cond_12

    .line 326
    .line 327
    aget-object v6, v3, v5

    .line 328
    .line 329
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v7

    .line 333
    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v7

    .line 337
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 338
    .line 339
    .line 340
    move-result v7

    .line 341
    if-eqz v7, :cond_11

    .line 342
    .line 343
    :try_start_4
    invoke-virtual {p0, v0, v6}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->j(Ljava/io/File;Ljava/lang/String;)Ljava/io/InputStream;

    .line 344
    .line 345
    .line 346
    move-result-object p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 347
    return-object p1

    .line 348
    :catch_4
    move-exception v6

    .line 349
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 350
    .line 351
    .line 352
    :cond_11
    add-int/lit8 v5, v5, 0x1

    .line 353
    .line 354
    goto :goto_9

    .line 355
    :cond_12
    add-int/lit8 p3, p3, 0x1

    .line 356
    .line 357
    goto :goto_8

    .line 358
    :cond_13
    return-object v1
.end method

.method public final q(Ljava/io/File;)Ljava/io/InputStream;
    .locals 6

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v2, Lcom/auraudio/music/musicinfofetchermaster/glide/a$b;

    .line 10
    .line 11
    invoke-direct {v2, p0}, Lcom/auraudio/music/musicinfofetchermaster/glide/a$b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/glide/a;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    return-object v1

    .line 21
    :cond_1
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v2, Lcom/auraudio/music/musicinfofetchermaster/glide/a$c;

    .line 26
    .line 27
    invoke-direct {v2, p0}, Lcom/auraudio/music/musicinfofetchermaster/glide/a$c;-><init>(Lcom/auraudio/music/musicinfofetchermaster/glide/a;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    move-object v2, v1

    .line 38
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_5

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Ljava/io/File;

    .line 49
    .line 50
    invoke-virtual {p0, p1, v3}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->m(Ljava/io/File;Ljava/io/File;)Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-eqz v4, :cond_3

    .line 55
    .line 56
    :try_start_0
    new-instance v4, Ljava/io/FileInputStream;

    .line 57
    .line 58
    invoke-direct {v4, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    return-object v4

    .line 62
    :catch_0
    move-exception v4

    .line 63
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    if-nez v2, :cond_2

    .line 67
    .line 68
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v4}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    const-string v5, "cover"

    .line 77
    .line 78
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    if-nez v4, :cond_4

    .line 83
    .line 84
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-virtual {v4}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    const-string v5, "folder"

    .line 93
    .line 94
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-nez v4, :cond_4

    .line 99
    .line 100
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-virtual {v4}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    const-string v5, "front"

    .line 109
    .line 110
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-nez v4, :cond_4

    .line 115
    .line 116
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-virtual {v4}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    const-string v5, "back"

    .line 125
    .line 126
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-eqz v4, :cond_2

    .line 131
    .line 132
    :cond_4
    move-object v2, v3

    .line 133
    goto :goto_0

    .line 134
    :cond_5
    if-eqz v2, :cond_6

    .line 135
    .line 136
    :try_start_1
    new-instance p1, Ljava/io/FileInputStream;

    .line 137
    .line 138
    invoke-direct {p1, v2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 139
    .line 140
    .line 141
    return-object p1

    .line 142
    :catch_1
    move-exception p1

    .line 143
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 144
    .line 145
    .line 146
    :cond_6
    return-object v1
.end method

.method public final r(Ljava/lang/String;)Lokhttp3/Call;
    .locals 0

    .line 1
    invoke-static {p1}, LJ5/b;->c(Ljava/lang/String;)Lokhttp3/Call;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
