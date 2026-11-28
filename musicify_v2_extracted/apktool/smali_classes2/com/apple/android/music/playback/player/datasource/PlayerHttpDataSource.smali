.class final Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/DataSource;


# static fields
.field private static final CONTENT_RANGE_PATTERN:Ljava/util/regex/Pattern;

.field public static final DEFAULT_CONNECT_TIMEOUT:I = 0xfa0

.field public static final DEFAULT_READ_TIMEOUT:I = 0x7d0

.field public static final LOCATION_HEADER:Ljava/lang/String; = "Location"

.field public static final MAX_HTTP_REDIRECTS_ALLOWED:I = 0x5

.field private static final TAG:Ljava/lang/String; = "PlayerHttpDataSource"

.field private static final skipBufferReference:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "[B>;"
        }
    .end annotation
.end field


# instance fields
.field private final connectTimeoutMs:I

.field private connection:Ljava/net/HttpURLConnection;

.field private final cookieManager:Ljava/net/CookieManager;

.field private dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

.field private final dataType:I

.field private inputStream:Ljava/io/InputStream;

.field private numOfRedirects:I

.field private final playbackSessionId:Ljava/util/UUID;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private final readTimeoutMs:I

.field private skipByteCount:J

.field private totalByteCount:J

.field private totalBytesRead:J

.field private totalBytesSkipped:J

.field private final transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

.field private final userAgent:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "^bytes (\\d+)-(\\d+)/(\\d+)$"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->CONTENT_RANGE_PATTERN:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->skipBufferReference:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/net/CookieManager;Ljava/util/UUID;Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 9

    const/16 v7, 0xfa0

    const/16 v8, 0x7d0

    move-object v0, p0

    move v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 11
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;-><init>(ILjava/lang/String;Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/net/CookieManager;Ljava/util/UUID;Lcom/google/android/exoplayer2/upstream/TransferListener;II)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/net/CookieManager;Ljava/util/UUID;Lcom/google/android/exoplayer2/upstream/TransferListener;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataType:I

    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->userAgent:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 5
    iput-object p4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->cookieManager:Ljava/net/CookieManager;

    .line 6
    iput-object p5, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->playbackSessionId:Ljava/util/UUID;

    .line 7
    iput-object p6, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 8
    iput p7, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connectTimeoutMs:I

    .line 9
    iput p8, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->readTimeoutMs:I

    const/4 p1, 0x0

    .line 10
    iput p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->numOfRedirects:I

    return-void
.end method

