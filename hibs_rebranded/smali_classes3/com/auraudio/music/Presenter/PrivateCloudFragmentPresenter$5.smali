.class Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->showOneDriveLogoutDialog(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

.field final synthetic val$loginoutDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$5;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$5;->val$loginoutDialog:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$5;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->access$200(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Lt5/P$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$5;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const v1, 0x7f1305f5

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p1, v0}, Lt5/P$a;->Q0(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$5;->val$loginoutDialog:LP6/A;

    .line 24
    .line 25
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 26
    .line 27
    .line 28
    return-void
.end method
