.class public final LN4/e;
.super LN4/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN4/e$h;,
        LN4/e$c;,
        LN4/e$b;,
        LN4/e$g;,
        LN4/e$f;,
        LN4/e$e;,
        LN4/e$d;,
        LN4/e$a;
    }
.end annotation


# static fields
.field public static final synthetic V:I


# instance fields
.field public final H:LN4/e$c;

.field public final L:LK3/A;

.field public M:Z

.field public Q:Ljava/util/ArrayList;

.field public final T:Landroid/util/ArrayMap;

.field public U:Ljava/lang/String;

.field public final j:Landroid/media/MediaRouter2;

.field public final k:LN4/a$d;

.field public final l:Landroid/util/ArrayMap;

.field public final x:Landroid/media/MediaRouter2$RouteCallback;

.field public final y:LN4/e$h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "MR2Provider"

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LN4/a$d;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LN4/i;-><init>(Landroid/content/Context;LN4/i$d;)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Landroid/util/ArrayMap;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/util/ArrayMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LN4/e;->l:Landroid/util/ArrayMap;

    .line 11
    .line 12
    new-instance v0, LN4/e$h;

    .line 13
    .line 14
    invoke-direct {v0, p0}, LN4/e$h;-><init>(LN4/e;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LN4/e;->y:LN4/e$h;

    .line 18
    .line 19
    new-instance v0, LN4/e$c;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LN4/e$c;-><init>(LN4/e;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LN4/e;->H:LN4/e$c;

    .line 25
    .line 26
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, LN4/e;->Q:Ljava/util/ArrayList;

    .line 32
    .line 33
    new-instance v0, Landroid/util/ArrayMap;

    .line 34
    .line 35
    invoke-direct {v0}, Landroid/util/ArrayMap;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, LN4/e;->T:Landroid/util/ArrayMap;

    .line 39
    .line 40
    invoke-static {p1}, Landroid/media/MediaRouter2;->getInstance(Landroid/content/Context;)Landroid/media/MediaRouter2;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, LN4/e;->j:Landroid/media/MediaRouter2;

    .line 45
    .line 46
    iput-object p2, p0, LN4/e;->k:LN4/a$d;

    .line 47
    .line 48
    new-instance p1, Landroid/os/Handler;

    .line 49
    .line 50
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 55
    .line 56
    .line 57
    new-instance p2, LK3/A;

    .line 58
    .line 59
    invoke-direct {p2, p1}, LK3/A;-><init>(Landroid/os/Handler;)V

    .line 60
    .line 61
    .line 62
    iput-object p2, p0, LN4/e;->L:LK3/A;

    .line 63
    .line 64
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 65
    .line 66
    const/16 p2, 0x22

    .line 67
    .line 68
    if-lt p1, p2, :cond_0

    .line 69
    .line 70
    new-instance p1, LN4/e$g;

    .line 71
    .line 72
    invoke-direct {p1, p0}, LN4/e$g;-><init>(LN4/e;)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, LN4/e;->x:Landroid/media/MediaRouter2$RouteCallback;

    .line 76
    .line 77
    return-void

    .line 78
    :cond_0
    new-instance p1, LN4/e$f;

    .line 79
    .line 80
    invoke-direct {p1, p0}, LN4/e$f;-><init>(LN4/e;)V

    .line 81
    .line 82
    .line 83
    iput-object p1, p0, LN4/e;->x:Landroid/media/MediaRouter2$RouteCallback;

    .line 84
    .line 85
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;LN4/i$f;)LN4/i$b;
    .locals 1

    .line 1
    iget-object p0, p0, LN4/e;->l:Landroid/util/ArrayMap;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/util/ArrayMap;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, LN4/e$d;

    .line 28
    .line 29
    iget-object v0, p2, LN4/e$d;->f:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {p1, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    return-object p2

    .line 38
    :cond_1
    const/4 p0, 0x0

    .line 39
    return-object p0
.end method

.method public final b(Ljava/lang/String;)LN4/i$e;
    .locals 1

    .line 1
    iget-object p0, p0, LN4/e;->T:Landroid/util/ArrayMap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    new-instance p1, LN4/e$e;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p1, p0, v0}, LN4/e$e;-><init>(Ljava/lang/String;LN4/e$d;)V

    .line 13
    .line 14
    .line 15
    return-object p1
.end method

.method public final d(Ljava/lang/String;Ljava/lang/String;)LN4/i$e;
    .locals 2

    .line 1
    iget-object v0, p0, LN4/e;->T:Landroid/util/ArrayMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    iget-object p0, p0, LN4/e;->l:Landroid/util/ArrayMap;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/util/ArrayMap;->values()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, LN4/e$d;

    .line 30
    .line 31
    iget-object v1, v0, LN4/e$d;->o:LN4/g;

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, LN4/g;->d()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object v1, v0, LN4/e$d;->g:Landroid/media/MediaRouter2$RoutingController;

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/media/MediaRouter2$RoutingController;->getId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    :goto_0
    invoke-static {p2, v1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_0

    .line 51
    .line 52
    new-instance p0, LN4/e$e;

    .line 53
    .line 54
    invoke-direct {p0, p1, v0}, LN4/e$e;-><init>(Ljava/lang/String;LN4/e$d;)V

    .line 55
    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_2
    new-instance p0, LN4/e$e;

    .line 59
    .line 60
    const/4 p2, 0x0

    .line 61
    invoke-direct {p0, p1, p2}, LN4/e$e;-><init>(Ljava/lang/String;LN4/e$d;)V

    .line 62
    .line 63
    .line 64
    return-object p0
.end method

.method public final e(LN4/h;)V
    .locals 11

    .line 1
    const-string v0, "android.media.intent.category.LIVE_AUDIO"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, LN4/m;->c:LN4/a;

    .line 5
    .line 6
    if-nez v2, :cond_0

    .line 7
    .line 8
    move v2, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget v2, v2, LN4/a;->C:I

    .line 15
    .line 16
    :goto_0
    iget-object v3, p0, LN4/e;->H:LN4/e$c;

    .line 17
    .line 18
    iget-object v4, p0, LN4/e;->y:LN4/e$h;

    .line 19
    .line 20
    iget-object v5, p0, LN4/e;->x:Landroid/media/MediaRouter2$RouteCallback;

    .line 21
    .line 22
    iget-object v6, p0, LN4/e;->j:Landroid/media/MediaRouter2;

    .line 23
    .line 24
    if-lez v2, :cond_13

    .line 25
    .line 26
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v2, v2, LN4/a;->v:LN4/q;

    .line 31
    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    move v2, v1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget-boolean v2, v2, LN4/q;->d:Z

    .line 37
    .line 38
    :goto_1
    if-nez p1, :cond_2

    .line 39
    .line 40
    new-instance p1, LN4/h;

    .line 41
    .line 42
    sget-object v7, LN4/l;->c:LN4/l;

    .line 43
    .line 44
    invoke-direct {p1, v7, v1}, LN4/h;-><init>(LN4/l;Z)V

    .line 45
    .line 46
    .line 47
    :cond_2
    invoke-virtual {p1}, LN4/h;->a()V

    .line 48
    .line 49
    .line 50
    iget-object v7, p1, LN4/h;->b:LN4/l;

    .line 51
    .line 52
    invoke-virtual {v7}, LN4/l;->c()Ljava/util/ArrayList;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_4

    .line 63
    .line 64
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    :cond_4
    :goto_2
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    const/4 v8, 0x0

    .line 76
    if-nez v2, :cond_8

    .line 77
    .line 78
    invoke-interface {v7}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    move-object v7, v8

    .line 83
    :cond_5
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-eqz v9, :cond_9

    .line 88
    .line 89
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v9

    .line 93
    check-cast v9, Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v9, :cond_7

    .line 96
    .line 97
    if-nez v7, :cond_6

    .line 98
    .line 99
    new-instance v7, Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 102
    .line 103
    .line 104
    :cond_6
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v10

    .line 108
    if-nez v10, :cond_5

    .line 109
    .line 110
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 115
    .line 116
    const-string p1, "category must not be null"

    .line 117
    .line 118
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw p0

    .line 122
    :cond_8
    move-object v7, v8

    .line 123
    :cond_9
    if-nez v7, :cond_a

    .line 124
    .line 125
    sget-object v2, LN4/l;->c:LN4/l;

    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_a
    new-instance v2, Landroid/os/Bundle;

    .line 129
    .line 130
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string v9, "controlCategories"

    .line 134
    .line 135
    invoke-virtual {v2, v9, v7}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 136
    .line 137
    .line 138
    new-instance v9, LN4/l;

    .line 139
    .line 140
    invoke-direct {v9, v2, v7}, LN4/l;-><init>(Landroid/os/Bundle;Ljava/util/ArrayList;)V

    .line 141
    .line 142
    .line 143
    move-object v2, v9

    .line 144
    :goto_4
    invoke-virtual {p1}, LN4/h;->b()Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-eqz v2, :cond_12

    .line 149
    .line 150
    new-instance v7, Landroid/os/Bundle;

    .line 151
    .line 152
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 153
    .line 154
    .line 155
    iget-object v9, v2, LN4/l;->a:Landroid/os/Bundle;

    .line 156
    .line 157
    const-string v10, "selector"

    .line 158
    .line 159
    invoke-virtual {v7, v10, v9}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 160
    .line 161
    .line 162
    const-string v9, "activeScan"

    .line 163
    .line 164
    invoke-virtual {v7, v9, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2}, LN4/l;->a()V

    .line 168
    .line 169
    .line 170
    iget-object p1, v2, LN4/l;->b:Ljava/util/List;

    .line 171
    .line 172
    invoke-interface {p1, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    if-eqz p1, :cond_b

    .line 177
    .line 178
    new-instance p1, Landroid/media/RouteDiscoveryPreference$Builder;

    .line 179
    .line 180
    new-instance v0, Ljava/util/ArrayList;

    .line 181
    .line 182
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 183
    .line 184
    .line 185
    invoke-direct {p1, v0, v1}, Landroid/media/RouteDiscoveryPreference$Builder;-><init>(Ljava/util/List;Z)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1}, Landroid/media/RouteDiscoveryPreference$Builder;->build()Landroid/media/RouteDiscoveryPreference;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    goto/16 :goto_8

    .line 193
    .line 194
    :cond_b
    invoke-virtual {v7, v9}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    new-instance v7, Ljava/util/ArrayList;

    .line 199
    .line 200
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v2}, LN4/l;->c()Ljava/util/ArrayList;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 212
    .line 213
    .line 214
    move-result v8

    .line 215
    if-eqz v8, :cond_11

    .line 216
    .line 217
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v8

    .line 221
    check-cast v8, Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    const/4 v9, -0x1

    .line 227
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 228
    .line 229
    .line 230
    move-result v10

    .line 231
    sparse-switch v10, :sswitch_data_0

    .line 232
    .line 233
    .line 234
    goto :goto_6

    .line 235
    :sswitch_0
    const-string v10, "android.media.intent.category.REMOTE_VIDEO_PLAYBACK"

    .line 236
    .line 237
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v10

    .line 241
    if-nez v10, :cond_c

    .line 242
    .line 243
    goto :goto_6

    .line 244
    :cond_c
    const/4 v9, 0x4

    .line 245
    goto :goto_6

    .line 246
    :sswitch_1
    const-string v10, "android.media.intent.category.REMOTE_AUDIO_PLAYBACK"

    .line 247
    .line 248
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v10

    .line 252
    if-nez v10, :cond_d

    .line 253
    .line 254
    goto :goto_6

    .line 255
    :cond_d
    const/4 v9, 0x3

    .line 256
    goto :goto_6

    .line 257
    :sswitch_2
    const-string v10, "android.media.intent.category.LIVE_VIDEO"

    .line 258
    .line 259
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v10

    .line 263
    if-nez v10, :cond_e

    .line 264
    .line 265
    goto :goto_6

    .line 266
    :cond_e
    const/4 v9, 0x2

    .line 267
    goto :goto_6

    .line 268
    :sswitch_3
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v10

    .line 272
    if-nez v10, :cond_f

    .line 273
    .line 274
    goto :goto_6

    .line 275
    :cond_f
    const/4 v9, 0x1

    .line 276
    goto :goto_6

    .line 277
    :sswitch_4
    const-string v10, "android.media.intent.category.REMOTE_PLAYBACK"

    .line 278
    .line 279
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v10

    .line 283
    if-nez v10, :cond_10

    .line 284
    .line 285
    goto :goto_6

    .line 286
    :cond_10
    move v9, v1

    .line 287
    :goto_6
    packed-switch v9, :pswitch_data_0

    .line 288
    .line 289
    .line 290
    goto :goto_7

    .line 291
    :pswitch_0
    const-string v8, "android.media.route.feature.REMOTE_VIDEO_PLAYBACK"

    .line 292
    .line 293
    goto :goto_7

    .line 294
    :pswitch_1
    const-string v8, "android.media.route.feature.REMOTE_AUDIO_PLAYBACK"

    .line 295
    .line 296
    goto :goto_7

    .line 297
    :pswitch_2
    const-string v8, "android.media.route.feature.LIVE_VIDEO"

    .line 298
    .line 299
    goto :goto_7

    .line 300
    :pswitch_3
    const-string v8, "android.media.route.feature.LIVE_AUDIO"

    .line 301
    .line 302
    goto :goto_7

    .line 303
    :pswitch_4
    const-string v8, "android.media.route.feature.REMOTE_PLAYBACK"

    .line 304
    .line 305
    :goto_7
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    goto :goto_5

    .line 309
    :cond_11
    new-instance v0, Landroid/media/RouteDiscoveryPreference$Builder;

    .line 310
    .line 311
    invoke-direct {v0, v7, p1}, Landroid/media/RouteDiscoveryPreference$Builder;-><init>(Ljava/util/List;Z)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v0}, Landroid/media/RouteDiscoveryPreference$Builder;->build()Landroid/media/RouteDiscoveryPreference;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    :goto_8
    iget-object p0, p0, LN4/e;->L:LK3/A;

    .line 319
    .line 320
    invoke-virtual {v6, p0, v5, p1}, Landroid/media/MediaRouter2;->registerRouteCallback(Ljava/util/concurrent/Executor;Landroid/media/MediaRouter2$RouteCallback;Landroid/media/RouteDiscoveryPreference;)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v6, p0, v4}, Landroid/media/MediaRouter2;->registerTransferCallback(Ljava/util/concurrent/Executor;Landroid/media/MediaRouter2$TransferCallback;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v6, p0, v3}, Landroid/media/MediaRouter2;->registerControllerCallback(Ljava/util/concurrent/Executor;Landroid/media/MediaRouter2$ControllerCallback;)V

    .line 327
    .line 328
    .line 329
    return-void

    .line 330
    :cond_12
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 331
    .line 332
    const-string p1, "selector must not be null"

    .line 333
    .line 334
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    throw p0

    .line 338
    :cond_13
    invoke-virtual {v6, v5}, Landroid/media/MediaRouter2;->unregisterRouteCallback(Landroid/media/MediaRouter2$RouteCallback;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v6, v4}, Landroid/media/MediaRouter2;->unregisterTransferCallback(Landroid/media/MediaRouter2$TransferCallback;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v6, v3}, Landroid/media/MediaRouter2;->unregisterControllerCallback(Landroid/media/MediaRouter2$ControllerCallback;)V

    .line 345
    .line 346
    .line 347
    return-void

    .line 348
    nop

    .line 349
    :sswitch_data_0
    .sparse-switch
        -0x7b1e3633 -> :sswitch_4
        0x3909bb2a -> :sswitch_3
        0x3a2c33cf -> :sswitch_2
        0x5f7016b6 -> :sswitch_1
        0x64ea87b1 -> :sswitch_0
    .end sparse-switch

    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final h(Ljava/lang/String;)Landroid/media/MediaRoute2Info;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object p0, p0, LN4/e;->Q:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/media/MediaRoute2Info;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/media/MediaRoute2Info;->getId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method

