.class Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->checkPermissionsAndAcquire(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

.field final synthetic val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

.field final synthetic val$context:Landroid/app/Activity;

.field final synthetic val$permissionsIntroView:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;->this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;->val$context:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;->val$permissionsIntroView:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;->val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onFailed()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;->val$context:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;->val$permissionsIntroView:Landroid/view/View;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivity(Landroid/app/Activity;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;->val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;->onFailed()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onSuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;->val$context:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;->val$permissionsIntroView:Landroid/view/View;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivity(Landroid/app/Activity;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;->val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;->onSuccess()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
