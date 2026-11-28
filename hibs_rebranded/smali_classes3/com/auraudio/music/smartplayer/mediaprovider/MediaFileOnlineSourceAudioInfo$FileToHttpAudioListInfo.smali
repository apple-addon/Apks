.class public Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "FileToHttpAudioListInfo"
.end annotation


# instance fields
.field public index:I

.field public mFile2Audio:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;->index:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;->mFile2Audio:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method
