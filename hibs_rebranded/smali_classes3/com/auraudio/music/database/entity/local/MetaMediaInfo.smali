.class public Lcom/auraudio/music/database/entity/local/MetaMediaInfo;
.super Lcom/auraudio/music/database/entity/BaseModel;
.source "SourceFile"


# annotations
.annotation build Lio/objectbox/annotation/Entity;
.end annotation


# instance fields
.field public album:Ljava/lang/String;

.field public albumArtist:Ljava/lang/String;

.field public artist:Ljava/lang/String;

.field public audiotype:I

.field public bitRate:J

.field public channel:I

.field public codecInfo:Ljava/lang/String;

.field public comment:Ljava/lang/String;

.field public cuename:Ljava/lang/String;

.field public diskNo:I

.field public expired_at:J

.field public flags:I

.field public index:I

.field public isMmqEncoding:I

.field public length:J

.field public name:Ljava/lang/String;

.field public path:Ljava/lang/String;

.field public quality:I

.field public saFormat:I

.field public sampleRate:J

.field public sampleSize:I

.field public size:J

.field public startLocationMilli:J

.field public style:Ljava/lang/String;

.field public trackNo:I

.field public uri:Ljava/lang/String;
    .annotation build LU9/n;
    .end annotation

    .annotation build LU9/x;
    .end annotation
.end field

.field public year:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/database/entity/BaseModel;-><init>()V

    const-wide/16 v0, 0x0

    .line 2
    iput-wide v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->expired_at:J

    return-void
.end method

