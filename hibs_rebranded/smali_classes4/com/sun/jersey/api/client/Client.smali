.class public Lcom/sun/jersey/api/client/Client;
.super Lcom/sun/jersey/api/client/filter/Filterable;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/ClientHandler;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;,
        Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;
    }
.end annotation


# static fields
.field private static final LOGGER:Ljava/util/logging/Logger;


# instance fields
.field private componentProviderFactory:Lcom/sun/jersey/core/spi/component/ProviderFactory;

.field private destroyed:Z

.field private executorService:Lcom/sun/jersey/core/util/LazyVal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/util/LazyVal<",
            "Ljava/util/concurrent/ExecutorService;",
            ">;"
        }
    .end annotation
.end field

.field private properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/client/impl/CopyOnWriteHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private providers:Ljavax/ws/rs/ext/Providers;

.field private vpps:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/sun/jersey/client/proxy/ViewProxyProvider;",
            ">;"
        }
    .end annotation
.end field

.field private workers:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/sun/jersey/api/client/Client;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/sun/jersey/api/client/Client;->LOGGER:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/sun/jersey/api/client/Client;->createDefaultClientHander()Lcom/sun/jersey/api/client/ClientHandler;

    move-result-object v0

    new-instance v1, Lcom/sun/jersey/api/client/config/DefaultClientConfig;

    invoke-direct {v1}, Lcom/sun/jersey/api/client/config/DefaultClientConfig;-><init>()V

    const/4 v2, 0x0

    invoke-direct {p0, v0, v1, v2}, Lcom/sun/jersey/api/client/Client;-><init>(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/api/client/ClientHandler;)V
    .locals 2

    .line 2
    new-instance v0, Lcom/sun/jersey/api/client/config/DefaultClientConfig;

    invoke-direct {v0}, Lcom/sun/jersey/api/client/config/DefaultClientConfig;-><init>()V

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, Lcom/sun/jersey/api/client/Client;-><init>(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, v0}, Lcom/sun/jersey/api/client/Client;-><init>(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V
    .locals 1

    .line 4
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/filter/Filterable;-><init>(Lcom/sun/jersey/api/client/ClientHandler;)V

    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/sun/jersey/api/client/Client;->destroyed:Z

    .line 6
    new-instance v0, Lcom/sun/jersey/api/client/Client$1;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/sun/jersey/api/client/Client$1;-><init>(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V

    invoke-static {v0}, Lcom/sun/jersey/spi/inject/Errors;->processWithErrors(Lcom/sun/jersey/spi/inject/Errors$Closure;)Ljava/lang/Object;

    return-void
.end method

.method public static synthetic access$000(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/sun/jersey/api/client/Client;->init(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static create()Lcom/sun/jersey/api/client/Client;
    .locals 2

    .line 1
    new-instance v0, Lcom/sun/jersey/api/client/Client;

    invoke-static {}, Lcom/sun/jersey/api/client/Client;->createDefaultClientHander()Lcom/sun/jersey/api/client/ClientHandler;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/sun/jersey/api/client/Client;-><init>(Lcom/sun/jersey/api/client/ClientHandler;)V

    return-object v0
.end method

.method public static create(Lcom/sun/jersey/api/client/config/ClientConfig;)Lcom/sun/jersey/api/client/Client;
    .locals 2

    .line 2
    new-instance v0, Lcom/sun/jersey/api/client/Client;

    invoke-static {}, Lcom/sun/jersey/api/client/Client;->createDefaultClientHander()Lcom/sun/jersey/api/client/ClientHandler;

    move-result-object v1

    invoke-direct {v0, v1, p0}, Lcom/sun/jersey/api/client/Client;-><init>(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;)V

    return-object v0
.end method

.method public static create(Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)Lcom/sun/jersey/api/client/Client;
    .locals 2

    .line 3
    new-instance v0, Lcom/sun/jersey/api/client/Client;

    invoke-static {}, Lcom/sun/jersey/api/client/Client;->createDefaultClientHander()Lcom/sun/jersey/api/client/ClientHandler;

    move-result-object v1

    invoke-direct {v0, v1, p0, p1}, Lcom/sun/jersey/api/client/Client;-><init>(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V

    return-object v0
.end method

.method private static createDefaultClientHander()Lcom/sun/jersey/api/client/ClientHandler;
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/sun/jersey/client/urlconnection/URLConnectionClientHandler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private init(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V
    .locals 6

    .line 1
    invoke-interface {p2}, Lcom/sun/jersey/core/util/FeaturesAndProperties;->getProperties()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "com.sun.jersey.client.property.threadpoolSize"

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/sun/jersey/api/client/Client$2;

    .line 12
    .line 13
    invoke-direct {v1, p0, v0}, Lcom/sun/jersey/api/client/Client$2;-><init>(Lcom/sun/jersey/api/client/Client;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/sun/jersey/api/client/Client;->executorService:Lcom/sun/jersey/core/util/LazyVal;

    .line 17
    .line 18
    const-string v0, "jersey-client-components"

    .line 19
    .line 20
    invoke-static {v0}, Lcom/sun/jersey/spi/service/ServiceFinder;->find(Ljava/lang/String;)Lcom/sun/jersey/spi/service/ServiceFinder;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/sun/jersey/spi/service/ServiceFinder;->toClassArray()[Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    array-length v1, v0

    .line 29
    if-lez v1, :cond_2

    .line 30
    .line 31
    sget-object v1, Lcom/sun/jersey/api/client/Client;->LOGGER:Ljava/util/logging/Logger;

    .line 32
    .line 33
    sget-object v2, Ljava/util/logging/Level;->INFO:Ljava/util/logging/Level;

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v2, "Adding the following classes declared in META-INF/services/jersey-client-components to the client configuration:"

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    array-length v2, v0

    .line 52
    const/4 v3, 0x0

    .line 53
    :goto_0
    if-ge v3, v2, :cond_0

    .line 54
    .line 55
    aget-object v4, v0, v3

    .line 56
    .line 57
    const/16 v5, 0xa

    .line 58
    .line 59
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v5, "  "

    .line 63
    .line 64
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    add-int/lit8 v3, v3, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    sget-object v2, Lcom/sun/jersey/api/client/Client;->LOGGER:Ljava/util/logging/Logger;

    .line 74
    .line 75
    sget-object v3, Ljava/util/logging/Level;->INFO:Ljava/util/logging/Level;

    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v2, v3, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_1
    new-instance v1, Lcom/sun/jersey/api/client/ComponentsClientConfig;

    .line 85
    .line 86
    invoke-direct {v1, p2, v0}, Lcom/sun/jersey/api/client/ComponentsClientConfig;-><init>(Lcom/sun/jersey/api/client/config/ClientConfig;[Ljava/lang/Class;)V

    .line 87
    .line 88
    .line 89
    move-object p2, v1

    .line 90
    :cond_2
    new-instance v0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;

    .line 91
    .line 92
    invoke-direct {v0}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/Client;->getProperties()Ljava/util/Map;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-interface {p2}, Lcom/sun/jersey/core/util/FeaturesAndProperties;->getProperties()Ljava/util/Map;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-interface {v1, v2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 104
    .line 105
    .line 106
    if-eqz p3, :cond_3

    .line 107
    .line 108
    instance-of v1, p3, Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProcessorFactoryInitializer;

    .line 109
    .line 110
    if-eqz v1, :cond_3

    .line 111
    .line 112
    move-object v1, p3

    .line 113
    check-cast v1, Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProcessorFactoryInitializer;

    .line 114
    .line 115
    new-instance v2, Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;

    .line 116
    .line 117
    invoke-direct {v2, p0, v0}, Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;-><init>(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v1, v2}, Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProcessorFactoryInitializer;->init(Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProcessorFactory;)V

    .line 121
    .line 122
    .line 123
    :cond_3
    if-nez p3, :cond_4

    .line 124
    .line 125
    new-instance p3, Lcom/sun/jersey/core/spi/component/ProviderFactory;

    .line 126
    .line 127
    invoke-direct {p3, v0}, Lcom/sun/jersey/core/spi/component/ProviderFactory;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;)V

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_4
    new-instance v1, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;

    .line 132
    .line 133
    invoke-direct {v1, v0, p3}, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V

    .line 134
    .line 135
    .line 136
    move-object p3, v1

    .line 137
    :goto_1
    iput-object p3, p0, Lcom/sun/jersey/api/client/Client;->componentProviderFactory:Lcom/sun/jersey/core/spi/component/ProviderFactory;

    .line 138
    .line 139
    new-instance p3, Lcom/sun/jersey/core/spi/component/ProviderServices;

    .line 140
    .line 141
    iget-object v1, p0, Lcom/sun/jersey/api/client/Client;->componentProviderFactory:Lcom/sun/jersey/core/spi/component/ProviderFactory;

    .line 142
    .line 143
    invoke-interface {p2}, Lcom/sun/jersey/api/client/config/ClientConfig;->getClasses()Ljava/util/Set;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-interface {p2}, Lcom/sun/jersey/api/client/config/ClientConfig;->getSingletons()Ljava/util/Set;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    const-class v4, Lcom/sun/jersey/spi/inject/ClientSide;

    .line 152
    .line 153
    invoke-direct {p3, v4, v1, v2, v3}, Lcom/sun/jersey/core/spi/component/ProviderServices;-><init>(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ProviderFactory;Ljava/util/Set;Ljava/util/Set;)V

    .line 154
    .line 155
    .line 156
    const-class v1, Lcom/sun/jersey/client/proxy/ViewProxyProvider;

    .line 157
    .line 158
    invoke-virtual {p3, v1}, Lcom/sun/jersey/core/spi/component/ProviderServices;->getServices(Ljava/lang/Class;)Ljava/util/Set;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    iput-object v1, p0, Lcom/sun/jersey/api/client/Client;->vpps:Ljava/util/Set;

    .line 163
    .line 164
    new-instance v1, Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;

    .line 165
    .line 166
    const-class v2, Lcom/sun/jersey/core/util/FeaturesAndProperties;

    .line 167
    .line 168
    invoke-direct {v1, v2, p2}, Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;-><init>(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, v1}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->add(Lcom/sun/jersey/spi/inject/InjectableProvider;)V

    .line 172
    .line 173
    .line 174
    new-instance v1, Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;

    .line 175
    .line 176
    const-class v2, Lcom/sun/jersey/api/client/config/ClientConfig;

    .line 177
    .line 178
    invoke-direct {v1, v2, p2}, Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;-><init>(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v1}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->add(Lcom/sun/jersey/spi/inject/InjectableProvider;)V

    .line 182
    .line 183
    .line 184
    new-instance v1, Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;

    .line 185
    .line 186
    const-class v2, Lcom/sun/jersey/api/client/Client;

    .line 187
    .line 188
    invoke-direct {v1, v2, p0}, Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;-><init>(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v1}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->add(Lcom/sun/jersey/spi/inject/InjectableProvider;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0, p3}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->configure(Lcom/sun/jersey/core/spi/component/ProviderServices;)V

    .line 195
    .line 196
    .line 197
    new-instance v1, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;

    .line 198
    .line 199
    invoke-direct {v1}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;-><init>()V

    .line 200
    .line 201
    .line 202
    new-instance v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;

    .line 203
    .line 204
    const-string v3, "com.sun.jersey.config.feature.Pre14ProviderPrecedence"

    .line 205
    .line 206
    invoke-interface {p2, v3}, Lcom/sun/jersey/core/util/FeaturesAndProperties;->getFeature(Ljava/lang/String;)Z

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    invoke-direct {v2, p3, v3}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;-><init>(Lcom/sun/jersey/core/spi/component/ProviderServices;Z)V

    .line 211
    .line 212
    .line 213
    iput-object v2, p0, Lcom/sun/jersey/api/client/Client;->workers:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;

    .line 214
    .line 215
    new-instance v3, Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;

    .line 216
    .line 217
    const-class v4, Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 218
    .line 219
    invoke-direct {v3, v4, v2}, Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;-><init>(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0, v3}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->add(Lcom/sun/jersey/spi/inject/InjectableProvider;)V

    .line 223
    .line 224
    .line 225
    new-instance v3, Lcom/sun/jersey/api/client/Client$3;

    .line 226
    .line 227
    invoke-direct {v3, p0, v2, v1}, Lcom/sun/jersey/api/client/Client$3;-><init>(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;)V

    .line 228
    .line 229
    .line 230
    iput-object v3, p0, Lcom/sun/jersey/api/client/Client;->providers:Ljavax/ws/rs/ext/Providers;

    .line 231
    .line 232
    new-instance v4, Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;

    .line 233
    .line 234
    const-class v5, Ljavax/ws/rs/ext/Providers;

    .line 235
    .line 236
    invoke-direct {v4, v5, v3}, Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;-><init>(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v0, v4}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->add(Lcom/sun/jersey/spi/inject/InjectableProvider;)V

    .line 240
    .line 241
    .line 242
    new-instance v3, Lcom/sun/jersey/api/client/Client$4;

    .line 243
    .line 244
    invoke-direct {v3, p0, v0}, Lcom/sun/jersey/api/client/Client$4;-><init>(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v3}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->add(Lcom/sun/jersey/spi/inject/InjectableProvider;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v1, p3, v0}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->init(Lcom/sun/jersey/core/spi/component/ProviderServices;Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v2}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->init()V

    .line 254
    .line 255
    .line 256
    const/4 p3, 0x1

    .line 257
    invoke-static {p3}, Lcom/sun/jersey/spi/inject/Errors;->setReportMissingDependentFieldOrMethod(Z)V

    .line 258
    .line 259
    .line 260
    iget-object p3, p0, Lcom/sun/jersey/api/client/Client;->componentProviderFactory:Lcom/sun/jersey/core/spi/component/ProviderFactory;

    .line 261
    .line 262
    invoke-virtual {p3}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->injectOnAllComponents()V

    .line 263
    .line 264
    .line 265
    iget-object p3, p0, Lcom/sun/jersey/api/client/Client;->componentProviderFactory:Lcom/sun/jersey/core/spi/component/ProviderFactory;

    .line 266
    .line 267
    invoke-interface {p2}, Lcom/sun/jersey/api/client/config/ClientConfig;->getSingletons()Ljava/util/Set;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    invoke-virtual {p3, p2}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->injectOnProviderInstances(Ljava/util/Collection;)V

    .line 272
    .line 273
    .line 274
    iget-object p2, p0, Lcom/sun/jersey/api/client/Client;->componentProviderFactory:Lcom/sun/jersey/core/spi/component/ProviderFactory;

    .line 275
    .line 276
    invoke-virtual {p2, p1}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->injectOnProviderInstance(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    return-void
.end method


# virtual methods
.method public asyncResource(Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncWebResource;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->asyncResource(Ljava/net/URI;)Lcom/sun/jersey/api/client/AsyncWebResource;

    move-result-object p1

    return-object p1
.end method

.method public asyncResource(Ljava/net/URI;)Lcom/sun/jersey/api/client/AsyncWebResource;
    .locals 2

    .line 2
    new-instance v0, Lcom/sun/jersey/api/client/AsyncWebResource;

    iget-object v1, p0, Lcom/sun/jersey/api/client/Client;->properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    invoke-direct {v0, p0, v1, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;-><init>(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;Ljava/net/URI;)V

    return-object v0
.end method

.method public asyncView(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->asyncViewResource(Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncViewResource;

    move-result-object p1

    .line 2
    invoke-virtual {p1, p2}, Lcom/sun/jersey/api/client/AsyncViewResource;->get(Ljava/lang/Class;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public asyncView(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "TT;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 5
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->asyncViewResource(Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncViewResource;

    move-result-object p1

    .line 6
    invoke-virtual {p1, p2}, Lcom/sun/jersey/api/client/AsyncViewResource;->get(Ljava/lang/Object;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public asyncView(Ljava/net/URI;Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/net/URI;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->asyncViewResource(Ljava/net/URI;)Lcom/sun/jersey/api/client/AsyncViewResource;

    move-result-object p1

    .line 4
    invoke-virtual {p1, p2}, Lcom/sun/jersey/api/client/AsyncViewResource;->get(Ljava/lang/Class;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public asyncView(Ljava/net/URI;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/net/URI;",
            "TT;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 7
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->asyncViewResource(Ljava/net/URI;)Lcom/sun/jersey/api/client/AsyncViewResource;

    move-result-object p1

    .line 8
    invoke-virtual {p1, p2}, Lcom/sun/jersey/api/client/AsyncViewResource;->get(Ljava/lang/Object;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public asyncViewResource(Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncViewResource;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->asyncViewResource(Ljava/net/URI;)Lcom/sun/jersey/api/client/AsyncViewResource;

    move-result-object p1

    return-object p1
.end method

.method public asyncViewResource(Ljava/net/URI;)Lcom/sun/jersey/api/client/AsyncViewResource;
    .locals 1

    .line 2
    new-instance v0, Lcom/sun/jersey/api/client/AsyncViewResource;

    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/api/client/AsyncViewResource;-><init>(Lcom/sun/jersey/api/client/Client;Ljava/net/URI;)V

    return-object v0
.end method

.method public destroy()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/api/client/Client;->destroyed:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client;->componentProviderFactory:Lcom/sun/jersey/core/spi/component/ProviderFactory;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->destroy()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/sun/jersey/api/client/Client;->destroyed:Z

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/Client;->destroy()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public getExecutorService()Ljava/util/concurrent/ExecutorService;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client;->executorService:Lcom/sun/jersey/core/util/LazyVal;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/core/util/LazyVal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/concurrent/ExecutorService;

    .line 8
    .line 9
    return-object v0
.end method

.method public getMessageBodyWorkers()Lcom/sun/jersey/spi/MessageBodyWorkers;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client;->workers:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public getProperties()Ljava/util/Map;
    .locals 1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client;->properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/sun/jersey/api/client/Client;->properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client;->properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    .line 13
    .line 14
    return-object v0
.end method

.method public getProviders()Ljavax/ws/rs/ext/Providers;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client;->providers:Ljavax/ws/rs/ext/Providers;

    .line 2
    .line 3
    return-object v0
.end method

.method public getViewProxy(Ljava/lang/Class;)Lcom/sun/jersey/client/proxy/ViewProxy;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/sun/jersey/client/proxy/ViewProxy<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client;->vpps:Ljava/util/Set;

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
    check-cast v1, Lcom/sun/jersey/client/proxy/ViewProxyProvider;

    .line 18
    .line 19
    invoke-interface {v1, p0, p1}, Lcom/sun/jersey/client/proxy/ViewProxyProvider;->proxy(Lcom/sun/jersey/api/client/Client;Ljava/lang/Class;)Lcom/sun/jersey/client/proxy/ViewProxy;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v2, "A view proxy is not available for the class \'"

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string p1, "\'"

    .line 46
    .line 47
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0
.end method

.method public handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/ClientHandlerException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getProperties()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/sun/jersey/api/client/Client;->properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getProperties()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-class v1, Lcom/sun/jersey/api/client/Client;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v0, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/filter/Filterable;->getHeadHandler()Lcom/sun/jersey/api/client/ClientHandler;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0, p1}, Lcom/sun/jersey/api/client/ClientHandler;->handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->getProperties()Ljava/util/Map;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    return-object p1
.end method

.method public inject(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client;->componentProviderFactory:Lcom/sun/jersey/core/spi/component/ProviderFactory;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->injectOnProviderInstance(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public resource(Ljava/lang/String;)Lcom/sun/jersey/api/client/WebResource;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->resource(Ljava/net/URI;)Lcom/sun/jersey/api/client/WebResource;

    move-result-object p1

    return-object p1
.end method

.method public resource(Ljava/net/URI;)Lcom/sun/jersey/api/client/WebResource;
    .locals 2

    .line 2
    new-instance v0, Lcom/sun/jersey/api/client/WebResource;

    iget-object v1, p0, Lcom/sun/jersey/api/client/Client;->properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    invoke-direct {v0, p0, v1, p1}, Lcom/sun/jersey/api/client/WebResource;-><init>(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;Ljava/net/URI;)V

    return-object v0
.end method

.method public setChunkedEncodingSize(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/Client;->getProperties()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "com.sun.jersey.client.property.chunkedEncodingSize"

    .line 6
    .line 7
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setConnectTimeout(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/Client;->getProperties()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "com.sun.jersey.client.property.connectTimeout"

    .line 6
    .line 7
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setExecutorService(Ljava/util/concurrent/ExecutorService;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client;->executorService:Lcom/sun/jersey/core/util/LazyVal;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/util/LazyVal;->set(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string v0, "ExecutorService service MUST not be null"

    .line 12
    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method

.method public setFollowRedirects(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/Client;->getProperties()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "com.sun.jersey.client.property.followRedirects"

    .line 6
    .line 7
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setReadTimeout(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/Client;->getProperties()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "com.sun.jersey.client.property.readTimeout"

    .line 6
    .line 7
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public view(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientResponse;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ")TT;"
        }
    .end annotation

    .line 9
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->getViewProxy(Ljava/lang/Class;)Lcom/sun/jersey/client/proxy/ViewProxy;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lcom/sun/jersey/client/proxy/ViewProxy;->view(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientResponse;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public view(Ljava/lang/Object;Lcom/sun/jersey/api/client/ClientResponse;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ")TT;"
        }
    .end annotation

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/sun/jersey/api/client/Client;->getViewProxy(Ljava/lang/Class;)Lcom/sun/jersey/client/proxy/ViewProxy;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lcom/sun/jersey/client/proxy/ViewProxy;->view(Ljava/lang/Object;Lcom/sun/jersey/api/client/ClientResponse;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public view(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->viewResource(Ljava/lang/String;)Lcom/sun/jersey/api/client/ViewResource;

    move-result-object p1

    .line 2
    invoke-virtual {p1, p2}, Lcom/sun/jersey/api/client/ViewResource;->get(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public view(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "TT;)TT;"
        }
    .end annotation

    .line 5
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->viewResource(Ljava/lang/String;)Lcom/sun/jersey/api/client/ViewResource;

    move-result-object p1

    .line 6
    invoke-virtual {p1, p2}, Lcom/sun/jersey/api/client/ViewResource;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public view(Ljava/net/URI;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/net/URI;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->viewResource(Ljava/net/URI;)Lcom/sun/jersey/api/client/ViewResource;

    move-result-object p1

    .line 4
    invoke-virtual {p1, p2}, Lcom/sun/jersey/api/client/ViewResource;->get(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public view(Ljava/net/URI;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/net/URI;",
            "TT;)TT;"
        }
    .end annotation

    .line 7
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->viewResource(Ljava/net/URI;)Lcom/sun/jersey/api/client/ViewResource;

    move-result-object p1

    .line 8
    invoke-virtual {p1, p2}, Lcom/sun/jersey/api/client/ViewResource;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public viewResource(Ljava/lang/String;)Lcom/sun/jersey/api/client/ViewResource;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/Client;->viewResource(Ljava/net/URI;)Lcom/sun/jersey/api/client/ViewResource;

    move-result-object p1

    return-object p1
.end method

.method public viewResource(Ljava/net/URI;)Lcom/sun/jersey/api/client/ViewResource;
    .locals 1

    .line 2
    new-instance v0, Lcom/sun/jersey/api/client/ViewResource;

    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/api/client/ViewResource;-><init>(Lcom/sun/jersey/api/client/Client;Ljava/net/URI;)V

    return-object v0
.end method
