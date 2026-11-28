.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkSongPermission(Landroid/content/Context;Lorg/json/JSONObject;ILcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

.field final synthetic val$albumJsonObject:Lorg/json/JSONObject;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$mExeTask:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;

.field final synthetic val$mPos:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;Lorg/json/JSONObject;ILandroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->val$mExeTask:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->val$albumJsonObject:Lorg/json/JSONObject;

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->val$mPos:I

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->val$context:Landroid/content/Context;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    const p2, 0x7f13028d

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 1

    .line 1
    new-instance p3, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "success: "

    .line 7
    .line 8
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v0, "--"

    .line 15
    .line 16
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    const-string p3, "downloadCustomImpl"

    .line 27
    .line 28
    invoke-static {p3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    :try_start_0
    check-cast p1, Lorg/json/JSONObject;

    .line 32
    .line 33
    const-string p2, "result"

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->val$mExeTask:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;->todo()V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catch_0
    move-exception p1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 52
    .line 53
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->val$albumJsonObject:Lorg/json/JSONObject;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsAlbumJsonObject(Lorg/json/JSONObject;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_1

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 62
    .line 63
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->val$albumJsonObject:Lorg/json/JSONObject;

    .line 64
    .line 65
    iget p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->val$mPos:I

    .line 66
    .line 67
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getMusicJsonObjectByResultJsonObject(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 74
    .line 75
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->val$context:Landroid/content/Context;

    .line 76
    .line 77
    invoke-virtual {p2, p3, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showPaySongDialog(Landroid/content/Context;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;->val$context:Landroid/content/Context;

    .line 85
    .line 86
    const p2, 0x7f1301cf

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    :goto_1
    return-void
.end method
