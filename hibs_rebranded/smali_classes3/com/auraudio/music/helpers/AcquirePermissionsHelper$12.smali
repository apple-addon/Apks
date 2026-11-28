.class Lcom/auraudio/music/helpers/AcquirePermissionsHelper$12;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->showPermissionTipDialog(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

.field final synthetic val$onPermissionTipDialogCallback:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;

.field final synthetic val$tipDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$12;->this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$12;->val$onPermissionTipDialogCallback:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$12;->val$tipDialog:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$12;->val$onPermissionTipDialogCallback:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;->onAskNoMore()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$12;->val$tipDialog:LP6/A;

    .line 9
    .line 10
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
