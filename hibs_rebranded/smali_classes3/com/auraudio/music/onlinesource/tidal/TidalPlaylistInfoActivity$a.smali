.class public Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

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
    .locals 1

    .line 1
    if-nez p2, :cond_3

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    add-int/lit8 p1, p1, -0x3

    .line 12
    .line 13
    if-lt p2, p1, :cond_2

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->v3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_2

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lp6/d;->l()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 34
    .line 35
    iget-object p2, p2, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->L:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-le p1, p2, :cond_2

    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Lp6/d;->o()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string p2, "ALBUMS"

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    const/4 p2, 0x1

    .line 60
    if-eqz p1, :cond_0

    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 63
    .line 64
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->H3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Lp6/d;->o()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const-string v0, "albums"

    .line 79
    .line 80
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_1

    .line 85
    .line 86
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 87
    .line 88
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->H3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 93
    .line 94
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->J3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V

    .line 95
    .line 96
    .line 97
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->v3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_3

    .line 104
    .line 105
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 106
    .line 107
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->K3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 108
    .line 109
    .line 110
    :cond_3
    return-void
.end method
