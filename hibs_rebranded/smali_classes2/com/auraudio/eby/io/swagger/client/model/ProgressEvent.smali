.class public final enum Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation runtime Lcom/google/gson/annotations/JsonAdapter;
    value = Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent$Adapter;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent$Adapter;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum c:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum d:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum e:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum f:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum g:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum h:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum i:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum j:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum k:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum l:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum m:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum n:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final enum o:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

.field public static final synthetic p:[Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "TimeUpdate"

    .line 5
    .line 6
    const-string v3, "TIMEUPDATE"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->b:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "Pause"

    .line 17
    .line 18
    const-string v3, "PAUSE"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->c:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "Unpause"

    .line 29
    .line 30
    const-string v3, "UNPAUSE"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->d:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 36
    .line 37
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "VolumeChange"

    .line 41
    .line 42
    const-string v3, "VOLUMECHANGE"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->e:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 48
    .line 49
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "RepeatModeChange"

    .line 53
    .line 54
    const-string v3, "REPEATMODECHANGE"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->f:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 60
    .line 61
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "AudioTrackChange"

    .line 65
    .line 66
    const-string v3, "AUDIOTRACKCHANGE"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->g:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 72
    .line 73
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const-string v2, "SubtitleTrackChange"

    .line 77
    .line 78
    const-string v3, "SUBTITLETRACKCHANGE"

    .line 79
    .line 80
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->h:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 84
    .line 85
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 86
    .line 87
    const/4 v1, 0x7

    .line 88
    const-string v2, "PlaylistItemMove"

    .line 89
    .line 90
    const-string v3, "PLAYLISTITEMMOVE"

    .line 91
    .line 92
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->i:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 96
    .line 97
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 98
    .line 99
    const/16 v1, 0x8

    .line 100
    .line 101
    const-string v2, "PlaylistItemRemove"

    .line 102
    .line 103
    const-string v3, "PLAYLISTITEMREMOVE"

    .line 104
    .line 105
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->j:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 109
    .line 110
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 111
    .line 112
    const/16 v1, 0x9

    .line 113
    .line 114
    const-string v2, "PlaylistItemAdd"

    .line 115
    .line 116
    const-string v3, "PLAYLISTITEMADD"

    .line 117
    .line 118
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 119
    .line 120
    .line 121
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->k:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 122
    .line 123
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 124
    .line 125
    const/16 v1, 0xa

    .line 126
    .line 127
    const-string v2, "QualityChange"

    .line 128
    .line 129
    const-string v3, "QUALITYCHANGE"

    .line 130
    .line 131
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->l:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 135
    .line 136
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 137
    .line 138
    const/16 v1, 0xb

    .line 139
    .line 140
    const-string v2, "StateChange"

    .line 141
    .line 142
    const-string v3, "STATECHANGE"

    .line 143
    .line 144
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 145
    .line 146
    .line 147
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->m:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 148
    .line 149
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 150
    .line 151
    const/16 v1, 0xc

    .line 152
    .line 153
    const-string v2, "SubtitleOffsetChange"

    .line 154
    .line 155
    const-string v3, "SUBTITLEOFFSETCHANGE"

    .line 156
    .line 157
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 158
    .line 159
    .line 160
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->n:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 161
    .line 162
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 163
    .line 164
    const/16 v1, 0xd

    .line 165
    .line 166
    const-string v2, "PlaybackRateChange"

    .line 167
    .line 168
    const-string v3, "PLAYBACKRATECHANGE"

    .line 169
    .line 170
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 171
    .line 172
    .line 173
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->o:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 174
    .line 175
    invoke-static {}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->a()[Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->p:[Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 180
    .line 181
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a()[Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;
    .locals 3

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    new-array v0, v0, [Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 4
    .line 5
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->b:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput-object v1, v0, v2

    .line 9
    .line 10
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->c:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->d:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->e:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    aput-object v1, v0, v2

    .line 24
    .line 25
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->f:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    aput-object v1, v0, v2

    .line 29
    .line 30
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->g:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    aput-object v1, v0, v2

    .line 34
    .line 35
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->h:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 36
    .line 37
    const/4 v2, 0x6

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->i:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 41
    .line 42
    const/4 v2, 0x7

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->j:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 46
    .line 47
    const/16 v2, 0x8

    .line 48
    .line 49
    aput-object v1, v0, v2

    .line 50
    .line 51
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->k:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 52
    .line 53
    const/16 v2, 0x9

    .line 54
    .line 55
    aput-object v1, v0, v2

    .line 56
    .line 57
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->l:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 58
    .line 59
    const/16 v2, 0xa

    .line 60
    .line 61
    aput-object v1, v0, v2

    .line 62
    .line 63
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->m:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 64
    .line 65
    const/16 v2, 0xb

    .line 66
    .line 67
    aput-object v1, v0, v2

    .line 68
    .line 69
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->n:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 70
    .line 71
    const/16 v2, 0xc

    .line 72
    .line 73
    aput-object v1, v0, v2

    .line 74
    .line 75
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->o:Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 76
    .line 77
    const/16 v2, 0xd

    .line 78
    .line 79
    aput-object v1, v0, v2

    .line 80
    .line 81
    return-object v0
.end method

.method public static b(Ljava/lang/String;)Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->values()[Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget-object v4, v3, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    return-object v3

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->p:[Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/eby/io/swagger/client/model/ProgressEvent;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