.method public constructor <init>(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/database/entity/BaseModel;-><init>()V

    const-wide/16 v0, 0x0

    .line 4
    iput-wide v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->expired_at:J

    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->b(Lcom/hiby/music/sdk/MediaInfo;)V

    return-void
.end method


# virtual methods
.method public a()Lcom/hiby/music/sdk/MediaInfo;
    .locals 3

    .line 1
    new-instance v0, Lcom/hiby/music/sdk/MediaInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->name:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 9
    .line 10
    iget-wide v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->startLocationMilli:J

    .line 11
    .line 12
    long-to-int v2, v1

    .line 13
    iput v2, v0, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 14
    .line 15
    iget-wide v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->length:J

    .line 16
    .line 17
    long-to-int v2, v1

    .line 18
    iput v2, v0, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 19
    .line 20
    iget-wide v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->size:J

    .line 21
    .line 22
    iput-wide v1, v0, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->comment:Ljava/lang/String;

    .line 25
    .line 26
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->album:Ljava/lang/String;

    .line 29
    .line 30
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->artist:Ljava/lang/String;

    .line 33
    .line 34
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->style:Ljava/lang/String;

    .line 37
    .line 38
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->year:Ljava/lang/String;

    .line 41
    .line 42
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 43
    .line 44
    iget-wide v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->bitRate:J

    .line 45
    .line 46
    iput-wide v1, v0, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 47
    .line 48
    iget-wide v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->sampleRate:J

    .line 49
    .line 50
    iput-wide v1, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 51
    .line 52
    iget v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->channel:I

    .line 53
    .line 54
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 55
    .line 56
    iget v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->quality:I

    .line 57
    .line 58
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 59
    .line 60
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->path:Ljava/lang/String;

    .line 61
    .line 62
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->codecInfo:Ljava/lang/String;

    .line 65
    .line 66
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    .line 67
    .line 68
    iget v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->trackNo:I

    .line 69
    .line 70
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    .line 71
    .line 72
    iget v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->diskNo:I

    .line 73
    .line 74
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    .line 75
    .line 76
    iget v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->flags:I

    .line 77
    .line 78
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->flags:I

    .line 79
    .line 80
    iget v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->index:I

    .line 81
    .line 82
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 83
    .line 84
    iget v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->audiotype:I

    .line 85
    .line 86
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 87
    .line 88
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->cuename:Ljava/lang/String;

    .line 89
    .line 90
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 91
    .line 92
    iget v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->saFormat:I

    .line 93
    .line 94
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 95
    .line 96
    iget v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->isMmqEncoding:I

    .line 97
    .line 98
    iput v1, v0, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    .line 99
    .line 100
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->albumArtist:Ljava/lang/String;

    .line 101
    .line 102
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 103
    .line 104
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->uri:Ljava/lang/String;

    .line 105
    .line 106
    iput-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->uri:Ljava/lang/String;

    .line 107
    .line 108
    return-object v0
.end method

.method public b(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->name:Ljava/lang/String;

    .line 4
    .line 5
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 6
    .line 7
    int-to-long v0, v0

    .line 8
    iput-wide v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->startLocationMilli:J

    .line 9
    .line 10
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 11
    .line 12
    int-to-long v0, v0

    .line 13
    iput-wide v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->length:J

    .line 14
    .line 15
    iget-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 16
    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->size:J

    .line 18
    .line 19
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->comment:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->album:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->artist:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->style:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->year:Ljava/lang/String;

    .line 38
    .line 39
    iget-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 40
    .line 41
    iput-wide v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->bitRate:J

    .line 42
    .line 43
    iget-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 44
    .line 45
    iput-wide v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->sampleRate:J

    .line 46
    .line 47
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 48
    .line 49
    iput v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->channel:I

    .line 50
    .line 51
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 52
    .line 53
    iput v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->quality:I

    .line 54
    .line 55
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 56
    .line 57
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->path:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    .line 60
    .line 61
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->codecInfo:Ljava/lang/String;

    .line 62
    .line 63
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    .line 64
    .line 65
    iput v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->trackNo:I

    .line 66
    .line 67
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    .line 68
    .line 69
    iput v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->diskNo:I

    .line 70
    .line 71
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->flags:I

    .line 72
    .line 73
    iput v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->flags:I

    .line 74
    .line 75
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 76
    .line 77
    iput v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->index:I

    .line 78
    .line 79
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 80
    .line 81
    iput v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->audiotype:I

    .line 82
    .line 83
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 84
    .line 85
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->cuename:Ljava/lang/String;

    .line 86
    .line 87
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 88
    .line 89
    iput v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->saFormat:I

    .line 90
    .line 91
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    .line 92
    .line 93
    iput v0, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->isMmqEncoding:I

    .line 94
    .line 95
    iget-object p1, p1, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 96
    .line 97
    iput-object p1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->albumArtist:Ljava/lang/String;

    .line 98
    .line 99
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "MetaMediaInfo{uri=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->uri:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x27

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, ", name=\'"

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->name:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, ", startLocationMilli="

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-wide v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->startLocationMilli:J

    .line 40
    .line 41
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, ", length="

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-wide v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->length:J

    .line 50
    .line 51
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, ", size="

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget-wide v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->size:J

    .line 60
    .line 61
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, ", comment=\'"

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->comment:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v2, ", album=\'"

    .line 78
    .line 79
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-object v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->album:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v2, ", artist=\'"

    .line 91
    .line 92
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    iget-object v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->artist:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v2, ", style=\'"

    .line 104
    .line 105
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-object v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->style:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v2, ", year=\'"

    .line 117
    .line 118
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    iget-object v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->year:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v2, ", bitRate="

    .line 130
    .line 131
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    iget-wide v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->bitRate:J

    .line 135
    .line 136
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v2, ", sampleRate="

    .line 140
    .line 141
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    iget-wide v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->sampleRate:J

    .line 145
    .line 146
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v2, ", sampleSize="

    .line 150
    .line 151
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    iget v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->sampleSize:I

    .line 155
    .line 156
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    const-string v2, ", channel="

    .line 160
    .line 161
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    iget v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->channel:I

    .line 165
    .line 166
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string v2, ", quality="

    .line 170
    .line 171
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    iget v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->quality:I

    .line 175
    .line 176
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    const-string v2, ", path=\'"

    .line 180
    .line 181
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    iget-object v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->path:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    const-string v2, ", codecInfo=\'"

    .line 193
    .line 194
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    iget-object v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->codecInfo:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    const-string v2, ", trackNo="

    .line 206
    .line 207
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    iget v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->trackNo:I

    .line 211
    .line 212
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    const-string v2, ", diskNo="

    .line 216
    .line 217
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    iget v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->diskNo:I

    .line 221
    .line 222
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    const-string v2, ", flags="

    .line 226
    .line 227
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    iget v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->flags:I

    .line 231
    .line 232
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    const-string v2, ", index="

    .line 236
    .line 237
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    iget v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->index:I

    .line 241
    .line 242
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    const-string v2, ", audiotype="

    .line 246
    .line 247
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    iget v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->audiotype:I

    .line 251
    .line 252
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    const-string v2, ", cuename=\'"

    .line 256
    .line 257
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    iget-object v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->cuename:Ljava/lang/String;

    .line 261
    .line 262
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    const-string v2, ", saFormat="

    .line 269
    .line 270
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    iget v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->saFormat:I

    .line 274
    .line 275
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    const-string v2, ", isMmqEncoding="

    .line 279
    .line 280
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    iget v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->isMmqEncoding:I

    .line 284
    .line 285
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    const-string v2, ", albumArtist=\'"

    .line 289
    .line 290
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    iget-object v2, p0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->albumArtist:Ljava/lang/String;

    .line 294
    .line 295
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    const/16 v1, 0x7d

    .line 302
    .line 303
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    return-object v0
.end method
