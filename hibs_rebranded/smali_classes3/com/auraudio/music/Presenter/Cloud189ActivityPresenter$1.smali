.class Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/cloudpan189/util/Api$OnAccessTokenRequestListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->setView(Lt5/q$a;Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$1;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$1;->lambda$onAccessToken$0(ILjava/lang/String;)V

    return-void
.end method

.method private synthetic lambda$onAccessToken$0(ILjava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "["

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p1, "]"

    .line 21
    .line 22
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;)Lt5/q$a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->getLastAccount()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const-string v0, ""

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-interface {p1, p2, v0, v0, v1}, Lt5/q$a;->d0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public onAccessToken(ILjava/lang/String;ZLjava/lang/String;)V
    .locals 1

    .line 1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string v0, ","

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const-string v0, "###"

    .line 22
    .line 23
    invoke-static {v0, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 27
    .line 28
    invoke-static {p2}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;)Lt5/q$a;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-interface {p2}, Lt5/q$a;->k()V

    .line 33
    .line 34
    .line 35
    if-nez p3, :cond_0

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 38
    .line 39
    invoke-static {p2}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;)Lt5/q$a;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-interface {p2}, Lt5/q$a;->A()V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/cloudpan189/util/Api;->getInstance()Lcom/auraudio/cloudpan189/util/Api;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p2}, Lcom/auraudio/cloudpan189/util/Api;->clearCookies()V

    .line 51
    .line 52
    .line 53
    new-instance p2, Lcom/auraudio/music/Presenter/o1;

    .line 54
    .line 55
    invoke-direct {p2, p0, p1, p4}, Lcom/auraudio/music/Presenter/o1;-><init>(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$1;ILjava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 63
    .line 64
    invoke-static {p1}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;)Lt5/q$a;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-interface {p1}, Lt5/q$a;->B()V

    .line 69
    .line 70
    .line 71
    :goto_0
    return-void
.end method

.method public onRequestFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "err:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, "###"

    .line 23
    .line 24
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;)Lt5/q$a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1}, Lt5/q$a;->k()V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/cloudpan189/util/Api;->getInstance()Lcom/auraudio/cloudpan189/util/Api;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Lcom/auraudio/cloudpan189/util/Api;->clearCookies()V

    .line 48
    .line 49
    .line 50
    return-void
.end method
