.class public Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;,
        Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$f;
    }
.end annotation


# static fields
.field public static final c:Ljava/lang/String; = "app/music/getMusicLyric"

.field public static final d:Ljava/lang/String; = "app/album/getAlbumCover"

.field public static final e:Ljava/lang/String; = "app/data/uploadData"

.field public static final f:Ljava/lang/String; = "app/data/getUploadType"

.field public static g:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

.field public static h:Ljava/lang/String;


# instance fields
.field public final a:Ljava/lang/String;

.field public b:LI4/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "/HiByMusic/Picture/"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->h:Ljava/lang/String;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "https://dataserver.auraudio.com/"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->a:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;Landroid/graphics/Bitmap;)Ljava/io/File;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->i(Landroid/graphics/Bitmap;)Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;)LI4/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;)Lretrofit2/Retrofit;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->l()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;)Lretrofit2/Call;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->o(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;)Lretrofit2/Call;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static j()Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->g:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->g:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->g:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$e;-><init>(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->l()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;->downLoadMusicAlbumCover(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance p2, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$a;

    .line 18
    .line 19
    invoke-direct {p2, p0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$a;-><init>(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, p2}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public g(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->l()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;->downLoadMusicAlbumCover(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance p2, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$b;

    .line 18
    .line 19
    invoke-direct {p2, p0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$b;-><init>(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, p2}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public h(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$f;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->l()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;->downloadLrcAndCoverImageUploadType()Lretrofit2/Call;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$c;

    .line 18
    .line 19
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$c;-><init>(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$f;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final i(Landroid/graphics/Bitmap;)Ljava/io/File;
    .locals 4

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->h:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 15
    .line 16
    .line 17
    :cond_0
    new-instance v1, Ljava/io/File;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, "/"

    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v0, "currentCoverimage.png"

    .line 33
    .line 34
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :try_start_0
    new-instance v0, Ljava/io/BufferedOutputStream;

    .line 45
    .line 46
    new-instance v2, Ljava/io/FileOutputStream;

    .line 47
    .line 48
    invoke-direct {v2, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {v0, v2}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 52
    .line 53
    .line 54
    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 55
    .line 56
    const/16 v3, 0x64

    .line 57
    .line 58
    invoke-virtual {p1, v2, v3, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/io/BufferedOutputStream;->flush()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catch_0
    move-exception p1

    .line 69
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    return-object v1
.end method

.method public final k(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;-><init>(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final l()Lretrofit2/Retrofit;
    .locals 4

    .line 1
    new-instance v0, Lokhttp3/logging/HttpLoggingInterceptor;

    .line 2
    .line 3
    invoke-direct {v0}, Lokhttp3/logging/HttpLoggingInterceptor;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lokhttp3/logging/HttpLoggingInterceptor$Level;->BODY:Lokhttp3/logging/HttpLoggingInterceptor$Level;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lokhttp3/logging/HttpLoggingInterceptor;->setLevel(Lokhttp3/logging/HttpLoggingInterceptor$Level;)Lokhttp3/logging/HttpLoggingInterceptor;

    .line 9
    .line 10
    .line 11
    new-instance v1, Lokhttp3/OkHttpClient$Builder;

    .line 12
    .line 13
    invoke-direct {v1}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 21
    .line 22
    const-wide/16 v2, 0x3c

    .line 23
    .line 24
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getX509TrustManager()Ljavax/net/ssl/X509TrustManager;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v0, v1, v2}, Lokhttp3/OkHttpClient$Builder;->sslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/OkHttpClient$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, LH2/p;

    .line 57
    .line 58
    invoke-direct {v1}, LH2/p;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->hostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/OkHttpClient$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/4 v1, 0x1

    .line 66
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->retryOnConnectionFailure(Z)Lokhttp3/OkHttpClient$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    new-instance v1, Lretrofit2/Retrofit$Builder;

    .line 75
    .line 76
    invoke-direct {v1}, Lretrofit2/Retrofit$Builder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, v0}, Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const-string v1, "https://dataserver.auraudio.com/"

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {}, Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;->create()Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addCallAdapterFactory(Lretrofit2/CallAdapter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-static {v1}, Lretrofit2/converter/gson/GsonConverterFactory;->create(Lcom/google/gson/Gson;)Lretrofit2/converter/gson/GsonConverterFactory;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0}, Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    return-object v0
.end method

.method public m(Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
    .locals 4

    .line 1
    new-instance v0, LI4/b;

    .line 2
    .line 3
    invoke-direct {v0}, LI4/b;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrcPath()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getAlbumName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    new-instance v3, Ljava/io/File;

    .line 31
    .line 32
    invoke-direct {v3, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 36
    .line 37
    invoke-virtual {v1, v3}, LI4/b;->s(Ljava/io/File;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 41
    .line 42
    invoke-virtual {v1, p1}, LI4/b;->o(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 46
    .line 47
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSinger()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v1, v3}, LI4/b;->m(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 55
    .line 56
    invoke-virtual {v1, v2}, LI4/b;->l(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 60
    .line 61
    invoke-virtual {v1, p3}, LI4/b;->p(I)V

    .line 62
    .line 63
    .line 64
    iget-object p3, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    invoke-virtual {p3, v1}, LI4/b;->v(I)V

    .line 68
    .line 69
    .line 70
    iget-object p3, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 71
    .line 72
    const-string v1, "14545"

    .line 73
    .line 74
    invoke-virtual {p3, v1}, LI4/b;->r(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget-object p3, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 78
    .line 79
    if-nez v0, :cond_1

    .line 80
    .line 81
    const-string v0, "null"

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    :goto_0
    invoke-virtual {p3, v0}, LI4/b;->q(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object p3, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 92
    .line 93
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrcUrl()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {p3, v0}, LI4/b;->t(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    iget-object p3, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 101
    .line 102
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicName()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p3, p2}, LI4/b;->u(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, p1}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->k(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public n(Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LI4/b;

    .line 10
    .line 11
    invoke-direct {v1}, LI4/b;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 15
    .line 16
    invoke-virtual {v1, p1}, LI4/b;->o(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 20
    .line 21
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSinger()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p1, v1}, LI4/b;->m(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 29
    .line 30
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getAlbumName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p1, v1}, LI4/b;->l(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {p1, v1}, LI4/b;->n(Ljava/io/File;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 44
    .line 45
    invoke-virtual {p1, v1}, LI4/b;->s(Ljava/io/File;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 49
    .line 50
    invoke-virtual {p1, p3}, LI4/b;->p(I)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 54
    .line 55
    const/4 p3, 0x0

    .line 56
    invoke-virtual {p1, p3}, LI4/b;->v(I)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 60
    .line 61
    const-string p3, "14545"

    .line 62
    .line 63
    invoke-virtual {p1, p3}, LI4/b;->r(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 67
    .line 68
    if-nez v0, :cond_0

    .line 69
    .line 70
    const-string p3, "null"

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    :goto_0
    invoke-virtual {p1, p3}, LI4/b;->q(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 81
    .line 82
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrcUrl()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p3

    .line 86
    invoke-virtual {p1, p3}, LI4/b;->t(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 90
    .line 91
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-virtual {p1, p2}, LI4/b;->u(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    return-object p0
.end method

.method public final o(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;)Lretrofit2/Call;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;",
            ")",
            "Lretrofit2/Call<",
            "Lokhttp3/ResponseBody;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LI4/b;->e()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, ""

    .line 8
    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 12
    .line 13
    invoke-virtual {v0}, LI4/b;->c()Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 18
    .line 19
    invoke-virtual {v2}, LI4/b;->h()Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "lyricFile"

    .line 24
    .line 25
    const-string v4, "coverFile"

    .line 26
    .line 27
    const-string v5, "multipart/form-data"

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-static {v5}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1, v0}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/io/File;)Lokhttp3/RequestBody;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v5}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-static {v5, v2}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/io/File;)Lokhttp3/RequestBody;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v4, v0, v1}, Lokhttp3/MultipartBody$Part;->createFormData(Ljava/lang/String;Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/MultipartBody$Part;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-static {v3, v1, v5}, Lokhttp3/MultipartBody$Part;->createFormData(Ljava/lang/String;Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/MultipartBody$Part;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :goto_0
    move-object v8, v0

    .line 66
    move-object v9, v1

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    const-string v6, "UploadLrcAndCover"

    .line 69
    .line 70
    if-nez v0, :cond_1

    .line 71
    .line 72
    const-string v0, "tag-n,2-18 , coverFile is null, "

    .line 73
    .line 74
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    invoke-static {v5}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v0, v2}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/io/File;)Lokhttp3/RequestBody;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-static {v3, v2, v0}, Lokhttp3/MultipartBody$Part;->createFormData(Ljava/lang/String;Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/MultipartBody$Part;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {v1, v1}, Lokhttp3/MultipartBody$Part;->createFormData(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/MultipartBody$Part;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    move-object v9, v0

    .line 98
    move-object v8, v1

    .line 99
    goto :goto_1

    .line 100
    :cond_1
    const-string v2, "tag-n,2-18 , LyricFile is null, "

    .line 101
    .line 102
    invoke-static {v6, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    invoke-static {v5}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-static {v2, v0}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/io/File;)Lokhttp3/RequestBody;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {v4, v0, v2}, Lokhttp3/MultipartBody$Part;->createFormData(Ljava/lang/String;Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/MultipartBody$Part;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-static {v1, v1}, Lokhttp3/MultipartBody$Part;->createFormData(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/MultipartBody$Part;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    goto :goto_0

    .line 126
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 127
    .line 128
    invoke-virtual {v0}, LI4/b;->b()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 133
    .line 134
    invoke-virtual {v0}, LI4/b;->a()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 139
    .line 140
    invoke-virtual {v0}, LI4/b;->j()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 145
    .line 146
    invoke-virtual {v0}, LI4/b;->g()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 151
    .line 152
    invoke-virtual {v0}, LI4/b;->k()I

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 157
    .line 158
    invoke-virtual {v0}, LI4/b;->f()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v10

    .line 162
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 163
    .line 164
    invoke-virtual {v0}, LI4/b;->e()I

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 169
    .line 170
    invoke-virtual {v0}, LI4/b;->d()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v12

    .line 174
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 175
    .line 176
    invoke-virtual {v0}, LI4/b;->i()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v13

    .line 180
    move-object v2, p1

    .line 181
    invoke-interface/range {v2 .. v13}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;->uploadMUsicAlbumCoverAndLrc(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILokhttp3/MultipartBody$Part;Lokhttp3/MultipartBody$Part;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    return-object p1

    .line 186
    :cond_2
    invoke-static {v1, v1}, Lokhttp3/MultipartBody$Part;->createFormData(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/MultipartBody$Part;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 191
    .line 192
    invoke-virtual {v0}, LI4/b;->b()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 197
    .line 198
    invoke-virtual {v0}, LI4/b;->a()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 203
    .line 204
    invoke-virtual {v0}, LI4/b;->j()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 209
    .line 210
    invoke-virtual {v0}, LI4/b;->g()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 215
    .line 216
    invoke-virtual {v0}, LI4/b;->k()I

    .line 217
    .line 218
    .line 219
    move-result v5

    .line 220
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 221
    .line 222
    invoke-virtual {v0}, LI4/b;->f()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 227
    .line 228
    invoke-virtual {v0}, LI4/b;->e()I

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 233
    .line 234
    invoke-virtual {v0}, LI4/b;->d()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v10

    .line 238
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b:LI4/b;

    .line 239
    .line 240
    invoke-virtual {v0}, LI4/b;->i()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v11

    .line 244
    move-object v0, p1

    .line 245
    move-object v6, v7

    .line 246
    invoke-interface/range {v0 .. v11}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;->uploadMUsicAlbumCoverAndLrc(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILokhttp3/MultipartBody$Part;Lokhttp3/MultipartBody$Part;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    return-object p1
.end method
