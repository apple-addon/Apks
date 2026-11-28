.class Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioItemUtil$DeleteCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3$1;->this$1:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OnResponse(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3$1;->this$1:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;->updateDatas()V

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    new-instance p1, Landroid/content/Intent;

    .line 11
    .line 12
    const-string v0, "InitView_AudioFragment"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3$1;->this$1:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
