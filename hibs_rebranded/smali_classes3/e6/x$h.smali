.class public Le6/x$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/x;->v(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;

.field public final synthetic d:LP6/A;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Le6/x$h;->a:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Le6/x$h;->b:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

    .line 4
    .line 5
    iput-object p3, p0, Le6/x$h;->c:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;

    .line 6
    .line 7
    iput-object p4, p0, Le6/x$h;->d:LP6/A;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Le6/x$h;->a:Landroid/content/Context;

    .line 4
    .line 5
    iget-object p2, p0, Le6/x$h;->b:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

    .line 6
    .line 7
    invoke-static {p1, p2}, Le6/x;->S(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Le6/x$h;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {p1}, Le6/x;->a0(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Le6/x$h;->c:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;->getSize()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    sub-int/2addr p2, p3

    .line 23
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-object p3, p0, Le6/x$h;->b:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

    .line 36
    .line 37
    new-instance p4, Le6/x$h$a;

    .line 38
    .line 39
    invoke-direct {p4, p0}, Le6/x$h$a;-><init>(Le6/x$h;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, p1, p3, p4}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->addItemsToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Lc6/a;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    iget-object p1, p0, Le6/x$h;->d:LP6/A;

    .line 46
    .line 47
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 48
    .line 49
    .line 50
    return-void
.end method
