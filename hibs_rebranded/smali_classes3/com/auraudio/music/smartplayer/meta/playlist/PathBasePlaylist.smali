.class public abstract Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;
.super Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;,
        Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;,
        Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$IAsyncPlayEvent;
    }
.end annotation


# static fields
.field public static final CUE_PRASE_ERROR:I = 0x1

.field public static final LC_CUE_SUFFIX:Ljava/lang/String; = ".cue"

.field public static final LC_ISO_SUFFIX:Ljava/lang/String; = ".iso"

.field public static final NO_ERROR:I = 0x0

.field public static final NPL_COMMAND_ASYNC_PLAY:I = 0x5

.field public static final NPL_COMMAND_BASE:I = 0x4

.field public static final TAG:Ljava/lang/String; = "PathBasePlaylist"

.field public static final UC_CUE_SUFFIX:Ljava/lang/String; = ".CUE"

.field public static final UC_ISO_SUFFIX:Ljava/lang/String; = ".ISO"

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field protected cueFileTypeToExtension:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected mAliaNameList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected mDefNameList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected mFile2Item:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;",
            ">;>;"
        }
    .end annotation
.end field

.field protected mIndex2FileAudio:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;",
            ">;"
        }
    .end annotation
.end field

.field protected mName:Ljava/lang/String;

.field protected mPlayedAudioCount:I

.field protected mPosition:I

.field protected mUriList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected size:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 1
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZ)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;",
            "ZZ)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;Z)V

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    .line 6
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 7
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 8
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 9
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 10
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPlayedAudioCount:I

    .line 11
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mDefNameList:Ljava/util/List;

    .line 12
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mAliaNameList:Ljava/util/List;

    if-eqz p1, :cond_2

    .line 13
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p3

    if-eqz p3, :cond_2

    .line 14
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mName:Ljava/lang/String;

    .line 15
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "WAVE"

    const-string p3, "wav"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "MP3"

    const-string p3, "mp3"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "BINARY"

    const-string p3, "bin"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "FLAC"

    const-string p3, "flac"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->preProcessFiles()V

    if-eqz p4, :cond_1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    .line 21
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->sortAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;)V

    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->forceSort()V

    :cond_1
    :goto_0
    return-void

    .line 23
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Playlist name is null or items is null or items has no elements."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZLjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;",
            "ZZ",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 24
    invoke-direct {p0, p3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;Z)V

    .line 25
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    .line 26
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 27
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 28
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 29
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 30
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPlayedAudioCount:I

    .line 31
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mDefNameList:Ljava/util/List;

    .line 32
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mAliaNameList:Ljava/util/List;

    if-eqz p1, :cond_3

    .line 33
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p3

    if-eqz p3, :cond_3

    .line 34
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mName:Ljava/lang/String;

    .line 35
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    if-eqz p6, :cond_0

    .line 36
    invoke-interface {p6}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_0

    .line 37
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mDefNameList:Ljava/util/List;

    invoke-interface {p1, p6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 38
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "WAVE"

    const-string p3, "wav"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "MP3"

    const-string p3, "mp3"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "BINARY"

    const-string p3, "bin"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "FLAC"

    const-string p3, "flac"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->preProcessFiles()V

    if-eqz p4, :cond_2

    if-eqz p5, :cond_1

    const/4 p1, 0x0

    .line 43
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->sortAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;)V

    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->forceSort()V

    :cond_2
    :goto_0
    return-void

    .line 45
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Playlist name is null or items is null or items has no elements."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZLjava/util/List;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;",
            "ZZ",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    const/4 p7, 0x0

    .line 46
    invoke-direct {p0, p3, p7}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;Z)V

    .line 47
    iput p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    .line 48
    iput p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 49
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 50
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 51
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 52
    iput p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPlayedAudioCount:I

    .line 53
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mDefNameList:Ljava/util/List;

    .line 54
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mAliaNameList:Ljava/util/List;

    if-eqz p1, :cond_2

    .line 55
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p3

    if-eqz p3, :cond_2

    .line 56
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mName:Ljava/lang/String;

    .line 57
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    .line 58
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mAliaNameList:Ljava/util/List;

    .line 59
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "WAVE"

    const-string p3, "wav"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "MP3"

    const-string p3, "mp3"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "BINARY"

    const-string p3, "bin"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "FLAC"

    const-string p3, "flac"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->preProcessFiles()V

    if-eqz p4, :cond_1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    .line 64
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->sortAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;)V

    goto :goto_0

    .line 65
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->forceSort()V

    :cond_1
    :goto_0
    return-void

    .line 66
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Playlist name is null or items is null or items has no elements."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v6, p3

    .line 2
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZLjava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v6, p3

    move v7, p4

    .line 3
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZLjava/util/List;Z)V

    return-void
.end method

