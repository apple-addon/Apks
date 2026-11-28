.class Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/FacebookCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "FbCallback"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/facebook/FacebookCallback<",
        "Lcom/facebook/login/LoginResult;",
        ">;"
    }
.end annotation


# instance fields
.field errorListener:LG2/o$a;

.field listener:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;

.field mClientListener:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

.field mThirdPartyLoginCallback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getErrorListener()LG2/o$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->errorListener:LG2/o$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLoginListener()Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->listener:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public onCancel()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 7-29 Facebook login On cancel"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->mClientListener:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    .line 9
    .line 10
    const/16 v1, -0x9

    .line 11
    .line 12
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onError(Lcom/facebook/FacebookException;)V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 7-29 Facebook login On error"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lcom/facebook/FacebookAuthorizationException;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p1, Lcom/facebook/FacebookAuthorizationException;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 19
    .line 20
    .line 21
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->mClientListener:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    .line 22
    .line 23
    const/16 v0, -0x9

    .line 24
    .line 25
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onSuccess(Lcom/facebook/login/LoginResult;)V
    .locals 2

    .line 2
    invoke-virtual {p1}, Lcom/facebook/login/LoginResult;->getAccessToken()Lcom/facebook/AccessToken;

    move-result-object p1

    .line 3
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "tag-n Facebook Login Success"

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback$1;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback$1;-><init>(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;Lcom/facebook/AccessToken;)V

    invoke-static {p1, v0}, Lcom/facebook/GraphRequest;->newMeRequest(Lcom/facebook/AccessToken;Lcom/facebook/GraphRequest$GraphJSONObjectCallback;)Lcom/facebook/GraphRequest;

    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/facebook/GraphRequest;->executeAsync()Lcom/facebook/GraphRequestAsyncTask;

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/login/LoginResult;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->onSuccess(Lcom/facebook/login/LoginResult;)V

    return-void
.end method

.method public setErrorListener(LG2/o$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->errorListener:LG2/o$a;

    .line 2
    .line 3
    return-void
.end method

.method public setListener(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->mClientListener:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    .line 2
    .line 3
    return-void
.end method

.method public setLoginListener(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->listener:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;

    .line 2
    .line 3
    return-void
.end method

.method public setThirdPartyLoginCallback(Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->mThirdPartyLoginCallback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 2
    .line 3
    return-void
.end method
