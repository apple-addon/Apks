.class public Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;
    }
.end annotation


# static fields
.field public static cueFileTypeToExtension:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public mFile2Audio:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;",
            ">;"
        }
    .end annotation
.end field

.field public mFileAudioList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;",
            ">;"
        }
    .end annotation
.end field

.field public mIndex2Audio:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 7
    .line 8
    const-string v1, "WAVE"

    .line 9
    .line 10
    const-string v2, "wav"

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 16
    .line 17
    const-string v1, "MP3"

    .line 18
    .line 19
    const-string v2, "mp3"

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 25
    .line 26
    const-string v1, "BINARY"

    .line 27
    .line 28
    const-string v2, "bin"

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 34
    .line 35
    const-string v1, "FLAC"

    .line 36
    .line 37
    const-string v2, "flac"

    .line 38
    .line 39
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public constructor <init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;",
            ">;",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;->mFile2Audio:Landroid/util/SparseArray;

    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;",
            ">;",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;",
            ">;",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;->mFileAudioList:Ljava/util/List;

    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;->mFile2Audio:Landroid/util/SparseArray;

    .line 7
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    return-void
.end method
