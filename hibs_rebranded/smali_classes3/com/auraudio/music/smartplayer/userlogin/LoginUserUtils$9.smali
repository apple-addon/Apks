.class Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->reSendEmail(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LG2/o$b<",
        "Lorg/json/JSONObject;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$9;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$9;->onResponse(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onResponse(Lorg/json/JSONObject;)V
    .locals 2

    if-nez p1, :cond_1

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$9;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz v0, :cond_0

    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->badToken()V

    goto :goto_0

    :catch_0
    nop

    goto :goto_1

    :cond_0
    :goto_0
    return-void

    .line 4
    :cond_1
    const-string v0, "resultCode"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_2

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$9;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz v0, :cond_4

    .line 6
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlsuccess()V

    goto :goto_2

    :cond_2
    const/4 v1, -0x5

    if-ne v0, v1, :cond_3

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$9;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz v0, :cond_4

    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->badToken()V

    goto :goto_2

    .line 9
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$9;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz v1, :cond_4

    .line 10
    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 11
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$9;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz v0, :cond_4

    const/4 v1, -0x1

    .line 12
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V

    .line 13
    :cond_4
    :goto_2
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    return-void
.end method
