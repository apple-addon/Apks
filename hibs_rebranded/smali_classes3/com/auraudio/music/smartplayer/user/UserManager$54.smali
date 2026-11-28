.class Lcom/auraudio/music/smartplayer/user/UserManager$54;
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
        "Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;",
        "Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$54;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v0

    const-string v1, "tag-l hibyserver getUserInfo"

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;->getResultCode()I

    move-result v0

    if-nez v0, :cond_0

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v0

    const-string v1, "tag-l hibyserver getUserInfo success"

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;->getResult()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    move-result-object p1

    return-object p1

    .line 6
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/exception/GetUserInfoException;

    const-string v1, "get user info failed"

    invoke-direct {v0, v1, p1}, Lcom/auraudio/music/smartplayer/exception/GetUserInfoException;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;)V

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
    check-cast p1, Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$54;->apply(Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;)Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    move-result-object p1

    return-object p1
.end method
