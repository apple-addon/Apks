.class public Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;
.super Lcom/activeandroid/Model;
.source "SourceFile"


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "RecorderAudioItem"
.end annotation


# static fields
.field public static final COL_ALBUM:Ljava/lang/String; = "Album"

.field public static final COL_ARTIST:Ljava/lang/String; = "Artist"

.field public static final COL_ASCII_FILENAME:Ljava/lang/String; = "Ascii_FileName"

.field public static final COL_ASCII_NAME:Ljava/lang/String; = "Ascii_Name"

.field public static final COL_AUDIO_TYPE:Ljava/lang/String; = "audio_type"

.field public static final COL_BITRATE:Ljava/lang/String; = "BitRate"

.field public static final COL_CHANNEL:Ljava/lang/String; = "Channel"

.field public static final COL_COMMENT:Ljava/lang/String; = "Comment"

.field public static final COL_CREATE_TIME:Ljava/lang/String; = "Create_Time"

.field public static final COL_CUE_NAME:Ljava/lang/String; = "cue_name"

.field public static final COL_DISK_NO:Ljava/lang/String; = "disk_no"

.field public static final COL_FIST_PLAY_TIME:Ljava/lang/String; = "FirstPlayTime"

.field public static final COL_INDEX:Ljava/lang/String; = "audio_index"

.field public static final COL_LAST_MODIFIED:Ljava/lang/String; = "Last_Modified"

.field public static final COL_LAST_PLAY_TIME:Ljava/lang/String; = "LastPlayTime"

.field public static final COL_LENGHT:Ljava/lang/String; = "Length"

.field public static final COL_NAME:Ljava/lang/String; = "Name"

.field public static final COL_ONLINE_ALBIUMAUDIOINFO:Ljava/lang/String; = "online_AlbumAudioInfo"

.field public static final COL_ONLINE_SEARCHAUDIOINFO:Ljava/lang/String; = "online_SearchAudioInfo"

.field public static final COL_PATH:Ljava/lang/String; = "Path"

.field public static final COL_PLAY_COUNT:Ljava/lang/String; = "PlayCount"

.field public static final COL_QUALITY:Ljava/lang/String; = "Quality"

.field public static final COL_SAMPLERATE:Ljava/lang/String; = "SampleRate"

.field public static final COL_SAMPLESIZE:Ljava/lang/String; = "SampleSize"

.field public static final COL_SIZE:Ljava/lang/String; = "Size"

.field public static final COL_SOURCE:Ljava/lang/String; = "Source"

.field public static final COL_START_LACATION:Ljava/lang/String; = "StartLocation"

.field public static final COL_STYLE:Ljava/lang/String; = "Style"

.field public static final COL_TRACK_NO:Ljava/lang/String; = "track_no"

.field public static final COL_USER_SCORE:Ljava/lang/String; = "UserScore"

.field public static final COL_YEAR:Ljava/lang/String; = "Year"

.field public static final DATA_COMMENT:I = 0x0

.field public static final DATA_CUE:I = 0x1

.field public static final DATA_ISO:I = 0x2


# instance fields
.field public album:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Album"
    .end annotation
.end field

.field public albumIdInMediaStore:I

.field public artist:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Artist"
    .end annotation
.end field

.field public asciifilename:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Ascii_FileName"
    .end annotation
.end field

.field public asciiname:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Ascii_Name"
    .end annotation
.end field

.field public audiotype:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "audio_type"
    .end annotation
.end field

.field public bitRate:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "BitRate"
    .end annotation
.end field

.field public channel:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Channel"
    .end annotation
.end field

.field public comment:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Comment"
    .end annotation
.end field

.field public createTime:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Create_Time"
    .end annotation
.end field

.field public cuename:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "cue_name"
    .end annotation
.end field

.field public diskno:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "disk_no"
    .end annotation
.end field

.field public firstPlayTime:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "FirstPlayTime"
    .end annotation
.end field

.field public index:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "audio_index"
    .end annotation
.end field

.field public lastPlayTime:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "LastPlayTime"
    .end annotation
.end field

.field public lastmodified:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Last_Modified"
    .end annotation
.end field

.field public length:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Length"
    .end annotation
.end field

