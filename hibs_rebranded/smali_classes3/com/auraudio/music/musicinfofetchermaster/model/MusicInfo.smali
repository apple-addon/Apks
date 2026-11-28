.class public Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final NULL:Ljava/lang/String;

.field private albumName:Ljava/lang/String;

.field public albumNameSearch:Ljava/lang/String;

.field private fakeUrlList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private fetchId:Ljava/lang/String;

.field public fromWhere:Ljava/lang/String;

.field private hasLocal:Z

.field private imgUrl:Ljava/lang/String;

.field private localPath:Ljava/lang/String;

.field private lrc:Ljava/lang/String;

.field private lrcPath:Ljava/lang/String;

.field private lrcUrl:Ljava/lang/String;

.field private musicId:Ljava/lang/String;

.field private musicName:Ljava/lang/String;

.field public musicNameSearch:Ljava/lang/String;

.field public onlyLocal:Z

.field private searchKey:Ljava/lang/String;

.field private singer:Ljava/lang/String;

.field public singerNameSearch:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    const-string v0, "search_option_null"

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->NULL:Ljava/lang/String;

    .line 23
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fakeUrlList:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "search_option_null"

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->NULL:Ljava/lang/String;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fakeUrlList:Ljava/util/List;

    .line 4
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->imgUrl:Ljava/lang/String;

    .line 5
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicName:Ljava/lang/String;

    .line 6
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singer:Ljava/lang/String;

    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumName:Ljava/lang/String;

    .line 8
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicId:Ljava/lang/String;

    .line 9
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrc:Ljava/lang/String;

    .line 10
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrcPath:Ljava/lang/String;

    .line 11
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->localPath:Ljava/lang/String;

    .line 12
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->createStringArrayList()Ljava/util/ArrayList;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fakeUrlList:Ljava/util/List;

    .line 14
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->searchKey:Ljava/lang/String;

    .line 15
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->onlyLocal:Z

    .line 16
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    iput-boolean v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->hasLocal:Z

    .line 17
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicNameSearch:Ljava/lang/String;

    .line 18
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 19
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 20
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fromWhere:Ljava/lang/String;

    return-void
.end method

