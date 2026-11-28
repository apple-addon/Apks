.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "GenenicCursor"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getColumnCount()I
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->COLUMN_NAMES:[Ljava/lang/String;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public getColumnIndex(Ljava/lang/String;)I
    .locals 1

    .line 1
    const-string v0, "display_name"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    return p1

    .line 11
    :cond_0
    const-string v0, "album"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x3

    .line 20
    return p1

    .line 21
    :cond_1
    const-string v0, "artist"

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 p1, 0x4

    .line 30
    return p1

    .line 31
    :cond_2
    const-string v0, "type"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    const/4 p1, 0x6

    .line 40
    return p1

    .line 41
    :cond_3
    const-string v0, "quality"

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    const/4 p1, 0x7

    .line 50
    return p1

    .line 51
    :cond_4
    const-string v0, "seq"

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    const/16 p1, 0x8

    .line 60
    .line 61
    return p1

    .line 62
    :cond_5
    const-string v0, "uuid"

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_6

    .line 69
    .line 70
    const/16 p1, 0x9

    .line 71
    .line 72
    return p1

    .line 73
    :cond_6
    const-string v0, "extra_type"

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_7

    .line 80
    .line 81
    const/16 p1, 0xa

    .line 82
    .line 83
    return p1

    .line 84
    :cond_7
    const-string v0, "extra_id"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_8

    .line 91
    .line 92
    const/16 p1, 0xb

    .line 93
    .line 94
    return p1

    .line 95
    :cond_8
    const-string v0, "_id"

    .line 96
    .line 97
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_9

    .line 102
    .line 103
    const/4 p1, 0x1

    .line 104
    return p1

    .line 105
    :cond_9
    const-string v0, "sample_size"

    .line 106
    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_a

    .line 112
    .line 113
    const/4 p1, 0x5

    .line 114
    return p1

    .line 115
    :cond_a
    const-string v0, "alia_name"

    .line 116
    .line 117
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_b

    .line 122
    .line 123
    const/16 p1, 0xd

    .line 124
    .line 125
    return p1

    .line 126
    :cond_b
    const-string v0, "play_count"

    .line 127
    .line 128
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-eqz p1, :cond_c

    .line 133
    .line 134
    const/16 p1, 0xf

    .line 135
    .line 136
    return p1

    .line 137
    :cond_c
    const/4 p1, -0x1

    .line 138
    return p1
.end method

.method public getColumnName(I)Ljava/lang/String;
    .locals 2

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "unknow columnIndex : "

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string v0, "GenenicPlaylist"

    .line 22
    .line 23
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :pswitch_1
    const-string p1, "play_count"

    .line 29
    .line 30
    return-object p1

    .line 31
    :pswitch_2
    const-string p1, "alia_name"

    .line 32
    .line 33
    return-object p1

    .line 34
    :pswitch_3
    const-string p1, "extra_id"

    .line 35
    .line 36
    return-object p1

    .line 37
    :pswitch_4
    const-string p1, "extra_type"

    .line 38
    .line 39
    return-object p1

    .line 40
    :pswitch_5
    const-string p1, "uuid"

    .line 41
    .line 42
    return-object p1

    .line 43
    :pswitch_6
    const-string p1, "seq"

    .line 44
    .line 45
    return-object p1

    .line 46
    :pswitch_7
    const-string p1, "quality"

    .line 47
    .line 48
    return-object p1

    .line 49
    :pswitch_8
    const-string p1, "type"

    .line 50
    .line 51
    return-object p1

    .line 52
    :pswitch_9
    const-string p1, "sample_size"

    .line 53
    .line 54
    return-object p1

    .line 55
    :pswitch_a
    const-string p1, "artist"

    .line 56
    .line 57
    return-object p1

    .line 58
    :pswitch_b
    const-string p1, "album"

    .line 59
    .line 60
    return-object p1

    .line 61
    :pswitch_c
    const-string p1, "display_name"

    .line 62
    .line 63
    return-object p1

    .line 64
    :pswitch_d
    const-string p1, "_id"

    .line 65
    .line 66
    return-object p1

    .line 67
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public getColumnNames()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->COLUMN_NAMES:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDouble(I)D
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getFloat(I)F
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public getInt(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->checkPosition()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    if-eq p1, v0, :cond_4

    .line 6
    .line 7
    const/4 v0, 0x6

    .line 8
    if-eq p1, v0, :cond_3

    .line 9
    .line 10
    const/4 v0, 0x7

    .line 11
    if-eq p1, v0, :cond_2

    .line 12
    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/16 v0, 0xf

    .line 18
    .line 19
    if-eq p1, v0, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    return p1

    .line 23
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 24
    .line 25
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 26
    .line 27
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 32
    .line 33
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->playCount()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    return p1

    .line 42
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 43
    .line 44
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 45
    .line 46
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 51
    .line 52
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->seq()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    return p1

    .line 61
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 62
    .line 63
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 64
    .line 65
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 70
    .line 71
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->quality()I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    return p1

    .line 80
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 81
    .line 82
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 83
    .line 84
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 89
    .line 90
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    return p1

    .line 99
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 100
    .line 101
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 102
    .line 103
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 108
    .line 109
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    return p1
.end method

.method public getLong(I)J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->checkPosition()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 13
    .line 14
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->dbId()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    return-wide v0
.end method

.method public getShort(I)S
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public getString(I)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->checkPosition()V

    .line 2
    .line 3
    .line 4
    packed-switch p1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    :pswitch_0
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 12
    .line 13
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 18
    .line 19
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->aliaName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 29
    .line 30
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 31
    .line 32
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 37
    .line 38
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->extraId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1

    .line 49
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 50
    .line 51
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 52
    .line 53
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 58
    .line 59
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1

    .line 68
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 69
    .line 70
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 71
    .line 72
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 77
    .line 78
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    return-object p1

    .line 91
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 92
    .line 93
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 94
    .line 95
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 100
    .line 101
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    return-object p1

    .line 110
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 111
    .line 112
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 113
    .line 114
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 119
    .line 120
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1

    .line 129
    :pswitch_7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 130
    .line 131
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 132
    .line 133
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 138
    .line 139
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    return-object p1

    .line 148
    :pswitch_8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 149
    .line 150
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 151
    .line 152
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 157
    .line 158
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 163
    .line 164
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->dbId()J

    .line 165
    .line 166
    .line 167
    move-result-wide v0

    .line 168
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    return-object p1

    .line 173
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
