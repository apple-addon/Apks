.class Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LocalAudioViewpagerListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/LocalFragmentPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "LocalAudioViewpagerListener"
.end annotation


# instance fields
.field private position:I

.field final synthetic this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LocalAudioViewpagerListener;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LocalAudioViewpagerListener;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LocalAudioViewpagerListener;->position:I

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$500(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 0

    return-void
.end method

.method public onPageSelected(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LocalAudioViewpagerListener;->position:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LocalAudioViewpagerListener;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lt5/C$a;->updateSelectPosition(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LocalAudioViewpagerListener;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$400(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
