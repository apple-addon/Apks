.class public LP6/j2$a;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/j2;->v(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/j2;


# direct methods
.method public constructor <init>(LP6/j2;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/j2$a;->a:LP6/j2;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(LP6/j2$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/j2$a;->b()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic b()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/j2$a;->a:LP6/j2;

    .line 2
    .line 3
    invoke-static {v0}, LP6/j2;->j(LP6/j2;)LP6/l2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LP6/l2;->m()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LP6/j2$a;->a:LP6/j2;

    .line 2
    .line 3
    iget-object v1, v0, LP6/j2;->d:Landroid/view/View;

    .line 4
    .line 5
    const v2, 0x7f0a01cf

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v0, v1, p1}, LP6/j2;->f(LP6/j2;Landroid/view/View;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LP6/j2$a;->a:LP6/j2;

    .line 16
    .line 17
    invoke-static {p1}, LP6/j2;->g(LP6/j2;)Lcom/auraudio/music/ui/adapters3/s;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters3/s;->notifyDataSetChanged()V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, LP6/j2$a;->a:LP6/j2;

    .line 25
    .line 26
    invoke-virtual {p1}, LP6/j2;->E()V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, LP6/j2$a;->a:LP6/j2;

    .line 30
    .line 31
    invoke-static {p1}, LP6/j2;->h(LP6/j2;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    iget-object p1, p0, LP6/j2$a;->a:LP6/j2;

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    invoke-static {p1, v0}, LP6/j2;->i(LP6/j2;Z)Z

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, LP6/j2$a;->a:LP6/j2;

    .line 44
    .line 45
    invoke-static {p1}, LP6/j2;->j(LP6/j2;)LP6/l2;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, LP6/l2;->m()V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, LP6/j2$a;->a:LP6/j2;

    .line 53
    .line 54
    invoke-static {p1}, LP6/j2;->k(LP6/j2;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-eqz p1, :cond_0

    .line 59
    .line 60
    iget-object p1, p0, LP6/j2$a;->a:LP6/j2;

    .line 61
    .line 62
    invoke-static {p1}, LP6/j2;->k(LP6/j2;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    new-instance v0, LP6/i2;

    .line 67
    .line 68
    invoke-direct {v0, p0}, LP6/i2;-><init>(LP6/j2$a;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 72
    .line 73
    .line 74
    :cond_0
    return-void
.end method
