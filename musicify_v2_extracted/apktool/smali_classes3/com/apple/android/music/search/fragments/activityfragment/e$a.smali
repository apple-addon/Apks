.class public final Lcom/apple/android/music/search/fragments/activityfragment/e$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search/fragments/activityfragment/e;->c(Landroidx/recyclerview/widget/RecyclerView;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

.field public final synthetic c:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/e$a;->a:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/search/fragments/activityfragment/e$a;->b:Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/search/fragments/activityfragment/e$a;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/e$a;->a:Landroid/view/View;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    sget-object p3, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 11
    .line 12
    iget-object p3, p0, Lcom/apple/android/music/search/fragments/activityfragment/e$a;->b:Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 13
    .line 14
    invoke-virtual {p3}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object p4

    .line 18
    invoke-virtual {p4}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    .line 21
    move-result-object p4

    .line 22
    invoke-virtual {p4}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p4

    .line 26
    check-cast p4, Ljava/lang/Integer;

    .line 27
    .line 28
    if-eqz p4, :cond_0

    .line 29
    .line 30
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result p4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p4, 0x0

    .line 36
    :goto_0
    sub-int/2addr p2, p4

    .line 37
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/activityfragment/e$a;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollOffset()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    invoke-static {p0, p2}, Ljava/lang/Math;->min(II)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    int-to-float p0, p0

    .line 48
    neg-float p0, p0

    .line 49
    invoke-virtual {p1, p0}, Landroid/view/View;->setTranslationY(F)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p3, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 53
    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    iget-object p1, p1, Lq8/B4;->a0:Leightbitlab/com/blurview/BlurView;

    .line 57
    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    invoke-virtual {p1, p0}, Landroid/view/View;->setTranslationY(F)V

    .line 61
    .line 62
    .line 63
    :cond_1
    return-void
.end method
