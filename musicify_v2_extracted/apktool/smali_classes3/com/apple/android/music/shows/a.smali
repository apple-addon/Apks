.class public final Lcom/apple/android/music/shows/a;
.super Lq8/W2;
.source "MusicApp"


# instance fields
.field public final synthetic b:Lcom/apple/android/music/shows/ShowsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/shows/ShowsFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/shows/a;->b:Lcom/apple/android/music/shows/ShowsFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Lq8/W2;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a030c

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    instance-of p0, p3, Lcom/apple/android/music/model/TvEpisode;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const/16 p0, 0x8

    .line 15
    .line 16
    invoke-virtual {p2, p0}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    invoke-virtual {p2, p0}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-super {p0, p1, p2, p3}, Lq8/W2;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final r(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a0643

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    instance-of v0, p2, Lcom/apple/android/music/model/Movie;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    instance-of p2, p2, Lcom/apple/android/music/model/TvEpisode;

    .line 15
    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    instance-of p2, p2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 23
    .line 24
    if-eqz p2, :cond_1

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/shows/a;->b:Lcom/apple/android/music/shows/ShowsFragment;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-static {p2}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    check-cast p2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    iput p0, p2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 55
    .line 56
    .line 57
    :cond_1
    return-void
.end method

.method public final u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/shows/a;->b:Lcom/apple/android/music/shows/ShowsFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Lcom/apple/android/music/shows/ShowsFragment;->d:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/shows/ShowsViewModel;->hasSeasons()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    invoke-super/range {p0 .. p5}, Lq8/W2;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const v2, 0x7f0a0ae8

    .line 30
    .line 31
    .line 32
    if-eq v1, v2, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const v2, 0x7f0a0a3c

    .line 39
    .line 40
    .line 41
    if-ne v1, v2, :cond_2

    .line 42
    .line 43
    :cond_1
    iget-object v0, v0, Lcom/apple/android/music/shows/ShowsFragment;->d:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/shows/ShowsViewModel;->hasSeasons()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    invoke-super/range {p0 .. p5}, Lq8/W2;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    const v1, 0x7f0a064e

    .line 59
    .line 60
    .line 61
    if-ne v0, v1, :cond_3

    .line 62
    .line 63
    invoke-super/range {p0 .. p5}, Lq8/W2;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 64
    .line 65
    .line 66
    :cond_3
    return-void
.end method
