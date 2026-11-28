.class public Lcom/auraudio/subsonicapi/entity/User;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public adminRole:Z

.field public commentRole:Z

.field public coverArtRole:Z

.field public downloadRole:Z

.field public email:Ljava/lang/String;

.field folderList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation runtime Lv3/x;
        value = "folder"
    .end annotation
.end field

.field public jukeboxRole:Z

.field public playlistRole:Z

.field public podcastRole:Z

.field public scrobblingEnabled:Z

.field public settingsRole:Z

.field public shareRole:Z

.field public streamRole:Z

.field public uploadRole:Z

.field public username:Ljava/lang/String;

.field public videoConverstionRole:Z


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
    iput-boolean v0, p0, Lcom/auraudio/subsonicapi/entity/User;->settingsRole:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/subsonicapi/entity/User;->downloadRole:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/auraudio/subsonicapi/entity/User;->uploadRole:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/auraudio/subsonicapi/entity/User;->playlistRole:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/auraudio/subsonicapi/entity/User;->coverArtRole:Z

    .line 14
    .line 15
    iput-boolean v0, p0, Lcom/auraudio/subsonicapi/entity/User;->commentRole:Z

    .line 16
    .line 17
    iput-boolean v0, p0, Lcom/auraudio/subsonicapi/entity/User;->podcastRole:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/auraudio/subsonicapi/entity/User;->streamRole:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Lcom/auraudio/subsonicapi/entity/User;->jukeboxRole:Z

    .line 22
    .line 23
    iput-boolean v0, p0, Lcom/auraudio/subsonicapi/entity/User;->shareRole:Z

    .line 24
    .line 25
    iput-boolean v0, p0, Lcom/auraudio/subsonicapi/entity/User;->videoConverstionRole:Z

    .line 26
    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/subsonicapi/entity/User;->folderList:Ljava/util/List;

    .line 33
    .line 34
    return-void
.end method
