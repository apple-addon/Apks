.class Lcom/auraudio/music/helpers/UserLoginJudgeHelper$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->JudgeCurrentUserAccountIsOuttime(Lcom/auraudio/music/smartplayer/user/Response;Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

.field final synthetic val$context:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/UserLoginJudgeHelper;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$1;->this$0:Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$1;->val$context:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$1;->val$context:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Landroid/content/Intent;

    .line 8
    .line 9
    sget-object v1, LP6/F1;->M:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$1;->this$0:Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$1;->val$context:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-static {p1, v0}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->access$000(Lcom/auraudio/music/helpers/UserLoginJudgeHelper;Landroid/app/Activity;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
