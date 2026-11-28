.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->initListener(Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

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
    if-nez p2, :cond_2

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 13
    .line 14
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 21
    .line 22
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 31
    .line 32
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-ge p2, v1, :cond_1

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 51
    .line 52
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    sub-int/2addr v1, v2

    .line 57
    if-ge p2, v1, :cond_0

    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    mul-int/lit8 v1, v1, 0x2

    .line 68
    .line 69
    div-int/lit8 v1, v1, 0x3

    .line 70
    .line 71
    if-lt p2, v1, :cond_1

    .line 72
    .line 73
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 74
    .line 75
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    add-int/lit8 v1, v1, 0x1

    .line 84
    .line 85
    invoke-static {p2, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;I)I

    .line 86
    .line 87
    .line 88
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 89
    .line 90
    invoke-static {p2, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->G3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;Z)V

    .line 91
    .line 92
    .line 93
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 94
    .line 95
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Z

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    if-eqz p2, :cond_2

    .line 100
    .line 101
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    add-int/lit8 p1, p1, -0x2

    .line 110
    .line 111
    if-lt p2, p1, :cond_2

    .line 112
    .line 113
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 114
    .line 115
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Landroid/widget/ProgressBar;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 120
    .line 121
    .line 122
    :cond_2
    return-void
.end method
