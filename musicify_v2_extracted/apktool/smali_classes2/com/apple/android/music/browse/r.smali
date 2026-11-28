.class public final Lcom/apple/android/music/browse/r;
.super Lcom/apple/android/music/common/w0;
.source "MusicApp"


# instance fields
.field public c:Lcom/apple/android/music/browse/e;


# virtual methods
.method public final f(I)I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getContentIds()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/r;->c:Lcom/apple/android/music/browse/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/browse/e;->d:Ljava/util/List;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/r;->c:Lcom/apple/android/music/browse/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/browse/e;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/r;->c:Lcom/apple/android/music/browse/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/browse/e;->c:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final m(Ljava/util/ArrayList;Ljava/util/HashMap;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/r;->c:Lcom/apple/android/music/browse/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/browse/e;->m(Ljava/util/ArrayList;Ljava/util/HashMap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
