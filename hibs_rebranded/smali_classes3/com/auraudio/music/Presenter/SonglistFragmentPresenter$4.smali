.class Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->ShowM3uPlaylistDialog(Lcom/auraudio/music/ui/fragment/Z0;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

.field final synthetic val$commanDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$4;->val$commanDialog:LP6/A;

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
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$4;->val$commanDialog:LP6/A;

    .line 10
    .line 11
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 30
    .line 31
    iget-object v1, v1, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const v2, 0x7f1305e8

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v1, "!"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    return-void
.end method
