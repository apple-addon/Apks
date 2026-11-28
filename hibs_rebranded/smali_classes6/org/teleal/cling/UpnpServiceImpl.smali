.class public Lorg/teleal/cling/UpnpServiceImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/teleal/cling/UpnpService;


# static fields
.field private static log:Ljava/util/logging/Logger;


# instance fields
.field protected final configuration:Lorg/teleal/cling/UpnpServiceConfiguration;

.field protected final controlPoint:Lorg/teleal/cling/controlpoint/ControlPoint;

.field protected final protocolFactory:Lorg/teleal/cling/protocol/ProtocolFactory;

.field protected final registry:Lorg/teleal/cling/registry/Registry;

.field protected final router:Lorg/teleal/cling/transport/Router;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lorg/teleal/cling/UpnpServiceImpl;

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
    sput-object v0, Lorg/teleal/cling/UpnpServiceImpl;->log:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, Lorg/teleal/cling/DefaultUpnpServiceConfiguration;

    invoke-direct {v0}, Lorg/teleal/cling/DefaultUpnpServiceConfiguration;-><init>()V

    const/4 v1, 0x0

    new-array v1, v1, [Lorg/teleal/cling/registry/RegistryListener;

    invoke-direct {p0, v0, v1}, Lorg/teleal/cling/UpnpServiceImpl;-><init>(Lorg/teleal/cling/UpnpServiceConfiguration;[Lorg/teleal/cling/registry/RegistryListener;)V

    return-void
.end method

.method public varargs constructor <init>(Lorg/teleal/cling/UpnpServiceConfiguration;[Lorg/teleal/cling/registry/RegistryListener;)V
    .locals 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lorg/teleal/cling/UpnpServiceImpl;->configuration:Lorg/teleal/cling/UpnpServiceConfiguration;

    .line 5
    sget-object p1, Lorg/teleal/cling/UpnpServiceImpl;->log:Ljava/util/logging/Logger;

    const-string v0, ">>> Starting UPnP service..."

    invoke-virtual {p1, v0}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    .line 6
    sget-object p1, Lorg/teleal/cling/UpnpServiceImpl;->log:Ljava/util/logging/Logger;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Using configuration: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lorg/teleal/cling/UpnpServiceImpl;->getConfiguration()Lorg/teleal/cling/UpnpServiceConfiguration;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    .line 7
    invoke-virtual {p0}, Lorg/teleal/cling/UpnpServiceImpl;->createProtocolFactory()Lorg/teleal/cling/protocol/ProtocolFactory;

    move-result-object p1

    iput-object p1, p0, Lorg/teleal/cling/UpnpServiceImpl;->protocolFactory:Lorg/teleal/cling/protocol/ProtocolFactory;

    .line 8
    invoke-virtual {p0, p1}, Lorg/teleal/cling/UpnpServiceImpl;->createRegistry(Lorg/teleal/cling/protocol/ProtocolFactory;)Lorg/teleal/cling/registry/Registry;

    move-result-object p1

    iput-object p1, p0, Lorg/teleal/cling/UpnpServiceImpl;->registry:Lorg/teleal/cling/registry/Registry;

    .line 9
    array-length p1, p2

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p1, :cond_0

    aget-object v1, p2, v0

    .line 10
    iget-object v2, p0, Lorg/teleal/cling/UpnpServiceImpl;->registry:Lorg/teleal/cling/registry/Registry;

    invoke-interface {v2, v1}, Lorg/teleal/cling/registry/Registry;->addListener(Lorg/teleal/cling/registry/RegistryListener;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lorg/teleal/cling/UpnpServiceImpl;->protocolFactory:Lorg/teleal/cling/protocol/ProtocolFactory;

    iget-object p2, p0, Lorg/teleal/cling/UpnpServiceImpl;->registry:Lorg/teleal/cling/registry/Registry;

    invoke-virtual {p0, p1, p2}, Lorg/teleal/cling/UpnpServiceImpl;->createRouter(Lorg/teleal/cling/protocol/ProtocolFactory;Lorg/teleal/cling/registry/Registry;)Lorg/teleal/cling/transport/Router;

    move-result-object p1

    iput-object p1, p0, Lorg/teleal/cling/UpnpServiceImpl;->router:Lorg/teleal/cling/transport/Router;

    .line 12
    iget-object p1, p0, Lorg/teleal/cling/UpnpServiceImpl;->protocolFactory:Lorg/teleal/cling/protocol/ProtocolFactory;

    iget-object p2, p0, Lorg/teleal/cling/UpnpServiceImpl;->registry:Lorg/teleal/cling/registry/Registry;

    invoke-virtual {p0, p1, p2}, Lorg/teleal/cling/UpnpServiceImpl;->createControlPoint(Lorg/teleal/cling/protocol/ProtocolFactory;Lorg/teleal/cling/registry/Registry;)Lorg/teleal/cling/controlpoint/ControlPoint;

    move-result-object p1

    iput-object p1, p0, Lorg/teleal/cling/UpnpServiceImpl;->controlPoint:Lorg/teleal/cling/controlpoint/ControlPoint;

    .line 13
    sget-object p1, Lorg/teleal/cling/UpnpServiceImpl;->log:Ljava/util/logging/Logger;

    const-string p2, "<<< UPnP service started successfully"

    invoke-virtual {p1, p2}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    return-void
.end method

.method public varargs constructor <init>([Lorg/teleal/cling/registry/RegistryListener;)V
    .locals 1

    .line 2
    new-instance v0, Lorg/teleal/cling/DefaultUpnpServiceConfiguration;

    invoke-direct {v0}, Lorg/teleal/cling/DefaultUpnpServiceConfiguration;-><init>()V

    invoke-direct {p0, v0, p1}, Lorg/teleal/cling/UpnpServiceImpl;-><init>(Lorg/teleal/cling/UpnpServiceConfiguration;[Lorg/teleal/cling/registry/RegistryListener;)V

    return-void
.end method


# virtual methods
.method public createControlPoint(Lorg/teleal/cling/protocol/ProtocolFactory;Lorg/teleal/cling/registry/Registry;)Lorg/teleal/cling/controlpoint/ControlPoint;
    .locals 2

    .line 1
    new-instance v0, Lorg/teleal/cling/controlpoint/ControlPointImpl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lorg/teleal/cling/UpnpServiceImpl;->getConfiguration()Lorg/teleal/cling/UpnpServiceConfiguration;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1, p2}, Lorg/teleal/cling/controlpoint/ControlPointImpl;-><init>(Lorg/teleal/cling/UpnpServiceConfiguration;Lorg/teleal/cling/protocol/ProtocolFactory;Lorg/teleal/cling/registry/Registry;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public createProtocolFactory()Lorg/teleal/cling/protocol/ProtocolFactory;
    .locals 1

    .line 1
    new-instance v0, Lorg/teleal/cling/protocol/ProtocolFactoryImpl;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lorg/teleal/cling/protocol/ProtocolFactoryImpl;-><init>(Lorg/teleal/cling/UpnpService;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public createRegistry(Lorg/teleal/cling/protocol/ProtocolFactory;)Lorg/teleal/cling/registry/Registry;
    .locals 0

    .line 1
    new-instance p1, Lorg/teleal/cling/registry/RegistryImpl;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Lorg/teleal/cling/registry/RegistryImpl;-><init>(Lorg/teleal/cling/UpnpService;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public createRouter(Lorg/teleal/cling/protocol/ProtocolFactory;Lorg/teleal/cling/registry/Registry;)Lorg/teleal/cling/transport/Router;
    .locals 1

    .line 1
    new-instance p2, Lorg/teleal/cling/transport/RouterImpl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lorg/teleal/cling/UpnpServiceImpl;->getConfiguration()Lorg/teleal/cling/UpnpServiceConfiguration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p2, v0, p1}, Lorg/teleal/cling/transport/RouterImpl;-><init>(Lorg/teleal/cling/UpnpServiceConfiguration;Lorg/teleal/cling/protocol/ProtocolFactory;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method

.method public getConfiguration()Lorg/teleal/cling/UpnpServiceConfiguration;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/UpnpServiceImpl;->configuration:Lorg/teleal/cling/UpnpServiceConfiguration;

    .line 2
    .line 3
    return-object v0
.end method

.method public getControlPoint()Lorg/teleal/cling/controlpoint/ControlPoint;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/UpnpServiceImpl;->controlPoint:Lorg/teleal/cling/controlpoint/ControlPoint;

    .line 2
    .line 3
    return-object v0
.end method

.method public getProtocolFactory()Lorg/teleal/cling/protocol/ProtocolFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/UpnpServiceImpl;->protocolFactory:Lorg/teleal/cling/protocol/ProtocolFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRegistry()Lorg/teleal/cling/registry/Registry;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/UpnpServiceImpl;->registry:Lorg/teleal/cling/registry/Registry;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRouter()Lorg/teleal/cling/transport/Router;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/UpnpServiceImpl;->router:Lorg/teleal/cling/transport/Router;

    .line 2
    .line 3
    return-object v0
.end method

.method public declared-synchronized shutdown()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lorg/teleal/cling/UpnpServiceImpl;->log:Ljava/util/logging/Logger;

    .line 3
    .line 4
    const-string v1, ">>> Shutting down UPnP service..."

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/teleal/cling/UpnpServiceImpl;->getRegistry()Lorg/teleal/cling/registry/Registry;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Lorg/teleal/cling/registry/Registry;->shutdown()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lorg/teleal/cling/UpnpServiceImpl;->getRouter()Lorg/teleal/cling/transport/Router;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Lorg/teleal/cling/transport/Router;->shutdown()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lorg/teleal/cling/UpnpServiceImpl;->getConfiguration()Lorg/teleal/cling/UpnpServiceConfiguration;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Lorg/teleal/cling/UpnpServiceConfiguration;->shutdown()V

    .line 28
    .line 29
    .line 30
    sget-object v0, Lorg/teleal/cling/UpnpServiceImpl;->log:Ljava/util/logging/Logger;

    .line 31
    .line 32
    const-string v1, "<<< UPnP service shutdown completed"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    monitor-exit p0

    .line 41
    throw v0
.end method
