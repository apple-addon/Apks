.class Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->toDLNA(LH4/t;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

.field final synthetic val$isStarted:[Z

.field final synthetic val$pcDevice:LH4/t;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;[ZLH4/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;->val$isStarted:[Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;->val$pcDevice:LH4/t;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onDismissProgress(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    instance-of p1, p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public onResponse(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    instance-of p1, p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;->val$isStarted:[Z

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    aget-boolean v1, p1, v0

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;->val$pcDevice:LH4/t;

    .line 33
    .line 34
    invoke-static {v1, v2}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LH4/t;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    aput-boolean v1, p1, v0

    .line 39
    .line 40
    return-void
.end method
