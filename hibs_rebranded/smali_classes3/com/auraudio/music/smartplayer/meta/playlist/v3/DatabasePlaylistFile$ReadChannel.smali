.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ReadChannel"
.end annotation


# instance fields
.field mCache:Ljava/util/concurrent/ConcurrentSkipListMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentSkipListMap<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$RangeInfo;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;>;"
        }
    .end annotation
.end field

.field private mClosed:Z

.field mPlaylistName:Ljava/lang/String;

.field mSize:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;Ljava/lang/String;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentSkipListMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mCache:Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 12
    .line 13
    const/4 v0, -0x1

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mClosed:Z

    .line 18
    .line 19
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 20
    .line 21
    new-instance p2, Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 22
    .line 23
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel$1;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel$1;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p2, v0}, Ljava/util/concurrent/ConcurrentSkipListMap;-><init>(Ljava/util/Comparator;)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mCache:Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mClosed:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mCache:Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentSkipListMap;->clear()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 13
    .line 14
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    monitor-exit v0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1
.end method

.method public find(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "try to read closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->find(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public getRealSize()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public invalidate()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mCache:Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentSkipListMap;->clear()V

    .line 7
    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw v1
.end method

.method public pauseGetItems()V
    .locals 0

    return-void
.end method

.method public playIndex(II)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v0, v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->playIndex(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;II)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public position(Ljava/lang/String;)J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "try to read closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->position(Ljava/lang/String;Ljava/lang/String;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    return-wide v0
.end method

.method public read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 11

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mClosed:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "try to read closed channel."

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 20
    .line 21
    const/4 v3, -0x1

    .line 22
    if-ne v2, v3, :cond_1

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 25
    .line 26
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 31
    .line 32
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->size(Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto/16 :goto_c

    .line 41
    .line 42
    :cond_1
    :goto_0
    const-string v2, "|.StatisticsPlayList.|"

    .line 43
    .line 44
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    const/16 v3, 0x64

    .line 51
    .line 52
    if-eqz v2, :cond_2

    .line 53
    .line 54
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 55
    .line 56
    if-lt v2, v3, :cond_2

    .line 57
    .line 58
    iput v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 59
    .line 60
    :cond_2
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 61
    .line 62
    if-lt p1, v2, :cond_3

    .line 63
    .line 64
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    new-instance v4, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v5, "dbReadChannel.read position "

    .line 74
    .line 75
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string p1, " out of range : "

    .line 82
    .line 83
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {v3, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    monitor-exit v0

    .line 97
    return-object v1

    .line 98
    :cond_3
    add-int/lit8 v2, v2, -0x1

    .line 99
    .line 100
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mCache:Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 101
    .line 102
    invoke-virtual {v4}, Ljava/util/concurrent/ConcurrentSkipListMap;->navigableKeySet()Ljava/util/NavigableSet;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-interface {v4}, Ljava/util/NavigableSet;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    const/4 v5, 0x0

    .line 111
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    const/16 v7, 0x63

    .line 116
    .line 117
    if-eqz v6, :cond_9

    .line 118
    .line 119
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$RangeInfo;

    .line 124
    .line 125
    iget v8, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$RangeInfo;->start:I

    .line 126
    .line 127
    if-ge p1, v8, :cond_4

    .line 128
    .line 129
    add-int/lit8 v2, v8, -0x1

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_4
    iget v8, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$RangeInfo;->end:I

    .line 133
    .line 134
    if-le p1, v8, :cond_5

    .line 135
    .line 136
    add-int/lit8 v5, v8, 0x1

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_5
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mCache:Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 140
    .line 141
    invoke-virtual {v4, v6}, Ljava/util/concurrent/ConcurrentSkipListMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    check-cast v4, Ljava/util/List;

    .line 146
    .line 147
    iget v8, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$RangeInfo;->start:I

    .line 148
    .line 149
    sub-int v8, p1, v8

    .line 150
    .line 151
    const-string v9, "|.StatisticsPlayList.|"

    .line 152
    .line 153
    iget-object v10, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v9

    .line 159
    if-eqz v9, :cond_6

    .line 160
    .line 161
    if-le v8, v7, :cond_6

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_6
    if-ltz v8, :cond_8

    .line 165
    .line 166
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-lt v8, v2, :cond_7

    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_7
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 178
    .line 179
    monitor-exit v0

    .line 180
    return-object p1

    .line 181
    :cond_8
    :goto_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    new-instance v3, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 188
    .line 189
    .line 190
    const-string v5, "dbReadChannel.read, position "

    .line 191
    .line 192
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    const-string p1, " out of range(start="

    .line 199
    .line 200
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    iget p1, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$RangeInfo;->start:I

    .line 204
    .line 205
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    const-string p1, ",end="

    .line 209
    .line 210
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    iget p1, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$RangeInfo;->end:I

    .line 214
    .line 215
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    const-string p1, ",size="

    .line 219
    .line 220
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 224
    .line 225
    .line 226
    move-result p1

    .line 227
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-string p1, ")"

    .line 231
    .line 232
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    invoke-virtual {v2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    monitor-exit v0

    .line 243
    return-object v1

    .line 244
    :cond_9
    :goto_3
    if-le v5, v2, :cond_a

    .line 245
    .line 246
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    new-instance v3, Ljava/lang/StringBuilder;

    .line 251
    .line 252
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 253
    .line 254
    .line 255
    const-string v4, "dbReadChannel.read internal error : emptyZoneStart="

    .line 256
    .line 257
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    const-string v4, ", emptyZoneEnd="

    .line 264
    .line 265
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    invoke-virtual {p1, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    monitor-exit v0

    .line 279
    return-object v1

    .line 280
    :cond_a
    if-lt p1, v5, :cond_18

    .line 281
    .line 282
    if-le p1, v2, :cond_b

    .line 283
    .line 284
    goto/16 :goto_b

    .line 285
    .line 286
    :cond_b
    rem-int/lit16 v4, p1, 0xc8

    .line 287
    .line 288
    sub-int v4, p1, v4

    .line 289
    .line 290
    if-ge v4, v5, :cond_c

    .line 291
    .line 292
    goto :goto_4

    .line 293
    :cond_c
    move v5, v4

    .line 294
    :goto_4
    add-int/lit16 v4, v5, 0xc8

    .line 295
    .line 296
    if-le v4, v2, :cond_d

    .line 297
    .line 298
    goto :goto_5

    .line 299
    :cond_d
    sub-int v6, v2, v4

    .line 300
    .line 301
    if-ge v6, v3, :cond_e

    .line 302
    .line 303
    goto :goto_5

    .line 304
    :cond_e
    move v2, v4

    .line 305
    :goto_5
    const-string v4, "|.StatisticsPlayList.|"

    .line 306
    .line 307
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 308
    .line 309
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v4

    .line 313
    if-eqz v4, :cond_f

    .line 314
    .line 315
    iget v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 316
    .line 317
    if-lt v4, v3, :cond_f

    .line 318
    .line 319
    goto :goto_6

    .line 320
    :cond_f
    move v7, v2

    .line 321
    :goto_6
    if-le v5, v7, :cond_10

    .line 322
    .line 323
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    new-instance v2, Ljava/lang/StringBuilder;

    .line 328
    .line 329
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 330
    .line 331
    .line 332
    const-string v3, "dbReadChannel.read internal error : startLocation equals to endLocation, value "

    .line 333
    .line 334
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    invoke-virtual {p1, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    monitor-exit v0

    .line 348
    return-object v1

    .line 349
    :cond_10
    if-lt p1, v5, :cond_17

    .line 350
    .line 351
    if-le p1, v7, :cond_11

    .line 352
    .line 353
    goto/16 :goto_a

    .line 354
    .line 355
    :cond_11
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$RangeInfo;

    .line 356
    .line 357
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 358
    .line 359
    invoke-direct {v2, v4, v5, v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$RangeInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;II)V

    .line 360
    .line 361
    .line 362
    const-string v4, "|.StatisticsPlayList.|"

    .line 363
    .line 364
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 365
    .line 366
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v4

    .line 370
    if-eqz v4, :cond_12

    .line 371
    .line 372
    iget v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 373
    .line 374
    if-lt v4, v3, :cond_12

    .line 375
    .line 376
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 377
    .line 378
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 379
    .line 380
    .line 381
    move-result-object v4

    .line 382
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 383
    .line 384
    invoke-interface {v4, v6, v5, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->loadToList(Ljava/lang/String;II)Ljava/util/List;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    goto :goto_7

    .line 389
    :cond_12
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 390
    .line 391
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 392
    .line 393
    .line 394
    move-result-object v3

    .line 395
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 396
    .line 397
    invoke-interface {v3, v4, v5, v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->loadToList(Ljava/lang/String;II)Ljava/util/List;

    .line 398
    .line 399
    .line 400
    move-result-object v4

    .line 401
    move v3, v7

    .line 402
    :goto_7
    if-eqz v4, :cond_16

    .line 403
    .line 404
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 405
    .line 406
    .line 407
    move-result v6

    .line 408
    if-eqz v6, :cond_13

    .line 409
    .line 410
    goto :goto_9

    .line 411
    :cond_13
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mCache:Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 412
    .line 413
    invoke-virtual {v3, v2, v4}, Ljava/util/concurrent/ConcurrentSkipListMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    sub-int v3, p1, v5

    .line 417
    .line 418
    if-ltz v3, :cond_15

    .line 419
    .line 420
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 421
    .line 422
    .line 423
    move-result v5

    .line 424
    if-lt v3, v5, :cond_14

    .line 425
    .line 426
    goto :goto_8

    .line 427
    :cond_14
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object p1

    .line 431
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 432
    .line 433
    monitor-exit v0

    .line 434
    return-object p1

    .line 435
    :cond_15
    :goto_8
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    new-instance v5, Ljava/lang/StringBuilder;

    .line 440
    .line 441
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 442
    .line 443
    .line 444
    const-string v6, "dbReadChannel.read, position "

    .line 445
    .line 446
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    const-string p1, " out of range(start="

    .line 453
    .line 454
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    iget p1, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$RangeInfo;->start:I

    .line 458
    .line 459
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 460
    .line 461
    .line 462
    const-string p1, ",end="

    .line 463
    .line 464
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 465
    .line 466
    .line 467
    iget p1, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$RangeInfo;->end:I

    .line 468
    .line 469
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    const-string p1, ",size="

    .line 473
    .line 474
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 478
    .line 479
    .line 480
    move-result p1

    .line 481
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 482
    .line 483
    .line 484
    const-string p1, ") after load data."

    .line 485
    .line 486
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 487
    .line 488
    .line 489
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object p1

    .line 493
    invoke-virtual {v3, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 494
    .line 495
    .line 496
    monitor-exit v0

    .line 497
    return-object v1

    .line 498
    :cond_16
    :goto_9
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 499
    .line 500
    .line 501
    move-result-object p1

    .line 502
    new-instance v2, Ljava/lang/StringBuilder;

    .line 503
    .line 504
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 505
    .line 506
    .line 507
    const-string v4, "provider loadTolist failed : name="

    .line 508
    .line 509
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 513
    .line 514
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 515
    .line 516
    .line 517
    const-string v4, ", start="

    .line 518
    .line 519
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 520
    .line 521
    .line 522
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 523
    .line 524
    .line 525
    const-string v4, ", end="

    .line 526
    .line 527
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 528
    .line 529
    .line 530
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 531
    .line 532
    .line 533
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v2

    .line 537
    invoke-virtual {p1, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 538
    .line 539
    .line 540
    monitor-exit v0

    .line 541
    return-object v1

    .line 542
    :cond_17
    :goto_a
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 543
    .line 544
    .line 545
    move-result-object v2

    .line 546
    new-instance v3, Ljava/lang/StringBuilder;

    .line 547
    .line 548
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 549
    .line 550
    .line 551
    const-string v4, "dbReadChannel.read invalid param, position "

    .line 552
    .line 553
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 554
    .line 555
    .line 556
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    const-string p1, ", not in range("

    .line 560
    .line 561
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 562
    .line 563
    .line 564
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 565
    .line 566
    .line 567
    const-string p1, ", "

    .line 568
    .line 569
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 570
    .line 571
    .line 572
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 573
    .line 574
    .line 575
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object p1

    .line 579
    invoke-virtual {v2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 580
    .line 581
    .line 582
    monitor-exit v0

    .line 583
    return-object v1

    .line 584
    :cond_18
    :goto_b
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 585
    .line 586
    .line 587
    move-result-object v2

    .line 588
    new-instance v3, Ljava/lang/StringBuilder;

    .line 589
    .line 590
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 591
    .line 592
    .line 593
    const-string v4, "dbReadChannel.read invalid param, position="

    .line 594
    .line 595
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 596
    .line 597
    .line 598
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 599
    .line 600
    .line 601
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 602
    .line 603
    .line 604
    move-result-object p1

    .line 605
    invoke-virtual {v2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 606
    .line 607
    .line 608
    monitor-exit v0

    .line 609
    return-object v1

    .line 610
    :goto_c
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 611
    throw p1
.end method

.method public resumeGetItems()V
    .locals 0

    return-void
.end method

.method public setRealSize(I)V
    .locals 0

    return-void
.end method

.method public setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V
    .locals 0

    return-void
.end method

.method public size()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "try to get closed channel size."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 20
    .line 21
    const/4 v2, -0x1

    .line 22
    if-ne v1, v2, :cond_1

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 25
    .line 26
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 31
    .line 32
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->size(Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->mSize:I

    .line 42
    .line 43
    monitor-exit v0

    .line 44
    return v1

    .line 45
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw v1
.end method
