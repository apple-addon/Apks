.class public abstract LZ7/d;
.super Landroidx/paging/e0;
.source "MusicApp"

# interfaces
.implements LZ6/f$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ7/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/e0<",
        "TT;>;",
        "LZ6/f$a;"
    }
.end annotation


# static fields
.field public static final synthetic f:I


# instance fields
.field public final c:LZ6/f;

.field public final d:I

.field public final e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LZ6/f;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/paging/e0;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7fffffff

    .line 5
    .line 6
    .line 7
    iput v0, p0, LZ7/d;->d:I

    .line 8
    .line 9
    new-instance v0, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LZ7/d;->e:Ljava/util/HashMap;

    .line 15
    .line 16
    iput-object p1, p0, LZ7/d;->c:LZ6/f;

    .line 17
    .line 18
    iput p2, p0, LZ7/d;->d:I

    .line 19
    .line 20
    invoke-interface {p1, p0}, LZ6/f;->addObserver(LZ6/f$a;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, LZ7/d;->n(LZ6/f;)V

    .line 24
    .line 25
    .line 26
    instance-of p0, p1, Lcom/apple/android/music/model/PageModule;

    .line 27
    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    check-cast p1, Lcom/apple/android/music/model/PageModule;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getTitle()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public static i(LZ7/d;LZ6/f;Ljava/util/ArrayList;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lcom/apple/android/music/common/w0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/common/w0;

    .line 9
    .line 10
    iget-object p0, p0, LZ7/d;->e:Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {p1, p2, p0}, Lcom/apple/android/music/common/w0;->m(Ljava/util/ArrayList;Ljava/util/HashMap;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/model/PageModule;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    check-cast p1, Lcom/apple/android/music/model/PageModule;

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2}, LZ7/d;->o(Lcom/apple/android/music/model/PageModule;Ljava/util/ArrayList;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    invoke-interface {p1}, LZ6/f;->getItemCount()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-ge v0, v1, :cond_4

    .line 32
    .line 33
    invoke-interface {p1, v0}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    instance-of v2, v1, Lcom/apple/android/music/model/ItemWrapper;

    .line 38
    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    check-cast v1, Lcom/apple/android/music/model/ItemWrapper;

    .line 42
    .line 43
    invoke-interface {v1}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :cond_2
    instance-of v2, v1, Lcom/apple/android/music/model/PageModule;

    .line 48
    .line 49
    if-eqz v2, :cond_3

    .line 50
    .line 51
    check-cast v1, Lcom/apple/android/music/model/PageModule;

    .line 52
    .line 53
    invoke-virtual {p0, v1, p2}, LZ7/d;->o(Lcom/apple/android/music/model/PageModule;Ljava/util/ArrayList;)V

    .line 54
    .line 55
    .line 56
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_4
    return-void
.end method

.method public static k(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/Album;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/model/Album;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/AlbumCollectionItem;->getCloudId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    instance-of v0, p0, Lcom/apple/android/music/model/Playlist;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/model/Playlist;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/model/Playlist;->getCloudId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method


# virtual methods
.method public final g(Landroidx/paging/e0$b;Landroidx/paging/e0$a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e0$b;",
            "Landroidx/paging/e0$a<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LZ7/d;->m()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p1, Landroidx/paging/e0$b;->a:I

    .line 6
    .line 7
    iget v2, p1, Landroidx/paging/e0$b;->c:I

    .line 8
    .line 9
    div-int/2addr v1, v2

    .line 10
    mul-int/2addr v1, v2

    .line 11
    iget p1, p1, Landroidx/paging/e0$b;->b:I

    .line 12
    .line 13
    sub-int v3, v0, p1

    .line 14
    .line 15
    add-int/2addr v3, v2

    .line 16
    add-int/lit8 v3, v3, -0x1

    .line 17
    .line 18
    div-int/2addr v3, v2

    .line 19
    mul-int/2addr v3, v2

    .line 20
    invoke-static {v3, v1}, Ljava/lang/Math;->min(II)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    sub-int/2addr v0, v5

    .line 30
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    add-int v0, v5, p1

    .line 35
    .line 36
    iget v1, p0, LZ7/d;->d:I

    .line 37
    .line 38
    const v3, 0x7fffffff

    .line 39
    .line 40
    .line 41
    if-eq v1, v3, :cond_0

    .line 42
    .line 43
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    add-int v0, p1, v5

    .line 48
    .line 49
    :cond_0
    move v6, v0

    .line 50
    if-gt v6, v5, :cond_1

    .line 51
    .line 52
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 53
    .line 54
    invoke-virtual {p2, v2, p0}, Landroidx/paging/e0$a;->b(ILjava/util/List;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    new-instance v7, LZ7/a;

    .line 59
    .line 60
    invoke-direct {v7, p2}, LZ7/a;-><init>(Landroidx/paging/e0$a;)V

    .line 61
    .line 62
    .line 63
    new-instance v3, LZ7/b;

    .line 64
    .line 65
    move-object v4, p0

    .line 66
    move-object v8, p2

    .line 67
    invoke-direct/range {v3 .. v8}, LZ7/b;-><init>(LZ7/d;IILZ7/a;Landroidx/paging/e0$a;)V

    .line 68
    .line 69
    .line 70
    const/4 p0, 0x0

    .line 71
    invoke-virtual {v4, v5, v6, v3, p0}, LZ7/d;->p(IILZ7/d$a;LI3/v;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final h(Landroidx/paging/e0$d;Landroidx/paging/e0$c;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e0$d;",
            "Landroidx/paging/e0$c<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget v0, p1, Landroidx/paging/e0$d;->b:I

    .line 2
    .line 3
    iget p1, p1, Landroidx/paging/e0$d;->a:I

    .line 4
    .line 5
    add-int/2addr v0, p1

    .line 6
    iget v1, p0, LZ7/d;->d:I

    .line 7
    .line 8
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    new-instance v1, LI3/u;

    .line 13
    .line 14
    invoke-direct {v1, p2}, LI3/u;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    new-instance p2, LI3/v;

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    invoke-direct {p2, p0, v2}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1, v0, v1, p2}, LZ7/d;->p(IILZ7/d$a;LI3/v;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public abstract j(Ljava/util/ArrayList;II)V
.end method

.method public abstract l(I)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation
.end method

.method public abstract m()I
.end method

.method public final n(LZ6/f;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p1}, LZ6/f;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_4

    .line 8
    .line 9
    invoke-interface {p1, v1}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    instance-of v3, v2, Lcom/apple/android/music/model/ItemWrapper;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    check-cast v2, Lcom/apple/android/music/model/ItemWrapper;

    .line 18
    .line 19
    invoke-interface {v2}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    :cond_0
    instance-of v3, v2, Lcom/apple/android/music/model/PageModule;

    .line 24
    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    iget-object v4, p0, LZ7/d;->e:Ljava/util/HashMap;

    .line 33
    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v4, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-static {v2}, LZ7/d;->k(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    if-eqz v3, :cond_3

    .line 48
    .line 49
    invoke-static {v2}, LZ7/d;->k(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v4, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_4
    :goto_2
    invoke-interface {p1}, LZ6/f;->getItemCount()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-ge v0, v1, :cond_7

    .line 64
    .line 65
    invoke-interface {p1, v0}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    instance-of v2, v1, Lcom/apple/android/music/model/ItemWrapper;

    .line 70
    .line 71
    if-eqz v2, :cond_5

    .line 72
    .line 73
    check-cast v1, Lcom/apple/android/music/model/ItemWrapper;

    .line 74
    .line 75
    invoke-interface {v1}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    :cond_5
    instance-of v2, v1, Lcom/apple/android/music/model/PageModule;

    .line 80
    .line 81
    if-eqz v2, :cond_6

    .line 82
    .line 83
    check-cast v1, Lcom/apple/android/music/model/PageModule;

    .line 84
    .line 85
    invoke-virtual {p0, v1}, LZ7/d;->n(LZ6/f;)V

    .line 86
    .line 87
    .line 88
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_7
    return-void
.end method

.method public final o(Lcom/apple/android/music/model/PageModule;Ljava/util/ArrayList;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p2}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-ge v2, v3, :cond_3

    .line 34
    .line 35
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Ljava/lang/String;

    .line 40
    .line 41
    iget-object v4, p0, LZ7/d;->e:Ljava/util/HashMap;

    .line 42
    .line 43
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 54
    .line 55
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    instance-of v4, p1, Lcom/apple/android/music/model/TopChartsPageModule;

    .line 59
    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    instance-of v4, v3, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 63
    .line 64
    if-eqz v4, :cond_1

    .line 65
    .line 66
    move-object v4, v3

    .line 67
    check-cast v4, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 68
    .line 69
    invoke-virtual {v4}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isChart()Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-nez v4, :cond_2

    .line 74
    .line 75
    :cond_1
    add-int/lit8 v4, v2, 0x1

    .line 76
    .line 77
    invoke-interface {v3, v4}, Lcom/apple/android/music/model/CollectionItemView;->setPositionInPlaylist(I)V

    .line 78
    .line 79
    .line 80
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_3
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/PageModule;->setContentItems(Ljava/util/List;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 105
    .line 106
    invoke-virtual {p0, v0, p2}, LZ7/d;->o(Lcom/apple/android/music/model/PageModule;Ljava/util/ArrayList;)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_4
    return-void
.end method

.method public final p(IILZ7/d$a;LI3/v;)V
    .locals 8

    .line 1
    new-instance v2, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v2, p1, p2}, LZ7/d;->j(Ljava/util/ArrayList;II)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LZ7/d;->c:LZ6/f;

    .line 10
    .line 11
    instance-of v1, v0, Lcom/apple/android/music/model/PageModule;

    .line 12
    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    move-object v1, v0

    .line 16
    check-cast v1, Lcom/apple/android/music/model/PageModule;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_2

    .line 34
    .line 35
    invoke-interface {v0}, LZ6/f;->getItemCount()I

    .line 36
    .line 37
    .line 38
    move-result p4

    .line 39
    invoke-static {p2, p4}, Ljava/lang/Math;->min(II)I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    new-instance p4, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    :goto_0
    if-ge p1, p2, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0, p1}, LZ7/d;->l(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    add-int/lit8 p1, p1, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-interface {p3, p4}, LZ7/d$a;->b(Ljava/util/List;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    invoke-virtual {p0, v2}, LZ7/d;->q(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-ne v1, v3, :cond_3

    .line 77
    .line 78
    invoke-virtual {p0, p1, p2, v0}, LZ7/d;->r(IILjava/util/List;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-interface {p3, p0}, LZ7/d$a;->b(Ljava/util/List;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_3
    :goto_1
    iget-object v0, p0, LZ7/d;->e:Ljava/util/HashMap;

    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_4

    .line 100
    .line 101
    sget-object p4, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 102
    .line 103
    invoke-virtual {p0, p1, p2, p4}, LZ7/d;->r(IILjava/util/List;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-interface {p3, p0}, LZ7/d$a;->b(Ljava/util/List;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_4
    invoke-static {v2}, Lkb/l;->b(Ljava/util/Collection;)LMh/a;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    new-instance v0, LZ7/c;

    .line 116
    .line 117
    move-object v1, p0

    .line 118
    move v4, p1

    .line 119
    move v5, p2

    .line 120
    move-object v3, p3

    .line 121
    move-object v6, p4

    .line 122
    invoke-direct/range {v0 .. v6}, LZ7/c;-><init>(LZ7/d;Ljava/util/ArrayList;LZ7/d$a;IILI3/v;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v7, v0}, Lzh/m;->b(Lzh/o;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public final q(Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/lang/String;

    .line 21
    .line 22
    iget-object v2, p0, LZ7/d;->e:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    return-object v0
.end method

.method public abstract r(IILjava/util/List;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end method
