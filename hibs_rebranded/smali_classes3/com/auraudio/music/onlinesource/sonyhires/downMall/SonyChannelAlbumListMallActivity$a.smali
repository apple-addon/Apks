.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->initListener(Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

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
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Z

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
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 13
    .line 14
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 21
    .line 22
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 31
    .line 32
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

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
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 51
    .line 52
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->G3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    mul-int/lit8 v2, v2, 0x2

    .line 57
    .line 58
    sub-int/2addr v1, v2

    .line 59
    if-ge p2, v1, :cond_0

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    mul-int/lit8 v1, v1, 0x2

    .line 70
    .line 71
    div-int/lit8 v1, v1, 0x3

    .line 72
    .line 73
    if-lt p2, v1, :cond_1

    .line 74
    .line 75
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 76
    .line 77
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    add-int/lit8 v1, v1, 0x1

    .line 86
    .line 87
    invoke-static {p2, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;I)I

    .line 88
    .line 89
    .line 90
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 91
    .line 92
    invoke-static {p2, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;Z)V

    .line 93
    .line 94
    .line 95
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 96
    .line 97
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Z

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    if-eqz p2, :cond_2

    .line 102
    .line 103
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    add-int/lit8 p1, p1, -0x2

    .line 112
    .line 113
    if-lt p2, p1, :cond_2

    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 116
    .line 117
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)Landroid/widget/ProgressBar;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 122
    .line 123
    .line 124
    :cond_2
    return-void
.end method
