.class public abstract Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "ResourcesProvider"
.end annotation


# static fields
.field private static volatile provider:Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;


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

.method public static synthetic access$000()Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;
    .locals 1

    .line 1
    invoke-static {}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;->getInstance()Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$100(Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/SecurityException;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;->setInstance(Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static getInstance()Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;
    .locals 2

    .line 1
    sget-object v0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;->provider:Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v1, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    sget-object v0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;->provider:Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider$1;

    .line 13
    .line 14
    invoke-direct {v0}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider$1;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;->provider:Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v1

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v0

    .line 26
    :cond_1
    :goto_2
    return-object v0
.end method

.method private static setInstance(Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/SecurityException;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/lang/System;->getSecurityManager()Ljava/lang/SecurityManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, Ljava/lang/reflect/ReflectPermission;

    .line 8
    .line 9
    const-string v2, "suppressAccessChecks"

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/reflect/ReflectPermission;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/SecurityManager;->checkPermission(Ljava/security/Permission;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    const-class v0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;

    .line 18
    .line 19
    monitor-enter v0

    .line 20
    :try_start_0
    sput-object p0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;->provider:Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;

    .line 21
    .line 22
    monitor-exit v0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw p0
.end method


# virtual methods
.method public abstract getResources(Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/util/Enumeration;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/ClassLoader;",
            ")",
            "Ljava/util/Enumeration<",
            "Ljava/net/URL;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method
