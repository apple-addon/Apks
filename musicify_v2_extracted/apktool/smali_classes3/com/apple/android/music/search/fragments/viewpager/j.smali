.class public final Lcom/apple/android/music/search/fragments/viewpager/j;
.super Landroidx/viewpager2/widget/ViewPager2$g;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/j;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/viewpager2/widget/ViewPager2$g;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(I)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    sget v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->u0:I

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/j;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 5
    .line 6
    iget v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->i0:I

    .line 7
    .line 8
    if-ne v1, p1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-boolean v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->j0:Z

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iput-boolean v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->j0:Z

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iput p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->i0:I

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->setSelectedFilterIndex(I)V

    .line 27
    .line 28
    .line 29
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    new-instance v1, Lcom/apple/android/music/search/fragments/viewpager/g;

    .line 36
    .line 37
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/search/fragments/viewpager/g;-><init>(Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    const-wide/16 v2, 0xc8

    .line 41
    .line 42
    invoke-virtual {p1, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 43
    .line 44
    .line 45
    :cond_3
    :goto_0
    return-void
.end method
