.class Lcom/auraudio/music/smartplayer/user/UserManager$14;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->forgotPassword(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lcom/auraudio/music/smartplayer/user/Response;",
        "Lja/G<",
        "Lcom/auraudio/music/smartplayer/user/Response;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

.field final synthetic val$email:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$14;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/UserManager$14;->val$email:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/user/Response;)Lja/G;
    .locals 13
    .param p1    # Lcom/auraudio/music/smartplayer/user/Response;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/user/Response;",
            ")",
            "Lja/G<",
            "Lcom/auraudio/music/smartplayer/user/Response;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/Response;->getResultCode()I

    move-result p1

    const/4 v0, -0x5

    if-ne p1, v0, :cond_0

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$14;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1400(Lcom/auraudio/music/smartplayer/user/UserManager;)Lcom/auraudio/music/smartplayer/user/HibyUserService;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$14;->val$email:Ljava/lang/String;

    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$14;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->getDeviceId()Ljava/lang/String;

    move-result-object v2

    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$14;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1300(Lcom/auraudio/music/smartplayer/user/UserManager;)Ljava/lang/String;

    move-result-object v3

    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    sget-object v5, Landroid/os/Build;->BRAND:Ljava/lang/String;

    sget-object v6, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    sget-object v7, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    sget-object v8, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionName()Ljava/lang/String;

    move-result-object v9

    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionCode()Ljava/lang/String;

    move-result-object v10

    const-string v11, "international"

    const-string v12, "app"

    .line 5
    invoke-interface/range {v0 .. v12}, Lcom/auraudio/music/smartplayer/user/HibyUserService;->forgotPassword(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    move-result-object p1

    return-object p1

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "user not exit"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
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
    check-cast p1, Lcom/auraudio/music/smartplayer/user/Response;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$14;->apply(Lcom/auraudio/music/smartplayer/user/Response;)Lja/G;

    move-result-object p1

    return-object p1
.end method
