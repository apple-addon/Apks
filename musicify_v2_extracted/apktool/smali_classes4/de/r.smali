.class public final Lde/r;
.super Lde/D;
.source "MusicApp"


# instance fields
.field public final synthetic q:Lbe/j;

.field public final synthetic r:Lde/h;


# direct methods
.method public constructor <init>(Lde/h;Lbe/j;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lde/r;->q:Lbe/j;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lde/r;->r:Lde/h;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-direct {p0, p1, p2}, Lde/D;-><init>(Lde/h;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final l()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lge/p;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lde/r;->r:Lde/h;

    .line 2
    .line 3
    iget-object v0, v0, Lde/h;->c:Lge/q;

    .line 4
    .line 5
    invoke-virtual {p0}, Lde/D;->m()Lge/r;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const-string v2, "requestId"

    .line 13
    .line 14
    iget-object p0, p0, Lde/r;->q:Lbe/j;

    .line 15
    .line 16
    iget-object v3, p0, Lbe/j;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 17
    .line 18
    iget-object v4, p0, Lbe/j;->b:Lbe/m;

    .line 19
    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    const-string v0, "MediaInfo and MediaQueueData should not be both null"

    .line 28
    .line 29
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    :goto_0
    new-instance v3, Lorg/json/JSONObject;

    .line 34
    .line 35
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 36
    .line 37
    .line 38
    :try_start_0
    iget-object v5, p0, Lbe/j;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 39
    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    const-string v6, "media"

    .line 43
    .line 44
    invoke-virtual {v5}, Lcom/google/android/gms/cast/MediaInfo;->b0()Lorg/json/JSONObject;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v3, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catch_0
    move-exception p0

    .line 53
    goto :goto_3

    .line 54
    :cond_2
    :goto_1
    if-eqz v4, :cond_3

    .line 55
    .line 56
    const-string v5, "queueData"

    .line 57
    .line 58
    invoke-virtual {v4}, Lbe/m;->a0()Lorg/json/JSONObject;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v3, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 63
    .line 64
    .line 65
    :cond_3
    const-string v4, "autoplay"

    .line 66
    .line 67
    iget-object v5, p0, Lbe/j;->c:Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 70
    .line 71
    .line 72
    iget-wide v4, p0, Lbe/j;->d:J

    .line 73
    .line 74
    const-wide/16 v6, -0x1

    .line 75
    .line 76
    cmp-long v6, v4, v6

    .line 77
    .line 78
    if-eqz v6, :cond_4

    .line 79
    .line 80
    const-string v6, "currentTime"

    .line 81
    .line 82
    sget-object v7, Lge/a;->a:Ljava/util/regex/Pattern;

    .line 83
    .line 84
    long-to-double v4, v4

    .line 85
    const-wide v7, 0x408f400000000000L    # 1000.0

    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    div-double/2addr v4, v7

    .line 91
    invoke-virtual {v3, v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 92
    .line 93
    .line 94
    :cond_4
    const-string v4, "playbackRate"

    .line 95
    .line 96
    iget-wide v5, p0, Lbe/j;->e:D

    .line 97
    .line 98
    invoke-virtual {v3, v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 99
    .line 100
    .line 101
    const-string v4, "credentials"

    .line 102
    .line 103
    iget-object v5, p0, Lbe/j;->j:Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 106
    .line 107
    .line 108
    const-string v4, "credentialsType"

    .line 109
    .line 110
    iget-object v5, p0, Lbe/j;->k:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 113
    .line 114
    .line 115
    const-string v4, "atvCredentials"

    .line 116
    .line 117
    iget-object v5, p0, Lbe/j;->l:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 120
    .line 121
    .line 122
    const-string v4, "atvCredentialsType"

    .line 123
    .line 124
    iget-object v5, p0, Lbe/j;->x:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 127
    .line 128
    .line 129
    iget-object v4, p0, Lbe/j;->f:[J

    .line 130
    .line 131
    if-eqz v4, :cond_6

    .line 132
    .line 133
    new-instance v5, Lorg/json/JSONArray;

    .line 134
    .line 135
    invoke-direct {v5}, Lorg/json/JSONArray;-><init>()V

    .line 136
    .line 137
    .line 138
    const/4 v6, 0x0

    .line 139
    :goto_2
    array-length v7, v4

    .line 140
    if-ge v6, v7, :cond_5

    .line 141
    .line 142
    aget-wide v7, v4, v6

    .line 143
    .line 144
    invoke-virtual {v5, v6, v7, v8}, Lorg/json/JSONArray;->put(IJ)Lorg/json/JSONArray;

    .line 145
    .line 146
    .line 147
    add-int/lit8 v6, v6, 0x1

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_5
    const-string v4, "activeTrackIds"

    .line 151
    .line 152
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 153
    .line 154
    .line 155
    :cond_6
    const-string v4, "customData"

    .line 156
    .line 157
    iget-object v5, p0, Lbe/j;->h:Lorg/json/JSONObject;

    .line 158
    .line 159
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 160
    .line 161
    .line 162
    iget-wide v4, p0, Lbe/j;->y:J

    .line 163
    .line 164
    invoke-virtual {v3, v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 165
    .line 166
    .line 167
    goto :goto_4

    .line 168
    :goto_3
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    sget-object v3, Lbe/j;->H:Lge/b;

    .line 173
    .line 174
    const-string v4, "Error transforming MediaLoadRequestData into JSONObject"

    .line 175
    .line 176
    invoke-virtual {v3, v4, p0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    new-instance v3, Lorg/json/JSONObject;

    .line 180
    .line 181
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 182
    .line 183
    .line 184
    :goto_4
    invoke-virtual {v0}, Lge/v;->c()J

    .line 185
    .line 186
    .line 187
    move-result-wide v4

    .line 188
    :try_start_1
    invoke-virtual {v3, v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 189
    .line 190
    .line 191
    const-string p0, "type"

    .line 192
    .line 193
    const-string v2, "LOAD"

    .line 194
    .line 195
    invoke-virtual {v3, p0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 196
    .line 197
    .line 198
    :catch_1
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-virtual {v0, v4, v5, p0}, Lge/v;->b(JLjava/lang/String;)V

    .line 203
    .line 204
    .line 205
    iget-object p0, v0, Lge/q;->j:Lge/t;

    .line 206
    .line 207
    invoke-virtual {p0, v4, v5, v1}, Lge/t;->a(JLge/r;)V

    .line 208
    .line 209
    .line 210
    return-void
.end method
