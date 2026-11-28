.class public Lcom/apple/android/music/model/PageModule;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"

# interfaces
.implements LZ6/f;
.implements Lcom/apple/android/music/model/ItemWrapper;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/PageModule$DisplayType;,
        Lcom/apple/android/music/model/PageModule$SeparatorOverride;
    }
.end annotation


# static fields
.field public static final RADIO_CHART_VIEW_ITEM_COUNT:I = 0x3

.field public static final SWOOSH_EXPANDED_VIEW_ITEM_COUNT:I = 0x4


# instance fields
.field private alternateIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private backgroundColor:I

.field private badge:Ljava/lang/String;

.field private children:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/PageModule;",
            ">;"
        }
    .end annotation
.end field

.field private contentIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private contentIdsToSkipForPagination:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private contentItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field private contentType:I

.field private description:Ljava/lang/String;

.field private hasExtraBackgroundColor:Z

.field private id:Ljava/lang/String;

.field private imageUrl:Ljava/lang/String;

.field private isDividerVisible:Z

.field private isGroupedCollection:Z

.field private isHidden:Z

.field private isLinkExternal:Z

.field private isUberImage:Z

.field private kind:I

.field private label:Ljava/lang/String;

.field private links:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation
.end field

.field private maxAge:J

.field private moduleType:Ljava/lang/String;

.field private reason:Ljava/lang/String;

.field private recoId:Ljava/lang/String;

.field private recoMetricsObject:Lcom/apple/android/music/model/RecoMetricsObject;

.field private recommendedProfilesToSocialNetworks:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/PageModuleExtras;",
            ">;"
        }
    .end annotation
.end field

.field private roomUrl:Ljava/lang/String;

.field private sectionName:Ljava/lang/String;

.field private separatorOverride:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

.field private staticContentItems:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field private tag:Ljava/lang/String;

.field private timeStamp:Ljava/lang/String;

.field private title:Ljava/lang/String;

.field public trackChartViewItemCount:I

.field private uberBgColor:I

.field private unavailableInAppleMusic:Z

.field private url:Ljava/lang/String;

