.class Lcom/auraudio/music/Presenter/AudioFragmentPresenter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->onClickOutputAudioInfoLayout()V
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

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
    .locals 1

    .line 1
    new-instance p1, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;

    .line 2
    .line 3
    invoke-direct {p1}, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-virtual {p1, v0, p2}, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->showSongInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
