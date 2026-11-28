.class Lcom/auraudio/music/Presenter/AudioFragmentPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->onClickPlaylistAddButton()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callback(ZLcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    const p2, 0x7f1301c9

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method
