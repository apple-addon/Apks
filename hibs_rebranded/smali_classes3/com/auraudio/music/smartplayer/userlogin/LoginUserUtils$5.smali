.class Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->updateUserBaseInfo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;->onResponse(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onResponse(Lorg/json/JSONObject;)V
    .locals 4

    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "resultCode"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p1

    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;->val$context:Landroid/content/Context;

    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->errorInfo(ILandroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    if-nez p1, :cond_1

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz p1, :cond_0

    .line 5
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlsuccess()V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_2

    .line 6
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;->val$context:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget v3, Lcom/auraudio/music/smartplayer/R$string;->modification_success:I

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {p1, v2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_1

    :cond_1
    const/4 v2, -0x5

    if-ne p1, v2, :cond_2

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz p1, :cond_3

    .line 8
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->badToken()V

    goto :goto_1

    .line 9
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    if-eqz v2, :cond_3

    .line 10
    invoke-interface {v2, p1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V

    :cond_3
    :goto_1
    if-eqz v1, :cond_4

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;->val$context:Landroid/content/Context;

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    .line 12
    :goto_2
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;->val$context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget v3, Lcom/auraudio/music/smartplayer/R$string;->maintain:I

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 13
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_4
    :goto_3
    return-void
.end method
