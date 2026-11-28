.class public final synthetic LJ4/X3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/i4$f;
.implements LDh/g;
.implements Lcom/airbnb/epoxy/e0;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/X3;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LJ4/X3;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LO7/c;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/X3;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LO7/g;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v1, p1, LO7/c;->a:Ljava/util/LinkedList;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    .line 13
    .line 14
    .line 15
    iget-object v1, p1, LO7/c;->b:Ljava/util/LinkedList;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    .line 18
    .line 19
    .line 20
    iget-object v2, p1, LO7/c;->c:Ljava/util/LinkedList;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/util/LinkedList;->size()I

    .line 23
    .line 24
    .line 25
    iget-object v3, p1, LO7/c;->d:Ljava/util/LinkedList;

    .line 26
    .line 27
    invoke-virtual {v3}, Ljava/util/LinkedList;->size()I

    .line 28
    .line 29
    .line 30
    iget-object p1, p1, LO7/c;->a:Ljava/util/LinkedList;

    .line 31
    .line 32
    iget-object p0, p0, LJ4/X3;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 35
    .line 36
    invoke-interface {p0, p1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->q(Ljava/util/List;)Lzh/m;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p0, v1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->q(Ljava/util/List;)Lzh/m;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {p0, v2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->q(Ljava/util/List;)Lzh/m;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    sget-object v4, Lcom/apple/android/medialibrary/library/MediaLibrary$c;->Screenshot:Lcom/apple/android/medialibrary/library/MediaLibrary$c;

    .line 49
    .line 50
    const/4 v5, 0x1

    .line 51
    invoke-interface {p0, v3, v4, v5}, Lcom/apple/android/medialibrary/library/MediaLibrary;->w(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$c;Z)Lzh/m;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    new-instance v3, LJ4/L;

    .line 56
    .line 57
    invoke-direct {v3, v0}, LJ4/L;-><init>(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p1, v1, v2, p0, v3}, Lzh/m;->n(Lzh/m;Lzh/m;Lzh/m;Lzh/m;LDh/f;)Lzh/m;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0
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
    iget-object v0, p0, LJ4/X3;->a:Ljava/lang/Object;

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
    new-instance v0, LJ4/d4;

    .line 25
    .line 26
    iget-object p0, p0, LJ4/X3;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, LJ4/i4$c;

    .line 29
    .line 30
    invoke-direct {v0, p1, p2, p0}, LJ4/d4;-><init>(LJ4/G2;LJ4/q2$e;LJ4/i4$c;)V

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
    check-cast v2, Lcom/apple/android/music/M;

    .line 3
    .line 4
    move-object v3, p2

    .line 5
    check-cast v3, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object p1, p0, LJ4/X3;->a:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, LQ7/e;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/X3;->b:Ljava/lang/Object;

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
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->y(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/M;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, LFa/g;

    .line 2
    .line 3
    check-cast p2, LFa/c;

    .line 4
    .line 5
    iget-object v0, p0, LJ4/X3;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 8
    .line 9
    iget-object p0, p0, LJ4/X3;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->a(Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;LFa/g;LFa/c;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
