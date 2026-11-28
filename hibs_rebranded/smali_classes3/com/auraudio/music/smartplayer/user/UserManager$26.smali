.class Lcom/auraudio/music/smartplayer/user/UserManager$26;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->getUserInfo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;",
        "Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;",
        ">;"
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$26;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/UserManager$26;->val$email:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;)Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;
    .locals 2
    .param p1    # Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;->getResultCode()I

    move-result v0

    if-eqz v0, :cond_1

    const/16 v1, -0xe

    if-eq v0, v1, :cond_0

    .line 3
    new-instance v0, Lcom/auraudio/music/smartplayer/exception/GetUserInfoException;

    const-string v1, "get user info failed"

    invoke-direct {v0, v1, p1}, Lcom/auraudio/music/smartplayer/exception/GetUserInfoException;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;)V

    throw v0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/UserManager$26;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$26;->val$email:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->checkUserExist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/UserManager$26;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    sget-object v1, Lcom/auraudio/music/smartplayer/user/UserManager$Status;->LOGOUT:Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$502(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/UserManager$Status;)Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    .line 6
    new-instance v0, Lcom/auraudio/music/smartplayer/exception/GetUserInfoException;

    const-string v1, "Not login"

    invoke-direct {v0, v1, p1}, Lcom/auraudio/music/smartplayer/exception/GetUserInfoException;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;)V

    throw v0

    .line 7
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;->getResult()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    move-result-object p1

    return-object p1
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
    check-cast p1, Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$26;->apply(Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;)Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    move-result-object p1

    return-object p1
.end method
