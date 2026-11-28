.class public Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private albums:Lcom/auraudio/music/smartplayer/meta/Album;

.field private audioItemsAudioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field private filsitems:Ljava/io/File;

.field private isPinyin:Z

.field private mSmbFileInfo:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

.field private name:Ljava/lang/String;

.field public obj:Ljava/lang/Object;

.field private sortLetters:Ljava/lang/String;

.field private sortString:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->isPinyin:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getAudioItemsAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->audioItemsAudioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFilsitems()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->filsitems:Ljava/io/File;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getObj()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->obj:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSmbFile()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->mSmbFileInfo:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSortLetters()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->sortLetters:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAudioItemsAudioItem(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->audioItemsAudioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-void
.end method

.method public setFilsitems(Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->filsitems:Ljava/io/File;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setObj(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->obj:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setSmbFile(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->mSmbFileInfo:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 2
    .line 3
    return-void
.end method

.method public setSortLetters(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->sortLetters:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSortString(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->sortString:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
