.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CacheInfo"
.end annotation


# instance fields
.field audioDatas:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

.field fileDatas:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;>;"
        }
    .end annotation
.end field

.field mPath:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Ljava/lang/String;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->mPath:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->fileDatas:Ljava/util/Map;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public setAudioDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->audioDatas:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 2
    .line 3
    return-void
.end method
