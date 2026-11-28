.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->initListener(Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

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
    .locals 4

    .line 1
    if-nez p2, :cond_4

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, 0x1

    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 13
    .line 14
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 21
    .line 22
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-nez p2, :cond_1

    .line 31
    .line 32
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 33
    .line 34
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Z)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 39
    .line 40
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    const/4 v1, 0x0

    .line 45
    if-nez p2, :cond_3

    .line 46
    .line 47
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 48
    .line 49
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 58
    .line 59
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-ge p2, v2, :cond_3

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 78
    .line 79
    invoke-static {v3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->M3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    sub-int/2addr v2, v3

    .line 84
    if-ge p2, v2, :cond_2

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    mul-int/lit8 v2, v2, 0x2

    .line 95
    .line 96
    div-int/lit8 v2, v2, 0x3

    .line 97
    .line 98
    if-lt p2, v2, :cond_3

    .line 99
    .line 100
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 101
    .line 102
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    add-int/2addr v2, v0

    .line 111
    invoke-static {p2, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->N3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;I)I

    .line 112
    .line 113
    .line 114
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 115
    .line 116
    invoke-static {p2, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Z)V

    .line 117
    .line 118
    .line 119
    :cond_3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 120
    .line 121
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Z

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    if-eqz p2, :cond_4

    .line 126
    .line 127
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 128
    .line 129
    .line 130
    move-result p2

    .line 131
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    add-int/lit8 p1, p1, -0x2

    .line 136
    .line 137
    if-lt p2, p1, :cond_4

    .line 138
    .line 139
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 140
    .line 141
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Landroid/widget/ProgressBar;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 146
    .line 147
    .line 148
    :cond_4
    return-void
.end method
