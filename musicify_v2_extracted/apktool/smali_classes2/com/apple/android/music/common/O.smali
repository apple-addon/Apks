.class public final Lcom/apple/android/music/common/O;
.super LSh/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LSh/b;"
    }
.end annotation


# instance fields
.field public final c:Lcom/apple/android/music/model/ArtworkVariantType;

.field public final d:Lcom/apple/android/music/model/CollectionItemView;

.field public final e:Ljava/util/ArrayList;

.field public final f:Ljava/util/TreeMap;

.field public g:I

.field public h:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, LSh/b;-><init>(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/common/O;->g:I

    .line 7
    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/common/O;->h:Z

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    iput-object p2, p0, Lcom/apple/android/music/common/O;->c:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 19
    .line 20
    new-instance p1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/apple/android/music/common/O;->e:Ljava/util/ArrayList;

    .line 26
    .line 27
    new-instance p1, Ljava/util/TreeMap;

    .line 28
    .line 29
    invoke-direct {p1}, Ljava/util/TreeMap;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcom/apple/android/music/common/O;->f:Ljava/util/TreeMap;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LSh/b;->dispose()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final bridge synthetic c(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/common/K;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/O;->g(Lcom/apple/android/music/common/K;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(Lcom/apple/android/music/common/K;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/common/O;->e:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x0

    .line 16
    move v4, v3

    .line 17
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    iget-object v6, p0, Lcom/apple/android/music/common/O;->f:Ljava/util/TreeMap;

    .line 22
    .line 23
    const/4 v7, 0x1

    .line 24
    if-eqz v5, :cond_3

    .line 25
    .line 26
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Lcom/apple/android/music/common/K;

    .line 31
    .line 32
    iget-wide v8, v5, Lcom/apple/android/music/common/K;->a:J

    .line 33
    .line 34
    iget-wide v10, p1, Lcom/apple/android/music/common/K;->a:J

    .line 35
    .line 36
    cmp-long v5, v8, v10

    .line 37
    .line 38
    if-nez v5, :cond_2

    .line 39
    .line 40
    iget-object v5, p1, Lcom/apple/android/music/common/K;->d:Ljava/lang/String;

    .line 41
    .line 42
    if-nez v5, :cond_0

    .line 43
    .line 44
    iget-boolean v8, p1, Lcom/apple/android/music/common/K;->f:Z

    .line 45
    .line 46
    if-nez v8, :cond_2

    .line 47
    .line 48
    :cond_0
    if-eqz v5, :cond_1

    .line 49
    .line 50
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    iget-object v7, p1, Lcom/apple/android/music/common/K;->d:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v6, v5, v7}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    iget v5, p0, Lcom/apple/android/music/common/O;->g:I

    .line 61
    .line 62
    add-int/2addr v5, v7

    .line 63
    iput v5, p0, Lcom/apple/android/music/common/O;->g:I

    .line 64
    .line 65
    :cond_2
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    invoke-virtual {v6}, Ljava/util/TreeMap;->size()I

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    invoke-virtual {v6}, Ljava/util/TreeMap;->size()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    iget v4, p0, Lcom/apple/android/music/common/O;->g:I

    .line 79
    .line 80
    add-int/2addr v2, v4

    .line 81
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-ne v2, v1, :cond_6

    .line 86
    .line 87
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v6}, Ljava/util/TreeMap;->size()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-ne v1, v7, :cond_4

    .line 95
    .line 96
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v6, v1}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    check-cast v1, Ljava/lang/String;

    .line 105
    .line 106
    iget-object p1, p1, Lcom/apple/android/music/common/K;->h:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 107
    .line 108
    invoke-interface {v0, v1, p1}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_4
    invoke-interface {v6}, Ljava/util/Map;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-nez v1, :cond_5

    .line 117
    .line 118
    invoke-virtual {v6}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    new-array v1, v3, [Ljava/lang/String;

    .line 123
    .line 124
    invoke-interface {p1, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, [Ljava/lang/String;

    .line 129
    .line 130
    invoke-interface {v0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrls([Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_5
    const-string v1, "error url"

    .line 135
    .line 136
    iget-object p1, p1, Lcom/apple/android/music/common/K;->h:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 137
    .line 138
    invoke-interface {v0, v1, p1}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 139
    .line 140
    .line 141
    :goto_2
    invoke-virtual {p0}, LSh/b;->dispose()V

    .line 142
    .line 143
    .line 144
    :cond_6
    return-void
.end method

.method public final h()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/android/music/model/extensions/Delegator;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/model/extensions/Delegator;

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/model/extensions/Delegator;->getDelegate()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    instance-of v1, v0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    move-object v1, v0

    .line 18
    check-cast v1, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isHasCloudArtwork()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    instance-of v1, v0, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    check-cast v0, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/apple/android/music/model/AlbumCollectionItem;->getRepresentativeItemPersistentID()J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    const-wide/16 v2, 0x0

    .line 44
    .line 45
    cmp-long v0, v0, v2

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    :goto_0
    const/4 p0, 0x0

    .line 50
    return p0

    .line 51
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/common/O;->e:Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LSh/b;->dispose()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
