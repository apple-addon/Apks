.class public Lcom/auraudio/music/ui/fragment/E0$j;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/E0;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/E0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$j;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$t;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$t;->onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 2
    .line 3
    .line 4
    if-nez p2, :cond_4

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/Config;->isSlidingWindowEnabled()Z

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/E0$j;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 14
    .line 15
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/E0;->W1(Lcom/auraudio/music/ui/fragment/E0;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    const/4 p2, 0x1

    .line 23
    invoke-virtual {p1, p2}, Landroid/view/View;->canScrollVertically(I)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_3

    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$j;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    instance-of p1, p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 36
    .line 37
    if-eqz p1, :cond_4

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$j;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getPageSize()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    div-int/2addr v0, p1

    .line 60
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    rem-int/2addr v1, p1

    .line 69
    if-eqz v1, :cond_2

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    const/4 p2, 0x0

    .line 73
    :goto_0
    add-int/2addr v0, p2

    .line 74
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$j;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 75
    .line 76
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getCurrentMaxPage()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-ge p1, v0, :cond_4

    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$j;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 89
    .line 90
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->h2(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    const/4 v0, -0x1

    .line 95
    invoke-virtual {p1, v0}, Landroid/view/View;->canScrollVertically(I)Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-nez p1, :cond_4

    .line 100
    .line 101
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$j;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 102
    .line 103
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    instance-of p1, p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 108
    .line 109
    if-eqz p1, :cond_4

    .line 110
    .line 111
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$j;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 112
    .line 113
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getCurrentMinPage()I

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-le p1, p2, :cond_4

    .line 124
    .line 125
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$j;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 126
    .line 127
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->g2(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 128
    .line 129
    .line 130
    :cond_4
    :goto_1
    return-void
.end method
