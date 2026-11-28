.class public Lcom/apple/android/music/model/RadioShow;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/ItemWrapper;


# instance fields
.field private allowRequests:Z

.field private artworkUrl:Ljava/lang/String;

.field private captionPrefix:Ljava/lang/String;

.field private curatorId:Ljava/lang/String;

.field private description:Ljava/lang/String;

.field private endTime:Ljava/util/Date;

.field protected heroArtworkUrl:Ljava/lang/String;

.field private nextStartTime:Ljava/util/Date;

.field private secondarySubtitle:Ljava/lang/String;

.field private showHost:Ljava/lang/String;

.field private showcaseTimeCaption:Ljava/lang/String;

.field private startTime:Ljava/util/Date;

.field protected station:Lcom/apple/android/music/model/CollectionItemView;

.field private subTitle:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "subTitle"
    .end annotation
.end field

.field private subtitle:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "subtitle"
    .end annotation
.end field

.field private title:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 4
    .line 5
    .line 6
    const-string v0, ""

    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/model/RadioShow;->captionPrefix:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/model/RadioShow;->secondarySubtitle:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/model/RadioShow;->showcaseTimeCaption:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method

.method private setHeroArtworkUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->heroArtworkUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public getArtworkUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->artworkUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCaption()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/RadioShow;->startTime:Ljava/util/Date;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/model/RadioShow;->endTime:Ljava/util/Date;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/model/RadioShow;->captionPrefix:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->showcaseTimeCaption:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_0
    const-string p0, ""

    .line 30
    .line 31
    return-object p0
.end method

.method public getCuratorId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->curatorId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getEndTime()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->endTime:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getHeroArtworkUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->heroArtworkUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getImageUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioShow;->getArtworkUrl()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public varargs getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioShow;->getImageUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getNextStartTime()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->nextStartTime:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSecondarySubTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/RadioShow;->secondarySubtitle:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->secondarySubtitle:Ljava/lang/String;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioShow;->getCaption()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getShowHost()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->showHost:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShowcaseSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSourceItem()Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/RadioShow;->station:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    return-object p0
.end method

.method public getStartTime()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->startTime:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/RadioShow;->subTitle:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/RadioShow;->subtitle:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->subtitle:Ljava/lang/String;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->showHost:Ljava/lang/String;

    .line 20
    .line 21
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioShow;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isAllowRequests()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/RadioShow;->allowRequests:Z

    .line 2
    .line 3
    return p0
.end method

.method public isDownloaded()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isExplicit()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isInLibrary()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public setAllowRequests(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/RadioShow;->allowRequests:Z

    .line 2
    .line 3
    return-void
.end method

.method public setArtworkUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->artworkUrl:Ljava/lang/String;

    .line 2
    .line 3
    const/16 p1, 0x1d

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setCaptionPrefix(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->captionPrefix:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCuratorId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->curatorId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->description:Ljava/lang/String;

    .line 2
    .line 3
    const/16 p1, 0x6c

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setEndTime(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->endTime:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setSecondarySubtitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->secondarySubtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setShowHost(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->showHost:Ljava/lang/String;

    .line 2
    .line 3
    const/16 p1, 0x1a7

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setShowcaseShow(Lcom/apple/android/music/model/RadioShow;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/RadioShow;->setTitle(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getCuratorId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/RadioShow;->setCuratorId(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getDescription()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/RadioShow;->setDescription(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getArtworkUrl()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/RadioShow;->setArtworkUrl(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtworkBGColor()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkBGColor(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getShowHost()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/RadioShow;->setShowHost(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getHeroArtworkUrl()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/RadioShow;->setHeroArtworkUrl(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getArtworkUrl()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getStartTime()Ljava/util/Date;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/RadioShow;->setStartTime(Ljava/util/Date;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getEndTime()Ljava/util/Date;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/RadioShow;->setEndTime(Ljava/util/Date;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getShowcaseSubtitle()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/RadioShow;->setSubTitle(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, p2}, Lcom/apple/android/music/model/RadioShow;->setShowcaseTimeCaption(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Landroidx/databinding/a;->notifyChange()V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public setShowcaseTimeCaption(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->showcaseTimeCaption:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStartTime(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->startTime:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setStation(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->station:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/RadioShow;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->subtitle:Ljava/lang/String;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->subTitle:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioShow;->title:Ljava/lang/String;

    .line 2
    .line 3
    const/16 p1, 0x1b9

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
