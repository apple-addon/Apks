.class Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/GraphRequest$GraphJSONObjectCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->onSuccess(Lcom/facebook/login/LoginResult;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

.field final synthetic val$token:Lcom/facebook/AccessToken;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;Lcom/facebook/AccessToken;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback$1;->this$0:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback$1;->val$token:Lcom/facebook/AccessToken;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCompleted(Lorg/json/JSONObject;Lcom/facebook/GraphResponse;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Lcom/facebook/GraphResponse;->getError()Lcom/facebook/FacebookRequestError;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/16 v0, -0x9

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 10
    .line 11
    const-string p2, "tag-n Facebook GraphRequest ERROR"

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback$1;->this$0:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 17
    .line 18
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->mClientListener:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 25
    .line 26
    const-string v1, "tag-n Facebook GraphRequest Success "

    .line 27
    .line 28
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback$1;->val$token:Lcom/facebook/AccessToken;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback$1;->this$0:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 34
    .line 35
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->listener:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;

    .line 36
    .line 37
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->errorListener:LG2/o$a;

    .line 38
    .line 39
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->mThirdPartyLoginCallback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 40
    .line 41
    invoke-static {p2, p1, v2, v3, v1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->access$000(Lcom/facebook/AccessToken;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catch_0
    move-exception p1

    .line 46
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback$1;->this$0:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 50
    .line 51
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->mClientListener:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    .line 52
    .line 53
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method
