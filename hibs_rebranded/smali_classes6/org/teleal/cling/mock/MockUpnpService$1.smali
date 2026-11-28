.class Lorg/teleal/cling/mock/MockUpnpService$1;
.super Lorg/teleal/cling/DefaultUpnpServiceConfiguration;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/teleal/cling/mock/MockUpnpService;-><init>(ZZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/cling/mock/MockUpnpService;

.field final synthetic val$maintainsRegistry:Z

.field final synthetic val$multiThreaded:Z


# direct methods
.method public constructor <init>(Lorg/teleal/cling/mock/MockUpnpService;ZZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/mock/MockUpnpService$1;->this$0:Lorg/teleal/cling/mock/MockUpnpService;

    .line 2
    .line 3
    iput-boolean p3, p0, Lorg/teleal/cling/mock/MockUpnpService$1;->val$maintainsRegistry:Z

    .line 4
    .line 5
    iput-boolean p4, p0, Lorg/teleal/cling/mock/MockUpnpService$1;->val$multiThreaded:Z

    .line 6
    .line 7
    invoke-direct {p0, p2}, Lorg/teleal/cling/DefaultUpnpServiceConfiguration;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public createDefaultExecutor()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lorg/teleal/cling/mock/MockUpnpService$1;->val$multiThreaded:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lorg/teleal/cling/DefaultUpnpServiceConfiguration;->createDefaultExecutor()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Lorg/teleal/cling/mock/MockUpnpService$1$3;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lorg/teleal/cling/mock/MockUpnpService$1$3;-><init>(Lorg/teleal/cling/mock/MockUpnpService$1;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    return-object v0
.end method

.method public createNetworkAddressFactory(I)Lorg/teleal/cling/transport/spi/NetworkAddressFactory;
    .locals 1

    .line 1
    new-instance v0, Lorg/teleal/cling/mock/MockUpnpService$1$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lorg/teleal/cling/mock/MockUpnpService$1$1;-><init>(Lorg/teleal/cling/mock/MockUpnpService$1;I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getRegistryMaintainerExecutor()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lorg/teleal/cling/mock/MockUpnpService$1;->val$maintainsRegistry:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lorg/teleal/cling/mock/MockUpnpService$1$2;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lorg/teleal/cling/mock/MockUpnpService$1$2;-><init>(Lorg/teleal/cling/mock/MockUpnpService$1;)V

    .line 8
    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lorg/teleal/cling/mock/MockUpnpService$1;->createDefaultExecutor()Ljava/util/concurrent/Executor;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
