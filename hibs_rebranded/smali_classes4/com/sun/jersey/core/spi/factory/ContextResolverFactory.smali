.class public Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;,
        Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;
    }
.end annotation


# static fields
.field private static final NULL_CONTEXT_RESOLVER:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;


# instance fields
.field private final cache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/reflect/Type;",
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/ws/rs/ext/ContextResolver;",
            ">;>;"
        }
    .end annotation
.end field

.field private final resolver:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/reflect/Type;",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/ws/rs/ext/ContextResolver;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;-><init>(Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->NULL_CONTEXT_RESOLVER:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->resolver:Ljava/util/Map;

    .line 11
    .line 12
    new-instance v0, Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->cache:Ljava/util/Map;

    .line 18
    .line 19
    return-void
.end method

.method public static synthetic access$000(Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->resolver:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200()Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->NULL_CONTEXT_RESOLVER:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;

    .line 2
    .line 3
    return-object v0
.end method

.method private getParameterizedType(Ljava/lang/Class;)Ljava/lang/reflect/Type;
    .locals 1

    .line 1
    const-class v0, Ljavax/ws/rs/ext/ContextResolver;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/sun/jersey/core/reflection/ReflectionHelper;->getClass(Ljava/lang/Class;Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/ReflectionHelper$DeclaringClassInterfacePair;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lcom/sun/jersey/core/reflection/ReflectionHelper;->getParameterizedTypeArguments(Lcom/sun/jersey/core/reflection/ReflectionHelper$DeclaringClassInterfacePair;)[Ljava/lang/reflect/Type;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    aget-object p1, p1, v0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-class p1, Ljava/lang/Object;

    .line 18
    .line 19
    :goto_0
    return-object p1
.end method

.method private reduce(Ljava/util/List;)Ljavax/ws/rs/ext/ContextResolver;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/ContextResolver;",
            ">;)",
            "Ljavax/ws/rs/ext/ContextResolver;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljavax/ws/rs/ext/ContextResolver;

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    new-instance v0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;-><init>(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method


# virtual methods
.method public init(Lcom/sun/jersey/core/spi/component/ProviderServices;Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;)V
    .locals 6

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Ljavax/ws/rs/ext/ContextResolver;

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Lcom/sun/jersey/core/spi/component/ProviderServices;->getProviders(Ljava/lang/Class;)Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_3

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljavax/ws/rs/ext/ContextResolver;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const-class v3, Ljavax/ws/rs/Produces;

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljavax/ws/rs/Produces;

    .line 39
    .line 40
    invoke-static {v2}, Lcom/sun/jersey/core/header/MediaTypes;->createMediaTypes(Ljavax/ws/rs/Produces;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-direct {p0, v3}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->getParameterizedType(Ljava/lang/Class;)Ljava/lang/reflect/Type;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    check-cast v4, Ljava/util/Map;

    .line 57
    .line 58
    if-nez v4, :cond_1

    .line 59
    .line 60
    new-instance v4, Ljava/util/HashMap;

    .line 61
    .line 62
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    :cond_1
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_0

    .line 77
    .line 78
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, Ljavax/ws/rs/core/MediaType;

    .line 83
    .line 84
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    check-cast v5, Ljava/util/List;

    .line 89
    .line 90
    if-nez v5, :cond_2

    .line 91
    .line 92
    new-instance v5, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-interface {v4, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    :cond_2
    invoke-interface {v5, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    :cond_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_5

    .line 117
    .line 118
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Ljava/util/Map$Entry;

    .line 123
    .line 124
    new-instance v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 125
    .line 126
    sget-object v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->MEDIA_TYPE_COMPARATOR:Lcom/sun/jersey/core/util/KeyComparator;

    .line 127
    .line 128
    const/4 v3, 0x4

    .line 129
    invoke-direct {v1, v3, v2}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(ILcom/sun/jersey/core/util/KeyComparator;)V

    .line 130
    .line 131
    .line 132
    iget-object v2, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->resolver:Ljava/util/Map;

    .line 133
    .line 134
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    invoke-interface {v2, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    iget-object v2, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->cache:Ljava/util/Map;

    .line 142
    .line 143
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    new-instance v5, Ljava/util/concurrent/ConcurrentHashMap;

    .line 148
    .line 149
    invoke-direct {v5, v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    check-cast v0, Ljava/util/Map;

    .line 160
    .line 161
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-eqz v2, :cond_4

    .line 174
    .line 175
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    check-cast v2, Ljava/util/Map$Entry;

    .line 180
    .line 181
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    check-cast v2, Ljava/util/List;

    .line 190
    .line 191
    invoke-direct {p0, v2}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->reduce(Ljava/util/List;)Ljavax/ws/rs/ext/ContextResolver;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    goto :goto_1

    .line 199
    :cond_5
    new-instance p1, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;

    .line 200
    .line 201
    invoke-direct {p1, p0}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;-><init>(Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p2, p1}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->add(Lcom/sun/jersey/spi/inject/InjectableProvider;)V

    .line 205
    .line 206
    .line 207
    return-void
.end method

.method public resolve(Ljava/lang/reflect/Type;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/ContextResolver;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/reflect/Type;",
            "Ljavax/ws/rs/core/MediaType;",
            ")",
            "Ljavax/ws/rs/ext/ContextResolver<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    iget-object v3, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->cache:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    check-cast v3, Ljava/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    return-object v4

    .line 16
    :cond_0
    if-nez p2, :cond_1

    .line 17
    .line 18
    sget-object p2, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 19
    .line 20
    :cond_1
    invoke-virtual {v3, p2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    check-cast v5, Ljavax/ws/rs/ext/ContextResolver;

    .line 25
    .line 26
    if-nez v5, :cond_5

    .line 27
    .line 28
    iget-object v5, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->resolver:Ljava/util/Map;

    .line 29
    .line 30
    invoke-interface {v5, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/util/Map;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljavax/ws/rs/core/MediaType;->isWildcardType()Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_3

    .line 41
    .line 42
    sget-object v0, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 43
    .line 44
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Ljavax/ws/rs/ext/ContextResolver;

    .line 49
    .line 50
    if-nez p1, :cond_2

    .line 51
    .line 52
    sget-object p1, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->NULL_CONTEXT_RESOLVER:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;

    .line 53
    .line 54
    :cond_2
    :goto_0
    move-object v5, p1

    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-virtual {p2}, Ljavax/ws/rs/core/MediaType;->isWildcardSubtype()Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_4

    .line 61
    .line 62
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    check-cast v5, Ljavax/ws/rs/ext/ContextResolver;

    .line 67
    .line 68
    sget-object v6, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 69
    .line 70
    invoke-interface {p1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Ljavax/ws/rs/ext/ContextResolver;

    .line 75
    .line 76
    new-instance v6, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;

    .line 77
    .line 78
    new-array v2, v2, [Ljavax/ws/rs/ext/ContextResolver;

    .line 79
    .line 80
    aput-object v5, v2, v1

    .line 81
    .line 82
    aput-object p1, v2, v0

    .line 83
    .line 84
    invoke-direct {v6, v2}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;-><init>([Ljavax/ws/rs/ext/ContextResolver;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v6}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;->reduce()Ljavax/ws/rs/ext/ContextResolver;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    goto :goto_0

    .line 92
    :cond_4
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Ljavax/ws/rs/ext/ContextResolver;

    .line 97
    .line 98
    new-instance v6, Ljavax/ws/rs/core/MediaType;

    .line 99
    .line 100
    invoke-virtual {p2}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    const-string v8, "*"

    .line 105
    .line 106
    invoke-direct {v6, v7, v8}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-interface {p1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    check-cast v6, Ljavax/ws/rs/ext/ContextResolver;

    .line 114
    .line 115
    sget-object v7, Ljavax/ws/rs/core/MediaType;->WILDCARD_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 116
    .line 117
    invoke-interface {p1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    check-cast p1, Ljavax/ws/rs/ext/ContextResolver;

    .line 122
    .line 123
    new-instance v7, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;

    .line 124
    .line 125
    const/4 v8, 0x3

    .line 126
    new-array v8, v8, [Ljavax/ws/rs/ext/ContextResolver;

    .line 127
    .line 128
    aput-object v5, v8, v1

    .line 129
    .line 130
    aput-object v6, v8, v0

    .line 131
    .line 132
    aput-object p1, v8, v2

    .line 133
    .line 134
    invoke-direct {v7, v8}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;-><init>([Ljavax/ws/rs/ext/ContextResolver;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v7}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;->reduce()Ljavax/ws/rs/ext/ContextResolver;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    goto :goto_0

    .line 142
    :goto_1
    invoke-virtual {v3, p2, v5}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    check-cast p1, Ljavax/ws/rs/ext/ContextResolver;

    .line 147
    .line 148
    if-eqz p1, :cond_5

    .line 149
    .line 150
    move-object v5, p1

    .line 151
    :cond_5
    sget-object p1, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->NULL_CONTEXT_RESOLVER:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;

    .line 152
    .line 153
    if-eq v5, p1, :cond_6

    .line 154
    .line 155
    move-object v4, v5

    .line 156
    :cond_6
    return-object v4
.end method