.method private canRedirect()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->numOfRedirects:I

    .line 2
    .line 3
    const/4 v0, 0x5

    .line 4
    if-ge p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method private closeConnection(Ljava/net/HttpURLConnection;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    :cond_0
    return-void
.end method

.method private convertCookiesToRFC2109(Lcom/google/android/exoplayer2/upstream/DataSpec;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->cookieManager:Ljava/net/CookieManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/net/CookieManager;->getCookieStore()Ljava/net/CookieStore;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p0, p1}, Ljava/net/CookieStore;->get(Ljava/net/URI;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/net/HttpCookie;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/net/HttpCookie;->getVersion()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-lez v2, :cond_0

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v1, v2}, Ljava/net/HttpCookie;->setVersion(I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p0, p1, v1}, Ljava/net/CookieStore;->add(Ljava/net/URI;Ljava/net/HttpCookie;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void
.end method

.method private static createSslSocketFactory()Ljavax/net/ssl/SSLSocketFactory;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource$1;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    new-array v1, v1, [Ljavax/net/ssl/TrustManager;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    aput-object v0, v1, v2

    .line 11
    .line 12
    const-string v0, "TLS"

    .line 13
    .line 14
    invoke-static {v0}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v2, Ljava/security/SecureRandom;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/security/SecureRandom;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-virtual {v0, v3, v1, v2}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method private static getAcceptLanguage()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    return-object v1

    .line 20
    :cond_0
    const-string v2, "-"

    .line 21
    .line 22
    invoke-static {v1, v2, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method private static getContentLength(Ljava/net/HttpURLConnection;)J
    .locals 6

    .line 1
    const-string v0, "Content-Length"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    goto :goto_0

    .line 20
    :catch_0
    :cond_0
    const-wide/16 v0, -0x1

    .line 21
    .line 22
    :goto_0
    const-string v2, "Content-Range"

    .line 23
    .line 24
    invoke-virtual {p0, v2}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_2

    .line 35
    .line 36
    sget-object v2, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->CONTENT_RANGE_PATTERN:Ljava/util/regex/Pattern;

    .line 37
    .line 38
    invoke-virtual {v2, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    const/4 v2, 0x2

    .line 49
    :try_start_1
    invoke-virtual {p0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 54
    .line 55
    .line 56
    move-result-wide v2

    .line 57
    const/4 v4, 0x1

    .line 58
    invoke-virtual {p0, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 63
    .line 64
    .line 65
    move-result-wide v4

    .line 66
    sub-long/2addr v2, v4

    .line 67
    const-wide/16 v4, 0x1

    .line 68
    .line 69
    add-long/2addr v2, v4

    .line 70
    const-wide/16 v4, 0x0

    .line 71
    .line 72
    cmp-long p0, v0, v4

    .line 73
    .line 74
    if-gez p0, :cond_1

    .line 75
    .line 76
    move-wide v0, v2

    .line 77
    goto :goto_1

    .line 78
    :cond_1
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 79
    .line 80
    .line 81
    move-result-wide v0
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 82
    :catch_1
    :cond_2
    :goto_1
    return-wide v0
.end method

.method private getRedirectLocation(Ljava/net/HttpURLConnection;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, "Location"

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/util/List;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Ljava/lang/String;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return-object p0
.end method

.method private handleRedirectLocation(Ljava/net/HttpURLConnection;)Ljava/net/HttpURLConnection;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->getRedirectLocation(Ljava/net/HttpURLConnection;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->openRedirectConnection(Ljava/lang/String;)Ljava/net/HttpURLConnection;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->closeConnection(Ljava/net/HttpURLConnection;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v2, "Error connecting to "

    .line 19
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 24
    .line 25
    iget-object v2, v2, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 26
    .line 27
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    invoke-direct {p1, v1, v0, p0, v2}, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;-><init>(Ljava/lang/String;Ljava/io/IOException;Lcom/google/android/exoplayer2/upstream/DataSpec;I)V

    .line 42
    .line 43
    .line 44
    throw p1
.end method

.method private hasRedirectLocation(Ljava/net/HttpURLConnection;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->getRedirectLocation(Ljava/net/HttpURLConnection;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private isRedirect(I)Z
    .locals 0

    .line 1
    const/16 p0, 0x12c

    .line 2
    .line 3
    if-lt p1, p0, :cond_0

    .line 4
    .line 5
    const/16 p0, 0x190

    .line 6
    .line 7
    if-ge p1, p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method private openConnection(Lcom/google/android/exoplayer2/upstream/DataSpec;)Ljava/net/HttpURLConnection;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Llb/a;->n()Z

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/net/HttpURLConnection;

    .line 24
    .line 25
    instance-of v1, v0, Ljavax/net/ssl/HttpsURLConnection;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    move-object v1, v0

    .line 30
    check-cast v1, Ljavax/net/ssl/HttpsURLConnection;

    .line 31
    .line 32
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->createSslSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, v2}, Ljavax/net/ssl/HttpsURLConnection;->setSSLSocketFactory(Ljavax/net/ssl/SSLSocketFactory;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catch_0
    move-exception v1

    .line 41
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 42
    .line 43
    .line 44
    :cond_0
    :goto_0
    iget v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connectTimeoutMs:I

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 47
    .line 48
    .line 49
    iget v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->readTimeoutMs:I

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 52
    .line 53
    .line 54
    iget v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataType:I

    .line 55
    .line 56
    invoke-static {v1}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->shouldUseHttpCache(I)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-virtual {v0, v1}, Ljava/net/URLConnection;->setUseCaches(Z)V

    .line 61
    .line 62
    .line 63
    const-string v1, "Accept"

    .line 64
    .line 65
    const-string v2, "*/*"

    .line 66
    .line 67
    invoke-virtual {v0, v1, v2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v1, "Accept-Language"

    .line 71
    .line 72
    invoke-static {}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->getAcceptLanguage()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v0, v1, v2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string v1, "User-Agent"

    .line 80
    .line 81
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->userAgent:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, v1, v2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->playbackSessionId:Ljava/util/UUID;

    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const-string v2, "X-Playback-Session-Id"

    .line 93
    .line 94
    invoke-virtual {v0, v2, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->convertCookiesToRFC2109(Lcom/google/android/exoplayer2/upstream/DataSpec;)V

    .line 98
    .line 99
    .line 100
    const/4 p0, 0x1

    .line 101
    invoke-virtual {v0, p0}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, p0}, Lcom/google/android/exoplayer2/upstream/DataSpec;->isFlagSet(I)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_1

    .line 109
    .line 110
    const-string v1, "Accept-Encoding"

    .line 111
    .line 112
    const-string v2, "identity"

    .line 113
    .line 114
    invoke-virtual {v0, v1, v2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :cond_1
    iget-wide v1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 118
    .line 119
    iget-wide v3, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->length:J

    .line 120
    .line 121
    const-wide/16 v5, 0x0

    .line 122
    .line 123
    cmp-long v5, v1, v5

    .line 124
    .line 125
    const-wide/16 v6, -0x1

    .line 126
    .line 127
    if-nez v5, :cond_2

    .line 128
    .line 129
    cmp-long v5, v3, v6

    .line 130
    .line 131
    if-eqz v5, :cond_4

    .line 132
    .line 133
    :cond_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    const-string v8, "bytes="

    .line 136
    .line 137
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v5, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const/16 v8, 0x2d

    .line 144
    .line 145
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    cmp-long v6, v3, v6

    .line 149
    .line 150
    if-eqz v6, :cond_3

    .line 151
    .line 152
    add-long/2addr v3, v1

    .line 153
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    :cond_3
    const-string v1, "Range"

    .line 157
    .line 158
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-virtual {v0, v1, v2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    :cond_4
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->httpBody:[B

    .line 166
    .line 167
    if-eqz p1, :cond_6

    .line 168
    .line 169
    const-string v1, "POST"

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, p0}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 175
    .line 176
    .line 177
    array-length p0, p1

    .line 178
    if-nez p0, :cond_5

    .line 179
    .line 180
    invoke-virtual {v0}, Ljava/net/URLConnection;->connect()V

    .line 181
    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_5
    array-length p0, p1

    .line 185
    invoke-virtual {v0, p0}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0}, Ljava/net/URLConnection;->connect()V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    invoke-virtual {p0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0}, Ljava/io/OutputStream;->close()V

    .line 199
    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_6
    invoke-virtual {v0}, Ljava/net/URLConnection;->connect()V

    .line 203
    .line 204
    .line 205
    :goto_1
    return-object v0
.end method

.method private openRedirectConnection(Ljava/lang/String;)Ljava/net/HttpURLConnection;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->canRedirect()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    iget v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->numOfRedirects:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    add-int/2addr v1, v2

    .line 12
    iput v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->numOfRedirects:I

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 15
    .line 16
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v1, p1}, Lcom/google/android/exoplayer2/upstream/DataSpec;->withUri(Landroid/net/Uri;)Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :try_start_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->openConnection(Lcom/google/android/exoplayer2/upstream/DataSpec;)Ljava/net/HttpURLConnection;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 29
    .line 30
    .line 31
    move-result p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->isRedirect(I)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->hasRedirectLocation(Ljava/net/HttpURLConnection;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 45
    .line 46
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->getRedirectLocation(Ljava/net/HttpURLConnection;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-object v0

    .line 52
    :catch_0
    move-exception v1

    .line 53
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->closeConnection(Ljava/net/HttpURLConnection;)V

    .line 54
    .line 55
    .line 56
    new-instance p0, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 57
    .line 58
    new-instance v0, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    const-string v3, "Error connecting to "

    .line 61
    .line 62
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object v3, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 66
    .line 67
    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-direct {p0, v0, v1, p1, v2}, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;-><init>(Ljava/lang/String;Ljava/io/IOException;Lcom/google/android/exoplayer2/upstream/DataSpec;I)V

    .line 79
    .line 80
    .line 81
    throw p0

    .line 82
    :cond_1
    return-object v0
.end method

.method private static shouldUseHttpCache(I)Z
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p0, v0, :cond_0

    .line 3
    .line 4
    const/4 p0, 0x1

    .line 5
    return p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method private skip()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalBytesSkipped:J

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->skipByteCount:J

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sget-object v0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->skipBufferReference:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, [B

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    const/16 v0, 0x1000

    .line 22
    .line 23
    new-array v0, v0, [B

    .line 24
    .line 25
    :cond_1
    :goto_0
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalBytesSkipped:J

    .line 26
    .line 27
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->skipByteCount:J

    .line 28
    .line 29
    cmp-long v5, v1, v3

    .line 30
    .line 31
    if-eqz v5, :cond_4

    .line 32
    .line 33
    sub-long/2addr v3, v1

    .line 34
    array-length v1, v0

    .line 35
    int-to-long v1, v1

    .line 36
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 37
    .line 38
    .line 39
    move-result-wide v1

    .line 40
    long-to-int v1, v1

    .line 41
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->inputStream:Ljava/io/InputStream;

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    invoke-virtual {v2, v0, v3, v1}, Ljava/io/InputStream;->read([BII)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_3

    .line 53
    .line 54
    const/4 v2, -0x1

    .line 55
    if-eq v1, v2, :cond_2

    .line 56
    .line 57
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalBytesSkipped:J

    .line 58
    .line 59
    int-to-long v4, v1

    .line 60
    add-long/2addr v2, v4

    .line 61
    iput-wide v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalBytesSkipped:J

    .line 62
    .line 63
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 64
    .line 65
    if-eqz v2, :cond_1

    .line 66
    .line 67
    iget-object v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 68
    .line 69
    const/4 v4, 0x1

    .line 70
    invoke-interface {v2, p0, v3, v4, v1}, Lcom/google/android/exoplayer2/upstream/TransferListener;->onBytesTransferred(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;ZI)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    new-instance p0, Ljava/io/EOFException;

    .line 75
    .line 76
    invoke-direct {p0}, Ljava/io/EOFException;-><init>()V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_3
    new-instance p0, Ljava/io/InterruptedIOException;

    .line 81
    .line 82
    invoke-direct {p0}, Ljava/io/InterruptedIOException;-><init>()V

    .line 83
    .line 84
    .line 85
    throw p0

    .line 86
    :cond_4
    sget-object p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->skipBufferReference:Ljava/util/concurrent/atomic/AtomicReference;

    .line 87
    .line 88
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method


# virtual methods
.method public addTransferListener(Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 0

    .line 1
    return-void
.end method

.method public close()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->inputStream:Ljava/io/InputStream;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move v2, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v2, 0x0

    .line 9
    :goto_0
    const/4 v3, 0x0

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    :try_start_0
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    goto :goto_2

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_1

    .line 18
    :catch_0
    move-exception v0

    .line 19
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    goto :goto_2

    .line 23
    :catch_1
    move-exception v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    goto :goto_2

    .line 28
    :catch_2
    move-exception v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :goto_1
    iput-object v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->inputStream:Ljava/io/InputStream;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 36
    .line 37
    invoke-direct {p0, v3}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->closeConnection(Ljava/net/HttpURLConnection;)V

    .line 38
    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    iget-object v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 47
    .line 48
    invoke-interface {v2, p0, v3, v1}, Lcom/google/android/exoplayer2/upstream/TransferListener;->onTransferEnd(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Z)V

    .line 49
    .line 50
    .line 51
    :cond_1
    throw v0

    .line 52
    :cond_2
    :goto_2
    iput-object v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->inputStream:Ljava/io/InputStream;

    .line 53
    .line 54
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 55
    .line 56
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->closeConnection(Ljava/net/HttpURLConnection;)V

    .line 57
    .line 58
    .line 59
    if-eqz v2, :cond_3

    .line 60
    .line 61
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 66
    .line 67
    invoke-interface {v0, p0, v2, v1}, Lcom/google/android/exoplayer2/upstream/TransferListener;->onTransferEnd(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Z)V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void
.end method

.method public getResponseHeaders()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p0}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public getUri()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object p0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 19
    .line 20
    return-object p0
.end method

.method public isReadingFromNetwork()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->inputStream:Ljava/io/InputStream;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "Error connecting to "

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_9

    .line 10
    .line 11
    iget-object v1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 12
    .line 13
    if-eqz v1, :cond_8

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_8

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->cookieManager:Ljava/net/CookieManager;

    .line 26
    .line 27
    invoke-static {v1}, Ljava/net/CookieHandler;->setDefault(Ljava/net/CookieHandler;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 31
    .line 32
    const-wide/16 v1, 0x0

    .line 33
    .line 34
    iput-wide v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalByteCount:J

    .line 35
    .line 36
    iput-wide v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->skipByteCount:J

    .line 37
    .line 38
    iput-wide v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalBytesRead:J

    .line 39
    .line 40
    iput-wide v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalBytesSkipped:J

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    :try_start_0
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/upstream/DataSpec;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->openConnection(Lcom/google/android/exoplayer2/upstream/DataSpec;)Ljava/net/HttpURLConnection;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    iput-object v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 51
    .line 52
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 53
    .line 54
    .line 55
    move-result v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 56
    invoke-direct {p0, v4}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->isRedirect(I)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_1

    .line 61
    .line 62
    iget-object v5, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 63
    .line 64
    invoke-direct {p0, v5}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->hasRedirectLocation(Ljava/net/HttpURLConnection;)Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    if-eqz v5, :cond_1

    .line 69
    .line 70
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->canRedirect()Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_1

    .line 75
    .line 76
    iget-object v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 77
    .line 78
    invoke-direct {p0, v4}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->handleRedirectLocation(Ljava/net/HttpURLConnection;)Ljava/net/HttpURLConnection;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    if-eqz v4, :cond_0

    .line 83
    .line 84
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 85
    .line 86
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->closeConnection(Ljava/net/HttpURLConnection;)V

    .line 87
    .line 88
    .line 89
    iput-object v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 90
    .line 91
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    goto :goto_0

    .line 96
    :cond_0
    new-instance p0, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 97
    .line 98
    new-instance v1, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 104
    .line 105
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-direct {p0, v0, p1, v3}, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;-><init>(Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/DataSpec;I)V

    .line 117
    .line 118
    .line 119
    throw p0

    .line 120
    :cond_1
    :goto_0
    const/16 v0, 0xc8

    .line 121
    .line 122
    if-lt v4, v0, :cond_7

    .line 123
    .line 124
    const/16 v5, 0x12b

    .line 125
    .line 126
    if-gt v4, v5, :cond_7

    .line 127
    .line 128
    if-ne v4, v0, :cond_2

    .line 129
    .line 130
    iget-wide v4, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 131
    .line 132
    cmp-long v0, v4, v1

    .line 133
    .line 134
    if-eqz v0, :cond_2

    .line 135
    .line 136
    iput-wide v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->skipByteCount:J

    .line 137
    .line 138
    :cond_2
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 139
    .line 140
    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    iput-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->inputStream:Ljava/io/InputStream;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 145
    .line 146
    invoke-virtual {p1, v3}, Lcom/google/android/exoplayer2/upstream/DataSpec;->isFlagSet(I)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_3

    .line 151
    .line 152
    iget-wide v0, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->length:J

    .line 153
    .line 154
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalByteCount:J

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_3
    iget-wide v0, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->length:J

    .line 158
    .line 159
    const-wide/16 v4, -0x1

    .line 160
    .line 161
    cmp-long v2, v0, v4

    .line 162
    .line 163
    if-eqz v2, :cond_4

    .line 164
    .line 165
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalByteCount:J

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 169
    .line 170
    invoke-static {v0}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->getContentLength(Ljava/net/HttpURLConnection;)J

    .line 171
    .line 172
    .line 173
    move-result-wide v0

    .line 174
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalByteCount:J

    .line 175
    .line 176
    cmp-long v2, v0, v4

    .line 177
    .line 178
    if-eqz v2, :cond_5

    .line 179
    .line 180
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->skipByteCount:J

    .line 181
    .line 182
    sub-long/2addr v0, v4

    .line 183
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalByteCount:J

    .line 184
    .line 185
    :cond_5
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 186
    .line 187
    if-eqz v0, :cond_6

    .line 188
    .line 189
    invoke-interface {v0, p0, p1, v3}, Lcom/google/android/exoplayer2/upstream/TransferListener;->onTransferStart(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Z)V

    .line 190
    .line 191
    .line 192
    :cond_6
    iget-wide p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalByteCount:J

    .line 193
    .line 194
    return-wide p0

    .line 195
    :catch_0
    move-exception v0

    .line 196
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 197
    .line 198
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->closeConnection(Ljava/net/HttpURLConnection;)V

    .line 199
    .line 200
    .line 201
    new-instance p0, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 202
    .line 203
    invoke-direct {p0, v0, p1, v3}, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;-><init>(Ljava/io/IOException;Lcom/google/android/exoplayer2/upstream/DataSpec;I)V

    .line 204
    .line 205
    .line 206
    throw p0

    .line 207
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 208
    .line 209
    invoke-virtual {v0}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 214
    .line 215
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->closeConnection(Ljava/net/HttpURLConnection;)V

    .line 216
    .line 217
    .line 218
    new-instance p0, Lcom/google/android/exoplayer2/upstream/HttpDataSource$InvalidResponseCodeException;

    .line 219
    .line 220
    invoke-direct {p0, v4, v0, p1}, Lcom/google/android/exoplayer2/upstream/HttpDataSource$InvalidResponseCodeException;-><init>(ILjava/util/Map;Lcom/google/android/exoplayer2/upstream/DataSpec;)V

    .line 221
    .line 222
    .line 223
    throw p0

    .line 224
    :catch_1
    move-exception v1

    .line 225
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->connection:Ljava/net/HttpURLConnection;

    .line 226
    .line 227
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->closeConnection(Ljava/net/HttpURLConnection;)V

    .line 228
    .line 229
    .line 230
    new-instance p0, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 231
    .line 232
    new-instance v2, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    iget-object v0, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 238
    .line 239
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-direct {p0, v0, v1, p1, v3}, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;-><init>(Ljava/lang/String;Ljava/io/IOException;Lcom/google/android/exoplayer2/upstream/DataSpec;I)V

    .line 251
    .line 252
    .line 253
    throw p0

    .line 254
    :cond_8
    new-instance p0, Ljava/io/IOException;

    .line 255
    .line 256
    const-string p1, "ERROR invalid dataSpec Uri"

    .line 257
    .line 258
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    throw p0

    .line 262
    :cond_9
    new-instance p0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 263
    .line 264
    const-string p1, "Network unreachable with current settings"

    .line 265
    .line 266
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;-><init>(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    throw p0
.end method

.method public read([BII)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->skip()V

    .line 6
    .line 7
    .line 8
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalByteCount:J

    .line 9
    .line 10
    const-wide/16 v2, -0x1

    .line 11
    .line 12
    cmp-long v2, v0, v2

    .line 13
    .line 14
    const/4 v3, -0x1

    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalBytesRead:J

    .line 18
    .line 19
    sub-long/2addr v0, v4

    .line 20
    const-wide/16 v4, 0x0

    .line 21
    .line 22
    cmp-long v2, v0, v4

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    return v3

    .line 27
    :cond_1
    int-to-long v4, p3

    .line 28
    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    long-to-int p3, v0

    .line 33
    :cond_2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->inputStream:Ljava/io/InputStream;

    .line 34
    .line 35
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/InputStream;->read([BII)I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-ne p1, v3, :cond_3

    .line 40
    .line 41
    return v3

    .line 42
    :cond_3
    iget-wide p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalBytesRead:J

    .line 43
    .line 44
    int-to-long v0, p1

    .line 45
    add-long/2addr p2, v0

    .line 46
    iput-wide p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->totalBytesRead:J

    .line 47
    .line 48
    iget-object p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 49
    .line 50
    if-eqz p2, :cond_4

    .line 51
    .line 52
    iget-object p3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 53
    .line 54
    const/4 v0, 0x1

    .line 55
    invoke-interface {p2, p0, p3, v0, p1}, Lcom/google/android/exoplayer2/upstream/TransferListener;->onBytesTransferred(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;ZI)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    return p1

    .line 59
    :catch_0
    move-exception p1

    .line 60
    goto :goto_0

    .line 61
    :cond_4
    return p1

    .line 62
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 63
    .line 64
    iget-object p2, p2, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    new-instance p2, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 70
    .line 71
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 72
    .line 73
    const/4 p3, 0x2

    .line 74
    invoke-direct {p2, p1, p0, p3}, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;-><init>(Ljava/io/IOException;Lcom/google/android/exoplayer2/upstream/DataSpec;I)V

    .line 75
    .line 76
    .line 77
    throw p2
.end method
