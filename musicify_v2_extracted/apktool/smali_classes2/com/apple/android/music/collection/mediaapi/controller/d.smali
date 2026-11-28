.class public final Lcom/apple/android/music/collection/mediaapi/controller/d;
.super Landroidx/viewpager2/widget/ViewPager2$g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/controller/d$a;
    }
.end annotation


# instance fields
.field public final synthetic a:Ln7/a$d;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;


# direct methods
.method public constructor <init>(Ln7/a$d;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/d;->a:Ln7/a$d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/d;->b:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/viewpager2/widget/ViewPager2$g;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(I)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/controller/d$a;->a:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/d;->a:Ln7/a$d;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    aget v0, v0, v2

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eq v0, v2, :cond_1

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq v0, v2, :cond_1

    .line 16
    .line 17
    const/4 v2, 0x3

    .line 18
    if-eq v0, v2, :cond_1

    .line 19
    .line 20
    const/4 v2, 0x4

    .line 21
    if-ne v0, v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p0, Lai/n;

    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    :goto_0
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/d;->b:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 37
    .line 38
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getCoversList()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const/4 v1, 0x0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-static {p1, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Ln7/a$a;

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    iget v0, v0, Ln7/a$a;->b:I

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    move v0, v1

    .line 61
    :goto_1
    invoke-static {p0, v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$setCurrentGeneratedArt$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;I)V

    .line 62
    .line 63
    .line 64
    if-nez p1, :cond_4

    .line 65
    .line 66
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCoverViewPager$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroidx/viewpager2/widget/ViewPager2;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    goto :goto_2

    .line 77
    :cond_3
    const/4 v0, 0x0

    .line 78
    :goto_2
    const-string v1, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView"

    .line 79
    .line 80
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 84
    .line 85
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$isPlaylistCollaborator$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_4

    .line 96
    .line 97
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/Q;

    .line 98
    .line 99
    const/4 v1, 0x5

    .line 100
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/Q;-><init>(Ljava/lang/Object;I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 104
    .line 105
    .line 106
    :cond_4
    return-void
.end method
