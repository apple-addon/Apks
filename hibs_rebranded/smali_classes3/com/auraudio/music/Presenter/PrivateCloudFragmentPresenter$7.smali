.class Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->checkDropBoxLoginOut(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$loginoutDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;Landroid/content/Context;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$7;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$7;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$7;->val$loginoutDialog:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$7;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->access$300(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logout()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$7;->val$context:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f130382

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$7;->val$loginoutDialog:LP6/A;

    .line 27
    .line 28
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 29
    .line 30
    .line 31
    return-void
.end method
