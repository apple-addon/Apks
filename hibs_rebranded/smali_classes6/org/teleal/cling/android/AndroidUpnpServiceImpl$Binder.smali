.class public Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;
.super Landroid/os/Binder;
.source "SourceFile"

# interfaces
.implements Lorg/teleal/cling/android/AndroidUpnpService;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/teleal/cling/android/AndroidUpnpServiceImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Binder"
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/cling/android/AndroidUpnpServiceImpl;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/android/AndroidUpnpServiceImpl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;->this$0:Lorg/teleal/cling/android/AndroidUpnpServiceImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public get()Lorg/teleal/cling/UpnpService;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;->this$0:Lorg/teleal/cling/android/AndroidUpnpServiceImpl;

    .line 2
    .line 3
    iget-object v0, v0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->upnpService:Lorg/teleal/cling/UpnpService;

    .line 4
    .line 5
    return-object v0
.end method

.method public getConfiguration()Lorg/teleal/cling/UpnpServiceConfiguration;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;->this$0:Lorg/teleal/cling/android/AndroidUpnpServiceImpl;

    .line 2
    .line 3
    iget-object v0, v0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->upnpService:Lorg/teleal/cling/UpnpService;

    .line 4
    .line 5
    invoke-interface {v0}, Lorg/teleal/cling/UpnpService;->getConfiguration()Lorg/teleal/cling/UpnpServiceConfiguration;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getControlPoint()Lorg/teleal/cling/controlpoint/ControlPoint;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;->this$0:Lorg/teleal/cling/android/AndroidUpnpServiceImpl;

    .line 2
    .line 3
    iget-object v0, v0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->upnpService:Lorg/teleal/cling/UpnpService;

    .line 4
    .line 5
    invoke-interface {v0}, Lorg/teleal/cling/UpnpService;->getControlPoint()Lorg/teleal/cling/controlpoint/ControlPoint;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getRegistry()Lorg/teleal/cling/registry/Registry;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;->this$0:Lorg/teleal/cling/android/AndroidUpnpServiceImpl;

    .line 2
    .line 3
    iget-object v0, v0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->upnpService:Lorg/teleal/cling/UpnpService;

    .line 4
    .line 5
    invoke-interface {v0}, Lorg/teleal/cling/UpnpService;->getRegistry()Lorg/teleal/cling/registry/Registry;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
