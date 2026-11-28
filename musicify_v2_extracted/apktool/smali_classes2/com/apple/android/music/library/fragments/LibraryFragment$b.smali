.class public final Lcom/apple/android/music/library/fragments/LibraryFragment$b;
.super Lq8/W2;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/fragments/LibraryFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/library/fragments/LibraryFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryFragment;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->c:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Lq8/W2;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Lcom/apple/android/music/model/ContentTypeAware;)I
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/model/AlbumCollectionItem;->getAlbumMediaType()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    new-instance p1, Lcom/apple/android/music/model/MusicVideo;

    .line 16
    .line 17
    invoke-direct {p1}, Lcom/apple/android/music/model/MusicVideo;-><init>()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x5

    .line 22
    if-ne v0, v1, :cond_1

    .line 23
    .line 24
    new-instance p1, Lcom/apple/android/music/model/Show;

    .line 25
    .line 26
    invoke-direct {p1}, Lcom/apple/android/music/model/Show;-><init>()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v1, 0x4

    .line 31
    if-ne v0, v1, :cond_2

    .line 32
    .line 33
    new-instance p1, Lcom/apple/android/music/model/Movie;

    .line 34
    .line 35
    invoke-direct {p1}, Lcom/apple/android/music/model/Movie;-><init>()V

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_0
    invoke-super {p0, p1}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    return p0
.end method

.method public final k(Lcom/apple/android/music/model/CollectionItemView;)Lj7/a;
    .locals 3

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/model/AlbumCollectionItem;->getAlbumMediaType()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-ne v0, v2, :cond_0

    .line 18
    .line 19
    invoke-static {v1}, Lq8/W2;->A(I)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-static {p0}, Lcom/apple/android/music/common/G;->b(I)Lj7/a;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    invoke-super {p0, p1}, Lq8/W2;->k(Lcom/apple/android/music/model/CollectionItemView;)Lj7/a;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public final l(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    sget-object p2, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    .line 7
    .line 8
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->c:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 9
    .line 10
    invoke-virtual {p2}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p2, Lcom/apple/android/music/library/fragments/LibraryFragment$b$a;

    .line 24
    .line 25
    invoke-direct {p2, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$b$a;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment$b;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    :goto_0
    const/16 p0, 0x8

    .line 33
    .line 34
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final v(Lcom/apple/android/music/common/CustomImageView;FLcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    instance-of p0, p3, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 2
    .line 3
    if-eqz p0, :cond_2

    .line 4
    .line 5
    move-object p0, p3

    .line 6
    check-cast p0, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/model/AlbumCollectionItem;->getAlbumMediaType()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    const/4 v0, 0x1

    .line 17
    if-ne p0, v0, :cond_2

    .line 18
    .line 19
    if-eq p2, v0, :cond_1

    .line 20
    .line 21
    const/4 p0, 0x5

    .line 22
    if-ne p2, p0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p0, 0x4

    .line 26
    if-ne p2, p0, :cond_2

    .line 27
    .line 28
    const p0, 0x3f2aaaab

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    :goto_0
    const p0, 0x3fe38e39

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
