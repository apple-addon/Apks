.class public LM6/s1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/view/HeadViewLayout$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/s1;->updateMenuView(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/s1;


# direct methods
.method public constructor <init>(LM6/s1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/s1$a;->a:LM6/s1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/s1$a;->a:LM6/s1;

    .line 2
    .line 3
    invoke-static {v0}, LM6/s1;->x1(LM6/s1;)Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ne v0, p1, :cond_1

    .line 12
    .line 13
    :try_start_0
    iget-object v0, p0, LM6/s1$a;->a:LM6/s1;

    .line 14
    .line 15
    iget-object v0, v0, LM6/s1;->i:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    instance-of v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->s2()V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    instance-of v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->l2()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_1
    iget-object v0, p0, LM6/s1$a;->a:LM6/s1;

    .line 51
    .line 52
    invoke-static {v0}, LM6/s1;->x1(LM6/s1;)Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-nez p1, :cond_2

    .line 64
    .line 65
    const-string p1, "streaming"

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    const-string p1, "download"

    .line 69
    .line 70
    :goto_2
    const/4 v1, 0x2

    .line 71
    const/4 v2, 0x1

    .line 72
    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 73
    .line 74
    .line 75
    return-void
.end method
