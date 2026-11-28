.class public Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;
.super Lorg/teleal/cling/DefaultUpnpServiceConfiguration;
.source "SourceFile"


# static fields
.field private static final log:Ljava/util/logging/Logger;


# instance fields
.field protected final wifiManager:Landroid/net/wifi/WifiManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;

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
    sput-object v0, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;->log:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/net/wifi/WifiManager;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;-><init>(Landroid/net/wifi/WifiManager;I)V

    return-void
.end method

.method public constructor <init>(Landroid/net/wifi/WifiManager;I)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p2, v0}, Lorg/teleal/cling/DefaultUpnpServiceConfiguration;-><init>(IZ)V

    .line 3
    iput-object p1, p0, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;->wifiManager:Landroid/net/wifi/WifiManager;

    .line 4
    const-string p1, "org.xml.sax.driver"

    const-string p2, "org.xmlpull.v1.sax2.Driver"

    invoke-static {p1, p2}, Ljava/lang/System;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    return-void
.end method

.method public static synthetic access$000()Ljava/util/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;->log:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public createDefaultExecutor()Ljava/util/concurrent/Executor;
    .locals 9

    .line 1
    new-instance v8, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration$2;

    .line 2
    .line 3
    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 4
    .line 5
    new-instance v7, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 6
    .line 7
    const/16 v0, 0x200

    .line 8
    .line 9
    invoke-direct {v7, v0}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/16 v2, 0x8

    .line 13
    .line 14
    const/16 v3, 0x10

    .line 15
    .line 16
    const-wide/16 v4, 0x5

    .line 17
    .line 18
    move-object v0, v8

    .line 19
    move-object v1, p0

    .line 20
    invoke-direct/range {v0 .. v7}, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration$2;-><init>(Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration$3;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration$3;-><init>(Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v8, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->setRejectedExecutionHandler(Ljava/util/concurrent/RejectedExecutionHandler;)V

    .line 29
    .line 30
    .line 31
    return-object v8
.end method

.method public createDeviceDescriptorBinderUDA10()Lorg/teleal/cling/binding/xml/DeviceDescriptorBinder;
    .locals 1

    .line 1
    new-instance v0, Lorg/teleal/cling/binding/xml/UDA10DeviceDescriptorBinderSAXImpl;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/teleal/cling/binding/xml/UDA10DeviceDescriptorBinderSAXImpl;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public createNetworkAddressFactory(I)Lorg/teleal/cling/transport/spi/NetworkAddressFactory;
    .locals 1

    .line 1
    new-instance p1, Lorg/teleal/cling/android/AndroidNetworkAddressFactory;

    .line 2
    .line 3
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;->wifiManager:Landroid/net/wifi/WifiManager;

    .line 4
    .line 5
    invoke-direct {p1, v0}, Lorg/teleal/cling/android/AndroidNetworkAddressFactory;-><init>(Landroid/net/wifi/WifiManager;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public createServiceDescriptorBinderUDA10()Lorg/teleal/cling/binding/xml/ServiceDescriptorBinder;
    .locals 1

    .line 1
    new-instance v0, Lorg/teleal/cling/binding/xml/UDA10ServiceDescriptorBinderSAXImpl;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/teleal/cling/binding/xml/UDA10ServiceDescriptorBinderSAXImpl;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public createStreamClient()Lorg/teleal/cling/transport/spi/StreamClient;
    .locals 2

    .line 1
    new-instance v0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;

    .line 2
    .line 3
    new-instance v1, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration$1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration$1;-><init>(Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;-><init>(Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public createStreamServer(Lorg/teleal/cling/transport/spi/NetworkAddressFactory;)Lorg/teleal/cling/transport/spi/StreamServer;
    .locals 2

    .line 1
    new-instance v0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;

    .line 2
    .line 3
    new-instance v1, Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;

    .line 4
    .line 5
    invoke-interface {p1}, Lorg/teleal/cling/transport/spi/NetworkAddressFactory;->getStreamListenPort()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-direct {v1, p1}, Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1}, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;-><init>(Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public getRegistryMaintenanceIntervalMillis()I
    .locals 1

    const/16 v0, 0xbb8

    return v0
.end method
