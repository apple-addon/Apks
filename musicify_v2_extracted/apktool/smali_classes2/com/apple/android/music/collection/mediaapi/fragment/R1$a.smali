.class public final Lcom/apple/android/music/collection/mediaapi/fragment/R1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/R1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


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
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1$a;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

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
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1$a;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->A1()Lq8/R1;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_4

    .line 13
    .line 14
    iget-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y:Z

    .line 15
    .line 16
    const/4 p3, 0x0

    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 20
    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    iget-object p2, p2, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/view/View;->getPaddingTop()I

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-string p0, "mBinding"

    .line 30
    .line 31
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p3

    .line 35
    :cond_1
    iget-object p2, p1, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 36
    .line 37
    const p4, 0x7f0a0884

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, p4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    instance-of p4, p2, Ljava/lang/Integer;

    .line 45
    .line 46
    if-eqz p4, :cond_2

    .line 47
    .line 48
    move-object p3, p2

    .line 49
    check-cast p3, Ljava/lang/Integer;

    .line 50
    .line 51
    :cond_2
    if-eqz p3, :cond_3

    .line 52
    .line 53
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    const/4 p3, 0x1

    .line 58
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->u1(IZ)Landroid/animation/ObjectAnimator;

    .line 59
    .line 60
    .line 61
    :cond_3
    :goto_0
    iget-object p2, p1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 62
    .line 63
    invoke-virtual {p2}, Landroid/view/View;->performClick()Z

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistSearchTerm()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistSearchTerm()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    const/4 p2, 0x0

    .line 82
    iget-object p1, p1, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 83
    .line 84
    invoke-virtual {p1, p0, p2}, Landroidx/appcompat/widget/SearchView;->s(Ljava/lang/CharSequence;Z)V

    .line 85
    .line 86
    .line 87
    :cond_4
    return-void
.end method
