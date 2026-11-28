.class Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->initContentUI(Landroid/content/Context;LP6/A;Landroid/widget/EditText;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$dialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Landroid/content/Context;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$4;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$4;->val$dialog:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$4;->val$dialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$4;->onSuccess(Ljava/lang/String;)V

    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 1

    .line 2
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 3
    const-string p1, "resultCode"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    const-string p1, "resultmsg"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$4;->val$context:Landroid/content/Context;

    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$300(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Z)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 7
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$4;->val$dialog:LP6/A;

    invoke-virtual {p1}, LP6/A;->dismiss()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 8
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_2
    return-void
.end method
