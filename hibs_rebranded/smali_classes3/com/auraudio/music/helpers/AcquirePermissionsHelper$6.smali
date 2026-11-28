.class Lcom/auraudio/music/helpers/AcquirePermissionsHelper$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquireAndroidSBlueToothPermissions(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

.field final synthetic val$permissionsIntroView:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$6;->val$activity:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$6;->val$permissionsIntroView:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$6;->val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Boolean;)V
    .locals 2
    .param p1    # Ljava/lang/Boolean;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$6;->val$activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$6;->val$permissionsIntroView:Landroid/view/View;

    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivity(Landroid/app/Activity;Landroid/view/View;)V

    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$6;->val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    if-eqz p1, :cond_1

    .line 5
    invoke-interface {p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;->onSuccess()V

    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$6;->val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    if-eqz p1, :cond_1

    .line 7
    invoke-interface {p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;->onFailed()V

    :cond_1
    :goto_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$6;->accept(Ljava/lang/Boolean;)V

    return-void
.end method
