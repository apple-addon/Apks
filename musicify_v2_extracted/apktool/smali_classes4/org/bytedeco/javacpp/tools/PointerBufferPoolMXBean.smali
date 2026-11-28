.class public Lorg/bytedeco/javacpp/tools/PointerBufferPoolMXBean;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/management/BufferPoolMXBean;


# static fields
.field private static final JAVACPP_MXBEAN_NAME:Ljava/lang/String; = "javacpp"

.field private static final LOGGER:Lorg/bytedeco/javacpp/tools/Logger;

.field private static final OBJECT_NAME:Ljavax/management/ObjectName;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/tools/PointerBufferPoolMXBean;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/bytedeco/javacpp/tools/Logger;->create(Ljava/lang/Class;)Lorg/bytedeco/javacpp/tools/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lorg/bytedeco/javacpp/tools/PointerBufferPoolMXBean;->LOGGER:Lorg/bytedeco/javacpp/tools/Logger;

    .line 8
    .line 9
    :try_start_0
    new-instance v0, Ljavax/management/ObjectName;

    .line 10
    .line 11
    const-string v1, "java.nio:type=BufferPool,name=javacpp"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljavax/management/ObjectName;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljavax/management/MalformedObjectNameException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    sget-object v0, Lorg/bytedeco/javacpp/tools/PointerBufferPoolMXBean;->LOGGER:Lorg/bytedeco/javacpp/tools/Logger;

    .line 18
    .line 19
    const-string v1, "Could not create OBJECT_NAME for javacpp"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    :goto_0
    sput-object v0, Lorg/bytedeco/javacpp/tools/PointerBufferPoolMXBean;->OBJECT_NAME:Ljavax/management/ObjectName;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static register()V
    .locals 3

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/tools/PointerBufferPoolMXBean;->OBJECT_NAME:Ljavax/management/ObjectName;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-static {}, Ljava/lang/management/ManagementFactory;->getPlatformMBeanServer()Ljavax/management/MBeanServer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lorg/bytedeco/javacpp/tools/PointerBufferPoolMXBean;

    .line 10
    .line 11
    invoke-direct {v2}, Lorg/bytedeco/javacpp/tools/PointerBufferPoolMXBean;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1, v2, v0}, Ljavax/management/MBeanServer;->registerMBean(Ljava/lang/Object;Ljavax/management/ObjectName;)Ljavax/management/ObjectInstance;
    :try_end_0
    .catch Ljavax/management/InstanceAlreadyExistsException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljavax/management/MBeanRegistrationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljavax/management/NotCompliantMBeanException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    sget-object v0, Lorg/bytedeco/javacpp/tools/PointerBufferPoolMXBean;->LOGGER:Lorg/bytedeco/javacpp/tools/Logger;

    .line 19
    .line 20
    const-string v1, "Could not register javacpp BufferPoolMXBean"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public getCount()J
    .locals 2

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->totalCount()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public getMemoryUsed()J
    .locals 2

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->totalBytes()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "javacpp"

    .line 2
    .line 3
    return-object p0
.end method

.method public getObjectName()Ljavax/management/ObjectName;
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/tools/PointerBufferPoolMXBean;->OBJECT_NAME:Ljavax/management/ObjectName;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTotalCapacity()J
    .locals 2

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->maxPhysicalBytes()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method
