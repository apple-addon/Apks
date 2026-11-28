.class public final Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/modelprivate/Request;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0010\u0008\n\u0002\u0008\u0013\n\u0002\u0010!\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010$\n\u0002\u0008\u0011\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u00107\u001a\u0004\u0018\u00010\u0005J\u000e\u00108\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u00109\u001a\u00020:J\u0016\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u00082\u0006\u0010=\u001a\u00020\u0008J\u001a\u0010>\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00080?J\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00080\u0007J\u000e\u0010A\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u00082\u0006\u0010D\u001a\u00020\u0008J\u001c\u0010E\u001a\u00020\u00002\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u0008\u0018\u00010?J\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00080?J\u000e\u0010F\u001a\u00020\u00002\u0006\u0010\u000c\u001a\u00020\rJ\u0017\u0010F\u001a\u00020\u00002\u0008\u0010\u000c\u001a\u0004\u0018\u00010\rH\u0007\u00a2\u0006\u0002\u0008GJ\u0006\u0010\u000c\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u0000J\u000e\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u000fJ\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\u000fJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u001bJ\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u001bJ\u000e\u0010%\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u001bJ\u000e\u0010&\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\u000fJ\u0016\u0010)\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u00082\u0006\u0010=\u001a\u00020\u0001J\u000e\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\u0008J\u000e\u00104\u001a\u00020\u00002\u0006\u0010O\u001a\u00020\u000fJ\u000e\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00080\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00080\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0015\u0010\u0011\"\u0004\u0008\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0018\u0010\u0011\"\u0004\u0008\u0019\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001c\u0010\u001d\"\u0004\u0008\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008!\u0010\u001d\"\u0004\u0008\"\u0010\u001fR\u001a\u0010#\u001a\u00020\u001bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008$\u0010\u001d\"\u0004\u0008%\u0010\u001fR\u001a\u0010&\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\'\u0010\u0011\"\u0004\u0008(\u0010\u0013R&\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008*\u0010+\"\u0004\u0008,\u0010-R \u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u00080/X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R\u001a\u00104\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u00085\u0010\u0011\"\u0004\u00086\u0010\u0013\u00a8\u0006S"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;",
        "",
        "<init>",
        "()V",
        "uri",
        "Landroid/net/Uri;",
        "headers",
        "",
        "",
        "method",
        "Lcom/apple/android/music/storeapi/modelprivate/Request$Method;",
        "params",
        "body",
        "",
        "streamMode",
        "",
        "getStreamMode",
        "()Z",
        "setStreamMode",
        "(Z)V",
        "shouldCache",
        "getShouldCache",
        "setShouldCache",
        "enforceIdmsOidPinning",
        "getEnforceIdmsOidPinning",
        "setEnforceIdmsOidPinning",
        "readTimeout",
        "",
        "getReadTimeout",
        "()I",
        "setReadTimeout",
        "(I)V",
        "writeTimeout",
        "getWriteTimeout",
        "setWriteTimeout",
        "connectTimeout",
        "getConnectTimeout",
        "setConnectTimeout",
        "followRedirects",
        "getFollowRedirects",
        "setFollowRedirects",
        "tagger",
        "getTagger",
        "()Ljava/util/Map;",
        "setTagger",
        "(Ljava/util/Map;)V",
        "extraCookies",
        "",
        "getExtraCookies",
        "()Ljava/util/List;",
        "setExtraCookies",
        "(Ljava/util/List;)V",
        "includeDefaultCookies",
        "getIncludeDefaultCookies",
        "setIncludeDefaultCookies",
        "getUri",
        "setUri",
        "build",
        "Lcom/apple/android/music/storeapi/modelprivate/Request;",
        "addHeader",
        "key",
        "value",
        "addHeaders",
        "",
        "getHeaders",
        "setMethod",
        "setParam",
        "paramName",
        "paramValue",
        "addParams",
        "setBody",
        "setBodyOptional",
        "enableCache",
        "cache",
        "enforce",
        "timeout",
        "follow",
        "setPerRequestCookie",
        "cookie",
        "include",
        "assignFrom",
        "",
        "requestBuilder",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private body:[B

.field private connectTimeout:I

.field private enforceIdmsOidPinning:Z

.field private extraCookies:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private followRedirects:Z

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

.field private includeDefaultCookies:Z

.field private method:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

.field private params:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private readTimeout:I

.field private shouldCache:Z

.field private streamMode:Z

.field private tagger:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private uri:Landroid/net/Uri;

.field private writeTimeout:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->headers:Ljava/util/Map;

    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->method:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 14
    .line 15
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->params:Ljava/util/Map;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    new-array v0, v0, [B

    .line 24
    .line 25
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->body:[B

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->followRedirects:Z

    .line 29
    .line 30
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 31
    .line 32
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->tagger:Ljava/util/Map;

    .line 36
    .line 37
    new-instance v1, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->extraCookies:Ljava/util/List;

    .line 43
    .line 44
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->includeDefaultCookies:Z

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final addHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->headers:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public final addHeaders(Ljava/util/Map;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;"
        }
    .end annotation

    .line 1
    const-string v0, "headers"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/util/Map$Entry;

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/String;

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-object p0
.end method

.method public final addParams(Ljava/util/Map;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/String;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setParam(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-object p0
.end method

.method public final assignFrom(Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;)V
    .locals 2

    .line 1
    const-string v0, "requestBuilder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->uri:Landroid/net/Uri;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->uri:Landroid/net/Uri;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->method:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->method:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->headers:Ljava/util/Map;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->headers:Ljava/util/Map;

    .line 20
    .line 21
    iget-object v1, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->headers:Ljava/util/Map;

    .line 22
    .line 23
    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->params:Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->params:Ljava/util/Map;

    .line 32
    .line 33
    iget-object v1, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->params:Ljava/util/Map;

    .line 34
    .line 35
    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->body:[B

    .line 39
    .line 40
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->body:[B

    .line 41
    .line 42
    iget-boolean v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode:Z

    .line 43
    .line 44
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode:Z

    .line 45
    .line 46
    iget-boolean v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->shouldCache:Z

    .line 47
    .line 48
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->shouldCache:Z

    .line 49
    .line 50
    iget-boolean v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enforceIdmsOidPinning:Z

    .line 51
    .line 52
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enforceIdmsOidPinning:Z

    .line 53
    .line 54
    iget v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->readTimeout:I

    .line 55
    .line 56
    iput v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->readTimeout:I

    .line 57
    .line 58
    iget v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->writeTimeout:I

    .line 59
    .line 60
    iput v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->writeTimeout:I

    .line 61
    .line 62
    iget v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->connectTimeout:I

    .line 63
    .line 64
    iput v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->connectTimeout:I

    .line 65
    .line 66
    iget-boolean v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->followRedirects:Z

    .line 67
    .line 68
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->followRedirects:Z

    .line 69
    .line 70
    iget-object v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->tagger:Ljava/util/Map;

    .line 71
    .line 72
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->tagger:Ljava/util/Map;

    .line 73
    .line 74
    iget-object v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->extraCookies:Ljava/util/List;

    .line 75
    .line 76
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->extraCookies:Ljava/util/List;

    .line 77
    .line 78
    iget-boolean p1, p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->includeDefaultCookies:Z

    .line 79
    .line 80
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->includeDefaultCookies:Z

    .line 81
    .line 82
    return-void
.end method

.method public final body()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->body:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public final build()Lcom/apple/android/music/storeapi/modelprivate/Request;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/storeapi/modelprivate/Request;-><init>(Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final enableCache(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->shouldCache:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final enforceIdmsOidPinning(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enforceIdmsOidPinning:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final followRedirects(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->followRedirects:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final getConnectTimeout()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->connectTimeout:I

    .line 2
    .line 3
    return p0
.end method

.method public final getEnforceIdmsOidPinning()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enforceIdmsOidPinning:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getExtraCookies()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->extraCookies:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFollowRedirects()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->followRedirects:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getHeaders()Ljava/util/Map;
    .locals 0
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
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->headers:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIncludeDefaultCookies()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->includeDefaultCookies:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getReadTimeout()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->readTimeout:I

    .line 2
    .line 3
    return p0
.end method

.method public final getShouldCache()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->shouldCache:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getStreamMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getTagger()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->tagger:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUri()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->uri:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getWriteTimeout()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->writeTimeout:I

    .line 2
    .line 3
    return p0
.end method

.method public final includeDefaultCookies(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->includeDefaultCookies:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final method()Lcom/apple/android/music/storeapi/modelprivate/Request$Method;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->method:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 2
    .line 3
    return-object p0
.end method

.method public final params()Ljava/util/Map;
    .locals 0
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
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->params:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setBody([B)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 1

    .line 1
    const-string v0, "body"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->body:[B

    .line 7
    .line 8
    return-object p0
.end method

.method public final setBodyOptional([B)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setBody([B)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 4
    .line 5
    .line 6
    :cond_0
    return-object p0
.end method

.method public final setConnectTimeout(I)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 0

    .line 2
    iput p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->connectTimeout:I

    return-object p0
.end method

.method public final setConnectTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->connectTimeout:I

    return-void
.end method

.method public final setEnforceIdmsOidPinning(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enforceIdmsOidPinning:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setExtraCookies(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->extraCookies:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final setFollowRedirects(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->followRedirects:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setIncludeDefaultCookies(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->includeDefaultCookies:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setMethod(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 1

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->method:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 7
    .line 8
    return-object p0
.end method

.method public final setParam(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 1

    .line 1
    const-string v0, "paramName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "paramValue"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->params:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public final setPerRequestCookie(Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 1

    .line 1
    const-string v0, "cookie"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->extraCookies:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final setReadTimeout(I)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 0

    .line 2
    iput p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->readTimeout:I

    return-object p0
.end method

.method public final setReadTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->readTimeout:I

    return-void
.end method

.method public final setShouldCache(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->shouldCache:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setStreamMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setTagger(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->tagger:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method

.method public final setUri(Landroid/net/Uri;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 8

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->params:Ljava/util/Map;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/net/Uri;->getEncodedQuery()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    const-string v2, "&"

    .line 15
    .line 16
    filled-new-array {v2}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 v3, 0x6

    .line 21
    invoke-static {v1, v2, v3}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/lang/Iterable;

    .line 26
    .line 27
    const/16 v2, 0xa

    .line 28
    .line 29
    invoke-static {v1, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-static {v2}, Lbi/G;->n(I)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/16 v4, 0x10

    .line 38
    .line 39
    if-ge v2, v4, :cond_0

    .line 40
    .line 41
    move v2, v4

    .line 42
    :cond_0
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 43
    .line 44
    invoke-direct {v4, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Ljava/lang/String;

    .line 62
    .line 63
    const-string v5, "="

    .line 64
    .line 65
    filled-new-array {v5}, [Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-static {v2, v5, v3}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v2}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    check-cast v5, Ljava/lang/String;

    .line 78
    .line 79
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    const/4 v7, 0x1

    .line 84
    if-le v6, v7, :cond_1

    .line 85
    .line 86
    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    check-cast v2, Ljava/lang/String;

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_1
    const-string v2, ""

    .line 94
    .line 95
    :goto_1
    new-instance v6, Lkotlin/Pair;

    .line 96
    .line 97
    invoke-direct {v6, v5, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v6}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v6}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-interface {v4, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_2
    sget-object v4, Lbi/y;->a:Lbi/y;

    .line 113
    .line 114
    :cond_3
    invoke-interface {v0, v4}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->uri:Landroid/net/Uri;

    .line 130
    .line 131
    return-object p0
.end method

.method public final setWriteTimeout(I)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 0

    .line 2
    iput p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->writeTimeout:I

    return-object p0
.end method

.method public final setWriteTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->writeTimeout:I

    return-void
.end method

.method public final streamMode()Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public final tagger(Ljava/lang/String;Ljava/lang/Object;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->tagger:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p0
.end method
