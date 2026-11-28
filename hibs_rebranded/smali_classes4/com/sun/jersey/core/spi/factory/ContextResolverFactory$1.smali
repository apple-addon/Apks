.class Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/inject/InjectableProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->init(Lcom/sun/jersey/core/spi/component/ProviderServices;Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/spi/inject/InjectableProvider<",
        "Ljavax/ws/rs/core/Context;",
        "Ljava/lang/reflect/Type;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;->this$0:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;)Lcom/sun/jersey/spi/inject/Injectable;
    .locals 0

    .line 1
    check-cast p2, Ljavax/ws/rs/core/Context;

    check-cast p3, Ljava/lang/reflect/Type;

    invoke-virtual {p0, p1, p2, p3}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;->getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljavax/ws/rs/core/Context;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;

    move-result-object p1

    return-object p1
.end method

.method public getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljavax/ws/rs/core/Context;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;
    .locals 2

    .line 2
    instance-of p2, p3, Ljava/lang/reflect/ParameterizedType;

    const/4 v0, 0x0

    if-nez p2, :cond_0

    return-object v0

    .line 3
    :cond_0
    check-cast p3, Ljava/lang/reflect/ParameterizedType;

    .line 4
    invoke-interface {p3}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    move-result-object p2

    const-class v1, Ljavax/ws/rs/ext/ContextResolver;

    if-eq p2, v1, :cond_1

    return-object v0

    .line 5
    :cond_1
    invoke-interface {p3}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object p2

    const/4 p3, 0x0

    aget-object p2, p2, p3

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;->getResolver(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/reflect/Type;)Ljavax/ws/rs/ext/ContextResolver;

    move-result-object p1

    if-nez p1, :cond_2

    .line 7
    new-instance p1, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1$1;

    invoke-direct {p1, p0}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1$1;-><init>(Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;)V

    return-object p1

    .line 8
    :cond_2
    new-instance p2, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1$2;

    invoke-direct {p2, p0, p1}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1$2;-><init>(Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;Ljavax/ws/rs/ext/ContextResolver;)V

    return-object p2
.end method

.method public getMediaTypes(Lcom/sun/jersey/core/spi/component/ComponentContext;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            ")",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/sun/jersey/core/spi/component/ComponentContext;->getAnnotations()[Ljava/lang/annotation/Annotation;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    array-length v0, p1

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-ge v1, v0, :cond_1

    .line 8
    .line 9
    aget-object v2, p1, v1

    .line 10
    .line 11
    instance-of v3, v2, Ljavax/ws/rs/Produces;

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    check-cast v2, Ljavax/ws/rs/Produces;

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v2, 0x0

    .line 22
    :goto_1
    invoke-static {v2}, Lcom/sun/jersey/core/header/MediaTypes;->createMediaTypes(Ljavax/ws/rs/Produces;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public getResolver(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/reflect/Type;)Ljavax/ws/rs/ext/ContextResolver;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;->this$0:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->access$000(Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/Map;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-object v1

    .line 17
    :cond_0
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;->getMediaTypes(Lcom/sun/jersey/core/spi/component/ComponentContext;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x1

    .line 26
    if-ne v2, v3, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;->this$0:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Ljavax/ws/rs/core/MediaType;

    .line 36
    .line 37
    invoke-virtual {v0, p2, p1}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->resolve(Ljava/lang/reflect/Type;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/ContextResolver;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_1
    new-instance p2, Ljava/util/TreeSet;

    .line 43
    .line 44
    sget-object v2, Lcom/sun/jersey/core/header/MediaTypes;->MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;

    .line 45
    .line 46
    invoke-direct {p2, v2}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_4

    .line 58
    .line 59
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, Ljavax/ws/rs/core/MediaType;

    .line 64
    .line 65
    invoke-virtual {v3}, Ljavax/ws/rs/core/MediaType;->isWildcardType()Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    sget-object v3, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 72
    .line 73
    invoke-interface {p2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    invoke-virtual {v3}, Ljavax/ws/rs/core/MediaType;->isWildcardSubtype()Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    const-string v5, "*"

    .line 82
    .line 83
    if-eqz v4, :cond_3

    .line 84
    .line 85
    new-instance v4, Ljavax/ws/rs/core/MediaType;

    .line 86
    .line 87
    invoke-virtual {v3}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-direct {v4, v3, v5}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {p2, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    sget-object v3, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 98
    .line 99
    invoke-interface {p2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    new-instance v4, Ljavax/ws/rs/core/MediaType;

    .line 104
    .line 105
    invoke-virtual {v3}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v3}, Ljavax/ws/rs/core/MediaType;->getSubtype()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    invoke-direct {v4, v6, v7}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {p2, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    new-instance v4, Ljavax/ws/rs/core/MediaType;

    .line 120
    .line 121
    invoke-virtual {v3}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-direct {v4, v3, v5}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-interface {p2, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    sget-object v3, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 132
    .line 133
    invoke-interface {p2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_4
    new-instance v2, Ljava/util/ArrayList;

    .line 138
    .line 139
    invoke-interface {p2}, Ljava/util/Set;->size()I

    .line 140
    .line 141
    .line 142
    move-result p2

    .line 143
    invoke-direct {v2, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 144
    .line 145
    .line 146
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    :cond_5
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 151
    .line 152
    .line 153
    move-result p2

    .line 154
    if-eqz p2, :cond_6

    .line 155
    .line 156
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    check-cast p2, Ljavax/ws/rs/core/MediaType;

    .line 161
    .line 162
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    check-cast p2, Ljavax/ws/rs/ext/ContextResolver;

    .line 167
    .line 168
    if-eqz p2, :cond_5

    .line 169
    .line 170
    invoke-interface {v2, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_6
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    if-eqz p1, :cond_7

    .line 179
    .line 180
    return-object v1

    .line 181
    :cond_7
    new-instance p1, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;

    .line 182
    .line 183
    invoke-direct {p1, v2}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;-><init>(Ljava/util/List;)V

    .line 184
    .line 185
    .line 186
    return-object p1
.end method

.method public getScope()Lcom/sun/jersey/core/spi/component/ComponentScope;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/spi/component/ComponentScope;->Singleton:Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 2
    .line 3
    return-object v0
.end method
