.class public Lcom/auraudio/subsonicapi/interceptor/VersionInterceptor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lokhttp3/Interceptor;


# instance fields
.field private protocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;


# direct methods
.method public constructor <init>(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/subsonicapi/interceptor/VersionInterceptor;->protocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public intercept(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lokhttp3/Interceptor$Chain;->request()Lokhttp3/Request;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lokhttp3/Request;->newBuilder()Lokhttp3/Request$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lokhttp3/HttpUrl;->newBuilder()Lokhttp3/HttpUrl$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, Lcom/auraudio/subsonicapi/interceptor/VersionInterceptor;->protocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 18
    .line 19
    iget-object v2, v2, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->restApiVersion:Ljava/lang/String;

    .line 20
    .line 21
    const-string v3, "v"

    .line 22
    .line 23
    invoke-virtual {v0, v3, v2}, Lokhttp3/HttpUrl$Builder;->addQueryParameter(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lokhttp3/HttpUrl$Builder;->build()Lokhttp3/HttpUrl;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v1, v0}, Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {p1, v0}, Lokhttp3/Interceptor$Chain;->proceed(Lokhttp3/Request;)Lokhttp3/Response;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public setProtocolVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/subsonicapi/interceptor/VersionInterceptor;->protocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    return-void
.end method
