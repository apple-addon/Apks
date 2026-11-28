.class public final Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$e;
.super Le9/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->I1(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$e;->b:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Lq8/W2;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final e(Lq8/w0;Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-interface {p1, p2, p3, p0}, Lq8/w0;->q(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x2

    .line 17
    :goto_0
    invoke-virtual {p2, p0}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final q(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$e;->b:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 10
    .line 11
    if-ne v0, v1, :cond_3

    .line 12
    .line 13
    instance-of v0, p2, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    instance-of v1, p2, Lcom/apple/android/music/model/MusicVideo;

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    :cond_0
    if-eqz v0, :cond_1

    .line 22
    .line 23
    check-cast p2, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/apple/android/music/model/AlbumCollectionItem;->getReleasedYear()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    check-cast p2, Lcom/apple/android/music/model/MusicVideo;

    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/apple/android/music/model/MusicVideo;->getReleaseYear()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    :goto_0
    if-eqz p0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_2

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_2
    const/4 p0, 0x0

    .line 46
    return-object p0

    .line 47
    :cond_3
    invoke-super {p0, p1, p2, p3}, Lq8/W2;->q(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method
