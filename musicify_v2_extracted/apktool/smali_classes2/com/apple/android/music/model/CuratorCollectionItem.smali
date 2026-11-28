.class public Lcom/apple/android/music/model/CuratorCollectionItem;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"


# instance fields
.field private following:Z

.field private posts:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasSocialPosts"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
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
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public getShortDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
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

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public hasSocialPosts()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/CuratorCollectionItem;->posts:Z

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
    iget-boolean p0, p0, Lcom/apple/android/music/model/CuratorCollectionItem;->following:Z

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
    iput-boolean p1, p0, Lcom/apple/android/music/model/CuratorCollectionItem;->following:Z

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
