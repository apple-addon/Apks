.class Lcom/auraudio/music/helpers/UserLoginJudgeHelper$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->showEnsureLoginDiagio(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

.field final synthetic val$commanDialog:LP6/A;

.field final synthetic val$mContext:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/UserLoginJudgeHelper;Landroid/app/Activity;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$2;->this$0:Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$2;->val$mContext:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$2;->val$commanDialog:LP6/A;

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
    iget-object p1, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$2;->val$mContext:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$2;->val$mContext:Landroid/app/Activity;

    .line 7
    .line 8
    new-instance v0, Landroid/content/Intent;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$2;->val$mContext:Landroid/app/Activity;

    .line 11
    .line 12
    const-class v2, Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$2;->val$commanDialog:LP6/A;

    .line 21
    .line 22
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 23
    .line 24
    .line 25
    return-void
.end method
