.class Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->checkAblumPermission(ILcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

.field final synthetic val$mExeTask:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;

.field final synthetic val$mPos:I

.field final synthetic val$price:Ljava/lang/Double;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;ILjava/lang/Double;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->val$mExeTask:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->val$mPos:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->val$price:Ljava/lang/Double;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->access$2000(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 8
    .line 9
    invoke-static {p2}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->access$2000(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;)Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const v0, 0x7f13028d

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 2

    .line 1
    :try_start_0
    check-cast p1, Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string p2, "result"

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->val$mExeTask:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ExeTask;->todo()V

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :catch_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 22
    .line 23
    iget p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->val$mPos:I

    .line 24
    .line 25
    iget-object p3, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->val$price:Ljava/lang/Double;

    .line 26
    .line 27
    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-virtual {p1, p2, v0, v1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->showPayAlbumDialog(ID)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->access$2000(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;)Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$3;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 45
    .line 46
    invoke-static {p2}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->access$2000(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;)Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    const p3, 0x7f1301cf

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    :goto_1
    return-void
.end method
