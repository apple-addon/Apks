.class Lcom/auraudio/music/helpers/AcquirePermissionsHelper$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->showPermissionTip(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

.field final synthetic val$context:Landroid/app/Activity;

.field final synthetic val$tipDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Landroid/app/Activity;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$2;->this$0:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$2;->val$context:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$2;->val$tipDialog:LP6/A;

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
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x1

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$2;->val$context:Landroid/app/Activity;

    .line 7
    .line 8
    const-string v2, "permission_request_flag"

    .line 9
    .line 10
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$2;->val$tipDialog:LP6/A;

    .line 14
    .line 15
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 16
    .line 17
    .line 18
    return-void
.end method
