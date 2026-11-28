.class public Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "DownloaderServiceCallback"


# instance fields
.field private final proxy:Lv6/f;


# direct methods
.method public constructor <init>(Lv6/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->allocate()V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->proxy:Lv6/f;

    .line 8
    .line 9
    return-void
.end method

.method private native allocate()V
.end method

.method private convertNativeVectorToList(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    cmp-long v0, v0, v2

    .line 15
    .line 16
    if-lez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    const/4 v2, 0x0

    .line 23
    :goto_0
    int-to-long v3, v2

    .line 24
    cmp-long v5, v3, v0

    .line 25
    .line 26
    if-gez v5, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->get(J)J

    .line 29
    .line 30
    .line 31
    move-result-wide v3

    .line 32
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-object p0
.end method

.method private redownloadContainerIfNeeded(J)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    cmp-long v0, p1, v0

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->proxy:Lv6/f;

    .line 14
    .line 15
    invoke-interface {p0, p1, p2}, Lv6/f;->c(J)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method


# virtual methods
.method public call(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;)V
    .locals 7
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->proxy:Lv6/f;

    .line 14
    .line 15
    const-string v2, "deorphan"

    .line 16
    .line 17
    invoke-static {p1, v0, v2}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {v1, p1}, Lv6/f;->a(Lcom/apple/android/medialibrary/results/l;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    if-eqz p2, :cond_6

    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_6

    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->playlistEventType()I

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->entityPid()J

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->contentType()I

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->playlistEventType()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    sget-object v1, Lv6/d;->PINS_UPDATED:Lv6/d;

    .line 62
    .line 63
    invoke-virtual {v1}, Lv6/d;->e()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-ne p1, v1, :cond_1

    .line 68
    .line 69
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_1

    .line 74
    .line 75
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 76
    .line 77
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->c:Landroid/content/Context;

    .line 78
    .line 79
    invoke-static {p1}, LL6/a;->d(Landroid/content/Context;)LL6/a;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iget-object p1, p1, LL6/a;->a:Landroid/content/SharedPreferences;

    .line 84
    .line 85
    const-string v1, "pins_download"

    .line 86
    .line 87
    const/4 v2, 0x0

    .line 88
    invoke-interface {p1, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_1

    .line 93
    .line 94
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->proxy:Lv6/f;

    .line 95
    .line 96
    invoke-interface {p0}, Lv6/f;->b()V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_1
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->entityPid()J

    .line 105
    .line 106
    .line 107
    move-result-wide v5

    .line 108
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->contentType()I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-static {p1}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->removed()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    sget-object v1, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback$a;->a:[I

    .line 129
    .line 130
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    aget v1, v1, v2

    .line 135
    .line 136
    if-eq v1, v0, :cond_4

    .line 137
    .line 138
    const/4 v0, 0x2

    .line 139
    if-eq v1, v0, :cond_2

    .line 140
    .line 141
    const/4 v0, 0x3

    .line 142
    if-eq v1, v0, :cond_3

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_2
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->convertNativeVectorToList(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 150
    .line 151
    .line 152
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-nez v0, :cond_3

    .line 157
    .line 158
    iget-object v1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->proxy:Lv6/f;

    .line 159
    .line 160
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->playlistEventType()I

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    invoke-interface/range {v1 .. v6}, Lv6/f;->d(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$e;IJ)V

    .line 169
    .line 170
    .line 171
    :cond_3
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->convertNativeVectorToList(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;)Ljava/util/List;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 176
    .line 177
    .line 178
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-nez p1, :cond_6

    .line 183
    .line 184
    iget-object v1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->proxy:Lv6/f;

    .line 185
    .line 186
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->playlistEventType()I

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    invoke-interface/range {v1 .. v6}, Lv6/f;->d(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$e;IJ)V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :cond_4
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->playlistEventType()I

    .line 203
    .line 204
    .line 205
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->convertNativeVectorToList(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;)Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 210
    .line 211
    .line 212
    invoke-direct {p0, v5, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->redownloadContainerIfNeeded(J)V

    .line 213
    .line 214
    .line 215
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    if-nez p1, :cond_6

    .line 220
    .line 221
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->playlistEventType()I

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    sget-object p1, Lv6/d;->UPDATED_PLAYLIST:Lv6/d;

    .line 230
    .line 231
    invoke-virtual {p1}, Lv6/d;->e()I

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    if-ne v4, p1, :cond_5

    .line 236
    .line 237
    goto :goto_0

    .line 238
    :cond_5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 239
    .line 240
    .line 241
    iget-object v1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;->proxy:Lv6/f;

    .line 242
    .line 243
    invoke-interface/range {v1 .. v6}, Lv6/f;->d(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$e;IJ)V

    .line 244
    .line 245
    .line 246
    :cond_6
    :goto_0
    return-void
.end method
