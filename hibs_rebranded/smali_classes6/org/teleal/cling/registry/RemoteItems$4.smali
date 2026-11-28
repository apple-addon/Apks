.class Lorg/teleal/cling/registry/RemoteItems$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/teleal/cling/registry/RemoteItems;->remove(Lorg/teleal/cling/model/meta/RemoteDevice;Z)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/cling/registry/RemoteItems;

.field final synthetic val$listener:Lorg/teleal/cling/registry/RegistryListener;

.field final synthetic val$registeredDevice:Lorg/teleal/cling/model/meta/RemoteDevice;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/registry/RemoteItems;Lorg/teleal/cling/registry/RegistryListener;Lorg/teleal/cling/model/meta/RemoteDevice;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/registry/RemoteItems$4;->this$0:Lorg/teleal/cling/registry/RemoteItems;

    .line 2
    .line 3
    iput-object p2, p0, Lorg/teleal/cling/registry/RemoteItems$4;->val$listener:Lorg/teleal/cling/registry/RegistryListener;

    .line 4
    .line 5
    iput-object p3, p0, Lorg/teleal/cling/registry/RemoteItems$4;->val$registeredDevice:Lorg/teleal/cling/model/meta/RemoteDevice;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/registry/RemoteItems$4;->val$listener:Lorg/teleal/cling/registry/RegistryListener;

    .line 2
    .line 3
    iget-object v1, p0, Lorg/teleal/cling/registry/RemoteItems$4;->this$0:Lorg/teleal/cling/registry/RemoteItems;

    .line 4
    .line 5
    iget-object v1, v1, Lorg/teleal/cling/registry/RegistryItems;->registry:Lorg/teleal/cling/registry/RegistryImpl;

    .line 6
    .line 7
    iget-object v2, p0, Lorg/teleal/cling/registry/RemoteItems$4;->val$registeredDevice:Lorg/teleal/cling/model/meta/RemoteDevice;

    .line 8
    .line 9
    invoke-interface {v0, v1, v2}, Lorg/teleal/cling/registry/RegistryListener;->remoteDeviceRemoved(Lorg/teleal/cling/registry/Registry;Lorg/teleal/cling/model/meta/RemoteDevice;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