.method public final i()V
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/util/ArraySet;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/util/ArraySet;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, LN4/e;->j:Landroid/media/MediaRouter2;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/media/MediaRouter2;->getRoutes()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_3

    .line 26
    .line 27
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Landroid/media/MediaRoute2Info;

    .line 32
    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Landroid/util/ArraySet;->contains(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_0

    .line 40
    .line 41
    invoke-virtual {v3}, Landroid/media/MediaRoute2Info;->isSystemRoute()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-boolean v4, p0, LN4/e;->M:Z

    .line 49
    .line 50
    if-eqz v4, :cond_2

    .line 51
    .line 52
    invoke-virtual {v3}, Landroid/media/MediaRoute2Info;->getId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    new-instance v5, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    iget-object v6, p0, LN4/i;->a:Landroid/content/Context;

    .line 62
    .line 63
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v6, "/"

    .line 71
    .line 72
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-nez v4, :cond_2

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    invoke-virtual {v1, v3}, Landroid/util/ArraySet;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    iget-object v1, p0, LN4/e;->Q:Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_4

    .line 100
    .line 101
    return-void

    .line 102
    :cond_4
    iput-object v0, p0, LN4/e;->Q:Ljava/util/ArrayList;

    .line 103
    .line 104
    iget-object v0, p0, LN4/e;->T:Landroid/util/ArrayMap;

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/util/ArrayMap;->clear()V

    .line 107
    .line 108
    .line 109
    iget-object v1, p0, LN4/e;->Q:Ljava/util/ArrayList;

    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-eqz v2, :cond_7

    .line 120
    .line 121
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    check-cast v2, Landroid/media/MediaRoute2Info;

    .line 126
    .line 127
    invoke-virtual {v2}, Landroid/media/MediaRoute2Info;->getExtras()Landroid/os/Bundle;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    if-eqz v3, :cond_6

    .line 132
    .line 133
    const-string v4, "androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"

    .line 134
    .line 135
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    if-nez v5, :cond_5

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_5
    invoke-virtual {v2}, Landroid/media/MediaRoute2Info;->getId()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-virtual {v0, v2, v3}, Landroid/util/ArrayMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_6
    :goto_2
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_7
    new-instance v0, Ljava/util/ArrayList;

    .line 159
    .line 160
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 161
    .line 162
    .line 163
    iget-object v1, p0, LN4/e;->Q:Ljava/util/ArrayList;

    .line 164
    .line 165
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    :cond_8
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-eqz v2, :cond_9

    .line 174
    .line 175
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    check-cast v2, Landroid/media/MediaRoute2Info;

    .line 180
    .line 181
    invoke-static {v2}, LN4/o;->b(Landroid/media/MediaRoute2Info;)LN4/g;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    if-eqz v2, :cond_8

    .line 186
    .line 187
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    goto :goto_3

    .line 191
    :cond_9
    new-instance v1, Ljava/util/ArrayList;

    .line 192
    .line 193
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    if-nez v2, :cond_c

    .line 201
    .line 202
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    if-eqz v2, :cond_c

    .line 211
    .line 212
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    check-cast v2, LN4/g;

    .line 217
    .line 218
    if-eqz v2, :cond_b

    .line 219
    .line 220
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    if-nez v3, :cond_a

    .line 225
    .line 226
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 231
    .line 232
    const-string v0, "route descriptor already added"

    .line 233
    .line 234
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p0

    .line 238
    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 239
    .line 240
    const-string v0, "route must not be null"

    .line 241
    .line 242
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    throw p0

    .line 246
    :cond_c
    new-instance v0, LN4/k;

    .line 247
    .line 248
    const/4 v2, 0x1

    .line 249
    invoke-direct {v0, v1, v2}, LN4/k;-><init>(Ljava/util/ArrayList;Z)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p0, v0}, LN4/i;->f(LN4/k;)V

    .line 253
    .line 254
    .line 255
    return-void
