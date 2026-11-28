.class Lorg/teleal/cling/mock/MockUpnpService$2;
.super Lorg/teleal/cling/registry/RegistryImpl;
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


# direct methods
.method public constructor <init>(Lorg/teleal/cling/mock/MockUpnpService;Lorg/teleal/cling/UpnpService;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/mock/MockUpnpService$2;->this$0:Lorg/teleal/cling/mock/MockUpnpService;

    .line 2
    .line 3
    iput-boolean p3, p0, Lorg/teleal/cling/mock/MockUpnpService$2;->val$maintainsRegistry:Z

    .line 4
    .line 5
    invoke-direct {p0, p2}, Lorg/teleal/cling/registry/RegistryImpl;-><init>(Lorg/teleal/cling/UpnpService;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public createRegistryMaintainer()Lorg/teleal/cling/registry/RegistryMaintainer;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lorg/teleal/cling/mock/MockUpnpService$2;->val$maintainsRegistry:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lorg/teleal/cling/registry/RegistryImpl;->createRegistryMaintainer()Lorg/teleal/cling/registry/RegistryMaintainer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method