.field public name:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Name"
    .end annotation
.end field

.field public online_AlbumAudioInfo:Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "online_AlbumAudioInfo"
        onDelete = .enum Lcom/activeandroid/annotation/Column$ForeignKeyAction;->CASCADE:Lcom/activeandroid/annotation/Column$ForeignKeyAction;
        onUpdate = .enum Lcom/activeandroid/annotation/Column$ForeignKeyAction;->CASCADE:Lcom/activeandroid/annotation/Column$ForeignKeyAction;
    .end annotation
.end field

.field public online_SearchAudioInfo:Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "online_SearchAudioInfo"
        onDelete = .enum Lcom/activeandroid/annotation/Column$ForeignKeyAction;->CASCADE:Lcom/activeandroid/annotation/Column$ForeignKeyAction;
        onUpdate = .enum Lcom/activeandroid/annotation/Column$ForeignKeyAction;->CASCADE:Lcom/activeandroid/annotation/Column$ForeignKeyAction;
    .end annotation
.end field

.field public path:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Path"
    .end annotation
.end field

.field public playCount:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "PlayCount"
    .end annotation
.end field

.field public quality:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Quality"
    .end annotation
.end field

.field public sampleRate:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "SampleRate"
    .end annotation
.end field

.field public sampleSize:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "SampleSize"
    .end annotation
.end field

.field public size:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Size"
    .end annotation
.end field

.field public source:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Source"
    .end annotation
.end field

.field public startLocation:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "StartLocation"
    .end annotation
.end field

.field public style:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Style"
    .end annotation
.end field

.field public trackno:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "track_no"
    .end annotation
.end field

.field public userScore:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "UserScore"
    .end annotation
.end field