.end method

.method public final j(Landroid/media/MediaRouter2$RoutingController;)V
    .locals 13

    .line 1
    iget-object v0, p0, LN4/e;->l:Landroid/util/ArrayMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LN4/e$d;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p1}, Landroid/media/MediaRouter2$RoutingController;->getSelectedRoutes()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    invoke-static {v1}, LN4/o;->a(Ljava/util/List;)Ljava/util/ArrayList;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroid/media/MediaRoute2Info;

    .line 39
    .line 40
    invoke-static {v1}, LN4/o;->b(Landroid/media/MediaRoute2Info;)LN4/g;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p1}, Landroid/media/MediaRouter2$RoutingController;->getControlHints()Landroid/os/Bundle;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const v4, 0x7f140722

    .line 49
    .line 50
    .line 51
    iget-object v5, p0, LN4/i;->a:Landroid/content/Context;

    .line 52
    .line 53
    invoke-virtual {v5, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    const/4 v5, 0x0

    .line 58
    if-eqz v3, :cond_3

    .line 59
    .line 60
    :try_start_0
    const-string v6, "androidx.mediarouter.media.KEY_SESSION_NAME"

    .line 61
    .line 62
    invoke-virtual {v3, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-nez v7, :cond_2

    .line 71
    .line 72
    move-object v4, v6

    .line 73
    :cond_2
    const-string v6, "androidx.mediarouter.media.KEY_GROUP_ROUTE"

    .line 74
    .line 75
    invoke-virtual {v3, v6}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    if-eqz v3, :cond_3

    .line 80
    .line 81
    new-instance v6, LN4/g;

    .line 82
    .line 83
    invoke-direct {v6, v3}, LN4/g;-><init>(Landroid/os/Bundle;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    move-object v5, v6

    .line 87
    :catch_0
    :cond_3
    const/4 v3, 0x1

    .line 88
    if-nez v5, :cond_4

    .line 89
    .line 90
    new-instance v5, LN4/g$a;

    .line 91
    .line 92
    invoke-virtual {p1}, Landroid/media/MediaRouter2$RoutingController;->getId()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-direct {v5, v6, v4}, LN4/g$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const-string v4, "connectionState"

    .line 100
    .line 101
    iget-object v6, v5, LN4/g$a;->a:Landroid/os/Bundle;

    .line 102
    .line 103
    const/4 v7, 0x2

    .line 104
    invoke-virtual {v6, v4, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 105
    .line 106
    .line 107
    const-string v4, "playbackType"

    .line 108
    .line 109
    invoke-virtual {v6, v4, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_4
    new-instance v4, LN4/g$a;

    .line 114
    .line 115
    invoke-direct {v4, v5}, LN4/g$a;-><init>(LN4/g;)V

    .line 116
    .line 117
    .line 118
    move-object v5, v4

    .line 119
    :goto_0
    invoke-virtual {p1}, Landroid/media/MediaRouter2$RoutingController;->getVolume()I

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    const-string v6, "volume"

    .line 124
    .line 125
    iget-object v7, v5, LN4/g$a;->a:Landroid/os/Bundle;

    .line 126
    .line 127
    invoke-virtual {v7, v6, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1}, Landroid/media/MediaRouter2$RoutingController;->getVolumeMax()I

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    const-string v6, "volumeMax"

    .line 135
    .line 136
    invoke-virtual {v7, v6, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Landroid/media/MediaRouter2$RoutingController;->getVolumeHandling()I

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    const-string v6, "volumeHandling"

    .line 144
    .line 145
    invoke-virtual {v7, v6, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 146
    .line 147
    .line 148
    iget-object v4, v5, LN4/g$a;->c:Ljava/util/ArrayList;

    .line 149
    .line 150
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, LN4/g;->b()Ljava/util/ArrayList;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v5, v1}, LN4/g$a;->a(Ljava/util/ArrayList;)V

    .line 158
    .line 159
    .line 160
    iget-object v1, v5, LN4/g$a;->b:Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v5, v2}, LN4/g$a;->b(Ljava/util/ArrayList;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5}, LN4/g$a;->c()LN4/g;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {p1}, Landroid/media/MediaRouter2$RoutingController;->getSelectableRoutes()Ljava/util/List;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-static {v4}, LN4/o;->a(Ljava/util/List;)Ljava/util/ArrayList;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    invoke-virtual {p1}, Landroid/media/MediaRouter2$RoutingController;->getDeselectableRoutes()Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    invoke-static {p1}, LN4/o;->a(Ljava/util/List;)Ljava/util/ArrayList;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    iget-object p0, p0, LN4/i;->g:LN4/k;

    .line 189
    .line 190
    if-nez p0, :cond_5

    .line 191
    .line 192
    return-void

    .line 193
    :cond_5
    new-instance v5, Ljava/util/ArrayList;

    .line 194
    .line 195
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 196
    .line 197
    .line 198
    iget-object p0, p0, LN4/k;->a:Ljava/util/List;

    .line 199
    .line 200
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 201
    .line 202
    .line 203
    move-result v6

    .line 204
    if-nez v6, :cond_7

    .line 205
    .line 206
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    if-eqz v6, :cond_7

    .line 215
    .line 216
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    move-object v8, v6

    .line 221
    check-cast v8, LN4/g;

    .line 222
    .line 223
    invoke-virtual {v8}, LN4/g;->d()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    if-eqz v7, :cond_6

    .line 232
    .line 233
    const/4 v7, 0x3

    .line 234
    move v9, v7

    .line 235
    goto :goto_2

    .line 236
    :cond_6
    move v9, v3

    .line 237
    :goto_2
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v11

    .line 241
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v10

    .line 245
    new-instance v7, LN4/i$b$a;

    .line 246
    .line 247
    const/4 v12, 0x1

    .line 248
    invoke-direct/range {v7 .. v12}, LN4/i$b$a;-><init>(LN4/g;IZZZ)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    goto :goto_1

    .line 255
    :cond_7
    iput-object v1, v0, LN4/e$d;->o:LN4/g;

    .line 256
    .line 257
    invoke-virtual {v0, v1, v5}, LN4/i$b;->l(LN4/g;Ljava/util/ArrayList;)V

    .line 258
    .line 259
    .line 260
    return-void
.end method