.field private viewDisplayType:Lcom/apple/android/music/model/PageModule$DisplayType;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    iput v0, p0, Lcom/apple/android/music/model/PageModule;->trackChartViewItemCount:I

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/model/PageModule;->isDividerVisible:Z

    .line 9
    .line 10
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 19
    .line 20
    sget-object v1, Lcom/apple/android/music/model/PageModule$DisplayType;->NONE:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 21
    .line 22
    iput-object v1, p0, Lcom/apple/android/music/model/PageModule;->viewDisplayType:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    iput v1, p0, Lcom/apple/android/music/model/PageModule;->contentType:I

    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->alternateIds:Ljava/util/List;

    .line 28
    .line 29
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->recommendedProfilesToSocialNetworks:Ljava/util/Map;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->staticContentItems:Ljava/util/Map;

    .line 34
    .line 35
    new-instance v0, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentIdsToSkipForPagination:Ljava/util/List;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public addObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    check-cast p1, Lcom/apple/android/music/model/PageModule;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eq v0, v2, :cond_0

    .line 25
    .line 26
    return v1

    .line 27
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iget-object p1, p1, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {p0, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_1
    return v1
.end method

.method public getAlternateIds()Ljava/util/List;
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
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->alternateIds:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getBackgroundColor()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/PageModule;->backgroundColor:I

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const p0, 0x106000d

    .line 6
    .line 7
    .line 8
    :cond_0
    return p0
.end method

.method public getBadge()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->badge:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCaption()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getBadge()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getChildren()Ljava/util/List;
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
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContentIds()Ljava/util/List;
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
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContentIdsToSkipForPagination()Ljava/util/List;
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
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentIdsToSkipForPagination:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContentItems()Ljava/util/List;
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
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContentType()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-ne v0, v2, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/apple/android/music/model/Link;

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/model/Link;->getContentType()I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    return p0

    .line 51
    :cond_1
    iget p0, p0, Lcom/apple/android/music/model/PageModule;->contentType:I

    .line 52
    .line 53
    return p0
.end method

.method public getCountPerGroup()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v2, 0x1

    .line 25
    if-eq v0, v2, :cond_2

    .line 26
    .line 27
    const/16 v2, 0x9

    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    if-eq v0, v2, :cond_1

    .line 31
    .line 32
    const/16 v2, 0x24

    .line 33
    .line 34
    if-eq v0, v2, :cond_2

    .line 35
    .line 36
    const/16 v2, 0x2a

    .line 37
    .line 38
    if-eq v0, v2, :cond_2

    .line 39
    .line 40
    const/4 p0, 0x4

    .line 41
    if-eq v0, v3, :cond_0

    .line 42
    .line 43
    if-eq v0, p0, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return p0

    .line 47
    :cond_1
    return v3

    .line 48
    :cond_2
    iget p0, p0, Lcom/apple/android/music/model/PageModule;->trackChartViewItemCount:I

    .line 49
    .line 50
    return p0

    .line 51
    :cond_3
    :goto_0
    return v1
.end method

.method public getDescription()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->description:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/model/PageModule;->kind:I

    .line 6
    .line 7
    const/16 v1, 0x13d

    .line 8
    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 27
    .line 28
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/16 v1, 0xe

    .line 33
    .line 34
    if-eq v0, v1, :cond_0

    .line 35
    .line 36
    const/16 v1, 0x2a

    .line 37
    .line 38
    if-eq v0, v1, :cond_0

    .line 39
    .line 40
    const/16 v1, 0x1a

    .line 41
    .line 42
    if-eq v0, v1, :cond_0

    .line 43
    .line 44
    const/16 v1, 0x1b

    .line 45
    .line 46
    if-eq v0, v1, :cond_0

    .line 47
    .line 48
    packed-switch v0, :pswitch_data_0

    .line 49
    .line 50
    .line 51
    const/4 p0, 0x0

    .line 52
    return-object p0

    .line 53
    :cond_0
    :pswitch_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getShortDescription()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->description:Ljava/lang/String;

    .line 59
    .line 60
    return-object p0

    .line 61
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->viewDisplayType:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 2
    .line 3
    return-object p0
.end method

.method public getGroupedCollectionIdsAtIndex(I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getCountPerGroup()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/2addr p1, v0

    .line 6
    add-int/2addr v0, p1

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-le p1, v1, :cond_0

    .line 18
    .line 19
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-interface {p0, p1, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public getGroupedCollectionItemAtIndex(I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getCountPerGroup()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 6
    .line 7
    mul-int/2addr p1, v0

    .line 8
    add-int/2addr v0, p1

    .line 9
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-interface {p0, p1, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public getGroupedItemCountForIds()I
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->isGroupedCollectionItemDataSource()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_9

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_9

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    if-lez v0, :cond_8

    .line 23
    .line 24
    iget-object v2, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v3, 0x1

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    return v3

    .line 34
    :cond_0
    iget-object v2, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_7

    .line 47
    .line 48
    if-eq v2, v3, :cond_5

    .line 49
    .line 50
    const/4 v4, 0x4

    .line 51
    const/4 v5, 0x3

    .line 52
    if-eq v2, v5, :cond_3

    .line 53
    .line 54
    if-eq v2, v4, :cond_3

    .line 55
    .line 56
    const/16 v4, 0x9

    .line 57
    .line 58
    if-eq v2, v4, :cond_1

    .line 59
    .line 60
    const/16 v4, 0x24

    .line 61
    .line 62
    if-eq v2, v4, :cond_5

    .line 63
    .line 64
    const/16 v4, 0x2a

    .line 65
    .line 66
    if-eq v2, v4, :cond_5

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    div-int/lit8 p0, v0, 0x3

    .line 70
    .line 71
    rem-int/2addr v0, v5

    .line 72
    if-lez v0, :cond_2

    .line 73
    .line 74
    add-int/2addr p0, v3

    .line 75
    :cond_2
    return p0

    .line 76
    :cond_3
    div-int/lit8 p0, v0, 0x4

    .line 77
    .line 78
    rem-int/2addr v0, v4

    .line 79
    if-lez v0, :cond_4

    .line 80
    .line 81
    add-int/2addr p0, v3

    .line 82
    :cond_4
    return p0

    .line 83
    :cond_5
    iget p0, p0, Lcom/apple/android/music/model/PageModule;->trackChartViewItemCount:I

    .line 84
    .line 85
    div-int v1, v0, p0

    .line 86
    .line 87
    rem-int/2addr v0, p0

    .line 88
    if-lez v0, :cond_6

    .line 89
    .line 90
    add-int/2addr v1, v3

    .line 91
    :cond_6
    return v1

    .line 92
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getItemCount()I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    return p0

    .line 97
    :cond_8
    :goto_0
    return v1

    .line 98
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_a

    .line 105
    .line 106
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 107
    .line 108
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    return p0

    .line 113
    :cond_a
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 114
    .line 115
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    return p0
.end method

.method public getHasExtraBackgroundColor()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PageModule;->hasExtraBackgroundColor:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIconDrawable()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Ljava/lang/String;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->id:Ljava/lang/String;

    .line 21
    .line 22
    return-object p0
.end method

.method public getImageAspectRatio()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0

    .line 24
    :cond_0
    const/high16 p0, 0x3f800000    # 1.0f

    .line 25
    .line 26
    return p0
.end method

.method public getImageUrl()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->imageUrl:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->imageUrl:Ljava/lang/String;

    .line 38
    .line 39
    return-object p0
.end method

.method public varargs getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->imageUrl:Ljava/lang/String;

    .line 30
    .line 31
    return-object p0
.end method

.method public getImageUrls()[Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    new-array p0, p0, [Ljava/lang/String;

    .line 3
    .line 4
    return-object p0
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-le v0, p1, :cond_1

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-le v0, p1, :cond_2

    .line 54
    .line 55
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_2
    const/4 p0, 0x0

    .line 65
    return-object p0
.end method

.method public getItemCount()I
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->isGroupedCollectionItemDataSource()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_9

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_9

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    if-lez v0, :cond_8

    .line 23
    .line 24
    iget-object v2, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v3, 0x1

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    return v3

    .line 34
    :cond_0
    iget-object v2, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_7

    .line 47
    .line 48
    if-eq v2, v3, :cond_5

    .line 49
    .line 50
    const/4 v4, 0x4

    .line 51
    const/4 v5, 0x3

    .line 52
    if-eq v2, v5, :cond_3

    .line 53
    .line 54
    if-eq v2, v4, :cond_3

    .line 55
    .line 56
    const/16 v4, 0x9

    .line 57
    .line 58
    if-eq v2, v4, :cond_1

    .line 59
    .line 60
    const/16 v4, 0x24

    .line 61
    .line 62
    if-eq v2, v4, :cond_5

    .line 63
    .line 64
    const/16 v4, 0x2a

    .line 65
    .line 66
    if-eq v2, v4, :cond_5

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    div-int/lit8 p0, v0, 0x3

    .line 70
    .line 71
    rem-int/2addr v0, v5

    .line 72
    if-lez v0, :cond_2

    .line 73
    .line 74
    add-int/2addr p0, v3

    .line 75
    :cond_2
    return p0

    .line 76
    :cond_3
    div-int/lit8 p0, v0, 0x4

    .line 77
    .line 78
    rem-int/2addr v0, v4

    .line 79
    if-lez v0, :cond_4

    .line 80
    .line 81
    add-int/2addr p0, v3

    .line 82
    :cond_4
    return p0

    .line 83
    :cond_5
    iget p0, p0, Lcom/apple/android/music/model/PageModule;->trackChartViewItemCount:I

    .line 84
    .line 85
    div-int v1, v0, p0

    .line 86
    .line 87
    rem-int/2addr v0, p0

    .line 88
    if-lez v0, :cond_6

    .line 89
    .line 90
    add-int/2addr v1, v3

    .line 91
    :cond_6
    return v1

    .line 92
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getItemCount()I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    return p0

    .line 97
    :cond_8
    :goto_0
    return v1

    .line 98
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_a

    .line 105
    .line 106
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 107
    .line 108
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    return p0

    .line 113
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 114
    .line 115
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_b

    .line 120
    .line 121
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 122
    .line 123
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    return p0

    .line 128
    :cond_b
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 129
    .line 130
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    return p0
.end method

.method public getItemCountForPagination()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0

    .line 46
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    return p0
.end method

.method public getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {p0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0

    .line 33
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {p0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    return p0
.end method

.method public getKind()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/PageModule;->kind:I

    .line 2
    .line 3
    return p0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLinks()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMaxAge()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/PageModule;->maxAge:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getModuleType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->moduleType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlayActivityFeatureName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->moduleType:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    const-string v1, "RECENTLY_PLAYED"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string p0, "recently_played"

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const-string v0, "NEW_RELEASES"

    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/model/PageModule;->moduleType:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const-string p0, "new_releases"

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    const-string v0, "ARTIST_PLAYLISTS"

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/model/PageModule;->moduleType:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    const-string p0, "artist_playlist"

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_2
    const-string v0, "TODAYS_PLAYLISTS"

    .line 43
    .line 44
    iget-object v1, p0, Lcom/apple/android/music/model/PageModule;->moduleType:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    const-string p0, "days_playlist"

    .line 53
    .line 54
    return-object p0

    .line 55
    :cond_3
    const-string v0, "ALBUM_GROUPS"

    .line 56
    .line 57
    iget-object v1, p0, Lcom/apple/android/music/model/PageModule;->moduleType:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    const-string p0, "days_albums"

    .line 66
    .line 67
    return-object p0

    .line 68
    :cond_4
    const-string v0, "HEAVY_ROTATION"

    .line 69
    .line 70
    iget-object v1, p0, Lcom/apple/android/music/model/PageModule;->moduleType:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    const-string p0, "heavy_rotation"

    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_5
    const-string v0, "PERSONALIZED_MIX"

    .line 82
    .line 83
    iget-object v1, p0, Lcom/apple/android/music/model/PageModule;->moduleType:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_6

    .line 90
    .line 91
    const-string p0, "personalized_mix"

    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_6
    const-string v0, "MUSIC_RECO_MODULE"

    .line 95
    .line 96
    iget-object v1, p0, Lcom/apple/android/music/model/PageModule;->moduleType:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_7

    .line 103
    .line 104
    const-string p0, "music_recommendation"

    .line 105
    .line 106
    return-object p0

    .line 107
    :cond_7
    iget p0, p0, Lcom/apple/android/music/model/PageModule;->kind:I

    .line 108
    .line 109
    const/16 v0, 0x13c

    .line 110
    .line 111
    if-eq p0, v0, :cond_8

    .line 112
    .line 113
    const/4 p0, 0x0

    .line 114
    return-object p0

    .line 115
    :cond_8
    const-string p0, "flowcase"

    .line 116
    .line 117
    return-object p0
.end method

.method public getReason()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->reason:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRecoId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->recoId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRecoMetricsObject()Lcom/apple/android/music/model/RecoMetricsObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->recoMetricsObject:Lcom/apple/android/music/model/RecoMetricsObject;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRecommendedProfilesToSocialNetworks()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/PageModuleExtras;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->recommendedProfilesToSocialNetworks:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRoomUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->roomUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSecondaryImageUrl()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/model/PageModule;->kind:I

    .line 2
    .line 3
    const/16 v1, 0x13d

    .line 4
    .line 5
    if-ne v0, v1, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x1

    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    if-eq v0, v1, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    if-eq v0, v1, :cond_1

    .line 36
    .line 37
    const/4 v1, 0x5

    .line 38
    if-eq v0, v1, :cond_1

    .line 39
    .line 40
    const/16 v1, 0xe

    .line 41
    .line 42
    if-eq v0, v1, :cond_1

    .line 43
    .line 44
    const/16 v1, 0x1b

    .line 45
    .line 46
    if-eq v0, v1, :cond_0

    .line 47
    .line 48
    const/16 v1, 0x1e

    .line 49
    .line 50
    if-eq v0, v1, :cond_0

    .line 51
    .line 52
    const/16 v1, 0x2a

    .line 53
    .line 54
    if-eq v0, v1, :cond_1

    .line 55
    .line 56
    const/4 p0, 0x0

    .line 57
    return-object p0

    .line 58
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSecondaryImageUrl()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :cond_2
    invoke-super {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getSecondaryImageUrl()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method public getSecondarySubTitle()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    iget v2, p0, Lcom/apple/android/music/model/PageModule;->kind:I

    .line 20
    .line 21
    const/16 v3, 0x182

    .line 22
    .line 23
    if-ne v2, v3, :cond_2

    .line 24
    .line 25
    check-cast v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 26
    .line 27
    iget p0, v0, Lcom/apple/android/music/model/BaseContentItem;->contentType:I

    .line 28
    .line 29
    if-eq p0, v1, :cond_1

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    if-eq p0, v1, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    if-eq p0, v1, :cond_1

    .line 36
    .line 37
    const/16 v1, 0xe

    .line 38
    .line 39
    if-eq p0, v1, :cond_0

    .line 40
    .line 41
    const/16 v1, 0x2a

    .line 42
    .line 43
    if-eq p0, v1, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getSecondarySubTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :cond_2
    iget v0, p0, Lcom/apple/android/music/model/PageModule;->kind:I

    .line 61
    .line 62
    const/16 v1, 0x18a

    .line 63
    .line 64
    if-ne v0, v1, :cond_3

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getTag()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :cond_3
    const/4 p0, 0x0

    .line 72
    return-object p0
.end method

.method public getSectionName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->sectionName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSeparatorOverride()Lcom/apple/android/music/model/PageModule$SeparatorOverride;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->separatorOverride:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSourceItem()Lcom/apple/android/music/model/CollectionItemView;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    :cond_0
    return-object p0
.end method

.method public getStaticContentItems()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->staticContentItems:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->tag:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->tag:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_c

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    iget v2, p0, Lcom/apple/android/music/model/PageModule;->kind:I

    .line 33
    .line 34
    const/16 v3, 0x13d

    .line 35
    .line 36
    if-ne v2, v3, :cond_7

    .line 37
    .line 38
    move-object v2, v0

    .line 39
    check-cast v2, Lcom/apple/android/music/model/BaseContentItem;

    .line 40
    .line 41
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    const/4 v3, 0x6

    .line 46
    if-eq v0, v3, :cond_6

    .line 47
    .line 48
    const/16 v3, 0x1e

    .line 49
    .line 50
    if-eq v0, v3, :cond_4

    .line 51
    .line 52
    const/16 v3, 0x21

    .line 53
    .line 54
    if-eq v0, v3, :cond_2

    .line 55
    .line 56
    packed-switch v0, :pswitch_data_0

    .line 57
    .line 58
    .line 59
    goto/16 :goto_0

    .line 60
    .line 61
    :pswitch_0
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_b

    .line 66
    .line 67
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0

    .line 76
    :pswitch_1
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getShortDescription()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_1

    .line 81
    .line 82
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getShortDescription()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :cond_1
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    if-eqz v0, :cond_b

    .line 92
    .line 93
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :pswitch_2
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-eqz v0, :cond_b

    .line 107
    .line 108
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    if-eqz v0, :cond_b

    .line 122
    .line 123
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getTagline()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    if-eqz p0, :cond_3

    .line 132
    .line 133
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getTagline()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    return-object p0

    .line 142
    :cond_3
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0

    .line 151
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    if-eqz p0, :cond_5

    .line 156
    .line 157
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getTagline()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    if-eqz p0, :cond_5

    .line 166
    .line 167
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getTagline()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    return-object p0

    .line 176
    :cond_5
    check-cast v2, Lcom/apple/android/music/model/Movie;

    .line 177
    .line 178
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseShow;->getGenreName()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    return-object p0

    .line 183
    :cond_6
    check-cast v2, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 184
    .line 185
    invoke-virtual {v2}, Lcom/apple/android/music/model/ArtistCollectionItem;->getGenresList()Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-lez v0, :cond_b

    .line 194
    .line 195
    invoke-virtual {v2}, Lcom/apple/android/music/model/ArtistCollectionItem;->getGenresList()Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    check-cast p0, Lcom/apple/android/music/model/Link;

    .line 204
    .line 205
    invoke-virtual {p0}, Lcom/apple/android/music/model/Link;->getTitle()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    return-object p0

    .line 210
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentType()I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    const/16 v2, 0xb

    .line 215
    .line 216
    if-ne v0, v2, :cond_8

    .line 217
    .line 218
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 219
    .line 220
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 225
    .line 226
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getShortDescription()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    return-object p0

    .line 231
    :cond_8
    iget v0, p0, Lcom/apple/android/music/model/PageModule;->kind:I

    .line 232
    .line 233
    const/16 v2, 0x140

    .line 234
    .line 235
    if-ne v0, v2, :cond_9

    .line 236
    .line 237
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->tag:Ljava/lang/String;

    .line 238
    .line 239
    return-object p0

    .line 240
    :cond_9
    const/16 v2, 0x1e9

    .line 241
    .line 242
    if-ne v0, v2, :cond_b

    .line 243
    .line 244
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 245
    .line 246
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    instance-of v0, v0, Lcom/apple/android/music/model/RadioStation;

    .line 251
    .line 252
    if-eqz v0, :cond_b

    .line 253
    .line 254
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 255
    .line 256
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    check-cast v0, Lcom/apple/android/music/model/RadioStation;

    .line 261
    .line 262
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    if-eqz v2, :cond_b

    .line 267
    .line 268
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getTagline()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    if-eqz p0, :cond_a

    .line 277
    .line 278
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    :cond_a
    return-object p0

    .line 283
    :cond_b
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 284
    .line 285
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object p0

    .line 289
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 290
    .line 291
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    return-object p0

    .line 296
    :cond_c
    const/4 p0, 0x0

    .line 297
    return-object p0

    .line 298
    nop

    .line 299
    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public getTag()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->tag:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTimeStamp()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->timeStamp:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->title:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->title:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->label:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->label:Ljava/lang/String;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x0

    .line 34
    const/4 v2, 0x1

    .line 35
    if-ne v0, v2, :cond_3

    .line 36
    .line 37
    iget v0, p0, Lcom/apple/android/music/model/PageModule;->kind:I

    .line 38
    .line 39
    const/16 v2, 0x140

    .line 40
    .line 41
    if-ne v0, v2, :cond_2

    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->tag:Ljava/lang/String;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 53
    .line 54
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-ne v0, v2, :cond_4

    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast p0, Lcom/apple/android/music/model/Link;

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/model/Link;->getTitle()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->title:Ljava/lang/String;

    .line 81
    .line 82
    return-object p0
.end method

.method public getTotalItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0

    .line 46
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    return p0
.end method

.method public getTrackChartViewItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/PageModule;->trackChartViewItemCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getUberBgColor()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/PageModule;->uberBgColor:I

    .line 2
    .line 3
    return p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->url:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-ne v0, v2, :cond_1

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-ne v0, v2, :cond_2

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Lcom/apple/android/music/model/Link;

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/model/Link;->getUrl()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_2
    const/4 p0, 0x0

    .line 51
    return-object p0
.end method

.method public hasBackgroundColor()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/PageModule;->backgroundColor:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public isCompact()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/model/PageModule$DisplayType;->COMPACT:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lcom/apple/android/music/model/PageModule$DisplayType;->SMALL:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getItemCount()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x0

    .line 30
    if-lez v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0, v1}, Lcom/apple/android/music/model/PageModule;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    instance-of p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 37
    .line 38
    if-eqz p0, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return v1

    .line 42
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 43
    return p0
.end method

.method public isDividerVisible()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PageModule;->isDividerVisible:Z

    .line 2
    .line 3
    return p0
.end method

.method public isGroupedCollection()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->isGroupedCollectionItemDataSource()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public isGroupedCollectionItemDataSource()Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/model/PageModule;->isGroupedCollection:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget v0, p0, Lcom/apple/android/music/model/PageModule;->kind:I

    .line 8
    .line 9
    const/16 v2, 0x146

    .line 10
    .line 11
    const/16 v3, 0x9

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    if-eq v0, v2, :cond_4

    .line 15
    .line 16
    const/16 v2, 0x147

    .line 17
    .line 18
    if-eq v0, v2, :cond_3

    .line 19
    .line 20
    const/16 v2, 0x184

    .line 21
    .line 22
    if-eq v0, v2, :cond_1

    .line 23
    .line 24
    const/16 v2, 0x191

    .line 25
    .line 26
    if-eq v0, v2, :cond_4

    .line 27
    .line 28
    iput-boolean v4, p0, Lcom/apple/android/music/model/PageModule;->isGroupedCollection:Z

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-lez v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 50
    .line 51
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-ne v0, v3, :cond_2

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sget-object v2, Lcom/apple/android/music/model/PageModule$DisplayType;->COMPACT:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 62
    .line 63
    if-ne v0, v2, :cond_2

    .line 64
    .line 65
    move v4, v1

    .line 66
    :cond_2
    xor-int/lit8 v0, v4, 0x1

    .line 67
    .line 68
    iput-boolean v0, p0, Lcom/apple/android/music/model/PageModule;->isGroupedCollection:Z

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    iput-boolean v1, p0, Lcom/apple/android/music/model/PageModule;->isGroupedCollection:Z

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-lez v0, :cond_8

    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 93
    .line 94
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eq v0, v3, :cond_6

    .line 99
    .line 100
    const/4 v2, 0x3

    .line 101
    if-eq v0, v2, :cond_6

    .line 102
    .line 103
    const/4 v2, 0x4

    .line 104
    if-ne v0, v2, :cond_5

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_5
    move v0, v4

    .line 108
    goto :goto_1

    .line 109
    :cond_6
    :goto_0
    move v0, v1

    .line 110
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getDisplayType()Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    sget-object v3, Lcom/apple/android/music/model/PageModule$DisplayType;->EXPANDED:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 115
    .line 116
    if-ne v2, v3, :cond_7

    .line 117
    .line 118
    move v4, v1

    .line 119
    :cond_7
    if-eqz v0, :cond_8

    .line 120
    .line 121
    if-eqz v4, :cond_8

    .line 122
    .line 123
    iput-boolean v1, p0, Lcom/apple/android/music/model/PageModule;->isGroupedCollection:Z

    .line 124
    .line 125
    :cond_8
    :goto_2
    iget-boolean p0, p0, Lcom/apple/android/music/model/PageModule;->isGroupedCollection:Z

    .line 126
    .line 127
    return p0
.end method

.method public isHiddenOnSocialProfile()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PageModule;->isHidden:Z

    .line 2
    .line 3
    return p0
.end method

.method public isLinkExternal()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/model/PageModule;->isLinkExternal:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/apple/android/music/model/Link;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/model/Link;->isLinkExternal()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return v2

    .line 33
    :cond_1
    :goto_0
    return v1
.end method

.method public isPlayableContent()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPlayableContent()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0

    .line 24
    :cond_0
    return v2
.end method

.method public isUberImage()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PageModule;->isUberImage:Z

    .line 2
    .line 3
    return p0
.end method

.method public isUnavailableInAppleMusic()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PageModule;->unavailableInAppleMusic:Z

    .line 2
    .line 3
    return p0
.end method

.method public release()V
    .locals 0

    .line 1
    return-void
.end method

.method public removeItemAt(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v1, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->contentIdsToSkipForPagination:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {p0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public removeObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public removeOnPropertyChangedCallback(Landroidx/databinding/h$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setAlternateIds(Ljava/util/List;)V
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
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->alternateIds:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/PageModule;->backgroundColor:I

    .line 2
    .line 3
    return-void
.end method

.method public setBadge(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->badge:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCaption(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->setBadge(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setChildren(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/PageModule;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->children:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setContentIds(Ljava/util/List;)V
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
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->contentIds:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setContentItems(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 4
    .line 5
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/model/PageModule;->recoId:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/model/PageModule;->contentItems:Ljava/util/List;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/model/PageModule;->recoId:Ljava/lang/String;

    .line 30
    .line 31
    invoke-interface {v0, v1}, Lcom/apple/android/music/model/CollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void
.end method

.method public setContentType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/PageModule;->contentType:I

    .line 2
    .line 3
    return-void
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDividerVisible(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PageModule;->isDividerVisible:Z

    .line 2
    .line 3
    return-void
.end method

.method public setGroupedCollection(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PageModule;->isGroupedCollection:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHasExtraBackgroundColor(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PageModule;->hasExtraBackgroundColor:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHiddenOnSocialProfile(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PageModule;->isHidden:Z

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setImageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setKind(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/PageModule;->kind:I

    .line 2
    .line 3
    return-void
.end method

.method public setLabel(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLinkExternal(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PageModule;->isLinkExternal:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLinks(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->links:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setMaxAge(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/PageModule;->maxAge:J

    .line 2
    .line 3
    return-void
.end method

.method public setModuleType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->moduleType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setReason(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->reason:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRecoId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->recoId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRecoMetricsObject(Lcom/apple/android/music/model/RecoMetricsObject;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->recoMetricsObject:Lcom/apple/android/music/model/RecoMetricsObject;

    .line 2
    .line 3
    return-void
.end method

.method public setRecommendedProfilesToSocialNetworks(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/PageModuleExtras;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->recommendedProfilesToSocialNetworks:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public setRoomUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->roomUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSectionName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->sectionName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSeparatorOverride(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/model/PageModule$SeparatorOverride;->ADD:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule$SeparatorOverride;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->separatorOverride:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    sget-object v0, Lcom/apple/android/music/model/PageModule$SeparatorOverride;->HIDDEN:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule$SeparatorOverride;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->separatorOverride:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    sget-object v0, Lcom/apple/android/music/model/PageModule$SeparatorOverride;->HIDE:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule$SeparatorOverride;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->separatorOverride:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 46
    .line 47
    :cond_2
    return-void

    .line 48
    :cond_3
    sget-object p1, Lcom/apple/android/music/model/PageModule$SeparatorOverride;->NONE:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 49
    .line 50
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->separatorOverride:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 51
    .line 52
    return-void
.end method

.method public setStaticContentItems(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->staticContentItems:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public setTag(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->tag:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTimeStamp(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->timeStamp:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTrackChartViewItemCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/PageModule;->trackChartViewItemCount:I

    .line 2
    .line 3
    return-void
.end method

.method public setUberBgColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/PageModule;->uberBgColor:I

    .line 2
    .line 3
    return-void
.end method

.method public setUberImage(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PageModule;->isUberImage:Z

    .line 2
    .line 3
    return-void
.end method

.method public setUnavailableInAppleMusic(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PageModule;->unavailableInAppleMusic:Z

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setViewDisplayType(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/model/PageModule$DisplayType;->COMPACT:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule$DisplayType;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->viewDisplayType:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    sget-object v0, Lcom/apple/android/music/model/PageModule$DisplayType;->EXPANDED:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule$DisplayType;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->viewDisplayType:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    sget-object v0, Lcom/apple/android/music/model/PageModule$DisplayType;->LARGE:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule$DisplayType;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->viewDisplayType:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    sget-object v0, Lcom/apple/android/music/model/PageModule$DisplayType;->SMALL:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule$DisplayType;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    iput-object v0, p0, Lcom/apple/android/music/model/PageModule;->viewDisplayType:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 61
    .line 62
    :cond_3
    return-void

    .line 63
    :cond_4
    sget-object p1, Lcom/apple/android/music/model/PageModule$DisplayType;->NONE:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 64
    .line 65
    iput-object p1, p0, Lcom/apple/android/music/model/PageModule;->viewDisplayType:Lcom/apple/android/music/model/PageModule$DisplayType;

    .line 66
    .line 67
    return-void
.end method