.method private playRealIndexInternal(I)Z
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v1

    .line 3
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    const/4 p1, 0x0

    const/4 v2, -0x1

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    .line 4
    iget v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 5
    iget v5, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    if-gt v5, v3, :cond_0

    goto :goto_0

    :cond_0
    add-int v2, v4, v5

    .line 6
    :goto_0
    iget v5, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    .line 7
    iget-wide v6, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    const-wide/16 v8, 0x0

    cmp-long v10, v6, v8

    if-eqz v10, :cond_1

    iget-wide v6, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    cmp-long v10, v6, v8

    if-eqz v10, :cond_1

    iget v6, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    if-eqz v6, :cond_1

    iget v6, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    if-eqz v6, :cond_1

    move v10, v2

    move v9, v4

    move v11, v5

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    move v10, v2

    move v9, v4

    move v11, v5

    const/4 v2, 0x1

    goto :goto_1

    :cond_2
    const/4 v2, 0x1

    const/4 v9, 0x0

    const/4 v10, -0x1

    const/4 v11, 0x0

    .line 8
    :goto_1
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->setPlayed(Z)V

    if-eqz v2, :cond_3

    .line 9
    new-instance v12, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;

    invoke-direct {v12, p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)V

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object v7

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getOriginalFile()Ljava/lang/String;

    move-result-object v8

    invoke-interface/range {v7 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Ljava/lang/String;IIILcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;)Z

    move-result v0

    if-eqz v0, :cond_4

    :goto_2
    const/4 p1, 0x1

    goto :goto_3

    .line 11
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object v0

    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_3
    return p1
.end method

