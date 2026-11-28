.class public Lcom/auraudio/music/ui/fragment/E0$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$i;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScroll(Landroid/widget/AbsListView;III)V
    .locals 0

    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/Config;->isSlidingWindowEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0$i;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/E0;->W1(Lcom/auraudio/music/ui/fragment/E0;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    if-nez p2, :cond_4

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x1

    .line 28
    sub-int/2addr v0, v1

    .line 29
    const/4 v2, 0x0

    .line 30
    if-ne p2, v0, :cond_3

    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$i;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    instance-of p1, p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 39
    .line 40
    if-eqz p1, :cond_4

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$i;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getPageSize()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    div-int/2addr p2, p1

    .line 63
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    rem-int/2addr v0, p1

    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    const/4 v1, 0x0

    .line 76
    :goto_0
    add-int/2addr p2, v1

    .line 77
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$i;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getCurrentMaxPage()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-ge p1, p2, :cond_4

    .line 90
    .line 91
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$i;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 92
    .line 93
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->h2(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    if-nez p2, :cond_4

    .line 102
    .line 103
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-eqz p1, :cond_4

    .line 108
    .line 109
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-nez p1, :cond_4

    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$i;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 116
    .line 117
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    instance-of p1, p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 122
    .line 123
    if-eqz p1, :cond_4

    .line 124
    .line 125
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$i;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 126
    .line 127
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    check-cast p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getCurrentMinPage()I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    if-le p1, v1, :cond_4

    .line 138
    .line 139
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0$i;->a:Lcom/auraudio/music/ui/fragment/E0;

    .line 140
    .line 141
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/E0;->g2(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 142
    .line 143
    .line 144
    :cond_4
    :goto_1
    return-void
.end method
