.class public abstract Lcom/sun/jersey/api/client/PartialRequestBuilder;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/RequestBuilder;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Lcom/sun/jersey/api/client/RequestBuilder;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/api/client/RequestBuilder<",
        "TT;>;"
    }
.end annotation


# instance fields
.field protected entity:Ljava/lang/Object;

.field protected metadata:Ljavax/ws/rs/core/MultivaluedMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/sun/jersey/core/header/OutBoundHeaders;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/sun/jersey/core/header/OutBoundHeaders;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    .line 10
    .line 11
    return-void
.end method

.method private getMetadata()Ljavax/ws/rs/core/MultivaluedMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lcom/sun/jersey/core/header/OutBoundHeaders;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/sun/jersey/core/header/OutBoundHeaders;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    .line 12
    .line 13
    return-object v0
.end method


# virtual methods
.method public varargs accept([Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 3
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    .line 4
    invoke-direct {p0}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->getMetadata()Ljavax/ws/rs/core/MultivaluedMap;

    move-result-object v3

    const-string v4, "Accept"

    invoke-interface {v3, v4, v2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public varargs accept([Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljavax/ws/rs/core/MediaType;",
            ")TT;"
        }
    .end annotation

    .line 1
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    .line 2
    invoke-direct {p0}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->getMetadata()Ljavax/ws/rs/core/MultivaluedMap;

    move-result-object v3

    const-string v4, "Accept"

    invoke-interface {v3, v4, v2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public varargs acceptLanguage([Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 3
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    .line 4
    invoke-direct {p0}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->getMetadata()Ljavax/ws/rs/core/MultivaluedMap;

    move-result-object v3

    const-string v4, "Accept-Language"

    invoke-interface {v3, v4, v2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public varargs acceptLanguage([Ljava/util/Locale;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/util/Locale;",
            ")TT;"
        }
    .end annotation

    .line 1
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    .line 2
    invoke-direct {p0}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->getMetadata()Ljavax/ws/rs/core/MultivaluedMap;

    move-result-object v3

    const-string v4, "Accept-Language"

    invoke-interface {v3, v4, v2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public cookie(Ljavax/ws/rs/core/Cookie;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/core/Cookie;",
            ")TT;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->getMetadata()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Cookie"

    .line 6
    .line 7
    invoke-interface {v0, v1, p1}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public entity(Ljava/lang/Object;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->entity:Ljava/lang/Object;

    return-object p0
.end method

.method public entity(Ljava/lang/Object;Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->entity(Ljava/lang/Object;)Lcom/sun/jersey/api/client/RequestBuilder;

    .line 5
    invoke-virtual {p0, p2}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->type(Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;

    return-object p0
.end method

.method public entity(Ljava/lang/Object;Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljavax/ws/rs/core/MediaType;",
            ")TT;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->entity(Ljava/lang/Object;)Lcom/sun/jersey/api/client/RequestBuilder;

    .line 3
    invoke-virtual {p0, p2}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->type(Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;

    return-object p0
.end method

.method public header(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->getMetadata()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public type(Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->getMetadata()Ljavax/ws/rs/core/MultivaluedMap;

    move-result-object v0

    const-string v1, "Content-Type"

    invoke-static {p1}, Ljavax/ws/rs/core/MediaType;->valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/MediaType;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Ljavax/ws/rs/core/MultivaluedMap;->putSingle(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0
.end method

.method public type(Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/core/MediaType;",
            ")TT;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->getMetadata()Ljavax/ws/rs/core/MultivaluedMap;

    move-result-object v0

    const-string v1, "Content-Type"

    invoke-interface {v0, v1, p1}, Ljavax/ws/rs/core/MultivaluedMap;->putSingle(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0
.end method
