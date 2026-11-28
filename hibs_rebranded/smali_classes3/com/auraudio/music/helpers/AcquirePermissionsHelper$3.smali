.class Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquirePermissions(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Lp9/a;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

.field final synthetic val$PER:[Ljava/lang/String;

.field final synthetic val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

.field final synthetic val$context:Landroid/app/Activity;

.field final synthetic val$grantedPermission:Ljava/util/List;

.field final synthetic val$permissionsIntroView:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Landroid/app/Activity;Landroid/view/View;Ljava/util/List;[Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->val$context:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->val$permissionsIntroView:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->val$grantedPermission:Ljava/util/List;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->val$PER:[Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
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
    check-cast p1, Lp9/a;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->accept(Lp9/a;)V

    return-void
.end method

.method public accept(Lp9/a;)V
    .locals 3
    .param p1    # Lp9/a;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    invoke-static {v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->access$000(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;)Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "acquirePermissions() permission : "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lp9/a;->a:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->val$context:Landroid/app/Activity;

    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->val$permissionsIntroView:Landroid/view/View;

    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivity(Landroid/app/Activity;Landroid/view/View;)V

    .line 4
    iget-boolean v0, p1, Lp9/a;->b:Z

    if-nez v0, :cond_0

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->access$102(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Z)Z

    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->val$grantedPermission:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->val$grantedPermission:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->val$PER:[Ljava/lang/String;

    array-length v0, v0

    if-lt p1, v0, :cond_1

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;->val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    if-eqz p1, :cond_1

    .line 9
    invoke-interface {p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;->onSuccess()V

    :cond_1
    :goto_0
    return-void
.end method
