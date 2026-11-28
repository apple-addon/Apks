.class Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "LoginListener"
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
.field context:Landroid/content/Context;

.field mExtras:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

.field type:Z

.field username:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p2, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->mExtras:Ljava/util/Map;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->context:Landroid/content/Context;

    .line 12
    .line 13
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    .line 14
    .line 15
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->type:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public getExtra(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->mExtras:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getExtraString(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->mExtras:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->onResponse(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onResponse(Lorg/json/JSONObject;)V
    .locals 5

    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "resultCode"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 3
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->context:Landroid/content/Context;

    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->errorInfo(ILandroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    if-nez v1, :cond_2

    .line 4
    const-string v1, "token"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 5
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->username:Ljava/lang/String;

    if-nez v2, :cond_0

    .line 6
    const-string v2, "email"

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->username:Ljava/lang/String;

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 7
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    instance-of v2, p1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$ThirdPartyLoginCallback;

    if-eqz v2, :cond_1

    .line 8
    check-cast p1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$ThirdPartyLoginCallback;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->username:Ljava/lang/String;

    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$ThirdPartyLoginCallback;->setEmail(Ljava/lang/String;)V

    .line 9
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->context:Landroid/content/Context;

    const-string v2, "OPTION"

    invoke-virtual {p1, v2, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 10
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 11
    const-string v2, "HibyMusic_Login_email"

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->username:Ljava/lang/String;

    invoke-interface {p1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 12
    const-string v2, "HibyMusic_Login_token"

    invoke-interface {p1, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 13
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->context:Landroid/content/Context;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->username:Ljava/lang/String;

    iget-boolean v3, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->type:Z

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    invoke-static {p1, v2, v3, v1, v4}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->getUserInfo(Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    goto :goto_2

    :cond_2
    const/4 p1, -0x5

    if-ne v1, p1, :cond_3

    .line 15
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz p1, :cond_7

    .line 16
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->badToken()V

    goto :goto_2

    .line 17
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz p1, :cond_4

    .line 18
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V

    .line 19
    :cond_4
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->type:Z

    if-eqz p1, :cond_7

    if-eqz v2, :cond_7

    .line 20
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->context:Landroid/content/Context;

    invoke-static {p1, v2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 21
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz v1, :cond_5

    const/4 v2, -0x1

    .line 22
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V

    .line 23
    :cond_5
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->type:Z

    if-eqz v1, :cond_6

    .line 24
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget v3, Lcom/auraudio/music/smartplayer/R$string;->login_errors:I

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 25
    :cond_6
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_7
    :goto_2
    return-void
.end method

.method public putExtra(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;->mExtras:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method
