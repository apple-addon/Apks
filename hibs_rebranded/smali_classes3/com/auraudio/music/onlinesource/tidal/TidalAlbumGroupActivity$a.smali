.class public Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->initListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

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
    .locals 2

    .line 1
    if-nez p2, :cond_2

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
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0xa

    .line 12
    .line 13
    if-eq p2, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    mul-int/lit8 v0, v0, 0x2

    .line 24
    .line 25
    div-int/lit8 v0, v0, 0x3

    .line 26
    .line 27
    if-le p2, v0, :cond_2

    .line 28
    .line 29
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 30
    .line 31
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->v3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    const/4 v0, 0x1

    .line 36
    if-nez p2, :cond_1

    .line 37
    .line 38
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 39
    .line 40
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)Lp6/a;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p2}, Lp6/a;->f()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 49
    .line 50
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)Lp6/a;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1}, Lp6/a;->d()Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-le p2, v1, :cond_1

    .line 63
    .line 64
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 65
    .line 66
    invoke-static {p2, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->y3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;Z)V

    .line 67
    .line 68
    .line 69
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 70
    .line 71
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->v3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    if-eqz p2, :cond_2

    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    sub-int/2addr p1, v0

    .line 86
    if-lt p2, p1, :cond_2

    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 89
    .line 90
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->z3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)Landroid/widget/ProgressBar;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    const/4 p2, 0x0

    .line 95
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    :cond_2
    return-void
.end method
