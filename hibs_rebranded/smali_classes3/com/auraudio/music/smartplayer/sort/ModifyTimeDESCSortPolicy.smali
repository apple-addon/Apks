.class public Lcom/auraudio/music/smartplayer/sort/ModifyTimeDESCSortPolicy;
.super Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;
.source "SourceFile"


# instance fields
.field public final ADJUST_NUM_LETTER:I

.field public final ADJUST_NUM_NUMBER:I

.field public final ADJUST_NUM_SYMBOL:I

.field public final ADJUST_NUM_WORDS:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/sort/ModifyTimeDESCSortPolicy;->ADJUST_NUM_LETTER:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/sort/ModifyTimeDESCSortPolicy;->ADJUST_NUM_WORDS:I

    .line 8
    .line 9
    const/16 v0, 0x3c

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/smartplayer/sort/ModifyTimeDESCSortPolicy;->ADJUST_NUM_NUMBER:I

    .line 12
    .line 13
    const/16 v0, 0x14

    .line 14
    .line 15
    iput v0, p0, Lcom/auraudio/music/smartplayer/sort/ModifyTimeDESCSortPolicy;->ADJUST_NUM_SYMBOL:I

    .line 16
    .line 17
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
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 2
    iget-wide p1, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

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
