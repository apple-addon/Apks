.class public final Lhc/c;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# instance fields
.field public T:Ljava/util/BitSet;


# virtual methods
.method public final m(I)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lhc/c;->T:Ljava/util/BitSet;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/BitSet;->get(I)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a063e

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v0, 0x2

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    check-cast p3, Lcom/apple/android/music/model/MusicVideo;

    .line 19
    .line 20
    new-instance p1, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 21
    .line 22
    invoke-direct {p1}, Lcom/apple/android/music/model/ArtistCollectionItem;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p3}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p3}, Lcom/apple/android/music/model/BaseContentItem;->getArtistPersistentId()J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p3}, Lcom/apple/android/music/model/MusicVideo;->getArtistUrl()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p3}, Lcom/apple/android/music/model/BasePlaybackItem;->getArtistName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    invoke-virtual {p1, p3}, Lcom/apple/android/music/model/ArtistCollectionItem;->setTitle(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v1, p2, p1}, Lhc/c;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_0
    const/4 p1, 0x0

    .line 58
    invoke-virtual {p0, p3, p2, v1, p1}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
