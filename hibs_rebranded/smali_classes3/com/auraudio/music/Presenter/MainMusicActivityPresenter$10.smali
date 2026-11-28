.class Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->showOnlineMusicChange(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

.field final synthetic val$needRefresh:Z


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$10;->val$needRefresh:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 3

    .line 1
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$10;->val$needRefresh:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    const-string v1, "show_music_change"

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {p1, v1, v2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
