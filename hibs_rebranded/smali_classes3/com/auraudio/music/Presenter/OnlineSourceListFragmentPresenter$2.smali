.class Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->initViewPagerListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field private isTouch:Z

.field final synthetic this$0:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$2;->isTouch:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$2;->isTouch:Z

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    if-nez p1, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$2;->isTouch:Z

    .line 11
    .line 12
    :cond_1
    :goto_0
    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 0

    return-void
.end method

.method public onPageSelected(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;I)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$2;->isTouch:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSonyHires()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    const-string p1, "streaming"

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const-string p1, "download"

    .line 38
    .line 39
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const/4 v1, 0x2

    .line 44
    invoke-virtual {v0, p1, v1, v1}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method