.method private checkEquals(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    .line 1
    const-string v0, "Default"

    invoke-direct {p0, v0, p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method private checkEquals(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    const/4 p1, 0x1

    if-nez p2, :cond_0

    if-eqz p3, :cond_2

    :goto_0
    const/4 p2, 0x1

    goto :goto_1

    :cond_0
    if-nez p3, :cond_1

    goto :goto_0

    .line 2
    :cond_1
    invoke-virtual {p2, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_0

    :cond_2
    const/4 p2, 0x0

    :goto_1
    xor-int/2addr p1, p2

    return p1
.end method

.method public static getFilePath(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "audio-meta-file://"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/16 v0, 0x12

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :cond_0
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-lez v0, :cond_1

    .line 28
    .line 29
    const/16 v0, 0x23

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const/4 v1, -0x1

    .line 36
    if-le v0, v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-ge v0, v1, :cond_1

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    :cond_1
    return-object p0
.end method

.method public static getMusicIdForPath(Lcom/auraudio/music/smartplayer/model/ItemModel;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mFromeWhere:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mFromeWhere:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, "#"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 49
    .line 50
    :goto_0
    return-object p0
.end method


# virtual methods
.method public addFakeUrl(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fakeUrlList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public copyOf()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicName:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setMusicName(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicId:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setMusicId(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singer:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setSinger(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->imgUrl:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setImgUrl(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumName:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setAlbumName(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFetchId(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->localPath:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setLocalPath(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrc:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setLrc(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->searchKey:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setSearchKey(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrcPath:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setLrcPath(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fakeUrlList:Ljava/util/List;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFakeUrlList(Ljava/util/List;)V

    .line 59
    .line 60
    .line 61
    iget-boolean v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->hasLocal:Z

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setHasLocal(Z)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicNameSearch:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setMusicNameSearch(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setSingerNameSearch(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setAlbumNameSearch(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fromWhere:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFromWhere(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    return-object v0
.end method

.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public equals(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Z
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->imgUrl:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "imgUrl"

    .line 12
    .line 13
    invoke-direct {p0, v2, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    return v0

    .line 20
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicNameSearch()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicNameSearch()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "searchMusicName"

    .line 29
    .line 30
    invoke-direct {p0, v2, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    return v0

    .line 37
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSingerNameSearch()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v2, "singerNameSearch"

    .line 44
    .line 45
    invoke-direct {p0, v2, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_3

    .line 50
    .line 51
    return v0

    .line 52
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getAlbumNameSearch()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    const-string v2, "albumNameSearch"

    .line 59
    .line 60
    invoke-direct {p0, v2, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    return v0

    .line 67
    :cond_4
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v2, "getFetchId"

    .line 76
    .line 77
    invoke-direct {p0, v2, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_5

    .line 82
    .line 83
    return v0

    .line 84
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fakeUrlList:Ljava/util/List;

    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFakeUrlList()Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_6

    .line 95
    .line 96
    return v0

    .line 97
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrcPath:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrcPath()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_7

    .line 108
    .line 109
    return v0

    .line 110
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrc:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrc()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-nez v0, :cond_8

    .line 121
    .line 122
    return v0

    .line 123
    :cond_8
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->localPath:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-nez v0, :cond_9

    .line 134
    .line 135
    return v0

    .line 136
    :cond_9
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicName()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicName()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-nez v0, :cond_a

    .line 149
    .line 150
    return v0

    .line 151
    :cond_a
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singer:Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSinger()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_b

    .line 162
    .line 163
    return v0

    .line 164
    :cond_b
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumName:Ljava/lang/String;

    .line 165
    .line 166
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getAlbumName()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    if-nez v0, :cond_c

    .line 175
    .line 176
    return v0

    .line 177
    :cond_c
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSearchKey()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSearchKey()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_d

    .line 190
    .line 191
    return v0

    .line 192
    :cond_d
    iget-boolean v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->hasLocal:Z

    .line 193
    .line 194
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->isHasLocal()Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    const-string v2, "hasLocal"

    .line 207
    .line 208
    invoke-direct {p0, v2, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-nez v0, :cond_e

    .line 213
    .line 214
    return v0

    .line 215
    :cond_e
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicId:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    const-string v2, "musicId"

    .line 222
    .line 223
    invoke-direct {p0, v2, v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    if-nez v0, :cond_f

    .line 228
    .line 229
    return v0

    .line 230
    :cond_f
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fromWhere:Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFromWhere()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    const-string v1, "fromWhere"

    .line 237
    .line 238
    invoke-direct {p0, v1, v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->checkEquals(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    return p1
.end method

.method public getAlbumName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAlbumNameSearch()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "\u672a\u77e5"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 20
    .line 21
    const-string v1, "Unknown"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 31
    .line 32
    const-string v1, "search_option_null"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    const-string v0, ""

    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumName:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 46
    .line 47
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 48
    .line 49
    return-object v0
.end method

.method public getFakeUrlList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fakeUrlList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFetchId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicId:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LH5/e;->f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v1, v0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    iget-object v0, v0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 33
    .line 34
    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicId:Ljava/lang/String;

    .line 38
    .line 39
    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 40
    .line 41
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 42
    .line 43
    return-object v0
.end method

.method public getFromWhere()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fromWhere:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImgUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->imgUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLocalPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->localPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLrc()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrc:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLrcPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrcPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLrcUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrcUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLyricSavePathForFirst()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "audio-meta-file://"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/16 v1, 0x12

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFromWhere()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const-string v2, ".lrc"

    .line 28
    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFromWhere()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v3, LO5/f;->d:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    new-instance v1, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, "#"

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    :goto_0
    return-object v0
.end method

.method public getLyricSavepathForSecond(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLyricSavePathForFirst()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "/"

    .line 6
    .line 7
    const-string v2, "#"

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    sget-object p1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p1}, LO5/f;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string p1, ".lrc"

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    return-object p1
.end method

.method public getMusicId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMusicName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMusicNameSearch()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicNameSearch:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicName:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicNameSearch:Ljava/lang/String;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicNameSearch:Ljava/lang/String;

    .line 15
    .line 16
    const-string v1, "search_option_null"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const-string v0, ""

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicNameSearch:Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getSearchKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->searchKey:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicName:Ljava/lang/String;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->searchKey:Ljava/lang/String;

    .line 13
    .line 14
    :goto_0
    return-object v0
.end method

.method public getSinger()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singer:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSingerNameSearch()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "\u672a\u77e5"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "Unknown"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 35
    .line 36
    const-string v1, "search_option_null"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    const-string v0, ""

    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singer:Ljava/lang/String;

    .line 48
    .line 49
    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 50
    .line 51
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 52
    .line 53
    return-object v0
.end method

.method public isHasLocal()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->hasLocal:Z

    .line 2
    .line 3
    return v0
.end method

.method public isUselessUrl(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fakeUrlList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onlyLocal()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->onlyLocal:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicId:Ljava/lang/String;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public searchCondition()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "musicName = "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, ",singer = "

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSinger()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, ",searchMusicName = "

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->searchMusicName()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method

.method public searchMusicName()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSearchKey()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicName:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public setAlbumName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setAlbumNameSearch(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, "search_option_null"

    .line 8
    .line 9
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public setFakeUrlList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fakeUrlList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setFetchId(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public setFromWhere(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fromWhere:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHasLocal(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->hasLocal:Z

    .line 2
    .line 3
    return-void
.end method

.method public setImgUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->imgUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLocalPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->localPath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLrc(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrc:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLrcPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrcPath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLrcUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrcUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMusicId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMusicName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMusicNameSearch(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, "search_option_null"

    .line 8
    .line 9
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicNameSearch:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public setSearchKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->searchKey:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSinger(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singer:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSingerNameSearch(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, "search_option_null"

    .line 8
    .line 9
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "MusicInfo{imgUrl=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->imgUrl:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x27

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, ", musicName=\'"

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicName:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, ", singer=\'"

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singer:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v2, ", albumName=\'"

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumName:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v2, ", musicId=\'"

    .line 61
    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicId:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v2, ", lrc=\'"

    .line 74
    .line 75
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrc:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v2, ", lrcPath=\'"

    .line 87
    .line 88
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrcPath:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v2, ", localPath=\'"

    .line 100
    .line 101
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->localPath:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string v2, ", fetchId=\'"

    .line 113
    .line 114
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string v2, ", fakeUrlList="

    .line 126
    .line 127
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fakeUrlList:Ljava/util/List;

    .line 131
    .line 132
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v2, ", searchKey=\'"

    .line 136
    .line 137
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->searchKey:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string v2, ", onlyLocal="

    .line 149
    .line 150
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    iget-boolean v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->onlyLocal:Z

    .line 154
    .line 155
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string v2, ", hasLocal="

    .line 159
    .line 160
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    iget-boolean v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->hasLocal:Z

    .line 164
    .line 165
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    const-string v2, ", musicNameSearch=\'"

    .line 169
    .line 170
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicNameSearch:Ljava/lang/String;

    .line 174
    .line 175
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string v2, ", singerNameSearch=\'"

    .line 182
    .line 183
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 187
    .line 188
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    const-string v2, ", albumNameSearch=\'"

    .line 195
    .line 196
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    const-string v2, ", fromewhere=\'"

    .line 208
    .line 209
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    iget-object v2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fromWhere:Ljava/lang/String;

    .line 213
    .line 214
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    const/16 v1, 0x7d

    .line 221
    .line 222
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    return-object v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->imgUrl:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicName:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singer:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumName:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicId:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrc:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->lrcPath:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->localPath:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fetchId:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fakeUrlList:Ljava/util/List;

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeStringList(Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->searchKey:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-boolean p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->onlyLocal:Z

    .line 57
    .line 58
    int-to-byte p2, p2

    .line 59
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 60
    .line 61
    .line 62
    iget-boolean p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->hasLocal:Z

    .line 63
    .line 64
    int-to-byte p2, p2

    .line 65
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 66
    .line 67
    .line 68
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->musicNameSearch:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->singerNameSearch:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->albumNameSearch:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->fromWhere:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method
