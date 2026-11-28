.class Lcom/auraudio/music/smartplayer/user/UserManager$53;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->performThirdPartyLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$53;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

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

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v0

    const-string v1, "tag-l hibyserver success"

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/UserManager$53;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getEmail()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$300(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v2

    const-string v3, "tag-l hibyserver success 1"

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setName(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getSex()Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setSex(I)V

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getMobilePhone()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setMobile(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getRegisterTime()Ljava/util/Date;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setRegisterDate(Ljava/util/Date;)V

    .line 9
    const-string p1, ""

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setPwd(Ljava/lang/String;)V

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$53;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$402(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/HibyUser;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$53;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$400(Lcom/auraudio/music/smartplayer/user/UserManager;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object p1

    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateMmqStatus(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$53;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$700(Lcom/auraudio/music/smartplayer/user/UserManager;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$53;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$800(Lcom/auraudio/music/smartplayer/user/UserManager;)Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 14
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 15
    const-string v1, "key_last_user_email"

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 16
    const-string v1, "key_last_user_token"

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 17
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 18
    :cond_0
    monitor-enter p0

    .line 19
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$53;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    sget-object v1, Lcom/auraudio/music/smartplayer/user/UserManager$Status;->LOGIN:Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$502(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/UserManager$Status;)Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v1, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;-><init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Z)V

    invoke-virtual {p1, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    return-object v0

    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    .line 23
    :cond_1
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

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$53;->apply(Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object p1

    return-object p1
.end method
