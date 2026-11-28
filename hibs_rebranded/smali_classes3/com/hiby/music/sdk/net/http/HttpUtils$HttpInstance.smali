.class Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/net/http/HttpUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HttpInstance"
.end annotation


# instance fields
.field current_pos:J

.field end_pos:J

.field ended:Z

.field handle:I

.field reconnect_count:I

.field seek_count:I

.field size:J

.field start_pos:J

.field stream:Ljava/io/InputStream;

.field stremConn:Ljavax/net/ssl/HttpsURLConnection;

.field stremConn2:Ljava/net/HttpURLConnection;

.field uri:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->reconnect_count:I

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->ended:Z

    .line 8
    .line 9
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->uri:Ljava/lang/String;

    .line 10
    .line 11
    iput v0, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->seek_count:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public getHandle()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->handle:I

    .line 2
    .line 3
    return v0
.end method

.method public prepare()I
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->uri:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/HttpUtils;->access$000(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-long v0, v0

    .line 8
    iput-wide v0, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->size:J

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    cmp-long v4, v0, v2

    .line 13
    .line 14
    if-gtz v4, :cond_0

    .line 15
    .line 16
    const-string v0, "HttpUtils"

    .line 17
    .line 18
    const-string v1, "prepare : get size failed."

    .line 19
    .line 20
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 v0, -0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iput-wide v2, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->start_pos:J

    .line 26
    .line 27
    sget v4, Lcom/hiby/music/sdk/net/http/HttpUtils;->H:I

    .line 28
    .line 29
    add-int/lit8 v5, v4, 0x1

    .line 30
    .line 31
    sput v5, Lcom/hiby/music/sdk/net/http/HttpUtils;->H:I

    .line 32
    .line 33
    iput v4, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->handle:I

    .line 34
    .line 35
    const-wide/16 v4, 0x1

    .line 36
    .line 37
    sub-long/2addr v0, v4

    .line 38
    iput-wide v0, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->end_pos:J

    .line 39
    .line 40
    iput-wide v2, p0, Lcom/hiby/music/sdk/net/http/HttpUtils$HttpInstance;->current_pos:J

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    :goto_0
    return v0
.end method
