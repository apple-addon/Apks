.class public Lcom/sun/jersey/api/client/WebResourceLinkHeaders;
.super Lcom/sun/jersey/core/header/LinkHeaders;
.source "SourceFile"


# instance fields
.field private final c:Lcom/sun/jersey/api/client/Client;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/Client;Ljavax/ws/rs/core/MultivaluedMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/client/Client;",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2}, Lcom/sun/jersey/core/header/LinkHeaders;-><init>(Ljavax/ws/rs/core/MultivaluedMap;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/api/client/WebResourceLinkHeaders;->c:Lcom/sun/jersey/api/client/Client;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public resource(Ljava/lang/String;)Lcom/sun/jersey/api/client/WebResource;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/header/LinkHeaders;->getLink(Ljava/lang/String;)Lcom/sun/jersey/core/header/LinkHeader;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/api/client/WebResourceLinkHeaders;->c:Lcom/sun/jersey/api/client/Client;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/LinkHeader;->getUri()Ljava/net/URI;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/client/Client;->resource(Ljava/net/URI;)Lcom/sun/jersey/api/client/WebResource;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public viewResource(Ljava/lang/String;)Lcom/sun/jersey/api/client/ViewResource;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/header/LinkHeaders;->getLink(Ljava/lang/String;)Lcom/sun/jersey/core/header/LinkHeader;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/api/client/WebResourceLinkHeaders;->c:Lcom/sun/jersey/api/client/Client;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/LinkHeader;->getUri()Ljava/net/URI;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/client/Client;->viewResource(Ljava/net/URI;)Lcom/sun/jersey/api/client/ViewResource;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
