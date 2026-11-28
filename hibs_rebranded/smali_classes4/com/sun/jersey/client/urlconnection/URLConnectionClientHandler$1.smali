.class Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;->_invoke(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;

.field final synthetic val$ro:Lcom/sun/jersey/api/client/ClientRequest;

.field final synthetic val$uc:Ljava/net/HttpURLConnection;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;Ljava/net/HttpURLConnection;Lcom/sun/jersey/api/client/ClientRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;->this$0:Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;->val$uc:Ljava/net/HttpURLConnection;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;->val$ro:Lcom/sun/jersey/api/client/ClientRequest;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onGetOutputStream()Ljava/io/OutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1$1;-><init>(Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public onRequestEntitySize(J)V
    .locals 3

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    const-wide/32 v0, 0x7fffffff

    .line 8
    .line 9
    .line 10
    cmp-long v2, p1, v0

    .line 11
    .line 12
    if-gez v2, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;->val$uc:Ljava/net/HttpURLConnection;

    .line 15
    .line 16
    long-to-int p2, p1

    .line 17
    invoke-virtual {v0, p2}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;->val$ro:Lcom/sun/jersey/api/client/ClientRequest;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getProperties()Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string p2, "com.sun.jersey.client.property.chunkedEncodingSize"

    .line 28
    .line 29
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    iget-object p2, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;->val$uc:Ljava/net/HttpURLConnection;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {p2, p1}, Ljava/net/HttpURLConnection;->setChunkedStreamingMode(I)V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_0
    return-void
.end method
