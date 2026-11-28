.class public Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;
.super Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;
    }
.end annotation


# static fields
.field public static final CUE_PRASE_ERROR:I = 0x1

.field public static final FLAG_CUE:I = 0x1

.field public static final FLAG_ISO:I = 0x10

.field public static final FLAG_MASK:I = 0x1111

.field public static final LC_CUE_SUFFIX:Ljava/lang/String; = ".cue"

.field public static final LC_ISO_SUFFIX:Ljava/lang/String; = ".iso"

.field public static final NO_ERROR:I = 0x0

.field public static final TAG:Ljava/lang/String; = "FileListPlaylist"

.field public static final UC_CUE_SUFFIX:Ljava/lang/String; = ".CUE"

.field public static final UC_ISO_SUFFIX:Ljava/lang/String; = ".ISO"

.field static logger:Lorg/apache/log4j/Logger; = null

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private cueFileTypeToExtension:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mFile2Item:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/io/File;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;",
            ">;>;"
        }
    .end annotation
.end field

.field private mFileList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private mIndex2FileAudio:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;",
            ">;"
        }
    .end annotation
.end field

.field private mName:Ljava/lang/String;

.field private mPosition:I

.field private size:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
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
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZ)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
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

    .line 2
    invoke-direct {p0, p3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;Z)V

    .line 3
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 4
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

    .line 6
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 7
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    if-eqz p1, :cond_2

    .line 8
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p3

    if-eqz p3, :cond_2

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mName:Ljava/lang/String;

    .line 10
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFileList:Ljava/util/List;

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "WAVE"

    const-string p3, "wav"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "MP3"

    const-string p3, "mp3"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "BINARY"

    const-string p3, "bin"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    const-string p2, "FLAC"

    const-string p3, "flac"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->preProcessFiles()V

    if-eqz p4, :cond_1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    .line 16
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->sortAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;)V

    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->forceSort()V

    :cond_1
    :goto_0
    return-void

    .line 18
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Playlist name is null or items is null or items has no elements."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 15
    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iput-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 23
    .line 24
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    iput-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 29
    .line 30
    :cond_2
    return-object p1
.end method

.method private generateFakeFileAudio(I)Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;
    .locals 9

    .line 1
    new-instance v8, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v7, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v0, v8

    .line 9
    move-object v1, p0

    .line 10
    move v4, p1

    .line 11
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/AudioItem;IIILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v8
.end method

