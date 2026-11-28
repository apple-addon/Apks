.class public Lcom/apple/android/music/model/Editor;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/Editor$BrandType;
    }
.end annotation


# instance fields
.field private brandType:Lcom/apple/android/music/model/Editor$BrandType;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/BrandTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "iTunesBrandType"
    .end annotation
.end field

.field private broadcastLocation:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "broadcastLocation"
    .end annotation
.end field

.field private endTime:Ljava/util/Date;

.field private following:Z

.field private hasSocialPosts:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasSocialPosts"
    .end annotation
.end field

.field private playlistIds:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ContentIdAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "playlistIds"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private shortName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "shortName"
    .end annotation
.end field

.field private showHostName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "showHostName"
    .end annotation
.end field

.field private startTime:Ljava/util/Date;

.field private subTitle:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/model/Editor;->playlistIds:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getBrandType()Lcom/apple/android/music/model/Editor$BrandType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Editor;->brandType:Lcom/apple/android/music/model/Editor$BrandType;

    .line 2
    .line 3
    return-object p0
.end method

.method public getBroadcastLocation()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Editor;->broadcastLocation:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCaption()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getStandardNotes()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string p0, ""

    .line 11
    .line 12
    return-object p0
.end method

.method public getEndTime()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Editor;->endTime:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getNotes()Lcom/apple/android/music/model/Notes;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistIds()Ljava/util/List;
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
    iget-object p0, p0, Lcom/apple/android/music/model/Editor;->playlistIds:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShortName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Editor;->shortName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStartTime()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Editor;->startTime:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/Editor;->subTitle:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/Editor;->brandType:Lcom/apple/android/music/model/Editor$BrandType;

    .line 7
    .line 8
    sget-object v1, Lcom/apple/android/music/model/Editor$BrandType;->SHOW:Lcom/apple/android/music/model/Editor$BrandType;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-ne v0, v1, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/model/Editor;->getBroadcastLocation()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/model/Editor;->getBroadcastLocation()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/model/Editor;->showHostName:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_2
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_4

    .line 34
    .line 35
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_3
    sget-object v1, Lcom/apple/android/music/model/Editor$BrandType;->CURATOR:Lcom/apple/android/music/model/Editor$BrandType;

    .line 41
    .line 42
    if-ne v0, v1, :cond_4

    .line 43
    .line 44
    return-object v2

    .line 45
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 46
    .line 47
    if-eqz p0, :cond_5

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_5
    return-object v2
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/Editor;->brandType:Lcom/apple/android/music/model/Editor$BrandType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/model/Editor$BrandType;->SHOW:Lcom/apple/android/music/model/Editor$BrandType;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v1, Lcom/apple/android/music/model/Editor$BrandType;->GENRE:Lcom/apple/android/music/model/Editor$BrandType;

    .line 8
    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/Editor;->getShortName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/model/Editor;->getShortName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_1
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public hasSocialPosts()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Editor;->hasSocialPosts:Z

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

.method public isFollowing()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Editor;->following:Z

    .line 2
    .line 3
    return p0
.end method

.method public isInLibrary()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public setFollowing(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/Editor;->following:Z

    .line 2
    .line 3
    const/16 p1, 0x90

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Editor;->subTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
