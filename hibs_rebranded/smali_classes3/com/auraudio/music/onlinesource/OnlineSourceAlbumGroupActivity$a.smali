.class public Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->initListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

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
    if-nez p2, :cond_0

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
    const/4 v0, 0x1

    .line 12
    sub-int/2addr p1, v0

    .line 13
    if-ne p2, p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->v3(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->x3(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;)Lp6/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lp6/a;->f()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 34
    .line 35
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->x3(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;)Lp6/a;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p2}, Lp6/a;->d()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-le p1, p2, :cond_0

    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 50
    .line 51
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->y3(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;)Landroid/widget/ProgressBar;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const/4 p2, 0x0

    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->z3(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 65
    .line 66
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->w3(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;Z)Z

    .line 67
    .line 68
    .line 69
    :cond_0
    return-void
.end method
