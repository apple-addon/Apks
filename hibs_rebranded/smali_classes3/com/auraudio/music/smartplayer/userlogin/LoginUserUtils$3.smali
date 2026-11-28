.class Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->getUserInfo(Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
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

.field final synthetic val$type:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$type:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->onResponse(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onResponse(Lorg/json/JSONObject;)V
    .locals 4

    .line 2
    const-string v0, "resultCode"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->createUserBaseInfoFromJson(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$context:Landroid/content/Context;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->setmHibyUserBaseInfo(Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;)V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz p1, :cond_3

    .line 7
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlsuccess()V

    goto :goto_2

    :cond_0
    const/4 v1, 0x0

    .line 8
    :try_start_0
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p1

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$context:Landroid/content/Context;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->clearUser()V

    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz v0, :cond_1

    .line 11
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$context:Landroid/content/Context;

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->errorInfo(ILandroid/content/Context;)Ljava/lang/String;

    .line 13
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$type:Z

    if-eqz p1, :cond_3

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$context:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v2, Lcom/auraudio/music/smartplayer/R$string;->maintain:I

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 15
    :goto_1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$type:Z

    if-eqz v0, :cond_2

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;->val$context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget v3, Lcom/auraudio/music/smartplayer/R$string;->maintain:I

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 17
    :cond_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_3
    :goto_2
    return-void
.end method
