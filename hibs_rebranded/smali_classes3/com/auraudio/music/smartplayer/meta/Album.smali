.class public Lcom/auraudio/music/smartplayer/meta/Album;
.super Lcom/activeandroid/Model;
.source "SourceFile"


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "Album"
.end annotation


# static fields
.field public static final COL_Album:Ljava/lang/String; = "Name"

.field private static final COVER_SUFFIX:Ljava/lang/String; = "_cover.jpg"

.field private static final DEFAULT_BUFFER_SIZE:I = 0x8000

.field private static final TEMP_IMAGE_POSTFIX:Ljava/lang/String; = ".tmp"

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static mLowerName2Album:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/Album;",
            ">;"
        }
    .end annotation
.end field

.field private static mName2Album:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/Album;",
            ">;"
        }
    .end annotation
.end field

.field private static options:LS7/c;

.field public static sDefault_Album_Name:Ljava/lang/String;


# instance fields
.field public albumArtist:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "AlbumArtist"
    .end annotation
.end field

.field public artist:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Artist"
    .end annotation
.end field

.field public asciiname:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Ascii_Name"
    .end annotation
.end field

.field public asciinameString:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Ascii_Name_String"
    .end annotation
.end field

.field public count:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Count"
    .end annotation
.end field

.field public coverAudioPath:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "coverAudioPath"
    .end annotation
.end field

.field public currentAudiopaths:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "currentAudiopaths"
    .end annotation
.end field

.field private hasCover:Z

.field public idInMedaiStore:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "IdInMedaiStore"
    .end annotation
.end field

.field public isAllMmq:Ljava/lang/Integer;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "isAllMmq"
    .end annotation
.end field

.field public name:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Name"
        unique = true
    .end annotation
.end field

.field public style:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Style"
    .end annotation
.end field

.field public userScore:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "userScore"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v0, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 15
    .line 16
    new-instance v0, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mLowerName2Album:Ljava/util/HashMap;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/Album;->idInMedaiStore:I

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/Album;->count:I

    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/Album;->hasCover:Z

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/Album;->idInMedaiStore:I

    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/Album;->count:I

    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/Album;->hasCover:Z

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/Album;->name:Ljava/lang/String;

    .line 10
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    .line 11
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/Album;->style:Ljava/lang/String;

    return-void
.end method

