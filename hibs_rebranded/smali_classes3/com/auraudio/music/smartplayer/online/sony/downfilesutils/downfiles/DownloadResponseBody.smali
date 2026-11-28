.class public Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;
.super Lokhttp3/ResponseBody;
.source "SourceFile"


# instance fields
.field private bufferedSource:Lokio/BufferedSource;

.field private progressListener:LS5/a;

.field private responseBody:Lokhttp3/ResponseBody;


# direct methods
.method public constructor <init>(Lokhttp3/ResponseBody;LS5/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lokhttp3/ResponseBody;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;->responseBody:Lokhttp3/ResponseBody;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;->progressListener:LS5/a;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;)LS5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;->progressListener:LS5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;)Lokhttp3/ResponseBody;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;->responseBody:Lokhttp3/ResponseBody;

    .line 2
    .line 3
    return-object p0
.end method

.method private source(Lokio/Source;)Lokio/Source;
    .locals 1

    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody$1;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody$1;-><init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;Lokio/Source;)V

    return-object v0
.end method


# virtual methods
.method public contentLength()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;->responseBody:Lokhttp3/ResponseBody;

    .line 2
    .line 3
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->contentLength()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public contentType()Lokhttp3/MediaType;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;->responseBody:Lokhttp3/ResponseBody;

    .line 2
    .line 3
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public source()Lokio/BufferedSource;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;->bufferedSource:Lokio/BufferedSource;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;->responseBody:Lokhttp3/ResponseBody;

    invoke-virtual {v0}, Lokhttp3/ResponseBody;->source()Lokio/BufferedSource;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;->source(Lokio/Source;)Lokio/Source;

    move-result-object v0

    invoke-static {v0}, Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;->bufferedSource:Lokio/BufferedSource;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadResponseBody;->bufferedSource:Lokio/BufferedSource;

    return-object v0
.end method