.method private playRealIndexInternal(II)Z
    .locals 12

    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v1

    .line 14
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    const/4 p1, -0x1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    .line 15
    iget v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    if-gt v4, v3, :cond_0

    goto :goto_0

    :cond_0
    iget p1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    add-int/2addr p1, v4

    .line 16
    :goto_0
    iget v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    .line 17
    iget-wide v5, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    const-wide/16 v7, 0x0

    cmp-long v9, v5, v7

    if-eqz v9, :cond_1

    iget-wide v5, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    cmp-long v9, v5, v7

    if-eqz v9, :cond_1

    iget v5, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    if-eqz v5, :cond_1

    iget v5, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    if-eqz v5, :cond_1

    move v9, p1

    move v10, v4

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    move v9, p1

    move v10, v4

    const/4 p1, 0x1

    goto :goto_1

    :cond_2
    const/4 p1, 0x1

    const/4 v9, -0x1

    const/4 v10, 0x0

    .line 18
    :goto_1
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->setPlayed(Z)V

    if-eqz p1, :cond_3

    .line 19
    new-instance v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;

    invoke-direct {v11, p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)V

    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object v6

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getOriginalFile()Ljava/lang/String;

    move-result-object v7

    move v8, p2

    invoke-interface/range {v6 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Ljava/lang/String;IIILcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;)Z

    move-result p1

    if-eqz p1, :cond_4

    :goto_2
    const/4 v2, 0x1

    goto :goto_3

    .line 21
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object p1

    invoke-interface {p1, v1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    :goto_3
    return v2
.end method


# virtual methods
.method public add(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "NetworkPlaylist cannot be modified."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public add(Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "NetworkPlaylist cannot be modified."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public cleanPlayedAudioCount()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPlayedAudioCount:I

    .line 3
    .line 4
    return-void
.end method

.method public clear()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "NetworkPlaylist cannot be modified."

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public clearPlayedState()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cleanPlayedAudioCount()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-le p1, v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    return-object v1

    .line 24
    :cond_1
    const-string v0, "PathBasePlaylist"

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method

.method public getAudioListByOriginalIndex(I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/util/List;

    .line 16
    .line 17
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object v0

    .line 47
    :catch_0
    const/4 p1, 0x0

    .line 48
    return-object p1
.end method

.method public getCurrentPositionOrigIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->getPositionOrigIndex(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    if-le p1, v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 20
    .line 21
    return-object p1
.end method

.method public getPlayedAudioCount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPlayedAudioCount:I

    .line 2
    .line 3
    return v0
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    .line 2
    .line 3
    return v0
.end method

.method public getPositionOrigIndex(I)I
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ltz p1, :cond_2

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-lt p1, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    return v0

    .line 28
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->origIndex()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1

    .line 33
    :cond_2
    :goto_0
    return v0
.end method

.method public index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 22
    .line 23
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getOriginalFile()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getOriginalFile()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_0

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 p1, -0x1

    .line 51
    :goto_0
    return p1
.end method

.method public isAllAudioBeenPlayed()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    .line 15
    .line 16
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 17
    .line 18
    sub-int/2addr v1, v2

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    return v2

    .line 22
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPlayedAudioCount:I

    .line 23
    .line 24
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 25
    .line 26
    if-ne v0, v1, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v2, 0x0

    .line 30
    :goto_0
    return v2
.end method

.method public isRandom()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    return v0
.end method

.method public items()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "NetworkPlaylist don\'t support items()."

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    const/4 v0, 0x0

    return-object v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public varargs onCommand(ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    if-eq p1, v0, :cond_0

    .line 3
    .line 4
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->onCommand(ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;[Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    aget-object p1, p3, p1

    .line 10
    .line 11
    check-cast p1, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$IAsyncPlayEvent;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$IAsyncPlayEvent;->onGetAudioItemComplete(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public originalIndex2RealIndex(I)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/util/List;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    return p1

    .line 39
    :catch_0
    :cond_1
    :goto_0
    return v0
.end method

.method public playIndex(I)Z
    .locals 2

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_1

    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index()I

    move-result p1

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playRealIndexInternal(I)Z

    move-result p1

    return p1

    :catch_0
    :cond_1
    :goto_0
    return v0
.end method

.method public playIndex(IILjava/lang/String;)Z
    .locals 1

    const/4 p3, 0x0

    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_1

    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index()I

    move-result p1

    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playRealIndexInternal(II)Z

    move-result p1

    return p1

    :catch_0
    :cond_1
    :goto_0
    return p3
.end method

.method public playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->next(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 15
    .line 16
    if-lt p1, p2, :cond_0

    .line 17
    .line 18
    return v0

    .line 19
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playRealIndexInternal(I)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    :cond_1
    return v0

    .line 25
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p2, "Playlist already destroyed."

    .line 28
    .line 29
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1
.end method

.method public playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_3

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->previous(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-ltz p1, :cond_2

    .line 15
    .line 16
    iget p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 17
    .line 18
    if-lt p1, p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 22
    .line 23
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    .line 24
    .line 25
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 34
    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->setPlayed(Z)V

    .line 38
    .line 39
    .line 40
    iget p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPlayedAudioCount:I

    .line 41
    .line 42
    add-int/lit8 p2, p2, -0x1

    .line 43
    .line 44
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPlayedAudioCount:I

    .line 45
    .line 46
    :cond_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playRealIndexInternal(I)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    return p1

    .line 51
    :cond_2
    :goto_0
    return v0

    .line 52
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p2, "Playlist already destroyed."

    .line 55
    .line 56
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p1
.end method

.method public playRealIndex(I)Z
    .locals 1

    if-ltz p1, :cond_1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    if-lt p1, v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playRealIndexInternal(I)Z

    move-result p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public playRealIndex(II)Z
    .locals 1

    if-ltz p1, :cond_1

    .line 3
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    if-lt p1, v0, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playRealIndexInternal(II)Z

    move-result p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public abstract preProcessFiles()V
.end method

.method public remove([I)I
    .locals 1

    .line 34
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "NetworkPlaylist cannot be modified."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 9

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v1

    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v2

    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->originalIndex2RealIndex(I)I

    move-result v3

    if-eqz v1, :cond_0

    .line 5
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->name()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    iget v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    if-ne v3, v4, :cond_0

    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    :cond_0
    const/4 v0, 0x0

    .line 7
    :try_start_0
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    invoke-interface {v4, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    if-nez p1, :cond_1

    return-object v0

    .line 8
    :cond_1
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    invoke-virtual {v4, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_b

    .line 9
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    if-nez v4, :cond_2

    goto/16 :goto_4

    .line 10
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    move-result v0

    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 12
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 13
    :cond_3
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    :goto_1
    if-ge v5, v0, :cond_5

    .line 14
    iget-object v7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    if-eqz v7, :cond_4

    .line 15
    invoke-static {v7, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->access$002(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;I)I

    .line 16
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {p1, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v6, v6, 0x1

    :cond_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    .line 17
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 19
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 20
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    const/4 v0, 0x0

    :goto_2
    if-ge v0, p1, :cond_8

    .line 21
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 22
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 23
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_6
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 24
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->access$100(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)I

    move-result v7

    if-eq v7, v0, :cond_6

    .line 25
    invoke-static {v6, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->access$102(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;I)I

    goto :goto_3

    :cond_7
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_8
    if-eqz v1, :cond_a

    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->name()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a

    .line 27
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    if-gt v3, p1, :cond_9

    add-int/lit8 p1, p1, -0x1

    .line 28
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    .line 29
    :cond_9
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    if-gez p1, :cond_a

    .line 30
    iput v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    :cond_a
    return-object v2

    :catch_0
    :cond_b
    :goto_4
    return-object v0
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 1

    .line 31
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    return p1

    .line 32
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    const/4 p1, 0x1

    return p1
.end method

.method public remove(Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 33
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "NetworkPlaylist cannot be modified."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "rename(String newName):NetworkPlaylist cannot be modified."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public sendPlayCommand(I)V
    .locals 9
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-string v0, "PlayAudio"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->hasCommand(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->cancelAll(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;

    .line 13
    .line 14
    new-instance v6, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$1;

    .line 15
    .line 16
    invoke-direct {v6, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$1;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;I)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/4 v1, 0x1

    .line 24
    new-array v8, v1, [Ljava/lang/Object;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    aput-object p1, v8, v1

    .line 28
    .line 29
    const/4 v5, 0x5

    .line 30
    const-string v7, "PlayAudio"

    .line 31
    .line 32
    move-object v2, v0

    .line 33
    move-object v3, p0

    .line 34
    move-object v4, p0

    .line 35
    invoke-direct/range {v2 .. v8}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_BUSY:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 39
    .line 40
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->sendCommand(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 2
    .line 3
    return v0
.end method