.method public static synthetic access$000()Ljava/util/HashMap;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100()Ljava/util/HashMap;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mLowerName2Album:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public static addAlbum(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/Album;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/Album;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-virtual {p1, p0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/Album;->mLowerName2Album:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p1, p0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/Album;->save()Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method private checkValid()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/Album;->name:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    return v0
.end method

.method public static clearCache()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mLowerName2Album:Ljava/util/HashMap;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public static createAlbumForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->checkValid()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    :cond_1
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/Album;->sDefault_Album_Name:Ljava/lang/String;

    .line 23
    .line 24
    :cond_2
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->albumArtist:Ljava/lang/String;

    .line 29
    .line 30
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/Album;->mLowerName2Album:Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 41
    .line 42
    const/4 v4, 0x1

    .line 43
    if-eqz v3, :cond_b

    .line 44
    .line 45
    iget-object p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->name:Ljava/lang/String;

    .line 46
    .line 47
    iput-object p0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 48
    .line 49
    iget p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->count:I

    .line 50
    .line 51
    add-int/2addr p0, v4

    .line 52
    iput p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->count:I

    .line 53
    .line 54
    iget-object p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    .line 55
    .line 56
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p0, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    const/4 v4, 0x0

    .line 63
    if-eqz p0, :cond_5

    .line 64
    .line 65
    iget-object p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    .line 66
    .line 67
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->signSplit:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p0, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-eqz p0, :cond_6

    .line 74
    .line 75
    array-length v5, p0

    .line 76
    if-lez v5, :cond_6

    .line 77
    .line 78
    array-length v5, p0

    .line 79
    const/4 v6, 0x0

    .line 80
    :goto_0
    if-ge v6, v5, :cond_4

    .line 81
    .line 82
    aget-object v7, p0, v6

    .line 83
    .line 84
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-eqz v7, :cond_3

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    iget-object v0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    iput-object p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_5
    iget-object p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    if-nez p0, :cond_6

    .line 128
    .line 129
    new-instance p0, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    .line 133
    .line 134
    iget-object v0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    iput-object p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    .line 154
    .line 155
    :cond_6
    :goto_1
    iget-object p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->albumArtist:Ljava/lang/String;

    .line 156
    .line 157
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    if-eqz p0, :cond_7

    .line 162
    .line 163
    return-void

    .line 164
    :cond_7
    iget-object p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->albumArtist:Ljava/lang/String;

    .line 165
    .line 166
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->signSplit:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {p0, p1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    array-length p1, p0

    .line 173
    if-lez p1, :cond_9

    .line 174
    .line 175
    array-length p1, p0

    .line 176
    :goto_2
    if-ge v4, p1, :cond_9

    .line 177
    .line 178
    aget-object v0, p0, v4

    .line 179
    .line 180
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-eqz v0, :cond_8

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_8
    add-int/lit8 v4, v4, 0x1

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_9
    new-instance p0, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 193
    .line 194
    .line 195
    iget-object p1, v3, Lcom/auraudio/music/smartplayer/meta/Album;->albumArtist:Ljava/lang/String;

    .line 196
    .line 197
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 201
    .line 202
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    iput-object p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->albumArtist:Ljava/lang/String;

    .line 213
    .line 214
    :goto_3
    iget-object p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->style:Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 217
    .line 218
    .line 219
    move-result p0

    .line 220
    if-nez p0, :cond_a

    .line 221
    .line 222
    new-instance p0, Ljava/lang/StringBuilder;

    .line 223
    .line 224
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 225
    .line 226
    .line 227
    iget-object p1, v3, Lcom/auraudio/music/smartplayer/meta/Album;->style:Ljava/lang/String;

    .line 228
    .line 229
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    const-string p1, ","

    .line 233
    .line 234
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    iput-object p0, v3, Lcom/auraudio/music/smartplayer/meta/Album;->style:Ljava/lang/String;

    .line 245
    .line 246
    :cond_a
    return-void

    .line 247
    :cond_b
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 248
    .line 249
    invoke-direct {v2, p0, v0, v1}, Lcom/auraudio/music/smartplayer/meta/Album;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->StringToAscII2(Ljava/lang/String;)J

    .line 253
    .line 254
    .line 255
    move-result-wide v0

    .line 256
    iput-wide v0, v2, Lcom/auraudio/music/smartplayer/meta/Album;->asciiname:J

    .line 257
    .line 258
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->stringToAscII3ForUnlimitedLength(Ljava/lang/String;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    iput-object v0, v2, Lcom/auraudio/music/smartplayer/meta/Album;->asciinameString:Ljava/lang/String;

    .line 275
    .line 276
    iput v4, v2, Lcom/auraudio/music/smartplayer/meta/Album;->count:I

    .line 277
    .line 278
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 279
    .line 280
    iput-object v0, v2, Lcom/auraudio/music/smartplayer/meta/Album;->currentAudiopaths:Ljava/lang/String;

    .line 281
    .line 282
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->albumArtist:Ljava/lang/String;

    .line 283
    .line 284
    iput-object p1, v2, Lcom/auraudio/music/smartplayer/meta/Album;->albumArtist:Ljava/lang/String;

    .line 285
    .line 286
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 287
    .line 288
    invoke-virtual {p1, p0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/Album;->mLowerName2Album:Ljava/util/HashMap;

    .line 292
    .line 293
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object p0

    .line 297
    invoke-virtual {p1, p0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    return-void
.end method

.method public static deleteAll()V
    .locals 2

    .line 1
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static deleteAlum(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "Name=?"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v2, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object p0, v2, v3

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mLowerName2Album:Ljava/util/HashMap;

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method public static getAlbum(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/Album;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 8
    .line 9
    return-object p0
.end method

.method public static getAlbumByArtist(Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/Album;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 27
    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    .line 31
    .line 32
    if-nez v3, :cond_0

    .line 33
    .line 34
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/meta/Album;->artist:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return-object v0
.end method

.method public static getAlbumByStyle(Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/Album;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 27
    .line 28
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/meta/Album;->style:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v3, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    return-object v0
.end method

.method public static getAllAlbum()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Lcom/auraudio/music/smartplayer/meta/Album;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static getAndSaveAlbumCoverUrl()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/String;

    .line 22
    .line 23
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method

.method public static init(Landroid/content/Context;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->sDefault_Album_Name:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sput-object p0, Lcom/auraudio/music/smartplayer/meta/Album;->sDefault_Album_Name:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    new-instance p0, Lcom/auraudio/music/smartplayer/meta/Album$1;

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/Album$1;-><init>()V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-static {v0, p0}, LG6/a;->b(LG6/h;LG6/a$e;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Album;->initImageloader()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private static initImageloader()V
    .locals 2

    .line 1
    new-instance v0, LS7/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget v1, Lcom/auraudio/music/smartplayer/R$drawable;->album_default_pic:I

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LS7/c$b;->U(I)LS7/c$b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, v1}, LS7/c$b;->S(I)LS7/c$b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, LT7/d;->e:LT7/d;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, LW7/e;

    .line 34
    .line 35
    invoke-direct {v1}, LW7/e;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Landroid/os/Handler;

    .line 43
    .line 44
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->options:LS7/c;

    .line 56
    .line 57
    return-void
.end method

.method public static refresh()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mLowerName2Album:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/Album$2;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/Album$2;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-static {v1, v0}, LG6/a;->b(LG6/h;LG6/a$e;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static saveAll()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/String;

    .line 22
    .line 23
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/Album;->mName2Album:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/Album;->save()Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method

.method public static saveCover(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/Album;)V
    .locals 5

    .line 1
    iget-boolean v0, p3, Lcom/auraudio/music/smartplayer/meta/Album;->hasCover:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "album_cover"

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p0, "/"

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p0, "_cover.jpg"

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    new-instance p0, Ljava/io/File;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-direct {p0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 42
    .line 43
    .line 44
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v2, "audio-meta-file://"

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/Album;->options:LS7/c;

    .line 68
    .line 69
    invoke-virtual {p2, p1, v1}, LS7/e;->L(Ljava/lang/String;LS7/c;)Landroid/graphics/Bitmap;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    new-instance p2, Ljava/io/File;

    .line 76
    .line 77
    new-instance v1, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    const-string v0, ".tmp"

    .line 90
    .line 91
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const/4 v0, 0x1

    .line 102
    const/4 v1, 0x0

    .line 103
    :try_start_0
    new-instance v2, Ljava/io/BufferedOutputStream;

    .line 104
    .line 105
    new-instance v3, Ljava/io/FileOutputStream;

    .line 106
    .line 107
    invoke-direct {v3, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 108
    .line 109
    .line 110
    const v4, 0x8000

    .line 111
    .line 112
    .line 113
    invoke-direct {v2, v3, v4}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;I)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 114
    .line 115
    .line 116
    :try_start_1
    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 117
    .line 118
    const/16 v3, 0x64

    .line 119
    .line 120
    invoke-virtual {p1, v1, v3, v2}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 121
    .line 122
    .line 123
    move-result v1
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 124
    invoke-static {v2}, La8/c;->a(Ljava/io/Closeable;)V

    .line 125
    .line 126
    .line 127
    if-eqz v1, :cond_0

    .line 128
    .line 129
    invoke-virtual {p2, p0}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    if-nez p0, :cond_0

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_0
    iput-boolean v0, p3, Lcom/auraudio/music/smartplayer/meta/Album;->hasCover:Z

    .line 137
    .line 138
    if-nez v1, :cond_1

    .line 139
    .line 140
    :goto_0
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :catchall_0
    move-exception p0

    .line 145
    move-object v1, v2

    .line 146
    goto :goto_3

    .line 147
    :catch_0
    move-exception p0

    .line 148
    move-object v1, v2

    .line 149
    goto :goto_1

    .line 150
    :catchall_1
    move-exception p0

    .line 151
    goto :goto_3

    .line 152
    :catch_1
    move-exception p0

    .line 153
    :goto_1
    :try_start_2
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 154
    .line 155
    .line 156
    invoke-static {v1}, La8/c;->a(Ljava/io/Closeable;)V

    .line 157
    .line 158
    .line 159
    iput-boolean v0, p3, Lcom/auraudio/music/smartplayer/meta/Album;->hasCover:Z

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_1
    :goto_2
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 163
    .line 164
    .line 165
    goto :goto_4

    .line 166
    :goto_3
    invoke-static {v1}, La8/c;->a(Ljava/io/Closeable;)V

    .line 167
    .line 168
    .line 169
    iput-boolean v0, p3, Lcom/auraudio/music/smartplayer/meta/Album;->hasCover:Z

    .line 170
    .line 171
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 172
    .line 173
    .line 174
    throw p0

    .line 175
    :cond_2
    :goto_4
    return-void
.end method


# virtual methods
.method public save()Ljava/lang/Long;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/Album;->checkValid()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-super {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method
