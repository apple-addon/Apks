.class public abstract Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;
.super Ljavax/ws/rs/ext/RuntimeDelegate;
.source "SourceFile"


# instance fields
.field private final hps:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/sun/jersey/spi/HeaderDelegateProvider;",
            ">;"
        }
    .end annotation
.end field

.field private final map:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljavax/ws/rs/ext/RuntimeDelegate;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->hps:Ljava/util/Set;

    .line 10
    .line 11
    new-instance v0, Ljava/util/WeakHashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->map:Ljava/util/Map;

    .line 17
    .line 18
    const-class v0, Lcom/sun/jersey/spi/HeaderDelegateProvider;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-static {v0, v1}, Lcom/sun/jersey/spi/service/ServiceFinder;->find(Ljava/lang/Class;Z)Lcom/sun/jersey/spi/service/ServiceFinder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/sun/jersey/spi/service/ServiceFinder;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lcom/sun/jersey/spi/HeaderDelegateProvider;

    .line 40
    .line 41
    iget-object v2, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->hps:Ljava/util/Set;

    .line 42
    .line 43
    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->map:Ljava/util/Map;

    .line 48
    .line 49
    const-class v1, Ljavax/ws/rs/core/EntityTag;

    .line 50
    .line 51
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->_createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->map:Ljava/util/Map;

    .line 59
    .line 60
    const-class v1, Ljavax/ws/rs/core/MediaType;

    .line 61
    .line 62
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->_createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->map:Ljava/util/Map;

    .line 70
    .line 71
    const-class v1, Ljavax/ws/rs/core/CacheControl;

    .line 72
    .line 73
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->_createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->map:Ljava/util/Map;

    .line 81
    .line 82
    const-class v1, Ljavax/ws/rs/core/NewCookie;

    .line 83
    .line 84
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->_createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->map:Ljava/util/Map;

    .line 92
    .line 93
    const-class v1, Ljavax/ws/rs/core/Cookie;

    .line 94
    .line 95
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->_createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->map:Ljava/util/Map;

    .line 103
    .line 104
    const-class v1, Ljava/net/URI;

    .line 105
    .line 106
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->_createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->map:Ljava/util/Map;

    .line 114
    .line 115
    const-class v1, Ljava/util/Date;

    .line 116
    .line 117
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->_createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->map:Ljava/util/Map;

    .line 125
    .line 126
    const-class v1, Ljava/lang/String;

    .line 127
    .line 128
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->_createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method private _createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->hps:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/sun/jersey/spi/HeaderDelegateProvider;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/sun/jersey/spi/HeaderDelegateProvider;->supports(Ljava/lang/Class;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    return-object p1
.end method


# virtual methods
.method public createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->map:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/factory/AbstractRuntimeDelegate;->_createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 20
    .line 21
    const-string v0, "type parameter cannot be null"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1
.end method

.method public createResponseBuilder()Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public createUriBuilder()Ljavax/ws/rs/core/UriBuilder;
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/api/uri/UriBuilderImpl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public createVariantListBuilder()Ljavax/ws/rs/core/Variant$VariantListBuilder;
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
