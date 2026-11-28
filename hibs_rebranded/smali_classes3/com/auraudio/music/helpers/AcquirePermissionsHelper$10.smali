.class Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;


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

.field final synthetic val$disallowTipsKey:Ljava/lang/String;

.field final synthetic val$permissions:[Ljava/lang/String;

.field final synthetic val$tips:Ljava/lang/String;

.field final synthetic val$title:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$context:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$permissions:[Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$title:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$tips:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$disallowTipsKey:Ljava/lang/String;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public onAskNoMore()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$disallowTipsKey:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    iget-object v3, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$context:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onNext()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$context:Landroid/app/Activity;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$permissions:[Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$title:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$tips:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;->val$callBack:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    .line 12
    .line 13
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquirePermissions(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
