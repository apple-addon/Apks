.class Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->onClickHiByLinkSwitch(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;

.field final synthetic val$isChecked:Z


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$1;->this$0:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$1;->val$isChecked:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailed()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$1;->this$0:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$1;->val$isChecked:Z

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->access$000(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$1;->this$0:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$1;->val$isChecked:Z

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->access$000(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