.method private getCueAudioFile(Lvd/c;Ljava/io/File;)Ljava/io/File;
    .locals 5

    .line 1
    invoke-virtual {p1}, Lvd/c;->h()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    invoke-virtual {p1}, Lvd/c;->h()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto/16 :goto_0

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p1}, Lvd/c;->h()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lvd/j;

    .line 30
    .line 31
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :cond_1
    new-instance v2, Ljava/io/File;

    .line 64
    .line 65
    new-instance v3, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v4, "/"

    .line 78
    .line 79
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    return-object v2

    .line 99
    :cond_2
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-eqz v0, :cond_3

    .line 108
    .line 109
    new-instance v2, Ljava/io/File;

    .line 110
    .line 111
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-static {v3, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_3

    .line 127
    .line 128
    return-object v2

    .line 129
    :cond_3
    new-instance v0, Ljava/io/File;

    .line 130
    .line 131
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 136
    .line 137
    invoke-virtual {p1}, Lvd/j;->c()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    check-cast p1, Ljava/lang/String;

    .line 146
    .line 147
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-eqz p1, :cond_4

    .line 159
    .line 160
    return-object v0

    .line 161
    :cond_4
    :goto_0
    return-object v1
.end method

.method private getStartLocationOfCueTrack(Lvd/p;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, Lvd/p;->d()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lvd/k;

    .line 25
    .line 26
    invoke-virtual {p1}, Lvd/k;->b()Lvd/o;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lvd/o;->b()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    mul-int/lit8 v0, v0, 0x3c

    .line 35
    .line 36
    invoke-virtual {p1}, Lvd/k;->b()Lvd/o;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lvd/o;->c()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    add-int/2addr v0, p1

    .line 45
    mul-int/lit16 v0, v0, 0x3e8

    .line 46
    .line 47
    return v0

    .line 48
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 49
    return p1
.end method

.method private preProcessFiles()V
    .locals 20

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFileList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v10

    .line 9
    const/4 v12, 0x0

    .line 10
    :goto_0
    if-ge v12, v10, :cond_c

    .line 11
    .line 12
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFileList:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    move-object v13, v0

    .line 19
    check-cast v13, Ljava/io/File;

    .line 20
    .line 21
    invoke-virtual {v13}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_2

    .line 34
    .line 35
    const-string v1, "iso"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v13}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-nez v0, :cond_0

    .line 56
    .line 57
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 58
    .line 59
    const-string v1, "infoList null"

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 67
    .line 68
    .line 69
    iget-object v1, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-direct {v9, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->generateFakeFileAudio(I)Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    iget-object v2, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 83
    .line 84
    invoke-virtual {v2, v13, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 88
    .line 89
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    goto/16 :goto_6

    .line 93
    .line 94
    :cond_0
    new-instance v14, Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_1

    .line 108
    .line 109
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    check-cast v1, Lcom/hiby/music/sdk/MediaInfo;

    .line 114
    .line 115
    new-instance v15, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 116
    .line 117
    invoke-virtual {v13}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    iget-object v1, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 126
    .line 127
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    const/16 v7, 0x10

    .line 132
    .line 133
    invoke-virtual {v13}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    move-object v1, v15

    .line 138
    move-object/from16 v2, p0

    .line 139
    .line 140
    move v6, v12

    .line 141
    invoke-direct/range {v1 .. v8}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/AudioItem;IIILjava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-interface {v14, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    iget-object v1, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 148
    .line 149
    invoke-interface {v1, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_1
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 154
    .line 155
    invoke-virtual {v0, v13, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    goto/16 :goto_6

    .line 159
    .line 160
    :cond_2
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-nez v1, :cond_b

    .line 165
    .line 166
    const-string v1, "cue"

    .line 167
    .line 168
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_b

    .line 173
    .line 174
    const/4 v15, 0x1

    .line 175
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v0, v13}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getCueEncoding(Ljava/io/File;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-static {v13, v0}, Lvd/b;->m(Ljava/io/File;Ljava/lang/String;)Lvd/c;

    .line 184
    .line 185
    .line 186
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 187
    const/4 v1, 0x0

    .line 188
    goto :goto_2

    .line 189
    :catch_0
    move-exception v0

    .line 190
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 191
    .line 192
    .line 193
    new-instance v0, Ljava/lang/StringBuilder;

    .line 194
    .line 195
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 196
    .line 197
    .line 198
    const-string v1, "error handling cue file : "

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v13}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    const-string v1, "FileListPlaylist"

    .line 215
    .line 216
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 217
    .line 218
    .line 219
    const/4 v0, 0x0

    .line 220
    const/4 v1, 0x1

    .line 221
    :goto_2
    if-eqz v0, :cond_a

    .line 222
    .line 223
    invoke-virtual {v0}, Lvd/c;->c()Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 228
    .line 229
    .line 230
    move-result v2

    .line 231
    if-eqz v2, :cond_3

    .line 232
    .line 233
    goto/16 :goto_5

    .line 234
    .line 235
    :cond_3
    if-ne v1, v15, :cond_4

    .line 236
    .line 237
    goto/16 :goto_5

    .line 238
    .line 239
    :cond_4
    invoke-direct {v9, v0, v13}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->getCueAudioFile(Lvd/c;Ljava/io/File;)Ljava/io/File;

    .line 240
    .line 241
    .line 242
    move-result-object v16

    .line 243
    new-instance v8, Ljava/util/ArrayList;

    .line 244
    .line 245
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v0}, Lvd/c;->c()Ljava/util/List;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 253
    .line 254
    .line 255
    move-result-object v17

    .line 256
    const/4 v1, 0x0

    .line 257
    const/4 v2, 0x0

    .line 258
    :goto_3
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    if-eqz v3, :cond_8

    .line 263
    .line 264
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    check-cast v1, Lvd/p;

    .line 269
    .line 270
    new-instance v3, Lcom/hiby/music/sdk/MediaInfo;

    .line 271
    .line 272
    invoke-direct {v3}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1}, Lvd/p;->m()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 280
    .line 281
    invoke-virtual {v0}, Lvd/c;->n()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v4

    .line 285
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 286
    .line 287
    invoke-virtual {v0}, Lvd/c;->l()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 292
    .line 293
    iget-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 294
    .line 295
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 296
    .line 297
    if-eqz v16, :cond_5

    .line 298
    .line 299
    invoke-virtual/range {v16 .. v16}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    goto :goto_4

    .line 304
    :cond_5
    const/4 v4, 0x0

    .line 305
    :goto_4
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 306
    .line 307
    invoke-direct {v9, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->getStartLocationOfCueTrack(Lvd/p;)I

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    iput v1, v3, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 312
    .line 313
    iput v15, v3, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 314
    .line 315
    if-eqz v2, :cond_6

    .line 316
    .line 317
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    iget v4, v3, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 322
    .line 323
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    iget v2, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 328
    .line 329
    sub-int/2addr v4, v2

    .line 330
    iput v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 331
    .line 332
    :cond_6
    if-eqz v16, :cond_7

    .line 333
    .line 334
    invoke-virtual/range {v16 .. v16}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-direct {v9, v3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    :cond_7
    new-instance v7, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 343
    .line 344
    iget-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 345
    .line 346
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 347
    .line 348
    .line 349
    move-result-object v5

    .line 350
    iget-object v1, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 351
    .line 352
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 353
    .line 354
    .line 355
    move-result v6

    .line 356
    const/16 v18, 0x1

    .line 357
    .line 358
    invoke-virtual {v13}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v19

    .line 362
    move-object v1, v7

    .line 363
    move-object/from16 v2, p0

    .line 364
    .line 365
    move-object v3, v4

    .line 366
    move-object v4, v5

    .line 367
    move v5, v6

    .line 368
    move v6, v12

    .line 369
    move-object v11, v7

    .line 370
    move/from16 v7, v18

    .line 371
    .line 372
    move-object v14, v8

    .line 373
    move-object/from16 v8, v19

    .line 374
    .line 375
    invoke-direct/range {v1 .. v8}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/AudioItem;IIILjava/lang/String;)V

    .line 376
    .line 377
    .line 378
    invoke-interface {v14, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    iget-object v1, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 382
    .line 383
    invoke-interface {v1, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-object v1, v11

    .line 387
    move-object v2, v1

    .line 388
    move-object v8, v14

    .line 389
    goto/16 :goto_3

    .line 390
    .line 391
    :cond_8
    move-object v14, v8

    .line 392
    if-eqz v1, :cond_9

    .line 393
    .line 394
    invoke-virtual {v1, v15}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->setCueInfo(Z)V

    .line 395
    .line 396
    .line 397
    :cond_9
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 398
    .line 399
    invoke-virtual {v0, v13, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    goto :goto_6

    .line 403
    :cond_a
    :goto_5
    new-instance v0, Ljava/util/ArrayList;

    .line 404
    .line 405
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 406
    .line 407
    .line 408
    iget-object v1, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 409
    .line 410
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    invoke-direct {v9, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->generateFakeFileAudio(I)Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    iget-object v2, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 422
    .line 423
    invoke-virtual {v2, v13, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 427
    .line 428
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    goto :goto_6

    .line 432
    :cond_b
    new-instance v0, Ljava/util/ArrayList;

    .line 433
    .line 434
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 435
    .line 436
    .line 437
    new-instance v8, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 438
    .line 439
    invoke-virtual {v13}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    iget-object v1, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 444
    .line 445
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 446
    .line 447
    .line 448
    move-result v4

    .line 449
    const/4 v6, 0x0

    .line 450
    const/4 v7, 0x0

    .line 451
    move-object v1, v8

    .line 452
    move-object/from16 v2, p0

    .line 453
    .line 454
    move v5, v12

    .line 455
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;Ljava/lang/String;IIILjava/lang/String;)V

    .line 456
    .line 457
    .line 458
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 459
    .line 460
    .line 461
    iget-object v1, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 462
    .line 463
    invoke-virtual {v1, v13, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 467
    .line 468
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    :goto_6
    add-int/lit8 v12, v12, 0x1

    .line 472
    .line 473
    goto/16 :goto_0

    .line 474
    .line 475
    :cond_c
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 476
    .line 477
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    iput v0, v9, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

    .line 482
    .line 483
    return-void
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

    const-string v0, "FileListPlaylist cannot be modified."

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

    const-string v0, "FileListPlaylist cannot be modified."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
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
    const-string v1, "ReadOnlyPlaylist cannot be modified."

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
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    return-object v1

    .line 20
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFileList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/io/File;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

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
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;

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
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->getPositionOrigIndex(I)I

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
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    if-gt p1, v0, :cond_1

    .line 6
    .line 7
    if-gez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    .line 2
    .line 3
    return v0
.end method

.method public getPositionOrigIndex(I)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    if-gez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 12
    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->origIndex()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1
.end method

.method public index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, -0x1

    .line 8
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3, p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->index()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return v1
.end method

.method public insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public isAllAudioBeenPlayed()Z
    .locals 1

    const/4 v0, 0x0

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
    const-string v1, "FileListPlaylist don\'t support items()."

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

    const/4 v0, 0x0

    return-object v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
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
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFileList:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Ljava/io/File;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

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
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->index()I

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
    .locals 3

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFileList:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/io/File;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_2

    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->index()I

    move-result p1

    const/4 v1, -0x1

    if-ne p1, v1, :cond_1

    return v0

    .line 5
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object v1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 6
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    const/4 p1, 0x1

    return p1

    :catch_0
    :cond_2
    :goto_0
    return v0
.end method

.method public playIndex(IILjava/lang/String;)Z
    .locals 2

    const/4 p3, 0x0

    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFileList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/io/File;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_2

    .line 9
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 10
    :cond_0
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->index()I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_1

    return p3

    .line 11
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object v0

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v1

    invoke-interface {v0, v1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)Z

    move-result p2

    if-eqz p2, :cond_2

    .line 12
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    const/4 p1, 0x1

    return p1

    :catch_0
    :cond_2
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
    if-ltz p1, :cond_1

    .line 15
    .line 16
    iget p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

    .line 17
    .line 18
    if-lt p1, p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_1
    :goto_0
    return v0

    .line 40
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p2, "Playlist already destroyed."

    .line 43
    .line 44
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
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
    if-eq v0, v1, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->previous(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-ltz p1, :cond_1

    .line 15
    .line 16
    iget p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

    .line 17
    .line 18
    if-lt p1, p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_1
    :goto_0
    return v0

    .line 40
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p2, "Playlist already destroyed."

    .line 43
    .line 44
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p1
.end method

.method public playRealIndex(I)Z
    .locals 3

    const/4 v0, 0x0

    if-ltz p1, :cond_1

    .line 1
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

    if-lt p1, v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object v1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 3
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    const/4 p1, 0x1

    return p1

    :cond_1
    :goto_0
    return v0
.end method

.method public playRealIndex(II)Z
    .locals 3

    const/4 v0, 0x0

    if-ltz p1, :cond_1

    .line 4
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

    if-lt p1, v1, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object v1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v2

    invoke-interface {v1, v2, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)Z

    move-result p2

    if-eqz p2, :cond_1

    .line 6
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    const/4 p1, 0x1

    return p1

    :cond_1
    :goto_0
    return v0
.end method

.method public remove([I)I
    .locals 1

    .line 30
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "ReadOnlyPlaylist cannot be modified."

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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->originalIndex2RealIndex(I)I

    move-result v2

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    if-ne v2, v3, :cond_0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    :cond_0
    const/4 v0, 0x0

    .line 6
    :try_start_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFileList:Ljava/util/List;

    invoke-interface {v3, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/io/File;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    nop

    move-object p1, v0

    :goto_0
    if-nez p1, :cond_1

    return-object v0

    .line 7
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

    invoke-virtual {v3, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-nez p1, :cond_2

    return-object v0

    .line 8
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 9
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->index()I

    move-result v4

    invoke-interface {v5, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_1

    .line 10
    :cond_3
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    iput v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    .line 11
    :goto_2
    iget v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

    if-ge v4, v5, :cond_5

    .line 12
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mIndex2FileAudio:Ljava/util/List;

    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 13
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->access$100(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;)I

    move-result v6

    if-eq v6, v4, :cond_4

    .line 14
    invoke-static {v5, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->access$102(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;I)I

    :cond_4
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    .line 15
    :cond_5
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFileList:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_3
    if-ge v5, v4, :cond_8

    .line 16
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFileList:Ljava/util/List;

    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/io/File;

    .line 17
    iget-object v7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mFile2Item:Ljava/util/HashMap;

    invoke-virtual {v7, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    .line 18
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_6
    :goto_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    .line 19
    invoke-static {v7}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;)I

    move-result v8

    if-eq v8, v5, :cond_6

    .line 20
    invoke-static {v7, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->access$202(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;I)I

    goto :goto_4

    :cond_7
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_8
    if-eqz v1, :cond_a

    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 22
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    if-gt v2, v1, :cond_9

    add-int/lit8 v1, v1, -0x1

    .line 23
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    .line 24
    :cond_9
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    if-gez v1, :cond_a

    .line 25
    iput v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    .line 26
    :cond_a
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_b

    goto :goto_5

    :cond_b
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v0

    :goto_5
    return-object v0
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 27
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    .line 28
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    :cond_0
    const/4 p1, 0x0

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

    .line 29
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "FileListPlaylist cannot be modified."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "rename(String newName):FileListPlaylist cannot be modified."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

    .line 4
    .line 5
    if-lt p1, v0, :cond_1

    .line 6
    .line 7
    :cond_0
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->mPosition:I

    .line 8
    .line 9
    :cond_1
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
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;->size:I

    .line 2
    .line 3
    return v0
.end method
