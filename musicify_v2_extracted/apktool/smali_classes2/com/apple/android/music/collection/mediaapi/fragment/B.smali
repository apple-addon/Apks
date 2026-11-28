.class public final Lcom/apple/android/music/collection/mediaapi/fragment/B;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic e:I


# instance fields
.field public final a:Lcom/apple/android/music/common/BaseViewModel;

.field public final b:Lu3/a;

.field public final c:Lcom/apple/android/music/collection/mediaapi/fragment/z;

.field public final d:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lt8/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/g;Lu3/a;)V
    .locals 1

    .line 1
    const-string v0, "vm"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/common/BaseViewModel;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->b:Lu3/a;

    .line 14
    .line 15
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/z;

    .line 16
    .line 17
    invoke-direct {p1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/z;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/B;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->c:Lcom/apple/android/music/collection/mediaapi/fragment/z;

    .line 21
    .line 22
    new-instance p1, Ljava/util/HashMap;

    .line 23
    .line 24
    const/16 p2, 0xa

    .line 25
    .line 26
    invoke-direct {p1, p2}, Ljava/util/HashMap;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->d:Ljava/util/HashMap;

    .line 30
    .line 31
    return-void
.end method

.method public static final a(Lcom/apple/android/music/collection/mediaapi/fragment/B;Ljava/lang/String;J)Lt8/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    check-cast p0, Lt8/c;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/A;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/A;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/B;Ljava/lang/String;J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    return-object v1
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-static {p0, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object p0, v0

    .line 17
    :goto_0
    instance-of v1, p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    move-object v0, p0

    .line 22
    check-cast v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 23
    .line 24
    :cond_1
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->l()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_4

    .line 29
    .line 30
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->n(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_4

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    :cond_2
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 44
    .line 45
    .line 46
    :cond_3
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->p()V

    .line 47
    .line 48
    .line 49
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->b(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->r()V

    .line 53
    .line 54
    .line 55
    :cond_4
    return-void
.end method

.method public final c(Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;)V
    .locals 7

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    iget-object v0, p1, LE9/b;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_7

    .line 11
    .line 12
    iget-wide v3, p1, LE9/b;->b:J

    .line 13
    .line 14
    invoke-interface {p0, v3, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(J)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    goto :goto_3

    .line 21
    :cond_0
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_4

    .line 26
    .line 27
    move-object v0, p1

    .line 28
    check-cast v0, Ljava/lang/Iterable;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_4

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Ljava/lang/Number;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    invoke-interface {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    if-eqz v3, :cond_1

    .line 55
    .line 56
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    if-nez v4, :cond_3

    .line 61
    .line 62
    new-instance v4, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 63
    .line 64
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    if-eqz v5, :cond_2

    .line 69
    .line 70
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide v5

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    const-wide/16 v5, 0x0

    .line 76
    .line 77
    :goto_1
    invoke-direct {v4, v5, v6}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 78
    .line 79
    .line 80
    :cond_3
    invoke-virtual {v4, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {p0, v3, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updateItemWithDownloadStateInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    check-cast p1, Ljava/util/Collection;

    .line 94
    .line 95
    if-eqz p1, :cond_6

    .line 96
    .line 97
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-eqz p1, :cond_5

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_5
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 105
    .line 106
    .line 107
    :cond_6
    :goto_2
    return-void

    .line 108
    :cond_7
    :goto_3
    invoke-interface {p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public final d(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    iget-object v1, p1, LE9/b;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_2

    .line 10
    .line 11
    iget-wide v1, p1, LE9/b;->b:J

    .line 12
    .line 13
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(J)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {v0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x1

    .line 29
    if-ne v1, v2, :cond_1

    .line 30
    .line 31
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 32
    .line 33
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/B$a;

    .line 34
    .line 35
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-direct {v1, p0, p1, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/B;Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    const/4 p0, 0x2

    .line 45
    invoke-static {v0, v2, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void

    .line 49
    :cond_2
    :goto_0
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->onCollectionAddedToMediaLibrary()V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final e(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    iget-object v0, p1, LE9/b;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_7

    .line 10
    .line 11
    iget-wide v1, p1, LE9/b;->b:J

    .line 12
    .line 13
    invoke-interface {p0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(J)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_4

    .line 25
    .line 26
    move-object v0, p1

    .line 27
    check-cast v0, Ljava/lang/Iterable;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_4

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Ljava/lang/Number;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-interface {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    if-eqz v2, :cond_1

    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    const/4 v4, 0x1

    .line 60
    if-eqz v3, :cond_2

    .line 61
    .line 62
    invoke-virtual {v3, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 63
    .line 64
    .line 65
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    if-eqz v3, :cond_3

    .line 70
    .line 71
    invoke-virtual {v3, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 72
    .line 73
    .line 74
    :cond_3
    invoke-interface {p0, v2, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updateItemWithDownloadStateInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_4
    check-cast p1, Ljava/util/Collection;

    .line 79
    .line 80
    if-eqz p1, :cond_6

    .line 81
    .line 82
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_5

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_5
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 90
    .line 91
    .line 92
    :cond_6
    :goto_1
    return-void

    .line 93
    :cond_7
    :goto_2
    const/4 p1, 0x0

    .line 94
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public final f(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    iget-object v1, p1, LE9/b;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x1

    .line 12
    if-nez v2, :cond_11

    .line 13
    .line 14
    iget-wide v6, p1, LE9/b;->b:J

    .line 15
    .line 16
    invoke-interface {v0, v6, v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(J)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    goto/16 :goto_9

    .line 23
    .line 24
    :cond_0
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isUserCreatedPlaylist()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_2

    .line 29
    .line 30
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    check-cast p0, Ljava/lang/Iterable;

    .line 37
    .line 38
    sget-object v1, Ldi/c;->a:Ldi/c;

    .line 39
    .line 40
    invoke-static {p0, v1}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move-object p0, v3

    .line 46
    :goto_0
    check-cast p0, Ljava/util/Collection;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Ljava/util/Collection;

    .line 54
    .line 55
    :goto_1
    if-eqz p0, :cond_14

    .line 56
    .line 57
    check-cast p0, Ljava/lang/Iterable;

    .line 58
    .line 59
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    :cond_3
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_14

    .line 68
    .line 69
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Ljava/lang/Number;

    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    if-eqz v6, :cond_4

    .line 90
    .line 91
    invoke-virtual {v6, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 92
    .line 93
    .line 94
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    if-eqz v6, :cond_5

    .line 99
    .line 100
    invoke-virtual {v6, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 101
    .line 102
    .line 103
    :cond_5
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    if-eqz v6, :cond_6

    .line 108
    .line 109
    invoke-virtual {v6, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 110
    .line 111
    .line 112
    :cond_6
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    if-eqz v6, :cond_7

    .line 117
    .line 118
    const-wide/16 v7, 0x0

    .line 119
    .line 120
    invoke-virtual {v6, v7, v8}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPersistentId(J)V

    .line 121
    .line 122
    .line 123
    :cond_7
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    if-eqz v6, :cond_8

    .line 128
    .line 129
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    goto :goto_3

    .line 134
    :cond_8
    move-object v6, v3

    .line 135
    :goto_3
    instance-of v7, v6, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 136
    .line 137
    if-eqz v7, :cond_9

    .line 138
    .line 139
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_9
    move-object v6, v3

    .line 143
    :goto_4
    if-eqz v6, :cond_a

    .line 144
    .line 145
    invoke-virtual {v6, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    add-int/lit8 v7, v7, -0x1

    .line 153
    .line 154
    invoke-virtual {v6, v7}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setLibraryItemCount(I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getDownloadedItemCount()I

    .line 158
    .line 159
    .line 160
    move-result v7

    .line 161
    add-int/lit8 v7, v7, -0x1

    .line 162
    .line 163
    invoke-virtual {v6, v7}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setDownloadedItemCount(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 167
    .line 168
    .line 169
    move-result v7

    .line 170
    if-gtz v7, :cond_a

    .line 171
    .line 172
    invoke-virtual {v6, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v6, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 176
    .line 177
    .line 178
    :cond_a
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getLaunchMode()I

    .line 179
    .line 180
    .line 181
    move-result v7

    .line 182
    if-ne v7, v5, :cond_e

    .line 183
    .line 184
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 185
    .line 186
    .line 187
    move-result-object v7

    .line 188
    instance-of v7, v7, Lcom/apple/android/music/mediaapi/models/Album;

    .line 189
    .line 190
    if-eqz v7, :cond_e

    .line 191
    .line 192
    if-eqz v6, :cond_b

    .line 193
    .line 194
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    goto :goto_5

    .line 203
    :cond_b
    move-object v1, v3

    .line 204
    :goto_5
    if-nez v1, :cond_c

    .line 205
    .line 206
    goto :goto_6

    .line 207
    :cond_c
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    if-nez v1, :cond_d

    .line 212
    .line 213
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 214
    .line 215
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->CONTAINER_REMOVED_FROM_LIB:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 216
    .line 217
    invoke-direct {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 218
    .line 219
    .line 220
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 221
    .line 222
    .line 223
    goto :goto_8

    .line 224
    :cond_d
    :goto_6
    invoke-interface {v0, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 225
    .line 226
    .line 227
    goto :goto_8

    .line 228
    :cond_e
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getLaunchMode()I

    .line 229
    .line 230
    .line 231
    move-result v6

    .line 232
    if-ne v6, v5, :cond_10

    .line 233
    .line 234
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 235
    .line 236
    .line 237
    move-result-object v6

    .line 238
    instance-of v6, v6, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 239
    .line 240
    if-eqz v6, :cond_10

    .line 241
    .line 242
    iget v6, p1, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;->d:I

    .line 243
    .line 244
    if-ltz v6, :cond_f

    .line 245
    .line 246
    move v6, v5

    .line 247
    goto :goto_7

    .line 248
    :cond_f
    move v6, v4

    .line 249
    :goto_7
    invoke-interface {v0, v2, v1, v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->removeItemFromEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V

    .line 250
    .line 251
    .line 252
    goto :goto_8

    .line 253
    :cond_10
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updateItemInViewModelWhenRemovedFromLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 254
    .line 255
    .line 256
    :goto_8
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    if-eqz v1, :cond_3

    .line 261
    .line 262
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    if-eqz v1, :cond_3

    .line 267
    .line 268
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    if-ne v1, v5, :cond_3

    .line 273
    .line 274
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->invalidateOptionsMenu()V

    .line 275
    .line 276
    .line 277
    goto/16 :goto_2

    .line 278
    .line 279
    :cond_11
    :goto_9
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getLaunchMode()I

    .line 280
    .line 281
    .line 282
    move-result p1

    .line 283
    if-ne p1, v5, :cond_12

    .line 284
    .line 285
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->b()V

    .line 286
    .line 287
    .line 288
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 289
    .line 290
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->CONTAINER_REMOVED_FROM_LIB:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 291
    .line 292
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 293
    .line 294
    .line 295
    invoke-interface {v0, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 296
    .line 297
    .line 298
    return-void

    .line 299
    :cond_12
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    instance-of p1, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 304
    .line 305
    if-eqz p1, :cond_13

    .line 306
    .line 307
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->b()V

    .line 308
    .line 309
    .line 310
    invoke-interface {v0, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 311
    .line 312
    .line 313
    return-void

    .line 314
    :cond_13
    invoke-interface {v0, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->setForceCacheReload(Z)V

    .line 315
    .line 316
    .line 317
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->b:Lu3/a;

    .line 318
    .line 319
    invoke-static {p1}, LNj/H;->g(LNj/G;)Z

    .line 320
    .line 321
    .line 322
    move-result v0

    .line 323
    if-eqz v0, :cond_14

    .line 324
    .line 325
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 326
    .line 327
    sget-object v0, LUj/q;->a:LOj/e;

    .line 328
    .line 329
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/B$c;

    .line 330
    .line 331
    invoke-direct {v1, p0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/B$c;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/B;Lkotlin/coroutines/Continuation;)V

    .line 332
    .line 333
    .line 334
    const/4 p0, 0x2

    .line 335
    invoke-static {p1, v0, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 336
    .line 337
    .line 338
    :cond_14
    return-void
.end method

.method public final g(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;)V
    .locals 9

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    iget-object v0, p1, LE9/b;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x3

    .line 11
    const/4 v4, 0x1

    .line 12
    if-nez v1, :cond_8

    .line 13
    .line 14
    iget-wide v5, p1, LE9/b;->b:J

    .line 15
    .line 16
    invoke-interface {p0, v5, v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(J)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    goto :goto_4

    .line 23
    :cond_0
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_5

    .line 28
    .line 29
    move-object v0, p1

    .line 30
    check-cast v0, Ljava/lang/Iterable;

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_5

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Ljava/lang/Number;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-interface {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    if-eqz v5, :cond_1

    .line 57
    .line 58
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    if-nez v6, :cond_3

    .line 63
    .line 64
    new-instance v6, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 65
    .line 66
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    if-eqz v7, :cond_2

    .line 71
    .line 72
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 73
    .line 74
    .line 75
    move-result-wide v7

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    const-wide/16 v7, 0x0

    .line 78
    .line 79
    :goto_1
    invoke-direct {v6, v7, v8}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 80
    .line 81
    .line 82
    :cond_3
    invoke-virtual {v6, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    if-eqz v7, :cond_4

    .line 90
    .line 91
    move v7, v3

    .line 92
    goto :goto_2

    .line 93
    :cond_4
    move v7, v2

    .line 94
    :goto_2
    invoke-virtual {v6, v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5, v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {p0, v5, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updateItemWithDownloadStateInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_5
    check-cast p1, Ljava/util/Collection;

    .line 105
    .line 106
    if-eqz p1, :cond_7

    .line 107
    .line 108
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_6

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_6
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 116
    .line 117
    .line 118
    :cond_7
    :goto_3
    return-void

    .line 119
    :cond_8
    :goto_4
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-eqz p1, :cond_9

    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-eqz p1, :cond_9

    .line 130
    .line 131
    invoke-virtual {p1, v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 132
    .line 133
    .line 134
    :cond_9
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-eqz p1, :cond_a

    .line 139
    .line 140
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-eqz p1, :cond_a

    .line 145
    .line 146
    invoke-virtual {p1, v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 147
    .line 148
    .line 149
    :cond_a
    invoke-interface {p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public final h(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    iget-object v1, p1, LE9/b;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x1

    .line 12
    if-nez v2, :cond_f

    .line 13
    .line 14
    iget-wide v6, p1, LE9/b;->b:J

    .line 15
    .line 16
    invoke-interface {v0, v6, v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(J)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :cond_0
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-ne v1, v5, :cond_1

    .line 45
    .line 46
    move v1, v5

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    move v1, v3

    .line 49
    :goto_0
    if-eqz p1, :cond_b

    .line 50
    .line 51
    move-object v2, p1

    .line 52
    check-cast v2, Ljava/lang/Iterable;

    .line 53
    .line 54
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_b

    .line 63
    .line 64
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    check-cast v6, Ljava/lang/Number;

    .line 69
    .line 70
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    invoke-interface {v0, v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    if-eqz v7, :cond_2

    .line 79
    .line 80
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    if-eqz v8, :cond_3

    .line 85
    .line 86
    invoke-virtual {v8, v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 87
    .line 88
    .line 89
    :cond_3
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    if-eqz v8, :cond_4

    .line 94
    .line 95
    invoke-virtual {v8, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 96
    .line 97
    .line 98
    :cond_4
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    if-eqz v8, :cond_5

    .line 103
    .line 104
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    if-eqz v8, :cond_5

    .line 109
    .line 110
    invoke-virtual {v8, v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 111
    .line 112
    .line 113
    :cond_5
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    if-eqz v8, :cond_6

    .line 118
    .line 119
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    if-eqz v8, :cond_6

    .line 124
    .line 125
    invoke-virtual {v8, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 126
    .line 127
    .line 128
    :cond_6
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    if-eqz v8, :cond_7

    .line 133
    .line 134
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    goto :goto_2

    .line 139
    :cond_7
    move-object v8, v4

    .line 140
    :goto_2
    instance-of v9, v8, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 141
    .line 142
    if-eqz v9, :cond_8

    .line 143
    .line 144
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_8
    move-object v8, v4

    .line 148
    :goto_3
    if-eqz v8, :cond_9

    .line 149
    .line 150
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getDownloadedItemCount()I

    .line 151
    .line 152
    .line 153
    move-result v9

    .line 154
    add-int/lit8 v9, v9, -0x1

    .line 155
    .line 156
    invoke-virtual {v8, v9}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setDownloadedItemCount(I)V

    .line 157
    .line 158
    .line 159
    :cond_9
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isShowOfflineContentOnly()Z

    .line 160
    .line 161
    .line 162
    move-result v8

    .line 163
    if-eqz v8, :cond_a

    .line 164
    .line 165
    iget-object v8, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 166
    .line 167
    invoke-interface {v8, v7, v6, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->removeItemFromEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_a
    invoke-interface {v0, v7, v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->updateItemWithDownloadStateInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_b
    check-cast p1, Ljava/util/Collection;

    .line 176
    .line 177
    if-eqz p1, :cond_e

    .line 178
    .line 179
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 180
    .line 181
    .line 182
    move-result p0

    .line 183
    if-eqz p0, :cond_c

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_c
    if-eqz v1, :cond_d

    .line 187
    .line 188
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->invalidateOptionsMenu()V

    .line 189
    .line 190
    .line 191
    :cond_d
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 192
    .line 193
    .line 194
    :cond_e
    :goto_4
    return-void

    .line 195
    :cond_f
    :goto_5
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getLaunchMode()I

    .line 196
    .line 197
    .line 198
    move-result p0

    .line 199
    if-ne p0, v5, :cond_10

    .line 200
    .line 201
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isShowOfflineContentOnly()Z

    .line 202
    .line 203
    .line 204
    move-result p0

    .line 205
    if-eqz p0, :cond_10

    .line 206
    .line 207
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 208
    .line 209
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->CONTAINER_REMOVED_FROM_LIB:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 210
    .line 211
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v0, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_10
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    if-eqz p0, :cond_11

    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    if-eqz p0, :cond_11

    .line 229
    .line 230
    invoke-virtual {p0, v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 231
    .line 232
    .line 233
    :cond_11
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    if-eqz p0, :cond_12

    .line 238
    .line 239
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    if-eqz p0, :cond_12

    .line 244
    .line 245
    invoke-virtual {p0, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 246
    .line 247
    .line 248
    :cond_12
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    if-eqz p0, :cond_13

    .line 253
    .line 254
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    goto :goto_6

    .line 259
    :cond_13
    move-object p0, v4

    .line 260
    :goto_6
    instance-of p1, p0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 261
    .line 262
    if-eqz p1, :cond_14

    .line 263
    .line 264
    move-object v4, p0

    .line 265
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 266
    .line 267
    :cond_14
    if-eqz v4, :cond_15

    .line 268
    .line 269
    invoke-virtual {v4, v3}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setDownloadedItemCount(I)V

    .line 270
    .line 271
    .line 272
    :cond_15
    invoke-interface {v0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 273
    .line 274
    .line 275
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->invalidateOptionsMenu()V

    .line 276
    .line 277
    .line 278
    return-void
.end method

.method public final i(Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 2
    .line 3
    iget-object v0, p1, LE9/b;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-wide v0, p1, LE9/b;->b:J

    .line 12
    .line 13
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(J)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 22
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->setForceCacheReload(Z)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
