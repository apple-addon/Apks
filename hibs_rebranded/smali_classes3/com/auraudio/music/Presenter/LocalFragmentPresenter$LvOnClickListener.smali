.class Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/LocalFragmentPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "LvOnClickListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

.field private whichView:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;->whichView:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;->whichView:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$800(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lt5/C$a;->L(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$900(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 27
    .line 28
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    :cond_0
    if-eqz v0, :cond_1

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    :try_start_0
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 55
    .line 56
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$500(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    :goto_0
    return-void
.end method
