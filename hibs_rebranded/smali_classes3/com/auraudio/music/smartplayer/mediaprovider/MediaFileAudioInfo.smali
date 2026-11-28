.class public Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;,
        Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;,
        Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$ParseException;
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
.field public error:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;

.field public mFile2Audio:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;",
            ">;"
        }
    .end annotation
.end field

.field public mFileAudioList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;",
            ">;"
        }
    .end annotation
.end field

.field public mIndex2Audio:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;",
            ">;",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mFile2Audio:Landroid/util/SparseArray;

    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    return-void
.end method

.method public constructor <init>(Landroid/util/SparseArray;Landroid/util/SparseArray;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;",
            ">;",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;",
            ")V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mFile2Audio:Landroid/util/SparseArray;

    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 7
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->error:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;",
            ">;",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;",
            ">;",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mFileAudioList:Ljava/util/List;

    .line 10
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mFile2Audio:Landroid/util/SparseArray;

    .line 11
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "MediaFileAudioInfo{mFileAudioList="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mFileAudioList:Ljava/util/List;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", mFile2Audio="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mFile2Audio:Landroid/util/SparseArray;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", mIndex2Audio="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", error="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->error:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const/16 v1, 0x7d

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method
