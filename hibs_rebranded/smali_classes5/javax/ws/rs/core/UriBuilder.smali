.class public abstract Ljavax/ws/rs/core/UriBuilder;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static fromPath(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljavax/ws/rs/core/UriBuilder;->newInstance()Ljavax/ws/rs/core/UriBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/UriBuilder;->path(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static fromResource(Ljava/lang/Class;)Ljavax/ws/rs/core/UriBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljavax/ws/rs/core/UriBuilder;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljavax/ws/rs/core/UriBuilder;->newInstance()Ljavax/ws/rs/core/UriBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/UriBuilder;->path(Ljava/lang/Class;)Ljavax/ws/rs/core/UriBuilder;

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static fromUri(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 3
    :try_start_0
    invoke-static {p0}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    invoke-static {p0}, Ljavax/ws/rs/core/UriBuilder;->fromUri(Ljava/net/URI;)Ljavax/ws/rs/core/UriBuilder;

    move-result-object p0

    return-object p0

    :catch_0
    move-exception p0

    .line 5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static fromUri(Ljava/net/URI;)Ljavax/ws/rs/core/UriBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljavax/ws/rs/core/UriBuilder;->newInstance()Ljavax/ws/rs/core/UriBuilder;

    move-result-object v0

    .line 2
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/UriBuilder;->uri(Ljava/net/URI;)Ljavax/ws/rs/core/UriBuilder;

    return-object v0
.end method

.method public static newInstance()Ljavax/ws/rs/core/UriBuilder;
    .locals 1

    .line 1
    invoke-static {}, Ljavax/ws/rs/ext/RuntimeDelegate;->getInstance()Ljavax/ws/rs/ext/RuntimeDelegate;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljavax/ws/rs/ext/RuntimeDelegate;->createUriBuilder()Ljavax/ws/rs/core/UriBuilder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method


# virtual methods
.method public varargs abstract build([Ljava/lang/Object;)Ljava/net/URI;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;,
            Ljavax/ws/rs/core/UriBuilderException;
        }
    .end annotation
.end method

.method public varargs abstract buildFromEncoded([Ljava/lang/Object;)Ljava/net/URI;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;,
            Ljavax/ws/rs/core/UriBuilderException;
        }
    .end annotation
.end method

.method public abstract buildFromEncodedMap(Ljava/util/Map;)Ljava/net/URI;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/net/URI;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;,
            Ljavax/ws/rs/core/UriBuilderException;
        }
    .end annotation
.end method

.method public abstract buildFromMap(Ljava/util/Map;)Ljava/net/URI;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/net/URI;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;,
            Ljavax/ws/rs/core/UriBuilderException;
        }
    .end annotation
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljavax/ws/rs/core/UriBuilder;->clone()Ljavax/ws/rs/core/UriBuilder;

    move-result-object v0

    return-object v0
.end method

.method public abstract clone()Ljavax/ws/rs/core/UriBuilder;
.end method

.method public abstract fragment(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
.end method

.method public abstract host(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public varargs abstract matrixParam(Ljava/lang/String;[Ljava/lang/Object;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public abstract path(Ljava/lang/Class;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public abstract path(Ljava/lang/Class;Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public abstract path(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public abstract path(Ljava/lang/reflect/Method;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public abstract port(I)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public varargs abstract queryParam(Ljava/lang/String;[Ljava/lang/Object;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public abstract replaceMatrix(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public varargs abstract replaceMatrixParam(Ljava/lang/String;[Ljava/lang/Object;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public abstract replacePath(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
.end method

.method public abstract replaceQuery(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public varargs abstract replaceQueryParam(Ljava/lang/String;[Ljava/lang/Object;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public abstract scheme(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public abstract schemeSpecificPart(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public varargs abstract segment([Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public abstract uri(Ljava/net/URI;)Ljavax/ws/rs/core/UriBuilder;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method

.method public abstract userInfo(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
.end method
