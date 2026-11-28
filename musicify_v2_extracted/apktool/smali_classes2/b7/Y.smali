.class public final Lb7/Y;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic e:I


# instance fields
.field public final a:Lcom/apple/android/music/player/MediaPlaybackService;

.field public final b:Lb7/H;

.field public final c:Lw9/a;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/MediaPlaybackService;Lb7/H;Lw9/a;)V
    .locals 1

    .line 1
    const-string v0, "mediaItemGenerator"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mediaApi"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lb7/Y;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 15
    .line 16
    iput-object p2, p0, Lb7/Y;->b:Lb7/H;

    .line 17
    .line 18
    iput-object p3, p0, Lb7/Y;->c:Lw9/a;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p3, Lb7/I;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lb7/I;

    .line 7
    .line 8
    iget v1, v0, Lb7/I;->h:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/I;->h:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/I;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lb7/I;-><init>(Lb7/Y;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lb7/I;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/I;->h:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lb7/I;->e:Ljava/util/Iterator;

    .line 37
    .line 38
    iget-object p1, v0, Lb7/I;->d:Landroid/os/Bundle;

    .line 39
    .line 40
    iget-object p2, v0, Lb7/I;->c:Ljava/util/List;

    .line 41
    .line 42
    check-cast p2, Ljava/util/List;

    .line 43
    .line 44
    iget-object v2, v0, Lb7/I;->b:Ljava/util/List;

    .line 45
    .line 46
    check-cast v2, Ljava/util/List;

    .line 47
    .line 48
    iget-object v4, v0, Lb7/I;->a:Lb7/Y;

    .line 49
    .line 50
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    move-object v7, v4

    .line 54
    move-object v4, p1

    .line 55
    move-object p1, v7

    .line 56
    goto/16 :goto_3

    .line 57
    .line 58
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    new-instance p3, Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    const-string v2, "children"

    .line 81
    .line 82
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 87
    .line 88
    if-eqz p1, :cond_4

    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-eqz p1, :cond_4

    .line 95
    .line 96
    array-length v2, p1

    .line 97
    const/4 v4, 0x0

    .line 98
    :goto_1
    if-ge v4, v2, :cond_4

    .line 99
    .line 100
    aget-object v5, p1, v4

    .line 101
    .line 102
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    if-eqz v5, :cond_3

    .line 107
    .line 108
    const-string v6, "contents"

    .line 109
    .line 110
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 115
    .line 116
    if-eqz v5, :cond_3

    .line 117
    .line 118
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    if-eqz v5, :cond_3

    .line 123
    .line 124
    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 129
    .line 130
    if-eqz v5, :cond_3

    .line 131
    .line 132
    invoke-virtual {p3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_4
    new-instance p1, Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 141
    .line 142
    .line 143
    const-string v2, "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"

    .line 144
    .line 145
    const/4 v4, 0x2

    .line 146
    invoke-static {v4, v2}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    iget-object v4, p0, Lb7/Y;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 151
    .line 152
    const v5, 0x7f1401e0

    .line 153
    .line 154
    .line 155
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    const-string v5, "android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT"

    .line 160
    .line 161
    invoke-virtual {v2, v5, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 165
    .line 166
    .line 167
    move-result-object p3

    .line 168
    const-string v4, "iterator(...)"

    .line 169
    .line 170
    invoke-static {p3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    move-object v7, p1

    .line 174
    move-object p1, p0

    .line 175
    move-object p0, p3

    .line 176
    move-object p3, p2

    .line 177
    move-object p2, v7

    .line 178
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    if-eqz v4, :cond_7

    .line 183
    .line 184
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    const-string v5, "next(...)"

    .line 189
    .line 190
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 194
    .line 195
    iget-object v5, p1, Lb7/Y;->b:Lb7/H;

    .line 196
    .line 197
    iput-object p1, v0, Lb7/I;->a:Lb7/Y;

    .line 198
    .line 199
    move-object v6, p3

    .line 200
    check-cast v6, Ljava/util/List;

    .line 201
    .line 202
    iput-object v6, v0, Lb7/I;->b:Ljava/util/List;

    .line 203
    .line 204
    move-object v6, p2

    .line 205
    check-cast v6, Ljava/util/List;

    .line 206
    .line 207
    iput-object v6, v0, Lb7/I;->c:Ljava/util/List;

    .line 208
    .line 209
    iput-object v2, v0, Lb7/I;->d:Landroid/os/Bundle;

    .line 210
    .line 211
    iput-object p0, v0, Lb7/I;->e:Ljava/util/Iterator;

    .line 212
    .line 213
    iput v3, v0, Lb7/I;->h:I

    .line 214
    .line 215
    invoke-virtual {v5, v4, v2, p3, v0}, Lb7/H;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    if-ne v4, v1, :cond_5

    .line 220
    .line 221
    return-object v1

    .line 222
    :cond_5
    move-object v7, v2

    .line 223
    move-object v2, p3

    .line 224
    move-object p3, v4

    .line 225
    move-object v4, v7

    .line 226
    :goto_3
    check-cast p3, Lz3/w;

    .line 227
    .line 228
    if-eqz p3, :cond_6

    .line 229
    .line 230
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    :cond_6
    move-object p3, v2

    .line 234
    move-object v2, v4

    .line 235
    goto :goto_2

    .line 236
    :cond_7
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 237
    .line 238
    .line 239
    return-object p2
.end method

.method public final b(Ljava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, Lb7/J;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb7/J;

    .line 7
    .line 8
    iget v1, v0, Lb7/J;->h:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/J;->h:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/J;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lb7/J;-><init>(Lb7/Y;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lb7/J;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/J;->h:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lb7/J;->e:Landroid/os/Bundle;

    .line 40
    .line 41
    iget-object p1, v0, Lb7/J;->d:Ljava/util/Iterator;

    .line 42
    .line 43
    iget-object v2, v0, Lb7/J;->c:Ljava/util/List;

    .line 44
    .line 45
    check-cast v2, Ljava/util/List;

    .line 46
    .line 47
    iget-object v3, v0, Lb7/J;->b:Ljava/util/List;

    .line 48
    .line 49
    check-cast v3, Ljava/util/List;

    .line 50
    .line 51
    iget-object v5, v0, Lb7/J;->a:Lb7/Y;

    .line 52
    .line 53
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_3

    .line 57
    .line 58
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_2
    iget-object p0, v0, Lb7/J;->b:Ljava/util/List;

    .line 67
    .line 68
    move-object p1, p0

    .line 69
    check-cast p1, Ljava/util/List;

    .line 70
    .line 71
    iget-object p0, v0, Lb7/J;->a:Lb7/Y;

    .line 72
    .line 73
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    iput-object p0, v0, Lb7/J;->a:Lb7/Y;

    .line 84
    .line 85
    move-object p2, p1

    .line 86
    check-cast p2, Ljava/util/List;

    .line 87
    .line 88
    iput-object p2, v0, Lb7/J;->b:Ljava/util/List;

    .line 89
    .line 90
    iput v3, v0, Lb7/J;->h:I

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Lb7/Y;->i(Lgi/c;)Ljava/io/Serializable;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    if-ne p2, v1, :cond_4

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_4
    :goto_1
    check-cast p2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 100
    .line 101
    new-instance v2, Ljava/util/ArrayList;

    .line 102
    .line 103
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 104
    .line 105
    .line 106
    if-eqz p2, :cond_8

    .line 107
    .line 108
    new-instance v3, Landroid/os/Bundle;

    .line 109
    .line 110
    const/4 v5, 0x3

    .line 111
    invoke-direct {v3, v5}, Landroid/os/Bundle;-><init>(I)V

    .line 112
    .line 113
    .line 114
    const-string v5, "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"

    .line 115
    .line 116
    invoke-virtual {v3, v5, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 117
    .line 118
    .line 119
    iget-object v5, p0, Lb7/Y;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 120
    .line 121
    const v6, 0x7f140865

    .line 122
    .line 123
    .line 124
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    const-string v6, "android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT"

    .line 129
    .line 130
    invoke-virtual {v3, v6, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    const-string v5, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 134
    .line 135
    const/4 v6, 0x5

    .line 136
    invoke-virtual {v3, v5, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 137
    .line 138
    .line 139
    invoke-static {p2}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    move-object v5, p0

    .line 144
    move-object p0, v3

    .line 145
    move-object v3, p1

    .line 146
    move-object p1, p2

    .line 147
    :cond_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result p2

    .line 151
    if-eqz p2, :cond_8

    .line 152
    .line 153
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 158
    .line 159
    iget-object v6, v5, Lb7/Y;->b:Lb7/H;

    .line 160
    .line 161
    iput-object v5, v0, Lb7/J;->a:Lb7/Y;

    .line 162
    .line 163
    move-object v7, v3

    .line 164
    check-cast v7, Ljava/util/List;

    .line 165
    .line 166
    iput-object v7, v0, Lb7/J;->b:Ljava/util/List;

    .line 167
    .line 168
    move-object v7, v2

    .line 169
    check-cast v7, Ljava/util/List;

    .line 170
    .line 171
    iput-object v7, v0, Lb7/J;->c:Ljava/util/List;

    .line 172
    .line 173
    iput-object p1, v0, Lb7/J;->d:Ljava/util/Iterator;

    .line 174
    .line 175
    iput-object p0, v0, Lb7/J;->e:Landroid/os/Bundle;

    .line 176
    .line 177
    iput v4, v0, Lb7/J;->h:I

    .line 178
    .line 179
    invoke-virtual {v6, p2, p0, v3, v0}, Lb7/H;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    if-ne p2, v1, :cond_6

    .line 184
    .line 185
    :goto_2
    return-object v1

    .line 186
    :cond_6
    :goto_3
    check-cast p2, Lz3/w;

    .line 187
    .line 188
    if-eqz p2, :cond_7

    .line 189
    .line 190
    invoke-interface {v2, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    :cond_7
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 194
    .line 195
    .line 196
    move-result p2

    .line 197
    const/4 v6, 0x6

    .line 198
    if-ne p2, v6, :cond_5

    .line 199
    .line 200
    :cond_8
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 201
    .line 202
    .line 203
    return-object v2
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/io/Serializable;
    .locals 7

    .line 1
    instance-of v0, p3, Lb7/K;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lb7/K;

    .line 7
    .line 8
    iget v1, v0, Lb7/K;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/K;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/K;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lb7/K;-><init>(Lb7/Y;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lb7/K;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/K;->f:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v5, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, Lb7/K;->c:Ljava/lang/String;

    .line 39
    .line 40
    iget-object p1, v0, Lb7/K;->b:[Ljava/lang/String;

    .line 41
    .line 42
    iget-object p2, v0, Lb7/K;->a:Ljava/lang/String;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    new-instance p3, LGj/n;

    .line 60
    .line 61
    const-string v2, "-"

    .line 62
    .line 63
    invoke-direct {p3, v2}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const/4 v2, 0x2

    .line 67
    invoke-virtual {p3, v2, p1}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Ljava/util/Collection;

    .line 72
    .line 73
    new-array p3, v4, [Ljava/lang/String;

    .line 74
    .line 75
    invoke-interface {p1, p3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, [Ljava/lang/String;

    .line 80
    .line 81
    array-length p3, p1

    .line 82
    if-ge p3, v2, :cond_3

    .line 83
    .line 84
    return-object v3

    .line 85
    :cond_3
    :try_start_1
    aget-object p3, p1, v4

    .line 86
    .line 87
    invoke-static {p3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    move-result p3

    .line 91
    const/16 v2, 0x9

    .line 92
    .line 93
    if-ne p3, v2, :cond_6

    .line 94
    .line 95
    aget-object p3, p1, v5

    .line 96
    .line 97
    iput-object p2, v0, Lb7/K;->a:Ljava/lang/String;

    .line 98
    .line 99
    iput-object p1, v0, Lb7/K;->b:[Ljava/lang/String;

    .line 100
    .line 101
    iput-object p3, v0, Lb7/K;->c:Ljava/lang/String;

    .line 102
    .line 103
    iput v5, v0, Lb7/K;->f:I

    .line 104
    .line 105
    invoke-virtual {p0, p3, v0}, Lb7/Y;->j(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    if-ne p0, v1, :cond_4

    .line 110
    .line 111
    return-object v1

    .line 112
    :cond_4
    move-object v6, p3

    .line 113
    move-object p3, p0

    .line 114
    move-object p0, v6

    .line 115
    :goto_1
    check-cast p3, Lcom/apple/android/music/model/RadioStation;

    .line 116
    .line 117
    if-nez p3, :cond_5

    .line 118
    .line 119
    new-instance p3, Lcom/apple/android/music/model/RadioStation;

    .line 120
    .line 121
    invoke-direct {p3}, Lcom/apple/android/music/model/RadioStation;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p3, p0}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :cond_5
    new-instance p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 128
    .line 129
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, p3}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0

    .line 145
    :cond_6
    new-instance p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 146
    .line 147
    aget-object p3, p1, v5

    .line 148
    .line 149
    filled-new-array {p3}, [Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p3

    .line 153
    invoke-direct {p0, p3}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;-><init>([Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 161
    .line 162
    .line 163
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 164
    return-object p0

    .line 165
    :catch_0
    aget-object p0, p1, v4

    .line 166
    .line 167
    return-object v3
.end method

.method public final d(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;
    .locals 4

    .line 1
    instance-of v0, p2, Lb7/L;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb7/L;

    .line 7
    .line 8
    iget v1, v0, Lb7/L;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/L;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/L;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lb7/L;-><init>(Lb7/Y;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lb7/L;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/L;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lb7/L;->b:Ljava/lang/String;

    .line 37
    .line 38
    iget-object p0, v0, Lb7/L;->a:Lb7/H;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p2, p0, Lb7/Y;->d:Ljava/util/List;

    .line 56
    .line 57
    iget-object v2, p0, Lb7/Y;->b:Lb7/H;

    .line 58
    .line 59
    if-nez p2, :cond_4

    .line 60
    .line 61
    iput-object v2, v0, Lb7/L;->a:Lb7/H;

    .line 62
    .line 63
    iput-object p1, v0, Lb7/L;->b:Ljava/lang/String;

    .line 64
    .line 65
    iput v3, v0, Lb7/L;->e:I

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Lb7/Y;->g(Lgi/c;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    if-ne p2, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    move-object p0, v2

    .line 75
    :goto_1
    check-cast p2, Ljava/util/List;

    .line 76
    .line 77
    move-object v2, p0

    .line 78
    :cond_4
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    const-string p0, "title"

    .line 82
    .line 83
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p0, "response"

    .line 87
    .line 88
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    check-cast p2, Ljava/lang/Iterable;

    .line 92
    .line 93
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    :cond_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    if-eqz p2, :cond_6

    .line 102
    .line 103
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    move-object v0, p2

    .line 108
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_5

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_6
    const/4 p2, 0x0

    .line 122
    :goto_2
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 123
    .line 124
    return-object p2
.end method

.method public final e(Lgi/c;Ljava/lang/String;Ljava/util/List;)Ljava/io/Serializable;
    .locals 11

    .line 1
    instance-of v0, p1, Lb7/M;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lb7/M;

    .line 7
    .line 8
    iget v1, v0, Lb7/M;->k:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/M;->k:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/M;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lb7/M;-><init>(Lb7/Y;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lb7/M;->h:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/M;->k:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x3

    .line 33
    const/4 v5, 0x2

    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v6, :cond_3

    .line 38
    .line 39
    if-eq v2, v5, :cond_2

    .line 40
    .line 41
    if-ne v2, v4, :cond_1

    .line 42
    .line 43
    iget p0, v0, Lb7/M;->g:I

    .line 44
    .line 45
    iget p2, v0, Lb7/M;->f:I

    .line 46
    .line 47
    iget-object p3, v0, Lb7/M;->e:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    iget-object v2, v0, Lb7/M;->d:Landroid/os/Bundle;

    .line 50
    .line 51
    iget-object v3, v0, Lb7/M;->c:Ljava/util/ArrayList;

    .line 52
    .line 53
    iget-object v5, v0, Lb7/M;->b:Ljava/util/List;

    .line 54
    .line 55
    check-cast v5, Ljava/util/List;

    .line 56
    .line 57
    iget-object v7, v0, Lb7/M;->a:Lb7/Y;

    .line 58
    .line 59
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_6

    .line 63
    .line 64
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 67
    .line 68
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0

    .line 72
    :cond_2
    iget-object p0, v0, Lb7/M;->b:Ljava/util/List;

    .line 73
    .line 74
    check-cast p0, Ljava/util/List;

    .line 75
    .line 76
    iget-object p2, v0, Lb7/M;->a:Lb7/Y;

    .line 77
    .line 78
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_3
    iget-object p0, v0, Lb7/M;->b:Ljava/util/List;

    .line 83
    .line 84
    move-object p3, p0

    .line 85
    check-cast p3, Ljava/util/List;

    .line 86
    .line 87
    iget-object p0, v0, Lb7/M;->a:Lb7/Y;

    .line 88
    .line 89
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    sget-object p1, Lz9/b;->a:Lz9/b;

    .line 100
    .line 101
    iput-object p0, v0, Lb7/M;->a:Lb7/Y;

    .line 102
    .line 103
    move-object v2, p3

    .line 104
    check-cast v2, Ljava/util/List;

    .line 105
    .line 106
    iput-object v2, v0, Lb7/M;->b:Ljava/util/List;

    .line 107
    .line 108
    iput v6, v0, Lb7/M;->k:I

    .line 109
    .line 110
    invoke-virtual {p1, p2, v0}, Lz9/b;->c(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    if-ne p1, v1, :cond_5

    .line 115
    .line 116
    goto/16 :goto_5

    .line 117
    .line 118
    :cond_5
    :goto_1
    check-cast p1, Lz9/b$b;

    .line 119
    .line 120
    if-eqz p1, :cond_9

    .line 121
    .line 122
    invoke-virtual {p1}, Lz9/b$b;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    iget-object p1, p1, Lz9/b$b;->b:Ljava/lang/String;

    .line 130
    .line 131
    if-nez p1, :cond_6

    .line 132
    .line 133
    const-string p1, ""

    .line 134
    .line 135
    :cond_6
    sget-object v2, Lbi/y;->a:Lbi/y;

    .line 136
    .line 137
    iput-object p0, v0, Lb7/M;->a:Lb7/Y;

    .line 138
    .line 139
    move-object v7, p3

    .line 140
    check-cast v7, Ljava/util/List;

    .line 141
    .line 142
    iput-object v7, v0, Lb7/M;->b:Ljava/util/List;

    .line 143
    .line 144
    iput v5, v0, Lb7/M;->k:I

    .line 145
    .line 146
    check-cast p2, Lw9/Q;

    .line 147
    .line 148
    invoke-virtual {p2, v0, p1, v2}, Lw9/Q;->o0(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    if-ne p1, v1, :cond_7

    .line 153
    .line 154
    goto/16 :goto_5

    .line 155
    .line 156
    :cond_7
    move-object p2, p0

    .line 157
    move-object p0, p3

    .line 158
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 159
    .line 160
    if-eqz p1, :cond_8

    .line 161
    .line 162
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    if-eqz p1, :cond_8

    .line 167
    .line 168
    invoke-static {v3, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 173
    .line 174
    if-eqz p1, :cond_8

    .line 175
    .line 176
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    if-eqz p1, :cond_8

    .line 181
    .line 182
    const-string p3, "contents"

    .line 183
    .line 184
    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 189
    .line 190
    if-eqz p1, :cond_8

    .line 191
    .line 192
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    goto :goto_3

    .line 197
    :cond_8
    move-object p3, p0

    .line 198
    move-object p0, p2

    .line 199
    :cond_9
    const/4 p1, 0x0

    .line 200
    move-object p2, p0

    .line 201
    move-object p0, p3

    .line 202
    :goto_3
    if-eqz p1, :cond_a

    .line 203
    .line 204
    array-length p3, p1

    .line 205
    if-nez p3, :cond_a

    .line 206
    .line 207
    new-instance p0, Ljava/util/ArrayList;

    .line 208
    .line 209
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 210
    .line 211
    .line 212
    return-object p0

    .line 213
    :cond_a
    new-instance p3, Ljava/util/ArrayList;

    .line 214
    .line 215
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 216
    .line 217
    .line 218
    const-string v2, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 219
    .line 220
    const/4 v5, 0x5

    .line 221
    invoke-static {v5, v2}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    if-eqz p1, :cond_e

    .line 226
    .line 227
    array-length v5, p1

    .line 228
    move v7, v5

    .line 229
    move-object v5, p0

    .line 230
    move p0, v7

    .line 231
    move-object v7, p3

    .line 232
    move-object p3, p1

    .line 233
    move-object p1, v7

    .line 234
    move-object v7, p2

    .line 235
    :goto_4
    if-ge v3, p0, :cond_d

    .line 236
    .line 237
    aget-object p2, p3, v3

    .line 238
    .line 239
    iget-object v8, v7, Lb7/Y;->b:Lb7/H;

    .line 240
    .line 241
    iput-object v7, v0, Lb7/M;->a:Lb7/Y;

    .line 242
    .line 243
    move-object v9, v5

    .line 244
    check-cast v9, Ljava/util/List;

    .line 245
    .line 246
    iput-object v9, v0, Lb7/M;->b:Ljava/util/List;

    .line 247
    .line 248
    iput-object p1, v0, Lb7/M;->c:Ljava/util/ArrayList;

    .line 249
    .line 250
    iput-object v2, v0, Lb7/M;->d:Landroid/os/Bundle;

    .line 251
    .line 252
    iput-object p3, v0, Lb7/M;->e:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 253
    .line 254
    iput v3, v0, Lb7/M;->f:I

    .line 255
    .line 256
    iput p0, v0, Lb7/M;->g:I

    .line 257
    .line 258
    iput v4, v0, Lb7/M;->k:I

    .line 259
    .line 260
    invoke-virtual {v8, p2, v2, v5, v0}, Lb7/H;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object p2

    .line 264
    if-ne p2, v1, :cond_b

    .line 265
    .line 266
    :goto_5
    return-object v1

    .line 267
    :cond_b
    move v10, v3

    .line 268
    move-object v3, p1

    .line 269
    move-object p1, p2

    .line 270
    move p2, v10

    .line 271
    :goto_6
    check-cast p1, Lz3/w;

    .line 272
    .line 273
    if-eqz p1, :cond_c

    .line 274
    .line 275
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    :cond_c
    add-int/lit8 p1, p2, 0x1

    .line 279
    .line 280
    move-object v10, v3

    .line 281
    move v3, p1

    .line 282
    move-object p1, v10

    .line 283
    goto :goto_4

    .line 284
    :cond_d
    return-object p1

    .line 285
    :cond_e
    return-object p3
.end method

.method public final f(Ljava/util/List;Lgi/c;)Ljava/io/Serializable;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, Lb7/N;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lb7/N;

    .line 11
    .line 12
    iget v3, v2, Lb7/N;->k:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lb7/N;->k:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lb7/N;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lb7/N;-><init>(Lb7/Y;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lb7/N;->h:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lb7/N;->k:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    const-string v7, "grouping"

    .line 37
    .line 38
    const-string v8, "auto"

    .line 39
    .line 40
    const-string v9, "platform"

    .line 41
    .line 42
    const/4 v10, 0x3

    .line 43
    const/4 v11, 0x2

    .line 44
    if-eqz v4, :cond_4

    .line 45
    .line 46
    if-eq v4, v5, :cond_3

    .line 47
    .line 48
    if-eq v4, v11, :cond_2

    .line 49
    .line 50
    if-ne v4, v10, :cond_1

    .line 51
    .line 52
    iget v0, v2, Lb7/N;->g:I

    .line 53
    .line 54
    iget v4, v2, Lb7/N;->f:I

    .line 55
    .line 56
    iget-object v7, v2, Lb7/N;->e:Ljava/util/ArrayList;

    .line 57
    .line 58
    iget-object v13, v2, Lb7/N;->d:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    iget-object v14, v2, Lb7/N;->c:Ljava/util/ArrayList;

    .line 61
    .line 62
    iget-object v15, v2, Lb7/N;->b:Ljava/util/List;

    .line 63
    .line 64
    check-cast v15, Ljava/util/List;

    .line 65
    .line 66
    iget-object v6, v2, Lb7/N;->a:Lb7/Y;

    .line 67
    .line 68
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    move-object/from16 v17, v8

    .line 72
    .line 73
    move-object/from16 v18, v9

    .line 74
    .line 75
    move v9, v10

    .line 76
    goto/16 :goto_a

    .line 77
    .line 78
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 79
    .line 80
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 81
    .line 82
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v0

    .line 86
    :cond_2
    iget v0, v2, Lb7/N;->g:I

    .line 87
    .line 88
    iget v4, v2, Lb7/N;->f:I

    .line 89
    .line 90
    iget-object v6, v2, Lb7/N;->e:Ljava/util/ArrayList;

    .line 91
    .line 92
    iget-object v7, v2, Lb7/N;->d:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 93
    .line 94
    iget-object v13, v2, Lb7/N;->c:Ljava/util/ArrayList;

    .line 95
    .line 96
    iget-object v14, v2, Lb7/N;->b:Ljava/util/List;

    .line 97
    .line 98
    check-cast v14, Ljava/util/List;

    .line 99
    .line 100
    iget-object v15, v2, Lb7/N;->a:Lb7/Y;

    .line 101
    .line 102
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    goto/16 :goto_5

    .line 106
    .line 107
    :cond_3
    iget-object v0, v2, Lb7/N;->c:Ljava/util/ArrayList;

    .line 108
    .line 109
    iget-object v4, v2, Lb7/N;->b:Ljava/util/List;

    .line 110
    .line 111
    check-cast v4, Ljava/util/List;

    .line 112
    .line 113
    iget-object v6, v2, Lb7/N;->a:Lb7/Y;

    .line 114
    .line 115
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    move-object/from16 v19, v1

    .line 119
    .line 120
    move-object v1, v0

    .line 121
    move-object v0, v6

    .line 122
    move-object/from16 v6, v19

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_4
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    new-instance v1, Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-static/range {p1 .. p1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    check-cast v4, Ljava/lang/String;

    .line 138
    .line 139
    new-instance v6, Lkotlin/Pair;

    .line 140
    .line 141
    invoke-direct {v6, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    new-instance v13, Lkotlin/Pair;

    .line 145
    .line 146
    const-string v14, "include"

    .line 147
    .line 148
    invoke-direct {v13, v14, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    filled-new-array {v6, v13}, [Lkotlin/Pair;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    invoke-static {v6}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    iput-object v0, v2, Lb7/N;->a:Lb7/Y;

    .line 160
    .line 161
    move-object/from16 v13, p1

    .line 162
    .line 163
    check-cast v13, Ljava/util/List;

    .line 164
    .line 165
    iput-object v13, v2, Lb7/N;->b:Ljava/util/List;

    .line 166
    .line 167
    iput-object v1, v2, Lb7/N;->c:Ljava/util/ArrayList;

    .line 168
    .line 169
    iput v5, v2, Lb7/N;->k:I

    .line 170
    .line 171
    iget-object v13, v0, Lb7/Y;->c:Lw9/a;

    .line 172
    .line 173
    invoke-interface {v13, v2, v4, v6}, Lw9/a;->d0(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    if-ne v4, v3, :cond_5

    .line 178
    .line 179
    goto/16 :goto_9

    .line 180
    .line 181
    :cond_5
    move-object v6, v4

    .line 182
    move-object/from16 v4, p1

    .line 183
    .line 184
    :goto_1
    check-cast v6, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 185
    .line 186
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    if-eqz v6, :cond_6

    .line 190
    .line 191
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 192
    .line 193
    .line 194
    move-result-object v6

    .line 195
    if-eqz v6, :cond_6

    .line 196
    .line 197
    invoke-static {v6}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v6

    .line 201
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 202
    .line 203
    if-eqz v6, :cond_6

    .line 204
    .line 205
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    if-eqz v6, :cond_6

    .line 210
    .line 211
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 216
    .line 217
    if-eqz v6, :cond_6

    .line 218
    .line 219
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    if-eqz v6, :cond_6

    .line 224
    .line 225
    invoke-static {v6}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 230
    .line 231
    goto :goto_2

    .line 232
    :cond_6
    const/4 v6, 0x0

    .line 233
    :goto_2
    if-eqz v6, :cond_7

    .line 234
    .line 235
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 236
    .line 237
    .line 238
    move-result-object v6

    .line 239
    if-eqz v6, :cond_7

    .line 240
    .line 241
    const-string v7, "tabs"

    .line 242
    .line 243
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 248
    .line 249
    if-eqz v6, :cond_7

    .line 250
    .line 251
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 252
    .line 253
    .line 254
    move-result-object v6

    .line 255
    if-eqz v6, :cond_7

    .line 256
    .line 257
    invoke-static {v6}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v6

    .line 261
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_7
    const/4 v6, 0x0

    .line 265
    :goto_3
    if-eqz v6, :cond_11

    .line 266
    .line 267
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 268
    .line 269
    .line 270
    move-result-object v6

    .line 271
    if-eqz v6, :cond_11

    .line 272
    .line 273
    const-string v7, "children"

    .line 274
    .line 275
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v6

    .line 279
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 280
    .line 281
    if-eqz v6, :cond_11

    .line 282
    .line 283
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 284
    .line 285
    .line 286
    move-result-object v6

    .line 287
    if-eqz v6, :cond_11

    .line 288
    .line 289
    array-length v7, v6

    .line 290
    move-object v15, v0

    .line 291
    move-object v13, v1

    .line 292
    move-object v14, v4

    .line 293
    move v0, v7

    .line 294
    const/4 v4, 0x0

    .line 295
    move-object v7, v6

    .line 296
    :goto_4
    if-ge v4, v0, :cond_10

    .line 297
    .line 298
    aget-object v1, v7, v4

    .line 299
    .line 300
    new-instance v6, Ljava/util/ArrayList;

    .line 301
    .line 302
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    if-eqz v1, :cond_9

    .line 310
    .line 311
    iget-object v12, v15, Lb7/Y;->c:Lw9/a;

    .line 312
    .line 313
    new-instance v10, Lkotlin/Pair;

    .line 314
    .line 315
    invoke-direct {v10, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    filled-new-array {v10}, [Lkotlin/Pair;

    .line 319
    .line 320
    .line 321
    move-result-object v10

    .line 322
    invoke-static {v10}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 323
    .line 324
    .line 325
    move-result-object v10

    .line 326
    iput-object v15, v2, Lb7/N;->a:Lb7/Y;

    .line 327
    .line 328
    move-object v5, v14

    .line 329
    check-cast v5, Ljava/util/List;

    .line 330
    .line 331
    iput-object v5, v2, Lb7/N;->b:Ljava/util/List;

    .line 332
    .line 333
    iput-object v13, v2, Lb7/N;->c:Ljava/util/ArrayList;

    .line 334
    .line 335
    iput-object v7, v2, Lb7/N;->d:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 336
    .line 337
    iput-object v6, v2, Lb7/N;->e:Ljava/util/ArrayList;

    .line 338
    .line 339
    iput v4, v2, Lb7/N;->f:I

    .line 340
    .line 341
    iput v0, v2, Lb7/N;->g:I

    .line 342
    .line 343
    iput v11, v2, Lb7/N;->k:I

    .line 344
    .line 345
    invoke-interface {v12, v2, v1, v10}, Lw9/a;->o0(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v1

    .line 349
    if-ne v1, v3, :cond_8

    .line 350
    .line 351
    goto/16 :goto_9

    .line 352
    .line 353
    :cond_8
    :goto_5
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 354
    .line 355
    if-eqz v1, :cond_9

    .line 356
    .line 357
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    if-eqz v1, :cond_9

    .line 362
    .line 363
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 368
    .line 369
    move-object/from16 v19, v13

    .line 370
    .line 371
    move-object v13, v7

    .line 372
    move-object/from16 v7, v19

    .line 373
    .line 374
    goto :goto_6

    .line 375
    :cond_9
    move-object v1, v13

    .line 376
    move-object v13, v7

    .line 377
    move-object v7, v1

    .line 378
    const/4 v1, 0x0

    .line 379
    :goto_6
    new-instance v5, Lkotlin/jvm/internal/F;

    .line 380
    .line 381
    invoke-direct {v5}, Lkotlin/jvm/internal/F;-><init>()V

    .line 382
    .line 383
    .line 384
    new-instance v10, Landroid/os/Bundle;

    .line 385
    .line 386
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 387
    .line 388
    .line 389
    iput-object v10, v5, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 390
    .line 391
    if-eqz v1, :cond_c

    .line 392
    .line 393
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 394
    .line 395
    .line 396
    move-result-object v10

    .line 397
    if-eqz v10, :cond_c

    .line 398
    .line 399
    const-string v12, "contents"

    .line 400
    .line 401
    invoke-interface {v10, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v10

    .line 405
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 406
    .line 407
    if-eqz v10, :cond_c

    .line 408
    .line 409
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 410
    .line 411
    .line 412
    move-result-object v10

    .line 413
    if-eqz v10, :cond_c

    .line 414
    .line 415
    array-length v12, v10

    .line 416
    const/4 v11, 0x0

    .line 417
    :goto_7
    if-ge v11, v12, :cond_c

    .line 418
    .line 419
    move-object/from16 p0, v1

    .line 420
    .line 421
    aget-object v1, v10, v11

    .line 422
    .line 423
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 424
    .line 425
    .line 426
    move-object/from16 v17, v8

    .line 427
    .line 428
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 429
    .line 430
    .line 431
    move-result v8

    .line 432
    move-object/from16 v18, v9

    .line 433
    .line 434
    const/4 v9, 0x1

    .line 435
    if-eq v8, v9, :cond_b

    .line 436
    .line 437
    const/4 v9, 0x2

    .line 438
    if-eq v8, v9, :cond_a

    .line 439
    .line 440
    const/4 v9, 0x3

    .line 441
    if-eq v8, v9, :cond_b

    .line 442
    .line 443
    const/4 v9, 0x4

    .line 444
    if-eq v8, v9, :cond_b

    .line 445
    .line 446
    const/4 v9, 0x5

    .line 447
    if-eq v8, v9, :cond_b

    .line 448
    .line 449
    const/16 v9, 0x9

    .line 450
    .line 451
    if-eq v8, v9, :cond_b

    .line 452
    .line 453
    const/16 v9, 0xe

    .line 454
    .line 455
    if-eq v8, v9, :cond_a

    .line 456
    .line 457
    const/16 v9, 0x1b

    .line 458
    .line 459
    if-eq v8, v9, :cond_a

    .line 460
    .line 461
    const/16 v9, 0x2a

    .line 462
    .line 463
    if-eq v8, v9, :cond_b

    .line 464
    .line 465
    :cond_a
    move-object/from16 p1, v10

    .line 466
    .line 467
    goto :goto_8

    .line 468
    :cond_b
    const-string v8, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 469
    .line 470
    const/4 v9, 0x5

    .line 471
    invoke-static {v9, v8}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 472
    .line 473
    .line 474
    move-result-object v8

    .line 475
    const-string v9, "android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT"

    .line 476
    .line 477
    move-object/from16 p1, v10

    .line 478
    .line 479
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialTitle()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v10

    .line 483
    invoke-virtual {v8, v9, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 484
    .line 485
    .line 486
    iput-object v8, v5, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 487
    .line 488
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 489
    .line 490
    .line 491
    :goto_8
    add-int/lit8 v11, v11, 0x1

    .line 492
    .line 493
    move-object/from16 v1, p0

    .line 494
    .line 495
    move-object/from16 v10, p1

    .line 496
    .line 497
    move-object/from16 v8, v17

    .line 498
    .line 499
    move-object/from16 v9, v18

    .line 500
    .line 501
    goto :goto_7

    .line 502
    :cond_c
    move-object/from16 p0, v1

    .line 503
    .line 504
    move-object/from16 v17, v8

    .line 505
    .line 506
    move-object/from16 v18, v9

    .line 507
    .line 508
    if-eqz p0, :cond_d

    .line 509
    .line 510
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialTitle()Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    :cond_d
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 514
    .line 515
    .line 516
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    if-nez v1, :cond_f

    .line 521
    .line 522
    iget-object v1, v15, Lb7/Y;->b:Lb7/H;

    .line 523
    .line 524
    iget-object v5, v5, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 525
    .line 526
    check-cast v5, Landroid/os/Bundle;

    .line 527
    .line 528
    iput-object v15, v2, Lb7/N;->a:Lb7/Y;

    .line 529
    .line 530
    move-object v8, v14

    .line 531
    check-cast v8, Ljava/util/List;

    .line 532
    .line 533
    iput-object v8, v2, Lb7/N;->b:Ljava/util/List;

    .line 534
    .line 535
    iput-object v7, v2, Lb7/N;->c:Ljava/util/ArrayList;

    .line 536
    .line 537
    iput-object v13, v2, Lb7/N;->d:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 538
    .line 539
    iput-object v7, v2, Lb7/N;->e:Ljava/util/ArrayList;

    .line 540
    .line 541
    iput v4, v2, Lb7/N;->f:I

    .line 542
    .line 543
    iput v0, v2, Lb7/N;->g:I

    .line 544
    .line 545
    const/4 v9, 0x3

    .line 546
    iput v9, v2, Lb7/N;->k:I

    .line 547
    .line 548
    invoke-virtual {v1, v6, v5, v14, v2}, Lb7/H;->c(Ljava/util/ArrayList;Landroid/os/Bundle;Ljava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 549
    .line 550
    .line 551
    move-result-object v1

    .line 552
    if-ne v1, v3, :cond_e

    .line 553
    .line 554
    :goto_9
    return-object v3

    .line 555
    :cond_e
    move-object v6, v15

    .line 556
    move-object v15, v14

    .line 557
    move-object v14, v7

    .line 558
    :goto_a
    check-cast v1, Ljava/util/Collection;

    .line 559
    .line 560
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 561
    .line 562
    .line 563
    move-object v7, v13

    .line 564
    move-object v13, v14

    .line 565
    move-object v14, v15

    .line 566
    move-object v15, v6

    .line 567
    :goto_b
    const/16 v16, 0x1

    .line 568
    .line 569
    goto :goto_c

    .line 570
    :cond_f
    const/4 v9, 0x3

    .line 571
    move-object/from16 v16, v13

    .line 572
    .line 573
    move-object v13, v7

    .line 574
    move-object/from16 v7, v16

    .line 575
    .line 576
    goto :goto_b

    .line 577
    :goto_c
    add-int/lit8 v4, v4, 0x1

    .line 578
    .line 579
    move v10, v9

    .line 580
    move/from16 v5, v16

    .line 581
    .line 582
    move-object/from16 v8, v17

    .line 583
    .line 584
    move-object/from16 v9, v18

    .line 585
    .line 586
    const/4 v11, 0x2

    .line 587
    goto/16 :goto_4

    .line 588
    .line 589
    :cond_10
    sget-object v12, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 590
    .line 591
    move-object v1, v13

    .line 592
    move-object v4, v14

    .line 593
    goto :goto_d

    .line 594
    :cond_11
    const/4 v12, 0x0

    .line 595
    :goto_d
    if-nez v12, :cond_12

    .line 596
    .line 597
    new-instance v0, Ljava/util/ArrayList;

    .line 598
    .line 599
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 600
    .line 601
    .line 602
    return-object v0

    .line 603
    :cond_12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 604
    .line 605
    .line 606
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    return-object v1
.end method

.method public final g(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, Lb7/O;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lb7/O;

    .line 7
    .line 8
    iget v1, v0, Lb7/O;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/O;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/O;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lb7/O;-><init>(Lb7/Y;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lb7/O;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/O;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lb7/O;->b:Lb7/Y;

    .line 37
    .line 38
    iget-object v0, v0, Lb7/O;->a:Lb7/Y;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lb7/Y;->d:Ljava/util/List;

    .line 56
    .line 57
    check-cast p1, Ljava/util/Collection;

    .line 58
    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_5

    .line 66
    .line 67
    :cond_3
    iput-object p0, v0, Lb7/O;->a:Lb7/Y;

    .line 68
    .line 69
    iput-object p0, v0, Lb7/O;->b:Lb7/Y;

    .line 70
    .line 71
    iput v3, v0, Lb7/O;->e:I

    .line 72
    .line 73
    iget-object p1, p0, Lb7/Y;->b:Lb7/H;

    .line 74
    .line 75
    const-string v2, "radio"

    .line 76
    .line 77
    invoke-virtual {p1, v2, v0}, Lb7/H;->g(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-ne p1, v1, :cond_4

    .line 82
    .line 83
    return-object v1

    .line 84
    :cond_4
    move-object v0, p0

    .line 85
    :goto_1
    check-cast p1, Ljava/util/List;

    .line 86
    .line 87
    iput-object p1, p0, Lb7/Y;->d:Ljava/util/List;

    .line 88
    .line 89
    move-object p0, v0

    .line 90
    :cond_5
    iget-object p0, p0, Lb7/Y;->d:Ljava/util/List;

    .line 91
    .line 92
    if-nez p0, :cond_6

    .line 93
    .line 94
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 95
    .line 96
    :cond_6
    return-object p0
.end method

.method public final h(Lgi/c;)Ljava/io/Serializable;
    .locals 5

    .line 1
    instance-of v0, p1, Lb7/P;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lb7/P;

    .line 7
    .line 8
    iget v1, v0, Lb7/P;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/P;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/P;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lb7/P;-><init>(Lb7/Y;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lb7/P;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/P;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p1, Lkotlin/Pair;

    .line 52
    .line 53
    const-string v2, "platform"

    .line 54
    .line 55
    const-string v4, "auto"

    .line 56
    .line 57
    invoke-direct {p1, v2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p1}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput v3, v0, Lb7/P;->c:I

    .line 65
    .line 66
    iget-object p0, p0, Lb7/Y;->c:Lw9/a;

    .line 67
    .line 68
    const-string v2, "radio"

    .line 69
    .line 70
    invoke-interface {p0, v0, v2, p1}, Lw9/a;->w(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v1, :cond_3

    .line 75
    .line 76
    return-object v1

    .line 77
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 78
    .line 79
    const/4 p0, 0x0

    .line 80
    if-eqz p1, :cond_7

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-eqz p1, :cond_7

    .line 87
    .line 88
    invoke-static {p0, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 93
    .line 94
    if-eqz p1, :cond_7

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    if-eqz p1, :cond_7

    .line 101
    .line 102
    const-string v0, "tabs"

    .line 103
    .line 104
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 109
    .line 110
    if-eqz p1, :cond_7

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    if-eqz p1, :cond_7

    .line 117
    .line 118
    invoke-static {p0, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 123
    .line 124
    if-eqz p1, :cond_7

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    if-eqz p1, :cond_7

    .line 131
    .line 132
    const-string v0, "children"

    .line 133
    .line 134
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 139
    .line 140
    if-eqz p1, :cond_7

    .line 141
    .line 142
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    if-eqz p1, :cond_7

    .line 147
    .line 148
    array-length v0, p1

    .line 149
    move v1, p0

    .line 150
    :goto_2
    const/4 v2, 0x0

    .line 151
    if-ge v1, v0, :cond_6

    .line 152
    .line 153
    aget-object v3, p1, v1

    .line 154
    .line 155
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    if-eqz v4, :cond_4

    .line 160
    .line 161
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialElementKind()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    :cond_4
    const-string v4, "391"

    .line 166
    .line 167
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    if-eqz v2, :cond_5

    .line 172
    .line 173
    move-object v2, v3

    .line 174
    goto :goto_3

    .line 175
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_6
    :goto_3
    if-eqz v2, :cond_7

    .line 179
    .line 180
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    if-eqz p1, :cond_7

    .line 185
    .line 186
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLinks()[Lcom/apple/android/music/mediaapi/models/Link;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    if-eqz p1, :cond_7

    .line 191
    .line 192
    return-object p1

    .line 193
    :cond_7
    new-array p0, p0, [Lcom/apple/android/music/mediaapi/models/Link;

    .line 194
    .line 195
    return-object p0
.end method

.method public final i(Lgi/c;)Ljava/io/Serializable;
    .locals 4

    .line 1
    instance-of v0, p1, Lb7/Q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lb7/Q;

    .line 7
    .line 8
    iget v1, v0, Lb7/Q;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/Q;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/Q;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lb7/Q;-><init>(Lb7/Y;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lb7/Q;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/Q;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput v3, v0, Lb7/Q;->c:I

    .line 52
    .line 53
    sget-object p1, Lbi/y;->a:Lbi/y;

    .line 54
    .line 55
    iget-object p0, p0, Lb7/Y;->c:Lw9/a;

    .line 56
    .line 57
    invoke-interface {p0, p1, v0}, Lw9/a;->d(Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v1, :cond_3

    .line 62
    .line 63
    return-object v1

    .line 64
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 65
    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-eqz p0, :cond_4

    .line 73
    .line 74
    array-length p0, p0

    .line 75
    new-instance v0, Ljava/lang/Integer;

    .line 76
    .line 77
    invoke-direct {v0, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 78
    .line 79
    .line 80
    :cond_4
    if-eqz p1, :cond_5

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :cond_5
    const/4 p0, 0x0

    .line 88
    return-object p0
.end method

.method public final j(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;
    .locals 5

    .line 1
    instance-of v0, p2, Lb7/S;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb7/S;

    .line 7
    .line 8
    iget v1, v0, Lb7/S;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/S;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/S;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lb7/S;-><init>(Lb7/Y;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lb7/S;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/S;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catch_0
    move-exception p0

    .line 42
    goto :goto_4

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :try_start_1
    iget-object p0, p0, Lb7/Y;->c:Lw9/a;

    .line 55
    .line 56
    iput v3, v0, Lb7/S;->c:I

    .line 57
    .line 58
    sget-object p2, Lbi/y;->a:Lbi/y;

    .line 59
    .line 60
    const-string v2, "stations"

    .line 61
    .line 62
    invoke-interface {p0, v0, v2, p1, p2}, Lw9/a;->b0(Lgi/c;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    if-ne p2, v1, :cond_3

    .line 67
    .line 68
    return-object v1

    .line 69
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 70
    .line 71
    if-eqz p2, :cond_4

    .line 72
    .line 73
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    if-eqz p0, :cond_4

    .line 78
    .line 79
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_4
    move-object p0, v4

    .line 87
    :goto_2
    if-eqz p0, :cond_5

    .line 88
    .line 89
    invoke-virtual {p0, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    goto :goto_3

    .line 94
    :cond_5
    move-object p0, v4

    .line 95
    :goto_3
    instance-of p1, p0, Lcom/apple/android/music/model/RadioStation;

    .line 96
    .line 97
    if-eqz p1, :cond_6

    .line 98
    .line 99
    check-cast p0, Lcom/apple/android/music/model/RadioStation;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 100
    .line 101
    return-object p0

    .line 102
    :cond_6
    return-object v4

    .line 103
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    return-object v4
.end method

.method public final k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/io/Serializable;
    .locals 6

    .line 1
    instance-of v0, p2, Lb7/T;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb7/T;

    .line 7
    .line 8
    iget v1, v0, Lb7/T;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/T;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/T;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lb7/T;-><init>(Lb7/Y;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lb7/T;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/T;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, Lb7/T;->a:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    new-instance p2, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    if-eqz p1, :cond_7

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_7

    .line 66
    .line 67
    const-string v2, "room"

    .line 68
    .line 69
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 74
    .line 75
    if-eqz p1, :cond_7

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_7

    .line 82
    .line 83
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 88
    .line 89
    if-eqz p1, :cond_3

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    move-object p1, v3

    .line 97
    :goto_1
    if-eqz p1, :cond_7

    .line 98
    .line 99
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 100
    .line 101
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object p2, v0, Lb7/T;->a:Ljava/util/ArrayList;

    .line 105
    .line 106
    iput v4, v0, Lb7/T;->d:I

    .line 107
    .line 108
    iget-object p0, p0, Lb7/Y;->c:Lw9/a;

    .line 109
    .line 110
    const-string v4, "auto"

    .line 111
    .line 112
    invoke-interface {p0, p1, v4, v2, v0}, Lw9/a;->R(Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    if-ne p0, v1, :cond_4

    .line 117
    .line 118
    return-object v1

    .line 119
    :cond_4
    move-object v5, p2

    .line 120
    move-object p2, p0

    .line 121
    move-object p0, v5

    .line 122
    :goto_2
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 123
    .line 124
    if-eqz p2, :cond_5

    .line 125
    .line 126
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    if-eqz p1, :cond_5

    .line 131
    .line 132
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    move-object v3, p1

    .line 137
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 138
    .line 139
    :cond_5
    if-eqz v3, :cond_6

    .line 140
    .line 141
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    if-eqz p1, :cond_6

    .line 146
    .line 147
    const-string p2, "contents"

    .line 148
    .line 149
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 154
    .line 155
    if-eqz p1, :cond_6

    .line 156
    .line 157
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    if-eqz p1, :cond_6

    .line 162
    .line 163
    invoke-static {p0, p1}, Lbi/s;->E(Ljava/util/Collection;[Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_6
    return-object p0

    .line 167
    :cond_7
    return-object p2
.end method

.method public final l(Ljava/util/List;ILjava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p4, Lb7/U;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lb7/U;

    .line 7
    .line 8
    iget v1, v0, Lb7/U;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/U;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/U;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lb7/U;-><init>(Lb7/Y;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lb7/U;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/U;->g:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    if-eq v2, v5, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-object p4

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    iget-object p0, v0, Lb7/U;->d:Landroid/os/Bundle;

    .line 55
    .line 56
    iget-object p1, v0, Lb7/U;->b:Ljava/util/List;

    .line 57
    .line 58
    check-cast p1, Ljava/util/List;

    .line 59
    .line 60
    iget-object p2, v0, Lb7/U;->a:Lb7/Y;

    .line 61
    .line 62
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v2, p0

    .line 66
    :goto_1
    move-object v3, p1

    .line 67
    goto :goto_3

    .line 68
    :cond_3
    iget-object p3, v0, Lb7/U;->c:Ljava/lang/String;

    .line 69
    .line 70
    iget-object p0, v0, Lb7/U;->b:Ljava/util/List;

    .line 71
    .line 72
    move-object p1, p0

    .line 73
    check-cast p1, Ljava/util/List;

    .line 74
    .line 75
    iget-object p0, v0, Lb7/U;->a:Lb7/Y;

    .line 76
    .line 77
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 88
    .line 89
    .line 90
    move-result p4

    .line 91
    add-int/2addr p2, v5

    .line 92
    if-gt p4, p2, :cond_9

    .line 93
    .line 94
    iput-object p0, v0, Lb7/U;->a:Lb7/Y;

    .line 95
    .line 96
    move-object p2, p1

    .line 97
    check-cast p2, Ljava/util/List;

    .line 98
    .line 99
    iput-object p2, v0, Lb7/U;->b:Ljava/util/List;

    .line 100
    .line 101
    iput-object p3, v0, Lb7/U;->c:Ljava/lang/String;

    .line 102
    .line 103
    iput v5, v0, Lb7/U;->g:I

    .line 104
    .line 105
    invoke-virtual {p0, p3, v0}, Lb7/Y;->d(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;

    .line 106
    .line 107
    .line 108
    move-result-object p4

    .line 109
    if-ne p4, v1, :cond_5

    .line 110
    .line 111
    goto/16 :goto_5

    .line 112
    .line 113
    :cond_5
    :goto_2
    check-cast p4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 114
    .line 115
    const-string p2, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 116
    .line 117
    const/4 v2, 0x5

    .line 118
    invoke-static {v2, p2}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    if-nez p4, :cond_6

    .line 123
    .line 124
    new-instance p0, Ljava/util/ArrayList;

    .line 125
    .line 126
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 127
    .line 128
    .line 129
    return-object p0

    .line 130
    :cond_6
    iput-object p0, v0, Lb7/U;->a:Lb7/Y;

    .line 131
    .line 132
    move-object v2, p1

    .line 133
    check-cast v2, Ljava/util/List;

    .line 134
    .line 135
    iput-object v2, v0, Lb7/U;->b:Ljava/util/List;

    .line 136
    .line 137
    iput-object p3, v0, Lb7/U;->c:Ljava/lang/String;

    .line 138
    .line 139
    iput-object p2, v0, Lb7/U;->d:Landroid/os/Bundle;

    .line 140
    .line 141
    iput v4, v0, Lb7/U;->g:I

    .line 142
    .line 143
    invoke-virtual {p0, p4, v0}, Lb7/Y;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/io/Serializable;

    .line 144
    .line 145
    .line 146
    move-result-object p4

    .line 147
    if-ne p4, v1, :cond_7

    .line 148
    .line 149
    goto :goto_5

    .line 150
    :cond_7
    move-object v2, p2

    .line 151
    move-object p2, p0

    .line 152
    goto :goto_1

    .line 153
    :goto_3
    check-cast p4, Ljava/util/ArrayList;

    .line 154
    .line 155
    new-instance p0, Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 165
    .line 166
    .line 167
    move-result p3

    .line 168
    if-eqz p3, :cond_8

    .line 169
    .line 170
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p3

    .line 174
    check-cast p3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 175
    .line 176
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p4

    .line 180
    const-string v0, "com.apple.android.music.CONTENT_BROWSABLE_URL"

    .line 181
    .line 182
    invoke-virtual {v2, v0, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    iget-object p4, p2, Lb7/Y;->b:Lb7/H;

    .line 186
    .line 187
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p3

    .line 199
    iget-object v0, p2, Lb7/Y;->b:Lb7/H;

    .line 200
    .line 201
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 202
    .line 203
    .line 204
    const/16 v0, 0x96

    .line 205
    .line 206
    invoke-static {v0, v0, p3}, Lb7/H;->b(IILjava/lang/String;)Landroid/net/Uri;

    .line 207
    .line 208
    .line 209
    move-result-object p3

    .line 210
    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v9

    .line 214
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 215
    .line 216
    .line 217
    const/4 v6, 0x2

    .line 218
    const/4 v7, 0x2

    .line 219
    const/4 v8, 0x0

    .line 220
    invoke-static/range {v2 .. v9}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 221
    .line 222
    .line 223
    move-result-object p3

    .line 224
    invoke-virtual {p0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    goto :goto_4

    .line 228
    :cond_8
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 229
    .line 230
    .line 231
    return-object p0

    .line 232
    :cond_9
    iput v3, v0, Lb7/U;->g:I

    .line 233
    .line 234
    invoke-virtual {p0, p1, v0}, Lb7/Y;->f(Ljava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    if-ne p0, v1, :cond_a

    .line 239
    .line 240
    :goto_5
    return-object v1

    .line 241
    :cond_a
    return-object p0
.end method

.method public final m(Lgi/c;Ljava/lang/String;Ljava/util/List;)Ljava/io/Serializable;
    .locals 8

    .line 1
    instance-of v0, p1, Lb7/V;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lb7/V;

    .line 7
    .line 8
    iget v1, v0, Lb7/V;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/V;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/V;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lb7/V;-><init>(Lb7/Y;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lb7/V;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/V;->g:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    if-eq v2, v5, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object p0, v0, Lb7/V;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_4

    .line 50
    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    iget-object p0, v0, Lb7/V;->d:Landroid/os/Bundle;

    .line 60
    .line 61
    iget-object p2, v0, Lb7/V;->c:Ljava/lang/String;

    .line 62
    .line 63
    iget-object p3, v0, Lb7/V;->b:Ljava/util/List;

    .line 64
    .line 65
    check-cast p3, Ljava/util/List;

    .line 66
    .line 67
    iget-object v2, v0, Lb7/V;->a:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v2, Lb7/Y;

    .line 70
    .line 71
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    iget-object p2, v0, Lb7/V;->c:Ljava/lang/String;

    .line 76
    .line 77
    iget-object p0, v0, Lb7/V;->b:Ljava/util/List;

    .line 78
    .line 79
    move-object p3, p0

    .line 80
    check-cast p3, Ljava/util/List;

    .line 81
    .line 82
    iget-object p0, v0, Lb7/V;->a:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p0, Lb7/Y;

    .line 85
    .line 86
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iput-object p0, v0, Lb7/V;->a:Ljava/lang/Object;

    .line 94
    .line 95
    move-object p1, p3

    .line 96
    check-cast p1, Ljava/util/List;

    .line 97
    .line 98
    iput-object p1, v0, Lb7/V;->b:Ljava/util/List;

    .line 99
    .line 100
    iput-object p2, v0, Lb7/V;->c:Ljava/lang/String;

    .line 101
    .line 102
    iput v5, v0, Lb7/V;->g:I

    .line 103
    .line 104
    invoke-virtual {p0, p2, v0}, Lb7/Y;->d(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    if-ne p1, v1, :cond_5

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_5
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 112
    .line 113
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    new-instance v2, Landroid/os/Bundle;

    .line 117
    .line 118
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string v5, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 122
    .line 123
    const/4 v6, 0x5

    .line 124
    invoke-virtual {v2, v5, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 125
    .line 126
    .line 127
    if-nez p1, :cond_6

    .line 128
    .line 129
    new-instance p0, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 132
    .line 133
    .line 134
    return-object p0

    .line 135
    :cond_6
    iput-object p0, v0, Lb7/V;->a:Ljava/lang/Object;

    .line 136
    .line 137
    move-object v5, p3

    .line 138
    check-cast v5, Ljava/util/List;

    .line 139
    .line 140
    iput-object v5, v0, Lb7/V;->b:Ljava/util/List;

    .line 141
    .line 142
    iput-object p2, v0, Lb7/V;->c:Ljava/lang/String;

    .line 143
    .line 144
    iput-object v2, v0, Lb7/V;->d:Landroid/os/Bundle;

    .line 145
    .line 146
    iput v4, v0, Lb7/V;->g:I

    .line 147
    .line 148
    invoke-virtual {p0, p1, v0}, Lb7/Y;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/io/Serializable;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    if-ne p1, v1, :cond_7

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_7
    move-object v7, v2

    .line 156
    move-object v2, p0

    .line 157
    move-object p0, v7

    .line 158
    :goto_2
    check-cast p1, Ljava/util/ArrayList;

    .line 159
    .line 160
    iget-object v2, v2, Lb7/Y;->b:Lb7/H;

    .line 161
    .line 162
    iput-object p2, v0, Lb7/V;->a:Ljava/lang/Object;

    .line 163
    .line 164
    const/4 p2, 0x0

    .line 165
    iput-object p2, v0, Lb7/V;->b:Ljava/util/List;

    .line 166
    .line 167
    iput-object p2, v0, Lb7/V;->c:Ljava/lang/String;

    .line 168
    .line 169
    iput-object p2, v0, Lb7/V;->d:Landroid/os/Bundle;

    .line 170
    .line 171
    iput v3, v0, Lb7/V;->g:I

    .line 172
    .line 173
    invoke-virtual {v2, p1, p0, p3, v0}, Lb7/H;->c(Ljava/util/ArrayList;Landroid/os/Bundle;Ljava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    if-ne p1, v1, :cond_8

    .line 178
    .line 179
    :goto_3
    return-object v1

    .line 180
    :cond_8
    :goto_4
    check-cast p1, Ljava/util/ArrayList;

    .line 181
    .line 182
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 183
    .line 184
    .line 185
    return-object p1
.end method

.method public final n(ILgi/c;Ljava/util/List;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    instance-of v4, v2, Lb7/W;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v2

    .line 14
    check-cast v4, Lb7/W;

    .line 15
    .line 16
    iget v5, v4, Lb7/W;->j:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lb7/W;->j:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lb7/W;

    .line 29
    .line 30
    invoke-direct {v4, v0, v2}, Lb7/W;-><init>(Lb7/Y;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v2, v4, Lb7/W;->g:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lb7/W;->j:I

    .line 38
    .line 39
    const v7, 0x7f140853

    .line 40
    .line 41
    .line 42
    const v8, 0x7f140854

    .line 43
    .line 44
    .line 45
    const/16 v10, 0x1e8

    .line 46
    .line 47
    const/16 v11, 0x14c

    .line 48
    .line 49
    packed-switch v6, :pswitch_data_0

    .line 50
    .line 51
    .line 52
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :pswitch_0
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-object v2

    .line 64
    :pswitch_1
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-object v2

    .line 68
    :pswitch_2
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-object v2

    .line 72
    :pswitch_3
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-object v2

    .line 76
    :pswitch_4
    iget-object v0, v4, Lb7/W;->f:Ljava/util/ArrayList;

    .line 77
    .line 78
    iget-object v1, v4, Lb7/W;->e:Ljava/util/Iterator;

    .line 79
    .line 80
    iget-object v3, v4, Lb7/W;->d:Ljava/util/Collection;

    .line 81
    .line 82
    check-cast v3, Ljava/util/Collection;

    .line 83
    .line 84
    iget-object v6, v4, Lb7/W;->c:Ljava/util/ArrayList;

    .line 85
    .line 86
    iget-object v12, v4, Lb7/W;->b:Ljava/util/List;

    .line 87
    .line 88
    check-cast v12, Ljava/util/List;

    .line 89
    .line 90
    iget-object v13, v4, Lb7/W;->a:Lb7/Y;

    .line 91
    .line 92
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_9

    .line 96
    .line 97
    :pswitch_5
    iget-object v0, v4, Lb7/W;->d:Ljava/util/Collection;

    .line 98
    .line 99
    check-cast v0, Ljava/util/ArrayList;

    .line 100
    .line 101
    iget-object v1, v4, Lb7/W;->c:Ljava/util/ArrayList;

    .line 102
    .line 103
    iget-object v3, v4, Lb7/W;->b:Ljava/util/List;

    .line 104
    .line 105
    check-cast v3, Ljava/util/List;

    .line 106
    .line 107
    iget-object v6, v4, Lb7/W;->a:Lb7/Y;

    .line 108
    .line 109
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    move-object/from16 v20, v1

    .line 113
    .line 114
    move-object v1, v0

    .line 115
    move-object v0, v6

    .line 116
    move-object v6, v2

    .line 117
    move-object/from16 v2, v20

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :pswitch_6
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-lt v1, v2, :cond_c

    .line 131
    .line 132
    new-instance v1, Ljava/util/ArrayList;

    .line 133
    .line 134
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 135
    .line 136
    .line 137
    iput-object v0, v4, Lb7/W;->a:Lb7/Y;

    .line 138
    .line 139
    move-object v2, v3

    .line 140
    check-cast v2, Ljava/util/List;

    .line 141
    .line 142
    iput-object v2, v4, Lb7/W;->b:Ljava/util/List;

    .line 143
    .line 144
    iput-object v1, v4, Lb7/W;->c:Ljava/util/ArrayList;

    .line 145
    .line 146
    iput-object v1, v4, Lb7/W;->d:Ljava/util/Collection;

    .line 147
    .line 148
    const/4 v2, 0x1

    .line 149
    iput v2, v4, Lb7/W;->j:I

    .line 150
    .line 151
    invoke-virtual {v0, v4}, Lb7/Y;->g(Lgi/c;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    if-ne v2, v5, :cond_1

    .line 156
    .line 157
    goto/16 :goto_b

    .line 158
    .line 159
    :cond_1
    move-object v6, v2

    .line 160
    move-object v2, v1

    .line 161
    :goto_1
    check-cast v6, Ljava/lang/Iterable;

    .line 162
    .line 163
    new-instance v12, Ljava/util/ArrayList;

    .line 164
    .line 165
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    :cond_2
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 173
    .line 174
    .line 175
    move-result v13

    .line 176
    if-eqz v13, :cond_4

    .line 177
    .line 178
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v13

    .line 182
    move-object v14, v13

    .line 183
    check-cast v14, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 184
    .line 185
    new-instance v15, Ljava/lang/Integer;

    .line 186
    .line 187
    invoke-direct {v15, v11}, Ljava/lang/Integer;-><init>(I)V

    .line 188
    .line 189
    .line 190
    new-instance v9, Ljava/lang/Integer;

    .line 191
    .line 192
    invoke-direct {v9, v10}, Ljava/lang/Integer;-><init>(I)V

    .line 193
    .line 194
    .line 195
    filled-new-array {v15, v9}, [Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v9

    .line 199
    invoke-static {v9}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 200
    .line 201
    .line 202
    move-result-object v9

    .line 203
    check-cast v9, Ljava/lang/Iterable;

    .line 204
    .line 205
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v14

    .line 209
    if-eqz v14, :cond_3

    .line 210
    .line 211
    invoke-static {v14}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 212
    .line 213
    .line 214
    move-result v14

    .line 215
    new-instance v15, Ljava/lang/Integer;

    .line 216
    .line 217
    invoke-direct {v15, v14}, Ljava/lang/Integer;-><init>(I)V

    .line 218
    .line 219
    .line 220
    goto :goto_3

    .line 221
    :cond_3
    const/4 v15, 0x0

    .line 222
    :goto_3
    invoke-static {v9, v15}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v9

    .line 226
    if-eqz v9, :cond_2

    .line 227
    .line 228
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    goto :goto_2

    .line 232
    :cond_4
    new-instance v6, Ljava/util/ArrayList;

    .line 233
    .line 234
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 238
    .line 239
    .line 240
    move-result-object v9

    .line 241
    move-object v13, v3

    .line 242
    move-object v3, v6

    .line 243
    move-object v6, v2

    .line 244
    move-object v2, v0

    .line 245
    move-object v0, v1

    .line 246
    move-object v1, v9

    .line 247
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 248
    .line 249
    .line 250
    move-result v9

    .line 251
    if-eqz v9, :cond_b

    .line 252
    .line 253
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v9

    .line 257
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 258
    .line 259
    iput-object v2, v4, Lb7/W;->a:Lb7/Y;

    .line 260
    .line 261
    move-object v12, v13

    .line 262
    check-cast v12, Ljava/util/List;

    .line 263
    .line 264
    iput-object v12, v4, Lb7/W;->b:Ljava/util/List;

    .line 265
    .line 266
    iput-object v6, v4, Lb7/W;->c:Ljava/util/ArrayList;

    .line 267
    .line 268
    move-object v12, v3

    .line 269
    check-cast v12, Ljava/util/Collection;

    .line 270
    .line 271
    iput-object v12, v4, Lb7/W;->d:Ljava/util/Collection;

    .line 272
    .line 273
    iput-object v1, v4, Lb7/W;->e:Ljava/util/Iterator;

    .line 274
    .line 275
    iput-object v0, v4, Lb7/W;->f:Ljava/util/ArrayList;

    .line 276
    .line 277
    const/4 v12, 0x2

    .line 278
    iput v12, v4, Lb7/W;->j:I

    .line 279
    .line 280
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    invoke-static {v13}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v12

    .line 293
    if-eqz v12, :cond_5

    .line 294
    .line 295
    invoke-static {v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 296
    .line 297
    .line 298
    move-result v12

    .line 299
    new-instance v14, Ljava/lang/Integer;

    .line 300
    .line 301
    invoke-direct {v14, v12}, Ljava/lang/Integer;-><init>(I)V

    .line 302
    .line 303
    .line 304
    goto :goto_5

    .line 305
    :cond_5
    const/4 v14, 0x0

    .line 306
    :goto_5
    if-nez v14, :cond_6

    .line 307
    .line 308
    goto :goto_6

    .line 309
    :cond_6
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 310
    .line 311
    .line 312
    move-result v12

    .line 313
    if-ne v12, v11, :cond_7

    .line 314
    .line 315
    invoke-virtual {v2, v13, v4}, Lb7/Y;->b(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v9

    .line 319
    goto :goto_8

    .line 320
    :cond_7
    :goto_6
    if-nez v14, :cond_8

    .line 321
    .line 322
    goto :goto_7

    .line 323
    :cond_8
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 324
    .line 325
    .line 326
    move-result v12

    .line 327
    if-ne v12, v10, :cond_9

    .line 328
    .line 329
    invoke-virtual {v2, v9, v13, v4}, Lb7/Y;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v9

    .line 333
    goto :goto_8

    .line 334
    :cond_9
    :goto_7
    sget-object v9, Lbi/x;->a:Lbi/x;

    .line 335
    .line 336
    :goto_8
    if-ne v9, v5, :cond_a

    .line 337
    .line 338
    goto/16 :goto_b

    .line 339
    .line 340
    :cond_a
    move-object v12, v13

    .line 341
    move-object v13, v2

    .line 342
    move-object v2, v9

    .line 343
    :goto_9
    check-cast v2, Ljava/lang/Iterable;

    .line 344
    .line 345
    invoke-static {v2, v3}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 346
    .line 347
    .line 348
    move-object v2, v13

    .line 349
    move-object v13, v12

    .line 350
    goto :goto_4

    .line 351
    :cond_b
    check-cast v3, Ljava/util/List;

    .line 352
    .line 353
    check-cast v3, Ljava/util/Collection;

    .line 354
    .line 355
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 356
    .line 357
    .line 358
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 359
    .line 360
    .line 361
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 362
    .line 363
    .line 364
    invoke-static {v13}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    new-instance v0, Ljava/util/ArrayList;

    .line 368
    .line 369
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 370
    .line 371
    .line 372
    iget-object v1, v2, Lb7/Y;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 373
    .line 374
    const v3, 0x7f140219

    .line 375
    .line 376
    .line 377
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v15

    .line 381
    iget-object v2, v2, Lb7/Y;->b:Lb7/H;

    .line 382
    .line 383
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 384
    .line 385
    .line 386
    const/4 v12, 0x0

    .line 387
    const-string v14, "audio_on_demand"

    .line 388
    .line 389
    const/16 v16, 0x2

    .line 390
    .line 391
    const/16 v17, 0x2

    .line 392
    .line 393
    const/16 v18, 0x0

    .line 394
    .line 395
    const/16 v19, 0x0

    .line 396
    .line 397
    invoke-static/range {v12 .. v19}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    const v3, 0x7f14084e

    .line 405
    .line 406
    .line 407
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v15

    .line 411
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 412
    .line 413
    .line 414
    const-string v14, "radio_by_genres"

    .line 415
    .line 416
    const/16 v16, 0x1

    .line 417
    .line 418
    const/16 v17, 0x1

    .line 419
    .line 420
    invoke-static/range {v12 .. v19}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    invoke-virtual {v1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v15

    .line 431
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 432
    .line 433
    .line 434
    const-string v14, "radio_local_broadcasters"

    .line 435
    .line 436
    const/16 v16, 0x2

    .line 437
    .line 438
    const/16 v17, 0x2

    .line 439
    .line 440
    invoke-static/range {v12 .. v19}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 441
    .line 442
    .line 443
    move-result-object v3

    .line 444
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v15

    .line 451
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 452
    .line 453
    .line 454
    const-string v14, "radio_international_broadcasters"

    .line 455
    .line 456
    invoke-static/range {v12 .. v19}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 461
    .line 462
    .line 463
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 464
    .line 465
    .line 466
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 467
    .line 468
    .line 469
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 470
    .line 471
    .line 472
    return-object v6

    .line 473
    :cond_c
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    move-result-object v2

    .line 477
    check-cast v2, Ljava/lang/String;

    .line 478
    .line 479
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 480
    .line 481
    .line 482
    move-result v6

    .line 483
    iget-object v9, v0, Lb7/Y;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 484
    .line 485
    const-string v10, "getString(...)"

    .line 486
    .line 487
    sparse-switch v6, :sswitch_data_0

    .line 488
    .line 489
    .line 490
    goto :goto_a

    .line 491
    :sswitch_0
    const-string v6, "radio_by_genres"

    .line 492
    .line 493
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 494
    .line 495
    .line 496
    move-result v2

    .line 497
    if-eqz v2, :cond_12

    .line 498
    .line 499
    const/4 v2, 0x3

    .line 500
    iput v2, v4, Lb7/W;->j:I

    .line 501
    .line 502
    invoke-virtual {v0, v1, v4, v3}, Lb7/Y;->o(ILgi/c;Ljava/util/List;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    if-ne v0, v5, :cond_d

    .line 507
    .line 508
    goto :goto_b

    .line 509
    :cond_d
    return-object v0

    .line 510
    :sswitch_1
    const-string v1, "radio_international_broadcasters"

    .line 511
    .line 512
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v1

    .line 516
    if-nez v1, :cond_e

    .line 517
    .line 518
    goto :goto_a

    .line 519
    :cond_e
    invoke-virtual {v9, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v1

    .line 523
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 524
    .line 525
    .line 526
    const/4 v2, 0x6

    .line 527
    iput v2, v4, Lb7/W;->j:I

    .line 528
    .line 529
    invoke-virtual {v0, v4, v1, v3}, Lb7/Y;->m(Lgi/c;Ljava/lang/String;Ljava/util/List;)Ljava/io/Serializable;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    if-ne v0, v5, :cond_f

    .line 534
    .line 535
    goto :goto_b

    .line 536
    :cond_f
    return-object v0

    .line 537
    :sswitch_2
    const-string v6, "audio_on_demand"

    .line 538
    .line 539
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    move-result v2

    .line 543
    if-nez v2, :cond_10

    .line 544
    .line 545
    goto :goto_a

    .line 546
    :cond_10
    const/4 v2, 0x4

    .line 547
    iput v2, v4, Lb7/W;->j:I

    .line 548
    .line 549
    const-string v2, "All Shows"

    .line 550
    .line 551
    invoke-virtual {v0, v3, v1, v2, v4}, Lb7/Y;->l(Ljava/util/List;ILjava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    if-ne v0, v5, :cond_11

    .line 556
    .line 557
    goto :goto_b

    .line 558
    :cond_11
    return-object v0

    .line 559
    :sswitch_3
    const-string v1, "radio_local_broadcasters"

    .line 560
    .line 561
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    move-result v1

    .line 565
    if-nez v1, :cond_13

    .line 566
    .line 567
    :cond_12
    :goto_a
    new-instance v0, Ljava/util/ArrayList;

    .line 568
    .line 569
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 570
    .line 571
    .line 572
    return-object v0

    .line 573
    :cond_13
    invoke-virtual {v9, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v1

    .line 577
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    const/4 v2, 0x5

    .line 581
    iput v2, v4, Lb7/W;->j:I

    .line 582
    .line 583
    invoke-virtual {v0, v4, v1, v3}, Lb7/Y;->m(Lgi/c;Ljava/lang/String;Ljava/util/List;)Ljava/io/Serializable;

    .line 584
    .line 585
    .line 586
    move-result-object v0

    .line 587
    if-ne v0, v5, :cond_14

    .line 588
    .line 589
    :goto_b
    return-object v5

    .line 590
    :cond_14
    return-object v0

    .line 591
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    :sswitch_data_0
    .sparse-switch
        -0x2885efe3 -> :sswitch_3
        0xe3a9382 -> :sswitch_2
        0x2fc36dda -> :sswitch_1
        0x54cb68f4 -> :sswitch_0
    .end sparse-switch
.end method

.method public final o(ILgi/c;Ljava/util/List;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    instance-of v3, v1, Lb7/X;

    .line 7
    .line 8
    if-eqz v3, :cond_0

    .line 9
    .line 10
    move-object v3, v1

    .line 11
    check-cast v3, Lb7/X;

    .line 12
    .line 13
    iget v4, v3, Lb7/X;->f:I

    .line 14
    .line 15
    const/high16 v5, -0x80000000

    .line 16
    .line 17
    and-int v6, v4, v5

    .line 18
    .line 19
    if-eqz v6, :cond_0

    .line 20
    .line 21
    sub-int/2addr v4, v5

    .line 22
    iput v4, v3, Lb7/X;->f:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v3, Lb7/X;

    .line 26
    .line 27
    invoke-direct {v3, v0, v1}, Lb7/X;-><init>(Lb7/Y;Lgi/c;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object v1, v3, Lb7/X;->d:Ljava/lang/Object;

    .line 31
    .line 32
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 33
    .line 34
    iget v5, v3, Lb7/X;->f:I

    .line 35
    .line 36
    const/4 v6, 0x2

    .line 37
    if-eqz v5, :cond_3

    .line 38
    .line 39
    if-eq v5, v2, :cond_2

    .line 40
    .line 41
    if-ne v5, v6, :cond_1

    .line 42
    .line 43
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-object v1

    .line 47
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_2
    iget v0, v3, Lb7/X;->c:I

    .line 56
    .line 57
    iget-object v5, v3, Lb7/X;->b:Ljava/util/List;

    .line 58
    .line 59
    check-cast v5, Ljava/util/List;

    .line 60
    .line 61
    iget-object v7, v3, Lb7/X;->a:Lb7/Y;

    .line 62
    .line 63
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    move-object/from16 v24, v1

    .line 67
    .line 68
    move v1, v0

    .line 69
    move-object v0, v7

    .line 70
    move-object/from16 v7, v24

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iput-object v0, v3, Lb7/X;->a:Lb7/Y;

    .line 77
    .line 78
    move-object/from16 v1, p3

    .line 79
    .line 80
    check-cast v1, Ljava/util/List;

    .line 81
    .line 82
    iput-object v1, v3, Lb7/X;->b:Ljava/util/List;

    .line 83
    .line 84
    move/from16 v1, p1

    .line 85
    .line 86
    iput v1, v3, Lb7/X;->c:I

    .line 87
    .line 88
    iput v2, v3, Lb7/X;->f:I

    .line 89
    .line 90
    invoke-virtual {v0, v3}, Lb7/Y;->h(Lgi/c;)Ljava/io/Serializable;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    if-ne v5, v4, :cond_4

    .line 95
    .line 96
    goto/16 :goto_7

    .line 97
    .line 98
    :cond_4
    move-object v7, v5

    .line 99
    move-object/from16 v5, p3

    .line 100
    .line 101
    :goto_1
    check-cast v7, [Lcom/apple/android/music/mediaapi/models/Link;

    .line 102
    .line 103
    array-length v8, v7

    .line 104
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    add-int/2addr v1, v2

    .line 112
    if-le v8, v1, :cond_5

    .line 113
    .line 114
    invoke-static {v2, v5}, LJ3/x;->b(ILjava/util/List;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    check-cast v1, Ljava/lang/String;

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_5
    const/4 v1, 0x0

    .line 122
    :goto_2
    const-string v8, "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"

    .line 123
    .line 124
    invoke-static {v2, v8}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    new-instance v11, Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 131
    .line 132
    .line 133
    array-length v12, v7

    .line 134
    const/4 v13, 0x0

    .line 135
    :goto_3
    if-ge v13, v12, :cond_b

    .line 136
    .line 137
    aget-object v14, v7, v13

    .line 138
    .line 139
    iget-object v15, v0, Lb7/Y;->b:Lb7/H;

    .line 140
    .line 141
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    const-string v15, ""

    .line 145
    .line 146
    if-nez v14, :cond_6

    .line 147
    .line 148
    move/from16 v16, v2

    .line 149
    .line 150
    const/4 v9, 0x0

    .line 151
    goto :goto_4

    .line 152
    :cond_6
    new-instance v9, Landroid/os/Bundle;

    .line 153
    .line 154
    invoke-direct {v9, v10}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v9, v8, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 158
    .line 159
    .line 160
    move/from16 v16, v2

    .line 161
    .line 162
    const-string v2, "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"

    .line 163
    .line 164
    invoke-virtual {v9, v2, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 165
    .line 166
    .line 167
    const-string v2, "com.apple.android.music.CONTENT_BROWSABLE_URL"

    .line 168
    .line 169
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Link;->getUrl()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    invoke-virtual {v9, v2, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Link;->getLabel()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    if-nez v2, :cond_7

    .line 181
    .line 182
    move-object v2, v15

    .line 183
    :cond_7
    new-instance v6, Lz3/y$a;

    .line 184
    .line 185
    invoke-direct {v6}, Lz3/y$a;-><init>()V

    .line 186
    .line 187
    .line 188
    iput-object v2, v6, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 189
    .line 190
    move-object/from16 p1, v2

    .line 191
    .line 192
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 193
    .line 194
    iput-object v2, v6, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 195
    .line 196
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 197
    .line 198
    iput-object v2, v6, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 199
    .line 200
    iput-object v9, v6, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 201
    .line 202
    new-instance v2, Lz3/y;

    .line 203
    .line 204
    invoke-direct {v2, v6}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 205
    .line 206
    .line 207
    new-instance v6, Lz3/w$c$a;

    .line 208
    .line 209
    invoke-direct {v6}, Lz3/w$c$a;-><init>()V

    .line 210
    .line 211
    .line 212
    sget-object v9, LUf/m0;->g:LUf/m0;

    .line 213
    .line 214
    sget-object v9, LUf/E;->b:LUf/E$b;

    .line 215
    .line 216
    sget-object v9, LUf/l0;->e:LUf/l0;

    .line 217
    .line 218
    sget-object v9, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 219
    .line 220
    new-instance v9, Lz3/w$f$a;

    .line 221
    .line 222
    invoke-direct {v9}, Lz3/w$f$a;-><init>()V

    .line 223
    .line 224
    .line 225
    sget-object v23, Lz3/w$h;->d:Lz3/w$h;

    .line 226
    .line 227
    sget-object v17, Lb7/b;->g:Ljava/util/LinkedHashMap;

    .line 228
    .line 229
    move-object/from16 v22, v2

    .line 230
    .line 231
    invoke-static/range {p1 .. p1}, Lb7/b$a;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-static {v2, v5}, Lb7/H;->a(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v18

    .line 239
    new-instance v17, Lz3/w;

    .line 240
    .line 241
    new-instance v2, Lz3/w$d;

    .line 242
    .line 243
    invoke-direct {v2, v6}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 244
    .line 245
    .line 246
    new-instance v6, Lz3/w$f;

    .line 247
    .line 248
    invoke-direct {v6, v9}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 249
    .line 250
    .line 251
    const/16 v20, 0x0

    .line 252
    .line 253
    move-object/from16 v19, v2

    .line 254
    .line 255
    move-object/from16 v21, v6

    .line 256
    .line 257
    invoke-direct/range {v17 .. v23}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 258
    .line 259
    .line 260
    move-object/from16 v9, v17

    .line 261
    .line 262
    :goto_4
    if-eqz v9, :cond_8

    .line 263
    .line 264
    invoke-virtual {v11, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    :cond_8
    sget-object v2, Lb7/b;->g:Ljava/util/LinkedHashMap;

    .line 268
    .line 269
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Link;->getLabel()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    if-nez v2, :cond_9

    .line 274
    .line 275
    goto :goto_5

    .line 276
    :cond_9
    move-object v15, v2

    .line 277
    :goto_5
    invoke-static {v15}, Lb7/b$a;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    if-eqz v2, :cond_a

    .line 286
    .line 287
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Link;->getUrl()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    goto :goto_6

    .line 292
    :cond_a
    add-int/lit8 v13, v13, 0x1

    .line 293
    .line 294
    move/from16 v2, v16

    .line 295
    .line 296
    const/4 v6, 0x2

    .line 297
    goto/16 :goto_3

    .line 298
    .line 299
    :cond_b
    const/4 v1, 0x0

    .line 300
    :goto_6
    if-eqz v1, :cond_d

    .line 301
    .line 302
    const/4 v2, 0x0

    .line 303
    iput-object v2, v3, Lb7/X;->a:Lb7/Y;

    .line 304
    .line 305
    iput-object v2, v3, Lb7/X;->b:Ljava/util/List;

    .line 306
    .line 307
    const/4 v2, 0x2

    .line 308
    iput v2, v3, Lb7/X;->f:I

    .line 309
    .line 310
    invoke-virtual {v0, v3, v1, v5}, Lb7/Y;->e(Lgi/c;Ljava/lang/String;Ljava/util/List;)Ljava/io/Serializable;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    if-ne v0, v4, :cond_c

    .line 315
    .line 316
    :goto_7
    return-object v4

    .line 317
    :cond_c
    return-object v0

    .line 318
    :cond_d
    return-object v11
.end method
