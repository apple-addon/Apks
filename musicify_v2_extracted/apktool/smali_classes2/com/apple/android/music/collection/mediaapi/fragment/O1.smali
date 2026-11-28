.class public final Lcom/apple/android/music/collection/mediaapi/fragment/O1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/O1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 5
    .line 6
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/O1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 5
    .line 6
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 7
    .line 8
    const-string p3, "mBinding"

    .line 9
    .line 10
    const/4 p4, 0x0

    .line 11
    if-eqz p2, :cond_5

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result p5

    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object p6

    .line 21
    instance-of p7, p6, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 22
    .line 23
    if-eqz p7, :cond_0

    .line 24
    .line 25
    check-cast p6, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object p6, p4

    .line 29
    :goto_0
    const/4 p7, 0x0

    .line 30
    if-eqz p6, :cond_1

    .line 31
    .line 32
    iget p6, p6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move p6, p7

    .line 36
    :goto_1
    add-int/2addr p5, p6

    .line 37
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    instance-of p6, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 42
    .line 43
    if-eqz p6, :cond_2

    .line 44
    .line 45
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    move-object p1, p4

    .line 49
    :goto_2
    if-eqz p1, :cond_3

    .line 50
    .line 51
    iget p7, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 52
    .line 53
    :cond_3
    add-int/2addr p5, p7

    .line 54
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    iget-object p2, p2, Lq8/tb;->a0:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroid/view/View;->setMinimumHeight(I)V

    .line 65
    .line 66
    .line 67
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 68
    .line 69
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 70
    .line 71
    if-eqz p0, :cond_4

    .line 72
    .line 73
    iget-object p0, p0, Lq8/tb;->a0:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 74
    .line 75
    invoke-virtual {p0}, Landroid/view/View;->getMinimumHeight()I

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_4
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p4

    .line 83
    :cond_5
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p4
.end method
