.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$c;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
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
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$c;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;

    .line 4
    .line 5
    const-class p4, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresActivity;

    .line 6
    .line 7
    invoke-direct {p1, p2, p4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iget-object p4, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$c;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;

    .line 15
    .line 16
    invoke-static {p4}, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;->v3(Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;)Lcom/auraudio/music/online/qobuz/QobuzGenreListBean;

    .line 17
    .line 18
    .line 19
    move-result-object p4

    .line 20
    invoke-virtual {p4}, Lcom/auraudio/music/online/qobuz/QobuzGenreListBean;->getGenres()Lcom/auraudio/music/online/qobuz/QobuzGenreListBean$GenresBean;

    .line 21
    .line 22
    .line 23
    move-result-object p4

    .line 24
    invoke-virtual {p4}, Lcom/auraudio/music/online/qobuz/QobuzGenreListBean$GenresBean;->getItems()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p4

    .line 28
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    invoke-virtual {p2, p3}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$c;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;

    .line 36
    .line 37
    invoke-virtual {p2, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
