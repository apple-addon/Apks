.class public Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;->R3(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$a;->b:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$a;->a:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$a;->a:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;->onFailed()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onSuccess()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$a;->b:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;->I3(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;)Lt5/r0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/r0;->updateWifiWithoutFilePermission()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$a;->a:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;->onSuccess()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
