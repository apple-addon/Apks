.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addAudioHiFiMethod(Landroid/content/Context;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lorg/json/JSONArray;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$id:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$7;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$7;->val$id:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$7;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    const-string v0, "\u83b7\u53d6\u6b4c\u5355\u5217\u8868\u5931\u8d25"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->dismissLoadDialog()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONArray;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$7;->onSuccess(Lorg/json/JSONArray;)V

    return-void
.end method

.method public onSuccess(Lorg/json/JSONArray;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$7;->val$context:Landroid/content/Context;

    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$7;->val$id:Ljava/lang/String;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->access$100(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONArray;)V

    .line 3
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->dismissLoadDialog()V

    return-void
.end method
