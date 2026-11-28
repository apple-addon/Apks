.class public Lcom/apple/android/music/model/SearchHint;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/CollectionItemView;


# instance fields
.field private displayTerm:Ljava/lang/String;

.field private entity:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        alternate = {
            "hintsEntity"
        }
        value = "entity"
    .end annotation
.end field

.field private isDividerVisible:Z

.field private isPersonalized:Z

.field private priority:Ljava/lang/String;

.field private searchTerm:Ljava/lang/String;

.field private term:Ljava/lang/String;

.field private url:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 7
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/model/SearchHint;->searchTerm:Ljava/lang/String;

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/model/SearchHint;->displayTerm:Ljava/lang/String;

    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/model/SearchHint;->isDividerVisible:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 2
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/model/SearchHint;->searchTerm:Ljava/lang/String;

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/apple/android/music/model/SearchHint;->isDividerVisible:Z

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/model/SearchHint;->term:Ljava/lang/String;

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/model/SearchHint;->displayTerm:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/model/SearchHint;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    return v0

    .line 10
    :cond_1
    check-cast p1, Lcom/apple/android/music/model/SearchHint;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/model/SearchHint;->getSearchTerm()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/model/SearchHint;->getDisplayTerm()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    goto :goto_0

    .line 27
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/model/SearchHint;->getSearchTerm()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/SearchHint;->getSearchTerm()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/model/SearchHint;->getDisplayTerm()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    goto :goto_1

    .line 46
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/model/SearchHint;->getSearchTerm()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    :goto_1
    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/model/SearchHint;->entity:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/model/SearchHint;->getHintsEntity()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_4

    .line 67
    .line 68
    const/4 p0, 0x1

    .line 69
    return p0

    .line 70
    :cond_4
    return v0
.end method

.method public getCollectionPersistentId()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0x16

    .line 2
    .line 3
    return p0
.end method

.method public getDisplayTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SearchHint;->displayTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getHintsEntity()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SearchHint;->entity:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getLikeState()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getPersistentId()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPriority()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SearchHint;->priority:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getProgress()F
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SearchHint;->searchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShortDescription()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SearchHint;->entity:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SearchHint;->term:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/SearchHint;->getDisplayTerm()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/SearchHint;->getDisplayTerm()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/SearchHint;->getSearchTerm()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/model/SearchHint;->searchTerm:Ljava/lang/String;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_1
    const-string p0, ""

    .line 22
    .line 23
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SearchHint;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isDividerVisible()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/SearchHint;->isDividerVisible:Z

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

.method public isPersonalized()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/SearchHint;->isPersonalized:Z

    .line 2
    .line 3
    return p0
.end method

.method public setDisplayTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SearchHint;->displayTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDividerVisible(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/SearchHint;->isDividerVisible:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDownloaded(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setHintsEntity(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SearchHint;->entity:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setImageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setInLibrary(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setPriority(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SearchHint;->priority:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setProgress(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SearchHint;->term:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SearchHint;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
