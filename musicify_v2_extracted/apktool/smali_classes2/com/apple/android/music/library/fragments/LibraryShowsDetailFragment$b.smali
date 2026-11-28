.class public final Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$b;
.super Lq8/W2;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# virtual methods
.method public final a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1, p2, p3}, Lq8/W2;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
