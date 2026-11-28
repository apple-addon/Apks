.class public Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;
    }
.end annotation


# static fields
.field private static mFileSort:Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;

.field private static mSortFile:Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance(Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;)Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->mSortFile:Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->mSortFile:Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    .line 11
    .line 12
    :cond_0
    if-eqz p0, :cond_1

    .line 13
    .line 14
    sput-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->mFileSort:Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;

    .line 15
    .line 16
    :cond_1
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->mSortFile:Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    .line 17
    .line 18
    return-object p0
.end method


# virtual methods
.method public getFileToSort(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->mFileSort:Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;->getFileToSort(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1
.end method

.method public getFileUrisToSort(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->mFileSort:Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;->getFileUrisToSort(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1
.end method
