.class Lcom/sun/jersey/api/client/ComponentsClientConfig;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/config/ClientConfig;


# instance fields
.field private final cc:Lcom/sun/jersey/api/client/config/ClientConfig;

.field private final providers:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/config/ClientConfig;Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/client/config/ClientConfig;",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "*>;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/sun/jersey/api/client/ComponentsClientConfig;->providers:Ljava/util/Set;

    .line 4
    iput-object p1, p0, Lcom/sun/jersey/api/client/ComponentsClientConfig;->cc:Lcom/sun/jersey/api/client/config/ClientConfig;

    .line 5
    invoke-interface {p1}, Lcom/sun/jersey/api/client/config/ClientConfig;->getClasses()Ljava/util/Set;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 6
    invoke-interface {v0, p2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    return-void
.end method

.method public varargs constructor <init>(Lcom/sun/jersey/api/client/config/ClientConfig;[Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/client/config/ClientConfig;",
            "[",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashSet;

    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-direct {v0, p2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/ComponentsClientConfig;-><init>(Lcom/sun/jersey/api/client/config/ClientConfig;Ljava/util/Set;)V

    return-void
.end method


# virtual methods
.method public getClasses()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ComponentsClientConfig;->providers:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFeature(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ComponentsClientConfig;->cc:Lcom/sun/jersey/api/client/config/ClientConfig;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/sun/jersey/core/util/FeaturesAndProperties;->getFeature(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getFeatures()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ComponentsClientConfig;->cc:Lcom/sun/jersey/api/client/config/ClientConfig;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/sun/jersey/core/util/FeaturesAndProperties;->getFeatures()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/ComponentsClientConfig;->cc:Lcom/sun/jersey/api/client/config/ClientConfig;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/sun/jersey/core/util/FeaturesAndProperties;->getProperties()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getProperty(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ComponentsClientConfig;->cc:Lcom/sun/jersey/api/client/config/ClientConfig;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/sun/jersey/core/util/FeaturesAndProperties;->getProperty(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getPropertyAsFeature(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ComponentsClientConfig;->cc:Lcom/sun/jersey/api/client/config/ClientConfig;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/sun/jersey/api/client/config/ClientConfig;->getPropertyAsFeature(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getSingletons()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ComponentsClientConfig;->cc:Lcom/sun/jersey/api/client/config/ClientConfig;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/sun/jersey/api/client/config/ClientConfig;->getSingletons()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
