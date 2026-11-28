.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkSearchAudioPermission(Landroid/content/Context;Lorg/json/JSONObject;ILcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$exeTask2:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;->val$exeTask2:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const v0, 0x7f13035f

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const p3, 0x7f13035f

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    check-cast p1, Lorg/json/JSONObject;

    .line 21
    .line 22
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 23
    .line 24
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;->val$context:Landroid/content/Context;

    .line 25
    .line 26
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20$1;

    .line 27
    .line 28
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20$1;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;Lorg/json/JSONObject;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p2, p3, p1, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->access$500(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;->val$exeTask2:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;

    .line 38
    .line 39
    if-eqz p2, :cond_1

    .line 40
    .line 41
    invoke-virtual {p2, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;->todo(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method
