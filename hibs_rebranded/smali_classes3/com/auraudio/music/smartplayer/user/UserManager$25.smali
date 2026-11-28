.class Lcom/auraudio/music/smartplayer/user/UserManager$25;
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
        "Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;",
        "Lcom/auraudio/music/smartplayer/user/HibyUser;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$25;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;)Lcom/auraudio/music/smartplayer/user/HibyUser;
    .locals 4
    .param p1    # Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/UserManager$25;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getEmail()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$300(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setName(Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getSex()Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setSex(I)V

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getMobilePhone()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setMobile(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getRegisterTime()Ljava/util/Date;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setRegisterDate(Ljava/util/Date;)V

    .line 7
    const-string p1, ""

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setPwd(Ljava/lang/String;)V

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$25;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$402(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/HibyUser;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$25;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$400(Lcom/auraudio/music/smartplayer/user/UserManager;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object p1

    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateMmqStatus(Lcom/auraudio/music/smartplayer/user/Callback;)V

    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/exception/LoginFailedException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "can\'t find user : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getEmail()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1, v1}, Lcom/auraudio/music/smartplayer/exception/LoginFailedException;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/LoginResponse;)V

    throw v0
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

    .annotation build Lna/f;
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$25;->apply(Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object p1

    return-object p1
.end method
