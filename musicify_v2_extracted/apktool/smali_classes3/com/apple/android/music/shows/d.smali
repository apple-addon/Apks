.class public final Lcom/apple/android/music/shows/d;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# virtual methods
.method public final x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 5

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/model/TvEpisode;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/model/Show;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/apple/android/music/model/Show;-><init>()V

    .line 10
    .line 11
    .line 12
    check-cast p2, Lcom/apple/android/music/model/TvEpisode;

    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Lcom/apple/android/music/model/BasePlaybackItem;->getArtistName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lcom/apple/android/music/model/BasePlaybackItem;->setTitle(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/BasePlaybackItem;->setUrl(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    instance-of v0, p2, Lcom/apple/android/music/model/Movie;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    check-cast p2, Lcom/apple/android/music/model/Movie;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 42
    .line 43
    invoke-direct {v0}, Lcom/apple/android/music/model/ArtistCollectionItem;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/apple/android/music/model/BaseContentItem;->getArtistPersistentId()J

    .line 54
    .line 55
    .line 56
    move-result-wide v3

    .line 57
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, Lcom/apple/android/music/model/BasePlaybackItem;->getArtistName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {v0, p2}, Lcom/apple/android/music/model/ArtistCollectionItem;->setTitle(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/r;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method
