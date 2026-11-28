.class Lcom/auraudio/music/Presenter/StyleFragmentPresenter$3$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StyleFragmentPresenter$3;->onScanStart()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/StyleFragmentPresenter$3;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StyleFragmentPresenter$3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter$3$1;->this$1:Lcom/auraudio/music/Presenter/StyleFragmentPresenter$3;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter$3$1;->this$1:Lcom/auraudio/music/Presenter/StyleFragmentPresenter$3;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/StyleFragmentPresenter;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mView:Lt5/n0$a;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Lt5/n0$a;->u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
