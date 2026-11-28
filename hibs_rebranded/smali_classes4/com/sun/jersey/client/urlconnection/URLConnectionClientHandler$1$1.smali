.class Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1$1;
.super Lcom/sun/jersey/api/client/CommittingOutputStream;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;->onGetOutputStream()Ljava/io/OutputStream;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1$1;->this$1:Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/sun/jersey/api/client/CommittingOutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public commit()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1$1;->this$1:Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;->this$0:Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;->val$ro:Lcom/sun/jersey/api/client/ClientRequest;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/ClientRequest;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v2, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1$1;->this$1:Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;

    .line 12
    .line 13
    iget-object v2, v2, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;->val$uc:Ljava/net/HttpURLConnection;

    .line 14
    .line 15
    invoke-static {v1, v0, v2}, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;->access$000(Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;Ljavax/ws/rs/core/MultivaluedMap;Ljava/net/HttpURLConnection;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public getOutputStream()Ljava/io/OutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1$1;->this$1:Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler$1;->val$uc:Ljava/net/HttpURLConnection;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
