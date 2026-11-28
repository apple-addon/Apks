.class final Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$URLConnectionResponse;
.super Lcom/sun/jersey/api/client/ClientResponse;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "URLConnectionResponse"
.end annotation


# instance fields
.field private final method:Ljava/lang/String;

.field final synthetic this$0:Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;

.field private final uc:Ljava/net/HttpURLConnection;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;ILcom/sun/jersey/core/header/InBoundHeaders;Ljava/io/InputStream;Ljava/lang/String;Ljava/net/HttpURLConnection;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$URLConnectionResponse;->this$0:Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/RequestWriter;->getMessageBodyWorkers()Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p2, p3, p4, p1}, Lcom/sun/jersey/api/client/ClientResponse;-><init>(ILcom/sun/jersey/core/header/InBoundHeaders;Ljava/io/InputStream;Lcom/sun/jersey/spi/MessageBodyWorkers;)V

    .line 8
    .line 9
    .line 10
    iput-object p5, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$URLConnectionResponse;->method:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p6, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$URLConnectionResponse;->uc:Ljava/net/HttpURLConnection;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public hasEntity()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$URLConnectionResponse;->method:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "HEAD"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getEntityInputStream()Ljava/io/InputStream;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$URLConnectionResponse;->uc:Ljava/net/HttpURLConnection;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/net/URLConnection;->getContentLength()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-gtz v0, :cond_1

    .line 26
    .line 27
    const/4 v2, -0x1

    .line 28
    if-ne v0, v2, :cond_2

    .line 29
    .line 30
    :cond_1
    const/4 v1, 0x1

    .line 31
    :cond_2
    :goto_0
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$URLConnectionResponse;->uc:Ljava/net/HttpURLConnection;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getRequestMethod()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, " "

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$URLConnectionResponse;->uc:Ljava/net/HttpURLConnection;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v2, " returned a response status of "

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getStatus()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getClientResponseStatus()Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method
