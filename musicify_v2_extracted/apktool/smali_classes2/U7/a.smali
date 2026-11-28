.class public LU7/a;
.super Lcom/apple/android/music/model/PageModule;
.source "MusicApp"


# instance fields
.field public a:Lcom/apple/android/music/model/PageModule;


# virtual methods
.method public final addObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->addObserver(LZ6/f$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getBackgroundColor()I
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getBackgroundColor()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getCaption()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getCaption()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getChildren()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/PageModule;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getContentIdsToSkipForPagination()Ljava/util/List;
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
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentIdsToSkipForPagination()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getContentItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getDescription()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getGroupedItemCountForIds()I
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getGroupedItemCountForIds()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getHasExtraBackgroundColor()Z
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getHasExtraBackgroundColor()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final varargs getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getItemCountForPagination()I
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getItemCountForPagination()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getKind()I
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getRoomUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getRoomUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getSecondaryImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getSecondaryImageUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getSecondarySubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getSecondarySubTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getSectionName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getSectionName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getSectionTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getSectionTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getSeparatorOverride()Lcom/apple/android/music/model/PageModule$SeparatorOverride;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getSeparatorOverride()Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getSourceItem()Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    :goto_0
    instance-of v0, p0, Lcom/apple/android/music/model/ItemWrapper;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    move-object v0, p0

    .line 8
    check-cast v0, Lcom/apple/android/music/model/ItemWrapper;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-ne v0, p0, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    move-object p0, v0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    :goto_1
    return-object p0
.end method

.method public final getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getSubTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getTotalItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getTotalItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getTrackChartViewItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getTrackChartViewItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final isDividerVisible()Z
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->isDividerVisible()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final isGroupedCollectionItemDataSource()Z
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->isGroupedCollectionItemDataSource()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final release()V
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final removeItemAt(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->removeItemAt(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final removeObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->removeObserver(LZ6/f$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setContentIds(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->setContentIds(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setContentItems(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->setContentItems(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setDividerVisible(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/model/PageModule;->setDividerVisible(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->setDividerVisible(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setSeparatorOverride(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->setSeparatorOverride(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setTrackChartViewItemCount(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->setTrackChartViewItemCount(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
