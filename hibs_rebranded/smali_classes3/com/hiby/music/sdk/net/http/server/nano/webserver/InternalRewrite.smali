.class public Lcom/hiby/music/sdk/net/http/server/nano/webserver/InternalRewrite;
.super Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
.source "SourceFile"


# instance fields
.field private final headers:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final uri:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/util/Map;Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;->OK:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Status;

    .line 2
    .line 3
    new-instance v3, Ljava/io/ByteArrayInputStream;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    new-array v0, v0, [B

    .line 7
    .line 8
    invoke-direct {v3, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v4, 0x0

    .line 12
    .line 13
    const-string v2, "text/html"

    .line 14
    .line 15
    move-object v0, p0

    .line 16
    invoke-direct/range {v0 .. v5}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/IStatus;Ljava/lang/String;Ljava/io/InputStream;J)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/webserver/InternalRewrite;->headers:Ljava/util/Map;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/hiby/music/sdk/net/http/server/nano/webserver/InternalRewrite;->uri:Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public getHeaders()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/webserver/InternalRewrite;->headers:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/webserver/InternalRewrite;->uri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
