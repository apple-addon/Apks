.class public final Lbe/k;
.super Loe/a;
.source "MusicApp"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lbe/k;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:[Ljava/lang/String;

.field public static final e:LK9/i;


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:Landroid/os/Bundle;

.field public c:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const-string v2, "int"

    .line 2
    .line 3
    const-string v3, "double"

    .line 4
    .line 5
    const-string v0, "none"

    .line 6
    .line 7
    const-string v1, "String"

    .line 8
    .line 9
    const-string v4, "ISO-8601 date String"

    .line 10
    .line 11
    const-string v5, "Time in milliseconds as long"

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lbe/k;->d:[Ljava/lang/String;

    .line 18
    .line 19
    new-instance v0, Lbe/X;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lbe/k;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 25
    .line 26
    new-instance v0, LK9/i;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v1, Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v1, v0, LK9/i;->a:Ljava/lang/Object;

    .line 37
    .line 38
    new-instance v1, Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v1, v0, LK9/i;->b:Ljava/util/Map;

    .line 44
    .line 45
    new-instance v1, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v1, v0, LK9/i;->c:Ljava/util/Map;

    .line 51
    .line 52
    const-string v1, "com.google.android.gms.cast.metadata.CREATION_DATE"

    .line 53
    .line 54
    const-string v2, "creationDateTime"

    .line 55
    .line 56
    const/4 v3, 0x4

    .line 57
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v1, "com.google.android.gms.cast.metadata.RELEASE_DATE"

    .line 61
    .line 62
    const-string v2, "releaseDate"

    .line 63
    .line 64
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string v1, "com.google.android.gms.cast.metadata.BROADCAST_DATE"

    .line 68
    .line 69
    const-string v2, "originalAirdate"

    .line 70
    .line 71
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string v1, "com.google.android.gms.cast.metadata.TITLE"

    .line 75
    .line 76
    const-string v2, "title"

    .line 77
    .line 78
    const/4 v3, 0x1

    .line 79
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string v1, "com.google.android.gms.cast.metadata.SUBTITLE"

    .line 83
    .line 84
    const-string v2, "subtitle"

    .line 85
    .line 86
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string v1, "com.google.android.gms.cast.metadata.ARTIST"

    .line 90
    .line 91
    const-string v2, "artist"

    .line 92
    .line 93
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const-string v1, "com.google.android.gms.cast.metadata.ALBUM_ARTIST"

    .line 97
    .line 98
    const-string v2, "albumArtist"

    .line 99
    .line 100
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    const-string v1, "com.google.android.gms.cast.metadata.ALBUM_TITLE"

    .line 104
    .line 105
    const-string v2, "albumName"

    .line 106
    .line 107
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    const-string v1, "com.google.android.gms.cast.metadata.COMPOSER"

    .line 111
    .line 112
    const-string v2, "composer"

    .line 113
    .line 114
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    const-string v1, "com.google.android.gms.cast.metadata.DISC_NUMBER"

    .line 118
    .line 119
    const-string v2, "discNumber"

    .line 120
    .line 121
    const/4 v4, 0x2

    .line 122
    invoke-virtual {v0, v4, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    const-string v1, "com.google.android.gms.cast.metadata.TRACK_NUMBER"

    .line 126
    .line 127
    const-string v2, "trackNumber"

    .line 128
    .line 129
    invoke-virtual {v0, v4, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    const-string v1, "com.google.android.gms.cast.metadata.SEASON_NUMBER"

    .line 133
    .line 134
    const-string v2, "season"

    .line 135
    .line 136
    invoke-virtual {v0, v4, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    const-string v1, "com.google.android.gms.cast.metadata.EPISODE_NUMBER"

    .line 140
    .line 141
    const-string v2, "episode"

    .line 142
    .line 143
    invoke-virtual {v0, v4, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    const-string v1, "com.google.android.gms.cast.metadata.SERIES_TITLE"

    .line 147
    .line 148
    const-string v2, "seriesTitle"

    .line 149
    .line 150
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const-string v1, "com.google.android.gms.cast.metadata.STUDIO"

    .line 154
    .line 155
    const-string v2, "studio"

    .line 156
    .line 157
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    const-string v1, "com.google.android.gms.cast.metadata.WIDTH"

    .line 161
    .line 162
    const-string v2, "width"

    .line 163
    .line 164
    invoke-virtual {v0, v4, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    const-string v1, "com.google.android.gms.cast.metadata.HEIGHT"

    .line 168
    .line 169
    const-string v2, "height"

    .line 170
    .line 171
    invoke-virtual {v0, v4, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    const-string v1, "com.google.android.gms.cast.metadata.LOCATION_NAME"

    .line 175
    .line 176
    const-string v2, "location"

    .line 177
    .line 178
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    const-string v1, "com.google.android.gms.cast.metadata.LOCATION_LATITUDE"

    .line 182
    .line 183
    const-string v2, "latitude"

    .line 184
    .line 185
    const/4 v5, 0x3

    .line 186
    invoke-virtual {v0, v5, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    const-string v1, "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE"

    .line 190
    .line 191
    const-string v2, "longitude"

    .line 192
    .line 193
    invoke-virtual {v0, v5, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    const-string v1, "com.google.android.gms.cast.metadata.SECTION_DURATION"

    .line 197
    .line 198
    const-string v2, "sectionDuration"

    .line 199
    .line 200
    const/4 v5, 0x5

    .line 201
    invoke-virtual {v0, v5, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    const-string v1, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA"

    .line 205
    .line 206
    const-string v2, "sectionStartTimeInMedia"

    .line 207
    .line 208
    invoke-virtual {v0, v5, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    const-string v1, "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME"

    .line 212
    .line 213
    const-string v2, "sectionStartAbsoluteTime"

    .line 214
    .line 215
    invoke-virtual {v0, v5, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    const-string v1, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER"

    .line 219
    .line 220
    const-string v2, "sectionStartTimeInContainer"

    .line 221
    .line 222
    invoke-virtual {v0, v5, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    const-string v1, "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID"

    .line 226
    .line 227
    const-string v2, "queueItemId"

    .line 228
    .line 229
    invoke-virtual {v0, v4, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    const-string v1, "com.google.android.gms.cast.metadata.BOOK_TITLE"

    .line 233
    .line 234
    const-string v2, "bookTitle"

    .line 235
    .line 236
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    const-string v1, "com.google.android.gms.cast.metadata.CHAPTER_NUMBER"

    .line 240
    .line 241
    const-string v2, "chapterNumber"

    .line 242
    .line 243
    invoke-virtual {v0, v4, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    const-string v1, "com.google.android.gms.cast.metadata.CHAPTER_TITLE"

    .line 247
    .line 248
    const-string v2, "chapterTitle"

    .line 249
    .line 250
    invoke-virtual {v0, v3, v1, v2}, LK9/i;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    sput-object v0, Lbe/k;->e:LK9/i;

    .line 254
    .line 255
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lbe/k;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    invoke-direct {p0, v0, v1, p1}, Lbe/k;-><init>(Ljava/util/ArrayList;Landroid/os/Bundle;I)V

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;Landroid/os/Bundle;I)V
    .locals 0

    .line 3
    invoke-direct {p0}, Loe/a;-><init>()V

    .line 4
    iput-object p1, p0, Lbe/k;->a:Ljava/util/ArrayList;

    iput-object p2, p0, Lbe/k;->b:Landroid/os/Bundle;

    iput p3, p0, Lbe/k;->c:I

    return-void
.end method

.method public static b0(ILjava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    sget-object v0, Lbe/k;->e:LK9/i;

    .line 8
    .line 9
    iget-object v0, v0, LK9/i;->c:Ljava/util/Map;

    .line 10
    .line 11
    check-cast v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/Integer;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    if-eq v0, p0, :cond_2

    .line 28
    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    sget-object v1, Lbe/k;->d:[Ljava/lang/String;

    .line 35
    .line 36
    aget-object p0, v1, p0

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    add-int/lit8 v1, v1, 0x15

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    new-instance v3, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    add-int/2addr v1, v2

    .line 55
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 56
    .line 57
    .line 58
    const-string v1, "Value for "

    .line 59
    .line 60
    const-string v2, " must be a "

    .line 61
    .line 62
    invoke-static {v3, v1, p1, v2, p0}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_2
    :goto_1
    return-void

    .line 71
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 72
    .line 73
    const-string p1, "null and empty keys are not allowed"

    .line 74
    .line 75
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p0
.end method

.method public static g0(Landroid/os/Bundle;Landroid/os/Bundle;)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/os/BaseBundle;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/os/BaseBundle;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_5

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    instance-of v4, v2, Landroid/os/Bundle;

    .line 41
    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    instance-of v4, v3, Landroid/os/Bundle;

    .line 45
    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    move-object v4, v2

    .line 49
    check-cast v4, Landroid/os/Bundle;

    .line 50
    .line 51
    move-object v5, v3

    .line 52
    check-cast v5, Landroid/os/Bundle;

    .line 53
    .line 54
    invoke-static {v4, v5}, Lbe/k;->g0(Landroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_4

    .line 59
    .line 60
    :cond_2
    if-nez v2, :cond_3

    .line 61
    .line 62
    if-nez v3, :cond_4

    .line 63
    .line 64
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_1

    .line 76
    .line 77
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 78
    return p0

    .line 79
    :cond_5
    const/4 p0, 0x1

    .line 80
    return p0
.end method


# virtual methods
.method public final a0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Lbe/k;->b0(ILjava/lang/String;)V

    .line 3
    .line 4
    .line 5
    iget-object p0, p0, Lbe/k;->b:Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final d0()Lorg/json/JSONObject;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lorg/json/JSONObject;

    .line 4
    .line 5
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    const-string v2, "metadataType"

    .line 9
    .line 10
    iget v3, v0, Lbe/k;->c:I

    .line 11
    .line 12
    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    :catch_0
    iget-object v2, v0, Lbe/k;->a:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-static {v2}, Lhe/a;->b(Ljava/util/ArrayList;)Lorg/json/JSONArray;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    :try_start_1
    const-string v3, "images"

    .line 28
    .line 29
    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 30
    .line 31
    .line 32
    :catch_1
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iget v3, v0, Lbe/k;->c:I

    .line 38
    .line 39
    const-string v4, "com.google.android.gms.cast.metadata.RELEASE_DATE"

    .line 40
    .line 41
    const/4 v5, 0x5

    .line 42
    const/4 v6, 0x4

    .line 43
    const/4 v7, 0x3

    .line 44
    const/4 v8, 0x2

    .line 45
    const/4 v9, 0x1

    .line 46
    const-string v10, "com.google.android.gms.cast.metadata.SUBTITLE"

    .line 47
    .line 48
    const-string v11, "com.google.android.gms.cast.metadata.TITLE"

    .line 49
    .line 50
    if-eqz v3, :cond_6

    .line 51
    .line 52
    if-eq v3, v9, :cond_5

    .line 53
    .line 54
    if-eq v3, v8, :cond_4

    .line 55
    .line 56
    if-eq v3, v7, :cond_3

    .line 57
    .line 58
    if-eq v3, v6, :cond_2

    .line 59
    .line 60
    if-eq v3, v5, :cond_1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    const-string v3, "com.google.android.gms.cast.metadata.BOOK_TITLE"

    .line 64
    .line 65
    const-string v4, "com.google.android.gms.cast.metadata.CHAPTER_TITLE"

    .line 66
    .line 67
    const-string v12, "com.google.android.gms.cast.metadata.CHAPTER_NUMBER"

    .line 68
    .line 69
    filled-new-array {v4, v12, v11, v3, v10}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-static {v2, v3}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    const-string v14, "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE"

    .line 78
    .line 79
    const-string v15, "com.google.android.gms.cast.metadata.WIDTH"

    .line 80
    .line 81
    const-string v10, "com.google.android.gms.cast.metadata.TITLE"

    .line 82
    .line 83
    const-string v11, "com.google.android.gms.cast.metadata.ARTIST"

    .line 84
    .line 85
    const-string v12, "com.google.android.gms.cast.metadata.LOCATION_NAME"

    .line 86
    .line 87
    const-string v13, "com.google.android.gms.cast.metadata.LOCATION_LATITUDE"

    .line 88
    .line 89
    const-string v16, "com.google.android.gms.cast.metadata.HEIGHT"

    .line 90
    .line 91
    const-string v17, "com.google.android.gms.cast.metadata.CREATION_DATE"

    .line 92
    .line 93
    filled-new-array/range {v10 .. v17}, [Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-static {v2, v3}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_3
    const-string v14, "com.google.android.gms.cast.metadata.COMPOSER"

    .line 102
    .line 103
    const-string v15, "com.google.android.gms.cast.metadata.TRACK_NUMBER"

    .line 104
    .line 105
    const-string v10, "com.google.android.gms.cast.metadata.TITLE"

    .line 106
    .line 107
    const-string v11, "com.google.android.gms.cast.metadata.ARTIST"

    .line 108
    .line 109
    const-string v12, "com.google.android.gms.cast.metadata.ALBUM_TITLE"

    .line 110
    .line 111
    const-string v13, "com.google.android.gms.cast.metadata.ALBUM_ARTIST"

    .line 112
    .line 113
    const-string v16, "com.google.android.gms.cast.metadata.DISC_NUMBER"

    .line 114
    .line 115
    const-string v17, "com.google.android.gms.cast.metadata.RELEASE_DATE"

    .line 116
    .line 117
    filled-new-array/range {v10 .. v17}, [Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-static {v2, v3}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_4
    const-string v3, "com.google.android.gms.cast.metadata.SERIES_TITLE"

    .line 126
    .line 127
    const-string v4, "com.google.android.gms.cast.metadata.SEASON_NUMBER"

    .line 128
    .line 129
    const-string v10, "com.google.android.gms.cast.metadata.EPISODE_NUMBER"

    .line 130
    .line 131
    const-string v12, "com.google.android.gms.cast.metadata.BROADCAST_DATE"

    .line 132
    .line 133
    filled-new-array {v11, v3, v4, v10, v12}, [Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-static {v2, v3}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_5
    const-string v3, "com.google.android.gms.cast.metadata.STUDIO"

    .line 142
    .line 143
    filled-new-array {v11, v3, v10, v4}, [Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-static {v2, v3}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_6
    const-string v3, "com.google.android.gms.cast.metadata.ARTIST"

    .line 152
    .line 153
    filled-new-array {v11, v3, v10, v4}, [Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    invoke-static {v2, v3}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    :goto_0
    const-string v3, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA"

    .line 161
    .line 162
    const-string v4, "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME"

    .line 163
    .line 164
    const-string v10, "com.google.android.gms.cast.metadata.SECTION_DURATION"

    .line 165
    .line 166
    const-string v11, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER"

    .line 167
    .line 168
    const-string v12, "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID"

    .line 169
    .line 170
    filled-new-array {v10, v3, v4, v11, v12}, [Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    invoke-static {v2, v3}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    :try_start_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    :cond_7
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 182
    .line 183
    .line 184
    move-result v3
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    .line 185
    iget-object v4, v0, Lbe/k;->b:Landroid/os/Bundle;

    .line 186
    .line 187
    if-eqz v3, :cond_d

    .line 188
    .line 189
    :try_start_3
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    check-cast v3, Ljava/lang/String;

    .line 194
    .line 195
    if-eqz v3, :cond_7

    .line 196
    .line 197
    invoke-virtual {v4, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 198
    .line 199
    .line 200
    move-result v10

    .line 201
    if-eqz v10, :cond_7

    .line 202
    .line 203
    sget-object v10, Lbe/k;->e:LK9/i;

    .line 204
    .line 205
    iget-object v11, v10, LK9/i;->a:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v11, Ljava/util/HashMap;

    .line 208
    .line 209
    invoke-virtual {v11, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v11

    .line 213
    check-cast v11, Ljava/lang/String;

    .line 214
    .line 215
    if-eqz v11, :cond_7

    .line 216
    .line 217
    iget-object v10, v10, LK9/i;->c:Ljava/util/Map;

    .line 218
    .line 219
    check-cast v10, Ljava/util/HashMap;

    .line 220
    .line 221
    invoke-virtual {v10, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v10

    .line 225
    check-cast v10, Ljava/lang/Integer;

    .line 226
    .line 227
    if-eqz v10, :cond_8

    .line 228
    .line 229
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 230
    .line 231
    .line 232
    move-result v10

    .line 233
    goto :goto_2

    .line 234
    :cond_8
    const/4 v10, 0x0

    .line 235
    :goto_2
    if-eq v10, v9, :cond_c

    .line 236
    .line 237
    if-eq v10, v8, :cond_b

    .line 238
    .line 239
    if-eq v10, v7, :cond_a

    .line 240
    .line 241
    if-eq v10, v6, :cond_c

    .line 242
    .line 243
    if-eq v10, v5, :cond_9

    .line 244
    .line 245
    goto :goto_1

    .line 246
    :cond_9
    invoke-virtual {v4, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 247
    .line 248
    .line 249
    move-result-wide v3

    .line 250
    sget-object v10, Lge/a;->a:Ljava/util/regex/Pattern;

    .line 251
    .line 252
    long-to-double v3, v3

    .line 253
    const-wide v12, 0x408f400000000000L    # 1000.0

    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    div-double/2addr v3, v12

    .line 259
    invoke-virtual {v1, v11, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 260
    .line 261
    .line 262
    goto :goto_1

    .line 263
    :cond_a
    invoke-virtual {v4, v3}, Landroid/os/BaseBundle;->getDouble(Ljava/lang/String;)D

    .line 264
    .line 265
    .line 266
    move-result-wide v3

    .line 267
    invoke-virtual {v1, v11, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 268
    .line 269
    .line 270
    goto :goto_1

    .line 271
    :cond_b
    invoke-virtual {v4, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    invoke-virtual {v1, v11, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 276
    .line 277
    .line 278
    goto :goto_1

    .line 279
    :cond_c
    invoke-virtual {v4, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    invoke-virtual {v1, v11, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 284
    .line 285
    .line 286
    goto :goto_1

    .line 287
    :cond_d
    invoke-virtual {v4}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    :cond_e
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-eqz v2, :cond_11

    .line 300
    .line 301
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    check-cast v2, Ljava/lang/String;

    .line 306
    .line 307
    const-string v3, "com.google."

    .line 308
    .line 309
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 310
    .line 311
    .line 312
    move-result v3

    .line 313
    if-nez v3, :cond_e

    .line 314
    .line 315
    invoke-virtual {v4, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    instance-of v5, v3, Ljava/lang/String;

    .line 320
    .line 321
    if-eqz v5, :cond_f

    .line 322
    .line 323
    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 324
    .line 325
    .line 326
    goto :goto_3

    .line 327
    :cond_f
    instance-of v5, v3, Ljava/lang/Integer;

    .line 328
    .line 329
    if-eqz v5, :cond_10

    .line 330
    .line 331
    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 332
    .line 333
    .line 334
    goto :goto_3

    .line 335
    :cond_10
    instance-of v5, v3, Ljava/lang/Double;

    .line 336
    .line 337
    if-eqz v5, :cond_e

    .line 338
    .line 339
    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 340
    .line 341
    .line 342
    goto :goto_3

    .line 343
    :catch_2
    :cond_11
    return-object v1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Lbe/k;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Lbe/k;

    .line 10
    .line 11
    iget-object v0, p1, Lbe/k;->b:Landroid/os/Bundle;

    .line 12
    .line 13
    iget-object v1, p0, Lbe/k;->b:Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lbe/k;->g0(Landroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object p0, p0, Lbe/k;->a:Ljava/util/ArrayList;

    .line 22
    .line 23
    iget-object p1, p1, Lbe/k;->a:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    :goto_0
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public final f0(Lorg/json/JSONObject;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "metadataType"

    .line 6
    .line 7
    iget-object v3, v0, Lbe/k;->b:Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-virtual {v3}, Landroid/os/Bundle;->clear()V

    .line 10
    .line 11
    .line 12
    iget-object v4, v0, Lbe/k;->a:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-interface {v4}, Ljava/util/List;->clear()V

    .line 15
    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    iput v5, v0, Lbe/k;->c:I

    .line 19
    .line 20
    :try_start_0
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    iput v6, v0, Lbe/k;->c:I
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    :catch_0
    const-string v6, "images"

    .line 27
    .line 28
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    if-eqz v6, :cond_0

    .line 33
    .line 34
    invoke-static {v4, v6}, Lhe/a;->a(Ljava/util/ArrayList;Lorg/json/JSONArray;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    new-instance v4, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    iget v0, v0, Lbe/k;->c:I

    .line 43
    .line 44
    const-string v6, "com.google.android.gms.cast.metadata.RELEASE_DATE"

    .line 45
    .line 46
    const/4 v7, 0x5

    .line 47
    const/4 v8, 0x4

    .line 48
    const/4 v9, 0x3

    .line 49
    const/4 v10, 0x2

    .line 50
    const/4 v11, 0x1

    .line 51
    const-string v12, "com.google.android.gms.cast.metadata.SUBTITLE"

    .line 52
    .line 53
    const-string v13, "com.google.android.gms.cast.metadata.TITLE"

    .line 54
    .line 55
    if-eqz v0, :cond_6

    .line 56
    .line 57
    if-eq v0, v11, :cond_5

    .line 58
    .line 59
    if-eq v0, v10, :cond_4

    .line 60
    .line 61
    if-eq v0, v9, :cond_3

    .line 62
    .line 63
    if-eq v0, v8, :cond_2

    .line 64
    .line 65
    if-eq v0, v7, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const-string v0, "com.google.android.gms.cast.metadata.BOOK_TITLE"

    .line 69
    .line 70
    const-string v6, "com.google.android.gms.cast.metadata.CHAPTER_TITLE"

    .line 71
    .line 72
    const-string v14, "com.google.android.gms.cast.metadata.CHAPTER_NUMBER"

    .line 73
    .line 74
    filled-new-array {v6, v14, v13, v0, v12}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {v4, v0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    const-string v16, "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE"

    .line 83
    .line 84
    const-string v17, "com.google.android.gms.cast.metadata.WIDTH"

    .line 85
    .line 86
    const-string v12, "com.google.android.gms.cast.metadata.TITLE"

    .line 87
    .line 88
    const-string v13, "com.google.android.gms.cast.metadata.ARTIST"

    .line 89
    .line 90
    const-string v14, "com.google.android.gms.cast.metadata.LOCATION_NAME"

    .line 91
    .line 92
    const-string v15, "com.google.android.gms.cast.metadata.LOCATION_LATITUDE"

    .line 93
    .line 94
    const-string v18, "com.google.android.gms.cast.metadata.HEIGHT"

    .line 95
    .line 96
    const-string v19, "com.google.android.gms.cast.metadata.CREATION_DATE"

    .line 97
    .line 98
    filled-new-array/range {v12 .. v19}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v4, v0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_3
    const-string v16, "com.google.android.gms.cast.metadata.COMPOSER"

    .line 107
    .line 108
    const-string v17, "com.google.android.gms.cast.metadata.TRACK_NUMBER"

    .line 109
    .line 110
    const-string v12, "com.google.android.gms.cast.metadata.TITLE"

    .line 111
    .line 112
    const-string v13, "com.google.android.gms.cast.metadata.ALBUM_TITLE"

    .line 113
    .line 114
    const-string v14, "com.google.android.gms.cast.metadata.ARTIST"

    .line 115
    .line 116
    const-string v15, "com.google.android.gms.cast.metadata.ALBUM_ARTIST"

    .line 117
    .line 118
    const-string v18, "com.google.android.gms.cast.metadata.DISC_NUMBER"

    .line 119
    .line 120
    const-string v19, "com.google.android.gms.cast.metadata.RELEASE_DATE"

    .line 121
    .line 122
    filled-new-array/range {v12 .. v19}, [Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-static {v4, v0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_4
    const-string v0, "com.google.android.gms.cast.metadata.SERIES_TITLE"

    .line 131
    .line 132
    const-string v6, "com.google.android.gms.cast.metadata.SEASON_NUMBER"

    .line 133
    .line 134
    const-string v12, "com.google.android.gms.cast.metadata.EPISODE_NUMBER"

    .line 135
    .line 136
    const-string v14, "com.google.android.gms.cast.metadata.BROADCAST_DATE"

    .line 137
    .line 138
    filled-new-array {v13, v0, v6, v12, v14}, [Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-static {v4, v0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_5
    const-string v0, "com.google.android.gms.cast.metadata.STUDIO"

    .line 147
    .line 148
    filled-new-array {v13, v0, v12, v6}, [Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-static {v4, v0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_6
    const-string v0, "com.google.android.gms.cast.metadata.ARTIST"

    .line 157
    .line 158
    filled-new-array {v13, v0, v12, v6}, [Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-static {v4, v0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    :goto_0
    const-string v0, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA"

    .line 166
    .line 167
    const-string v6, "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME"

    .line 168
    .line 169
    const-string v12, "com.google.android.gms.cast.metadata.SECTION_DURATION"

    .line 170
    .line 171
    const-string v13, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER"

    .line 172
    .line 173
    const-string v14, "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID"

    .line 174
    .line 175
    filled-new-array {v12, v0, v6, v13, v14}, [Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-static {v4, v0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    new-instance v0, Ljava/util/HashSet;

    .line 183
    .line 184
    invoke-direct {v0, v4}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 185
    .line 186
    .line 187
    :try_start_1
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    :catch_1
    :cond_7
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 192
    .line 193
    .line 194
    move-result v6

    .line 195
    if-eqz v6, :cond_11

    .line 196
    .line 197
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v6

    .line 201
    check-cast v6, Ljava/lang/String;

    .line 202
    .line 203
    if-eqz v6, :cond_7

    .line 204
    .line 205
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v12

    .line 209
    if-nez v12, :cond_7

    .line 210
    .line 211
    sget-object v12, Lbe/k;->e:LK9/i;

    .line 212
    .line 213
    iget-object v13, v12, LK9/i;->b:Ljava/util/Map;

    .line 214
    .line 215
    check-cast v13, Ljava/util/HashMap;

    .line 216
    .line 217
    invoke-virtual {v13, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v13

    .line 221
    check-cast v13, Ljava/lang/String;

    .line 222
    .line 223
    if-eqz v13, :cond_e

    .line 224
    .line 225
    invoke-virtual {v0, v13}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v14
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_2

    .line 229
    if-eqz v14, :cond_7

    .line 230
    .line 231
    :try_start_2
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v14

    .line 235
    if-eqz v14, :cond_7

    .line 236
    .line 237
    iget-object v12, v12, LK9/i;->c:Ljava/util/Map;

    .line 238
    .line 239
    check-cast v12, Ljava/util/HashMap;

    .line 240
    .line 241
    invoke-virtual {v12, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v12

    .line 245
    check-cast v12, Ljava/lang/Integer;

    .line 246
    .line 247
    if-eqz v12, :cond_8

    .line 248
    .line 249
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 250
    .line 251
    .line 252
    move-result v12

    .line 253
    goto :goto_2

    .line 254
    :cond_8
    move v12, v5

    .line 255
    :goto_2
    if-eq v12, v11, :cond_d

    .line 256
    .line 257
    if-eq v12, v10, :cond_c

    .line 258
    .line 259
    if-eq v12, v9, :cond_b

    .line 260
    .line 261
    if-eq v12, v8, :cond_a

    .line 262
    .line 263
    if-eq v12, v7, :cond_9

    .line 264
    .line 265
    goto :goto_1

    .line 266
    :cond_9
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;)J

    .line 267
    .line 268
    .line 269
    move-result-wide v14

    .line 270
    sget-object v6, Lge/a;->a:Ljava/util/regex/Pattern;

    .line 271
    .line 272
    const-wide/16 v16, 0x3e8

    .line 273
    .line 274
    mul-long v14, v14, v16

    .line 275
    .line 276
    invoke-virtual {v3, v13, v14, v15}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 277
    .line 278
    .line 279
    goto :goto_1

    .line 280
    :cond_a
    instance-of v6, v14, Ljava/lang/String;

    .line 281
    .line 282
    if-eqz v6, :cond_7

    .line 283
    .line 284
    check-cast v14, Ljava/lang/String;

    .line 285
    .line 286
    invoke-static {v14}, Lhe/a;->c(Ljava/lang/String;)Ljava/util/Calendar;

    .line 287
    .line 288
    .line 289
    move-result-object v6

    .line 290
    if-eqz v6, :cond_7

    .line 291
    .line 292
    invoke-virtual {v3, v13, v14}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    goto :goto_1

    .line 296
    :cond_b
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;)D

    .line 297
    .line 298
    .line 299
    move-result-wide v14

    .line 300
    invoke-static {v14, v15}, Ljava/lang/Double;->isNaN(D)Z

    .line 301
    .line 302
    .line 303
    move-result v6

    .line 304
    if-nez v6, :cond_7

    .line 305
    .line 306
    invoke-virtual {v3, v13, v14, v15}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 307
    .line 308
    .line 309
    goto :goto_1

    .line 310
    :cond_c
    instance-of v6, v14, Ljava/lang/Integer;

    .line 311
    .line 312
    if-eqz v6, :cond_7

    .line 313
    .line 314
    check-cast v14, Ljava/lang/Integer;

    .line 315
    .line 316
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 317
    .line 318
    .line 319
    move-result v6

    .line 320
    invoke-virtual {v3, v13, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 321
    .line 322
    .line 323
    goto/16 :goto_1

    .line 324
    .line 325
    :cond_d
    instance-of v6, v14, Ljava/lang/String;

    .line 326
    .line 327
    if-eqz v6, :cond_7

    .line 328
    .line 329
    check-cast v14, Ljava/lang/String;

    .line 330
    .line 331
    invoke-virtual {v3, v13, v14}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_1

    .line 332
    .line 333
    .line 334
    goto/16 :goto_1

    .line 335
    .line 336
    :cond_e
    :try_start_3
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v12

    .line 340
    instance-of v13, v12, Ljava/lang/String;

    .line 341
    .line 342
    if-eqz v13, :cond_f

    .line 343
    .line 344
    check-cast v12, Ljava/lang/String;

    .line 345
    .line 346
    invoke-virtual {v3, v6, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    goto/16 :goto_1

    .line 350
    .line 351
    :cond_f
    instance-of v13, v12, Ljava/lang/Integer;

    .line 352
    .line 353
    if-eqz v13, :cond_10

    .line 354
    .line 355
    check-cast v12, Ljava/lang/Integer;

    .line 356
    .line 357
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 358
    .line 359
    .line 360
    move-result v12

    .line 361
    invoke-virtual {v3, v6, v12}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 362
    .line 363
    .line 364
    goto/16 :goto_1

    .line 365
    .line 366
    :cond_10
    instance-of v13, v12, Ljava/lang/Double;

    .line 367
    .line 368
    if-eqz v13, :cond_7

    .line 369
    .line 370
    check-cast v12, Ljava/lang/Double;

    .line 371
    .line 372
    invoke-virtual {v12}, Ljava/lang/Double;->doubleValue()D

    .line 373
    .line 374
    .line 375
    move-result-wide v12

    .line 376
    invoke-virtual {v3, v6, v12, v13}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 377
    .line 378
    .line 379
    goto/16 :goto_1

    .line 380
    .line 381
    :catch_2
    :cond_11
    return-void
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    const/16 v0, 0x11

    .line 2
    .line 3
    iget-object v1, p0, Lbe/k;->b:Landroid/os/Bundle;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    mul-int/lit8 v0, v0, 0x1f

    .line 32
    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const/4 v3, 0x0

    .line 41
    :goto_1
    add-int/2addr v0, v3

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    mul-int/lit8 v0, v0, 0x1f

    .line 44
    .line 45
    iget-object p0, p0, Lbe/k;->a:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    add-int/2addr p0, v0

    .line 52
    return p0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    const/16 p2, 0x4f45

    .line 2
    .line 3
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/measurement/h0;->x(Landroid/os/Parcel;I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 v0, 0x2

    .line 8
    iget-object v1, p0, Lbe/k;->a:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/measurement/h0;->v(Landroid/os/Parcel;ILjava/util/List;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    iget-object v1, p0, Lbe/k;->b:Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/measurement/h0;->k(Landroid/os/Parcel;ILandroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    iget p0, p0, Lbe/k;->c:I

    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    invoke-static {p1, v0, v0}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/measurement/h0;->y(Landroid/os/Parcel;I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
