.class public Lcom/auraudio/music/smartplayer/sort/AudioLengthSortDESCPolicy;
.super Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public StringToAscII3(Ljava/lang/String;)J
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->StringToAscII3(Ljava/lang/String;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public compare(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 3

    .line 1
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    int-to-long v0, p1

    .line 2
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    int-to-long p1, p1

    cmp-long v2, v0, p1

    if-nez v2, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    cmp-long v2, p1, v0

    if-lez v2, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, -0x1

    :goto_0
    return p1
.end method

.method public compare(Ljava/lang/String;Ljava/lang/String;)I
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public getKeyForSort(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 0

    const/16 p1, 0x32

    return p1
.end method

.method public getPositionForSectionInSpecialSort(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public getSectionsInSpecialSort()[Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
