.class public final synthetic LJ4/x2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/G2$e;
.implements LJ4/i4$f;
.implements Lcom/airbnb/epoxy/e0;
.implements LDh/e;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/x2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LJ4/x2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Ljava/util/Map;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    :goto_0
    iget-object v1, p0, LJ4/x2;->a:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v1, LZ6/c;

    .line 7
    .line 8
    invoke-virtual {v1}, LZ6/c;->getItemCount()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-ge v0, v2, :cond_1

    .line 13
    .line 14
    invoke-virtual {v1, v0}, LZ6/c;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {p1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 37
    .line 38
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-interface {v1, v3}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-interface {v1, v2}, Lcom/apple/android/music/model/CollectionItemView;->setTitle(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, LJ4/x2;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v1, LZ6/d;

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 57
    .line 58
    .line 59
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    return-void
.end method

.method public c(LJ4/q2$d;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/x2;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz3/F$a;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/x2;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, LJ4/s4;

    .line 8
    .line 9
    invoke-interface {p1, p2, p0, v0}, LJ4/q2$d;->d(ILJ4/s4;Lz3/F$a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p1}, LJ4/G2;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/16 p0, -0x64

    .line 8
    .line 9
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object v0, p0, LJ4/x2;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, LJ4/i4$f;

    .line 17
    .line 18
    invoke-interface {v0, p1, p2, p3}, LJ4/i4$f;->g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    check-cast p3, LZf/q;

    .line 23
    .line 24
    new-instance v0, LJ4/a4;

    .line 25
    .line 26
    iget-object p0, p0, LJ4/x2;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, LJ4/i4$d;

    .line 29
    .line 30
    invoke-direct {v0, p1, p2, p0}, LJ4/a4;-><init>(LJ4/G2;LJ4/q2$e;LJ4/i4$d;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p3, v0}, LC3/d0;->d0(LZf/q;LZf/g;)LZf/v;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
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
    iget-object p1, p0, LJ4/x2;->a:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, LQ7/e;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/x2;->b:Ljava/lang/Object;

    .line 13
    .line 14
    move-object v1, p0

    .line 15
    check-cast v1, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 16
    .line 17
    move-object v4, p3

    .line 18
    move v5, p4

    .line 19
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->t(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/n;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
