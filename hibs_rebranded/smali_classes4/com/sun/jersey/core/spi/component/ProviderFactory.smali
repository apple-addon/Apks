.class public Lcom/sun/jersey/core/spi/component/ProviderFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/component/ComponentProviderFactory;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;,
        Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/core/spi/component/ComponentProviderFactory<",
        "Lcom/sun/jersey/core/spi/component/ComponentProvider;",
        ">;"
    }
.end annotation


# static fields
.field protected static final LOGGER:Ljava/util/logging/Logger;


# instance fields
.field private final cache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class;",
            "Lcom/sun/jersey/core/spi/component/ComponentProvider;",
            ">;"
        }
    .end annotation
.end field

.field private final ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/sun/jersey/core/spi/component/ProviderFactory;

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
    sput-object v0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->LOGGER:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->cache:Ljava/util/Map;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 12
    .line 13
    return-void
.end method

.method private __getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ComponentProvider;
    .locals 10

    .line 1
    const-string v0, " The component is ignored."

    .line 2
    .line 3
    const-string v1, " is not found."

    .line 4
    .line 5
    const-string v2, ", of the component "

    .line 6
    .line 7
    const-string v3, "A dependent class, "

    .line 8
    .line 9
    const-string v4, ", could not be instantiated. Processing will continue but the class will not be utilized"

    .line 10
    .line 11
    const-string v5, "The provider class, "

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    :try_start_0
    new-instance v7, Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 15
    .line 16
    iget-object v8, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 17
    .line 18
    invoke-direct {v7, v8, p1}, Lcom/sun/jersey/core/spi/component/ComponentInjector;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    new-instance v8, Lcom/sun/jersey/core/spi/component/ComponentConstructor;

    .line 22
    .line 23
    iget-object v9, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 24
    .line 25
    invoke-direct {v8, v9, p1, v7}, Lcom/sun/jersey/core/spi/component/ComponentConstructor;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentInjector;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v8}, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->getInstance()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v8

    .line 32
    new-instance v9, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;

    .line 33
    .line 34
    invoke-direct {v9, v7, v8}, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;-><init>(Lcom/sun/jersey/core/spi/component/ComponentInjector;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    return-object v9

    .line 38
    :catch_0
    move-exception v0

    .line 39
    goto :goto_0

    .line 40
    :catch_1
    move-exception v7

    .line 41
    goto :goto_1

    .line 42
    :catch_2
    move-exception v4

    .line 43
    goto :goto_2

    .line 44
    :goto_0
    sget-object v1, Lcom/sun/jersey/core/spi/component/ProviderFactory;->LOGGER:Ljava/util/logging/Logger;

    .line 45
    .line 46
    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 47
    .line 48
    new-instance v3, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {v1, v2, p1, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    return-object v6

    .line 70
    :goto_1
    invoke-virtual {v7}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    instance-of v8, v8, Ljava/lang/NoClassDefFoundError;

    .line 75
    .line 76
    if-eqz v8, :cond_0

    .line 77
    .line 78
    invoke-virtual {v7}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    check-cast v4, Ljava/lang/NoClassDefFoundError;

    .line 83
    .line 84
    sget-object v5, Lcom/sun/jersey/core/spi/component/ProviderFactory;->LOGGER:Ljava/util/logging/Logger;

    .line 85
    .line 86
    sget-object v7, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    .line 87
    .line 88
    new-instance v8, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v4}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {v5, v7, p1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    return-object v6

    .line 123
    :cond_0
    sget-object v0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->LOGGER:Ljava/util/logging/Logger;

    .line 124
    .line 125
    sget-object v1, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 126
    .line 127
    new-instance v2, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {v7}, Ljava/lang/reflect/InvocationTargetException;->getTargetException()Ljava/lang/Throwable;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v0, v1, p1, v2}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 150
    .line 151
    .line 152
    return-object v6

    .line 153
    :goto_2
    sget-object v5, Lcom/sun/jersey/core/spi/component/ProviderFactory;->LOGGER:Ljava/util/logging/Logger;

    .line 154
    .line 155
    sget-object v7, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    .line 156
    .line 157
    new-instance v8, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v4}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-virtual {v5, v7, p1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    return-object v6
.end method


# virtual methods
.method public _getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ComponentProvider;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->__getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ComponentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public destroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->cache:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/sun/jersey/core/spi/component/ComponentProvider;

    .line 22
    .line 23
    instance-of v2, v1, Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    check-cast v1, Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;

    .line 28
    .line 29
    invoke-interface {v1}, Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;->destroy()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method public final getComponentProvider(Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;)Lcom/sun/jersey/core/spi/component/ComponentProvider;
    .locals 2

    .line 1
    iget-boolean v0, p1, Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;->isServiceClass:Z

    if-nez v0, :cond_0

    .line 2
    iget-object p1, p1, Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;->c:Ljava/lang/Class;

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ComponentProvider;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->cache:Ljava/util/Map;

    iget-object v1, p1, Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;->c:Ljava/lang/Class;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/sun/jersey/core/spi/component/ComponentProvider;

    if-eqz v0, :cond_1

    return-object v0

    .line 4
    :cond_1
    iget-object v0, p1, Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;->c:Ljava/lang/Class;

    invoke-direct {p0, v0}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->__getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ComponentProvider;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 5
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->cache:Ljava/util/Map;

    iget-object p1, p1, Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;->c:Ljava/lang/Class;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-object v0
.end method

.method public final getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ComponentProvider;
    .locals 2

    .line 6
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->cache:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/sun/jersey/core/spi/component/ComponentProvider;

    if-eqz v0, :cond_0

    return-object v0

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->_getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ComponentProvider;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 8
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->cache:Ljava/util/Map;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-object v0
.end method

.method public getInjectableProviderContext()Lcom/sun/jersey/spi/inject/InjectableProviderContext;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 2
    .line 3
    return-object v0
.end method

.method public injectOnAllComponents()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->cache:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/sun/jersey/core/spi/component/ComponentProvider;

    .line 22
    .line 23
    instance-of v2, v1, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    check-cast v1, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;->inject()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method public injectOnProviderInstance(Ljava/lang/Object;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 8
    .line 9
    invoke-direct {v1, v2, v0}, Lcom/sun/jersey/core/spi/component/ComponentInjector;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, p1}, Lcom/sun/jersey/core/spi/component/ComponentInjector;->inject(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public injectOnProviderInstances(Ljava/util/Collection;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->injectOnProviderInstance(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-void
.end method