.field public year:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Year"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static deleteRecentAndOfftenPlay(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-class v1, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 21
    .line 22
    iget-wide v4, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 23
    .line 24
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const/4 v4, 0x4

    .line 29
    new-array v4, v4, [Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    aput-object v1, v4, v5

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    aput-object v2, v4, v1

    .line 36
    .line 37
    const/4 v1, 0x2

    .line 38
    aput-object v3, v4, v1

    .line 39
    .line 40
    const/4 v1, 0x3

    .line 41
    aput-object p0, v4, v1

    .line 42
    .line 43
    const-string p0, "Name=? and Album=? and Artist=? and Size=?"

    .line 44
    .line 45
    invoke-virtual {v0, p0, v4}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    if-eqz p0, :cond_0

    .line 54
    .line 55
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 60
    .line 61
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/activeandroid/Model;->delete()V

    .line 68
    .line 69
    .line 70
    :cond_0
    return-void
.end method

.method public static saveItem(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 5

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    invoke-virtual {v0}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    move-result-object v0

    const-class v1, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;

    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    const/4 v3, 0x2

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v1, v3, v4

    const/4 v1, 0x1

    aput-object v2, v3, v1

    .line 2
    const-string v2, "Name=? and Path=?"

    invoke-virtual {v0, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;

    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->lastPlayTime:J

    .line 7
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->playCount:I

    add-int/2addr v0, v1

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->playCount:I

    .line 8
    invoke-virtual {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    goto :goto_1

    .line 9
    :cond_1
    :goto_0
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->transfromRecorderAudioItem(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;

    move-result-object p0

    .line 10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->lastPlayTime:J

    .line 11
    iput v4, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->playCount:I

    .line 12
    invoke-virtual {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    :goto_1
    return-void
.end method

.method public static saveItem(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;)V
    .locals 7

    .line 13
    new-instance v0, Lcom/activeandroid/query/Select;

    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    invoke-virtual {v0}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    move-result-object v0

    const-class v1, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;

    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    iget-wide v4, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 14
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    const/4 v5, 0x4

    new-array v5, v5, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v1, v5, v6

    const/4 v1, 0x1

    aput-object v2, v5, v1

    const/4 v2, 0x2

    aput-object v3, v5, v2

    const/4 v2, 0x3

    aput-object v4, v5, v2

    .line 15
    const-string v2, "Name=? and Album=? and Artist=? and Size=?"

    invoke-virtual {v0, v2, v5}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;

    .line 19
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->lastPlayTime:J

    .line 20
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->playCount:I

    add-int/2addr p1, v1

    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->playCount:I

    .line 21
    invoke-virtual {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->transfromRecorderAudioItem(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;

    move-result-object p0

    .line 23
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->lastPlayTime:J

    .line 24
    iput v6, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->playCount:I

    .line 25
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->online_AlbumAudioInfo:Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;

    .line 26
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->online_SearchAudioInfo:Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;

    .line 27
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "http://"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->name:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "-"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->album:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->artist:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->size:J

    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p2, ".flac"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->path:Ljava/lang/String;

    .line 28
    invoke-virtual {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    :goto_1
    return-void
.end method

.method public static transfromAudioItem(Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->name:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 9
    .line 10
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->length:I

    .line 11
    .line 12
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 13
    .line 14
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->startLocation:I

    .line 15
    .line 16
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 17
    .line 18
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->size:J

    .line 19
    .line 20
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->album:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->artist:Ljava/lang/String;

    .line 27
    .line 28
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->style:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->year:Ljava/lang/String;

    .line 35
    .line 36
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 37
    .line 38
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->bitRate:J

    .line 39
    .line 40
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 41
    .line 42
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->sampleRate:J

    .line 43
    .line 44
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 45
    .line 46
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->sampleSize:I

    .line 47
    .line 48
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 49
    .line 50
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->channel:I

    .line 51
    .line 52
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 53
    .line 54
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->path:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 57
    .line 58
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->source:I

    .line 59
    .line 60
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->source:I

    .line 61
    .line 62
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->index:I

    .line 63
    .line 64
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    .line 65
    .line 66
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->quality:I

    .line 67
    .line 68
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 69
    .line 70
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->trackno:I

    .line 71
    .line 72
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    .line 73
    .line 74
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->diskno:I

    .line 75
    .line 76
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    .line 77
    .line 78
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->lastPlayTime:J

    .line 79
    .line 80
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastPlayTime:J

    .line 81
    .line 82
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->playCount:I

    .line 83
    .line 84
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->playCount:I

    .line 85
    .line 86
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->asciifilename:J

    .line 87
    .line 88
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 89
    .line 90
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->cuename:Ljava/lang/String;

    .line 91
    .line 92
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 93
    .line 94
    iget p0, p0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->audiotype:I

    .line 95
    .line 96
    iput p0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    .line 97
    .line 98
    return-object v0
.end method

.method public static transfromRecorderAudioItem(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->name:Ljava/lang/String;

    .line 9
    .line 10
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 11
    .line 12
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->length:I

    .line 13
    .line 14
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 15
    .line 16
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->startLocation:I

    .line 17
    .line 18
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 19
    .line 20
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->size:J

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->album:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 27
    .line 28
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->artist:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->style:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 35
    .line 36
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->year:Ljava/lang/String;

    .line 37
    .line 38
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 39
    .line 40
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->bitRate:J

    .line 41
    .line 42
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 43
    .line 44
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->sampleRate:J

    .line 45
    .line 46
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 47
    .line 48
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->sampleSize:I

    .line 49
    .line 50
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 51
    .line 52
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->channel:I

    .line 53
    .line 54
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->path:Ljava/lang/String;

    .line 57
    .line 58
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->source:I

    .line 59
    .line 60
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->source:I

    .line 61
    .line 62
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    .line 63
    .line 64
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->index:I

    .line 65
    .line 66
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 67
    .line 68
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->quality:I

    .line 69
    .line 70
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    .line 71
    .line 72
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->trackno:I

    .line 73
    .line 74
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    .line 75
    .line 76
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->diskno:I

    .line 77
    .line 78
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastPlayTime:J

    .line 79
    .line 80
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->lastPlayTime:J

    .line 81
    .line 82
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->playCount:I

    .line 83
    .line 84
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->playCount:I

    .line 85
    .line 86
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciifilename:J

    .line 87
    .line 88
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->asciiname:J

    .line 89
    .line 90
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 91
    .line 92
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->cuename:Ljava/lang/String;

    .line 93
    .line 94
    iget p0, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    .line 95
    .line 96
    iput p0, v0, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;->audiotype:I

    .line 97
    .line 98
    return-object v0
.end method
