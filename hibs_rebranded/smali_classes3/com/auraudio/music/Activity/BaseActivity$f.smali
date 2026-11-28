.class public Lcom/auraudio/music/Activity/BaseActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/BaseActivity;->checkAutoUpdateVersion()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/BaseActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$f;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$f;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->showUpdateVersionDialog(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity$f;->a(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
