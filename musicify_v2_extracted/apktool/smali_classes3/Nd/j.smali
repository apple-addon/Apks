.class public final synthetic LNd/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPd/b$a;
.implements Lcom/airbnb/epoxy/e0;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LNd/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LNd/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public d()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LNd/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LNd/l;

    .line 4
    .line 5
    iget-object v0, v0, LNd/l;->c:LOd/d;

    .line 6
    .line 7
    iget-object p0, p0, LNd/j;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Ljava/lang/Iterable;

    .line 10
    .line 11
    invoke-interface {v0, p0}, LOd/d;->E(Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 6

    .line 1
    move-object v2, p1

    .line 2
    check-cast v2, Lcom/apple/android/music/n;

    .line 3
    .line 4
    move-object v3, p2

    .line 5
    check-cast v3, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object p1, p0, LNd/j;->a:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    check-cast v1, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 11
    .line 12
    iget-object p0, p0, LNd/j;->b:Ljava/lang/Object;

    .line 13
    .line 14
    move-object v0, p0

    .line 15
    check-cast v0, LQ7/e;

    .line 16
    .line 17
    move-object v4, p3

    .line 18
    move v5, p4

    .line 19
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->n(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/n;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/o0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object v0, p0, LNd/j;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;

    .line 8
    .line 9
    iget-object p0, p0, LNd/j;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/o0;

    .line 12
    .line 13
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->b(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Lcom/apple/android/music/o0;Lcom/apple/android/music/o0;Lcom/airbnb/epoxy/l$a;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
