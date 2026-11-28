.class Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$14;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->regoster2(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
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
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$14;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$14;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$14;->onResponse(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onResponse(Lorg/json/JSONObject;)V
    .locals 3

    .line 2
    :try_start_0
    const-string v0, "resultCode"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p1

    .line 3
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "resultCode  :  "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$14;->val$context:Landroid/content/Context;

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->errorInfo(ILandroid/content/Context;)Ljava/lang/String;

    if-nez p1, :cond_0

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$14;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlsuccess()V

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$14;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    .line 7
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$14;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    const/4 v1, -0x1

    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$14;->val$context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    sget v2, Lcom/auraudio/music/smartplayer/R$string;->maintain:I

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 9
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_1
    return-void
.end method
